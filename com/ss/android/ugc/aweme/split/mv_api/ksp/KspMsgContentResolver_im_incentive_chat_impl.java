package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MM5;
import X.C0MM7;
import X.C0MXR;
import X.C1705190uMk;
import X.C1705200uMl;
import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class KspMsgContentResolver_im_incentive_chat_impl {
    public static final Map<Integer, Function2<Message, Boolean, Object>> LIZ = new LinkedHashMap();
    public static final Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> LIZIZ;
    public static final Map<Class<?>, Class<?>> LIZJ;
    public static final Map<Integer, Class<?>> LIZLLL;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJ;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJFF;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZJ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZLLL = linkedHashMap3;
        LJ = new ArrayList();
        ArrayList arrayList = new ArrayList();
        LJFF = arrayList;
        Message message = C0MXR.LIZJ;
        Intrinsics.checkNotNullExpressionValue(message, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C1705190uMk(message), AFLambdaS447S0000000_34.get$arr$(70)));
        if (linkedHashMap.get(138) == null) {
            linkedHashMap.put(138, new ArrayList());
        }
        List list = (List) linkedHashMap.get(138);
        if (list != null) {
            list.add(TuplesKt.to(new C1705190uMk(message), AFLambdaS447S0000000_34.get$arr$(71)));
        }
        linkedHashMap2.put(C1705190uMk.class, IncentiveContent.class);
        linkedHashMap3.put(138, IncentiveContent.class);
        arrayList.add(TuplesKt.to(new C0MM7(message), AFLambdaS447S0000000_34.get$arr$(72)));
        if (linkedHashMap.get(138) == null) {
            linkedHashMap.put(138, new ArrayList());
        }
        List list2 = (List) linkedHashMap.get(138);
        if (list2 != null) {
            list2.add(TuplesKt.to(new C0MM7(message), AFLambdaS447S0000000_34.get$arr$(73)));
        }
        linkedHashMap2.put(C0MM7.class, IncentiveContent.class);
        linkedHashMap3.put(138, IncentiveContent.class);
        arrayList.add(TuplesKt.to(new C1705200uMl(message), AFLambdaS447S0000000_34.get$arr$(74)));
        if (linkedHashMap.get(138) == null) {
            linkedHashMap.put(138, new ArrayList());
        }
        List list3 = (List) linkedHashMap.get(138);
        if (list3 != null) {
            list3.add(TuplesKt.to(new C1705200uMl(message), AFLambdaS447S0000000_34.get$arr$(75)));
        }
        linkedHashMap2.put(C1705200uMl.class, IncentiveContent.class);
        linkedHashMap3.put(138, IncentiveContent.class);
        arrayList.add(TuplesKt.to(new C0MM5(message), AFLambdaS447S0000000_34.get$arr$(76)));
        if (linkedHashMap.get(138) == null) {
            linkedHashMap.put(138, new ArrayList());
        }
        List list4 = (List) linkedHashMap.get(138);
        if (list4 != null) {
            list4.add(TuplesKt.to(new C0MM5(message), AFLambdaS447S0000000_34.get$arr$(77)));
        }
        linkedHashMap2.put(C0MM5.class, IncentiveContent.class);
        linkedHashMap3.put(138, IncentiveContent.class);
    }
}
