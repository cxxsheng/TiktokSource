package kotlin.jvm.internal;

import X.C01OU;
import X.C0X9C;
import X.C10W6;
import X.C1489270okU;
import X.C19460310y6;
import X.C2546809rj;
import X.C844960WyZ;
import X.C852410XPg;
import X.C854750XYg;
import X.InterfaceC852400XPf;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.FilterCategory;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListLandscapePanel;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupDetailAdapter;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupDetailViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes14.dex */
public class ALambdaS596S0200000_20 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS596S0200000_20(HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager, C852410XPg c852410XPg, int i) {
        super(2);
        this.$t = i;
        this.l1 = homeSideBarEntranceLogicManager;
        this.l0 = c852410XPg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS596S0200000_20(FollowingGroupDetailAdapter followingGroupDetailAdapter, FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = followingGroupDetailAdapter;
        this.l1 = followingGroupDetailHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS596S0200000_20(Function0 function0, Function0<Unit> function02, Function0<Unit> function03) {
        super(2);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS596S0200000_20 aLambdaS596S0200000_20, Object obj, Object obj2) {
        long jLongValue;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).floatValue();
        if (zBooleanValue) {
            Function2<? super String, ? super Long, Unit> function2 = ((GamePromoteCommentDetailAdapterV2.GamePromoteCommentLabelViewHolderV2) aLambdaS596S0200000_20.l1).e;
            C2546809rj c2546809rj = (C2546809rj) aLambdaS596S0200000_20.l0;
            String str = c2546809rj.b;
            if (str == null) {
                str = "";
            }
            Long l = c2546809rj.c;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            function2.invoke(str, Long.valueOf(jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS596S0200000_20 aLambdaS596S0200000_20, Object obj, Object obj2) {
        String from = (String) obj;
        InterfaceC852400XPf handler = (InterfaceC852400XPf) obj2;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(handler, "handler");
        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = (HomeSideBarEntranceLogicManager) aLambdaS596S0200000_20.l1;
        String str = ((C852410XPg) aLambdaS596S0200000_20.l0).LIZJ;
        homeSideBarEntranceLogicManager.getClass();
        HomeSideBarEntranceLogicManager.LJJIJLIJ(from, handler, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS596S0200000_20(DanmakuBlockingWordsListLandscapePanel danmakuBlockingWordsListLandscapePanel, C0X9C c0x9c, int i) {
        super(2);
        this.$t = i;
        this.l1 = danmakuBlockingWordsListLandscapePanel;
        this.l0 = c0x9c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS596S0200000_20 aLambdaS596S0200000_20, Object obj, Object obj2) {
        FragmentTransaction commitFragmentTransaction = (FragmentTransaction) obj;
        View fragmentContainerView = (View) obj2;
        Intrinsics.checkNotNullParameter(commitFragmentTransaction, "$this$commitFragmentTransaction");
        Intrinsics.checkNotNullParameter(fragmentContainerView, "fragmentContainerView");
        int id = fragmentContainerView.getId();
        SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter = (SwitchLessonListFragmentPresenter) aLambdaS596S0200000_20.l1;
        LessonListSourceType nextSource = ((FilterCategory) aLambdaS596S0200000_20.l0).getNextSource();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(((FilterCategory) aLambdaS596S0200000_20.l0).getCategory().getUniqueId());
        switchLessonListFragmentPresenter.getClass();
        commitFragmentTransaction.replace(id, C844960WyZ.LIZ(nextSource, true, longOrNull, null, 1, switchLessonListFragmentPresenter.p, switchLessonListFragmentPresenter.q));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        r3 = r3.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r3 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        X.C829180WXx.LIZ("add_danmaku_blocked_word", r6.enterFrom, false, r3, new kotlin.jvm.internal.ALambdaS71S1000000_20(r8, 5));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS596S0200000_20 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r0 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r1 = r9 instanceof X.C0X8N
            r0 = 0
            if (r1 == 0) goto L64
            X.0X8N r9 = (X.C0X8N) r9
        Le:
            r4 = 0
            if (r9 == 0) goto L4d
            java.lang.Object r6 = r7.l1
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListLandscapePanel r6 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListLandscapePanel) r6
            java.lang.Object r3 = r7.l0
            X.0X9C r3 = (X.C0X9C) r3
            java.lang.String r0 = r9.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            r5 = 1
            if (r0 != 0) goto L4c
            com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig r0 = r6.getDanConfig()
            X.0X8M r0 = r0.LJIIL
            java.util.Set<java.lang.String> r0 = r0.LIZIZ
            java.util.Iterator r2 = r0.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r0 == 0) goto L2e
            if (r1 == 0) goto L52
            r5 = 0
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "这个屏蔽词已经添加过了"
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
        L4c:
            r4 = r5
        L4d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L52:
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r3.LIZ
            if (r3 == 0) goto L4c
            java.lang.String r2 = r6.enterFrom
            kotlin.jvm.internal.ALambdaS71S1000000_20 r1 = new kotlin.jvm.internal.ALambdaS71S1000000_20
            r0 = 5
            r1.<init>(r8, r0)
            java.lang.String r0 = "add_danmaku_blocked_word"
            X.C829180WXx.LIZ(r0, r2, r4, r3, r1)
            goto L4c
        L64:
            r9 = r0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS596S0200000_20.invoke$2(kotlin.jvm.internal.ALambdaS596S0200000_20, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS596S0200000_20(SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter, FilterCategory filterCategory, int i) {
        super(2);
        this.$t = i;
        this.l1 = switchLessonListFragmentPresenter;
        this.l0 = filterCategory;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS596S0200000_20 aLambdaS596S0200000_20, Object obj, Object obj2) throws Throwable {
        User user;
        Observable<C01OU> observableBatchOperateUserToFollowingGroup;
        View view = (View) obj;
        User user2 = (User) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user2, "user");
        Object tag = view.getTag();
        if (Intrinsics.areEqual(tag, "select_item_remove")) {
            Map<Integer, String> map = C19460310y6.LIZ;
            C19460310y6.LJIIJJI("follow_group_detail", "all_follow_group", "remove_member", ((FollowingGroupDetailAdapter) aLambdaS596S0200000_20.l0).LLLLZIL().a.LIZJ, ((FollowingGroupDetailAdapter) aLambdaS596S0200000_20.l0).LLLLZIL().a.LIZIZ);
            final FollowingGroupDetailViewModel followingGroupDetailViewModelLLLLZIL = ((FollowingGroupDetailAdapter) aLambdaS596S0200000_20.l0).LLLLZIL();
            String secUid = user2.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            final int adapterPosition = ((FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS596S0200000_20.l1).getAdapterPosition();
            followingGroupDetailViewModelLLLLZIL.getClass();
            Long l = followingGroupDetailViewModelLLLLZIL.h;
            if (l != null) {
                long jLongValue = l.longValue();
                Long l2 = followingGroupDetailViewModelLLLLZIL.h;
                if (l2 != null) {
                    l2.longValue();
                    FollowingGroupApi.LIZ.getClass();
                    observableBatchOperateUserToFollowingGroup = C1489270okU.LIZ().batchOperateUserToFollowingGroup(secUid, jLongValue, 1);
                } else {
                    observableBatchOperateUserToFollowingGroup = null;
                }
                Single.fromObservable(observableBatchOperateUserToFollowingGroup).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C01OU>() { // from class: X.0XLD
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        followingGroupDetailViewModelLLLLZIL.i.setValue(new C0XLY(e));
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(C01OU t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        followingGroupDetailViewModelLLLLZIL.i.setValue(new C0XLX(new C0XLP(Integer.valueOf(adapterPosition), null, false, false, 14)));
                    }
                });
            }
        } else if (Intrinsics.areEqual(tag, "remark_name") && (user = ((FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS596S0200000_20.l1).i) != null) {
            if (!C10W6.LJIIJJI(user)) {
                RemarkEditDialogConfig.Builder builder = new RemarkEditDialogConfig.Builder();
                builder.LIZ = user;
                RemarkEditDialogConfig remarkEditDialogConfigLIZ = builder.LIZ();
                C854750XYg c854750XYg = new C854750XYg();
                c854750XYg.LIZ = "follow_group_detail";
                RelationService.INSTANCE.socialProfileService().LIZIZ(remarkEditDialogConfigLIZ, c854750XYg.LIZ());
            } else {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116f25).show();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS596S0200000_20 aLambdaS596S0200000_20, Object obj, Object obj2) {
        boolean z;
        Integer orNull;
        Integer orNull2;
        Integer orNull3;
        Integer orNull4;
        String[] strArr = (String[]) obj;
        int[] iArr = (int[]) obj2;
        if (strArr != null && ArraysKt___ArraysKt.contains(strArr, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            z = true;
        } else {
            z = false;
        }
        if (z || (strArr != null && (ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_IMAGES") || ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_VIDEO") || ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")))) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                int iIndexOf = ArraysKt___ArraysKt.indexOf(strArr, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                if (iArr != null && (orNull4 = ArraysKt___ArraysKt.getOrNull(iArr, iIndexOf)) != null && orNull4.intValue() == 0) {
                    ((Function0) aLambdaS596S0200000_20.l1).invoke();
                } else {
                    Function0 function0 = (Function0) aLambdaS596S0200000_20.l0;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            } else if (i >= 33) {
                int iIndexOf2 = ArraysKt___ArraysKt.indexOf(strArr, "android.permission.READ_MEDIA_IMAGES");
                int iIndexOf3 = ArraysKt___ArraysKt.indexOf(strArr, "android.permission.READ_MEDIA_VIDEO");
                if (iArr != null && (((orNull2 = ArraysKt___ArraysKt.getOrNull(iArr, iIndexOf2)) != null && orNull2.intValue() == 0) || ((orNull3 = ArraysKt___ArraysKt.getOrNull(iArr, iIndexOf3)) != null && orNull3.intValue() == 0))) {
                    ((Function0) aLambdaS596S0200000_20.l1).invoke();
                } else {
                    Function0 function02 = (Function0) aLambdaS596S0200000_20.l0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            } else {
                int iIndexOf4 = ArraysKt___ArraysKt.indexOf(strArr, "android.permission.WRITE_EXTERNAL_STORAGE");
                if (iArr != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArr, iIndexOf4)) != null && orNull.intValue() == 0) {
                    ((Function0) aLambdaS596S0200000_20.l1).invoke();
                } else {
                    Function0 function03 = (Function0) aLambdaS596S0200000_20.l0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS596S0200000_20(GamePromoteCommentDetailAdapterV2.GamePromoteCommentLabelViewHolderV2 gamePromoteCommentLabelViewHolderV2, C2546809rj c2546809rj, int i) {
        super(2);
        this.$t = i;
        this.l1 = gamePromoteCommentLabelViewHolderV2;
        this.l0 = c2546809rj;
    }
}
