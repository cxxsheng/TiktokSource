package com.ss.android.ugc.aweme.localize.biz.user;

import X.C377580EkT;
import X.C377780Ekn;
import X.C378200ElT;
import X.C378330Elg;
import X.InterfaceC377530EkO;
import X.InterfaceC377570EkS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactUCAndroidSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserTableDiffChecker implements InterfaceC377570EkS {
    public static final UserTableDiffChecker LIZ = new UserTableDiffChecker();

    @Override // X.InterfaceC377570EkS
    public final List<String> LIZ() {
        if (IMProxy.get().getContactService().LJI() && !IMContactUCAndroidSettings.LIZ().LJ()) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"uid", "nickname", "remark_name", "need_fts"});
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC377570EkS
    public final void LIZIZ(C377580EkT<? extends InterfaceC377530EkO> model) {
        boolean z;
        String strLIZIZ;
        String strLIZIZ2;
        int iIntValue;
        Integer numLIZ;
        String strLIZIZ3;
        LocalizeUserEntity localizeUserEntity;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZ.isEmpty()) {
            C378330Elg.LIZ("userFts checkBeforeWrite, oldMap empty");
            for (InterfaceC377530EkO interfaceC377530EkO : model.LIZIZ) {
                if ((interfaceC377530EkO instanceof LocalizeUserEntity) && (localizeUserEntity = (LocalizeUserEntity) interfaceC377530EkO) != null) {
                    localizeUserEntity.setNeedBuildFtsIndex(1);
                }
            }
            SocialContactDataServiceImpl.LIZ.getClass();
            C378330Elg.LIZ("notifyFtsChange");
            Function0<Unit> function0 = SocialContactDataServiceImpl.LIZIZ;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = model.LIZ.iterator();
        while (true) {
            String str = "";
            z = false;
            if (!it.hasNext()) {
                break;
            }
            C377780Ekn c377780Ekn = (C377780Ekn) it.next();
            C378200ElT c378200ElTLIZ = c377780Ekn.LIZ();
            if (c378200ElTLIZ != null && (strLIZIZ3 = c378200ElTLIZ.LIZIZ()) != null) {
                str = strLIZIZ3;
            }
            if (str.length() > 0) {
                linkedHashMap.put(str, c377780Ekn);
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<? extends InterfaceC377530EkO> it2 = model.LIZIZ.iterator();
        boolean z2 = false;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            InterfaceC377530EkO next = it2.next();
            if (!(next instanceof LocalizeUserEntity)) {
                C378330Elg.LIZ("userFts checkBeforeWrite, type not LocalizeUserEntity,error");
                break;
            }
            LocalizeUserEntity localizeUserEntity2 = (LocalizeUserEntity) next;
            String uidValue = localizeUserEntity2.getUidValue();
            if (uidValue == null) {
                uidValue = "";
            }
            C377780Ekn c377780Ekn2 = (C377780Ekn) linkedHashMap.get(uidValue);
            if (c377780Ekn2 == null) {
                localizeUserEntity2.setNeedBuildFtsIndex(1);
                arrayList2.add(uidValue);
                z2 = true;
            } else {
                C378200ElT c378200ElT = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(c377780Ekn2.LIZ, 1);
                if (c378200ElT != null) {
                    strLIZIZ = c378200ElT.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C378200ElT c378200ElT2 = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(c377780Ekn2.LIZ, 2);
                if (c378200ElT2 != null) {
                    strLIZIZ2 = c378200ElT2.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                C378200ElT c378200ElT3 = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(c377780Ekn2.LIZ, 3);
                if (c378200ElT3 != null && (numLIZ = c378200ElT3.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 1;
                }
                if (Intrinsics.areEqual(localizeUserEntity2.getNicknameValue(), strLIZIZ) && Intrinsics.areEqual(localizeUserEntity2.getRemarkNameValue(), strLIZIZ2)) {
                    localizeUserEntity2.setNeedBuildFtsIndex(iIntValue);
                    if (iIntValue == 1) {
                        arrayList3.add(uidValue);
                    }
                } else {
                    localizeUserEntity2.setNeedBuildFtsIndex(1);
                    arrayList.add(uidValue);
                    z = true;
                }
            }
        }
        StringBuilder sb = new StringBuilder("userFts beforeWriteData");
        if (!arrayList3.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", keepOldNeedIds:");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(236), 31, null));
            sb.append(StringBuilderCache.release(sb2));
        }
        if (!arrayList.isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", ftsChangeIds:");
            sb3.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(237), 31, null));
            sb.append(StringBuilderCache.release(sb3));
        }
        if (!arrayList2.isEmpty()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", insertIds:");
            sb4.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(238), 31, null));
            sb.append(StringBuilderCache.release(sb4));
        }
        StringBuilder sb5 = new StringBuilder();
        if (!z && !z2) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("no change, ");
            sb6.append((Object) sb);
            sb5.append(StringBuilderCache.release(sb6));
        } else {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("change, ");
            sb7.append((Object) sb);
            sb5.append(StringBuilderCache.release(sb7));
            SocialContactDataServiceImpl.LIZ.getClass();
            C378330Elg.LIZ("notifyFtsChange");
            Function0<Unit> function02 = SocialContactDataServiceImpl.LIZIZ;
            if (function02 != null) {
                function02.invoke();
            }
        }
        String string = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C378330Elg.LIZ(string);
    }
}
