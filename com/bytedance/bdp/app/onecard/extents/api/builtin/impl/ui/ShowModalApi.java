package com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui;

import X.C1517130pTQ;
import X.C1809540x53;
import X.C1C36;
import X.C1C39;
import X.InterfaceC1809530x52;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS61S0500000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShowModalApi extends C1C39 {
    @Override // X.C1C39
    public final String LIZ(String str) {
        return "async";
    }

    public ShowModalApi(C1C36 c1c36) {
        super(CollectionsKt__CollectionsJVMKt.listOf("showModal"), c1c36);
    }

    @Override // X.C1C39
    public final void LIZJ(Map<String, ? extends Object> map, InterfaceC1809530x52 interfaceC1809530x52) throws JSONException {
        BaseOperateResult baseOperateResultCreateInternalError;
        JSONObject jSONObject = new JSONObject();
        C1517130pTQ c1517130pTQ = new C1517130pTQ(map);
        String strLIZLLL = c1517130pTQ.LIZLLL(MiPushMessage.KEY_TITLE);
        String strLIZLLL2 = c1517130pTQ.LIZLLL(MiPushMessage.KEY_CONTENT);
        if (TextUtils.isEmpty(strLIZLLL2) && TextUtils.isEmpty(strLIZLLL)) {
            C1C39.LIZIZ(20000, "showModal", "Title and content can't be both empty.", jSONObject);
            if (interfaceC1809530x52 != null) {
                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return;
            }
            return;
        }
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(params ?: map…ring, Any?>()).toString()");
        builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        builder.setTitle(strLIZLLL);
        builder.setContent(strLIZLLL2);
        builder.showCancel(c1517130pTQ.LIZJ("showCancel", true));
        builder.cancelable(true);
        builder.setCancelText(c1517130pTQ.LIZLLL("cancelText"));
        builder.setCancelColor(c1517130pTQ.LIZLLL("cancelColor"));
        builder.setConfirmText(c1517130pTQ.LIZLLL("confirmText"));
        builder.setConfirmColor(c1517130pTQ.LIZLLL("confirmColor"));
        BdpModalConfig bdpModalConfigBuild = builder.build();
        Activity activity = ((C1809540x53) this.LIZIZ.LIZIZ(C1809540x53.class)).LIZ;
        if (activity != null) {
            BdpPool.runOnMain(new ALambdaS61S0500000_35(this, activity, bdpModalConfigBuild, jSONObject, interfaceC1809530x52, 1));
            baseOperateResultCreateInternalError = BaseOperateResult.Companion.createOK();
        } else {
            baseOperateResultCreateInternalError = BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity");
        }
        if (!baseOperateResultCreateInternalError.isSuccess()) {
            C1C39.LIZIZ(0, "showModal", baseOperateResultCreateInternalError.getErrMsg(), jSONObject);
            if (interfaceC1809530x52 != null) {
                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }
}
