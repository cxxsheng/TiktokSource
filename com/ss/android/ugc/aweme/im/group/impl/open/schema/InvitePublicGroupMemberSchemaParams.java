package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes54.dex */
public final class InvitePublicGroupMemberSchemaParams extends SchemaParams {

    @SchemaParam(description = "会话 ID", isRequired = true, key = "conversation_id", minVersion = "34.3.0")
    public String conversationId = "";
}
