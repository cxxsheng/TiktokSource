package com.ss.android.ugc.aweme.feed.quick.presenter.chapter;

import X.C097B;
import X.C0CVR;
import X.C1051150dLq;
import X.C10W6;
import X.C1200960hFT;
import X.C1201090hFg;
import X.C1240920iHv;
import X.C1670090tS8;
import X.C1679790thm;
import X.C19U2;
import X.C1IUN;
import X.C2082707z4;
import X.C21588119Tw;
import X.C792950Uws;
import X.C809660Vij;
import X.C810870Vkg;
import X.C818150VwQ;
import X.InterfaceC1051180dLt;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209508eQ;
import X.InterfaceC818090VwK;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.denoise.FeedDenoiseCocreatorUIOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.disposables.Disposable;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedChapterTagPresenter extends C818150VwQ implements InterfaceC1051180dLt {
    public ValueAnimator a;
    public ValueAnimator b;
    public LinearLayout c;
    public FeedItemFragmentVM d;
    public boolean f;
    public C1679790thm g;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(433));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 345));

    @Override // X.InterfaceC1051180dLt
    public final Function1<Boolean, Unit> LJJJJL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C1051150dLq, Unit> LLFZ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLIIZ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLJIL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C0CVR, Unit> LLLLJ() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLLZZIL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> LLZL() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function0<Unit> f() {
        return null;
    }

    @Override // X.InterfaceC1051180dLt
    public final Function1<C2082707z4, Unit> LL() {
        return new ALambdaS908S0100000_24(this, 472);
    }

    public final void U() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.b;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<Boolean> qLiveData;
        super.onUnBind();
        U();
        FeedItemFragmentVM feedItemFragmentVM = this.d;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.removeObserver((Observer) this.h.getValue());
        }
        this.f = false;
        this.g = null;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.d = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            C792950Uws.LIZIZ(qLiveData, fragment, getComponentContext(), (Observer) this.h.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE) {
            InterfaceC818090VwK componentContext = getComponentContext();
            if (componentContext != null && (view = componentContext.getView()) != null) {
                C810870Vkg.LIZIZ(view);
            } else {
                C1240920iHv.LIZJ("FeedChapterTagPresenter view is null", null);
            }
        }
    }

    public final void T(DuxTextView duxTextView) {
        Set<String> set = C097B.LIZ;
        String eventType = this.videoItemParams.getEventType();
        if (((Number) FeedDenoiseCocreatorUIOpt.LIZ.getValue()).intValue() == 1 && CollectionsKt___CollectionsKt.contains(C097B.LIZ, eventType)) {
            Aweme aweme = this.videoItemParams.getAweme();
            String eventType2 = this.videoItemParams.getEventType();
            if (aweme != null && C809660Vij.LIZ(aweme, eventType2) == 0) {
                if (CoCreatorUtils.LIZLLL(aweme) <= 0 && !C10W6.LJJ(aweme.getAuthorUid())) {
                    return;
                }
                duxTextView.getPaint().setFakeBoldText(true);
                duxTextView.setTextSize(1, C1670090tS8.LIZLLL(12));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0258 A[ADDED_TO_REGION] */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r19) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.chapter.FeedChapterTagPresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void V(String str, boolean z) {
        String from;
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        OnShowHeightChangeListener onShowHeightChangeListener;
        InterfaceC2209508eQ onCommentTransYStartListener;
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        Function2 aLambdaS970S0100000_33;
        IFeedViewHolder currentViewHolderP;
        FeedParam feedParamLJJ;
        SearchExtraStruct searchExtraStruct;
        C1IUN c1iun = C1IUN.LIZJ;
        if (c1iun.G(this.videoItemParams.getAweme()) && c1iun.d(this.videoItemParams.getEventType())) {
            String strLLJJIJIL = c1iun.LLJJIJIL();
            if (Intrinsics.areEqual(strLLJJIJIL, "panel_ai")) {
                c1iun.LLIIJLIL(getQContext().activity(), this.videoItemParams, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_inner_chapter"), TuplesKt.to("content_type", "chapter")));
                c1iun.H(this.videoItemParams);
                return;
            }
            Intrinsics.areEqual(strLLJJIJIL, "panel_search");
        }
        String str2 = "";
        InterfaceC1058140dX7 onPanelTransYStartListener = null;
        if (c1iun.d(this.videoItemParams.getEventType()) && (searchExtraStruct = this.videoItemParams.getAweme().getSearchExtraStruct()) != null && searchExtraStruct.getGeneralAbstract() != null) {
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            VideoItemParams videoItemParams = this.videoItemParams;
            String eventType = videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            if (z) {
                str2 = "ai_video_abstract_icon_outer";
            }
            c1iun.LLLIIL(new C1200960hFT(fragmentActivityActivity, videoItemParams, new C1201090hFg(eventType, str2), null, null, null, 1004));
            return;
        }
        Aweme aweme = this.videoItemParams.getAweme();
        VideoItemParams videoItemParams2 = this.videoItemParams;
        Disposable disposable = ChapterUtil.LIZ;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            from = feedParamLJJ.getFrom();
        } else {
            from = null;
        }
        ChapterUtil.LIZJ(aweme, from);
        videoItemParams2.LJJLIIIJJI(aweme);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class);
        } else {
            contentConsumptionViewHolderDelegate = null;
        }
        FragmentActivity fragmentActivityActivity2 = getQContext().activity();
        C19U2 c19u2 = ChapterListDialogFragment.Companion;
        FragmentManager supportFragmentManager = fragmentActivityActivity2.getSupportFragmentManager();
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (contentConsumptionViewHolderDelegate != null) {
            onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(148));
            onCommentTransYStartListener = contentConsumptionViewHolderDelegate.getOnCommentTransYStartListener(null);
            onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(149));
            onPanelTransYStartListener = contentConsumptionViewHolderDelegate.getOnPanelTransYStartListener(null);
        } else {
            onShowHeightChangeListener = null;
            onCommentTransYStartListener = null;
            onPanelHeightChangeListener = null;
        }
        if (str != null) {
            str2 = str;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            aLambdaS970S0100000_33 = new ALambdaS961S0100000_24(contentConsumptionViewHolderDelegate, 57);
        } else {
            aLambdaS970S0100000_33 = new ALambdaS970S0100000_33(this, 37);
        }
        C21588119Tw c21588119Tw = new C21588119Tw(0, null, aLambdaS970S0100000_33, 0, false, str2, new ALambdaS908S0100000_24(this, 473), 111);
        c19u2.getClass();
        C19U2.LIZ(supportFragmentManager, c21588119Tw, videoItemParams3, onShowHeightChangeListener, onCommentTransYStartListener, onPanelHeightChangeListener, onPanelTransYStartListener);
    }
}
