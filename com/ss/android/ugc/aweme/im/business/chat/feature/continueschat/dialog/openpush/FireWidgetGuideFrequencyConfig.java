package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FireWidgetGuideFrequencyConfig {
    public final List<ItemConfig> showFQ = new ArrayList();
    public final List<ItemConfig> clickFQ = new ArrayList();

    public static final class ItemConfig {
        public final String conversationId;
        public final long time;

        public final String getConversationId() {
            return this.conversationId;
        }

        public final long getTime() {
            return this.time;
        }

        public ItemConfig() {
            this("", 0L);
        }

        public ItemConfig(String conversationId, long j) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            this.conversationId = conversationId;
            this.time = j;
        }
    }

    public final List<ItemConfig> getClickFQ() {
        return this.clickFQ;
    }

    public final List<ItemConfig> getShowFQ() {
        return this.showFQ;
    }
}
