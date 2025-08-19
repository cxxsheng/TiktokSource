package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.UpdateGroupRequestBody;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class UpdateGroupHandler extends IMBaseHandler<Object> {
    public long d;
    public int e;
    public String f;
    public GroupManageSettingsInfo g;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public UpdateGroupHandler(IMSdkContext iMSdkContext, IRequestListener<Object> iRequestListener) {
        super(IMCMD.UPDATE_GROUP.getValue(), iMSdkContext, iRequestListener);
        this.d = 0L;
        this.e = 0;
        this.f = "";
        this.g = null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3()) {
            if (this.e == 4) {
                GroupManageSettingsInfo groupManageSettingsInfo = new GroupManageSettingsInfo(Integer.parseInt(this.f), "");
                GetGroupSettingInfoHandlerMultiInstanceExt getGroupSettingInfoHandlerMultiInstanceExt = getGetGroupSettingInfoHandlerMultiInstanceExt();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.d);
                sb.append("");
                getGroupSettingInfoHandlerMultiInstanceExt.g3(groupManageSettingsInfo, StringBuilderCache.release(sb));
            } else {
                GroupManageSettingsInfo groupManageSettingsInfo2 = this.g;
                if (groupManageSettingsInfo2 != null) {
                    GetGroupSettingInfoHandlerMultiInstanceExt getGroupSettingInfoHandlerMultiInstanceExt2 = getGetGroupSettingInfoHandlerMultiInstanceExt();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.d);
                    sb2.append("");
                    getGroupSettingInfoHandlerMultiInstanceExt2.g3(groupManageSettingsInfo2, StringBuilderCache.release(sb2));
                }
            }
            n3(new Object());
            return;
        }
        final Response response = requestItem.e;
        getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14ka
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m3(response);
            }
        });
    }

    public final void F3(int i, long j, String str) {
        this.d = j;
        this.e = i;
        this.f = str;
        UpdateGroupRequestBody.Builder builder = new UpdateGroupRequestBody.Builder();
        builder.conversation_short_id(Long.valueOf(j));
        builder.type(Integer.valueOf(i));
        builder.update_value(str);
        UpdateGroupRequestBody updateGroupRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.update_group_info(updateGroupRequestBodyBuild);
        C3(builder2.build(), new Object[0]);
    }
}
