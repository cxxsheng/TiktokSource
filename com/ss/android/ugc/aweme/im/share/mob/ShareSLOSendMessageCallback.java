package com.ss.android.ugc.aweme.im.share.mob;

import X.C1847670y4Y;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareSLOSendMessageCallback extends SimpleImShareCallback {
    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Set<String> set = C1847670y4Y.LIZ;
        C1847670y4Y.LJI(conversation, message, null, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        Set<String> set = C1847670y4Y.LIZ;
        C1847670y4Y.LJI(conversation, message, iMError, sharePackage);
    }
}
