package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes31.dex */
public final class OtherPublicGroupListSchemaParams extends SchemaParams {

    @SchemaParam(description = "1-light, 2-dark, else-default", isRequired = false, key = "dark_mode", minVersion = "34.4.0")
    public int colorMode;

    @SchemaParam(description = "关注关系", isRequired = false, key = "follow_status", minVersion = "34.4.0")
    public int followStatus;

    @SchemaParam(description = "加群场景enter_from", isRequired = false, key = "group_apply_enter_from", minVersion = "34.8.0")
    public String groupApplyEnterFrom;

    @SchemaParam(description = "加群场景enter_method", isRequired = false, key = "group_apply_enter_method", minVersion = "34.8.0")
    public String groupApplyEnterMethod;

    @SchemaParam(description = "加群场景previous_page", isRequired = false, key = "group_apply_previous_page", minVersion = "34.8.0")
    public String groupApplyPreviousPage;

    @SchemaParam(description = "加群场景room_id", isRequired = false, key = "group_apply_room_id", minVersion = "34.8.0")
    public String groupApplyRoomId;

    @SchemaParam(description = "埋点使用", isRequired = false, key = "last_group_id", minVersion = "34.8.0")
    public String lastGroupId;

    @SchemaParam(description = "是否弹窗形式 0-全屏，1-弹窗", isRequired = false, key = "float_mode", minVersion = "34.4.0")
    public int needFloatMode;

    @SchemaParam(description = "搜索参数", isRequired = false, key = "search_params", minVersion = "35.5.0")
    public String searchParams;

    @SchemaParam(description = "目标用户uid", isRequired = true, key = "from_user_id", minVersion = "34.4.0")
    public String userId = "";

    @SchemaParam(description = "目标用户secuid", isRequired = true, key = "from_user_sec_uid", minVersion = "34.4.0")
    public String secUid = "";

    @SchemaParam(description = "如果need_float_mode=1，参数需要设置", isRequired = false, key = "height_bias", minVersion = "34.4.0")
    public Float panelHeightBias = Float.valueOf(1.0f);

    @SchemaParam(description = "埋点使用", isRequired = false, key = "enter_position", minVersion = "34.4.0")
    public String enterPosition = "";

    @SchemaParam(description = "埋点使用", isRequired = false, key = "previous_page", minVersion = "34.4.0")
    public String previousPage = "";
}
