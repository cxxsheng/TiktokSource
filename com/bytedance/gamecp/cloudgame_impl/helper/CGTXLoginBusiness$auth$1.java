package com.bytedance.gamecp.cloudgame_impl.helper;

import X.C124M;
import X.C124W;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.InterfaceC197421125w;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.gamecp.cloudgame_impl.track.TraceTxLoginStepEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes35.dex */
public final class CGTXLoginBusiness$auth$1 extends Lambda implements Function3<Integer, String, Map<String, String>, Unit> {
    public final /* synthetic */ Function0<Unit> $authFail;
    public final /* synthetic */ Function0<Unit> $authSuc;
    public final /* synthetic */ boolean $fromAutoLogin;
    public final /* synthetic */ CGTXLoginBusiness this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CGTXLoginBusiness$auth$1(CGTXLoginBusiness cGTXLoginBusiness, Function0<Unit> function0, Function0<Unit> function02, boolean z) {
        super(3);
        this.this$0 = cGTXLoginBusiness;
        this.$authSuc = function0;
        this.$authFail = function02;
        this.$fromAutoLogin = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Map<String, String> map) {
        C124W c124wLIZJ;
        C124W c124wLIZJ2;
        InterfaceC197421125w interfaceC197421125w;
        int iIntValue = num.intValue();
        String errMsg = str;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("autoLogin auth ");
        sb.append(iIntValue);
        sb.append(' ');
        sb.append(errMsg);
        C197347123a.LIZLLL("CGTXLoginBusiness", StringBuilderCache.release(sb));
        C124M c124mLIZJ = C197348123b.LIZJ(this.this$0.a.LJJII);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("douyin_real_name_result", MapsKt__MapsKt.mutableMapOf(new Pair("result", String.valueOf(iIntValue))), errMsg, Integer.valueOf(iIntValue));
        }
        if (iIntValue == 0) {
            this.$authSuc.invoke();
        } else {
            Function0<Unit> function0 = this.$authFail;
            if (function0 != null) {
                function0.invoke();
            }
            if (iIntValue == -7 && (interfaceC197421125w = this.this$0.a.LIZ) != null) {
                interfaceC197421125w.LJJIIZ(new CloudGameCloseReason(CloudGameCloseStatus.SUCCESS.getStatus(), "reject authorization", "", false, true));
            }
            String str2 = "outer";
            if (!this.$fromAutoLogin) {
                InterfaceC197421125w interfaceC197421125w2 = this.this$0.a.LIZ;
                if (interfaceC197421125w2 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                    Pair[] pairArr = new Pair[3];
                    LoginFailErrorType loginFailErrorType = LoginFailErrorType.GP_AUTH_FAIL;
                    pairArr[0] = TuplesKt.to("error_code", String.valueOf(loginFailErrorType.getErrorCode()));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(loginFailErrorType.getErrorMsg());
                    sb2.append("code :");
                    sb2.append(iIntValue);
                    sb2.append(" msg ");
                    sb2.append(errMsg);
                    sb2.append(' ');
                    pairArr[1] = TuplesKt.to("error_msg", StringBuilderCache.release(sb2));
                    if (!this.this$0.h) {
                        str2 = "inner";
                    }
                    pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
                    c124wLIZJ2.LJL("dygame_tech_cg_txlogin_auth_fail", MapsKt__MapsKt.mutableMapOf(pairArr));
                }
            } else {
                InterfaceC197421125w interfaceC197421125w3 = this.this$0.a.LIZ;
                if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                    Pair[] pairArr2 = new Pair[4];
                    TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.GP_AUTH_FAIL;
                    pairArr2[0] = TuplesKt.to("event_type", String.valueOf(traceTxLoginStepEvent.getEventType()));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(traceTxLoginStepEvent.getDesc());
                    sb3.append("code :");
                    sb3.append(iIntValue);
                    sb3.append(" msg ");
                    sb3.append(errMsg);
                    sb3.append(' ');
                    pairArr2[1] = TuplesKt.to("msg", StringBuilderCache.release(sb3));
                    pairArr2[2] = TuplesKt.to("error_code", String.valueOf(iIntValue));
                    if (!this.this$0.h) {
                        str2 = "inner";
                    }
                    pairArr2[3] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
                    c124wLIZJ.LJL("dygame_tech_cg_txlogin_event", MapsKt__MapsKt.mutableMapOf(pairArr2));
                }
            }
        }
        return Unit.INSTANCE;
    }
}
