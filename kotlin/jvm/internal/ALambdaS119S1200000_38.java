package kotlin.jvm.internal;

import X.C1024190ceM;
import X.C1024740cfF;
import X.C10E0;
import X.C10E9;
import X.C10EA;
import X.C10EI;
import X.C10EN;
import X.C10EW;
import X.C10W0;
import X.C10Y8;
import X.C10YA;
import X.C10ZX;
import X.C112Y;
import X.C19326910ca;
import X.C19348710g6;
import X.C19391710n2;
import X.C194777112e;
import X.C556160Lkp;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningCommentBridgePresenter;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.book.model.BookCommentResp;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment;
import com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.CommentStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Calendar;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes33.dex */
public class ALambdaS119S1200000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(C10EA c10ea, String str, LearningCommentBridgePresenter learningCommentBridgePresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = c10ea;
        this.s0 = str;
        this.l2 = learningCommentBridgePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(FamiliarRemoveFriendDialogFragment familiarRemoveFriendDialogFragment, String str, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = familiarRemoveFriendDialogFragment;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(String str, C10YA c10ya, Context context, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c10ya;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S1200000_38(List list, List<IMUser> list2, String str, List<String> list3) {
        super(1);
        this.$t = list3;
        this.l2 = list;
        this.s0 = list2;
        this.l1 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        ((LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2).b0((C10EA) aLambdaS119S1200000_38.l1, aLambdaS119S1200000_38.s0);
        C10EN.LIZLLL(0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS119S1200000_38.l1).invoke();
        ProfileMateEntranceGuideManager profileMateEntranceGuideManager = (ProfileMateEntranceGuideManager) aLambdaS119S1200000_38.l2;
        String str = aLambdaS119S1200000_38.s0;
        profileMateEntranceGuideManager.getClass();
        ProfileMateEntranceGuideManager.LIZ(str, "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        ((BrowseRecordViewModel) aLambdaS119S1200000_38.l2).al1(aLambdaS119S1200000_38.s0, (BrowseListResponse) obj, false, (Integer) aLambdaS119S1200000_38.l1);
        ((BrowseRecordViewModel) aLambdaS119S1200000_38.l2).cl1(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        C194777112e reduce = (C194777112e) obj;
        Intrinsics.checkNotNullParameter(reduce, "$this$reduce");
        C194777112e c194777112e = new C194777112e(0);
        List list = (List) aLambdaS119S1200000_38.l2;
        Intrinsics.checkNotNull(list);
        return C194777112e.LIZ(c194777112e, aLambdaS119S1200000_38.s0, 0L, true, false, false, false, false, false, false, (List) aLambdaS119S1200000_38.l1, list, 394);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        String str;
        String str2;
        C19326910ca c19326910ca = (C19326910ca) obj;
        Intrinsics.checkNotNullParameter(c19326910ca, "<this>");
        String str3 = ((C19348710g6) aLambdaS119S1200000_38.l2).LJFF;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        c19326910ca.getClass();
        c19326910ca.LIZIZ = str3;
        if (StringExtKt.isNotNullOrEmpty(((C19348710g6) aLambdaS119S1200000_38.l2).LJIJ)) {
            str = ((C19348710g6) aLambdaS119S1200000_38.l2).LJIJ;
            if (str == null) {
                str = "";
            }
        } else {
            str = "others_homepage";
        }
        c19326910ca.LIZJ = str;
        if (!TextUtils.equals(aLambdaS119S1200000_38.s0, "push") ? (str2 = ((C19348710g6) aLambdaS119S1200000_38.l2).LJI) != null : (str2 = ((C19348710g6) aLambdaS119S1200000_38.l2).LJIJ) != null) {
            str4 = str2;
        }
        c19326910ca.LIZLLL = str4;
        String str5 = aLambdaS119S1200000_38.s0;
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        c19326910ca.LJ = str5;
        Aweme aweme = (Aweme) aLambdaS119S1200000_38.l1;
        if (aweme != null) {
            c19326910ca.LJI = !aweme.showAddMateBtn ? 1 : 0;
        }
        c19326910ca.LJIIIZ = aweme;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        String string;
        String strLIZIZ;
        Integer numLIZ;
        C10W0 c10w0 = (C10W0) obj;
        if (c10w0 != null && (numLIZ = c10w0.LIZ()) != null && numLIZ.intValue() == 0) {
            C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
            String str = aLambdaS119S1200000_38.s0;
            C10YA c10ya = (C10YA) aLambdaS119S1200000_38.l2;
            c19391710n2.LIZ(str, c10ya.LIZ, c10ya.LIZJ, c10ya.LIZIZ, c10ya.LIZLLL);
            C556160Lkp.LIZ.LIZLLL(new C1024740cfF(aLambdaS119S1200000_38.s0));
            DuxToast.showText((Context) aLambdaS119S1200000_38.l1, R.string.__res_0x7f1133f3);
            EventBusWrapper.post(new FriendStatusChangeEvent(aLambdaS119S1200000_38.s0, 2));
        } else {
            Context context = (Context) aLambdaS119S1200000_38.l1;
            if (c10w0 != null && (strLIZIZ = c10w0.LIZIZ()) != null && strLIZIZ.length() != 0) {
                string = c10w0.LIZIZ();
            } else {
                string = ((Context) aLambdaS119S1200000_38.l1).getString(R.string.__res_0x7f112c1b);
            }
            DuxToast.showFailToast(context, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        C19326910ca b = (C19326910ca) obj;
        Intrinsics.checkNotNullParameter(b, "b");
        C19348710g6 c19348710g6LJJJJLL = ((C10ZX) aLambdaS119S1200000_38.l2).LJJJJLL();
        String str5 = "";
        if (c19348710g6LJJJJLL == null || (str = c19348710g6LJJJJLL.LJFF) == null) {
            str = "";
        }
        b.getClass();
        b.LIZIZ = str;
        C19348710g6 c19348710g6LJJJJLL2 = ((C10ZX) aLambdaS119S1200000_38.l2).LJJJJLL();
        if (c19348710g6LJJJJLL2 == null || (str2 = c19348710g6LJJJJLL2.LJIJ) == null) {
            str2 = "others_homepage";
        }
        b.LIZJ = str2;
        if (TextUtils.equals(aLambdaS119S1200000_38.s0, "push")) {
            C19348710g6 c19348710g6LJJJJLL3 = ((C10ZX) aLambdaS119S1200000_38.l2).LJJJJLL();
            if (c19348710g6LJJJJLL3 != null && (str4 = c19348710g6LJJJJLL3.LJIJ) != null) {
                str5 = str4;
            }
            b.LIZLLL = str5;
        } else {
            C19348710g6 c19348710g6LJJJJLL4 = ((C10ZX) aLambdaS119S1200000_38.l2).LJJJJLL();
            if (c19348710g6LJJJJLL4 != null && (str3 = c19348710g6LJJJJLL4.LJI) != null) {
                str5 = str3;
            }
            b.LIZLLL = str5;
        }
        String str6 = aLambdaS119S1200000_38.s0;
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        b.LJ = str6;
        Aweme aweme = (Aweme) aLambdaS119S1200000_38.l1;
        if (aweme != null) {
            b.LJI = !aweme.showAddMateBtn ? 1 : 0;
        }
        b.LJIIIZ = aweme;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        String str;
        boolean z;
        MutableLiveData<BookUserCommentStruct> mutableLiveData;
        BookUserCommentStruct value;
        BookCommentResp bookCommentResp = (BookCommentResp) obj;
        C10EN.LIZ((C10EA) aLambdaS119S1200000_38.l1, bookCommentResp);
        bookCommentResp.setClickUidForFe(aLambdaS119S1200000_38.s0);
        C10EI c10ei = ((C10EA) aLambdaS119S1200000_38.l1).LIZLLL;
        if (c10ei != null) {
            c10ei.LIZ = bookCommentResp;
        }
        ((LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2).getClass();
        LearningCommentBridgePresenter.d0(c10ei);
        if (bookCommentResp.status_code == 0) {
            ((LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2).e0((C10EA) aLambdaS119S1200000_38.l1);
        }
        C10EA c10ea = (C10EA) aLambdaS119S1200000_38.l1;
        BookDetailParams bookDetailParams = c10ea.LIZ;
        CommentStruct comment = bookCommentResp.getComment();
        Boolean boolValueOf = null;
        if (comment != null) {
            str = comment.cid;
        } else {
            str = null;
        }
        LearningBookDetailViewModel learningBookDetailViewModel = ((LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2).b;
        if (learningBookDetailViewModel != null && (mutableLiveData = learningBookDetailViewModel.A) != null && (value = mutableLiveData.getValue()) != null) {
            boolValueOf = Boolean.valueOf(C10E0.LIZ(value));
        }
        if (CommonUtilsKt.LJIILL(boolValueOf) && (((C10EA) aLambdaS119S1200000_38.l1).LIZLLL instanceof C10E9)) {
            z = true;
        } else {
            z = false;
        }
        C10EW.LJFF(bookDetailParams, c10ea, str, false, z);
        Disposable disposable = ((LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2).j;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        BookCommentResp bookCommentResp;
        Activity activityLIZIZ;
        Throwable th = (Throwable) obj;
        BookCommentResp bookCommentResp2 = null;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            Object rawResponse = apiServerException.getRawResponse();
            if (rawResponse instanceof BookCommentResp) {
                bookCommentResp = (BookCommentResp) rawResponse;
            } else {
                bookCommentResp = null;
            }
            C10EN.LIZ((C10EA) aLambdaS119S1200000_38.l1, bookCommentResp);
            int errorCode = apiServerException.getErrorCode();
            if (errorCode != 3299) {
                if (errorCode != 3002130) {
                    LearningCommentBridgePresenter learningCommentBridgePresenter = (LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2;
                    C10EA c10ea = (C10EA) aLambdaS119S1200000_38.l1;
                    Object rawResponse2 = apiServerException.getRawResponse();
                    if (rawResponse2 instanceof BookCommentResp) {
                        bookCommentResp2 = (BookCommentResp) rawResponse2;
                    }
                    learningCommentBridgePresenter.a0(c10ea, bookCommentResp2, aLambdaS119S1200000_38.s0);
                } else {
                    LearningCommentBridgePresenter learningCommentBridgePresenter2 = (LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2;
                    C10EA c10ea2 = (C10EA) aLambdaS119S1200000_38.l1;
                    Object rawResponse3 = apiServerException.getRawResponse();
                    if (rawResponse3 instanceof BookCommentResp) {
                        bookCommentResp2 = (BookCommentResp) rawResponse3;
                    }
                    learningCommentBridgePresenter2.a0(c10ea2, bookCommentResp2, aLambdaS119S1200000_38.s0);
                }
            } else {
                LearningCommentBridgePresenter learningCommentBridgePresenter3 = (LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2;
                Object rawResponse4 = apiServerException.getRawResponse();
                if (rawResponse4 instanceof BookCommentResp) {
                    bookCommentResp2 = (BookCommentResp) rawResponse4;
                }
                C10EA c10ea3 = (C10EA) aLambdaS119S1200000_38.l1;
                String str = aLambdaS119S1200000_38.s0;
                learningCommentBridgePresenter3.getClass();
                if (bookCommentResp2 != null && c10ea3 != null && (activityLIZIZ = ForegroundActivityMonitor.LIZIZ()) != null) {
                    CommentDependService.Companion.getClass();
                    Disposable disposableSubscribe = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).openDoubleCheck(activityLIZIZ, bookCommentResp2.getDecision_type()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS119S1200000_38(learningCommentBridgePresenter3, c10ea3, str, 0), 13), new AConsumerS125S0100000_38((Function1) new ALambdaS65S1300000_38(c10ea3, learningCommentBridgePresenter3, bookCommentResp2, str, 0), 13));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    learningCommentBridgePresenter3.T(disposableSubscribe);
                }
            }
            return Unit.INSTANCE;
        }
        LearningCommentBridgePresenter learningCommentBridgePresenter4 = (LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2;
        C10EA c10ea4 = (C10EA) aLambdaS119S1200000_38.l1;
        BookCommentResp bookCommentResp3 = new BookCommentResp(null, "", "");
        bookCommentResp3.status_code = -1;
        learningCommentBridgePresenter4.a0(c10ea4, bookCommentResp3, aLambdaS119S1200000_38.s0);
        C10EN.LIZ((C10EA) aLambdaS119S1200000_38.l1, null);
        Disposable disposable = ((LearningCommentBridgePresenter) aLambdaS119S1200000_38.l2).j;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        String string;
        String strLIZIZ;
        Integer numLIZ;
        C10W0 c10w0 = (C10W0) obj;
        if (c10w0 != null && (numLIZ = c10w0.LIZ()) != null && numLIZ.intValue() == 0) {
            ((FamiliarRemoveFriendDialogFragment) aLambdaS119S1200000_38.l2).dismiss();
            C19391710n2.LIZIZ.LIZ(aLambdaS119S1200000_38.s0, ((FamiliarRemoveFriendDialogFragment) aLambdaS119S1200000_38.l2).getEnterFrom(), ((FamiliarRemoveFriendDialogFragment) aLambdaS119S1200000_38.l2).getEnterMethod(), ((FamiliarRemoveFriendDialogFragment) aLambdaS119S1200000_38.l2).getPreviousPage(), ((FamiliarRemoveFriendDialogFragment) aLambdaS119S1200000_38.l2).getAid());
            if (Intrinsics.areEqual(((FamiliarRemoveFriendDialogFragment) aLambdaS119S1200000_38.l2).getEnterFrom(), "friends_list")) {
                C10Y8 c10y8 = C10Y8.LIZ;
                c10y8.getClass();
                C1024190ceM c1024190ceM = C10Y8.LIZJ;
                KProperty<?>[] kPropertyArr = C10Y8.LIZIZ;
                c1024190ceM.LIZIZ(c10y8, kPropertyArr[0], c1024190ceM.LIZ(c10y8, kPropertyArr[0]) + 1);
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                C10Y8.LIZLLL.LIZIZ(c10y8, kPropertyArr[1], String.valueOf(calendar.getTimeInMillis()));
            }
            C556160Lkp.LIZ.LIZLLL(new C1024740cfF(aLambdaS119S1200000_38.s0));
            DuxToast.showText((Context) aLambdaS119S1200000_38.l1, R.string.__res_0x7f1133f3);
            EventBusWrapper.post(new FriendStatusChangeEvent(aLambdaS119S1200000_38.s0, 2));
        } else {
            Context context = (Context) aLambdaS119S1200000_38.l1;
            if (c10w0 != null && (strLIZIZ = c10w0.LIZIZ()) != null && strLIZIZ.length() != 0) {
                string = c10w0.LIZIZ();
            } else {
                string = ((Context) aLambdaS119S1200000_38.l1).getString(R.string.__res_0x7f112c1b);
            }
            DuxToast.showFailToast(context, string);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS119S1200000_38 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.discover.model.SearchUserList r6 = (com.ss.android.ugc.aweme.discover.model.SearchUserList) r6
            java.lang.String r0 = "sul"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List r0 = r6.getUserList()
            if (r0 == 0) goto L7b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.discover.model.SearchUser r0 = (com.ss.android.ugc.aweme.discover.model.SearchUser) r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getUser()
            if (r0 == 0) goto L16
            r3.add(r1)
            goto L16
        L2d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L3c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.discover.model.SearchUser r2 = (com.ss.android.ugc.aweme.discover.model.SearchUser) r2
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = r1.fromUser(r0)
            X.C194776112d.LIZ(r1)
            boolean r0 = r2.isRedPhoneNumber()
            r1.setRedPhoneNumber(r0)
            java.lang.String r0 = r2.getEncryptedPhoneNumber()
            java.lang.String r0 = X.C453480Hjb.LIZ(r0)
            r1.setPhoneNumber(r0)
            r4.add(r1)
            goto L3c
        L6e:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel r0 = (com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel) r0
            r0.getClass()
            java.util.List r2 = com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel.bl1(r4)
            if (r2 != 0) goto L7f
        L7b:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L7f:
            java.lang.Object r1 = r5.l1
            X.112Y r1 = (X.C112Y) r1
            java.lang.String r0 = r5.s0
            r1.getClass()
            java.util.List r0 = X.C112Y.LIZJ(r0, r2)
            if (r0 != 0) goto L92
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L92:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS119S1200000_38.invoke$6(kotlin.jvm.internal.ALambdaS119S1200000_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS119S1200000_38 aLambdaS119S1200000_38, Object obj) {
        String str;
        boolean zBooleanValue;
        long jCurrentTimeMillis;
        String str2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PrivateAndDraftViewHolder privateAndDraftViewHolder = (PrivateAndDraftViewHolder) aLambdaS119S1200000_38.l2;
        CombineMixListResponse combineMixListResponse = (CombineMixListResponse) aLambdaS119S1200000_38.l1;
        privateAndDraftViewHolder.getClass();
        int totalCount = combineMixListResponse.getTotalCount();
        Integer entranceStyle = combineMixListResponse.getEntranceStyle();
        if (entranceStyle != null && entranceStyle.intValue() == 2) {
            if (combineMixListResponse.getCoverListToShow().isEmpty()) {
                str = "default";
            } else {
                str = UGCMonitor.TYPE_PHOTO;
            }
        } else {
            str = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("item_cnt", totalCount);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("status", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("private_album_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder", "mobPrivateAlbumEntranceClick", "(Lcom/ss/android/ugc/aweme/profile/panda/network/response/CombineMixListResponse;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((PrivateAndDraftViewHolder) aLambdaS119S1200000_38.l2).k2(), "//aweme/private_list");
        smartRouteBuildRoute.withParam("enter_from", aLambdaS119S1200000_38.s0);
        Boolean recycleEntrance = ((CombineMixListResponse) aLambdaS119S1200000_38.l1).getRecycleEntrance();
        int i = 0;
        if (recycleEntrance != null) {
            zBooleanValue = recycleEntrance.booleanValue();
        } else {
            zBooleanValue = false;
        }
        smartRouteBuildRoute.withParam("has_recent_delete_entrance", zBooleanValue);
        smartRouteBuildRoute.open();
        PrivateAndDraftViewHolder privateAndDraftViewHolder2 = (PrivateAndDraftViewHolder) aLambdaS119S1200000_38.l2;
        CombineMixListResponse combineMixListResponse2 = (CombineMixListResponse) aLambdaS119S1200000_38.l1;
        privateAndDraftViewHolder2.getClass();
        Long lLJ = ProfileTabDismissManager.LJ(10);
        if (lLJ != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - lLJ.longValue();
        } else {
            jCurrentTimeMillis = -1;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 10001) {
            str2 = "guide";
        } else {
            str2 = "album_entrance";
        }
        eventMapBuilderNewBuilder2.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder2.appendParam("guide_duration", jCurrentTimeMillis);
        if (jCurrentTimeMillis > -1) {
            i = 1;
        }
        eventMapBuilderNewBuilder2.appendParam("is_click_guide", i);
        eventMapBuilderNewBuilder2.appendParam("is_old_tab", ProfileTabDismissManager.LIZ(10) ? 1 : 0);
        eventMapBuilderNewBuilder2.appendParam("private_album_item_cnt", combineMixListResponse2.getAwemeCombineCount());
        eventMapBuilderNewBuilder2.appendParam("recycle_bin_item_cnt", combineMixListResponse2.getRecycleAwemeCount());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_private_album", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder", "mobEnterPrivateAlbum", "(Lcom/ss/android/ugc/aweme/profile/panda/network/response/CombineMixListResponse;)V", "0");
        ProfileTabDismissManager.LIZJ(10);
        ProfileTabDismissManager.LJIIJ(10, ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(FamiliarFriendSearchViewModel familiarFriendSearchViewModel, C112Y c112y, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = familiarFriendSearchViewModel;
        this.l1 = c112y;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(PrivateAndDraftViewHolder privateAndDraftViewHolder, CombineMixListResponse combineMixListResponse, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = privateAndDraftViewHolder;
        this.l1 = combineMixListResponse;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(LearningCommentBridgePresenter learningCommentBridgePresenter, C10EA c10ea, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = learningCommentBridgePresenter;
        this.l1 = c10ea;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(C10EA c10ea, LearningCommentBridgePresenter learningCommentBridgePresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c10ea;
        this.l2 = learningCommentBridgePresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S1200000_38(Function0 function0, Function0<Unit> function02, ProfileMateEntranceGuideManager profileMateEntranceGuideManager, String str) {
        super(1);
        this.$t = str;
        this.l1 = function0;
        this.l2 = function02;
        this.s0 = profileMateEntranceGuideManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(C10ZX c10zx, String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = c10zx;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(BrowseRecordViewModel browseRecordViewModel, String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l2 = browseRecordViewModel;
        this.s0 = str;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S1200000_38(C19348710g6 c19348710g6, String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = c19348710g6;
        this.s0 = str;
        this.l1 = aweme;
    }
}
