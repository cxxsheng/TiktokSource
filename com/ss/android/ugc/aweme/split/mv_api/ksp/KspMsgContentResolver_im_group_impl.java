package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MWT;
import X.C0MXR;
import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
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
public final class KspMsgContentResolver_im_group_impl {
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
        arrayList.add(TuplesKt.to(new C0MWT(message), AFLambdaS447S0000000_34.get$arr$(68)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list = (List) linkedHashMap.get(7);
        if (list != null) {
            list.add(TuplesKt.to(new C0MWT(message), AFLambdaS447S0000000_34.get$arr$(69)));
        }
        linkedHashMap2.put(C0MWT.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
    }
}
