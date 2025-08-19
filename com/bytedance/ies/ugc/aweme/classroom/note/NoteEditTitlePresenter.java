package com.bytedance.ies.ugc.aweme.classroom.note;

import X.C0FT3;
import Y.ACListenerS21S0200000_8;
import Y.ADListenerS700S0100000_8;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.DialogType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class NoteEditTitlePresenter extends NoteEditBasePresenter {
    public final C0FT3 r = new OnBackPressedCallback() { // from class: X.0FT3
        @Override // androidx.activity.OnBackPressedCallback
        public final void handleOnBackPressed() {
            if (!this.LIZ.x0().hl1().isSuccessCommit()) {
                this.LIZ.y0();
            }
            try {
                C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteEditTitlePresenter$backPressedCallback$1", "com_bytedance_ies_ugc_aweme_classroom_note_NoteEditTitlePresenter$backPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        {
            super(true);
        }
    };

    public final void y0() {
        x0().ml1(DialogType.LEAVE_CONFIRM);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(QPresenterKt.getContext(this));
        duxAlertDialogBuilder.title("确定要退出笔记吗？");
        duxAlertDialogBuilder.message("当前笔记暂未保存");
        duxAlertDialogBuilder.horizontalButton();
        duxAlertDialogBuilder.negativeButton("我再想想", new ALambdaS945S0100000_8(this, 16));
        duxAlertDialogBuilder.positiveButton("确定", new ALambdaS945S0100000_8(this, 17));
        duxAlertDialogBuilder.cancelable(true);
        duxAlertDialogBuilder.onDismiss(new ADListenerS700S0100000_8(this, 1));
        duxAlertDialogBuilder.show();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.note.NoteEditBasePresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        FragmentActivity activity;
        super.s0(qModel);
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && !activity.isFinishing() && !activity.isDestroyed() && fragment.isAdded() && !fragment.isDetached() && !fragment.isRemoving()) {
            activity.getOnBackPressedDispatcher().addCallback(c0(), this.r);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bj8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS21S0200000_8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 7));
    }
}
