package com.minigame.merge.miniapp.game.follow;

import X.C1261570ipE;
import X.C1420605aT;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FollowSuccDialog extends Dialog {
    public static final C1420605aT Companion = new Object() { // from class: X.05aT
    };
    public final int mDialogHeight;
    public final int mDialogWidth;
    public final float mDisplayRadius;
    public long mDisplayTime;
    public final ViewGroup.LayoutParams mLayoutParams;
    public final long showTime;
    public final String toastStr;

    public void com_minigame_merge_miniapp_game_follow_FollowSuccDialog__hide$___twin___() {
        super.hide();
    }

    public void com_minigame_merge_miniapp_game_follow_FollowSuccDialog__onStart$___twin___() {
        INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_minigame_merge_miniapp_game_follow_FollowSuccDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final long getShowTime() {
        return this.showTime;
    }

    public final String getToastStr() {
        return this.toastStr;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FollowSuccDialog followSuccDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(followSuccDialog, false);
        }
        followSuccDialog.com_minigame_merge_miniapp_game_follow_FollowSuccDialog__hide$___twin___();
    }

    public static void com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FollowSuccDialog followSuccDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(followSuccDialog, true);
        }
        followSuccDialog.com_minigame_merge_miniapp_game_follow_FollowSuccDialog__onStart$___twin___();
    }

    public static void com_minigame_merge_miniapp_game_follow_FollowSuccDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FollowSuccDialog followSuccDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(followSuccDialog, false);
        }
        followSuccDialog.com_minigame_merge_miniapp_game_follow_FollowSuccDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        long j = this.showTime;
        if (j > 0) {
            this.mDisplayTime = j;
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.05aS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        }, this.mDisplayTime);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowSuccDialog(Context context, String str, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.toastStr = str;
        this.showTime = j;
        int iDip2px = DensityUtil.dip2px(context, 200.0f);
        this.mDialogWidth = iDip2px;
        int iDip2px2 = DensityUtil.dip2px(context, 80.0f);
        this.mDialogHeight = iDip2px2;
        this.mDisplayTime = 800L;
        this.mDisplayRadius = DensityUtil.dip2px(context, 8.0f);
        this.mLayoutParams = new ViewGroup.LayoutParams(iDip2px, iDip2px2);
        setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2565, (ViewGroup) null));
        TextView textView = (TextView) findViewById(R.id.qzd);
        if (textView != null) {
            textView.setText(str == null ? "" : str);
        }
        setCancelable(false);
    }
}
