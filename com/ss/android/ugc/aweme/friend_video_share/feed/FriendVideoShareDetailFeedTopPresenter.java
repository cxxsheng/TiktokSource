package com.ss.android.ugc.aweme.friend_video_share.feed;

import Y.AConsumerS100S0100000_13;
import android.view.View;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FriendVideoShareDetailFeedTopPresenter extends DetailFeedQPresenter<FriendVideoShareFeedParams> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendVideoShareDetailFeedTopPresenter(IDetailFeedContext<FriendVideoShareFeedParams> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        Observable<Unit> observableThrottleClick;
        super.onFirstBind(qModel);
        View viewViewNullable = getQuery().find(R.id.jla).viewNullable();
        if (viewViewNullable != null && (observableThrottleClick = ViewKt.throttleClick(viewViewNullable, 1500L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 177), 34));
        }
    }
}
