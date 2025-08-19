package com.bytedance.im.core.model;

import X.C20405914mE;
import X.C20442514s8;
import X.InterfaceC20413214nP;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.customer_box.manager.BoxManagerFactory;
import com.bytedance.im.core.db.model.UnreadLoadMetrics;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.IMSdkUnreadCountLogSwitch;
import com.bytedance.im.core.exp.ImPublicGroupExperienceOptExp;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UnReadCountHelper;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class UnReadCountHelper extends MultiInstanceBaseObject {
    public final UnreadLoadMetrics a;
    public final Map<String, UnReadCountInfo> b;
    public final Map<String, Boolean> c;
    public volatile UnreadCountCalculator d;
    public final Set<InterfaceC20413214nP> e;
    public volatile boolean f;
    public volatile boolean g;

    public final boolean n3() {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        return ABSettingsManager.LIZ(context, "imsdk_unread_count_force_update", false, false);
    }

    public final void p3(String str) {
        q3(str);
        ((ConcurrentHashMap) this.c).remove(str);
        o3("removeConversation");
    }

    public final void LJJJLL(Conversation conversation) {
        q3(conversation.getConversationId());
        ((ConcurrentHashMap) this.c).remove(conversation.getConversationId());
        o3("onDeleteConversation");
    }

    public final int getTotalUnreadCount(Conversation conversation) {
        if (conversation == null) {
            return j3(null);
        }
        return j3(conversation.getConversationId());
    }

    public final void q3(String str) {
        ((ConcurrentHashMap) this.b).remove(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeConversationFromUnreadCountMap: ");
        sb.append(str);
        s3(StringBuilderCache.release(sb));
    }

    public UnReadCountHelper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new UnreadLoadMetrics();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.e = new CopyOnWriteArraySet();
        this.f = false;
        this.g = false;
    }

    public final long i3(List<String> list) {
        Iterator it = ((ArrayList) list).iterator();
        long j = 0;
        while (it.hasNext()) {
            UnReadCountInfo unReadCountInfo = (UnReadCountInfo) ((ConcurrentHashMap) this.b).get(it.next());
            if (unReadCountInfo != null) {
                j += unReadCountInfo.LIZ;
            }
        }
        return j;
    }

    public final void s3(String str) {
        if (IMSdkUnreadCountLogSwitch.LIZ(this.imSdkContext)) {
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.UNREAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append(" ");
            sb.append(str);
            logI(imsdkModuleTag, StringBuilderCache.release(sb));
        }
    }

    public final void o3(String str) {
        HashMap map = new HashMap();
        Set<InterfaceC20413214nP> set = this.e;
        if (set != null) {
            map.put("mUnreadObserverSet.size", Integer.valueOf(((CopyOnWriteArraySet) set).size()));
        } else {
            map.put("mUnreadObserverSet.size", 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("");
        map.put("from", StringBuilderCache.release(sb));
        logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_notifyUnreadCountUpdate", map);
        if (!((CopyOnWriteArraySet) this.e).isEmpty()) {
            Iterator it = ((CopyOnWriteArraySet) this.e).iterator();
            while (it.hasNext()) {
                ((InterfaceC20413214nP) it.next()).LIZ(this.a);
            }
        }
    }

    public final void r3(boolean z) {
        CSBBox cSBBox;
        IMHandlerCenter iMHandlerCenter = getIMHandlerCenter();
        int totalUnreadCount = getTotalUnreadCount(null);
        BoxManagerFactory boxManagerFactory = getBoxManagerFactory();
        InterfaceC20413314nQ cSBBoxBridge = boxManagerFactory.getBridge().getCSBBoxBridge();
        int iMax = 0;
        if (cSBBoxBridge != null && IMCSBBoxExp.isEnable() && (cSBBox = boxManagerFactory.g3(((C20442514s8) cSBBoxBridge).LIZJ()[0]).b.b) != null) {
            int iLIZ = PlatformAbility.LIZIZ.getCsbbox().LIZ(cSBBox);
            if (boxManagerFactory.getOptions().debuggable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTotalUnread unread:");
                sb.append(iLIZ);
                sb.append(" box:");
                sb.append(cSBBox);
                C20405914mE.LIZ(cSBBoxBridge, StringBuilderCache.release(sb));
            }
            iMax = Math.max(iLIZ, 0);
        }
        iMHandlerCenter.reportUnreadCount(0, totalUnreadCount + iMax, z, j3(null));
    }

    public final int j3(String str) {
        Map<String, UnReadCountInfo> map = this.b;
        int i = 0;
        if (map != null) {
            int i2 = 0;
            for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
                HashMap map2 = new HashMap();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("imUnreadCountMap");
                sb.append("");
                map2.put("from", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("");
                map2.put("conversationId", StringBuilderCache.release(sb2));
                if (entry == null) {
                    logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_getUnreadCountWithout error: entry is null", map2);
                } else if (((UnReadCountInfo) entry.getValue()).LIZ < 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((String) entry.getKey());
                    sb3.append("");
                    map2.put("key", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(entry.getValue());
                    sb4.append("");
                    map2.put("unreadInfo", StringBuilderCache.release(sb4));
                    logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_getUnreadCountWithout error: getUnreadCount() < 0", map2);
                } else if (((UnReadCountInfo) entry.getValue()).LIZ > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((String) entry.getKey());
                    sb5.append("");
                    map2.put("key", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(entry.getValue());
                    sb6.append("");
                    map2.put("unreadInfo", StringBuilderCache.release(sb6));
                    ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.UNREAD;
                    logI(imsdkModuleTag, "UnReadCountHelper_getUnreadCountWithout success", map2);
                    if (((String) entry.getKey()).equals(str)) {
                        logI(imsdkModuleTag, "UnReadCountHelper_getUnreadCountWithout without this item", map2);
                    } else {
                        i2 = (int) (i2 + ((UnReadCountInfo) entry.getValue()).LIZ);
                    }
                }
            }
            i = 0 + i2;
        }
        HashMap map3 = new HashMap();
        map3.put("conversationId", str);
        map3.put("total", Integer.valueOf(i));
        map3.put("current_map_size", Integer.valueOf(((ConcurrentHashMap) this.b).size()));
        logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_getTotalWithout", map3);
        return i;
    }

    public final void t3(final long j, final Conversation conversation) {
        if (getCommonUtil().h3() && j != conversation.getBizUnreadCount()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unread_count_log, updateDbBizUnreadCount, cid=");
            sb.append(conversation.getConversationId());
            sb.append(", unreadCount=");
            sb.append(j);
            logd(StringBuilderCache.release(sb));
            DbTaskParams dbTaskParams = new DbTaskParams("UnReadCountHelper_updateDbBizUnreadCount", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14jx
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    UnReadCountHelper unReadCountHelper = this.a;
                    Conversation conversation2 = conversation;
                    unReadCountHelper.getIMConversationDaoDelegate().updateConversationBizUnreadCount(conversation2.getConversationId(), j);
                    return null;
                }
            });
            dbTaskParams.LJI = getExecutorFactory().LLIIIZ();
            executeDB(dbTaskParams);
        }
    }

    public final boolean k3(String str, List list, boolean z) {
        int size;
        boolean z2 = false;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (n3() || size == 1) {
            z2 = true;
        }
        return N(str, z, z2, list);
    }

    public final void l3(Conversation conversation, String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversation);
        if (z) {
            k3(str, arrayList, true);
        } else {
            N(str, true, false, arrayList);
        }
    }

    public final void m3(long j, Conversation conversation, String str) {
        if (conversation == null) {
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(conversation.getConversationId());
        sb.append("");
        map.put("cid", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j);
        sb2.append("");
        map.put("unreadCount", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("");
        map.put("from", StringBuilderCache.release(sb3));
        logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_insertOrUpdateUnreadMap", map);
        String conversationId = conversation.getConversationId();
        UnReadCountInfo unReadCountInfo = (UnReadCountInfo) ((ConcurrentHashMap) this.b).get(conversationId);
        if (unReadCountInfo == null) {
            unReadCountInfo = new UnReadCountInfo();
            ((ConcurrentHashMap) this.b).put(conversationId, unReadCountInfo);
        }
        if (j >= 0) {
            unReadCountInfo.LIZ = j;
        }
        if (!conversation.getLabelSet().isEmpty()) {
            unReadCountInfo.LIZIZ = conversation.getLabelSet();
        }
    }

    public final boolean N(String str, boolean z, boolean z2, List list) {
        boolean z3;
        boolean z4;
        if (list != null && !list.isEmpty()) {
            boolean zLIZ = ImPublicGroupExperienceOptExp.LIZ(this.imSdkContext);
            Iterator it = list.iterator();
            loop0: while (true) {
                z3 = false;
                while (it.hasNext()) {
                    Conversation conversation = (Conversation) it.next();
                    if (zLIZ && !z3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleUnReadCount_");
                    sb.append(str);
                    boolean zBooleanValue = g3(conversation, StringBuilderCache.release(sb), z2, z4).booleanValue();
                    if (z3 || zBooleanValue) {
                        z3 = true;
                    }
                }
            }
            if ((zLIZ && !z3) || !z) {
                return true;
            }
            o3("handleUnReadCount");
            return true;
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("");
        map.put("from", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(z2);
        sb3.append("");
        map.put("needUpdateDb", StringBuilderCache.release(sb3));
        logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_handleUnReadCount conversationList is empty", map);
        return false;
    }

    public final long h3(Conversation conversation, UnreadCountCalculator unreadCountCalculator, boolean z, String str) {
        long unreadSkipMuteCount;
        long jCalculateUnreadCount;
        if (conversation == null) {
            logd("unread_count_log conversation is null");
            return 0L;
        }
        if (conversation.getCoreInfo() == null) {
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(conversation.getConversationId());
            sb.append("");
            map.put("conversationId", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(unreadCountCalculator);
            sb2.append("");
            map.put("calculator", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(z);
            sb3.append("");
            map.put("diffUpdate", StringBuilderCache.release(sb3));
            logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_calculateUnreadCount core info is null", map);
            return 0L;
        }
        int iCanShowConversation = getIMClient().getBridge().canShowConversation(conversation);
        if (iCanShowConversation < 0) {
            HashMap map2 = new HashMap();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(conversation.getConversationId());
            sb4.append("");
            map2.put("conversationId", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(unreadCountCalculator);
            sb5.append("");
            map2.put("calculator", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(z);
            sb6.append("");
            map2.put("diffUpdate", StringBuilderCache.release(sb6));
            map2.put("convInvalidCode", Integer.valueOf(iCanShowConversation));
            logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_calculateUnreadCount conversation is invalid", map2);
            if (z) {
                t3(0L, conversation);
            }
            return 0L;
        }
        if (!conversation.isMute()) {
            unreadSkipMuteCount = conversation.getUnreadCount();
        } else {
            unreadSkipMuteCount = conversation.getUnreadSkipMuteCount();
        }
        if (unreadCountCalculator != null) {
            jCalculateUnreadCount = unreadCountCalculator.calculateUnreadCount(conversation);
            if (z) {
                t3(jCalculateUnreadCount, conversation);
            }
        } else {
            ensureNotReachHere("calculateUnreadCount calculator is null");
            jCalculateUnreadCount = unreadSkipMuteCount;
        }
        HashMap map3 = new HashMap();
        map3.put("convId", conversation.getConversationId());
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(z);
        sb7.append("");
        map3.put("diffUpdate", StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(unreadSkipMuteCount);
        sb8.append("");
        map3.put("originUnreadCount", StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(jCalculateUnreadCount);
        sb9.append("");
        map3.put("unreadCount", StringBuilderCache.release(sb9));
        map3.put("from", str);
        logI(ImsdkModuleTag.UNREAD, "calculate unread count", map3);
        return jCalculateUnreadCount;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x029f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean g3(com.bytedance.im.core.model.Conversation r13, java.lang.String r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.UnReadCountHelper.g3(com.bytedance.im.core.model.Conversation, java.lang.String, boolean, boolean):java.lang.Boolean");
    }
}
