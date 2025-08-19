package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig;

import X.C1091270eOY;
import X.C1091280eOZ;
import X.C1091340eOf;
import X.C1091390eOk;
import X.C1748690vUu;
import X.InterfaceC1091370eOi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigApi;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPConfigResponse;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.ConfigModuleRepoResult;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager$requestLatestConfig$1", f = "LPPConfigManager.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class LPPConfigManager$requestLatestConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1091370eOi $configModuleRepoCompat;
    public final /* synthetic */ Ref.ObjectRef<String> $dataHash;
    public final /* synthetic */ boolean $defaultHash;
    public final /* synthetic */ String $enterFromWithSubScene;
    public final /* synthetic */ ConfigModuleRepoResult.ResultType $scene;
    public final /* synthetic */ boolean $shouldUseV2Data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPConfigManager$requestLatestConfig$1(boolean z, Ref.ObjectRef<String> objectRef, ConfigModuleRepoResult.ResultType resultType, String str, boolean z2, InterfaceC1091370eOi interfaceC1091370eOi, Continuation<? super LPPConfigManager$requestLatestConfig$1> continuation) {
        super(2, continuation);
        this.$defaultHash = z;
        this.$dataHash = objectRef;
        this.$scene = resultType;
        this.$enterFromWithSubScene = str;
        this.$shouldUseV2Data = z2;
        this.$configModuleRepoCompat = interfaceC1091370eOi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPConfigManager$requestLatestConfig$1(this.$defaultHash, this.$dataHash, this.$scene, this.$enterFromWithSubScene, this.$shouldUseV2Data, this.$configModuleRepoCompat, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (this.$defaultHash) {
                    this.$dataHash.element = "0";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestLatestConfig, scene:");
                sb.append(this.$scene);
                sb.append(", enterFrom:");
                sb.append(this.$enterFromWithSubScene);
                sb.append(", dataHash:");
                sb.append(this.$dataHash.element);
                sb.append(", v2:");
                sb.append(this.$shouldUseV2Data);
                C1091280eOZ.LIZLLL(StringBuilderCache.release(sb));
                Lazy lazy = LPPConfigManager.LIZ;
                boolean z = this.$shouldUseV2Data;
                String str = this.$enterFromWithSubScene;
                String str2 = this.$dataHash.element;
                this.label = 1;
                if (z) {
                    LPPConfigApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(LPPConfigApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    obj = ((LPPConfigApi) objCreate).getLPPConfigV2(str, str2, this);
                } else {
                    LPPConfigApi.LIZ.getClass();
                    Object objCreate2 = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(LPPConfigApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate2, "create(...)");
                    obj = ((LPPConfigApi) objCreate2).getLPPConfig(str, str2, this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LPPConfigResponse lPPConfigResponse = (LPPConfigResponse) obj;
            if (lPPConfigResponse.status_code == 0 && C1748690vUu.LIZIZ(lPPConfigResponse.getLongPressPanelConfigs())) {
                Lazy lazy2 = LPPConfigManager.LIZ;
                String strLIZ = C1091270eOY.LIZ(this.$enterFromWithSubScene);
                C1091340eOf.LJI.put(strLIZ, Boolean.TRUE);
                C1091390eOk.LIZ.storeBoolean(strLIZ, true);
                this.$configModuleRepoCompat.LJIIIIZZ(lPPConfigResponse, this.$dataHash.element, this.$enterFromWithSubScene);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestLatestConfig status.code != 0 or empty ,msg = ");
                sb2.append(lPPConfigResponse.status_msg);
                C1091280eOZ.LIZIZ(StringBuilderCache.release(sb2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.pan1.LPPConfigManager$requestLatestConfig$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("requestLatestConfig error: ");
            sb3.append(e);
            C1091280eOZ.LIZIZ(StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }
}
