package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.C0MK6;
import X.C0MK9;
import X.C0MKA;
import X.C0MME;
import X.C0MMM;
import X.C0MXR;
import X.C1703780uKT;
import X.C1703800uKV;
import X.C1703820uKX;
import X.C1704040uKt;
import X.C1704050uKu;
import X.C1704130uL2;
import X.C1704220uLB;
import X.C1704260uLF;
import X.C1704310uLK;
import X.C1704460uLZ;
import X.C1704670uLu;
import X.C1704680uLv;
import X.C1704690uLw;
import X.C1704700uLx;
import X.C1704710uLy;
import X.C1704720uLz;
import X.C1733210v5w;
import X.C575690MbE;
import X.C577250Mdk;
import X.C579770Mho;
import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterChatFromVideoCommentLinkContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardWithFixedHeightContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveMatrixInvitationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.customerservice.EnterpriseIMConnectionContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.product.ProductListContent;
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
public final class KspMsgContentResolver_im_douyin_only_impl {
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
        arrayList.add(TuplesKt.to(new C1704670uLu(message), AFLambdaS447S0000000_34.get$arr$(49)));
        if (linkedHashMap2.get(93) == null) {
            linkedHashMap2.put(93, new ArrayList());
        }
        List list = (List) linkedHashMap2.get(93);
        if (list != null) {
            list.add(TuplesKt.to(new C1704670uLu(message), AFLambdaS447S0000000_34.get$arr$(58)));
        }
        linkedHashMap3.put(C1704670uLu.class, EnterpriseIMCustomerServiceContent.class);
        linkedHashMap4.put(93, EnterpriseIMCustomerServiceContent.class);
        arrayList.add(TuplesKt.to(new C1704680uLv(message), AFLambdaS447S0000000_34.get$arr$(61)));
        if (linkedHashMap2.get(93) == null) {
            linkedHashMap2.put(93, new ArrayList());
        }
        List list2 = (List) linkedHashMap2.get(93);
        if (list2 != null) {
            list2.add(TuplesKt.to(new C1704680uLv(message), AFLambdaS447S0000000_34.get$arr$(62)));
        }
        linkedHashMap3.put(C1704680uLv.class, EnterpriseIMCustomerServiceContent.class);
        linkedHashMap4.put(93, EnterpriseIMCustomerServiceContent.class);
        arrayList.add(TuplesKt.to(new C1704690uLw(message), AFLambdaS447S0000000_34.get$arr$(63)));
        if (linkedHashMap2.get(93) == null) {
            linkedHashMap2.put(93, new ArrayList());
        }
        List list3 = (List) linkedHashMap2.get(93);
        if (list3 != null) {
            list3.add(TuplesKt.to(new C1704690uLw(message), AFLambdaS447S0000000_34.get$arr$(64)));
        }
        linkedHashMap3.put(C1704690uLw.class, EnterpriseIMCustomerServiceContent.class);
        linkedHashMap4.put(93, EnterpriseIMCustomerServiceContent.class);
        arrayList.add(TuplesKt.to(new C1704700uLx(message), AFLambdaS447S0000000_34.get$arr$(65)));
        if (linkedHashMap2.get(93) == null) {
            linkedHashMap2.put(93, new ArrayList());
        }
        List list4 = (List) linkedHashMap2.get(93);
        if (list4 != null) {
            list4.add(TuplesKt.to(new C1704700uLx(message), AFLambdaS447S0000000_34.get$arr$(66)));
        }
        linkedHashMap3.put(C1704700uLx.class, EnterpriseIMCustomerServiceContent.class);
        linkedHashMap4.put(93, EnterpriseIMCustomerServiceContent.class);
        arrayList.add(TuplesKt.to(new C1733210v5w(message), AFLambdaS447S0000000_34.get$arr$(67)));
        if (linkedHashMap2.get(97) == null) {
            linkedHashMap2.put(97, new ArrayList());
        }
        List list5 = (List) linkedHashMap2.get(97);
        if (list5 != null) {
            list5.add(TuplesKt.to(new C1733210v5w(message), AFLambdaS447S0000000_34.get$arr$(41)));
        }
        linkedHashMap3.put(C1733210v5w.class, IMGameShareInviteContent.class);
        linkedHashMap4.put(97, IMGameShareInviteContent.class);
        arrayList.add(TuplesKt.to(new C0MKA(message), AFLambdaS426S0000000_13.get$arr$(281)));
        if (linkedHashMap2.get(119) == null) {
            linkedHashMap2.put(119, new ArrayList());
        }
        List list6 = (List) linkedHashMap2.get(119);
        if (list6 != null) {
            list6.add(TuplesKt.to(new C0MKA(message), AFLambdaS426S0000000_13.get$arr$(282)));
        }
        linkedHashMap3.put(C0MKA.class, LiveMatrixInvitationContent.class);
        linkedHashMap4.put(119, LiveMatrixInvitationContent.class);
        arrayList.add(TuplesKt.to(new C1704710uLy(message), AFLambdaS447S0000000_34.get$arr$(42)));
        if (linkedHashMap2.get(9989) == null) {
            linkedHashMap2.put(9989, new ArrayList());
        }
        List list7 = (List) linkedHashMap2.get(9989);
        if (list7 != null) {
            list7.add(TuplesKt.to(new C1704710uLy(message), AFLambdaS447S0000000_34.get$arr$(43)));
        }
        linkedHashMap3.put(C1704710uLy.class, TextPushGuideContent.class);
        linkedHashMap4.put(9989, TextPushGuideContent.class);
        arrayList.add(TuplesKt.to(new C1704460uLZ(message), AFLambdaS447S0000000_34.get$arr$(44)));
        if (linkedHashMap2.get(9989) == null) {
            linkedHashMap2.put(9989, new ArrayList());
        }
        List list8 = (List) linkedHashMap2.get(9989);
        if (list8 != null) {
            list8.add(TuplesKt.to(new C1704460uLZ(message), AFLambdaS447S0000000_34.get$arr$(45)));
        }
        linkedHashMap3.put(C1704460uLZ.class, TextPushGuideContent.class);
        linkedHashMap4.put(9989, TextPushGuideContent.class);
        arrayList.add(TuplesKt.to(new C1703800uKV(message), AFLambdaS447S0000000_34.get$arr$(46)));
        if (linkedHashMap2.get(145) == null) {
            linkedHashMap2.put(145, new ArrayList());
        }
        List list9 = (List) linkedHashMap2.get(145);
        if (list9 != null) {
            list9.add(TuplesKt.to(new C1703800uKV(message), AFLambdaS447S0000000_34.get$arr$(47)));
        }
        linkedHashMap3.put(C1703800uKV.class, RefLiveContent.class);
        linkedHashMap4.put(145, RefLiveContent.class);
        arrayList.add(TuplesKt.to(new C1703820uKX(message), AFLambdaS447S0000000_34.get$arr$(48)));
        if (linkedHashMap2.get(97) == null) {
            linkedHashMap2.put(97, new ArrayList());
        }
        List list10 = (List) linkedHashMap2.get(97);
        if (list10 != null) {
            list10.add(TuplesKt.to(new C1703820uKX(message), AFLambdaS447S0000000_34.get$arr$(50)));
        }
        linkedHashMap3.put(C1703820uKX.class, IMGameShareInviteContent.class);
        linkedHashMap4.put(97, IMGameShareInviteContent.class);
        linkedHashMap3.put(C579770Mho.class, DspMusicContent.class);
        linkedHashMap4.put(87, DspMusicContent.class);
        linkedHashMap.put(87, AFLambdaS426S0000000_13.get$arr$(283));
        linkedHashMap3.put(C1704040uKt.class, EnterpriseIMConnectionContent.class);
        linkedHashMap4.put(101, EnterpriseIMConnectionContent.class);
        linkedHashMap.put(101, AFLambdaS447S0000000_34.get$arr$(51));
        linkedHashMap3.put(C1704130uL2.class, EnterpriseImageCardContent.class);
        linkedHashMap4.put(98, EnterpriseImageCardContent.class);
        linkedHashMap.put(98, AFLambdaS447S0000000_34.get$arr$(52));
        linkedHashMap3.put(C1704310uLK.class, EnterpriseCustomizedCardWithFixedHeightContent.class);
        linkedHashMap4.put(66, EnterpriseCustomizedCardWithFixedHeightContent.class);
        linkedHashMap.put(66, AFLambdaS447S0000000_34.get$arr$(53));
        linkedHashMap3.put(C1704050uKu.class, EnterpriseCustomizedCardContent.class);
        linkedHashMap4.put(65, EnterpriseCustomizedCardContent.class);
        linkedHashMap.put(65, AFLambdaS447S0000000_34.get$arr$(54));
        linkedHashMap3.put(C1704260uLF.class, ProductListContent.class);
        linkedHashMap4.put(67, ProductListContent.class);
        linkedHashMap.put(67, AFLambdaS447S0000000_34.get$arr$(55));
        linkedHashMap3.put(C1704220uLB.class, EnterChatFromVideoCommentLinkContent.class);
        linkedHashMap4.put(89, EnterChatFromVideoCommentLinkContent.class);
        linkedHashMap.put(89, AFLambdaS447S0000000_34.get$arr$(56));
        linkedHashMap3.put(C1703780uKT.class, FeedLiveShareContent.class);
        linkedHashMap4.put(1013, FeedLiveShareContent.class);
        linkedHashMap.put(1013, AFLambdaS447S0000000_34.get$arr$(57));
        linkedHashMap3.put(C0MME.class, IMCloudGameInviteContent.class);
        linkedHashMap4.put(96, IMCloudGameInviteContent.class);
        linkedHashMap.put(96, AFLambdaS426S0000000_13.get$arr$(284));
        linkedHashMap3.put(C0MMM.class, IMGameInviteV2Content.class);
        linkedHashMap4.put(82, IMGameInviteV2Content.class);
        linkedHashMap.put(82, AFLambdaS426S0000000_13.get$arr$(285));
        linkedHashMap3.put(C575690MbE.class, IMGameInviteContent.class);
        linkedHashMap4.put(79, IMGameInviteContent.class);
        linkedHashMap.put(79, AFLambdaS426S0000000_13.get$arr$(286));
        linkedHashMap3.put(C577250Mdk.class, ShareMiniAppContent.class);
        linkedHashMap4.put(24, ShareMiniAppContent.class);
        linkedHashMap.put(24, AFLambdaS426S0000000_13.get$arr$(287));
        linkedHashMap3.put(C0MK6.class, NewShootTogetherContent.class);
        linkedHashMap4.put(153, NewShootTogetherContent.class);
        linkedHashMap.put(153, AFLambdaS426S0000000_13.get$arr$(288));
        linkedHashMap3.put(C0MK9.class, ShootTogetherContent.class);
        linkedHashMap4.put(141, ShootTogetherContent.class);
        linkedHashMap.put(141, AFLambdaS426S0000000_13.get$arr$(289));
        linkedHashMap3.put(C1704720uLz.class, ShareLiveContent.class);
        linkedHashMap4.put(21, ShareLiveContent.class);
        linkedHashMap4.put(1021, ShareLiveContent.class);
        linkedHashMap.put(21, AFLambdaS447S0000000_34.get$arr$(59));
        linkedHashMap.put(1021, AFLambdaS447S0000000_34.get$arr$(60));
    }
}
