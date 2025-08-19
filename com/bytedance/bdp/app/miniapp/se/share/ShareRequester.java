package com.bytedance.bdp.app.miniapp.se.share;

import X.AbstractC1806690x0S;
import X.C477230Igo;
import X.C477980Ii1;
import X.C477990Ii2;
import X.C479440IkN;
import X.C479480IkR;
import X.C479500IkT;
import X.C479520IkV;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.base.network.BdpMultipart;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsShareRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS206S0101000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS26S1210000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS75S0200100_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShareRequester extends AbsShareRequest {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZIZ;

    public final long LJII() throws ReqParamError {
        String appId = BdpAppInfoUtil.getInstance().getAppId();
        if (appId != null) {
            return Long.parseLong(appId);
        }
        throw new ReqParamError("aid is empty");
    }

    public final String LJIIIIZZ() {
        String appId = this.LIZ.getAppInfo().getAppId();
        Intrinsics.checkNotNull(appId);
        return InnerHostProcessBridge.getPlatformSession(appId);
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().sessionId;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZIZ = "ShareRequester";
    }

    public final Chain<NetResult<ShareInfoModel>> LJIILIIL(ShareInfoModel shareInfoModel) {
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain map = chainCreate.join(new ALambdaS587S0200000_11(this, shareInfoModel, 77)).map(new ALambdaS948S0100000_11(shareInfoModel, 181));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(79);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hoc
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final void LJIIJJI(String shareToken) {
        Intrinsics.checkNotNullParameter(shareToken, "shareToken");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain map = chainCreate.map(new ALambdaS230S1100000_11(this, shareToken, 56)).join(new ALambdaS948S0100000_11(this, 179)).map(new ALambdaS948S0100000_11(this, 180));
        final ShareRequester$requestCleanShare$4 shareRequester$requestCleanShare$4 = (ShareRequester$requestCleanShare$4) new Function2<Flow, Throwable, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.share.ShareRequester$requestCleanShare$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.INSTANCE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hoa
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = shareRequester$requestCleanShare$4;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    public final Chain<NetResult<ShareInfoModel>> LJIIL(ShareInfoModel shareInfoModel) {
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        C479480IkR c479480IkR = new C479480IkR(LJII());
        c479480IkR.LIZJ = shareInfoModel.title;
        c479480IkR.LIZLLL = shareInfoModel.desc;
        if (!TextUtils.isEmpty(shareInfoModel.imageUrl)) {
            c479480IkR.LJ = shareInfoModel.imageUrl;
        }
        c479480IkR.LJFF = shareInfoModel.queryString;
        c479480IkR.LJI = shareInfoModel.innerChannel;
        c479480IkR.LJII = shareInfoModel.templateId;
        c479480IkR.LIZIZ = LJIIIIZZ();
        Chain<N> map = LIZIZ(new C477230Igo(c479480IkR)).map(new ALambdaS587S0200000_11(this, shareInfoModel, 76));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(78);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hob
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final C479440IkN LJIIIZ(ShareInfoModel shareInfoModel) throws JSONException, ReqParamError {
        IAppInfo appInfo;
        String appId;
        SchemaInfo schemeInfo;
        JSONObject jsonObjectCustomField;
        String strOptString;
        HostInfoService hostInfoService = (HostInfoService) this.LIZ.getService(HostInfoService.class);
        long jLJII = LJII();
        BdpAppContext bdpAppContext = this.LIZ;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null && appId.length() > 0 && 1 != 0) {
            if ((Intrinsics.areEqual(shareInfoModel.from, "mission_publish") || Intrinsics.areEqual(shareInfoModel.from, "mission_select")) && (schemeInfo = this.LIZ.getAppInfo().getSchemeInfo()) != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("mission_source_info")) != null && (strOptString = jsonObjectCustomField.optString(Constants.APP_ID, "")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                appId = strOptString;
            }
            C479440IkN c479440IkN = new C479440IkN(jLJII, appId);
            c479440IkN.LIZLLL = shareInfoModel.title;
            c479440IkN.LJ = shareInfoModel.desc;
            c479440IkN.LJFF = shareInfoModel.imageUrl;
            c479440IkN.LJI = shareInfoModel.queryString;
            c479440IkN.LJII = shareInfoModel.shareType;
            c479440IkN.LJIIIIZZ = shareInfoModel.innerChannel;
            c479440IkN.LJIIIZ = shareInfoModel.templateId;
            c479440IkN.LJIILIIL = Long.valueOf(shareInfoModel.imShareType);
            HostAppUserInfo hostAppUserInfo = hostInfoService.getHostAppUserInfo();
            c479440IkN.LJIIJ = hostAppUserInfo.getUserId();
            c479440IkN.LJIIJJI = hostAppUserInfo.getSecUserId();
            c479440IkN.LIZJ = LJIIIIZZ();
            JSONObject jSONObject = new JSONObject(shareInfoModel.shareExtra.toJsonString());
            String str = shareInfoModel.linkTitle;
            if (str != null && str.length() > 0) {
                jSONObject.put("link_title", str);
            }
            String signature = ((SignatureContextService) this.LIZ.getService(SignatureContextService.class)).getSignature();
            if (signature.length() > 0) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bdp_log_params");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    jSONObjectOptJSONObject.put("xxig", signature);
                    Result.m1866constructorimpl(jSONObject.put("bdp_log_params", jSONObjectOptJSONObject));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.sha.sha40", "makeShareMessageParam", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            c479440IkN.LJIIL = jSONObject;
            return c479440IkN;
        }
        throw new ReqParamError("appid is empty!");
    }

    public final Chain<NetResult<ShareInfoModel>> LJIILJJIL(ShareInfoModel shareInfoModel, long j) {
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        Chain map = Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 184)).map(new ALambdaS75S0200100_11(this, shareInfoModel, j, 5));
        map.runOnIO();
        Chain map2 = map.join(new ALambdaS948S0100000_11(this, 182)).map(new ALambdaS587S0200000_11(this, shareInfoModel, 78));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(80);
        return map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hod
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final Chain<NetResult<ShareInfoModel>> LJIILL(ShareInfoModel shareInfoModel, long j) {
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        Chain map = Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 187)).map(new ALambdaS75S0200100_11(this, shareInfoModel, j, 6));
        map.runOnIO();
        Chain map2 = map.map(AFLambdaS424S0000000_11.get$arr$(81)).join(new ALambdaS948S0100000_11(this, 185)).map(new ALambdaS587S0200000_11(this, shareInfoModel, 79));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(82);
        return map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hoe
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final BdpResponse doRequest(String reqName, BdpRequest request) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        Intrinsics.checkNotNullParameter(request, "request");
        int iNetworkId = ((RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class)).networkId();
        RuntimeContextLogService runtimeContextLogService = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
        if (runtimeContextLogService != null) {
            runtimeContextLogService.startNetwork(iNetworkId, request);
        }
        BdpResponse bdpResponseDoRequest = super.doRequest(reqName, request);
        RuntimeContextLogService runtimeContextLogService2 = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
        if (runtimeContextLogService2 != null) {
            String url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "request.url");
            runtimeContextLogService2.finishNetwork(iNetworkId, url, bdpResponseDoRequest);
        }
        return bdpResponseDoRequest;
    }

    public final void LJIIZILJ(ShareInfoModel shareInfoModel, C479520IkV c479520IkV) {
        int iLongValue;
        C479500IkT c479500IkT = c479520IkV.LIZIZ;
        if (!TextUtils.isEmpty(c479500IkT.LIZJ)) {
            shareInfoModel.title = c479500IkT.LIZJ;
        }
        if (!TextUtils.isEmpty(c479500IkT.LIZLLL)) {
            shareInfoModel.desc = c479500IkT.LIZLLL;
        }
        if (!TextUtils.isEmpty(c479500IkT.LIZ)) {
            shareInfoModel.shareToken = c479500IkT.LIZ;
        }
        if (!TextUtils.isEmpty(c479500IkT.LJ) || AbstractC1806690x0S.LJIIJJI(shareInfoModel)) {
            shareInfoModel.imageUrl = c479500IkT.LJ;
        }
        if (!TextUtils.isEmpty(c479500IkT.LJFF)) {
            shareInfoModel.miniImageUrl = c479500IkT.LJFF;
        }
        if (!TextUtils.isEmpty(c479500IkT.LIZIZ)) {
            shareInfoModel.outerShareUrl = c479500IkT.LIZIZ;
        }
        Long l = c479500IkT.LJII;
        if (l == null || shareInfoModel.imShareType != ((int) l.longValue())) {
            Long l2 = c479500IkT.LJII;
            if (l2 != null) {
                iLongValue = (int) l2.longValue();
            } else {
                iLongValue = 0;
            }
            shareInfoModel.imShareType = iLongValue;
        }
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(c479500IkT.LJI)) {
            try {
                jSONObject = new JSONObject(c479500IkT.LJI);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.sha40", "ushi", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e(this.LIZIZ, "", e);
            }
        }
        shareInfoModel.shareExtra.replace(jSONObject);
    }

    public final Chain LJIILLIIL(int i, String str, boolean z) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain.Companion companion = Chain.Companion;
        Chain<Object> chainCreate = companion.create();
        chainCreate.runOnIO();
        Chain chainNullJoin = chainCreate.map(new ALambdaS26S1210000_11(objectRef, (Ref.ObjectRef<BdpMultipart>) this, (ShareRequester) str, (String) z, false)).nullJoin(new ALambdaS101S0210000_11(this, (ShareRequester) objectRef, (Ref.ObjectRef<BdpMultipart>) z, true));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(83);
        return companion.create().foldJoin(0, new ALambdaS206S0101000_11(chainNullJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hoh
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }), (Chain<NetResult<String>>) i, 0));
    }

    public final C477980Ii1 LJIIJ(ShareInfoModel shareInfoModel, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject;
        int i;
        if (TextUtils.isEmpty(shareInfoModel.shareType)) {
            shareInfoModel.shareType = shareInfoModel.innerChannel;
        }
        if (TextUtils.isEmpty(shareInfoModel.path)) {
            shareInfoModel.path = "";
        }
        if (TextUtils.isEmpty(shareInfoModel.shareToken)) {
            shareInfoModel.shareToken = "";
        }
        String str = shareInfoModel.shareType;
        Intrinsics.checkNotNullExpressionValue(str, "shareInfoModel.shareType");
        String str2 = shareInfoModel.shareToken;
        Intrinsics.checkNotNullExpressionValue(str2, "shareInfoModel.shareToken");
        String str3 = shareInfoModel.path;
        Intrinsics.checkNotNullExpressionValue(str3, "shareInfoModel.path");
        C477990Ii2 c477990Ii2 = new C477990Ii2(str, str2, str3);
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(1L);
        }
        if (z2) {
            arrayList.add(2L);
        }
        c477990Ii2.LJII = arrayList;
        String aliasId = shareInfoModel.getExtra().getAliasId();
        if (aliasId == null || !(!TextUtils.isEmpty(aliasId))) {
            aliasId = null;
        }
        c477990Ii2.LJFF = aliasId;
        c477990Ii2.LIZLLL = LJIIIIZZ();
        JSONArray jSONArray = shareInfoModel.taskIds;
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                arrayList2.add(i2, jSONArray.optString(i2));
            }
            c477990Ii2.LJ = arrayList2;
        }
        if ((z2 || z) && (jSONObject = shareInfoModel.shareResult) != null && jSONObject.has("share_type") && shareInfoModel.shareResult.has("to_sec_user_id")) {
            String strOptString = shareInfoModel.shareResult.optString("share_type");
            Intrinsics.checkNotNullExpressionValue(strOptString, "shareInfoModel.shareResu…yConst.PARAMS_SHARE_TYPE)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            String strOptString2 = shareInfoModel.shareResult.optString("to_sec_user_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "shareInfoModel.shareResu…nst.PARAM_TO_SEC_USER_ID)");
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strOptString2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if ((!listSplit$default.isEmpty()) && (!listSplit$default2.isEmpty()) && listSplit$default.size() == listSplit$default2.size()) {
                ArrayList arrayList3 = new ArrayList();
                int size = listSplit$default2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    JSONObject jSONObject2 = new JSONObject();
                    String string = StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(i3)).toString();
                    if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(i3)).toString(), "chat")) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    jSONObject2.put("object_id", string);
                    jSONObject2.put("object_type", i);
                    arrayList3.add(jSONObject2);
                }
                c477990Ii2.LJI = arrayList3;
            }
        }
        return new C477980Ii1(c477990Ii2);
    }
}
