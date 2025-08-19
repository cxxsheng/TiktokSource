package com.minigame.merge.miniapp.business.opendata;

import X.C493670JHm;
import android.net.Uri;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.entity.UserRelation;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsOpenDataRequest;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetUserCloudStorageByRelationModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetUserCloudStorageByRelationParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetUserCloudStorageModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetUserCloudStorageParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RemoveUserCloudStorageModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RemoveUserCloudStorageObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RemoveUserCloudStorageParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SetUserCloudStorageModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SetUserCloudStorageObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SetUserCloudStorageParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.CountDownLatch;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OpenDataServiceImpl extends OpenDataService {
    public final C493670JHm a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0JHm] */
    public OpenDataServiceImpl(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new AbsOpenDataRequest() { // from class: X.0JHm
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final String getPlatformSessionParam() throws ReqParamError {
                String platformSession = ((SandboxAppService) this.LIZ.getService(SandboxAppService.class)).getPlatformSession();
                if (platformSession != null && platformSession.length() > 0) {
                    return platformSession;
                }
                throw new ReqParamError("platform session is empty");
            }

            {
                super(this.LIZ);
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService
    public Chain<DataFetchResult<JSONObject>> getUserCloudStorage(JSONArray keyList) {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        C493670JHm c493670JHm = this.a;
        String strEncode = Uri.encode(keyList.toString());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(keyList.toString())");
        Chain<NetResult<GetUserCloudStorageModel>> chainRequestGetUserCloudStorage = c493670JHm.requestGetUserCloudStorage(new GetUserCloudStorageParams(strEncode));
        chainRequestGetUserCloudStorage.runOnCPU();
        Chain<N> map = chainRequestGetUserCloudStorage.map(new ALambdaS948S0100000_11(this, 344));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(133);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hos
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService
    public Chain<BaseOperateResult> removeUserCloudStorage(JSONArray keyList) {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        C493670JHm c493670JHm = this.a;
        String strEncode = Uri.encode(keyList.toString());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(keyList.toString())");
        Chain<NetResult<RemoveUserCloudStorageModel>> chainRequestRemoveUserCloudStorage = c493670JHm.requestRemoveUserCloudStorage(new RemoveUserCloudStorageParams(new RemoveUserCloudStorageObj(strEncode)));
        chainRequestRemoveUserCloudStorage.runOnCPU();
        Chain<N> map = chainRequestRemoveUserCloudStorage.map(new ALambdaS948S0100000_11(this, 345));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(134);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hot
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService
    public Chain<BaseOperateResult> setUserCloudStorage(JSONArray kvDataList) {
        Intrinsics.checkNotNullParameter(kvDataList, "kvDataList");
        C493670JHm c493670JHm = this.a;
        String strEncode = Uri.encode(kvDataList.toString());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(kvDataList.toString())");
        Chain<NetResult<SetUserCloudStorageModel>> chainRequestSetUserCloudStorage = c493670JHm.requestSetUserCloudStorage(new SetUserCloudStorageParams(new SetUserCloudStorageObj(strEncode)));
        chainRequestSetUserCloudStorage.runOnCPU();
        Chain<N> map = chainRequestSetUserCloudStorage.map(new ALambdaS948S0100000_11(this, 347));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(136);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hov
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final Chain<DataFetchResult<JSONObject>> requestGetUserCloudStorageByRelation(JSONArray jSONArray, UserRelation userRelation) {
        String str;
        C493670JHm c493670JHm = this.a;
        String str2 = userRelation.type;
        String strEncode = Uri.encode(jSONArray.toString());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(keyList.toString())");
        GetUserCloudStorageByRelationParams getUserCloudStorageByRelationParams = new GetUserCloudStorageByRelationParams(str2, strEncode);
        if (Intrinsics.areEqual(userRelation.type, "group") && (str = userRelation.extra) != null) {
            getUserCloudStorageByRelationParams.queryExtra = Uri.encode(str);
        }
        Chain<NetResult<GetUserCloudStorageByRelationModel>> chainRequestGetUserCloudStorageByRelation = c493670JHm.requestGetUserCloudStorageByRelation(getUserCloudStorageByRelationParams);
        chainRequestGetUserCloudStorageByRelation.runOnCPU();
        Chain<N> map = chainRequestGetUserCloudStorageByRelation.map(new ALambdaS948S0100000_11(this, 346));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(135);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hou
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService
    public Chain<DataFetchResult<JSONObject>> getUserCloudStorageByRelation(final JSONArray keyList, final UserRelation userRelation) throws InterruptedException {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        Intrinsics.checkNotNullParameter(userRelation, "userRelation");
        if (Intrinsics.areEqual(userRelation.type, "friend")) {
            AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
            BdpPermission bdpPermission = MiniGamePermissions.FRIEND_RELATION;
            if (!authorizeManager.isGranted(bdpPermission)) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                authorizeManager.requestBdpAppPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), null), new AppAuthorizeCallback() { // from class: X.0JHl
                    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.bdp.appbase.chain.Chain] */
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onDenied(AppPermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        objectRef.element = Chain.Companion.simple(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, null, null));
                        countDownLatch.countDown();
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.bdp.appbase.chain.Chain] */
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        objectRef.element = Chain.Companion.simple(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_NATIVE_EXCEPTION, null, null));
                        countDownLatch.countDown();
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.bdp.appbase.chain.Chain] */
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onGranted(AppPermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        objectRef.element = this.requestGetUserCloudStorageByRelation(keyList, userRelation);
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await();
                    Chain<DataFetchResult<JSONObject>> chain = (Chain) objectRef.element;
                    if (chain == null) {
                        return Chain.Companion.simple(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_NATIVE_EXCEPTION, null, null));
                    }
                    return chain;
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ope79.ope80", "gusclo2sto2brel1", "java/lang/InterruptedException", ProfileManager.VERSION);
                    return Chain.Companion.simple(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_NATIVE_EXCEPTION, null, null));
                }
            }
            return requestGetUserCloudStorageByRelation(keyList, userRelation);
        }
        return requestGetUserCloudStorageByRelation(keyList, userRelation);
    }
}
