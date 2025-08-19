package com.ss.android.ugc.aweme.recuser.core.utils;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserUtilsKt {
    public static final AddMateExtraParams LIZJ(RelationItemViewMobParams relationItemViewMobParams) {
        Intrinsics.checkNotNullParameter(relationItemViewMobParams, "<this>");
        AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
        addMateExtraParams.LIZ = relationItemViewMobParams.LJIIIZ;
        addMateExtraParams.LIZIZ = relationItemViewMobParams.LJIIJ;
        addMateExtraParams.LIZJ = relationItemViewMobParams.LJIILLIIL.invoke().intValue();
        addMateExtraParams.LIZLLL = relationItemViewMobParams.LJIILIIL.invoke().intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rec_add_mate_");
        sb.append(relationItemViewMobParams.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        addMateExtraParams.LJI = strRelease;
        addMateExtraParams.LJIIIIZZ = relationItemViewMobParams.LIZ;
        addMateExtraParams.LJIIIZ = relationItemViewMobParams.LJJII;
        addMateExtraParams.LJIILJJIL = new ALambdaS869S0100000_38(relationItemViewMobParams, 682);
        addMateExtraParams.LJIIJ = relationItemViewMobParams.LIZJ;
        String str = relationItemViewMobParams.LIZLLL;
        if (str == null) {
            str = "";
        }
        addMateExtraParams.LJIILIIL = str;
        addMateExtraParams.LJIJI = relationItemViewMobParams.LJJ;
        return addMateExtraParams;
    }

    public static final <T> void LIZ(MutableLiveData<T> mutableLiveData, T t2) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            mutableLiveData.setValue(t2);
        } else {
            mutableLiveData.postValue(t2);
        }
    }

    public static final Object LIZIZ(RecyclerView.Adapter adapter, Function1 block) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            objCreateFailure = block.invoke(adapter);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec7.co.ut.rec84", "rusaf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
