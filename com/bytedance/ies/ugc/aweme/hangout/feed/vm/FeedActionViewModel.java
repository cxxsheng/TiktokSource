package com.bytedance.ies.ugc.aweme.hangout.feed.vm;

import X.C1334770kjI;
import X.C14MK;
import X.InterfaceC20292814Lr;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.FeedDislikeParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedActionViewModel extends C1334770kjI {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS338S0000000_40.get$arr$(60));

    public FeedActionViewModel() {
        new QArchLiveData();
    }

    public static void Zk1(FeedDislikeParam feedDislikeParam) {
        EventBusWrapper.post(new DeleteAwemeEvent(feedDislikeParam.LIZIZ, feedDislikeParam.LIZ.LIZIZ, "DislikeAction"));
    }

    public final void al1(Context context, FeedDislikeParam param) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedScene feedScene = param.LIZ;
        Aweme aweme = param.LIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C14MK.LIZIZ(eventMapBuilderNewBuilder, feedScene, aweme);
        eventMapBuilderNewBuilder.appendParam("dislike_type", param.LIZJ.getLabel());
        eventMapBuilderNewBuilder.appendParam("enter_method", param.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobDislike", "(Lcom/bytedance/ies/ugc/aweme/hangout/feed/api/FeedDislikeParam;)V", "0");
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11134a).show();
            Zk1(param);
        } else {
            Disposable disposableSubscribe = ((InterfaceC20292814Lr) this.b.getValue()).LIZ(param).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(context, this, param, 1), 14), new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(context, this, param, 2), 14));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            Yk1(disposableSubscribe);
        }
    }
}
