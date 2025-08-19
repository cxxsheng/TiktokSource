package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MXR;
import X.C1703840uKZ;
import X.C1703850uKa;
import X.C1703980uKn;
import X.C1703990uKo;
import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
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
public final class KspMsgContentResolver_streak {
    public static final Map<Integer, Function2<Message, Boolean, Object>> LIZ = new LinkedHashMap();
    public static final Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> LIZIZ = new LinkedHashMap();
    public static final Map<Class<?>, Class<?>> LIZJ;
    public static final Map<Integer, Class<?>> LIZLLL;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJ;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJFF;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZJ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZLLL = linkedHashMap2;
        ArrayList arrayList = new ArrayList();
        LJ = arrayList;
        LJFF = new ArrayList();
        Message message = C0MXR.LIZJ;
        Intrinsics.checkNotNullExpressionValue(message, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C1703990uKo(message), AFLambdaS447S0000000_34.get$arr$(78)));
        linkedHashMap.put(C1703990uKo.class, SystemContent.class);
        linkedHashMap2.put(1, SystemContent.class);
        arrayList.add(TuplesKt.to(new C1703980uKn(message), AFLambdaS447S0000000_34.get$arr$(79)));
        linkedHashMap.put(C1703980uKn.class, SystemContent.class);
        linkedHashMap2.put(1, SystemContent.class);
        arrayList.add(TuplesKt.to(new C1703840uKZ(message), AFLambdaS447S0000000_34.get$arr$(80)));
        linkedHashMap.put(C1703840uKZ.class, FlamePetSynopsisContent.class);
        linkedHashMap2.put(146, FlamePetSynopsisContent.class);
        arrayList.add(TuplesKt.to(new C1703850uKa(message), AFLambdaS447S0000000_34.get$arr$(81)));
        linkedHashMap.put(C1703850uKa.class, FlamePetSynopsisContent.class);
        linkedHashMap2.put(146, FlamePetSynopsisContent.class);
    }
}
