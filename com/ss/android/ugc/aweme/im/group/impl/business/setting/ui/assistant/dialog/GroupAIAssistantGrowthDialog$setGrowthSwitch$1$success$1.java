package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog;

import X.C1750190vXK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.dialog.GroupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1", f = "GroupAIAssistantGrowthDialog.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ boolean $enable;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1(boolean z, Continuation<? super GroupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1> continuation) {
        super(2, continuation);
        this.$enable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupAIAssistantGrowthDialog$setGrowthSwitch$1$success$1(this.$enable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            boolean z2 = this.$enable;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            try {
                BaseResponse pushSettingItem = PlatformAbility.LIZIZ.getSettings().setPushSettingItem("im_group_assistant_optimize_switch", z2 ? 1 : 0);
                if (pushSettingItem != null) {
                    if (pushSettingItem.status_code != 0) {
                        z = false;
                    }
                    if (z) {
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setGroupAIOptimizeSwitch(z2 ? 1 : 0);
                    }
                    IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boxing.boxBoolean(z));
                } else {
                    IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boxing.boxBoolean(false));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.uti.GroupAIHelper", "updateOptimizeSwitch", "java/lang/Exception", ProfileManager.VERSION);
                IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boxing.boxBoolean(false));
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
