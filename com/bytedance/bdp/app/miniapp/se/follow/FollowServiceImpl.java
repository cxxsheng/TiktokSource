package com.bytedance.bdp.app.miniapp.se.follow;

import X.C475660IeH;
import X.C476180If7;
import X.C488130IyO;
import X.InterfaceC488110IyM;
import X.InterfaceC488350Iyk;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.FollowService;
import com.bytedance.bdp.app.miniapp.se.follow.MicroGameFollowDialog;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.Event;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FollowServiceImpl extends FollowService {
    public final int ERROR_CODE_NETWORK_ERROR;
    public final int ERROR_CODE_NONETWORK;
    public final String a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.FollowService
    public Chain<NetResult<Boolean>> checkFollowState() {
        return new C476180If7(getAppContext()).requestState().map(new ALambdaS948S0100000_11(this, 166));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ERROR_CODE_NETWORK_ERROR = 2;
        this.ERROR_CODE_NONETWORK = 3;
        this.a = "CheckFollowState";
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0IyN] */
    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.FollowService
    public void followOfficialAccount(final InterfaceC488110IyM followOfficialAccountListener) {
        Intrinsics.checkNotNullParameter(followOfficialAccountListener, "followOfficialAccountListener");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.a, "ApiFollowOfficialAccount");
        }
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            followOfficialAccountListener.LIZ();
            return;
        }
        final C488130IyO c488130IyO = new C488130IyO(new InterfaceC488350Iyk() { // from class: X.0IyN
            @Override // X.InterfaceC488350Iyk
            public final void callBackResult(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (i == 0) {
                    followOfficialAccountListener.onSuccess(i, errMsg);
                } else {
                    followOfficialAccountListener.followOfficialAccountFail(errMsg, i);
                }
            }
        });
        final BdpAppContext appContext = getAppContext();
        if (!NetUtil.isNetworkAvailable(currentActivity)) {
            c488130IyO.LIZ(3, "no network");
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnMain();
        Chain chainJoin = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.0Iyb
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                C488130IyO c488130IyO2 = c488130IyO;
                c488130IyO2.LIZ = true;
                flow.put("dialogKey", c488130IyO2.LIZIZ(currentActivity, ResUtils.getString(R.string.__res_0x7f115ae0)));
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall<Object, NetResult<C475660IeH>>() { // from class: X.0If8
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<NetResult<C475660IeH>> call(Object obj, Flow flow) {
                return new C476180If7(appContext).requestMediaGet();
            }
        });
        chainJoin.runOnMain();
        Chain map = chainJoin.map(new ICnCall<NetResult<C475660IeH>, NetResult<C475660IeH>>() { // from class: X.0IyP
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final NetResult<C475660IeH> call(NetResult<C475660IeH> netResult, Flow flow) {
                c488130IyO.LIZ = false;
                Dialog dialog = (Dialog) flow.get("dialogKey");
                if (dialog != null && dialog.isShowing()) {
                    BdpPool.postMain(new RunnableC488310Iyg(dialog));
                }
                return netResult;
            }
        });
        map.runOnIO();
        map.map(new ICnCall<NetResult<C475660IeH>, Object>() { // from class: X.0IyT
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<C475660IeH> netResult, Flow flow) {
                String strOptString;
                NetResult<C475660IeH> netResult2 = netResult;
                C475660IeH c475660IeH = netResult2.data;
                if (c475660IeH != null) {
                    JSONObject jSONObject = c475660IeH.LIZ;
                    final C488330Iyi c488330Iyi = new C488330Iyi();
                    c488330Iyi.LIZ = jSONObject.optString("avatar_url");
                    c488330Iyi.LIZIZ = jSONObject.optString("name");
                    c488330Iyi.LIZJ = jSONObject.optString(MiPushMessage.KEY_DESC);
                    jSONObject.optString("user_decoration");
                    String strOptString2 = jSONObject.optString("user_auth_info");
                    c488130IyO.getClass();
                    if (!TextUtils.isEmpty(strOptString2)) {
                        try {
                            strOptString = new JSONObject(strOptString2).optString("auth_type");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fo.fol40", "gaut1ty", "org/json/JSONException", ProfileManager.VERSION);
                            BdpLogger.e("FollowMethodImpl", "error", e);
                        }
                    } else {
                        strOptString = "";
                    }
                    c488330Iyi.LIZLLL = strOptString;
                    final C488130IyO c488130IyO2 = c488130IyO;
                    final BdpAppContext bdpAppContext = appContext;
                    final Activity activity = currentActivity;
                    c488130IyO2.getClass();
                    if (activity == null) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("FollowMethodImpl", "activity == null || callBack == null || userInfo == null");
                            return null;
                        }
                        return null;
                    }
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("FollowMethodImpl", "getCurrentFollowStateAndShowDialog");
                    }
                    Chain<NetResult<Boolean>> chainCheckFollowState = ((FollowService) bdpAppContext.getService(FollowService.class)).checkFollowState();
                    chainCheckFollowState.runOnMain();
                    chainCheckFollowState.map((ICnCall<NetResult<Boolean>, N>) new ICnCall<NetResult<Boolean>, Object>() { // from class: X.0IyS
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public final Object call(NetResult<Boolean> netResult3, Flow flow2) {
                            boolean zBooleanValue;
                            C488130IyO c488130IyO3 = c488130IyO2;
                            BdpAppContext bdpAppContext2 = bdpAppContext;
                            Activity activity2 = activity;
                            C488330Iyi c488330Iyi2 = c488330Iyi;
                            Boolean bool = netResult3.data;
                            if (bool == null) {
                                zBooleanValue = false;
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                            c488130IyO3.getClass();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(new MicroGameFollowDialog(activity2, bdpAppContext2, c488330Iyi2, zBooleanValue, new C488160IyR(c488130IyO3, bdpAppContext2, activity2)));
                            Event.builder("mp_follow_show", bdpAppContext2, null, null).flush();
                            return null;
                        }
                    }).start();
                    return null;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                int i = errorInfo.errCode;
                if (i == DefLocalErrorCode.netNotAvailableError.code) {
                    c488130IyO.LIZ(3, "no network");
                    return null;
                }
                if (i == DefLocalErrorCode.resultParseError.code) {
                    c488130IyO.LIZ(2, "response json parse error");
                    return null;
                }
                if (errorInfo.isServerErrCode) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("FollowMethodImpl", "getUserInfo error not 0");
                    }
                    C488130IyO c488130IyO3 = c488130IyO;
                    ErrorInfo errorInfo2 = netResult2.errInfo;
                    c488130IyO3.LIZ(errorInfo2.errCode + 20, errorInfo2.msg);
                    return null;
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("FollowMethodImpl", "getUserInfo response null");
                }
                c488130IyO.LIZ(2, "response null");
                return null;
            }
        }).start();
    }
}
