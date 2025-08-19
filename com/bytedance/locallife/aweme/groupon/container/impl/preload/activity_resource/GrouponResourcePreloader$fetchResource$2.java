package com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource;

import X.C09I5;
import X.C09IA;
import X.C1006140cBF;
import X.C975740bOD;
import X.C975920bOV;
import X.C979700bUb;
import X.C989900bl3;
import X.C990340bll;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2CommonRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.NearbyResourcePreloadApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.container.c2.c2_impl.experiment.NearbyC2DitoProtocolUpdateSetting;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader$fetchResource$2", f = "GrouponResourcePreloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GrouponResourcePreloader$fetchResource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C09I5<? extends PreloadDataResponse>>, Object> {
    public final /* synthetic */ long $date;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponResourcePreloader$fetchResource$2(long j, Continuation<? super GrouponResourcePreloader$fetchResource$2> continuation) {
        super(2, continuation);
        this.$date = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponResourcePreloader$fetchResource$2(this.$date, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super C09I5<? extends PreloadDataResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super C09I5<PreloadDataResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super C09I5<PreloadDataResponse>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResPreloadRequestParams resPreloadRequestParams;
        String strLJIIL;
        String strLIZ;
        int iValueOf;
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GrouponResourcePreloader grouponResourcePreloader = GrouponResourcePreloader.LIZ;
            long j = this.$date;
            grouponResourcePreloader.getClass();
            try {
                NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                if (TextUtils.isEmpty(C1006140cBF.LJIIL(nearbyPageType))) {
                    strLJIIL = C1006140cBF.LIZLLL(nearbyPageType);
                } else {
                    strLJIIL = C1006140cBF.LJIIL(nearbyPageType);
                }
                C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI(nearbyPageType);
                String str = null;
                if (c979700bUbLJIIJJI != null) {
                    strLIZ = c979700bUbLJIIJJI.LIZ("city", strLJIIL);
                } else {
                    strLIZ = null;
                }
                Intrinsics.checkNotNullParameter(strLJIIL, "default");
                if (strLIZ != null) {
                    strLJIIL = strLIZ;
                }
                resPreloadRequestParams = new ResPreloadRequestParams();
                resPreloadRequestParams.setCityCode(strLJIIL);
                NearbyExtensionUtils.LIZ.getClass();
                resPreloadRequestParams.setFirstPullScene(Integer.valueOf(NearbyExtensionUtils.LJIIIZ(nearbyPageType)));
                resPreloadRequestParams.setPad(NearbyUtils.LIZIZ());
                if (((Boolean) NearbyC2DitoProtocolUpdateSetting.LIZ.getValue()).booleanValue()) {
                    str = "0.0.2";
                }
                resPreloadRequestParams.setDitoVersion(str);
                resPreloadRequestParams.setMultiTabEnable(C975920bOV.LIZ(nearbyPageType));
                NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(nearbyPageType, true);
                if (nearbyC2StrategyManagerLIZ != null) {
                    iValueOf = Integer.valueOf(nearbyC2StrategyManagerLIZ.LIZJ());
                } else {
                    iValueOf = 0;
                }
                resPreloadRequestParams.setPageStyle(iValueOf);
                if (C990340bll.LIZJ(nearbyPageType)) {
                    i = 1;
                } else {
                    i = 0;
                }
                resPreloadRequestParams.setGrouponTransformerVersion(i);
                NearbyC2CommonRequestParams.Companion.getClass();
                resPreloadRequestParams.setControlParam(C975740bOD.LIZIZ(nearbyPageType));
                resPreloadRequestParams.setTargetDate(Long.valueOf(j));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.pre1.activity_resource.GrouponResourcePreloader", "bup", "java/lang/Exception", ProfileManager.VERSION);
                resPreloadRequestParams = new ResPreloadRequestParams();
            }
            Map<String, Object> params = resPreloadRequestParams.toFieldMap();
            Intrinsics.checkNotNullParameter(params, "params");
            try {
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NearbyResourcePreloadApi.IResourcePreloadApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                return com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZIZ(((NearbyResourcePreloadApi.IResourcePreloadApi) objCreate).request(params));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.con.im.pre1.activity_resource.NearbyResourcePreloadApi$Companion", "requestResource$nearby_release", "java/lang/Exception", ProfileManager.VERSION);
                return new C09IA(e2);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
