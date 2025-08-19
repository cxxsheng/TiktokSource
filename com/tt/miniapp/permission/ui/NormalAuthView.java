package com.tt.miniapp.permission.ui;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NormalAuthView extends BaseNativeAuthView {
    public TextView mPermissionDescView;
    public TextView mPermissionNameView;

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        TextView textView = null;
        View subView = layoutInflater.inflate(R.layout.bdp_auth_normal_single, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(subView, R.id.br__res_0x7f0a0fc9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "subView.findViewById(R.i…h_normal_permission_name)");
        this.mPermissionNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(subView, R.id.br_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "subView.findViewById(R.i…h_normal_permission_desc)");
        this.mPermissionDescView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UIUtils.getString(this.activity, R.string.__res_0x7f110c35));
        sb.append(permissionInfoEntity.permissionName);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView2 = this.mPermissionNameView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPermissionNameView");
            textView2 = null;
        }
        textView2.setText(strRelease);
        if (!TextUtils.isEmpty(permissionInfoEntity.permissionSuffix)) {
            TextView textView3 = this.mPermissionDescView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionDescView");
            } else {
                textView = textView3;
            }
            textView.setText(permissionInfoEntity.permissionSuffix);
        } else {
            TextView textView4 = this.mPermissionDescView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionDescView");
            } else {
                textView = textView4;
            }
            textView.setVisibility(8);
        }
        Intrinsics.checkNotNullExpressionValue(subView, "subView");
        return subView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
