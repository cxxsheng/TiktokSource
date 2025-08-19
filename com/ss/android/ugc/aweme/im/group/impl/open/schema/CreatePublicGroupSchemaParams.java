package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes31.dex */
public final class CreatePublicGroupSchemaParams extends SchemaParams {

    @SchemaParam(description = "额外信息，在创建群聊时透传给服务端", isRequired = false, key = "biz_ext", minVersion = "35.1.0")
    public String bizExt;

    @SchemaParam(description = "创建来源", isRequired = false, key = "create_source", minVersion = "34.8.0")
    public String createSource;

    @SchemaParam(description = "是否使用半屏模式，0 全屏，1 半屏", isRequired = false, key = "float_mode", minVersion = "33.6.0")
    public int floatMode;

    @SchemaParam(description = "群创建类型 a:s_group_type 1000 1900 1901，不传的话会根据 source 决定", isRequired = false, key = "group_type", minVersion = "33.6.0")
    public Integer groupType;

    @SchemaParam(description = "埋点参数，json 字符串", isRequired = false, key = "mob_ext", minVersion = "33.6.0")
    public String mobExtString;

    @SchemaParam(description = "是否从直播间恢复编辑信息，1 是，0 否", isRequired = false, key = "restore_edit_info_from_live_room", minVersion = "33.6.0")
    public int restoreEditInfo;

    @SchemaParam(description = "建群来源，用于接口 im/group_v2/creation_panel_info/get, 不传会根据 source 决定", isRequired = false, key = Scene.SCENE_SERVICE, minVersion = "34.4.0")
    public String scene;

    @SchemaParam(description = "预期的建群类型，public_group_base 代表基础公开群，service_group_config 代表服务经营群，不传会根据账号身份决定", isRequired = false, key = "source", minVersion = "33.6.0")
    public String source;

    @SchemaParam(description = "建群开始时间，单位 ms", isRequired = false, key = "start_time", minVersion = "33.6.0")
    public long startTime;

    @SchemaParam(description = "必传，会透传给服务端来校验", isRequired = true, key = "check_source", minVersion = "33.6.0")
    public int checkSource = 4;

    @SchemaParam(description = "半屏模式下的高度占比，0.75 代表 75%", isRequired = false, key = "height_bias", minVersion = "33.6.0")
    public float heightBias = 1.0f;

    @SchemaParam(description = "建群成功后是否自动进群，1 进群，0 不进群", isRequired = false, key = "enter_chat_on_create", minVersion = "33.6.0")
    public int enterChatOnCreate = 1;
}
