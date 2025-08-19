package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C0G0D;
import X.C1699130uCy;
import X.C16DV;
import X.C21629519e6;
import X.C408760Ftf;
import X.C775990UPi;
import X.C845003Bt;
import X.C850710XIs;
import X.C860660Xin;
import X.C860990XjK;
import X.C861330Xjs;
import X.C863720Xnj;
import X.C864690XpI;
import X.C864700XpJ;
import X.C865370XqO;
import X.RunnableC866030XrS;
import Y.AObjectS149S0100000_9;
import Y.AObjectS157S0100000_19;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.photoalbum2.GeneralSearchSoAlbumExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBar;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBarItem;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbumProgressBarPresenter extends SearchBasePresenter {
    public C861330Xjs j;
    public SearchProgressBar k;
    public ViewGroup l;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 41));

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS157S0100000_19 f8627m = new AObjectS157S0100000_19(this, 28);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 27);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 28);
    public final C845003Bt p = C845003Bt.a;
    public final AObjectS149S0100000_9 q = new AObjectS149S0100000_9(this, 2);
    public final AObjectS159S0100000_21 r = new AObjectS159S0100000_21(this, 30);
    public final AObjectS159S0100000_21 s = new AObjectS159S0100000_21(this, 29);

    public final boolean c0() {
        Aweme aweme;
        PhotosService photosService = PhotosService.LIZIZ;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        return photosService.needFillProgressBarDirectly(aweme);
    }

    public final C860660Xin d0() {
        return (C860660Xin) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        SearchProgressBar searchProgressBar = this.k;
        if (searchProgressBar != null) {
            searchProgressBar.setVisibility(8);
        }
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        QArchLiveData<C864690XpI> qArchLiveData;
        C864690XpI value;
        C860660Xin c860660XinD0 = d0();
        if (c860660XinD0 != null && (qArchLiveData = c860660XinD0.a) != null && (value = qArchLiveData.getValue()) != null && (!value.LIZIZ)) {
            SearchProgressBar searchProgressBar = this.k;
            if (searchProgressBar != null) {
                int childCount = searchProgressBar.getChildCount();
                for (int i = 1; i < childCount; i++) {
                    SearchProgressBarItem searchProgressBarItemLIZ = searchProgressBar.LIZ(i);
                    if (searchProgressBarItemLIZ != null) {
                        searchProgressBarItemLIZ.LIZIZ(0.0f, false, false);
                    }
                }
                return;
            }
            return;
        }
        SearchProgressBar searchProgressBar2 = this.k;
        if (searchProgressBar2 != null) {
            searchProgressBar2.LIZJ();
        }
    }

    public final void e0() {
        int i;
        QArchLiveData<C864690XpI> qArchLiveData;
        C864690XpI value;
        SearchProgressBar searchProgressBar = this.k;
        if (searchProgressBar != null) {
            C860660Xin c860660XinD0 = d0();
            if (c860660XinD0 != null && (qArchLiveData = c860660XinD0.a) != null && (value = qArchLiveData.getValue()) != null) {
                i = value.LIZJ;
            } else {
                i = 0;
            }
            searchProgressBar.LIZLLL(i, !c0(), !PhotosService.LIZIZ.LJJJ().isSlides(getAweme()));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<PlayerEvent> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        QArchLiveData<C408760Ftf> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        QArchLiveData<Integer> qArchLiveData3;
        QArchLiveData<Integer> qArchLiveData4;
        QArchLiveData<C775990UPi> qArchLiveData5;
        C863720Xnj c863720Xnj;
        super.X();
        SearchCardParams searchCardParams = this.h;
        String str = null;
        if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null) {
                str = searchCardParams2.q;
            }
            if (Intrinsics.areEqual(str, "dual")) {
                return;
            }
        }
        C860660Xin c860660XinD0 = d0();
        if (c860660XinD0 != null && (qArchLiveData5 = c860660XinD0.b) != null) {
            qArchLiveData5.observe(getQContext().lifecycleOwner(), this.f8627m);
        }
        C860660Xin c860660XinD02 = d0();
        if (c860660XinD02 != null && (qArchLiveData4 = c860660XinD02.c) != null) {
            qArchLiveData4.observe(getQContext().lifecycleOwner(), this.n);
        }
        C860660Xin c860660XinD03 = d0();
        if (c860660XinD03 != null && (qArchLiveData3 = c860660XinD03.f) != null) {
            qArchLiveData3.observe(getQContext().lifecycleOwner(), this.o);
        }
        C860660Xin c860660XinD04 = d0();
        if (c860660XinD04 != null && (qArchLiveData2 = c860660XinD04.d) != null) {
            qArchLiveData2.observe(getQContext().lifecycleOwner(), this.p);
        }
        C860660Xin c860660XinD05 = d0();
        if (c860660XinD05 != null && (qArchLiveData = c860660XinD05.e) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), this.q);
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.d) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.r);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.a) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.s);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        List<ImageUrlStruct> list;
        ViewGroup viewGroup;
        HorizontalScrollView horizontalScrollView;
        QArchLiveData<C864690XpI> qArchLiveData;
        C864690XpI value;
        SearchProgressBar searchProgressBar;
        Object layoutParams;
        int size;
        List<ImageUrlStruct> list2;
        Aweme aweme;
        String anchorMessage;
        Intrinsics.checkNotNullParameter(model, "model");
        if (getAweme() == null) {
            return;
        }
        if ((model.V.LIZ() != null && Intrinsics.areEqual(model.q, "dual")) || !C21629519e6.LJJJIL(getAweme())) {
            return;
        }
        Aweme aweme2 = getAweme();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (aweme2 != null) {
            list = aweme2.images;
        } else {
            list = null;
        }
        if (C0G0D.LIZIZ(list).size() <= 1) {
            return;
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            String eventType = searchCardParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            if (!SearchBottomBarStyleAB.LIZ()) {
                if (!C1699130uCy.LJJII(aweme, true)) {
                    C16DV c16dv = C16DV.LIZ;
                    Context context = getQContext().context();
                    c16dv.getClass();
                    if (!C16DV.LJII(context, aweme, eventType) && !C16DV.LJ(getQContext().context(), aweme, true) && !ReadingBarHelper.LIZIZ(aweme, Boolean.TRUE, eventType)) {
                        AnchorInfo anchorInfo = aweme.getAnchorInfo();
                        if (anchorInfo != null) {
                            anchorMessage = anchorInfo.getAnchorMessage();
                        } else {
                            anchorMessage = null;
                        }
                        if (!TextUtils.isEmpty(anchorMessage)) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        if (GeneralSearchSoAlbumExp.LIZIZ(model)) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.w3r);
        } else {
            viewGroup = (ViewGroup) getQuery().find(R.id.s_0_res_0x7f0a7f1d).viewNullable();
        }
        if (viewGroup == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        PhotosProgressService photosProgressService = PhotosProgressService.INSTANCE;
        if (photosProgressService.checkShowNotesDotLineIndicator(getAweme())) {
            ViewGroup viewGroup2 = (ViewGroup) SearchBasePresenter.W(photosProgressService.getNotesPhotosProgressLayout(), getQContext().context());
            this.l = viewGroup2;
            if (viewGroup2 != null) {
                viewGroup.addView(viewGroup2);
                this.j = new C861330Xjs(viewGroup2, new SearchPhotoAlbumProgressBarPresenter$bindDotLineIndicator$1$1(photosProgressService));
            }
            Aweme aweme3 = getAweme();
            if (aweme3 != null) {
                C861330Xjs c861330Xjs = this.j;
                if (c861330Xjs != null) {
                    c861330Xjs.LIZ(aweme3);
                }
                ViewGroup viewGroup3 = this.l;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                }
            }
        } else {
            View viewW = SearchBasePresenter.W(R.layout.__res_0x7f0d3027, getQContext().context());
            if ((viewW instanceof HorizontalScrollView) && (horizontalScrollView = (HorizontalScrollView) viewW) != null) {
                viewGroup.addView(horizontalScrollView);
                SearchProgressBar searchProgressBar2 = (SearchProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalScrollView, R.id.xeg);
                this.k = searchProgressBar2;
                if (searchProgressBar2 != null) {
                    searchProgressBar2.setContainer(horizontalScrollView);
                }
                SearchProgressBar searchProgressBar3 = this.k;
                if (searchProgressBar3 != null) {
                    searchProgressBar3.setProgressBarConfig(new C864700XpJ(R.color.__res_0x7f061887, R.color.__res_0x7f061885, 4));
                }
                SearchProgressBar searchProgressBar4 = this.k;
                if (searchProgressBar4 != null) {
                    Aweme aweme4 = getAweme();
                    if (aweme4 != null && (list2 = aweme4.images) != null) {
                        size = list2.size();
                    } else {
                        size = 0;
                    }
                    searchProgressBar4.d = size;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(searchProgressBar4);
                    TimonTransmit.android_view_View_post(searchProgressBar4, new RunnableC866030XrS(searchProgressBar4, size));
                }
                SearchProgressBar searchProgressBar5 = this.k;
                if (searchProgressBar5 != null) {
                    searchProgressBar5.setVisibility(0);
                }
                if (SearchUiQualityNativeCardExperiment.LIZ()) {
                    SearchProgressBar searchProgressBar6 = this.k;
                    if (searchProgressBar6 != null) {
                        layoutParams = searchProgressBar6.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    }
                    if (marginLayoutParams != null) {
                        marginLayoutParams.bottomMargin = (int) C850710XIs.LIZIZ(8);
                        marginLayoutParams.topMargin = (int) C850710XIs.LIZIZ(8);
                        SearchProgressBar searchProgressBar7 = this.k;
                        if (searchProgressBar7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchProgressBar7, marginLayoutParams);
                        }
                    }
                    SearchProgressBar searchProgressBar8 = this.k;
                    if (searchProgressBar8 != null) {
                        searchProgressBar8.setPadding((int) C850710XIs.LIZIZ(8), 0, (int) C850710XIs.LIZIZ(8), 0);
                    }
                }
                C860660Xin c860660XinD0 = d0();
                if (c860660XinD0 != null && (qArchLiveData = c860660XinD0.a) != null && (value = qArchLiveData.getValue()) != null && (!value.LIZIZ) && (searchProgressBar = this.k) != null) {
                    TimonTransmit.android_view_View_post(searchProgressBar, new Runnable() { // from class: X.0XiW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SearchProgressBar searchProgressBar9;
                            SearchProgressBarItem searchProgressBarItemLIZ;
                            SearchProgressBar searchProgressBar10 = this.a.k;
                            if (searchProgressBar10 != null && searchProgressBar10.getCurrentPosition() == 0 && (searchProgressBar9 = this.a.k) != null && (searchProgressBarItemLIZ = searchProgressBar9.LIZ(0)) != null) {
                                searchProgressBarItemLIZ.LIZIZ(1.0f, false, false);
                            }
                        }
                    });
                }
            }
        }
        viewGroup.setVisibility(0);
    }
}
