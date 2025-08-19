package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EntryLimitSettingSchemaParams extends SchemaParams {

    @SchemaParam(description = "会话 ID", isRequired = true, key = "conversation_id", minVersion = "34.4.0")
    public String conversationId;

    public final String getConversationId() {
        String str = this.conversationId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conversationId");
        return null;
    }

    public final void setConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationId = str;
    }
}
