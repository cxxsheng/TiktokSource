package com.ss.android.ugc.aweme.base.module.desc;

import X.C0YR2;
import X.C21629519e6;
import X.C8398039t;
import X.C860300XiD;
import X.C860320XiF;
import X.C861040XjP;
import X.C861140XjZ;
import X.C861560XkF;
import X.C861570XkG;
import X.C862750XmA;
import X.C863290Xn2;
import X.C870840XzD;
import X.C874000YAh;
import X.InterfaceC1992507kW;
import X.InterfaceC862100Xl7;
import Y.AObjectS66S0200000_4;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.vm.SearchDescAreaClick;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumTitleAction;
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
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DescPresenter extends SearchBasePresenter {
    public final Integer i;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8621m;
    public AObjectS66S0200000_4 n;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 28));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 29));
    public Observer<SearchDescAreaClick> o = new Observer() { // from class: X.03Bs
        @Override // androidx.lifecycle.Observer
        public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06b7 A[PHI: r6
      0x06b7: PHI (r6v9 java.lang.String) = (r6v2 java.lang.String), (r6v2 java.lang.String), (r6v12 java.lang.String) binds: [B:335:0x06af, B:337:0x06b5, B:377:0x07e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x06cb A[PHI: r6
      0x06cb: PHI (r6v10 java.lang.String) = (r6v9 java.lang.String), (r6v9 java.lang.String), (r6v11 java.lang.String) binds: [B:339:0x06bb, B:341:0x06c1, B:344:0x06c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06cd A[PHI: r6
      0x06cd: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v10 java.lang.String) binds: [B:337:0x06b5, B:345:0x06cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dd  */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.base.module.desc.DescPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.view.View, android.widget.TextView, com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView] */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.base.SearchCardParams r24) {
        /*
            Method dump skipped, instructions count: 2154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.desc.DescPresenter.Y(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        SearchExtraStruct searchExtraStruct;
        QContext qContext;
        C861140XjZ c861140XjZ;
        QLiveData<SearchDescAreaClick> qLiveData;
        super.onUnBind();
        Aweme aweme = getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.enableLifeRate() && (qContext = getQContext()) != null && (c861140XjZ = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.p) != null) {
            qLiveData.removeObserver(this.o);
        }
    }

    public DescPresenter(Integer num) {
        this.i = num;
    }

    public final void onDescClickEvent(boolean z) {
        C861140XjZ c861140XjZ;
        QLiveData<C861570XkG> qLiveData;
        QContext qContext;
        C861140XjZ c861140XjZ2;
        QLiveData<C861560XkF> qLiveData2;
        ItemMobParam itemMobParam;
        if (SearchAlbumTitleAction.LIZIZ() && C861040XjP.LIZ(getAweme())) {
            Aweme aweme = getAweme();
            if (aweme != null && (qContext = getQContext()) != null && (c861140XjZ2 = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData2 = c861140XjZ2.r) != null) {
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
                    ItemMobParam.LJLIL.getClass();
                    itemMobParam = new ItemMobParam();
                }
                qLiveData2.postValue(new C861560XkF(aweme, itemMobParam));
                return;
            }
            return;
        }
        QContext qContext2 = getQContext();
        if (qContext2 == null || (c861140XjZ = (C861140XjZ) qContext2.vmOfManager(C861140XjZ.class)) == null || (qLiveData = c861140XjZ.n) == null) {
            return;
        }
        C861570XkG c861570XkG = new C861570XkG(null, 65535);
        c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.TEXT_INFO);
        c861570XkG.LIZIZ = z;
        int i = 0;
        c861570XkG.LIZLLL = 0;
        if (C21629519e6.LJJJIL(getAweme())) {
            c861570XkG.LIZJ = 0;
        } else {
            if (this.k && VideoAbstractAutoOpenPanelExperiment.LIZ(z)) {
                i = 1;
            }
            c861570XkG.LIZJ = i;
            if (C870840XzD.LIZ(getAweme())) {
                c861570XkG.LJFF = VideoSummaryAutoOpenPanelAB.LIZ(z);
            } else if (C860300XiD.LIZ(getAweme())) {
                c861570XkG.LJ = VideoSummaryAutoOpenPanelAB.LIZ(z);
            }
        }
        qLiveData.postValue(c861570XkG);
    }

    public final void d0(String buttonType, boolean z) {
        Aweme aweme;
        int i;
        int i2;
        ItemMobParam itemMobParam;
        ShortAnswer shortAnswer;
        Integer numValueOf;
        String str;
        int i3;
        int i4;
        int i5;
        Integer numValueOf2;
        String contentText;
        String answerText;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        Integer numValueOf3;
        int size;
        String str2;
        int i6;
        int i7;
        String contentText2;
        InterfaceC862100Xl7 interfaceC862100Xl72;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            int iLIZ = C860320XiF.LIZ(aweme);
            if ((iLIZ & 1) != 0) {
                i = 1;
            } else {
                i = 0;
            }
            if ((iLIZ & 16) != 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if ((iLIZ & 256) != 0) {
                i2 = 2;
            }
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 == null || (itemMobParam = searchCardParams2.LIZJ()) == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            VideoAbstract videoAbstract = aweme.videoAbstract;
            if (videoAbstract != null) {
                shortAnswer = videoAbstract.getShortAnswer();
            } else {
                shortAnswer = null;
            }
            String str3 = "long_text";
            if (aweme.isMultiImage()) {
                SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
                searchResultClickMobEventLIZIZ.LJJIFFI(aweme.getAuthorUid());
                searchResultClickMobEventLIZIZ.LJLLI("0");
                SearchCardParams searchCardParams3 = this.h;
                if (searchCardParams3 != null && (interfaceC862100Xl72 = searchCardParams3.a) != null) {
                    numValueOf3 = Integer.valueOf(interfaceC862100Xl72.getDisplayPosition());
                } else {
                    numValueOf3 = null;
                }
                searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf3);
                searchResultClickMobEventLIZIZ.LJJIJIL(aweme.getAid());
                searchResultClickMobEventLIZIZ.LJZ("aweme_image");
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
                searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
                searchResultClickMobEventLIZIZ.LJJIJ(aweme.getDcmInfo(), false);
                SearchCardParams searchCardParams4 = this.h;
                if (searchCardParams4 != null) {
                    str2 = searchCardParams4.U;
                } else {
                    str2 = null;
                }
                EventTrackingUtils.mergeBtmReportParams(searchResultClickMobEventLIZIZ, str2, getView());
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
                if (shortAnswer != null && (contentText2 = shortAnswer.getContentText()) != null && contentText2.length() != 0) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                searchResultClickMobEventLIZIZ.LJ("has_topic_sentence", String.valueOf(i6 ^ 1), c8398039t);
                if (shortAnswer == null) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                searchResultClickMobEventLIZIZ.LJ("is_search_selected", String.valueOf(i7), c8398039t);
                searchResultClickMobEventLIZIZ.post();
                return;
            }
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ2 = C862750XmA.LIZIZ(itemMobParam);
            searchResultClickMobEventLIZIZ2.LJJIFFI(aweme.getAuthorUid());
            searchResultClickMobEventLIZIZ2.LJLLI("0");
            SearchCardParams searchCardParams5 = this.h;
            if (searchCardParams5 != null && (interfaceC862100Xl7 = searchCardParams5.a) != null) {
                numValueOf = Integer.valueOf(interfaceC862100Xl7.getDisplayPosition());
            } else {
                numValueOf = null;
            }
            searchResultClickMobEventLIZIZ2.LJJLIIJ(numValueOf);
            searchResultClickMobEventLIZIZ2.LJJIJIL(aweme.getAid());
            searchResultClickMobEventLIZIZ2.LJJI("button_type", buttonType);
            searchResultClickMobEventLIZIZ2.LJJIJ(aweme.getDcmInfo(), false);
            SearchCardParams searchCardParams6 = this.h;
            if (searchCardParams6 != null) {
                str = searchCardParams6.U;
            } else {
                str = null;
            }
            EventTrackingUtils.mergeBtmReportParams(searchResultClickMobEventLIZIZ2, str, getView());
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
            if (shortAnswer != null && (answerText = shortAnswer.getAnswerText()) != null && answerText.length() != 0) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            searchResultClickMobEventLIZIZ2.LJ("has_summary_answer", String.valueOf(i3 ^ 1), c8398039t2);
            if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                i4 = 0;
            } else {
                i4 = 1;
            }
            searchResultClickMobEventLIZIZ2.LJ("has_topic_sentence", String.valueOf(i4 ^ 1), c8398039t2);
            if (shortAnswer == null) {
                i5 = 0;
            } else {
                i5 = 1;
            }
            searchResultClickMobEventLIZIZ2.LJ("is_search_selected", String.valueOf(i5), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("has_summary", C874000YAh.LJII(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("has_fullsummary", C874000YAh.LJFF(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("is_red", String.valueOf(i2), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("is_bold", String.valueOf(i), c8398039t2);
            VideoAbstract videoAbstract2 = aweme.videoAbstract;
            if (videoAbstract2 != null) {
                numValueOf2 = Integer.valueOf(videoAbstract2.getSectionsType());
            } else {
                numValueOf2 = null;
            }
            searchResultClickMobEventLIZIZ2.LJ("has_part", String.valueOf(numValueOf2), c8398039t2);
            searchResultClickMobEventLIZIZ2.LJ("video_tag", C874000YAh.LJ(aweme), c8398039t2);
            searchResultClickMobEventLIZIZ2.post();
        }
    }

    public final CharSequence c0(CharSequence charSequence, TextPaint textPaint, int i, int i2) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, ((SpannableStringBuilder) charSequence).length(), textPaint, i);
        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
        builderObtain.setMaxLines(i2);
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setEllipsize(TextUtils.TruncateAt.END);
        StaticLayout staticLayoutBuild = builderObtain.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        CharSequence text = staticLayoutBuild.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }
}
