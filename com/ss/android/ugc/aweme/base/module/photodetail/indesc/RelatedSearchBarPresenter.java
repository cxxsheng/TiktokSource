package com.ss.android.ugc.aweme.base.module.photodetail.indesc;

import X.AbstractC1071590dso;
import X.C08XE;
import X.C1071730dt2;
import X.C1074550dxa;
import X.C1079290e5E;
import X.C1098904Bk;
import X.C1181130gjU;
import X.C21620319cc;
import X.C2277608pP;
import X.C938603ev;
import X.InterfaceC1064490dhM;
import X.InterfaceC1074520dxX;
import X.InterfaceC21579719Qq;
import X.InterfaceC2206021BFl;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class RelatedSearchBarPresenter extends AbstractC1071590dso implements InterfaceC2206021BFl, OnBreakPointChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
    public DuxTextView i;
    public RecyclerView j;
    public C1074550dxa k;
    public SuggestWord l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1074520dxX f8633m;
    public Observer<BreakPointUpdate> n;
    public boolean o;
    public boolean p;
    public Integer q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8634t;
    public int u;
    public int v;
    public final Lazy w;

    @Override // X.InterfaceC2206021BFl
    public final float LJIIL() {
        return 0.0f;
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

    @Override // X.InterfaceC2206021BFl
    public final String getGroupId() {
        return String.valueOf(LJJJ().hashCode());
    }

    @Override // X.InterfaceC2206021BFl
    public final View LJIIJ() {
        LifecycleOwner lifecycleOwnerLJJJ = LJJJ();
        Intrinsics.checkNotNull(lifecycleOwnerLJJJ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        View view = ((Fragment) lifecycleOwnerLJJJ).getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.syk);
        }
        return null;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        ViewTreeObserver viewTreeObserver;
        this.f8633m.cancel();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.n;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        RecyclerView recyclerView = this.j;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
        }
    }

    public RelatedSearchBarPresenter() {
        C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
        this.f8633m = c1079290e5E.LIZLLL();
        this.r = 1;
        this.f8634t = C1098904Bk.LIZ(16.0f);
        this.u = C1098904Bk.LIZ(13.0f);
        this.v = C1098904Bk.LIZ(5.0f);
        this.w = c1079290e5E.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1064490dhM.class), new ALambdaS855S0100000_24(this, 186));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.p) {
            Integer num = this.q;
            int width = LJJIFFI().getWidth();
            if (num == null || num.intValue() != width) {
                this.q = Integer.valueOf(LJJIFFI().getWidth());
                LJJJJJL(LJJIFFI().getWidth());
            }
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        ((InterfaceC1064490dhM) this.w.getValue()).kV0().LIZLLL(getOwner(), new C2277608pP(new ALambdaS908S0100000_24(this, 108)));
        this.f8633m.LIZ(this);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(LJJIJIIJIL());
        breakPointConfig.setOrientation(1);
        duxWindowAdaptManager.getClass();
        this.n = DuxWindowAdaptManager.LIZ(breakPointConfig, this);
        PhotosService photosService = PhotosService.LIZIZ;
        if (!photosService.LJJLIIIJJI() && !photosService.LJIIJJI()) {
            LJJJJJL(ScreenUtils.getScreenWidth(getContext()));
        } else {
            if (!photosService.LJJLIIIJJI() || (recyclerView = this.j) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this);
        }
    }

    @Override // X.InterfaceC2206021BFl
    public final void LJJIIZI() {
        String str;
        List<SuggestOneWord> list;
        SuggestWord suggestWord = this.l;
        if (suggestWord != null) {
            str = suggestWord.extraInfo;
        } else {
            str = null;
        }
        if (this.o) {
            return;
        }
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (Intrinsics.areEqual(jSONObject.optString("hide_words"), ProfileManager.VERSION)) {
                    String strOptString = jSONObject.optString("vir_impression_extra_info");
                    Aweme awemeLJJJI = LJJJI();
                    if (awemeLJJJI != null) {
                        Intrinsics.checkNotNull(strOptString);
                        SuggestWord suggestWord2 = this.l;
                        if (suggestWord2 != null) {
                            list = suggestWord2.words;
                        } else {
                            list = null;
                        }
                        LJJJJIZL(awemeLJJJI, strOptString, list);
                    }
                    LJJJJI();
                    return;
                }
                LJJJJ();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.photodetail.indesc.RelatedSearchBarPresenter", "onExpose", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse failed, extraInfo: ");
                sb.append(str);
                sb.append(", ");
                sb.append(e.getMessage());
                C1181130gjU.LIZIZ("search_log", StringBuilderCache.release(sb), null);
                return;
            }
        }
        LJJJJ();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        LJJII(R.id.s_5_res_0x7f0a7f22);
        this.i = (DuxTextView) LJJII(R.id._2v__res_0x7f0abb8b);
        this.j = (RecyclerView) LJJII(R.id.wo5);
        this.k = new C1074550dxa(this);
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.099X
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    outRect.right = (int) C938603ev.LIZ(8);
                }
            });
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.k);
        }
        int i = C08XE.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.f8634t = C1098904Bk.LIZ(20.0f);
                    this.u = C1098904Bk.LIZ(17.0f);
                    this.v = C1098904Bk.LIZ(6.0f);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                this.f8634t = C1098904Bk.LIZ(18.0f);
                this.u = C1098904Bk.LIZ(15.0f);
                this.v = C1098904Bk.LIZ(5.5f);
            }
        } else {
            this.f8634t = C1098904Bk.LIZ(16.0f);
            this.u = C1098904Bk.LIZ(13.0f);
            this.v = C1098904Bk.LIZ(5.0f);
        }
        DuxTextView duxTextView = this.i;
        if (duxTextView != null) {
            duxTextView.setTextSize(0, this.u);
        }
    }

    public final void LJJJJI() {
        String aid;
        String requestId;
        List<SuggestOneWord> list;
        int i;
        SuggestOneWord suggestOneWord;
        String aid2;
        String requestId2;
        this.o = true;
        TrendingShowMaskedMobEvent trendingShowMaskedMobEvent = new TrendingShowMaskedMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(LJJIFFI());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingShowMaskedMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b24542.c77303.d0", pageFinderVia));
        trendingShowMaskedMobEvent.LLIIJI(Integer.valueOf(this.r));
        trendingShowMaskedMobEvent.LLIIL("related_search_anchor_v2");
        trendingShowMaskedMobEvent.LJZI("graphic_detail");
        Aweme awemeLJJJI = LJJJI();
        if (awemeLJJJI != null) {
            aid = awemeLJJJI.getAid();
        } else {
            aid = null;
        }
        trendingShowMaskedMobEvent.LJJIJIIJIL(aid);
        Aweme awemeLJJJI2 = LJJJI();
        if (awemeLJJJI2 != null) {
            requestId = awemeLJJJI2.getRequestId();
        } else {
            requestId = null;
        }
        trendingShowMaskedMobEvent.LJJLIIIJ(requestId);
        trendingShowMaskedMobEvent.LJLJLJ();
        trendingShowMaskedMobEvent.post();
        SuggestWord suggestWord = this.l;
        if (suggestWord != null && (list = suggestWord.words) != null) {
            int size = list.size();
            int i2 = this.r;
            if (size >= i2) {
                for (int i3 = 0; i3 < i2; i3++) {
                    C1074550dxa c1074550dxa = this.k;
                    if (c1074550dxa != null) {
                        i = c1074550dxa.a;
                    } else {
                        i = 0;
                    }
                    if (i3 == 0) {
                        suggestOneWord = list.get(0);
                    } else if (i > 0 && list.size() > i) {
                        suggestOneWord = list.get(i);
                    }
                    if (suggestOneWord != null) {
                        TrendingWordsShowMaskedMobEvent trendingWordsShowMaskedMobEvent = new TrendingWordsShowMaskedMobEvent();
                        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia2 = PageFinder.via(LJJIFFI());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                        trendingWordsShowMaskedMobEvent.LJJIIZ(btmSDK2.createReportParams("a1128.b24542.c77303.d0", pageFinderVia2));
                        trendingWordsShowMaskedMobEvent.LJZI("graphic_detail");
                        trendingWordsShowMaskedMobEvent.LLIIL("related_search_anchor_v2");
                        trendingWordsShowMaskedMobEvent.LLIIIZ(suggestOneWord.word);
                        trendingWordsShowMaskedMobEvent.LJJIJIL(suggestOneWord.wordId);
                        Aweme awemeLJJJI3 = LJJJI();
                        if (awemeLJJJI3 != null) {
                            aid2 = awemeLJJJI3.getAid();
                        } else {
                            aid2 = null;
                        }
                        trendingWordsShowMaskedMobEvent.LJJIJIIJIL(aid2);
                        trendingWordsShowMaskedMobEvent.LLIIJLIL(Integer.valueOf(i3));
                        Aweme awemeLJJJI4 = LJJJI();
                        if (awemeLJJJI4 != null) {
                            requestId2 = awemeLJJJI4.getRequestId();
                        } else {
                            requestId2 = null;
                        }
                        trendingWordsShowMaskedMobEvent.LJJLIIIJ(requestId2);
                        trendingWordsShowMaskedMobEvent.LJLJLJ();
                        trendingWordsShowMaskedMobEvent.post();
                    }
                }
            }
        }
    }

    public final void LJJJJ() {
        Integer numValueOf;
        List<SuggestOneWord> list;
        int i;
        SuggestOneWord suggestOneWord;
        this.o = true;
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        Aweme awemeLJJJI = LJJJI();
        String aid = null;
        if (awemeLJJJI != null) {
            numValueOf = Integer.valueOf(awemeLJJJI.getAwemeType());
        } else {
            numValueOf = null;
        }
        trendingShowMobEvent.LJJI("aweme_type", String.valueOf(numValueOf));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(LJJIFFI());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingShowMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b24542.c77303.d0", pageFinderVia));
        trendingShowMobEvent.LJJIJIIJI("graphic_detail");
        trendingShowMobEvent.LLIIJI(Integer.valueOf(this.r));
        trendingShowMobEvent.LLIIL("related_search_anchor_v2");
        trendingShowMobEvent.LJZI("graphic_detail");
        Aweme awemeLJJJI2 = LJJJI();
        if (awemeLJJJI2 != null) {
            aid = awemeLJJJI2.getAid();
        }
        trendingShowMobEvent.LJJIJIIJIL(aid);
        trendingShowMobEvent.LJLJLJ();
        trendingShowMobEvent.post();
        SuggestWord suggestWord = this.l;
        if (suggestWord != null && (list = suggestWord.words) != null) {
            int size = list.size();
            int i2 = this.r;
            if (size >= i2) {
                for (int i3 = 0; i3 < i2; i3++) {
                    C1074550dxa c1074550dxa = this.k;
                    if (c1074550dxa != null) {
                        i = c1074550dxa.a;
                    } else {
                        i = 0;
                    }
                    if (i3 == 0) {
                        suggestOneWord = list.get(0);
                    } else if (i > 0 && list.size() > i) {
                        suggestOneWord = list.get(i);
                    }
                    if (suggestOneWord != null) {
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                        trendingWordsShowMobEvent.LJJI("aweme_type", String.valueOf(LJJJI().getAwemeType()));
                        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia2 = PageFinder.via(LJJIFFI());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                        trendingWordsShowMobEvent.LJJIIZ(btmSDK2.createReportParams("a1128.b24542.c77303.d0", pageFinderVia2));
                        trendingWordsShowMobEvent.LJJIJIIJI("graphic_detail");
                        trendingWordsShowMobEvent.LJZI("graphic_detail");
                        trendingWordsShowMobEvent.LLIIL("related_search_anchor_v2");
                        trendingWordsShowMobEvent.LJJJ(LJJIJL().getEventType());
                        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i3));
                        trendingWordsShowMobEvent.LLIIIZ(suggestOneWord.word);
                        trendingWordsShowMobEvent.LJJIJIL(suggestOneWord.wordId);
                        trendingWordsShowMobEvent.LJJIJIIJIL(LJJJI().getAid());
                        trendingWordsShowMobEvent.LJJLIIIJ(LJJJI().getRequestId());
                        trendingWordsShowMobEvent.post();
                    }
                }
            }
        }
    }

    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    public final void onChange(BreakPointUpdate breakPointUpdate) {
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        this.p = true;
    }

    public final void LJJJJJL(int i) {
        List<SuggestOneWord> list;
        int size;
        float fMeasureText;
        String str;
        float fMeasureText2;
        boolean z;
        String str2;
        float fMeasureText3;
        List<SuggestOneWord> list2;
        SuggestOneWord suggestOneWord;
        List<SuggestOneWord> list3;
        SuggestOneWord suggestOneWord2;
        TextPaint paint;
        C1074550dxa c1074550dxa = this.k;
        if (c1074550dxa != null) {
            c1074550dxa.a = 0;
            RelatedSearchBarPresenter relatedSearchBarPresenter = c1074550dxa.b;
            relatedSearchBarPresenter.l = C1071730dt2.LIZIZ(relatedSearchBarPresenter.LJJJI());
            SuggestWord suggestWord = c1074550dxa.b.l;
            if (suggestWord != null && (list = suggestWord.words) != null && (size = list.size()) >= 1) {
                float f = i;
                DuxTextView duxTextView = c1074550dxa.b.i;
                if (duxTextView != null && (paint = duxTextView.getPaint()) != null) {
                    fMeasureText = paint.measureText("相关搜索");
                } else {
                    fMeasureText = 0.0f;
                }
                float fLIZ = f - (fMeasureText + C938603ev.LIZ(24));
                TextView textView = new TextView(c1074550dxa.b.getContext());
                textView.setTextSize(0, c1074550dxa.b.u);
                TextPaint paint2 = textView.getPaint();
                SuggestWord suggestWord2 = c1074550dxa.b.l;
                if (suggestWord2 != null && (list3 = suggestWord2.words) != null && (suggestOneWord2 = list3.get(0)) != null) {
                    str = suggestOneWord2.word;
                } else {
                    str = null;
                }
                if (paint2 != null) {
                    fMeasureText2 = paint2.measureText(str);
                } else {
                    fMeasureText2 = 0.0f;
                }
                float fLIZ2 = fLIZ - C938603ev.LIZ((c1074550dxa.b.f8634t + 8) + 8);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("第一个词超过宽度: ");
                if (fMeasureText2 > fLIZ2) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", maxItemStringWidth: ");
                sb.append(fLIZ2);
                StringBuilderCache.release(sb);
                if (fMeasureText2 > fLIZ2) {
                    c1074550dxa.b.s = paint2.breakText(str, true, fLIZ2, null);
                    c1074550dxa.b.r = 1;
                    c1074550dxa.a = 0;
                } else {
                    c1074550dxa.b.s = 0;
                    int i2 = 1;
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        SuggestWord suggestWord3 = c1074550dxa.b.l;
                        if (suggestWord3 != null && (list2 = suggestWord3.words) != null && (suggestOneWord = list2.get(i2)) != null) {
                            str2 = suggestOneWord.word;
                        } else {
                            str2 = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(str2)) {
                            if (paint2 != null) {
                                fMeasureText3 = paint2.measureText(str2);
                            } else {
                                fMeasureText3 = 0.0f;
                            }
                            if (fMeasureText3 + fMeasureText2 + (c1074550dxa.b.f8634t * 2) + C938603ev.LIZ(56) <= fLIZ) {
                                c1074550dxa.b.r = 2;
                                c1074550dxa.a = i2;
                                break;
                            } else {
                                c1074550dxa.b.r = 1;
                                c1074550dxa.a = 0;
                            }
                        }
                        i2++;
                    }
                }
                c1074550dxa.notifyDataSetChanged();
            }
        }
    }

    public static void LJJJJIZL(Aweme aweme, String virImpressionExtraInfo, List list) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(virImpressionExtraInfo, "virImpressionExtraInfo");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(virImpressionExtraInfo);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String wordOfOneWord = ((InterfaceC21579719Qq) it.next()).getWordOfOneWord();
                if (wordOfOneWord != null) {
                    linkedHashSet.add(wordOfOneWord);
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
            String aid = aweme.getAid();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("keywords_feed_bar", linkedHashSet);
            linkedHashMap.put("impression_extra_feed_bar", linkedHashSet2);
            iSearchServiceLIZ.LLILL(aid, linkedHashMap, false);
        }
    }
}
