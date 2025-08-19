package kotlin.jvm.internal;

import X.AnonymousClass0974;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1836420xmP;
import X.C1838840xqJ;
import X.C568800MCl;
import X.InterfaceC1836980xnJ;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.kmp.live.room.media.MediaTopAreaElementKt$rowOne$1;
import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S1400000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public class ALambdaS41S1300000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S1300000_8 aLambdaS41S1300000_8, Object obj) {
        ((Number) obj).intValue();
        ((AnonymousClass0974) aLambdaS41S1300000_8.l3).setValue(aLambdaS41S1300000_8.s0);
        ((AnonymousClass0974) aLambdaS41S1300000_8.l1).setValue(Boolean.valueOf(false));
        MediaTopAreaElementKt$rowOne$1.invoke$lambda$0((Lazy) aLambdaS41S1300000_8.l2).j = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S1300000_8 aLambdaS41S1300000_8, Object obj) {
        String uid;
        Long longOrNull;
        List<IMUser> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final ArrayList arrayList = new ArrayList();
        for (IMUser iMUser : it) {
            if (iMUser.getFollowStatus() == 2 && (uid = iMUser.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                arrayList.add(longOrNull);
            }
        }
        List list = (List) aLambdaS41S1300000_8.l2;
        final ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!arrayList.contains(Long.valueOf(((Number) obj2).longValue()))) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
            AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(aLambdaS41S1300000_8.s0);
            final RecommendGroupInviteViewModel recommendGroupInviteViewModel = (RecommendGroupInviteViewModel) aLambdaS41S1300000_8.l3;
            final Context context = (Context) aLambdaS41S1300000_8.l1;
            addGroupMemberParams.LIZ(C1836420xmP.LIZ(6, C568800MCl.LIZLLL(), null));
            addGroupMemberParams.LIZJ(arrayList);
            addGroupMemberParams.LJII("RecommendGroupInviteViewModel");
            addGroupMemberParams.LJI("group_recommend_group_invite");
            addGroupMemberParams.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0Fd6
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    RecommendGroupInviteViewModel recommendGroupInviteViewModel2 = recommendGroupInviteViewModel;
                    Context context2 = context;
                    recommendGroupInviteViewModel2.getClass();
                    RecommendGroupInviteViewModel.cl1(context2);
                    C1835800xlP.LJ(C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true), iMError);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj3) {
                    RecommendGroupInviteViewModel recommendGroupInviteViewModel2 = recommendGroupInviteViewModel;
                    Context context2 = context;
                    List<Long> list2 = arrayList2;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(String.valueOf(((Number) it2.next()).longValue()));
                    }
                    recommendGroupInviteViewModel2.fl1(R.string.__res_0x7f1140ea, 0, context2, arrayList3);
                    RecommendGroupInviteViewModel recommendGroupInviteViewModel3 = recommendGroupInviteViewModel;
                    Context context3 = context;
                    recommendGroupInviteViewModel3.getClass();
                    RecommendGroupInviteViewModel.cl1(context3);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(List<? extends Member> list2, IMError iMError) throws Resources.NotFoundException {
                    String checkMsg;
                    Integer statusCode;
                    final String conversationId;
                    Integer statusCode2;
                    String string;
                    RecommendGroupInviteViewModel recommendGroupInviteViewModel2 = recommendGroupInviteViewModel;
                    Context context2 = context;
                    recommendGroupInviteViewModel2.getClass();
                    RecommendGroupInviteViewModel.cl1(context2);
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    } else {
                        checkMsg = null;
                    }
                    CheckMsgInfo checkMsgInfo = (CheckMsgInfo) C0K4F.LIZIZ(CheckMsgInfo.class, checkMsg);
                    int size = 0;
                    if (checkMsgInfo == null || ((statusCode = checkMsgInfo.getStatusCode()) != null && statusCode.intValue() == 0)) {
                        RecommendGroupInviteViewModel recommendGroupInviteViewModel3 = recommendGroupInviteViewModel;
                        Context context3 = context;
                        List<Long> list3 = arrayList2;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(String.valueOf(((Number) it2.next()).longValue()));
                        }
                        recommendGroupInviteViewModel3.fl1(R.string.__res_0x7f1140ea, 0, context3, arrayList3);
                        return;
                    }
                    C1835800xlP.LJ(checkMsgInfo, iMError);
                    final RecommendGroupInviteViewModel recommendGroupInviteViewModel4 = recommendGroupInviteViewModel;
                    final Context context4 = context;
                    List<Long> list4 = arrayList;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(String.valueOf(((Number) it3.next()).longValue()));
                    }
                    List<Long> list5 = arrayList2;
                    final ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                    Iterator<T> it4 = list5.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(String.valueOf(((Number) it4.next()).longValue()));
                    }
                    SessionInfo sessionInfo = recommendGroupInviteViewModel4.d;
                    if (sessionInfo != null && (conversationId = sessionInfo.getConversationId()) != null) {
                        Integer statusCode3 = checkMsgInfo.getStatusCode();
                        if (statusCode3 != null && statusCode3.intValue() == 7508) {
                            ALambdaS15S1400000_8 aLambdaS15S1400000_8 = new ALambdaS15S1400000_8(recommendGroupInviteViewModel4, (RecommendGroupInviteViewModel) conversationId, (String) context4, (Context) arrayList4, (List<String>) arrayList5, (List<String>) 1);
                            String string2 = context4.getString(R.string.__res_0x7f11433a);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            RecommendGroupInviteViewModel.kl1(context4, string2, aLambdaS15S1400000_8);
                            return;
                        }
                        Integer statusCode4 = checkMsgInfo.getStatusCode();
                        if ((statusCode4 == null || statusCode4.intValue() != 7511) && ((statusCode2 = checkMsgInfo.getStatusCode()) == null || statusCode2.intValue() != 7504)) {
                            List<IMUser> invalidMembers = checkMsgInfo.getInvalidMembers();
                            if (invalidMembers != null) {
                                size = invalidMembers.size();
                            }
                            recommendGroupInviteViewModel4.fl1(R.string.__res_0x7f114343, size, context4, arrayList5);
                            return;
                        }
                        List<IMUser> invalidMembers2 = checkMsgInfo.getInvalidMembers();
                        if (invalidMembers2 == null || invalidMembers2.isEmpty()) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        for (IMUser iMUser2 : invalidMembers2) {
                            C0FF8 c0ff8 = new C0FF8();
                            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                            c0ff8.LIZ.LJ = "RecommendGroupInviteViewModel-parseCheckMsg";
                            c0ff8.LIZ.LIZ = iMUser2.getUid();
                            String secUid = iMUser2.getSecUid();
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LIZIZ = secUid;
                            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                            if (iMUserLJJ != null) {
                                sb.append(C1729700v0H.LJIILL(iMUserLJJ, true, "contact.name", null));
                                sb.append("、");
                            } else {
                                sb.append(iMUser2.getDisplayName());
                                sb.append("、");
                            }
                        }
                        if (sb.length() > 0) {
                            sb.setLength(sb.length() - 1);
                        }
                        if (invalidMembers2.size() > 1) {
                            string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb.toString(), Integer.valueOf(invalidMembers2.size()));
                        } else {
                            string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb.toString());
                        }
                        Intrinsics.checkNotNull(string);
                        final ArrayList arrayList6 = new ArrayList();
                        Iterator<T> it5 = invalidMembers2.iterator();
                        while (it5.hasNext()) {
                            String uid2 = ((IMUser) it5.next()).getUid();
                            if (uid2 != null) {
                                arrayList6.add(uid2);
                            }
                        }
                        final ArrayList arrayList7 = new ArrayList();
                        arrayList7.addAll(arrayList6);
                        arrayList7.addAll(arrayList5);
                        RecommendGroupInviteViewModel.kl1(context4, string, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel$parseCheckMsg$2$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                int size2 = 0;
                                if (bool.booleanValue() && C1748690vUu.LIZIZ(arrayList7)) {
                                    InterfaceC1836980xnJ interfaceC1836980xnJJoin2 = C1838840xqJ.LIZIZ.join();
                                    String str = conversationId;
                                    if (str == null) {
                                        str = "";
                                    }
                                    interfaceC1836980xnJJoin2.LJIIIZ(str, arrayList7, false, 0, null, null);
                                    C1745020vOz.LJII(context4, R.string.__res_0x7f114343, 0, 12);
                                    recommendGroupInviteViewModel4.el1();
                                    recommendGroupInviteViewModel4.hl1(arrayList7.size(), null);
                                } else {
                                    List<String> list6 = arrayList6;
                                    if (list6 != null) {
                                        size2 = list6.size();
                                    }
                                    recommendGroupInviteViewModel4.fl1(R.string.__res_0x7f114341, size2, context4, arrayList5);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            };
            interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
        } else {
            RecommendGroupInviteViewModel recommendGroupInviteViewModel2 = (RecommendGroupInviteViewModel) aLambdaS41S1300000_8.l3;
            Context context2 = (Context) aLambdaS41S1300000_8.l1;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(String.valueOf(((Number) it2.next()).longValue()));
            }
            recommendGroupInviteViewModel2.fl1(R.string.__res_0x7f1140ea, 0, context2, arrayList3);
            RecommendGroupInviteViewModel recommendGroupInviteViewModel3 = (RecommendGroupInviteViewModel) aLambdaS41S1300000_8.l3;
            Context context3 = (Context) aLambdaS41S1300000_8.l1;
            recommendGroupInviteViewModel3.getClass();
            RecommendGroupInviteViewModel.cl1(context3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S1300000_8 aLambdaS41S1300000_8, Object obj) {
        long jLongValue;
        String str;
        List uidList = (List) obj;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        List list = (List) aLambdaS41S1300000_8.l2;
        String str2 = aLambdaS41S1300000_8.s0;
        List list2 = (List) aLambdaS41S1300000_8.l1;
        CallingInviteFiendLandScapeFragmentV2 callingInviteFiendLandScapeFragmentV2 = (CallingInviteFiendLandScapeFragmentV2) aLambdaS41S1300000_8.l3;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Pair pair = (Pair) obj2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(uidList, 10));
            Iterator it = uidList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Number) ((Pair) it.next()).getFirst()).longValue()));
            }
            if (true ^ arrayList2.contains(pair.getFirst())) {
                arrayList.add(obj2);
            }
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String str3 = ((CallingInviteFriendViewModelV2) callingInviteFiendLandScapeFragmentV2.UV()).M;
        if (str3 != null && str3.length() != 0) {
            str = "avatar";
        } else {
            str = null;
        }
        RtcChatCallHelper.LJFF(jLongValue, arrayList, list2, str, callingInviteFiendLandScapeFragmentV2.z, new ALambdaS839S0100000_8(callingInviteFiendLandScapeFragmentV2, 259));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S1300000_8(List list, List<Long> list2, String str, RecommendGroupInviteViewModel recommendGroupInviteViewModel, Context context) {
        super(1);
        this.$t = context;
        this.l2 = list;
        this.s0 = list2;
        this.l3 = str;
        this.l1 = recommendGroupInviteViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S1300000_8(String str, String str2, AnonymousClass0974<String> anonymousClass0974, AnonymousClass0974<Boolean> anonymousClass09742, Lazy<MediaTopAreaViewModel> lazy) {
        super(1);
        this.$t = lazy;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = anonymousClass0974;
        this.l2 = anonymousClass09742;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S1300000_8(List list, List<Pair<Long, String>> list2, String str, List<String> list3, CallingInviteFiendLandScapeFragmentV2 callingInviteFiendLandScapeFragmentV2) {
        super(1);
        this.$t = callingInviteFiendLandScapeFragmentV2;
        this.l2 = list;
        this.s0 = list2;
        this.l1 = str;
        this.l3 = list3;
    }
}
