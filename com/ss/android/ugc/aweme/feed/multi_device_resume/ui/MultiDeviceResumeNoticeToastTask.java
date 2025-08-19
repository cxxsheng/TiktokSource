package com.ss.android.ugc.aweme.feed.multi_device_resume.ui;

import X.AbstractC1679530thM;
import X.C112J;
import X.C1679940ti1;
import X.C856600XcF;
import X.InterfaceC2285111EPq;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.constant.MDRClientType;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeRepo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S1201000_13;
import kotlin.jvm.internal.ALambdaS55S1000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeNoticeToastTask extends AbstractC1679530thM {
    @Override // X.AbstractC1679530thM, X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        final int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        super.showPopView(context, wrapper);
        final FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        String str = (String) PopViewManager.LIZLLL(MiPushMessage.KEY_TITLE);
        Integer num = (Integer) PopViewManager.LIZLLL("from_device_type");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        final String str2 = (String) PopViewManager.LIZLLL("enter_from");
        if (str2 == null) {
            str2 = "";
        }
        View.OnClickListener onClickListener = (View.OnClickListener) PopViewManager.LIZLLL("on_resume");
        final View.OnClickListener onClickListener2 = (View.OnClickListener) PopViewManager.LIZLLL("on_cancel");
        Function1 function1 = (Function1) PopViewManager.LIZLLL("ref_callback");
        final Function0 function0 = (Function0) PopViewManager.LIZLLL("on_dismiss");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        final DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivityLIZJ, new NoticeBiz() { // from class: X.19DU
        });
        ImageView imageView = new ImageView(fragmentActivityLIZJ);
        imageView.setImageTintList(ContextCompat.getColorStateList(fragmentActivityLIZJ, R.color.TextReverse));
        imageView.setImageResource(R.drawable.__res_0x7f082d4d);
        builder.setLeftView(imageView);
        builder.setLeftTextAttrs(new ALambdaS55S1000000_4(str, 3));
        builder.setRightIconAttrs(new Function1<ImageView, Unit>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.ui.MultiDeviceResumeNoticeToastTask$showPopView$notice$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView2) {
                final ImageView imageView3 = imageView2;
                Intrinsics.checkNotNullParameter(imageView3, "<this>");
                imageView3.setImageResource(R.drawable.__res_0x7f082ecd);
                DrawableCompat.setTint(imageView3.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.TextReverse));
                final DuxPopupNotice.Builder builder2 = builder;
                final View.OnClickListener onClickListener3 = onClickListener2;
                final String str3 = str2;
                final int i = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new View.OnClickListener() { // from class: X.0M0q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC565730M0q.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC565730M0q viewOnClickListenerC565730M0q, View view) {
                        DuxPopupNotice popupNoticeDelegate = builder2.getPopupNoticeDelegate();
                        String simpleName = null;
                        if (popupNoticeDelegate != null) {
                            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                        }
                        View.OnClickListener onClickListener4 = onClickListener3;
                        if (onClickListener4 != null) {
                            onClickListener4.onClick(imageView3);
                        }
                        C1679480thH.LJIL(i, str3, "close");
                        Keva keva = MultiDeviceResumeRepo.LIZ;
                        MultiDeviceResumeRepo.LIZIZ();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC565730M0q.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mul7.ui.MultiDeviceResumeNoticeToastTask$showPopView$notice$1$3$1", "com_ss_android_ugc_aweme_feed_multi_device_resume_ui_MultiDeviceResumeNoticeToastTask$showPopView$notice$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return Unit.INSTANCE;
            }
        });
        builder.setRightTextAttrs(new ALambdaS18S1201000_13(builder, onClickListener, str2, iIntValue, 0));
        builder.setLeftSubTitle("可在“播放设置”关闭");
        builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0ezd
            @Override // X.InterfaceC2285111EPq
            public final void LIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZLLL(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                wrapper.LJ();
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZJ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                wrapper.LIZIZ();
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        builder.setUseButtonStyleAtEnd(true);
        builder.setOutsideTouchable(true);
        builder.setDuration(MultiDeviceResumeExperiment.LIZJ().LJFF());
        final DuxPopupNotice duxPopupNoticeBuild = builder.build();
        duxPopupNoticeBuild.show();
        if (function1 != null) {
            function1.invoke(new Object(duxPopupNoticeBuild) { // from class: X.0thQ
            });
        }
        MDRClientType.Companion.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_toast_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", str2), TuplesKt.to("toast_type", "play"), TuplesKt.to("continued_broadcast_from", C1679940ti1.LIZ(iIntValue)), TuplesKt.to("is_success", "success")), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportToastShow", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
