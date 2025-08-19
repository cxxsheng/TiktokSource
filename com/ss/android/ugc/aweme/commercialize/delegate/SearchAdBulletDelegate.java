package com.ss.android.ugc.aweme.commercialize.delegate;

import X.C0Y1F;
import X.C0YOQ;
import X.C0YOT;
import X.C21629419e5;
import X.C528501uy;
import X.C874790YDi;
import X.C877210YMq;
import X.InterfaceC2238708j8;
import X.InterfaceC896180Yyz;
import Y.ACallableS116S0200000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import bolts.Task;
import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchLynxBindOptimisationExperiment;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import com.ss.android.ugc.aweme.commercialize.event.SearchImmersiveEggEvent;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdDynamicPatchData;
import com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS116S1000000_21;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdBulletDelegate implements InterfaceC896180Yyz {
    public DynamicPatch LIZIZ;
    public boolean LIZJ;
    public String LJ;
    public AwemeRawAd LJFF;
    public WeakReference<Context> LJI;
    public SearchCardUiInfo LJII;
    public long LJIIIIZZ;
    public Function2<? super String, ? super JSONObject, Unit> LIZ = AFLambdaS417S0000000_4.get$arr$(50);
    public String LIZLLL = "loading";

    public final String LJ() {
        DynamicPatch dynamicPatch = this.LIZIZ;
        if (dynamicPatch != null) {
            return dynamicPatch.getSchema();
        }
        return null;
    }

    public SearchAdBulletDelegate() {
        EventBusWrapper.register(this);
    }

    public final boolean LJII() {
        DynamicPatch dynamicPatch = this.LIZIZ;
        if ((dynamicPatch == null || dynamicPatch.getAdStyleType() <= 0) && AdEventUtil.INSTANCE.getLynxAwemeRawAd(this.LIZIZ) == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC896180Yyz
    public final void loadSuccess() {
        this.LIZJ = true;
        if (LJII()) {
            C0YOQ.LIZJ(LJ(), this.LJFF, 1, null, 24);
            String strLJ = LJ();
            AwemeRawAd awemeRawAd = this.LJFF;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("first_screen_duration", Long.valueOf(System.currentTimeMillis() - this.LJIIIIZZ));
            C0YOQ.LIZIZ("first_screen_finish", strLJ, awemeRawAd, null, null, null, linkedHashMap, true, 56);
        }
    }

    @Override // X.InterfaceC896180Yyz
    public final void onDestroy() {
        this.LJI = null;
        EventBusWrapper.unregister(this);
        ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ = SearchAdPreloadService.LIZIZ();
        if (iSearchAdPreloadServiceLIZIZ != null) {
            iSearchAdPreloadServiceLIZIZ.destoryPreload(AdEventUtil.INSTANCE.getLynxAwemeRawAd(this.LIZIZ));
        }
        ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ2 = SearchAdPreloadService.LIZIZ();
        if (iSearchAdPreloadServiceLIZIZ2 != null) {
            iSearchAdPreloadServiceLIZIZ2.clear(AdEventUtil.INSTANCE.getLynxAwemeRawAd(this.LIZIZ));
        }
        AtmSDK.INSTANCE.deleteStaticVariables(CollectionsKt__CollectionsJVMKt.listOf("card_name"));
    }

    public final AwemeRawAd LIZLLL() {
        SearchAdDynamicPatchData searchAdDynamicPatchData;
        AwemeRawAd awemeRawAd = new AwemeRawAd();
        DynamicPatch dynamicPatch = this.LIZIZ;
        int adStyleType = 0;
        if (dynamicPatch != null && dynamicPatch.getAdStyleType() > 0) {
            DynamicPatch dynamicPatch2 = this.LIZIZ;
            if (dynamicPatch2 != null && (searchAdDynamicPatchData = dynamicPatch2.getSearchAdDynamicPatchData()) != null) {
                awemeRawAd.setCreativeId(searchAdDynamicPatchData.getCreativeId());
                awemeRawAd.setGroupId(searchAdDynamicPatchData.getGroupId());
                awemeRawAd.setLogExtra(searchAdDynamicPatchData.getLogExtra());
                DynamicPatch dynamicPatch3 = this.LIZIZ;
                if (dynamicPatch3 != null) {
                    adStyleType = dynamicPatch3.getAdStyleType();
                }
                awemeRawAd.setAdStyleType(adStyleType);
            } else {
                AwemeRawAd lynxAwemeRawAd = AdEventUtil.INSTANCE.getLynxAwemeRawAd(this.LIZIZ);
                if (lynxAwemeRawAd != null) {
                    return lynxAwemeRawAd;
                }
                return awemeRawAd;
            }
        } else {
            AwemeRawAd lynxAwemeRawAd2 = AdEventUtil.INSTANCE.getLynxAwemeRawAd(this.LIZIZ);
            if (lynxAwemeRawAd2 != null) {
                return lynxAwemeRawAd2;
            }
        }
        return awemeRawAd;
    }

    @Override // X.InterfaceC896180Yyz
    public final void LIZJ(Function2<? super String, ? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    @Override // X.InterfaceC896180Yyz
    public final void LIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.LIZJ = false;
        DynamicPatch dynamicPatch = this.LIZIZ;
        if (dynamicPatch != null) {
            this.LIZLLL = e.getMessage();
            SearchAdDataUtils.onSearchMixBulletViewHolderLoadFail(dynamicPatch, e);
            if (LJII()) {
                C0YOQ.LIZJ(LJ(), this.LJFF, 0, this.LIZLLL, 16);
            }
        }
    }

    public final void LJFF(JSONObject jSONObject) {
        if (jSONObject != null && StringUtilsKt.isNonNullOrEmpty(this.LJ) && Intrinsics.areEqual(C874790YDi.LIZ, this.LJ)) {
            jSONObject.putOpt("adShowedBefore", Boolean.TRUE);
        }
        if (LJII()) {
            C0YOQ.LIZIZ("show_before", LJ(), this.LJFF, null, null, null, null, false, 64);
        }
    }

    @Subscribe
    public final void sendEventToFE(SearchImmersiveEggEvent searchImmersiveEggEvent) {
        String eventName;
        String data;
        String eventName2;
        if (LJII()) {
            String data2 = null;
            if (searchImmersiveEggEvent != null) {
                eventName = searchImmersiveEggEvent.getEventName();
            } else {
                eventName = null;
            }
            if (StringExtKt.isNotNullOrEmpty(eventName)) {
                if (searchImmersiveEggEvent != null) {
                    data = searchImmersiveEggEvent.getData();
                } else {
                    data = null;
                }
                if (StringExtKt.isNotNullOrEmpty(data)) {
                    try {
                        Function2<? super String, ? super JSONObject, Unit> function2 = this.LIZ;
                        if (searchImmersiveEggEvent == null || (eventName2 = searchImmersiveEggEvent.getEventName()) == null) {
                            eventName2 = "";
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (searchImmersiveEggEvent != null) {
                            data2 = searchImmersiveEggEvent.getData();
                        }
                        jSONObject.put("data", data2);
                        function2.invoke(eventName2, jSONObject);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.del.sea238", "senetfe", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }

    @Subscribe
    public final void onSearchLynxLongPress(C528501uy event) {
        List<Aweme> awemeList;
        Aweme aweme;
        Object obj;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        WeakReference<Context> weakReference;
        Context context;
        String strLIZ;
        MultiColumnViewModel multiColumnViewModelLJJIJL;
        Integer numValueOf;
        Map map;
        Intrinsics.checkNotNullParameter(event, "event");
        DynamicPatch dynamicPatch = this.LIZIZ;
        if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, 0)) != null) {
            Object obj2 = event.LIZ;
            if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                obj = map.get("creative_id");
            } else {
                obj = null;
            }
            if (!(obj instanceof String)) {
                obj = null;
            }
            if (aweme.isAd()) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                if (Intrinsics.areEqual(creativeIdStr, obj) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getShowAdLabel(), Boolean.TRUE) && (weakReference = this.LJI) != null && (context = weakReference.get()) != null) {
                    if (SearchMultiColumnOptV1.LIZ()) {
                        strLIZ = C0Y1F.LIZ(this.LJII);
                    } else {
                        ISearchBusinessService.LIZ.getClass();
                        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                        if (iSearchBusinessServiceLIZIZ != null && (multiColumnViewModelLJJIJL = iSearchBusinessServiceLIZIZ.LJJIJL(context)) != null && (numValueOf = Integer.valueOf(multiColumnViewModelLJJIJL.al1())) != null && numValueOf.intValue() == 2 && C0YOT.LIZ(this.LJII)) {
                            strLIZ = "dual";
                        } else {
                            strLIZ = "single";
                        }
                    }
                    AtmSDK atmSDK = AtmSDK.INSTANCE;
                    HashMap map2 = new HashMap();
                    map2.put("column_type", new ALambdaS116S1000000_21(strLIZ, 0));
                    map2.put("author_id", new ALambdaS835S0100000_4(aweme, 167));
                    atmSDK.injectStaticVariables(map2);
                    LongPressPanelParams longPressPanelParams = new LongPressPanelParams();
                    longPressPanelParams.setAweme(aweme);
                    longPressPanelParams.setEnterFrom("general_search");
                    longPressPanelParams.setOriginEnterMethod("long_press");
                    Bundle bundle = new Bundle();
                    FragmentBundleDataDelegateKt.put(bundle, "column_type", strLIZ);
                    FragmentBundleDataDelegateKt.put(bundle, "tag", "result_ad");
                    longPressPanelParams.setExtras(bundle);
                    longPressPanelParams.setOccasion(LongPressPanelOccasion.SEARCH_RESULT_AD);
                    Bundle extras = longPressPanelParams.getExtras();
                    if (extras != null) {
                        extras.putInt("hide_listen_aweme", 1);
                    }
                    LongPressPanelLauncher.launch(context, longPressPanelParams, (InterfaceC2238708j8<C21629419e5>) null);
                }
            }
        }
    }

    public final void LJI(View view, final AwemeRawAd awemeRawAd) {
        ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ = SearchAdPreloadService.LIZIZ();
        if (iSearchAdPreloadServiceLIZIZ != null) {
            iSearchAdPreloadServiceLIZIZ.preloadWebViewRes(AdEventUtil.INSTANCE.getLynxAwemeRawAd(this.LIZIZ));
        }
        C0YOQ.LIZLLL(LJ(), awemeRawAd, 4);
        SearchViewCheckShowService.LJI().LIZLLL(view, new Runnable() { // from class: X.0YOS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Aweme> awemeList;
                String creativeIdStr;
                this.a.LIZ.invoke("viewShow", new JSONObject());
                C0YOQ.LIZIZ("adtrace_try_show", this.a.LJ(), awemeRawAd, null, null, null, null, false, 64);
                SearchAdBulletDelegate searchAdBulletDelegate = this.a;
                if (searchAdBulletDelegate.LIZJ) {
                    DynamicPatch dynamicPatch = searchAdBulletDelegate.LIZIZ;
                    if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                        Iterator<T> it = awemeList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (AwemeRawAdExtensions.LIZIZ((Aweme) next) != null) {
                                if (next != null) {
                                    AwemeRawAd awemeRawAd2 = awemeRawAd;
                                    ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
                                    if (awemeRawAd2 != null) {
                                        creativeIdStr = awemeRawAd2.getCreativeIdStr();
                                    } else {
                                        creativeIdStr = null;
                                    }
                                    iSearchAdDataServiceLJI.LJFF(System.currentTimeMillis(), creativeIdStr);
                                }
                            }
                        }
                    }
                    C0YOQ.LJ(this.a.LJ(), awemeRawAd, 1, null, 24);
                    return;
                }
                C0YOQ.LJ(searchAdBulletDelegate.LJ(), awemeRawAd, 0, this.a.LIZLLL, 16);
            }
        });
        String strLJ = LJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bind_duration", Long.valueOf(System.currentTimeMillis() - this.LJIIIIZZ));
        C0YOQ.LIZIZ("data_bind_end", strLJ, awemeRawAd, null, null, null, linkedHashMap, true, 56);
        AtmSDK atmSDK = AtmSDK.INSTANCE;
        HashMap map = new HashMap();
        map.put("card_name", new ALambdaS852S0100000_21(awemeRawAd, 138));
        atmSDK.injectStaticVariables(map);
    }

    @Override // X.InterfaceC896180Yyz
    public final void LIZIZ(DynamicPatch dynamicPatch, View view, SearchCardUiInfo searchCardUiInfo) {
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZIZ = dynamicPatch;
        this.LJII = searchCardUiInfo;
        this.LJIIIIZZ = System.currentTimeMillis();
        this.LIZJ = false;
        this.LIZLLL = "loading";
        Object obj = null;
        this.LJ = null;
        this.LJI = new WeakReference<>(view.getContext());
        if (!LJII()) {
            return;
        }
        DynamicPatch dynamicPatch2 = this.LIZIZ;
        if (dynamicPatch2 != null && (awemeList = dynamicPatch2.getAwemeList()) != null) {
            Iterator<T> it = awemeList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (AwemeRawAdExtensions.LIZIZ((Aweme) next) != null) {
                    obj = next;
                    break;
                }
            }
            Aweme aweme = (Aweme) obj;
            if (aweme != null) {
                this.LJ = aweme.getAid();
            }
        }
        if (SearchLynxBindOptimisationExperiment.INSTANCE.getValue()) {
            Task.callInBackground(new ACallableS116S0200000_21(this, view, 2));
            return;
        }
        AwemeRawAd awemeRawAdLIZLLL = LIZLLL();
        this.LJFF = awemeRawAdLIZLLL;
        LJI(view, awemeRawAdLIZLLL);
    }
}
