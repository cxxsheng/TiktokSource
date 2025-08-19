package com.ss.android.ugc.aweme.setting.ui;

import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes13.dex */
public class SettingAccountAndSafetyActivity_ViewBinding implements Unbinder {
    public SettingAccountAndSafetyActivity LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = this.LIZ;
        if (settingAccountAndSafetyActivity != null) {
            this.LIZ = null;
            settingAccountAndSafetyActivity.a = null;
            settingAccountAndSafetyActivity.c = null;
            settingAccountAndSafetyActivity.v = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public SettingAccountAndSafetyActivity_ViewBinding(final SettingAccountAndSafetyActivity settingAccountAndSafetyActivity, View view) {
        this.LIZ = settingAccountAndSafetyActivity;
        settingAccountAndSafetyActivity.a = (ScrollView) Utils.findRequiredViewAsType(view, R.id.mga, "field 'mScrollView'", ScrollView.class);
        settingAccountAndSafetyActivity.c = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        settingAccountAndSafetyActivity.v = Utils.findRequiredView(view, R.id.status_bar, "field 'statusBar'");
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "method 'exit'");
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0Vha
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                settingAccountAndSafetyActivity.exit(view2);
            }
        });
    }
}
