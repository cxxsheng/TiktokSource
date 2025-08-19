package com.ss.android.ugc.aweme.share_fission.feed.quick.root.bottom_share_button;

import X.C1141390fhO;
import X.C1141540fhd;
import X.C992003nX;
import X.C992703ne;
import Y.AConsumerS89S0100000_1;
import Y.AObserverS235S0100000_1;
import android.view.View;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class BottomShareButtonPresenter extends QPresenter {
    public View a;
    public DuxImageView b;
    public DuxTextView c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        QLiveData<Boolean> qLiveData;
        QLiveData<C1141390fhO> qLiveData2;
        Observable<Unit> observableThrottleClick;
        this.a = getQuery().find(R.id.x22).viewNullable();
        this.b = (DuxImageView) getQuery().find(R.id.x23).viewNullable();
        this.c = (DuxTextView) getQuery().find(R.id.x24).viewNullable();
        C992703ne c992703ne = ShareFissionFeedVM.s;
        View view = this.a;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.a;
        if (view2 != null && (observableThrottleClick = ViewKt.throttleClick(view2, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(qModel, 271), 22), new AConsumerS89S0100000_1((AnonymousClass2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.share_fission.feed.quick.root.bottom_share_button.BottomShareButtonPresenter.onBind.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("button click err, t=");
                    sb.append(th);
                    ALog.e("BottomShareButtonPresenter", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 22));
        }
        if ((qModel instanceof C992003nX) && (c992003nX = (C992003nX) qModel) != null) {
            ShareFissionFeedVM shareFissionFeedVMLIZ = c992003nX.LIZ();
            if (shareFissionFeedVMLIZ != null && (qLiveData2 = shareFissionFeedVMLIZ.f) != null) {
                qLiveData2.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 39), true);
            }
            ShareFissionFeedVM shareFissionFeedVMLIZ2 = c992003nX.LIZ();
            if (shareFissionFeedVMLIZ2 != null && (qLiveData = shareFissionFeedVMLIZ2.f12340m) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 40), false);
            }
        }
        C1141540fhd.LIZIZ();
    }
}
