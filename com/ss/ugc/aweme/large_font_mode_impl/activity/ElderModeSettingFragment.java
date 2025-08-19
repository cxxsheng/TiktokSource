package com.ss.ugc.aweme.large_font_mode_impl.activity;

import X.C20643915jW;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ElderModeSettingFragment extends AbsFragment {
    public String c = "";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(421));

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/aweme/large_font_mode_impl/activity/ElderModeSettingFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ElderModeSettingFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intent intent;
        Bundle extras;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("enter_from", "");
        } else {
            string = null;
        }
        this.c = String.valueOf(string);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060c39);
        immersionBarWith.autoDarkModeEnable(true);
        immersionBarWith.titleBarMarginTop(R.id.zub);
        immersionBarWith.init();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ln9), new ACListenerS40S0100000_2(this, 4499));
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hk0);
        int i = FontUserSetting.LJ;
        if (i == 2) {
            appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084187);
            appCompatTextView.setText(R.string.__res_0x7f114ff4);
            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatTextView.getContext(), R.color.TextPrimary));
        } else if (i == 1) {
            appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084187);
            appCompatTextView.setText(R.string.__res_0x7f114fef);
            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatTextView.getContext(), R.color.TextPrimary));
        } else if (FontUserSetting.LJFF) {
            appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084185);
            appCompatTextView.setText(R.string.__res_0x7f114fed);
            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatTextView.getContext(), R.color.TextPrimary));
        } else {
            appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084188);
            appCompatTextView.setText(R.string.__res_0x7f114ff2);
            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatTextView.getContext(), R.color.white));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS50S0100000_13(this, 267));
        int i2 = C20643915jW.LIZ;
        C20643915jW.LIZLLL(FontUserSetting.LJFF ? 1 : 0, "enter_elder_mode_setting", this.c, "v2");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ec0, viewGroup, false);
    }
}
