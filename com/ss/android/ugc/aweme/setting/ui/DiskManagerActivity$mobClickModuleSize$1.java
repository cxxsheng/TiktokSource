package com.ss.android.ugc.aweme.setting.ui;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobClickModuleSize$1", f = "DiskManagerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class DiskManagerActivity$mobClickModuleSize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $size;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ DiskManagerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskManagerActivity$mobClickModuleSize$1(String str, DiskManagerActivity diskManagerActivity, long j, Continuation<? super DiskManagerActivity$mobClickModuleSize$1> continuation) {
        super(2, continuation);
        this.$type = str;
        this.this$0 = diskManagerActivity;
        this.$size = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiskManagerActivity$mobClickModuleSize$1(this.$type, this.this$0, this.$size, continuation);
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
            IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
            if (BuiltinFetcher.BUILTIN_DIR.equals(this.$type)) {
                str = "clean_offline_cache_file";
            } else {
                str = "clean_cache_file";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.this$0.c);
            eventMapBuilderNewBuilder.appendParam("clean_size", this.$size);
            eventMapBuilderNewBuilder.appendParam("is_new_version", "2");
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobClickModuleSize$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
