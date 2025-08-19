package com.bytedance.im.core.customer_box.manager;

import android.util.LruCache;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;

/* loaded from: classes37.dex */
public final class BoxConversationCache extends LruCache<String, CSBConversationModel> {
    public BoxConversationCache(int i) {
        super(i);
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, String str, CSBConversationModel cSBConversationModel, CSBConversationModel cSBConversationModel2) {
        super.entryRemoved(z, str, cSBConversationModel, cSBConversationModel2);
    }
}
