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
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.permission.ui.view.CheckItemView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PhoneNumberAuthView extends BaseNativeAuthView {
    public static final Companion Companion = new Companion();
    public TextView mPermissionNameView;
    public CheckItemView mPhoneNumberView;

    public static final class Companion {
    }

    private final void initView() {
        BdpLogger.i("PhoneNumberAuthView", "initView");
        if (!this.property.permissionInfo.isEmpty()) {
            PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UIUtils.getString(this.activity, R.string.__res_0x7f110c35));
            sb.append(permissionInfoEntity.permissionName);
            String strRelease = StringBuilderCache.release(sb);
            TextView textView = this.mPermissionNameView;
            CheckItemView checkItemView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionNameView");
                textView = null;
            }
            textView.setText(strRelease);
            SandboxJsonObject sandboxJsonObject = permissionInfoEntity.extraData;
            if (sandboxJsonObject != null) {
                CheckItemView checkItemView2 = this.mPhoneNumberView;
                if (checkItemView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberView");
                } else {
                    checkItemView = checkItemView2;
                }
                checkItemView.setItemName(sandboxJsonObject.getString("phoneNumber"));
                return;
            }
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d056d, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.bdp_auth_phone_num)");
        this.mPhoneNumberView = (CheckItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.b…th_phone_permission_name)");
        this.mPermissionNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
