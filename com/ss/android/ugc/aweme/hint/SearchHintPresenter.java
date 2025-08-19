package com.ss.android.ugc.aweme.hint;

import X.C000H;
import X.C0Z1B;
import X.C0ZDI;
import X.C1162890gG4;
import X.C1163810gHY;
import X.C1166810gMO;
import X.C1166820gMP;
import X.C1167880gO7;
import X.C1168140gOX;
import X.C1169910gRO;
import X.C189500hO;
import X.C210500km;
import X.InterfaceC1165640gKV;
import Y.ACallableS406S0100000_19;
import Y.ACallableS413S0100000_26;
import Y.AContinuationS310S0200000_26;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchHintIconControlSettings;
import com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.hint.SearchHintPresenter;
import com.ss.android.ugc.aweme.search.SearchMaskMobParams;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceDegradationAB;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchHintPresenter implements Observer<C1166810gMO>, ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final InterfaceC1165640gKV b;
    public final SearchHintViewModel c;
    public Word d;
    public boolean e;
    public final boolean f;
    public final AObjectS164S0100000_26 g;
    public final Lazy h;
    public final boolean i;
    public final String j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestory();
        } else if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestory() {
        if (this.f) {
            SearchAdvanceNetRequestPresenter.LIZ.removeObserver(this.g);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    public final String LIZIZ() {
        if (PrivacySearchManager.LIZIZ()) {
            return C189500hO.LIZ;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(this.a.getActivity());
        if (searchEnterParamLJIJJLI != null && !TextUtils.isEmpty(searchEnterParamLJIJJLI.getDisplayHint())) {
            return searchEnterParamLJIJJLI.getDisplayHint();
        }
        return LIZ();
    }

    public final String LIZ() {
        String displayHint;
        SearchEnterParam searchEnterParamLJIJJLI;
        SearchEnterParam searchEnterParamLJIJJLI2 = C1168140gOX.LJIJJLI(this.a.getActivity());
        if (searchEnterParamLJIJJLI2 != null && !TextUtils.isEmpty(searchEnterParamLJIJJLI2.getDisplayHint())) {
            return searchEnterParamLJIJJLI2.getDisplayHint();
        }
        SearchEnterParam searchEnterParamLJIJJLI3 = C1168140gOX.LJIJJLI(this.a.getActivity());
        if (searchEnterParamLJIJJLI3 != null) {
            displayHint = searchEnterParamLJIJJLI3.getDisplayHint();
        } else {
            displayHint = null;
        }
        if (TextUtils.isEmpty(displayHint) && C1168140gOX.LJIILIIL(this.a.getContext()) && (searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(this.a.getActivity())) != null && Intrinsics.areEqual(searchEnterParamLJIJJLI.isLifeActivity(), Boolean.TRUE)) {
            return C000H.LIZ;
        }
        if (this.f) {
            return C189500hO.LIZ;
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (X.C1168060gOP.LIZIZ(r2).LJIJJLI(r2) == false) goto L20;
     */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_CREATE)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hint.SearchHintPresenter.onCreate():void");
    }

    public final void LIZJ(final C1167880gO7 c1167880gO7) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Runnable runnable = new Runnable() { // from class: X.0gMS
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00d2  */
            /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 246
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1166850gMS.run():void");
            }
        };
        Runnable runnable2 = new Runnable() { // from class: X.0gMR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String videoPhWordInfo;
                String videoPhWordInfo2;
                String strOptString;
                String recallSource;
                String sarFrom;
                String searchStyle;
                String recommendReason;
                String searchPassParamsStruct;
                String recommendReason2;
                CommentExtraInfo extraInfo;
                CommentExtraInfo extraInfo2;
                String strLIZJ;
                if (objectRef.element == null) {
                    return;
                }
                Word word = objectRef2.element;
                if (word != null && word.getWord() != null) {
                    SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(this.a.getActivity());
                    DefaultPathUtils defaultPathUtils = DefaultPathUtils.INSTANCE;
                    if (searchEnterParamLJIJJLI != null) {
                        videoPhWordInfo = searchEnterParamLJIJJLI.getVideoPhWordInfo();
                    } else {
                        videoPhWordInfo = null;
                    }
                    if (defaultPathUtils.isNotNullOrEmpty(videoPhWordInfo)) {
                        try {
                            if (searchEnterParamLJIJJLI != null) {
                                videoPhWordInfo2 = searchEnterParamLJIJJLI.getVideoPhWordInfo();
                            } else {
                                videoPhWordInfo2 = null;
                            }
                            strOptString = new JSONObject(videoPhWordInfo2).optString("box_impr_id");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hin.SearchHintPresenter$handleSearchAdvanceResponse$callInUI$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else {
                        strOptString = null;
                    }
                    String word2 = word.getWord();
                    String id = word.getId();
                    String str = "";
                    if (id == null) {
                        id = "";
                    }
                    SuggestWordResponse suggestWordResponse = objectRef.element;
                    if (suggestWordResponse != null && (strLIZJ = suggestWordResponse.LIZJ()) != null) {
                        str = strLIZJ;
                    }
                    Params params = word.getParams();
                    if (params != null) {
                        recallSource = params.getRecallSource();
                    } else {
                        recallSource = null;
                    }
                    String str2 = objectRef3.element;
                    Params params2 = word.getParams();
                    if (params2 != null && (extraInfo2 = params2.getExtraInfo()) != null) {
                        sarFrom = extraInfo2.getSarFrom();
                    } else {
                        sarFrom = null;
                    }
                    C1166810gMO c1166810gMO = new C1166810gMO(word2, id, str, linkedHashSet, recallSource, linkedHashSet2, null, null, null, null, null, null, null, str2, null, sarFrom, null, false, "from_native_update", null, null, strOptString, 14376896);
                    if (C1168140gOX.LJIILIIL(this.a.getContext())) {
                        Params params3 = word.getParams();
                        if (params3 != null) {
                            recommendReason = params3.getRecommendReason();
                        } else {
                            recommendReason = null;
                        }
                        c1166810gMO.LJIILJJIL = GsonUtil.toJson(MapsKt__MapsJVMKt.mapOf(new Pair("recommend_reason", recommendReason)));
                        Params params4 = word.getParams();
                        if (params4 != null && (extraInfo = params4.getExtraInfo()) != null) {
                            searchPassParamsStruct = extraInfo.getSearchPassParamsStruct();
                        } else {
                            searchPassParamsStruct = null;
                        }
                        c1166810gMO.LJIL = searchPassParamsStruct;
                        Params params5 = word.getParams();
                        if (params5 != null) {
                            recommendReason2 = params5.getRecommendReason();
                        } else {
                            recommendReason2 = null;
                        }
                        c1166810gMO.LJJ = recommendReason2;
                    }
                    word.getWord();
                    Map<String, C0ZDI> map = C1163810gHY.LIZ;
                    Context context = this.a.getContext();
                    if (context != null && C1162890gG4.LIZJ(context) && TextUtils.isEmpty(c1166810gMO.LJIJJ)) {
                        c1166810gMO.LJIJJ = C1162890gG4.LIZIZ(context);
                    }
                    this.LJ(c1166810gMO);
                    NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
                    SearchAdvanceNetRequestPresenter.LJIIIZ = System.currentTimeMillis();
                    C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
                    if (searchEnterParamLJIJJLI != null) {
                        searchStyle = searchEnterParamLJIJJLI.getSearchStyle();
                    } else {
                        searchStyle = null;
                    }
                    C1167380gNJ c1167380gNJ = C1168440gP1.LIZJ;
                    if (c1167380gNJ != null) {
                        c1167380gNJ.LJI = searchStyle;
                        c1167380gNJ.LJFF = System.currentTimeMillis();
                    }
                    C1167380gNJ c1167380gNJ2 = C1168440gP1.LIZJ;
                    C1168440gP1.LIZJ = null;
                    Task.callInBackground(new ACallableS413S0100000_26(c1167380gNJ2, 25));
                    return;
                }
                SearchHintPresenter searchHintPresenter = this;
                searchHintPresenter.LJ(new C1166810gMO(searchHintPresenter.LIZ(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 16777214));
            }
        };
        if (SearchStartupPerfOptExperiment.LIZIZ.LIZ()) {
            Task.callInBackground(new ACallableS406S0100000_19(runnable, 35)).continueWith(new AContinuationS310S0200000_26(this, runnable2, 2), Task.UI_THREAD_EXECUTOR);
            return;
        }
        runnable.run();
        if (Intrinsics.areEqual(this.h.getValue(), "homepage_hot")) {
            SearchPerformanceDegradationAB.LIZJ("placeholder", "net_to_end", runnable2);
        } else {
            runnable2.run();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6, r0) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r3 = "getString(...)"
            boolean r0 = X.C176900fM.LIZ
            if (r0 == 0) goto L7a
            r4 = 1
            androidx.fragment.app.Fragment r0 = r5.a     // Catch: java.lang.Exception -> L67
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L7a
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)     // Catch: java.lang.Exception -> L67
            java.lang.Class<X.0gIs> r0 = X.C1164630gIs.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)     // Catch: java.lang.Exception -> L67
            X.0gIs r0 = (X.C1164630gIs) r0     // Catch: java.lang.Exception -> L67
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r2 = r0.a     // Catch: java.lang.Exception -> L67
            if (r2 == 0) goto L7a
            java.lang.String r1 = r2.getEnterSearchFrom()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "personal_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L7a
            java.lang.String r1 = r2.getEnterFromSecond()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "personal_homepage_history"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.discover.model.ViewedHistorySearchHistoryManager r0 = com.ss.android.ugc.aweme.discover.model.ViewedHistorySearchHistoryManager.INSTANCE     // Catch: java.lang.Exception -> L67
            r0.getClass()     // Catch: java.lang.Exception -> L67
            com.bytedance.ies.ugc.appcontext.AppContextManager r2 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Exception -> L67
            android.content.Context r1 = r2.getApplicationContext()     // Catch: java.lang.Exception -> L67
            r0 = 2131851761(0x7f1179f1, float:1.9337122E38)
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Exception -> L67
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)     // Catch: java.lang.Exception -> L67
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L66
            android.content.Context r1 = r2.getApplicationContext()     // Catch: java.lang.Exception -> L67
            r0 = 2131851748(0x7f1179e4, float:1.9337095E38)
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Exception -> L67
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)     // Catch: java.lang.Exception -> L67
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L7a
        L66:
            return r4
        L67:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.hin.sea199"
            java.lang.String r0 = "isDisplayHintInPersonalHomepageHistory"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "SearchHintPresenter"
            java.lang.String r0 = "isDisplayHintInPersonalHomepageHistory ex:"
            X.C1181120gjT.LIZJ(r1, r0, r4)
        L7a:
            java.lang.String r0 = r5.LIZIZ()
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hint.SearchHintPresenter.LIZLLL(java.lang.String):boolean");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        final C1166810gMO t2 = (C1166810gMO) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        final BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) this.b;
        baseDiscoveryAndSearchFragment.getClass();
        final String str = t2.LIZ;
        final String str2 = t2.LIZIZ;
        boolean zEquals = TextUtils.equals(str, baseDiscoveryAndSearchFragment.f.getHint());
        if (!TextUtils.isEmpty(t2.LJIIJJI)) {
            baseDiscoveryAndSearchFragment.f.setHint(t2.LJIIJJI);
        } else {
            baseDiscoveryAndSearchFragment.f.setHint(str);
        }
        if (SearchHintIconControlSettings.LIZ()) {
            List<String> list = SearchHintIconStrategy.LIZ;
            SearchHintIconStrategy.LJFF(baseDiscoveryAndSearchFragment.f, t2, Boolean.FALSE);
        }
        SearchMaskMobParams.LJI(baseDiscoveryAndSearchFragment.OV(), "keywords_recom");
        SearchMaskMobParams.LJI(baseDiscoveryAndSearchFragment.OV(), "impression_extra_recom");
        Set<String> set = t2.LIZLLL;
        HashMap map = new HashMap();
        if (!CollectionUtils.isEmpty(set)) {
            map.put("keywords_recom", set);
        }
        map.put("impression_extra_recom", t2.LJFF);
        SearchMaskMobParams.LJIIIIZZ(baseDiscoveryAndSearchFragment.OV(), map, false);
        if (C210500km.LIZ) {
            if (t2.LJIIZILJ || baseDiscoveryAndSearchFragment.E.LIZLLL(str)) {
                return;
            }
        } else if (zEquals || baseDiscoveryAndSearchFragment.E.LIZLLL(str)) {
            return;
        }
        baseDiscoveryAndSearchFragment.E.d = new Word(str2, str, t2.LIZJ);
        Runnable runnable = new Runnable() { // from class: X.0gIf
            @Override // java.lang.Runnable
            public final void run() {
                BaseDiscoveryAndSearchFragment.uV(baseDiscoveryAndSearchFragment, str, t2, str2);
            }
        };
        if (SearchStartupPerfOptExperiment.LIZJ) {
            if (SearchStartupPerfOptExperiment.isEnableV3) {
                Task.callInBackground(new ACallableS413S0100000_26(runnable, 8));
                return;
            } else {
                C1169910gRO.LIZIZ(runnable);
                return;
            }
        }
        runnable.run();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(C1166820gMP event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        if (C1162890gG4.LIZJ(this.a.getContext())) {
            String strLIZIZ = C1162890gG4.LIZIZ(this.a.getContext());
            if (!TextUtils.isEmpty(strLIZIZ) && !TextUtils.isEmpty(event.LJIJ) && !TextUtils.equals(event.LJIJ, strLIZIZ)) {
                return;
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        JSONArray jSONArray = event.LIZLLL;
        if (jSONArray != null) {
            C0Z1B.LIZ(jSONArray, new ALambdaS888S0100000_4(linkedHashSet, (Set<String>) 254));
        }
        if (C1168140gOX.LIZJ(this.a.getContext())) {
            str = event.LJIILLIIL;
        } else {
            str = null;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        String str2 = event.LJ;
        if (str2 != null) {
            linkedHashSet2.add(str2);
        }
        String str3 = event.LIZ;
        String str4 = event.LIZIZ;
        String str5 = event.LIZJ;
        String str6 = event.LJFF;
        String str7 = event.LJIIJJI;
        String str8 = event.LJIIL;
        String str9 = str;
        final C1166810gMO c1166810gMO = new C1166810gMO(str3, str4, str5, linkedHashSet, str6, linkedHashSet2, event.LJI, event.LJII, event.LJIIIIZZ, event.LJIIIZ, event.LJIIJ, str7, str8, event.LJIILIIL, event.LJIILJJIL, event.LJIILL, str9, false, "from_lynx_update", event.LJIIZILJ, event.LJIJ, null, 14811136);
        if (Intrinsics.areEqual(this.h.getValue(), "homepage_hot")) {
            SearchPerformanceDegradationAB.LIZJ("placeholder", "net_to_end", new Runnable() { // from class: X.0gMQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ(c1166810gMO);
                }
            });
        } else {
            LJ(c1166810gMO);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015b A[PHI: r17
      0x015b: PHI (r17v2 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String) binds: [B:68:0x0159, B:66:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1166810gMO r32) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hint.SearchHintPresenter.LJ(X.0gMO):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchHintPresenter(androidx.fragment.app.Fragment r7, X.InterfaceC1165640gKV r8) {
        /*
            r6 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "hintView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6.<init>()
            r6.a = r7
            r6.b = r8
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r7)
            java.lang.Class<com.ss.android.ugc.aweme.hint.SearchHintViewModel> r0 = com.ss.android.ugc.aweme.hint.SearchHintViewModel.class
            androidx.lifecycle.ViewModel r2 = r1.get(r0)
            com.ss.android.ugc.aweme.hint.SearchHintViewModel r2 = (com.ss.android.ugc.aweme.hint.SearchHintViewModel) r2
            r6.c = r2
            r3 = 1
            r6.e = r3
            boolean r0 = X.C210100ki.LIZ
            if (r0 == 0) goto Lbf
            android.content.Context r0 = r7.getContext()
            boolean r0 = X.C1168140gOX.LJIIJ(r0)
            if (r0 != 0) goto L6e
            android.content.Context r0 = r7.getContext()
            boolean r0 = X.C1168140gOX.LJI(r0)
            if (r0 != 0) goto L6e
            android.content.Context r1 = r7.getContext()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L64
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L64
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.Class<X.0gIs> r0 = X.C1164630gIs.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0gIs r0 = (X.C1164630gIs) r0
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.a
            if (r0 == 0) goto L64
            java.lang.String r1 = r0.getEnterSearchFrom()
            if (r1 == 0) goto L64
            java.lang.String r0 = "poi_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6e
        L64:
            android.content.Context r0 = r7.getContext()
            boolean r0 = X.C1168140gOX.LJIILIIL(r0)
            if (r0 == 0) goto Lbf
        L6e:
            r5 = 1
        L6f:
            r6.f = r5
            Y.AObjectS164S0100000_26 r4 = new Y.AObjectS164S0100000_26
            r0 = 92
            r4.<init>(r6, r0)
            r6.g = r4
            kotlin.jvm.internal.ALambdaS857S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS857S0100000_26
            r0 = 338(0x152, float:4.74E-43)
            r1.<init>(r6, r0)
            kotlin.Lazy r1 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r6.h = r1
            android.content.Context r0 = r7.getContext()
            boolean r0 = X.C1168140gOX.LJIILIIL(r0)
            if (r0 == 0) goto Lbd
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.PoiSearchBarGuessSseExp.LIZ()
            if (r0 == 0) goto Lbd
        L97:
            r6.i = r3
            X.0gx0 r0 = X.C1189510gx0.LIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = X.C1189510gx0.LIZ(r0)
            r6.j = r0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r2.Yk1()
            r0.observe(r7, r6)
            androidx.lifecycle.Lifecycle r0 = r7.getLifecycle()
            r0.addObserver(r6)
            if (r5 == 0) goto Lbc
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r0 = com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter.LIZ
            r0.observe(r7, r4)
        Lbc:
            return
        Lbd:
            r3 = 0
            goto L97
        Lbf:
            r5 = 0
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hint.SearchHintPresenter.<init>(androidx.fragment.app.Fragment, X.0gKV):void");
    }
}
