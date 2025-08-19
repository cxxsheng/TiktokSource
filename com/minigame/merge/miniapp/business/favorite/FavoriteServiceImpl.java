package com.minigame.merge.miniapp.business.favorite;

import X.C483820IrR;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AddCollectModel;
import com.minigame.merge.miniapp.favorite.FavoriteRequester;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS12S3200000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FavoriteServiceImpl extends FavoriteService {
    public final String b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public void reportMoreClickWhenFavoriteGuideShow() {
    }

    public final String getTAG() {
        return this.b;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public DataFetchResult<Set<String>> getFavoritesFromLocal() {
        return DataFetchResult.Companion.createOK(C483820IrR.LIZ());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<DataFetchResult<FavoriteService.GetFavoritesResult>> getFavoritesFromNet() {
        return new FavoriteRequester(getAppContext()).LIZIZ().map(new ALambdaS948S0100000_11(this, 335));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public boolean isFavoriteCurrentMiniApp() {
        LinkedHashSet<String> linkedHashSetLIZ = C483820IrR.LIZ();
        if (linkedHashSetLIZ.isEmpty()) {
            return false;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        if (!TextUtils.isEmpty(appId) && CollectionsKt___CollectionsKt.contains(linkedHashSetLIZ, appId)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.b = "FavoriteServiceImpl";
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public boolean isDisplayFavoriteEnter(boolean z) {
        FavoriteUtils favoriteUtils = (FavoriteUtils) getAppContext().getService(FavoriteUtils.class);
        if (favoriteUtils.isDisplayFavoriteEnterHostLevel() && favoriteUtils.isDisplayFavoriteEnterPlatformLevel()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<DataFetchResult<JSONObject>> removeFromFavorites(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new FavoriteRequester(getAppContext()).LIZJ(appId).map(new ALambdaS948S0100000_11(this, 339));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public void refreshFavoriteList(boolean z) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnCPU();
        Chain map = chainCreate.map(new ALambdaS163S0110000_11(z, this, 3)).map(new ALambdaS948S0100000_11(this, 337));
        map.runOnMain();
        map.onLifecycleOnlyDestroy(getAppContext());
        map.map(new ALambdaS948S0100000_11(this, 338)).start();
    }

    public final void addFavNotifyUserResult(FavoriteService.AddFavoriteConfig addFavoriteConfig, NetResult<AddCollectModel> netResult) {
        BdpPool.runOnMain(getAppContext(), new ALambdaS285S0300000_11((NetResult) netResult, (NetResult<AddCollectModel>) addFavoriteConfig, (FavoriteService.AddFavoriteConfig) this, (FavoriteServiceImpl) 21));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public void onClickFavoriteAction(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).onClickFavoriteAction(context, z);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<DataFetchResult<FavoriteService.AddFavoriteResult>> addToFavorites(String appId, FavoriteService.AddFavoriteConfig addFavoriteConfig) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(addFavoriteConfig, "addFavoriteConfig");
        return new FavoriteRequester(getAppContext()).LIZ(appId).map(new ALambdaS587S0200000_11(addFavoriteConfig, this, 155));
    }

    public final <T> DataFetchResult<T> transToFailResult(ErrorInfo errorInfo, Function0<? extends T> function0) {
        int i = errorInfo.errCode;
        if (i != DefLocalErrorCode.reqParamError.code && i != DefLocalErrorCode.resultParseError.code && i != DefLocalErrorCode.netError.code) {
            DataFetchResult.Builder builder = new DataFetchResult.Builder(ResultType.ERROR_CUSTOM);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server response error:");
            sb.append(errorInfo.errCode);
            builder.setErrMsg(StringBuilderCache.release(sb));
            builder.setData(function0.invoke());
            return builder.build();
        }
        DataFetchResult.Builder builder2 = new DataFetchResult.Builder(ResultType.ERROR_INTERNAL_ERROR);
        builder2.setErrMsg(errorInfo.msg);
        builder2.setData(function0.invoke());
        return builder2.build();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<DataFetchResult<JSONObject>> moveInFavorites(String appId, String pivotAppId, boolean z) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(pivotAppId, "pivotAppId");
        return new FavoriteRequester(getAppContext()).LIZLLL(appId, pivotAppId, z).map(new ALambdaS948S0100000_11(this, 336));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<BaseOperateResult> showFavoriteGuide(String type, String position, String str, FavoriteService.ShowFavoriteGuideCallback showFavoriteGuideCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        Chain map = chainCreate.map(new ALambdaS948S0100000_11(this, 340)).map(new ALambdaS12S3200000_11(type, str, position, this, showFavoriteGuideCallback, 3));
        map.runOnCPU();
        Chain map2 = map.map(AFLambdaS424S0000000_11.get$arr$(131));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(132);
        return map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hor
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
