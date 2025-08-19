package com.bytedance.ug.sdk.luckycat.impl.route;

import X.C1155590g4I;
import X.C1155660g4P;
import X.C1155750g4Y;
import X.C1155770g4a;
import X.C1155780g4b;
import X.C1156380g5Z;
import X.C1160410gC4;
import X.HandlerC1150100fvR;
import X.InterfaceC1150110fvS;
import android.net.Uri;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.route.LuckyRoute;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class SchemaProxyPendingManager implements InterfaceC1150110fvS {
    public static final /* synthetic */ KProperty[] a;
    public static final Lazy b;
    public static long c;
    public static final HandlerC1150100fvR d;
    public static C1155750g4Y e;
    public static final SchemaProxyPendingManager f;

    public static C1155770g4a LIZ() {
        Lazy lazy = b;
        KProperty[] kPropertyArr = a;
        return (C1155770g4a) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SchemaProxyPendingManager.class), "mSchemaProxyPendingConfig", "getMSchemaProxyPendingConfig()Lcom/bytedance/ug/sdk/luckycat/impl/route/SchemaProxyPendingSettingsConfig;");
        Reflection.property1(propertyReference1Impl);
        a = new KProperty[]{propertyReference1Impl};
        SchemaProxyPendingManager schemaProxyPendingManager = new SchemaProxyPendingManager();
        f = schemaProxyPendingManager;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(131));
        c = -1L;
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), schemaProxyPendingManager);
        QmiHandler.setName2(handlerC1150100fvR, "SchemaProxyPendingManager_<clinit>_mHandler");
        d = handlerC1150100fvR;
    }

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1) {
            Object obj = message.obj;
            if (!(obj instanceof C1155780g4b)) {
                obj = null;
            }
            C1155780g4b c1155780g4b = (C1155780g4b) obj;
            ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
            if (iLuckyDogService != null) {
                iLuckyDogService.LJJLIIIJL("SchemaProxyPendingManager.handlePendingSchemaProxyTimeOut");
            }
            if (c1155780g4b == null) {
                C1160410gC4.LIZJ("SchemaProxyPendingManager", "pending schema is null");
                return;
            }
            LIZJ(c1155780g4b.LIZLLL, "timeout", false);
            IOpenSchemaCallback iOpenSchemaCallback = c1155780g4b.LIZ;
            if (iOpenSchemaCallback != null) {
                iOpenSchemaCallback.onFail("pending time out");
            }
            C1155660g4P.LJFF = null;
            c1155780g4b.LIZJ = true;
            c1155780g4b.LIZIZ = null;
            c1155780g4b.LIZ = null;
            C1160410gC4.LIZJ("SchemaProxyPendingManager", "pending schema is timeout");
        }
    }

    public static void LIZIZ(C1155780g4b c1155780g4b, SchemaProxyPendingReason schemaProxyPendingReason) {
        C1160410gC4.LIZJ("SchemaProxyPendingManager", "handPendingProxySchema begin");
        c1155780g4b.getClass();
        if (System.currentTimeMillis() - c1155780g4b.LJFF <= c1155780g4b.LJ && !c1155780g4b.LIZJ) {
            C1155590g4I c1155590g4I = new C1155590g4I(c1155780g4b.LIZ);
            Uri.Builder builderBuildUpon = Uri.parse(c1155780g4b.LIZLLL).buildUpon();
            builderBuildUpon.appendQueryParameter("schema_pending_reason", schemaProxyPendingReason.getReason());
            LuckyRouteRequest.Builder builder = new LuckyRouteRequest.Builder(c1155780g4b.LIZIZ, builderBuildUpon.build().toString());
            builder.setRouteRequestCallback(c1155590g4I);
            LuckyRouteRequest luckyRouteRequestBuild = builder.build();
            c1155590g4I.LIZIZ = luckyRouteRequestBuild;
            c1155780g4b.LIZJ = true;
            c1155780g4b.LIZIZ = null;
            c1155780g4b.LIZ = null;
            boolean zHandle = LuckyRoute.handle(luckyRouteRequestBuild);
            if (schemaProxyPendingReason == SchemaProxyPendingReason.STATIC_SETTINGS_UPDATE) {
                if (zHandle) {
                    LIZJ(c1155780g4b.LIZLLL, "", true);
                    return;
                } else {
                    LIZJ(c1155780g4b.LIZLLL, "no_valid_value", false);
                    return;
                }
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("proxy pending schema invalid, pendingSchema: ");
        sb.append(c1155780g4b.LIZLLL);
        sb.append(" pendingMs: ");
        sb.append(c1155780g4b.LJ);
        C1160410gC4.LIZJ("SchemaProxyPendingManager", StringBuilderCache.release(sb));
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJLIIIJL("SchemaProxyPendingManager.handPendingProxySchema");
        }
    }

    public static void LIZJ(String str, String str2, boolean z) {
        int i;
        try {
            C1160410gC4.LIZJ("SchemaProxyPendingManager", "reportLuckycatRouteUpdateSettingsEvent");
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("result", i);
            jSONObject.put("url", str);
            jSONObject.put("failReason", str2);
            C1156380g5Z.onAppLogEvent("luckycat_route_update_settings_event", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.rou.SchemaProxyPendingManager", "reportLuckycatRouteUpdateSettingsEvent", "java/lang/Throwable", ProfileManager.VERSION);
            C1160410gC4.LIZJ("SchemaProxyPendingManager", th.getMessage());
        }
    }
}
