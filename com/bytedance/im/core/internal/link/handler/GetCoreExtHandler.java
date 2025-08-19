package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20391414jt;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.ConvExtCheckReportUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationCoreInfoExt;
import com.bytedance.im.core.proto.ExtVersion;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetCoreExtHandler extends IMBaseHandler<Boolean> {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.p3() && requestItem.e.body.get_conversation_core_info_ext_body != null && requestItem.e.body.get_conversation_core_info_ext_body.ext_list != null && requestItem.e.body.get_conversation_core_info_ext_body.ext_list.size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCoreExtHandler(IMSdkContext context, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_CORE_INFO_EXT.getValue(), context, iRequestListener);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!z3(item)) {
            k3(item);
            return;
        }
        logi("GetCoreExtHandler_processResponse");
        List<ConversationCoreInfoExt> list = item.e.body.get_conversation_core_info_ext_body.ext_list;
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z = true;
            for (ConversationCoreInfoExt conversationCoreInfoExt : list) {
                Long l = conversationCoreInfoExt.conversation_short_id;
                InterfaceC20391414jt iMConversationDaoDelegate = getIMConversationDaoDelegate();
                Intrinsics.checkNotNull(l);
                Conversation conversation = iMConversationDaoDelegate.getConversation(l.longValue());
                if (conversation == null) {
                    arrayList.add(l);
                } else {
                    ConversationCoreInfo conversationCoreInfo = getIMConversationCoreDaoDelegate().get(conversation.getConversationId());
                    if (conversationCoreInfo == null) {
                        arrayList.add(l);
                    } else {
                        Intrinsics.checkNotNull(conversationCoreInfoExt);
                        Map<String, String> map = conversationCoreInfoExt.ext;
                        List<ExtVersion> list2 = conversationCoreInfoExt.ext_version;
                        if (map != null && !map.isEmpty() && list2 != null && !list2.isEmpty()) {
                            HashMap map2 = new HashMap();
                            for (ExtVersion extVersion : list2) {
                                map2.put(extVersion.key, extVersion.version);
                            }
                            HashMap map3 = new HashMap(conversationCoreInfo.getExt());
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                Long l2 = (Long) map2.get(key);
                                if (l2 == null) {
                                    l2 = 0L;
                                }
                                if (l2.longValue() >= conversationCoreInfo.getExtVersionByKey(key).longValue()) {
                                    map3.put(key, value);
                                    conversationCoreInfo.setExtVersionByKey(key, l2);
                                } else if (l2.longValue() == 0) {
                                    logi("default version, just modify value");
                                    map3.put(key, value);
                                    ConvExtCheckReportUtils convExtCheckReportUtils = (ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class);
                                    String conversationId = conversationCoreInfo.getConversationId();
                                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                    convExtCheckReportUtils.g3(1, conversationId, "core");
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("key ");
                                    sb.append(key);
                                    sb.append(" version not big than local, server: ");
                                    sb.append(l2);
                                    sb.append(" local: ");
                                    sb.append(conversationCoreInfo.getExtVersionByKey(key));
                                    logi(StringBuilderCache.release(sb));
                                    ConvExtCheckReportUtils convExtCheckReportUtils2 = (ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class);
                                    String conversationId2 = conversationCoreInfo.getConversationId();
                                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                                    convExtCheckReportUtils2.g3(1, conversationId2, "core");
                                }
                            }
                            conversationCoreInfo.setExt(map3);
                            final Conversation conversation2 = getConversationListModel().getConversation(conversationCoreInfo.getConversationId());
                            if (conversation2 != null) {
                                conversation2.setCoreInfo(conversationCoreInfo);
                            }
                            if (getIMConversationCoreDaoDelegate().insertOrUpdate(conversationCoreInfo)) {
                                if (conversation2 != null) {
                                    getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.GetCoreExtHandler$updateCoreExt$1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ConversationListModel conversationListModel = this.a.getConversationListModel();
                                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                            builder.withConversation(conversation2);
                                            builder.withOldReason(21);
                                            builder.withNewReason(IMEnum.ConversationChangeReason.CORE_EXT_UPDATE);
                                            builder.from("GetCoreExtHandler#updateCoreExt");
                                            conversationListModel.k1(builder.build());
                                        }
                                    });
                                }
                                if (z) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                z = false;
            }
        }
        if (z) {
            n3(Boolean.TRUE);
            logi("GetCoreExtHandler handler core ext success");
        } else {
            k3(item);
            logi("GetCoreExtHandler handle core ext fail");
        }
    }
}
