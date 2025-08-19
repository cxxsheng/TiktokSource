package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C0ZDW;
import X.C1164630gIs;
import X.C1176270gbe;
import X.C1184410gom;
import X.C1972707hK;
import X.C1IQT;
import X.C885810YiG;
import X.C885950YiU;
import X.C886050Yie;
import X.C886190Yis;
import X.C886340Yj7;
import X.C886510YjO;
import Y.AUListenerS206S0100000_21;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendAnimationAB;
import com.ss.android.ugc.aweme.discover.absettings.RecommendWordsOptimizeEnabledExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchClickRecomOptExp;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder;
import com.ss.android.ugc.aweme.discover.mob.SearchMaskVmParams;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import com.ss.android.ugc.aweme.search.SearchMaskMobParams;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.settings.SearchRecomWordsMaskedEnableSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class RecomWordsViewHolder {
    public final View LIZ;
    public final int LIZIZ;
    public final C885810YiG LIZJ;
    public final StaggeredGridLayoutManager LIZLLL;
    public final C885950YiU LJ;
    public final ItemMobParam LJFF;
    public final RecyclerView LJI;
    public final Lazy LJII;
    public final String LJIIIIZZ;
    public int LJIIIZ;
    public RecomWordData LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;

    public String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZLLL() {
        Lazy lazy = SearchRecomWordsMaskedEnableSetting.LIZ;
        if (!((Boolean) SearchRecomWordsMaskedEnableSetting.LIZ.getValue()).booleanValue() || !this.LJIIL || this.LJIIJJI != 0) {
            return false;
        }
        return true;
    }

    public void LIZJ(boolean z) {
        C885810YiG c885810YiG = this.LIZJ;
        List<Word> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        c885810YiG.LLLLLJIL(listEmptyList);
        this.LIZJ.notifyDataSetChanged();
        this.LIZ.setVisibility(8);
        this.LJIIJJI = 8;
        RecommendWordsOptimizeEnabledExperiment.LIZ();
    }

    public void LJI(View parentView, final List<Word> wordList, final RecomWordData recomWordData) {
        long j;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        this.LIZJ.f = false;
        this.LIZ.measure(View.MeasureSpec.makeMeasureSpec(parentView.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(536870912, Integer.MIN_VALUE));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.LIZ.getMeasuredHeight());
        if (((Boolean) PopularRecommendAnimationAB.LIZ.getValue()).booleanValue()) {
            j = 100;
        } else {
            j = 0;
        }
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS206S0100000_21(this, 6));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0YiZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                RecomWordsViewHolder recomWordsViewHolder = this.a;
                recomWordsViewHolder.LIZ.getLayoutParams().height = 0;
                recomWordsViewHolder.LIZ.requestLayout();
                this.a.LIZ.setVisibility(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
            @Override // android.animation.Animator.AnimatorListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onAnimationEnd(android.animation.Animator r14) {
                /*
                    r13 = this;
                    java.lang.String r0 = "animation"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    X.0YiG r1 = r0.LIZJ
                    r0 = 1
                    r1.f = r0
                    com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData r0 = r2
                    boolean r0 = r0.getPerformDelete()
                    if (r0 != 0) goto Laf
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r0.LIZLLL
                    r3 = 0
                    int[] r6 = r0.findFirstVisibleItemPositions(r3)
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r0.LIZLLL
                    int[] r5 = r0.findLastVisibleItemPositions(r3)
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r0.LIZLLL
                    int r4 = r0.getSpanCount()
                    r7 = 2147483647(0x7fffffff, float:NaN)
                    r2 = -1
                    r1 = 0
                L32:
                    if (r1 >= r4) goto L43
                    r0 = r6[r1]
                    int r7 = java.lang.Math.min(r0, r7)
                    r0 = r5[r1]
                    int r2 = java.lang.Math.max(r0, r2)
                    int r1 = r1 + 1
                    goto L32
                L43:
                    java.util.List<com.ss.android.ugc.aweme.discover.model.suggest.Word> r6 = r3
                    com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData r5 = r2
                    int r4 = r2 + 1
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    com.ss.android.ugc.aweme.search.mob.ItemMobParam r1 = r0.LJFF
                    java.lang.String r0 = r0.LIZIZ()
                    X.C886050Yie.LIZLLL(r6, r5, r4, r1, r0)
                    if (r2 < 0) goto Laf
                    if (r7 < 0) goto Laf
                    if (r2 < r7) goto Laf
                    if (r7 > r2) goto Laf
                L5c:
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    java.lang.String r1 = r0.LIZIZ()
                    java.lang.String r0 = "single"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lad
                    boolean r0 = X.C885820YiH.LIZJ()
                    if (r0 == 0) goto Lad
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = r0.LIZLLL
                    android.view.View r0 = r0.findViewByPosition(r7)
                    if (r0 == 0) goto Lab
                    android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                L7e:
                    boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
                    if (r0 == 0) goto Lad
                    androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1
                    if (r1 == 0) goto Lad
                    int r0 = r1.getSpanIndex()
                    java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
                L8e:
                    java.util.List<com.ss.android.ugc.aweme.discover.model.suggest.Word> r0 = r3
                    java.lang.Object r6 = r0.get(r7)
                    com.ss.android.ugc.aweme.discover.model.suggest.Word r6 = (com.ss.android.ugc.aweme.discover.model.suggest.Word) r6
                    com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData r8 = r2
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    java.lang.String r9 = r0.LIZIZ()
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder r0 = r13.a
                    com.ss.android.ugc.aweme.search.mob.ItemMobParam r10 = r0.LJFF
                    r11 = 0
                    X.C886050Yie.LIZJ(r6, r7, r8, r9, r10, r11, r12)
                    if (r7 == r2) goto Laf
                    int r7 = r7 + 1
                    goto L5c
                Lab:
                    r1 = r3
                    goto L7e
                Lad:
                    r12 = r3
                    goto L8e
                Laf:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C886000YiZ.onAnimationEnd(android.animation.Animator):void");
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt);
        animatorSet.start();
    }

    public final void LJ(List<Word> wordList, RecomWordData recomWordData, boolean z) {
        String value;
        String key;
        String queryId;
        String maskType;
        TypeWords typeWords;
        TypeWordsParams typeWordsParamsLIZ;
        WordsExtraInfo wordsExtraInfo;
        TypeWords typeWords2;
        TypeWordsParams typeWordsParamsLIZ2;
        WordsExtraInfo wordsExtraInfo2;
        TypeWords typeWords3;
        TypeWordsParams typeWordsParamsLIZ3;
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        int i = 0;
        for (Object obj : wordList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Word word = (Word) obj;
            String columnType = LIZIZ();
            ItemMobParam itemMobParam = this.LJFF;
            Intrinsics.checkNotNullParameter(word, "<this>");
            Intrinsics.checkNotNullParameter(columnType, "columnType");
            if ((!z || !word.isMasked()) && !recomWordData.getPerformDelete()) {
                String strLIZLLL = C1176270gbe.LIZLLL();
                String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLIZLLL);
                String imprExtra = null;
                if (recomWordData.LJIIIZ() == AwemeVideoType.AWEME_CUSTOM) {
                    value = recomWordData.LJIIJ();
                    if (value == null) {
                        value = "";
                    }
                } else {
                    AwemeVideoType awemeVideoTypeLJIIIZ = recomWordData.LJIIIZ();
                    if (awemeVideoTypeLJIIIZ != null) {
                        value = awemeVideoTypeLJIIIZ.getValue();
                    } else {
                        value = null;
                    }
                }
                TrendingWordsShowMaskedMobEvent trendingWordsShowMaskedMobEvent = new TrendingWordsShowMaskedMobEvent();
                trendingWordsShowMaskedMobEvent.LJJIIJ("a1128.b9768.c743664.d0");
                trendingWordsShowMaskedMobEvent.LJJIJIL(word.getId());
                trendingWordsShowMaskedMobEvent.LLIIL("click_recom");
                trendingWordsShowMaskedMobEvent.LLIIJLIL(Integer.valueOf(i));
                trendingWordsShowMaskedMobEvent.LJJLL(strLIZLLL);
                trendingWordsShowMaskedMobEvent.LJJLIIIJL(strLIZIZ);
                trendingWordsShowMaskedMobEvent.LJJLIIIJ(strLIZLLL);
                trendingWordsShowMaskedMobEvent.LJZ(recomWordData.LJ());
                trendingWordsShowMaskedMobEvent.LLIIIZ(word.getWord());
                trendingWordsShowMaskedMobEvent.LJZI(C886050Yie.LIZ(recomWordData, itemMobParam));
                trendingWordsShowMaskedMobEvent.LJJLIIJ(-1);
                trendingWordsShowMaskedMobEvent.LJJIIZI(columnType);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                TrendingSource trendingSourceLJIIIIZZ = recomWordData.LJIIIIZZ();
                if (trendingSourceLJIIIIZZ != null) {
                    key = trendingSourceLJIIIIZZ.getKey();
                } else {
                    key = null;
                }
                eventMapBuilderNewBuilder.appendParam("trending_source", key);
                eventMapBuilderNewBuilder.appendParam("enter_group_type", value);
                eventMapBuilderNewBuilder.appendParam("enter_group_id", recomWordData.LIZLLL());
                C886340Yj7<TypeWords> c886340Yj7LJI = recomWordData.LJI();
                if (c886340Yj7LJI != null && (typeWords3 = c886340Yj7LJI.LIZ) != null && (typeWordsParamsLIZ3 = typeWords3.LIZ()) != null) {
                    queryId = typeWordsParamsLIZ3.getQueryId();
                } else {
                    queryId = null;
                }
                eventMapBuilderNewBuilder.appendParam("query_id", queryId);
                eventMapBuilderNewBuilder.appendParam("doc_type", recomWordData.getDocType());
                eventMapBuilderNewBuilder.appendParam("ala_src", recomWordData.getAlaSrc());
                eventMapBuilderNewBuilder.appendParam("ad_style_type", recomWordData.getAdStyleType());
                trendingWordsShowMaskedMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
                TrendingWordsShowMaskedMobEvent trendingWordsShowMaskedMobEvent2 = trendingWordsShowMaskedMobEvent;
                trendingWordsShowMaskedMobEvent2.LJLJLJ();
                C886340Yj7<TypeWords> c886340Yj7LJI2 = recomWordData.LJI();
                if (c886340Yj7LJI2 != null && (typeWords2 = c886340Yj7LJI2.LIZ) != null && (typeWordsParamsLIZ2 = typeWords2.LIZ()) != null && (wordsExtraInfo2 = typeWordsParamsLIZ2.getWordsExtraInfo()) != null) {
                    maskType = wordsExtraInfo2.getMaskType();
                } else {
                    maskType = null;
                }
                trendingWordsShowMaskedMobEvent2.LJJI("mask_type", maskType);
                C886340Yj7<TypeWords> c886340Yj7LJI3 = recomWordData.LJI();
                if (c886340Yj7LJI3 != null && (typeWords = c886340Yj7LJI3.LIZ) != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
                    imprExtra = wordsExtraInfo.getImprExtra();
                }
                trendingWordsShowMaskedMobEvent2.LJJI("impr_extra", imprExtra);
                trendingWordsShowMaskedMobEvent2.post();
                word.setMasked(true);
            }
            i = i2;
        }
    }

    public final void LJFF(List<Word> words, RecomWordData recomWordData, boolean z, TypeWords typeWords) {
        String groupId;
        String maskType;
        WordsExtraInfo wordsExtraInfo;
        SearchMaskVmParams searchMaskVmParams;
        WordsExtraInfo wordsExtraInfo2;
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(typeWords, "typeWords");
        if (z && recomWordData != null && !recomWordData.getPerformDelete()) {
            this.LIZJ.LLLLLJIL(new ArrayList());
            C885810YiG c885810YiG = this.LIZJ;
            String imprExtra = null;
            c885810YiG.a = null;
            c885810YiG.notifyDataSetChanged();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<Word> it = words.iterator();
            while (it.hasNext()) {
                String word = it.next().getWord();
                if (word != null) {
                    linkedHashSet.add(word);
                }
            }
            SearchEnterParam searchEnterParam = ((C1164630gIs) this.LJIILIIL.getValue()).a;
            if (searchEnterParam != null) {
                groupId = searchEnterParam.getGroupId();
            } else {
                groupId = null;
            }
            TypeWordsParams typeWordsParamsLIZ = typeWords.LIZ();
            if (typeWordsParamsLIZ != null && (wordsExtraInfo2 = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
                maskType = wordsExtraInfo2.getMaskType();
            } else {
                maskType = null;
            }
            if (SearchMaskMobParams.LJFF(maskType)) {
                String strLIZLLL = C1176270gbe.LIZLLL();
                if (SearchMaskMobConfig.LIZJ()) {
                    C0ZDW c0zdw = (C0ZDW) this.LJIILJJIL.getValue();
                    if (c0zdw != null && (searchMaskVmParams = c0zdw.h) != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("masked_click_recom", linkedHashSet);
                        searchMaskVmParams.LIZ(strLIZLLL, linkedHashMap);
                    }
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("masked_click_recom", linkedHashSet);
                    SearchMaskMobParams.LJIIIZ(strLIZLLL, linkedHashMap2, true);
                }
                TypeWordsParams typeWordsParamsLIZ2 = typeWords.LIZ();
                if (typeWordsParamsLIZ2 != null && (wordsExtraInfo = typeWordsParamsLIZ2.getWordsExtraInfo()) != null) {
                    imprExtra = wordsExtraInfo.getImprExtra();
                }
                SearchMaskMobParams.LJII(strLIZLLL, imprExtra);
                return;
            }
            SearchMaskMobParams.LJI(groupId, "masked_click_recom");
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("masked_click_recom", linkedHashSet);
            SearchMaskMobParams.LJIIIIZZ(groupId, linkedHashMap3, true);
            return;
        }
        this.LIZJ.LLLLLJIL(words);
        C885810YiG c885810YiG2 = this.LIZJ;
        c885810YiG2.a = recomWordData;
        c885810YiG2.notifyDataSetChanged();
        this.LJI.scrollToPosition(0);
    }

    public void LIZ(View parentView, TypeWords typeWords, RecomWordData recomWordData, int i) {
        String hideWords;
        String string;
        String key;
        String string2;
        WordsExtraInfo wordsExtraInfo;
        TextView textView;
        String string3;
        String key2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(typeWords, "typeWords");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        this.LJIIL = false;
        List<Word> listLIZLLL = typeWords.LIZLLL();
        if (listLIZLLL == null) {
            return;
        }
        int size = listLIZLLL.size();
        String key3 = null;
        if (size < SearchClickRecomOptExp.LIZ().LIZJ()) {
            String strLIZ = recomWordData.LIZ();
            String strLIZIZ = LIZIZ();
            Integer docType = recomWordData.getDocType();
            if (docType != null) {
                string3 = docType.toString();
            } else {
                string3 = null;
            }
            String strLIZLLL = recomWordData.LIZLLL();
            String strLJ = recomWordData.LJ();
            String strLJII = recomWordData.LJII();
            ItemMobParam itemMobParam = this.LJFF;
            TrendingSource trendingSourceLJIIIIZZ = recomWordData.LJIIIIZZ();
            if (trendingSourceLJIIIIZZ != null) {
                key2 = trendingSourceLJIIIIZZ.getKey();
            } else {
                key2 = null;
            }
            C886190Yis.LIZ(strLIZ, strLIZIZ, string3, strLIZLLL, strLJ, strLJII, itemMobParam, ProfileManager.VERSION, key2, "words_length_less_two", C886190Yis.LIZJ(typeWords.LIZLLL()), String.valueOf(size), recomWordData.LJFF(), "a1128.b9768.c743664.d0");
            C886510YjO.LIZ(11, recomWordData.getDocType(), recomWordData.LIZLLL(), null);
            return;
        }
        int i2 = this.LIZIZ;
        this.LJIIIZ = i;
        this.LIZJ.d = i;
        this.LJIIJ = recomWordData;
        this.LIZLLL.setSpanCount(i2);
        this.LJ.a = i2;
        if (size > SearchClickRecomOptExp.LIZ().LIZIZ()) {
            listLIZLLL = listLIZLLL.subList(0, SearchClickRecomOptExp.LIZ().LIZIZ());
        }
        if (!TextUtils.isEmpty(typeWords.LIZJ()) && (textView = (TextView) this.LJII.getValue()) != null) {
            textView.getText();
        }
        TypeWordsParams typeWordsParamsLIZ = typeWords.LIZ();
        if (typeWordsParamsLIZ != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
            hideWords = wordsExtraInfo.getHideWords();
        } else {
            hideWords = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(hideWords, ProfileManager.VERSION);
        this.LJIIL = zAreEqual;
        LJFF(listLIZLLL, recomWordData, zAreEqual, typeWords);
        this.LJIIJJI = 0;
        if (!zAreEqual) {
            LJI(parentView, listLIZLLL, recomWordData);
            String strLIZ2 = recomWordData.LIZ();
            String strLIZIZ2 = LIZIZ();
            Integer docType2 = recomWordData.getDocType();
            if (docType2 != null) {
                string2 = docType2.toString();
            } else {
                string2 = null;
            }
            String strLIZLLL2 = recomWordData.LIZLLL();
            String strLJ2 = recomWordData.LJ();
            String strLJII2 = recomWordData.LJII();
            ItemMobParam itemMobParam2 = this.LJFF;
            TrendingSource trendingSourceLJIIIIZZ2 = recomWordData.LJIIIIZZ();
            if (trendingSourceLJIIIIZZ2 != null) {
                key3 = trendingSourceLJIIIIZZ2.getKey();
            }
            C886190Yis.LIZ(strLIZ2, strLIZIZ2, string2, strLIZLLL2, strLJ2, strLJII2, itemMobParam2, ProfileManager.VERSION, key3, null, C886190Yis.LIZJ(typeWords.LIZLLL()), String.valueOf(size), recomWordData.LJFF(), "a1128.b9768.c743664.d0");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show popular recommend on ");
            sb.append(i);
            sb.append(" with ");
            sb.append(recomWordData);
            C886510YjO.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        this.LIZ.setVisibility(8);
        LJ(listLIZLLL, recomWordData, false);
        C886050Yie.LIZIZ(listLIZLLL, recomWordData, typeWords, this.LJFF);
        String strLIZ3 = recomWordData.LIZ();
        String strLIZIZ3 = LIZIZ();
        Integer docType3 = recomWordData.getDocType();
        if (docType3 != null) {
            string = docType3.toString();
        } else {
            string = null;
        }
        String strLIZLLL3 = recomWordData.LIZLLL();
        String strLJ3 = recomWordData.LJ();
        String strLJII3 = recomWordData.LJII();
        ItemMobParam itemMobParam3 = this.LJFF;
        TrendingSource trendingSourceLJIIIIZZ3 = recomWordData.LJIIIIZZ();
        if (trendingSourceLJIIIIZZ3 != null) {
            key = trendingSourceLJIIIIZZ3.getKey();
        } else {
            key = null;
        }
        C886190Yis.LIZ(strLIZ3, strLIZIZ3, string, strLIZLLL3, strLJ3, strLJII3, itemMobParam3, ProfileManager.VERSION, key, "mask_words", C886190Yis.LIZJ(typeWords.LIZLLL()), String.valueOf(size), recomWordData.LJFF(), "a1128.b9768.c743664.d0");
        C886510YjO.LIZ(9, recomWordData.getDocType(), recomWordData.LIZLLL(), null);
    }

    public RecomWordsViewHolder(View rootView, int i, C885810YiG adapter, StaggeredGridLayoutManager layoutManager, C885950YiU itemDecoration, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(itemDecoration, "itemDecoration");
        this.LIZ = rootView;
        this.LIZIZ = i;
        this.LIZJ = adapter;
        this.LIZLLL = layoutManager;
        this.LJ = itemDecoration;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJI = recyclerView;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 391));
        this.LJIIIIZZ = "single";
        this.LJIIIZ = -1;
        this.LJIIJJI = 8;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 389));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 390));
        ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(rootView);
        this.LJFF = itemMobParamLIZ;
        adapter.g = itemMobParamLIZ;
        if (z) {
            recyclerView.addItemDecoration(itemDecoration);
        }
        recyclerView.setLayoutManager(layoutManager);
        if (C1IQT.LIZIZ.getBoolean("search_mix_correct_tools", false)) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        recyclerView.setAdapter(adapter);
        LIZJ(false);
    }
}
