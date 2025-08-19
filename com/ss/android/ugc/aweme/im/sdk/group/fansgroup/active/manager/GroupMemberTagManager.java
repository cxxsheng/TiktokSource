package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.manager;

import Y.AContinuationS657S0100000_1;
import android.content.ContentValues;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.internal.IDbService;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.manager.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberTagColumn;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.TagType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagManager {
    public static final GroupMemberTagManager LIZ = new GroupMemberTagManager();

    public static void LIZ(final String groupId, final long j, final long j2, final long j3, Function1 callback) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMLog iMLog = IMLog.LIZ;
        ImTask.callInBackground("GroupMemberTagManager_queryAllTagsFromDbNew", new Callable() { // from class: X.0v0b
            /* JADX WARN: Not initialized variable reg: 4, insn: 0x01b2: MOVE (r14 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:459186), block:B:53:0x01b2 */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00ee A[PHI: r4
              0x00ee: PHI (r4v3 X.0v0Y) = (r4v2 X.0v0Y), (r4v4 X.0v0Y) binds: [B:18:0x00ec, B:11:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x01b5  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 441
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1729900v0b.call():java.lang.Object");
            }
        }).continueWith(new AContinuationS657S0100000_1(new ALambdaS896S0100000_12(callback, (Function1<? super Long, Unit>) 431), 3), Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZIZ(final String groupId, final String groupOwnerSecUid, final List updateList, final List list, final List list2, final boolean z) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupOwnerSecUid, "groupOwnerSecUid");
        Intrinsics.checkNotNullParameter(updateList, "updateList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDataBaseNew: groupId： ");
        sb.append(groupId);
        IMLog.LIZ(StringBuilderCache.release(sb));
        ImTask.callInBackground("GroupMemberTagManager_updateDataBaseNew", new Callable() { // from class: X.0v0c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object next;
                int value;
                String strValueOf;
                Integer num;
                Integer numValueOf;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String secUid = C568800MCl.LIZJ();
                List<BaseMemberTagModel> list3 = updateList;
                String groupId2 = groupId;
                String groupOwnerSecUid2 = groupOwnerSecUid;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it = list3.iterator();
                while (true) {
                    String strLJIIJJI = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    BaseMemberTagModel m2 = (BaseMemberTagModel) it.next();
                    Intrinsics.checkNotNullParameter(groupId2, "groupId");
                    Intrinsics.checkNotNullParameter(groupOwnerSecUid2, "groupOwnerSecUid");
                    Intrinsics.checkNotNullParameter(m2, "m");
                    C1729920v0d c1729920v0d = new C1729920v0d();
                    c1729920v0d.LIZ = groupId2;
                    c1729920v0d.LIZIZ = m2.getSecUid();
                    if (m2 instanceof GroupMemberActiveTagModel) {
                        numValueOf = Integer.valueOf(TagType.Active.getValue());
                    } else if (m2 instanceof GroupMemberClubTagModel) {
                        numValueOf = Integer.valueOf(TagType.Club.getValue());
                    } else if (m2 instanceof GroupMemberFansValueTagModel) {
                        numValueOf = Integer.valueOf(TagType.FansValue.getValue());
                    } else {
                        numValueOf = null;
                    }
                    c1729920v0d.LIZJ = numValueOf;
                    try {
                        strLJIIJJI = GsonUtil.LJIIJJI(m2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.tag2.gro10", "con14daomod", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.i("convert2DaoModel: " + e);
                    }
                    c1729920v0d.LIZLLL = strLJIIJJI;
                    c1729920v0d.LJ = groupOwnerSecUid2;
                    arrayList.add(c1729920v0d);
                }
                IMLog.i("GroupMemberTagManager", "insertOrReplace()");
                InterfaceC20446414sl interfaceC20446414slLIZIZ = C1754270vdu.LIZJ().LIZIZ();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1729920v0d c1729920v0d2 = (C1729920v0d) it2.next();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(GroupMemberTagColumn.COLUMN_GROUP_ID.getKey(), c1729920v0d2.LIZ);
                    contentValues.put(GroupMemberTagColumn.COLUMN_MEMBER_SEC_ID.getKey(), c1729920v0d2.LIZIZ);
                    contentValues.put(GroupMemberTagColumn.COLUMN_TAG_TYPE.getKey(), c1729920v0d2.LIZJ);
                    contentValues.put(GroupMemberTagColumn.COLUMN_TAG_CONTENT.getKey(), c1729920v0d2.LIZLLL);
                    contentValues.put(GroupMemberTagColumn.COLUMN_GROUP_OWNER_SEC_ID.getKey(), c1729920v0d2.LJ);
                    C1754270vdu.LIZJ().LIZJ("FANS_GROUP_MEMBER_TAG_INFO", contentValues);
                }
                C1754270vdu.LIZJ().LJ(interfaceC20446414slLIZIZ);
                GroupMemberTagManager groupMemberTagManager = GroupMemberTagManager.LIZ;
                Intrinsics.checkNotNull(secUid);
                String groupOwnerSecUid3 = groupOwnerSecUid;
                int value2 = TagType.FansValue.getValue();
                groupMemberTagManager.getClass();
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        C1729920v0d c1729920v0d3 = (C1729920v0d) next;
                        if (Intrinsics.areEqual(c1729920v0d3.LIZIZ, secUid) && (num = c1729920v0d3.LIZJ) != null && num.intValue() == value2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1729920v0d daoModel = (C1729920v0d) next;
                if (daoModel == null || !C1748690vUu.LIZ(secUid)) {
                    groupMemberTagManager = null;
                }
                if (groupMemberTagManager != null) {
                    Intrinsics.checkNotNull(secUid);
                    Intrinsics.checkNotNull(daoModel);
                    Intrinsics.checkNotNullParameter(secUid, "secUid");
                    Intrinsics.checkNotNullParameter(groupOwnerSecUid3, "groupOwnerSecUid");
                    Intrinsics.checkNotNullParameter(daoModel, "daoModel");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GroupMemberTagColumn.COLUMN_MEMBER_SEC_ID.getKey());
                    sb2.append("=? and ");
                    sb2.append(GroupMemberTagColumn.COLUMN_GROUP_OWNER_SEC_ID.getKey());
                    sb2.append("=? and ");
                    sb2.append(GroupMemberTagColumn.COLUMN_TAG_TYPE.getKey());
                    sb2.append("=?");
                    String strRelease = StringBuilderCache.release(sb2);
                    String[] strArr = {secUid, groupOwnerSecUid3, String.valueOf(value2)};
                    IDbService iDbServiceLIZJ = C1754270vdu.LIZJ();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(GroupMemberTagColumn.COLUMN_TAG_CONTENT.getKey(), daoModel.LIZLLL);
                    contentValues2.put(GroupMemberTagColumn.COLUMN_TAG_UPDATE_SERVER_TIME.getKey(), (Long) null);
                    contentValues2.put(GroupMemberTagColumn.COLUMN_TAG_UPDATE_TIME.getKey(), (Long) null);
                    iDbServiceLIZJ.update(contentValues2, strRelease, strArr);
                }
                if (z) {
                    GroupMemberTagManager groupMemberTagManager2 = GroupMemberTagManager.LIZ;
                    String groupId3 = groupId;
                    List<BaseMemberTagModel> list4 = list;
                    List<BaseMemberTagModel> list5 = list2;
                    groupMemberTagManager2.getClass();
                    IMLog iMLog = IMLog.LIZ;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    if (list5 != null) {
                        Iterator<T> it4 = list5.iterator();
                        while (it4.hasNext()) {
                            String secUid2 = ((BaseMemberTagModel) it4.next()).getSecUid();
                            if (secUid2 != null) {
                                linkedHashSet.add(secUid2);
                            }
                        }
                    }
                    if (list4 != null) {
                        Iterator<T> it5 = list4.iterator();
                        while (it5.hasNext()) {
                            String secUid3 = ((BaseMemberTagModel) it5.next()).getSecUid();
                            if (secUid3 != null && !linkedHashSet.contains(secUid3)) {
                                Intrinsics.checkNotNullParameter(groupId3, "groupId");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(GroupMemberTagColumn.COLUMN_GROUP_ID.getKey());
                                sb3.append("=? and ");
                                sb3.append(GroupMemberTagColumn.COLUMN_MEMBER_SEC_ID.getKey());
                                sb3.append("=?");
                                C1754270vdu.LIZJ().delete("FANS_GROUP_MEMBER_TAG_INFO", StringBuilderCache.release(sb3), new String[]{groupId3, secUid3});
                            }
                        }
                    }
                    HashSet hashSet = new HashSet();
                    if (list5 != null) {
                        for (BaseMemberTagModel baseMemberTagModel : list5) {
                            if (baseMemberTagModel instanceof GroupMemberActiveTagModel) {
                                strValueOf = String.valueOf(TagType.Active.getValue());
                            } else if (baseMemberTagModel instanceof GroupMemberClubTagModel) {
                                strValueOf = String.valueOf(TagType.Club.getValue());
                            } else if (!(baseMemberTagModel instanceof GroupMemberFansValueTagModel)) {
                                strValueOf = "";
                            } else {
                                strValueOf = String.valueOf(TagType.FansValue.getValue());
                            }
                            String secUid4 = baseMemberTagModel.getSecUid();
                            if (secUid4 != null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(secUid4);
                                sb4.append(strValueOf);
                                hashSet.add(StringBuilderCache.release(sb4));
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (list4 != null) {
                        for (BaseMemberTagModel baseMemberTagModel2 : list4) {
                            if (baseMemberTagModel2 instanceof GroupMemberActiveTagModel) {
                                value = TagType.Active.getValue();
                            } else if (baseMemberTagModel2 instanceof GroupMemberClubTagModel) {
                                value = TagType.Club.getValue();
                            } else if (baseMemberTagModel2 instanceof GroupMemberFansValueTagModel) {
                                value = TagType.FansValue.getValue();
                            } else {
                                value = 0;
                            }
                            String secUid5 = baseMemberTagModel2.getSecUid();
                            if (secUid5 != null) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(secUid5);
                                sb5.append(value);
                                if (!hashSet.contains(StringBuilderCache.release(sb5))) {
                                    C1729920v0d c1729920v0d4 = new C1729920v0d();
                                    c1729920v0d4.LIZ = groupId3;
                                    c1729920v0d4.LIZIZ = secUid5;
                                    c1729920v0d4.LIZJ = Integer.valueOf(value);
                                    arrayList2.add(c1729920v0d4);
                                }
                            }
                        }
                    }
                    IMLog.i("GroupMemberTagManager", "delete");
                    InterfaceC20446414sl interfaceC20446414slLIZIZ2 = C1754270vdu.LIZJ().LIZIZ();
                    Iterator it6 = arrayList2.iterator();
                    while (it6.hasNext()) {
                        C1729920v0d c1729920v0d5 = (C1729920v0d) it6.next();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(GroupMemberTagColumn.COLUMN_GROUP_ID.getKey());
                        sb6.append("=? and ");
                        sb6.append(GroupMemberTagColumn.COLUMN_MEMBER_SEC_ID.getKey());
                        sb6.append("=? and ");
                        sb6.append(GroupMemberTagColumn.COLUMN_TAG_TYPE.getKey());
                        sb6.append("=?");
                        C1754270vdu.LIZJ().delete("FANS_GROUP_MEMBER_TAG_INFO", StringBuilderCache.release(sb6), new String[]{c1729920v0d5.LIZ, c1729920v0d5.LIZIZ, String.valueOf(c1729920v0d5.LIZJ)});
                    }
                    C1754270vdu.LIZJ().LJ(interfaceC20446414slLIZIZ2);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C1848800y6N.LJJJ(jCurrentTimeMillis, "member_tag", new HashMap());
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("updateDBCostTime: ");
                sb7.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                IMLog.i(StringBuilderCache.release(sb7));
                return Unit.INSTANCE;
            }
        });
    }
}
