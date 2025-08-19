package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import X.C0FEA;
import X.C0FQE;
import X.C0FS3;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1754270vdu;
import X.C1836420xmP;
import X.C1836610xmi;
import X.C1836970xnI;
import X.C1837050xnQ;
import X.C1838840xqJ;
import X.C559630LqQ;
import X.C568800MCl;
import X.C579050Mge;
import X.InterfaceC1709990uUU;
import X.InterfaceC1836980xnJ;
import Y.ACallableS21S1100000_36;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bd.im.model.group.join.GroupInviteCardMsgSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.CommandEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.ConfirmEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.EnterpriseEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.router.GroupJoinDialogActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAddedAiDoubleActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.PageType;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSupportLongPressShareGroupInviteCardSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CreatorBatchManagementInviteFansContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SerializableMap;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class JoinServiceImpl implements InterfaceC1836980xnJ {
    public static final JoinServiceImpl LIZ = new JoinServiceImpl();

    @Override // X.InterfaceC1836980xnJ
    public final GroupInviteContent LJIIJJI(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C579050Mge.LIZ.getClass();
        return C579050Mge.LIZ(10, conversationId);
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LIZ(C1836970xnI showImEnterGroupDialogParams) {
        Intrinsics.checkNotNullParameter(showImEnterGroupDialogParams, "showImEnterGroupDialogParams");
        Context context = showImEnterGroupDialogParams.LIZ;
        if (context != null) {
            Intent intent = new Intent(showImEnterGroupDialogParams.LIZ, (Class<?>) GroupJoinDialogActivity.class);
            intent.putExtra("show_dialog_type", 1);
            intent.putExtra("secret_type", showImEnterGroupDialogParams.LIZIZ);
            intent.putExtra("ticket", showImEnterGroupDialogParams.LIZJ);
            intent.putExtra("source_type", showImEnterGroupDialogParams.LIZLLL);
            intent.putExtra("enter_from", showImEnterGroupDialogParams.LJ);
            intent.putExtra("token_type", showImEnterGroupDialogParams.LJFF);
            intent.putExtra("sec_uid", showImEnterGroupDialogParams.LJI);
            intent.putExtra("inflow_type", showImEnterGroupDialogParams.LJII);
            intent.putExtra("group_apply_enter_from", showImEnterGroupDialogParams.LJIIIZ);
            intent.putExtra("group_apply_enter_method", showImEnterGroupDialogParams.LJIIIIZZ);
            Map<String, String> map = showImEnterGroupDialogParams.LJIIJ;
            if (map != null) {
                SerializableMap serializableMap = new SerializableMap();
                serializableMap.setMap(map);
                intent.putExtra("group_apply_mob_param", serializableMap);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // X.InterfaceC1836980xnJ
    public final GroupInviteContent LJIIL(SharePackage sharePackage) {
        Bundle extras;
        C579050Mge.LIZ.getClass();
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            GroupInviteCardInfo groupInviteCardInfo = new GroupInviteCardInfo();
            groupInviteCardInfo.setGroupIcon((UrlModel) extras.getSerializable("group_name"));
            groupInviteCardInfo.setGroupName(extras.getString("group_name"));
            groupInviteCardInfo.setFromUserId(extras.getString("from_user_id"));
            groupInviteCardInfo.setFromUserSecId(extras.getString("from_sec_uid"));
            groupInviteCardInfo.setConversationId(extras.getString("group_id"));
            groupInviteCardInfo.setConversationShortId(extras.getString("conversation_short_id"));
            groupInviteCardInfo.setGroupCreateType(extras.getString("group_create_type"));
            groupInviteCardInfo.setTicket(extras.getString("ticket"));
            groupInviteCardInfo.setCardType(Integer.valueOf(extras.getInt("card_type")));
            groupInviteCardInfo.setSource(Integer.valueOf(GroupInviteCardMsgSource.FORWARD.getValue()));
            return GroupInviteContent.Companion.obtain(groupInviteCardInfo);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0FaW] */
    @Override // X.InterfaceC1836980xnJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(final com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams r17) {
        /*
            r16 = this;
            java.lang.String r0 = "params"
            r8 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = r8.LIZ
            r3 = 1
            if (r0 == 0) goto Lf7
            int r0 = r0.length()
            if (r0 == 0) goto Lf7
            java.lang.String r0 = r8.LJIIIIZZ
            if (r0 == 0) goto L56
            int r0 = r0.length()
            if (r0 <= 0) goto L56
            java.lang.String r6 = r8.LJIIIIZZ
            java.lang.String r5 = r8.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r1 = r8.LJIIIZ
            java.util.Map r4 = r8.LJ()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r0 = "to_conversation_id"
            r2.put(r0, r5)
            if (r6 != 0) goto L37
            java.lang.String r6 = ""
        L37:
            java.lang.String r0 = "enter_from"
            r2.put(r0, r6)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L47
            java.lang.String r0 = "group_type"
            r2.put(r0, r1)
        L47:
            java.lang.String r1 = "button_type"
            java.lang.String r0 = "join"
            r2.put(r1, r0)
            r2.putAll(r4)
            java.lang.String r0 = "im_apply_for_group"
            X.C1866710yZG.LJFF(r0, r2)
        L56:
            java.lang.String r9 = r8.LIZ
            if (r9 != 0) goto L5c
            java.lang.String r9 = "0"
        L5c:
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r9)
            if (r0 == 0) goto La3
            long r11 = r0.longValue()
        L66:
            long r6 = java.lang.System.currentTimeMillis()
            java.util.List r0 = r8.LJFF()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            r2 = 10
            if (r0 != r3) goto La6
            java.util.List r1 = r8.LJFF()
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r2)
            r4.<init>(r0)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r3 = r1.iterator()
        L8b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r3.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.add(r0)
            goto L8b
        La3:
            r11 = 0
            goto L66
        La6:
            r10 = 0
            goto Lb3
        La8:
            java.lang.String r0 = X.C0FQE.LIZ()
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto La6
            r10 = 1
        Lb3:
            com.bytedance.ies.im.core.client.ConversationModelImpl r4 = X.C1754620veT.LIZ(r9)
            java.util.List r1 = r8.LJFF()
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r2)
            r3.<init>(r0)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r2 = r1.iterator()
        Lca:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r0 = r2.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.add(r0)
            goto Lca
        Le2:
            java.util.Map r14 = r8.LJ()
            X.0FaW r5 = new X.0FaW
            r5.<init>()
            java.util.List r13 = X.C1748690vUu.LJI(r3)
            com.bytedance.im.core.model.IConversationModel r10 = r4.LJIJJ()
            r15 = r5
            r10.d2(r11, r13, r14, r15)
        Lf7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.service.sub.JoinServiceImpl.LJIIIIZZ(com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams):void");
    }

    @Override // X.InterfaceC1836980xnJ
    public final CommandEnterGroupDialog LJII(FragmentManager fragmentManager, C1837050xnQ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (fragmentManager == null) {
            return null;
        }
        CommandEnterGroupDialog.Companion.getClass();
        CommandEnterGroupDialog commandEnterGroupDialog = new CommandEnterGroupDialog();
        commandEnterGroupDialog.showDialog(fragmentManager, "CommandEnterGroupDialog", param);
        return commandEnterGroupDialog;
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJIILIIL(FragmentManager fragmentManager, C1837050xnQ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        EnterpriseEnterGroupDialog.Companion.getClass();
        EnterpriseEnterGroupDialog enterpriseEnterGroupDialog = new EnterpriseEnterGroupDialog();
        if (fragmentManager != null) {
            enterpriseEnterGroupDialog.showDialog(fragmentManager, "EnterpriseEnterGroupDialog", param);
        }
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJIILJJIL(Bundle bundle, String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        Task.call(new ACallableS21S1100000_36(bundle, password, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJIILLIIL(FragmentManager fragmentManager, C1837050xnQ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (fragmentManager != null) {
            ConfirmEnterGroupDialog.Companion.getClass();
            new ConfirmEnterGroupDialog().showDialog(fragmentManager, "ConfirmEnterGroupDialog", param);
        }
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJI(FragmentManager fragmentManager, C1836610xmi p) {
        Intrinsics.checkNotNullParameter(p, "p");
        GroupEntryLimitUnReachBottomDialog.Companion.getClass();
        if (fragmentManager != null && fragmentManager.findFragmentByTag("dm_like_bottom") == null) {
            try {
                GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog = new GroupEntryLimitUnReachBottomDialog();
                groupEntryLimitUnReachBottomDialog.initParams(p);
                groupEntryLimitUnReachBottomDialog.show(fragmentManager, "JoinGroupUnReachBottomDialog");
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.di.gro31", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                IMLog.e(e);
            }
        }
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJ(Context context, String message, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(message);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11433b, new ALambdaS938S0100000_1(callback, (Function1<? super Integer, Unit>) 19));
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new ALambdaS938S0100000_1(callback, (Function1<? super Integer, Unit>) 20));
        duxAlertDialogBuilder.show();
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJIIJ(Context context, String conversationId, HashMap map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(context, "context");
        EnterAiDoubleListPageParams enterAiDoubleListPageParams = new EnterAiDoubleListPageParams(conversationId, PageType.MANAGE, map);
        Intent intent = new Intent(context, (Class<?>) GroupAddedAiDoubleActivity.class);
        intent.putExtra("enterParams", enterAiDoubleListPageParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJFF(List uidList, int i, int i2) throws NumberFormatException {
        String str;
        long j;
        String uid;
        UrlModel avatarThumb;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C579050Mge.LIZ.getClass();
        CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent = new CreatorBatchManagementInviteFansContent();
        creatorBatchManagementInviteFansContent.setType(9900);
        creatorBatchManagementInviteFansContent.setGroupCount(i);
        creatorBatchManagementInviteFansContent.setGroupMemberCount(i2);
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null && (avatarThumb = userLIZIZ.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null) {
            str = urlList.get(0);
        } else {
            str = null;
        }
        creatorBatchManagementInviteFansContent.setUserAvatar(str);
        creatorBatchManagementInviteFansContent.setTitle(C0FEA.LIZ(R.string.__res_0x7f113e2a));
        User userLIZIZ2 = C0FQE.LIZIZ();
        if (userLIZIZ2 != null && (uid = userLIZIZ2.getUid()) != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        creatorBatchManagementInviteFansContent.setUserId(j);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("a:is_im_batch", ProfileManager.VERSION);
        Iterator it = uidList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZJ(str2);
            c1743650vMmLIZIZ.LJIIJ(creatorBatchManagementInviteFansContent);
            c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap;
            c1743650vMmLIZIZ.LJII();
        }
    }

    @Override // X.InterfaceC1836980xnJ
    public final boolean LIZIZ(String conversationId, final List<String> uidList, Integer num, final Function3<? super List<String>, ? super List<String>, ? super IMError, Unit> function3) {
        GroupInviteCardInfo groupInviteCardInfo;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C579050Mge.LIZ.getClass();
        GroupInviteContent groupInviteContentLIZ = C579050Mge.LIZ(0, conversationId);
        if (groupInviteContentLIZ == null) {
            return false;
        }
        GroupInviteCardInfo groupInviteCardInfo2 = groupInviteContentLIZ.getGroupInviteCardInfo();
        if (groupInviteCardInfo2 != null) {
            groupInviteCardInfo2.setScene(1);
        }
        GroupInviteCardInfo groupInviteCardInfo3 = groupInviteContentLIZ.getGroupInviteCardInfo();
        if (groupInviteCardInfo3 != null && Intrinsics.areEqual(groupInviteCardInfo3.isInterestGroup(), Boolean.TRUE)) {
            GroupInviteCardInfo groupInviteCardInfo4 = groupInviteContentLIZ.getGroupInviteCardInfo();
            if (groupInviteCardInfo4 != null) {
                groupInviteCardInfo4.setCardType(2);
            }
        } else {
            GroupInviteCardInfo groupInviteCardInfo5 = groupInviteContentLIZ.getGroupInviteCardInfo();
            if (groupInviteCardInfo5 != null && Intrinsics.areEqual(groupInviteCardInfo5.isVipGroup(), Boolean.TRUE)) {
                GroupInviteCardInfo groupInviteCardInfo6 = groupInviteContentLIZ.getGroupInviteCardInfo();
                if (groupInviteCardInfo6 != null) {
                    groupInviteCardInfo6.setCardType(3);
                }
            } else {
                GroupInviteCardInfo groupInviteCardInfo7 = groupInviteContentLIZ.getGroupInviteCardInfo();
                if (groupInviteCardInfo7 != null) {
                    groupInviteCardInfo7.setCardType(1);
                }
            }
        }
        if (num != null && (groupInviteCardInfo = groupInviteContentLIZ.getGroupInviteCardInfo()) != null) {
            groupInviteCardInfo.setScene(num);
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (final String str : uidList) {
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZJ(str);
            c1743650vMmLIZIZ.LJIIJ(groupInviteContentLIZ);
            c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0Egi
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
                    Function3<List<String>, List<String>, IMError, Unit> function32;
                    arrayList.add(str);
                    if (arrayList.size() + arrayList2.size() == uidList.size() && (function32 = function3) != null) {
                        function32.invoke(arrayList, arrayList2, objectRef.element);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1709990uUU
                public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                    Function3<List<String>, List<String>, IMError, Unit> function32;
                    arrayList2.add(str);
                    objectRef.element = iMError;
                    if (arrayList.size() + arrayList2.size() == uidList.size() && (function32 = function3) != null) {
                        function32.invoke(arrayList, arrayList2, objectRef.element);
                    }
                }
            });
        }
        return true;
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJIILL(final String conversationId, String str, String str2, final List uidList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C579050Mge.LIZ.getClass();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            C579050Mge.LIZJ(conversationId, uidList, false, 0, null, null);
            return;
        }
        if (ImSupportLongPressShareGroupInviteCardSetting.LIZ()) {
            C1723450uqC.LIZ().LJIIJJI(Long.parseLong(conversationId), new IRequestListener<Conversation>() { // from class: X.0FaC
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error : ");
                    sb.append(iMError);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    if (!C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
                        C579050Mge c579050Mge = C579050Mge.LIZ;
                        String str3 = conversationId;
                        List<String> list = uidList;
                        c579050Mge.getClass();
                        C579050Mge.LIZJ(str3, list, false, 0, null, null);
                        return;
                    }
                    IMLog.LIZJ("group is invalid");
                }
            }, conversationId);
            return;
        }
        GroupInviteCardInfo groupInviteCardInfo = new GroupInviteCardInfo();
        groupInviteCardInfo.setFromUserId(String.valueOf(C568800MCl.LIZLLL()));
        groupInviteCardInfo.setFromUserSecId(C568800MCl.LIZJ());
        groupInviteCardInfo.setConversationId(conversationId);
        groupInviteCardInfo.setConversationShortId(conversationId);
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(str2));
        groupInviteCardInfo.setGroupIcon(urlModel);
        groupInviteCardInfo.setGroupName(str);
        groupInviteCardInfo.setSource(Integer.valueOf(GroupInviteCardMsgSource.DEFAULT_SEND.getValue()));
        C579050Mge.LIZIZ(conversationLJII, groupInviteCardInfo);
        Iterator it = uidList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZJ(str3);
            c1743650vMmLIZIZ.LJIIJ(GroupInviteContent.Companion.obtain(groupInviteCardInfo));
            c1743650vMmLIZIZ.LJII();
        }
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LJIIIZ(String conversationId, List uidList, boolean z, int i, C1724660us9 c1724660us9, InterfaceC1709990uUU interfaceC1709990uUU) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C579050Mge.LIZ.getClass();
        C579050Mge.LIZJ(conversationId, uidList, z, i, c1724660us9, interfaceC1709990uUU);
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LIZJ(Context context, int i, String str, Map<String, String> map, Bundle bundle, Consumer<Boolean> consumer) {
        IIMMainProxy proxy;
        String innerPushEnterFrom;
        Integer numValueOf = Integer.valueOf(i);
        GroupJoinDialogActivity.b = consumer;
        if (context == null) {
            IMLog.LIZIZ("GroupJoinDialogActivity", "context is null");
            return;
        }
        if (numValueOf == null) {
            IMLog.LIZIZ("GroupJoinDialogActivity", "sourceType is null");
            return;
        }
        if (str == null) {
            IMLog.LIZIZ("GroupJoinDialogActivity", "bizExt is null");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) GroupJoinDialogActivity.class);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        intent.putExtra("params_ext_key", new HashMap(map));
        intent.putExtra("source_type", numValueOf.intValue());
        intent.putExtra("biz_ext_key", str);
        if ((bundle == null || (innerPushEnterFrom = bundle.getString("enter_from")) == null) && ((proxy = C1754270vdu.LIZ().getProxy()) == null || (innerPushEnterFrom = proxy.getInnerPushEnterFrom()) == null)) {
            innerPushEnterFrom = "others";
        }
        intent.putExtra("enter_from", innerPushEnterFrom);
        if (consumer != null) {
            intent.putExtra("with_callback_key", true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.InterfaceC1836980xnJ
    public final void LIZLLL(final FragmentActivity context, final String conversationId, final List selectedMember, final BottomSheetDialog bottomSheetDialog, final Map mobExtra, String str, final Function1 function1, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(selectedMember, "selectedMember");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        if (selectedMember.isEmpty()) {
            DuxToast.showText(context, R.string.__res_0x7f114340);
            return;
        }
        InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(conversationId);
        addGroupMemberParams.LIZ(C1836420xmP.LIZ(i, C568800MCl.LIZLLL(), null));
        ArrayList arrayList = new ArrayList();
        for (Object obj : selectedMember) {
            String uidS = ((IMContact) obj).getUidS();
            Intrinsics.checkNotNullExpressionValue(uidS, "getUidS(...)");
            if (StringsKt__StringNumberConversionsKt.toLongOrNull(uidS) != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String uidS2 = ((IMContact) it.next()).getUidS();
            Intrinsics.checkNotNullExpressionValue(uidS2, "getUidS(...)");
            arrayList2.add(Long.valueOf(Long.parseLong(uidS2)));
        }
        addGroupMemberParams.LIZJ(arrayList2);
        if (str != null) {
            addGroupMemberParams.LJII(str);
        }
        String str2 = (String) mobExtra.get("enter_from");
        if (str2 != null) {
            addGroupMemberParams.LJI(str2);
        }
        addGroupMemberParams.LJIILL = new C0FS3(context, function1, bottomSheetDialog, conversationId, selectedMember, mobExtra) { // from class: X.0Fa8
            public final C396660Fa9 LIZIZ;
            public final /* synthetic */ Context LIZJ;
            public final /* synthetic */ Function1<Boolean, Unit> LIZLLL;
            public final /* synthetic */ BottomSheetDialog LJ;
            public final /* synthetic */ String LJFF;
            public final /* synthetic */ List<IMContact> LJI;
            public final /* synthetic */ Map<String, String> LJII;

            @Override // X.InterfaceC396620Fa5
            public final InterfaceC396760FaJ LJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC396620Fa5
            public final void onFailure(IMError iMError) {
                C1835800xlP.LJ(C398470Fd4.LIZJ(this.LIZJ, iMError, true), iMError);
            }

            @Override // X.C0FS3, X.InterfaceC396620Fa5
            public final boolean LIZ(List<? extends IMUser> list) {
                CheckMsgInfo checkMsgInfo;
                List<IMUser> invalidMembers;
                Integer statusCode;
                Integer statusCode2;
                CheckMsgInfo checkMsgInfo2 = this.LIZ;
                int size = 0;
                if ((checkMsgInfo2 != null && (statusCode2 = checkMsgInfo2.getStatusCode()) != null && statusCode2.intValue() == 7511) || ((checkMsgInfo = this.LIZ) != null && (statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 7504)) {
                    if (list != null && !list.isEmpty()) {
                        return false;
                    }
                    C396670FaA.LIZ(this.LJFF, CollectionsKt__CollectionsKt.emptyList(), R.string.__res_0x7f114341, 0, this.LJI.size(), this.LJII);
                    return true;
                }
                CheckMsgInfo checkMsgInfo3 = this.LIZ;
                if (checkMsgInfo3 != null && (invalidMembers = checkMsgInfo3.getInvalidMembers()) != null) {
                    size = invalidMembers.size();
                }
                C396670FaA.LIZ(this.LJFF, CollectionsKt__CollectionsKt.emptyList(), R.string.__res_0x7f114343, size, this.LJI.size(), this.LJII);
                return true;
            }

            @Override // X.InterfaceC396620Fa5
            public final boolean LIZLLL(CheckMsgInfo checkMsgInfo, IMError iMError, List list) {
                Integer statusCode;
                if (checkMsgInfo == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
                    Function1<Boolean, Unit> function12 = this.LIZLLL;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                    BottomSheetDialog bottomSheetDialog2 = this.LJ;
                    if (bottomSheetDialog2 != null) {
                        bottomSheetDialog2.dismiss();
                        return true;
                    }
                    return true;
                }
                C1835800xlP.LJ(checkMsgInfo, iMError);
                Function1<Boolean, Unit> function13 = this.LIZLLL;
                if (function13 != null) {
                    function13.invoke(Boolean.FALSE);
                }
                BottomSheetDialog bottomSheetDialog3 = this.LJ;
                if (bottomSheetDialog3 != null) {
                    bottomSheetDialog3.dismiss();
                    return false;
                }
                return false;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fa9] */
            {
                this.LIZJ = context;
                this.LIZLLL = function1;
                this.LJ = bottomSheetDialog;
                this.LJFF = conversationId;
                this.LJI = selectedMember;
                this.LJII = mobExtra;
                this.LIZIZ = new InterfaceC396760FaJ(context, this, selectedMember, conversationId, mobExtra) { // from class: X.0Fa9
                    public final Context LIZ;
                    public final /* synthetic */ Context LIZIZ;
                    public final /* synthetic */ C396650Fa8 LIZJ;
                    public final /* synthetic */ List<IMContact> LIZLLL;
                    public final /* synthetic */ String LJ;
                    public final /* synthetic */ Map<String, String> LJFF;

                    @Override // X.InterfaceC396760FaJ
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC396760FaJ
                    public final List<String> LIZLLL(List<String> currentAllList) {
                        Intrinsics.checkNotNullParameter(currentAllList, "currentAllList");
                        return currentAllList;
                    }

                    @Override // X.InterfaceC396760FaJ
                    public final Context getContext() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC396760FaJ
                    public final void LIZ(List<? extends IMContact> list) {
                        if (C1748690vUu.LIZIZ(list)) {
                            C579050Mge c579050Mge = C579050Mge.LIZ;
                            String str3 = this.LJ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            Intrinsics.checkNotNull(list);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((IMContact) it2.next()).getUidS());
                            }
                            c579050Mge.getClass();
                            C579050Mge.LIZJ(str3, arrayList3, false, 0, null, null);
                            DuxToast.showText(this.LIZIZ, R.string.__res_0x7f114343);
                        }
                    }

                    @Override // X.InterfaceC396760FaJ
                    public final void LIZIZ(List<? extends IMContact> list) {
                        Integer statusCode;
                        CheckMsgInfo checkMsgInfo = this.LIZJ.LIZ;
                        int size = 0;
                        if (checkMsgInfo != null && (statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 7508) {
                            C396670FaA.LIZ(this.LJ, CollectionsKt__CollectionsKt.emptyList(), R.string.__res_0x7f114341, this.LIZLLL.size(), this.LIZLLL.size(), this.LJFF);
                            return;
                        }
                        if (list != null) {
                            size = list.size();
                        }
                        C396670FaA.LIZ(this.LJ, CollectionsKt__CollectionsKt.emptyList(), R.string.__res_0x7f114341, size, this.LIZLLL.size(), this.LJFF);
                    }

                    {
                        this.LIZIZ = context;
                        this.LIZJ = this;
                        this.LIZLLL = selectedMember;
                        this.LJ = conversationId;
                        this.LJFF = mobExtra;
                        this.LIZ = context;
                    }
                };
            }
        };
        interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
    }
}
