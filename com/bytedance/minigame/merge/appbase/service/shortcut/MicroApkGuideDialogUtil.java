package com.bytedance.minigame.merge.appbase.service.shortcut;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.DialogConfig;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.MultiSpanView;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.SingleSpanView;
import com.bytedance.minigame.merge.appbase.service.shortcut.dialog.TextSpan;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes4.dex */
public class MicroApkGuideDialogUtil {
    public static int CANCEL = 0;
    public static int INSTALL = 1;

    public interface OnMicroApkDialogEventListener {
        void onClickEvent(int i);

        void onDialogShow();
    }

    public static Dialog showDialog(BdpAppContext bdpAppContext, OnMicroApkDialogEventListener onMicroApkDialogEventListener) {
        return showDialogInternal(bdpAppContext.getCurrentActivity(), onMicroApkDialogEventListener);
    }

    public static Dialog showDialogInternal(Activity activity, final OnMicroApkDialogEventListener onMicroApkDialogEventListener) {
        SingleSpanView singleSpanView = new SingleSpanView(DialogConfig.createDefaultTitle(activity, ResUtils.getString(R.string.__res_0x7f115cac)));
        MultiSpanView multiSpanView = new MultiSpanView(DialogConfig.createDefaultContent(activity, new String[]{ResUtils.getString(R.string.__res_0x7f115cab)}), true, 17);
        TextSpan.Builder builder = new TextSpan.Builder();
        builder.setText(ResUtils.getString(R.string.__res_0x7f115caa));
        builder.setTextColor(ResUtils.getColor(R.color.__res_0x7f0604cc));
        builder.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
        SingleSpanView singleSpanView2 = new SingleSpanView(builder.build());
        TextSpan.Builder builder2 = new TextSpan.Builder();
        builder2.setText(ResUtils.getString(R.string.__res_0x7f115ca9));
        builder2.setTextSize(ResUtils.getDimension(R.dimen.__res_0x7f070107));
        builder2.setTextColor(ResUtils.getColor(R.color.__res_0x7f0604cc));
        return ShortcutDialogHandler.showDialogByConfig(new DialogConfig(singleSpanView, multiSpanView, activity, singleSpanView2, new SingleSpanView(builder2.build())), new ShortcutDialogHandler.CallBackListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkGuideDialogUtil.1
            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.CallBackListener
            public void mobEvent() {
                OnMicroApkDialogEventListener onMicroApkDialogEventListener2 = onMicroApkDialogEventListener;
                if (onMicroApkDialogEventListener2 != null) {
                    onMicroApkDialogEventListener2.onDialogShow();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.CallBackListener
            public void cancel() {
                OnMicroApkDialogEventListener onMicroApkDialogEventListener2 = onMicroApkDialogEventListener;
                if (onMicroApkDialogEventListener2 != null) {
                    onMicroApkDialogEventListener2.onClickEvent(MicroApkGuideDialogUtil.CANCEL);
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.CallBackListener
            public void confirm() {
                OnMicroApkDialogEventListener onMicroApkDialogEventListener2 = onMicroApkDialogEventListener;
                if (onMicroApkDialogEventListener2 != null) {
                    onMicroApkDialogEventListener2.onClickEvent(MicroApkGuideDialogUtil.INSTALL);
                }
            }
        });
    }
}
