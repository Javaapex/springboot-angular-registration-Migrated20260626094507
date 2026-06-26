# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Home Page >> form submission works correctly
- Location: functional.spec.ts:183:7

# Error details

```
Test timeout of 320000ms exceeded.
```

```
Error: locator.fill: Test timeout of 320000ms exceeded.
Call log:
  - waiting for locator('[name=mobileNumber]')

```

# Page snapshot

```yaml
- generic [ref=e2]: HTTP STATUS 401 - Full authentication is required to access this resource
```

# Test source

```ts
  84  | });
  85  | test('Verify servlet at /auth/logout handles POST submission', async ({ page }) => {
  86  |   const response = await page.goto(`${baseUrl}/auth/logout`);  
  87  |   expect(response).not.toBeNull();  
  88  |   expect(response!.status()).toBeLessThan(500);  
  89  |   await page.waitForLoadState('networkidle');  
  90  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  91  | await expect(page.locator('body')).toBeVisible();
  92  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  93  | });
  94  | test('GET /auth/logout — endpoint responds without server error · /auth/logout', async ({ page }) => {
  95  |   const response = await page.goto(`${baseUrl}/auth/logout`);
  96  |   expect(response).not.toBeNull();
  97  |   // Route should not return a server error
  98  |   expect(response!.status()).not.toBe(500);
  99  |   await page.waitForLoadState('networkidle');
  100 |   await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  101 |   const content = await page.content();
  102 |   expect(content).not.toContain('HTTP Status 500');
  103 |   expect(content).not.toContain('Service Unavailable');
  104 |   await expect(page.locator('body')).toBeVisible();
  105 | });
  106 | test('POST /auth/logout — handles empty body gracefully · /auth/logout', async ({ page }) => {
  107 |   const response = await page.goto(`${baseUrl}/auth/logout`);
  108 |   expect(response).not.toBeNull();
  109 |   // Route should not return a server error
  110 |   expect(response!.status()).not.toBe(500);
  111 |   await page.waitForLoadState('networkidle');
  112 |   await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  113 |   const content = await page.content();
  114 |   expect(content).not.toContain('HTTP Status 500');
  115 |   expect(content).not.toContain('Service Unavailable');
  116 |   await expect(page.locator('body')).toBeVisible();
  117 | });
  118 | test('POST /auth/logout — edge case with invalid content type · /auth/logout', async ({ page }) => {
  119 |   const response = await page.goto(`${baseUrl}/auth/logout`);
  120 |   expect(response).not.toBeNull();
  121 |   // Route should not return a server error
  122 |   expect(response!.status()).not.toBe(500);
  123 |   await page.waitForLoadState('networkidle');
  124 |   await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  125 |   const content = await page.content();
  126 |   expect(content).not.toContain('HTTP Status 500');
  127 |   expect(content).not.toContain('Service Unavailable');
  128 |   await expect(page.locator('body')).toBeVisible();
  129 | });
  130 | test('Verify servlet at /auth/login handles POST submission', async ({ page }) => {
  131 |   const response = await page.goto(`${baseUrl}/auth/login`);  
  132 |   expect(response).not.toBeNull();  
  133 |   expect(response!.status()).toBeLessThan(500);  
  134 |   await page.waitForLoadState('networkidle');  
  135 |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  136 | await expect(page.locator('body')).toBeVisible();
  137 |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  138 | });
  139 | test('GET /auth/login — endpoint responds without server error · /auth/login', async ({ page }) => {
  140 |   const response = await page.goto(`${baseUrl}/auth/login`);
  141 |   expect(response).not.toBeNull();
  142 |   // Route should not return a server error
  143 |   expect(response!.status()).not.toBe(500);
  144 |   await page.waitForLoadState('networkidle');
  145 |   await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  146 |   const content = await page.content();
  147 |   expect(content).not.toContain('HTTP Status 500');
  148 |   expect(content).not.toContain('Service Unavailable');
  149 |   await expect(page.locator('body')).toBeVisible();
  150 | });
  151 | test('POST /auth/login — handles empty body gracefully · /auth/login', async ({ page }) => {
  152 |   const response = await page.goto(`${baseUrl}/auth/login`);
  153 |   expect(response).not.toBeNull();
  154 |   // Route should not return a server error
  155 |   expect(response!.status()).not.toBe(500);
  156 |   await page.waitForLoadState('networkidle');
  157 |   await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  158 |   const content = await page.content();
  159 |   expect(content).not.toContain('HTTP Status 500');
  160 |   expect(content).not.toContain('Service Unavailable');
  161 |   await expect(page.locator('body')).toBeVisible();
  162 | });
  163 | test('POST /auth/login — edge case with invalid content type · /auth/login', async ({ page }) => {
  164 |   const response = await page.goto(`${baseUrl}/auth/login`);
  165 |   expect(response).not.toBeNull();
  166 |   // Route should not return a server error
  167 |   expect(response!.status()).not.toBe(500);
  168 |   await page.waitForLoadState('networkidle');
  169 |   await page.screenshot({ path: `screenshots/route-{route.replace(/\//g, '_').replace(/^_/, '') || 'home'}.png`, fullPage: true });
  170 |   const content = await page.content();
  171 |   expect(content).not.toContain('HTTP Status 500');
  172 |   expect(content).not.toContain('Service Unavailable');
  173 |   await expect(page.locator('body')).toBeVisible();
  174 | });
  175 | test.describe('Home Page', () => {
  176 |   test.beforeEach(async ({ page }) => {
  177 |     await page.goto(`${baseUrl}/`);
  178 |     await page.waitForLoadState('networkidle');
  179 |     await page.screenshot({ path: 'screenshots/navigate-home.png', fullPage: true });
  180 |   });
  181 | 
  182 | 
  183 |   test('form submission works correctly', async ({ page }) => {
> 184 | await page.locator('[name=mobileNumber]').fill('1234567890');  
      |                                           ^ Error: locator.fill: Test timeout of 320000ms exceeded.
  185 |   await page.screenshot({ path: 'screenshots/fill-[name=mobileNumber].png', fullPage: true });
  186 | await page.locator('[name=firstName]').fill('John');  
  187 |   await page.screenshot({ path: 'screenshots/fill-[name=firstName].png', fullPage: true });
  188 | await page.locator('[name=lastName]').fill('Doe');  
  189 |   await page.screenshot({ path: 'screenshots/fill-[name=lastName].png', fullPage: true });
  190 | await page.locator('[name=email]').fill('johndoe@example.com');  
  191 |   await page.screenshot({ path: 'screenshots/fill-[name=email].png', fullPage: true });
  192 | await page.locator('button[type=button]').click();  
  193 |   await page.waitForTimeout(500);  
  194 |   await page.screenshot({ path: 'screenshots/click-button[type=button].png', fullPage: true });
  195 | await expect(page.locator('text=Registration successful')).toBeVisible();
  196 |   });
  197 | });
  198 | 
```