package com.ss.android.ugc.push.permission_dialog.unionview;

import X.C0I0U;
import X.C447300HZd;
import android.app.Activity;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.modelview.PushNoticeAction;
import com.ss.android.ugc.push.permission_dialog.modelview.UnSelectGuideModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.unionview.GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1", f = "GoogleDialogGuideLoadStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ IPushPermissionGuideData $uiComponent;
    public int label;
    public final /* synthetic */ C0I0U this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1(IPushPermissionGuideData iPushPermissionGuideData, Activity activity, C0I0U c0i0u, Continuation<? super GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1> continuation) {
        super(2, continuation);
        this.$uiComponent = iPushPermissionGuideData;
        this.$activity = activity;
        this.this$0 = c0i0u;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1(this.$uiComponent, this.$activity, this.this$0, continuation);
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
            final UnSelectGuideModel unSelectGuideModel = (UnSelectGuideModel) this.$uiComponent.LJJIIJ(UnSelectGuideModel.class);
            CrashlyticsWrapper.log(4, "GoogleDialogGuideLoadStrategy", "preCheckGoogleCustomSysAlertDialogStatus");
            if (C447300HZd.LIZ.LJII(this.$activity).isSupportGoogleCustomAlertDialog) {
                final Activity activity = this.$activity;
                final C0I0U c0i0u = this.this$0;
                final IPushPermissionGuideData iPushPermissionGuideData = this.$uiComponent;
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0I0Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String title;
                        String text;
                        String pushTitle;
                        String pushContent;
                        PushNoticeAction pushAction;
                        PushNoticeAction pushAction2;
                        final C0I0U c0i0u2 = c0i0u;
                        final IPushPermissionGuideData iPushPermissionGuideData2 = iPushPermissionGuideData;
                        RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: X.0I0R
                            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                            public final void onUserReject() {
                                CrashlyticsWrapper.log(4, "GoogleDialogGuideLoadStrategy", "[onUserReject]");
                                IPushPermissionRequestCallback iPushPermissionRequestCallback = c0i0u2.LIZIZ;
                                if (iPushPermissionRequestCallback != null) {
                                    iPushPermissionRequestCallback.onPermissionDenied();
                                }
                            }

                            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                            public final void onUserAgree(boolean z) {
                                CrashlyticsWrapper.log(4, "GoogleDialogGuideLoadStrategy", "[onUserAgree]");
                                if (z) {
                                    IPushPermissionRequestCallback iPushPermissionRequestCallback = c0i0u2.LIZIZ;
                                    if (iPushPermissionRequestCallback != null) {
                                        iPushPermissionRequestCallback.onPermissionGranted();
                                        return;
                                    }
                                    return;
                                }
                                Activity activityLIZ = c0i0u2.LIZ();
                                final IPushPermissionGuideData iPushPermissionGuideData3 = iPushPermissionGuideData2;
                                final C0I0U c0i0u3 = c0i0u2;
                                TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0I0S
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C15GI.LJIIL(iPushPermissionGuideData3, null, null, null, c0i0u3.LIZIZ);
                                    }
                                });
                            }

                            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                            public final void onRequestResult(boolean z, String str) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[onRequestResult]result:");
                                sb.append(z);
                                sb.append(",msg:");
                                sb.append(str);
                                CrashlyticsWrapper.log(4, "GoogleDialogGuideLoadStrategy", StringBuilderCache.release(sb));
                                if (!z) {
                                    c0i0u2.getClass();
                                    c0i0u2.LIZIZ();
                                } else {
                                    c0i0u2.getClass();
                                }
                                C0I1O.LIZ().storeBoolean("last_show_result_google_dialog", z);
                            }
                        };
                        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d2c21, (ViewGroup) null);
                        boolean zLIZ = false;
                        if (viewInflate != null) {
                            UnSelectGuideModel unSelectGuideModel2 = unSelectGuideModel;
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sce);
                            if (unSelectGuideModel2 != null) {
                                title = unSelectGuideModel2.getTitle();
                            } else {
                                title = null;
                            }
                            textView.setText(title);
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.scc);
                            if (unSelectGuideModel2 != null) {
                                text = unSelectGuideModel2.getText();
                            } else {
                                text = null;
                            }
                            textView2.setText(text);
                            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u95);
                            if (unSelectGuideModel2 != null && (pushAction2 = unSelectGuideModel2.getPushAction()) != null) {
                                pushTitle = pushAction2.getPushTitle();
                            } else {
                                pushTitle = null;
                            }
                            textView3.setText(pushTitle);
                            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u8n);
                            if (unSelectGuideModel2 != null && (pushAction = unSelectGuideModel2.getPushAction()) != null) {
                                pushContent = pushAction.getPushContent();
                            } else {
                                pushContent = null;
                            }
                            textView4.setText(pushContent);
                            try {
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7__res_0x7f0a8ae6);
                                imageView.setImageBitmap(C460020Hu9.LIZLLL(BitmapFactory.decodeResource(imageView.getResources(), R.drawable.__res_0x7f0851c1)));
                                ((ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lal)).setBackgroundColor(0);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.unionview.GoogleDialogGuideLoadStrategy$requestPushPermissionByGoogleAlert$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        if (!c0i0u.LIZJ) {
                            QmiHandler.removeCallbacksAndMessages2(c0i0u.LIZLLL, null);
                            PushImpl pushImpl = C447300HZd.LIZ;
                            String scene = PermissionScene.SCENE_NEW_DEVICE_COLD_LAUNCH.getScene();
                            C447390HZm c447390HZmLIZ = C447410HZo.LIZ();
                            if (c447390HZmLIZ != null) {
                                zLIZ = c447390HZmLIZ.LIZ();
                            }
                            pushImpl.getClass();
                            PushServiceManager.get().getIPermissionBootExternalService().requestNotificationPermissionByGoogleAlert(scene, viewInflate, true, true, zLIZ, requestResultCallback);
                        }
                    }
                });
            } else {
                CrashlyticsWrapper.log(4, "GoogleDialogGuideLoadStrategy", "allowGoogleCustomSysAlertDialog false");
                this.this$0.getClass();
                this.this$0.LIZIZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
