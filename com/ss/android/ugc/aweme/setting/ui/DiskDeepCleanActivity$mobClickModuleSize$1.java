package com.ss.android.ugc.aweme.setting.ui;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity$mobClickModuleSize$1", f = "DiskDeepCleanActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class DiskDeepCleanActivity$mobClickModuleSize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $size;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ DiskDeepCleanActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskDeepCleanActivity$mobClickModuleSize$1(DiskDeepCleanActivity diskDeepCleanActivity, String str, long j, Continuation<? super DiskDeepCleanActivity$mobClickModuleSize$1> continuation) {
        super(2, continuation);
        this.this$0 = diskDeepCleanActivity;
        this.$type = str;
        this.$size = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiskDeepCleanActivity$mobClickModuleSize$1(this.this$0, this.$type, this.$size, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.f.equals(this.$type)) {
                str = "clean_offline_cache_file";
            } else {
                str = "clean_cache_file";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            DiskDeepCleanActivity diskDeepCleanActivity = this.this$0;
            eventMapBuilderNewBuilder.appendParam(diskDeepCleanActivity.d, diskDeepCleanActivity.y1);
            eventMapBuilderNewBuilder.appendParam("clean_size", this.$size);
            eventMapBuilderNewBuilder.appendParam("is_new_version", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity", "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity$mobClickModuleSize$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
