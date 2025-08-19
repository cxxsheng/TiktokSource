package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.core.IUpdateDriver;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onInit$1", f = "DanmakuPlaybackAdapter.kt", i = {0, 0}, l = {77}, m = "invokeSuspend", n = {"driverState", "enableMask"}, s = {"L$0", "Z$0"})
/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter$onInit$1 extends SuspendLambda implements Function4<Aweme, IUpdateDriver.DriverState, Boolean, Continuation<? super Boolean>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ boolean Z$0;
    public int label;

    public DanmakuPlaybackAdapter$onInit$1(Continuation<? super DanmakuPlaybackAdapter$onInit$1> continuation) {
        super(4, continuation);
    }

    public final Object invoke(Aweme aweme, IUpdateDriver.DriverState driverState, boolean z, Continuation<? super Boolean> continuation) {
        DanmakuPlaybackAdapter$onInit$1 danmakuPlaybackAdapter$onInit$1 = new DanmakuPlaybackAdapter$onInit$1(continuation);
        danmakuPlaybackAdapter$onInit$1.L$0 = aweme;
        danmakuPlaybackAdapter$onInit$1.L$1 = driverState;
        danmakuPlaybackAdapter$onInit$1.Z$0 = z;
        return danmakuPlaybackAdapter$onInit$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Aweme aweme, IUpdateDriver.DriverState driverState, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(aweme, driverState, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean z;
        IDanmakuALog infoALog;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
        if (i != 0) {
            if (i == 1) {
                z = this.Z$0;
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Aweme aweme = (Aweme) this.L$0;
            obj2 = this.L$1;
            z = this.Z$0;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            DanmakuPlaybackAdapter$onInit$1$maskAvailable$1 danmakuPlaybackAdapter$onInit$1$maskAvailable$1 = new DanmakuPlaybackAdapter$onInit$1$maskAvailable$1(aweme, null);
            this.L$0 = obj2;
            this.Z$0 = z;
            this.label = 1;
            obj = BuildersKt.withContext(immediate, danmakuPlaybackAdapter$onInit$1$maskAvailable$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch mask: driverRunning=");
            sb.append(obj2);
            sb.append(", enableMask=");
            sb.append(z);
            sb.append(", maskAvailable=");
            sb.append(zBooleanValue);
            IDanmakuALog.DefaultImpls.log$default(infoALog, "lhx", StringBuilderCache.release(sb), null, 4, null);
        }
        if (obj2 != IUpdateDriver.DriverState.RUNNING || !z || !zBooleanValue) {
            z2 = false;
        }
        return Boxing.boxBoolean(z2);
    }
}
