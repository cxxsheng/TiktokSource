package com.ss.android.ugc.aweme.payment.adcharge;

import X.C039G;
import X.C0O4K;
import X.C1690660tzJ;
import X.C1691100u01;
import X.C1693080u3D;
import X.C1695330u6q;
import X.C1695390u6w;
import X.C21629419e5;
import X.InterfaceC1659530tB6;
import X.InterfaceC1684530tpQ;
import X.InterfaceC1685090tqK;
import X.InterfaceC983603mB;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.UnStickyLifecycle;
import com.ss.android.ugc.aweme.feed.plato.core.components.FeedState;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LVideoADChargeFeedComponent implements IFeedComponent {
    public final InterfaceC1659530tB6 a;
    public final Lazy b;
    public InterfaceC1684530tpQ c;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJLILLLLZI(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    @UnStickyLifecycle
    public final void YE() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void afterSaveInstanceState(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void ce(IFeedViewHolder iFeedViewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    @UnStickyLifecycle
    public final boolean checkCanPlay(Aweme aweme, int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final boolean disableExpandSeekbarArea() {
        return false;
    }

    @Override // X.C0O4J
    public final Collection<C0O4K<FeedState>> getComponentMessages() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    @UnStickyLifecycle
    public final void handleSingleClick() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    @UnStickyLifecycle
    public final boolean ignorePageSelectedForPlayer() {
        return false;
    }

    @Override // X.C0O4J
    public final String key() {
        return "LVideoADChargeFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onActivityCreated(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment fragment) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onContentPrepared() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDetach() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onLoadError(Throwable th) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewStateRestored(Bundle bundle) {
    }

    @Override // X.InterfaceC320060CZt
    public final Map<String, Integer> priority() {
        return null;
    }

    @Override // X.C0O4J
    public final void setParent(InterfaceC983603mB<FeedState> group) {
        Intrinsics.checkNotNullParameter(group, "group");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void showLoadMoreError(Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Aweme currentItem;
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.c;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        PaymentStatusMonitorHelper paymentStatusMonitorHelperLJIIL = null;
        this.c = null;
        Aweme currentItem2 = this.a.feedDataContext().getCurrentItem();
        if (currentItem2 != null && C1693080u3D.LJIIJ(currentItem2) && (currentItem = this.a.feedDataContext().getCurrentItem()) != null) {
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                C1695330u6q c1695330u6qLIZIZ = C1695390u6w.LIZIZ(currentItem);
                String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
                paymentStatusMonitorHelperLJIIL = iPaymentServiceLJIILJJIL.LJIIL((Activity) this.b.getValue(), c1695330u6qLIZIZ, paymentEntranceKey, C1691100u01.LIZ(this.a.feedDataContext().getCurrentItem(), this.a.getFeedParamP().getEventType(), this.a.getFeedParamP().getPreviousPage(), this.a.getFeedParamP().getFromGroupId(), null, false));
            }
            this.c = paymentStatusMonitorHelperLJIIL;
            if (paymentStatusMonitorHelperLJIIL != null) {
                paymentStatusMonitorHelperLJIIL.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean handleVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    @UnStickyLifecycle
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    public LVideoADChargeFeedComponent(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 367));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String contentId = String.valueOf(aweme.getAid());
        String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null && (interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(contentId, String.valueOf(paymentEntranceKey))) != null && interfaceC1685090tqKLJI.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    @UnStickyLifecycle
    public final boolean WI(MotionEvent preUpEvent, MotionEvent curDownEvent) {
        Intrinsics.checkNotNullParameter(preUpEvent, "preUpEvent");
        Intrinsics.checkNotNullParameter(curDownEvent, "curDownEvent");
        return false;
    }

    @Override // X.C0O4J
    public final /* bridge */ /* synthetic */ void run(int i, FeedState feedState, Bundle bundle, C039G c039g, boolean z) {
    }
}
