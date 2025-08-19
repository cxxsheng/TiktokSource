package com.bytedance.im.core.internal.db.dao.conversation;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.IMBaseConversationExtDao;
import com.bytedance.im.core.internal.db.IMConversationCoreExtDao;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationCoreDaoUtils extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationCoreDaoUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(List convIds, List needMigrate, Map map, Map fallbackMap, Map batchExtInf) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(fallbackMap, "fallbackMap");
        Intrinsics.checkNotNullParameter(convIds, "convIds");
        Intrinsics.checkNotNullParameter(needMigrate, "needMigrate");
        Intrinsics.checkNotNullParameter(batchExtInf, "batchExtInf");
        for (Object obj : convIds) {
            ConversationCoreInfo conversationCoreInfo = (ConversationCoreInfo) map.get(obj);
            Pair pair = (Pair) batchExtInf.get(obj);
            if (pair != null && conversationCoreInfo != null) {
                conversationCoreInfo.setExt((Map) pair.getFirst());
                conversationCoreInfo.setExtVersionMap((Map) pair.getSecond());
            } else if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext) && conversationCoreInfo != null) {
                if (this.imSdkContext.LJIIIZ.getOptions().serializeExtOpt) {
                    conversationCoreInfo.setExtStrOpt((String) fallbackMap.get(obj));
                } else {
                    conversationCoreInfo.setExtStr((String) fallbackMap.get(obj));
                }
            }
        }
        logi("conversation core etx start handleMigratedConvCoreExt");
        if (!needMigrate.isEmpty()) {
            final HashMap map2 = new HashMap();
            final StringBuilder sb = new StringBuilder();
            final ArrayList arrayList = new ArrayList();
            Iterator it = needMigrate.iterator();
            while (it.hasNext()) {
                ConversationCoreInfo conversationCoreInfo2 = (ConversationCoreInfo) it.next();
                if (!getSPUtils().S3(conversationCoreInfo2.getConversationId())) {
                    String conversationId = conversationCoreInfo2.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    arrayList.add(conversationId);
                    if (conversationCoreInfo2.getExt() != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Map<String, String> ext = conversationCoreInfo2.getExt();
                        Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                        for (Map.Entry<String, String> entry : ext.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            Intrinsics.checkNotNull(value);
                            arrayList2.add(new ExtKeyValueVersion(key, value, 0L));
                        }
                        map2.put(conversationCoreInfo2.getConversationId(), arrayList2);
                        sb.append(conversationCoreInfo2.getConversationId());
                        sb.append("|");
                    }
                }
            }
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.dao.conversation.ConversationCoreDaoUtils$handleMigratedConvCoreExt$taskRunnable$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationCoreDaoUtils conversationCoreDaoUtils = this.a;
                    conversationCoreDaoUtils.getClass();
                    ((IMBaseConversationExtDao) conversationCoreDaoUtils.getInstance(IMConversationCoreExtDao.class)).A3(arrayList);
                    ConversationCoreDaoUtils conversationCoreDaoUtils2 = this.a;
                    conversationCoreDaoUtils2.getClass();
                    if (((IMBaseConversationExtDao) conversationCoreDaoUtils2.getInstance(IMConversationCoreExtDao.class)).y3(map2)) {
                        ConversationCoreDaoUtils conversationCoreDaoUtils3 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("conversation core etx migrate ");
                        sb2.append((Object) sb);
                        conversationCoreDaoUtils3.logi(StringBuilderCache.release(sb2));
                        Iterator<String> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            this.a.getSPUtils().t4(it2.next());
                        }
                    } else {
                        this.a.loge("conversation core ext migrate fail");
                    }
                    return Boolean.FALSE;
                }
            };
            if (enableKVSplit()) {
                writeKvDB("handleMigratedConvCoreExt", DbExePriority.NORMAL, iTaskRunnable);
                return;
            }
            IMSdkContext iMSdkContext = this.imSdkContext;
            DbType dbType = DbType.CONV;
            if (iMSdkContext.LIZIZ(dbType)) {
                executeWrite("handleMigratedConvCoreExt", dbType, DbExePriority.NORMAL, iTaskRunnable);
            } else {
                iTaskRunnable.LJLJLLL();
            }
        }
    }
}
