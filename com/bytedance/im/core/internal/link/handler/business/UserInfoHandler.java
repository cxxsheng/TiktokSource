package com.bytedance.im.core.internal.link.handler.business;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.UserInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Profile;

/* loaded from: classes37.dex */
public class UserInfoHandler extends IMBaseHandler<UserInfo> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.profile_get_info != null && requestItem.e.body.profile_get_info.profile != null) {
            return true;
        }
        return false;
    }

    public UserInfoHandler(IMSdkContext iMSdkContext, IRequestListener<UserInfo> iRequestListener) {
        super(IMCMD.PROFILE_GET_INFO.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            Profile profile = requestItem.e.body.profile_get_info.profile;
            n3(new UserInfo(profile.nick_name, profile.protrait, profile.basic_ext_info, profile.detail_ext_info));
        } else {
            k3(requestItem);
        }
    }
}
