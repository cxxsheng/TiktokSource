package com.ss.android.ugc.aweme.socialnotice.network;

import X.C158T;
import X.C2242301Cin;
import Y.AConsumerS135S0100000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DanmakuInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MineDanmakuDeleteWorker {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        DanmakuInfo danmakuInfoLJIILLIIL;
        String danmakuId;
        Observable<BaseResponse> observableError;
        if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && (danmakuInfoLJIILLIIL = c2242301Cin.LJIILLIIL()) != null && (danmakuId = danmakuInfoLJIILLIIL.getDanmakuId()) != null && danmakuId.length() != 0) {
            try {
                observableError = C158T.b.deleteMineDanmaku(danmakuId, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.api.not4", "delmin1dan", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                observableError = Observable.error(e);
            }
            observableError.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(154), 93), new AConsumerS135S0100000_48(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.network.MineDanmakuDeleteWorker$delete$disposable$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable throwable = th;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteMineDanmaku error, ");
                    sb.append(throwable.getMessage());
                    CrashlyticsWrapper.log(4, "NotificationAdapterV2", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 93));
        }
    }
}
