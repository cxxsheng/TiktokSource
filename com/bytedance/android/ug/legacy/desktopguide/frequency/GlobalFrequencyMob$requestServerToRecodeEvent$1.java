package com.bytedance.android.ug.legacy.desktopguide.frequency;

import X.C811960VmR;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.API;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ug.legacy.desktopguide.frequency.GlobalFrequencyMob$requestServerToRecodeEvent$1", f = "GlobalFrequencyMob.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class GlobalFrequencyMob$requestServerToRecodeEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DesktopRequestData $requestData;
    public final /* synthetic */ String $status;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalFrequencyMob$requestServerToRecodeEvent$1(DesktopRequestData desktopRequestData, String str, Continuation<? super GlobalFrequencyMob$requestServerToRecodeEvent$1> continuation) {
        super(2, continuation);
        this.$requestData = desktopRequestData;
        this.$status = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GlobalFrequencyMob$requestServerToRecodeEvent$1(this.$requestData, this.$status, continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.$requestData.LIZ);
                sb.append(this.$requestData.getEnterFrom());
                sb.append(this.$requestData.LIZJ);
                String strRelease = StringBuilderCache.release(sb);
                if (Intrinsics.areEqual(this.$status, "show")) {
                    C811960VmR.LIZ.clear();
                } else {
                    HashSet<String> hashSet = C811960VmR.LIZ;
                    if (hashSet.contains(strRelease)) {
                        return Unit.INSTANCE;
                    }
                    Boxing.boxBoolean(hashSet.add(strRelease));
                }
                API api = (API) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(API.class);
                String str = this.$status;
                DesktopRequestData desktopRequestData = this.$requestData;
                String str2 = desktopRequestData.LIZ;
                String enterFrom = desktopRequestData.getEnterFrom();
                this.label = 1;
                if (api.pushDesktopGuideEvent(str, str2, enterFrom, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.fre3.GlobalFrequencyMob$requestServerToRecodeEvent$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
