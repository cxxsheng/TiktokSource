package com.ss.android.ugc.aweme.pad_impl.mob;

import X.C10BJ;
import X.C20983083u;
import X.C23548094l;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Add missing generic type declarations: [T] */
@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.mob.PadMobNetHelperKt$executeRpc$2", f = "PadMobNetHelper.kt", i = {}, l = {MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadMobNetHelperKt$executeRpc$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    public final /* synthetic */ String $action;
    public final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
    public final /* synthetic */ long $lastRequestTime;
    public final /* synthetic */ String $tabName;
    public final /* synthetic */ String $urlPath;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PadMobNetHelperKt$executeRpc$2(String str, String str2, String str3, long j, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super PadMobNetHelperKt$executeRpc$2> continuation) {
        super(2, continuation);
        this.$urlPath = str;
        this.$action = str2;
        this.$tabName = str3;
        this.$lastRequestTime = j;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadMobNetHelperKt$executeRpc$2 padMobNetHelperKt$executeRpc$2 = new PadMobNetHelperKt$executeRpc$2(this.$urlPath, this.$action, this.$tabName, this.$lastRequestTime, this.$block, continuation);
        padMobNetHelperKt$executeRpc$2.L$0 = obj;
        return padMobNetHelperKt$executeRpc$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        String imprId;
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String imprId2 = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            } else {
                ResultKt.throwOnFailure(objAwait);
                imprId2 = null;
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new PadMobNetHelperKt$executeRpc$2$newTask$1(this.$block, null), 3, null);
                this.label = 1;
                objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (objAwait instanceof C10BJ) {
                String str = this.$urlPath;
                String str2 = this.$action;
                String str3 = this.$tabName;
                int iLIZLLL = ((C10BJ) objAwait).LIZLLL();
                LogPbBean logPbBeanLIZJ = ((C10BJ) objAwait).LIZJ();
                if (logPbBeanLIZJ != null) {
                    imprId = logPbBeanLIZJ.getImprId();
                } else {
                    imprId = imprId2;
                }
                C23548094l.LIZ(System.currentTimeMillis() - this.$lastRequestTime, str, iLIZLLL, str2, str3, imprId2, imprId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lastRequestTime=");
                sb.append(this.$lastRequestTime);
                sb.append(", logId=");
                LogPbBean logPbBeanLIZJ2 = ((C10BJ) objAwait).LIZJ();
                if (logPbBeanLIZJ2 != null) {
                    imprId2 = logPbBeanLIZJ2.getImprId();
                }
                sb.append(imprId2);
                sb.append(", current=");
                sb.append(System.currentTimeMillis());
                ALog.i("executeRpc", StringBuilderCache.release(sb));
                return objAwait;
            }
            if (objAwait instanceof C20983083u) {
                C23548094l.LIZ(System.currentTimeMillis() - this.$lastRequestTime, this.$urlPath, ((C20983083u) objAwait).LIZ(), this.$action, this.$tabName, ((C20983083u) objAwait).LIZIZ(), null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("1 lastRequestTime=");
                sb2.append(this.$lastRequestTime);
                sb2.append(", logId='', current=");
                sb2.append(System.currentTimeMillis());
                ALog.i("executeRpc", StringBuilderCache.release(sb2));
            }
            return objAwait;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mob.PadMobNetHelperKt$executeRpc$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C23548094l.LIZ(System.currentTimeMillis() - this.$lastRequestTime, this.$urlPath, -1, this.$action, this.$tabName, e.getMessage(), null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("2 lastRequestTime=");
            sb3.append(this.$lastRequestTime);
            sb3.append(", tabName=");
            sb3.append(this.$tabName);
            sb3.append(", urlPath=");
            sb3.append(this.$urlPath);
            sb3.append(", current=");
            sb3.append(System.currentTimeMillis());
            ALog.e("executeRpc", StringBuilderCache.release(sb3), e);
            throw e;
        }
    }
}
