package com.ss.android.ugc.aweme.closefriends.relation.uc;

import X.C113X;
import X.C117F;
import X.C117I;
import X.C379200En5;
import X.C379630Enm;
import X.C382250Es0;
import X.C382270Es2;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CloseFriendsUCHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static C382270Es2 LIZ(C379200En5 from) {
        CloseFriendModel closeFriendModel;
        int closeFriendType;
        CloseFriendModel closeFriendModel2;
        Intrinsics.checkNotNullParameter(from, "from");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = from.LIZJ.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C379630Enm c379630Enm = from.LIZ.get(next);
            if (c379630Enm != null && (closeFriendModel2 = c379630Enm.LJII) != null && closeFriendModel2.getCloseFriendType() != 0) {
                String uid = closeFriendModel2.getUid();
                if (uid != null) {
                    str = uid;
                }
                arrayList2.add(new C382250Es0(str, C117F.LIZIZ(closeFriendModel2.getCloseFriendType()), CloseFriendRelationStatus.None));
            } else {
                arrayList3.add(next);
            }
        }
        if (!arrayList3.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uc sync, skip notify delete ids:");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(182), 31, null));
            C117I.LIZ(StringBuilderCache.release(sb));
        }
        List<C379630Enm> list = from.LIZIZ;
        ArrayList arrayList4 = new ArrayList();
        if (!list.isEmpty()) {
            ArrayList arrayList5 = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                CloseFriendModel closeFriendModel3 = ((C379630Enm) it2.next()).LJII;
                if (closeFriendModel3 != null) {
                    Map<String, C379630Enm> map = from.LIZ;
                    String uid2 = closeFriendModel3.getUid();
                    if (uid2 == null) {
                        uid2 = "";
                    }
                    C379630Enm c379630Enm2 = map.get(uid2);
                    if (c379630Enm2 != null) {
                        closeFriendModel = c379630Enm2.LJII;
                        if (closeFriendModel != null && closeFriendModel.getCloseFriendType() == closeFriendModel3.getCloseFriendType()) {
                            String uid3 = closeFriendModel3.getUid();
                            if (uid3 == null) {
                                uid3 = "";
                            }
                            arrayList5.add(uid3);
                        }
                    } else {
                        closeFriendModel = null;
                    }
                    String uid4 = closeFriendModel3.getUid();
                    if (uid4 == null) {
                        uid4 = "";
                    }
                    if (closeFriendModel != null) {
                        closeFriendType = closeFriendModel.getCloseFriendType();
                    } else {
                        closeFriendType = 0;
                    }
                    arrayList4.add(new C382250Es0(uid4, C117F.LIZIZ(closeFriendType), C117F.LIZIZ(closeFriendModel3.getCloseFriendType())));
                }
            }
            if (!arrayList5.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uc sync, skip notify update ids:");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList5, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(181), 31, null));
                C117I.LIZ(StringBuilderCache.release(sb2));
            }
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList4);
        return new C382270Es2(arrayList, SyncSampleEntry.TYPE, new C113X(0, "", "", new Bundle()));
    }
}
