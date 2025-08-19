package com.minigame.merge.miniapp.titlemenu.more;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsDialog extends Dialog {
    public boolean showBackHome;

    public void com_minigame_merge_miniapp_titlemenu_more_AbsDialog__hide$___twin___() {
        super.hide();
    }

    public void com_minigame_merge_miniapp_titlemenu_more_AbsDialog__onStart$___twin___() {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_minigame_merge_miniapp_titlemenu_more_AbsDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract void dismissDirectly();

    public abstract MenuItemStyle getMenuStyle();

    public abstract boolean getShowAllBtn();

    @Override // android.app.Dialog
    public void hide() {
        com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public abstract void notifyDataSetChanged();

    public abstract void notifyDataSetChanged(List<? extends BdpMenuItem<?>> list);

    @Override // android.app.Dialog
    public void onStart() {
        com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getShowBackHome() {
        return this.showBackHome;
    }

    public AbsDialog setShowBackHome(boolean z) {
        this.showBackHome = z;
        return this;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AbsDialog absDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(absDialog, false);
        }
        absDialog.com_minigame_merge_miniapp_titlemenu_more_AbsDialog__hide$___twin___();
    }

    public static void com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AbsDialog absDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(absDialog, true);
        }
        absDialog.com_minigame_merge_miniapp_titlemenu_more_AbsDialog__onStart$___twin___();
    }

    public static void com_minigame_merge_miniapp_titlemenu_more_AbsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AbsDialog absDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(absDialog, false);
        }
        absDialog.com_minigame_merge_miniapp_titlemenu_more_AbsDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
