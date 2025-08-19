package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shortcut;

import X.C1109860esX;
import X.C1112200ewJ;
import X.InterfaceC1110430etS;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.SearchAiShouldShowWidgetHintSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchAiDesktopWidgetUtil {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final C1109860esX LIZJ = new InterfaceC1110430etS() { // from class: X.0esX
        @Override // X.InterfaceC1110430etS
        public final void LJIILIIL(C1110350etK sceneInfo) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        }

        @Override // X.InterfaceC1110430etS
        public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
            Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
        }

        @Override // X.InterfaceC1110430etS
        public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
            C1105450elQ.LJ(c1110350etK, c1110230et8);
        }

        @Override // X.InterfaceC1110430etS
        public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
            C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
        }

        @Override // X.InterfaceC1110430etS
        public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
            C1105450elQ.LIZ(c1110350etK, c1110250etA);
        }

        @Override // X.InterfaceC1110430etS
        public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
            C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
        }

        @Override // X.InterfaceC1110430etS
        public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
            C1105450elQ.LIZJ(sceneInfo, desktopAppStrategyInfo);
            DesktopAppServiceImpl.LJIIZILJ().LIZJ(this);
        }

        @Override // X.InterfaceC1110430etS
        public final void LIZIZ(C1110350etK sceneInfo, String failType) {
            Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            Intrinsics.checkNotNullParameter(failType, "failType");
            C1105450elQ.LJFF(sceneInfo, failType);
            if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "search_ai_business") && Intrinsics.areEqual("SearchAiActivity", ActivityStack.getTopActivity().getClass().getSimpleName())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" show fail ,errMsg=");
                sb.append(failType);
                C1200500hEj.LIZJ("DesktopWidgetUtil", StringBuilderCache.release(sb));
                ActivityStack.getTopActivity().finish();
                DesktopAppServiceImpl.LJIIZILJ().LIZJ(this);
            }
        }
    };

    public static boolean LIZ(long j) {
        int iIntValue;
        if (LIZ && LIZIZ) {
            SearchAiShouldShowWidgetHintSettings.LIZ.getClass();
            Integer numLIZ = ((C1112200ewJ) SearchAiShouldShowWidgetHintSettings.LIZJ.getValue()).LIZ();
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 5000;
            }
            if (j >= iIntValue) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZIZ(long j, Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZ(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Default_");
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "empty";
            }
            sb.append(strTryGetDeviceId);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            DesktopRequestData desktopRequestData = new DesktopRequestData("search_ai_business", "ai_message", "media_half_screen", "", "0", StringBuilderCache.release(sb), null);
            DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("search_ai_business", "ai_message", LIZJ);
            DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
            ALambdaS601S0200000_25 aLambdaS601S0200000_25 = new ALambdaS601S0200000_25(desktopRequestData, (DesktopRequestData) callback, (Function0<Unit>) 15);
            desktopAppManager.getClass();
            DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS601S0200000_25);
            return;
        }
        callback.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r9, java.lang.String r10) {
        /*
            boolean r0 = X.C1211300hW9.LIZJ()
            r1 = 1
            if (r0 != 0) goto Lab
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isFoldDevice()
            if (r0 != 0) goto Lab
            com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.SearchAiShouldShowWidgetHintSettings r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.SearchAiShouldShowWidgetHintSettings.LIZ
            r0.getClass()
            if (r9 == 0) goto L5f
            int r0 = r9.length()
            if (r0 == 0) goto L5f
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.settings.SearchAiShouldShowWidgetHintSettings.LIZJ
            java.lang.Object r0 = r2.getValue()
            X.0ewJ r0 = (X.C1112200ewJ) r0
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L5f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5f
            if (r10 == 0) goto L4d
            boolean r0 = kotlin.text.StringsKt.isBlank(r10)
            r0 = r0 ^ 1
            if (r0 != r1) goto L4d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            r0 = 58
            r1.append(r0)
            r1.append(r10)
            java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L4d:
            java.lang.Object r0 = r2.getValue()
            X.0ewJ r0 = (X.C1112200ewJ) r0
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L5f
            boolean r0 = r0.contains(r9)
            if (r0 != 0) goto L64
        L5f:
            boolean r0 = X.C177900fW.LIZ
            if (r0 != 0) goto L64
            return
        L64:
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r3 = new com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData
            java.lang.String r4 = "search_ai_business"
            java.lang.String r5 = "ai_message"
            java.lang.String r6 = "media_half_screen"
            r10 = 0
            java.lang.String r7 = ""
            java.lang.String r8 = "0"
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Default_"
            r2.append(r0)
            com.bytedance.ies.ugc.statisticlogger.DeviceidManager r0 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
            java.lang.String r0 = r0.tryGetDeviceId()
            if (r0 != 0) goto L84
            java.lang.String r0 = "empty"
        L84:
            r2.append(r0)
            r0 = 95
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager r2 = com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.INSTANCE
            kotlin.jvm.internal.ALambdaS962S0100000_25 r1 = new kotlin.jvm.internal.ALambdaS962S0100000_25
            r0 = 17
            r1.<init>(r3, r0)
            r0 = 1
            r2.getClass()
            com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager.LIZ(r3, r10, r0, r10, r1)
            return
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shortcut.SearchAiDesktopWidgetUtil.LIZJ(java.lang.String, java.lang.String):void");
    }
}
