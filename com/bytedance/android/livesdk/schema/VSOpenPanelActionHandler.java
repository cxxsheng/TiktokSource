package com.bytedance.android.livesdk.schema;

import X.C1449470niI;
import X.C1713406gb;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IHandlerWithCallback;
import com.bytedance.android.livesdk.schema.model.VsOpenPanelSchemaModel;

/* loaded from: classes25.dex */
public final class VSOpenPanelActionHandler implements IHandlerWithCallback<VsOpenPanelSchemaModel> {
    public static final C1449470niI Companion = new Object() { // from class: X.0niI
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        String host2 = null;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!TextUtils.equals("webcast_vs_webview", host)) {
            if (uri != null) {
                host2 = uri.getHost();
            }
            if (!TextUtils.equals("webcast_vs_lynxview", host2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, VsOpenPanelSchemaModel vsOpenPanelSchemaModel) {
        String string;
        Uri uri;
        Uri uri2;
        if (vsOpenPanelSchemaModel == null || (uri2 = vsOpenPanelSchemaModel.getUri()) == null || (string = uri2.toString()) == null) {
            string = "null";
        }
        ALogger.i("VSOpenPanelActionHandler", string);
        if (vsOpenPanelSchemaModel != null && (uri = vsOpenPanelSchemaModel.getUri()) != null) {
            ALogger.i("VSOpenPanelActionHandler", uri.toString());
            RxBus.LIZJ().LIZ(new C1713406gb(uri, !TextUtils.equals("webcast_vs_webview", uri.getHost()) ? 1 : 0, null));
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IHandlerWithCallback
    public boolean handleAction(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
        String string;
        if (uri == null || (string = uri.toString()) == null) {
            string = "null";
        }
        ALogger.i("VSOpenPanelActionHandler", string);
        if (uri == null) {
            return false;
        }
        RxBus.LIZJ().LIZ(new C1713406gb(uri, !TextUtils.equals("webcast_vs_webview", uri.getHost()) ? 1 : 0, onDismissListener));
        return true;
    }
}
