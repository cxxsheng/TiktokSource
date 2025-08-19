package com.bytedance.android.livesdk.schema;

import X.C21160317kc;
import X.C21163017l3;
import X.C918490Zts;
import X.InterfaceC275950Akw;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.CjH5ModalSchemaModel;
import com.bytedance.common.utility.StringUtils;

/* loaded from: classes25.dex */
public class CJH5ModalViewActionHandler implements IBaseSchemaHandler<CjH5ModalSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals("webcast_cj_modal_webview", uri.getHost());
    }

    private String appendTag(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
        builderBuildUpon.appendQueryParameter("tag", str);
        return builderBuildUpon.build().toString();
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, CjH5ModalSchemaModel cjH5ModalSchemaModel) {
        boolean zBooleanValue = false;
        if (cjH5ModalSchemaModel == null) {
            return false;
        }
        String url = cjH5ModalSchemaModel.getUrl();
        String tag = cjH5ModalSchemaModel.getTag();
        if (StringUtils.isEmpty(url)) {
            return false;
        }
        String strAppendTag = appendTag(tag, url);
        String webBgColor = cjH5ModalSchemaModel.getWebBgColor();
        if (TextUtils.isEmpty(webBgColor)) {
            webBgColor = "#01000000";
        }
        String webScreenType = cjH5ModalSchemaModel.getWebScreenType();
        if (cjH5ModalSchemaModel.getWebEnableAnimation() != null) {
            zBooleanValue = cjH5ModalSchemaModel.getWebEnableAnimation().booleanValue();
        }
        InterfaceC275950Akw cJExternalService = ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService();
        int iLIZLLL = C918490Zts.LIZLLL(webScreenType);
        Uri uri = cjH5ModalSchemaModel.getUri();
        cJExternalService.getClass();
        C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJIILL(context, strAppendTag, iLIZLLL, zBooleanValue, webBgColor, uri);
        return true;
    }
}
