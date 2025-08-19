package com.ss.android.ugc.aweme.main.guidemanager;

import X.AbstractC19824012aZ;
import X.C112J;
import X.C549160LYx;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes22.dex */
public final class RestoreCheckPointTask extends AbstractC19824012aZ<Dialog> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public final void LJI(String str) {
        ALog.i("Tools-Client.draftCheckPoint", str);
    }

    public final void LJFF(IExternalService iExternalService) {
        if (iExternalService != null) {
            LJI("before get publishService");
            iExternalService.publishService().needRestoreCheckPoint(new ALambdaS946S0100000_9(this, 15));
        } else {
            LJI("externalService is null, a-result is false");
            C549160LYx.LIZ(this, false);
        }
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        IExternalService orNull;
        IAVPublishService iAVPublishServicePublishService;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null || fragmentActivityLIZJ.isFinishing() || (orNull = IExternalService.Companion.getOrNull()) == null || (iAVPublishServicePublishService = orNull.publishService()) == null) {
            return null;
        }
        return iAVPublishServicePublishService.showRestoreCheckPointDialog(fragmentActivityLIZJ, false, null);
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin()) {
            C549160LYx.LIZ(this, false);
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        Context contextLIZLLL = context.LIZLLL();
        if (fragmentActivityLIZJ != null && !fragmentActivityLIZJ.isFinishing()) {
            IExternalService.Companion companion = IExternalService.Companion;
            companion.onPostLoaded(new ALambdaS896S0100000_12(contextLIZLLL, 519));
            if (!IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
                try {
                    LJI("onPlugin invoked");
                    objCreateFailure = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new RestoreCheckPointTask$runAsyncTask$2$1(this, contextLIZLLL, null), 3, null);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.gui1.res25", "ruasta", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LJI("runCatching onFailure");
                    C549160LYx.LIZ(this, false);
                }
                Result.m1865boximpl(objCreateFailure);
                return;
            }
            LJI("no plugine invoked, before executeAsync invoked");
            LJFF(companion.getOrNull());
            return;
        }
        LJI("activity is invalid, a-result is false");
        C549160LYx.LIZ(this, false);
    }
}
