package kotlin.jvm.internal;

import O.O;
import X.AbstractC1838200xpH;
import X.C0FF8;
import X.C0FQE;
import X.C0LKR;
import X.C1070370dqq;
import X.C1389100m8v;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1748520vUd;
import X.C1753040vbv;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1838210xpI;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.C376970EjU;
import X.C382170Ers;
import X.C559630LqQ;
import X.InterfaceC377340Ek5;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatMemberListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list.GroupMemberHorizontalListAdapter;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.model.IntimateData;
import com.ss.android.ugc.aweme.im.sdk.group.model.IntimateResponse;
import com.ss.android.ugc.aweme.im.sdk.group.utils.MemberListUtil;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBDatabase;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public class ALambdaS134S1100000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(GroupChatMemberListBlock groupChatMemberListBlock, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupChatMemberListBlock;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S1100000_8(String str, String str2, Function1<? super List<? extends IMMember>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S1100000_8(Function5 function5, Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit> function52, String str) {
        super(1);
        this.$t = str;
        this.l1 = function5;
        this.s0 = function52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S1100000_8(Ref.ObjectRef objectRef, Ref.ObjectRef<IntimateData> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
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
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        ((GroupAtMemberListViewModel) aLambdaS134S1100000_8.l1).Dl1(aLambdaS134S1100000_8.s0, (List) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        Function5 function5 = (Function5) aLambdaS134S1100000_8.l1;
        String str = aLambdaS134S1100000_8.s0;
        Boolean bool = Boolean.FALSE;
        function5.invoke(str, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1854550yFe.LJJLIIIJLJLI("start", "group_agree", "cancel", aLambdaS134S1100000_8.s0, ((CheckMsgInfo) aLambdaS134S1100000_8.l1).getInvalidMembers());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        List list = (List) obj;
        CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2 = (CallingInviteFriendViewModelV2) aLambdaS134S1100000_8.l1;
        Intrinsics.checkNotNull(list);
        callingInviteFriendViewModelV2.LLI(aLambdaS134S1100000_8.s0, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        Function5 function5 = (Function5) aLambdaS134S1100000_8.l1;
        String str = aLambdaS134S1100000_8.s0;
        Boolean bool = Boolean.FALSE;
        function5.invoke(str, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        C382170Ers build = (C382170Ers) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        List<String> ids = (List) aLambdaS134S1100000_8.l1;
        build.getClass();
        Intrinsics.checkNotNullParameter(ids, "ids");
        build.LIZ = ids;
        build.LIZIZ = true;
        build.LIZJ = aLambdaS134S1100000_8.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        Pair pair = (Pair) obj;
        ((Function5) aLambdaS134S1100000_8.l1).invoke(aLambdaS134S1100000_8.s0, pair.getFirst(), ((Triple) pair.getSecond()).getFirst(), ((Triple) pair.getSecond()).getSecond(), ((Triple) pair.getSecond()).getThird());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        Conversation conversation = (Conversation) obj;
        if (conversation != null) {
            Context context = (Context) aLambdaS134S1100000_8.l1;
            String str = aLambdaS134S1100000_8.s0;
            IMContact iMContactLIZIZ = C1748520vUd.LIZIZ(conversation, "createGroupAndSendInviteToFlsRoom");
            if (iMContactLIZIZ != null && (iMContactLIZIZ instanceof IMConversation)) {
                PlatformAbility.LIZIZ.getFeedLiveShare().LJ(context, iMContactLIZIZ, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        LocalizeDbException it = (LocalizeDbException) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((WCDBDatabase) aLambdaS134S1100000_8.l1).LIZIZ.LIZ(aLambdaS134S1100000_8.s0, false);
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(aLambdaS134S1100000_8.s0);
        C376970EjU c376970EjU = C376970EjU.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create table failed, ");
        sb.append(it.getMessage());
        interfaceC377340Ek5LIZLLL.LIZ(c376970EjU, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        int iLongValue = (int) ((((Number) obj).longValue() / 1000) + 1);
        DuxButton positiveButton = ((DuxAlertDialog) aLambdaS134S1100000_8.l1).getPositiveButton();
        if (positiveButton != null) {
            String str = aLambdaS134S1100000_8.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" (");
            sb.append(iLongValue);
            sb.append(')');
            positiveButton.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        Pair pair = (Pair) obj;
        ((Function5) aLambdaS134S1100000_8.l1).invoke(aLambdaS134S1100000_8.s0, pair.getFirst(), ((Triple) pair.getSecond()).getFirst(), ((Triple) pair.getSecond()).getSecond(), ((Triple) pair.getSecond()).getThird());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        IMLog.i("cache data");
        T t2 = ((Ref.ObjectRef) aLambdaS134S1100000_8.l1).element;
        Intrinsics.checkNotNull(t2);
        ((IntimateData) t2).setRequestTime(System.currentTimeMillis());
        T t3 = ((Ref.ObjectRef) aLambdaS134S1100000_8.l1).element;
        Intrinsics.checkNotNull(t3);
        ((IntimateData) t3).getIndexMap().clear();
        List<String> listLJJLIIIJLJLI = ((IntimateResponse) obj).LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS134S1100000_8.l1;
            int i = 0;
            for (Object obj2 : listLJJLIIIJLJLI) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Integer numValueOf = Integer.valueOf(i);
                T t4 = objectRef.element;
                Intrinsics.checkNotNull(t4);
                ((IntimateData) t4).getIndexMap().put(obj2, numValueOf);
                i = i2;
            }
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        T t5 = ((Ref.ObjectRef) aLambdaS134S1100000_8.l1).element;
        String str = aLambdaS134S1100000_8.s0;
        try {
            c1754050vdYLJ.LIZ.storeString(O.C("key_group_intimate_cache", str), GsonUtil.LJIIJJI(t5));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "segrint17d", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        String simpleName;
        String secUid;
        final List<IMMember> list = (List) obj;
        final ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (IMMember iMMember : list) {
                if (iMMember.getImUser() == null && (secUid = iMMember.getSecUid()) != null) {
                    arrayList.add(secUid);
                }
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS134S1100000_8.s0);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z = true;
        booleanRef.element = true;
        if (conversationLJII != null && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) {
            if (list == null || list.size() != conversationLJII.getMemberCount()) {
                z = false;
            }
            booleanRef.element = z;
        }
        if (!arrayList.isEmpty()) {
            UserRequestParam userRequestParam = new C0FF8().LIZ;
            userRequestParam.LJ = "GroupMemberManager-getGroupMemberListAndImUser2";
            userRequestParam.LIZLLL = arrayList;
            final String str = aLambdaS134S1100000_8.s0;
            final Function1 function1 = (Function1) aLambdaS134S1100000_8.l1;
            IMUserRepository.LJIILLIIL(userRequestParam, new Function1<List<? extends IMUser>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager$getGroupMemberListAndImUser2$list$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMUser> list2) {
                    String string;
                    String secUid2;
                    List<? extends IMUser> userList = list2;
                    Intrinsics.checkNotNullParameter(userList, "userList");
                    boolean z2 = true;
                    String simpleName2 = null;
                    if (!userList.isEmpty()) {
                        IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "getUserList, onSuccess", null);
                    }
                    HashMap map = new HashMap(userList.size());
                    HashMap map2 = new HashMap(userList.size());
                    for (IMUser iMUser : userList) {
                        map.put(iMUser.getUid(), iMUser);
                        map2.put(iMUser.getSecUid(), iMUser);
                    }
                    List<IMMember> list3 = list;
                    if (list3 != null) {
                        for (IMMember iMMember2 : list3) {
                            if (iMMember2.getImUser() == null) {
                                Member member = iMMember2.getMember();
                                if (member != null) {
                                    string = Long.valueOf(member.getUid()).toString();
                                } else {
                                    string = null;
                                }
                                IMUser iMUser2 = (IMUser) map.get(string);
                                if (iMUser2 == null) {
                                    Member member2 = iMMember2.getMember();
                                    if (member2 != null) {
                                        secUid2 = member2.getSecUid();
                                    } else {
                                        secUid2 = null;
                                    }
                                    iMUser2 = (IMUser) map2.get(secUid2);
                                }
                                iMMember2.setImUser(iMUser2);
                                if (iMUser2 == null) {
                                    z2 = false;
                                }
                            }
                        }
                    }
                    C1753040vbv c1753040vbv = C1753040vbv.LIZIZ;
                    String str2 = str;
                    Function1<List<? extends IMMember>, Unit> function12 = function1;
                    if (function12 != null) {
                        simpleName2 = function12.getClass().getSimpleName();
                    }
                    c1753040vbv.LIZLLL(str2, arrayList.size(), booleanRef.element, z2, simpleName2, System.currentTimeMillis() - jCurrentTimeMillis);
                    Function1<List<? extends IMMember>, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(list);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            C1753040vbv c1753040vbv = C1753040vbv.LIZIZ;
            String str2 = aLambdaS134S1100000_8.s0;
            Function1 function12 = (Function1) aLambdaS134S1100000_8.l1;
            if (function12 != null) {
                simpleName = function12.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            c1753040vbv.LIZLLL(str2, arrayList.size(), booleanRef.element, true, simpleName, System.currentTimeMillis() - jCurrentTimeMillis);
            Function1 function13 = (Function1) aLambdaS134S1100000_8.l1;
            if (function13 != null) {
                function13.invoke(list);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        List<IMMember> listLIZLLL;
        Member member;
        List list = (List) obj;
        ((GroupChatMemberListBlock) aLambdaS134S1100000_8.l1).I.clear();
        if (list != null) {
            ((GroupChatMemberListBlock) aLambdaS134S1100000_8.l1).I.addAll(list);
        }
        GroupChatMemberListBlock groupChatMemberListBlock = (GroupChatMemberListBlock) aLambdaS134S1100000_8.l1;
        ArrayList<IMMember> arrayList = groupChatMemberListBlock.I;
        groupChatMemberListBlock.A.clear();
        if (arrayList.size() > 0) {
            listLIZLLL = MemberListUtil.LIZLLL(arrayList, false);
        } else {
            listLIZLLL = arrayList;
        }
        if (arrayList.size() <= groupChatMemberListBlock.LJJIJL()) {
            groupChatMemberListBlock.A.addAll(listLIZLLL);
        } else {
            groupChatMemberListBlock.A.addAll(listLIZLLL.subList(0, groupChatMemberListBlock.LJJIJL()));
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS134S1100000_8.s0);
        if (conversationLJII != null && (member = conversationLJII.getMember()) != null && (member.getRole() == GroupRole.OWNER.getValue() || member.getRole() == GroupRole.MANAGER.getValue())) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LLIFFJFJJ(conversationLJII)) {
                GroupChatMemberListBlock groupChatMemberListBlock2 = (GroupChatMemberListBlock) aLambdaS134S1100000_8.l1;
                for (int size = groupChatMemberListBlock2.A.size() - groupChatMemberListBlock2.LJJIJL(); size > 0; size--) {
                    groupChatMemberListBlock2.A.remove(r1.size() - 1);
                }
                if (groupChatMemberListBlock2.I.size() >= groupChatMemberListBlock2.LJJIJL()) {
                    groupChatMemberListBlock2.A.set(groupChatMemberListBlock2.LJJIJL() - 2, groupChatMemberListBlock2.D);
                    groupChatMemberListBlock2.A.set(groupChatMemberListBlock2.LJJIJL() - 1, groupChatMemberListBlock2.C);
                } else if (groupChatMemberListBlock2.I.size() >= groupChatMemberListBlock2.LJJIJL() - 1) {
                    groupChatMemberListBlock2.A.set(groupChatMemberListBlock2.LJJIJL() - 2, groupChatMemberListBlock2.D);
                    groupChatMemberListBlock2.A.add(groupChatMemberListBlock2.C);
                } else {
                    groupChatMemberListBlock2.A.add(groupChatMemberListBlock2.D);
                    groupChatMemberListBlock2.A.add(groupChatMemberListBlock2.C);
                }
            } else {
                GroupChatMemberListBlock groupChatMemberListBlock3 = (GroupChatMemberListBlock) aLambdaS134S1100000_8.l1;
                for (int size2 = groupChatMemberListBlock3.A.size() - groupChatMemberListBlock3.LJJIJL(); size2 > 0; size2--) {
                    groupChatMemberListBlock3.A.remove(r1.size() - 1);
                }
                if (groupChatMemberListBlock3.I.size() >= groupChatMemberListBlock3.LJJIJL()) {
                    groupChatMemberListBlock3.A.set(groupChatMemberListBlock3.LJJIJL() - 1, groupChatMemberListBlock3.C);
                } else {
                    groupChatMemberListBlock3.A.add(groupChatMemberListBlock3.C);
                }
            }
        } else {
            GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LLIFFJFJJ(conversationLJII)) {
                GroupChatMemberListBlock groupChatMemberListBlock4 = (GroupChatMemberListBlock) aLambdaS134S1100000_8.l1;
                for (int size3 = groupChatMemberListBlock4.A.size() - groupChatMemberListBlock4.LJJIJL(); size3 > 0; size3--) {
                    groupChatMemberListBlock4.A.remove(r1.size() - 1);
                }
                if (groupChatMemberListBlock4.I.size() >= groupChatMemberListBlock4.LJJIJL()) {
                    groupChatMemberListBlock4.A.set(groupChatMemberListBlock4.LJJIJL() - 1, groupChatMemberListBlock4.D);
                } else {
                    groupChatMemberListBlock4.A.add(groupChatMemberListBlock4.D);
                }
            }
        }
        GroupChatMemberListBlock groupChatMemberListBlock5 = (GroupChatMemberListBlock) aLambdaS134S1100000_8.l1;
        GroupMemberHorizontalListAdapter groupMemberHorizontalListAdapter = groupChatMemberListBlock5.B;
        if (groupMemberHorizontalListAdapter != null) {
            ArrayList<IMMember> list2 = groupChatMemberListBlock5.A;
            Intrinsics.checkNotNullParameter(list2, "list");
            groupMemberHorizontalListAdapter.c = list2;
            groupMemberHorizontalListAdapter.notifyDataSetChanged();
        }
        ((GroupChatMemberListBlock) aLambdaS134S1100000_8.l1).LJJIJLIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS134S1100000_8 aLambdaS134S1100000_8, Object obj) {
        CheckMsgInfo checkMsgInfoLIZ;
        ChatRoomEnterType chatRoomEnterType;
        Long longOrNull;
        long jLongValue;
        Long longOrNull2;
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        if (callbackStatus instanceof C1070370dqq) {
            if (IMExtensionsKt.isNonNullOrEmpty(callbackStatus.LIZ())) {
                checkMsgInfoLIZ = C1389100m8v.LIZ(callbackStatus.LIZ);
            } else {
                checkMsgInfoLIZ = null;
            }
            C1070370dqq c1070370dqq = (C1070370dqq) callbackStatus;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1070370dqq.LIZJ);
            if (conversationLJII != null && conversationLJII.isSingleChat()) {
                chatRoomEnterType = ChatRoomEnterType.TypeFriend;
            } else {
                chatRoomEnterType = ChatRoomEnterType.TypeGroup;
            }
            if (((CallingInviteFiendBottomSheetFragmentV2) aLambdaS134S1100000_8.l1).getContext() != null) {
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                Context context = ((CallingInviteFiendBottomSheetFragmentV2) aLambdaS134S1100000_8.l1).getContext();
                C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
                c0lkr.LIZLLL = c1070370dqq.LIZJ;
                c0lkr.LJI = aLambdaS134S1100000_8.s0;
                c0lkr.LJII = "co_play";
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setEnterFromEnum(1);
                businessExtra.setNeedHalfScreen(true);
                businessExtra.setGroupCheckMsg(checkMsgInfoLIZ);
                c0lkr.LJIIIIZZ = businessExtra;
                iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                IMUser iMUserFromUser = IMUser.Companion.fromUser(C0FQE.LIZIZ());
                String str = ((CallingInviteFiendBottomSheetFragmentV2) aLambdaS134S1100000_8.l1).x;
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2 = (CallingInviteFiendBottomSheetFragmentV2) aLambdaS134S1100000_8.l1;
                    long jLongValue2 = longOrNull.longValue();
                    String uid = iMUserFromUser.getUid();
                    if (uid != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                        jLongValue = longOrNull2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Pair<Long, String> pair = new Pair<>(Long.valueOf(jLongValue), iMUserFromUser.getNickName());
                    ArrayList arrayList = new ArrayList();
                    String[] strArr = new String[1];
                    String str2 = c1070370dqq.LIZJ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    strArr[0] = str2;
                    callingInviteFiendBottomSheetFragmentV2.rW(pair, jLongValue2, arrayList, CollectionsKt__CollectionsKt.arrayListOf(strArr), false);
                }
            }
        } else if (callbackStatus instanceof C1838210xpI) {
            String strLIZ = callbackStatus.LIZ();
            Context contextLIZJ = C1740710vI2.LIZJ();
            if (strLIZ == null || StringsKt__StringsKt.isBlank(strLIZ)) {
                strLIZ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cc);
                Intrinsics.checkNotNull(strLIZ);
            }
            DuxToast.showText(contextLIZJ, strLIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(GroupAtMemberListViewModel groupAtMemberListViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupAtMemberListViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(CheckMsgInfo checkMsgInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = checkMsgInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(DuxAlertDialog duxAlertDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = duxAlertDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = callingInviteFriendViewModelV2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = callingInviteFiendBottomSheetFragmentV2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S1100000_8(List list, List<String> list2, String str) {
        super(1);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S1100000_8(WCDBDatabase wCDBDatabase, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = wCDBDatabase;
        this.s0 = str;
    }
}
