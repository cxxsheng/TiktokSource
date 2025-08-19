package com.ss.android.ugc.aweme.im.service;

import com.bytedance.im.core.model.csbbox.CSBConversationMeta;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CSBBoxDefaultService implements ICSBBoxService {
    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void deleteCSBConversation(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void ecomLifeCycleChange(String scene, Long l) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final boolean enableCSBConversationBox() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void markReadAllCSBConversation() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void syncCSBCUnreadCount(int i, String scene, int i2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void syncCSBConversations(List<CSBConversationMeta> conversations, int i) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void updateCSBBoxPinStatus(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.ICSBBoxService
    public final void updateCSBConversations(List<CSBConversationMeta> conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
    }
}
