package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet;

import X.C0FEA;
import X.C0FQE;
import X.C0MPA;
import X.C0MXR;
import X.C1704980uMP;
import X.C1715390udC;
import X.C1729620v09;
import X.C1736770vBg;
import X.C1754050vdY;
import X.C1848800y6N;
import X.C1858430yLu;
import X.C20437114rG;
import X.C238700pK;
import X.C559630LqQ;
import X.InterfaceC557060LmH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.ShopBlockBtnShowResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BlockStatusCellLogic extends AbsCellLogic<BlockStatusState, BlockStatusCellUI> {
    public static final C1729620v09 Companion = new Object() { // from class: X.0v09
    };
    public static final Map<String, Boolean> blockStatusHasPullMap = new LinkedHashMap();
    public final Function1<Integer, Unit> blockClickListener;
    public final Lazy content$delegate;
    public final List<Integer> dailyActivityGoodsCardList;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final List<Integer> shopCouponCardList;
    public final List<Integer> showBlockIconAweTypeList;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ImBulletViewContent getContent() {
        return (ImBulletViewContent) this.content$delegate.getValue();
    }

    private final boolean shopCouponCardIsBlock() {
        String str;
        Map<String, String> blockMsgLocalStatus = getSessionInfo().getBlockMsgLocalStatus();
        if (blockMsgLocalStatus != null) {
            str = blockMsgLocalStatus.get("shop_coupon_card");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "0");
    }

    private final boolean shopCouponCardIsNotBlock() {
        String str;
        Map<String, String> blockMsgLocalStatus = getSessionInfo().getBlockMsgLocalStatus();
        if (blockMsgLocalStatus != null) {
            str = blockMsgLocalStatus.get("shop_coupon_card");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    private final boolean shopDailyActivityIsBlock() {
        String str;
        Map<String, String> blockMsgLocalStatus = getSessionInfo().getBlockMsgLocalStatus();
        if (blockMsgLocalStatus != null) {
            str = blockMsgLocalStatus.get("daily_activity_goods_card");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "0");
    }

    private final boolean shopDailyActivityIsNotBlock() {
        String str;
        Map<String, String> blockMsgLocalStatus = getSessionInfo().getBlockMsgLocalStatus();
        if (blockMsgLocalStatus != null) {
            str = blockMsgLocalStatus.get("daily_activity_goods_card");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    private final void requestBlockStatus() {
        Long lValueOf;
        if (!C238700pK.LIZ() || Intrinsics.areEqual(blockStatusHasPullMap.get(C0FQE.LIZ()), Boolean.TRUE)) {
            return;
        }
        Conversation conversation = getConversation();
        if (conversation != null) {
            lValueOf = Long.valueOf(conversation.getConversationShortId());
        } else {
            lValueOf = null;
        }
        doRealRequestNetwork(lValueOf);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        ImBulletViewContent content = getContent();
        if (content != null) {
            int type = content.getType();
            StateHelper stateHelper = StateHelper.LIZ;
            SessionInfo sessionInfo = getSessionInfo();
            Message currentMessage = getCurrentMessage();
            boolean zIsSelfMessage = isSelfMessage();
            stateHelper.getClass();
            boolean zLJIILJJIL = StateHelper.LJIILJJIL(currentMessage, zIsSelfMessage, sessionInfo);
            if (this.showBlockIconAweTypeList.contains(Integer.valueOf(type))) {
                requestBlockStatus();
            }
            if (C1754050vdY.LJ().LIZ.getBoolean("key_shop_block_need_show", false) && !zLJIILJJIL && this.showBlockIconAweTypeList.contains(Integer.valueOf(type))) {
                if ((this.dailyActivityGoodsCardList.contains(Integer.valueOf(type)) && shopDailyActivityIsNotBlock()) || (this.shopCouponCardList.contains(Integer.valueOf(type)) && shopCouponCardIsNotBlock())) {
                    setState(new ALambdaS134S0101000_34(this, type, 9));
                    return;
                }
                if ((this.dailyActivityGoodsCardList.contains(Integer.valueOf(type)) && shopDailyActivityIsBlock()) || (this.shopCouponCardList.contains(Integer.valueOf(type)) && shopCouponCardIsBlock())) {
                    setState(new ALambdaS134S0101000_34(this, type, 10));
                    return;
                } else {
                    setState(AFLambdaS354S0000000_2.get$arr$(134));
                    return;
                }
            }
            setState(AFLambdaS354S0000000_2.get$arr$(133));
        }
    }

    private final void doRealRequestNetwork(Long l) {
        if (l == null) {
            IMLog iMLog = IMLog.LIZ;
        } else {
            ChatRoomApiUtil.LIZ.getShopCardBlockInfo(l.longValue(), ProfileManager.VERSION).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ShopBlockBtnShowResponse>() { // from class: X.0v0A
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    IMLog iMLog2 = IMLog.LIZ;
                    BlockStatusCellLogic.blockStatusHasPullMap.put(C0FQE.LIZ(), Boolean.TRUE);
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    IMLog iMLog2 = IMLog.LIZ;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBlockStatus e=");
                    sb.append(e.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }

                @Override // io.reactivex.Observer
                public final void onNext(ShopBlockBtnShowResponse shopBlockBtnShowResponse) {
                    ShopBlockBtnShowResponse rsp = shopBlockBtnShowResponse;
                    Intrinsics.checkNotNullParameter(rsp, "rsp");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBlockStatus onNext, shopBlockNeedShow = ");
                    sb.append(rsp.LJJLIIIJLJLI());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    Boolean boolLJJLIIIJLJLI = rsp.LJJLIIIJLJLI();
                    if (boolLJJLIIIJLJLI != null) {
                        C1754050vdY.LJ().LIZ.storeBoolean("key_shop_block_need_show", boolLJJLIIIJLJLI.booleanValue());
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlockStatusCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.content$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 464));
        this.showBlockIconAweTypeList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{11062, 11060, 11061});
        this.dailyActivityGoodsCardList = CollectionsKt__CollectionsJVMKt.listOf(11061);
        this.shopCouponCardList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{11062, 11060});
        this.blockClickListener = new ALambdaS918S0100000_34(this, 583);
    }

    private final void addBlockShopCardNoticeMessage(String str) {
        int i;
        String string;
        String conversationId;
        if (!C1754050vdY.LJ().LIZ.getBoolean("key_shop_block_need_show", false)) {
            return;
        }
        if (Intrinsics.areEqual(str, "daily_activity_goods_card") && C1754050vdY.LJ().LJIIJ(getSessionInfo().getConversationId()) < 1) {
            i = R.string.__res_0x7f114ab9;
        } else if (Intrinsics.areEqual(str, "shop_coupon_card") && C1754050vdY.LJ().LJJJJJ(getSessionInfo().getConversationId()) < 1) {
            i = R.string.__res_0x7f114aba;
        } else {
            return;
        }
        SystemContent systemContent = new SystemContent();
        systemContent.setType(142);
        systemContent.setTips(C0FEA.LIZ(i));
        SystemContent.Key[] keyArr = new SystemContent.Key[1];
        SystemContent.Key key = new SystemContent.Key();
        key.setAction(4);
        key.setLink("aweme://chat/bullet_shop_card/block_setting");
        key.setKey(ProfileManager.VERSION);
        key.setName(C0FEA.LIZ(R.string.__res_0x7f114abb));
        Pair[] pairArr = new Pair[2];
        Conversation conversation = getConversation();
        if (conversation != null) {
            string = Long.valueOf(conversation.getConversationShortId()).toString();
        } else {
            string = null;
        }
        pairArr[0] = new Pair("conversation_short_id", string);
        Conversation conversation2 = getConversation();
        if (conversation2 != null) {
            conversationId = conversation2.getConversationId();
        } else {
            conversationId = null;
        }
        pairArr[1] = new Pair("conversation_id", conversationId);
        key.setExtra(MapsKt__MapsKt.mapOf(pairArr));
        keyArr[0] = key;
        systemContent.setTemplate(keyArr);
        try {
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
            builderLIZ.conversation(getConversation());
            builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
            builderLIZ.msgType(1);
            Message messageBuild = builderLIZ.build();
            messageBuild.setMsgStatus(5);
            messageBuild.putLocalCache(-1, Boolean.TRUE);
            C1736770vBg.LIZ(messageBuild, null, null, null);
            if (Intrinsics.areEqual(str, "daily_activity_goods_card")) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                String conversationId2 = getSessionInfo().getConversationId();
                int iLJIIJ = C1754050vdY.LJ().LJIIJ(getSessionInfo().getConversationId()) + 1;
                Keva keva = c1754050vdYLJ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_daily_activity_goods_card_notice");
                sb.append(conversationId2);
                keva.storeInt(StringBuilderCache.release(sb), iLJIIJ);
                return;
            }
            if (Intrinsics.areEqual(str, "shop_coupon_card")) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                String conversationId3 = getSessionInfo().getConversationId();
                int iLJJJJJ = C1754050vdY.LJ().LJJJJJ(getSessionInfo().getConversationId()) + 1;
                Keva keva2 = c1754050vdYLJ2.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_shop_coupon_card_notice");
                sb2.append(conversationId3);
                keva2.storeInt(StringBuilderCache.release(sb2), iLJJJJJ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.bul.BlockStatusCellLogic", "ablsho1carnotme", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
    }

    public final void changeBlockBtnStatus(int i) {
        String str;
        Integer numValueOf;
        String str2;
        JsonObject jsonObject = new JsonObject();
        int i2 = 2;
        int i3 = 4;
        int i4 = 3;
        String str3 = "shop_coupon_card";
        String str4 = null;
        if (this.dailyActivityGoodsCardList.contains(Integer.valueOf(i))) {
            if (shopDailyActivityIsNotBlock()) {
                jsonObject.addProperty("daily_activity_goods_card", "0");
                Map<String, String> blockMsgLocalStatus = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus != null) {
                    str4 = blockMsgLocalStatus.get("shop_coupon_card");
                }
                jsonObject.addProperty("shop_coupon_card", str4);
                if (shopCouponCardIsNotBlock()) {
                    i3 = 3;
                }
                numValueOf = Integer.valueOf(R.string.__res_0x7f114be6);
                Map<String, String> blockMsgLocalStatus2 = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus2 != null) {
                    blockMsgLocalStatus2.put("daily_activity_goods_card", "0");
                }
                str3 = "daily_activity_goods_card";
            } else {
                if (!shopDailyActivityIsBlock()) {
                    return;
                }
                jsonObject.addProperty("daily_activity_goods_card", ProfileManager.VERSION);
                Map<String, String> blockMsgLocalStatus3 = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus3 != null) {
                    str2 = blockMsgLocalStatus3.get("shop_coupon_card");
                } else {
                    str2 = null;
                }
                jsonObject.addProperty("shop_coupon_card", str2);
                if (shopCouponCardIsNotBlock()) {
                    i2 = 1;
                }
                numValueOf = Integer.valueOf(R.string.__res_0x7f114bed);
                Map<String, String> blockMsgLocalStatus4 = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus4 != null) {
                    blockMsgLocalStatus4.put("daily_activity_goods_card", ProfileManager.VERSION);
                }
                i3 = i2;
                str3 = null;
            }
        } else {
            if (!this.shopCouponCardList.contains(Integer.valueOf(i))) {
                return;
            }
            if (shopCouponCardIsNotBlock()) {
                Map<String, String> blockMsgLocalStatus5 = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus5 != null) {
                    str4 = blockMsgLocalStatus5.get("daily_activity_goods_card");
                }
                jsonObject.addProperty("daily_activity_goods_card", str4);
                jsonObject.addProperty("shop_coupon_card", "0");
                if (!shopDailyActivityIsNotBlock()) {
                    i2 = 4;
                }
                numValueOf = Integer.valueOf(R.string.__res_0x7f114be7);
                Map<String, String> blockMsgLocalStatus6 = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus6 != null) {
                    blockMsgLocalStatus6.put("shop_coupon_card", "0");
                }
                i3 = i2;
            } else {
                if (!shopCouponCardIsBlock()) {
                    return;
                }
                Map<String, String> blockMsgLocalStatus7 = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus7 != null) {
                    str = blockMsgLocalStatus7.get("daily_activity_goods_card");
                } else {
                    str = null;
                }
                jsonObject.addProperty("daily_activity_goods_card", str);
                jsonObject.addProperty("shop_coupon_card", ProfileManager.VERSION);
                if (shopDailyActivityIsNotBlock()) {
                    i4 = 1;
                }
                numValueOf = Integer.valueOf(R.string.__res_0x7f114bee);
                Map<String, String> blockMsgLocalStatus8 = getSessionInfo().getBlockMsgLocalStatus();
                if (blockMsgLocalStatus8 != null) {
                    blockMsgLocalStatus8.put("shop_coupon_card", ProfileManager.VERSION);
                }
                i3 = i4;
                str3 = null;
            }
        }
        if (numValueOf != null) {
            numValueOf.intValue();
            EventBusWrapper.post(new C1715390udC(0));
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, getContext(), getContext().getString(numValueOf.intValue()), null, null, 0, false, null, false, 252, null);
            if (str3 != null) {
                addBlockShopCardNoticeMessage(str3);
            }
            String str5 = C1848800y6N.LIZ;
            C1848800y6N.LJIIIZ(i3, getSessionInfo().getSingleChatFromUserId());
            UpsetSettingsExtHelper.LJ(getSessionInfo().getConversationId(), CollectionsKt__CollectionsKt.mutableListOf(new C1858430yLu("a:ec_shop_card_msg_block_setting", jsonObject.toString())));
        }
    }
}
