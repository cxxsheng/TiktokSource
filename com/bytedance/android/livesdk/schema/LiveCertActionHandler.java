package com.bytedance.android.livesdk.schema;

import X.C1417200msF;
import X.InterfaceC1416530mrA;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.LiveCertModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveCertActionHandler implements IBaseSchemaHandler<LiveCertModel> {
    public static final C1417200msF Companion = new Object() { // from class: X.0msF
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return TextUtils.equals(host, "webcast_live_cert");
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, final LiveCertModel liveCertModel) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        if (liveCertModel != null) {
            HashMap<String, String> map = new HashMap<>();
            String identity_code = liveCertModel.getIdentity_code();
            if (identity_code != null) {
                map.put("identity_code", identity_code);
            }
            String identity_name = liveCertModel.getIdentity_name();
            if (identity_name != null) {
                map.put("identity_name", identity_name);
            }
            HashMap<String, String> map2 = new HashMap<>();
            String scene = liveCertModel.getScene();
            if (scene != null) {
                map2.put(Scene.SCENE_SERVICE, scene);
            }
            String flow = liveCertModel.getFlow();
            if (flow != null) {
                map2.put("flow", flow);
            }
            String ticket = liveCertModel.getTicket();
            if (ticket != null) {
                map2.put("ticket", ticket);
            }
            String cert_app_id = liveCertModel.getCert_app_id();
            if (cert_app_id != null) {
                map2.put("cert_app_id", cert_app_id);
            }
            JSONObject jSONObject = new JSONObject();
            String extra_params = liveCertModel.getExtra_params();
            if (extra_params != null) {
                try {
                    jSONObject = new JSONObject(extra_params);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.liv388", "h", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveCertActionHandler， extra_params error ");
                    sb.append(e);
                    ALogger.e("[LiveVerifyFullTracer]", StringBuilderCache.release(sb));
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LiveCertActionHandler， scene = ");
            sb2.append(liveCertModel.getScene());
            sb2.append(", flow = ");
            sb2.append(liveCertModel.getFlow());
            sb2.append(", face_only = ");
            sb2.append(liveCertModel.getFace_only());
            sb2.append(',');
            ALogger.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb2));
            IHostVerify iHostVerify = (IHostVerify) ServiceManager.LJIIJ(IHostVerify.class);
            if (liveCertModel.getFace_only() == 1) {
                z = true;
            }
            iHostVerify.doFaceLive(context, map, map2, jSONObject, z, new InterfaceC1416530mrA() { // from class: X.0msE
                @Override // X.InterfaceC1416530mrA
                public final void LIZ(C1417240msJ c1417240msJ) {
                    LiveCertModel liveCertModel2 = liveCertModel;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("LiveCertActionHandler， errorCode = ");
                    sb3.append(c1417240msJ.LIZIZ);
                    sb3.append(", scene = ");
                    sb3.append(liveCertModel2.getScene());
                    sb3.append(", flow = ");
                    sb3.append(liveCertModel2.getFlow());
                    sb3.append(", face_only = ");
                    sb3.append(liveCertModel2.getFace_only());
                    ALogger.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb3));
                    if (c1417240msJ.LIZ != null) {
                        RxBus rxBusLIZJ = RxBus.LIZJ();
                        int i = c1417240msJ.LIZIZ;
                        String str = c1417240msJ.LIZJ;
                        String str2 = c1417240msJ.LIZLLL;
                        JSONObject jSONObject2 = c1417240msJ.LJ;
                        C1417220msH c1417220msH = c1417240msJ.LIZ;
                        Intrinsics.checkNotNull(c1417220msH);
                        int i2 = c1417220msH.LIZ;
                        C1417220msH c1417220msH2 = c1417240msJ.LIZ;
                        Intrinsics.checkNotNull(c1417220msH2);
                        int i3 = c1417220msH2.LIZIZ;
                        C1417220msH c1417220msH3 = c1417240msJ.LIZ;
                        Intrinsics.checkNotNull(c1417220msH3);
                        rxBusLIZJ.LIZ(new C1417230msI(i, str, str2, jSONObject2, new C1417210msG(i2, i3, c1417220msH3.LIZJ), liveCertModel2.getScene(), liveCertModel2.getUniqueId()));
                        return;
                    }
                    RxBus.LIZJ().LIZ(new C1417230msI(c1417240msJ.LIZIZ, c1417240msJ.LIZJ, c1417240msJ.LIZLLL, c1417240msJ.LJ, null, liveCertModel2.getScene(), liveCertModel2.getUniqueId()));
                }
            });
        }
        return true;
    }
}
