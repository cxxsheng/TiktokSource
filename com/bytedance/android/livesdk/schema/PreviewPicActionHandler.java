package com.bytedance.android.livesdk.schema;

import X.C1449480niJ;
import X.C1449490niK;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;

/* loaded from: classes25.dex */
public final class PreviewPicActionHandler implements IBaseSchemaHandler<C1449480niJ> {
    public static final C1449490niK Companion = new Object() { // from class: X.0niK
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_pic_preview");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1449480niJ c1449480niJ) {
        String url;
        if (c1449480niJ == null || (url = c1449480niJ.getUrl()) == null || context == null) {
            return false;
        }
        IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
        if (iPublicScreenService != null) {
            iPublicScreenService.showPicPreviewDialogFragment(url, context);
            return true;
        }
        return true;
    }
}
