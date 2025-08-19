package com.ss.android.ugc.aweme.localize.service.init;

import X.C376540Ein;
import X.InterfaceC379100Emv;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.sync.fronted.LocalizeFrontedDataHelper;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class LocalizeInitServiceImpl implements InterfaceC379100Emv {
    public static final LocalizeInitServiceImpl LIZ = new LocalizeInitServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(281));

    @Override // X.InterfaceC379100Emv
    public final void LIZLLL() {
        C376540Ein.LIZIZ("default");
    }

    @Override // X.InterfaceC379100Emv
    public final void LIZIZ() {
        if (!LocalizeUtils.LIZJ()) {
            return;
        }
        C376540Ein.LIZIZ = true;
        if (OutAbilityKt.LIZ().isLogin()) {
            C376540Ein.LIZ = SystemClock.elapsedRealtime();
        } else {
            C376540Ein.LIZ = 0L;
        }
        BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new LocalizeInitServiceImpl$onAccountStateChange$1(null), 3, null);
    }

    @Override // X.InterfaceC379100Emv
    public final void LJ(String str) {
        if (!LocalizeUtils.LIZJ()) {
            return;
        }
        LocalizeFrontedDataHelper.LIZIZ(str);
    }

    @Override // X.InterfaceC379100Emv
    public final Object LIZJ(Continuation<? super Unit> continuation) {
        Object objWithContext;
        LocalizeLaunchTask localizeLaunchTask = (LocalizeLaunchTask) LIZIZ.getValue();
        localizeLaunchTask.getClass();
        LocalizeLaunchTask.LJFF = true;
        if (!LocalizeUtils.LIZJ() || localizeLaunchTask.LIZJ) {
            objWithContext = Unit.INSTANCE;
        } else {
            localizeLaunchTask.LIZJ = true;
            objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeLaunchTask$doSthOnAppLaunch$2(localizeLaunchTask, null), continuation);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
        }
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r9 == false) goto L8;
     */
    @Override // X.InterfaceC379100Emv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r9) {
        /*
            r8 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.localize.service.init.LocalizeInitServiceImpl.LIZIZ
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask r1 = (com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask) r1
            r1.getClass()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0Ek5> r0 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onAppForegroundStateChange: "
            r2.append(r0)
            r2.append(r9)
            java.lang.String r0 = ", hasLaunch:"
            r2.append(r0)
            boolean r0 = r1.LIZJ
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZIZ(r0)
            if (r9 != 0) goto L2f
            r0 = 1
            r1.LJ = r0
        L2f:
            boolean r0 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils.LIZJ()
            if (r0 != 0) goto L40
            if (r9 != 0) goto L3f
        L37:
            com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager r0 = com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager.LIZ()
        L3f:
            return
        L40:
            boolean r0 = r1.LIZJ
            if (r0 != 0) goto L61
            if (r9 == 0) goto L37
            boolean r0 = r1.LJ
            if (r0 == 0) goto L4f
            java.lang.String r0 = "foreground"
            X.C376540Ein.LIZIZ(r0)
        L4f:
            kotlin.Lazy r0 = r1.LIZLLL
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.localize.service.init.DataMigrate r0 = (com.ss.android.ugc.aweme.localize.service.init.DataMigrate) r0
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L64
            java.lang.String r0 = "isMigrating, skip sync for enterForeground"
            com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZIZ(r0)
            return
        L61:
            if (r9 != 0) goto L4f
            goto L37
        L64:
            kotlinx.coroutines.CoroutineScope r2 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools.LIZ()
            r3 = 0
            com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$onAppForegroundStateChange$1 r5 = new com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$onAppForegroundStateChange$1
            r5.<init>(r1, r3)
            r6 = 3
            r4 = r3
            r7 = r3
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.service.init.LocalizeInitServiceImpl.LIZ(boolean):void");
    }
}
