package com.ss.android.ugc.aweme.detail.popview;

import X.AbstractC1022380cbR;
import X.C0LMC;
import X.C112J;
import X.C1351240l9r;
import X.C20531615Fn;
import X.C21629519e6;
import X.C856600XcF;
import Y.AConsumerS129S0100000_42;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import io.reactivex.Observable;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuidePopViewAsyncTask extends AbstractC1022380cbR {
    public final String a = "pushGuideMessage";
    public final Bundle b = new Bundle();

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
        C1351240l9r c1351240l9rLIZ = C20531615Fn.LIZ(context);
        if (c1351240l9rLIZ != null && c1351240l9rLIZ.isViewValid() && !zLJIJJLI) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Observable observableLJJJ = IMProxy.get().getInnerPushService().LJJJ();
        if (observableLJJJ != null) {
            observableLJJJ.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 193), 45), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 194), 45));
        }
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        C0LMC c0lmc;
        Aweme aweme;
        C0LMC c0lmc2;
        IFeedViewHolder curViewHolder;
        FeedItemFragmentVM feedVM;
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        Intrinsics.checkNotNullParameter(context, "context");
        HomepageCommonService.LJII().LJIJJLI();
        C1351240l9r c1351240l9rLIZ = C20531615Fn.LIZ(context);
        if (c1351240l9rLIZ != null) {
            c1351240l9rLIZ.isViewValid();
            IMProxy.get().getFeedPushGuideService().LIZLLL();
            C1351240l9r c1351240l9rLIZ2 = C20531615Fn.LIZ(context);
            if (c1351240l9rLIZ2 != null && (c0lmc2 = c1351240l9rLIZ2.u) != null && (curViewHolder = c0lmc2.getCurViewHolder()) != null && (feedVM = curViewHolder.getFeedVM()) != null && (qLiveData = feedVM.H0) != null && (value = qLiveData.getValue()) != null) {
                value.LJJJJL();
            }
            C1351240l9r c1351240l9rLIZ3 = C20531615Fn.LIZ(context);
            if (c1351240l9rLIZ3 != null && (c0lmc = c1351240l9rLIZ3.u) != null && (aweme = c0lmc.getAweme()) != null && !Intrinsics.areEqual(c0lmc.getEventType(), "message") && C21629519e6.LJJJJLL(aweme)) {
                PrivacyPermissionService.LIZIZ.LIZ(aweme);
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        PushGuideMessage pushGuideMessage;
        ImHintDialogFragment imHintDialogFragmentLJJIIJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C1351240l9r c1351240l9rLIZ = C20531615Fn.LIZ(context);
        if (c1351240l9rLIZ != null) {
            Serializable serializable = this.b.getSerializable(this.a);
            if (serializable instanceof PushGuideMessage) {
                pushGuideMessage = (PushGuideMessage) serializable;
            } else {
                pushGuideMessage = null;
            }
            IMProxy.get().getFeedPushGuideService().LJIIIIZZ();
            if (pushGuideMessage != null && (imHintDialogFragmentLJJIIJ = IMProxy.get().getInnerPushService().LJJIIJ(c1351240l9rLIZ, pushGuideMessage)) != null) {
                imHintDialogFragmentLJJIIJ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0XVc
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_CREATE) {
                            onCreate();
                        } else if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                    public final void onCreate() {
                        wrapper.LJ();
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        wrapper.LIZIZ();
                    }
                });
            }
        }
    }
}
