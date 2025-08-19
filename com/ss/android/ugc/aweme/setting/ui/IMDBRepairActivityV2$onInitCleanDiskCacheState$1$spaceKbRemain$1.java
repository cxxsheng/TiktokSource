package com.ss.android.ugc.aweme.setting.ui;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1", f = "IMDBRepairActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<Long, Long>>, Object> {
    public int label;
    public final /* synthetic */ IMDBRepairActivityV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1(IMDBRepairActivityV2 iMDBRepairActivityV2, Continuation<? super IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1> continuation) {
        super(2, continuation);
        this.this$0 = iMDBRepairActivityV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<Long, Long>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                return this.this$0.getRepairModel().LJJJJZ(IMDBReconstructSetting.getReconstructMinFreeSpace());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.IMDBRepairActivityV2$onInitCleanDiskCacheState$1$spaceKbRemain$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                return new Pair(Boxing.boxLong(0L), Boxing.boxLong(0L));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
