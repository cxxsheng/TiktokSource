package com.bytedance.android.livesdk.schema;

import X.C1722906i8;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CommerceWebActionHandler extends WebViewActionHandler {
    @Override // com.bytedance.android.livesdk.schema.WebViewActionHandler, com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String scheme;
        if (uri != null) {
            scheme = uri.getScheme();
        } else {
            scheme = null;
        }
        if ((Intrinsics.areEqual(scheme, "http") || Intrinsics.areEqual(scheme, "https")) && Intrinsics.areEqual(uri.getQueryParameter("is_commerce_url"), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.WebViewActionHandler, X.AbstractC1481890oYa
    public BaseWebDialogFragment createPopupFragment(Uri uri) {
        String queryParameter;
        if (uri == null || (queryParameter = uri.getQueryParameter("type")) == null) {
            queryParameter = "";
        }
        if (Intrinsics.areEqual(queryParameter, "popup")) {
            Intrinsics.checkNotNull(uri);
            if (TextUtils.equals("bottom", uri.getQueryParameter("gravity"))) {
                return createBottomPanel(uri.toString(), uri);
            }
            return createPopup(uri.toString(), uri);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.schema.WebViewActionHandler, com.bytedance.android.livesdk.schema.interfaces.IHandlerWithCallback
    public boolean handleAction(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
        HybridDialog hybridDialogShowHybridDialog;
        if (uri == null) {
            return false;
        }
        if (!C1722906i8.LIZ.getValue().booleanValue()) {
            if (WebViewActionHandler.show(context, createPopupFragment(uri))) {
                return true;
            }
            return handleFullScreen(uri.toString(), context, uri, null);
        }
        if (context == null || !Intrinsics.areEqual(uri.getQueryParameter("type"), "popup")) {
            return false;
        }
        if (Intrinsics.areEqual(uri.getQueryParameter("gravity"), "bottom")) {
            hybridDialogShowHybridDialog = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialogWithListener(context, uri, null, getDismissListener());
        } else {
            hybridDialogShowHybridDialog = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(context, uri, null);
        }
        if (hybridDialogShowHybridDialog == null) {
            return false;
        }
        return true;
    }
}
