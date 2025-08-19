package kotlin.jvm.internal;

import X.C10EA;
import X.C10EI;
import X.C10EN;
import X.C112Y;
import X.C11AU;
import X.C19440310us;
import X.C194776112d;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningCommentBridgePresenter;
import com.bytedance.ies.ugc.aweme.book.model.BookCommentResp;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesApi;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesModel;
import com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes33.dex */
public class ALambdaS65S1300000_38 extends Lambda implements Function1 {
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S1300000_38 aLambdaS65S1300000_38, Object obj) {
        C10EI c10ei = ((C10EA) aLambdaS65S1300000_38.l1).LIZLLL;
        if (c10ei != null) {
            BookCommentResp bookCommentResp = new BookCommentResp(null, "", "");
            BookCommentResp bookCommentResp2 = (BookCommentResp) aLambdaS65S1300000_38.l2;
            String str = aLambdaS65S1300000_38.s0;
            bookCommentResp.status_code = bookCommentResp2.status_code;
            bookCommentResp.status_msg = bookCommentResp2.status_msg;
            bookCommentResp.setClickUidForFe(str);
            c10ei.LIZ = bookCommentResp;
        }
        LearningCommentBridgePresenter learningCommentBridgePresenter = (LearningCommentBridgePresenter) aLambdaS65S1300000_38.l3;
        C10EI c10ei2 = ((C10EA) aLambdaS65S1300000_38.l1).LIZLLL;
        learningCommentBridgePresenter.getClass();
        LearningCommentBridgePresenter.d0(c10ei2);
        C10EN.LIZLLL(1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S1300000_38 aLambdaS65S1300000_38, Object obj) {
        List list = (List) obj;
        if (list.size() < 15) {
            C194776112d.LJ(((FamiliarFriendSearchViewModel) aLambdaS65S1300000_38.l3).c, new ALambdaS163S1100000_38(aLambdaS65S1300000_38.s0, (List) aLambdaS65S1300000_38.l1, 14));
            FamiliarFriendSearchViewModel familiarFriendSearchViewModel = (FamiliarFriendSearchViewModel) aLambdaS65S1300000_38.l3;
            C112Y c112y = (C112Y) aLambdaS65S1300000_38.l2;
            Intrinsics.checkNotNull(list);
            FamiliarFriendSearchViewModel.dl1(familiarFriendSearchViewModel, c112y, list, false, 12);
        } else {
            C194776112d.LJ(((FamiliarFriendSearchViewModel) aLambdaS65S1300000_38.l3).c, new ALambdaS119S1200000_38(list, (List<IMUser>) aLambdaS65S1300000_38.s0, (String) aLambdaS65S1300000_38.l1, (List<String>) 5));
            C194776112d.LJ(((FamiliarFriendSearchViewModel) aLambdaS65S1300000_38.l3).d, AFLambdaS396S0000000_38.get$arr$(230));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S1300000_38 aLambdaS65S1300000_38, Object obj) {
        DuxPopupNotice.Builder show = (DuxPopupNotice.Builder) obj;
        Intrinsics.checkNotNullParameter(show, "$this$show");
        show.setLeftIcon(R.drawable.__res_0x7f082605);
        show.setLeftTitle((CharSequence) ((Ref.ObjectRef) aLambdaS65S1300000_38.l2).element);
        if (StringExtKt.isNotNullOrEmpty(aLambdaS65S1300000_38.s0)) {
            show.setRightTitle(((C11AU) aLambdaS65S1300000_38.l1).LIZ);
            show.setRightTextAttrs(AFLambdaS396S0000000_38.get$arr$(549));
            show.setRightIcon(R.drawable.__res_0x7f082603);
            show.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(415));
            show.setRightAction(new ALambdaS163S1100000_38((AnchorPermissionChecker) aLambdaS65S1300000_38.l3, aLambdaS65S1300000_38.s0, 17));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0FyV] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesApi] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S1300000_38 aLambdaS65S1300000_38, Object obj) {
        final int i;
        final ?? EmptyList;
        final ?? EmptyList2;
        String uid;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SyncContactFriendNamesModel syncContactFriendNamesModel = (SyncContactFriendNamesModel) aLambdaS65S1300000_38.l3;
        List list = (List) aLambdaS65S1300000_38.l1;
        Set set = (Set) aLambdaS65S1300000_38.l2;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            i = 1;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            User user = (User) next;
            if (CollectionsKt___CollectionsKt.contains(set, user.getUid()) && (uid = user.getUid()) != null && StringsKt__StringNumberConversionsKt.toLongOrNull(uid) != null) {
                arrayList.add(next);
            }
        }
        syncContactFriendNamesModel.d = arrayList;
        List<UserLiteStruct> list2 = ((SyncContactFriendNamesModel) aLambdaS65S1300000_38.l3).d;
        if (list2 != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<UserLiteStruct> it3 = list2.iterator();
            while (it3.hasNext()) {
                String uid2 = it3.next().getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                EmptyList.add(uid2);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<UserLiteStruct> list3 = ((SyncContactFriendNamesModel) aLambdaS65S1300000_38.l3).d;
        if (list3 != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<UserLiteStruct> it4 = list3.iterator();
            while (it4.hasNext()) {
                String strLIZ = C19440310us.LIZ(it4.next().mkey);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                EmptyList2.add(strLIZ);
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        SyncContactFriendNamesApi.LIZ.getClass();
        ?? r2 = (SyncContactFriendNamesApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SyncContactFriendNamesApi.class);
        if (r2 == 0) {
            return null;
        }
        final String str = aLambdaS65S1300000_38.s0;
        return r2.setContactFriendRemarks(new Object(EmptyList, EmptyList2, i, str) { // from class: X.0FyV

            @SerializedName("user_ids")
            public final List<String> LIZ;

            @SerializedName("remark_names")
            public final List<String> LIZIZ;

            @SerializedName("name_source")
            public final int LIZJ;

            @SerializedName("enter_from")
            public final String LIZLLL;

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (!(obj2 instanceof C411760FyV)) {
                    return false;
                }
                C411760FyV c411760FyV = (C411760FyV) obj2;
                return Intrinsics.areEqual(this.LIZ, c411760FyV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c411760FyV.LIZIZ) && this.LIZJ == c411760FyV.LIZJ && Intrinsics.areEqual(this.LIZLLL, c411760FyV.LIZLLL);
            }

            public final int hashCode() {
                List<String> list4 = this.LIZ;
                int iHashCode = (list4 == null ? 0 : list4.hashCode()) * 31;
                List<String> list5 = this.LIZIZ;
                return ((((iHashCode + (list5 != null ? list5.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SetFriendRemarksRequestParams(userIds=");
                sb.append(this.LIZ);
                sb.append(", remarkNames=");
                sb.append(this.LIZIZ);
                sb.append(", nameSource=");
                sb.append(this.LIZJ);
                sb.append(", enterFrom=");
                sb.append(this.LIZLLL);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(str, "enterFrom");
                this.LIZ = EmptyList;
                this.LIZIZ = EmptyList2;
                this.LIZJ = i;
                this.LIZLLL = str;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S1300000_38(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, String str, C11AU c11au, AnchorPermissionChecker anchorPermissionChecker) {
        super(1);
        this.$t = anchorPermissionChecker;
        this.l2 = objectRef;
        this.s0 = objectRef2;
        this.l1 = str;
        this.l3 = c11au;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S1300000_38(C10EA c10ea, LearningCommentBridgePresenter learningCommentBridgePresenter, BookCommentResp bookCommentResp, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c10ea;
        this.l3 = learningCommentBridgePresenter;
        this.l2 = bookCommentResp;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S1300000_38(SyncContactFriendNamesModel syncContactFriendNamesModel, SyncContactFriendNamesModel syncContactFriendNamesModel2, List<UserLiteStruct> list, String str, Set<String> set) {
        super(1);
        this.$t = set;
        this.l3 = syncContactFriendNamesModel;
        this.l1 = syncContactFriendNamesModel2;
        this.s0 = list;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S1300000_38(FamiliarFriendSearchViewModel familiarFriendSearchViewModel, FamiliarFriendSearchViewModel familiarFriendSearchViewModel2, C112Y c112y, String str, List<String> list) {
        super(1);
        this.$t = list;
        this.l3 = familiarFriendSearchViewModel;
        this.l2 = familiarFriendSearchViewModel2;
        this.s0 = c112y;
        this.l1 = str;
    }
}
