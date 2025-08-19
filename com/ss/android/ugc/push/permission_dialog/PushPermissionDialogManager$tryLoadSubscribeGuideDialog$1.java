package com.ss.android.ugc.push.permission_dialog;

import X.C15G0;
import X.InterfaceC20532515Fw;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse;
import com.ss.android.ugc.push.permission_dialog.subscribe.SubscribeDialogFragment;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager$tryLoadSubscribeGuideDialog$1", f = "PushPermissionDialogManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class PushPermissionDialogManager$tryLoadSubscribeGuideDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC20532515Fw $requestCallback;
    public final /* synthetic */ C15G0 $subscribeGuideRequest;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionDialogManager$tryLoadSubscribeGuideDialog$1(C15G0 c15g0, InterfaceC20532515Fw interfaceC20532515Fw, Continuation<? super PushPermissionDialogManager$tryLoadSubscribeGuideDialog$1> continuation) {
        super(2, continuation);
        this.$subscribeGuideRequest = c15g0;
        this.$requestCallback = interfaceC20532515Fw;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushPermissionDialogManager$tryLoadSubscribeGuideDialog$1(this.$subscribeGuideRequest, this.$requestCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        JSONObject jSONObject;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PushPermissionDialogPuller.PushPermissionInterface pushPermissionInterface = PushPermissionDialogPuller.LIZ;
            C15G0 c15g0 = this.$subscribeGuideRequest;
            String str = c15g0.LIZIZ;
            PermissionType permissionType = PermissionType.PERMISSION_TYPE_CUSTOMIZED;
            ExecutorService executorService = PushPermissionDialogManager.LIZ;
            JSONObject jSONObject2 = c15g0.LJI;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            String strOptString = jSONObject2.optString("string_features", "");
            try {
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(strOptString);
                }
                jSONObject.put("nick_name", c15g0.LIZLLL);
                jSONObject.put("image_url", c15g0.LJ);
                jSONObject.put("object_id", c15g0.LJFF);
                jSONObject.put("enable_skip_permission_fc", ProfileManager.VERSION);
                jSONObject2.put("string_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pus32", "createTriggerDataForSubscribe", "org/json/JSONException", ProfileManager.VERSION);
            }
            final PushPermissionGuideResponse pushPermissionGuideResponseLIZLLL = PushPermissionDialogPuller.LIZLLL(str, permissionType, jSONObject2);
            if (pushPermissionGuideResponseLIZLLL == null) {
                TransmitHandler transmitHandler = PushPermissionDialogManager.LIZIZ;
                final InterfaceC20532515Fw interfaceC20532515Fw = this.$requestCallback;
                final C15G0 c15g02 = this.$subscribeGuideRequest;
                transmitHandler.post(new Runnable() { // from class: X.15Fx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        interfaceC20532515Fw.LIZ(0, false);
                        C15GE.LJFF(c15g02, "show_failed", "empty_data");
                    }
                });
            } else {
                TransmitHandler transmitHandler2 = PushPermissionDialogManager.LIZIZ;
                final C15G0 c15g03 = this.$subscribeGuideRequest;
                final InterfaceC20532515Fw interfaceC20532515Fw2 = this.$requestCallback;
                transmitHandler2.post(new Runnable() { // from class: X.15Fv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        FragmentActivity fragmentActivity;
                        Activity validTopActivity = ActivityStack.getValidTopActivity();
                        if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null && !fragmentActivity.isFinishing()) {
                            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            ExecutorService executorService2 = PushPermissionDialogManager.LIZ;
                            C15G0 subscribeGuideRequest = c15g03;
                            PushPermissionGuideResponse pushPermissionGuideData = pushPermissionGuideResponseLIZLLL;
                            InterfaceC20532515Fw requestCallback = interfaceC20532515Fw2;
                            Intrinsics.checkNotNullParameter(subscribeGuideRequest, "subscribeGuideRequest");
                            Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
                            Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
                            SubscribeDialogFragment subscribeDialogFragment = new SubscribeDialogFragment();
                            subscribeDialogFragment.setDialogParams(pushPermissionGuideData, subscribeGuideRequest, requestCallback);
                            subscribeDialogFragment.show(supportFragmentManager, "SubscribeDialogFragment");
                            return;
                        }
                        interfaceC20532515Fw2.LIZ(0, false);
                        C15GE.LJFF(c15g03, "show_failed", "invalid_fragmentManager");
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
