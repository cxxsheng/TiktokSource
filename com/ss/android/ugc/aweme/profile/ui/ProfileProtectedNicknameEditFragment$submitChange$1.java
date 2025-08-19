package com.ss.android.ugc.aweme.profile.ui;

import X.C2283181EIf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.UserResponse;
import com.ss.android.ugc.aweme.profile.api.EditUserApi;
import com.ss.android.ugc.aweme.profile.model.DialogStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.ProfileProtectedNicknameEditFragment$submitChange$1", f = "ProfileProtectedNicknameEditFragment.kt", i = {}, l = {184, 186, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ProfileProtectedNicknameEditFragment$submitChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ C2283181EIf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileProtectedNicknameEditFragment$submitChange$1(C2283181EIf c2283181EIf, Continuation<? super ProfileProtectedNicknameEditFragment$submitChange$1> continuation) {
        super(2, continuation);
        this.this$0 = c2283181EIf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileProtectedNicknameEditFragment$submitChange$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        boolean zIsChecked;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.ProfileProtectedNicknameEditFragment$submitChange$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            String strUV = this.this$0.uV();
            if (strUV == null) {
                return Unit.INSTANCE;
            }
            C2283181EIf c2283181EIf = this.this$0;
            boolean z = false;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, FormatExtensionKtKt.toJSONString(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("protected_nickname", strUV)))));
            DuxCheckBox duxCheckBox = c2283181EIf.e;
            if (duxCheckBox != null) {
                zIsChecked = duxCheckBox.isChecked();
            } else {
                zIsChecked = false;
            }
            if (zIsChecked) {
                mapMutableMapOf.put("nickname", strUV);
            }
            UserResponse userResponseLIZIZ = EditUserApi.LIZIZ(mapMutableMapOf);
            if (userResponseLIZIZ.getToastBackInfo() == null) {
                z = true;
            }
            if (z) {
                str = "succss";
            } else {
                str = "";
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("protected_name_modify_result", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", str)), "com.ss.android.ugc.aweme.profile.util.ProtectedNameMobUtil", "com.ss.android.ugc.aweme.profile.util.ProtectedNameMobUtil", "mobSubmitResult", "(Z)V", "0");
            if (userResponseLIZIZ.status_code == 3002185) {
                DialogStruct dialogStruct = userResponseLIZIZ.getDialogStruct();
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getMain(), new ProfileProtectedNicknameEditFragment$showCertifyToast$2(dialogStruct, c2283181EIf, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (userResponseLIZIZ.getToastBackInfo() != null) {
                Intrinsics.checkNotNull(userResponseLIZIZ);
                this.label = 2;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new ProfileProtectedNicknameEditFragment$handleSubmitSuccess$2(userResponseLIZIZ, c2283181EIf, strUV, null), this);
                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objWithContext = Unit.INSTANCE;
                }
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        Result.m1866constructorimpl(null);
        objCreateFailure = null;
        C2283181EIf c2283181EIf2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            this.L$0 = objCreateFailure;
            this.label = 3;
            c2283181EIf2.getClass();
            if (BuildersKt.withContext(Dispatchers.getMain(), new ProfileProtectedNicknameEditFragment$handleSubmitError$2(thM1869exceptionOrNullimpl, c2283181EIf2, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
