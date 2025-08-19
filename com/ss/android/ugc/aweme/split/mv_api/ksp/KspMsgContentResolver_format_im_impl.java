package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MKN;
import X.C0MWL;
import X.C0MWM;
import X.C0MXR;
import X.C1703660uKH;
import X.C1705070uMY;
import X.C1705100uMb;
import X.C575180MaP;
import X.C575220MaT;
import X.C579170Mgq;
import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.FormatTopicContent;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardContent;
import com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card.FormatVoiceChatContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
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
public final class KspMsgContentResolver_format_im_impl {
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
        arrayList.add(TuplesKt.to(new C1703660uKH(message), AFLambdaS447S0000000_34.get$arr$(32)));
        if (linkedHashMap.get(199) == null) {
            linkedHashMap.put(199, new ArrayList());
        }
        List list = (List) linkedHashMap.get(199);
        if (list != null) {
            list.add(TuplesKt.to(new C1703660uKH(message), AFLambdaS447S0000000_34.get$arr$(33)));
        }
        linkedHashMap2.put(C1703660uKH.class, FormatTopicContent.class);
        linkedHashMap3.put(199, FormatTopicContent.class);
        arrayList.add(TuplesKt.to(new C1705070uMY(message), AFLambdaS447S0000000_34.get$arr$(34)));
        if (linkedHashMap.get(Integer.valueOf(BalanceExecutionNormalLow.ID)) == null) {
            linkedHashMap.put(Integer.valueOf(BalanceExecutionNormalLow.ID), new ArrayList());
        }
        List list2 = (List) linkedHashMap.get(Integer.valueOf(BalanceExecutionNormalLow.ID));
        if (list2 != null) {
            list2.add(TuplesKt.to(new C1705070uMY(message), AFLambdaS447S0000000_34.get$arr$(35)));
        }
        linkedHashMap2.put(C1705070uMY.class, FormatPersonalCardContent.class);
        linkedHashMap3.put(Integer.valueOf(BalanceExecutionNormalLow.ID), FormatPersonalCardContent.class);
        arrayList.add(TuplesKt.to(new C1705100uMb(message), AFLambdaS447S0000000_34.get$arr$(36)));
        if (linkedHashMap.get(Integer.valueOf(BalanceExecutionNormalLow.ID)) == null) {
            linkedHashMap.put(Integer.valueOf(BalanceExecutionNormalLow.ID), new ArrayList());
        }
        List list3 = (List) linkedHashMap.get(Integer.valueOf(BalanceExecutionNormalLow.ID));
        if (list3 != null) {
            list3.add(TuplesKt.to(new C1705100uMb(message), AFLambdaS447S0000000_34.get$arr$(37)));
        }
        linkedHashMap2.put(C1705100uMb.class, FormatPersonalCardContent.class);
        linkedHashMap3.put(Integer.valueOf(BalanceExecutionNormalLow.ID), FormatPersonalCardContent.class);
        arrayList.add(TuplesKt.to(new C575220MaT(message), AFLambdaS447S0000000_34.get$arr$(38)));
        if (linkedHashMap.get(800) == null) {
            linkedHashMap.put(800, new ArrayList());
        }
        List list4 = (List) linkedHashMap.get(800);
        if (list4 != null) {
            list4.add(TuplesKt.to(new C575220MaT(message), AFLambdaS447S0000000_34.get$arr$(39)));
        }
        linkedHashMap2.put(C575220MaT.class, FormatVoiceChatContent.class);
        linkedHashMap3.put(800, FormatVoiceChatContent.class);
        arrayList.add(TuplesKt.to(new C579170Mgq(message), AFLambdaS447S0000000_34.get$arr$(40)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list5 = (List) linkedHashMap.get(7);
        if (list5 != null) {
            list5.add(TuplesKt.to(new C579170Mgq(message), AFLambdaS447S0000000_34.get$arr$(23)));
        }
        linkedHashMap2.put(C579170Mgq.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        arrayList.add(TuplesKt.to(new C0MWL(message), AFLambdaS447S0000000_34.get$arr$(24)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list6 = (List) linkedHashMap.get(7);
        if (list6 != null) {
            list6.add(TuplesKt.to(new C0MWL(message), AFLambdaS447S0000000_34.get$arr$(25)));
        }
        linkedHashMap2.put(C0MWL.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
        arrayList.add(TuplesKt.to(new C0MKN(message), AFLambdaS447S0000000_34.get$arr$(26)));
        if (linkedHashMap.get(27) == null) {
            linkedHashMap.put(27, new ArrayList());
        }
        List list7 = (List) linkedHashMap.get(27);
        if (list7 != null) {
            list7.add(TuplesKt.to(new C0MKN(message), AFLambdaS447S0000000_34.get$arr$(27)));
        }
        linkedHashMap2.put(C0MKN.class, StoryPictureContent.class);
        linkedHashMap3.put(27, StoryPictureContent.class);
        arrayList.add(TuplesKt.to(new C575180MaP(message), AFLambdaS447S0000000_34.get$arr$(28)));
        if (linkedHashMap.get(155) == null) {
            linkedHashMap.put(155, new ArrayList());
        }
        List list8 = (List) linkedHashMap.get(155);
        if (list8 != null) {
            list8.add(TuplesKt.to(new C575180MaP(message), AFLambdaS447S0000000_34.get$arr$(29)));
        }
        linkedHashMap2.put(C575180MaP.class, AIPlogMsgContent.class);
        linkedHashMap3.put(155, AIPlogMsgContent.class);
        arrayList.add(TuplesKt.to(new C0MWM(message), AFLambdaS447S0000000_34.get$arr$(30)));
        if (linkedHashMap.get(7) == null) {
            linkedHashMap.put(7, new ArrayList());
        }
        List list9 = (List) linkedHashMap.get(7);
        if (list9 != null) {
            list9.add(TuplesKt.to(new C0MWM(message), AFLambdaS447S0000000_34.get$arr$(31)));
        }
        linkedHashMap2.put(C0MWM.class, TextContent.class);
        linkedHashMap3.put(7, TextContent.class);
    }
}
