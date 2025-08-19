package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MRV;
import X.C0MXR;
import X.C1703810uKW;
import X.C1703830uKY;
import X.C1703870uKc;
import X.C1703880uKd;
import X.C1703890uKe;
import X.C1703900uKf;
import X.C572630MRe;
import X.C572700MRl;
import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketExchangeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketFaceToFaceContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketGroupV2Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class KspMsgContentResolver_aweme_fund_impl {
    public static final Map<Integer, Function2<Message, Boolean, Object>> LIZ;
    public static final Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> LIZIZ;
    public static final Map<Class<?>, Class<?>> LIZJ;
    public static final Map<Integer, Class<?>> LIZLLL;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJ;
    public static final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJFF;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZJ = linkedHashMap3;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LIZLLL = linkedHashMap4;
        LJ = new ArrayList();
        ArrayList arrayList = new ArrayList();
        LJFF = arrayList;
        Message message = C0MXR.LIZJ;
        Intrinsics.checkNotNullExpressionValue(message, "<get-stubMessage>(...)");
        arrayList.add(TuplesKt.to(new C1703810uKW(message), AFLambdaS447S0000000_34.get$arr$(14)));
        if (linkedHashMap2.get(139) == null) {
            linkedHashMap2.put(139, new ArrayList());
        }
        List list = (List) linkedHashMap2.get(139);
        if (list != null) {
            list.add(TuplesKt.to(new C1703810uKW(message), AFLambdaS447S0000000_34.get$arr$(15)));
        }
        linkedHashMap3.put(C1703810uKW.class, PetFansRedPacketContent.class);
        linkedHashMap4.put(139, PetFansRedPacketContent.class);
        arrayList.add(TuplesKt.to(new C1703830uKY(message), AFLambdaS447S0000000_34.get$arr$(16)));
        if (linkedHashMap2.get(140) == null) {
            linkedHashMap2.put(140, new ArrayList());
        }
        List list2 = (List) linkedHashMap2.get(140);
        if (list2 != null) {
            list2.add(TuplesKt.to(new C1703830uKY(message), AFLambdaS447S0000000_34.get$arr$(17)));
        }
        linkedHashMap3.put(C1703830uKY.class, RedPacketExchangeContent.class);
        linkedHashMap4.put(140, RedPacketExchangeContent.class);
        arrayList.add(TuplesKt.to(new C1703890uKe(message), AFLambdaS447S0000000_34.get$arr$(18)));
        if (linkedHashMap2.get(140) == null) {
            linkedHashMap2.put(140, new ArrayList());
        }
        List list3 = (List) linkedHashMap2.get(140);
        if (list3 != null) {
            list3.add(TuplesKt.to(new C1703890uKe(message), AFLambdaS447S0000000_34.get$arr$(19)));
        }
        linkedHashMap3.put(C1703890uKe.class, RedPacketFaceToFaceContent.class);
        linkedHashMap4.put(140, RedPacketFaceToFaceContent.class);
        arrayList.add(TuplesKt.to(new C1703900uKf(message), AFLambdaS447S0000000_34.get$arr$(20)));
        if (linkedHashMap2.get(140) == null) {
            linkedHashMap2.put(140, new ArrayList());
        }
        List list4 = (List) linkedHashMap2.get(140);
        if (list4 != null) {
            list4.add(TuplesKt.to(new C1703900uKf(message), AFLambdaS447S0000000_34.get$arr$(21)));
        }
        linkedHashMap3.put(C1703900uKf.class, RedPacketGroupV2Content.class);
        linkedHashMap4.put(140, RedPacketGroupV2Content.class);
        arrayList.add(TuplesKt.to(new C1703880uKd(message), AFLambdaS447S0000000_34.get$arr$(22)));
        if (linkedHashMap2.get(74) == null) {
            linkedHashMap2.put(74, new ArrayList());
        }
        List list5 = (List) linkedHashMap2.get(74);
        if (list5 != null) {
            list5.add(TuplesKt.to(new C1703880uKd(message), AFLambdaS447S0000000_34.get$arr$(11)));
        }
        linkedHashMap3.put(C1703880uKd.class, RedPacketContent.class);
        linkedHashMap4.put(74, RedPacketContent.class);
        arrayList.add(TuplesKt.to(new C1703870uKc(message), AFLambdaS447S0000000_34.get$arr$(12)));
        if (linkedHashMap2.get(74) == null) {
            linkedHashMap2.put(74, new ArrayList());
        }
        List list6 = (List) linkedHashMap2.get(74);
        if (list6 != null) {
            list6.add(TuplesKt.to(new C1703870uKc(message), AFLambdaS447S0000000_34.get$arr$(13)));
        }
        linkedHashMap3.put(C1703870uKc.class, RedPacketContent.class);
        linkedHashMap4.put(74, RedPacketContent.class);
        linkedHashMap3.put(C0MRV.class, GroupSplitBillContent.class);
        linkedHashMap4.put(151, GroupSplitBillContent.class);
        linkedHashMap.put(151, AFLambdaS426S0000000_13.get$arr$(278));
        linkedHashMap3.put(C572700MRl.class, TransferGroupContent.class);
        linkedHashMap4.put(149, TransferGroupContent.class);
        linkedHashMap.put(149, AFLambdaS426S0000000_13.get$arr$(279));
        linkedHashMap3.put(C572630MRe.class, TransferContent.class);
        linkedHashMap4.put(135, TransferContent.class);
        linkedHashMap.put(135, AFLambdaS426S0000000_13.get$arr$(280));
    }
}
