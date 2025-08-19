package com.ss.android.ugc.aweme.music.uipack;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DeleteLocalMusicDialog extends AppCompatDialog {
    public Function0<Unit> deleteListener;
    public String filePath;
    public Button mBtnCancel;
    public Button mBtnConfirm;
    public Context mContext;
    public View mRootView;
    public DmtTextView mTitle;

    public final String getFilePath() {
        return this.filePath;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public DeleteLocalMusicDialog(Context context) {
        super(context);
        this.mContext = context;
    }

    public final void setOnDeleteClickListener(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.deleteListener = block;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.__res_0x7f0d0b78, (ViewGroup) null);
        this.mRootView = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        setContentView(viewInflate);
        View view = this.mRootView;
        Intrinsics.checkNotNull(view);
        this.mTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._13__res_0x7f0ab682);
        View view2 = this.mRootView;
        Intrinsics.checkNotNull(view2);
        this.mBtnCancel = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fu0);
        View view3 = this.mRootView;
        Intrinsics.checkNotNull(view3);
        this.mBtnConfirm = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.fu2);
        Button button = this.mBtnCancel;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 3219));
        }
        Button button2 = this.mBtnConfirm;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS40S0100000_2(this, 3220));
        }
    }
}
