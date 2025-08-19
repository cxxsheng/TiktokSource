package com.bytedance.android.ug.legacy.pitaya;

import X.C1104750ekI;
import X.C1104770ekK;
import X.C1108620eqX;
import X.C1109870esY;
import X.C1109880esZ;
import X.C200500jA;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.model.UGUndertakeBizInitDataListResponse;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DesktopGuidePitayaMessageHandler implements PTYMessageHandler {
    public final String businessName;
    public final String preloadGuideResource;
    public final String requestConfig;
    public final String showDesktopGuide;
    public final String tag;

    public DesktopGuidePitayaMessageHandler(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.businessName = businessName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopGuidePitayaMessageHandler_");
        sb.append(businessName);
        this.tag = StringBuilderCache.release(sb);
        this.showDesktopGuide = "show_desktop_guide";
        this.requestConfig = "request_config";
        this.preloadGuideResource = "preload_guide_resource";
    }

    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) throws JSONException {
        C1109880esZ c1109880esZ;
        long jLongValue;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            String str = this.tag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DesktopGuidePitayaMessageHandler has message is ");
            sb.append(message);
            ALog.i(str, StringBuilderCache.release(sb));
            c1109880esZ = (C1109880esZ) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message), C1109880esZ.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.pit.des18", "ome", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.tag;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMessage: ");
            sb2.append(e);
            ALog.e(str2, StringBuilderCache.release(sb2));
        }
        if (Intrinsics.areEqual(c1109880esZ.LIZ(), this.showDesktopGuide)) {
            C1109870esY c1109870esY = C1109870esY.LIZ;
            Intrinsics.checkNotNull(c1109880esZ);
            DesktopRequestData desktopRequestDataLIZ = C1109870esY.LIZ(message, c1109880esZ);
            if (!Intrinsics.areEqual(c1109880esZ.LJI(), ProfileManager.VERSION)) {
                JSONObject jSONObject = desktopRequestDataLIZ.LJI;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                String strLJ = c1109880esZ.LJ();
                if (strLJ == null) {
                    strLJ = "default_refuse";
                }
                jSONObject.put("pitaya_result", strLJ);
            }
            DesktopAppManager.INSTANCE.getClass();
            DesktopAppManager.LJIIZILJ(false, desktopRequestDataLIZ);
            return null;
        }
        if (Intrinsics.areEqual(c1109880esZ.LIZ(), this.requestConfig)) {
            C1108620eqX c1108620eqX = C1108620eqX.LIZ;
            UGUndertakeBizInitDataListResponse uGUndertakeBizInitDataListResponseLIZ = C1108620eqX.LIZ();
            if (uGUndertakeBizInitDataListResponseLIZ == null) {
                ALog.e(this.tag, "pitaya set config fail!,bizData is null");
                return null;
            }
            String strLIZJ = "{}";
            List<C1104770ekK> listLJJLIIIJLJLI = uGUndertakeBizInitDataListResponseLIZ.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                for (C1104770ekK c1104770ekK : listLJJLIIIJLJLI) {
                    if (Intrinsics.areEqual(this.businessName, c1104770ekK.LIZ())) {
                        C1104750ekI c1104750ekILIZJ = c1104770ekK.LIZJ();
                        if (c1104750ekILIZJ != null) {
                            strLIZJ = c1104750ekILIZJ.LIZJ();
                        } else {
                            strLIZJ = null;
                        }
                    }
                }
            }
            return FormatExtensionKtKt.toJSONObject(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ret", strLIZJ)));
        }
        if (Intrinsics.areEqual(c1109880esZ.LIZ(), this.preloadGuideResource)) {
            C1109870esY c1109870esY2 = C1109870esY.LIZ;
            Intrinsics.checkNotNull(c1109880esZ);
            DesktopRequestData desktopRequestDataLIZ2 = C1109870esY.LIZ(message, c1109880esZ);
            DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
            Long lLIZ = C200500jA.LIZ();
            if (lLIZ != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 1440;
            }
            Long lValueOf = Long.valueOf(jLongValue);
            desktopAppManager.getClass();
            DesktopAppManager.LJIILIIL(desktopRequestDataLIZ2, lValueOf, null, null);
            return null;
        }
        return null;
    }
}
