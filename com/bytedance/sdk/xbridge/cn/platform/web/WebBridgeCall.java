package com.bytedance.sdk.xbridge.cn.platform.web;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.auth.bean.TokenAuthMode;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebBridgeCall extends BaseBridgeCall<JSONObject> {
    public final JSONObject LJJIJL;
    public final String LJJIJLIJ;
    public final PlatformType LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public int LJJJJ;
    public Boolean LJJJJI;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final JSONObject LIZ() {
        return this.LJJIJL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final PlatformType LIZJ() {
        return this.LJJIL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final String LIZLLL() {
        return this.LJJIJLIJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final JSONObject getParams() {
        return this.LJJIJL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebBridgeCall(String methodName, JSONObject params, String url) {
        super(methodName);
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LJJIJL = params;
        this.LJJIJLIJ = url;
        int iOptInt = 0;
        try {
            iOptInt = params.optInt("bigIntStrategy", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pla.web.WebBridgeCall", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LJJIIZ = iOptInt;
        this.LJJIL = PlatformType.WEB;
        this.LJJIZ = "";
        this.LJJJ = "";
        this.LJJJI = "";
        this.LJJJIL = "";
        this.LJJJJ = TokenAuthMode.UNSET.getCode();
    }
}
