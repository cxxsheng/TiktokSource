package com.ss.android.ugc.aweme.friend_video_share.feed;

import X.C1140340ffh;
import X.C995503o6;
import Y.AConsumerS100S0100000_13;
import Y.AObserverS255S0100000_25;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.friend_video_share.vm.FriendVideoShareVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FriendVideoShareDetailFeedBottomPresenter extends DetailFeedQPresenter<FriendVideoShareFeedParams> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendVideoShareDetailFeedBottomPresenter(IDetailFeedContext<FriendVideoShareFeedParams> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        QLiveData<C1140340ffh> qLiveData;
        Observable<Unit> observableThrottleClick;
        super.onFirstBind(qModel);
        View viewViewNullable = getQuery().find(R.id.jle).viewNullable();
        if (viewViewNullable != null && (observableThrottleClick = ViewKt.throttleClick(viewViewNullable, 1500L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 176), 33));
        }
        FragmentActivity activity = getDetailFeedContext().getActivity();
        FriendVideoShareVM friendVideoShareVMLIZ = C995503o6.LIZ(activity);
        if (friendVideoShareVMLIZ != null && (qLiveData = friendVideoShareVMLIZ.a) != null) {
            qLiveData.observe(activity, new AObserverS255S0100000_25(this, 2), true);
        }
    }
}
