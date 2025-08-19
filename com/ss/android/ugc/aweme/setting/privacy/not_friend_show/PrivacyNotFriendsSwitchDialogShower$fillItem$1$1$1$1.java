package com.ss.android.ugc.aweme.setting.privacy.not_friend_show;

import android.app.Dialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.privacy.not_friend_show.PrivacyNotFriendsSwitchDialogShower$fillItem$1$1$1$1", f = "PrivacyNotFriendsSwitchDialog.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PrivacyNotFriendsSwitchDialogShower$fillItem$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ISettingControlItemDialog $dialog;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyNotFriendsSwitchDialogShower$fillItem$1$1$1$1(ISettingControlItemDialog iSettingControlItemDialog, Continuation<? super PrivacyNotFriendsSwitchDialogShower$fillItem$1$1$1$1> continuation) {
        super(2, continuation);
        this.$dialog = iSettingControlItemDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivacyNotFriendsSwitchDialogShower$fillItem$1$1$1$1(this.$dialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Dialog dialog;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    obj2 = (ISettingControlItemDialog) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                obj2 = this.$dialog;
                this.L$0 = obj2;
                this.label = 1;
                if (DelayKt.delay(32L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Unit unit = null;
            if (obj2 instanceof Dialog) {
                dialog = (Dialog) obj2;
            } else {
                dialog = null;
            }
            if (dialog != null) {
                dialog.dismiss();
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.pri.not_friend_show.PrivacyNotFriendsSwitchDialogShower$fillItem$1$1$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
