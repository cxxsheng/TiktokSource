package com.bytedance.im.core.internal.link.handler.conversation;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.conversation.GetGroupSettingInfoHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes37.dex */
public class GetGroupSettingInfoHandlerMultiInstanceExt extends MultiInstanceBaseObject {
    public GetGroupSettingInfoHandlerMultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void g3(final GroupManageSettingsInfo groupManageSettingsInfo, final String str) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gN
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                GetGroupSettingInfoHandlerMultiInstanceExt getGroupSettingInfoHandlerMultiInstanceExt = this.a;
                String str2 = str;
                GroupManageSettingsInfo groupManageSettingsInfo2 = groupManageSettingsInfo;
                String str3 = getGroupSettingInfoHandlerMultiInstanceExt.getIMConversationKvDaoDelegate().get(str2, "a:s_group_setting");
                if (TextUtils.isEmpty(str3)) {
                    String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), groupManageSettingsInfo2);
                    getGroupSettingInfoHandlerMultiInstanceExt.logi("GetGroupSettingInfoHandlerMultiInstanceExt", "save:" + json);
                    if (getGroupSettingInfoHandlerMultiInstanceExt.getIMConversationKvDaoDelegate().insertOrUpdateKV(str2, "a:s_group_setting", json)) {
                        return json;
                    }
                    return null;
                }
                try {
                    GroupManageSettingsInfo groupManageSettingsInfo3 = (GroupManageSettingsInfo) GsonUtil.getGson().fromJson(str3, GroupManageSettingsInfo.class);
                    groupManageSettingsInfo3.LIZ(groupManageSettingsInfo2);
                    String json2 = GsonUtil.getGson().toJson(groupManageSettingsInfo3);
                    if (getGroupSettingInfoHandlerMultiInstanceExt.getIMConversationKvDaoDelegate().insertOrUpdateKV(str2, "a:s_group_setting", json2)) {
                        return json2;
                    }
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.con3.get72", "lam23grman4setlocasy1", "java/lang/Exception", ProfileManager.VERSION);
                    getGroupSettingInfoHandlerMultiInstanceExt.loge("the exception e " + e);
                    return null;
                }
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14gM
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Conversation conversation;
                GetGroupSettingInfoHandlerMultiInstanceExt getGroupSettingInfoHandlerMultiInstanceExt = this.a;
                String str2 = str;
                String str3 = (String) obj;
                getGroupSettingInfoHandlerMultiInstanceExt.getClass();
                if (str3 != null && !TextUtils.isEmpty(str3) && (conversation = getGroupSettingInfoHandlerMultiInstanceExt.getConversationListModel().getConversation(str2)) != null) {
                    conversation.addLocalKV("a:s_group_setting", str3);
                    ConversationListModel conversationListModel = getGroupSettingInfoHandlerMultiInstanceExt.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversation);
                    builder.LIZ.LIZJ = true;
                    builder.withOldReason(12);
                    builder.withNewReason(IMEnum.ConversationChangeReason.LOCAL_KV_CHANGE);
                    builder.from("GetGroupSettingInfoHandler");
                    conversationListModel.k1(builder.build());
                }
            }
        };
        if (enableKVSplit()) {
            writeKvDB("GetGroupSettingInfoHandlerMultiInstanceExt_saveGroupManageSettingLocalAsync", DbExePriority.NORMAL, iTaskRunnable, iTaskCallback);
            return;
        }
        DbTaskParams dbTaskParams = new DbTaskParams("GetGroupSettingInfoHandlerMultiInstanceExt_saveGroupManageSettingLocalAsync", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }
}
