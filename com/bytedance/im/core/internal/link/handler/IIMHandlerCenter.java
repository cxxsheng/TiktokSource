package com.bytedance.im.core.internal.link.handler;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import java.util.List;

/* loaded from: classes54.dex */
public interface IIMHandlerCenter {
    void getConversationInfoByConvIdAndShortId(int i, String str, long j, int i2, IRequestListener<Conversation> iRequestListener);

    void getGroupManageSettingInfo(long j, List<Integer> list, IRequestListener<GroupManageSettingsInfo> iRequestListener, boolean z);

    void loadHistoryMessage(String str, long j, int i);

    void retryInitIM();

    void runInMainThread(Runnable runnable);

    void updateGroup(long j, int i, String str, int i2, String str2, IRequestListener<Object> iRequestListener);

    void updateGroup(long j, int i, String str, IRequestListener<Object> iRequestListener);

    void updateGroup(long j, int i, String str, GroupManageSettingsInfo groupManageSettingsInfo, IRequestListener<Object> iRequestListener);
}
