package com.bytedance.im.core.internal.db.dao.conversation;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.IMBaseConversationExtDao;
import com.bytedance.im.core.internal.db.IMConversationSettingExtDao;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationSettingDaoUtils extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationSettingDaoUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void g3(List convIds, List needMigrateList, Map map, Map fallbackMap, Map batchExtInf) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(fallbackMap, "fallbackMap");
        Intrinsics.checkNotNullParameter(convIds, "convIds");
        Intrinsics.checkNotNullParameter(needMigrateList, "needMigrateList");
        Intrinsics.checkNotNullParameter(batchExtInf, "batchExtInf");
        for (Object obj : convIds) {
            ConversationSettingInfo conversationSettingInfo = (ConversationSettingInfo) map.get(obj);
            Pair pair = (Pair) batchExtInf.get(obj);
            if (pair != null && conversationSettingInfo != null) {
                conversationSettingInfo.setExt((Map) pair.getFirst());
                conversationSettingInfo.setExtVersionMap((Map) pair.getSecond());
            } else if (ImSdkConversationExtOpAB.LIZLLL(this.imSdkContext) && conversationSettingInfo != null) {
                if (this.imSdkContext.LJIIIZ.getOptions().serializeExtOpt) {
                    conversationSettingInfo.setExtStrOpt((String) fallbackMap.get(obj));
                } else {
                    conversationSettingInfo.setExtStr((String) fallbackMap.get(obj));
                }
            }
        }
        logd("conversation setting ext start handleMigratedConvSettingsExt");
        if (!needMigrateList.isEmpty()) {
            final HashMap map2 = new HashMap();
            final StringBuilder sb = new StringBuilder();
            final ArrayList arrayList = new ArrayList();
            Iterator it = needMigrateList.iterator();
            while (it.hasNext()) {
                ConversationSettingInfo conversationSettingInfo2 = (ConversationSettingInfo) it.next();
                if (!getSPUtils().T3(conversationSettingInfo2.getConversationId())) {
                    String conversationId = conversationSettingInfo2.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    arrayList.add(conversationId);
                    if (conversationSettingInfo2.getExt() != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Map<String, String> ext = conversationSettingInfo2.getExt();
                        Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                        for (Map.Entry<String, String> entry : ext.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            Intrinsics.checkNotNull(value);
                            arrayList2.add(new ExtKeyValueVersion(key, value, 0L));
                        }
                        map2.put(conversationSettingInfo2.getConversationId(), arrayList2);
                        sb.append(conversationSettingInfo2.getConversationId());
                        sb.append("|");
                    }
                }
            }
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.dao.conversation.ConversationSettingDaoUtils$handleMigratedConvSettingsExt$taskRunnable$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationSettingDaoUtils conversationSettingDaoUtils = this.a;
                    conversationSettingDaoUtils.getClass();
                    ((IMBaseConversationExtDao) conversationSettingDaoUtils.getInstance(IMConversationSettingExtDao.class)).A3(arrayList);
                    ConversationSettingDaoUtils conversationSettingDaoUtils2 = this.a;
                    conversationSettingDaoUtils2.getClass();
                    boolean zY3 = ((IMBaseConversationExtDao) conversationSettingDaoUtils2.getInstance(IMConversationSettingExtDao.class)).y3(map2);
                    if (zY3) {
                        ConversationSettingDaoUtils conversationSettingDaoUtils3 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("conversation settings etx migrate ");
                        sb2.append((Object) sb);
                        conversationSettingDaoUtils3.logi(StringBuilderCache.release(sb2));
                        Iterator<String> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            this.a.getSPUtils().u4(it2.next());
                        }
                    } else {
                        this.a.loge("conversation setting ext migrate fail");
                    }
                    return Boolean.valueOf(zY3);
                }
            };
            if (enableKVSplit()) {
                writeKvDB("handleMigratedConvSettingsExt", DbExePriority.NORMAL, iTaskRunnable);
                return;
            }
            IMSdkContext iMSdkContext = this.imSdkContext;
            DbType dbType = DbType.CONV;
            if (iMSdkContext.LIZIZ(dbType)) {
                executeWrite("handleMigratedConvSettingsExt", dbType, DbExePriority.NORMAL, iTaskRunnable);
            } else {
                iTaskRunnable.LJLJLLL();
            }
        }
    }
}
