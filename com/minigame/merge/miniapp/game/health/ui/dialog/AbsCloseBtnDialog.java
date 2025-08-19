package com.minigame.merge.miniapp.game.health.ui.dialog;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* loaded from: classes30.dex */
public class AbsCloseBtnDialog extends AbsDialog {
    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        super.onClick(view);
        if (R.id.imm == view.getId()) {
            dismissAllowingStateLoss();
        }
    }

    public Drawable buildCloseDrawable(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = context.getDrawable(R.drawable.__res_0x7f084852);
        if (drawable != null) {
            drawable.setColorFilter(855638016, PorterDuff.Mode.MULTIPLY);
            stateListDrawable.addState(new int[]{-16842919}, drawable);
        }
        Drawable drawable2 = context.getDrawable(R.drawable.__res_0x7f084852);
        if (drawable2 != null) {
            drawable2.setColorFilter(1711276032, PorterDuff.Mode.MULTIPLY);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, drawable2);
        }
        return stateListDrawable;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.imm);
        if (imageView != null && (this.mCloseSetting & 4) != 0) {
            imageView.setImageDrawable(buildCloseDrawable(view.getContext()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
            imageView.setVisibility(0);
        }
    }
}
