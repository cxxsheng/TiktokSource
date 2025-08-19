package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether;

import X.AbstractC1839390xrC;
import X.C1723450uqC;
import X.C1838240xpL;
import X.C1838280xpP;
import X.C1838840xqJ;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839570xrU;
import X.C1839590xrW;
import X.C1840650xtE;
import X.C1848800y6N;
import X.C1866710yZG;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS88S2100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class ShootTogetherGroupPanelUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final Context context, final String conversationId, final String enterFrom, final String enterMethod, final Integer num, final Function1 function1) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && conversationId != null && conversationId.length() != 0) {
            final Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            Function1<List<? extends IMMember>, Unit> function12 = new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherGroupPanelUtils$jumpToInviteGroupPanel$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r4v13, types: [T, java.util.ArrayList] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                    int i;
                    int iIntValue;
                    List<String> arrayList;
                    Conversation conversation;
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
                    final HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "single_person_group_popup"));
                    RelationFilterParams relationFilterParams = new RelationFilterParams(0, true);
                    relationFilterParams.LJI = true;
                    relationFilterParams.LJIIIIZZ = true;
                    ContactParams.Builder builder = new ContactParams.Builder();
                    builder.LIZ.LJIILJJIL = conversationId;
                    SearchParams.Builder builder2 = new SearchParams.Builder();
                    builder2.searchHeightType(SearchHeightType.SHORT);
                    builder.LIZ.LJI = builder2.build();
                    if (PadCommonServiceImpl.LIZJ().isPad()) {
                        i = C1840650xtE.LIZIZ;
                    } else {
                        i = C1840650xtE.LIZ;
                    }
                    Integer num2 = num;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    builder.LIZ.LIZ = new C1839570xrU(null, Integer.valueOf(Math.max(i, iIntValue)), false, true, false, false, false, 245);
                    ListParams.Builder builder3 = new ListParams.Builder();
                    builder3.chooseMode(C1839590xrW.LIZIZ);
                    builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
                    List<String> list3 = objectRef.element;
                    if (list3 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3)) == null) {
                        arrayList = new ArrayList<>();
                    }
                    builder3.getClass();
                    builder3.LJII = 1;
                    builder3.LJI = arrayList;
                    builder3.LJIIIIZZ = null;
                    builder3.contactListConfig(BaseShareConfigRepo.LIZ(relationFilterParams, new ArrayList(), conversationId));
                    final Context context2 = context;
                    builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xmF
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
                    final String str = conversationId;
                    final String str2 = enterMethod;
                    final String str3 = enterFrom;
                    final FragmentActivity fragmentActivity2 = fragmentActivity;
                    final Function1<Boolean, Unit> function13 = function1;
                    c1839420xrF.LIZLLL = new AbstractC1839390xrC() { // from class: X.0Fag
                        @Override // X.AbstractC1839390xrC, X.InterfaceC1840180xsT
                        public final boolean LIZIZ(TextView view, List selectedList, BottomSheetDialog bottomSheetDialog) {
                            String str4;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(str);
                            String str5 = C1848800y6N.LIZ;
                            String str6 = str;
                            int size = selectedList.size();
                            if (conversationLJII2 != null && ConversationExtKt.LLILL(conversationLJII2)) {
                                str4 = ProfileManager.VERSION;
                            } else {
                                str4 = "0";
                            }
                            C1848800y6N.LIZ(0, str6, str4, str2, size, str3, ConversationExtKt.LJJJLL(conversationLJII2), "group_photo");
                            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                            FragmentActivity fragmentActivity3 = fragmentActivity2;
                            String str7 = str;
                            HashMap<String, String> map = mapHashMapOf;
                            final Function1<Boolean, Unit> function14 = function13;
                            interfaceC1836980xnJJoin.LIZLLL(fragmentActivity3, str7, selectedList, bottomSheetDialog, map, "GroupInviteRoute", new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherGroupPanelUtils$jumpToInviteGroupPanel$1$paramsBuilder$2$onClick$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    boolean zBooleanValue = bool.booleanValue();
                                    Function1<Boolean, Unit> function15 = function14;
                                    if (function15 != null) {
                                        function15.invoke(Boolean.valueOf(zBooleanValue));
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 57);
                            return true;
                        }
                    };
                    C1839430xrG mainBtnParams = c1839420xrF.LIZ();
                    Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
                    builder.LIZ.LJIILL = mainBtnParams;
                    builder.LIZJ(mapHashMapOf);
                    if (!Intrinsics.areEqual(IMTaskEnterGroupSettings.LIZ().getDisableWechat(), ProfileManager.VERSION) && (conversation = conversationLJII) != null && !ConversationExtKt.LLJILLL(conversation)) {
                        builder.LIZ(new EntranceParams(CollectionsKt__CollectionsJVMKt.listOf(C1838840xqJ.LIZIZ.create().LIZJ(null, null, true, false)), null, false, 6, null));
                    }
                    IMInternalProxy.get().getContactSelectPanelService().enterChooseContactV2(fragmentActivity, builder.build());
                    String str4 = C1848800y6N.LIZ;
                    String str5 = enterFrom;
                    String str6 = enterMethod;
                    String str7 = conversationId;
                    HashMap map = new HashMap();
                    map.put("conversation_id", str7);
                    map.put("enter_method", str6);
                    map.put("enter_from", str5);
                    map.put("group_type", LiveAudienceAvatarConfig.DEFAULT);
                    map.put("chat_game_type", "group_photo");
                    C1866710yZG.LJFF("group_add_click", map);
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            GroupMemberManager.LJIILIIL(conversationId, function12, true);
        }
    }

    public static void LIZ(final Context activity, String enterFrom, String enterMethod, Integer num, String[] strArr, Function3 function3) {
        int i;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ArrayList arrayList = new ArrayList();
        Activity activityLIZ = ContextExtKt.LIZ(activity);
        if ((activityLIZ instanceof FragmentActivity) && activityLIZ != null) {
            RelationFilterParams relationFilterParams = new RelationFilterParams(2, true);
            relationFilterParams.LJI = true;
            relationFilterParams.LJFF = true;
            relationFilterParams.LJIIIIZZ = true;
            relationFilterParams.LJIJ = true;
            ContactParams.Builder builder = new ContactParams.Builder();
            int iIntValue = 0;
            builder.LIZ.LJIIIIZZ = new EntranceParams(arrayList, null, false, 6, null);
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                i = C1840650xtE.LIZIZ;
            } else {
                i = C1840650xtE.LIZ;
            }
            if (num != null) {
                iIntValue = num.intValue();
            }
            builder.LIZ.LIZ = new C1839570xrU(null, Integer.valueOf(Math.max(i, iIntValue)), false, true, false, false, false, 245);
            SearchParams.Builder builder2 = new SearchParams.Builder();
            builder2.searchHeightType(SearchHeightType.SHORT);
            builder.LIZ.LJI = builder2.build();
            ListParams.Builder builder3 = new ListParams.Builder();
            builder3.chooseMode(C1839590xrW.LIZIZ);
            builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
            builder3.contactListConfig(BaseShareConfigRepo.LIZ(relationFilterParams, null, null));
            List<String> mutableList = ArraysKt___ArraysKt.toMutableList(strArr);
            if (mutableList == null) {
                mutableList = new ArrayList<>();
            }
            builder3.getClass();
            builder3.LJ = mutableList;
            builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xmE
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
                    List<IMContact> list;
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list = panelEventBeforeInterceptor.LJFF) == null || list.size() < 10) {
                        return false;
                    }
                    DuxToast.showText(activity, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                    return true;
                }
            });
            builder.LIZIZ(builder3.build());
            C1839420xrF c1839420xrF = new C1839420xrF();
            c1839420xrF.LIZ = "发起群聊去合照";
            C1838280xpP c1838280xpPLIZ = C1838240xpL.LIZ(CreateGroupParams.Companion);
            c1838280xpPLIZ.LJ = string;
            c1838280xpPLIZ.LIZ = GeckoXAdapter.DEFAULT_BUCKET_ID;
            c1838280xpPLIZ.LJI = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("chat_game_type", "group_photo"));
            c1838280xpPLIZ.LJII = MapsKt__MapsKt.hashMapOf(TuplesKt.to("call_from", "ShootTogetherGroupPanelUtils"), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("enter_method", enterMethod));
            c1839420xrF.LIZIZ(c1838280xpPLIZ.LIZ(), new ALambdaS88S2100000_36(enterMethod, enterFrom, (String) function3, (Function3<? super String, ? super String, ? super Integer, Unit>) 1));
            ChatEnterParams chatEnterParams = new ChatEnterParams();
            chatEnterParams.setEnterChatWithFloatMode(false);
            c1839420xrF.LJIIJ = false;
            c1839420xrF.LJIIJJI = chatEnterParams;
            C1839430xrG mainBtnParams = c1839420xrF.LIZ();
            Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
            builder.LIZ.LJIILL = mainBtnParams;
            builder.LIZJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", String.valueOf(enterFrom)), TuplesKt.to("enter_method", enterMethod)));
            ContactParams contactParamsBuild = builder.build();
            Activity activityLIZ2 = ContextExtKt.LIZ(activity);
            if ((activityLIZ2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ2) != null) {
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService().startContactSelectPanel(fragmentActivity, contactParamsBuild);
            }
        }
    }
}
