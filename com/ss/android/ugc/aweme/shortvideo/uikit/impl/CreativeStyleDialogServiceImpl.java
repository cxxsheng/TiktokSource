package com.ss.android.ugc.aweme.shortvideo.uikit.impl;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1388040m7D;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CreativeStyleDialogServiceImpl implements InterfaceC1388040m7D {

    /* loaded from: classes23.dex */
    public static final class InvisiblePixelDialog extends Dialog {
        public void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InvisiblePixelDialog invisiblePixelDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(invisiblePixelDialog, false);
            }
            invisiblePixelDialog.com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InvisiblePixelDialog invisiblePixelDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(invisiblePixelDialog, true);
            }
            invisiblePixelDialog.com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InvisiblePixelDialog invisiblePixelDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(invisiblePixelDialog, false);
            }
            invisiblePixelDialog.com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleDialogServiceImpl$InvisiblePixelDialog__onStop$___twin___();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvisiblePixelDialog(Context context) {
            super(context, R.style.__res_0x7f1204a2);
            Intrinsics.checkNotNullParameter(context, "context");
            setContentView(R.layout.__res_0x7f0d0282);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017d  */
    @Override // X.InterfaceC1388040m7D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC428000Gjb LIZ(final android.content.Context r10, final X.C1DRD r11) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.uikit.impl.CreativeStyleDialogServiceImpl.LIZ(android.content.Context, X.1DRD):X.0Gjb");
    }
}
