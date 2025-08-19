package com.bytedance.android.livesdk.schema;

import X.C1449570niS;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.scheme.helper.LiveSchemaUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.LiveOpenEmojiDialogSchemaModel;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public final class LiveOpenEmojiDialogActionHandler implements IBaseSchemaHandler<LiveOpenEmojiDialogSchemaModel> {
    public static final C1449570niS Companion = new Object() { // from class: X.0niS
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        String host2;
        if (LiveSchemaUtil.LIZ()) {
            if (uri == null || (host2 = uri.getHost()) == null) {
                return false;
            }
            return host2.equals("webcast_open_emoji_dialog");
        }
        if (uri == null || (host = uri.getHost()) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(host, "webcast_open_emoji_dialog", false, 2, null);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, LiveOpenEmojiDialogSchemaModel liveOpenEmojiDialogSchemaModel) {
        String string;
        Uri uri;
        if (liveOpenEmojiDialogSchemaModel == null || (uri = liveOpenEmojiDialogSchemaModel.getUri()) == null || (string = uri.toString()) == null) {
            string = "null";
        }
        ALogger.i("LiveOpenEmojiDialogActionHandler", string);
        if (liveOpenEmojiDialogSchemaModel != null && liveOpenEmojiDialogSchemaModel.getUri() != null) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).openEmojiDialog(String.valueOf(liveOpenEmojiDialogSchemaModel.getUserId()), liveOpenEmojiDialogSchemaModel.getRequestPage());
            return true;
        }
        return false;
    }
}
