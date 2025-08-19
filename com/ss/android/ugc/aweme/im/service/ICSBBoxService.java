package com.ss.android.ugc.aweme.im.service;

import com.bytedance.im.core.model.csbbox.CSBConversationMeta;
import java.util.List;

/* loaded from: classes31.dex */
public interface ICSBBoxService {
    void deleteCSBConversation(String str, long j);

    void ecomLifeCycleChange(String str, Long l);

    boolean enableCSBConversationBox();

    void markReadAllCSBConversation();

    void syncCSBCUnreadCount(int i, String str, int i2);

    void syncCSBConversations(List<CSBConversationMeta> list, int i);

    void updateCSBBoxPinStatus(boolean z);

    void updateCSBConversations(List<CSBConversationMeta> list);

    public static final class DefaultImpls {
        public static /* synthetic */ void syncCSBCUnreadCount$default(ICSBBoxService iCSBBoxService, int i, String str, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 4) != 0) {
                    i2 = 1;
                }
                iCSBBoxService.syncCSBCUnreadCount(i, str, i2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: syncCSBCUnreadCount");
        }
    }
}
