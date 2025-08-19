package com.ss.android.ugc.aweme.im.sdk.service;

import X.AbstractC1838200xpH;
import X.C0UKT;
import X.C1056600dUd;
import X.C1087320eIB;
import X.C1087480eIR;
import X.C1094120eT9;
import X.C1711230uWU;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1836410xmO;
import X.C1837290xno;
import X.C1837340xnt;
import X.C1838840xqJ;
import X.C1838850xqK;
import X.C1839010xqa;
import X.C20433414qf;
import X.C559050LpU;
import X.C575280MaZ;
import X.InterfaceC559180Lph;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bd.im.model.group.collect.CollectAction;
import com.bd.im.model.group.collect.CollectState;
import com.bd.im.model.group.sharedalbum.AlbumAction;
import com.bd.im.model.group.sharedalbum.AlbumState;
import com.bd.im.model.share.MobParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPublicGroupExperienceOptExp;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.cardentry.FansGroupCardEntryV2Service;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.share.group.GroupLinkAction;
import com.ss.android.ugc.aweme.im.share.group.GroupNumAction;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.ALambdaS612S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImGroupServiceExtImpl extends ImGroupService implements IExternalGroupService {
    public static final ImGroupServiceExtImpl LIZ = new ImGroupServiceExtImpl();

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final int LJIJJLI() {
        return Constants.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final C1087320eIB LJJIZ() {
        return new C1087320eIB();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final boolean LJJJJ() {
        return ImPublicGroupExperienceOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final C1837290xno LJJJJLL() {
        return new C1837290xno();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final FansGroupCardEntryV2Service LJJJI() {
        return FansGroupCardEntryV2Service.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LIZIZ(C1056600dUd p) {
        Intrinsics.checkNotNullParameter(p, "p");
        C1838840xqJ.LIZIZ.LJI().LIZIZ(p);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final boolean LJIIJ(Conversation conversation) {
        return C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final boolean LJIL(Conversation conversation) {
        if (conversation == null || !ConversationExtKt.LLJILLL(conversation)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJJIFFI(Aweme aweme) {
        C1838840xqJ.LIZIZ.LIZLLL().LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final boolean LJJII(Conversation conversation) {
        Member member;
        if (conversation != null) {
            member = conversation.getMember();
        } else {
            member = null;
        }
        return C1711230uWU.LIZLLL(member);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final boolean LJJIJ(Aweme aweme) {
        String conversationId;
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ(aweme, true);
        InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
        if (messageLIZJ != null) {
            conversationId = messageLIZJ.getConversationId();
        } else {
            conversationId = null;
        }
        return interfaceC559180LphLIZ.LJII(conversationId);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final CollectState LJJIJL(Aweme aweme) {
        InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
        List<Integer> list = C575280MaZ.LIZ;
        return interfaceC559180LphLIZ.LJIIL(C575280MaZ.LIZJ(aweme, true));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final AlbumState LJJIIJ(Aweme aweme) {
        String conversationId;
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ(aweme, true);
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        InterfaceC559180Lph interfaceC559180LphLIZ = c1838840xqJ.LIZ();
        if (messageLIZJ != null) {
            conversationId = messageLIZJ.getConversationId();
        } else {
            conversationId = null;
        }
        if (interfaceC559180LphLIZ.LJII(conversationId)) {
            return AlbumState.NO_PERMISSION;
        }
        c1838840xqJ.LIZLLL().permission();
        return C559050LpU.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final GroupLinkAction LJJIIJZLJL(String conversationId, String str) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (C1838840xqJ.LIZIZ.LJI().LJIIJ(conversationId)) {
            return new GroupLinkAction(conversationId, str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJJJ(Aweme aweme, AlbumAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C1838840xqJ.LIZIZ.LIZLLL().LIZLLL().LJFF(aweme, action);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJIILIIL(Aweme aweme, CollectAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ(aweme, true);
        if (messageLIZJ == null) {
            return;
        }
        int i = C0UKT.LIZ[action.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C1838840xqJ.LIZIZ.LIZ().LIZ(messageLIZJ);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C1838840xqJ.LIZIZ.LIZ().LJFF(messageLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJJI(String conversationId, String enterFrom) {
        String strLJJJJ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        } else {
            strLJJJJ = null;
        }
        C1836410xmO.LIZIZ.getClass();
        C1836410xmO.LIZIZ(null, conversationId, null, strLJJJJ, enterFrom, "group_qrcode", "qrcode_save_fail");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJIJI(SharePackage sharePackage, IMError iMError) {
        String identifier;
        String strLJJJJ;
        String checkMsg;
        CheckMsg checkMsg2;
        String identifier2;
        Integer numValueOf;
        String string;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Integer numValueOf2 = null;
        if (sharePackage != null) {
            identifier = sharePackage.getIdentifier();
        } else {
            identifier = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(identifier);
        String str = "";
        if (conversationLJII == null) {
            strLJJJJ = "";
        } else {
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        }
        if (iMError == null) {
            checkMsg = null;
        } else {
            try {
                checkMsg = iMError.getCheckMsg();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.img18", "osengrinv3", "java/lang/Exception", ProfileManager.VERSION);
                checkMsg2 = null;
            }
        }
        checkMsg2 = (CheckMsg) GsonUtil.LJ(CheckMsg.class, checkMsg);
        C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
        if (sharePackage != null) {
            identifier2 = sharePackage.getIdentifier();
            Bundle extras = sharePackage.getExtras();
            if (extras != null && (string = extras.getString("enter_from")) != null) {
                str = string;
            }
        } else {
            identifier2 = null;
        }
        if (iMError != null) {
            numValueOf = Integer.valueOf((int) iMError.getCheck());
        } else {
            numValueOf = null;
        }
        if (checkMsg2 != null) {
            numValueOf2 = Integer.valueOf(checkMsg2.getStatusCode());
        }
        c1836410xmO.getClass();
        C1836410xmO.LIZIZ(numValueOf, identifier2, numValueOf2, strLJJJJ, str, "private_message", "send_message_fail");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final GroupNumAction LJIJ(String conversationId, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return new GroupNumAction(conversationId, enterFrom, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJJJJI(Context context, String des, EmojiResourceSharePackage emojiResourceSharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(des, "des");
        C1839010xqa c1839010xqa = new C1839010xqa();
        c1839010xqa.LJIILL = 2;
        c1839010xqa.LIZ = 2;
        PasswordDetail passwordDetail = new PasswordDetail();
        passwordDetail.setDesc(des);
        c1839010xqa.LIZJ = passwordDetail;
        if (emojiResourceSharePackage != null) {
            c1839010xqa.LJIIJJI = CollectionsKt__CollectionsKt.mutableListOf(emojiResourceSharePackage);
        }
        C1838840xqJ.LIZIZ.LJI().LJI(context, c1839010xqa, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJJJJZ(Context context, ShareParams shareParams, List groupInfoStruct) {
        IExternalShareService shareService;
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intrinsics.checkNotNullParameter(groupInfoStruct, "groupInfoStruct");
        if (context == null) {
            return;
        }
        LiveSharePackage liveSharePackageLJII = LiveSharePackage.Companion.LJII(shareParams, context);
        ArrayList arrayList = new ArrayList();
        Iterator it = groupInfoStruct.iterator();
        while (it.hasNext()) {
            C1838850xqK c1838850xqK = (C1838850xqK) it.next();
            IMConversation iMConversation = new IMConversation();
            iMConversation.setConversationId(String.valueOf(c1838850xqK.LIZIZ));
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(c1838850xqK.LIZ));
            iMConversation.setConversationAvatar(urlModel);
            iMConversation.setConversationName(c1838850xqK.LIZJ);
            arrayList.add(iMConversation);
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (shareService = iIMService.getShareService()) != null) {
            shareService.LJJI(liveSharePackageLJII, arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJFF(List data, String str, com.ss.android.ugc.aweme.im.service.model.ShareParams shareParams, Function1 panelDestoryCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(panelDestoryCallback, "panelDestoryCallback");
        C1838840xqJ.LIZIZ.LJI().LJFF(data, str, shareParams, panelDestoryCallback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final void LJJIJIIJI(Context context, com.ss.android.ugc.aweme.im.service.model.ShareParams shareParams, CreateGroupParams createGroupParams, Function1<? super AbstractC1838200xpH, Unit> createResult) {
        String strLIZ;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intrinsics.checkNotNullParameter(createGroupParams, "createGroupParams");
        Intrinsics.checkNotNullParameter(createResult, "createResult");
        ActionChain actionChain = new ActionChain(new ALambdaS1021S0100000_36(context, 13));
        actionChain.LIZ(C1838840xqJ.LIZIZ.create().LJIILJJIL(actionChain, null, createGroupParams, null, null, new ALambdaS612S0200000_36((Function1) createResult, (Function1<? super AbstractC1838200xpH, Unit>) context, (Context) 10)));
        actionChain.LIZ(C1754270vdu.LJFF().LJJJJZ(actionChain, context, shareParams, 0L));
        ChatEnterParams chatEnterParams = new ChatEnterParams();
        chatEnterParams.setEnterChatWithFloatMode(true);
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        String str = chatEnterParams.getMobParams().get("enter_from");
        if (str == null || str.length() == 0) {
            Map<String, String> mobParams = chatEnterParams.getMobParams();
            SharePackage sharePackage = shareParams.c;
            if (sharePackage != null) {
                strLIZ = C1837340xnt.LIZ(sharePackage);
            } else {
                strLIZ = "message";
            }
            mobParams.put("enter_from", strLIZ);
        }
        String str2 = chatEnterParams.getMobParams().get("enter_method");
        if (str2 == null || str2.length() == 0) {
            Map<String, String> mobParams2 = chatEnterParams.getMobParams();
            SharePackage sharePackage2 = shareParams.c;
            if (sharePackage2 != null) {
                Bundle extras = sharePackage2.getExtras();
                if (extras == null || (string = extras.getString("enter_method")) == null) {
                    string = "";
                }
            } else {
                string = "create_group";
            }
            mobParams2.put("enter_method", string);
        }
        chatEnterParams.getMobParams().put("enter_chat_create_group_type", "100");
        actionChain.LIZ(iChatRoomServiceLIZIZ.LJLI(context, actionChain, chatEnterParams, null));
        actionChain.LIZIZ(null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eIR] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalGroupService
    public final C1087480eIR LJJIL(String conversationId, String str, String str2, String enterFrom, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C1094120eT9(conversationId, enterFrom, mobParams) { // from class: X.0eIR
            public final MobParams d;

            @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return R.drawable.im_group_qrcode_ic;
            }

            @Override // X.C1094120eT9, com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                String enterFrom2;
                String enterFrom3;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                super.execute(context, sharePackage);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("conversation_id", this.b);
                MobParams mobParams2 = this.d;
                if (mobParams2 != null) {
                    enterFrom2 = mobParams2.getEnterFrom();
                } else {
                    enterFrom2 = null;
                }
                if (!TextUtils.isEmpty(enterFrom2)) {
                    MobParams mobParams3 = this.d;
                    if (mobParams3 != null) {
                        enterFrom3 = mobParams3.getEnterFrom();
                    } else {
                        enterFrom3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom3);
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", "group_invite_panel");
                eventMapBuilderNewBuilder.appendParam("share_mode", 2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_group_inner_invite_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.group.NewGroupQrCodeAction", "com.ss.android.ugc.aweme.im.share.group.NewGroupQrCodeAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
                IMProxy.get().getShareService().LJJIIJZLJL(sharePackage, null, "qr_code");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(conversationId, enterFrom);
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                this.d = mobParams;
            }
        };
    }
}
