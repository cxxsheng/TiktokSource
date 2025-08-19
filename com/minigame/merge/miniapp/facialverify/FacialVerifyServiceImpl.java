package com.minigame.merge.miniapp.facialverify;

import X.C1803970ww4;
import X.C483820IrR;
import android.app.Activity;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.AiLabParams;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyError;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.OnGetFacialVerifyTicketListener;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialGetTicketModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialGetTicketObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.FacialGetTicketParams;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class FacialVerifyServiceImpl extends FacialVerifyService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacialVerifyServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService
    public void startFacialRecognitionVerify(String name, String idCardNumber, FacialVerifyService.ResultCallback callback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(idCardNumber, "idCardNumber");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContext appContext = getAppContext();
        final C1803970ww4 c1803970ww4 = new C1803970ww4(appContext);
        c1803970ww4.LIZJ = name;
        c1803970ww4.LIZLLL = idCardNumber;
        c1803970ww4.LJ = callback;
        if (!NetUtil.isNetworkAvailable(appContext.getApplicationContext())) {
            c1803970ww4.onGetTicketFail(2100, "network not available");
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnCPU();
        chainCreate.onLifecycleOnlyDestroy(c1803970ww4.LIZ);
        chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, FacialGetTicketParams>() { // from class: X.0ww9
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final FacialGetTicketParams call(Object obj, Flow flow) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                TTCode code = TTCodeHolder.getCode(c1803970ww4.LIZ.getApplicationContext());
                String str = code.i;
                String str2 = code.v;
                String strAESEncrypt = SafetyUtil.AESEncrypt(str, str2, c1803970ww4.LIZJ);
                String strAESEncrypt2 = SafetyUtil.AESEncrypt(str, str2, c1803970ww4.LIZLLL);
                if (strAESEncrypt == null) {
                    strAESEncrypt = "";
                }
                if (strAESEncrypt2 == null) {
                    strAESEncrypt2 = "";
                }
                return new FacialGetTicketParams(new FacialGetTicketObj(strAESEncrypt, strAESEncrypt2));
            }
        }).join((IJoinCall<N, N>) new IJoinCall<FacialGetTicketParams, NetResult<FacialGetTicketModel>>() { // from class: X.0ww8
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<NetResult<FacialGetTicketModel>> call(FacialGetTicketParams facialGetTicketParams, Flow flow) {
                return requestFacialGetTicket(facialGetTicketParams);
            }
        }).map(new ICnCall<NetResult<FacialGetTicketModel>, Object>() { // from class: X.0ww7
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<FacialGetTicketModel> netResult, Flow flow) {
                NetResult<FacialGetTicketModel> netResult2 = netResult;
                FacialGetTicketModel facialGetTicketModel = netResult2.data;
                if (facialGetTicketModel == null) {
                    ErrorInfo errorInfo = netResult2.errInfo;
                    if (errorInfo.isServerErrCode) {
                        OnGetFacialVerifyTicketListener onGetFacialVerifyTicketListener = c1803970ww4;
                        if (onGetFacialVerifyTicketListener != null) {
                            onGetFacialVerifyTicketListener.onGetTicketFail(FacialVerifyError.wrapServerErrorCode(errorInfo.errCode), netResult2.errInfo.msg);
                            return null;
                        }
                        return null;
                    }
                    OnGetFacialVerifyTicketListener onGetFacialVerifyTicketListener2 = c1803970ww4;
                    if (onGetFacialVerifyTicketListener2 == null) {
                        return null;
                    }
                    onGetFacialVerifyTicketListener2.onGetTicketFail(1200, "response return null");
                    return null;
                }
                FacialGetTicketModel.DataModel dataModel = facialGetTicketModel.data;
                if (dataModel.type == 1) {
                    AiLabParams aiLabParams = new AiLabParams(dataModel.param);
                    OnGetFacialVerifyTicketListener onGetFacialVerifyTicketListener3 = c1803970ww4;
                    if (onGetFacialVerifyTicketListener3 == null) {
                        return null;
                    }
                    onGetFacialVerifyTicketListener3.onGetTicketSuccess(aiLabParams);
                    return null;
                }
                OnGetFacialVerifyTicketListener onGetFacialVerifyTicketListener4 = c1803970ww4;
                if (onGetFacialVerifyTicketListener4 == null) {
                    return null;
                }
                onGetFacialVerifyTicketListener4.onGetTicketFail(1200, "type invalid");
                return null;
            }
        }).start(null);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService
    public void startPayFacialRecognitionVerify(String scene, String stick, String certAppId, String str, FacialVerifyService.ResultCallback callback) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stick, "stick");
        Intrinsics.checkNotNullParameter(certAppId, "certAppId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        JSONObject jSONObjectRequestIsUserVerifiedWithNameMask = ((GameHealthService) getAppContext().getService(GameHealthService.class)).requestIsUserVerifiedWithNameMask(HostAppInfoUtil.getInstance().getAppId(), appId, C483820IrR.LIZJ(appId));
        if (jSONObjectRequestIsUserVerifiedWithNameMask != null && (jSONObjectOptJSONObject = jSONObjectRequestIsUserVerifiedWithNameMask.optJSONObject("data")) != null) {
            strOptString = jSONObjectOptJSONObject.optString("identity_name_mask");
        } else {
            strOptString = null;
        }
        C1803970ww4 c1803970ww4 = new C1803970ww4(getAppContext());
        c1803970ww4.LJII = certAppId;
        c1803970ww4.LJIIIIZZ = scene;
        c1803970ww4.LJIIIZ = stick;
        c1803970ww4.LJ = callback;
        c1803970ww4.LJI = 1;
        c1803970ww4.LIZJ = strOptString;
        c1803970ww4.LJIIJ = str;
        c1803970ww4.LIZ();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService
    public void startFeedbackFacialRecognitionVerify(String scene, String stick, String certAppId, boolean z, String str, Activity activity, FacialVerifyService.ResultCallback callback) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stick, "stick");
        Intrinsics.checkNotNullParameter(certAppId, "certAppId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        JSONObject jSONObjectRequestIsUserVerifiedWithNameMask = ((GameHealthService) getAppContext().getService(GameHealthService.class)).requestIsUserVerifiedWithNameMask(HostAppInfoUtil.getInstance().getAppId(), appId, C483820IrR.LIZJ(appId));
        if (jSONObjectRequestIsUserVerifiedWithNameMask != null && (jSONObjectOptJSONObject = jSONObjectRequestIsUserVerifiedWithNameMask.optJSONObject("data")) != null) {
            strOptString = jSONObjectOptJSONObject.optString("identity_name_mask");
        } else {
            strOptString = null;
        }
        C1803970ww4 c1803970ww4 = new C1803970ww4(getAppContext());
        c1803970ww4.LJII = certAppId;
        c1803970ww4.LJIIIIZZ = scene;
        c1803970ww4.LJIIIZ = stick;
        c1803970ww4.LJ = callback;
        c1803970ww4.LJI = 2;
        c1803970ww4.LIZJ = strOptString;
        c1803970ww4.LJIIJJI = z;
        c1803970ww4.LJIIL = str;
        c1803970ww4.LJIILIIL = activity;
        c1803970ww4.LIZ();
    }
}
