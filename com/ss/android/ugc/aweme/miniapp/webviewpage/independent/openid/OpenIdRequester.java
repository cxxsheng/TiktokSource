package com.ss.android.ugc.aweme.miniapp.webviewpage.independent.openid;

import X.C478330Iia;
import X.C478340Iib;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.openid.OpenIdRequester;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OpenIdRequester extends AbsNetRequester {
    public final String LIZ;
    public final BdpUserInfo LIZIZ;
    public volatile String LIZJ;
    public AtomicBoolean LIZLLL;
    public final Object LJ;

    public interface IOnOpenIdGet {
        void LIZ(NetResult<C478330Iia> netResult);
    }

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

    public final String LIZ() {
        boolean z;
        boolean z2;
        String str = this.LIZJ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && this.LIZLLL.get()) {
            synchronized (this.LJ) {
                while (true) {
                    String str2 = this.LIZJ;
                    if (str2 != null && str2.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        break;
                    }
                    try {
                        this.LJ.wait(1500L);
                        if (this.LIZJ == null) {
                            CharacterUtils.empty();
                        }
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.web5.ind.ope135.ope136", "gopid", "java/lang/InterruptedException", ProfileManager.VERSION);
                        BdpLogger.e("tma_FAQActivity", "", e);
                        CharacterUtils.empty();
                    }
                }
            }
        }
        String str3 = this.LIZJ;
        if (str3 == null) {
            String strEmpty = CharacterUtils.empty();
            Intrinsics.checkNotNullExpressionValue(strEmpty, "empty(...)");
            return strEmpty;
        }
        return str3;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.ss.android.ugc.aweme.miniapp.webviewpage.independent.openid.OpenIdRequester$preloadOpenId$1] */
    public final void LIZIZ() throws ReqParamError {
        final String str = this.LIZ;
        this.LIZLLL = new AtomicBoolean(true);
        final ?? r5 = new IOnOpenIdGet() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.openid.OpenIdRequester$preloadOpenId$1
            @Override // com.ss.android.ugc.aweme.miniapp.webviewpage.independent.openid.OpenIdRequester.IOnOpenIdGet
            public final void LIZ(NetResult<C478330Iia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C478330Iia c478330Iia = result.data;
                if (c478330Iia != null) {
                    this.LIZ.LIZJ = c478330Iia.LIZIZ;
                    this.LIZ.LIZLLL.set(false);
                } else {
                    if (TextUtils.isEmpty(this.LIZ.LIZJ)) {
                        OpenIdRequester openIdRequester = this.LIZ;
                        String str2 = String.format("%s/%s/%s", Arrays.copyOf(new Object[]{BdpAppInfoUtil.getInstance().getAppId(), str, this.LIZ.LIZIZ.userId}, 3));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        openIdRequester.LIZJ = str2;
                    }
                    this.LIZ.LIZLLL.set(false);
                }
                OpenIdRequester openIdRequester2 = this.LIZ;
                synchronized (openIdRequester2.LJ) {
                    openIdRequester2.LJ.notify();
                }
            }
        };
        String newHostUrl = getNewHostUrl("OpenId");
        HashMap map = new HashMap();
        map.put("appid", this.LIZ);
        String appId = BdpAppInfoUtil.getInstance().getAppId();
        Intrinsics.checkNotNull(appId);
        if (appId.length() == 0) {
            throw new ReqParamError("aid is empty!");
        }
        map.put("aid", appId);
        Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/user/openid");
        for (Map.Entry entry : map.entrySet()) {
            builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setUrl(builderPath.build().toString());
        bdpRequest.setMethod("GET");
        bdpRequest.setNeedAddCommonParam(true);
        bdpRequest.addHeader("X-Tma-Host-Sessionid", this.LIZIZ.sessionId);
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(hostApplication, bdpRequest, new BdpResponseListener() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.openid.OpenIdRequester$requestOpenId$3
            /* JADX WARN: Type inference failed for: r1v11, types: [T, com.bytedance.bdp.appbase.netapi.base.NetResult] */
            /* JADX WARN: Type inference failed for: r1v4, types: [T, com.bytedance.bdp.appbase.netapi.base.NetResult] */
            /* JADX WARN: Type inference failed for: r1v9, types: [T, com.bytedance.bdp.appbase.netapi.base.NetResult] */
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public final void onResponse(BdpResponse bdpResponse) throws RespParamError {
                OpenIdRequester.IOnOpenIdGet iOnOpenIdGet;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("response = ");
                sb.append(bdpResponse);
                BdpLogger.d("OpenIdRequester", StringBuilderCache.release(sb));
                if (bdpResponse.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(bdpResponse.getStringBody());
                    int i = JSONObjectProtectorUtils.getInt(jSONObject, "err_no");
                    if (i == 0) {
                        C478330Iia c478330IiaLIZ = C478340Iib.LIZ(jSONObject);
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        objectRef.element = new NetResult(c478330IiaLIZ, jSONObject, bdpResponse.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        objectRef.element = new NetResult(null, jSONObject, bdpResponse.getHeaders(), this.createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
                    }
                } else {
                    OpenIdRequester openIdRequester = this;
                    int code = bdpResponse.getCode();
                    String message = bdpResponse.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    objectRef.element = new NetResult(null, null, bdpResponse.getHeaders(), openIdRequester.createNetErrorInfo(code, message, bdpResponse.getThrowable()));
                }
                NetResult<C478330Iia> netResult = objectRef.element;
                if (netResult != null && (iOnOpenIdGet = r5) != null) {
                    iOnOpenIdGet.LIZ(netResult);
                }
            }
        });
    }

    public OpenIdRequester(String mAppId, BdpUserInfo mUserInfo) {
        Intrinsics.checkNotNullParameter(mAppId, "mAppId");
        Intrinsics.checkNotNullParameter(mUserInfo, "mUserInfo");
        this.LIZ = mAppId;
        this.LIZIZ = mUserInfo;
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new Object();
    }
}
