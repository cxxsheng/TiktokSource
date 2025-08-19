package com.ss.android.ugc.aweme.setting.ui;

import X.C1482405kR;
import X.C2222011BrA;
import X.C468560IIx;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobStorageSpacePageShow$2", f = "DiskManagerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes43.dex */
public final class DiskManagerActivity$mobStorageSpacePageShow$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2222011BrA $diskManagerInfo;
    public int label;
    public final /* synthetic */ DiskManagerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskManagerActivity$mobStorageSpacePageShow$2(DiskManagerActivity diskManagerActivity, C2222011BrA c2222011BrA, Continuation<? super DiskManagerActivity$mobStorageSpacePageShow$2> continuation) {
        super(2, continuation);
        this.this$0 = diskManagerActivity;
        this.$diskManagerInfo = c2222011BrA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiskManagerActivity$mobStorageSpacePageShow$2(this.this$0, this.$diskManagerInfo, continuation);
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
            eventMapBuilderNewBuilder.appendParam("enter_from", this.this$0.c);
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("app_storage_size", Boxing.boxDouble(C2222011BrA.LIZJ));
            this.$diskManagerInfo.getClass();
            C2222011BrA.LIZIZ.getClass();
            double d = 51200;
            eventMapBuilderNewBuilder.appendParam("total_storage_size", Boxing.boxDouble(C468560IIx.LIZLLL / d));
            this.$diskManagerInfo.getClass();
            C2222011BrA.LIZIZ.getClass();
            eventMapBuilderNewBuilder.appendParam("storage_available_external_size", Boxing.boxDouble(C468560IIx.LIZIZ / d));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("cache_file_size", Boxing.boxDouble(C2222011BrA.LJFF));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("offline_cache_file_size", Boxing.boxDouble(C2222011BrA.LJI));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("draft_file_size", Boxing.boxDouble(C2222011BrA.LJII));
            this.$diskManagerInfo.getClass();
            eventMapBuilderNewBuilder.appendParam("basic_file_size", Boxing.boxDouble(C2222011BrA.LJIIIZ));
            eventMapBuilderNewBuilder.appendParam("is_new_version", "2");
            IChatStorageService.LIZ.getClass();
            if (C1482405kR.LIZ().LIZLLL()) {
                this.$diskManagerInfo.getClass();
                eventMapBuilderNewBuilder.appendParam("chat_file_size", Boxing.boxDouble(C2222011BrA.LJIIL));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("storage_space_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobStorageSpacePageShow$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
