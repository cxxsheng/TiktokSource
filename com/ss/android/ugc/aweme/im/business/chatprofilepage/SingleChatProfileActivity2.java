package com.ss.android.ugc.aweme.im.business.chatprofilepage;

import X.C0FF8;
import X.C0FQE;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1750380vXd;
import X.C1755170vfM;
import X.C398970Fds;
import X.C399000Fdv;
import X.C399020Fdx;
import X.C522410KUa;
import X.InterfaceC398910Fdm;
import Y.ACListenerS9S0300000_8;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMB2CUrgeReplyOptimizeEnable;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.SingleChatCreateGroupRelevantUserRecExp;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatAlbumListBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatCloseFriendBgBlock$bindItemView$1;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatCreateGroupBlock$bindItemView$1;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatMuteBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatPigeonBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatProfileBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatShareAwemeListBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatStickTopBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatThemeBlock$bindItemView$1;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatWallpaperBlock$bindItemView$1;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleClearMsgBlock;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMAIChatSwitchSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableCFColorPopupExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperFragmentSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.biz.item.ConsecutiveChatBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.singlechat.actions.CloseFriendModifyBgDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes54.dex */
public class SingleChatProfileActivity2 extends BaseChatProfileActivity {
    public static final /* synthetic */ int k = 0;
    public C398970Fds i;
    public int j = R.color.__res_0x7f060123;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity
    public final int Z3() {
        return R.layout.__res_0x7f0d1644;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "chat_detail_friend";
    }

