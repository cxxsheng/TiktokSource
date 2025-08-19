package kotlin.jvm.internal;

import X.C0NXS;
import X.C0NXV;
import X.C0NXW;
import X.C0OP7;
import X.C0OUI;
import X.C19871112iA;
import X.C622130OLo;
import X.C624480OUp;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFloatWindowDetail;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFloatWindowDetailExtraParams;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFloatWindowDetailResponse;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS2S4400000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S4400000_14 aLambdaS2S4400000_14, Object obj) throws JSONException {
        String strLIZJ;
        Integer numLIZ;
        String strLIZ;
        String str;
        ECFloatWindowDetailExtraParams eCFloatWindowDetailExtraParamsLIZIZ;
        String strLIZJ2;
        ECFloatWindowDetailResponse eCFloatWindowDetailResponse = (ECFloatWindowDetailResponse) obj;
        if (eCFloatWindowDetailResponse.statusCode == 0) {
            ECFloatWindowDetail eCFloatWindowDetailLIZ = eCFloatWindowDetailResponse.LIZ();
            C0OUI c0oui = C0OUI.LIZIZ;
            String strLIZJ3 = null;
            if (c0oui != null) {
                if (eCFloatWindowDetailLIZ != null) {
                    strLIZJ2 = eCFloatWindowDetailLIZ.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                c0oui.LIZ = strLIZJ2;
            }
            JSONObject jSONObject = new JSONObject();
            String str2 = aLambdaS2S4400000_14.s2;
            String str3 = aLambdaS2S4400000_14.s3;
            String str4 = aLambdaS2S4400000_14.s0;
            JSONObject jSONObject2 = (JSONObject) aLambdaS2S4400000_14.l6;
            String str5 = aLambdaS2S4400000_14.s1;
            ECRoomState eCRoomState = (ECRoomState) aLambdaS2S4400000_14.l5;
            jSONObject.put("taskEnterFrom", str2);
            jSONObject.put("taskType", str3);
            if (eCFloatWindowDetailLIZ != null) {
                strLIZJ = eCFloatWindowDetailLIZ.LIZJ();
            } else {
                strLIZJ = null;
            }
            jSONObject.put("uniqueID", strLIZJ);
            JSONObject jSONObject3 = new JSONObject();
            if (eCFloatWindowDetailLIZ != null) {
                numLIZ = eCFloatWindowDetailLIZ.LIZ();
            } else {
                numLIZ = null;
            }
            jSONObject3.put("duration", numLIZ);
            if (eCFloatWindowDetailLIZ != null && (eCFloatWindowDetailExtraParamsLIZIZ = eCFloatWindowDetailLIZ.LIZIZ()) != null) {
                strLIZ = eCFloatWindowDetailExtraParamsLIZIZ.LIZ();
            } else {
                strLIZ = null;
            }
            jSONObject3.put("successMsg", strLIZ);
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("room_id", str5);
            jSONObject4.put("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
            jSONObject4.put("enter_method", C622130OLo.LJIIJJI("enter_method"));
            jSONObject4.put("enter_from", "live");
            jSONObject4.put("enter_from_merge", C622130OLo.LJFF());
            if (C624480OUp.LIZ(eCRoomState)) {
                str = "click";
            } else {
                str = "draw";
            }
            jSONObject4.put("action_type", str);
            jSONObject.put("logExtra", jSONObject4);
            if (eCFloatWindowDetailLIZ != null) {
                strLIZJ3 = eCFloatWindowDetailLIZ.LIZJ();
            }
            jSONObject.put("uniqueID", strLIZJ3);
            jSONObject.put("extra_params", str4);
            jSONObject.put("taskRequestParams", jSONObject2);
            try {
                jSONObject.put("data", FastJSONObject.anyToJSONObject(C19871112iA.LIZIZ, eCFloatWindowDetailLIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ExtraController$loadFloatWindowTask$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ECMegaUrlDataUtils.INSTANCE.setMegaObjectById("live_ecom_task", jSONObject);
            ((ExtraController) aLambdaS2S4400000_14.l7).f = true;
        } else {
            Context context = (Context) aLambdaS2S4400000_14.l4;
            C0OP7.LJIILLIIL(context, PluginResourcesKt.string(context, R.string.__res_0x7f11287f));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS2S4400000_14 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S4400000_14.invoke$1(kotlin.jvm.internal.ALambdaS2S4400000_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S4400000_14(ExtraController extraController, Context context, String str, String str2, String str3, JSONObject jSONObject, String str4, ECRoomState eCRoomState, int i) {
        super(1);
        this.$t = i;
        this.l7 = extraController;
        this.l4 = context;
        this.s2 = str;
        this.s3 = str2;
        this.s0 = str3;
        this.l6 = jSONObject;
        this.s1 = str4;
        this.l5 = eCRoomState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S4400000_14(C0NXS c0nxs, String str, String str2, C0NXV c0nxv, C0NXV c0nxv2, C0NXW c0nxw, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.l7 = c0nxs;
        this.s2 = str;
        this.s0 = str2;
        this.l6 = c0nxv;
        this.l4 = c0nxv2;
        this.l5 = c0nxw;
        this.s3 = str3;
        this.s1 = str4;
    }
}
