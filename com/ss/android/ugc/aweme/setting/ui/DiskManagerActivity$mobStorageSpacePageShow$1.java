package com.ss.android.ugc.aweme.setting.ui;

import X.C20649115kM;
import X.InterfaceC1255480ifP;
import android.app.Activity;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobStorageSpacePageShow$1", f = "DiskManagerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class DiskManagerActivity$mobStorageSpacePageShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DiskManagerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskManagerActivity$mobStorageSpacePageShow$1(DiskManagerActivity diskManagerActivity, Continuation<? super DiskManagerActivity$mobStorageSpacePageShow$1> continuation) {
        super(2, continuation);
        this.this$0 = diskManagerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiskManagerActivity$mobStorageSpacePageShow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer intOrNull;
        Integer intOrNull2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DiskManagerActivity diskManagerActivity = this.this$0;
            diskManagerActivity.c = diskManagerActivity.getIntent().getStringExtra("enter_from");
            if (TextUtils.isEmpty(this.this$0.c)) {
                this.this$0.c = "default";
            }
            if (TextUtils.equals(this.this$0.c, "shortCut")) {
                TrackerAttributionWrapper.LIZLLL("click_space_warning_cover", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobStorageSpacePageShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            }
            Integer intOrNull3 = null;
            if (TextUtils.equals(this.this$0.c, "vivo")) {
                if (Process.myUid() / 100000 == 999) {
                    DiskManagerActivity diskManagerActivity2 = this.this$0;
                    diskManagerActivity2.getClass();
                    diskManagerActivity2.b2 = "cache_size_clone";
                }
                DiskManagerActivity diskManagerActivity3 = this.this$0;
                String stringExtra = diskManagerActivity3.getIntent().getStringExtra(this.this$0.b2);
                if (stringExtra != null) {
                    intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra);
                } else {
                    intOrNull2 = null;
                }
                diskManagerActivity3.V1 = intOrNull2;
                this.this$0.L1 = true;
            }
            if (TextUtils.equals(this.this$0.c, "oplus")) {
                DiskManagerActivity diskManagerActivity4 = this.this$0;
                diskManagerActivity4.P1 = true;
                String stringExtra2 = diskManagerActivity4.getIntent().getStringExtra(this.this$0.b2);
                if (stringExtra2 != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra2);
                } else {
                    intOrNull = null;
                }
                diskManagerActivity4.V1 = intOrNull;
            }
            if (TextUtils.equals(this.this$0.c, "honor")) {
                DiskManagerActivity diskManagerActivity5 = this.this$0;
                diskManagerActivity5.T1 = true;
                String stringExtra3 = diskManagerActivity5.getIntent().getStringExtra(this.this$0.b2);
                if (stringExtra3 != null) {
                    intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra3);
                }
                diskManagerActivity5.V1 = intOrNull3;
            }
            DiskManagerActivity diskManagerActivity6 = this.this$0;
            if (diskManagerActivity6.L1 || diskManagerActivity6.P1 || diskManagerActivity6.T1) {
                IDeepLinkService iDeepLinkServiceLIZ = DeepLinkServiceImpl.LIZ();
                final DiskManagerActivity diskManagerActivity7 = this.this$0;
                iDeepLinkServiceLIZ.addBackStrategyInterceptor(new InterfaceC1255480ifP() { // from class: X.15kO
                    @Override // X.InterfaceC1255480ifP
                    public final boolean s1(Activity finishActivity) {
                        Intrinsics.checkNotNullParameter(finishActivity, "finishActivity");
                        if (Intrinsics.areEqual(finishActivity, diskManagerActivity7)) {
                            return true;
                        }
                        return false;
                    }
                });
            }
            TrackerAttributionWrapper.LIZLLL("enter_storage_management", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobStorageSpacePageShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_popup", this.this$0.getIntent().getStringExtra("enter_from_popup"));
            eventMapBuilderNewBuilder.appendParam("storage_available_external_size", (int) (DeviceInfo.getAvailableInternalStorageSize() / 52428800));
            eventMapBuilderNewBuilder.appendParam("app_storage_size_baseline", (int) (C20649115kM.LIZ() / 50));
            eventMapBuilderNewBuilder.appendParam("app_storage_size", (int) (DeviceInfo.LJFF(AppContextManager.INSTANCE.getApplicationContext()) / 52428800));
            eventMapBuilderNewBuilder.appendParam("baseline_time", String.valueOf(C20649115kM.LIZIZ()));
            eventMapBuilderNewBuilder.appendParam("is_new_version", "0");
            eventMapBuilderNewBuilder.appendParam("enter_from", this.this$0.c);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("storage_space_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity$mobStorageSpacePageShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
