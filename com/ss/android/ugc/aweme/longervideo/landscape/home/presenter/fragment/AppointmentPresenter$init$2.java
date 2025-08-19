package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.AppointmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.AppointmentPresenter$init$2", f = "AppointmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AppointmentPresenter$init$2 extends SuspendLambda implements Function2<LVideoMetaAppointmentInfo, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AppointmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentPresenter$init$2(AppointmentPresenter appointmentPresenter, Continuation<? super AppointmentPresenter$init$2> continuation) {
        super(2, continuation);
        this.this$0 = appointmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppointmentPresenter$init$2 appointmentPresenter$init$2 = new AppointmentPresenter$init$2(this.this$0, continuation);
        appointmentPresenter$init$2.L$0 = obj;
        return appointmentPresenter$init$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LVideoMetaAppointmentInfo lVideoMetaAppointmentInfo, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(lVideoMetaAppointmentInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        final long jLongValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LVideoMetaAppointmentInfo lVideoMetaAppointmentInfo = (LVideoMetaAppointmentInfo) this.L$0;
            Long lLJ = lVideoMetaAppointmentInfo.LJ();
            if (lLJ != null) {
                AppointmentPresenter appointmentPresenter = this.this$0;
                ((TextView) appointmentPresenter.getQuery().find(R.id.a3i).view()).setText(appointmentPresenter.v.LIZLLL(lLJ.longValue()));
            }
            Boolean boolLJFF = lVideoMetaAppointmentInfo.LJFF();
            if (boolLJFF != null) {
                final AppointmentPresenter appointmentPresenter2 = this.this$0;
                final boolean zBooleanValue = boolLJFF.booleanValue();
                TextView textView = (TextView) appointmentPresenter2.w.getValue();
                if (zBooleanValue) {
                    str = "已预约";
                } else {
                    str = "预约";
                }
                textView.setText(str);
                final String strLIZJ = lVideoMetaAppointmentInfo.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                Long lLIZLLL = lVideoMetaAppointmentInfo.LIZLLL();
                if (lLIZLLL != null) {
                    jLongValue = lLIZLLL.longValue();
                } else {
                    jLongValue = 1;
                }
                final DuxButton duxButton = (DuxButton) appointmentPresenter2.w.getValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new View.OnClickListener() { // from class: X.05On
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1387805On.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1387805On viewOnClickListenerC1387805On, View view) {
                        String simpleName;
                        if (!NoDoubleClickUtils.isDoubleClick(duxButton)) {
                            if (!AccountProxyService.userService().isLogin()) {
                                FragmentActivity fragmentActivityActivity = appointmentPresenter2.getQContext().activity();
                                Bundle bundle = new Bundle();
                                final AppointmentPresenter appointmentPresenter3 = appointmentPresenter2;
                                final String str2 = strLIZJ;
                                final long j = jLongValue;
                                final boolean z = zBooleanValue;
                                AccountProxyService.showLogin(fragmentActivityActivity, "related_video_page", "appointment", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.05Oo
                                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                    public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                                    }

                                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                    public final void onResultOK() {
                                        appointmentPresenter3.LLLIILIL(j, str2, !z);
                                    }
                                });
                            } else {
                                appointmentPresenter2.LLLIILIL(jLongValue, strLIZJ, !zBooleanValue);
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1387805On.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.AppointmentPresenter$init$2$invokeSuspend$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_AppointmentPresenter$init$2$invokeSuspend$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
