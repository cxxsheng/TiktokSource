package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class GetGroupSettingInfoHandler extends IMBaseHandler<GroupManageSettingsInfo> {
    public long d;
    public boolean e;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_group_manager_info != null) {
            if (requestItem.e.body.get_group_manager_info.welcome_words_show_status != null || requestItem.e.body.get_group_manager_info.allow_self_item_share != null || requestItem.e.body.get_group_manager_info.allow_adv_user_join != null || requestItem.e.body.get_group_manager_info.remove_not_renew_vip_user != null || requestItem.e.body.get_group_manager_info.allow_ask_praise_user_join != null || requestItem.e.body.get_group_manager_info.live_top_seller_list_sync != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public GetGroupSettingInfoHandler(IMSdkContext iMSdkContext, IRequestListener<GroupManageSettingsInfo> iRequestListener) {
        super(IMCMD.GROUP_MANAGER_INFO_GET.getValue(), iMSdkContext, iRequestListener);
        this.d = 0L;
        this.e = false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        if (requestItem.p3() && z3(requestItem)) {
            Integer num = requestItem.e.body.get_group_manager_info.welcome_words_show_status;
            String str = requestItem.e.body.get_group_manager_info.welcome_words;
            Integer num2 = requestItem.e.body.get_group_manager_info.allow_self_item_share;
            Integer num3 = requestItem.e.body.get_group_manager_info.allow_adv_user_join;
            Integer num4 = requestItem.e.body.get_group_manager_info.allow_ask_praise_user_join;
            Integer num5 = requestItem.e.body.get_group_manager_info.remove_not_renew_vip_user;
            Integer num6 = requestItem.e.body.get_group_manager_info.live_top_seller_list_sync;
            GroupManageSettingsInfo.Builder builder = new GroupManageSettingsInfo.Builder();
            int iIntValue6 = -1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            builder.LIZ = iIntValue;
            builder.LIZIZ = str;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = -1;
            }
            builder.LIZJ = iIntValue2;
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = -1;
            }
            builder.LIZLLL = iIntValue3;
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            } else {
                iIntValue4 = -1;
            }
            builder.LJ = iIntValue4;
            if (num5 != null) {
                iIntValue5 = num5.intValue();
            } else {
                iIntValue5 = -1;
            }
            builder.LJFF = iIntValue5;
            if (num6 != null) {
                iIntValue6 = num6.intValue();
            }
            builder.LJI = iIntValue6;
            GroupManageSettingsInfo groupManageSettingsInfoLIZ = builder.LIZ();
            n3(groupManageSettingsInfoLIZ);
            if (this.e) {
                GetGroupSettingInfoHandlerMultiInstanceExt getGroupSettingInfoHandlerMultiInstanceExt = getGetGroupSettingInfoHandlerMultiInstanceExt();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.d);
                sb.append("");
                getGroupSettingInfoHandlerMultiInstanceExt.g3(groupManageSettingsInfoLIZ, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        m3(requestItem.e);
    }
}
