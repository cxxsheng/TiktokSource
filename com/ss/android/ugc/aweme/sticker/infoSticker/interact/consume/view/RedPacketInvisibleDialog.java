package com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.view;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RedPacketInvisibleDialog extends Dialog {
    public void com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RedPacketInvisibleDialog redPacketInvisibleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(redPacketInvisibleDialog, false);
        }
        redPacketInvisibleDialog.com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RedPacketInvisibleDialog redPacketInvisibleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(redPacketInvisibleDialog, true);
        }
        redPacketInvisibleDialog.com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RedPacketInvisibleDialog redPacketInvisibleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(redPacketInvisibleDialog, false);
        }
        redPacketInvisibleDialog.com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_view_RedPacketInvisibleDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketInvisibleDialog(Context context) {
        super(context, R.style.__res_0x7f1204f7);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(R.layout.__res_0x7f0d0283);
        setCancelable(false);
    }
}
