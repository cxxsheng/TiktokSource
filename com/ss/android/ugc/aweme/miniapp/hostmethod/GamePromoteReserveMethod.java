package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameOrderResultCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class GamePromoteReserveMethod extends BdpIpcHostMethod {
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

    public GamePromoteReserveMethod() {
        super("game_promote_reserve");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
    public static String LIZ(GamePromoteReserveMethod gamePromoteReserveMethod, String str) {
        gamePromoteReserveMethod.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_reason", str);
            jSONObject.put("error_toast", "");
            ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.hos4.gam171", "getErrorInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return (String) objectRef.element;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
    public final void callAsync(JSONObject params, final BdpHostMethodCallback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            if (hostApplication == null) {
                callback.onResponse(buildFail(LIZ(this, "context is null")));
                return;
            }
            String strOptString = params.optString("game_id");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() == 0) {
                callback.onResponse(buildFail(LIZ(this, "game id is null")));
                return;
            }
            String strOptString2 = params.optString("game_name");
            String strOptString3 = params.optString("traffic_source");
            params.put("called_from_jsb", true);
            IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
            if (iHostGameCP != null) {
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(strOptString3);
                iHostGameCP.orderGame(hostApplication, strOptString, strOptString2, strOptString3, params, new IGameOrderResultCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.GamePromoteReserveMethod.callAsync.1
                    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameOrderResultCallback
                    public final void onFail(String errorInfo) {
                        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                        callback.onResponse(this.buildFail(errorInfo));
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameOrderResultCallback
                    public final void onSuccess(JSONObject jSONObject) {
                        BdpHostMethodCallback bdpHostMethodCallback = callback;
                        GamePromoteReserveMethod gamePromoteReserveMethod = this;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        bdpHostMethodCallback.onResponse(gamePromoteReserveMethod.buildOk(jSONObject));
                    }
                });
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.hos4.gam171", "calas", "org/json/JSONException", ProfileManager.VERSION);
            callback.onResponse(buildFail(LIZ(this, "client crash")));
        }
    }
}
