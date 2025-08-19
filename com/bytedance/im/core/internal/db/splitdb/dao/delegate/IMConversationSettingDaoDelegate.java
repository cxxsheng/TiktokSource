package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20373914h4;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationSettingInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationSettingDaoDelegate extends BaseDaoDelegate implements InterfaceC20373914h4 {
    @Override // X.InterfaceC20373914h4
    public final boolean hasLocalMuteConversations() {
        return p3().hasLocalMuteConversations();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationSettingDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20373914h4
    public final ConversationSettingInfo get(String str) {
        return p3().get(str);
    }

    @Override // X.InterfaceC20373914h4
    public final Map<String, ConversationSettingInfo> getSettingInfoMap(List<String> list) {
        Map<String, ConversationSettingInfo> settingInfoMap = p3().getSettingInfoMap(list);
        Intrinsics.checkNotNullExpressionValue(settingInfoMap, "getSettingInfoMap(...)");
        return settingInfoMap;
    }

    @Override // X.InterfaceC20373914h4
    public final boolean insertOrUpdate(ConversationSettingInfo conversationSettingInfo) {
        return p3().insertOrUpdate(conversationSettingInfo);
    }
}
