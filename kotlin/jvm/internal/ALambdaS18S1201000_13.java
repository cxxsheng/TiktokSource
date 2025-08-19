package kotlin.jvm.internal;

import X.C0MYS;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeRepo;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ALambdaS18S1201000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1201000_13 aLambdaS18S1201000_13, Object obj) throws Resources.NotFoundException {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.LIZ(R.style.__res_0x7f1201a0);
        duxButton.setText("播放");
        final DuxPopupNotice.Builder builder = (DuxPopupNotice.Builder) aLambdaS18S1201000_13.l2;
        final View.OnClickListener onClickListener = (View.OnClickListener) aLambdaS18S1201000_13.l1;
        final String str = aLambdaS18S1201000_13.s0;
        final int i = aLambdaS18S1201000_13.i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new View.OnClickListener() { // from class: X.0M0r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC565740M0r.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC565740M0r viewOnClickListenerC565740M0r, View view) throws JSONException {
                DuxPopupNotice popupNoticeDelegate = builder.getPopupNoticeDelegate();
                if (popupNoticeDelegate != null) {
                    popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                }
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                C1679480thH.LJIL(i, str, "btn");
                MultiDeviceResumeRepo.LIZ.storeInt("passive_notice_deny_times", Integer.MIN_VALUE);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", 0);
                String simpleName = null;
                MonitorUtils.monitorEvent("continued_broadcast_click_play", jSONObject, null, null);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC565740M0r.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mul7.ui.MultiDeviceResumeNoticeToastTask$showPopView$notice$1$4$1", "com_ss_android_ugc_aweme_feed_multi_device_resume_ui_MultiDeviceResumeNoticeToastTask$showPopView$notice$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1201000_13 aLambdaS18S1201000_13, Object obj) {
        RecallTextState setState = (RecallTextState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new RecallTextState(((RecallTextCellLogic) aLambdaS18S1201000_13.l2).getCurrentMessage(), aLambdaS18S1201000_13.s0, aLambdaS18S1201000_13.i3, ((RecallTextCellLogic) aLambdaS18S1201000_13.l2).getCurrentMessage().isSelf(), Integer.valueOf(((C0MYS) aLambdaS18S1201000_13.l1).LJII), ((RecallTextCellLogic) aLambdaS18S1201000_13.l2).getCellInteract().LJFF());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1201000_13(RecallTextCellLogic recallTextCellLogic, String str, int i, C0MYS c0mys, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = recallTextCellLogic;
        this.s0 = str;
        this.i3 = i;
        this.l1 = c0mys;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1201000_13(DuxPopupNotice.Builder builder, View.OnClickListener onClickListener, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = builder;
        this.l1 = onClickListener;
        this.s0 = str;
        this.i3 = i;
    }
}
