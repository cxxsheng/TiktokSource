package com.ss.android.ugc.aweme.tc21;

import X.C1102804Cx;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public abstract class BaseShareDialog extends Dialog {
    public FrameLayout contentView;
    public ImageView ivClose;

    public void com_ss_android_ugc_aweme_tc21_BaseShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tc21_BaseShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tc21_BaseShareDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract int getContentView();

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public abstract boolean isCanceledOnTouchOutside();

    public abstract void onClose();

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void initView() throws Throwable {
        View viewFindViewById = findViewById(R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.ivClose = imageView;
        FrameLayout frameLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_APP));
        View viewFindViewById2 = findViewById(R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.contentView = (FrameLayout) viewFindViewById2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext().getApplicationContext());
        int contentView = getContentView();
        FrameLayout frameLayout2 = this.contentView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            frameLayout = frameLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, contentView, frameLayout, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseShareDialog(Context context) {
        super(context, R.style.share_base_dialog);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BaseShareDialog baseShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseShareDialog, false);
        }
        baseShareDialog.com_ss_android_ugc_aweme_tc21_BaseShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BaseShareDialog baseShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseShareDialog, true);
        }
        baseShareDialog.com_ss_android_ugc_aweme_tc21_BaseShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tc21_BaseShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BaseShareDialog baseShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseShareDialog, false);
        }
        baseShareDialog.com_ss_android_ugc_aweme_tc21_BaseShareDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(C1102804Cx.LIZ(getContext(), 295.0f), -2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext().getApplicationContext()), R.layout.__res_0x7f0d33a1, frameLayout, true);
        setContentView(frameLayout);
        setCanceledOnTouchOutside(isCanceledOnTouchOutside());
        initView();
        FrameLayout frameLayout2 = this.contentView;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            frameLayout2 = null;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout2, new Runnable() { // from class: X.04tj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Window window = this.a.getWindow();
                if (window != null) {
                    window.setWindowAnimations(R.style.share_base_dialog_no_enter_anim);
                }
            }
        }, 500L);
    }

    public final void viewPressedAlpha(View view, final float f, final float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.04tk
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    view2.setAlpha(f);
                    return false;
                }
                view2.setAlpha(f2);
                return false;
            }
        });
    }

    public static /* synthetic */ void viewPressedAlpha$default(BaseShareDialog baseShareDialog, View view, float f, float f2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = 1.0f;
            }
            if ((i & 4) != 0) {
                f2 = 0.75f;
            }
            baseShareDialog.viewPressedAlpha(view, f, f2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: viewPressedAlpha");
    }
}
