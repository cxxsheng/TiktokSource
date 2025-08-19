package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder;

import X.C03UA;
import X.C03ZF;
import X.C087Q;
import X.C0UTJ;
import X.C0XNL;
import X.C1259590im2;
import X.C1321180kNN;
import X.C14HE;
import X.C1675600tb1;
import X.C1677070tdO;
import X.C1677080tdP;
import X.C1690660tzJ;
import X.C2028207qH;
import X.C414001cV;
import X.C596802Eh;
import X.C895903Vi;
import X.C920003bv;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import X.InterfaceC373400Edj;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTokenType;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.ug.UgActJoinParam;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTrackAddParamConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ActivityCardResource;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.specact.activitycard.ActivityCardResourceSetting;
import com.ss.android.ugc.aweme.specact.legacy.IActivityCardResourceSetting;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class BulletHolderContainerView extends FrameLayout {
    public static final /* synthetic */ int w = 0;
    public final String a;
    public View b;
    public InterfaceC1659530tB6 c;
    public InterfaceC1653600t1X d;
    public IBulletHolderProviderFactory e;
    public IKitViewService f;
    public Aweme g;
    public VideoItemParams h;
    public List<JSONObject> i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9784m;
    public final Lazy n;
    public final Lazy o;
    public C1677080tdP p;
    public final Lazy q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final List<String> f9785t;
    public final C03UA u;
    public final C1677070tdO v;

    public void LIZLLL(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public void LJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public LinkedHashMap<String, Object> getExtraData() {
        return null;
    }

    public final View getActionContainer() {
        return this.b;
    }

    public final List<JSONObject> getEventList() {
        return this.i;
    }

    public final IBulletLifeCycle.Base getLifeCycle() {
        return this.v;
    }

    public final Aweme getMAweme() {
        return this.g;
    }

    public final IBulletHolderProviderFactory getMFactory() {
        return this.e;
    }

    public final IKitViewService getMWebInstance() {
        return this.f;
    }

    public final InterfaceC1653600t1X getServiceCallback() {
        return this.d;
    }

    public BulletContainerView getBulletView() {
        return getMBulletView();
    }

    private final BulletContainerView getMBulletView() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BulletContainerView) value;
    }

    private final DmtStatusView getStatusView() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtStatusView) value;
    }

    public final InterfaceC1659530tB6 getFeedContext() {
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.c;
        if (interfaceC1659530tB6 != null) {
            return interfaceC1659530tB6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedContext");
        return null;
    }

    public final FrameLayout getMAnnieCardContainer() {
        return (FrameLayout) this.n.getValue();
    }

    public final FrameLayout getMHunterCardContainer() {
        return (FrameLayout) this.o.getValue();
    }

    public final FrameLayout getMUgBulletContainer() {
        return (FrameLayout) this.f9784m.getValue();
    }

    public final LynxInitDataWrapper getTemplate() {
        String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), getInitData());
        json.toString();
        return LynxInitDataWrapper.Companion.fromString(json);
    }

    public final void LJII() {
        if (!ViewLeakFixV3.LIZ()) {
            return;
        }
        this.h = null;
        C1677080tdP c1677080tdP = this.p;
        if (c1677080tdP != null) {
            Activity activity = ViewUtils.getActivity(getContext());
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ((ComponentActivity) activity).getLifecycle().removeObserver(c1677080tdP);
        }
    }

    public void LJIIL() {
        if (this.f == null) {
            return;
        }
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            C1321180kNN.LIZ(this.f, (JSONObject) it.next());
        }
        this.i.clear();
    }

    public Map<String, Object> getGlobalProps() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = C14HE.LJIIL;
        linkedHashMap.put("isFullscreen", Boolean.valueOf(C920003bv.LIZ.LJJ()));
        IBulletHolderProviderFactory iBulletHolderProviderFactory = this.e;
        if (iBulletHolderProviderFactory != null) {
            Map mapLIZIZ = iBulletHolderProviderFactory.LIZIZ(this.g, getFeedContext());
            if (mapLIZIZ != null) {
                linkedHashMap.putAll(mapLIZIZ);
            }
        }
        return linkedHashMap;
    }

    public final LinkedHashMap<String, Object> getInitData() {
        LinkedHashMap<String, Object> commonData = getCommonData();
        LinkedHashMap<String, Object> extraData = getExtraData();
        if (extraData != null) {
            commonData.putAll(extraData);
        }
        IBulletHolderProviderFactory iBulletHolderProviderFactory = this.e;
        if (iBulletHolderProviderFactory != null) {
            Map mapLJIIJ = iBulletHolderProviderFactory.LJIIJ(this.g, getFeedContext());
            if (mapLJIIJ != null) {
                commonData.putAll(mapLJIIJ);
            }
        }
        return commonData;
    }

    public void LJIILL() {
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        BulletContainerView bulletView;
        Aweme aweme = this.g;
        if (aweme != null) {
            TypeIntrinsics.asMutableMap(C087Q.LIZ).remove(aweme.getAid());
            TypeIntrinsics.asMutableMap(C087Q.LIZIZ).remove(aweme.getAid());
        }
        EventBusWrapper.unregister(this);
        Iterator<T> it = this.f9785t.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.u);
        }
        this.f = null;
        Aweme aweme2 = this.g;
        if (aweme2 != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null && feedEventCardClientData.getNeedDestroy() && (bulletView = getBulletView()) != null) {
            bulletView.release();
        }
        LJIIJJI(150);
    }

    private final LinkedHashMap<String, Object> getCommonData() {
        String aid;
        String str;
        String aid2;
        String str2;
        String eventType;
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        String actName;
        FeedParam feedParamP;
        String aid3;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        linkedHashMap.put("cellHeight", Integer.valueOf(UnitUtils.px2dp(c14he.LIZJ)));
        linkedHashMap.put("statusBarHeight", Integer.valueOf(UnitUtils.px2dp(C14HE.LJIIJJI())));
        linkedHashMap.put("bottomBarHeight", Integer.valueOf(UnitUtils.px2dp(C14HE.LJIJ)));
        Aweme aweme = this.g;
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("groupId", aid);
        linkedHashMap.put("isFullscreen", Boolean.valueOf(c14he.LJJ()));
        Aweme aweme2 = this.g;
        if (aweme2 == null || (feedEventCardInfo3 = aweme2.feedEventCardInfo) == null || (str = feedEventCardInfo3.feData) == null) {
            str = "";
        }
        linkedHashMap.put("fe_data", str);
        Aweme item = getFeedContext().feedDataContext().getItem(getFeedContext().feedDataContext().getCurrentPosition() - 1);
        if (item == null || (aid2 = item.getAid()) == null) {
            aid2 = "";
        }
        linkedHashMap.put("prev_gid", aid2);
        Aweme aweme3 = this.g;
        if (aweme3 == null || (feedEventCardInfo2 = aweme3.feedEventCardInfo) == null || (str2 = feedEventCardInfo2.extra) == null) {
            str2 = "";
        }
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, str2);
        Aweme aweme4 = this.g;
        if (aweme4 != null && (aid3 = aweme4.getAid()) != null) {
            str3 = aid3;
        }
        linkedHashMap.put("sessionId", str3);
        InterfaceC1659530tB6 feedContext = getFeedContext();
        if (feedContext == null || (feedParamP = feedContext.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "unknown";
        }
        linkedHashMap.put("enterFrom", eventType);
        linkedHashMap.put("serverTime", Long.valueOf(SpecActUtilImpl.LIZIZ().getServerTime()));
        Aweme aweme5 = this.g;
        if (aweme5 != null && (feedEventCardInfo = aweme5.feedEventCardInfo) != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null && (actName = feedEventCardClientData.getActName()) != null && actName.length() != 0) {
            Lazy lazy = UgActJoinParam.LIZ;
            linkedHashMap.put("is_joined", Boolean.valueOf(UgActJoinParam.LIZIZ(UgActJoinParam.LIZ(feedEventCardClientData.getActName()), "feed_card")));
        }
        linkedHashMap.put("enterFrom", getFeedContext().getFeedParamP().getEventType());
        return linkedHashMap;
    }

    public final void setActionContainer(View view) {
        this.b = view;
    }

    public final void setMAweme(Aweme aweme) {
        this.g = aweme;
    }

    public final void setMFactory(IBulletHolderProviderFactory iBulletHolderProviderFactory) {
        this.e = iBulletHolderProviderFactory;
    }

    public final void setMWebInstance(IKitViewService iKitViewService) {
        this.f = iKitViewService;
    }

    public final void setPageVisible(boolean z) {
        this.s = z;
    }

    public final void setServiceCallback(InterfaceC1653600t1X interfaceC1653600t1X) {
        this.d = interfaceC1653600t1X;
    }

    public final void setEventList(List<JSONObject> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.i = list;
    }

    public final void setFeedContext(InterfaceC1659530tB6 interfaceC1659530tB6) {
        Intrinsics.checkNotNullParameter(interfaceC1659530tB6, "<set-?>");
        this.c = interfaceC1659530tB6;
    }

    public void LJIIIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIILIIL(LJIILJJIL("cellDisappear", null));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        String strOptString = jSONObject.optString("eventName");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        LIZIZ(strOptString, jSONObjectOptJSONObject);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.bul11.bul53", "com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_bulletviewholder_BulletHolderContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoPlayFinish(C2028207qH event) throws JSONException {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String aid2 = event.LIZ.getAid();
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(aid2, aid)) {
            return;
        }
        long j = event.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time", j);
        LJIILIIL(LJIILJJIL("video_play_time", jSONObject));
    }

    public void LIZJ(String str) {
        BulletContainerView bulletView;
        String strLJFF;
        List listListOf;
        if (str != null && (bulletView = getBulletView()) != null) {
            IBulletHolderProviderFactory iBulletHolderProviderFactory = this.e;
            Bundle bundleLJIILL = null;
            if (iBulletHolderProviderFactory != null) {
                strLJFF = iBulletHolderProviderFactory.LJFF();
            } else {
                strLJFF = null;
            }
            if (strLJFF != null) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLJFF);
            } else {
                listListOf = null;
            }
            Uri uriLIZIZ = BulletUriBuilder.LIZIZ(str, listListOf, null, null);
            IBulletHolderProviderFactory iBulletHolderProviderFactory2 = this.e;
            if (iBulletHolderProviderFactory2 != null) {
                bundleLJIILL = iBulletHolderProviderFactory2.LJIILL(this.g);
            }
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, getTemplate());
            contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.0tdQ
                @Override // X.InterfaceC373400Edj
                public final Map<String, Object> OD() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, Object> globalProps = this.a.getGlobalProps();
                    if (globalProps != null) {
                        linkedHashMap.putAll(globalProps);
                    }
                    return linkedHashMap;
                }
            });
            bulletView.loadUri(uriLIZIZ, bundleLJIILL, contextProviderFactory, this.v);
        }
    }

    public void LJIILIIL(JSONObject jSONObject) {
        int iHashCode;
        IKitViewService iKitViewService = this.f;
        if (iKitViewService == null) {
            this.i.add(jSONObject);
        } else {
            C1321180kNN.LIZ(iKitViewService, jSONObject);
        }
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current view is ");
        sb.append(hashCode());
        sb.append(" the kit view is ");
        IKitViewService iKitViewService2 = this.f;
        if (iKitViewService2 != null) {
            iHashCode = iKitViewService2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" the event is ");
        sb.append(jSONObject);
        ALog.i(str, StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveBulletVideoPlayPauseEvent(C0UTJ event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Integer numValueOf = null;
        if (event.LIZ == BulletVideoPlayState.PAUSE) {
            JSONObject jSONObject = new JSONObject();
            C1690660tzJ c1690660tzJ = event.LIZIZ;
            if (c1690660tzJ != null) {
                numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
            }
            jSONObject.put("lifecycleType", numValueOf);
            LJIILIIL(LJIILJJIL("cellPause", jSONObject));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        C1690660tzJ c1690660tzJ2 = event.LIZIZ;
        if (c1690660tzJ2 != null) {
            numValueOf = Integer.valueOf(c1690660tzJ2.LIZ);
        }
        jSONObject2.put("lifecycleType", numValueOf);
        LJIILIIL(LJIILJJIL("cellResume", jSONObject2));
    }

    public final void LJIIJJI(int i) {
        Object objCreateFailure;
        IActivityCardResourceSetting iActivityCardResourceSettingLIZJ;
        ActivityCardResource activityCardResourceLIZIZ;
        String token;
        long startTime;
        String token2;
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZLLL(this.g)) {
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            Aweme aweme = this.g;
            alienCardTemplateManager.getClass();
            AlienCardTemplateManager.LJJIIZ(i, aweme);
            return;
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            try {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IActivityCardResourceSetting.class, false);
                if (serviceFromMap != null) {
                    iActivityCardResourceSettingLIZJ = (IActivityCardResourceSetting) serviceFromMap;
                } else {
                    iActivityCardResourceSettingLIZJ = ActivityCardResourceSetting.LIZJ();
                }
                if (iActivityCardResourceSettingLIZJ != null && (activityCardResourceLIZIZ = iActivityCardResourceSettingLIZJ.LIZIZ(aweme2)) != null) {
                    FeedEventCardClientData feedEventCardClientData = activityCardResourceLIZIZ.clientData;
                    if (feedEventCardClientData != null) {
                        token = feedEventCardClientData.getToken();
                    } else {
                        token = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(token)) {
                        JsonObject jsonObject = new JsonObject();
                        FeedEventCardClientData feedEventCardClientData2 = activityCardResourceLIZIZ.clientData;
                        if (feedEventCardClientData2 != null) {
                            startTime = feedEventCardClientData2.getStartTime() * 1000;
                        } else {
                            startTime = 0;
                        }
                        jsonObject.add("activityTime", new JsonPrimitive((Number) Long.valueOf(startTime)));
                        jsonObject.add("source", new JsonPrimitive((Number) 0));
                        FeedEventCardClientData feedEventCardClientData3 = activityCardResourceLIZIZ.clientData;
                        if (feedEventCardClientData3 == null || (token2 = feedEventCardClientData3.getToken()) == null) {
                            token2 = "";
                        }
                        C1259590im2.LIZJ(token2, BusinessTokenType.SPEC_FEED_CARD, i, jsonObject);
                    }
                }
                JSONObject extraInfoJson = aweme2.getExtraInfoJson();
                if (extraInfoJson != null) {
                    long jOptLong = extraInfoJson.optLong("fuse_start_time", 0L);
                    String strOptString = extraInfoJson.optString("fuse_token", "");
                    if (strOptString != null) {
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.add("activityTime", new JsonPrimitive((Number) Long.valueOf(jOptLong * 1000)));
                        jsonObject2.add("source", new JsonPrimitive((Number) 1));
                        C1259590im2.LIZJ(strOptString, BusinessTokenType.SPEC_FEED_CARD, i, jsonObject2);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ada.dyn12.bul11.bul53", "rslatok", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public void LJIIIIZZ(InterfaceC1659530tB6 context) throws JSONException {
        int iLJIIIIZZ;
        String aid;
        String str;
        String aid2;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJIIIIZZ2 = context.feedViewPagerContext().LJIIIIZZ();
        IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
        if (iPoiDCardServiceLJIJ != null) {
            iLJIIIIZZ = iPoiDCardServiceLJIJ.LJIIIIZZ();
        } else {
            iLJIIIIZZ = -1;
        }
        BulletHolderManager bulletHolderManager = BulletHolderManager.LIZ;
        Aweme aweme = this.g;
        HashMap<? extends String, ? extends String> mapLIZ = null;
        String aid3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String eventType = context.getFeedParamP().getEventType();
        bulletHolderManager.getClass();
        int iIntValue = 0;
        boolean z = true;
        if (aid != null && aid.length() != 0 && eventType != null && eventType.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aid);
            sb.append(eventType);
            if (((List) BulletHolderManager.LIZLLL.getValue()).contains(StringBuilderCache.release(sb))) {
                Aweme aweme2 = this.g;
                if (aweme2 != null) {
                    aid3 = aweme2.getAid();
                }
                bulletHolderManager.LJIIIIZZ(Boolean.FALSE, aid3, context.getFeedParamP().getEventType());
                context.feedViewPagerContext().moveViewPagerToNext(false);
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        if (iLJIIIIZZ2 != iLJIIIIZZ) {
            z = false;
        }
        jSONObject.put("fastScroll", z);
        LJIILIIL(LJIILJJIL("cellAppear", jSONObject));
        if (AlienCardTrackAddParamConfig.LIZ().LIZLLL()) {
            JSONObject jSONObject2 = new JSONObject();
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            Aweme aweme3 = this.g;
            alienCardTemplateManager.getClass();
            if (aweme3 != null && (aid2 = aweme3.getAid()) != null && (num = (Integer) ((LinkedHashMap) AlienCardTemplateManager.LJIIIZ).get(aid2)) != null) {
                iIntValue = num.intValue();
            }
            jSONObject2.put("show_times", String.valueOf(iIntValue));
            LJIILIIL(LJIILJJIL("template_card_show", jSONObject2));
        }
        Aweme aweme4 = this.g;
        if (aweme4 != null) {
            Map<String, Long> map = C087Q.LIZIZ;
            String aid4 = aweme4.getAid();
            if (aid4 == null) {
                aid4 = "";
            }
            map.put(aid4, Long.valueOf(System.currentTimeMillis()));
        }
        Aweme aweme5 = this.g;
        String str2 = this.j;
        if (aweme5 != null) {
            FeedEventCardInfo feedEventCardInfo = aweme5.feedEventCardInfo;
            if (feedEventCardInfo != null) {
                str = feedEventCardInfo.extra;
            } else {
                str = null;
            }
            try {
                mapLIZ = C596802Eh.LIZ(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.bul11.bul19", "rsel", "java/lang/Exception", ProfileManager.VERSION);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("schema", str2);
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme5.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("enter_from", context.getFeedParamP().getEventType());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme5.getAid());
            eventMapBuilderNewBuilder.appendParam("request_id", aweme5.getRequestId());
            eventMapBuilderNewBuilder.appendParam(mapLIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_lynx_holder_select", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderMobAgent", "com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderMobAgent", "reportSelect", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;Ljava/lang/String;)V", "0");
        }
    }

    public void LJFF(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c1690660tzJ == null || c1690660tzJ.LIZ != 1) {
            this.s = false;
        }
        JSONObject jSONObject = new JSONObject();
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        jSONObject.put("lifecycleType", numValueOf);
        LJIILIIL(LJIILJJIL("cellPause", jSONObject));
    }

    public final JSONObject LJIILJJIL(String name, JSONObject jSONObject) throws JSONException {
        String sessionId;
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("eventName", name);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        IKitViewService iKitViewService = this.f;
        String aid = null;
        if (iKitViewService != null) {
            sessionId = iKitViewService.getSessionId();
        } else {
            sessionId = null;
        }
        jSONObject.put("targetReactId", sessionId);
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        jSONObject.put("group_id", aid);
        jSONObject2.put("data", jSONObject);
        return jSONObject2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJI(X.InterfaceC1659530tB6 r5, X.C1690660tzJ r6) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 1
            if (r6 == 0) goto L15
            int r0 = r6.LIZ
            if (r0 != r3) goto L15
        Lc:
            int r0 = r6.LIZ
            if (r0 != r3) goto L1a
            boolean r0 = r4.s
            if (r0 != 0) goto L1a
            return
        L15:
            r4.s = r3
            if (r6 == 0) goto L1a
            goto Lc
        L1a:
            com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext r0 = r5.feedViewPagerContext()
            int r1 = r0.LJIIIIZZ()
            com.ss.android.ugc.aweme.poi.service.IPoiDCardService r0 = com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl.LJIJ()
            if (r0 == 0) goto L52
            int r0 = r0.LJIIIIZZ()
        L2c:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            if (r1 == r0) goto L34
            r3 = 0
        L34:
            java.lang.String r0 = "fastScroll"
            r2.put(r0, r3)
            if (r6 == 0) goto L50
            int r0 = r6.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L41:
            java.lang.String r0 = "lifecycleType"
            r2.put(r0, r1)
            java.lang.String r0 = "cellResume"
            org.json.JSONObject r0 = r4.LJIILJJIL(r0, r2)
            r4.LJIILIIL(r0)
            return
        L50:
            r1 = 0
            goto L41
        L52:
            r0 = -1
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView.LJI(X.0tB6, X.0tzJ):void");
    }

    public final void LIZIZ(String str, JSONObject jSONObject) {
        String aid;
        if (str == null) {
            return;
        }
        String strOptString = jSONObject.optString("group_id");
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(strOptString, aid)) {
            return;
        }
        InterfaceC1653600t1X interfaceC1653600t1X = this.d;
        if (interfaceC1653600t1X != null) {
            interfaceC1653600t1X.onJsBroadCastEvent(str, jSONObject);
        }
        if (TextUtils.equals("loadDataFail", str)) {
            LJIIJ(jSONObject.optInt("error_code", 9999), strOptString, jSONObject.optString(PushMessageHelper.ERROR_MESSAGE, "fe no message"));
            return;
        }
        if (TextUtils.equals("loadDataSuccess", str)) {
            IBulletHolderProviderFactory iBulletHolderProviderFactory = this.e;
            if (iBulletHolderProviderFactory != null) {
                iBulletHolderProviderFactory.LJIIJJI();
            }
            IBulletHolderProviderFactory iBulletHolderProviderFactory2 = this.e;
            if (iBulletHolderProviderFactory2 != null) {
                iBulletHolderProviderFactory2.LIZ();
            }
            C087Q.LIZ(this.g, getFeedContext(), this.j, 0, null);
            return;
        }
        if (TextUtils.equals("feedCardDislike", str)) {
            Aweme aweme2 = this.g;
            if (aweme2 == null) {
                return;
            }
            String eventType = getFeedContext().getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            FeedDislikeHelperKt.LIZ(aweme2, eventType);
            return;
        }
        if (TextUtils.equals("feedCardTryPlay", str)) {
            C414001cV.LIZ(this.g, getFeedContext().getFeedParamP().getEventType(), false);
            this.l = false;
            getFeedContext().feedPlayerContext().LJJIJL(this.g, true, null);
            return;
        }
        if (TextUtils.equals("feedCardTryPause", str)) {
            getFeedContext().feedPlayerContext().LJJIJIL(this.g, false);
            return;
        }
        if (TextUtils.equals("feedCardHideContainer", str)) {
            if (jSONObject.optBoolean("use_animation")) {
                C03ZF.LIZ(this, false, 200L, false, null, null, 29);
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0tdT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewUtils.LJIILIIL(this.a, 8);
                    }
                }, 200L);
                return;
            } else {
                ViewUtils.LJIILIIL(this, 8);
                return;
            }
        }
        if (TextUtils.equals("feedCardShowContainer", str)) {
            if (jSONObject.optBoolean("use_animation")) {
                ViewUtils.LJIILIIL(this, 0);
                setAlpha(0.0f);
                C03ZF.LIZ(this, false, 300L, false, null, null, 28);
                return;
            }
            ViewUtils.LJIILIIL(this, 0);
            return;
        }
        long jOptLong = 300;
        if (TextUtils.equals("feedCardHideActionArea", str)) {
            View view = this.b;
            if (view != null) {
                C03ZF.LIZ(view, false, 300L, false, null, null, 29);
            }
            View view2 = this.b;
            if (view2 == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0tdR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewUtils.LJIILIIL(this.a.getActionContainer(), 8);
                }
            }, 300L);
            return;
        }
        if (TextUtils.equals("feedCardShowActionArea", str)) {
            ViewUtils.LJIILIIL(this.b, 0);
            if (jSONObject.optLong("duration") != 0) {
                jOptLong = jSONObject.optLong("duration");
            }
            View view3 = this.b;
            if (view3 != null) {
                view3.setAlpha(0.0f);
            }
            View view4 = this.b;
            if (view4 == null) {
                return;
            }
            C03ZF.LIZ(view4, false, jOptLong, false, null, null, 28);
            return;
        }
        if (!TextUtils.equals("feedCardSubmitted", str)) {
            return;
        }
        C03ZF.LIZ(this, false, 200L, false, null, null, 29);
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0tdU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewUtils.LJIILIIL(this.a, 8);
            }
        }, 200L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.03UA] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0tdO] */
    public BulletHolderContainerView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d087f, this, true);
        this.a = "BulletHolderContainerView_TAG";
        this.i = new ArrayList();
        this.f9784m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 274));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 272));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 273));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, context, 15));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 195));
        this.s = true;
        this.f9785t = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"loadDataFail", "loadDataSuccess", "feedCardDislike", "feedCardTryPlay", "feedCardTryPause", "feedCardHideContainer", "feedCardShowContainer", "feedCardHideActionArea", "feedCardShowActionArea"});
        this.u = new JsEventSubscriber() { // from class: X.03UA
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String eventName = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                this.a.LIZIZ(eventName, new JSONObject(map));
            }
        };
        this.v = new IBulletLifeCycle.Base() { // from class: X.0tdO
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                String aid;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                InterfaceC1653600t1X serviceCallback = this.a.getServiceCallback();
                if (serviceCallback != null) {
                    serviceCallback.LJIIIZ(this.a.getFeedContext(), e);
                }
                BulletHolderContainerView bulletHolderContainerView = this.a;
                Aweme mAweme = bulletHolderContainerView.getMAweme();
                if (mAweme != null) {
                    aid = mAweme.getAid();
                } else {
                    aid = null;
                }
                bulletHolderContainerView.LJIIJ(1, aid, e.getMessage());
                this.a.LIZLLL(uri, e);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                this.a.setMWebInstance(iKitViewService);
                InterfaceC1653600t1X serviceCallback = this.a.getServiceCallback();
                if (serviceCallback != null) {
                    serviceCallback.LJII(this.a.getFeedContext(), iKitViewService);
                }
                this.a.LJIIL();
                this.a.LJ(uri);
                String str = this.a.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(hashCode());
                sb.append(" load uri success, the kit view is ");
                if (iKitViewService != null) {
                    numValueOf = Integer.valueOf(iKitViewService.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                ALog.i(str, StringBuilderCache.release(sb));
            }
        };
    }

    public final void LJIIJ(int i, final String str, String str2) {
        String string;
        String strLIZLLL;
        String string2;
        int currentPosition;
        int awemePosition;
        InterfaceC1677110tdS interfaceC1677110tdSLJIILIIL;
        InterfaceC1677110tdS interfaceC1677110tdSLJIILIIL2;
        InterfaceC1677110tdS interfaceC1677110tdSLJIILIIL3;
        InterfaceC1677110tdS interfaceC1677110tdSLJIILIIL4;
        InterfaceC1677110tdS interfaceC1677110tdSLJIILIIL5;
        InterfaceC1677110tdS interfaceC1677110tdSLJIILIIL6;
        InterfaceC1677110tdS interfaceC1677110tdSLJIILIIL7;
        IBulletHolderProviderFactory iBulletHolderProviderFactory = this.e;
        if (iBulletHolderProviderFactory != null && (interfaceC1677110tdSLJIILIIL7 = iBulletHolderProviderFactory.LJIILIIL()) != null) {
            interfaceC1677110tdSLJIILIIL7.LJI();
        }
        ViewUtils.LJIILIIL(getStatusView(), 0);
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder2.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840be));
        IBulletHolderProviderFactory iBulletHolderProviderFactory2 = this.e;
        if (iBulletHolderProviderFactory2 == null || (interfaceC1677110tdSLJIILIIL6 = iBulletHolderProviderFactory2.LJIILIIL()) == null || (string = interfaceC1677110tdSLJIILIIL6.LIZIZ(getContext())) == null || !StringUtilsKt.isNonNullOrEmpty(string)) {
            string = getContext().getString(R.string.__res_0x7f11b77c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        builder2.LJFF(string);
        IBulletHolderProviderFactory iBulletHolderProviderFactory3 = this.e;
        if (iBulletHolderProviderFactory3 == null || (interfaceC1677110tdSLJIILIIL5 = iBulletHolderProviderFactory3.LJIILIIL()) == null || (strLIZLLL = interfaceC1677110tdSLJIILIIL5.LIZLLL(getContext())) == null || !StringUtilsKt.isNonNullOrEmpty(strLIZLLL)) {
            strLIZLLL = "";
        }
        builder2.LIZJ(strLIZLLL);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        IBulletHolderProviderFactory iBulletHolderProviderFactory4 = this.e;
        if (iBulletHolderProviderFactory4 == null || (interfaceC1677110tdSLJIILIIL4 = iBulletHolderProviderFactory4.LJIILIIL()) == null || (string2 = interfaceC1677110tdSLJIILIIL4.LJFF(getContext())) == null || !StringUtilsKt.isNonNullOrEmpty(string2)) {
            string2 = getContext().getString(R.string.__res_0x7f111a23);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        builder2.LIZ(buttonStyle, string2, new ACListenerS42S0100000_4(this, 250));
        builder.setEmptyViewStatus(builder2.build());
        builder.setColorMode(1);
        statusView.setBuilder(builder);
        DmtStatusView statusView2 = getStatusView();
        Boolean bool = Boolean.TRUE;
        statusView2.setForceDarkTheme(bool);
        getStatusView().showEmpty(false);
        IBulletHolderProviderFactory iBulletHolderProviderFactory5 = this.e;
        if (iBulletHolderProviderFactory5 != null) {
            iBulletHolderProviderFactory5.LIZ();
        }
        IBulletHolderProviderFactory iBulletHolderProviderFactory6 = this.e;
        if (iBulletHolderProviderFactory6 != null && (interfaceC1677110tdSLJIILIIL3 = iBulletHolderProviderFactory6.LJIILIIL()) != null && interfaceC1677110tdSLJIILIIL3.LIZJ()) {
            int currentPosition2 = getFeedContext().feedDataContext().getCurrentPosition();
            int awemePosition2 = getFeedContext().feedDataContext().getAwemePosition(str);
            if (awemePosition2 == currentPosition2) {
                getFeedContext().feedViewPagerContext().moveViewPagerToNext(true);
            } else if (awemePosition2 > currentPosition2) {
                BulletHolderManager.LIZ.LJIIIIZZ(bool, str, getFeedContext().getFeedParamP().getEventType());
            }
        } else {
            IBulletHolderProviderFactory iBulletHolderProviderFactory7 = this.e;
            if ((iBulletHolderProviderFactory7 == null || (interfaceC1677110tdSLJIILIIL2 = iBulletHolderProviderFactory7.LJIILIIL()) == null || interfaceC1677110tdSLJIILIIL2.LIZ()) && (awemePosition = getFeedContext().feedDataContext().getAwemePosition(str)) >= (currentPosition = getFeedContext().feedDataContext().getCurrentPosition())) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08SU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getFeedContext().feedDataContext().LJIIJ(str, "none");
                    }
                });
                IBulletHolderProviderFactory iBulletHolderProviderFactory8 = this.e;
                if (iBulletHolderProviderFactory8 != null && (interfaceC1677110tdSLJIILIIL = iBulletHolderProviderFactory8.LJIILIIL()) != null) {
                    interfaceC1677110tdSLJIILIIL.LJ(currentPosition, awemePosition, i, str, str2);
                }
            }
        }
        C087Q.LIZ(this.g, getFeedContext(), this.j, Integer.valueOf(i), str2);
    }

    public /* synthetic */ BulletHolderContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[PHI: r4
      0x0032: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:12:0x0030, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[PHI: r4
      0x0038: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:12:0x0030, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.InterfaceC1659530tB6 r12, com.ss.android.ugc.aweme.feed.model.Aweme r13, X.InterfaceC1653600t1X r14, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory r15, com.ss.android.ugc.aweme.feed.model.VideoItemParams r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView.LIZ(X.0tB6, com.ss.android.ugc.aweme.feed.model.Aweme, X.0t1X, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory, com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View):void");
    }
}
