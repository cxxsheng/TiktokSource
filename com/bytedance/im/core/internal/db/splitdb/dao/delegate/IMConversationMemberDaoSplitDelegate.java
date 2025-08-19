package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import O.O;
import X.InterfaceC20383414ib;
import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.IMConversationMemberDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationMemberDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationMemberDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20383414ib {
    @Override // X.InterfaceC20383414ib
    public final void deleteClosedSubConvMembers() {
    }

    @Override // X.InterfaceC20383414ib
    public final boolean insertOrUpdateMember(String str, int i, List<? extends Member> list) {
        return false;
    }

    @Override // X.InterfaceC20383414ib
    public final int getMemberCount() {
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        ICursor iCursor = null;
        try {
            ICursor iCursorX3 = splitDbIMConversationMemberDaoO3.h3().x3("SELECT COUNT(*) FROM participant", false, null);
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    i = iCursorX3.getInt(0);
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationMemberDaoO3.h3().close(iCursor);
                splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationMemberDaoO3.h3().close(iCursor);
        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberCount()", jCurrentTimeMillis);
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationMemberDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20383414ib
    public final boolean deleteConversation(String str) {
        return o3().deleteConversation(str);
    }

    @Override // X.InterfaceC20383414ib
    public final List<Long> getMemberIdList(String str) {
        return o3().getMemberIdList(str);
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> getMemberList(String str) {
        return o3().getMemberList(str);
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> queryGroupMembersByUid(List<String> list) {
        return o3().queryGroupMembersByUid(list);
    }

    @Override // X.InterfaceC20383414ib
    public final int getConversationMemberCount(String str) {
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (str == null || str.length() == 0) {
            return 0;
        }
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT count(DISTINCT ");
            sb2.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_ID.key);
            sb2.append(") FROM participant");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberDaoO3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    i = iCursorX3.getInt(0);
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationMemberDaoO3.h3().close(iCursor);
                splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getConversationMemberCount(String)", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationMemberDaoO3.h3().close(iCursor);
        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getConversationMemberCount(String)", jCurrentTimeMillis);
        return i;
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> getGroupManagerList(String str) {
        boolean z;
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        splitDbIMConversationMemberDaoO3.logDbFlow("getGroupManagerList");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM participant");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_ROLE.getKey());
            sb3.append(" IN (?, ?)");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
            sb.append(StringBuilderCache.release(sb4));
            String[] strArr = {str, String.valueOf(GroupRole.OWNER.getValue()), String.valueOf(GroupRole.MANAGER.getValue())};
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberDaoO3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                SplitDbIMConversationMemberDao.A3(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
            splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getGroupManagerList(String)", jCurrentTimeMillis);
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC20383414ib
    public final long getLargestOrder(String str) {
        boolean z;
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        splitDbIMConversationMemberDaoO3.logDbFlow(StringBuilderCache.release(sb));
        ICursor iCursor = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SELECT ");
            SplitDbIMConversationMemberDao.DBConversationMemberColumn dBConversationMemberColumn = SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER;
            sb3.append(dBConversationMemberColumn.getKey());
            sb3.append(" FROM participant");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
            sb4.append("=?");
            sb2.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER BY ");
            sb5.append(dBConversationMemberColumn.getKey());
            sb5.append(" DESC LIMIT ?");
            sb2.append(StringBuilderCache.release(sb5));
            String[] strArr = {str, ProfileManager.VERSION};
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberDaoO3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    j = iCursorX3.getLong(iCursorX3.getColumnIndex(dBConversationMemberColumn.getKey()));
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationMemberDaoO3.h3().close(iCursor);
                splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getLargestOrder(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationMemberDaoO3.h3().close(iCursor);
        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getLargestOrder(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20383414ib
    public final Pair<HashMap<Long, Member>, List<Member>> getMemberMap(String str) {
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            ICursor iCursor = null;
            try {
                StringBuilder sb = new StringBuilder("SELECT * FROM participant");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" WHERE ");
                sb2.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
                sb2.append("=?");
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" ORDER BY ");
                sb3.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
                sb.append(StringBuilderCache.release(sb3));
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberDaoO3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
                if (iCursorX3 != null) {
                    SplitDbIMConversationMemberDao.A3(iCursorX3, arrayList, null);
                    iCursor = iCursorX3;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Member member = (Member) it.next();
                    map.put(Long.valueOf(member.getUid()), member);
                }
                splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberMap(String)", jCurrentTimeMillis);
            } finally {
                try {
                    splitDbIMConversationMemberDaoO3.h3().close(iCursor);
                    return new Pair<>(map, arrayList);
                } catch (Throwable th) {
                }
            }
            splitDbIMConversationMemberDaoO3.h3().close(iCursor);
            return new Pair<>(map, arrayList);
        }
        return new Pair<>(new HashMap(), CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC20383414ib
    public final Map<String, Map<String, Member>> LJIIIZ(Map<String, ? extends List<String>> convIdUidList) {
        ICursor iCursorX3;
        HashMap map;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(convIdUidList, "convIdUidList");
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = (HashMap) convIdUidList;
        if (map2.isEmpty()) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM participant");
            sb.append(" WHERE ");
            ArrayList arrayList = new ArrayList();
            Iterator it = map2.entrySet().iterator();
            int i = 0;
            while (true) {
                boolean z3 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                List<String> list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    z3 = false;
                }
                if (!z3) {
                    for (String str2 : list) {
                        if (i == 0) {
                            Intrinsics.checkNotNull(sb);
                            splitDbIMConversationMemberDaoO3.y3(sb, str, str2, arrayList);
                        } else {
                            sb.append(" or ");
                            Intrinsics.checkNotNull(sb);
                            splitDbIMConversationMemberDaoO3.y3(sb, str, str2, arrayList);
                        }
                        i++;
                    }
                }
            }
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberDaoO3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iCursorX3 = iMConvDBProxyH3.x3(string, false, (String[]) arrayList.toArray(new String[0]));
            try {
                if (iCursorX3 == null) {
                    map = new HashMap();
                } else {
                    map = SplitDbIMConversationMemberDao.C3(iCursorX3);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    List<String> list2 = (List) entry2.getValue();
                    if (list2 == null || list2.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        for (String str4 : list2) {
                            HashMap map3 = (HashMap) map.get(str3);
                            if (map3 == null || !map3.containsKey(str4)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                if (map.get(str3) == null) {
                                    map.put(str3, new HashMap());
                                }
                                HashMap map4 = (HashMap) map.get(str3);
                                if (map4 != null) {
                                }
                            }
                        }
                    }
                }
                splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMember(Map)", jCurrentTimeMillis);
                return map;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl5", "gmem1", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationMemberDaoO3.loge("getMemberByConvIdList", th);
                    IMMonitor.LIZLLL(splitDbIMConversationMemberDaoO3.imSdkContext, th);
                    return null;
                } finally {
                    splitDbIMConversationMemberDaoO3.h3().close(iCursorX3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorX3 = null;
        }
    }

    @Override // X.InterfaceC20383414ib
    public final List<Long> getNeedDeleteMemberList(List<Long> list, List<? extends Member> list2) {
        List listFilterNotNull;
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        if (list2 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list2)) != null) {
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                hashSet.add(Long.valueOf(((Member) it.next()).getUid()));
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it2 = list.iterator();
        while (it2.hasNext()) {
            long jLongValue = it2.next().longValue();
            if (!hashSet.contains(Long.valueOf(jLongValue))) {
                arrayList.add(Long.valueOf(jLongValue));
            }
        }
        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getNeedDeleteMemberList(List,List)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20383414ib
    public final List<Member> getMemberList(String str, List<Long> list) {
        boolean z;
        boolean z2;
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (list != null && !list.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                ArrayList arrayList = new ArrayList();
                ICursor iCursor = null;
                try {
                    StringBuilder sb = new StringBuilder("SELECT * FROM participant");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" WHERE ");
                    sb2.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
                    sb2.append("=?");
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" AND ");
                    sb3.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey());
                    sb3.append(" IN (");
                    sb.append(StringBuilderCache.release(sb3));
                    sb.append(splitDbIMConversationMemberDaoO3.getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" ORDER BY ");
                    sb4.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
                    sb.append(StringBuilderCache.release(sb4));
                    IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberDaoO3.h3();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
                    if (iCursorX3 != null) {
                        SplitDbIMConversationMemberDao.A3(iCursorX3, arrayList, null);
                        iCursor = iCursorX3;
                    }
                } finally {
                    try {
                        splitDbIMConversationMemberDaoO3.h3().close(iCursor);
                        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberList(String,List)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th) {
                    }
                }
                splitDbIMConversationMemberDaoO3.h3().close(iCursor);
                splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberList(String,List)", jCurrentTimeMillis);
                return arrayList;
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Member] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // X.InterfaceC20383414ib
    public final Member queryMember(String str, String str2) {
        boolean z;
        Member member;
        ICursor iCursor;
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? Z3 = 0;
        Member member2 = null;
        Z3 = 0;
        if (z || str2 == null || str2.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        sb.append(", uid:");
        sb.append(str2);
        splitDbIMConversationMemberDaoO3.logDbFlow(StringBuilderCache.release(sb));
        try {
            StringBuilder sb2 = new StringBuilder("SELECT * FROM participant");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey());
            sb4.append("=?");
            sb2.append(StringBuilderCache.release(sb4));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberDaoO3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str, str2});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    Z3 = SplitDbIMConversationMemberDao.z3(iCursorX3);
                    member2 = Z3;
                }
                member = member2;
                Z3 = iCursorX3;
            } else {
                member = null;
            }
            try {
                splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.queryMember(String,String)", jCurrentTimeMillis);
                iCursor = Z3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl5", "qmem1", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationMemberDaoO3.loge("queryMember", th);
                    IMMonitor.LIZLLL(splitDbIMConversationMemberDaoO3.imSdkContext, th);
                    iCursor = Z3;
                    return member;
                } finally {
                    splitDbIMConversationMemberDaoO3.h3().close(Z3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            member = Z3;
        }
        return member;
    }

    @Override // X.InterfaceC20383414ib
    public final int removeMember(String str, List<Long> list) {
        int i;
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || list == null || list.isEmpty()) {
            return 0;
        }
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        try {
            iSQLiteDatabaseT3 = splitDbIMConversationMemberDaoO3.h3().t3("IMConversationMemberDao.removeMember(String,List)");
            new StringBuilder();
            new StringBuilder();
            String strC = O.C(O.C(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey(), "=?"), O.C(" AND ", SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey(), "=?"));
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                try {
                    if (splitDbIMConversationMemberDaoO3.h3().delete("participant", strC, new String[]{str, String.valueOf(((Number) it.next()).longValue())})) {
                        i++;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl5", "remmem1", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMConversationMemberDaoO3.loge("removeMember", th);
                        IMMonitor.LIZLLL(splitDbIMConversationMemberDaoO3.imSdkContext, th);
                        int i2 = i;
                        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.removeMember(String,List)", jCurrentTimeMillis);
                        return i2;
                    } finally {
                        splitDbIMConversationMemberDaoO3.h3().j3(iSQLiteDatabaseT3, "IMConversationMemberDao.removeMember(String,List)", false);
                    }
                }
            }
            splitDbIMConversationMemberDaoO3.h3().j3(iSQLiteDatabaseT3, "IMConversationMemberDao.removeMember(String,List)", true);
        } catch (Throwable th2) {
            th = th2;
            i = 0;
        }
        int i22 = i;
        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.removeMember(String,List)", jCurrentTimeMillis);
        return i22;
    }

    @Override // X.InterfaceC20383414ib
    public final int removeMemberNoTrans(String str, List<Long> list) {
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || list == null || list.isEmpty()) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
        sb2.append("=?");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" AND ");
        sb3.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey());
        sb3.append("=?");
        sb.append(StringBuilderCache.release(sb3));
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (splitDbIMConversationMemberDaoO3.h3().delete("participant", sb.toString(), new String[]{str, String.valueOf(((Number) it.next()).longValue())})) {
                i++;
            }
        }
        splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.removeMemberNoTrans(String,List)", jCurrentTimeMillis);
        return i;
    }

    @Override // X.InterfaceC20383414ib
    public final boolean insertOrUpdateMemberNoTrans(String str, int i, List<? extends Member> list) {
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            splitDbIMConversationMemberDaoO3.logDbFlow(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = StringBuilderCache.get();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey());
            sb4.append("=?");
            sb2.append(StringBuilderCache.release(sb4));
            String strRelease = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
            for (Member member : CollectionsKt___CollectionsKt.filterNotNull(list)) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(member.getSortOrder()));
                contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_ROLE.getKey(), Integer.valueOf(member.getRole()));
                contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_ALIAS.getKey(), member.getAlias());
                contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SEC_UID.getKey(), member.getSecUid());
                contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SILENT.getKey(), Integer.valueOf(member.getSilent()));
                contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SILENT_TIME.getKey(), Long.valueOf(member.getSilentUtilTime()));
                contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_MENTION_TIME.getKey(), Long.valueOf(member.getMentionTime()));
                if (splitDbIMConversationMemberDaoO3.h3().update("participant", contentValues, strRelease, new String[]{str, String.valueOf(member.getUid())}) <= 0) {
                    member.setConversationType(i);
                    arrayList.add(member);
                }
            }
            Iterator it = arrayList.iterator();
            loop1: while (true) {
                z = true;
                while (it.hasNext()) {
                    ContentValues contentValuesD3 = splitDbIMConversationMemberDaoO3.D3((Member) it.next());
                    if (!z || BaseSingleDBProxy.w3(splitDbIMConversationMemberDaoO3.h3(), "participant", contentValuesD3) <= 0) {
                        z = false;
                    }
                }
            }
            splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.insertOrUpdateMemberNoTrans(String,Int,List)", jCurrentTimeMillis);
            splitDbIMConversationMemberDaoO3.getObserverUtils().onInsertOrUpdate(list, i);
        }
        return z;
    }

    @Override // X.InterfaceC20383414ib
    public final boolean insertOrUpdateMember(String str, int i, List<? extends Member> list, Map<Long, ? extends Member> map) {
        boolean z;
        ISQLiteDatabase iSQLiteDatabaseT3;
        Member member;
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            splitDbIMConversationMemberDaoO3.logDbFlow(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            try {
                iSQLiteDatabaseT3 = splitDbIMConversationMemberDaoO3.h3().t3("IMConversationMemberDao.insertOrUpdateMember(String,List)");
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
                    sb3.append("=?");
                    sb2.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" AND ");
                    sb4.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey());
                    sb4.append("=?");
                    sb2.append(StringBuilderCache.release(sb4));
                    String strRelease = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                    for (Member member2 : CollectionsKt___CollectionsKt.filterNotNull(list)) {
                        ContentValues contentValues = new ContentValues();
                        if (splitDbIMConversationMemberDaoO3.getIMClient().getOptions().groupMemberOpt) {
                            if (map == null) {
                                member = null;
                            } else {
                                try {
                                    member = map.get(Long.valueOf(member2.getUid()));
                                } catch (Throwable th) {
                                    th = th;
                                    z = false;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl5", "insorumem1", "java/lang/Throwable", ProfileManager.VERSION);
                                        splitDbIMConversationMemberDaoO3.loge("insertOrUpdateMember", th);
                                        IMMonitor.LIZLLL(splitDbIMConversationMemberDaoO3.imSdkContext, th);
                                        splitDbIMConversationMemberDaoO3.h3().j3(iSQLiteDatabaseT3, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                        getObserverUtils().onInsertOrUpdate(list, i);
                                        return z;
                                    } finally {
                                        splitDbIMConversationMemberDaoO3.h3().j3(iSQLiteDatabaseT3, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                    }
                                }
                            }
                            if (member2.absolutelyEqual(member)) {
                            }
                        }
                        contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(member2.getSortOrder()));
                        contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_ROLE.getKey(), Integer.valueOf(member2.getRole()));
                        contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_ALIAS.getKey(), member2.getAlias());
                        contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SEC_UID.getKey(), member2.getSecUid());
                        contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SILENT.getKey(), Integer.valueOf(member2.getSilent()));
                        contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SILENT_TIME.getKey(), Long.valueOf(member2.getSilentUtilTime()));
                        contentValues.put(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_MENTION_TIME.getKey(), Long.valueOf(member2.getMentionTime()));
                        if (splitDbIMConversationMemberDaoO3.h3().update("participant", contentValues, strRelease, new String[]{str, String.valueOf(member2.getUid())}) <= 0) {
                            member2.setConversationType(i);
                            arrayList.add(member2);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    loop1: while (true) {
                        z = true;
                        while (it.hasNext()) {
                            ContentValues contentValuesD3 = splitDbIMConversationMemberDaoO3.D3((Member) it.next());
                            if (!z || BaseSingleDBProxy.w3(splitDbIMConversationMemberDaoO3.h3(), "participant", contentValuesD3) <= 0) {
                                z = false;
                            }
                        }
                        try {
                            break loop1;
                        } catch (Throwable th2) {
                            th = th2;
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl5", "insorumem1", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMConversationMemberDaoO3.loge("insertOrUpdateMember", th);
                            IMMonitor.LIZLLL(splitDbIMConversationMemberDaoO3.imSdkContext, th);
                            splitDbIMConversationMemberDaoO3.h3().j3(iSQLiteDatabaseT3, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                            getObserverUtils().onInsertOrUpdate(list, i);
                            return z;
                        }
                    }
                    splitDbIMConversationMemberDaoO3.getReportManager().reportDBCost("SplitDbIMConversationMemberDao.insertOrUpdateMember(String,Int,List,Map)", jCurrentTimeMillis);
                } catch (Throwable th3) {
                    th = th3;
                    z = false;
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
                iSQLiteDatabaseT3 = null;
            }
        } else {
            z = false;
        }
        getObserverUtils().onInsertOrUpdate(list, i);
        return z;
    }
}
