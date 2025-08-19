package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20377614hf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationSettingExtInterceptor extends MultiInstanceBaseObject {
    public final HashMap<String, InterfaceC20377614hf> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationSettingExtInterceptor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        HashMap<String, InterfaceC20377614hf> map = new HashMap<>();
        this.a = map;
        map.put("a:cell_sort_time", new InterfaceC20377614hf() { // from class: com.bytedance.im.core.internal.link.handler.ConversationSettingExtInterceptor$handleCellSortTime$1
            @Override // X.InterfaceC20377614hf
            public final void LIZ(Conversation conversation, ConversationSettingInfo coreInfo, String key) {
                Intrinsics.checkNotNullParameter(coreInfo, "coreInfo");
                Intrinsics.checkNotNullParameter(key, "key");
                if (conversation == null) {
                    try {
                        conversation = this.LIZ.getIMConversationDaoDelegate().getConversation(coreInfo.getConversationId());
                        if (conversation == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.ConversationSettingExtInterceptor$handleCellSortTime$1", "hint", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LIZ.loge("Exception when handle cell sort order " + th);
                        return;
                    }
                }
                this.LIZ.getIMConversationDaoDelegate().updateConversationSortOrder(conversation);
            }
        });
    }
}
