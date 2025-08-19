package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import X.C398810Fdc;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes54.dex */
public final class GroupMemberTagPageSchemaParams extends SchemaParams {
    public static final C398810Fdc Companion = new Object() { // from class: X.0Fdc
    };

    @SchemaParam(description = "会话 ID", isRequired = true, key = "conversation_id", minVersion = "34.8.0")
    public String conversationId = "";
}
