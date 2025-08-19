package kotlin.jvm.internal;

import X.C0G0B;
import X.C0G0O;
import X.C0WDV;
import X.C0XKX;
import X.C10HR;
import X.C10JW;
import X.C10O4;
import X.C10O6;
import X.C10O7;
import X.C10O8;
import X.C10O9;
import X.C1212670hYM;
import X.C1326640kWB;
import X.C19269810Kf;
import X.C19270510Km;
import X.C19270610Kn;
import X.C19270810Kp;
import X.C19279610Nz;
import X.C19314710ac;
import X.C19315010af;
import X.C19347510fu;
import X.C19347910fy;
import X.C19348710g6;
import X.C19386010m7;
import X.C19387110mI;
import X.C19387210mJ;
import X.C19387910mQ;
import X.C19440410ut;
import X.C194777112e;
import X.C1975507hm;
import X.C20218513x6;
import X.C407640Frr;
import X.C415510GAw;
import X.C415520GAx;
import X.C439301ga;
import X.C851330XLc;
import X.C931360aEd;
import Y.AConsumerS125S0100000_38;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizlogic.follow.greeting.GreetApi;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import com.ss.android.ugc.aweme.experiment.ProfileMainSelfRequestOpt;
import com.ss.android.ugc.aweme.experiment.ProfileSingleUserPageRequestOpt;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommenduser.RecUserCardResp;
import com.ss.android.ugc.aweme.feed.recommenduser.single.RecUserSingleCardViewModel;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsAwemeSearchKeywordFragment;
import com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel;
import com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.api.CollectTabCategoryResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public class ALambdaS163S1100000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(FlsAwemeSearchKeywordFragment flsAwemeSearchKeywordFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = flsAwemeSearchKeywordFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(String str, C10O8 c10o8, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c10o8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(String str, User user, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(String str, List list, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1100000_38(String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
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
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        List updateFooterInserted = (List) obj;
        Intrinsics.checkNotNullParameter(updateFooterInserted, "$this$updateFooterInserted");
        updateFooterInserted.add(new C0XKX(7, ((FollowingRelationViewModel) aLambdaS163S1100000_38.l1).a.LIZJ, aLambdaS163S1100000_38.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        List updateFooterInserted = (List) obj;
        Intrinsics.checkNotNullParameter(updateFooterInserted, "$this$updateFooterInserted");
        updateFooterInserted.add(new C0XKX(12, ((FollowingRelationViewModel) aLambdaS163S1100000_38.l1).a.LIZJ, aLambdaS163S1100000_38.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        FlsAwemeSearchKeywordFragment flsAwemeSearchKeywordFragment = (FlsAwemeSearchKeywordFragment) aLambdaS163S1100000_38.l1;
        flsAwemeSearchKeywordFragment.h = false;
        String str = aLambdaS163S1100000_38.s0;
        flsAwemeSearchKeywordFragment.getClass();
        if (!Intrinsics.areEqual(flsAwemeSearchKeywordFragment.j, str)) {
            flsAwemeSearchKeywordFragment.uV(flsAwemeSearchKeywordFragment.j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        List updateFooterInserted = (List) obj;
        Intrinsics.checkNotNullParameter(updateFooterInserted, "$this$updateFooterInserted");
        updateFooterInserted.add(new C0XKX(11, ((FollowerRelationViewModel) aLambdaS163S1100000_38.l1).a.LIZJ, aLambdaS163S1100000_38.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        List updateFooterInserted = (List) obj;
        Intrinsics.checkNotNullParameter(updateFooterInserted, "$this$updateFooterInserted");
        updateFooterInserted.add(new C0XKX(12, ((FollowingRelationViewModel) aLambdaS163S1100000_38.l1).a.LIZJ, aLambdaS163S1100000_38.s0));
        updateFooterInserted.add(new C0XKX(((FollowingRelationViewModel) aLambdaS163S1100000_38.l1).a.LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(new C194777112e(0), aLambdaS163S1100000_38.s0, 0L, false, false, false, false, false, false, false, (List) aLambdaS163S1100000_38.l1, null, 1422);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        return C194777112e.LIZ(new C194777112e(0), aLambdaS163S1100000_38.s0, 0L, true, false, false, true, false, false, false, (List) aLambdaS163S1100000_38.l1, null, 1418);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((AnchorPermissionChecker) aLambdaS163S1100000_38.l1).LIZ, aLambdaS163S1100000_38.s0);
        smartRouteBuildRoute.withAnimation(R.anim.bottom_in, 0);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        C19314710ac build = (C19314710ac) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        String str = aLambdaS163S1100000_38.s0;
        build.LIZ = str;
        build.LIZIZ = new ALambdaS214S1100000_38(str, (User) aLambdaS163S1100000_38.l1, 0);
        build.LIZJ = new ALambdaS163S1100000_38((User) aLambdaS163S1100000_38.l1, aLambdaS163S1100000_38.s0, 1);
        build.LIZLLL = new ALambdaS214S1100000_38(aLambdaS163S1100000_38.s0, (User) aLambdaS163S1100000_38.l1, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) throws SQLException {
        SQLiteStatement sQLiteStatementCompileStatement = ((SQLiteDatabase) obj).compileStatement(aLambdaS163S1100000_38.s0);
        for (C19440410ut c19440410ut : (List) aLambdaS163S1100000_38.l1) {
            sQLiteStatementCompileStatement.bindString(1, CommonUtilsKt.LJ(c19440410ut.LIZ));
            sQLiteStatementCompileStatement.bindString(2, CommonUtilsKt.LJ(c19440410ut.LIZIZ));
            sQLiteStatementCompileStatement.bindString(3, CommonUtilsKt.LJ(c19440410ut.LIZJ));
            sQLiteStatementCompileStatement.executeInsert();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        String secUid;
        String uid;
        String secUid2;
        C415520GAx it = (C415520GAx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        User userFV = ((MyPandaFragment) aLambdaS163S1100000_38.l1).FV();
        String uid2 = null;
        if (userFV != null) {
            secUid = userFV.getSecUid();
        } else {
            secUid = null;
        }
        User userFV2 = ((MyPandaFragment) aLambdaS163S1100000_38.l1).FV();
        if (userFV2 != null) {
            uid = userFV2.getUid();
        } else {
            uid = null;
        }
        String str = aLambdaS163S1100000_38.s0;
        if (!ProfileMainSelfRequestOpt.LIZ()) {
            return null;
        }
        C19386010m7 c19386010m7 = C19347910fy.LIZ;
        if (c19386010m7.LIZLLL(secUid, uid) && (TextUtils.equals("MyProfileFragment_refreshData", str) || TextUtils.equals("MyProfileFragment_initData_sendRequest", str))) {
            User userFV3 = ((MyPandaFragment) aLambdaS163S1100000_38.l1).FV();
            if (userFV3 != null) {
                secUid2 = userFV3.getSecUid();
            } else {
                secUid2 = null;
            }
            User userFV4 = ((MyPandaFragment) aLambdaS163S1100000_38.l1).FV();
            if (userFV4 != null) {
                uid2 = userFV4.getUid();
            }
            return C19347910fy.LIZ.LIZIZ(secUid2, uid2);
        }
        c19386010m7.LIZIZ.LIZIZ(c19386010m7.LIZ);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        C415510GAw it = (C415510GAw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19348710g6 c19348710g6 = ((UserPandaFragment) aLambdaS163S1100000_38.l1).N;
        String str = c19348710g6.LJJIJ;
        String str2 = c19348710g6.LJJIIZI;
        String str3 = aLambdaS163S1100000_38.s0;
        if (C1975507hm.LIZ()) {
            if (ProfilePreloadHelper.LJII(str, str2) && TextUtils.equals("UserProfileFragment_initUserData", str3)) {
                return ProfilePreloadHelper.LJ();
            }
            ProfilePreloadHelper.LJIIIIZZ();
        }
        UserPandaFragment userPandaFragment = (UserPandaFragment) aLambdaS163S1100000_38.l1;
        C19348710g6 c19348710g62 = userPandaFragment.N;
        String str4 = c19348710g62.LJJIJ;
        String str5 = c19348710g62.LJJIIZI;
        String str6 = aLambdaS163S1100000_38.s0;
        if (ProfileSingleUserPageRequestOpt.LIZ() && (userPandaFragment.getActivity() instanceof UserProfileActivity)) {
            C19386010m7 c19386010m7 = C19347510fu.LIZ;
            if (c19386010m7.LIZLLL(str4, str5) && TextUtils.equals("UserProfileFragment_initUserData", str6)) {
                C19348710g6 c19348710g63 = ((UserPandaFragment) aLambdaS163S1100000_38.l1).N;
                return C19347510fu.LIZ.LIZIZ(c19348710g63.LJJIJ, c19348710g63.LJJIIZI);
            }
            c19386010m7.LIZIZ.LIZIZ(c19386010m7.LIZ);
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        CollectCategoryViewModel.Companion companion = CollectCategoryViewModel.b;
        List<C19269810Kf> listLJJLIIJ = ((CollectTabCategoryResponse) obj).LJJLIIJ();
        if (listLJJLIIJ == null) {
            listLJJLIIJ = CollectionsKt__CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJLIIJ);
        companion.getClass();
        List listLIZ = CollectCategoryViewModel.Companion.LIZ(mutableList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preReqSubTabList...result = ");
        sb.append(C931360aEd.LJI(listLIZ));
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        String str = aLambdaS163S1100000_38.s0;
        Intrinsics.checkNotNull(str);
        CollectCategoryViewModel.Companion.LJ(str, listLIZ);
        Function1 function1 = (Function1) aLambdaS163S1100000_38.l1;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        String strLIZ;
        C19270510Km c19270510Km = (C19270510Km) obj;
        FlsAwemeSearchKeywordFragment flsAwemeSearchKeywordFragment = (FlsAwemeSearchKeywordFragment) aLambdaS163S1100000_38.l1;
        C19270610Kn c19270610KnLIZ = c19270510Km.LIZ();
        if (c19270610KnLIZ == null || (strLIZ = c19270610KnLIZ.LIZ()) == null) {
            strLIZ = "";
        }
        flsAwemeSearchKeywordFragment.k = strLIZ;
        List<C0WDV> listLIZIZ = c19270510Km.LIZIZ();
        if (listLIZIZ != null) {
            FlsAwemeSearchKeywordFragment flsAwemeSearchKeywordFragment2 = (FlsAwemeSearchKeywordFragment) aLambdaS163S1100000_38.l1;
            String searchKeyWord = aLambdaS163S1100000_38.s0;
            C19270810Kp c19270810Kp = flsAwemeSearchKeywordFragment2.e;
            if (c19270810Kp != null) {
                String imprId = flsAwemeSearchKeywordFragment2.k;
                Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
                Intrinsics.checkNotNullParameter(imprId, "imprId");
                c19270810Kp.f = imprId;
                c19270810Kp.d = listLIZIZ;
                c19270810Kp.e = searchKeyWord;
                c19270810Kp.notifyDataSetChanged();
            }
        }
        FlsAwemeSearchKeywordFragment flsAwemeSearchKeywordFragment3 = (FlsAwemeSearchKeywordFragment) aLambdaS163S1100000_38.l1;
        flsAwemeSearchKeywordFragment3.h = false;
        String str = aLambdaS163S1100000_38.s0;
        flsAwemeSearchKeywordFragment3.getClass();
        if (!Intrinsics.areEqual(flsAwemeSearchKeywordFragment3.j, str)) {
            flsAwemeSearchKeywordFragment3.uV(flsAwemeSearchKeywordFragment3.j);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        User user = (User) aLambdaS163S1100000_38.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveGreetingContent: content=");
        sb.append(str);
        ALog.i("FamiliarGreetingManager", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.isBlank(str)) {
            C1212670hYM.LIZIZ("content is blank!");
        } else {
            if (!StringsKt__StringsKt.isBlank(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("familiar_greeting_");
                sb2.append(AccountProxyService.userService().getCurUserId());
                Keva repo = Keva.getRepo(StringBuilderCache.release(sb2));
                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                repo.storeString("greeting_content", str);
            }
            C0G0B.LIZ(((GreetApi) C0G0O.LIZIZ.create(GreetApi.class)).greet(user.getUid(), user.getSecUid(), str, 0)).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(263), 17), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(188), 17));
        }
        C19315010af.LIZJ(aLambdaS163S1100000_38.s0, ((User) aLambdaS163S1100000_38.l1).getUid(), "send");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        String uid;
        String uid2;
        CollectTabCategoryResponse collectTabCategoryResponse = (CollectTabCategoryResponse) obj;
        CollectCategoryViewModel.Companion companion = CollectCategoryViewModel.b;
        List<C19269810Kf> listLJJLIIJ = collectTabCategoryResponse.LJJLIIJ();
        if (listLJJLIIJ == null) {
            listLJJLIIJ = CollectionsKt__CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJLIIJ);
        companion.getClass();
        List listLIZ = CollectCategoryViewModel.Companion.LIZ(mutableList);
        CollectCategoryViewModel.Companion.LJ(aLambdaS163S1100000_38.s0, listLIZ);
        Function1<? super C10O7, Unit> function1 = ((C10O8) aLambdaS163S1100000_38.l1).LIZ;
        if (function1 != null) {
            function1.invoke(new C10O7(CollectCategoryViewModel.State.ON_SUCCESS, listLIZ, collectTabCategoryResponse.status_code, collectTabCategoryResponse.LJJLIIIJLJLI()));
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C19269810Kf) it.next()).LIZ()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCategoryData success result=");
        sb.append(arrayList);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(aLambdaS163S1100000_38.s0)) {
            User user = C10HR.LIZ;
            String str = "";
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            if (!TextUtils.isEmpty(uid)) {
                String str2 = aLambdaS163S1100000_38.s0;
                User user2 = C10HR.LIZ;
                if (user2 != null && (uid2 = user2.getUid()) != null) {
                    str = uid2;
                }
                if (TextUtils.equals(str2, str)) {
                    C1326640kWB.LIZJ(collectTabCategoryResponse.LJJLIIIJLLLLLLLZ());
                    EventBusWrapper.post(new C19279610Nz());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        String uid;
        String uid2;
        ArrayList arrayList;
        CollectTabCategoryResponse collectTabCategoryResponse = (CollectTabCategoryResponse) obj;
        CollectCategoryViewModel.Companion companion = CollectCategoryViewModel.b;
        List<C10O4> listLJJLJ = collectTabCategoryResponse.LJJLJ();
        if (listLJJLJ == null) {
            listLJJLJ = CollectionsKt__CollectionsKt.emptyList();
        }
        List<C10O4> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJLJ);
        companion.getClass();
        for (C10O4 c10o4 : mutableList) {
            List<C19269810Kf> listLIZJ = c10o4.LIZJ();
            if (listLIZJ != null) {
                CollectCategoryViewModel.Companion companion2 = CollectCategoryViewModel.b;
                List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ);
                companion2.getClass();
                c10o4.LJ(CollectCategoryViewModel.Companion.LIZ(mutableList2));
            }
        }
        Function1<? super C10O6, Unit> function1 = ((C10O9) aLambdaS163S1100000_38.l1).LIZ;
        if (function1 != null) {
            function1.invoke(new C10O6(CollectCategoryViewModel.State.ON_SUCCESS, mutableList, collectTabCategoryResponse.status_code, collectTabCategoryResponse.LJJLIIIJLJLI()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            List<C19269810Kf> listLIZJ2 = ((C10O4) it.next()).LIZJ();
            if (listLIZJ2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ2, 10));
                Iterator<T> it2 = listLIZJ2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((C19269810Kf) it2.next()).LIZ()));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(arrayList);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCategoryData success result=");
        sb.append(arrayList2);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(aLambdaS163S1100000_38.s0)) {
            User user = C10HR.LIZ;
            String str = "";
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            if (!TextUtils.isEmpty(uid)) {
                String str2 = aLambdaS163S1100000_38.s0;
                User user2 = C10HR.LIZ;
                if (user2 != null && (uid2 = user2.getUid()) != null) {
                    str = uid2;
                }
                if (TextUtils.equals(str2, str)) {
                    C1326640kWB.LIZJ(collectTabCategoryResponse.LJJLIIIJLLLLLLLZ());
                    EventBusWrapper.post(new C19279610Nz());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS163S1100000_38 aLambdaS163S1100000_38, Object obj) {
        List<C439301ga> items;
        List<C439301ga> items2;
        boolean zBooleanValue;
        String str;
        RecUserCardResp recUserCardResp = (RecUserCardResp) obj;
        if (recUserCardResp != null && (items2 = recUserCardResp.getItems()) != null && !items2.isEmpty()) {
            List<C439301ga> items3 = recUserCardResp.getItems();
            Intrinsics.checkNotNull(items3);
            for (C439301ga c439301ga : items3) {
                BaseResponse.ServerTimeExtra serverTimeExtra = recUserCardResp.extra;
                if (serverTimeExtra != null) {
                    str = serverTimeExtra.logid;
                } else {
                    str = null;
                }
                if (c439301ga != null) {
                    User userLIZIZ = c439301ga.LIZIZ();
                    if (userLIZIZ != null) {
                        userLIZIZ.setRequestId(str);
                    }
                    List<Aweme> listLIZ = c439301ga.LIZ();
                    if (listLIZ != null) {
                        Iterator<T> it = listLIZ.iterator();
                        while (it.hasNext()) {
                            ((Aweme) it.next()).setRequestId(str);
                        }
                    }
                }
            }
            C407640Frr c407640Frr = ((RecUserSingleCardViewModel) aLambdaS163S1100000_38.l1).h;
            List<C439301ga> items4 = recUserCardResp.getItems();
            if (items4 == null) {
                items4 = CollectionsKt__CollectionsKt.emptyList();
            }
            c407640Frr.getClass();
            Intrinsics.checkNotNullParameter(items4, "<set-?>");
            c407640Frr.LIZ = items4;
            Boolean hasMore = recUserCardResp.getHasMore();
            if (hasMore != null) {
                zBooleanValue = hasMore.booleanValue();
            } else {
                zBooleanValue = true;
            }
            c407640Frr.LIZJ = zBooleanValue;
            RecUserSingleCardViewModel recUserSingleCardViewModel = (RecUserSingleCardViewModel) aLambdaS163S1100000_38.l1;
            recUserSingleCardViewModel.d = -1;
            recUserSingleCardViewModel.i.clear();
            recUserSingleCardViewModel.j.clear();
            RecUserSingleCardViewModel recUserSingleCardViewModel2 = (RecUserSingleCardViewModel) aLambdaS163S1100000_38.l1;
            recUserSingleCardViewModel2.b.setValue(new C19387110mI(new C851330XLc(recUserSingleCardViewModel2.Yk1(), ((RecUserSingleCardViewModel) aLambdaS163S1100000_38.l1).h.LIZJ, true, 1)));
        } else {
            CrashlyticsWrapper.log("RecUserSingleCardViewModel", "refresh: is resp null");
            ((RecUserSingleCardViewModel) aLambdaS163S1100000_38.l1).b.setValue(new C19387210mJ(new Throwable("is resp null")));
        }
        if (Intrinsics.areEqual(aLambdaS163S1100000_38.s0, C20218513x6.LIZ) && (recUserCardResp == null || (items = recUserCardResp.getItems()) == null || items.isEmpty())) {
            EventBusWrapper.post(new C19387910mQ(false));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(User user, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = user;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1100000_38(FollowerRelationViewModel followerRelationViewModel, FollowerRelationViewModel<T> followerRelationViewModel2, String str) {
        super(1);
        this.$t = str;
        this.l1 = followerRelationViewModel;
        this.s0 = followerRelationViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(C10O9 c10o9, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c10o9;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(MyPandaFragment myPandaFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = myPandaFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(RecUserSingleCardViewModel recUserSingleCardViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recUserSingleCardViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(AnchorPermissionChecker anchorPermissionChecker, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorPermissionChecker;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S1100000_38(UserPandaFragment userPandaFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = userPandaFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S1100000_38(FollowingRelationViewModel followingRelationViewModel, FollowingRelationViewModel<T> followingRelationViewModel2, String str) {
        super(1);
        this.$t = str;
        this.l1 = followingRelationViewModel;
        this.s0 = followingRelationViewModel2;
    }
}
