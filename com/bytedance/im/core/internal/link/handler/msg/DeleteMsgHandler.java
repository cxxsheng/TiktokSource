package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.DeleteMessageRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DeleteMsgHandler extends IMBaseHandler<Message> {
    public boolean d;
    public Message e;
    public long f;
    public int g;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public DeleteMsgHandler(IMSdkContext iMSdkContext) {
        this(iMSdkContext, false, null);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3()) {
            n3(this.e);
        } else {
            getIMClient().getOptions();
            k3(requestItem);
        }
    }

    public DeleteMsgHandler(IMSdkContext iMSdkContext, boolean z, IRequestListener<Message> iRequestListener) {
        super(IMCMD.DELETE_MESSAGE.getValue(), iMSdkContext, iRequestListener);
        this.d = z;
    }

    public final void F3(int i, long j, int i2, long j2, String str) {
        HashMap map = new HashMap();
        if (this.d) {
            map.put("is_stranger", ProfileManager.VERSION);
        } else {
            map.put("is_stranger", "0");
        }
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZ(context, "im_clear_msg_exp", false, false)) {
            map.put("set_show_empty_conv", ProfileManager.VERSION);
        }
        DeleteMessageRequestBody.Builder builder = new DeleteMessageRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i2));
        builder.message_id(Long.valueOf(j2));
        builder.biz_ext(map);
        DeleteMessageRequestBody deleteMessageRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.delete_message_body(deleteMessageRequestBodyBuild);
        B3(i, builder2.build(), new Object[0]);
    }
}
