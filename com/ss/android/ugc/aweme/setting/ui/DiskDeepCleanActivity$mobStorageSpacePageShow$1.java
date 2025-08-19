package com.ss.android.ugc.aweme.setting.ui;

import X.C1482405kR;
import X.C2222001Br9;
import X.C468560IIx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity$mobStorageSpacePageShow$1", f = "DiskDeepCleanActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes43.dex */
public final class DiskDeepCleanActivity$mobStorageSpacePageShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2222001Br9 $diskManagerInfo;
    public int label;
    public final /* synthetic */ DiskDeepCleanActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskDeepCleanActivity$mobStorageSpacePageShow$1(DiskDeepCleanActivity diskDeepCleanActivity, C2222001Br9 c2222001Br9, Continuation<? super DiskDeepCleanActivity$mobStorageSpacePageShow$1> continuation) {
        super(2, continuation);
        this.this$0 = diskDeepCleanActivity;
        this.$diskManagerInfo = c2222001Br9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiskDeepCleanActivity$mobStorageSpacePageShow$1(this.this$0, this.$diskManagerInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            DiskDeepCleanActivity diskDeepCleanActivity = this.this$0;
            eventMapBuilderNewBuilder.appendParam(diskDeepCleanActivity.d, diskDeepCleanActivity.y1);
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("app_storage_size", Boxing.boxDouble(C2222001Br9.LIZJ));
            this.$diskManagerInfo.getClass();
            C2222001Br9.LIZIZ.getClass();
            double d = 51200;
            eventMapBuilderNewBuilder.appendParam("total_storage_size", Boxing.boxDouble(C468560IIx.LIZLLL / d));
            this.$diskManagerInfo.getClass();
            C2222001Br9.LIZIZ.getClass();
            eventMapBuilderNewBuilder.appendParam("storage_available_external_size", Boxing.boxDouble(C468560IIx.LIZIZ / d));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("cache_file_size", Boxing.boxDouble(C2222001Br9.LJI));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("offline_cache_file_size", Boxing.boxDouble(C2222001Br9.LJII));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("draft_file_size", Boxing.boxDouble(C2222001Br9.LJIIIIZZ));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("basic_file_size", Boxing.boxDouble(C2222001Br9.LJIIJJI));
            eventMapBuilderNewBuilder.appendParam("is_new_version", ProfileManager.VERSION);
            IChatStorageService.LIZ.getClass();
            if (C1482405kR.LIZ().LIZLLL()) {
                this.$diskManagerInfo.getClass();
                eventMapBuilderNewBuilder.appendParam("chat_file_size", Boxing.boxDouble(C2222001Br9.LJIIJ));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("storage_space_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity", "com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity$mobStorageSpacePageShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
