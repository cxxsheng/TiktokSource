package com.ss.android.ugc.aweme.minilunaplayer.views;

import O.O;
import X.C807740Vfd;
import android.content.Context;
import android.widget.Toast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes24.dex */
public final class CollectionToastManager {
    public static final Lazy<CollectionToastManager> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(425));

    public static void LIZ() {
        Object objCreateFailure;
        String strC = O.C("COLLECTION_TOAST_COUNT ", AccountProxyService.userService().getCurSecUserId());
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL(strC, 0)).intValue();
        if (iIntValue >= C807740Vfd.LIZ().LJIIIZ()) {
            return;
        }
        Toast toast = DuxToast.lastShownToast.get();
        if (toast != null) {
            toast.cancel();
        }
        try {
            objCreateFailure = applicationContext.getResources().getString(R.string.__res_0x7f115bfe);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min7.vie3.col44", "ssutoa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str != null) {
            DuxToast.showText(applicationContext, str);
            Lazy lazy2 = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(Integer.valueOf(iIntValue + 1), strC);
        }
    }
}
