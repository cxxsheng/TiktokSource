package com.tt.miniapp.titlebar;

import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.Window;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AppConfigHelper {
    public static final AppConfigHelper INSTANCE = new AppConfigHelper();

    public final boolean getHideRecordMenuButton(String page, AppConfig appConfig) {
        PathConfig pathConfig;
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(page, "page");
        if (appConfig == null || (pathConfig = appConfig.getPathConfig(page)) == null || (window = pathConfig.getWindow()) == null) {
            return false;
        }
        Boolean bool = (Boolean) window.LJI.getValue();
        if (bool == null && ((window2 = window.LIZJ) == null || (bool = (Boolean) window2.LJI.getValue()) == null)) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String getNavigationBarBackgroundColor(String page, AppConfig appConfig) {
        Window globalWindow;
        String strNavigationBarBackgroundColor;
        String strNavigationBarBackgroundColor2;
        Intrinsics.checkNotNullParameter(page, "page");
        Window window = null;
        if (appConfig != null) {
            PathConfig pathConfig = appConfig.getPathConfig(page);
            if (pathConfig != null) {
                window = pathConfig.getWindow();
            } else {
                if (appConfig == null) {
                    globalWindow = null;
                }
                if (window != null || (strNavigationBarBackgroundColor2 = window.navigationBarBackgroundColor()) == null) {
                    if (globalWindow == null && (strNavigationBarBackgroundColor = globalWindow.navigationBarBackgroundColor()) != null) {
                        return strNavigationBarBackgroundColor;
                    }
                } else {
                    return strNavigationBarBackgroundColor2;
                }
            }
            globalWindow = appConfig.getGlobalWindow();
            if (window != null) {
            }
            if (globalWindow == null) {
            }
        }
        return "#000000";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isLightBackground(java.lang.String r3, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r4) {
        /*
            r2 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1 = 0
            if (r4 == 0) goto L26
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r4.getPathConfig(r3)
            if (r0 == 0) goto L30
            com.bytedance.bdp.app.miniapp.pkg.config.Window r1 = r0.getWindow()
        L12:
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r4.getGlobalWindow()
        L16:
            if (r1 == 0) goto L1e
            java.lang.String r1 = r1.navigationBarTextStyle()
            if (r1 != 0) goto L29
        L1e:
            if (r0 == 0) goto L26
            java.lang.String r1 = r0.navigationBarTextStyle()
            if (r1 != 0) goto L29
        L26:
            java.lang.String r1 = "white"
        L29:
            java.lang.String r0 = "black"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            return r0
        L30:
            if (r4 != 0) goto L12
            r0 = r1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.titlebar.AppConfigHelper.isLightBackground(java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean getHideNavigationConfig(java.lang.String r4, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r5) {
        /*
            r3 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2 = 0
            if (r5 == 0) goto L58
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r5.getPathConfig(r4)
            if (r0 == 0) goto L35
            com.bytedance.bdp.app.miniapp.pkg.config.Window r2 = r0.getWindow()
        L12:
            com.bytedance.bdp.app.miniapp.pkg.config.Window r1 = r5.getGlobalWindow()
        L16:
            if (r2 == 0) goto L39
            kotlin.Lazy r0 = r2.LJIILLIIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 != 0) goto L30
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r2.LIZJ
            if (r0 == 0) goto L39
            kotlin.Lazy r0 = r0.LJIILLIIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L39
        L30:
            boolean r0 = r0.booleanValue()
            return r0
        L35:
            if (r5 != 0) goto L12
            r1 = r2
            goto L16
        L39:
            if (r1 == 0) goto L58
            kotlin.Lazy r0 = r1.LJIILLIIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 != 0) goto L51
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r1.LIZJ
            if (r0 == 0) goto L58
            kotlin.Lazy r0 = r0.LJIILLIIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L51:
            if (r0 == 0) goto L58
            boolean r0 = r0.booleanValue()
            return r0
        L58:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.titlebar.AppConfigHelper.getHideNavigationConfig(java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.titlebar.BdpTitleBar.Style getNavigationStyle(java.lang.String r7, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r8) {
        /*
            r6 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r1 = 0
            if (r8 == 0) goto L26
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r8.getPathConfig(r7)
            if (r0 == 0) goto L44
            com.bytedance.bdp.app.miniapp.pkg.config.Window r1 = r0.getWindow()
        L12:
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r8.getGlobalWindow()
        L16:
            if (r1 == 0) goto L1e
            java.lang.String r5 = r1.navigationStyle()
            if (r5 != 0) goto L28
        L1e:
            if (r0 == 0) goto L26
            java.lang.String r5 = r0.navigationStyle()
            if (r5 != 0) goto L28
        L26:
            java.lang.String r5 = "default"
        L28:
            X.0J0z r0 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.Style.Companion
            r0.getClass()
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$Style[] r4 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.Style.values()
            int r3 = r4.length
            r2 = 0
        L33:
            if (r2 >= r3) goto L48
            r1 = r4[r2]
            java.lang.String r0 = r1.getStyle()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L4a
            int r2 = r2 + 1
            goto L33
        L44:
            if (r8 != 0) goto L12
            r0 = r1
            goto L16
        L48:
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$Style r1 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.Style.DEFAULT
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.titlebar.AppConfigHelper.getNavigationStyle(java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig):com.bytedance.bdp.appbase.titlebar.BdpTitleBar$Style");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.titlebar.BdpTitleBar.TransparentMode getNavigationTransparentMode(java.lang.String r7, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r8) {
        /*
            r6 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r1 = 0
            if (r8 == 0) goto L26
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r8.getPathConfig(r7)
            if (r0 == 0) goto L44
            com.bytedance.bdp.app.miniapp.pkg.config.Window r1 = r0.getWindow()
        L12:
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r8.getGlobalWindow()
        L16:
            if (r1 == 0) goto L1e
            java.lang.String r5 = r1.transparentTitle()
            if (r5 != 0) goto L28
        L1e:
            if (r0 == 0) goto L26
            java.lang.String r5 = r0.transparentTitle()
            if (r5 != 0) goto L28
        L26:
            java.lang.String r5 = "none"
        L28:
            X.0J10 r0 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.TransparentMode.Companion
            r0.getClass()
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$TransparentMode[] r4 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.TransparentMode.values()
            int r3 = r4.length
            r2 = 0
        L33:
            if (r2 >= r3) goto L48
            r1 = r4[r2]
            java.lang.String r0 = r1.getMode()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L4a
            int r2 = r2 + 1
            goto L33
        L44:
            if (r8 != 0) goto L12
            r0 = r1
            goto L16
        L48:
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$TransparentMode r1 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.TransparentMode.NONE
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.titlebar.AppConfigHelper.getNavigationTransparentMode(java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig):com.bytedance.bdp.appbase.titlebar.BdpTitleBar$TransparentMode");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[PHI: r1
      0x002f: PHI (r1v5 java.lang.String) = (r1v1 java.lang.String), (r1v6 java.lang.String) binds: [B:16:0x002d, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d A[PHI: r0
      0x005d: PHI (r0v5 java.lang.Object) = (r0v16 java.lang.Object), (r0v17 java.lang.Object) binds: [B:24:0x0049, B:28:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.String> getTitleAndSubTitle(java.lang.String r6, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r7) {
        /*
            r5 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = ""
            if (r7 != 0) goto Lf
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r4, r4)
            return r0
        Lf:
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r7.getPathConfig(r6)
            r3 = 0
            if (r0 == 0) goto L1a
            com.bytedance.bdp.app.miniapp.pkg.config.Window r3 = r0.getWindow()
        L1a:
            com.bytedance.bdp.app.miniapp.pkg.config.Window r2 = r7.getGlobalWindow()
            if (r3 == 0) goto L26
            java.lang.String r1 = r3.navigationBarTitleText()
            if (r1 != 0) goto L2f
        L26:
            java.lang.String r1 = r2.navigationBarTitleText()
            if (r1 != 0) goto L2d
            r1 = r4
        L2d:
            if (r3 == 0) goto L43
        L2f:
            kotlin.Lazy r0 = r3.LJIIJ
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L5f
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r3.LIZJ
            if (r0 == 0) goto L43
            kotlin.Lazy r0 = r0.LJIIJ
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L5f
        L43:
            kotlin.Lazy r0 = r2.LJIIJ
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L5d
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r2.LIZJ
            if (r0 == 0) goto L57
            kotlin.Lazy r0 = r0.LJIIJ
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L5d
        L57:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r4)
            return r0
        L5d:
            r4 = r0
            goto L57
        L5f:
            r4 = r0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.titlebar.AppConfigHelper.getTitleAndSubTitle(java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig):kotlin.Pair");
    }

    public final Pair<String, Boolean> getTitleText(String page, AppConfig appConfig) {
        Window window;
        String strNavigationBarTitleText;
        String strNavigationBarTitleText2;
        Pair<String, Boolean> pair;
        Intrinsics.checkNotNullParameter(page, "page");
        Window globalWindow = null;
        if (appConfig != null) {
            PathConfig pathConfig = appConfig.getPathConfig(page);
            if (pathConfig != null) {
                window = pathConfig.getWindow();
            } else {
                window = null;
                if (appConfig != null) {
                }
                if (window != null || (strNavigationBarTitleText2 = window.navigationBarTitleText()) == null || (pair = TuplesKt.to(strNavigationBarTitleText2, Boolean.TRUE)) == null) {
                    if (globalWindow != null && (strNavigationBarTitleText = globalWindow.navigationBarTitleText()) != null) {
                        return TuplesKt.to(strNavigationBarTitleText, Boolean.FALSE);
                    }
                } else {
                    return pair;
                }
            }
            globalWindow = appConfig.getGlobalWindow();
            if (window != null) {
            }
            if (globalWindow != null) {
                return TuplesKt.to(strNavigationBarTitleText, Boolean.FALSE);
            }
        }
        return TuplesKt.to("", Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.titlebar.BdpTitleBar.ItemVisibilityConfig getNavigationBarItemVisibilityConfig(java.lang.String r12, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r13) {
        /*
            r11 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r2 = 0
            if (r13 == 0) goto L9a
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r13.getPathConfig(r12)
            if (r0 == 0) goto L94
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r0.getWindow()
        L12:
            com.bytedance.bdp.app.miniapp.pkg.config.Window r1 = r13.getGlobalWindow()
        L16:
            if (r0 == 0) goto L1e
            java.util.HashMap r0 = r0.LJ()
            if (r0 != 0) goto L24
        L1e:
            if (r1 == 0) goto L9a
            java.util.HashMap r0 = r1.LJ()
        L24:
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$ItemVisibilityConfig r8 = new com.bytedance.bdp.appbase.titlebar.BdpTitleBar$ItemVisibilityConfig
            r8.<init>()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            if (r0 == 0) goto L9c
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto L9c
            java.util.Iterator r10 = r0.iterator()
        L3a:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r9 = r10.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            X.0J0x r1 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.ItemVisibilityConfig.ItemVisibilityKey.Companion
            java.lang.Object r4 = r9.getKey()
            java.lang.String r0 = "kv.key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r1.getClass()
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$ItemVisibilityConfig$ItemVisibilityKey[] r3 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.ItemVisibilityConfig.ItemVisibilityKey.values()
            int r2 = r3.length
            r6 = 0
            r1 = 0
        L5b:
            if (r1 >= r2) goto L3a
            r5 = r3[r1]
            java.lang.String r0 = r5.getStyle()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L91
            X.0J0y r1 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.ItemVisibilityConfig.ItemVisibilityValue.Companion
            java.lang.Object r4 = r9.getValue()
            java.lang.String r0 = "kv.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r1.getClass()
            com.bytedance.bdp.appbase.titlebar.BdpTitleBar$ItemVisibilityConfig$ItemVisibilityValue[] r3 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.ItemVisibilityConfig.ItemVisibilityValue.values()
            int r2 = r3.length
        L7c:
            if (r6 >= r2) goto L3a
            r1 = r3[r6]
            java.lang.String r0 = r1.getStyle()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L8e
            r7.put(r5, r1)
            goto L3a
        L8e:
            int r6 = r6 + 1
            goto L7c
        L91:
            int r1 = r1 + 1
            goto L5b
        L94:
            r0 = r2
            if (r13 != 0) goto L12
            r1 = r2
            goto L16
        L9a:
            r0 = r2
            goto L24
        L9c:
            r8.LIZ = r7
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.titlebar.AppConfigHelper.getNavigationBarItemVisibilityConfig(java.lang.String, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig):com.bytedance.bdp.appbase.titlebar.BdpTitleBar$ItemVisibilityConfig");
    }

    public final boolean getHideAnchorButton(String scene, String page, AppConfig appConfig) {
        PathConfig pathConfig;
        Window window;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(page, "page");
        if (appConfig == null || (pathConfig = appConfig.getPathConfig(page)) == null || (window = pathConfig.getWindow()) == null) {
            return false;
        }
        if (window.LIZJ()) {
            return window.LIZJ();
        }
        JSONObject jSONObjectLIZLLL = window.LIZLLL();
        if (jSONObjectLIZLLL == null) {
            return false;
        }
        return jSONObjectLIZLLL.optBoolean(scene, false);
    }
}
