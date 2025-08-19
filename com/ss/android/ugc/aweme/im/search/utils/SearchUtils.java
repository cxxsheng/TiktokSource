package com.ss.android.ugc.aweme.im.search.utils;

import X.AbstractC2405611Izc;
import X.C0FEA;
import X.C0MPB;
import X.C0MPD;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C1849300y7B;
import X.C1849540y7Z;
import X.C1853220yDV;
import X.C1857240yJz;
import X.C1866710yZG;
import X.C194978119x;
import X.C579200Mgt;
import X.C962630b34;
import X.InterfaceC20431714qO;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class SearchUtils implements InterfaceC20431714qO {
    public static final SearchUtils LIZ = new SearchUtils();

    @Override // X.InterfaceC20431714qO
    public final void LIZJ() {
    }

    @Override // X.InterfaceC20431714qO
    public final void LJFF() {
    }

    @Override // X.InterfaceC20431714qO
    public final void LJI() {
    }

    @Override // X.InterfaceC20431714qO
    public final List<Integer> LIZLLL() {
        List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(7, 74, 140, 83, 8, 77, 5, 105, 24, 110, 19, 22, 21, 502, 118, 26, 152);
        if (SettingsFileMessageConfig.LIZ().LJIIIIZZ()) {
            listMutableListOf.add(150);
        }
        return listMutableListOf;
    }

    public static void LJIIIZ(String str) {
        if (str == null) {
            str = "";
        }
        IMLog.i("imsearch", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3  */
    @Override // X.InterfaceC20431714qO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<java.lang.String, java.lang.Integer> LIZ(com.bytedance.im.core.model.Message r8) {
        /*
            r7 = this;
            int r1 = r8.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.CONSULT_CHAT
            r4 = 1
            if (r1 != r0) goto Lf8
            r0 = 1
        La:
            r3 = 0
            if (r0 != 0) goto Lfb
            int r1 = r8.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.THREAD_CHAT
            if (r1 == r0) goto Lfb
            boolean r0 = r8.isRecalled()
            if (r0 == r4) goto Lfb
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = r0.LJLIL(r8, r4)
            if (r2 == 0) goto Lf5
            int r6 = r2.getType()
        L29:
            int r0 = r8.getMsgType()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            if (r5 == 0) goto Ld3
            int r1 = r5.intValue()
            r0 = 8
            if (r1 == r0) goto L82
            int r1 = r5.intValue()
            r0 = 77
            if (r1 == r0) goto L82
            int r1 = r5.intValue()
            r0 = 168(0xa8, float:2.35E-43)
            if (r1 == r0) goto L82
            int r1 = r5.intValue()
            r0 = 105(0x69, float:1.47E-43)
            if (r1 != r0) goto L71
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIL(r8)
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = r0.LJLIL(r8, r4)
            if (r0 == 0) goto L67
            java.lang.String r3 = r0.getSearchContent()
        L67:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.<init>(r3, r0)
            return r1
        L71:
            int r1 = r5.intValue()
            r0 = 150(0x96, float:2.1E-43)
            if (r1 != r0) goto Ld3
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            java.lang.String r3 = r0.LJIIJJI(r8)
            goto L67
        L82:
            java.util.Map r1 = r8.getLocalExt()
            java.lang.String r0 = "l:aweme_legal_title"
            java.lang.Object r4 = r1.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            java.util.Map r1 = r8.getLocalExt()
            java.lang.String r0 = "l:aweme_state"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lce
            java.lang.Integer r1 = kotlin.text.StringsKt.toIntOrNull(r0)
        La0:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            if (r0 == 0) goto Lcc
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r2
            if (r2 == 0) goto Lcc
            java.lang.String r2 = r2.getContentName()
        Lac:
            if (r1 == 0) goto Ld0
            int r0 = r1.intValue()
            if (r0 != 0) goto Ld0
            if (r4 == 0) goto L67
            if (r2 == 0) goto L67
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            r1.append(r2)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L67
        Lcc:
            r2 = r3
            goto Lac
        Lce:
            r1 = r3
            goto La0
        Ld0:
            java.lang.String r3 = ""
            goto L67
        Ld3:
            java.util.List r1 = r7.LIZLLL()
            int r0 = r8.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = r0.LJLIL(r8, r4)
            if (r0 == 0) goto L67
            java.lang.String r3 = r0.getSearchContent()
            goto L67
        Lf5:
            r6 = 0
            goto L29
        Lf8:
            r0 = 0
            goto La
        Lfb:
            android.util.Pair r1 = new android.util.Pair
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.utils.SearchUtils.LIZ(com.bytedance.im.core.model.Message):android.util.Pair");
    }

    public static String LJIIJJI(String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "'", " ", false, 4, (Object) null), "\"", " ", false, 4, (Object) null);
    }

    @Override // X.InterfaceC20431714qO
    public final void reportCost(String log, long j) {
        Intrinsics.checkNotNullParameter(log, "log");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(log);
        sb.append(" cost=");
        sb.append(jCurrentTimeMillis);
        IMLog.LIZIZ("imsearch", StringBuilderCache.release(sb));
    }

    public static String LJII(Integer num, IMUser iMUser) {
        String uniqueId;
        if (num != null) {
            if (num.intValue() == 0) {
                return C1729700v0H.LJIJI(iMUser);
            }
            String shortId = null;
            if (num != null) {
                if (num.intValue() == 1) {
                    Pair pairLJIJJ = C1729700v0H.LJIJJ(iMUser);
                    String str = (String) pairLJIJJ.getFirst();
                    if (!C579200Mgt.LJ(((Number) pairLJIJJ.getSecond()).intValue())) {
                        return str;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append((char) 65288);
                    if (iMUser != null) {
                        shortId = iMUser.getNickname();
                    }
                    sb.append(shortId);
                    sb.append((char) 65289);
                    return StringBuilderCache.release(sb);
                }
                if (num.intValue() == 2) {
                    if (iMUser != null) {
                        uniqueId = iMUser.getUniqueId();
                    } else {
                        uniqueId = null;
                    }
                    if (TextUtils.isEmpty(uniqueId)) {
                        if (iMUser != null) {
                            shortId = iMUser.getShortId();
                        }
                        uniqueId = shortId;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1729700v0H.LJIJI(iMUser));
                    sb2.append((char) 65288);
                    sb2.append(C0FEA.LIZ(R.string.__res_0x7f1148fb));
                    sb2.append(' ');
                    sb2.append(uniqueId);
                    sb2.append((char) 65289);
                    return StringBuilderCache.release(sb2);
                }
                return "";
            }
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC20431714qO
    public final String LIZIZ(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Intrinsics.checkNotNull(str);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        char c = 0;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            char c2 = 3;
            if (c == 0) {
                if (C194978119x.LJI(cCharAt)) {
                    c = 1;
                } else if (C194978119x.LJIIIZ(cCharAt)) {
                    c = 2;
                } else if (Character.isDigit(cCharAt)) {
                    c = 3;
                } else {
                    c = 4;
                }
                i = i2;
            }
            if (C194978119x.LJI(cCharAt)) {
                c2 = 1;
            } else if (C194978119x.LJIIIZ(cCharAt)) {
                c2 = 2;
            } else if (!Character.isDigit(cCharAt)) {
                c2 = 4;
            }
            if (c2 != c) {
                String strSubstring = str.substring(i, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
                i = i2;
                c = c2;
            }
            if (i2 == str.length() - 1) {
                String strSubstring2 = str.substring(i, str.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                arrayList.add(strSubstring2);
            }
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str2 = (String) next;
            if (C194978119x.LJI(str2.charAt(0))) {
                sb.append(str2);
                sb.append(" ");
                int length2 = str2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    String strSubstring3 = str2.substring(i3, str2.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    if (z) {
                        sb.append(strSubstring3);
                        sb.append(" ");
                    }
                    String strLJ = C194978119x.LJ(strSubstring3);
                    Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strLJ.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    sb.append(lowerCase);
                    sb.append(" ");
                    String strLJFF = C194978119x.LJFF(strSubstring3);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
                    String lowerCase2 = strLJFF.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    sb.append(lowerCase2);
                    sb.append(" ");
                }
            } else {
                sb.append(str2);
                sb.append(" ");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0108  */
    @Override // X.InterfaceC20431714qO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String[] LJ(java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.utils.SearchUtils.LJ(java.lang.String, boolean):java.lang.String[]");
    }

    public static Set LJIIJ(String str, final String enterFrom, final Function3 resBuilder, final Function2 merger) {
        List<String> listSplit;
        ArrayList arrayList;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(resBuilder, "resBuilder");
        Intrinsics.checkNotNullParameter(merger, "merger");
        final ArrayList arrayList2 = null;
        if (!C962630b34.LIZIZ) {
            return null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && (listSplit = new Regex("\\s+").split(str, 0)) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listSplit) {
                if (!StringsKt__StringsKt.isBlank((String) obj)) {
                    arrayList3.add(obj);
                }
            }
            final ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (i < C962630b34.LIZJ) {
                    arrayList4.add(next);
                }
                i = i2;
            }
            if (arrayList4.size() > 1) {
                if (arrayList4 != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        final String str2 = (String) it2.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key is ");
                        sb.append(str);
                        arrayList2.add(C1853220yDV.LIZIZ("IMSearch/queryGroups/splitSpace/search", StringBuilderCache.release(sb), new Function0<List<Object>>() { // from class: com.ss.android.ugc.aweme.im.search.utils.SearchUtils$queryGroupsSplitSpace$userList$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ List<Object> invoke() {
                                List listLJ = C1849540y7Z.LJ(str2, true, false, false, 24);
                                ArrayList arrayList5 = (ArrayList) listLJ;
                                arrayList5.isEmpty();
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10)), 16));
                                Iterator it3 = arrayList5.iterator();
                                while (it3.hasNext()) {
                                    C1857240yJz c1857240yJz = (C1857240yJz) it3.next();
                                    Pair pair = TuplesKt.to(c1857240yJz.LJ, new androidx.core.util.Pair(c1857240yJz.LJI, Integer.valueOf(c1857240yJz.LJFF)));
                                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                                }
                                C0MPD c0mpdLIZ = C0MPB.LIZ();
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it4 = arrayList5.iterator();
                                while (it4.hasNext()) {
                                    String str3 = ((C1857240yJz) it4.next()).LJ;
                                    if (str3 != null) {
                                        arrayList6.add(str3);
                                    }
                                }
                                List<Member> listLIZIZ = c0mpdLIZ.LIZIZ(arrayList6);
                                Function3<Conversation, LinkedHashSet<androidx.core.util.Pair<IMUser, Integer>>, List<String>, Object> function3 = resBuilder;
                                List<String> list = arrayList4;
                                ArrayList arrayList7 = new ArrayList();
                                for (Member member : listLIZIZ) {
                                    Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(member.getConversationId(), false);
                                    androidx.core.util.Pair pair2 = (androidx.core.util.Pair) linkedHashMap.getOrDefault(String.valueOf(member.getUid()), null);
                                    if (pair2 == null) {
                                        IMModuleTag iMModuleTag = IMModuleTag.SEARCH;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("queryGroupsSplitSpace uid: ");
                                        sb2.append(member.getUid());
                                        sb2.append(" not found in hitInfoMap");
                                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                                    } else {
                                        F f = pair2.first;
                                        if (f != 0) {
                                            LinkedHashSet<androidx.core.util.Pair<IMUser, Integer>> linkedHashSet = new LinkedHashSet<>();
                                            linkedHashSet.add(new androidx.core.util.Pair<>(f, pair2.second));
                                            Object objInvoke2 = function3.invoke(conversationLJIILL, linkedHashSet, list);
                                            if (objInvoke2 != null) {
                                                arrayList7.add(objInvoke2);
                                            }
                                        }
                                    }
                                }
                                return arrayList7;
                            }
                        }));
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        List<ConversationCoreInfo> listLIZ = C0MPB.LIZ().LIZ((String) it3.next());
                        ArrayList arrayList5 = new ArrayList();
                        Iterator<T> it4 = listLIZ.iterator();
                        while (it4.hasNext()) {
                            Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(((ConversationCoreInfo) it4.next()).getConversationId(), false);
                            if (conversationLJIILL != null && !conversationLJIILL.isConsultChat() && !conversationLJIILL.isThreadChat() && (objInvoke = resBuilder.invoke(conversationLJIILL, new LinkedHashSet(), arrayList4)) != null) {
                                arrayList5.add(objInvoke);
                            }
                        }
                        arrayList.add(arrayList5);
                    }
                } else {
                    arrayList = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key is ");
                sb2.append(str);
                final ArrayList arrayList6 = arrayList;
                return (Set) C1853220yDV.LIZIZ("IMSearch/queryGroups/splitSpace/union", StringBuilderCache.release(sb2), new Function0<LinkedHashSet<Object>>() { // from class: com.ss.android.ugc.aweme.im.search.utils.SearchUtils$queryGroupsSplitSpace$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ LinkedHashSet<Object> invoke() {
                        LinkedHashSet<Object> linkedHashSet;
                        List list;
                        List list2;
                        List<String> list3 = arrayList4;
                        Integer numValueOf = null;
                        if (list3 != null) {
                            List<List<Object>> list4 = arrayList2;
                            List<List<Object>> list5 = arrayList6;
                            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                            Iterator<T> it5 = list3.iterator();
                            int i3 = 0;
                            while (it5.hasNext()) {
                                it5.next();
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                if (list4 != null && (list2 = (List) CollectionsKt___CollectionsKt.getOrNull(list4, i3)) != null) {
                                    linkedHashSet2.addAll(list2);
                                }
                                if (list5 != null && (list = (List) CollectionsKt___CollectionsKt.getOrNull(list5, i3)) != null) {
                                    linkedHashSet2.addAll(list);
                                }
                                arrayList7.add(linkedHashSet2);
                                i3 = i4;
                            }
                            Function2<Object, Object, Object> function2 = merger;
                            Iterator it6 = arrayList7.iterator();
                            if (it6.hasNext()) {
                                Object next2 = it6.next();
                                while (it6.hasNext()) {
                                    HashSet hashSet = (HashSet) it6.next();
                                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                                    Iterator it7 = ((HashSet) next2).iterator();
                                    while (it7.hasNext()) {
                                        Object next3 = it7.next();
                                        Iterator it8 = hashSet.iterator();
                                        while (it8.hasNext()) {
                                            Object next4 = it8.next();
                                            if (next3.equals(next4)) {
                                                linkedHashSet3.add(function2.invoke(next3, next4));
                                            }
                                        }
                                    }
                                    next2 = linkedHashSet3;
                                }
                                linkedHashSet = (LinkedHashSet) next2;
                            } else {
                                throw new UnsupportedOperationException("Empty collection can't be reduced.");
                            }
                        } else {
                            linkedHashSet = null;
                        }
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        String str3 = enterFrom;
                        str3.toString();
                        pairArr[1] = TuplesKt.to("enter_from", str3);
                        List<String> list6 = arrayList4;
                        if (list6 != null) {
                            numValueOf = Integer.valueOf(list6.size());
                        }
                        pairArr[2] = TuplesKt.to("count", String.valueOf(numValueOf));
                        C1866710yZG.LJFF("im_multi_search", MapsKt__MapsKt.mapOf(pairArr));
                        return linkedHashSet;
                    }
                });
            }
        }
        return null;
    }

    public static SpannableStringBuilder LJIIIIZZ(String str, int i, String str2, int i2, int i3, int i4) {
        int i5;
        String lowerCase;
        boolean z;
        String str3;
        int i6 = i3;
        if ((i4 & 32) != 0) {
            i5 = UserPublishActiveness.INVALID_VALUE;
        } else {
            i5 = 0;
        }
        if ((i4 & 64) != 0) {
            i6 = R.color.__res_0x7f060180;
        }
        DefaultFlavorService.LIZIZ().LJJJJL(i6);
        String strLJIIJJI = LJIIJJI(str2, false);
        if (strLJIIJJI != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = strLJIIJJI.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        Intrinsics.checkNotNull(lowerCase);
        List<String> listSplit = new Regex("\\s+").split(lowerCase, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listSplit.iterator();
        int i7 = 0;
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((String) next).length() > 0 && i7 < i5) {
                arrayList.add(next);
            }
            i7 = i8;
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int length = strArr.length;
        int i9 = -1;
        int i10 = 0;
        int i11 = -1;
        int iLIZJ = -1;
        int length2 = -1;
        while (i10 < length) {
            String str4 = strArr[i10];
            int length3 = i;
            while (true) {
                int iLIZIZ = C1849300y7B.LIZIZ(str, str4, length3, z);
                if (iLIZIZ <= i9) {
                    break;
                }
                if (i11 < 0) {
                    i11 = iLIZIZ;
                }
                if (iLIZJ < 0) {
                    iLIZJ = iLIZIZ;
                }
                if (str4.length() + iLIZIZ > length2) {
                    length2 = str4.length() + iLIZIZ;
                }
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), i6)), iLIZIZ, str4.length() + iLIZIZ, 33);
                length3 = str4.length() + iLIZIZ;
                i9 = -1;
                z = true;
            }
            if (!TextUtils.isEmpty(str4)) {
                String lowerCase2 = str4.toString().toLowerCase();
                ArrayList arrayList2 = new ArrayList();
                AbstractC2405611Izc.LIZ(0, lowerCase2, arrayList2, new ArrayList());
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            ArrayList arrayList3 = (ArrayList) arrayList2.get(size);
                            iLIZJ = C1849300y7B.LIZJ(str, length3, arrayList3);
                            if (i11 < 0) {
                                i11 = iLIZJ;
                            }
                            if (iLIZJ >= 0) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), i6)), iLIZJ, arrayList3.size() + iLIZJ, 33);
                                break;
                            }
                            size--;
                        }
                    }
                }
            }
            i10++;
            i9 = -1;
            z = true;
        }
        android.util.Pair pair = new android.util.Pair(spannableStringBuilder, Integer.valueOf(i11));
        if (strArr.length == 0) {
            str3 = "";
        } else {
            str3 = strArr[0];
        }
        SpannableStringBuilder spannableStringBuilderDelete = (SpannableStringBuilder) pair.first;
        Integer num = (Integer) pair.second;
        if (spannableStringBuilderDelete.length() > i2) {
            int i12 = i2 - 3;
            if (num.intValue() + str3.length() > i12 && num.intValue() > 0) {
                if ((spannableStringBuilderDelete.length() - i2) + 3 + i <= num.intValue()) {
                    spannableStringBuilderDelete = spannableStringBuilderDelete.delete(i, (spannableStringBuilderDelete.length() - i2) + 3 + i).insert(i, (CharSequence) "...");
                } else {
                    Intrinsics.checkNotNull(num);
                    SpannableStringBuilder spannableStringBuilderInsert = spannableStringBuilderDelete.delete(i, num.intValue()).insert(i, (CharSequence) "...").insert(i12, (CharSequence) "...");
                    spannableStringBuilderDelete = spannableStringBuilderInsert.delete(i2, spannableStringBuilderInsert.length());
                }
            } else {
                SpannableStringBuilder spannableStringBuilderInsert2 = spannableStringBuilderDelete.insert(i12, (CharSequence) "...");
                spannableStringBuilderDelete = spannableStringBuilderInsert2.delete(i2, spannableStringBuilderInsert2.length());
            }
        }
        Intrinsics.checkNotNull(spannableStringBuilderDelete);
        return spannableStringBuilderDelete;
    }
}
