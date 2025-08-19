package com.ss.android.ugc.aweme.goldbooster.feedguide;

import X.C1137900fbl;
import X.C1690660tzJ;
import X.C877103Oc;
import X.C877203Od;
import X.C877303Oe;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.goldbooster.feedguide.FeedGuideManager;
import com.ss.android.ugc.aweme.goldbooster.feedguide.NewPersonTaskComponentComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class NewPersonTaskComponentComponent extends AbsFeedComponent {
    public static boolean o;
    public boolean j;
    public final C877203Od k;
    public final C877303Oe l;

    /* renamed from: m, reason: collision with root package name */
    public final C1137900fbl f10322m;
    public volatile Long n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NewPersonTaskComponentComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("pageReady", this.k);
        EventCenter.unregisterJsEventSubscriber("lite_luckycat_task_opened", this.f10322m);
        EventCenter.unregisterJsEventSubscriber("lite_luckycat_task_clean_limit", this.l);
    }

    public final void LJL() {
        Aweme currentItem;
        String aid;
        Aweme aweme = FeedGuideManager.LIZ;
        if (FeedGuideManager.LIZ != null && (currentItem = this.a.feedDataContext().getCurrentItem()) != null && currentItem.getAid() != null) {
            String aid2 = currentItem.getAid();
            Aweme aweme2 = FeedGuideManager.LIZ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            Intrinsics.areEqual(aid2, aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        LJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.03Od] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.03Oe] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0fbl] */
    public NewPersonTaskComponentComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new JsEventSubscriber() { // from class: X.03Od
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pageReadySubscriber is called, get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("NewPersonTaskComponentComponent", StringBuilderCache.release(sb));
                this.a.LJL();
            }
        };
        this.l = new JsEventSubscriber() { // from class: X.03Oe
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String str;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("NewPersonTaskComponentComponent", StringBuilderCache.release(sb));
                Aweme aweme = FeedGuideManager.LIZ;
                if (AccountProxyService.userService().isLogin()) {
                    str = "_login";
                } else {
                    str = "_logout";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FeedGuide_draw_limit");
                sb2.append(str);
                ((Keva) FeedGuideManager.LIZIZ.getValue()).storeInt(StringBuilderCache.release(sb2), 0);
            }
        };
        this.f10322m = new JsEventSubscriber() { // from class: X.0fbl
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String string;
                String aid;
                Map<String, Object> map2;
                String aid2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                Object obj = null;
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("NewPersonTaskComponentComponent", StringBuilderCache.release(sb));
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string = params2.getString("enter_from");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "task_page")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("enterFrom is ");
                    sb2.append(string);
                    sb2.append(", delete card");
                    ALog.i("NewPersonTaskComponentComponent", StringBuilderCache.release(sb2));
                    this.a.j = true;
                    Aweme aweme = FeedGuideManager.LIZ;
                    if (aweme != null && (aid2 = aweme.getAid()) != null) {
                        NewPersonTaskComponentComponent newPersonTaskComponentComponent = this.a;
                        boolean z = NewPersonTaskComponentComponent.o;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("if_success", 0);
                        eventMapBuilderNewBuilder.appendParam("is_cache", z ? 1 : 0);
                        eventMapBuilderNewBuilder.appendParam("fail_code", 1);
                        eventMapBuilderNewBuilder.appendParam("card_load_time", -1L);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_feed_guide_show_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.feedguide.FeedGuideMobHelper", "com.ss.android.ugc.aweme.goldbooster.feedguide.FeedGuideMobHelper", "sendGuideShowResMob", "(IIZ)V", "0");
                        newPersonTaskComponentComponent.a.feedDataContext().LJIIJ(aid2, "none");
                        ALog.i("NewPersonTaskComponentComponent", "delete card by aid");
                        FeedGuideManager.LIZ = null;
                    }
                } else if (Intrinsics.areEqual(string, "lynx_feed")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("enterFrom is ");
                    sb3.append(string);
                    sb3.append(", move view to next");
                    ALog.i("NewPersonTaskComponentComponent", StringBuilderCache.release(sb3));
                    Aweme currentItem = feedContext.feedDataContext().getCurrentItem();
                    if (currentItem != null) {
                        InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                        Aweme aweme2 = FeedGuideManager.LIZ;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(aid, currentItem.getAid())) {
                            interfaceC1659530tB6.feedViewPagerContext().moveViewPagerToNext(true);
                        }
                    }
                }
                this.a.getClass();
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null) {
                    map2 = params3.toMap();
                } else {
                    map2 = null;
                }
                String jSONString = FormatExtensionKtKt.toJSONString(map2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("updatePendant is called, rewardJson = ");
                sb4.append(jSONString);
                sb4.append('.');
                ALog.i("NewPersonTaskComponentComponent", StringBuilderCache.release(sb4));
                C1130120fPD c1130120fPD = (C1130120fPD) JsonParseUtils.LIZJ(jSONString, C1130120fPD.class);
                if (c1130120fPD != null && c1130120fPD.LIZJ() != null && c1130120fPD.LIZIZ() != null && c1130120fPD.LIZ() != null) {
                    GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
                    InterfaceC1132210fSa interfaceC1132210fSa = (InterfaceC1132210fSa) goldPendantService.query(InterfaceC1132210fSa.class);
                    if (interfaceC1132210fSa != null) {
                        interfaceC1132210fSa.LJJJJ(c1130120fPD);
                    }
                    if (map2 != null) {
                        obj = map2.get("bubble_info");
                    }
                    C1132340fSn c1132340fSn = (C1132340fSn) JsonParseUtils.LIZJ(FormatExtensionKtKt.toJSONString(obj), C1132340fSn.class);
                    InterfaceC1132510fT4 interfaceC1132510fT4 = (InterfaceC1132510fT4) goldPendantService.query(InterfaceC1132510fT4.class);
                    if (interfaceC1132510fT4 != null) {
                        interfaceC1132510fT4.LLJLILLLLZIIL(c1132340fSn);
                    }
                }
            }
        };
    }

    @Subscribe
    public final void feedRefresh(C877103Oc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot")) {
            Long l = this.n;
            if (l != null) {
                if (System.currentTimeMillis() - l.longValue() < 1000) {
                    ALog.i("NewPersonTaskComponentComponent", "this feedRefresh repeat, interval is lt 1000ms");
                    return;
                }
            }
            this.n = Long.valueOf(System.currentTimeMillis());
            if (FeedGuideManager.LIZ != null) {
                Aweme aweme = FeedGuideManager.LIZ;
                ALog.i("NewPersonTaskComponentComponent", "feedRefresh postEventToList");
                Aweme aweme2 = FeedGuideManager.LIZ;
                if (aweme2 != null) {
                    Aweme aweme3 = FeedGuideManager.LIZ;
                    LJJZ(2, aweme2);
                    o = true;
                    return;
                }
                return;
            }
            ALog.i("NewPersonTaskComponentComponent", "feedRefresh requestFeedGuide");
            new ALambdaS938S0100000_1(this, 16);
            ALog.i("FeedGuideManager", "experiment is not hit, exp is false");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("pageReady", this.k);
        EventCenter.registerJsEventSubscriber("lite_luckycat_task_opened", this.f10322m);
        EventCenter.registerJsEventSubscriber("lite_luckycat_task_clean_limit", this.l);
    }

    public final void LJJZ(int i, Aweme aweme) {
        if (!Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot")) {
            ALog.i("NewPersonTaskComponentComponent", "managerCardToList is called, eventType is not hot");
            return;
        }
        if (this.j) {
            ALog.i("NewPersonTaskComponentComponent", "task page accept Task, not add card");
            return;
        }
        try {
            IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
            if (aweme.getAid() != null && iFeedDataContextFeedDataContext.getAwemePosition(aweme.getAid()) != -1) {
                ALog.i("NewPersonTaskComponentComponent", "card has existed, don't insert");
                this.a.feedDataContext().LJIIJ(aweme.getAid(), "none");
                ALog.i("NewPersonTaskComponentComponent", "delete card by aid");
            }
            ALog.i("NewPersonTaskComponentComponent", "insert is " + iFeedDataContextFeedDataContext.LJIILL("new_person_task", aweme, iFeedDataContextFeedDataContext.getCurrentPosition() + i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.fee40.new102", "acartli", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.i("NewPersonTaskComponentComponent", "managerCardToList error, msg is " + th.getMessage());
        }
    }
}
