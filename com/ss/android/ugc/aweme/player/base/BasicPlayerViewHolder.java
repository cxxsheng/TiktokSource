package com.ss.android.ugc.aweme.player.base;

import X.C02Q0;
import X.C1025120cfr;
import X.C1318760kJT;
import X.C1655810t56;
import X.C1669240tQl;
import X.C1690660tzJ;
import X.C20279914Gs;
import X.C21629419e5;
import X.InterfaceC1652660t01;
import X.InterfaceC2238708j8;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BasicPlayerViewHolder extends BaseFeedVideoViewHolder {
    public final VideoViewHolderProducerParams q;
    public Aweme r;
    public FeedItemFragmentVM s;

    /* renamed from: t, reason: collision with root package name */
    public C1655810t56 f11602t;
    public Aweme u;
    public final LegacyParams v;
    public final VideoItemParams w;
    public final C20279914Gs x;
    public final List<InterfaceC1652660t01> y;

    public void LJJIIJZLJL() {
    }

    public void LJJIIZI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean stopSamplePlayProgressWhenPlayCompleted() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final List<InterfaceC1652660t01> LJIJJLI() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final C1655810t56 getFeedFamiliarVM() {
        return this.f11602t;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final FeedItemFragmentVM getFeedVM() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final VideoItemParams getVideoItemParams() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final String LJIILJJIL() {
        return this.q.LJIIIIZZ;
    }

    public IFeedPlayerView getFeedPlayerView() {
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        Aweme aweme = this.r;
        if (aweme != null) {
            return aweme.getAwemeType();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.q.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public Aweme getWrappedOriginalAweme() {
        Iterator<InterfaceC1652660t01> it = this.y.iterator();
        while (it.hasNext()) {
            Aweme awemeLJIJI = it.next().LJIJI();
            if (awemeLJIJI != null) {
                return awemeLJIJI;
            }
        }
        return getOriginalAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onInstantiateItem() {
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onInstantiateItem();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LIZJ();
        }
        super.unBind();
        LJJIIZI();
    }

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> doAdaptation;
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
            doAdaptation.postValue(1);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.q5) != null) {
            qLiveData.setValue(1);
        }
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LJIJ(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void tryStopAnimationWhenScrollStart() {
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        MutableLiveData<Boolean> mutableLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.Q5) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.z5) != null) {
            qLiveData2.postValue(1);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.s;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.B5) != null) {
            qLiveData.postValue(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        super.onDestroyView();
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onDestroy();
        }
        this.v.LIZ();
        LJJIIZI();
        if (this.q.LJ.getActivity() != null) {
            FragmentManager childFragmentManager = this.q.LJ.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        QLiveData<String> qLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        QLiveData<Boolean> qLiveData2;
        super.onViewHolderUnSelected();
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onViewHolderUnSelected();
        }
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.b) != null) {
            qLiveData2.setValue(Boolean.FALSE);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.C3) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.s;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.s5) != null) {
            qLiveData.postValue("view_holder_unselected");
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setEnterMethodValue(String enterMethodValue) {
        Intrinsics.checkNotNullParameter(enterMethodValue, "enterMethodValue");
        this.d = enterMethodValue;
        VideoItemParams videoItemParams = this.w;
        if (videoItemParams != null) {
            videoItemParams.LJJZZIII(enterMethodValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedViewHolder getViewHolderByAwemeId(String str) {
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            IFeedViewHolder viewHolderByAwemeId = ((InterfaceC1652660t01) it.next()).getViewHolderByAwemeId(str);
            if (viewHolderByAwemeId != null) {
                return viewHolderByAwemeId;
            }
        }
        return IFeedViewHolder.CC.$default$getViewHolderByAwemeId(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        QArchLiveData<C1690660tzJ> qArchLiveData;
        QLiveData<C1690660tzJ> qLiveData;
        IFeedViewHolder.CC.$default$handlePauseP(this, c1690660tzJ);
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.L4) != null) {
            qLiveData.postValue(c1690660tzJ);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.M4) != null) {
            qArchLiveData.setValue(c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        QArchLiveData<C1690660tzJ> qArchLiveData;
        QLiveData<C1690660tzJ> qLiveData;
        IFeedViewHolder.CC.$default$handleResumeP(this, c1690660tzJ);
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.K4) != null) {
            qLiveData.postValue(c1690660tzJ);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.N4) != null) {
            qArchLiveData.setValue(c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder
    public final void LJIIL(boolean z) {
        QLiveData<Boolean> qLiveData;
        Iterator<InterfaceC1652660t01> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(z);
        }
        C1655810t56 c1655810t56 = this.f11602t;
        if (c1655810t56 != null && (qLiveData = c1655810t56.f3556m) != null) {
            qLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final <T extends InterfaceC1652660t01> InterfaceC1652660t01 LJIIZILJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            InterfaceC1652660t01 interfaceC1652660t01 = (InterfaceC1652660t01) it.next();
            if (Intrinsics.areEqual(interfaceC1652660t01.getClass(), clazz)) {
                return interfaceC1652660t01;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        QLiveData<Integer> qLiveData;
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onHolderPause(i);
        }
        if (i == 6) {
            return;
        }
        postEvent(44);
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        QLiveData<Integer> qLiveData;
        Iterator<InterfaceC1652660t01> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().onHolderResume(i);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.e) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        QArchLiveData<Boolean> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        super.onViewHolderSelected(i);
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onViewHolderSelected(i);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.C3) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void postEvent(Object obj) {
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.q.LIZJ;
        if (this.r != null) {
            if (obj instanceof Integer) {
                interfaceC2238708j8.onInternalEvent(new C21629419e5(((Number) obj).intValue(), this.r));
            } else {
                if (!(obj instanceof C21629419e5)) {
                    return;
                }
                interfaceC2238708j8.onInternalEvent(obj);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void tryStartAnimationWhenScrolledIdle(int i) {
        int iLJIJ;
        QLiveData<Integer> qLiveData;
        QLiveData<Pair<Integer, Integer>> qLiveData2;
        VideoItemParams videoItemParams = this.w;
        if (videoItemParams != null) {
            iLJIJ = videoItemParams.LJIJ();
        } else {
            iLJIJ = 0;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.s;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.N5) != null) {
            qLiveData2.setValue(TuplesKt.to(Integer.valueOf(iLJIJ), Integer.valueOf(i)));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.A5) != null) {
            qLiveData.postValue(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bind(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r9 = this;
            super.bind(r10)
            r2 = 0
            if (r10 == 0) goto L5d
            java.util.List<X.0t01> r0 = r9.y
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        Le:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r1 = r3.next()
            X.0t01 r1 = (X.InterfaceC1652660t01) r1
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r9.w
            if (r0 == 0) goto L29
            int r0 = r0.LJIJ()
        L22:
            boolean r0 = r1.LJIIIZ(r0, r10)
            if (r0 == 0) goto Le
            return
        L29:
            r0 = 0
            goto L22
        L2b:
            r3 = 0
            if (r10 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getForwardItem()
            if (r0 == 0) goto L5d
            X.1BKR r0 = X.C1BKR.LIZIZ
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "chat"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r9.q
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r0.LJI
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto L50
            java.lang.String r3 = r0.getOperatorClzName()
        L50:
            java.lang.String r0 = "ExtDetailChatOperator"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getForwardItem()
            goto L5e
        L5d:
            r0 = r10
        L5e:
            r9.r = r0
            r9.u = r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r9.w
            if (r1 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.getWrappedOriginalAweme()
            r1.LLIFFJFJJ(r0)
        L6d:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r9.w
            if (r0 == 0) goto L74
            r0.LJJLIIIJJI(r10)
        L74:
            com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r0 = r9.getFeedPlayerView()
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r9.w
            if (r1 == 0) goto L8b
            com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r0 = r9.getFeedPlayerView()
            if (r0 == 0) goto L88
            int r2 = r0.getContentType()
        L88:
            r1.LJJLIIJ(r2)
        L8b:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r9.w
            if (r1 == 0) goto L96
            int r0 = r9.getViewHolderType()
            r1.LLI(r0)
        L96:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r9.w
            if (r1 == 0) goto L9e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.u
            r1.forwardOriginAweme = r0
        L9e:
            X.14Gs r1 = r9.x
            r0 = -1
            r1.LIZIZ = r0
            r1.LIZ = r0
            com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r0 = r9.getFeedPlayerView()
            if (r0 == 0) goto Lcd
            android.view.View r4 = r0.getVideoView()
            if (r4 == 0) goto Lcd
            X.14Gs r1 = r9.x
            android.content.Context r2 = r9.getContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r9.r
            r5 = 0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r9.w
            int r6 = com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.LJJJZ(r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r9.w
            int r7 = com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.LJJLIIIIJ(r0)
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r9.q
            java.lang.String r8 = r0.LJIIIIZZ
            r1.LJIJJ(r2, r3, r4, r5, r6, r7, r8)
        Lcd:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r9.s
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r1 = r0.H0
            if (r1 == 0) goto Lda
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r9.w
            r1.setValue(r0)
        Lda:
            r9.LJJIIJZLJL()
            java.util.List<X.0t01> r0 = r9.y
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        Le5:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lf5
            java.lang.Object r0 = r1.next()
            X.0t01 r0 = (X.InterfaceC1652660t01) r0
            r0.LJFF(r9)
            goto Le5
        Lf5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.base.BasicPlayerViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        this.u = aweme;
        VideoItemParams videoItemParams = this.w;
        if (videoItemParams != null) {
            videoItemParams.selectPosition = i;
            videoItemParams.LJJZ(i);
        }
        VideoItemParams videoItemParams2 = this.w;
        if (videoItemParams2 != null) {
            videoItemParams2.feedItemFragment = this.c;
        }
        C1025120cfr c1025120cfr = this.c;
        if (c1025120cfr != null && c1025120cfr.getActivity() != null && c1025120cfr.isAdded()) {
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory());
            this.s = (FeedItemFragmentVM) viewModelProviderOf.get(FeedItemFragmentVM.class);
            this.f11602t = (C1655810t56) viewModelProviderOf.get(C1655810t56.class);
        }
        if (this.s == null) {
            return;
        }
        super.bind(aweme, i);
        bind(aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicPlayerViewHolder(VideoViewHolderProducerParams params, ArrayList mBuildSubModuleListeners, DefaultFeedPlayerAbilityProvider mFeedPlayerAbilityProvider) {
        super(params, mBuildSubModuleListeners, mFeedPlayerAbilityProvider);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mBuildSubModuleListeners, "mBuildSubModuleListeners");
        Intrinsics.checkNotNullParameter(mFeedPlayerAbilityProvider, "mFeedPlayerAbilityProvider");
        this.q = params;
        LegacyParams legacyParams = new LegacyParams();
        this.v = legacyParams;
        C20279914Gs c20279914Gs = new C20279914Gs();
        this.x = c20279914Gs;
        this.y = new ArrayList();
        legacyParams.setIHandlePlay(params.LJII);
        legacyParams.setLongPressLayoutTouchListener(params.LJFF);
        VideoItemParams videoItemParamsLJJLI = VideoItemParams.LJJLI(params.LJI, params.LJ, this.d);
        this.w = videoItemParamsLJJLI;
        this.c = new C1025120cfr();
        FragmentManager childFragmentManager = params.LJ.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (C02Q0.LIZ(childFragmentManager)) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this.c, "BasicFamiliarViewHolder");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(this.c, "BasicFamiliarViewHolder");
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        this.a = C1318760kJT.Yk1(C1669240tQl.LIZ(params.LJ, this), params.LJ);
        videoItemParamsLJJLI.mFeedAllScreenHelper = c20279914Gs;
        videoItemParamsLJJLI.mBaseFeedPlayerView = LJIILIIL();
        videoItemParamsLJJLI.LJLJI(getFeedPlayerAbility());
        videoItemParamsLJJLI.mOnInternalEventListener = params.LIZJ;
        videoItemParamsLJJLI.mFeedContext = params.LIZLLL;
        videoItemParamsLJJLI.mDataCenter = this.a;
        videoItemParamsLJJLI.LJZL(params.LJIIJJI.LIZJ);
        videoItemParamsLJJLI.LL(params.LJIIJJI.LIZIZ);
    }
}
