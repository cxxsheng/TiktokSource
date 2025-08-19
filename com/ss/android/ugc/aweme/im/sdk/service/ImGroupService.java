package com.ss.android.ugc.aweme.im.sdk.service;

import X.AbstractC1859050yMu;
import X.C1434105ce;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1749930vWu;
import X.C1750380vXd;
import X.C1750440vXj;
import X.C1754310vdy;
import X.C1831510xeU;
import X.C1837050xnQ;
import X.C1837060xnR;
import X.C1837460xo5;
import X.C1838230xpK;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C18BA;
import X.C18BB;
import X.C20433614qh;
import X.C490301oo;
import X.C970390bFa;
import X.InterfaceC1836980xnJ;
import Y.ACallableS21S0301000_34;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bd.im.model.share.MobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.creategroup.CreateNewGroupInputBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.live.LiveChatChannelGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.share.CreateGroupShareUtil;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SharePanelListResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.CreateGroupPanelParams;
import com.ss.android.ugc.aweme.im.service.CreateGroupPanelType;
import com.ss.android.ugc.aweme.im.service.CreateGroupPanelUIConfig;
import com.ss.android.ugc.aweme.im.service.experiment.MessageTabPerfKt;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public class ImGroupService implements IImGroupService {
    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJIII() {
        C1831510xeU.LIZJ(C1750380vXd.LIZ.getSharePanelList(false), new ApiObserver<SharePanelListResponse>() { // from class: X.0xpJ
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(SharePanelListResponse sharePanelListResponse) {
                SharePanelListResponse sharePanelListResponse2 = sharePanelListResponse;
                String strLJIIJJI = null;
                if (sharePanelListResponse2 != null && sharePanelListResponse2.LJJLIIIJLJLI() != null) {
                    C1754320vdz c1754320vdz = new C1754320vdz();
                    c1754320vdz.LIZ = sharePanelListResponse2.LJJLIIIJLJLI();
                    try {
                        strLJIIJJI = GsonUtil.LJIIJJI(c1754320vdz);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "salivpkfangrli", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog.e("saveLivePKFansGroupList", e.getMessage());
                    }
                    if (!TextUtils.isEmpty(strLJIIJJI)) {
                        C1754050vdY.LJ().LIZ.storeString("key_live_pk_share_list", strLJIIJJI);
                    }
                }
            }
        }, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LIZ(C1750440vXj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1838840xqJ.LIZIZ.LJI().LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final int LJII(Set<IMContact> set) {
        CreateGroupShareUtil.LIZ.getClass();
        return CreateGroupShareUtil.LJFF(set);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJIIZI(String str) {
        CreateGroupHelper.LIZ.getClass();
        CreateGroupHelper.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final String LIZJ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return ConversationExtKt.LJJJJ(C1723450uqC.LIZ().LJII(cid));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJIIIIZZ(AddGroupMemberParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(params.LJIIJJI, "unknown")) {
            params.LJII("IMService");
        }
        C1838840xqJ.LIZIZ.join().LJIIIIZZ(params);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJIIIZ(CreateGroupParams createGroupParams) {
        if (Intrinsics.areEqual(createGroupParams.getCallFrom(), "unknown")) {
            createGroupParams.setFrom("IMService");
        }
        C1754310vdy.LIZ.getClass();
        CreateGroupHelper.LIZ(createGroupParams);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final boolean LJIILL(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final String LJIJJ(String str) {
        ConversationCoreInfo coreInfo;
        String name;
        Conversation conversationLIZJ = C1838770xqC.LIZJ(str);
        if (conversationLIZJ != null && (coreInfo = conversationLIZJ.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
            return name;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final int LJJIIZ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        if (conversationLJII != null) {
            return conversationLJII.getMemberCount();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final boolean LJJJJLI(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return ConversationExtKt.LLILLL(C1723450uqC.LIZ().LJII(cid));
    }

    public static long LJJJJZI(Conversation conversation) {
        if (conversation != null && conversation.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation) && conversation.getCoreInfo() != null) {
            return conversation.getCoreInfo().getOwner();
        }
        return -1L;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJIILLIIL(Function1 function1) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C1723450uqC.LIZ().LJFF();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? LIZIZ = LiveChatChannelGroupHelper.LIZIZ((List) objectRef.element);
        objectRef2.element = LIZIZ;
        if (((ArrayList) LIZIZ).size() >= 3) {
            LiveChatChannelGroupHelper.LIZ((List) objectRef2.element, 3, function1);
            return;
        }
        if (MessageTabPerfKt.isMainThread()) {
            ImTask.callInBackground("LiveChatChannelGroupHelper_getLiveChatChannelGroupsList", new ACallableS21S0301000_34(objectRef, function1, objectRef2, 1));
            return;
        }
        C1723450uqC.LIZ().getClass();
        List<Conversation> groupListByCoreExt = C20433614qh.LJ().getGroupListByCoreExt("a:s_group_create_type", "17", CameraPositionSearchWaitTime.DEFAULT, 3);
        Intrinsics.checkNotNullExpressionValue(groupListByCoreExt, "getGroupListByCoreExt(...)");
        LiveChatChannelGroupHelper.LIZ(LiveChatChannelGroupHelper.LIZIZ(groupListByCoreExt), 3, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void openCreateGroupPanel(CreateGroupPanelParams params) {
        String hint;
        String positiveDes;
        String negativeDes;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ == CreateGroupPanelType.GROUP_NAME.getValue()) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (!(validTopActivity instanceof FragmentActivity)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("top activity is not FragmentActivity, ");
                sb.append(validTopActivity.getLocalClassName());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            C1434105ce c1434105ce = CreateNewGroupInputBottomSheetDialog.Companion;
            FragmentActivity fragmentActivity = (FragmentActivity) validTopActivity;
            String enterFrom = params.LIZLLL.getEnterFrom();
            String enterMethod = params.LIZLLL.getEnterMethod();
            CreateGroupPanelUIConfig createGroupPanelUIConfig = params.LIZIZ;
            String createSource = null;
            if (createGroupPanelUIConfig != null) {
                hint = createGroupPanelUIConfig.getHint();
            } else {
                hint = null;
            }
            CreateGroupPanelUIConfig createGroupPanelUIConfig2 = params.LIZIZ;
            if (createGroupPanelUIConfig2 != null) {
                positiveDes = createGroupPanelUIConfig2.getPositiveDes();
            } else {
                positiveDes = null;
            }
            CreateGroupPanelUIConfig createGroupPanelUIConfig3 = params.LIZIZ;
            if (createGroupPanelUIConfig3 != null) {
                negativeDes = createGroupPanelUIConfig3.getNegativeDes();
            } else {
                negativeDes = null;
            }
            CreateGroupParams createGroupParams = params.LJ;
            if (createGroupParams != null) {
                createSource = createGroupParams.getCreateSource();
            }
            boolean z = params.LJFF;
            HashMap<String, String> ext = params.LIZLLL.getExt();
            ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(params, 417);
            c1434105ce.getClass();
            C1434105ce.LIZ(fragmentActivity, enterFrom, enterMethod, hint, positiveDes, negativeDes, createSource, z, ext, aLambdaS920S0100000_36);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final Pair<Long, String> LJIIL(SessionInteract sessionInteract) {
        String str;
        Object next;
        String strLIZ;
        Long lValueOf;
        Map<String, String> ext;
        if (sessionInteract instanceof SingleSessionInteract) {
            return TuplesKt.to(Long.valueOf(((SingleSessionInteract) sessionInteract).LJIJJ().LJIJJ), null);
        }
        if (sessionInteract instanceof GroupSessionInteract) {
            IMSessionInteract iMSessionInteract = (IMSessionInteract) sessionInteract;
            Conversation conversationLJIJI = iMSessionInteract.LJIJI();
            Intrinsics.checkNotNullParameter(conversationLJIJI, "<this>");
            ConversationCoreInfo coreInfo = conversationLJIJI.getCoreInfo();
            if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
                str = ext.get("a:floating_bars");
            } else {
                str = null;
            }
            List list = (List) GsonUtil.LJIIIIZZ(str, new TypeToken<List<? extends C490301oo>>() { // from class: X.0xpD
            }.getType());
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C490301oo) next).LIZIZ() == 5) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C490301oo c490301oo = (C490301oo) next;
                if (c490301oo != null && (strLIZ = c490301oo.LIZ()) != null && (lValueOf = Long.valueOf(Long.parseLong(strLIZ))) != null) {
                    return TuplesKt.to(lValueOf, iMSessionInteract.LJIJI().getConversationId());
                }
            }
            return TuplesKt.to(Long.valueOf(LJJJJZI(iMSessionInteract.LJIJI())), null);
        }
        return TuplesKt.to(-1L, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final Pair<Long, String> LJJIJLIJ(AbstractC1859050yMu abstractC1859050yMu) {
        List listEmptyList;
        Object next;
        String strLJI;
        Long longOrNull;
        Map<String, String> ext;
        String str;
        String conversationId = null;
        if (abstractC1859050yMu instanceof ChatSession) {
            return TuplesKt.to(Long.valueOf(((ChatSession) abstractC1859050yMu).LJJZZIII()), null);
        }
        if (abstractC1859050yMu instanceof GroupSession) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((IMBaseSession) abstractC1859050yMu).v);
            if (conversationLJII != null) {
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                if (coreInfo == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:floating_bar_data")) == null || ((listEmptyList = (List) GsonUtil.LJIIIIZZ(str, new TypeToken<List<? extends GeneralFloatingBarExtModel>>() { // from class: X.0Kln
                }.getType())) == null && (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null)) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator it = listEmptyList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((GeneralFloatingBarExtModel) next).LIZJ() == 5) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                GeneralFloatingBarExtModel generalFloatingBarExtModel = (GeneralFloatingBarExtModel) next;
                if (generalFloatingBarExtModel != null && (strLJI = generalFloatingBarExtModel.LJI()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJI)) != null) {
                    if (conversationLJII != null) {
                        conversationId = conversationLJII.getConversationId();
                    }
                    return TuplesKt.to(longOrNull, conversationId);
                }
            }
            return TuplesKt.to(Long.valueOf(LJJJJZI(conversationLJII)), null);
        }
        return TuplesKt.to(-1L, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJI(String str, String str2) {
        C1838230xpK.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJIIJJI(Bundle bundle, String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        C1838840xqJ.LIZIZ.join().LJIILJJIL(bundle, password);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final IMMember LJJ(long j, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        return GroupMemberManager.LJI(j, conversationId, "ImGroupService-getGroupMember");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJJJIZL(SimpleDraweeView avatarView, IMContact iMContact) {
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        C1749930vWu.LJII(avatarView, iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LIZLLL(long j, String str, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1723450uqC.LIZ().LJIIJJI(j, new IRequestListener<Conversation>() { // from class: X.0FET
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                callback.invoke(Boolean.FALSE);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                boolean z;
                Conversation conversation2 = conversation;
                if (conversation2 == null) {
                    callback.invoke(Boolean.FALSE);
                    return;
                }
                Function1<Boolean, Unit> function1 = callback;
                if (conversation2.isMember() && conversation2.getCoreInfo() != null) {
                    z = true;
                } else {
                    z = false;
                }
                function1.invoke(Boolean.valueOf(z));
            }
        }, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJ(Context context, String message, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1838840xqJ.LIZIZ.join().LJ(context, message, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJIIZILJ(String conversationId, String enterFrom, String platform) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(platform, "platform");
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJII(conversationId, enterFrom, platform);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJJJJL(int i, String conversationId, List uidList, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C1838840xqJ.LIZIZ.join().LJIIIZ(conversationId, uidList, z, i, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final GroupManagerContainerFragment LJJIJIL(String str, String str2, C18BA c18ba, C18BB c18bb) {
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f113be9, 0, 12);
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", str);
        bundle.putString("enter_from", str2);
        bundle.putBoolean("live_half_screen", true);
        GroupManagerContainerFragment groupManagerContainerFragment = new GroupManagerContainerFragment();
        groupManagerContainerFragment.setArguments(bundle);
        groupManagerContainerFragment.setCallback(c18ba);
        groupManagerContainerFragment.setLeftClickCallback(c18bb);
        return groupManagerContainerFragment;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJJJJ(final int i, final Context context, final MobParams mobParams, final String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C970390bFa.LIZ(conversationId);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ImGroupService_showGroupInviteDialog");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0xpQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
                Context context2 = context;
                C1839000xqZ c1839000xqZ = new C1839000xqZ(i, conversationId);
                Pair[] pairArr = new Pair[2];
                String enterFrom = mobParams.getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = "group_invite_panel";
                }
                pairArr[0] = TuplesKt.to("enter_from", enterFrom);
                String enterMethod = mobParams.getEnterMethod();
                if (enterMethod == null) {
                    enterMethod = "";
                }
                pairArr[1] = TuplesKt.to("enter_method", enterMethod);
                c1839000xqZ.LJIIL = MapsKt__MapsKt.mapOf(pairArr);
                interfaceC1838920xqRLJI.LJI(context2, c1839000xqZ.LIZ(), null, null);
            }
        }, 300L);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJJIL(Context context, String enterFrom, boolean z, float f, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intent intent = new Intent();
        intent.setClass(context, SelfFansGroupActivity.class);
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("need_float_mode", z ? 1 : 0);
        intent.putExtra("panel_height_bias", f);
        intent.putExtra("restore_edit_info_in_live_room", z2 ? 1 : 0);
        intent.putExtra("dark_mode", 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJJJL(Context context, int i, String str, Map<String, String> map, Bundle bundle, Consumer<Boolean> consumer) {
        C1838840xqJ.LIZIZ.join().LIZJ(context, i, str, map, bundle, consumer);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImGroupService
    public final void LJJIJIIJIL(Context context, String str, int i, Map<String, String> map, Map<String, String> map2, String str2, String str3, Function1<? super Boolean, Unit> function1) {
        String str4;
        C1837060xnR c1837060xnR = new C1837060xnR();
        C1837050xnQ c1837050xnQ = c1837060xnR.LIZ;
        c1837050xnQ.LIZJ = -1;
        FragmentManager supportFragmentManager = null;
        c1837050xnQ.LIZLLL = null;
        c1837050xnQ.LJFF = null;
        c1837050xnQ.LIZ = str;
        c1837050xnQ.LJIILIIL = i;
        c1837050xnQ.LJIILJJIL = map;
        c1837050xnQ.LJIILL = map2;
        c1837050xnQ.LJIILLIIL = function1;
        c1837050xnQ.LJJJ = str2;
        c1837050xnQ.LJJIZ = str3;
        if (map2 != null) {
            str4 = map2.get("video_id");
        } else {
            str4 = null;
        }
        C1837050xnQ c1837050xnQ2 = c1837060xnR.LIZ;
        c1837050xnQ2.LJJJJ = str4;
        c1837050xnQ2.LJJI = 19;
        InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
        FragmentActivity fragmentActivityLIZIZ = C1837460xo5.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
        }
        interfaceC1836980xnJJoin.LJIILIIL(supportFragmentManager, c1837050xnQ2);
    }
}
