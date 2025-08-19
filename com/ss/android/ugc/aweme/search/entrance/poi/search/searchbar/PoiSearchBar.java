package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import X.C01Q6;
import X.C08DE;
import X.C0VSS;
import X.C0XNL;
import X.C1001590c3u;
import X.C1002150c4o;
import X.C1002310c54;
import X.C1003510c70;
import X.C1007870cE2;
import X.C1008860cFd;
import X.C1013020cML;
import X.C1015870cQw;
import X.C1179030gg6;
import X.C1181130gjU;
import X.C1189210gwW;
import X.C1189460gwv;
import X.C1189480gwx;
import X.C1189510gx0;
import X.C1189540gx3;
import X.C1189550gx4;
import X.C1189590gx8;
import X.C1189600gx9;
import X.C1189620gxB;
import X.C179300fk;
import X.C179400fl;
import X.C18NZ;
import X.C1IUN;
import X.C229900nu;
import X.C2401111IsM;
import X.C335801Bx;
import X.C414730G7w;
import X.C494901pY;
import X.C979750bUg;
import X.C987330bgu;
import X.C987410bh2;
import X.C987560bhH;
import X.C994240bs3;
import X.InterfaceC1189650gxE;
import X.InterfaceC1189660gxF;
import X.InterfaceC1219890hk0;
import X.InterfaceC497760JXf;
import X.InterfaceC987430bh4;
import X.RunnableC1002160c4p;
import X.ViewOnClickListenerC1225604k7;
import Y.ACallableS413S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordTimeCost;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.CustomColorConfig;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordCacheExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordPrefetchExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.LifeChannelGoldTaskExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.PoiSearchBarGuessSseExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGrouponSmartPredictConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGrouponSmartPredictConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPassLifeTrackerParamsExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchV1NearbyWordPenetrateParamToInterExp;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.AddNewNodeToRefreshSearchBarExperiment;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.FeedConsumeTimeExperiment;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.FeedScrollRefreshTypeExperiment;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.RefreshSearchBarTimeLimitExperiment;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.SearchForegroundRefreshCloseExperiment;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.SearchLifePrefetchIntermediateGeckoExperiment;
import com.ss.android.ugc.aweme.search.entrance.poi.search.intermediate.SearchLynxPrefetch;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.RenderFrequencyManager;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess.RequestSearchGuessWordViewModel;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess.SearchBarWordCacheManager;
import com.ss.android.ugc.aweme.search.guess.mob.SearchGuessSseMobEvent;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchPoiResultDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SerializableJson;
import com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService;
import com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartInData;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartOutData;
import com.ss.android.ugc.aweme.search.sse.SseNetworkManager;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS236S1100000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class PoiSearchBar extends FrameLayout implements InterfaceC497760JXf {
    public final C1189540gx3 A;
    public boolean B;
    public boolean C;
    public long C1;
    public final ArrayList<C1189210gwW> C2;
    public long D;
    public long E;
    public long F;
    public long G;
    public final Lazy G2;
    public long H;
    public String H0;
    public long H1;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f12108J;
    public long K;
    public long L;
    public final Lazy L0;
    public String L1;
    public long M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public long f12109O;
    public boolean P;
    public final Lazy P0;
    public int P1;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final Lazy T;
    public final Lazy T1;
    public String U;
    public String V;
    public final Lazy V0;
    public final Lazy V1;
    public boolean W;
    public final C1007870cE2 a;
    public final View.OnClickListener b;
    public long b1;
    public final Lazy b2;
    public Map<Integer, View> c;
    public final RequestSearchGuessWordViewModel d;
    public volatile InterfaceC1189660gxF e;
    public final Object f;
    public NearbyC2SearchStyleConfig g;
    public boolean g1;
    public int g2;
    public String h;
    public String i;
    public int j;
    public Map<String, String> k;
    public JSONObject l;

    /* renamed from: m, reason: collision with root package name */
    public Word f12110m;
    public String n;
    public String o;
    public boolean p;
    public boolean p1;
    public int p2;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12111t;
    public String u;
    public boolean u1;
    public int u2;
    public boolean v;
    public SuggestWordTimeCost v1;
    public final String v2;
    public boolean w;
    public String x;
    public SuggestWordTimeCost x1;
    public long x2;
    public C1003510c70 y;
    public boolean y1;
    public long y2;
    public final C1001590c3u z;

    @Override // X.InterfaceC497760JXf
    public View getLayout() {
        return this;
    }

    public final C1007870cE2 getConfig() {
        return this.a;
    }

    private final Gson getGson() {
        return (Gson) this.G2.getValue();
    }

    private final C1189600gx9 getLifeSearchParams() {
        return (C1189600gx9) this.f12111t.getValue();
    }

    private final String getLifeTraceParams() {
        String json = GsonUtil.toJson(C2401111IsM.LIZIZ.LIZLLL());
        if (json == null) {
            return "";
        }
        return json;
    }

    private final RenderFrequencyManager getRenderFrequencyManager() {
        return (RenderFrequencyManager) this.V0.getValue();
    }

    private final SearchBarWordCacheManager getSearchBarWordCacheManager() {
        return (SearchBarWordCacheManager) this.P0.getValue();
    }

    private final CopyOnWriteArrayList<InterfaceC987430bh4> getSearchFmpListeners() {
        return (CopyOnWriteArrayList) this.T.getValue();
    }

    private final C1189460gwv getSearchOuterBarLabelManager() {
        return (C1189460gwv) this.L0.getValue();
    }

    private final ISearchSmartTaskService getSmartTaskService() {
        return (ISearchSmartTaskService) this.T1.getValue();
    }

    public final FragmentActivity getActivity() {
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        return null;
    }

    @Override // X.InterfaceC497760JXf
    public int getCountToRefresh() {
        return SettingsManager.getInstance().getIntValue("refresh_search_bar_count", 10);
    }

    public int getFeedConsumeTime() {
        Lazy lazy = FeedConsumeTimeExperiment.LIZ;
        return ((Number) FeedConsumeTimeExperiment.LIZ.getValue()).intValue();
    }

    @Override // X.InterfaceC497760JXf
    public int getFeedLoadmoreCount() {
        return ((Number) FeedScrollRefreshTypeExperiment.LIZ.getValue()).intValue();
    }

    public final C1002150c4o getNearbyC2SearchBarService() {
        return (C1002150c4o) this.b2.getValue();
    }

    public final ISearchSmartMobService getSmartMobService() {
        return (ISearchSmartMobService) this.V1.getValue();
    }

    @Override // X.InterfaceC497760JXf
    public FrameLayout getTopLeftContainer() {
        return (FrameLayout) LIZ(R.id.lnf);
    }

    private final String getBusinessId() {
        String str = this.a.LIZ;
        if (Intrinsics.areEqual(str, "homepage_life")) {
            return "90285";
        }
        if (Intrinsics.areEqual(str, "life_dual_idpt")) {
            return "90290";
        }
        return "90145";
    }

    public final void LJIIZILJ() {
        C1003510c70 c1003510c70 = this.y;
        if (c1003510c70 != null) {
            DuxPopover duxPopover = c1003510c70.LIZ;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            c1003510c70.LIZ = null;
        }
        this.y = null;
    }

    public final String getEnterFromSecond() {
        String str;
        if (Intrinsics.areEqual(this.a.LIZ, "homepage_life") || (str = this.a.LIZJ) == null || str.length() == 0) {
            return "search_bar";
        }
        return str;
    }

    public final CharSequence getLabelType() {
        Params params;
        CommentExtraInfo extraInfo;
        String specialType;
        Word word = this.f12110m;
        if (word == null || (params = word.getParams()) == null || (extraInfo = params.getExtraInfo()) == null || (specialType = extraInfo.getSpecialType()) == null) {
            return "";
        }
        return specialType;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E = System.currentTimeMillis();
        if (this.C) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cMP
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    this.a.F = System.currentTimeMillis();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }

    public final String getKeyword() {
        String realSearchWord;
        Params params;
        CommentExtraInfo extraInfo;
        CommentExtraInfo extraInfo2;
        String str = this.h;
        Word word = this.f12110m;
        if (word != null) {
            Params params2 = word.getParams();
            if (params2 != null && (extraInfo2 = params2.getExtraInfo()) != null) {
                realSearchWord = extraInfo2.getRealSearchWord();
            } else {
                realSearchWord = null;
            }
            if (!TextUtils.isEmpty(realSearchWord)) {
                Word word2 = this.f12110m;
                if (word2 == null || (params = word2.getParams()) == null || (extraInfo = params.getExtraInfo()) == null) {
                    return null;
                }
                return extraInfo.getRealSearchWord();
            }
            return str;
        }
        return str;
    }

    private final JSONObject getIntermediatePageParameters() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, String> map = this.k;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("poi_city", this.x);
            jSONObject.put("clientTouchStartMagnifyingGlassTime", this.x2);
            jSONObject.put("clientTouchEndMagnifyingGlassTime", this.y2);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.poi14", "gint11pagpar2", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public final void LJIILLIIL() {
        NearbyPageType nearbyPageType;
        Map mapLJIIIZ;
        this.g1 = true;
        if (this.p1 && (nearbyPageType = this.a.LJ) != null && (mapLJIIIZ = LJIIIZ(C2401111IsM.LIZIZ.LJJIJIIJI(nearbyPageType, true))) != null) {
            String str = (String) mapLJIIIZ.get("query");
            Word word = new Word();
            word.setWord(str);
            word.setCardEffect(true);
            this.f12110m = word;
            this.h = str;
            LJJII(word);
            LJJIIJZLJL(word, "idapt_query_refresh");
            this.u1 = true;
            TimonTransmit.android_view_View_postDelayed(this, new RunnableC1002160c4p(this, mapLJIIIZ), 100L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence getVideoPhWord() {
        /*
            r4 = this;
            X.0cE2 r0 = r4.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.LJ
            if (r0 == 0) goto L1a
            boolean r1 = com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordPrefetchExp.LIZ(r0)
            r0 = 1
            if (r1 != r0) goto L1a
        Ld:
            r1 = 2131375897(0x7f0a3719, float:1.8371955E38)
            r3 = 0
            if (r0 == 0) goto L1c
            android.view.View r0 = r4.LIZ(r1)
            if (r0 != 0) goto L1c
            return r3
        L1a:
            r0 = 0
            goto Ld
        L1c:
            android.view.View r0 = r4.LIZ(r1)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            java.lang.CharSequence r2 = r0.getText()
            boolean r0 = X.C179200fj.LIZ
            if (r0 == 0) goto L2f
            java.lang.String r0 = r4.h
            if (r0 != 0) goto L2f
            r2 = r3
        L2f:
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = r4.f12110m
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.discover.model.suggest.Params r0 = r0.getParams()
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo r0 = r0.getExtraInfo()
            if (r0 == 0) goto L4c
            java.lang.String r1 = r0.getNotInsertGuessWord()
        L43:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4e
            return r3
        L4c:
            r1 = r3
            goto L43
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar.getVideoPhWord():java.lang.CharSequence");
    }

    public final boolean LJII() {
        boolean z;
        boolean z2;
        String str;
        if (this.e != null) {
            String str2 = this.a.LIZLLL;
            String str3 = this.h;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1189620gxB c1189620gxB = C1189510gx0.LJI;
            if (jCurrentTimeMillis - c1189620gxB.LIZLLL <= C1189510gx0.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            if (c1189620gxB.LIZJ.length() > 0 && str3 != null && str3.length() > 0 && Intrinsics.areEqual(str3, C1189510gx0.LJI.LIZJ)) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zAreEqual = Intrinsics.areEqual(C1189510gx0.LJI.LIZIZ, AccountService.LIZLLL().userService().getCurUserId());
            String str4 = NearbyServiceImpl.LIZIZ().getNearbyDataProvider().getDataForSearch(str2).get("poi_city");
            if (str4 == null) {
                str4 = "";
            }
            boolean zAreEqual2 = Intrinsics.areEqual(C1189510gx0.LJI.LIZ, str4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timeValid: ");
            sb.append(z);
            sb.append(", boxWordValid: ");
            sb.append(z2);
            sb.append(", uidValid: ");
            sb.append(zAreEqual);
            sb.append(", poiCityValid: ");
            sb.append(zAreEqual2);
            C1181130gjU.LIZ("GuessSsePresenter", StringBuilderCache.release(sb));
            if (z && z2 && zAreEqual && zAreEqual2 && (str = C1189510gx0.LJ) != null && str.length() != 0) {
                return true;
            }
        }
        if (this.e == null) {
            return false;
        }
        C1189510gx0.LJI = new C1189620gxB();
        C1189510gx0.LIZLLL = null;
        C1189510gx0.LJ = null;
        C1189510gx0.LJII = null;
        return false;
    }

    public final SearchEnterParam getSearchEnterParam() throws JSONException {
        String string;
        String string2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getIntermediatePageParameters());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
        String str = this.a.LIZLLL;
        if (str != null) {
            c1179030gg6NewBuilder.getClass();
            c1179030gg6NewBuilder.LLIIIJ = str;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (string2 = activity.getString(R.string.__res_0x7f1161e8)) != null) {
            c1179030gg6NewBuilder.LJIILL = string2;
        }
        try {
            SerializableJson serializableJson = new SerializableJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            c1179030gg6NewBuilder.getClass();
            c1179030gg6NewBuilder.LLIIII = serializableJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.poi14", "getSearchEnterParam", "java/lang/Exception", ProfileManager.VERSION);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("life_trace_params", getLifeTraceParams());
        String str2 = this.u;
        if (str2 != null) {
            linkedHashMap.put("recommend_reason", str2);
        }
        String extra = GsonUtil.toJson(linkedHashMap);
        c1179030gg6NewBuilder.LIZIZ = this.a.LIZ;
        c1179030gg6NewBuilder.LIZ = getEnterFromSecond();
        c1179030gg6NewBuilder.LJ = this.i;
        c1179030gg6NewBuilder.LJJIJIIJIL = "life_mall_search";
        CharSequence videoPhWord = getVideoPhWord();
        if (videoPhWord != null) {
            string = videoPhWord.toString();
        } else {
            string = null;
        }
        c1179030gg6NewBuilder.LJJI = string;
        c1179030gg6NewBuilder.LJJII = true;
        c1179030gg6NewBuilder.LJJIJIL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNull(extra);
        Intrinsics.checkNotNullParameter(extra, "extra");
        c1179030gg6NewBuilder.LJLJJL = extra;
        c1179030gg6NewBuilder.LLJILJILJ = (String) ((LinkedHashMap) C414730G7w.LIZ).get(this.a.LIZ);
        CharSequence labelType = getLabelType();
        if (labelType != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("special_type", labelType);
            CharSequence videoPhWord2 = getVideoPhWord();
            if (videoPhWord2 != null) {
                jSONObject.put("word", videoPhWord2.toString());
            }
            c1179030gg6NewBuilder.LJJIFFI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return c1179030gg6NewBuilder.LJ();
    }

    @Override // X.InterfaceC497760JXf
    public void setTabEnterTime(long j) {
        this.D = j;
    }

    public static int LJIIJJI(View view) {
        return view.getWidth() + C1189480gwx.LIZ(view) + C1189480gwx.LIZIZ(view);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLeaveGrouponTabEvent(C08DE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.s = false;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.z);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.z);
    }

    @Subscribe
    public final void onNearbyFmpFinishedEvent(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = SearchLifePrefetchIntermediateGeckoExperiment.LIZ;
        if (((Boolean) SearchLifePrefetchIntermediateGeckoExperiment.LIZ.getValue()).booleanValue()) {
            Task.callInBackground(new Callable() { // from class: X.0cMK
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    SearchLynxPrefetch.LIZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC497760JXf
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0cE0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.p = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
            /* JADX WARN: Type inference failed for: r2v4, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
            @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME)
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResume() {
                /*
                    r15 = this;
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r0 = r15.a
                    boolean r1 = r0.q
                    java.lang.String r0 = "enterFrom"
                    if (r1 == 0) goto L6b
                    kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
                    r4.<init>()
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r1 = r15.a
                    java.lang.String r3 = r1.x
                    if (r3 == 0) goto L1f
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                    r2.<init>()
                    java.lang.String r1 = "poi_city"
                    r2.put(r1, r3)
                    r4.element = r2
                L1f:
                    kotlin.Lazy r1 = com.ss.android.ugc.aweme.search.entrance.poi.experiment.AddNewNodeToRefreshSearchBarExperiment.LIZ
                    java.lang.Object r1 = r1.getValue()
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 == 0) goto Lb8
                    X.01Bx r3 = X.C335801Bx.LIZ
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r1 = r15.a
                    X.0cE2 r1 = r1.getConfig()
                    java.lang.String r2 = r1.LIZ
                    r3.getClass()
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String[] r1 = X.C335801Bx.LIZJ
                    boolean r1 = kotlin.collections.ArraysKt.contains(r1, r2)
                    if (r1 == 0) goto Lb8
                    java.lang.String r5 = "groupon_tab_search_card_click"
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r3 = r15.a
                    T r6 = r4.element
                    java.util.Map r6 = (java.util.Map) r6
                    X.0cE2 r1 = r3.a
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r4 = r1.LJ
                    if (r4 == 0) goto L6b
                    java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
                    r7.<init>()
                    kotlinx.coroutines.GlobalScope r9 = kotlinx.coroutines.GlobalScope.INSTANCE
                    kotlinx.coroutines.CoroutineDispatcher r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                    r8 = 0
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar$tryRefreshByClientAiParams$1 r2 = new com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar$tryRefreshByClientAiParams$1
                    r2.<init>(r3, r4, r5, r6, r7, r8)
                    r13 = 2
                    r11 = r8
                    r12 = r2
                    r14 = r8
                    kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
                L6b:
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r4 = r15.a
                    r2 = 0
                    r4.q = r2
                    r3 = 1
                    r4.p = r3
                    boolean r1 = r4.r
                    if (r1 == 0) goto L80
                    com.ss.android.ugc.aweme.discover.model.suggest.Word r1 = r4.f12110m
                    r4.LJJII(r1)
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r1 = r15.a
                    r1.r = r2
                L80:
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r1 = r15.a
                    r1.getClass()
                    X.0cE2 r1 = r1.a
                    java.lang.String r2 = r1.LIZ
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.discount.SearchLifePrefetchMallDiscountsExperiment.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto Lb7
                    java.lang.String[] r0 = X.C335501Bu.LIZIZ
                    if (r0 == 0) goto Lb7
                    boolean r0 = kotlin.collections.ArraysKt.contains(r0, r2)
                    if (r0 != r3) goto Lb7
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    boolean r0 = r0.isLogin()
                    if (r0 == 0) goto Lb7
                    Y.ACallableS2S1000000_9 r1 = new Y.ACallableS2S1000000_9
                    r0 = 1
                    r1.<init>(r2, r0)
                    bolts.Task.callInBackground(r1)
                Lb7:
                    return
                Lb8:
                    com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar r1 = r15.a
                    X.0bh2 r5 = new X.0bh2
                    java.lang.String r6 = "click_search_bar"
                    r7 = 0
                    T r8 = r4.element
                    java.util.Map r8 = (java.util.Map) r8
                    r9 = 0
                    r12 = 56
                    r10 = r7
                    r11 = r9
                    r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                    r1.LJIJJ(r5, r7)
                    goto L6b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1007850cE0.onResume():void");
            }
        });
    }

    public static Map LJIIIZ(Object obj) {
        if (!(obj instanceof Map)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!(key instanceof String) || (value != null && !(value instanceof String))) {
                return null;
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    public final View LIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZLLL(NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig) {
        try {
            LJFF(nearbyC2SearchStyleConfig);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.poi14", "app1stycon", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("PoiSearchBar", "applyStyleConfig Error, e=" + e);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.poi14", "com_ss_android_ugc_aweme_search_entrance_poi_search_searchbar_PoiSearchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDefaultBg(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            View viewLIZ = LIZ(R.id.fl_intput_hint_container);
            if (viewLIZ != null) {
                viewLIZ.setBackgroundResource(iIntValue);
            }
        }
        ImageView imageView = (ImageView) LIZ(R.id.fhn);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public static String LJJIIJ(Bundle bundle) {
        HashSet hashSet;
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet != null) {
            hashSet = new HashSet(setKeySet);
        } else {
            hashSet = null;
        }
        if (hashSet == null) {
            return "//search";
        }
        Uri.Builder builderBuildUpon = Uri.parse("//search").buildUpon();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = bundle.get(str);
            if (obj == null) {
                obj = "";
            }
            builderBuildUpon.appendQueryParameter(str, String.valueOf(obj));
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(com.ss.android.ugc.aweme.discover.model.suggest.Word r8) {
        /*
            r7 = this;
            r4 = 0
            if (r8 == 0) goto La0
            java.lang.String r6 = r8.getWord()
            java.lang.String r4 = r8.getId()
            java.lang.String r2 = r8.getImprId()
            if (r2 != 0) goto L13
        L11:
            java.lang.String r2 = r7.n
        L13:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            X.0cE2 r0 = r7.a
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "enter_from"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "enter_from_second"
            java.lang.String r0 = r7.getEnterFromSecond()
            r3.appendParam(r1, r0)
            java.lang.String r1 = "words_source"
            java.lang.String r0 = "search_bar_outer"
            r3.appendParam(r1, r0)
            java.lang.String r0 = "words_position"
            java.lang.String r5 = "0"
            r3.appendParam(r0, r5)
            java.lang.String r0 = "words_content"
            r3.appendParam(r0, r6)
            java.lang.String r0 = "group_id"
            r3.appendParam(r0, r4)
            java.lang.String r0 = "impr_id"
            r3.appendParam(r0, r2)
            java.lang.String r1 = "recommend_reason"
            java.lang.String r0 = r7.u
            r3.appendParam(r1, r0)
            r4 = 1
            if (r8 == 0) goto L9e
            int r1 = r8.getWordType()
            r0 = 36
            if (r1 != r0) goto L9e
            r0 = 1
        L59:
            java.lang.String r2 = "1"
            if (r0 == 0) goto L9c
            r1 = r2
        L5e:
            java.lang.String r0 = "is_coin"
            r3.appendParam(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordCacheExp.LIZ()
            if (r0 == 0) goto L77
            if (r8 == 0) goto L72
            boolean r0 = r8.isCachedWord()
            if (r0 != r4) goto L72
            r5 = r2
        L72:
            java.lang.String r0 = "is_cache_word"
            r3.appendParam(r0, r5)
        L77:
            if (r8 == 0) goto L84
            boolean r0 = r8.isCardEffect()
            if (r0 != r4) goto L84
            java.lang.String r0 = "is_card_effect"
            r3.appendParam(r0, r2)
        L84:
            java.lang.String r1 = "life_trace_params"
            java.lang.String r0 = r7.getLifeTraceParams()
            r3.appendParam(r1, r0)
            java.util.Map r1 = r3.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "trending_words_click"
            X.C1002310c54.LIZJ(r0, r1)
            return
        L9c:
            r1 = r5
            goto L5e
        L9e:
            r0 = 0
            goto L59
        La0:
            r6 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar.LJJIFFI(com.ss.android.ugc.aweme.discover.model.suggest.Word):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(com.ss.android.ugc.aweme.discover.model.suggest.Word r12) {
        /*
            r11 = this;
            r3 = 0
            if (r12 == 0) goto Led
            java.lang.String r6 = r12.getWord()
            java.lang.String r3 = r12.getId()
            java.lang.String r2 = r12.getImprId()
            if (r2 != 0) goto L13
        L11:
            java.lang.String r2 = r11.n
        L13:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            X.0cE2 r0 = r11.a
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "enter_from"
            r4.appendParam(r0, r1)
            java.lang.String r1 = "enter_from_second"
            java.lang.String r0 = r11.getEnterFromSecond()
            r4.appendParam(r1, r0)
            java.lang.String r1 = "words_source"
            java.lang.String r0 = "search_bar_outer"
            r4.appendParam(r1, r0)
            java.lang.String r0 = "words_position"
            java.lang.String r5 = "0"
            r4.appendParam(r0, r5)
            java.lang.String r0 = "words_content"
            r4.appendParam(r0, r6)
            java.lang.String r0 = "group_id"
            r4.appendParam(r0, r3)
            java.lang.String r0 = "impr_id"
            r4.appendParam(r0, r2)
            java.lang.String r1 = "recommend_reason"
            java.lang.String r0 = r11.u
            r4.appendParam(r1, r0)
            r2 = 1
            if (r12 == 0) goto Lea
            int r1 = r12.getWordType()
            r0 = 36
            if (r1 != r0) goto Lea
            r0 = 1
        L59:
            java.lang.String r3 = "1"
            if (r0 == 0) goto Le7
            r1 = r3
        L5e:
            java.lang.String r0 = "is_coin"
            r4.appendParam(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordCacheExp.LIZ()
            if (r0 == 0) goto L77
            if (r12 == 0) goto L72
            boolean r0 = r12.isCachedWord()
            if (r0 != r2) goto L72
            r5 = r3
        L72:
            java.lang.String r0 = "is_cache_word"
            r4.appendParam(r0, r5)
        L77:
            if (r12 == 0) goto L84
            boolean r0 = r12.isCardEffect()
            if (r0 != r2) goto L84
            java.lang.String r0 = "is_card_effect"
            r4.appendParam(r0, r3)
        L84:
            java.lang.String r1 = "life_trace_params"
            java.lang.String r0 = r11.getLifeTraceParams()
            r4.appendParam(r1, r0)
            java.util.Map r1 = r4.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "trending_words_show"
            X.C1002310c54.LIZJ(r0, r1)
            com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.Action r0 = com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.Action.SHOW
            java.lang.String r3 = r0.getValue()
            int r4 = r11.j
            X.0cE2 r0 = r11.a
            java.lang.String r5 = r0.LIZ
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = r11.f12110m
            if (r0 == 0) goto Lb1
            java.lang.String r6 = r0.getWord()
            if (r6 != 0) goto Lb3
        Lb1:
            java.lang.String r6 = ""
        Lb3:
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = r11.f12110m
            if (r0 == 0) goto Le5
            boolean r0 = r0.isCachedWord()
            if (r0 != r2) goto Le5
            r7 = 1
        Lbe:
            r0 = 2131375897(0x7f0a3719, float:1.8371955E38)
            android.view.View r0 = r11.LIZ(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            java.lang.CharSequence r2 = r0.getText()
            android.content.Context r1 = r11.getContext()
            r0 = 2131845608(0x7f1161e8, float:1.9324642E38)
            java.lang.String r0 = r1.getString(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            r9 = 0
            r10 = 64
            X.C1013020cML.LIZ(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        Le5:
            r7 = 0
            goto Lbe
        Le7:
            r1 = r5
            goto L5e
        Lea:
            r0 = 0
            goto L59
        Led:
            r6 = r3
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar.LJJII(com.ss.android.ugc.aweme.discover.model.suggest.Word):void");
    }

    @Subscribe
    public final void onReceiveShowSearchBubbleEvent(C994240bs3 event) throws Throwable {
        Activity activity;
        String bubbleText;
        Intrinsics.checkNotNullParameter(event, "event");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bpb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        final C1003510c70 c1003510c70 = this.y;
        if (c1003510c70 == null) {
            c1003510c70 = new C1003510c70();
        }
        NearbyGeneralBubbleStruct bubbleStruct = event.LIZ;
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        if (!c1003510c70.LIZIZ) {
            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (bubbleText = bubbleStruct.getBubbleText()) != null) {
                int bubbledWidth = 0;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d26cd, null, false);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1ti_res_0x7f0ab4d3)).setText(bubbleText);
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    builder.setUseDefaultView(false);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0601d2));
                    builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                    builder.setNeedShadow(false);
                    builder.setNeedArrow(true);
                    builder.LJJIJIIJI = DuxUnitExtensionKt.dp2px(8.0f);
                    builder.setOutSideTouchable(true);
                    builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0c72
                        @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                        public final void bubbleDismiss() {
                            c1003510c70.LIZIZ = false;
                        }
                    });
                    DuxPopover duxPopoverBuild = builder.build();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                    if (duxPopoverBuild.getBubbledWidth() / 2 > ScreenUtil.INSTANCE.getScreenWidth() - (iArr[0] + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() / 2))) {
                        bubbledWidth = (duxPopoverBuild.getBubbledWidth() / 2) - (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() / 2);
                    }
                    duxPopoverBuild.show(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 80, true, bubbledWidth, -bubbledWidth, (int) DuxUnitExtensionKt.dp2px(7.0f));
                    c1003510c70.LIZIZ = true;
                    c1003510c70.LIZ = duxPopoverBuild;
                }
            }
        }
        this.y = c1003510c70;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:4|(19:6|(2:8|(2:10|(2:28|(1:30)(1:31))(2:14|(1:16)(1:24))))(2:17|(2:25|(0)(0))(2:21|(0)(0)))|88|34|(1:36)|39|(1:41)|42|(1:44)|45|(1:47)(1:87)|48|(1:50)(1:86)|51|(1:(1:85))(3:53|(3:55|(1:57)|58)(3:78|(3:80|(1:82)|83)|(0))|(0)(1:62))|63|(4:65|(1:67)|(1:69)|70)(1:77)|71|(1:91)(2:75|76))(1:32)|33|88|34|(0)|39|(0)|42|(0)|45|(0)(0)|48|(0)(0)|51|(0)(0)|63|(0)(0)|71|(2:73|91)(1:90)) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e1, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e2, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.s.a.u.aw.sea.ent.p.sea.sea1.poi14", "app1styconinn", "android/content/res/Resources$NotFoundException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r8, "applyStyleConfig");
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8 A[Catch: NotFoundException -> 0x00e1, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x00e1, blocks: (B:34:0x00b8, B:36:0x00c8), top: B:88:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig r13) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar.LJFF(com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig):void");
    }

    public final void LJJ(String str) throws NumberFormatException {
        long jLongValue;
        boolean z;
        String str2;
        String str3;
        RenderFrequencyManager renderFrequencyManager = getRenderFrequencyManager();
        RenderFrequencyManager.RenderType renderType = RenderFrequencyManager.RenderType.POI_SEARCH_BAR_WORD;
        String type = renderType.getType();
        renderFrequencyManager.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Long l = (Long) ((LinkedHashMap) renderFrequencyManager.LIZIZ).get(type);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        boolean z2 = this.B;
        String str4 = ProfileManager.VERSION;
        if (z2) {
            long j = this.G - this.D;
            long j2 = this.K - this.f12108J;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            long j3 = j - jLongValue;
            eventMapBuilderNewBuilder.appendParam("real_cost", this.G - this.D);
            eventMapBuilderNewBuilder.appendParam("word_show_cost", String.valueOf(this.H - this.D));
            if (this.I != 0 && GroupBuySearchInboxWordCacheExp.LIZ()) {
                eventMapBuilderNewBuilder.appendParam("cache_cost", String.valueOf(this.I - this.b1));
                eventMapBuilderNewBuilder.appendParam("cache_show_cost", this.I - this.D);
                eventMapBuilderNewBuilder.appendParam("cache_interval_cost", this.G - this.I);
            }
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, this.a.LIZ);
            eventMapBuilderNewBuilder.appendParam("is_cold_start", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("cost", String.valueOf(j3));
            eventMapBuilderNewBuilder.appendParam("switch_tab_trigger_cost", String.valueOf(this.f12108J - this.D));
            eventMapBuilderNewBuilder.appendParam("gs_req_cost", String.valueOf(j2));
            eventMapBuilderNewBuilder.appendParam("gs_data_set_cost", String.valueOf(this.M - this.K));
            eventMapBuilderNewBuilder.appendParam("gs_text_draw_cost", String.valueOf(this.G - this.M));
            eventMapBuilderNewBuilder.appendParam("refreshType", str);
            eventMapBuilderNewBuilder.appendParam("is_life_scene", Boolean.TRUE);
            if (!this.R) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_sse", str2);
            if (!this.S) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_cache_word", str3);
            if (!this.y1) {
                str4 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_post_delay_update", str4);
            LIZIZ(eventMapBuilderNewBuilder, Long.valueOf(j2));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("search_outer_words_performance", mapBuilder);
            z = false;
            this.S = false;
        } else {
            long j4 = this.G;
            long j5 = this.f12108J;
            long j6 = j4 - j5;
            long j7 = this.K - j5;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, this.a.LIZ);
            eventMapBuilderNewBuilder2.appendParam("is_cold_start", "0");
            eventMapBuilderNewBuilder2.appendParam("cost", j6);
            eventMapBuilderNewBuilder2.appendParam("gs_req_cost", j7);
            eventMapBuilderNewBuilder2.appendParam("gs_data_set_cost", String.valueOf(this.M - this.K));
            eventMapBuilderNewBuilder2.appendParam("gs_text_draw_cost", String.valueOf(this.G - this.M));
            eventMapBuilderNewBuilder2.appendParam("refreshType", str);
            eventMapBuilderNewBuilder2.appendParam("is_life_scene", Boolean.TRUE);
            if (!this.R) {
                str4 = "0";
            }
            eventMapBuilderNewBuilder2.appendParam("is_sse", str4);
            eventMapBuilderNewBuilder2.appendParam("word_show_cost", j6);
            eventMapBuilderNewBuilder2.appendParam("real_cost", j6);
            eventMapBuilderNewBuilder2.appendParam("is_cache_word", "0");
            LIZIZ(eventMapBuilderNewBuilder2, Long.valueOf(j7));
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            C1002310c54.LIZJ("search_outer_words_performance", mapBuilder2);
            z = false;
            this.y1 = false;
        }
        this.B = z;
        RenderFrequencyManager renderFrequencyManager2 = getRenderFrequencyManager();
        String type2 = renderType.getType();
        renderFrequencyManager2.getClass();
        Intrinsics.checkNotNullParameter(type2, "type");
        renderFrequencyManager2.LIZIZ.remove(type2);
    }

    public final void LIZJ(NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig) {
        TextView textView;
        TextView textView2;
        boolean z;
        CustomColorConfig customColorConfig;
        GradientDrawable.Orientation orientation;
        int[] iArr;
        TextView textView3;
        float f;
        Float fValueOf;
        View viewLIZ;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        int iLIZLLL;
        TextView textView4;
        int style = nearbyC2SearchStyleConfig.getStyle();
        if (style != 1) {
            if (style == 2) {
                if (!TextUtils.isEmpty(nearbyC2SearchStyleConfig.getText()) && (textView4 = (TextView) LIZ(R.id._288_res_0x7f0abd98)) != null) {
                    textView4.setText(nearbyC2SearchStyleConfig.getText());
                }
                NearbyPageType nearbyPageType = this.a.LJ;
                NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
                if (nearbyPageType == nearbyPageType2 && ((iLIZLLL = getNearbyC2SearchBarService().LIZLLL(nearbyPageType2)) == 1 || iLIZLLL == 2)) {
                    z = true;
                } else {
                    z = false;
                }
                ViewGroup.LayoutParams layoutParams = null;
                if (z) {
                    int iLIZLLL2 = getNearbyC2SearchBarService().LIZLLL(nearbyPageType2);
                    if (iLIZLLL2 != 1) {
                        if (iLIZLLL2 != 2) {
                            f = 1.0f;
                        } else {
                            f = 0.34f;
                        }
                    } else {
                        f = 0.0f;
                    }
                    if (!this.Q) {
                        View viewLIZ2 = LIZ(R.id.bpb);
                        if (viewLIZ2 != null) {
                            viewLIZ2.setAlpha(f);
                        }
                    } else if (f != 1.0f) {
                        View viewLIZ3 = LIZ(R.id.bpb);
                        if (viewLIZ3 != null) {
                            fValueOf = Float.valueOf(viewLIZ3.getAlpha());
                        } else {
                            fValueOf = null;
                        }
                        if (Intrinsics.areEqual(fValueOf, f) && (viewLIZ = LIZ(R.id.bpb)) != null && (viewPropertyAnimatorAnimate = viewLIZ.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null) {
                            duration.start();
                        }
                    }
                }
                if (!TextUtils.isEmpty(nearbyC2SearchStyleConfig.getTextColor()) && (textView3 = (TextView) LIZ(R.id._288_res_0x7f0abd98)) != null) {
                    textView3.setTextColor(C01Q6.LIZ(nearbyC2SearchStyleConfig.getTextColor()));
                }
                ViewGroup.LayoutParams layoutParams2 = LIZ(R.id._288_res_0x7f0abd98).getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    layoutParams = layoutParams2;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    int iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
                    marginLayoutParams.setMargins(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id._288_res_0x7f0abd98), marginLayoutParams);
                }
                if (!this.v && nearbyC2SearchStyleConfig.getBtnColor() != null) {
                    customColorConfig = nearbyC2SearchStyleConfig.getBtnColor();
                    if (customColorConfig == null) {
                        return;
                    }
                } else {
                    NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig2 = this.a.LIZIZ;
                    if (nearbyC2SearchStyleConfig2 == null || (customColorConfig = nearbyC2SearchStyleConfig2.getBtnColor()) == null) {
                        customColorConfig = new CustomColorConfig("#FE2C55", null, "#FE2C55", 0.0f, 0.0f, 1.0f, 1.0f);
                    }
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 7.0f));
                gradientDrawable.setGradientType(0);
                float endPointX = customColorConfig.getEndPointX() - customColorConfig.getStartPointX();
                float endPointY = customColorConfig.getEndPointY() - customColorConfig.getStartPointY();
                if (endPointX > 0.0f && endPointY > 0.0f) {
                    orientation = GradientDrawable.Orientation.TL_BR;
                } else if (endPointX < 0.0f && endPointY < 0.0f) {
                    orientation = GradientDrawable.Orientation.BR_TL;
                } else if (endPointX > 0.0f && endPointY < 0.0f) {
                    orientation = GradientDrawable.Orientation.BL_TR;
                } else if (endPointX < 0.0f) {
                    if (endPointY > 0.0f) {
                        orientation = GradientDrawable.Orientation.TR_BL;
                    } else {
                        orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    }
                } else if (endPointY > 0.0f) {
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                } else if (endPointY < 0.0f) {
                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                } else {
                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                }
                gradientDrawable.setOrientation(orientation);
                String str = "#FE2C55";
                String str2 = "#FE993C";
                if (customColorConfig.getMidColor() != null) {
                    iArr = new int[3];
                    String startColor = customColorConfig.getStartColor();
                    if (startColor != null) {
                        str2 = startColor;
                    }
                    iArr[0] = C01Q6.LIZ(str2);
                    iArr[1] = C01Q6.LIZ(customColorConfig.getMidColor());
                    String endColor = customColorConfig.getEndColor();
                    if (endColor != null) {
                        str = endColor;
                    }
                    iArr[2] = C01Q6.LIZ(str);
                } else {
                    iArr = new int[2];
                    String startColor2 = customColorConfig.getStartColor();
                    if (startColor2 != null) {
                        str2 = startColor2;
                    }
                    iArr[0] = C01Q6.LIZ(str2);
                    String endColor2 = customColorConfig.getEndColor();
                    if (endColor2 != null) {
                        str = endColor2;
                    }
                    iArr[1] = C01Q6.LIZ(str);
                }
                gradientDrawable.setColors(iArr);
                LIZ(R.id._288_res_0x7f0abd98).setBackground(gradientDrawable);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(nearbyC2SearchStyleConfig.getText()) && (textView2 = (TextView) LIZ(R.id._288_res_0x7f0abd98)) != null) {
            textView2.setText(nearbyC2SearchStyleConfig.getText());
        }
        if (TextUtils.isEmpty(nearbyC2SearchStyleConfig.getTextColor()) || (textView = (TextView) LIZ(R.id._288_res_0x7f0abd98)) == null) {
            return;
        }
        textView.setTextColor(C01Q6.LIZ(nearbyC2SearchStyleConfig.getTextColor()));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(android.content.Context r20) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar.LJIIL(android.content.Context):void");
    }

    public final void LJ(NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig, boolean z) {
        this.w = z;
        this.v = false;
        LIZ(R.id.fl_intput_hint_container).getBackground().setAlpha(255);
        LIZLLL(nearbyC2SearchStyleConfig);
    }

    public static boolean LJJIII(SearchEnterParam searchEnterParam, String str) {
        ISearchGuessTouchPrefetchHelper.Companion companion = ISearchGuessTouchPrefetchHelper.Companion;
        companion.sendGsTouchPrefetchMob("touch", str, null, "group_by");
        ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = C1IUN.LIZJ.LJZI();
        if (iSearchGuessTouchPrefetchHelperLJZI == null) {
            companion.sendGsTouchPrefetchMob("plugin", str, null, "group_by");
            return false;
        }
        return iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetch(searchEnterParam, "group_by");
    }

    public final void LJIIIIZZ(boolean z, C987330bgu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            if (!getSearchFmpListeners().contains(listener)) {
                getSearchFmpListeners().add(listener);
            }
        } else {
            if (!getSearchFmpListeners().contains(listener)) {
                return;
            }
            getSearchFmpListeners().remove(listener);
        }
    }

    public final void LJIL(String str, String str2) {
        if (!Intrinsics.areEqual(str, SearchRefreshType.CLICK_ITEM.getValue()) && !Intrinsics.areEqual(str, SearchRefreshType.SCROLL_X_ITEM.getValue())) {
            str2 = null;
        }
        if (this.d != null) {
            RequestSearchGuessWordViewModel.Yk1(getLifeSearchParams(), str2, new ALambdaS236S1100000_26(this, str, 3), AFLambdaS384S0000000_26.get$arr$(94));
        }
    }

    public final void LJJIIJZLJL(final Word word, final String str) throws NumberFormatException {
        boolean z;
        NearbyPageType nearbyPageType = this.a.LJ;
        if (nearbyPageType != null && GroupBuySearchInboxWordPrefetchExp.LIZ(nearbyPageType)) {
            z = true;
        } else {
            z = false;
        }
        if (z && LIZ(R.id.et_search_kw) == null) {
            this.W = true;
        } else {
            if (this.u1) {
                return;
            }
            if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                TimonTransmit.android_view_View_post(LIZ(R.id.et_search_kw), new Runnable() { // from class: X.0gxA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        this.a.LJJIIZ(word, str);
                    }
                });
            } else {
                LJJIIZ(word, str);
            }
        }
    }

    public final void LIZIZ(EventMapBuilder eventMapBuilder, Long l) throws NumberFormatException {
        String strLIZIZ;
        String strLIZ;
        String strLIZIZ2;
        String strLIZ2;
        try {
            SuggestWordTimeCost suggestWordTimeCost = this.v1;
            if (suggestWordTimeCost != null && (strLIZIZ = suggestWordTimeCost.LIZIZ()) != null) {
                long j = Long.parseLong(strLIZIZ);
                SuggestWordTimeCost suggestWordTimeCost2 = this.v1;
                if (suggestWordTimeCost2 != null && (strLIZ = suggestWordTimeCost2.LIZ()) != null) {
                    long j2 = Long.parseLong(strLIZ);
                    if (this.R) {
                        if (this.e != null) {
                            long j3 = C1189510gx0.LJIIIIZZ;
                            long j4 = C1189510gx0.LJIIIZ - j3;
                            long j5 = C1189510gx0.LJIIL;
                            long j6 = j4 - j;
                            SuggestWordTimeCost suggestWordTimeCost3 = this.x1;
                            if (suggestWordTimeCost3 != null && (strLIZIZ2 = suggestWordTimeCost3.LIZIZ()) != null) {
                                long j7 = Long.parseLong(strLIZIZ2);
                                SuggestWordTimeCost suggestWordTimeCost4 = this.x1;
                                if (suggestWordTimeCost4 != null && (strLIZ2 = suggestWordTimeCost4.LIZ()) != null) {
                                    long j8 = Long.parseLong(strLIZ2);
                                    eventMapBuilder.appendParam("bar_word_server_cost", j);
                                    eventMapBuilder.appendParam("bar_word_engine_cost", j2);
                                    eventMapBuilder.appendParam("bar_word_net_trans_time", j6);
                                    eventMapBuilder.appendParam("guess_word_server_cost", j7);
                                    eventMapBuilder.appendParam("guess_word_engine_cost", j8);
                                    eventMapBuilder.appendParam("guess_word_net_trans_time", ((j5 - j3) - j7) - j);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (l != null) {
                        long jLongValue = l.longValue() - j;
                        eventMapBuilder.appendParam("bar_word_server_cost", j);
                        eventMapBuilder.appendParam("bar_word_engine_cost", j2);
                        eventMapBuilder.appendParam("bar_word_net_trans_time", jLongValue);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.poi14", "appendCommonPerformanceMob", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIILIIL(final String str, final boolean z) {
        View.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
        this.q = true;
        if (str != null && str.length() != 0) {
            if (this.e != null) {
                C1189510gx0.LJI = new C1189620gxB();
                C1189510gx0.LIZLLL = null;
                C1189510gx0.LJ = null;
                C1189510gx0.LJII = null;
            }
        } else {
            LJII();
        }
        final FragmentActivity activity = getActivity();
        C1IUN.LIZJ.LLILII(System.currentTimeMillis());
        if (activity != null) {
            AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
            asyncServiceFrom.withDialog(activity);
            asyncServiceFrom.execute(new Function1() { // from class: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar$loadSearchPlugin$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    boolean z2;
                    Boolean enableResultPrefetch;
                    ISearchService execute = (ISearchService) obj;
                    Intrinsics.checkNotNullParameter(execute, "$this$execute");
                    PoiSearchBar poiSearchBar = this.this$0;
                    boolean z3 = z;
                    FragmentActivity fragmentActivity = activity;
                    String str2 = str;
                    if (fragmentActivity == null) {
                        poiSearchBar.getClass();
                        return null;
                    }
                    if (!z3 && poiSearchBar.g2 <= 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//search");
                    smartRouteBuildRoute.withParam(poiSearchBar.LJI(fragmentActivity, str2, z2));
                    smartRouteBuildRoute.withParam("click_time", System.currentTimeMillis());
                    Intrinsics.checkNotNull(smartRouteBuildRoute);
                    if (StringExtKt.isNotNullOrEmpty(poiSearchBar.U)) {
                        smartRouteBuildRoute.withParam("source_btm_token", poiSearchBar.U);
                    }
                    if (poiSearchBar.g2 == 1 && (str2 == null || str2.length() == 0)) {
                        poiSearchBar.g2 = 2;
                        poiSearchBar.getSmartMobService().LIZ(1, poiSearchBar.v2, "poi_groupon_guess_word_prefetch", null);
                    }
                    if (poiSearchBar.p2 == 1 && str2 != null && str2.length() != 0) {
                        poiSearchBar.p2 = 2;
                    }
                    SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfigLIZ = SearchGrouponSmartPredictConfigExp.LIZ();
                    if ((searchGrouponSmartPredictConfigLIZ == null || (enableResultPrefetch = searchGrouponSmartPredictConfigLIZ.getEnableResultPrefetch()) == null || !enableResultPrefetch.booleanValue()) && poiSearchBar.u2 == 1 && str2 != null && str2.length() != 0) {
                        poiSearchBar.u2 = 2;
                        poiSearchBar.getSmartMobService().LIZ(1, poiSearchBar.v2, "poi_groupon_result_prefetch", null);
                    }
                    smartRouteBuildRoute.open();
                    poiSearchBar.k = null;
                    poiSearchBar.i = null;
                    poiSearchBar.U = null;
                    poiSearchBar.V = null;
                    return null;
                }
            }).onFailure(AFLambdaS383S0000000_25.get$arr$(522));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", getEnterFromSecond());
        eventMapBuilderNewBuilder.appendParam("life_trace_params", getLifeTraceParams());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("pull_search", mapBuilder);
    }

    public final void LJIJJLI(String refreshType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (!TextUtils.isEmpty(refreshType) && (map == null || !map.containsKey(refreshType))) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            linkedHashMap.put("from_page", refreshType);
            map = linkedHashMap;
        }
        getNearbyC2SearchBarService().LIZJ(refreshType, map);
        C335801Bx c335801Bx = C335801Bx.LIZ;
        String enterFrom = this.a.LIZ;
        c335801Bx.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (ArraysKt___ArraysKt.contains(C335801Bx.LIZJ, enterFrom) && ((Boolean) AddNewNodeToRefreshSearchBarExperiment.LIZ.getValue()).booleanValue()) {
            if (((Boolean) SearchForegroundRefreshCloseExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(refreshType, SearchRefreshTypeV1.GROUPON_ENTER_FRONTGROUND.getValue())) {
                return;
            }
            if (RefreshSearchBarTimeLimitExperiment.LIZ() > 0 && this.L > 0 && System.currentTimeMillis() - this.L < RefreshSearchBarTimeLimitExperiment.LIZ()) {
                return;
            }
            this.L = System.currentTimeMillis();
            this.f12108J = System.currentTimeMillis();
            if (((Number) SearchV1NearbyWordPenetrateParamToInterExp.LIZ.getValue()).intValue() == 1) {
                this.k = map;
            }
            C1013020cML.LIZ(Action.FETCH_V1.getValue(), 0, this.a.LIZ, null, false, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", refreshType)), 40);
            LJIIJ(refreshType, map, null, 1);
        }
    }

    public final void LJJI(int i, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        NearbyPageType nearbyPageType = this.a.LJ;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
        if (nearbyPageType != nearbyPageType2) {
            return;
        }
        if (!this.P) {
            this.f12109O = System.currentTimeMillis();
        }
        C1189550gx4 c1189550gx4LJIIJ = getNearbyC2SearchBarService().LJIIJ(nearbyPageType2);
        if (c1189550gx4LJIIJ == null) {
            return;
        }
        String str8 = "c77925.d321718";
        String str9 = "c77925.d57881";
        if (i == 0) {
            str9 = "c77925.d321718";
        } else {
            str8 = "c77925.d57881";
        }
        this.U = C1008860cFd.LIZLLL(this, str9, null, null, false, false, 60);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_area", i);
        boolean z = false;
        if (str != null && str.length() > 0) {
            z = true;
        }
        String str10 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("has_sug_word", str2);
        if (!c1189550gx4LJIIJ.LIZ && !c1189550gx4LJIIJ.LIZIZ) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cache_request", str3);
        eventMapBuilderNewBuilder.appendParam("cache_mode", c1189550gx4LJIIJ.LIZJ);
        if (!c1189550gx4LJIIJ.LIZLLL || !c1189550gx4LJIIJ.LJ) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_fmp_easy_end", str4);
        if (!c1189550gx4LJIIJ.LJFF || !c1189550gx4LJIIJ.LJI) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_fmp_end", str5);
        if (!c1189550gx4LJIIJ.LJII || !c1189550gx4LJIIJ.LJIIIIZZ) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_actual_fmp_end", str6);
        if (!this.Q) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_real_sug_word_show", str7);
        if (this.P) {
            str10 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_first_start_search", str10);
        eventMapBuilderNewBuilder.appendParam("duration_pre_first_start_search", String.valueOf(this.f12109O - c1189550gx4LJIIJ.LJIIIZ));
        eventMapBuilderNewBuilder.appendParam("duration_pre_first_real_sug_work_show", String.valueOf(this.N - c1189550gx4LJIIJ.LJIIIZ));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1015870cQw.LIZIZ(mapBuilder, this, str8, false, true, 10);
        C1002310c54.LIZJ("click_groupon_search_bar_tech", mapBuilder);
        this.P = true;
    }

    public final void LJIJJ(C987410bh2 refreshParams, String str) {
        String string;
        Integer numValueOf;
        String str2;
        String str3 = str;
        Intrinsics.checkNotNullParameter(refreshParams, "refreshParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshGuessWord: refreshType=");
        sb.append(refreshParams.LIZ);
        sb.append(", fromPage=");
        sb.append(refreshParams.LIZIZ);
        sb.append(", params=");
        Map<String, String> map = refreshParams.LIZJ;
        Integer num = null;
        if (map != null) {
            string = map.toString();
        } else {
            string = null;
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        C335801Bx c335801Bx = C335801Bx.LIZ;
        String enterFrom = this.a.LIZ;
        c335801Bx.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (ArraysKt___ArraysKt.contains(C335801Bx.LIZJ, enterFrom)) {
            if (((Boolean) AddNewNodeToRefreshSearchBarExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(refreshParams.LIZ, SearchRefreshType.CLICK_ITEM.getValue())) {
                return;
            }
            if (((Number) FeedScrollRefreshTypeExperiment.LIZ.getValue()).intValue() > 0 && Intrinsics.areEqual(refreshParams.LIZ, SearchRefreshType.SCROLL_X_ITEM.getValue())) {
                return;
            }
            if (RefreshSearchBarTimeLimitExperiment.LIZ() > 0 && this.L > 0 && System.currentTimeMillis() - this.L < RefreshSearchBarTimeLimitExperiment.LIZ()) {
                return;
            }
        }
        if (Intrinsics.areEqual(refreshParams.LIZIZ, "from_feed") && !C179300fk.LIZ) {
            return;
        }
        if (Intrinsics.areEqual(refreshParams.LIZIZ, "from_confirm_order_page") && !C179400fl.LIZ) {
            return;
        }
        this.L = System.currentTimeMillis();
        this.f12108J = System.currentTimeMillis();
        Map<String, String> map2 = refreshParams.LIZJ;
        if (map2 != null && (str2 = map2.get("poi_city")) != null) {
            this.x = str2;
        }
        if (Intrinsics.areEqual(refreshParams.LIZ, SearchRefreshType.CLICK_ITEM.getValue())) {
            this.i = str3;
            this.o = null;
            this.k = null;
            this.C2.clear();
        }
        if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"from_feed", "from_confirm_order_page", "from_poi_page"}), refreshParams.LIZIZ)) {
            this.i = null;
            this.k = refreshParams.LIZJ;
        }
        if (Intrinsics.areEqual(refreshParams.LIZ, SearchRefreshType.USER_REQUEST.getValue())) {
            this.i = null;
            this.k = null;
        }
        if (Intrinsics.areEqual(refreshParams.LIZ, SearchRefreshType.SCROLL_X_ITEM.getValue())) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                this.o = null;
                this.C2.clear();
            }
            if (TextUtils.isEmpty(this.o) && (!this.C2.isEmpty())) {
                C1189210gwW c1189210gwWRemove = this.C2.remove(0);
                Intrinsics.checkNotNullExpressionValue(c1189210gwWRemove, "removeAt(...)");
                C1189210gwW c1189210gwW = c1189210gwWRemove;
                LJIILJJIL(c1189210gwW.LIZ, c1189210gwW.LIZIZ, refreshParams.LIZ, false, null);
                return;
            }
            if (TextUtils.isEmpty(this.o)) {
                numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("nearby_refresh_guess_words_count", 5));
            } else {
                numValueOf = null;
            }
            if (C229900nu.LIZ) {
                str3 = this.o;
                this.i = str3;
                this.k = null;
            }
            this.o = null;
            this.C2.clear();
            num = numValueOf;
        }
        this.j = refreshParams.LJFF;
        C1013020cML.LIZ(Action.FETCH.getValue(), refreshParams.LJFF, this.a.LIZ, null, false, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", refreshParams.LIZ)), 40);
        LJIIJ(refreshParams.LIZ, refreshParams.LIZJ, str3, num);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(final com.ss.android.ugc.aweme.discover.model.suggest.Word r20, final java.lang.String r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar.LJJIIZ(com.ss.android.ugc.aweme.discover.model.suggest.Word, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0c3u] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0gx3] */
    public PoiSearchBar(final Context context, C1007870cE2 config, ViewOnClickListenerC1225604k7 viewOnClickListenerC1225604k7) {
        String businessName;
        FragmentActivity fragmentActivity;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = viewOnClickListenerC1225604k7;
        this.c = new LinkedHashMap();
        RequestSearchGuessWordViewModel requestSearchGuessWordViewModel = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            requestSearchGuessWordViewModel = (RequestSearchGuessWordViewModel) ViewModelProviders.of(fragmentActivity).get(RequestSearchGuessWordViewModel.class);
        }
        this.d = requestSearchGuessWordViewModel;
        this.f = new Object();
        this.g = config.LIZIZ;
        this.j = -1;
        this.s = true;
        this.f12111t = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(740));
        this.z = new C18NZ() { // from class: X.0c3u
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                if (!z) {
                    PoiSearchBar poiSearchBar = this.a;
                    poiSearchBar.h = null;
                    poiSearchBar.o = null;
                    poiSearchBar.C2.clear();
                    ((TextView) this.a.LIZ(R.id.et_search_kw)).setText(String.valueOf(context.getString(R.string.__res_0x7f1161e8)));
                    View viewLIZ = this.a.LIZ(R.id.eth);
                    if (viewLIZ != null) {
                        viewLIZ.setVisibility(8);
                    }
                }
            }
        };
        this.A = new InterfaceC1189650gxE() { // from class: X.0gx3
            @Override // X.InterfaceC1189650gxE
            public final void onFinish() throws NumberFormatException {
                String str;
                SuggestWordResponse suggestWordResponse;
                SuggestWordExtraInfo suggestWordExtraInfoLIZIZ;
                PoiSearchBar poiSearchBar = this.LIZ;
                SuggestWordTimeCost suggestWordTimeCostLIZ = null;
                if (poiSearchBar.e != null && (str = this.LIZ.getConfig().LIZ) != null && str.length() != 0 && Intrinsics.areEqual(str, C1189510gx0.LJII) && (suggestWordResponse = C1189510gx0.LIZLLL) != null && (suggestWordExtraInfoLIZIZ = suggestWordResponse.LIZIZ()) != null) {
                    suggestWordTimeCostLIZ = suggestWordExtraInfoLIZIZ.LIZ();
                }
                poiSearchBar.x1 = suggestWordTimeCostLIZ;
                PoiSearchBar poiSearchBar2 = this.LIZ;
                if (poiSearchBar2.R) {
                    poiSearchBar2.LJJ(poiSearchBar2.H0);
                }
            }
        };
        this.B = true;
        this.C = true;
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(741));
        this.H0 = "";
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 876));
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(870));
        this.V0 = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(869));
        this.L1 = "";
        this.P1 = -1;
        this.T1 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(743));
        this.V1 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(742));
        this.b2 = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(817));
        SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfigLIZ = SearchGrouponSmartPredictConfigExp.LIZ();
        this.v2 = (searchGrouponSmartPredictConfigLIZ == null || (businessName = searchGrouponSmartPredictConfigLIZ.getBusinessName()) == null) ? "groupon_tab_search_predict" : businessName;
        NearbyPageType nearbyPageType = config.LJ;
        if (nearbyPageType != null && !GroupBuySearchInboxWordPrefetchExp.LIZ(nearbyPageType)) {
            LJIIL(context);
        }
        this.C2 = new ArrayList<>();
        this.G2 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(739));
    }

    public final Bundle LJI(FragmentActivity fragmentActivity, String str, boolean z) throws JSONException {
        String str2 = this.a.LIZ;
        C0VSS c0vss = new C0VSS();
        CharSequence videoPhWord = getVideoPhWord();
        CharSequence labelType = getLabelType();
        JSONObject intermediatePageParameters = getIntermediatePageParameters();
        if (!TextUtils.isEmpty(str)) {
            c0vss.LIZIZ("keyword", str);
            c0vss.LIZIZ("search_from", "search_button");
            c0vss.LIZ.putInt("needBack2Origin", 1);
            c0vss.LIZIZ("search_pass_params_struct", this.V);
        }
        String str3 = this.a.LIZLLL;
        if (str3 != null) {
            c0vss.LIZIZ("life_homepage_fresh_type", str3);
        }
        c0vss.LIZ.putString("enter_from", str2);
        c0vss.LIZ.putString("enter_from_second", getEnterFromSecond());
        c0vss.LIZ.putString("group_id", this.i);
        c0vss.LIZ.putString("search_style", "life_mall_search");
        c0vss.LIZ.putString("display_hint", fragmentActivity.getString(R.string.__res_0x7f1161e8));
        c0vss.LIZ("hide_scan_view", true);
        if (videoPhWord != null) {
            c0vss.LIZIZ("video_ph_word", videoPhWord.toString());
        }
        if (labelType != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("special_type", labelType);
            if (videoPhWord != null) {
                jSONObject.put("word", videoPhWord.toString());
            }
            c0vss.LIZIZ("video_ph_word_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(intermediatePageParameters);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("life_trace_params", getLifeTraceParams());
        String json = GsonUtil.toJson(linkedHashMap);
        c0vss.LIZ.putString("middleInfoExtra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c0vss.LIZ.putString("penetrate_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c0vss.LIZ.putString("trans_event_extra", GsonUtil.toJson(MapsKt__MapsJVMKt.mapOf(new Pair("recommend_reason", this.u))));
        c0vss.LIZ.putString("mob_params_extra", json);
        c0vss.LIZ("gs_touch_prefetch", z);
        Bundle bundle = c0vss.LIZ;
        Intrinsics.checkNotNullExpressionValue(bundle, "builder(...)");
        return bundle;
    }

    public static boolean LJIJ(View view, float f, float f2, float f3) {
        float f4 = -f3;
        if (f >= f4 && f2 >= f4 && f < (view.getRight() - view.getLeft()) + f3 && f2 < (view.getBottom() - view.getTop()) + f3) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(final String str, Map map, final String str2, Integer num) throws JSONException {
        String strLIZIZ;
        String enterSearchFrom;
        String lifeHomepageFreshType;
        String enterSearchFrom2;
        String enterFromSecond;
        String enterSearchFrom3;
        String enterFromSecond2;
        String strInjectCommonTransInfo;
        Integer num2 = num;
        boolean z = this.s;
        NearbyPageType nearbyPageType = this.a.LJ;
        String searchStyle = null;
        if (nearbyPageType != null) {
            strLIZIZ = C979750bUg.LIZIZ(nearbyPageType);
        } else {
            strLIZIZ = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("manual_search_excitation", 1);
        LifeChannelGoldTaskExp.LIZ.getClass();
        jSONObject.put("show_gold_task", LifeChannelGoldTaskExp.LIZIZ);
        jSONObject.put("start_session", z ? 1 : 0);
        if (!jSONObject.has("poi_city")) {
            jSONObject.put("poi_city", strLIZIZ);
        }
        if (SearchPassLifeTrackerParamsExp.INSTANCE.getEnable() && (strInjectCommonTransInfo = C2401111IsM.LIZIZ.LJIJJLI().injectCommonTransInfo()) != null) {
            jSONObject.put("common_trans_info", strInjectCommonTransInfo);
        }
        this.l = jSONObject;
        getLifeSearchParams().LIZLLL = String.valueOf(this.l);
        getLifeSearchParams().LIZ = getBusinessId();
        C1189600gx9 lifeSearchParams = getLifeSearchParams();
        if (num2 == null) {
            num2 = 1;
        }
        lifeSearchParams.LIZJ = num2;
        this.R = false;
        this.V = null;
        if (this.e != null) {
            C1189510gx0.LJI = new C1189620gxB();
            C1189510gx0.LIZLLL = null;
            C1189510gx0.LJ = null;
            C1189510gx0.LJII = null;
        }
        if (Intrinsics.areEqual(this.a.LIZ, "homepage_life") && PoiSearchBarGuessSseExp.LIZ() && ((List) SearchBarGuessSseRefreshTypeWhiteList.LIZIZ.getValue()).contains(str)) {
            if (this.e == null) {
                if (PoiSearchBarGuessSseExp.LIZ()) {
                    Task.callInBackground(new ACallableS413S0100000_26(this, 14));
                }
            } else if (this.e != null) {
                JSONObject jSONObject2 = this.l;
                final Function1<SuggestWordResponse, Unit> function1 = new Function1<SuggestWordResponse, Unit>() { // from class: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar$requestGuessWordBySse$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SuggestWordResponse suggestWordResponse) throws JSONException, NumberFormatException {
                        List<Word> arrayList;
                        TypeWords typeWords;
                        SuggestWordResponse suggestWordResponse2 = suggestWordResponse;
                        if (suggestWordResponse2 == null) {
                            this.this$0.LJIL(str, str2);
                        } else {
                            List<TypeWords> listLIZ = suggestWordResponse2.LIZ();
                            if (listLIZ == null || (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) == null || (arrayList = typeWords.LIZLLL()) == null) {
                                arrayList = new ArrayList<>();
                            }
                            if (arrayList.size() > 1) {
                                int size = arrayList.size();
                                for (int i = 1; i < size; i++) {
                                    this.this$0.C2.add(new C1189210gwW(arrayList.get(i), suggestWordResponse2));
                                }
                            }
                            PoiSearchBar poiSearchBar = this.this$0;
                            poiSearchBar.R = true;
                            poiSearchBar.LJIILJJIL((Word) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0), suggestWordResponse2, str, false, null);
                        }
                        return Unit.INSTANCE;
                    }
                };
                SearchEnterParam searchEnterParam = C1189510gx0.LJIIZILJ;
                if (searchEnterParam != null) {
                    enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                } else {
                    enterSearchFrom = null;
                }
                C1189510gx0.LJII = enterSearchFrom;
                SearchEnterParam searchEnterParam2 = C1189510gx0.LJIIZILJ;
                if (searchEnterParam2 != null) {
                    lifeHomepageFreshType = searchEnterParam2.getLifeHomepageFreshType();
                } else {
                    lifeHomepageFreshType = null;
                }
                IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
                C1189620gxB c1189620gxB = C1189510gx0.LJI;
                String curUserId = iAccountUserServiceUserService.getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                c1189620gxB.getClass();
                c1189620gxB.LIZIZ = curUserId;
                Map<String, String> dataForSearch = NearbyServiceImpl.LIZIZ().getNearbyDataProvider().getDataForSearch(lifeHomepageFreshType);
                C1189620gxB c1189620gxB2 = C1189510gx0.LJI;
                String str3 = dataForSearch.get("poi_city");
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                c1189620gxB2.getClass();
                c1189620gxB2.LIZ = str3;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject3 = new JSONObject();
                if (jSONObject2 != null) {
                    C494901pY.LIZ(jSONObject3, jSONObject2);
                }
                SearchEnterParam searchEnterParam3 = C1189510gx0.LJIIZILJ;
                if (searchEnterParam3 != null) {
                    JSONArray jSONArrayLIZJ = C1189510gx0.LJIILLIIL;
                    if (jSONArrayLIZJ == null) {
                        jSONArrayLIZJ = SearchAdvanceNetRequestPresenter.LIZJ(searchEnterParam3, false);
                    }
                    jSONObject3.put("history_search_query", jSONArrayLIZJ);
                }
                SearchEnterParam searchEnterParam4 = C1189510gx0.LJIIZILJ;
                if (searchEnterParam4 == null || (enterSearchFrom2 = searchEnterParam4.getEnterSearchFrom()) == null) {
                    enterSearchFrom2 = "";
                }
                jSONObject3.put("enter_from", enterSearchFrom2);
                SearchEnterParam searchEnterParam5 = C1189510gx0.LJIIZILJ;
                if (searchEnterParam5 == null || (enterFromSecond = searchEnterParam5.getEnterFromSecond()) == null) {
                    enterFromSecond = "";
                }
                jSONObject3.put("enter_from_second", enterFromSecond);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("penetrate_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                linkedHashMap.put("presearch", "");
                linkedHashMap.put("pd", "poi_service");
                SearchEnterParam searchEnterParam6 = C1189510gx0.LJIIZILJ;
                if (searchEnterParam6 == null || (enterSearchFrom3 = searchEnterParam6.getEnterSearchFrom()) == null) {
                    enterSearchFrom3 = "";
                }
                linkedHashMap.put("enter_from", enterSearchFrom3);
                SearchEnterParam searchEnterParam7 = C1189510gx0.LJIIZILJ;
                if (searchEnterParam7 != null && (enterFromSecond2 = searchEnterParam7.getEnterFromSecond()) != null) {
                    str4 = enterFromSecond2;
                }
                linkedHashMap.put("enter_from_second", str4);
                C1189510gx0.LJIILIIL = System.currentTimeMillis() - jCurrentTimeMillis;
                C1189510gx0.LJIIIIZZ = System.currentTimeMillis();
                SearchGuessSseMobEvent searchGuessSseMobEvent = new SearchGuessSseMobEvent();
                SearchEnterParam searchEnterParam8 = C1189510gx0.LJIIZILJ;
                if (searchEnterParam8 != null) {
                    searchStyle = searchEnterParam8.getSearchStyle();
                }
                searchGuessSseMobEvent.LJIJJLI(Scene.SCENE_SERVICE, searchStyle);
                searchGuessSseMobEvent.LJIJJLI("status", "start");
                searchGuessSseMobEvent.post();
                C1189510gx0.LJFF = false;
                C1189510gx0.LJIIJ = -1L;
                C1189510gx0.LJIIJJI = -1L;
                SseNetworkManager sseNetworkManager = C1189510gx0.LJIILL;
                if (sseNetworkManager == null) {
                    return;
                }
                sseNetworkManager.LIZJ(linkedHashMap, new InterfaceC1219890hk0() { // from class: X.0gwz
                    @Override // X.InterfaceC1219890hk0
                    public final void LLJJJ(String clientRequestId) {
                        Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                    }

                    @Override // X.InterfaceC1219890hk0
                    public final void onStart(String clientRequestId) {
                        Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                    }

                    @Override // X.InterfaceC1219890hk0
                    public final void onFinish(String clientRequestId) {
                        String searchStyle2;
                        Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                        SearchGuessSseMobEvent searchGuessSseMobEvent2 = new SearchGuessSseMobEvent();
                        SearchEnterParam searchEnterParam9 = C1189510gx0.LJIIZILJ;
                        if (searchEnterParam9 != null) {
                            searchStyle2 = searchEnterParam9.getSearchStyle();
                        } else {
                            searchStyle2 = null;
                        }
                        searchGuessSseMobEvent2.LJIJJLI(Scene.SCENE_SERVICE, searchStyle2);
                        searchGuessSseMobEvent2.LJIJJLI("status", "success");
                        searchGuessSseMobEvent2.LJIJJLI("inbox_net_all_consume", String.valueOf(Long.valueOf(C1189510gx0.LJIIIZ - C1189510gx0.LJIIIIZZ)));
                        Long lValueOf = Long.valueOf(C1189510gx0.LJIIJ);
                        if (lValueOf != null && lValueOf.longValue() > 0) {
                            searchGuessSseMobEvent2.LJIJJLI("inbox_net_consume", lValueOf.toString());
                        }
                        searchGuessSseMobEvent2.LJIJJLI("inbox_process_consume", String.valueOf(C1189510gx0.LJIIJJI));
                        searchGuessSseMobEvent2.LJIJJLI("recom_net_consume", String.valueOf(Long.valueOf(C1189510gx0.LJIIL - C1189510gx0.LJIIIZ)));
                        searchGuessSseMobEvent2.LJIJJLI("build_penetrate_params_cost", String.valueOf(Long.valueOf(C1189510gx0.LJIILIIL)));
                        searchGuessSseMobEvent2.post();
                        Iterator it = ((ArrayList) C1189510gx0.LJIILJJIL).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1189650gxE) it.next()).onFinish();
                        }
                    }

                    @Override // X.InterfaceC1219890hk0
                    public final void onError(String clientRequestId, String reason, Throwable th) {
                        String searchStyle2;
                        Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        C1189510gx0 c1189510gx0 = C1189510gx0.LIZ;
                        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(function1, (Function1<? super SuggestWordResponse, Unit>) 906);
                        if (!C1189510gx0.LJFF) {
                            aLambdaS857S0100000_26.invoke();
                            C1189510gx0.LJFF = true;
                        }
                        SearchGuessSseMobEvent searchGuessSseMobEvent2 = new SearchGuessSseMobEvent();
                        SearchEnterParam searchEnterParam9 = C1189510gx0.LJIIZILJ;
                        if (searchEnterParam9 != null) {
                            searchStyle2 = searchEnterParam9.getSearchStyle();
                        } else {
                            searchStyle2 = null;
                        }
                        searchGuessSseMobEvent2.LJIJJLI(Scene.SCENE_SERVICE, searchStyle2);
                        searchGuessSseMobEvent2.LJIJJLI("status", "fail");
                        searchGuessSseMobEvent2.LJIJJLI("fail_reason", reason);
                        searchGuessSseMobEvent2.post();
                    }

                    @Override // X.InterfaceC1219890hk0
                    public final void LIZ(long j, Object obj, long j2, String clientRequestId) {
                        String word;
                        TypeWords typeWords;
                        List<Word> listLIZLLL;
                        Word word2;
                        TypeWords typeWords2;
                        Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                        String type = null;
                        if (!(obj instanceof SuggestWordResponse)) {
                            C1181130gjU.LIZ("GuessSsePresenter", "onStream, 数据类型错误");
                            C1189510gx0 c1189510gx0 = C1189510gx0.LIZ;
                            ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(function1, (Function1<? super SuggestWordResponse, Unit>) 907);
                            if (!C1189510gx0.LJFF) {
                                aLambdaS857S0100000_26.invoke();
                                C1189510gx0.LJFF = true;
                            }
                            SearchGuessSseMobEvent searchGuessSseMobEvent2 = new SearchGuessSseMobEvent();
                            SearchEnterParam searchEnterParam9 = C1189510gx0.LJIIZILJ;
                            if (searchEnterParam9 != null) {
                                type = searchEnterParam9.getSearchStyle();
                            }
                            searchGuessSseMobEvent2.LJIJJLI(Scene.SCENE_SERVICE, type);
                            searchGuessSseMobEvent2.LJIJJLI("status", "fail");
                            searchGuessSseMobEvent2.LJIJJLI("fail_reason", "data type error");
                            searchGuessSseMobEvent2.post();
                            return;
                        }
                        SuggestWordResponse suggestWordResponse = (SuggestWordResponse) obj;
                        List<TypeWords> listLIZ = suggestWordResponse.LIZ();
                        if (listLIZ != null && (typeWords2 = (TypeWords) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
                            type = typeWords2.getType();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onStream, 返回的类型：");
                        sb.append(type);
                        C1181130gjU.LIZ("GuessSsePresenter", StringBuilderCache.release(sb));
                        if (Intrinsics.areEqual("inbox", type)) {
                            C1189510gx0 c1189510gx02 = C1189510gx0.LIZ;
                            C1189510gx0.LJIIIZ = System.currentTimeMillis();
                            C1189510gx0.LJIIJ = j;
                            C1189510gx0.LJIIJJI = j2;
                            ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26((Function1) function1, (Function1<? super SuggestWordResponse, Unit>) obj, (Object) 59);
                            if (!C1189510gx0.LJFF) {
                                aLambdaS551S0200000_26.invoke();
                                C1189510gx0.LJFF = true;
                                return;
                            }
                            return;
                        }
                        if (!Intrinsics.areEqual("recom", type)) {
                            return;
                        }
                        C1189620gxB c1189620gxB3 = C1189510gx0.LJI;
                        List<TypeWords> listLIZ2 = suggestWordResponse.LIZ();
                        if (listLIZ2 == null || (typeWords = (TypeWords) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 0)) == null || (listLIZLLL = typeWords.LIZLLL()) == null || (word2 = (Word) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, 0)) == null || (word = word2.getWord()) == null) {
                            word = "";
                        }
                        c1189620gxB3.getClass();
                        c1189620gxB3.LIZJ = word;
                        C1189510gx0.LIZLLL = suggestWordResponse;
                        C1189510gx0.LJI.LIZLLL = System.currentTimeMillis();
                        C1189510gx0.LJIIL = System.currentTimeMillis();
                        C1189510gx0.LJ = GsonUtil.toJson(obj);
                    }
                });
                return;
            }
        }
        LJIL(str, str2);
    }

    public final void LJIILJJIL(final Word word, final SuggestWordResponse suggestWordResponse, final String str, final boolean z, final String str2) throws JSONException, NumberFormatException {
        CharSequence text;
        int iLIZIZ;
        Long lValueOf;
        this.K = System.currentTimeMillis();
        boolean z2 = false;
        this.y1 = false;
        if (this.u1) {
            return;
        }
        if (GroupBuySearchInboxWordCacheExp.LIZ()) {
            DmtTextView dmtTextView = (DmtTextView) LIZ(R.id.et_search_kw);
            if (dmtTextView != null) {
                text = dmtTextView.getText();
            } else {
                text = null;
            }
            if (!Intrinsics.areEqual(text, String.valueOf(getContext().getString(R.string.__res_0x7f1161e8)))) {
                if (word == null) {
                    ((Keva) getSearchBarWordCacheManager().LIZ.getValue()).clear();
                    Word word2 = this.f12110m;
                    if (word2 != null && word2.isCachedWord()) {
                        this.f12110m = null;
                        this.h = null;
                        TextView textView = (TextView) LIZ(R.id.et_search_kw);
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        textView.setText(String.valueOf(context.getString(R.string.__res_0x7f1161e8)));
                        textView.setTextColor(C01Q6.LIZ("#99161823"));
                    }
                }
                RenderFrequencyManager renderFrequencyManager = getRenderFrequencyManager();
                String type = RenderFrequencyManager.RenderType.POI_SEARCH_BAR_WORD.getType();
                C1189590gx8 c1189590gx8 = (C1189590gx8) GroupBuySearchInboxWordCacheExp.LIZ.getValue();
                if (c1189590gx8 != null) {
                    iLIZIZ = c1189590gx8.LIZIZ();
                } else {
                    iLIZIZ = LivePhotoEditExperiments.DEFAULT;
                }
                renderFrequencyManager.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = (Long) ((LinkedHashMap) renderFrequencyManager.LIZ).get(type);
                if (l != null) {
                    long jLongValue = l.longValue();
                    long j = jCurrentTimeMillis - jLongValue;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryGetRemainFrequencyTime: lastRenderTime");
                    sb.append(jLongValue);
                    sb.append(" timeDifference");
                    sb.append(j);
                    sb.append(" result");
                    long j2 = iLIZIZ;
                    if (j > j2) {
                        z2 = true;
                    }
                    sb.append(z2);
                    StringBuilderCache.release(sb);
                    if (j <= j2 && (lValueOf = Long.valueOf(j2 - j)) != null) {
                        long jLongValue2 = lValueOf.longValue();
                        this.y1 = true;
                        this.C1 = System.currentTimeMillis();
                        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0gx7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException, NumberFormatException {
                                this.a.LJIJI(word, suggestWordResponse, str, z, str2);
                            }
                        }, jLongValue2);
                        return;
                    }
                }
            }
        }
        LJIJI(word, suggestWordResponse, str, z, str2);
    }

    public final void LJIJI(Word word, SuggestWordResponse suggestWordResponse, String str, boolean z, String str2) throws JSONException, NumberFormatException {
        Boolean enable;
        String recommendReason;
        String recommendReason2;
        String strLIZJ;
        SuggestWordExtraInfo suggestWordExtraInfoLIZIZ;
        CommentExtraInfo extraInfo;
        String searchPassParamsStruct;
        CharSequence text;
        if (this.C1 != 0) {
            this.H1 = System.currentTimeMillis();
            RenderFrequencyManager renderFrequencyManager = getRenderFrequencyManager();
            String type = RenderFrequencyManager.RenderType.POI_SEARCH_BAR_WORD.getType();
            long j = this.H1 - this.C1;
            renderFrequencyManager.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            renderFrequencyManager.LIZIZ.put(type, Long.valueOf(j));
            this.C1 = 0L;
        }
        SuggestWordTimeCost suggestWordTimeCostLIZ = null;
        if (GroupBuySearchInboxWordCacheExp.LIZ()) {
            DmtTextView dmtTextView = (DmtTextView) LIZ(R.id.et_search_kw);
            if (dmtTextView != null) {
                text = dmtTextView.getText();
            } else {
                text = null;
            }
            if (!Intrinsics.areEqual(text, String.valueOf(getContext().getString(R.string.__res_0x7f1161e8)))) {
                RenderFrequencyManager renderFrequencyManager2 = getRenderFrequencyManager();
                String type2 = RenderFrequencyManager.RenderType.POI_SEARCH_BAR_WORD.getType();
                renderFrequencyManager2.getClass();
                Intrinsics.checkNotNullParameter(type2, "type");
                renderFrequencyManager2.LIZ.put(type2, Long.valueOf(System.currentTimeMillis()));
            }
        }
        if (word != null) {
            this.h = word.getWord();
            this.f12110m = word;
            Params params = word.getParams();
            if (params != null) {
                recommendReason2 = params.getRecommendReason();
            } else {
                recommendReason2 = null;
            }
            this.u = recommendReason2;
            this.H0 = str;
            if (z) {
                this.n = str2;
            } else {
                if (suggestWordResponse != null) {
                    strLIZJ = suggestWordResponse.LIZJ();
                } else {
                    strLIZJ = null;
                }
                this.n = strLIZJ;
            }
            Params params2 = word.getParams();
            if (params2 != null && (extraInfo = params2.getExtraInfo()) != null && (searchPassParamsStruct = extraInfo.getSearchPassParamsStruct()) != null) {
                this.V = searchPassParamsStruct;
            }
            LJJIIJZLJL(word, str);
            if (this.p) {
                LJJII(this.f12110m);
            } else {
                this.r = true;
            }
            if (suggestWordResponse != null && (suggestWordExtraInfoLIZIZ = suggestWordResponse.LIZIZ()) != null) {
                suggestWordTimeCostLIZ = suggestWordExtraInfoLIZIZ.LIZ();
            }
            this.v1 = suggestWordTimeCostLIZ;
            if (GroupBuySearchInboxWordCacheExp.LIZ() && !word.isCachedWord()) {
                SearchBarWordCacheManager searchBarWordCacheManager = getSearchBarWordCacheManager();
                final SearchBarWordCacheManager searchBarWordCacheManager2 = getSearchBarWordCacheManager();
                searchBarWordCacheManager.getClass();
                final Word word2 = word.copyForStore();
                final String str3 = this.n;
                final String str4 = this.x;
                final String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                searchBarWordCacheManager2.getClass();
                Intrinsics.checkNotNullParameter(word2, "word");
                Task.callInBackground(new Callable() { // from class: X.0Uvq
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str5;
                        String str6 = str4;
                        if (str6 != null && str6.length() != 0 && curUserId.length() != 0 && (str5 = str3) != null && str5.length() != 0) {
                            ((Keva) searchBarWordCacheManager2.LIZ.getValue()).storeString("outer_bar_word", GsonUtil.toJson(new C794620UzZ(word2, str3, curUserId, str4)));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        this.x2 = 0L;
        this.y2 = 0L;
        SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfigLIZ = SearchGrouponSmartPredictConfigExp.LIZ();
        if (searchGrouponSmartPredictConfigLIZ != null && (enable = searchGrouponSmartPredictConfigLIZ.getEnable()) != null && enable.booleanValue()) {
            if (this.g2 == 1) {
                getSmartMobService().LIZ(0, this.v2, "poi_groupon_guess_word_prefetch", "refresh");
            }
            if (this.p2 == 1 || this.u2 == 1) {
                getSmartMobService().LIZ(0, this.v2, "poi_groupon_result_prefetch", "refresh");
            }
            this.g2 = 0;
            this.p2 = 0;
            this.u2 = 0;
            if (word != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("keyword", word.getWord());
                Params params3 = word.getParams();
                if (params3 == null || (recommendReason = params3.getRecommendReason()) == null) {
                    recommendReason = "";
                }
                jSONObject.put("recommand_reason", recommendReason);
                jSONObject.put("trigger_type", str);
                getSmartTaskService().runTask(new SearchSmartInData("poi", "search_groupon_prefetch", this.v2, jSONObject, 0.0f, false, null, null, null, 464, null), new SearchSmartCallback() { // from class: X.0gx6
                    @Override // com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback
                    public final void onResult(final SearchSmartOutData it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        final PoiSearchBar poiSearchBar = this.LIZ;
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0gx1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int iOptInt;
                                Boolean enableGuessPrefetch;
                                Boolean enableResultPrefetch;
                                JSONObject resultData = it.getResultData();
                                if (resultData != null) {
                                    iOptInt = resultData.optInt("action_type", 0);
                                } else {
                                    iOptInt = 0;
                                }
                                if (it.getSuccess()) {
                                    if (iOptInt != 1) {
                                        if (iOptInt != 2) {
                                            poiSearchBar.getSmartMobService().LIZIZ(0, poiSearchBar.v2, "poi_groupon_guess_word_prefetch|poi_groupon_result_prefetch");
                                            return;
                                        }
                                        poiSearchBar.getSmartMobService().LIZIZ(1, poiSearchBar.v2, "poi_groupon_result_prefetch");
                                        SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfigLIZ2 = SearchGrouponSmartPredictConfigExp.LIZ();
                                        if (searchGrouponSmartPredictConfigLIZ2 != null && (enableResultPrefetch = searchGrouponSmartPredictConfigLIZ2.getEnableResultPrefetch()) != null && enableResultPrefetch.booleanValue()) {
                                            String strLIZJ2 = C21579419Qn.LIZJ();
                                            String keyword = poiSearchBar.getKeyword();
                                            FragmentActivity activity = poiSearchBar.getActivity();
                                            if (activity != null) {
                                                PoiSearchBar poiSearchBar2 = poiSearchBar;
                                                String strLJJIIJ = PoiSearchBar.LJJIIJ(poiSearchBar2.LJI(activity, keyword, false));
                                                if (strLJJIIJ != null) {
                                                    C1IUN c1iun = C1IUN.LIZJ;
                                                    Context context = poiSearchBar2.getContext();
                                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                                    SearchResultParam searchResultParamLLLLLZ = c1iun.LLLLLZ(context, strLJJIIJ);
                                                    if (strLIZJ2 != null && searchResultParamLLLLLZ != null) {
                                                        c1iun.R(poiSearchBar2.V);
                                                        searchResultParamLLLLLZ.setUniquePredictId(strLIZJ2);
                                                        searchResultParamLLLLLZ.setPrefetchType("smart");
                                                        ISearchPoiResultDataPrefetchHelper iSearchPoiResultDataPrefetchHelperLLZ = c1iun.LLZ();
                                                        if (iSearchPoiResultDataPrefetchHelperLLZ != null) {
                                                            iSearchPoiResultDataPrefetchHelperLLZ.predictPrefetchNative(searchResultParamLLLLLZ);
                                                        }
                                                    }
                                                }
                                            }
                                            poiSearchBar.getClass();
                                            poiSearchBar.p2 = 1;
                                            return;
                                        }
                                        poiSearchBar.u2 = 1;
                                        return;
                                    }
                                    poiSearchBar.getSmartMobService().LIZIZ(1, poiSearchBar.v2, "poi_groupon_guess_word_prefetch");
                                    SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfigLIZ3 = SearchGrouponSmartPredictConfigExp.LIZ();
                                    if (searchGrouponSmartPredictConfigLIZ3 == null || (enableGuessPrefetch = searchGrouponSmartPredictConfigLIZ3.getEnableGuessPrefetch()) == null || !enableGuessPrefetch.booleanValue()) {
                                        return;
                                    }
                                    PoiSearchBar poiSearchBar3 = poiSearchBar;
                                    if (!poiSearchBar3.R) {
                                        if (!PoiSearchBar.LJJIII(poiSearchBar3.getSearchEnterParam(), poiSearchBar.getConfig().LIZ)) {
                                            return;
                                        }
                                        poiSearchBar.g2 = 1;
                                        return;
                                    }
                                    poiSearchBar3.getSmartMobService().LIZ(0, poiSearchBar.v2, "poi_groupon_guess_word_prefetch", "not_allow_by_business");
                                }
                            }
                        });
                    }
                });
            }
        }
    }
}
