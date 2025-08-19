package kotlin.jvm.internal;

import X.C16ET;
import X.C1706680uP9;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1730810v24;
import X.C1736990vC2;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1743760vMx;
import X.C1745020vOz;
import X.C1748790vV4;
import X.C1838840xqJ;
import X.C1866710yZG;
import X.C1AYK;
import X.C1AYN;
import X.C2249761Cup;
import X.InterfaceC1702290uI4;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.abtest.ABTestTitleBarActiveLocationOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarUI;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarItemView;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneFanVbStyle2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlatformPlusPanelChannel;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.TagApplicationCellRender;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatSelectGroupPanelSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView;
import com.ss.android.ugc.aweme.im.utils.report.SendMsgResponse;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS180S0400000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS349S0300000_34 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS349S0300000_34(ChatStickTopBarLogic chatStickTopBarLogic, ChatStickTopBarItemView chatStickTopBarItemView, PriorityChatStickTopBarModel priorityChatStickTopBarModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = chatStickTopBarLogic;
        this.l2 = chatStickTopBarItemView;
        this.l0 = priorityChatStickTopBarModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((ChatStickTopBarLogic) aLambdaS349S0300000_34.l1).expand();
            ((ChatStickTopBarItemView) aLambdaS349S0300000_34.l2).LJI("expand", ((PriorityChatStickTopBarModel) aLambdaS349S0300000_34.l0).getOriginModel(), "multiple");
        } else {
            ((ChatStickTopBarItemView) aLambdaS349S0300000_34.l2).LJFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((PlatformPlusPanelChannel) aLambdaS349S0300000_34.l2).LJIIIZ((Context) aLambdaS349S0300000_34.l1, (Fragment) aLambdaS349S0300000_34.l0);
        } else {
            PlatformPlusPanelChannel platformPlusPanelChannel = (PlatformPlusPanelChannel) aLambdaS349S0300000_34.l2;
            Context context = (Context) aLambdaS349S0300000_34.l1;
            platformPlusPanelChannel.getClass();
            C1745020vOz.LJIIIIZZ(context, str, 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function0) aLambdaS349S0300000_34.l0).invoke();
        String str = ((TagApplicationCellRender) aLambdaS349S0300000_34.l2).LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TagApplicationCellRender tagApplicationCellRender = (TagApplicationCellRender) aLambdaS349S0300000_34.l2;
        linkedHashMap.putAll(tagApplicationCellRender.LJIILL((TagApplication) aLambdaS349S0300000_34.l1, tagApplicationCellRender.LJIILLIIL(), false));
        linkedHashMap.put("action_type", "confirm_add");
        C1748790vV4.LIZ(str, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function0) aLambdaS349S0300000_34.l0).invoke();
        String str = ((TagApplicationCellRender) aLambdaS349S0300000_34.l2).LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TagApplicationCellRender tagApplicationCellRender = (TagApplicationCellRender) aLambdaS349S0300000_34.l2;
        linkedHashMap.putAll(tagApplicationCellRender.LJIILL((TagApplication) aLambdaS349S0300000_34.l1, tagApplicationCellRender.LJIILLIIL(), false));
        linkedHashMap.put("action_type", "confirm_delete");
        C1748790vV4.LIZ(str, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
            String strLIZ = CommonResourceManager.LIZ(((IncentiveChatSelectGroupPanelTitleView) aLambdaS349S0300000_34.l2).getLottieResourceKey(), CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue());
            String alphaVideoPath = IncentiveChatSelectGroupPanelSettings.INSTANCE.getAlphaVideoPath();
            if (alphaVideoPath == null) {
                alphaVideoPath = "";
            }
            File file = new File(strLIZ, alphaVideoPath);
            File file2 = new File(file, "config.json");
            File file3 = new File(file, "output.mp4");
            if (file2.exists() && file3.exists()) {
                ((Function1) aLambdaS349S0300000_34.l1).invoke(new C1743760vMx(file3.getAbsolutePath(), file2.getAbsolutePath()));
            } else {
                Function1 function1 = (Function1) aLambdaS349S0300000_34.l0;
                if (function1 != null) {
                    function1.invoke(new CancellationException("resource is not exist"));
                }
            }
        } else {
            Function1 function12 = (Function1) aLambdaS349S0300000_34.l0;
            if (function12 != null) {
                function12.invoke(new CancellationException("resource is download fail"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        SendMsgResponse sendMsgResponse = (SendMsgResponse) aLambdaS349S0300000_34.l2;
        JSONObject jSONObject = (JSONObject) ((Triple) aLambdaS349S0300000_34.l1).getSecond();
        Message message = (Message) aLambdaS349S0300000_34.l0;
        int i = IMEnum.StatusCode.OK;
        sendMsgResponse.getClass();
        SendMsgResponse.LIZ(jSONObject, message, i);
        PlatformAbility.LIZIZ.getMobEvent().LJIILJJIL((String) ((Triple) aLambdaS349S0300000_34.l1).getFirst(), (JSONObject) ((Triple) aLambdaS349S0300000_34.l1).getSecond(), (List) ((Triple) aLambdaS349S0300000_34.l1).getThird());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        Context context;
        Emoji item;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        String mileStoneType4Log = ((FansGroupMileStoneContent) aLambdaS349S0300000_34.l0).getMileStoneType4Log();
        HashMap map = new HashMap();
        map.put("show_type", mileStoneType4Log);
        C1866710yZG.LJFF("group_emoji_bless_card_click", map);
        FansGroupMileStoneFanVbStyle2 fansGroupMileStoneFanVbStyle2 = (FansGroupMileStoneFanVbStyle2) aLambdaS349S0300000_34.l2;
        FansGroupMileStoneContent fansGroupMileStoneContent = (FansGroupMileStoneContent) aLambdaS349S0300000_34.l0;
        String strValueOf = String.valueOf(((Message) aLambdaS349S0300000_34.l1).getConversationShortId());
        fansGroupMileStoneFanVbStyle2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Pair<Integer, String>> list = MileStoneViewModel.l;
        View parentView = fansGroupMileStoneFanVbStyle2.getParentView();
        if (parentView != null) {
            context = parentView.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        MileStoneViewModel mileStoneViewModelLIZ = C1706680uP9.LIZ((FragmentActivity) context);
        if (mileStoneViewModelLIZ.b != -1 && fansGroupMileStoneContent.getMileStoneType() == mileStoneViewModelLIZ.b && fansGroupMileStoneContent.getExpiredTime() > System.currentTimeMillis()) {
            linkedHashMap.put("a:milestone_wish", String.valueOf(fansGroupMileStoneContent.getMileStoneType()));
        }
        C1730810v24 c1730810v24 = fansGroupMileStoneFanVbStyle2.a;
        if (c1730810v24 != null && (item = c1730810v24.getItem(iIntValue)) != null) {
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = strValueOf;
            c1743650vMmLIZIZ.LJIIJ(EmojiContent.obtain(item));
            c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap;
            c1743650vMmLIZIZ.LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        final FragmentActivity fragmentActivity;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InterfaceC1702290uI4 messageHandle = ((PetFansRedPacketCellUI) aLambdaS349S0300000_34.l2).getMessageHandle();
        int i = 1;
        if (messageHandle != null && !messageHandle.LIZJ()) {
            IMLog.e(((PetFansRedPacketCellUI) aLambdaS349S0300000_34.l2).TAG, "open redPacket double click or view invalid: false");
        } else {
            Context context = ((PetFansRedPacketCellUI) aLambdaS349S0300000_34.l2).getItemView().getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(((PetFansRedPacketCellUI) aLambdaS349S0300000_34.l2).getCurrentMessage().getConversationId());
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII)) {
                    if (conversationLJII != null && !conversationLJII.isMember()) {
                        DuxToast.showText(it.getContext(), R.string.__res_0x7f11488a);
                    } else if (c1838840xqJ.LIZJ().LJII(conversationLJII)) {
                        DuxToast.showText(it.getContext(), R.string.__res_0x7f1140b0);
                    } else if (conversationLJII != null && conversationLJII.isDissolved()) {
                        DuxToast.showText(it.getContext(), R.string.__res_0x7f114133);
                    }
                } else {
                    final PetFansRedPacketContent petFansRedPacketContent = (PetFansRedPacketContent) aLambdaS349S0300000_34.l0;
                    final PetFansRedPacketCellUI petFansRedPacketCellUI = (PetFansRedPacketCellUI) aLambdaS349S0300000_34.l2;
                    final Message message = (Message) aLambdaS349S0300000_34.l1;
                    Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI$setClickListener$1$runnable$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String groupType;
                            GroupSessionInfo groupSessionInfo;
                            String videoSchema;
                            int type = petFansRedPacketContent.getType();
                            if (type != 13900) {
                                if (type == 13901) {
                                    PetFansRedPacketContent petFansRedPacketContent2 = petFansRedPacketContent;
                                    if (petFansRedPacketContent2 != null && (videoSchema = petFansRedPacketContent2.getVideoSchema()) != null) {
                                        String string = Uri.parse(videoSchema).buildUpon().appendQueryParameter("red_packet_im_msg_uuid", message.getUuid()).build().toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        C16ET c16etLIZ = C1726060uuP.LIZ(string, "pet_fans_red_packet_card");
                                        c16etLIZ.LJFF = "smart_router";
                                        c16etLIZ.LIZIZ();
                                    }
                                    SessionInfo mSessionInfo = petFansRedPacketCellUI.getMSessionInfo();
                                    if (!(mSessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) mSessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                                        groupType = "";
                                    }
                                    C1AYN.LJIILJJIL(message, petFansRedPacketContent, true, false, groupType);
                                    return;
                                }
                                return;
                            }
                            petFansRedPacketCellUI.checkLiveStatus(petFansRedPacketContent.getRoomOwnerId(), new ALambdaS180S0400000_34(petFansRedPacketContent, petFansRedPacketCellUI, message, fragmentActivity, 1));
                        }
                    };
                    String redPacketOrderNo = petFansRedPacketContent.getRedPacketOrderNo();
                    if (redPacketOrderNo == null) {
                        redPacketOrderNo = "";
                    }
                    if (((PetFansRedPacketContent) aLambdaS349S0300000_34.l0).getType() != 13901) {
                        i = 2;
                    }
                    C1AYK.LIZIZ(fragmentActivity, message, redPacketOrderNo, i, new ALambdaS580S0200000_2(runnable, fragmentActivity, 5));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS349S0300000_34 aLambdaS349S0300000_34, Object obj, Object obj2) {
        String uid;
        String uid2 = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(uid2, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commonColorRingCompatible callBack call isColorRingShow = ");
        sb.append(zBooleanValue);
        sb.append(", callbackUid = ");
        sb.append(uid2);
        sb.append(", holderUid = ");
        IMUser fromUser = ((SingleSessionInfo) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).sessionInfo).getFromUser();
        if (fromUser != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        IMLog.i("ChatAvatarUI", StringBuilderCache.release(sb));
        ChatAvatarUI chatAvatarUI = (ChatAvatarUI) aLambdaS349S0300000_34.l2;
        chatAvatarUI.isColorRingShowing = zBooleanValue;
        if (zBooleanValue) {
            ViewExtensionKt.LJII(ZoomUtils.LJI((Context) chatAvatarUI.getInjectionAware().get(Context.class, null), 30), ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 30), (ImageView) aLambdaS349S0300000_34.l1);
            ViewExtensionKt.LJII(ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 36), ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 36), ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getMyView());
            if (ABTestTitleBarActiveLocationOpt.LIZ()) {
                ImageView imageView = (ImageView) aLambdaS349S0300000_34.l0;
                Intrinsics.checkNotNull(imageView);
                UnitExtensionKt.setMargins(imageView, 0, 0, 0, 0);
            }
        } else {
            ViewExtensionKt.LJII(ZoomUtils.LJI((Context) chatAvatarUI.getInjectionAware().get(Context.class, null), 36), ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 36), (ImageView) aLambdaS349S0300000_34.l1);
            ViewExtensionKt.LJII(ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 42), ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 42), ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getMyView());
            if (ABTestTitleBarActiveLocationOpt.LIZ()) {
                ImageView imageView2 = (ImageView) aLambdaS349S0300000_34.l0;
                Intrinsics.checkNotNull(imageView2);
                UnitExtensionKt.setMargins(imageView2, ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 3), ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 3), ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 3), ZoomUtils.LJI((Context) ((ChatAvatarUI) aLambdaS349S0300000_34.l2).getInjectionAware().get(Context.class, null), 3));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS349S0300000_34 r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS349S0300000_34.invoke$2(kotlin.jvm.internal.ALambdaS349S0300000_34, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS349S0300000_34(PlatformPlusPanelChannel platformPlusPanelChannel, Context context, Fragment fragment, int i) {
        super(2);
        this.$t = i;
        this.l2 = platformPlusPanelChannel;
        this.l1 = context;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS349S0300000_34(Function0 function0, Function0<Unit> function02, TagApplicationCellRender tagApplicationCellRender, TagApplication tagApplication) {
        super(2);
        this.$t = tagApplication;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = tagApplicationCellRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS349S0300000_34(C2249761Cup c2249761Cup, Message message, TextWebLinkCardCellUI textWebLinkCardCellUI, int i) {
        super(2);
        this.$t = i;
        this.l1 = c2249761Cup;
        this.l0 = message;
        this.l2 = textWebLinkCardCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS349S0300000_34(PetFansRedPacketCellUI petFansRedPacketCellUI, Message message, PetFansRedPacketContent petFansRedPacketContent, int i) {
        super(2);
        this.$t = i;
        this.l2 = petFansRedPacketCellUI;
        this.l1 = message;
        this.l0 = petFansRedPacketContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS349S0300000_34(ChatAvatarUI chatAvatarUI, ImageView imageView, ImageView imageView2, int i) {
        super(2);
        this.$t = i;
        this.l2 = chatAvatarUI;
        this.l1 = imageView;
        this.l0 = imageView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS349S0300000_34(IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView, IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView2, Function1<? super Throwable, Unit> function1, Function1<? super C1743760vMx, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l2 = incentiveChatSelectGroupPanelTitleView;
        this.l0 = incentiveChatSelectGroupPanelTitleView2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS349S0300000_34(FansGroupMileStoneContent fansGroupMileStoneContent, FansGroupMileStoneFanVbStyle2 fansGroupMileStoneFanVbStyle2, Message message, int i) {
        super(2);
        this.$t = i;
        this.l0 = fansGroupMileStoneContent;
        this.l2 = fansGroupMileStoneFanVbStyle2;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS349S0300000_34(SendMsgResponse sendMsgResponse, SendMsgResponse sendMsgResponse2, Triple<String, ? extends JSONObject, ? extends List<String>> triple, Message message) {
        super(2);
        this.$t = message;
        this.l2 = sendMsgResponse;
        this.l1 = sendMsgResponse2;
        this.l0 = triple;
    }
}
