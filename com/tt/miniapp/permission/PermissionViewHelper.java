package com.tt.miniapp.permission;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class PermissionViewHelper {
    public final Activity activity;

    public final View createDividerView() {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, 1));
        linearLayout.setBackgroundResource(R.color.__res_0x7f061372);
        View view = new View(this.activity);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(this.activity, 15.0f);
        view.setBackgroundResource(R.color.__res_0x7f060167);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        linearLayout.addView(view);
        return linearLayout;
    }

    public final void initWindow() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.activity.getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.activity.getWindow(), Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(this.activity.getWindow(), ResUtils.getColor(R.color.__res_0x7f060167));
        Activity activity = this.activity;
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(activity, immersedStatusBarConfig);
        immersedStatusBarHelper.setup(true);
        immersedStatusBarHelper.setUseLightStatusBarInternal(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(this.activity.getWindow(), ResUtils.getColor(R.color.__res_0x7f060167));
    }

    public PermissionViewHelper(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    public final View createPermissionView(LinearLayout group, int i) {
        Intrinsics.checkNotNullParameter(group, "group");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.activity.getLayoutInflater(), i, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(group, R.id.q59), true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "activity.layoutInflater.…outId, permissions, true)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final LinearLayout createGroupView(ViewGroup permissionRoot, String str) {
        Intrinsics.checkNotNullParameter(permissionRoot, "permissionRoot");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.activity.getLayoutInflater(), R.layout.__res_0x7f0d24fd, permissionRoot, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.q5__res_0x7f0a7168);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            textView.setText(str);
            return linearLayout;
        }
        textView.setVisibility(8);
        return linearLayout;
    }

    public final void addPermissionView(LinearLayout group, View view, int i) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(view, "view");
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(group, R.id.q59)).addView(view, i);
    }
}
