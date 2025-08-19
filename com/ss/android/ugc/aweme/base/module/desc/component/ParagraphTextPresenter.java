package com.ss.android.ugc.aweme.base.module.desc.component;

import X.C0W41;
import X.C0YR2;
import X.C21629519e6;
import X.C8398039t;
import X.C850710XIs;
import X.C860300XiD;
import X.C860320XiF;
import X.C861140XjZ;
import X.C861490Xk8;
import X.C861500Xk9;
import X.C861570XkG;
import X.C862750XmA;
import X.C863290Xn2;
import X.C864590Xp8;
import X.C870840XzD;
import X.C874000YAh;
import X.InterfaceC1992507kW;
import X.InterfaceC862100Xl7;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.vm.SearchDescAreaClick;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractAutoOpenPanelExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSummaryAutoOpenPanelAB;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ParagraphTextPresenter extends C864590Xp8<SearchCardParams> {
    public final Integer b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 32));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 31));
    public final AObjectS159S0100000_21 e = new AObjectS159S0100000_21(this, 14);
    public final AObjectS159S0100000_21 f = new AObjectS159S0100000_21(this, 11);
    public final AObjectS159S0100000_21 g = new AObjectS159S0100000_21(this, 13);
    public final AObjectS159S0100000_21 h = new AObjectS159S0100000_21(this, 12);
    public final AObjectS159S0100000_21 i = new AObjectS159S0100000_21(this, 10);
    public final AObjectS159S0100000_21 j = new AObjectS159S0100000_21(this, 9);

    public final MaxLinesEllipsizeEndTextView W() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MaxLinesEllipsizeEndTextView) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Aweme getAweme() {
        SearchCardParams searchCardParams = (SearchCardParams) this.a;
        if (searchCardParams != null) {
            return searchCardParams.f8617m;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        SearchExtraStruct searchExtraStruct;
        QContext qContext;
        C861140XjZ c861140XjZ;
        QLiveData<SearchDescAreaClick> qLiveData;
        QLiveData<Unit> qLiveData2;
        super.onUnBind();
        C861490Xk8 c861490Xk8 = (C861490Xk8) this.d.getValue();
        if (c861490Xk8 != null && (qLiveData2 = c861490Xk8.g) != null) {
            qLiveData2.removeObserver(this.e);
        }
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            c861500Xk9.a.removeObserver(this.f);
            c861500Xk9.c.removeObserver(this.g);
            c861500Xk9.b.removeObserver(this.h);
        }
        Aweme aweme = getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.enableLifeRate() && (qContext = getQContext()) != null && (c861140XjZ = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.p) != null) {
            qLiveData.removeObserver(this.i);
        }
    }

    public ParagraphTextPresenter(Integer num) {
        this.b = num;
    }

    public final void Y(boolean z) {
        QLiveData<C861570XkG> qLiveData;
        C861140XjZ c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.TEXT_INFO);
            c861570XkG.LIZIZ = z;
            int i = 0;
            c861570XkG.LIZLLL = 0;
            if (C21629519e6.LJJJIL(getAweme())) {
                c861570XkG.LIZJ = 0;
            } else {
                if (C0W41.LIZ(getAweme()) && VideoAbstractAutoOpenPanelExperiment.LIZ(z)) {
                    c861570XkG.LJIILL = "abstract_title_outer";
                    i = 1;
                }
                c861570XkG.LIZJ = i;
                if (C870840XzD.LIZ(getAweme())) {
                    c861570XkG.LJIILL = "abstract_title_outer";
                    c861570XkG.LJFF = VideoSummaryAutoOpenPanelAB.LIZ(z);
                } else if (C860300XiD.LIZ(getAweme())) {
                    c861570XkG.LJIILL = "abstract_title_outer";
                    c861570XkG.LJ = VideoSummaryAutoOpenPanelAB.LIZ(z);
                }
            }
            qLiveData.postValue(c861570XkG);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [S, com.ss.android.ugc.aweme.base.SearchCardParams, java.lang.Object] */
    @Override // X.C864590Xp8
    public final void T(SearchCardParams searchCardParams) {
        int iLIZIZ;
        SearchExtraStruct searchExtraStruct;
        SearchExtraStruct searchExtraStruct2;
        C861140XjZ c861140XjZ;
        QLiveData<SearchDescAreaClick> qLiveData;
        QLiveData<Unit> qLiveData2;
        SearchCardParams model = searchCardParams;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        C861490Xk8 c861490Xk8 = (C861490Xk8) this.d.getValue();
        if (c861490Xk8 != null && (qLiveData2 = c861490Xk8.g) != null) {
            qLiveData2.observe(model.a.fragment(), this.e);
        }
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            c861500Xk9.a.observe(getQContext().lifecycleOwner(), this.f);
            c861500Xk9.c.observe(getQContext().lifecycleOwner(), this.g);
            c861500Xk9.b.observe(getQContext().lifecycleOwner(), this.h);
            c861500Xk9.k.observe(getQContext().lifecycleOwner(), this.j);
        }
        ShortAnswer shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(getAweme());
        if (shortAnswerLIZLLL != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            W().setPadding(W().getPaddingLeft(), (int) C850710XIs.LIZIZ(8), W().getPaddingRight(), W().getPaddingBottom());
        } else {
            Aweme aweme = getAweme();
            if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.enableLifeRate()) {
                W().setPadding(W().getPaddingLeft(), (int) C850710XIs.LIZIZ(4), W().getPaddingRight(), W().getPaddingBottom());
            } else {
                Integer num = this.b;
                if (num != null) {
                    iLIZIZ = num.intValue();
                } else {
                    iLIZIZ = (int) C850710XIs.LIZIZ(12);
                }
                W().setPadding(W().getPaddingLeft(), iLIZIZ, W().getPaddingRight(), W().getPaddingBottom());
            }
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && searchExtraStruct2.enableLifeRate() && (c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.p) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(String str, boolean z) {
        Aweme aweme;
        int i;
        ItemMobParam itemMobParam;
        Integer numValueOf;
        String str2;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        Integer numValueOf2;
        int size;
        InterfaceC862100Xl7 interfaceC862100Xl72;
        SearchCardParams searchCardParams = (SearchCardParams) this.a;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            int iLIZ = C860320XiF.LIZ(aweme);
            int i2 = 1;
            if ((iLIZ & 1) != 0) {
                i = 1;
            } else {
                i = 0;
            }
            if ((iLIZ & 16) == 0) {
                i2 = 0;
            }
            if ((iLIZ & 256) != 0) {
                i2 = 2;
            }
            SearchCardParams searchCardParams2 = (SearchCardParams) this.a;
            if (searchCardParams2 == null || (itemMobParam = searchCardParams2.LIZJ()) == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            String str3 = "long_text";
            Integer numValueOf3 = null;
            String str4 = null;
            if (aweme.isMultiImage()) {
                SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
                searchResultClickMobEventLIZIZ.LJJIFFI(aweme.getAuthorUid());
                searchResultClickMobEventLIZIZ.LJLLI("0");
                SearchCardParams searchCardParams3 = (SearchCardParams) this.a;
                if (searchCardParams3 != null && (interfaceC862100Xl72 = searchCardParams3.a) != null) {
                    numValueOf2 = Integer.valueOf(interfaceC862100Xl72.getDisplayPosition());
                } else {
                    numValueOf2 = null;
                }
                searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf2);
                searchResultClickMobEventLIZIZ.LJJIJIL(aweme.getAid());
                searchResultClickMobEventLIZIZ.LJZ("aweme_image");
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
                searchResultClickMobEventLIZIZ.LJJI("button_type", str);
                searchResultClickMobEventLIZIZ.LJJIJ(aweme.getDcmInfo(), false);
                SearchCardParams searchCardParams4 = (SearchCardParams) this.a;
                if (searchCardParams4 != null) {
                    str4 = searchCardParams4.U;
                }
                EventTrackingUtils.mergeBtmReportParams(searchResultClickMobEventLIZIZ, str4, getView());
                searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(aweme, "search_result_click", itemMobParam.LJII, itemMobParam));
                if (!z) {
                    str3 = "short_text";
                }
                searchResultClickMobEventLIZIZ.getClass();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchResultClickMobEventLIZIZ.LJ("with_feature", str3, c8398039t);
                searchResultClickMobEventLIZIZ.LJ("author_id", aweme.getAuthorUid(), c8398039t);
                searchResultClickMobEventLIZIZ.LJ("mix_pic_type", C874000YAh.LIZJ(aweme), c8398039t);
                searchResultClickMobEventLIZIZ.LJ("is_red", String.valueOf(i2), c8398039t);
                searchResultClickMobEventLIZIZ.LJ("is_bold", String.valueOf(i), c8398039t);
                searchResultClickMobEventLIZIZ.LJ("video_tag", C874000YAh.LJ(aweme), c8398039t);
                searchResultClickMobEventLIZIZ.post();
                return;
            }
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ2 = C862750XmA.LIZIZ(itemMobParam);
            searchResultClickMobEventLIZIZ2.LJJIFFI(aweme.getAuthorUid());
            searchResultClickMobEventLIZIZ2.LJLLI("0");
            SearchCardParams searchCardParams5 = (SearchCardParams) this.a;
            if (searchCardParams5 != null && (interfaceC862100Xl7 = searchCardParams5.a) != null) {
                numValueOf = Integer.valueOf(interfaceC862100Xl7.getDisplayPosition());
            } else {
                numValueOf = null;
            }
            searchResultClickMobEventLIZIZ2.LJJLIIJ(numValueOf);
            searchResultClickMobEventLIZIZ2.LJJIJIL(aweme.getAid());
            searchResultClickMobEventLIZIZ2.LJJI("button_type", str);
            searchResultClickMobEventLIZIZ2.LJJIJ(aweme.getDcmInfo(), false);
            SearchCardParams searchCardParams6 = (SearchCardParams) this.a;
            if (searchCardParams6 != null) {
                str2 = searchCardParams6.U;
            } else {
                str2 = null;
            }
            EventTrackingUtils.mergeBtmReportParams(searchResultClickMobEventLIZIZ2, str2, getView());
            searchResultClickMobEventLIZIZ2.appendExtraParams(C0YR2.LJ(aweme, "search_result_click", itemMobParam.LJII, itemMobParam));
            if (!z) {
                str3 = "short_text";
            }
            searchResultClickMobEventLIZIZ2.getClass();
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ2.LJ("with_feature", str3, c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("author_id", aweme.getAuthorUid(), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("mix_pic_type", C874000YAh.LIZJ(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("has_abstract", C863290Xn2.LIZ(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("has_summary", C874000YAh.LJII(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("has_fullsummary", C874000YAh.LJFF(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("is_red", String.valueOf(i2), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("is_bold", String.valueOf(i), c8398039t2);
            VideoAbstract videoAbstract = aweme.videoAbstract;
            if (videoAbstract != null) {
                numValueOf3 = Integer.valueOf(videoAbstract.getSectionsType());
            }
            searchResultClickMobEventLIZIZ2.LJ("has_part", String.valueOf(numValueOf3), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("video_tag", C874000YAh.LJ(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.post();
        }
    }
}
