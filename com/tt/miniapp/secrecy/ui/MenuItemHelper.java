package com.tt.miniapp.secrecy.ui;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.secrecy.SecrecyEntity;

/* loaded from: classes4.dex */
public class MenuItemHelper {
    public int TIP_BACK_RADIUS;
    public int TIP_HEIGHT;
    public int TIP_IMAGE_SIZE;
    public int TIP_MARGIN_T;
    public int TIP_PADDING_L;
    public int TIP_PADDING_T;
    public SecrecyUIHelper mUIHelper;

    public MenuItemHelper(SecrecyUIHelper secrecyUIHelper) {
        this.TIP_MARGIN_T = 11;
        this.TIP_PADDING_L = 8;
        this.TIP_PADDING_T = 6;
        this.TIP_HEIGHT = 25;
        this.TIP_BACK_RADIUS = 26;
        this.TIP_IMAGE_SIZE = 13;
        this.mUIHelper = secrecyUIHelper;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        this.TIP_MARGIN_T = (int) UIUtils.dip2Px(hostApplication, this.TIP_MARGIN_T);
        this.TIP_PADDING_L = (int) UIUtils.dip2Px(hostApplication, this.TIP_PADDING_L);
        this.TIP_PADDING_T = (int) UIUtils.dip2Px(hostApplication, this.TIP_PADDING_T);
        this.TIP_HEIGHT = (int) UIUtils.dip2Px(hostApplication, this.TIP_HEIGHT);
        this.TIP_BACK_RADIUS = (int) UIUtils.dip2Px(hostApplication, this.TIP_BACK_RADIUS);
        this.TIP_IMAGE_SIZE = (int) UIUtils.dip2Px(hostApplication, this.TIP_IMAGE_SIZE);
    }

    private Drawable getTipIcon(Context context, int i) {
        Drawable drawable;
        if (MiniAppPermissions.RECORD_AUDIO.getPermissionId() != i || (drawable = context.getDrawable(R.drawable.__res_0x7f0846d5)) == null) {
            return MenuItemHelperFlavor.getTipIcon(context, i);
        }
        return drawable;
    }

    private String getTipStr(Context context, int i) {
        String tipStr;
        String string = context.getString(R.string.__res_0x7f115a25);
        if (MiniAppPermissions.RECORD_AUDIO.getPermissionId() != i || (tipStr = context.getString(R.string.__res_0x7f1158f5)) == null) {
            tipStr = MenuItemHelperFlavor.getTipStr(context, i);
        }
        if (TextUtils.isEmpty(tipStr)) {
            return CharacterUtils.empty();
        }
        return context.getString(R.string.__res_0x7f115ab0, string, tipStr);
    }

    private String getTipStrNew(Context context, int i) {
        String tipStr;
        if (MiniAppPermissions.RECORD_AUDIO.getPermissionId() != i || (tipStr = context.getString(R.string.__res_0x7f1158f5)) == null) {
            tipStr = MenuItemHelperFlavor.getTipStr(context, i);
        }
        if (TextUtils.isEmpty(tipStr)) {
            return CharacterUtils.empty();
        }
        return context.getString(R.string.__res_0x7f115ab1, tipStr);
    }

    public View createNewSecrecyTipView(Context context, boolean z) {
        String tipStrNew;
        Drawable tipIcon;
        SecrecyEntity shownEntity = this.mUIHelper.getShownEntity();
        if (shownEntity == null) {
            return null;
        }
        if (!z) {
            tipStrNew = getTipStr(context, shownEntity.type);
        } else {
            tipStrNew = getTipStrNew(context, shownEntity.type);
        }
        if (TextUtils.isEmpty(tipStrNew) || (tipIcon = getTipIcon(context, shownEntity.type)) == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, this.TIP_HEIGHT);
        layoutParams.topMargin = this.TIP_MARGIN_T;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int i = this.TIP_PADDING_L;
        linearLayout.setPadding(i, 0, i, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ResUtils.getColor(R.color.__res_0x7f061372));
        gradientDrawable.setCornerRadius(this.TIP_BACK_RADIUS);
        linearLayout.setBackground(gradientDrawable);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(tipIcon);
        int i2 = this.TIP_IMAGE_SIZE;
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(i2, i2));
        TextView textView = new TextView(context);
        textView.setText(tipStrNew);
        textView.setTextSize(12.0f);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setAlpha(0.75f);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }
}
