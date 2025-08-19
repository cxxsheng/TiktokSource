package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MKW;
import X.C0MXR;
import X.C0MYN;
import X.C570970MKu;
import X.C571050MLc;
import X.C576690Mcq;
import X.C576850Md6;
import X.C576880Md9;
import X.C576890MdA;
import X.C576900MdB;
import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.StrangerLabelInfoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ApplyCloseFriendCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EPlatformCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FastEnterPersonalHomeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class KspMsgContentResolver_im_single_impl {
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
        arrayList.add(TuplesKt.to(new C0MKW(message), AFLambdaS426S0000000_13.get$arr$(296)));
        if (linkedHashMap2.get(137) == null) {
            linkedHashMap2.put(137, new ArrayList());
        }
        List list = (List) linkedHashMap2.get(137);
        if (list != null) {
            list.add(TuplesKt.to(new C0MKW(message), AFLambdaS426S0000000_13.get$arr$(297)));
        }
        linkedHashMap3.put(C0MKW.class, ApplyCloseFriendCardContent.class);
        linkedHashMap4.put(137, ApplyCloseFriendCardContent.class);
        arrayList.add(TuplesKt.to(new C570970MKu(message), AFLambdaS426S0000000_13.get$arr$(298)));
        if (linkedHashMap2.get(9987) == null) {
            linkedHashMap2.put(9987, new ArrayList());
        }
        List list2 = (List) linkedHashMap2.get(9987);
        if (list2 != null) {
            list2.add(TuplesKt.to(new C570970MKu(message), AFLambdaS426S0000000_13.get$arr$(299)));
        }
        linkedHashMap3.put(C570970MKu.class, FastEnterPersonalHomeContent.class);
        linkedHashMap4.put(9987, FastEnterPersonalHomeContent.class);
        arrayList.add(TuplesKt.to(new C576690Mcq(message), AFLambdaS426S0000000_13.get$arr$(300)));
        if (linkedHashMap2.get(150) == null) {
            linkedHashMap2.put(150, new ArrayList());
        }
        List list3 = (List) linkedHashMap2.get(150);
        if (list3 != null) {
            list3.add(TuplesKt.to(new C576690Mcq(message), AFLambdaS426S0000000_13.get$arr$(301)));
        }
        linkedHashMap3.put(C576690Mcq.class, FileContent.class);
        linkedHashMap4.put(150, FileContent.class);
        arrayList.add(TuplesKt.to(new C576900MdB(message), AFLambdaS426S0000000_13.get$arr$(302)));
        if (linkedHashMap2.get(78) == null) {
            linkedHashMap2.put(78, new ArrayList());
        }
        List list4 = (List) linkedHashMap2.get(78);
        if (list4 != null) {
            list4.add(TuplesKt.to(new C576900MdB(message), AFLambdaS426S0000000_13.get$arr$(303)));
        }
        linkedHashMap3.put(C576900MdB.class, DirectInviteContent.class);
        linkedHashMap4.put(78, DirectInviteContent.class);
        arrayList.add(TuplesKt.to(new C576890MdA(message), AFLambdaS426S0000000_13.get$arr$(304)));
        if (linkedHashMap2.get(78) == null) {
            linkedHashMap2.put(78, new ArrayList());
        }
        List list5 = (List) linkedHashMap2.get(78);
        if (list5 != null) {
            list5.add(TuplesKt.to(new C576890MdA(message), AFLambdaS426S0000000_13.get$arr$(290)));
        }
        linkedHashMap3.put(C576890MdA.class, DirectInviteContent.class);
        linkedHashMap4.put(78, DirectInviteContent.class);
        arrayList.add(TuplesKt.to(new C576880Md9(message), AFLambdaS426S0000000_13.get$arr$(291)));
        if (linkedHashMap2.get(53) == null) {
            linkedHashMap2.put(53, new ArrayList());
        }
        List list6 = (List) linkedHashMap2.get(53);
        if (list6 != null) {
            list6.add(TuplesKt.to(new C576880Md9(message), AFLambdaS426S0000000_13.get$arr$(292)));
        }
        linkedHashMap3.put(C576880Md9.class, SelfStoryReplyContent.class);
        linkedHashMap4.put(53, SelfStoryReplyContent.class);
        linkedHashMap3.put(C576850Md6.class, StrangerLabelInfoContent.class);
        linkedHashMap4.put(9986, StrangerLabelInfoContent.class);
        linkedHashMap.put(9986, AFLambdaS426S0000000_13.get$arr$(293));
        linkedHashMap3.put(C571050MLc.class, EPlatformCardContent.class);
        linkedHashMap4.put(70, EPlatformCardContent.class);
        linkedHashMap.put(70, AFLambdaS426S0000000_13.get$arr$(294));
        linkedHashMap3.put(C0MYN.class, LightInteractiveReplyContent.class);
        linkedHashMap4.put(114, LightInteractiveReplyContent.class);
        linkedHashMap.put(114, AFLambdaS426S0000000_13.get$arr$(295));
    }
}
