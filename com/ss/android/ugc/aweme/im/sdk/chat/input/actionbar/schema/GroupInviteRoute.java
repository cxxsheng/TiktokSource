package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.AbstractC1839390xrC;
import X.C0FF8;
import X.C0FQE;
import X.C0K4F;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839590xrW;
import X.C1839780xrp;
import X.C1840390xso;
import X.C1840940xth;
import X.C1841200xu7;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C395900FXl;
import X.C397250Fb6;
import X.C398470Fd4;
import X.C522410KUa;
import X.C559630LqQ;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChatConfigSetting;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS50S2200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class GroupInviteRoute extends BaseActionbarRoute {
    private final boolean bigAcbSupportShowGroupInvite() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null || !C397250Fb6.LJ(conversationLJII, C0FQE.LIZ())) {
            return false;
        }
        return true;
    }

    private final boolean smallAcbSupportShowGroupInvite() {
        ConversationCoreInfo coreInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getParam("conversation_id"));
        if (conversationLJII == null || (coreInfo = conversationLJII.getCoreInfo()) == null || conversationLJII.getMemberCount() >= C522410KUa.LIZIZ(-1, getParam("biz_max_group_member_count")) || System.currentTimeMillis() - (coreInfo.getCreateTime() * 1000) >= C522410KUa.LJ(getParam("biz_max_group_create_duration")) * 1000) {
            return false;
        }
        return true;
    }

    private final boolean isPublicGroup(Conversation conversation) {
        return ConversationExtKt.LLILZ(conversation);
    }

    private final boolean isSmallAcbScene(String str) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "biz_max_group_member_count", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "biz_max_group_create_duration", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    private final boolean onSmallAcbGroupInviteClicked(final Context context) throws Resources.NotFoundException {
        final FragmentActivity fragmentActivity;
        if (context == null) {
            IMLog.LIZJ("onSmallAcbGroupInviteClicked#context is null");
            return true;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        final String string = context.getResources().getString(R.string.__res_0x7f11414b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            final String param = getParam("conversation_id");
            if (param == null) {
                param = "";
            }
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIILIIL(param, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute$onSmallAcbGroupInviteClicked$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r5v11, types: [T, java.util.ArrayList] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                    List listListOf;
                    List<String> arrayList;
                    Long lValueOf;
                    List<? extends IMMember> list2 = list;
                    if (list2 != null) {
                        Ref.ObjectRef<List<String>> objectRef2 = objectRef;
                        ?? arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            Member member = ((IMMember) it.next()).getMember();
                            if (member != null) {
                                lValueOf = Long.valueOf(member.getUid());
                            } else {
                                lValueOf = null;
                            }
                            arrayList2.add(String.valueOf(lValueOf));
                        }
                        objectRef2.element = arrayList2;
                    }
                    Pair[] pairArr = new Pair[2];
                    String param2 = this.this$0.getParam("enter_from");
                    String str = "";
                    if (param2 == null) {
                        param2 = "";
                    }
                    pairArr[0] = TuplesKt.to("enter_from", param2);
                    String param3 = this.this$0.getParam("enter_method");
                    if (param3 != null) {
                        str = param3;
                    }
                    pairArr[1] = TuplesKt.to("enter_method", str);
                    final HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    final Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
                    int i = ContactSelectFragment.L1;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    ContactParams.Builder builder = new ContactParams.Builder();
                    builder.LIZ.LJIILJJIL = param;
                    if (conversationLJII != null && conversationLJII.isGroupChat() && ConversationExtKt.LLJILLL(conversationLJII)) {
                        listListOf = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new EnterRelationEntrance[]{c1838840xqJ.create().LIZJ(null, null, true, false), c1838840xqJ.create().LJFF(null)});
                    }
                    builder.LIZ.LJIIIIZZ = new EntranceParams(listListOf, null, false, 6, null);
                    builder.LIZ.LJI = new SearchParams.Builder().build();
                    ListParams.Builder builder2 = new ListParams.Builder();
                    builder2.chooseMode(C1839590xrW.LIZIZ);
                    builder2.showType(ShowType.SHORT);
                    List<String> list3 = objectRef.element;
                    if (list3 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3)) == null) {
                        arrayList = new ArrayList<>();
                    }
                    builder2.getClass();
                    builder2.LJII = 1;
                    builder2.LJI = arrayList;
                    builder2.LJIIIIZZ = null;
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1840940xth("filter_group", null), new C1840940xth("filter_block", null), new C1840940xth("filter_self", null), new C1840940xth("filter_common", null));
                    C1839780xrp c1839780xrp = new C1839780xrp();
                    c1839780xrp.LIZ.add(new C1841200xu7("recent", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), CollectionsKt__CollectionsKt.mutableListOf(new C1840940xth("filter_group", null), new C1840940xth("filter_block", null), new C1840940xth("filter_self", null), new C1840940xth("filter_common", null), new C1840940xth("filter_no_friend", null)), null, 0, 228));
                    c1839780xrp.LJ = 25;
                    C1839780xrp c1839780xrp2 = new C1839780xrp();
                    c1839780xrp2.LIZ.add(new C1841200xu7("user_friend", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("user_db_sort_weight"), listMutableListOf, null, 0, 228));
                    c1839780xrp2.LJII = false;
                    c1839780xrp2.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
                    c1839780xrp2.LJI = true;
                    IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
                    iMContactSelectDataConfig.LIZ.add(c1839780xrp);
                    iMContactSelectDataConfig.LIZ.add(c1839780xrp2);
                    builder2.contactListConfig(iMContactSelectDataConfig);
                    builder2.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
                    builder2.chatIconLocation("create_group");
                    final Context context2 = context;
                    final Set<String> set = linkedHashSet;
                    final String str2 = string;
                    builder2.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xm7
                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LIZJ(boolean z) {
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                        public void onPanelEvent(PanelEvent panelEvent) {
                            ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void onShow(BottomSheetDialog bottomSheetDialog) {
                            ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LIZ(DmtStatusView statusView) {
                            Intrinsics.checkNotNullParameter(statusView, "statusView");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final void LJ(PanelEvent panelEvent) {
                            Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                        public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                            List<IMContact> list4;
                            Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                            if (!Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) && (list4 = panelEventBeforeInterceptor.LJFF) != null && list4.size() >= 10) {
                                DuxToast.showText(context2, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                                return true;
                            }
                            Set<String> set2 = set;
                            IMContact imContact = panelEventBeforeInterceptor.getImContact();
                            String uidS = null;
                            if ((imContact instanceof IMUser) && imContact != null) {
                                uidS = imContact.getUidS();
                            }
                            if (CollectionsKt___CollectionsKt.contains(set2, uidS)) {
                                DuxToast.showText(context2, str2);
                                return true;
                            }
                            return false;
                        }
                    });
                    builder.LIZIZ(builder2.build());
                    C1839420xrF c1839420xrF = new C1839420xrF();
                    c1839420xrF.LIZ = "完成";
                    final GroupInviteRoute groupInviteRoute = this.this$0;
                    final Context context3 = context;
                    final String str3 = param;
                    final Set<String> set2 = linkedHashSet;
                    c1839420xrF.LIZLLL = new AbstractC1839390xrC() { // from class: X.0Fae
                        @Override // X.AbstractC1839390xrC, X.InterfaceC1840180xsT
                        public final boolean LIZIZ(TextView view, final List selectedList, final BottomSheetDialog bottomSheetDialog) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : selectedList) {
                                if (obj instanceof IMUser) {
                                    arrayList3.add(obj);
                                }
                            }
                            if (groupInviteRoute.sendInviteCard(context3, conversationLJII, selectedList)) {
                                if (bottomSheetDialog != null) {
                                    bottomSheetDialog.dismiss();
                                }
                                return true;
                            }
                            GroupInviteRoute groupInviteRoute2 = groupInviteRoute;
                            Context context4 = context3;
                            final String str4 = str3;
                            HashMap<String, String> map = mapHashMapOf;
                            final Set<String> set3 = set2;
                            groupInviteRoute2.inviteMember(context4, str4, arrayList3, map, new Function2<Boolean, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute$onSmallAcbGroupInviteClicked$1$1$3$onClick$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                                /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
                                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends String> list4) {
                                    ?? EmptyList;
                                    long jLongValue;
                                    List<? extends String> list5 = list4;
                                    if (bool.booleanValue()) {
                                        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
                                        if (bottomSheetDialog2 != null) {
                                            bottomSheetDialog2.dismiss();
                                        }
                                    } else {
                                        if (list5 != null && !list5.isEmpty()) {
                                            set3.addAll(list5);
                                        }
                                        String strLIZ = C0FQE.LIZ();
                                        if (list5 != null) {
                                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                                            Iterator it2 = list5.iterator();
                                            while (it2.hasNext()) {
                                                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) it2.next());
                                                if (longOrNull != null) {
                                                    jLongValue = longOrNull.longValue();
                                                } else {
                                                    jLongValue = 0;
                                                }
                                                EmptyList.add(Long.valueOf(jLongValue));
                                            }
                                        } else {
                                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        C1848800y6N.LJJJJJ(strLIZ, str4, EmptyList, selectedList.isEmpty());
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            return true;
                        }
                    };
                    C1839430xrG mainBtnParams = c1839420xrF.LIZ();
                    Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
                    builder.LIZ.LJIILL = mainBtnParams;
                    builder.LIZJ(mapHashMapOf);
                    C1840390xso.LIZ(fragmentActivity2, builder.build());
                    return Unit.INSTANCE;
                }
            }, true);
        }
        return true;
    }

    private final boolean onBigAcbGroupInviteClicked(final Context context) {
        final String param;
        final Conversation conversationLJII;
        final FragmentActivity fragmentActivity;
        RecommendGroupInviteCardContent recommendGroupInviteCardContent;
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers;
        Map<String, String> ext;
        if (context == null || (param = getParam("conversation_id")) == null || (conversationLJII = C1723450uqC.LIZ().LJII(param)) == null) {
            return true;
        }
        final ArrayList arrayList = new ArrayList();
        String str = null;
        try {
            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
            if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
                str = ext.get("a:create_recommend_uids");
            }
            String[] strArr = (String[]) C0K4F.LIZIZ(String[].class, str);
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (str2 != null && !arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            }
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.gro77", "ggrinv3injuidli", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            IMLog.e(e);
        }
        String str3 = conversationLJII.getLocalExt().get("a:s_recommend_group_inivite_card");
        if (!TextUtils.isEmpty(str3) && (recommendGroupInviteCardContent = (RecommendGroupInviteCardContent) C0K4F.LIZIZ(RecommendGroupInviteCardContent.class, str3)) != null && (recommendUsers = recommendGroupInviteCardContent.getRecommendUsers()) != null) {
            for (RecommendGroupInviteCardContent.MentionUser mentionUser : recommendUsers) {
                if (mentionUser.getUserId() != null) {
                    String userId = mentionUser.getUserId();
                    Intrinsics.checkNotNull(userId);
                    if (!arrayList.contains(userId)) {
                        String userId2 = mentionUser.getUserId();
                        Intrinsics.checkNotNull(userId2);
                        arrayList.add(userId2);
                    }
                }
            }
        }
        final ArrayList arrayList2 = new ArrayList();
        if (ConversationExtKt.LLIILZL(conversationLJII)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!CollectionUtils.isEmpty(arrayList)) {
            Intrinsics.checkNotNull(arrayList);
            arrayList3.addAll(arrayList);
        }
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (!(activityLIZ instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLIZ) == null) {
            return true;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIILIIL(param, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute.onBigAcbGroupInviteClicked.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                List listListOf;
                List<String> arrayList4;
                Long lValueOf;
                List<? extends IMMember> list2 = list;
                if (list2 != null) {
                    Ref.ObjectRef<List<String>> objectRef2 = objectRef;
                    ?? arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        Member member = ((IMMember) it2.next()).getMember();
                        if (member != null) {
                            lValueOf = Long.valueOf(member.getUid());
                        } else {
                            lValueOf = null;
                        }
                        arrayList5.add(String.valueOf(lValueOf));
                    }
                    objectRef2.element = arrayList5;
                }
                final HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "single_person_group_popup"));
                RelationFilterParams relationFilterParams = new RelationFilterParams(0, true);
                relationFilterParams.LJI = true;
                relationFilterParams.LJIIIIZZ = true;
                IIMContactSelectPanelService contactSelectPanelService = IMInternalProxy.get().getContactSelectPanelService();
                FragmentActivity fragmentActivity2 = fragmentActivity;
                ContactParams.Builder builder = new ContactParams.Builder();
                builder.LIZ.LJIILJJIL = param;
                SearchParams.Builder builder2 = new SearchParams.Builder();
                builder2.searchHeightType(SearchHeightType.SHORT);
                builder.LIZ.LJI = builder2.build();
                Conversation conversation = conversationLJII;
                if (conversation != null && conversation.isGroupChat() && ConversationExtKt.LLJILLL(conversation)) {
                    listListOf = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new EnterRelationEntrance[]{c1838840xqJ.create().LIZJ(null, null, true, false), c1838840xqJ.create().LJFF(null)});
                }
                builder.LIZ.LJIIIIZZ = new EntranceParams(listListOf, null, false, 6, null);
                ListParams.Builder builder3 = new ListParams.Builder();
                builder3.chooseMode(C1839590xrW.LIZIZ);
                List<String> defaultSelectedList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                builder3.getClass();
                Intrinsics.checkNotNullParameter(defaultSelectedList, "defaultSelectedList");
                builder3.LJ = defaultSelectedList;
                List<String> list3 = objectRef.element;
                if (list3 == null || (arrayList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) list3)) == null) {
                    arrayList4 = new ArrayList<>();
                }
                builder3.LJII = 1;
                builder3.LJI = arrayList4;
                builder3.LJIIIIZZ = null;
                builder3.contactListConfig(BaseShareConfigRepo.LIZ(relationFilterParams, arrayList, param));
                final Context context2 = context;
                builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xmB
                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void LIZJ(boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                    public void onPanelEvent(PanelEvent panelEvent) {
                        ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void onShow(BottomSheetDialog bottomSheetDialog) {
                        ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void LIZ(DmtStatusView statusView) {
                        Intrinsics.checkNotNullParameter(statusView, "statusView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void LJ(PanelEvent panelEvent) {
                        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                        List<IMContact> list4;
                        Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                        if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list4 = panelEventBeforeInterceptor.LJFF) == null || list4.size() < 10) {
                            return false;
                        }
                        DuxToast.showText(context2, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                        return true;
                    }
                });
                builder.LIZIZ(builder3.build());
                C1839420xrF c1839420xrF = new C1839420xrF();
                c1839420xrF.LIZ = "邀请朋友";
                final GroupInviteRoute groupInviteRoute = this;
                final Context context3 = context;
                final Conversation conversation2 = conversationLJII;
                final FragmentActivity fragmentActivity3 = fragmentActivity;
                final String str4 = param;
                c1839420xrF.LIZLLL = new AbstractC1839390xrC() { // from class: X.0Faf
                    @Override // X.AbstractC1839390xrC, X.InterfaceC1840180xsT
                    public final boolean LIZIZ(TextView view, List selectedList, BottomSheetDialog bottomSheetDialog) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                        if (groupInviteRoute.sendInviteCard(context3, conversation2, selectedList)) {
                            if (bottomSheetDialog != null) {
                                bottomSheetDialog.dismiss();
                            }
                            return true;
                        }
                        C1838840xqJ.LIZIZ.join().LIZLLL(fragmentActivity3, str4, selectedList, bottomSheetDialog, mapHashMapOf, "GroupInviteRoute", null, 6);
                        return true;
                    }
                };
                C1839430xrG mainBtnParams = c1839420xrF.LIZ();
                Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
                builder.LIZ.LJIILL = mainBtnParams;
                builder.LIZJ(mapHashMapOf);
                contactSelectPanelService.enterChooseContactV2(fragmentActivity2, builder.build());
                return Unit.INSTANCE;
            }
        }, true);
        C1854550yFe.LJJLIIIJL(param, getParam("enter_from"), getParam("enter_method"), ConversationExtKt.LJJJLZIJ(conversationLJII));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (isSmallAcbScene(schema)) {
            return smallAcbSupportShowGroupInvite();
        }
        return bigAcbSupportShowGroupInvite();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) throws Resources.NotFoundException {
        boolean zOnBigAcbGroupInviteClicked;
        FragmentActivity fragmentActivity;
        String param;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (param = getParam("conversation_id")) != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
            RemindUpgradeMemberCountLimitDialog.Companion.getClass();
            if (C395900FXl.LIZJ(fragmentActivity, conversationLJII)) {
                C1854550yFe.LJJLIIIJL(param, getParam("enter_from"), getParam("enter_method"), ConversationExtKt.LJJJLZIJ(conversationLJII));
                return Boolean.TRUE;
            }
        }
        if (isSmallAcbScene(url)) {
            zOnBigAcbGroupInviteClicked = onSmallAcbGroupInviteClicked(context);
        } else {
            zOnBigAcbGroupInviteClicked = onBigAcbGroupInviteClicked(context);
        }
        return Boolean.valueOf(zOnBigAcbGroupInviteClicked);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> processFailure(android.content.Context r8, java.lang.String r9, com.bytedance.im.core.model.IMError r10) {
        /*
            r7 = this;
            r3 = 1
            com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo r2 = X.C398470Fd4.LIZJ(r8, r10, r3)
            X.C1835800xlP.LJ(r2, r10)
            r6 = 0
            if (r10 == 0) goto L60
            r5 = 0
            if (r2 == 0) goto L1d
            java.lang.Integer r0 = r2.getStatusCode()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L1d
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L4f
            r0 = 7834(0x1e9a, float:1.0978E-41)
            if (r1 != r0) goto L1d
            goto L1e
        L1d:
            r3 = 0
        L1e:
            if (r3 == 0) goto L60
            java.util.List r1 = r2.getBlockMembers()     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L4e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4f
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Throwable -> L4f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L4f
        L35:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L4f
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L4f
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L4f
            r3.add(r0)     // Catch: java.lang.Throwable -> L4f
            goto L35
        L4d:
            return r3
        L4e:
            return r6
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.cha.inp.act2.sc.gro54"
            java.lang.String r2 = "prfai1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 12
            X.C559630LqQ.LJI(r4, r5, r5, r0)
        L60:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute.processFailure(android.content.Context, java.lang.String, com.bytedance.im.core.model.IMError):java.util.List");
    }

    public final boolean sendInviteCard(final Context context, final Conversation conversation, List<? extends IMContact> list) {
        final String conversationId;
        int memberCount;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof IMUser) {
                arrayList.add(obj);
            }
        }
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (conversation != null) {
            memberCount = conversation.getMemberCount();
        } else {
            memberCount = 0;
        }
        if ((!ConversationExtKt.LLJILLL(conversation) || memberCount < IMGroupChatConfigSetting.LIZ().getGroupSocialAddMemberMaxLimit()) && !isPublicGroup(conversation)) {
            return false;
        }
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String uid = ((IMUser) it.next()).getUid();
            if (uid != null) {
                arrayList2.add(uid);
            }
        }
        if (memberCount >= ConversationExtKt.LJJJJIZL(conversation)) {
            C1745020vOz.LJII(context, R.string.__res_0x7f114151, 0, 12);
            return true;
        }
        C398470Fd4.LIZIZ(context, conversationId, new Runnable() { // from class: X.0FEe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = conversationId;
                if (str != null && str.length() != 0 && (!arrayList2.isEmpty())) {
                    InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                    String str2 = conversationId;
                    List<String> list2 = arrayList2;
                    final Context context2 = context;
                    interfaceC1836980xnJJoin.LJIIIZ(str2, list2, false, 0, null, new InterfaceC1709990uUU() { // from class: X.0FEf
                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation2, List list3) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation2, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final /* synthetic */ void LJ(Conversation conversation2, List list3, Map map) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation2, Message message) {
                            C1745020vOz.LJII(context2, R.string.__res_0x7f11412e, 0, 12);
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation2, Message message, IMError iMError) {
                            C1745020vOz.LJII(context2, R.string.__res_0x7f11412c, 0, 12);
                        }
                    });
                    new C1854550yFe();
                    C1854550yFe.LJJIJL(arrayList2.size(), conversationId, "action_bar", "", "chat", null, ConversationExtKt.LJIILJJIL(conversation));
                }
            }
        });
        return true;
    }

    public final void inviteMember(final Context context, final String str, final List<? extends IMUser> list, final Map<String, String> map, final Function2<? super Boolean, ? super List<String>, Unit> function2) {
        C398470Fd4.LIZIZ(context, str, new Runnable() { // from class: X.0FaF
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.NumberFormatException {
                /*
                    r11 = this;
                    X.14qf r1 = X.C1723450uqC.LIZ()
                    java.lang.String r0 = r1
                    com.bytedance.im.core.model.Conversation r2 = r1.LJII(r0)
                    if (r2 == 0) goto Lc5
                    java.lang.String r4 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r2)
                L10:
                    r1 = 1
                    if (r2 == 0) goto Lc2
                    boolean r0 = r2.isMember()
                    if (r0 != r1) goto Lc2
                    com.bytedance.im.core.model.Member r0 = r2.getMember()
                    if (r0 == 0) goto Lc2
                    int r1 = r0.getRole()
                    com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
                    int r0 = r0.getValue()
                    if (r1 != r0) goto Lc2
                    r8 = 1
                L2c:
                    java.util.Map<java.lang.String, java.lang.String> r1 = r2
                    java.lang.String r0 = "enter_from"
                    java.lang.Object r2 = r1.get(r0)
                    java.lang.String r2 = (java.lang.String) r2
                    if (r2 == 0) goto L3e
                    int r0 = r2.length()
                    if (r0 != 0) goto Lc0
                L3e:
                    com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute r1 = r3
                    java.lang.String r0 = "from"
                    java.lang.String r0 = r1.getParam(r0)
                    java.lang.String r6 = "action_bar"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                    if (r0 == 0) goto Lc0
                L4e:
                    java.lang.String r2 = r1
                    java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> r0 = r4
                    int r0 = r0.size()
                    java.lang.String r3 = java.lang.String.valueOf(r0)
                    java.util.Map<java.lang.String, java.lang.String> r1 = r2
                    java.lang.String r0 = "enter_method"
                    java.lang.Object r5 = r1.get(r0)
                    java.lang.String r5 = (java.lang.String) r5
                    if (r5 != 0) goto L68
                    java.lang.String r5 = "invite_friends_top_bar"
                L68:
                    r7 = 0
                    X.C396680FaB.LIZ(r2, r3, r4, r5, r6, r7, r8)
                    X.0xqJ r0 = X.C1838840xqJ.LIZIZ
                    X.0xnJ r3 = r0.join()
                    com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams r2 = new com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams
                    java.lang.String r0 = r1
                    r2.<init>(r0)
                    java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> r10 = r4
                    java.lang.String r6 = r1
                    kotlin.jvm.functions.Function2<java.lang.Boolean, java.util.List<java.lang.String>, kotlin.Unit> r7 = r5
                    com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute r8 = r3
                    android.content.Context r9 = r6
                    long r0 = X.C568800MCl.LIZLLL()
                    r5 = 6
                    r4 = 0
                    java.util.HashMap r0 = X.C1836420xmP.LIZ(r5, r0, r4)
                    r2.LIZ(r0)
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r10, r0)
                    r5.<init>(r0)
                    java.util.Iterator r4 = r10.iterator()
                L9f:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto Lc9
                    java.lang.Object r0 = r4.next()
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
                    java.lang.String r0 = r0.getUid()
                    if (r0 == 0) goto Lbd
                    long r0 = java.lang.Long.parseLong(r0)
                Lb5:
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                    r5.add(r0)
                    goto L9f
                Lbd:
                    r0 = 0
                    goto Lb5
                Lc0:
                    r6 = r2
                    goto L4e
                Lc2:
                    r8 = 0
                    goto L2c
                Lc5:
                    java.lang.String r4 = "normal"
                    goto L10
                Lc9:
                    r2.LIZJ(r5)
                    X.0FaG r5 = new X.0FaG
                    r5.<init>()
                    r2.LJI = r5
                    r3.LJIIIIZZ(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC396720FaF.run():void");
            }
        });
    }

    public final void parseCheckMsg(String str, Context context, List<? extends IMUser> list, CheckMsgInfo checkMsgInfo, Function2<? super Integer, ? super Boolean, Unit> function2) throws Resources.NotFoundException {
        Integer statusCode;
        String string;
        String string2;
        Resources resources;
        Integer statusCode2 = checkMsgInfo.getStatusCode();
        if (statusCode2 != null && statusCode2.intValue() == 7508) {
            if (context == null || (resources = context.getResources()) == null || (string2 = resources.getString(R.string.__res_0x7f11433a)) == null) {
                string2 = "";
            }
            showInvitationDialog(str, context, string2, list, false, "member_agree", function2);
            return;
        }
        Integer statusCode3 = checkMsgInfo.getStatusCode();
        if (statusCode3 != null && statusCode3.intValue() == 7534) {
            String statusMsg = checkMsgInfo.getStatusMsg();
            if (statusMsg == null) {
                statusMsg = "本群已设置进群条件，添加好友入群将给对方发送邀请链接";
            }
            showInvitationDialog(str, context, statusMsg, list, false, "member_threshold", function2);
            return;
        }
        Integer statusCode4 = checkMsgInfo.getStatusCode();
        if (statusCode4 != null && statusCode4.intValue() == 7602) {
            String statusMsg2 = checkMsgInfo.getStatusMsg();
            if (statusMsg2 == null) {
                statusMsg2 = "本群已设置进群审批，添加好友入群将给对方发送邀请链接";
            }
            showInvitationDialog(str, context, statusMsg2, list, false, "member_threshold", function2);
            return;
        }
        Integer statusCode5 = checkMsgInfo.getStatusCode();
        if ((statusCode5 == null || statusCode5.intValue() != 7511) && ((statusCode = checkMsgInfo.getStatusCode()) == null || statusCode.intValue() != 7504)) {
            if (function2 != null) {
                function2.invoke(-1, Boolean.FALSE);
                return;
            }
            return;
        }
        List<IMUser> invalidMembers = checkMsgInfo.getInvalidMembers();
        if (invalidMembers != null) {
            StringBuilder sb = new StringBuilder();
            for (IMUser iMUser : invalidMembers) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = iMUser.getUid();
                c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
                c0ff8.LIZ.LJ = "GroupMemberAdd-parseCheckMsg";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                if (iMUserLJJIFFI != null) {
                    sb.append(iMUserLJJIFFI.getDisplayName());
                    sb.append("、");
                } else {
                    sb.append(iMUser.getDisplayName());
                    sb.append("、");
                }
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            if (invalidMembers.size() > 1) {
                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb.toString(), Integer.valueOf(invalidMembers.size()));
            } else {
                string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
            }
            Intrinsics.checkNotNull(string);
            List<IMUser> invalidMembers2 = checkMsgInfo.getInvalidMembers();
            Intrinsics.checkNotNull(invalidMembers2);
            if (invalidMembers2.size() == list.size()) {
                List<IMUser> invalidMembers3 = checkMsgInfo.getInvalidMembers();
                Intrinsics.checkNotNull(invalidMembers3);
                showInvitationDialog(str, context, string, invalidMembers3, false, "group_agree", function2);
            } else {
                List<IMUser> invalidMembers4 = checkMsgInfo.getInvalidMembers();
                Intrinsics.checkNotNull(invalidMembers4);
                showInvitationDialog(str, context, string, invalidMembers4, true, "group_agree", function2);
            }
        }
    }

    private final void showInvitationDialog(final String str, final Context context, String str2, final List<? extends IMUser> list, final boolean z, final String str3, final Function2<? super Integer, ? super Boolean, Unit> function2) {
        if (context == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(str2);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11433b, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.GroupInviteRoute.showInvitationDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                List<IMUser> list2 = list;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    String uid = ((IMUser) obj).getUid();
                    if (uid != null && uid.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String uid2 = ((IMUser) it.next()).getUid();
                    Intrinsics.checkNotNull(uid2);
                    arrayList2.add(uid2);
                }
                String str4 = str;
                if (str4 != null && str4.length() != 0 && !arrayList2.isEmpty()) {
                    C1838840xqJ.LIZIZ.join().LJIIIZ(str, arrayList2, false, 0, null, null);
                    String str5 = str3;
                    List<IMUser> list3 = list;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    for (Object obj2 : list3) {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                        arrayList3.add(obj2);
                    }
                    C1854550yFe.LJJLIIIJLJLI("add", str5, "confirm", str, arrayList3);
                    C1745020vOz.LJII(context, R.string.__res_0x7f11412e, 0, 12);
                    function2.invoke(1, Boolean.valueOf(z));
                } else {
                    Function2<Integer, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(-1, Boolean.valueOf(z));
                    }
                }
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, new ALambdaS50S2200000_2((Function2) function2, (Function2<? super Integer, ? super Boolean, Unit>) str3, (String) list, (List<? extends IMUser>) str, (String) 1));
        duxAlertDialogBuilder.show();
    }
}
