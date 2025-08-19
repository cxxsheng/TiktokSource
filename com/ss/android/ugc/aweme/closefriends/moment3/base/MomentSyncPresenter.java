package com.ss.android.ugc.aweme.closefriends.moment3.base;

import X.C1025120cfr;
import X.C1400610mRU;
import X.C1401770mTM;
import X.C1402430mUQ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class MomentSyncPresenter extends QPresenter implements QIMust {
    public boolean c;
    public Context e;
    public View f;
    public Fragment g;
    public VideoItemParams h;
    public FeedItemFragmentVM i;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8926m;
    public final C1400610mRU a = new C1400610mRU();
    public CompositeDisposable b = new CompositeDisposable();
    public VideoItemParams d = new VideoItemParams();
    public String j = "";
    public String k = "";

    public void U(C1025120cfr itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
    }

    public boolean V() {
        return this instanceof C1401770mTM;
    }

    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public void mustBind(QModel qModel, QUIManager qUIManager) {
    }

    public void mustUnbind() {
    }

    public void unBind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        unBind();
        this.b.dispose();
        this.b.clear();
        this.b = new CompositeDisposable();
    }

    public final void X(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ThreadUtilsKt.runOnMainThread(new ALambdaS529S0200000_4(this, (MomentSyncPresenter) block, (Function0<Unit>) 18));
    }

    public void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (hasBind()) {
            unBind();
        }
    }

    public MomentSyncPresenter(int i) {
    }

    public final C1402430mUQ W(Aweme aweme) {
        C1402430mUQ c1402430mUQ = this.a.LJFF;
        if (c1402430mUQ == null) {
            c1402430mUQ = new C1402430mUQ();
            if (aweme == null) {
                aweme = this.l;
            }
            c1402430mUQ.LIZ = aweme;
            this.a.LJFF = c1402430mUQ;
        }
        return c1402430mUQ;
    }

    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
    }

    public void T(VideoItemParams videoItemParams) {
        String eventType;
        Aweme aweme;
        FeedParam feedParamLJJ;
        String previousPage;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.g = videoItemParams.fragment;
        VideoItemParams videoItemParams2 = this.h;
        String str = "";
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        this.j = eventType;
        VideoItemParams videoItemParams3 = this.h;
        if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null && (previousPage = feedParamLJJ.getPreviousPage()) != null) {
            str = previousPage;
        }
        this.k = str;
        VideoItemParams videoItemParams4 = this.h;
        if (videoItemParams4 != null) {
            aweme = videoItemParams4.getAweme();
        } else {
            aweme = null;
        }
        this.l = aweme;
        this.a.LIZ(videoItemParams, false);
    }

    public final void Y(int i) {
        String string = getQContext().context().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DuxToast.showText(getQContext().context(), string, 17, 0, 0, -1, 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.d = videoItemParams;
            C1025120cfr c1025120cfr2 = videoItemParams.feedItemFragment;
            if (c1025120cfr2 != null && c1025120cfr2.getActivity() != null) {
                this.h = videoItemParams;
                if (V()) {
                    EventBusWrapper.register(this);
                }
                this.e = getQContext().context();
                this.f = getView();
                T(videoItemParams);
                if (!this.f8926m) {
                    this.f8926m = true;
                    initView(getView());
                    VideoItemParams videoItemParams2 = this.h;
                    if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && c1025120cfr.isAdded() && c1025120cfr.getActivity() != null) {
                        U(c1025120cfr);
                    }
                }
                bind(videoItemParams);
                if (!this.c) {
                    this.c = true;
                    C1025120cfr c1025120cfr3 = this.d.feedItemFragment;
                    if (c1025120cfr3 == null) {
                        return;
                    }
                    observeVM(c1025120cfr3);
                }
            }
        }
    }
}
