package com.ss.android.ugc.aweme.moments.service;

import X.C0GU1;
import X.C0RJG;
import X.C0TRM;
import X.C1289670jYY;
import X.C1339120kqJ;
import X.C1875450ynM;
import X.C1G59;
import X.C1GAI;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C434170GtY;
import X.C541830L6s;
import X.InterfaceC1757270vik;
import X.InterfaceC1875460ynN;
import X.InterfaceC1876460yoz;
import X.InterfaceC1876500yp3;
import X.InterfaceC1876540yp7;
import X.InterfaceC1876840ypb;
import android.app.Application;
import android.text.TextUtils;
import cn.everphoto.utils.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.INetworkApi;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.moments.bean.EnterVideoInfo;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public abstract class EpDependBaseImpl extends C541830L6s implements InterfaceC1757270vik, InterfaceC1876540yp7, InterfaceC1876460yoz, InterfaceC1875460ynN, InterfaceC1876840ypb, InterfaceC1876500yp3 {
    public final C0GU1 LIZ;

    @Override // X.InterfaceC1876500yp3
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1876430yow
    public final void getEffectSDKVersion() {
        Application application = C2317371Fga.LIZ;
    }

    @Override // X.InterfaceC1876430yow
    public final boolean LIZJ() {
        return C0TRM.LJIJI();
    }

    @Override // X.InterfaceC1876430yow
    public final String LJIIL() {
        return C1GAI.LIZ(5);
    }

    @Override // X.InterfaceC1876430yow
    public final String LIZIZ() {
        return C2268221DjV.LIZ().LJLJJL().LJIILL();
    }

    @Override // X.InterfaceC1876500yp3
    public final boolean LJIIIZ() {
        return ABManager.getInstance().getBooleanValue(true, "opt_moment_boolean_lock", 31744, false);
    }

    @Override // X.InterfaceC1876430yow
    public final String cutSameFeatureBits() {
        return C2268221DjV.LIZ().LJLJJL().cutSameFeatureBits();
    }

    public EpDependBaseImpl(C0GU1 effectPlatform) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = effectPlatform;
    }

    @Override // X.InterfaceC1876540yp7
    public final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneKey");
        sb.append(", ");
        sb.append(msg);
        C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1875460ynN
    public final boolean LJ(ArrayList<String> requirements) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
        EffectManager effectManager = this.LIZ.getEffectManager();
        Intrinsics.checkNotNull(effectManager);
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setName("Stub");
        effect.setRequirements(requirements);
        return downloadableModelSupport.areRequirementsReady(effectManager, effect);
    }

    @Override // X.InterfaceC1876440yox
    public final String LJII(Map map) {
        INetworkApi iNetworkApi = (INetworkApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", INetworkApi.class, 1201, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C434170GtY.LIZ()) {
            linkedHashMap.put("need_nle_filter", "true");
        }
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
        if (mutableMap == null) {
            mutableMap = new LinkedHashMap<>();
        }
        try {
            Gson gsonLIZ = GsonUtil.LIZ();
            String strLIZIZ = C1289670jYY.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String str = C1289670jYY.LIZIZ;
            if (str == null) {
                str = "";
            }
            String json = gsonLIZ.toJson(new EnterVideoInfo(strLIZIZ, str));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            mutableMap.put("from_video_info", json);
            Gson gsonLIZ2 = GsonUtil.LIZ();
            String str2 = C0RJG.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            String json2 = gsonLIZ2.toJson(new EnterVideoInfo(str2, ""));
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            Result.m1866constructorimpl(mutableMap.put("last_video_info", json2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mom2.se.epd", "po", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return iNetworkApi.doPost(UserPublishActiveness.INVALID_VALUE, "aweme/v1/ulike/recommend/template/detail/", linkedHashMap, mutableMap, null, null).execute().body();
    }

    @Override // X.InterfaceC1875460ynN
    public final void LJI(String[] requirements, C1875450ynM listener) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DownloadableModelSupport.getInstance().fetchResourcesNeededByRequirements(requirements, listener);
    }

    @Override // X.InterfaceC1876540yp7
    public final void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1876540yp7
    public final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1757270vik
    public final void onEventV3(String eventName, final Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.moments.service.EpDependBaseImpl.onEventV3.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
        Map<String, String> map2 = null;
        if (map.containsKey("status")) {
            map2 = map;
        }
        if (map2 == null || (str = map2.get("status")) == null) {
            str = "0";
        }
        int i = !TextUtils.equals("0", str) ? 1 : 0;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.equals(entry.getKey(), "status")) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            TerminalMonitor.monitorStatusRate(eventName, i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mom2.se.epd", "oev3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
