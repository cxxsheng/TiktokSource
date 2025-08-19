package com.ss.android.ugc.aweme.base.module.photodetail.inphoto;

import X.AbstractC1071590dso;
import X.C1079290e5E;
import X.C1098904Bk;
import X.C21620319cc;
import X.C2173508Ws;
import X.InterfaceC1064490dhM;
import X.InterfaceC1074520dxX;
import X.InterfaceC2206021BFl;
import Y.ACListenerS37S0200000_24;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public class PhotoRelatedSearchBarPresenter extends AbstractC1071590dso implements InterfaceC2206021BFl, OnBreakPointChangeListener {
    public DuxImageView i;
    public DuxTextView j;
    public DuxImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxImageView f8635m;
    public final Lazy n;
    public final InterfaceC1074520dxX o;
    public Observer<BreakPointUpdate> p;
    public SuggestWord q;
    public SuggestOneWord r;

    @Override // X.InterfaceC2206021BFl
    public final View LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC2206021BFl
    public final float LJIIL() {
        return 0.0f;
    }

    public void LJJJJ(boolean z, boolean z2, boolean z3) {
        throw null;
    }

    @Override // X.InterfaceC2206021BFl
    public final void onHidden() {
    }

    @Override // X.InterfaceC2206021BFl
    public final View LJI() {
        return LJJIFFI();
    }

    @Override // X.InterfaceC2206021BFl
    public final Object LJIIZILJ() {
        return LJJJI().getAid();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.o.cancel();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.p;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
    }

    @Override // X.InterfaceC2206021BFl
    public final String getGroupId() {
        return String.valueOf(LJJJ().hashCode());
    }

    public PhotoRelatedSearchBarPresenter() {
        C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
        this.n = c1079290e5E.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1064490dhM.class), new ALambdaS855S0100000_24(this, 187));
        this.o = c1079290e5E.LIZLLL();
    }

    @Override // X.InterfaceC2206021BFl
    public final void LJJIIZI() {
        String str;
        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        trendingWordsShowMobEvent.LJJIJIIJI("graphic_detail");
        trendingWordsShowMobEvent.LLIIL("graphic_detail_related_search");
        trendingWordsShowMobEvent.LJJJ(LJJIJL().getEventType());
        trendingWordsShowMobEvent.LLIIJLIL(0);
        SuggestOneWord suggestOneWord = this.r;
        String str2 = null;
        if (suggestOneWord != null) {
            str = suggestOneWord.word;
        } else {
            str = null;
        }
        trendingWordsShowMobEvent.LLIIIZ(str);
        trendingWordsShowMobEvent.LJJIJIIJIL(LJJJI().getAid());
        SuggestOneWord suggestOneWord2 = this.r;
        if (suggestOneWord2 != null) {
            str2 = suggestOneWord2.wordId;
        }
        trendingWordsShowMobEvent.LJJIJIL(str2);
        trendingWordsShowMobEvent.LJJLIIIJ(LJJJI().getRequestId());
        trendingWordsShowMobEvent.post();
    }

    @Override // X.AbstractC1077990e38
    public void LJJIIJZLJL() {
        SuggestWord suggestWord;
        SuggestOneWord suggestOneWord;
        List<SuggestOneWord> list;
        Object next;
        List<SuggestWord> list2;
        Object next2;
        this.o.LIZ(this);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(LJJIJIIJIL());
        breakPointConfig.setOrientation(1);
        duxWindowAdaptManager.getClass();
        this.p = DuxWindowAdaptManager.LIZ(breakPointConfig, this);
        Aweme aweme = LJJJI();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SuggestWords suggestWords = aweme.getSuggestWords();
        String str = null;
        if (suggestWords != null && (list2 = suggestWords.suggestWords) != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (Intrinsics.areEqual("image_detail_related_search", ((SuggestWord) next2).scene)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            suggestWord = (SuggestWord) next2;
        } else {
            suggestWord = null;
        }
        this.q = suggestWord;
        if (suggestWord != null && (list = suggestWord.words) != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (StringUtilsKt.isNonNullOrEmpty(((SuggestOneWord) next).word)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            suggestOneWord = (SuggestOneWord) next;
        } else {
            suggestOneWord = null;
        }
        this.r = suggestOneWord;
        DuxTextView duxTextView = this.l;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchWord");
            duxTextView = null;
        }
        SuggestOneWord suggestOneWord2 = this.r;
        if (suggestOneWord2 != null) {
            str = suggestOneWord2.word;
        }
        duxTextView.setText(str);
        View viewLJJIFFI = LJJIFFI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIFFI, new ACListenerS37S0200000_24(this, viewLJJIFFI, 12));
    }

    @Override // X.AbstractC1077990e38
    public void LJJIIZ() {
        int iLIZ;
        int iLIZ2;
        int iLIZ3;
        int iLIZ4;
        this.i = (DuxImageView) LJJII(R.id.tbv);
        this.j = (DuxTextView) LJJII(R.id.tbx);
        this.k = (DuxImageView) LJJII(R.id.tbw);
        this.l = (DuxTextView) LJJII(R.id.tby);
        this.f8635m = (DuxImageView) LJJII(R.id.tbu);
        C1098904Bk.LIZ(20.0f);
        C1098904Bk.LIZ(13.0f);
        C1098904Bk.LIZ(3.0f);
        C1098904Bk.LIZ(12.0f);
        int i = C2173508Ws.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    iLIZ = C1098904Bk.LIZ(23.0f);
                    iLIZ2 = C1098904Bk.LIZ(17.0f);
                    iLIZ3 = C1098904Bk.LIZ(4.0f);
                    iLIZ4 = C1098904Bk.LIZ(14.0f);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iLIZ = C1098904Bk.LIZ(23.0f);
                iLIZ2 = C1098904Bk.LIZ(15.0f);
                iLIZ3 = C1098904Bk.LIZ(3.0f);
                iLIZ4 = C1098904Bk.LIZ(14.0f);
            }
        } else {
            iLIZ = C1098904Bk.LIZ(20.0f);
            iLIZ2 = C1098904Bk.LIZ(13.0f);
            iLIZ3 = C1098904Bk.LIZ(3.0f);
            iLIZ4 = C1098904Bk.LIZ(12.0f);
        }
        DuxImageView duxImageView = this.i;
        DuxImageView duxImageView2 = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchIcon");
            duxImageView = null;
        }
        ViewUtilsKt.LJIIJJI(iLIZ, iLIZ, duxImageView);
        DuxTextView duxTextView = this.j;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aboutTitle");
            duxTextView = null;
        }
        float f = iLIZ2;
        duxTextView.setTextSize(0, f);
        DuxTextView duxTextView2 = this.l;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchWord");
            duxTextView2 = null;
        }
        duxTextView2.setTextSize(0, f);
        DuxImageView duxImageView3 = this.k;
        if (duxImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("separationSymbol");
            duxImageView3 = null;
        }
        ViewUtilsKt.LJIIJJI(iLIZ3, iLIZ3, duxImageView3);
        DuxImageView duxImageView4 = this.f8635m;
        if (duxImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrowIcon");
        } else {
            duxImageView2 = duxImageView4;
        }
        ViewUtilsKt.LJIIJJI(iLIZ4, iLIZ4, duxImageView2);
    }

    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    public final void onChange(BreakPointUpdate breakPointUpdate) {
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        PhotosService photosService = PhotosService.LIZIZ;
        LJJJJ(photosService.LJJLIIIJJI(), photosService.LJIIJJI(), photosService.LJJIIZI());
    }
}
