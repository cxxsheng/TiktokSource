package kotlin.jvm.internal;

import X.C1708260uRh;
import X.C1708830uSc;
import X.C1710740uVh;
import X.C1718590uiM;
import X.C1728210uxs;
import X.C1735270v9G;
import X.C1735370v9Q;
import X.C1735560v9j;
import X.C1736510vBG;
import X.C1736600vBP;
import X.C1743650vMm;
import X.C1745320vPT;
import X.C1751990vaE;
import X.C1752000vaF;
import X.C1752060vaL;
import X.C1752420vav;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C551910Ldy;
import X.InterfaceC1709990uUU;
import X.InterfaceC1710680uVb;
import X.InterfaceC1736610vBQ;
import X.InterfaceC580460Miv;
import X.InterfaceC581950MlK;
import Y.ACallableS31S0400000_34;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.IMChatAwemeDetailRecEmojiExp;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiDataRepository;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiFetchStatus;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite.FeedVoipShareInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.GroupChatVideoCallDialog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS111S0400000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0400000_34(StoryVideoPreloadHelper storyVideoPreloadHelper, Message message, Context context, StoryVideoContent storyVideoContent, int i) {
        super(1);
        this.$t = i;
        this.l3 = storyVideoPreloadHelper;
        this.l2 = message;
        this.l1 = context;
        this.l0 = storyVideoContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0400000_34(Long l, Long l2, FeedVoipShareInviteCellUI feedVoipShareInviteCellUI, Ref.ObjectRef<StartIMGroupFeedShareParams> objectRef, SessionInfo sessionInfo) {
        super(1);
        this.$t = sessionInfo;
        this.l1 = l;
        this.l3 = l2;
        this.l0 = feedVoipShareInviteCellUI;
        this.l2 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1736600vBP c1736600vBP = (C1736600vBP) aLambdaS111S0400000_34.l3;
            Message message = (Message) aLambdaS111S0400000_34.l2;
            InterfaceC1736610vBQ interfaceC1736610vBQ = (InterfaceC1736610vBQ) aLambdaS111S0400000_34.l1;
            C1736510vBG c1736510vBG = (C1736510vBG) aLambdaS111S0400000_34.l0;
            c1736600vBP.getClass();
            Task.call(new ACallableS31S0400000_34(c1736510vBG, message, c1736600vBP, interfaceC1736610vBQ, 4), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        Context newContext = (Context) obj;
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        int containerId = ((InterfaceC1710680uVb) aLambdaS111S0400000_34.l2).getContainerId();
        View viewCreateView = ((InterfaceC1710680uVb) aLambdaS111S0400000_34.l2).createView(newContext, (ViewGroup) aLambdaS111S0400000_34.l3, (InterfaceC581950MlK) aLambdaS111S0400000_34.l1);
        if (viewCreateView != null) {
            ((ConcurrentHashMap) aLambdaS111S0400000_34.l0).put(Integer.valueOf(containerId), new C1710740uVh(viewCreateView, null, null, (InterfaceC1710680uVb) aLambdaS111S0400000_34.l2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        PictureSwitchManager pictureSwitchManager = (PictureSwitchManager) aLambdaS111S0400000_34.l3;
        pictureSwitchManager.getClass();
        pictureSwitchManager.f = PictureSwitchManager.LIZ((Bitmap) obj, true);
        PictureSwitchManager pictureSwitchManager2 = (PictureSwitchManager) aLambdaS111S0400000_34.l3;
        View view = (View) aLambdaS111S0400000_34.l2;
        Message message = (Message) aLambdaS111S0400000_34.l1;
        Message message2 = (Message) aLambdaS111S0400000_34.l0;
        pictureSwitchManager2.getClass();
        C1745320vPT.LIZ().LJIIIIZZ(message2.getConversationId(), message2.getUuid(), new C1728210uxs(pictureSwitchManager2, view, message, message2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        PictureSwitchManager pictureSwitchManager = (PictureSwitchManager) aLambdaS111S0400000_34.l3;
        pictureSwitchManager.getClass();
        pictureSwitchManager.f = PictureSwitchManager.LIZ((Bitmap) obj, true);
        PictureSwitchManager pictureSwitchManager2 = (PictureSwitchManager) aLambdaS111S0400000_34.l3;
        View view = (View) aLambdaS111S0400000_34.l2;
        Message message = (Message) aLambdaS111S0400000_34.l1;
        Message message2 = (Message) aLambdaS111S0400000_34.l0;
        pictureSwitchManager2.getClass();
        C1745320vPT.LIZ().LJIIIIZZ(message2.getConversationId(), message2.getUuid(), new C1728210uxs(pictureSwitchManager2, view, message, message2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        if (((Long) aLambdaS111S0400000_34.l1) != null && num != null) {
            if (num.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            Context context = ((FeedVoipShareInviteCellUI) aLambdaS111S0400000_34.l3).getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GroupChatVideoCallDialog groupChatVideoCallDialog = new GroupChatVideoCallDialog(context);
            groupChatVideoCallDialog.setText(num);
            groupChatVideoCallDialog.setConfirmListener(new ALambdaS46S0310000_34((Ref.ObjectRef) aLambdaS111S0400000_34.l0, (Ref.ObjectRef<StartIMGroupFeedShareParams>) aLambdaS111S0400000_34.l2, (SessionInfo) aLambdaS111S0400000_34.l1, (Long) z, false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(groupChatVideoCallDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        C1752420vav bindEmojiV2 = (C1752420vav) obj;
        Intrinsics.checkNotNullParameter(bindEmojiV2, "$this$bindEmojiV2");
        RemoteImageView remoteImageView = ((GifCellUI) aLambdaS111S0400000_34.l3).pictureIv;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView = null;
        }
        bindEmojiV2.LIZ = remoteImageView;
        bindEmojiV2.LIZIZ = (Integer) ((Pair) aLambdaS111S0400000_34.l1).getFirst();
        bindEmojiV2.LIZJ = (Integer) ((Pair) aLambdaS111S0400000_34.l1).getSecond();
        bindEmojiV2.LIZLLL = ((EmojiContent) aLambdaS111S0400000_34.l0).getImageType();
        bindEmojiV2.LJ = (UrlModel) aLambdaS111S0400000_34.l2;
        bindEmojiV2.LJFF = ((EmojiContent) aLambdaS111S0400000_34.l0).getUrl();
        bindEmojiV2.LJI = true;
        bindEmojiV2.LJII = true;
        EmojiContent emojiContent = (EmojiContent) aLambdaS111S0400000_34.l0;
        bindEmojiV2.LJIIIIZZ = emojiContent.emojiType;
        bindEmojiV2.LJIIJ = ((GifCellUI) aLambdaS111S0400000_34.l3).getPlaceHolderDrawable(emojiContent);
        bindEmojiV2.LJIIJJI = ((GifCellUI) aLambdaS111S0400000_34.l3).isClickSend();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        C1752420vav bindEmojiV2 = (C1752420vav) obj;
        Intrinsics.checkNotNullParameter(bindEmojiV2, "$this$bindEmojiV2");
        bindEmojiV2.LIZ = ((GifViewHolder) aLambdaS111S0400000_34.l3).M4;
        bindEmojiV2.LIZIZ = (Integer) ((Pair) aLambdaS111S0400000_34.l1).getFirst();
        bindEmojiV2.LIZJ = (Integer) ((Pair) aLambdaS111S0400000_34.l1).getSecond();
        bindEmojiV2.LIZLLL = ((EmojiContent) aLambdaS111S0400000_34.l0).getImageType();
        bindEmojiV2.LJ = (UrlModel) aLambdaS111S0400000_34.l2;
        bindEmojiV2.LJFF = ((EmojiContent) aLambdaS111S0400000_34.l0).getUrl();
        bindEmojiV2.LJI = true;
        bindEmojiV2.LJII = true;
        EmojiContent emojiContent = (EmojiContent) aLambdaS111S0400000_34.l0;
        bindEmojiV2.LJIIIIZZ = emojiContent.emojiType;
        bindEmojiV2.LJIIJ = ((GifViewHolder) aLambdaS111S0400000_34.l3).u4(emojiContent);
        bindEmojiV2.LJIIJJI = ((GifViewHolder) aLambdaS111S0400000_34.l3).v4();
        if (ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
            bindEmojiV2.LJIIIZ = false;
            final GifViewHolder gifViewHolder = (GifViewHolder) aLambdaS111S0400000_34.l3;
            bindEmojiV2.LJIILJJIL = new BaseControllerListener<ImageInfo>() { // from class: X.0vax
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String id, Object obj2, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    super.onFinalImageSet(id, obj2, animatable);
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    if (animatedDrawable2 != null) {
                        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = (ChatRoomScrollTaskServiceLogic) gifViewHolder.k5.getValue();
                        if (chatRoomScrollTaskServiceLogic != null) {
                            chatRoomScrollTaskServiceLogic.LJIIZILJ(gifViewHolder.n5);
                        }
                        gifViewHolder.n5 = C1752610vbE.LIZ(animatedDrawable2);
                        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic2 = (ChatRoomScrollTaskServiceLogic) gifViewHolder.k5.getValue();
                        if (chatRoomScrollTaskServiceLogic2 != null) {
                            chatRoomScrollTaskServiceLogic2.LJIILLIIL(gifViewHolder.n5);
                        }
                    }
                }
            };
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        Member member;
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null && (member = iMMember.getMember()) != null) {
            ((HashMap) aLambdaS111S0400000_34.l1).put("a:s_sender_nickname", member.getAlias());
        }
        C1743650vMm c1743650vMmLJ = ((InterfaceC580460Miv) aLambdaS111S0400000_34.l2).LJ(((C1718590uiM) aLambdaS111S0400000_34.l3).c.getConversationId());
        c1743650vMmLJ.LJIIJ((TextContent) aLambdaS111S0400000_34.l0);
        c1743650vMmLJ.LIZ.LJFF = (HashMap) aLambdaS111S0400000_34.l1;
        c1743650vMmLJ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uSk
            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        String response;
        ApiException apiException;
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRealSearch onError: error=");
        sb.append(th.getMessage());
        sb.append(", response=");
        boolean z = th instanceof ApiServerException;
        Integer numValueOf = null;
        if (z && (apiServerException = (ApiServerException) th) != null) {
            response = apiServerException.getResponse();
        } else {
            response = null;
        }
        sb.append(response);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        C1735270v9G c1735270v9G = (C1735270v9G) aLambdaS111S0400000_34.l0;
        AutoEmojiFetchStatus autoEmojiFetchStatus = AutoEmojiFetchStatus.FETCH_FAIL;
        c1735270v9G.getClass();
        Intrinsics.checkNotNullParameter(autoEmojiFetchStatus, "<set-?>");
        c1735270v9G.LIZIZ = autoEmojiFetchStatus;
        C1735370v9Q c1735370v9Q = (C1735370v9Q) aLambdaS111S0400000_34.l2;
        String str = ((C551910Ldy) aLambdaS111S0400000_34.l1).LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("error:");
        sb2.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb2);
        if (z && (apiException = (ApiException) th) != null) {
            numValueOf = Integer.valueOf(apiException.getErrorCode());
        }
        if (str != null) {
            if (Intrinsics.areEqual(str, c1735370v9Q.LJFF.LIZ)) {
                String strLIZ = c1735370v9Q.LIZ();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIJJLI(c1735370v9Q.LIZIZ - c1735370v9Q.LIZ, "pre_search_cost");
                c1849320y7D.LJIL(0, "success");
                c1849320y7D.LJJIFFI("error_msg", strRelease);
                c1849320y7D.LJI(numValueOf, "error_code");
                c1849320y7D.LJIL(C1735560v9j.LIZ(c1735370v9Q.LJ), "from_cache");
                C1866710yZG.LJFF(strLIZ, c1849320y7D.builder());
            }
        } else {
            c1735370v9Q.getClass();
        }
        ((AutoEmojiDataRepository) aLambdaS111S0400000_34.l3).al1((C1735270v9G) aLambdaS111S0400000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        String strValueOf;
        String avaliableSkey;
        String secretKey;
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        String playUrl = null;
        if (c1752000vaF == null) {
            IMLog2.LJIIJ(IMModuleTag.IM_VIDEO_PRELOAD, "doPreDrawIf rsp == null", null);
        } else {
            StoryVideoPreloadHelper storyVideoPreloadHelper = (StoryVideoPreloadHelper) aLambdaS111S0400000_34.l3;
            Message message = (Message) aLambdaS111S0400000_34.l2;
            EncryptModel encryptModelLIZIZ = c1752000vaF.LIZIZ();
            if (encryptModelLIZIZ == null || (strValueOf = encryptModelLIZIZ.getPlayUrl()) == null) {
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            storyVideoPreloadHelper.getClass();
            String strLIZJ = StoryVideoPreloadHelper.LIZJ(message, strValueOf);
            C1752060vaL c1752060vaLLIZ = C1751990vaE.LIZ((Context) aLambdaS111S0400000_34.l1, strLIZJ);
            if (c1752060vaLLIZ != null && !c1752060vaLLIZ.k && !c1752060vaLLIZ.l && !c1752060vaLLIZ.LJIIIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doPreDrawIf playOneFrame play ");
                sb.append(c1752060vaLLIZ.hashCode());
                sb.append(" msgId  ");
                sb.append(((Message) aLambdaS111S0400000_34.l2).getUuid());
                IMLog.i("StoryPreDraw", StringBuilderCache.release(sb));
                EncryptModel encryptModelLIZIZ2 = c1752000vaF.LIZIZ();
                if (encryptModelLIZIZ2 != null) {
                    EncryptedVideoContent video = ((StoryVideoContent) aLambdaS111S0400000_34.l0).getVideo();
                    if (video != null) {
                        secretKey = video.getSecretKey();
                    } else {
                        secretKey = null;
                    }
                    avaliableSkey = encryptModelLIZIZ2.getAvaliableSkey(secretKey);
                } else {
                    avaliableSkey = null;
                }
                c1752060vaLLIZ.LJIILLIIL(avaliableSkey);
                EncryptModel encryptModelLIZIZ3 = c1752000vaF.LIZIZ();
                if (encryptModelLIZIZ3 != null) {
                    playUrl = encryptModelLIZIZ3.getPlayUrl();
                }
                c1752060vaLLIZ.LJIJ(strLIZJ, playUrl);
                c1752060vaLLIZ.LJIILIIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS111S0400000_34 aLambdaS111S0400000_34, Object obj) {
        Long lValueOf;
        C1708830uSc resp = (C1708830uSc) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        boolean z = true;
        if (resp.LIZ == 1) {
            ((Function0) aLambdaS111S0400000_34.l1).invoke();
        } else {
            Message messageLJIIL = ((ReplyEditManager) aLambdaS111S0400000_34.l3).a.LJIIL();
            if (messageLJIIL == null || ((Message) aLambdaS111S0400000_34.l0).getMsgId() != messageLJIIL.getMsgId()) {
                z = false;
            }
            if (!z) {
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshFastEmoji msgId != ");
                Message messageLJIIL2 = ((ReplyEditManager) aLambdaS111S0400000_34.l3).a.LJIIL();
                if (messageLJIIL2 != null) {
                    lValueOf = Long.valueOf(messageLJIIL2.getMsgId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            } else if (!IMChatAwemeDetailRecEmojiExp.LIZ()) {
                if (resp.LIZ == 3) {
                    ((ReplyEditManager) aLambdaS111S0400000_34.l3).LIZIZ(resp);
                } else {
                    ((Function0) aLambdaS111S0400000_34.l1).invoke();
                }
            } else {
                C1708260uRh c1708260uRh = resp.LIZIZ;
                int i = resp.LIZ;
                if (i == 3) {
                    ((ReplyEditManager) aLambdaS111S0400000_34.l3).LIZIZ(resp);
                } else if (i == 4 || i == 2) {
                    ((Function0) aLambdaS111S0400000_34.l1).invoke();
                } else if (c1708260uRh != null) {
                    List<String> list = c1708260uRh.LIZJ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (String str : list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(str);
                        sb2.append(']');
                        arrayList.add(StringBuilderCache.release(sb2));
                    }
                    List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    int size = mutableList.size();
                    String str2 = c1708260uRh.LJFF;
                    if (mutableList.size() < ((ReplyEditManager) aLambdaS111S0400000_34.l3).k) {
                        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "refreshFastEmoji emojiList.size < FAST_EMOJI_COUNT", null);
                        for (String str3 : EmojiServiceProxy.get().getSmallService().LIZJ(((ReplyEditManager) aLambdaS111S0400000_34.l3).k)) {
                            if (!mutableList.contains(str3)) {
                                mutableList.add(str3);
                                if (mutableList.size() >= ((ReplyEditManager) aLambdaS111S0400000_34.l3).k) {
                                    break;
                                }
                            }
                        }
                    }
                    ((ReplyEditManager) aLambdaS111S0400000_34.l3).LIZJ((View) aLambdaS111S0400000_34.l2, EmojiServiceProxy.get().getSmallService().LIZIZ(null, mutableList, Integer.valueOf(((ReplyEditManager) aLambdaS111S0400000_34.l3).k)), size, str2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0400000_34(GifViewHolder gifViewHolder, GifViewHolder gifViewHolder2, Pair<Integer, Integer> pair, EmojiContent emojiContent, UrlModel urlModel) {
        super(1);
        this.$t = urlModel;
        this.l3 = gifViewHolder;
        this.l1 = gifViewHolder2;
        this.l0 = pair;
        this.l2 = emojiContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0400000_34(InterfaceC580460Miv interfaceC580460Miv, InterfaceC580460Miv interfaceC580460Miv2, C1718590uiM c1718590uiM, TextContent textContent, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = interfaceC580460Miv;
        this.l3 = interfaceC580460Miv2;
        this.l0 = c1718590uiM;
        this.l1 = textContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0400000_34(PictureSwitchManager pictureSwitchManager, View view, Message message, Message message2, int i) {
        super(1);
        this.$t = i;
        this.l3 = pictureSwitchManager;
        this.l2 = view;
        this.l1 = message;
        this.l0 = message2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0400000_34(GifCellUI gifCellUI, GifCellUI gifCellUI2, Pair<Integer, Integer> pair, EmojiContent emojiContent, UrlModel urlModel) {
        super(1);
        this.$t = urlModel;
        this.l3 = gifCellUI;
        this.l1 = gifCellUI2;
        this.l0 = pair;
        this.l2 = emojiContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0400000_34(Function0 function0, Function0<Unit> function02, Message message, ReplyEditManager replyEditManager, View view) {
        super(1);
        this.$t = view;
        this.l1 = function0;
        this.l0 = function02;
        this.l3 = message;
        this.l2 = replyEditManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0400000_34(C1735270v9G c1735270v9G, C1735370v9Q c1735370v9Q, C551910Ldy c551910Ldy, AutoEmojiDataRepository autoEmojiDataRepository, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1735270v9G;
        this.l2 = c1735370v9Q;
        this.l1 = c551910Ldy;
        this.l3 = autoEmojiDataRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS111S0400000_34(InterfaceC1710680uVb interfaceC1710680uVb, InterfaceC1710680uVb interfaceC1710680uVb2, ViewGroup viewGroup, InterfaceC581950MlK interfaceC581950MlK, ConcurrentHashMap<Integer, C1710740uVh> concurrentHashMap) {
        super(1);
        this.$t = concurrentHashMap;
        this.l2 = interfaceC1710680uVb;
        this.l3 = interfaceC1710680uVb2;
        this.l1 = viewGroup;
        this.l0 = interfaceC581950MlK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS111S0400000_34(C1736600vBP c1736600vBP, Message message, InterfaceC1736610vBQ interfaceC1736610vBQ, C1736510vBG c1736510vBG, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1736600vBP;
        this.l2 = message;
        this.l1 = interfaceC1736610vBQ;
        this.l0 = c1736510vBG;
    }
}
