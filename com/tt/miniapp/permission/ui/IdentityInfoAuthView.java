package com.tt.miniapp.permission.ui;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class IdentityInfoAuthView extends BaseNativeAuthView {
    public TextView identityCodeTextView;
    public TextView identityNameTextView;

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) {
        SandboxJsonObject sandboxJsonObject;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        TextView textView = null;
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d056e, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.bdp_auth_tv_identity_name)");
        this.identityNameTextView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.bdp_auth_tv_identity_code)");
        this.identityCodeTextView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        List<PermissionInfoEntity> list = this.property.permissionInfo;
        Intrinsics.checkNotNullExpressionValue(list, "property.permissionInfo");
        PermissionInfoEntity permissionInfoEntity = (PermissionInfoEntity) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (permissionInfoEntity != null && (sandboxJsonObject = permissionInfoEntity.extraData) != null) {
            TextView textView2 = this.identityNameTextView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("identityNameTextView");
                textView2 = null;
            }
            textView2.setText(sandboxJsonObject.getString("identity_name"));
            TextView textView3 = this.identityCodeTextView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("identityCodeTextView");
            } else {
                textView = textView3;
            }
            textView.setText(sandboxJsonObject.getString("identity_code"));
        }
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdentityInfoAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
