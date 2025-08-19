package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes31.dex */
public final class GroupContentAndCollectSchemaParams extends SchemaParams {

    @SchemaParam(description = "收藏tab下的index", isRequired = false, key = "collect_select_index", minVersion = "35.4.0")
    public Integer collectSelectedIndex;

    @SchemaParam(description = "容器tab的index", isRequired = false, key = "container_select_index", minVersion = "35.4.0")
    public Integer containerSelectedIndex;

    @SchemaParam(description = "会话 ID", isRequired = true, key = "conversation_id", minVersion = "35.4.0")
    public String conversationId;
}
