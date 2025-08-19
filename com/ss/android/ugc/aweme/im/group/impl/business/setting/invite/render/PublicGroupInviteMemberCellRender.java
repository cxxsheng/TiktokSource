package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render;

import X.C08U0;
import X.C0FDM;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.C390840FDz;
import X.C393350FNq;
import X.C817760Vvn;
import X.InterfaceC1709990uUU;
import X.InterfaceC1836980xnJ;
import X.InterfaceC375700EhR;
import X.InterfaceC375940Ehp;
import X.InterfaceC390670FDi;
import X.InterfaceC390770FDs;
import X.InterfaceC390790FDu;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.contactpicker.ActionButtonState;
import com.ss.android.ugc.aweme.im.group.api.exp.ABShowInvitePanelAfterCreatePublicGroupExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupInviteStateSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender$addMemberAndSendInviteCard$1;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender$inviteContact$1;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class PublicGroupInviteMemberCellRender implements C0FDM, InterfaceC375940Ehp {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final String LIZ;
    public final CoroutineScope LIZIZ;
    public final MutableStateFlow<Pair<String, ActionButtonState>> LIZJ;
    public final Set<String> LIZLLL;
    public final Set<String> LJ;
    public final Set<Long> LJFF;
    public String LJI;
    public final C393350FNq LJII;
    public final C390840FDz LJIIIIZZ;

    @Override // X.C0FDM
    public final InterfaceC390670FDi LIZIZ() {
        return null;
    }

    @Override // X.C0FDM
    public final InterfaceC375700EhR LIZJ() {
        return null;
    }

    @Override // X.C0FDM
    public final C08U0 LJ() {
        return null;
    }

    @Override // X.C0FDM
    public final InterfaceC390770FDs LIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0FDM
    public final InterfaceC390790FDu LIZLLL() {
        return this.LJII;
    }

    @Override // X.C0FDM
    public final void release() {
        CoroutineScopeKt.cancel$default(this.LIZIZ, null, 1, null);
    }

    @Override // X.InterfaceC375940Ehp
    public final void LJFF(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIIL(this.LIZ, new ALambdaS481S0200000_8(this, (PublicGroupInviteMemberCellRender) callback, (Function0<Unit>) 64));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0FNq] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0FDz] */
    public PublicGroupInviteMemberCellRender(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.LIZJ = StateFlowKt.MutableStateFlow(null);
        this.LIZLLL = new LinkedHashSet();
        this.LJ = new LinkedHashSet();
        this.LJFF = new LinkedHashSet();
        Intrinsics.checkNotNullExpressionValue(C817760Vvn.LJFF(R.string.__res_0x7f114698), "getString(...)");
        C817760Vvn.LJFF(R.string.__res_0x7f1146a0);
        this.LJII = new InterfaceC390790FDu() { // from class: X.0FNq
            @Override // X.InterfaceC390790FDu
            public final void LIZIZ(IMContact contact, LinearLayout tagContainer) {
                Intrinsics.checkNotNullParameter(contact, "contact");
                Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
            }

            @Override // X.InterfaceC390790FDu
            public final void LIZ(ViewGroup viewGroup, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            }

            @Override // X.InterfaceC390790FDu
            public final void LIZJ(IMContact contact, LinearLayout tagContainer) {
                List<C0FED> tagInfoNew;
                int iDp2px;
                Intrinsics.checkNotNullParameter(contact, "contact");
                Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(tagContainer);
                if ((contact instanceof RecommendFans.IMUserWithTag) && (tagInfoNew = ((RecommendFans.IMUserWithTag) contact).getTagInfoNew()) != null) {
                    int i = 0;
                    for (Object obj : tagInfoNew) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0FED c0fed = (C0FED) obj;
                        TextView textView = new TextView(new ContextThemeWrapper(tagContainer.getContext(), R.style.__res_0x7f1208ae));
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                        if (i == 0) {
                            iDp2px = 0;
                        } else {
                            iDp2px = (int) DuxUnitExtensionKt.dp2px(4.0f);
                        }
                        marginLayoutParams.setMarginStart(iDp2px);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
                        String strLIZ = c0fed.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        textView.setText(strLIZ);
                        tagContainer.addView(textView);
                        i = i2;
                    }
                }
            }
        };
        this.LJIIIIZZ = new InterfaceC390770FDs() { // from class: X.0FDz
            @Override // X.InterfaceC390770FDs
            public final MutableStateFlow LIZIZ() {
                return this.LIZ.LIZJ;
            }

            @Override // X.InterfaceC390770FDs
            public final C390750FDq LIZJ(IMContact contact) {
                Intrinsics.checkNotNullParameter(contact, "contact");
                if (this.LIZ.LIZLLL.contains(contact.getSingleId())) {
                    return new C390750FDq(ActionButtonState.DISABLE, null);
                }
                if (this.LIZ.LJ.contains(contact.getSingleId())) {
                    return new C390750FDq(ActionButtonState.REQUESTING, null);
                }
                if (this.LIZ.LJFF.contains(Long.valueOf(C522410KUa.LJ(contact.getSingleId())))) {
                    ActionButtonState actionButtonState = ActionButtonState.CUSTOM;
                    this.LIZ.getClass();
                    String alreadyInGroup = ImGroupInviteStateSetting.LIZ().getAlreadyInGroup();
                    if (alreadyInGroup == null) {
                        alreadyInGroup = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b3c);
                        Intrinsics.checkNotNullExpressionValue(alreadyInGroup, "getString(...)");
                    }
                    return new C390750FDq(actionButtonState, new C390740FDp(alreadyInGroup, false, R.color.__res_0x7f060198, R.drawable.im_bg_always_transparent));
                }
                return new C390750FDq(ActionButtonState.ENABLE, null);
            }

            @Override // X.InterfaceC390770FDs
            public final String LIZLLL(IMContact contact, ActionButtonState state) {
                int i;
                int i2;
                Intrinsics.checkNotNullParameter(contact, "contact");
                Intrinsics.checkNotNullParameter(state, "state");
                if (C390780FDt.LIZ[state.ordinal()] == 1) {
                    this.LIZ.getClass();
                    if (ABShowInvitePanelAfterCreatePublicGroupExp.LIZ()) {
                        i2 = R.string.__res_0x7f11434e;
                    } else {
                        i2 = R.string.__res_0x7f114698;
                    }
                    String strLJFF = C817760Vvn.LJFF(i2);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }
                this.LIZ.getClass();
                if (ABShowInvitePanelAfterCreatePublicGroupExp.LIZ()) {
                    i = R.string.__res_0x7f11425b;
                } else {
                    i = R.string.__res_0x7f1146a0;
                }
                String strLJFF2 = C817760Vvn.LJFF(i);
                Intrinsics.checkNotNullExpressionValue(strLJFF2, "access$getInvitedText(...)");
                return strLJFF2;
            }

            @Override // X.InterfaceC390770FDs
            public final void LIZ(View view, final IMContact contact) {
                int memberCount;
                Member member;
                Intrinsics.checkNotNullParameter(contact, "contact");
                Intrinsics.checkNotNullParameter(view, "view");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.LIZ);
                if (conversationLJII != null) {
                    memberCount = conversationLJII.getMemberCount();
                } else {
                    memberCount = 0;
                }
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                c0ff8.LIZ.LJ = "PublicGroupInviteMemberCellRender-cellButtonProvider";
                c0ff8.LIZ.LIZ = contact.getUidS();
                String secUid = contact.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZIZ = secUid;
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                if (ABShowInvitePanelAfterCreatePublicGroupExp.LIZ()) {
                    if (conversationLJII != null) {
                        member = conversationLJII.getMember();
                    } else {
                        member = null;
                    }
                    if (C1711230uWU.LIZJ(member) && (contact instanceof IMUser) && memberCount < 50) {
                        if (iMUserLJJ == null) {
                            iMUserLJJ = (IMUser) contact;
                        }
                        if (C0FEC.LIZ(iMUserLJJ) == 0) {
                            final PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender = this.LIZ;
                            final Context context = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            final String str = this.LIZ.LIZ;
                            publicGroupInviteMemberCellRender.getClass();
                            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(str);
                            if (conversationLJII2 != null && conversationLJII2.getMemberCount() >= ConversationExtKt.LJJJJIZL(conversationLJII2)) {
                                C1745020vOz.LJII(context, R.string.__res_0x7f114151, 0, 12);
                                return;
                            }
                            if (publicGroupInviteMemberCellRender.LJ.contains(contact.getSingleId())) {
                                return;
                            }
                            Set<String> set = publicGroupInviteMemberCellRender.LJ;
                            String singleId = contact.getSingleId();
                            Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
                            set.add(singleId);
                            BuildersKt__Builders_commonKt.launch$default(publicGroupInviteMemberCellRender.LIZIZ, null, null, new PublicGroupInviteMemberCellRender$addMemberAndSendInviteCard$1(publicGroupInviteMemberCellRender, contact, null), 3, null);
                            publicGroupInviteMemberCellRender.LJI(contact, str);
                            C398470Fd4.LIZIZ(context, str, new Runnable() { // from class: X.0FaE
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                                    AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(str);
                                    final IMContact iMContact = contact;
                                    final Context context2 = context;
                                    final String str2 = str;
                                    final PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender2 = publicGroupInviteMemberCellRender;
                                    addGroupMemberParams.LIZ(C1836420xmP.LIZ(6, C568800MCl.LIZLLL(), null));
                                    addGroupMemberParams.LIZIZ(Long.valueOf(IMExtKt.LJIJ(iMContact.getUidS())));
                                    addGroupMemberParams.LJIILJJIL = new AbstractC396900FaX() { // from class: X.0Fa7
                                        @Override // X.AbstractC396900FaX
                                        public final void LIZJ() {
                                            EventBusWrapper.post(new C1830460xcn(RefreshFrom.ADD_MEMBER.getValue(), str2, null));
                                            publicGroupInviteMemberCellRender2.LJII(iMContact, true, true);
                                        }

                                        @Override // X.AbstractC396900FaX
                                        public final void LIZ(boolean z) {
                                            publicGroupInviteMemberCellRender2.LJII(iMContact, z, false);
                                        }

                                        @Override // X.AbstractC396900FaX
                                        public final void LIZIZ(IMError iMError) {
                                            String strLJFF;
                                            Integer statusCode;
                                            String uid;
                                            IMUser iMUser;
                                            CheckMsgInfo checkMsgInfoLIZ = null;
                                            if (iMError != null) {
                                                checkMsgInfoLIZ = C1835800xlP.LIZ(iMError);
                                            }
                                            Context context3 = context2;
                                            if (checkMsgInfoLIZ == null || (strLJFF = checkMsgInfoLIZ.getStatusMsg()) == null) {
                                                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11412d);
                                            }
                                            C1745020vOz.LJIIIIZZ(context3, strLJFF, 0, 12);
                                            if (checkMsgInfoLIZ != null && (statusCode = checkMsgInfoLIZ.getStatusCode()) != null && statusCode.intValue() == 7510) {
                                                InterfaceC1836980xnJ interfaceC1836980xnJJoin2 = C1838840xqJ.LIZIZ.join();
                                                String str3 = str2;
                                                IMContact iMContact2 = iMContact;
                                                if (!(iMContact2 instanceof IMUser) || (iMUser = (IMUser) iMContact2) == null || (uid = iMUser.getUid()) == null) {
                                                    uid = "";
                                                }
                                                interfaceC1836980xnJJoin2.LJIIIZ(str3, CollectionsKt__CollectionsJVMKt.listOf(uid), false, 0, null, null);
                                                PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender3 = publicGroupInviteMemberCellRender2;
                                                Context context4 = context2;
                                                IMContact iMContact3 = iMContact;
                                                publicGroupInviteMemberCellRender3.getClass();
                                                PublicGroupInviteMemberCellRender.LJIIIIZZ(context4, iMContact3);
                                            }
                                            publicGroupInviteMemberCellRender2.LJII(iMContact, false, false);
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(null);
                                        }
                                    };
                                    interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
                                }
                            });
                            return;
                        }
                    }
                }
                final PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender2 = this.LIZ;
                final Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                final String str2 = this.LIZ.LIZ;
                if (publicGroupInviteMemberCellRender2.LJ.contains(contact.getSingleId())) {
                    return;
                }
                Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(str2);
                if (conversationLJII3 != null && conversationLJII3.getMemberCount() >= ConversationExtKt.LJJJJIZL(conversationLJII3)) {
                    C1745020vOz.LJII(context2, R.string.__res_0x7f114151, 0, 12);
                    return;
                }
                publicGroupInviteMemberCellRender2.LJI(contact, str2);
                Set<String> set2 = publicGroupInviteMemberCellRender2.LJ;
                String singleId2 = contact.getSingleId();
                Intrinsics.checkNotNullExpressionValue(singleId2, "getSingleId(...)");
                set2.add(singleId2);
                BuildersKt__Builders_commonKt.launch$default(publicGroupInviteMemberCellRender2.LIZIZ, null, null, new PublicGroupInviteMemberCellRender$inviteContact$1(publicGroupInviteMemberCellRender2, contact, null), 3, null);
                C398470Fd4.LIZIZ(context2, str2, new Runnable() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender$inviteContact$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String uid;
                        IMUser iMUser;
                        IMContact iMContact = contact;
                        if (!(iMContact instanceof IMUser) || (iMUser = (IMUser) iMContact) == null || (uid = iMUser.getUid()) == null) {
                            uid = "";
                        }
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(uid);
                        InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                        String str3 = str2;
                        final PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender3 = publicGroupInviteMemberCellRender2;
                        final IMContact iMContact2 = contact;
                        final Context context3 = context2;
                        interfaceC1836980xnJJoin.LJIIIZ(str3, listListOf, false, 0, null, new InterfaceC1709990uUU() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.render.PublicGroupInviteMemberCellRender$inviteContact$2.1
                            @Override // X.InterfaceC1754480veF
                            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                            }

                            @Override // X.InterfaceC1754480veF
                            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final void LIZ(Conversation conversation, Message message) {
                                publicGroupInviteMemberCellRender3.LJ.remove(iMContact2.getSingleId());
                                Set<String> set3 = publicGroupInviteMemberCellRender3.LIZLLL;
                                String singleId3 = iMContact2.getSingleId();
                                Intrinsics.checkNotNullExpressionValue(singleId3, "getSingleId(...)");
                                set3.add(singleId3);
                                PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender4 = publicGroupInviteMemberCellRender3;
                                BuildersKt__Builders_commonKt.launch$default(publicGroupInviteMemberCellRender4.LIZIZ, null, null, new PublicGroupInviteMemberCellRender$inviteContact$2$1$onSendSuccess$1(publicGroupInviteMemberCellRender4, iMContact2, null), 3, null);
                            }

                            @Override // X.InterfaceC1709990uUU
                            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                                String string;
                                IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
                                if (iMError == null || (string = iMError.toString()) == null) {
                                    string = "onSendFailed";
                                }
                                IMLog2.LIZJ(iMModuleTag, string);
                                C1745020vOz.LJII(context3, R.string.__res_0x7f11412d, 0, 12);
                                publicGroupInviteMemberCellRender3.LJ.remove(iMContact2.getSingleId());
                                PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender4 = publicGroupInviteMemberCellRender3;
                                BuildersKt__Builders_commonKt.launch$default(publicGroupInviteMemberCellRender4.LIZIZ, null, null, new PublicGroupInviteMemberCellRender$inviteContact$2$1$onSendFailed$1(publicGroupInviteMemberCellRender4, iMContact2, null), 3, null);
                            }
                        });
                        PublicGroupInviteMemberCellRender publicGroupInviteMemberCellRender4 = publicGroupInviteMemberCellRender2;
                        Context context4 = context2;
                        IMContact iMContact3 = contact;
                        publicGroupInviteMemberCellRender4.getClass();
                        PublicGroupInviteMemberCellRender.LJIIIIZZ(context4, iMContact3);
                    }
                });
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(Context context, IMContact iMContact) {
        String str;
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "chat_setting");
        bundle.putString("enter_method", "click_invite_group_member_snack_bar");
        bundle.putString("postscript_type", "invite_group_member");
        IImShareService shareService = IMInternalProxy.get().getShareService();
        List<? extends IMContact> listListOf = CollectionsKt__CollectionsJVMKt.listOf(iMContact);
        View view = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        String snackBarContent = ImGroupInviteStateSetting.LIZ().getSnackBarContent();
        if (snackBarContent == null) {
            snackBarContent = "";
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(snackBarContent)) {
            str = "";
        } else {
            str = String.format(snackBarContent, Arrays.copyOf(new Object[]{IMSecurityUtils.LIZ(iMContact)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        String snackBarRightText = ImGroupInviteStateSetting.LIZ().getSnackBarRightText();
        if (snackBarRightText == null) {
            snackBarRightText = "";
        }
        shareService.LJJLJ(context, listListOf, new FloatingTipsParams(view, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, str, snackBarRightText, objArr == true ? 1 : 0, 39), bundle, null);
    }

    public final void LJI(IMContact iMContact, String str) {
        Map<String, String> ext;
        String str2;
        Map<String, String> ext2;
        String str3;
        IMUser iMUser;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        String uid = null;
        if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null) {
            uid = iMUser.getUid();
        }
        String str4 = "";
        if (uid == null) {
            uid = "";
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(uid);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (conversationLJII != null) {
            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
            if (coreInfo != null && (ext2 = coreInfo.getExt()) != null && (str3 = ext2.get("a:s_group_category")) != null) {
                linkedHashMap.put("group_category", str3);
            }
            ConversationCoreInfo coreInfo2 = conversationLJII.getCoreInfo();
            if (coreInfo2 != null && (ext = coreInfo2.getExt()) != null && (str2 = ext.get("a:s_group_type")) != null) {
                linkedHashMap.put("group_create_type_new", str2);
            }
        }
        linkedHashMap.put("invite_user_id", CollectionsKt___CollectionsKt.joinToString$default(listListOf, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        new C1854550yFe();
        String str5 = this.LJI;
        if (str5 != null) {
            str4 = str5;
        }
        C1854550yFe.LJJIJL(1, str, "chat_setting", str4, "chat", linkedHashMap, ConversationExtKt.LLILL(conversationLJII));
    }

    public final void LJII(IMContact iMContact, boolean z, boolean z2) {
        this.LJ.remove(iMContact.getSingleId());
        if (z) {
            Set<String> set = this.LIZLLL;
            String singleId = iMContact.getSingleId();
            Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
            set.add(singleId);
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new PublicGroupInviteMemberCellRender$setUserCellHasInvited$1(this, iMContact, z2, z, null), 3, null);
    }
}
