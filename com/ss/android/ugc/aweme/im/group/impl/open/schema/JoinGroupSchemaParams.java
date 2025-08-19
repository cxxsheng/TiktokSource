package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;

/* loaded from: classes31.dex */
public final class JoinGroupSchemaParams extends SchemaParams {

    @SchemaParam(description = "json string 格式，最终会透传给的v1/conversation/add_participants的requestBody中", isRequired = false, key = "add_participants_ext", minVersion = "35.1.0")
    public String addParticipantsExt;

    @SchemaParam(description = "会话 ID", isRequired = true, key = "conversation_id", minVersion = "33.6.0")
    public String conversationId = "";

    @SchemaParam(description = "加群场景enter_from", isRequired = false, key = "group_apply_enter_from", minVersion = "34.8.0")
    public String groupApplyEnterFrom;

    @SchemaParam(description = "加群场景enter_method", isRequired = false, key = "group_apply_enter_method", minVersion = "34.8.0")
    public String groupApplyEnterMethod;

    @SchemaParam(description = "如果业务方需要在埋点中附加一些额外的参数，可以将这些数据封装成 json string 传进来", isRequired = false, key = "mob_ext", minVersion = "33.6.0")
    public String mobExt;

    @SchemaParam(description = "以 9 分屏的方式打开会话", isRequired = false, key = "open_chat_in_float_mode", minVersion = "33.6.0")
    public int openChatInFloatMode;

    @SchemaParam(description = "密钥的类型，服务端会根据类型决定解密密钥的方式。新增业务场景，需要找群聊服务端新增", isRequired = true, key = "secret_type", minVersion = "33.6.0")
    public int secretType;

    @SchemaParam(description = "发送前端事件", isRequired = false, key = "send_xbridge_join_group_result_event", minVersion = "35.2.0")
    public int sendXBridgeJoinGroupResultEvent;

    @SchemaParam(description = "服务端会根据 source_type 有不同的逻辑，新增业务场景需要找服务端新定义一个", isRequired = true, key = "source_type", minVersion = "33.6.0")
    public int sourceType;

    @SchemaParam(description = "服务端会根据 source_type 有不同的逻辑，新增业务场景需要找服务端新定义一个", isRequired = false, key = "ticket", minVersion = "33.6.0")
    public String ticket;

    @SchemaParam(description = "是否使用 Activity 打开", isRequired = false, key = "use_activity", minVersion = "35.4.0")
    public int useActivity;

    @SchemaParam(description = "json string 格式，最终会透传到 im/group/share/verification 接口中的 ext 字段", isRequired = false, key = "verify_ext", minVersion = "33.7.0")
    public String verifyExt;
}