    public InterfaceC398910Fdm<C1755170vfM> a4() {
        return new InterfaceC398910Fdm<C1755170vfM>() { // from class: X.0vf0
            @Override // X.InterfaceC398910Fdm
            public final void LIZ(C1755170vfM rootBlock) {
                String conversationId;
                C1755200vfP c1755200vfPLJJJI;
                String conversationId2;
                Block block;
                Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
                C1755200vfP c1755200vfPLJJJI2 = rootBlock.LJJJI();
                C1755200vfP.LJJJI(c1755200vfPLJJJI2, new SingleChatProfileBlock());
                if (!C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, new AbstractC1755130vfI<C0FSU>() { // from class: X.0FSU
                        @Override // X.AbstractC1755130vfI
                        public final int LJJIJIIJIL() {
                            return R.layout.__res_0x7f0d351a;
                        }

                        @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        {
                            new C0FQ7(null, null, 0, 63);
                        }

                        @Override // X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatCreateGroupBlock$bindItemView$1(this, null), 3, null);
                        }
                    });
                }
                C1755200vfP c1755200vfPLJJJI3 = rootBlock.LJJJI();
                C1755200vfP.LJJJI(c1755200vfPLJJJI3, new SingleChatMuteBlock());
                C1755200vfP.LJJJI(c1755200vfPLJJJI3, new SingleChatStickTopBlock());
                if (ABIMAIChatSwitchSetting.LIZ()) {
                    C1755200vfP.LJJJI(c1755200vfPLJJJI3, new C394690FSu());
                }
                Object obj = rootBlock.LJIILLIIL().LIZ.get("chat_conversation");
                Object obj2 = null;
                if (obj == null || !(obj instanceof Conversation)) {
                    obj = null;
                }
                Conversation conversation = (Conversation) obj;
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                } else {
                    conversationId = null;
                }
                if (!C1730240v19.LIZIZ(conversationId) && (!C1730140v0z.LIZIZ(conversationId))) {
                    c1755200vfPLJJJI = rootBlock.LJJJI();
                    C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
                    c20553215Nv.LJIL();
                    Object objLJIL = c20553215Nv.LJIL();
                    if ((objLJIL instanceof Block) && (block = (Block) objLJIL) != null) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI, block);
                    }
                } else {
                    c1755200vfPLJJJI = null;
                }
                Object obj3 = rootBlock.LJIILLIIL().LIZ.get("chat_conversation");
                if (obj3 == null || !(obj3 instanceof Conversation)) {
                    obj3 = null;
                }
                Conversation conversation2 = (Conversation) obj3;
                if (conversation2 != null) {
                    conversationId2 = conversation2.getConversationId();
                } else {
                    conversationId2 = null;
                }
                if (C1730240v19.LIZ(conversationId2)) {
                    if (c1755200vfPLJJJI == null) {
                        c1755200vfPLJJJI = rootBlock.LJJJI();
                    }
                    C1755200vfP.LJJJI(c1755200vfPLJJJI, new ConsecutiveChatBlock(null));
                }
                C1755200vfP.LJJJI(rootBlock.LJJJI(), new C1755090vfE());
                if (IMMsgSupportBubbleExp.LIZ()) {
                    C1755200vfP c1755200vfPLJJJI4 = rootBlock.LJJJI();
                    C1755200vfP.LJJJI(c1755200vfPLJJJI4, new CommonSettingTextBlock<C1755090vfE>() { // from class: X.0Lu7
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        {
                            new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ce3), null, 0, 62);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_show", "background_setting", LJJJ());
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                            C1754270vdu.LIZIZ().LJIL(LJJI(), this.f3733t, LJJJ());
                            C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_click", "background_setting", LJJJ());
                        }

                        public final HashMap<String, String> LJJJ() {
                            Integer numValueOf;
                            HashMap<String, String> map = new HashMap<>();
                            IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(LJJIJIIJI(), "SingleChatBGBBlock");
                            if (iMUserLJIJJLI != null) {
                                numValueOf = Integer.valueOf(iMUserLJIJJLI.getFollowStatus());
                            } else {
                                numValueOf = null;
                            }
                            map.put("relation_tag", String.valueOf(numValueOf));
                            map.put("enter_from", "chat_setting");
                            map.put("chat_type", ConversationExtKt.LJJLIIIJJIZ(LJJIJIIJI()));
                            map.put("to_user_id", ConversationExtKt.LJIL(LJJIJIIJI()));
                            map.put("conversation_id", this.f3733t);
                            return map;
                        }
                    });
                    if (!IMMsgSupportBubbleExp.LIZJ()) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI4, new CommonSettingTextBlock<C1755090vfE>() { // from class: X.0Lu8
                            @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                super.onStateChanged(lifecycleOwner, event);
                            }

                            {
                                new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ce4), null, 0, 62);
                            }

                            @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                            public final void LJJIIZI() {
                                super.LJJIIZI();
                                C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_show", "bubble_setting", LJJJ());
                            }

                            public final HashMap<String, String> LJJJ() {
                                Integer numValueOf;
                                HashMap<String, String> map = new HashMap<>();
                                IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(LJJIJIIJI(), "SingelChatBubbleBlock");
                                if (iMUserLJIJJLI != null) {
                                    numValueOf = Integer.valueOf(iMUserLJIJJLI.getFollowStatus());
                                } else {
                                    numValueOf = null;
                                }
                                map.put("relation_tag", String.valueOf(numValueOf));
                                map.put("enter_from", "chat_setting");
                                map.put("chat_type", ConversationExtKt.LJJLIIIJJIZ(LJJIJIIJI()));
                                map.put("to_user_id", ConversationExtKt.LJIL(LJJIJIIJI()));
                                map.put("conversation_id", this.f3733t);
                                return map;
                            }

                            @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                            public final void LJJIZ() {
                                Long lValueOf;
                                String conversationId3;
                                String str;
                                Integer numValueOf = null;
                                IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "click_single_chat_bubble", null);
                                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                                Context contextLJJI = LJJI();
                                Conversation conversationLJJIJIIJI = LJJIJIIJI();
                                if (conversationLJJIJIIJI != null) {
                                    lValueOf = Long.valueOf(conversationLJJIJIIJI.getConversationShortId());
                                } else {
                                    lValueOf = null;
                                }
                                String strValueOf = String.valueOf(lValueOf);
                                HashMap<String, String> map = new HashMap<>();
                                map.put("enter_from", "chat_setting");
                                Conversation conversationLJJIJIIJI2 = LJJIJIIJI();
                                if (conversationLJJIJIIJI2 != null) {
                                    conversationId3 = conversationLJJIJIIJI2.getConversationId();
                                } else {
                                    conversationId3 = null;
                                }
                                map.put("conversation_id", String.valueOf(conversationId3));
                                Conversation conversationLJJIJIIJI3 = LJJIJIIJI();
                                if (conversationLJJIJIIJI3 != null && conversationLJJIJIIJI3.isGroupChat()) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                map.put("is_group_con", str);
                                IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(LJJIJIIJI(), "SingelChatBubbleBlock");
                                if (iMUserLJIJJLI != null) {
                                    numValueOf = Integer.valueOf(iMUserLJIJJLI.getFollowStatus());
                                }
                                map.put("follow_status", String.valueOf(numValueOf));
                                iChatRoomServiceLIZIZ.LJJIJL(contextLJJI, strValueOf, map);
                                C1754270vdu.LIZIZ().LJJLIIIJ("chat_setting_item_click", "bubble_setting", LJJJ());
                            }
                        });
                    }
                }
                C1755200vfP.LJJJI(rootBlock.LJJJI(), new SingleChatAlbumListBlock());
                C1755200vfP.LJJJI(rootBlock.LJJJI(), new SingleChatShareAwemeListBlock());
                C1755200vfP.LJJJI(rootBlock.LJJJI(), new AbstractC1755130vfI<SingleChatProfileBlock>() { // from class: X.0FRx
                    @Override // X.AbstractC1755130vfI
                    public final int LJJIJIIJIL() {
                        return R.layout.__res_0x7f0d441c;
                    }

                    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    {
                        new C0FQ7(null, null, 0, 63);
                    }

                    @Override // X.AbstractC1755130vfI
                    public final void LJJIIZI() {
                        String conversationId3;
                        String uid;
                        String str;
                        String str2 = this.f3733t;
                        if (IMB2CUrgeReplyOptimizeEnable.LIZ() && str2 != null) {
                            IMKevaConfig.Companion.getClass();
                            if (C1750190vXK.LIZ().getHasUrgeReplySwitch(str2)) {
                                LJJIIJ(0);
                                Object obj4 = LJIILLIIL().LIZ.get("chat_conversation");
                                Object obj5 = null;
                                if (obj4 == null || !(obj4 instanceof Conversation)) {
                                    obj4 = null;
                                }
                                Conversation conversation3 = (Conversation) obj4;
                                Object obj6 = LJIILLIIL().LIZ.get("init_chat_profile");
                                if (obj6 != null && (obj6 instanceof IMUser)) {
                                    obj5 = obj6;
                                }
                                IMUser iMUser = (IMUser) obj5;
                                Pair[] pairArr = new Pair[6];
                                String str3 = "";
                                if (conversation3 == null || (conversationId3 = conversation3.getConversationId()) == null) {
                                    conversationId3 = "";
                                }
                                pairArr[0] = TuplesKt.to("conversation_id", conversationId3);
                                if (iMUser == null || (uid = iMUser.getUid()) == null) {
                                    uid = "";
                                }
                                pairArr[1] = TuplesKt.to("to_user_id", uid);
                                String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                                if (curUserId == null) {
                                    curUserId = "";
                                }
                                pairArr[2] = TuplesKt.to("from_user_id", curUserId);
                                if (iMUser != null && iMUser.isEnterprise()) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                pairArr[3] = TuplesKt.to("is_enterprise", str);
                                if (conversation3 != null) {
                                    if (conversation3.isGroupChat()) {
                                        str3 = "group";
                                    } else {
                                        str3 = "private";
                                    }
                                }
                                pairArr[4] = TuplesKt.to("chat_type", str3);
                                pairArr[5] = TuplesKt.to("action_type", "urge_reply");
                                C1866710yZG.LJFF("chat_profile_action_show", MapsKt__MapsKt.mutableMapOf(pairArr));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS9S0300000_8(conversation3, iMUser, this, 2));
                                return;
                            }
                        }
                        LJJIIJ(8);
                    }
                });
                C1755200vfP.LJJJI(rootBlock.LJJJI(), new SingleChatPigeonBlock());
                C1755200vfP c1755200vfPLJJJI5 = rootBlock.LJJJI();
                CommonSettingTextBlock<C1755090vfE> commonSettingTextBlock = new CommonSettingTextBlock<C1755090vfE>() { // from class: X.0FSY
                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    {
                        new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ae6), null, 0, 62);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                    public final void LJJIIZI() {
                        super.LJJIIZI();
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatWallpaperBlock$bindItemView$1(this, null), 3, null);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                    public final void LJJIZ() {
                        Object obj4 = LJIILLIIL().LIZ.get("chat_conversation");
                        Object obj5 = null;
                        if (obj4 != null) {
                            if (!(obj4 instanceof Conversation)) {
                                obj4 = null;
                            }
                            obj5 = obj4;
                        }
                        C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ((Conversation) obj5);
                        c1849320y7D.LJJIFFI("enter_from", "chat_more_setting");
                        C1866710yZG.LJFF("chat_background_setting_click", c1849320y7D.builder());
                        C1754270vdu.LIZIZ().LJJI(LJJI(), this.f3733t, "chat_setting", 237, null);
                    }
                };
                C1754270vdu.LIZIZ().LJLLJ();
                C1755200vfP.LJJJI(c1755200vfPLJJJI5, commonSettingTextBlock);
                CommonSettingTextBlock<C394540FSf> commonSettingTextBlock2 = new CommonSettingTextBlock<C394540FSf>() { // from class: X.0FSf
                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                    public final void LJJIZ() {
                        C394750FTa c394750FTa = CloseFriendModifyBgDialog.Companion;
                        String str = this.f3733t;
                        c394750FTa.getClass();
                        C394750FTa.LIZ(str, "chat_setting");
                    }

                    {
                        new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c08), null, 0, 62);
                    }

                    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                    public final void LJJIIZI() {
                        super.LJJIIZI();
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatCloseFriendBgBlock$bindItemView$1(this, null), 3, null);
                    }
                };
                if (!C1754270vdu.LIZIZ().LJLLJ() && ((Boolean) IMEnableCFColorPopupExp.LIZ.getValue()).booleanValue()) {
                    CloseFriendRelationUtils.LIZIZ();
                }
                C1755200vfP.LJJJI(c1755200vfPLJJJI5, commonSettingTextBlock2);
                if (!IMMsgSupportBubbleExp.LIZ()) {
                    C1755200vfP c1755200vfPLJJJI6 = rootBlock.LJJJI();
                    CommonSettingTextBlock<C394490FSa> commonSettingTextBlock3 = new CommonSettingTextBlock<C394490FSa>() { // from class: X.0FSa
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        {
                            new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ceb), null, 0, 62);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatThemeBlock$bindItemView$1(this, null), 3, null);
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                            Object obj4 = LJIILLIIL().LIZ.get("chat_conversation");
                            Object obj5 = null;
                            if (obj4 != null) {
                                if (!(obj4 instanceof Conversation)) {
                                    obj4 = null;
                                }
                                obj5 = obj4;
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ((Conversation) obj5);
                            c1849320y7D.LJJIFFI("enter_from", "chat_more_setting");
                            C1866710yZG.LJFF("chat_background_setting_click", c1849320y7D.builder());
                            C1754270vdu.LIZIZ().LLJ(LJJI(), this.f3733t, "chat_setting");
                        }
                    };
                    C1754270vdu.LIZIZ().LJLLJ();
                    C1755200vfP.LJJJI(c1755200vfPLJJJI6, commonSettingTextBlock3);
                }
                if (IMClearMsgExp.LIZ()) {
                    Object obj4 = rootBlock.LJIILLIIL().LIZ.get("chat_conversation");
                    if (obj4 != null && (obj4 instanceof Conversation)) {
                        obj2 = obj4;
                    }
                    Conversation conversation3 = (Conversation) obj2;
                    if (conversation3 == null || !ConversationExtKt.LLJJIJI(conversation3)) {
                        C1755200vfP.LJJJI(rootBlock.LJJJI(), new SingleClearMsgBlock());
                    }
                }
                C1755200vfP.LJJJI(rootBlock.LJJJI(), new C1754900vev());
                rootBlock.LJJIIZ(new C561970LuC(), true);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C398970Fds c398970Fds = this.i;
        if (c398970Fds != null) {
            c398970Fds.LIZJ.LJIIL();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.chatprofilepage.sin8", "com_ss_android_ugc_aweme_im_business_chatprofilepage_SingleChatProfileActivity2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(this.j);
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    public final IMUser c4() {
        Object objCreateFailure;
        String string;
        String string2;
        Serializable serializable;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        Object obj = null;
        try {
            C0FF8 c0ff8 = new C0FF8();
            Intent intent = getIntent();
            if (intent != null && (extras3 = intent.getExtras()) != null) {
                string = extras3.getString("from_user_sec_uid");
            } else {
                string = null;
            }
            c0ff8.LIZ.LIZIZ = string;
            Intent intent2 = getIntent();
            if (intent2 != null && (extras2 = intent2.getExtras()) != null) {
                string2 = extras2.getString("from_user_uid");
            } else {
                string2 = null;
            }
            c0ff8.LIZ.LIZ = string2;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "SingleChatProfileActivity2";
            objCreateFailure = IMUserRepository.LJJ(userRequestParam);
            if (objCreateFailure == null) {
                Intent intent3 = getIntent();
                if (intent3 != null && (extras = intent3.getExtras()) != null) {
                    serializable = extras.getSerializable("simple_uesr");
                } else {
                    serializable = null;
                }
                if (serializable instanceof IMUser) {
                    objCreateFailure = (IMUser) serializable;
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.chatprofilepage.sin8", "gimusfint2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IMLog.e("getIMUserFromIntent failed", thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (IMUser) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initParams() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.im.service.model.IMUser r7 = r9.c4()
            r5 = 0
            if (r7 == 0) goto L3d
            java.lang.String r0 = r7.getUid()
            if (r0 == 0) goto L3d
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L3d
            long r0 = r0.longValue()
            java.lang.String r1 = X.C1754620veT.LIZIZ(r0)     // Catch: java.lang.Throwable -> L1f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1f
            goto L32
        L1f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.chatprofilepage.sin8"
            java.lang.String r2 = "inp"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L32:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L39
            r5 = r1
        L39:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L3f
        L3d:
            java.lang.String r5 = ""
        L3f:
            r9.g = r5
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r9.g
            com.bytedance.im.core.model.Conversation r5 = r1.LJII(r0)
            android.content.Intent r0 = r9.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            java.lang.String r6 = "is_author_supporter"
            r4 = 0
            if (r0 == 0) goto Le8
            boolean r8 = r0.getBoolean(r6, r4)
        L5c:
            android.content.Intent r0 = r9.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            java.lang.String r3 = "is_stranger"
            if (r0 == 0) goto L6c
            boolean r4 = r0.getBoolean(r3, r4)
        L6c:
            if (r7 == 0) goto Lf3
            java.lang.String r0 = r9.g
            if (r0 == 0) goto Lf3
            if (r5 == 0) goto Lf3
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment.LIZ()
            if (r0 != 0) goto La2
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r1 = "chat_type"
            java.lang.String r0 = "private"
            r2.LJJIFFI(r1, r0)
            java.lang.String r1 = r7.getUid()
            java.lang.String r0 = "to_user_id"
            r2.LJJIFFI(r0, r1)
            java.lang.String r1 = "relation_tag"
            int r0 = r7.getFollowStatus()
            r2.LJIL(r0, r1)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "chat_setting_show"
            X.C1866710yZG.LJFF(r0, r1)
        La2:
            X.0Fdt r2 = new X.0Fdt
            r2.<init>()
            r2.LIZ = r9
            X.0vfM r0 = new X.0vfM
            r0.<init>()
            r2.LIZJ = r0
            X.0Fdm r1 = r9.a4()
            java.lang.String r0 = "processor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZIZ = r1
            java.lang.String r1 = r9.g
            java.lang.String r0 = "convID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZLLL = r1
            java.lang.String r0 = "init_chat_profile"
            r2.LIZ(r0, r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            r2.LIZ(r6, r0)
            java.lang.String r0 = "chat_conversation"
            r2.LIZ(r0, r5)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r2.LIZ(r3, r0)
            androidx.fragment.app.FragmentActivity r0 = r2.LIZ
            if (r0 == 0) goto Leb
            X.0Fds r0 = new X.0Fds
            r0.<init>(r2)
            r9.i = r0
            return
        Le8:
            r8 = 0
            goto L5c
        Leb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Activity must be set"
            r1.<init>(r0)
            throw r1
        Lf3:
            r9.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatprofilepage.SingleChatProfileActivity2.initParams():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity
    public final void initViews() {
        View viewLJJIJIIJIL;
        IMExtKt.setHeight(findViewById(R.id._2au_res_0x7f0ab82b), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 44.0f));
        IMExtKt.setHeight(findViewById(R.id.led), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 44.0f));
        View viewFindViewById = findViewById(R.id.t__res_0x7f0a0389);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 12.0f), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        View viewFindViewById2 = findViewById(R.id.on_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setPadding((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 18.0f), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 11.0f), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 9.0f), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 11.0f));
        View viewFindViewById3 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) viewFindViewById3;
        Intrinsics.checkNotNullParameter(imTextTitleBar, "<set-?>");
        this.e = imTextTitleBar;
        View viewFindViewById4 = findViewById(R.id._0m4_res_0x7f0aad74);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.f = viewFindViewById4;
        ImTextTitleBar imTextTitleBar2 = this.e;
        if (imTextTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            imTextTitleBar2 = null;
        }
        imTextTitleBar2.setVisibility(0);
        IMExtKt.setHeight(findViewById(R.id.status_bar), StatusBarUtil.getStatusBarHeight());
        C398970Fds c398970Fds = this.i;
        if (c398970Fds != null && (viewLJJIJIIJIL = c398970Fds.LIZ.LJJIJIIJIL()) != null) {
            ((ViewGroup) findViewById(R.id.t__res_0x7f0a0389)).addView(viewLJJIJIIJIL);
        }
        findViewById(R.id.rmz).setBackgroundResource(this.j);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C399000Fdv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (((Boolean) IMWallpaperFragmentSetting.LIZ.getValue()).booleanValue()) {
            if (event.LIZ && getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
                finish();
                return;
            }
            return;
        }
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        long jLJ;
        String uid;
        int i;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        boolean zLIZ = IMExperienceOpt.LIZ(6);
        int i2 = R.color.__res_0x7f060004;
        if (zLIZ) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                i = R.color.__res_0x7f060004;
            } else {
                i = R.color.__res_0x7f060123;
            }
            this.j = i;
        }
        super.onCreate(bundle);
        if (!PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i2 = R.color.__res_0x7f060123;
        }
        this.j = i2;
        EventBusWrapper.register(this);
        if (SingleChatCreateGroupRelevantUserRecExp.LIZ()) {
            long jLJ2 = C522410KUa.LJ(C0FQE.LIZ());
            IMUser iMUserC4 = c4();
            if (iMUserC4 != null && (uid = iMUserC4.getUid()) != null) {
                jLJ = C522410KUa.LJ(uid);
            } else {
                jLJ = -1;
            }
            if (jLJ2 > 0 && jLJ > 0) {
                IMKevaConfig.Companion.getClass();
                if (C1750190vXK.LIZ().getSingleChatBothFollowUids(String.valueOf(jLJ)).length() <= 0 && C399020Fdx.LIZ(String.valueOf(jLJ))) {
                    try {
                        C1750380vXd.LIZ.getFollowBothUsers(Long.valueOf(jLJ2), Long.valueOf(jLJ)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS34S0000100_36(jLJ, 3), 6), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(198), 6));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatprofilepage.sin8", "gfolbot3usli", "java/lang/Exception", ProfileManager.VERSION);
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CREATE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getFollowBothUsers error ");
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        sb.append(message);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 237 && i2 == -1) {
            finish();
        }
        SceneContextTracker.pop(zPush);
    }
}
