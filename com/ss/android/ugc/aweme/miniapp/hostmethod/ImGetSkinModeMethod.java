package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ImGetSkinModeMethod extends BdpHostMethod {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public ImGetSkinModeMethod() {
        super("aweme_getSkinMode");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, BdpHostMethodCallback callback) throws JSONException {
        String skinMode;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
        if (iMDepend != null) {
            skinMode = iMDepend.getSkinMode();
        } else {
            skinMode = null;
        }
        jSONObject.put("skin_mode", skinMode);
        callback.onResponse(buildOk(jSONObject));
    }
}
