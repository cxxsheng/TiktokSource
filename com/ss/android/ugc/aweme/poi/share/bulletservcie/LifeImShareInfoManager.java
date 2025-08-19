package com.ss.android.ugc.aweme.poi.share.bulletservcie;

import X.C041T;
import X.C1002310c54;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS365S0300000_31;
import kotlin.jvm.internal.ALambdaS641S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LifeImShareInfoManager {
    public static final ConcurrentHashMap<CardType, ConcurrentHashMap<String, String>> LIZ = new ConcurrentHashMap<>();
    public static final LifeImShareInfoModel LIZIZ = new LifeImShareInfoModel();

    public static void LIZ(SharePackage sharePackage, String str) {
        JSONObject jSONObject;
        if (str.length() == 0) {
            return;
        }
        try {
            String string = sharePackage.getExtras().getString("im_extra");
            if (C041T.LIZ(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("msgContent", new JSONObject(str));
            sharePackage.getExtras().putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            sharePackage.getExtras().putBoolean("data_ready", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.bul5.lif16", "bubulmscon2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    public static void LIZIZ(CardType cardType, SharePackage sharePackage, String sessionId, String id, HashMap map) {
        String str;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (id.length() == 0) {
            return;
        }
        try {
            String string = sharePackage.getExtras().getString("im_extra");
            if (C041T.LIZ(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("msgType", 110);
            jSONObject.put("life_share_id", id);
            jSONObject.put("life_share_session_id", sessionId);
            jSONObject.put("life_share_card_type", cardType.name());
            jSONObject.put("life_track_params", String.valueOf(map));
            sharePackage.getExtras().putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            sharePackage.getExtras().putBoolean("data_ready", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.bul5.lif16", "inbulcar", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        ConcurrentHashMap<String, String> concurrentHashMap = LIZ.get(cardType);
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(sessionId) || (str = concurrentHashMap.get(sessionId)) == null) {
            str = "";
        }
        if (str.length() > 0) {
            LIZ(sharePackage, str);
            return;
        }
        LifeImShareInfoModel lifeImShareInfoModel = LIZIZ;
        ALambdaS641S0200000_31 aLambdaS641S0200000_31 = new ALambdaS641S0200000_31(cardType, sharePackage, 3);
        lifeImShareInfoModel.getClass();
        LifeImShareInfoModel.LIZ(cardType, sessionId, id, map, aLambdaS641S0200000_31);
    }

    public static void LIZJ(CardType cardType, String sessionId, String id, HashMap map, SharePackage sharePackage, Function1 onDataReady) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        if (id.length() != 0 && sessionId.length() != 0) {
            int value = cardType.getValue();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg_type", value);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("poi_bullet_message_retry_failure", mapBuilder);
            LifeImShareInfoModel lifeImShareInfoModel = LIZIZ;
            ALambdaS365S0300000_31 aLambdaS365S0300000_31 = new ALambdaS365S0300000_31(cardType, (CardType) sharePackage, (SharePackage) onDataReady, (Function1<? super SharePackage, Unit>) 2);
            lifeImShareInfoModel.getClass();
            LifeImShareInfoModel.LIZ(cardType, sessionId, id, map, aLambdaS365S0300000_31);
        }
    }
}
