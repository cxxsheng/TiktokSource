package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes31.dex */
public final class GroupManagementSchemaParams extends SchemaParams {

    @SchemaParam(description = "会话 ID", isRequired = true, key = "conversation_id", minVersion = "33.6.0")
    public String conversationId = "";
}
