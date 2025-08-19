package com.ss.android.ugc.aweme.poi.dcard.alienCard;

import X.AbstractC1676830td0;
import X.C1007420cDJ;
import X.C1007450cDM;
import X.C1011510cJu;
import X.C1011530cJw;
import X.C1011540cJx;
import X.C1011680cKB;
import X.C1011710cKE;
import X.C1011730cKG;
import X.C1011750cKI;
import X.C1011760cKJ;
import X.C1011790cKM;
import X.C1011810cKO;
import X.C1011830cKQ;
import X.C1011840cKR;
import X.C1011890cKW;
import X.C1011900cKX;
import X.C1012160cKx;
import X.C1675320taZ;
import X.C1BN0;
import X.C2401111IsM;
import X.C895903Vi;
import X.InterfaceC1003750c7O;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676670tck;
import android.R;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakValueMap;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent;
import com.ss.android.ugc.aweme.poi.dcard.DCardFreqControlManager;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.alienCard.LifeServiceAlienCardComponent;
import com.ss.android.ugc.aweme.poi.dcard.experiment.AlienCardInsertPositionExperiment;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.PoiFeedCardShortLinkRequest;
import com.ss.android.ugc.aweme.poi.service.DCardExposureState;
import com.ss.android.ugc.aweme.poi.service.DCardInsertState;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.FreqControlRulesStruct;
import com.ss.ugc.aweme.PoiDcardControlStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LifeServiceAlienCardComponent extends AbstractC1676830td0 implements InterfaceC1003750c7O {
    public static final WeakValueMap<String, LifeServiceAlienCardComponent> o = new WeakValueMap<>();
    public static final String p = "homepage_groupon";
    public static final String q = "tab_change";
    public static final String r = "back";
    public final InterfaceC1659530tB6 b;
    public HunterContainerView c;
    public WeakReference<HunterContainerView> d;
    public final Map<String, Aweme> e;
    public final List<Aweme> f;
    public Aweme g;
    public C1011830cKQ h;
    public Aweme i;
    public final HashMap<String, Integer> j;
    public final HashMap<String, Integer> k;
    public C1011790cKM l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11689m;
    public final C1011810cKO n;

    public final InterfaceC1659530tB6 getContext() {
        return this.b;
    }

    @Override // X.AbstractC1676830td0
    public void onDestroy() {
        C1BN0 mPFTabChangeAbility;
        super.onDestroy();
        C2401111IsM.LIZIZ.LLLLIIL();
        PoiFeedCardShortLinkRequest.LIZIZ = null;
        EventBusWrapper.unregister(this);
        Object value = this.f11689m.getValue();
        value.getClass();
        EventBusWrapper.unregister(value);
        o.remove(this.b.getFeedParamP().getEventType());
        C1011830cKQ c1011830cKQ = this.h;
        if (c1011830cKQ != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.bH0(c1011830cKQ);
        }
        EventCenter.unregisterJsEventSubscriber("dcardTestFreqControl", this.n);
    }

    public final void tryRemoveLastArriveShopCard() {
        DCardExposureState dCardExposureState;
        C1007450cDM c1007450cDM;
        Aweme aweme = this.g;
        if (aweme != null) {
            ((ArrayList) this.f).add(aweme);
        }
        Aweme aweme2 = this.i;
        if (aweme2 != null) {
            IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
            String eventType = this.b.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            Map mapLJIILJJIL = iPoiDCardServiceLJIJ.LJIILJJIL(eventType);
            String aid = aweme2.getAid();
            if (aid == null) {
                aid = "";
            }
            C1011510cJu c1011510cJu = (C1011510cJu) mapLJIILJJIL.get(aid);
            if (c1011510cJu != null && (c1007450cDM = c1011510cJu.LIZJ) != null) {
                dCardExposureState = c1007450cDM.LIZ;
            } else {
                dCardExposureState = null;
            }
            if (dCardExposureState != DCardExposureState.EXPOSED) {
                AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                String businessId = BusinessIdModel.LIFE_SERVICE.getBusinessId();
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                alienCardTemplateManager.getClass();
                AlienCardTemplateManager.LIZLLL(aweme2, interfaceC1659530tB6, businessId);
            }
            this.i = null;
        }
    }

    public final void insertCardForDebug(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid != null) {
            this.e.put(aid, aweme);
            startPreloadAlienCard(aweme, true);
        }
    }

    @Subscribe
    public final void onEvent(C1011680cKB sendCloseToFe) {
        Intrinsics.checkNotNullParameter(sendCloseToFe, "sendCloseToFe");
        C1011790cKM c1011790cKM = this.l;
        if (c1011790cKM != null) {
            c1011790cKM.onEvent(new IEvent() { // from class: X.0cKS
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "onInflowPageClosed";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("from", LifeServiceAlienCardComponent.r);
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    @Override // X.AbstractC1676830td0
    public void onPageSelected(int i) {
        int iLJIIIIZZ;
        super.onPageSelected(i);
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        if (iPoiDCardServiceLJIJ != null && (iLJIIIIZZ = iPoiDCardServiceLJIJ.LJIIIIZZ()) != -1 && i != iLJIIIIZZ) {
            DCardServiceImpl.LJIJ().LJ(-1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0cKO] */
    public LifeServiceAlienCardComponent(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
        this.j = new HashMap<>();
        this.k = new HashMap<>();
        this.f11689m = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 428));
        this.n = new JsEventSubscriber() { // from class: X.0cKO
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String eventName = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    JSONObject jSONObject = new JSONObject(map);
                    if (Intrinsics.areEqual(eventName, "dcardTestFreqControl")) {
                        this.a.handleTestFreqControl(jSONObject);
                    }
                }
            }
        };
    }

    @Override // X.AbstractC1676830td0
    public void onCardDelete(C1675320taZ cardInfo) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardDelete(cardInfo);
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && C1011750cKI.LJ(aweme)) {
            Activity activityP = this.b.getActivityP();
            if (activityP != null && (viewGroup = (ViewGroup) activityP.findViewById(R.id.content)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.l);
            }
            this.l = null;
            C1011760cKJ.LIZ(aweme, LifeServiceCardStatus.DELETE_CARD, this.b.getFeedParamP().getEventType(), null);
        }
    }

    @Subscribe
    public final void onEvent(C1011890cKW controlInflowContainerShow) {
        C1011790cKM c1011790cKM;
        Intrinsics.checkNotNullParameter(controlInflowContainerShow, "controlInflowContainerShow");
        String str = controlInflowContainerShow.LIZ;
        int i = 8;
        if (Intrinsics.areEqual(str, "show")) {
            C1011790cKM c1011790cKM2 = this.l;
            if (c1011790cKM2 != null) {
                if (c1011790cKM2.a == 1) {
                    i = 0;
                }
                c1011790cKM2.setVisibility(i);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "hide") || (c1011790cKM = this.l) == null) {
            return;
        }
        c1011790cKM.setVisibility(8);
    }

    @Override // X.InterfaceC1003750c7O
    public void onMsgPullInsert(Map<String, Object> map) {
        final C1007420cDJ c1007420cDJ = (C1007420cDJ) this.f11689m.getValue();
        c1007420cDJ.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AlienCardTemplateManager.LIZ.LJIIIIZZ(BusinessIdModel.LIFE_SERVICE.getBusinessId(), c1007420cDJ.LIZ, map, new InterfaceC1676670tck() { // from class: X.0cKP
            @Override // X.InterfaceC1676670tck
            public final void LIZIZ(C1110170et2 result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1676670tck
            public final void LIZ(C1110170et2 result) {
                Aweme aweme;
                List<Aweme> awemeList;
                Intrinsics.checkNotNullParameter(result, "result");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                if (alienCardFetchResponse != null && (awemeList = alienCardFetchResponse.getAwemeList()) != null) {
                    aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
                } else {
                    aweme = null;
                }
                C1007420cDJ c1007420cDJ2 = c1007420cDJ;
                NearbySyncData nearbySyncData = new NearbySyncData(0L, jCurrentTimeMillis, jCurrentTimeMillis2, jCurrentTimeMillis2);
                nearbySyncData.setLinkType("pull");
                c1007420cDJ2.LIZIZ(aweme, nearbySyncData);
            }
        });
    }

    @Override // X.AbstractC1676830td0
    public boolean filterCardOnRecommendRefresh(Aweme aweme) throws JSONException {
        Map mapLJJZ;
        C1011510cJu c1011510cJu;
        C1007450cDM c1007450cDM;
        if (aweme == null || !C1011750cKI.LJ(aweme)) {
            return false;
        }
        DCardExposureState dCardExposureState = null;
        C1011760cKJ.LIZ(aweme, LifeServiceCardStatus.START_PROCESS, this.b.getFeedParamP().getEventType(), null);
        String aid = aweme.getAid();
        if (aid != null) {
            DCardFeedComponent dCardFeedComponent = DCardFeedComponent.v.get(this.b.getFeedParamP().getEventType());
            if (dCardFeedComponent != null && (mapLJJZ = dCardFeedComponent.LJJZ()) != null && (c1011510cJu = (C1011510cJu) mapLJJZ.get(aid)) != null && (c1007450cDM = c1011510cJu.LIZJ) != null) {
                dCardExposureState = c1007450cDM.LIZ;
            }
            if (dCardExposureState == DCardExposureState.EXPOSED) {
                return false;
            }
        }
        if (!isClientFreqControlled(aweme)) {
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                this.e.put(aid2, aweme);
            }
            startPreloadAlienCard(aweme, true);
        }
        return true;
    }

    @Override // X.AbstractC1676830td0
    public void onCardAccept(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardAccept(cardInfo);
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && C1011750cKI.LJ(aweme)) {
            C1011760cKJ.LIZ(aweme, LifeServiceCardStatus.RECEIVE_CARD, this.b.getFeedParamP().getEventType(), null);
            IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
            String eventType = this.b.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            iPoiDCardServiceLJIJ.LJIILIIL(eventType, new C1011510cJu(aweme, new C1011530cJw(DCardInsertState.NOT_LOAD, -1, -1), new C1007450cDM(DCardExposureState.NOT_EXPOSED)));
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardControl(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardControl(cardInfo);
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && C1011750cKI.LJ(aweme)) {
            EventBusWrapper.post(new C1011730cKG(145, "主框架拦截", null));
            LifeServiceCardStatus lifeServiceCardStatus = LifeServiceCardStatus.LOAD_FAIL;
            String eventType = this.b.getFeedParamP().getEventType();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("main_control, ");
            sb.append(cardInfo.LJ);
            C1011760cKJ.LIZ(aweme, lifeServiceCardStatus, eventType, StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardInsert(C1675320taZ cardInfo) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardInsert(cardInfo);
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null && C1011750cKI.LJ(aweme)) {
            EventBusWrapper.post(new C1011730cKG(145, "插入成功", null));
            C1011760cKJ.LIZ(aweme, LifeServiceCardStatus.INSERT_CARD, this.b.getFeedParamP().getEventType(), null);
            IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
            String eventType = this.b.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            DCardInsertState dCardInsertState = DCardInsertState.INSERTED;
            Integer num = cardInfo.LIZJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            iPoiDCardServiceLJIJ.LJIILIIL(eventType, new C1011510cJu(aweme, new C1011530cJw(dCardInsertState, iIntValue, cardInfo.LIZJ), new C1007450cDM(DCardExposureState.NOT_EXPOSED)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        if (c895903Vi == null) {
            return;
        }
        try {
            JSONObject jSONObject = c895903Vi.LIZIZ;
            String strOptString = jSONObject.optString("eventName");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt("from_pre_create") != 1) {
                return;
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("enter_from");
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() > 0 && !Intrinsics.areEqual(strOptString2, this.b.getFeedParamP().getEventType())) {
                return;
            }
            LIZ(strOptString, jSONObjectOptJSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.ali2.lif23", "ojsbrocase", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void handleTestFreqControl(JSONObject jSONObject) throws JSONException {
        boolean z;
        WeakReference<HunterContainerView> weakReference;
        WeakReference<HunterContainerView> weakReference2;
        String strOptString = jSONObject.optString("aweme_id");
        String strOptString2 = jSONObject.optString("invokeId");
        String strOptString3 = jSONObject.optString(Scene.SCENE_SERVICE);
        String strOptString4 = jSONObject.optString("pageId");
        if (strOptString != null && strOptString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && strOptString3 != null && strOptString3.length() != 0 && strOptString4 != null && strOptString4.length() != 0) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("poiIds");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(jSONArrayOptJSONArray.get(i).toString());
                }
            }
            C1011540cJx.LIZJ.put(strOptString, arrayList);
            Keva keva = DCardFreqControlManager.LIZ;
            C1011900cKX c1011900cKX = new C1011900cKX();
            c1011900cKX.LIZ = strOptString3;
            c1011900cKX.LIZIZ = arrayList;
            C1011710cKE c1011710cKELIZ = DCardFreqControlManager.LIZ(strOptString4, c1011900cKX, true, CollectionsKt__CollectionsKt.emptyList());
            HunterContainerView hunterContainerView = this.c;
            if (hunterContainerView != null || ((weakReference2 = this.d) != null && (hunterContainerView = weakReference2.get()) != null)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("eventName", "dcardTestFreqControlResult");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("group_id", strOptString);
                jSONObject3.put("success", true);
                jSONObject3.put("shouldBeControlled", c1011710cKELIZ.LIZ);
                String str = c1011710cKELIZ.LIZIZ;
                if (str == null) {
                    str = "";
                }
                jSONObject3.put(MiPushCommandMessage.KEY_REASON, str);
                jSONObject3.put("aweme_id", strOptString);
                jSONObject3.put("invokeId", strOptString2);
                jSONObject2.put("data", jSONObject3);
                hunterContainerView.LJIIZILJ("notification", jSONObject2);
                return;
            }
            return;
        }
        HunterContainerView hunterContainerView2 = this.c;
        if (hunterContainerView2 != null || ((weakReference = this.d) != null && (hunterContainerView2 = weakReference.get()) != null)) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("eventName", "dcardTestFreqControlResult");
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("group_id", strOptString);
            jSONObject5.put("success", false);
            jSONObject5.put("aweme_id", strOptString);
            jSONObject5.put("invokeId", strOptString2);
            jSONObject4.put("data", jSONObject5);
            hunterContainerView2.LJIIZILJ("notification", jSONObject4);
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardShow(C1675320taZ cardInfo) {
        String aid;
        int iIntValue;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardShow(cardInfo);
        Aweme aweme = cardInfo.LIZIZ;
        int iIntValue2 = 0;
        if (aweme != null && C1011750cKI.LJ(aweme)) {
            Aweme aweme2 = cardInfo.LIZIZ;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            HashMap<String, Integer> map = this.j;
            Integer num = map.get(aid);
            if (num != null) {
                iIntValue2 = num.intValue();
            }
            map.put(aid, Integer.valueOf(iIntValue2 + 1));
            Integer num2 = this.j.get(aid);
            if (num2 == null || num2.intValue() == 1) {
                DCardServiceImpl.LJIJ().LIZLLL(this.b.getFeedParamP().getEventType(), aid);
            }
            C1011760cKJ.LIZ(cardInfo.LIZIZ, LifeServiceCardStatus.SHOW_CARD, this.b.getFeedParamP().getEventType(), null);
            IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
            String eventType = this.b.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            Aweme aweme3 = cardInfo.LIZIZ;
            Intrinsics.checkNotNull(aweme3);
            DCardInsertState dCardInsertState = DCardInsertState.INSERTED;
            Integer num3 = cardInfo.LIZJ;
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = -1;
            }
            iPoiDCardServiceLJIJ.LJIILIIL(eventType, new C1011510cJu(aweme3, new C1011530cJw(dCardInsertState, iIntValue, cardInfo.LIZJ), new C1007450cDM(DCardExposureState.EXPOSED)));
        }
    }

    @Subscribe
    public final void onEvent(C1011840cKR addLifeInflowContainer) {
        ViewGroup viewGroup;
        C1011790cKM c1011790cKM;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(addLifeInflowContainer, "addLifeInflowContainer");
        Activity activityP = this.b.getActivityP();
        if (activityP != null) {
            viewGroup = (ViewGroup) activityP.findViewById(R.id.content);
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            c1011790cKM = (C1011790cKM) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.flt);
        } else {
            c1011790cKM = null;
        }
        this.l = c1011790cKM;
        if (c1011790cKM == null && activityP != null) {
            C1011790cKM c1011790cKM2 = new C1011790cKM(activityP, null, 0);
            this.l = c1011790cKM2;
            c1011790cKM2.setId(com.ss.android.ugc.aweme.R.id.flt);
            SceneContextHookUtil.setViewInvokePoint(c1011790cKM2, "com.ss.android.ugc.aweme.poi.dcard.inflow.LifeInflowContainer.initView()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1011790cKM2, new FrameLayout.LayoutParams(-1, -1));
            c1011790cKM2.setVisibility(8);
            if (viewGroup != null) {
                viewGroup.addView(this.l);
            }
        }
        C1011790cKM c1011790cKM3 = this.l;
        if (c1011790cKM3 != null) {
            String schema = addLifeInflowContainer.LIZ;
            Map<String, Object> map = addLifeInflowContainer.LIZIZ;
            Intrinsics.checkNotNullParameter(schema, "schema");
            c1011790cKM3.a = 0;
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            if (map != null) {
                jSONObject = new JSONObject(map);
            } else {
                jSONObject = null;
            }
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.fromString(String.valueOf(jSONObject)));
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            c1011790cKM3.loadUri(uri, null, contextProviderFactory, c1011790cKM3.b);
        }
    }

    public final boolean isClientFreqControlled(Aweme aweme) {
        String str;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str2;
        PoiDcardControlStruct poiDcardControlStruct;
        DCardExposureState dCardExposureState;
        List<FreqControlRulesStruct> list;
        C1007450cDM c1007450cDM;
        String string;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        String eventType = this.b.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        String str3 = "";
        if (aweme != null) {
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null && (feedCardTemplateInfo2 = feedEventCardInfo.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) != null) {
                str = feedCardEventTrackInfo.transType;
            } else {
                str = null;
            }
            if (aweme != null && C1011750cKI.LJ(aweme) && C1012160cKx.LIZIZ(str)) {
                C1011900cKX c1011900cKX = new C1011900cKX();
                c1011900cKX.LIZ = str;
                FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
                if (feedEventCardInfo2 != null && (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) != null && (str2 = feedCardTemplateInfo.serverData) != null) {
                    try {
                        Object objOpt = new JSONObject(str2).opt("control_struct");
                        if (objOpt instanceof String) {
                            string = (String) objOpt;
                        } else if (objOpt == null || (string = objOpt.toString()) == null) {
                            string = "";
                        }
                        poiDcardControlStruct = (PoiDcardControlStruct) GsonUtil.fromJson(string, PoiDcardControlStruct.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.ali2.UtilsKt", "testFreqControl", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("DCardAlienCard", "can't parse control_struct from server_data", th);
                        poiDcardControlStruct = null;
                    }
                    Map mapLJIILJJIL = DCardServiceImpl.LJIJ().LJIILJJIL(eventType);
                    String aid = aweme.getAid();
                    if (aid != null) {
                        str3 = aid;
                    }
                    C1011510cJu c1011510cJu = (C1011510cJu) mapLJIILJJIL.get(str3);
                    if (c1011510cJu != null && (c1007450cDM = c1011510cJu.LIZJ) != null) {
                        dCardExposureState = c1007450cDM.LIZ;
                    } else {
                        dCardExposureState = null;
                    }
                    if (dCardExposureState != DCardExposureState.EXPOSED) {
                        if (poiDcardControlStruct != null && (list = poiDcardControlStruct.freqControlRules) != null && (!list.isEmpty())) {
                            Keva keva = DCardFreqControlManager.LIZ;
                            DCardFreqControlManager.LIZJ(eventType, list);
                        }
                        C1011710cKE c1011710cKELIZ = DCardFreqControlManager.LIZ(eventType, c1011900cKX, true, CollectionsKt__CollectionsKt.emptyList());
                        if (c1011710cKELIZ != null && c1011710cKELIZ.LIZ) {
                            IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                            String eventType2 = this.b.getFeedParamP().getEventType();
                            Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                            iPoiDCardServiceLJIJ.LJIILIIL(eventType2, new C1011510cJu(aweme, new C1011530cJw(DCardInsertState.REJECT, -1, -1), new C1007450cDM(DCardExposureState.NOT_EXPOSED)));
                            EventBusWrapper.post(new C1011730cKG(145, "客户端频控", null));
                            C1011760cKJ.LIZ(aweme, LifeServiceCardStatus.LOAD_FAIL, this.b.getFeedParamP().getEventType(), "client_control");
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1676830td0
    public void onPreCreateView(HunterContainerView hunterContainerView, Aweme aweme) {
        super.onPreCreateView(hunterContainerView, aweme);
        if (ViewLeakFixV3.LIZ()) {
            this.d = new WeakReference<>(hunterContainerView);
        } else {
            this.c = hunterContainerView;
        }
    }

    @Override // X.InterfaceC1003750c7O
    public void onByteSyncInsert(LifeNoticeStruct lifeNoticeStruct, NearbySyncData syncData) {
        Intrinsics.checkNotNullParameter(lifeNoticeStruct, "lifeNoticeStruct");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        Integer templateType = lifeNoticeStruct.getTemplateType();
        if (templateType != null && templateType.intValue() == 1) {
            C1007420cDJ c1007420cDJ = (C1007420cDJ) this.f11689m.getValue();
            c1007420cDJ.getClass();
            try {
                c1007420cDJ.LIZIZ((Aweme) GsonUtil.fromJson(lifeNoticeStruct.getRawData(), Aweme.class), syncData);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.ali2.arr2.poi75", "hbytsylifnot", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        C2401111IsM.LIZIZ.LJLJJI(lifeNoticeStruct, syncData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0cKQ, X.0i7b] */
    @Override // X.AbstractC1676830td0
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        PoiFeedCardShortLinkRequest.LIZIZ = this;
        C2401111IsM.LIZIZ.LJLJJLL(this);
        EventCenter.registerJsEventSubscriber("dcardTestFreqControl", this.n);
        EventBusWrapper.register(this);
        Object value = this.f11689m.getValue();
        value.getClass();
        EventBusWrapper.register(value);
        o.put(this.b.getFeedParamP().getEventType(), this);
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != 0) {
            ?? r0 = new InterfaceC1234520i7b() { // from class: X.0cKQ
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    C1011790cKM c1011790cKM;
                    C1011790cKM c1011790cKM2;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, LifeServiceAlienCardComponent.p) && (c1011790cKM = this.a.l) != null && c1011790cKM.getVisibility() == 0 && (c1011790cKM2 = this.a.l) != null) {
                        c1011790cKM2.onEvent(new IEvent() { // from class: X.0cKT
                            public final Object LIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "onInflowPageClosed";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("from", LifeServiceAlienCardComponent.q);
                                this.LIZ = jSONObject;
                            }
                        });
                    }
                }
            };
            this.h = r0;
            mPFTabChangeAbility.kf1(r0);
        }
    }

    public final void startPreloadAlienCard(Aweme aweme, boolean z) throws JSONException {
        if (z) {
            AlienCardTemplateManager.LIZ.getClass();
            AlienCardTemplateManager.LJJIIJZLJL(aweme);
        }
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        String businessId = BusinessIdModel.LIFE_SERVICE.getBusinessId();
        Fragment fragmentP = this.b.getFragmentP();
        alienCardTemplateManager.getClass();
        AlienCardTemplateManager.LJJIIJ(aweme, businessId, "LifeServiceAlienCardComponent", fragmentP);
        C1011760cKJ.LIZ(aweme, LifeServiceCardStatus.START_PRELOAD, this.b.getFeedParamP().getEventType(), null);
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        String eventType = this.b.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        iPoiDCardServiceLJIJ.LJIILIIL(eventType, new C1011510cJu(aweme, new C1011530cJw(DCardInsertState.LOADING, -1, -1), new C1007450cDM(DCardExposureState.NOT_EXPOSED)));
    }

    @Override // X.AbstractC1676830td0
    public Boolean filterCardOnRecommendRefreshWithIndex(Aweme aweme, Integer num) throws JSONException {
        Map mapLJJZ;
        C1011510cJu c1011510cJu;
        C1007450cDM c1007450cDM;
        int iIntValue = 0;
        if (aweme != null && C1011750cKI.LJ(aweme)) {
            DCardExposureState dCardExposureState = null;
            if (!((Boolean) AlienCardInsertPositionExperiment.LIZ.getValue()).booleanValue()) {
                return null;
            }
            C1011760cKJ.LIZ(aweme, LifeServiceCardStatus.START_PROCESS, this.b.getFeedParamP().getEventType(), null);
            String aid = aweme.getAid();
            if (aid != null) {
                DCardFeedComponent dCardFeedComponent = DCardFeedComponent.v.get(this.b.getFeedParamP().getEventType());
                if (dCardFeedComponent != null && (mapLJJZ = dCardFeedComponent.LJJZ()) != null && (c1011510cJu = (C1011510cJu) mapLJJZ.get(aid)) != null && (c1007450cDM = c1011510cJu.LIZJ) != null) {
                    dCardExposureState = c1007450cDM.LIZ;
                }
                if (dCardExposureState == DCardExposureState.EXPOSED) {
                    return Boolean.FALSE;
                }
            }
            if (!isClientFreqControlled(aweme)) {
                String aid2 = aweme.getAid();
                if (aid2 != null) {
                    this.e.put(aid2, aweme);
                    HashMap<String, Integer> map = this.k;
                    int itemCount = this.b.feedDataContext().getItemCount();
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    map.put(aid2, Integer.valueOf(itemCount + iIntValue));
                }
                startPreloadAlienCard(aweme, true);
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r20, org.json.JSONObject r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.alienCard.LifeServiceAlienCardComponent.LIZ(java.lang.String, org.json.JSONObject):void");
    }
}
