package com.ss.android.ugc.aweme.discover.widget;

import X.C08WU;
import X.C0XNL;
import X.C0Y0G;
import X.C1170690gSe;
import X.C1176080gbL;
import X.C414401cZ;
import X.C860140Xhx;
import X.C866303Jy;
import X.C877210YMq;
import X.C938603ev;
import X.InterfaceC1179700ghB;
import Y.ACListenerS15S0201000_26;
import Y.ACallableS20S0301000_26;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchGuideSearchShowExperiment;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GuideSearchDataBindConfig;
import com.ss.android.ugc.aweme.discover.ui.PreventParentInterruptRecyclerView;
import com.ss.android.ugc.aweme.helper.ambient.ResourceHolder;
import com.ss.android.ugc.aweme.helper.ambient.appbar.IGuideSearchAmbientHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS145S0400000_26;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class GuideSearchHeadView extends FrameLayout {
    public static final /* synthetic */ int r = 0;
    public Map<Integer, View> a;
    public final Lazy b;
    public final GuideSearchAdapter c;
    public final Lazy d;
    public final Lazy e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public final Lazy h;
    public int i;
    public final boolean j;
    public Integer k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f9555m;
    public boolean n;
    public InterfaceC1179700ghB o;
    public SearchResultParam p;
    public View q;

    public void LJFF() {
    }

    public int getJsFilterId() {
        return R.layout.__res_0x7f0d321f;
    }

    public GuideSearchAdapter getAdapter() {
        return this.c;
    }

    public final int getGsItemWordsCount() {
        return this.i;
    }

    public final InterfaceC1179700ghB getItemClickListener() {
        return this.o;
    }

    public final Integer getMPageIndex() {
        return this.k;
    }

    public boolean getNeedItemDecoration() {
        return this.j;
    }

    public final String getOriginalKeyword() {
        return this.f9555m;
    }

    public final View getRoot() {
        return this.q;
    }

    public final String getSearchLabel() {
        return this.l;
    }

    public final SearchResultParam getSearchResultParam() {
        return this.p;
    }

    public final Function0<Unit> getTrendingShowMobFunc() {
        return this.f;
    }

    public final Function0<Unit> getTrendingWordsMaskShowMobFunc() {
        return this.g;
    }

    public class GuideSearchAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public final Lazy a;
        public final Lazy b;
        public List<GuideSearchWord> c;
        public List<GuideSearchWord> d;
        public GuideSearchWordsExtra e;
        public ResourceHolder f;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            List<GuideSearchWord> list = this.c;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LLLLIL() {
            /*
                Method dump skipped, instructions count: 281
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.GuideSearchAdapter.LLLLIL():void");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return this.c.get(i).getViewType();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onAttachedToRecyclerView(recyclerView);
            boolean z = C1170690gSe.LIZ;
            if (C1170690gSe.LIZ) {
                recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 8);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
            int iIndexOf;
            Intrinsics.checkNotNullParameter(holder, "holder");
            GuideSearchWord guideSearchWord = ((GuideSearchViewHolder) holder).d;
            if (guideSearchWord != null && (iIndexOf = this.d.indexOf(guideSearchWord)) >= 0 && !GuideSearchHeadView.this.getAlreadyMobWords().contains(guideSearchWord)) {
                GuideSearchHeadView guideSearchHeadView = GuideSearchHeadView.this;
                if (!guideSearchHeadView.n) {
                    guideSearchHeadView.getAlreadyMobWords().add(guideSearchWord);
                    GuideSearchHeadView.this.LJIILIIL(guideSearchWord, iIndexOf, this.e);
                }
            }
        }

        public GuideSearchAdapter() {
            MutableLiveData<Boolean> mutableLiveData;
            Lazy lazyLIZ = C414401cZ.LIZ(new ALambdaS852S0100000_21(GuideSearchHeadView.this, 756));
            this.a = lazyLIZ;
            this.b = C414401cZ.LIZ(new ALambdaS852S0100000_21(GuideSearchHeadView.this, 757));
            this.c = new ArrayList();
            this.d = new ArrayList();
            C1176080gbL c1176080gbL = (C1176080gbL) lazyLIZ.getValue();
            if (c1176080gbL != null && (mutableLiveData = c1176080gbL.d) != null) {
                Context context = GuideSearchHeadView.this.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                mutableLiveData.observe((ComponentActivity) context, new C866303Jy(new ALambdaS910S0100000_26(this, 108)));
            }
            LLLLIL();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new GuideSearchViewHolder((View) new ALambdaS857S0100000_26(parent, 233).invoke(), GuideSearchHeadView.this.getSearchLabel(), this.f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS15S0201000_26(this, GuideSearchHeadView.this, i, 1));
            GuideSearchWord guideSearchWord = this.c.get(i);
            GuideSearchHeadView.this.getListView().getScrollState();
            ((GuideSearchViewHolder) holder).h2(guideSearchWord);
        }

        public void LLLLJI(List<GuideSearchWord> list, GuideSearchWordsExtra guideSearchWordsExtra) {
            List<GuideSearchWord> arrayList;
            ArrayList arrayList2;
            if (GuideSearchHeadView.this.n || list == null) {
                arrayList = new ArrayList<>();
            } else {
                arrayList = list;
            }
            this.c = arrayList;
            if (list != null) {
                arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((GuideSearchWord) obj).getShouldMob()) {
                        arrayList2.add(obj);
                    }
                }
            } else {
                arrayList2 = new ArrayList();
            }
            this.d = arrayList2;
            this.e = guideSearchWordsExtra;
            notifyDataSetChanged();
            GuideSearchHeadView guideSearchHeadView = GuideSearchHeadView.this;
            if (guideSearchHeadView.n) {
                guideSearchHeadView.setTrendingWordsMaskShowMobFunc(new ALambdaS300S0300000_26(guideSearchHeadView, this, guideSearchWordsExtra, 0));
            }
        }
    }

    public final HashSet<GuideSearchWord> getAlreadyMobWords() {
        return (HashSet) this.e.getValue();
    }

    public final LinearLayoutManager getLayoutManager() {
        return (LinearLayoutManager) this.d.getValue();
    }

    public final PreventParentInterruptRecyclerView getListView() {
        return (PreventParentInterruptRecyclerView) this.b.getValue();
    }

    public final SearchEnterParam getSearchEnterParam() {
        return (SearchEnterParam) this.h.getValue();
    }

    public void LJIIIIZZ() {
        if (C860140Xhx.LIZ()) {
            PreventParentInterruptRecyclerView listView = getListView();
            ViewGroup.LayoutParams layoutParams = getListView().getLayoutParams();
            layoutParams.height = (int) C938603ev.LIZ(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(listView, layoutParams);
        }
    }

    public void LJIIJ() {
        boolean z;
        getListView().scrollToPosition(0);
        RecyclerView.Adapter adapter = getListView().getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.GuideSearchAdapter");
        GuideSearchAdapter guideSearchAdapter = (GuideSearchAdapter) adapter;
        int i = 0;
        for (Object obj : guideSearchAdapter.c) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GuideSearchWord guideSearchWord = (GuideSearchWord) obj;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (guideSearchWord.getSelected() != z) {
                guideSearchAdapter.notifyItemChanged(i);
                guideSearchWord.setSelected(z);
            }
            i = i2;
        }
    }

    public final void setGsItemWordsCount(int i) {
        this.i = i;
    }

    public final void setItemClickListener(InterfaceC1179700ghB interfaceC1179700ghB) {
        this.o = interfaceC1179700ghB;
    }

    public final void setMPageIndex(Integer num) {
        this.k = num;
    }

    public final void setOriginalKeyword(String str) {
        this.f9555m = str;
    }

    public final void setSearchLabel(String str) {
        this.l = str;
    }

    public final void setSearchResultParam(SearchResultParam searchResultParam) {
        this.p = searchResultParam;
    }

    public final void setTrendingShowMobFunc(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setTrendingWordsMaskShowMobFunc(Function0<Unit> function0) {
        this.g = function0;
    }

    public /* synthetic */ GuideSearchHeadView(Context context) {
        this(context, null, 0);
    }

    public final void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.q = view;
    }

    public View LIZJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.recycler_view));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.recycler_view), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final String LJII(String str) {
        SearchResultParam searchResultParamLJIL;
        String clientServerExtra;
        String strOptString = null;
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                searchResultParamLJIL = iSearchBusinessServiceLIZIZ.LJIL(getContext());
            } else {
                searchResultParamLJIL = null;
            }
            try {
                if (searchResultParamLJIL == null || (clientServerExtra = searchResultParamLJIL.getClientServerExtra()) == null) {
                    clientServerExtra = "";
                }
                strOptString = new JSONObject(clientServerExtra).optString("sub_words_source");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.gui9", "gsubwor1sofcse", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return strOptString;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.gui9", "com_ss_android_ugc_aweme_discover_widget_GuideSearchHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static class GuideSearchViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int j = 0;
        public final String a;
        public final ResourceHolder b;
        public final DmtTextView c;
        public GuideSearchWord d;
        public final Lazy e;
        public final Lazy f;
        public final Lazy g;
        public final Lazy h;
        public IGuideSearchAmbientHelper i;

        /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void h2(com.ss.android.ugc.aweme.discover.model.GuideSearchWord r14) {
            /*
                Method dump skipped, instructions count: 446
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.GuideSearchViewHolder.h2(com.ss.android.ugc.aweme.discover.model.GuideSearchWord):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuideSearchViewHolder(View itemView, String str, ResourceHolder resourceHolder) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.a = str;
            this.b = resourceHolder;
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3lo_res_0x7f0ac033);
            C0Y0G.LIZ(dmtTextView);
            if (SearchLargeFontModelAB.LIZ()) {
                dmtTextView.setTextSize(1, C08WU.LIZ(13.0f));
                ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
                layoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), UnitUtils.dp2px(4.0d), dmtTextView.getPaddingRight(), UnitUtils.dp2px(4.0d));
            }
            this.c = dmtTextView;
            this.e = C414401cZ.LIZ(new ALambdaS857S0100000_26(itemView, 235));
            this.f = C414401cZ.LIZ(new ALambdaS832S0100000_1(itemView, BalanceExecutionNormalLow.ID));
            this.g = C414401cZ.LIZ(new ALambdaS857S0100000_26(itemView, 236));
            this.h = C414401cZ.LIZ(new ALambdaS857S0100000_26(itemView, 234));
            if (C860140Xhx.LIZ()) {
                ViewGroup.LayoutParams layoutParams2 = dmtTextView.getLayoutParams();
                if (layoutParams2 != null) {
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        int iLIZ = (int) C938603ev.LIZ(10);
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, iLIZ, marginLayoutParams.rightMargin, iLIZ);
                    }
                } else {
                    layoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams2);
            }
        }
    }

    public void LJI(GuideSearchWord word, GuideSearchWordsExtra guideSearchWordsExtra) {
        Intrinsics.checkNotNullParameter(word, "word");
        InterfaceC1179700ghB interfaceC1179700ghB = this.o;
        if (interfaceC1179700ghB != null) {
            interfaceC1179700ghB.Cl(word, guideSearchWordsExtra, null);
        }
    }

    public void LJIILJJIL(int i, int i2) {
        getListView().smoothScrollBy(i, 0);
    }

    public void LJIIJJI(GuideSearchWord word, int i, GuideSearchWordsExtra guideSearchWordsExtra) {
        Intrinsics.checkNotNullParameter(word, "word");
        Task.callInBackground(new ACallableS20S0301000_26(i, word, guideSearchWordsExtra, this, 0));
    }

    public void LJIIL(List<GuideSearchWord> wordList, GuideSearchWordsExtra guideSearchWordsExtra, int i) {
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Task.callInBackground(new ACallableS20S0301000_26(this, (GuideSearchHeadView) guideSearchWordsExtra, (GuideSearchWordsExtra) i, (int) wordList, (List<GuideSearchWord>) 1));
    }

    public void LJIILIIL(GuideSearchWord word, int i, GuideSearchWordsExtra guideSearchWordsExtra) {
        Intrinsics.checkNotNullParameter(word, "word");
        Task.callInBackground(new ACallableS20S0301000_26(i, word, guideSearchWordsExtra, this, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideSearchHeadView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = C414401cZ.LIZ(new ALambdaS857S0100000_26(this, 238));
        this.c = new GuideSearchAdapter();
        this.d = C414401cZ.LIZ(new ALambdaS857S0100000_26(context, 237));
        this.e = C414401cZ.LIZ(AFLambdaS324S0000000_26.get$arr$(269));
        this.h = C414401cZ.LIZ(new ALambdaS857S0100000_26(context, 239));
        this.i = SettingsManager.getInstance().getIntValue("guide_search_item_len", 15);
        this.j = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getJsFilterId(), this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        getListView().setLayoutManager(getLayoutManager());
        getListView().setAdapter(getAdapter());
        getListView().setItemAnimator(null);
        if (getNeedItemDecoration()) {
            PreventParentInterruptRecyclerView listView = getListView();
            final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
            final int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 16.0f);
            listView.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px, iDip2Px2) { // from class: X.0QRn
                public final int a;
                public final int b;

                {
                    this.a = iDip2Px;
                    this.b = iDip2Px2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) == 0) {
                        outRect.left = this.b;
                    }
                    outRect.right = this.a;
                }
            });
        }
        if (this.i == 0) {
            this.i = 15;
        }
        LJIIIIZZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.aweme.discover.model.GuideSearchWord> LJIIIZ(java.util.List<com.ss.android.ugc.aweme.discover.model.GuideSearchWord> r10, com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r0 = "wordList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "originalKeyword"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r10)
            android.content.Context r5 = r9.getContext()
            r8 = 0
            if (r11 == 0) goto Le5
            java.lang.String r1 = r11.getType()
        L19:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 0
            r2 = 1
            if (r0 == 0) goto Lc4
            java.lang.String r5 = r11.getHintText()
            if (r5 == 0) goto L53
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto L53
            com.ss.android.ugc.aweme.discover.model.GuideSearchWord r1 = new com.ss.android.ugc.aweme.discover.model.GuideSearchWord
            r0 = 3
            r1.<init>(r0)
            r1.setShouldMob(r3)
            r1.setHeader(r2)
            r1.setWord(r5)
            r1.setSelectable(r3)
        L41:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r10)
            com.ss.android.ugc.aweme.discover.model.GuideSearchWord r0 = (com.ss.android.ugc.aweme.discover.model.GuideSearchWord) r0
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.getQueryId()
        L4d:
            r1.setQueryId(r0)
            r4.add(r3, r1)
        L53:
            java.util.Iterator r7 = r4.iterator()
        L57:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Le8
            java.lang.Object r5 = r7.next()
            com.ss.android.ugc.aweme.discover.model.GuideSearchWord r5 = (com.ss.android.ugc.aweme.discover.model.GuideSearchWord) r5
            java.lang.String r0 = r5.getWord()
            r5.setViewWord(r0)
            java.lang.String r0 = r5.getViewWord()
            if (r0 == 0) goto Lc0
            int r6 = r0.length()
        L74:
            int r1 = r9.i
            int r0 = r1 + (-1)
            if (r6 <= r0) goto Lbb
            int r0 = r1 + (-1)
            if (r0 <= 0) goto Lbb
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = r5.getViewWord()
            if (r1 == 0) goto Lb9
            int r0 = r9.i
            int r0 = r0 - r2
            java.lang.String r1 = r1.substring(r3, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L94:
            r6.append(r1)
            java.lang.String r0 = "..."
            r6.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
        La0:
            r5.setViewWord(r0)
            if (r11 == 0) goto L57
            boolean r0 = r11.getShouldBindSelect()
            if (r0 != r2) goto L57
            java.lang.String r0 = r5.getWord()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 == 0) goto L57
            r5.setSelected(r2)
            goto L57
        Lb9:
            r1 = r8
            goto L94
        Lbb:
            java.lang.String r0 = r5.getViewWord()
            goto La0
        Lc0:
            r6 = 0
            goto L74
        Lc2:
            r0 = r8
            goto L4d
        Lc4:
            com.ss.android.ugc.aweme.discover.model.GuideSearchWord r1 = new com.ss.android.ugc.aweme.discover.model.GuideSearchWord
            r0 = 1
            r1.<init>(r0)
            r1.setShouldMob(r3)
            r1.setHeader(r2)
            if (r5 == 0) goto Ldb
            r0 = 2131851554(0x7f117922, float:1.9336702E38)
            java.lang.String r0 = r5.getString(r0)
            if (r0 != 0) goto Ldd
        Ldb:
            java.lang.String r0 = ""
        Ldd:
            r1.setWord(r0)
            r1.setSelected(r2)
            goto L41
        Le5:
            r1 = r8
            goto L19
        Le8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.LJIIIZ(java.util.List, com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra, java.lang.String):java.util.List");
    }

    public void LIZLLL(List<GuideSearchWord> wordList, GuideSearchWordsExtra guideSearchWordsExtra, GuideSearchDataBindConfig guideSearchDataBindConfig, String originalKeyword, String str, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Intrinsics.checkNotNullParameter(originalKeyword, "originalKeyword");
        this.n = z;
        if ((SearchGuideSearchShowExperiment.LIZ() && !z2) || !SearchGuideSearchShowExperiment.LIZ()) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            setVisibility(i);
        }
        getAlreadyMobWords().clear();
        this.f9555m = originalKeyword;
        this.l = str;
        List<GuideSearchWord> listLJIIIZ = LJIIIZ(wordList, guideSearchWordsExtra, originalKeyword);
        getAdapter().LLLLJI(listLJIIIZ, guideSearchWordsExtra);
        getListView().scrollToPosition(0);
        this.f = new ALambdaS145S0400000_26((List) wordList, (List<GuideSearchWord>) this, (GuideSearchHeadView) listLJIIIZ, (List<GuideSearchWord>) guideSearchWordsExtra, (GuideSearchWordsExtra) 2);
    }
}
