package com.ss.android.ugc.aweme.im.sdk.group.utils;

import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.AIIMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes54.dex */
public final class MemberListUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZJ(java.util.List r9) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.utils.MemberListUtil.LIZJ(java.util.List):java.util.List");
    }

    @JvmStatic
    public static final List<IMMember> LIZLLL(List<? extends IMMember> list, boolean z) {
        LinkedHashMap linkedHashMap;
        Integer numValueOf;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IMContact) it.next()).setType(-1);
            }
        }
        ArrayList arrayList = null;
        if (list != null) {
            linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                Member member = ((IMMember) obj).getMember();
                if (member != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                } else {
                    numValueOf = null;
                }
                Object arrayList2 = linkedHashMap.get(numValueOf);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
        } else {
            linkedHashMap = null;
        }
        ArrayList arrayList3 = new ArrayList();
        if (linkedHashMap != null) {
            List list2 = (List) linkedHashMap.get(Integer.valueOf(GroupRole.OWNER.getValue()));
            if (list2 != null) {
                LIZIZ(13, list2, arrayList3, z);
            }
            List list3 = (List) linkedHashMap.get(Integer.valueOf(GroupRole.MANAGER.getValue()));
            if (list3 != null) {
                LIZIZ(12, list3, arrayList3, z);
            }
            List list4 = (List) linkedHashMap.get(Integer.valueOf(GroupRole.ORDINARY.getValue()));
            if (list4 != null) {
                LIZIZ(14, list4, arrayList3, z);
            }
        }
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof AIIMMember) {
                    arrayList.add(obj2);
                }
            }
        }
        LIZIZ(28, arrayList, arrayList3, z);
        return arrayList3;
    }

    public static void LIZ(String conversationId, List list, Function0 callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "appendGroupMemberActiveInfo", null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new MemberListUtil$appendGroupMemberActiveInfo$1(list, callback, conversationId, null), 3, null);
    }

    public static void LIZIZ(int i, List list, List list2, boolean z) {
        if (list != null && !list.isEmpty()) {
            if (z) {
                ((IMMember) list.get(0)).setRelationListItemTypeWhenSearch(i);
            } else {
                ((IMContact) list.get(0)).setType(i);
            }
            ((ArrayList) list2).addAll(list);
        }
    }
}
