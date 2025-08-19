package com.ss.android.ugc.aweme.im.sdk.imcontacts;

import X.C0FCX;
import X.C0FQE;
import X.C378740EmL;
import X.C378760EmN;
import X.C380880Epn;
import X.C380910Epq;
import X.C380920Epr;
import X.C381010Eq0;
import X.C381030Eq2;
import X.C381040Eq3;
import X.InterfaceC380980Epx;
import android.os.SystemClock;
import com.aweme.im.platform.host.business.relation.contacts.IMContactBridgeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.exp.IMContactWriteInterceptSettings;
import com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class IMContactWriteAction {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!items.isEmpty()) {
            IMContactAdaptDataLayer.LIZ.getClass();
            if (IMContactAdaptDataLayer.LJIIJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("afterUpdateUser ");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(225), 31, null));
                C381010Eq0.LIZ(StringBuilderCache.release(sb));
                InterfaceC380980Epx interfaceC380980Epx = IMContactAdaptDataLayer.LIZLLL;
                if (interfaceC380980Epx != null) {
                    interfaceC380980Epx.LIZJ(items);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static void LIZIZ(IMUserWriteParam param, String str, List items) {
        ?? EmptyMap;
        String message;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(items, "items");
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(C0FQE.LIZ(), str)) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData, logId:");
        sb.append(jElapsedRealtimeNanos);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((Object) sb2);
        sb3.append(" start,");
        sb3.append(param);
        sb3.append(", fromUid:");
        sb3.append(str);
        sb3.append(", input:");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(226), 31, null));
        sb3.append(", ");
        C381010Eq0.LIZ(StringBuilderCache.release(sb3));
        ArrayList arrayList = new ArrayList();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            String uid = ((IMUser) it.next()).getUid();
            if (uid != null) {
                arrayList.add(uid);
            }
        }
        IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updateData-");
        sb4.append(param.LIZ);
        C380910Epq c380910EpqLIZ = C380920Epr.LIZ(arrayList, null, StringBuilderCache.release(sb4), listEmptyList);
        iMContactAdaptDataLayer.getClass();
        C380880Epn c380880EpnLJIIL = IMContactAdaptDataLayer.LJIIL(c380910EpqLIZ);
        if (!c380880EpnLJIIL.LIZIZ()) {
            sb2.append(C380880Epn.LIZ(c380880EpnLJIIL));
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C381010Eq0.LIZ(string);
            return;
        }
        List list = (List) c380880EpnLJIIL.LIZ;
        if (list != null) {
            EmptyMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                EmptyMap.put(((IMUser) obj).getUid(), obj);
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10)), 16));
        for (Object obj2 : items) {
            linkedHashMap.put(((IMUser) obj2).getUid(), obj2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                key = "";
            }
            Object obj3 = EmptyMap.get(key);
            if (obj3 != null) {
                arrayList2.add(TuplesKt.to(entry.getValue(), obj3));
            } else {
                arrayList3.add(entry.getValue());
            }
        }
        sb2.append(", modify existData, " + CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, (IMContactWriteAction$updateData$3) new Function1<Pair<? extends IMUser, ? extends IMUser>, CharSequence>() { // from class: com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactWriteAction$updateData$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends IMUser, ? extends IMUser> pair) {
                Pair<? extends IMUser, ? extends IMUser> it2 = pair;
                Intrinsics.checkNotNullParameter(it2, "it");
                String uid2 = it2.getFirst().getUid();
                if (uid2 == null) {
                    return "";
                }
                return uid2;
            }
        }, 31, null) + ", notExistData, " + CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(227), 31, null));
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C381010Eq0.LIZ(string2);
        List<String> listLIZ = ((C381030Eq2) IMContactWriteInterceptSettings.LIZ.getValue()).LIZ();
        if (listLIZ != null && (listLIZ.contains("all") || listLIZ.contains(param.LIZ))) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("updateData, skip local write ");
            sb5.append(param.LIZ);
            C381010Eq0.LIZ(StringBuilderCache.release(sb5));
        } else {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                IMUser iMUser = (IMUser) pair.getFirst();
                IMUser iMUser2 = (IMUser) pair.getSecond();
                Iterator it3 = param.LIZIZ.iterator();
                while (it3.hasNext()) {
                    ((IMUserColumnsV2) it3.next()).copyColumn(iMUser, iMUser2);
                }
            }
            if (!arrayList2.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it4 = param.LIZIZ.iterator();
                while (it4.hasNext()) {
                    linkedHashSet.add(((IMUserColumnsV2) it4.next()).getTableSource());
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    arrayList4.add(((Pair) it5.next()).getSecond());
                }
                C378760EmN c378760EmN = new C378760EmN(arrayList4, CollectionsKt___CollectionsKt.toList(linkedHashSet));
                PlatformAbility.LIZIZ.getRelation().LJJL();
                C380880Epn<Unit> c380880EpnLJIIL2 = IMContactBridgeService.LIZ.LJIIL(c378760EmN);
                if (c380880EpnLJIIL2.LIZIZ()) {
                    LIZ(arrayList4);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("updateData, local write from ");
                    sb6.append(param.LIZ);
                    sb6.append(" failed, ");
                    Exception exc = c380880EpnLJIIL2.LIZIZ;
                    if (exc != null) {
                        message = exc.getMessage();
                    } else {
                        message = null;
                    }
                    sb6.append(message);
                    C381010Eq0.LIZ(StringBuilderCache.release(sb6));
                }
            }
        }
        if ((!arrayList3.isEmpty()) && Intrinsics.areEqual(param.LIZJ, "request")) {
            List<String> listLIZIZ = ((C381030Eq2) IMContactWriteInterceptSettings.LIZ.getValue()).LIZIZ();
            if (listLIZIZ != null && (listLIZIZ.contains("all") || listLIZIZ.contains(param.LIZ))) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("updateData, skip fetch ");
                sb7.append(param.LIZ);
                C381010Eq0.LIZ(StringBuilderCache.release(sb7));
                return;
            }
            C378740EmL c378740EmLLIZ = C381040Eq3.LIZ(new ALambdaS892S0100000_8(arrayList3, (List<? extends C0FCX>) 276));
            IMContactAdaptDataLayer.LIZ.getClass();
            BuildersKt__Builders_commonKt.launch$default(IMContactAdaptDataLayer.LJ(), null, null, new IMContactWriteAction$fetchData$2(c378740EmLLIZ, null), 3, null);
        }
    }
}
