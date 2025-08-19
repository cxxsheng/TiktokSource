package com.bytedance.bdp.app.miniapp.se.favorite;

import X.C0JAP;
import X.C475800IeV;
import X.C475850Iea;
import X.C475990Ieo;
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
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS163S0110000_11;
import kotlin.jvm.internal.ALambdaS19S3100000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FavoriteServiceImpl extends FavoriteService {
    public static final C0JAP Companion = new Object() { // from class: X.0JAP
    };

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        setCurrentType(FavoriteService.Type.NoBubble);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public DataFetchResult<Set<String>> getFavoritesFromLocal() {
        return DataFetchResult.Companion.createOK(InnerHostProcessBridge.getFavoriteSet());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public boolean isFavoriteCurrentMiniApp() {
        LinkedHashSet<String> favoriteSet = InnerHostProcessBridge.getFavoriteSet();
        if (favoriteSet == null) {
            return false;
        }
        return isCurrentMiniAppInFavoriteSet(favoriteSet);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<DataFetchResult<FavoriteService.GetFavoritesResult>> getFavoritesFromNet() {
        return new FavoriteRequester(getAppContext()).requestGetCollectList().map(AFLambdaS424S0000000_11.get$arr$(71)).map(new ALambdaS948S0100000_11(this, 159));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public void reportMoreClickWhenFavoriteGuideShow() {
        if (getCurrentType() == FavoriteService.Type.DeveloperTop || getCurrentType() == FavoriteService.Type.NewGuide) {
            BdpAppContext appContext = getAppContext();
            FavoriteService.Type currentType = getCurrentType();
            Event.Builder builder = Event.builder("mp_collection_guidance_click", appContext, null, null);
            builder.kv("type", currentType.getType());
            builder.flush();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public boolean isDisplayFavoriteEnter(boolean z) {
        return ((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).isDisplayFavoriteEnter(z);
    }

    public final boolean isCurrentMiniAppInFavoriteSet(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return false;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId) || !CollectionsKt___CollectionsKt.contains(set, appId)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public void refreshFavoriteList(boolean z) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.onLifecycleOnlyDestroy(getAppContext());
        Chain map = chainCreate.map(new ALambdaS163S0110000_11(z, this, 1)).map(new ALambdaS948S0100000_11(this, 162));
        map.runOnMain();
        map.map(new ALambdaS948S0100000_11(this, 163)).start(null);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<DataFetchResult<JSONObject>> removeFromFavorites(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new FavoriteRequester(getAppContext()).LIZIZ(new C475800IeV(appId)).map(new ALambdaS142S1000000_11(appId, 20)).map(new ALambdaS948S0100000_11(this, 164));
    }

    public final void addFavNotifyUserResult(FavoriteService.AddFavoriteConfig addFavoriteConfig, NetResult<C475990Ieo> netResult) {
        BdpPool.runOnMain(getAppContext(), new ALambdaS285S0300000_11((NetResult) netResult, (NetResult<C475990Ieo>) addFavoriteConfig, (FavoriteService.AddFavoriteConfig) this, (FavoriteServiceImpl) 8));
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
        return new FavoriteRequester(getAppContext()).LIZLLL(appId).map(new ALambdaS587S0200000_11(addFavoriteConfig, this, 70));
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
        return new FavoriteRequester(getAppContext()).LIZJ(new C475850Iea(appId, pivotAppId, String.valueOf(z))).map(new ALambdaS142S1000000_11(appId, 21)).map(new ALambdaS948S0100000_11(this, BalanceExecutionNormalLow.ID));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService
    public Chain<BaseOperateResult> showFavoriteGuide(String type, String position, String str, FavoriteService.ShowFavoriteGuideCallback showFavoriteGuideCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        Chain chainJoin = chainCreate.map(new ALambdaS948S0100000_11(this, 165)).join(new ALambdaS19S3100000_11(type, str, position, this, 1));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(74);
        return chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoV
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
