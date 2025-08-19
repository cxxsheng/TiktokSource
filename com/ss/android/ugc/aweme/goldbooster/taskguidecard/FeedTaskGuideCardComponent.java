package com.ss.android.ugc.aweme.goldbooster.taskguidecard;

import O.O;
import X.C1133650fUu;
import X.C1136700fZp;
import X.C1140920fgd;
import X.C1144030fle;
import X.C1146630fpq;
import X.C1146640fpr;
import X.C1146650fps;
import X.C1146660fpt;
import X.C1146670fpu;
import X.C1146680fpv;
import X.C779420Ub3;
import X.InterfaceC1140790fgQ;
import X.InterfaceC1146760fq3;
import X.InterfaceC1659530tB6;
import Y.AConsumerS112S0100000_25;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardComponent;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.TabBubbleManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS34S0200100_25;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class FeedTaskGuideCardComponent extends AbsFeedComponent {
    public static final Map<String, String> q = new LinkedHashMap();
    public final Lazy j;
    public final Lazy k;
    public final List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public volatile Long f10323m;
    public final C1146640fpr n;
    public final C1146660fpt o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedTaskGuideCardComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("feed_lynx_card_task_done", this.n);
        EventCenter.unregisterJsEventSubscriber("feed_lynx_card_remove", this.o);
    }

    public final void LJL(String str) {
        this.a.feedDataContext().LJIIJ(str, "none");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteCardByAid is called. awemeAid = ");
        sb.append(str);
        ALog.i("FeedTaskGuideCardComponent", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0fpr] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0fpt] */
    public FeedTaskGuideCardComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(298));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(297));
        ArrayList arrayList = new ArrayList();
        arrayList.add("novel_more_content");
        arrayList.add("novel_multi_book_info");
        arrayList.add("novel_book_update_info");
        arrayList.add("novel_book_continue_read_info");
        this.l = arrayList;
        this.n = new JsEventSubscriber() { // from class: X.0fpr
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("card_key");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, FeedTaskGuideCardManager.LIZ())) {
                    FeedTaskGuideCardManager.LJIILL = true;
                    FeedTaskGuideCardManager.LJIIL = true;
                    if (CollectionsKt___CollectionsKt.contains(this.a.l, string)) {
                        if (TabBubbleManager.LIZ()) {
                            final FeedTaskGuideCardComponent feedTaskGuideCardComponent = this.a;
                            feedTaskGuideCardComponent.getClass();
                            C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_novel_lite", "看过的书在这里哦", 5);
                            c1022180cb7.LIZJ = 4;
                            c1022180cb7.LIZLLL = true;
                            C1D5G c1d5g = (C1D5G) feedTaskGuideCardComponent.k.getValue();
                            if (c1d5g != null) {
                                c1d5g.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.0fq5
                                    public final /* synthetic */ String LIZIZ = "homepage_novel_lite";

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onDismiss() {
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onShow() {
                                        C1146630fpq.LJI();
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void LIZ() {
                                        String strBa0;
                                        C788130Up6 c788130Up6 = C788130Up6.LIZ;
                                        FragmentActivity fragmentActivityLJJLIIJ = feedTaskGuideCardComponent.LJJLIIJ();
                                        c788130Up6.getClass();
                                        InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, fragmentActivityLJJLIIJ);
                                        Bundle bundle = new Bundle();
                                        if (interfaceC1146810fq8 != null) {
                                            strBa0 = interfaceC1146810fq8.ba0(HomePageTouteBundleKey.TabId);
                                        } else {
                                            strBa0 = null;
                                        }
                                        bundle.putString(strBa0, this.LIZIZ);
                                        bundle.putString("route_cid", "FeedTaskGuideCardComponent_showBubble");
                                        if (interfaceC1146810fq8 != null) {
                                            interfaceC1146810fq8.z81(bundle, feedTaskGuideCardComponent.LJJLIIJ());
                                        }
                                        C1146630fpq.LJFF();
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onFail(String failMessage) {
                                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("bubble show onFail, message:");
                                        sb.append(failMessage);
                                        ALog.i("FeedTaskGuideCardComponent", StringBuilderCache.release(sb));
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!FeedTaskGuideCardManager.LJIILIIL) {
                        GoldBoosterDowngradeImpl.LIZ().playLuckyBagAni();
                    }
                }
            }
        };
        this.o = new JsEventSubscriber() { // from class: X.0fpt
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Aweme currentItem;
                String aid;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("card_key");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, FeedTaskGuideCardManager.LIZ()) && (currentItem = feedContext.feedDataContext().getCurrentItem()) != null) {
                    FeedTaskGuideCardComponent feedTaskGuideCardComponent = this;
                    Aweme aweme = FeedTaskGuideCardManager.LJIIJ;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, currentItem.getAid())) {
                        feedTaskGuideCardComponent.LJL(currentItem.getAid());
                        FeedTaskGuideCardManager.LJIIJ = null;
                        C1146630fpq c1146630fpq = C1146630fpq.LIZ;
                        String strLIZ = FeedTaskGuideCardManager.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        c1146630fpq.onFeedTaskCardRemoveEvent(strLIZ, "click_card_uninterested_button");
                    }
                }
            }
        };
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(605));
        new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardComponent$ptyMessageHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                try {
                    ALog.i("FeedTaskGuideCardComponent_Pitaya", "doOnPtyMessage is called, UGTaskCardPitayaExperiment is not open.");
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas7.FeedTaskGuideCardComponent$ptyMessageHandler$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("FeedTaskGuideCardComponent_Pitaya", O.C("ptyMessageHandler onMessage error msg = ", th.getMessage()));
                    return null;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) throws JSONException {
        Aweme currentItem;
        String aid;
        Long lLJI;
        boolean zIsTaskTabPageVisible;
        String aid2;
        C1146650fps c1146650fpsLIZ;
        super.onPageSelected(i);
        if (FeedTaskGuideCardManager.LJIIJ != null && (currentItem = this.a.feedDataContext().getCurrentItem()) != null && currentItem.getAid() != null) {
            String aid3 = currentItem.getAid();
            Aweme aweme = FeedTaskGuideCardManager.LJIIJ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid3, aid)) {
                GoldBoosterDowngradeImpl.LIZ().storeLuckyBagLocation();
                C1146680fpv c1146680fpv = FeedTaskGuideCardManager.LJIIJJI;
                if (c1146680fpv != null && (c1146650fpsLIZ = c1146680fpv.LIZ()) != null) {
                    lLJI = c1146650fpsLIZ.LJI();
                } else {
                    lLJI = null;
                }
                String str = "";
                if (lLJI != null && lLJI.longValue() != 0 && lLJI.longValue() <= System.currentTimeMillis() / 1000) {
                    Aweme aweme2 = FeedTaskGuideCardManager.LJIIJ;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    LJL(aid2);
                    FeedTaskGuideCardManager.LJIIJ = null;
                    C1146630fpq c1146630fpq = C1146630fpq.LIZ;
                    String strLIZ = FeedTaskGuideCardManager.LIZ();
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    c1146630fpq.onFeedTaskCardRemoveEvent(str, "cardOverdue");
                    return;
                }
                FeedTaskGuideCardManager.LJIILJJIL++;
                IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
                int i2 = 0;
                if (iGoldBoosterService != null) {
                    zIsTaskTabPageVisible = iGoldBoosterService.isTaskTabPageVisible();
                } else {
                    zIsTaskTabPageVisible = false;
                }
                if (!FeedTaskGuideCardManager.LJIIIIZZ || zIsTaskTabPageVisible) {
                    return;
                }
                FeedTaskGuideCardManager.LJII = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("card_key", FeedTaskGuideCardManager.LIZ());
                EventCenter.enqueueEvent(new Event("lite_luckycat_new_task_card_appear", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                String strLIZ2 = FeedTaskGuideCardManager.LIZ();
                if (strLIZ2 != null) {
                    str = strLIZ2;
                }
                if (!FeedTaskGuideCardManager.LJIILL) {
                    i2 = FeedTaskGuideCardManager.LJIILJJIL;
                }
                C1146630fpq.LIZ.onFeedTaskCardShowStatusEvent(str, "showed", null, i2, true);
                ALog.i("FeedTaskGuideCardComponent", "onPageSelected is called, send appear event");
            }
        }
    }

    @Subscribe
    public final void onFeedTaskGuideCardInsertEvent(C779420Ub3 event) throws JSONException {
        Pair pair;
        Aweme aweme;
        int iIntValue;
        C1146670fpu c1146670fpuLIZJ;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot")) {
            Long l = this.f10323m;
            if (l != null) {
                if (System.currentTimeMillis() - l.longValue() < 1000) {
                    ALog.i("FeedTaskGuideCardComponent", "repeat, interval is lt 1000ms");
                    return;
                }
            }
            this.f10323m = Long.valueOf(System.currentTimeMillis());
            if (this.a.feedDataContext().getCurrentPosition() == 0 && !FeedTaskGuideCardManager.LJII && (aweme = FeedTaskGuideCardManager.LJIIJ) != null) {
                C1146680fpv c1146680fpv = FeedTaskGuideCardManager.LJIIJJI;
                if (c1146680fpv != null && (c1146670fpuLIZJ = c1146680fpv.LIZJ()) != null && (numLIZJ = c1146670fpuLIZJ.LIZJ()) != null) {
                    iIntValue = numLIZJ.intValue();
                } else {
                    iIntValue = 4;
                }
                LJJZ(iIntValue, aweme, true);
                C1146630fpq c1146630fpq = C1146630fpq.LIZ;
                String strLIZ = FeedTaskGuideCardManager.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                c1146630fpq.onFeedTaskCardShowStatusEvent(strLIZ, "notShow", "refreshAweme", 0, false);
                return;
            }
            if (Intrinsics.areEqual(event.LIZ, "AwemeRefreshSuccess")) {
                String str = FeedTaskGuideCardManager.LIZ;
                if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    ALog.i("FeedTaskGuideCardApiManager", "user is teen mode");
                    pair = TuplesKt.to(Boolean.FALSE, "user is teen mode");
                } else if (ComplianceServiceProvider.businessService().isGuestMode()) {
                    ALog.i("FeedTaskGuideCardApiManager", "user is guest mode");
                    pair = TuplesKt.to(Boolean.FALSE, "user is guest mode");
                } else if (!AccountProxyService.userService().isLogin()) {
                    ALog.i("FeedTaskGuideCardApiManager", "user is not login");
                    pair = TuplesKt.to(Boolean.FALSE, "user is not login");
                } else {
                    int i = Calendar.getInstance().get(6);
                    Lazy lazy = FeedTaskGuideCardManager.LJIILLIIL;
                    if (i != ((Keva) lazy.getValue()).getInt("last_day", 0)) {
                        ((Keva) lazy.getValue()).storeInt("last_day", i);
                    } else if (!((Keva) lazy.getValue()).getBoolean("card_show_has_more_times", true)) {
                        ALog.i("FeedTaskGuideCardApiManager", "show over max times");
                        pair = TuplesKt.to(Boolean.FALSE, "show over max times");
                    }
                    C1133650fUu barResponse = GoldBoosterDowngradeImpl.LIZ().getBarResponse();
                    if (barResponse == null) {
                        pair = TuplesKt.to(Boolean.FALSE, "ProcessBarResponse is null");
                    } else {
                        C1136700fZp c1136700fZpLJIIIZ = barResponse.LJIIIZ();
                        if (c1136700fZpLJIIIZ == null) {
                            pair = TuplesKt.to(Boolean.FALSE, "FeedCardInsert is null");
                        } else {
                            Boolean boolLIZIZ = c1136700fZpLJIIIZ.LIZIZ();
                            Boolean bool = Boolean.FALSE;
                            if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                                ALog.i("FeedTaskGuideCardApiManager", "show enable false");
                                pair = TuplesKt.to(bool, "show enable false");
                            } else {
                                Long lLIZ = c1136700fZpLJIIIZ.LIZ();
                                if (lLIZ != null && lLIZ.longValue() != -1) {
                                    if (FeedTaskGuideCardManager.LIZIZ == -1) {
                                        FeedTaskGuideCardManager.LIZIZ = lLIZ.longValue();
                                    }
                                    if (FeedTaskGuideCardManager.LIZIZ != 0) {
                                        if (FeedTaskGuideCardManager.LJIIIZ == -1) {
                                            FeedTaskGuideCardManager.LJIIIZ = System.currentTimeMillis();
                                        } else if (System.currentTimeMillis() - FeedTaskGuideCardManager.LJIIIZ >= FeedTaskGuideCardManager.LIZIZ * 1000) {
                                        }
                                        ALog.i("FeedTaskGuideCardApiManager", "in delay duration");
                                        pair = TuplesKt.to(bool, "in delay duration");
                                    }
                                    if (FeedTaskGuideCardManager.LJI >= SettingsManager.getInstance().getIntValue("luckycat_feed_task_card_retry_count", 3)) {
                                        ALog.i("FeedTaskGuideCardApiManager", "request error over max times");
                                        pair = TuplesKt.to(bool, "request error over max times");
                                    } else {
                                        FeedTaskGuideCardManager.LJFF = "feed_request";
                                        pair = TuplesKt.to(Boolean.TRUE, "success");
                                    }
                                } else {
                                    ALog.i("FeedTaskGuideCardApiManager", "in delay duration");
                                    pair = TuplesKt.to(bool, "in delay duration");
                                }
                            }
                        }
                    }
                }
                if (!((Boolean) pair.getFirst()).booleanValue()) {
                    TuplesKt.to(Boolean.FALSE, pair.getSecond());
                    return;
                }
                FeedTaskGuideCardManager.LIZLLL = null;
                FeedTaskGuideCardManager.LIZJ = false;
                ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(this, 8);
                ALog.i("FeedTaskGuideCardApiManager", "sendRequest is called.");
                FeedTaskGuideCardManager.LJIIIZ = System.currentTimeMillis();
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1140920fgd.LIZ.getTaskGuideCardInfo().observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(jCurrentTimeMillis, (long) null, (InterfaceC1146760fq3) aLambdaS962S0100000_25, (Function2<? super Aweme, ? super Integer, Unit>) 0), 72), new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25((InterfaceC1146760fq3) null, jCurrentTimeMillis, 4), 72));
                TuplesKt.to(Boolean.TRUE, pair.getSecond());
                return;
            }
            if (!Intrinsics.areEqual(event.LIZ, "BackPress")) {
                return;
            }
            IPitayaCore iPitayaCore = (IPitayaCore) this.p.getValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger_type", "ExitApp");
            iPitayaCore.runTask("douyin_lite_feeds_card", new PTYTaskData(jSONObject), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardComponent.onFeedTaskGuideCardInsertEvent.4
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (((Boolean) this.j.getValue()).booleanValue()) {
            C1144030fle.LIZ.initUGTaskCardPitayaTollCallBack(new InterfaceC1140790fgQ() { // from class: X.0fq0
                @Override // X.InterfaceC1140790fgQ
                public final void LIZ(JSONObject message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.LIZ.getClass();
                    ALog.i("FeedTaskGuideCardComponent_Pitaya", "doOnPtyMessage is called, UGTaskCardPitayaExperiment is not open.");
                }
            });
        }
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("feed_lynx_card_task_done", this.n);
        EventCenter.registerJsEventSubscriber("feed_lynx_card_remove", this.o);
    }

    public final void LJJZ(int i, Aweme aweme, boolean z) {
        String str;
        Integer numValueOf;
        String strLIZ;
        if (!Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot")) {
            ALog.i("FeedTaskGuideCardComponent", "addCardToAwemeList is called, eventType is not hot");
            return;
        }
        try {
            IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
            if (aweme.getAid() != null && iFeedDataContextFeedDataContext.getAwemePosition(aweme.getAid()) != -1) {
                ALog.i("FeedTaskGuideCardComponent", "card has existed.");
                LJL(aweme.getAid());
            }
            if (!z && (strLIZ = FeedTaskGuideCardManager.LIZ()) != null) {
                Map<String, String> map = q;
                if (!TextUtils.isEmpty((CharSequence) ((LinkedHashMap) map).get(strLIZ))) {
                    LJL((String) ((LinkedHashMap) map).get(strLIZ));
                }
            }
            int currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
            if (i <= 0) {
                i = 4;
            }
            int size = currentPosition + i;
            if (size > iFeedDataContextFeedDataContext.v3().size()) {
                size = iFeedDataContextFeedDataContext.v3().size();
            }
            InsertResult insertResultLJIILL = iFeedDataContextFeedDataContext.LJIILL("feed_task_guide", aweme, size);
            String strLIZ2 = FeedTaskGuideCardManager.LIZ();
            if (strLIZ2 != null) {
                q.put(strLIZ2, aweme.getAid());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertItem is ");
            sb.append(insertResultLJIILL);
            ALog.i("FeedTaskGuideCardComponent", StringBuilderCache.release(sb));
            int currentPosition2 = iFeedDataContextFeedDataContext.getCurrentPosition();
            int size2 = iFeedDataContextFeedDataContext.v3().size();
            int i2 = 0;
            while (true) {
                str = "";
                if (currentPosition2 < size2) {
                    Aweme item = iFeedDataContextFeedDataContext.getItem(currentPosition2);
                    if (item != null && (numValueOf = Integer.valueOf(item.getAwemeType())) != null && numValueOf.intValue() == 10777) {
                        C1146630fpq c1146630fpq = C1146630fpq.LIZ;
                        String strLIZ3 = FeedTaskGuideCardManager.LIZ();
                        if (strLIZ3 == null) {
                            strLIZ3 = "";
                        }
                        c1146630fpq.onFeedTaskConflictEvent(strLIZ3, numValueOf.intValue());
                    }
                    i2++;
                    if (i2 >= 12) {
                        break;
                    } else {
                        currentPosition2++;
                    }
                } else {
                    break;
                }
            }
            C1146630fpq c1146630fpq2 = C1146630fpq.LIZ;
            String strLIZ4 = FeedTaskGuideCardManager.LIZ();
            if (strLIZ4 == null) {
                strLIZ4 = "";
            }
            c1146630fpq2.onFeedTaskCardInsertEvent(strLIZ4, z, size);
            if (!z) {
                String strLIZ5 = FeedTaskGuideCardManager.LIZ();
                if (strLIZ5 != null) {
                    str = strLIZ5;
                }
                c1146630fpq2.onFeedTaskInsertServerEvent(str, "task_attend", "", "", "");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas7.fee149", "acartawli", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("managerCardToList error, msg is ");
            sb2.append(th.getMessage());
            ALog.e("FeedTaskGuideCardComponent", StringBuilderCache.release(sb2));
        }
    }
}
