package com.minigame.merge.miniapp.manager.netapi.impl;

import X.C483500Iqv;
import X.C483820IrR;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsShareRequest;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RequestCompleteSpringFestivalTaskModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RequestCompleteSpringFestivalTaskObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RequestCompleteSpringFestivalTaskParams;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.option.share.ShareInfoModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS36S1110000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS5S1111000_11;
import kotlin.jvm.internal.ALambdaS75S0200100_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShareRequester extends AbsShareRequest {
    public final String LIZ;

    public final long LJFF() throws ReqParamError {
        String appId = HostAppInfoUtil.getInstance().getAppId();
        if (appId != null) {
            return Long.parseLong(appId);
        }
        throw new ReqParamError("aid is empty");
    }

    public final String LJI() {
        if (((AbsShareRequest) this).appContext.getAppInfo().isInteractGame()) {
            String appId = ((AbsShareRequest) this).appContext.getAppInfo().getAppId();
            Intrinsics.checkNotNull(appId);
            return C483500Iqv.LIZIZ(appId);
        }
        String appId2 = ((AbsShareRequest) this).appContext.getAppInfo().getAppId();
        Intrinsics.checkNotNull(appId2);
        return C483820IrR.LIZJ(appId2);
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) ((AbsShareRequest) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = "ShareRequester";
    }

    public final void LJII(String shareToken) {
        Intrinsics.checkNotNullParameter(shareToken, "shareToken");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.map(new ALambdaS230S1100000_11(this, shareToken, 76)).join(new ALambdaS948S0100000_11(this, 461)).map(new ALambdaS948S0100000_11(this, 462));
        final ShareRequester$requestCleanShare$4 shareRequester$requestCleanShare$4 = (ShareRequester$requestCleanShare$4) new Function2<Flow, Throwable, Unit>() { // from class: com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester$requestCleanShare$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.INSTANCE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp8
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = shareRequester$requestCleanShare$4;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start(null);
    }

    public final Chain<NetResult<ShareInfoModel>> LJIIIZ(ShareInfoModel shareInfoModel) {
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.map(new ALambdaS587S0200000_11(this, shareInfoModel, 193)).join(new ALambdaS948S0100000_11(this, 464)).map(new ALambdaS587S0200000_11(this, shareInfoModel, 194));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(167);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HpA
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final Chain LJIIJJI(ShareInfoModel shareInfoModel, boolean z) {
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        String str = shareInfoModel.imageUrl;
        if (str == null) {
            str = "";
        }
        return LJIIL(3, str, z).map(new ALambdaS948S0100000_11(shareInfoModel, 466));
    }

    public final Chain<NetResult<ShareInfoModel>> LJIIJ(ShareInfoModel shareInfoModel, long j) {
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.map(new ALambdaS75S0200100_11(this, shareInfoModel, j, 8)).join(new ALambdaS948S0100000_11(this, 465)).map(new ALambdaS587S0200000_11(this, shareInfoModel, 195));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(168);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HpB
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final Chain LJIIL(int i, String str, boolean z) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain chainJoin = chainCreate.map(new ALambdaS36S1110000_11(this, str, z, 6)).join(new ALambdaS948S0100000_11(this, 467)).join(new ALambdaS5S1111000_11(z, this, i, str, 0));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(169);
        return chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0HpC
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final Chain<NetResult<RequestCompleteSpringFestivalTaskModel>> LJIIIIZZ(final String taskToken, final String idempotentKey, final String location, final String launchFrom, final String scene, final String mpId) {
        Intrinsics.checkNotNullParameter(taskToken, "taskToken");
        Intrinsics.checkNotNullParameter(idempotentKey, "idempotentKey");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.map(new Function2<Flow, Object, RequestCompleteSpringFestivalTaskParams>() { // from class: com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester$requestCompleteSpringFestivalTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ RequestCompleteSpringFestivalTaskParams invoke(Flow flow, Object obj) {
                Flow map2 = flow;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                return new RequestCompleteSpringFestivalTaskParams(new RequestCompleteSpringFestivalTaskObj(taskToken, idempotentKey, location, launchFrom, scene, mpId));
            }
        }).join(new ALambdaS948S0100000_11(this, 463)).map(AFLambdaS424S0000000_11.get$arr$(165));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(166);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp9
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }
}
