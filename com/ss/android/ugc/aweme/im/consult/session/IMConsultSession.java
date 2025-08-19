package com.ss.android.ugc.aweme.im.consult.session;

import X.AbstractC1859050yMu;
import X.C0FF8;
import X.C0FXG;
import X.C0LKR;
import X.C1723450uqC;
import X.C1725960uuF;
import X.C1754270vdu;
import X.C1866560yZ1;
import X.C1866710yZG;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS308S0300000_34;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class IMConsultSession extends IMBaseSession {
    public static final /* synthetic */ int F = 0;

    @SerializedName("sp_sec_uid")
    public String A;

    @SerializedName("is_stick_top")
    public boolean B;
    public transient boolean C;

    @SerializedName("log_map")
    public HashMap<String, String> D;

    @SerializedName("from_sec_uid")
    public String w;

    @SerializedName("from_uid")
    public String x;

    @SerializedName("sp_uid")
    public String z;

    @SerializedName("consult_role")
    public int y = -1;
    public transient int E = -1;

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 46;
    }

    @Override // X.AbstractC1859050yMu
    public final boolean LJJIJIL() {
        return true;
    }

    public final int LJJLIL() {
        return this.y;
    }

    public final String LJJLJ() {
        return this.w;
    }

    public final String LJJLJLI() {
        return this.x;
    }

    public final String LJJLL() {
        return this.A;
    }

    public final String LJJZ() {
        return this.z;
    }

    public final boolean LJJZZI() {
        return this.B;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: com.ss.android.ugc.aweme.im.consult.session.IMConsultSession$createAction$1
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                if (!(abstractC1859050yMu instanceof IMConsultSession)) {
                    return;
                }
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    C0FXG.LJFF(new ALambdaS308S0300000_34(jSONObject, abstractC1859050yMu, this.LIZ, 23));
                    if (map != null) {
                        C0FXG.LJFF(new ALambdaS531S0200000_6(jSONObject, (JSONObject) map, (Map<String, String>) 59));
                    }
                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeConsult.getIntValue());
                    IMConsultSession iMConsultSession = (IMConsultSession) abstractC1859050yMu;
                    c0lkr.LIZLLL = iMConsultSession.v;
                    c0lkr.LJFF = iMConsultSession.LJJZ();
                    if (map != null) {
                        String str = map.get("enter_method");
                        if (str == null) {
                            str = "";
                        }
                        c0lkr.LJII = str;
                    }
                    IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                    IMConsultSession iMConsultSession2 = this.LIZ;
                    businessExtra.setConsultRole(iMConsultSession.LJJLIL());
                    businessExtra.setNeedHalfScreen(iMConsultSession2.C);
                    businessExtra.setHalfScreenHeightPx(iMConsultSession2.E);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    businessExtra.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    c0lkr.LJIIIIZZ = businessExtra;
                    iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), AFLambdaS365S0000000_12.get$arr$(374));
                    return;
                }
                IMConsultSession iMConsultSession3 = this.LIZ;
                Intrinsics.checkNotNull(context);
                iMConsultSession3.LJLJI(context, (IMConsultSession) abstractC1859050yMu);
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final String LJIIIZ() {
        C0FF8 c0ff8 = new C0FF8();
        String str = this.x;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = this.w;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "IMConsultSession-getFromUser-callback";
        String strLIZ = C1725960uuF.LIZ(this.y, IMUserRepository.LJJ(userRequestParam2));
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    public final void LJJZZIII(int i) {
        this.y = i;
    }

    public final void LJL(String str) {
        this.w = str;
    }

    public final void LJLI(String str) {
        this.x = str;
    }

    public final void LJLIIIL(HashMap<String, String> map) {
        this.D = map;
    }

    public final void LJLIIL(String str) {
        this.A = str;
    }

    public final void LJLIL(String str) {
        this.z = str;
    }

    public final void LJLILLLLZI(boolean z) {
        this.B = z;
    }

    public static void LJJLIIJ(IMConsultSession iMConsultSession) {
        String str;
        String str2 = iMConsultSession.v;
        if (str2 != null) {
            C1723450uqC.LIZ().LJ(str2, null);
        }
        HashMap<String, String> map = iMConsultSession.D;
        if (map != null) {
            map.put("action_type", "click");
            if (iMConsultSession.LJJIJIIJIL()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_not_disturb", str);
            map.put("message_num", String.valueOf(iMConsultSession.LJJII()));
            String str3 = iMConsultSession.z;
            if (str3 == null) {
                str3 = "";
            }
            map.put("from_user_id", str3);
            C1866710yZG.LJFF("livesdk_im_dialog_clear", map);
        }
    }

    public final void LJLJI(Context context, IMConsultSession iMConsultSession) {
        int i;
        int i2;
        C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
        if (iMConsultSession.B) {
            i = R.drawable.__res_0x7f08285a;
            i2 = R.string.__res_0x7f113bf7;
        } else {
            i = R.drawable.__res_0x7f082858;
            i2 = R.string.__res_0x7f114b3a;
        }
        String string = context.getString(i2);
        ALambdaS308S0300000_34 aLambdaS308S0300000_34 = new ALambdaS308S0300000_34(this, context, iMConsultSession, 24);
        c1866560yZ1.getClass();
        C1866560yZ1.LIZ(i, string, false, aLambdaS308S0300000_34);
        C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context.getString(R.string.__res_0x7f113e57), true, new ALambdaS559S0200000_34(this, iMConsultSession, 66));
        C1866560yZ1.LJI(ActivityStack.getTopActivity());
    }
}
