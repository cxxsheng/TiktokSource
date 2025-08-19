package kotlin.jvm.internal;

import X.C0MC8;
import X.C0MC9;
import X.C10EA;
import X.C10EN;
import X.C10H8;
import X.C10HA;
import X.C112Y;
import X.C16EX;
import X.C19252810Dr;
import X.C19252910Ds;
import X.C19270310Kk;
import X.C19292310Sw;
import X.C19366110iu;
import X.C19366610iz;
import X.C19368510jI;
import X.C19380010l9;
import X.C19418810rP;
import X.C194774112b;
import X.C856600XcF;
import X.InterfaceC19370110jY;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.CommentSendPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFeedVideoPresenter;
import com.bytedance.ies.ugc.aweme.book.model.BookCommentResp;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.step.StepAfterFansLikeVideoFavored;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentFolderList;
import com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.model.FriendInfo;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.mate.add.MateButtonStyle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserProfileCooperationStruct;
import com.ss.android.ugc.aweme.profile.panda.PandaLinkTag;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.share.popview.PublishSuccessPopViewUtils;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.userview.AddMateComponentComposer;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class ALambdaS115S0400000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(C19380010l9 c19380010l9, C19380010l9 c19380010l92, Ref.BooleanRef booleanRef, Function1<? super View, Unit> function1, Ref.ObjectRef<DialogFragment> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l3 = c19380010l9;
        this.l1 = c19380010l92;
        this.l2 = booleanRef;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(FavoritesFollowedListSubFragment favoritesFollowedListSubFragment, FavoritesFollowedListSubFragment favoritesFollowedListSubFragment2, Function0<Unit> function0, Function0<Unit> function02, Function1<? super List<FavoritesFolderInfo>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = favoritesFollowedListSubFragment;
        this.l0 = favoritesFollowedListSubFragment2;
        this.l1 = function0;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(FavoritesListSubFragment favoritesListSubFragment, FavoritesListSubFragment favoritesListSubFragment2, Function0<Unit> function0, Function0<Unit> function02, Function1<? super List<FavoritesFolderInfo>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = favoritesListSubFragment;
        this.l0 = favoritesListSubFragment2;
        this.l1 = function0;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(FavoritesSubFragmentFolderList favoritesSubFragmentFolderList, FavoritesSubFragmentFolderList favoritesSubFragmentFolderList2, Function0<Unit> function0, Function1<? super List<FavoritesFolderInfo>, Unit> function1, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l3 = favoritesSubFragmentFolderList;
        this.l0 = favoritesSubFragmentFolderList2;
        this.l2 = function0;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0400000_38(Aweme aweme, AbsActivity absActivity, C16EX c16ex, C856600XcF c856600XcF, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l0 = absActivity;
        this.l2 = c16ex;
        this.l3 = c856600XcF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel, RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel2, ObservableEmitter<Pair<List<FriendList>, C194774112b>> observableEmitter, C112Y c112y, Pair<? extends List<? extends FriendList>, C194774112b> pair) {
        super(1);
        this.$t = pair;
        this.l3 = rawFamiliarFriendsViewModel;
        this.l0 = rawFamiliarFriendsViewModel2;
        this.l2 = observableEmitter;
        this.l1 = c112y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0400000_38(PandaLinkTag pandaLinkTag, User user, DmtTextView dmtTextView, UserProfileCooperationStruct userProfileCooperationStruct, int i) {
        super(1);
        this.$t = i;
        this.l3 = pandaLinkTag;
        this.l1 = user;
        this.l2 = dmtTextView;
        this.l0 = userProfileCooperationStruct;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        C10EN.LIZ((C10EA) aLambdaS115S0400000_38.l0, null);
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS115S0400000_38.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        ((CommentSendPresenter) aLambdaS115S0400000_38.l3).c0((C10EA) aLambdaS115S0400000_38.l0, (BookCommentResp) aLambdaS115S0400000_38.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C19380010l9) aLambdaS115S0400000_38.l3).getClass();
        C19380010l9.LIZ("click_add_friend");
        ((Ref.BooleanRef) aLambdaS115S0400000_38.l1).element = true;
        Function1 function1 = (Function1) aLambdaS115S0400000_38.l2;
        if (function1 != null) {
            function1.invoke(it);
        }
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aLambdaS115S0400000_38.l0).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        CanShowPopupWindow canShowPopupWindow = (CanShowPopupWindow) obj;
        Aweme aweme = (Aweme) aLambdaS115S0400000_38.l1;
        AbsActivity absActivity = (AbsActivity) aLambdaS115S0400000_38.l0;
        C16EX event = (C16EX) aLambdaS115S0400000_38.l2;
        Lazy lazy = PublishSuccessPopViewUtils.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(event, "event");
        if (PublishSuccessPopViewUtils.LJFF().isShowPublishDialog(aweme, canShowPopupWindow, absActivity, event) && canShowPopupWindow != null) {
            canShowPopupWindow.show();
            final C856600XcF c856600XcF = (C856600XcF) aLambdaS115S0400000_38.l3;
            canShowPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.11FR
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    c856600XcF.LIZIZ();
                }
            });
        } else {
            ((C856600XcF) aLambdaS115S0400000_38.l3).LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        AddMateComponentComposer addMateComponent = (AddMateComponentComposer) obj;
        Intrinsics.checkNotNullParameter(addMateComponent, "$this$addMateComponent");
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38((AddMateExtraParams) aLambdaS115S0400000_38.l1, 760);
        addMateComponent.getClass();
        addMateComponent.LIZIZ = aLambdaS869S0100000_38;
        addMateComponent.LIZJ = new ALambdaS261S0300000_38((Function0) aLambdaS115S0400000_38.l2, (Function0<Unit>) aLambdaS115S0400000_38.l3, (Function0<Unit>) aLambdaS115S0400000_38.l1, (AddMateExtraParams) 27);
        addMateComponent.LIZLLL = new ALambdaS261S0300000_38((MateButton) aLambdaS115S0400000_38.l0, addMateComponent, (AddMateExtraParams) aLambdaS115S0400000_38.l1, 28);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        FavoritesFolderInfo safeInfo = (FavoritesFolderInfo) obj;
        Intrinsics.checkNotNullParameter(safeInfo, "safeInfo");
        View view = (View) aLambdaS115S0400000_38.l2;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS115S0400000_38.l0;
        FavoritesExternalKt.LJ(view, fragmentActivity, new ALambdaS115S0400000_38((Aweme) aLambdaS115S0400000_38.l1, (FavoritesFolderInfoViewHolderV2) aLambdaS115S0400000_38.l3, safeInfo, fragmentActivity, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        AddMateComponentComposer addMateComponent = (AddMateComponentComposer) obj;
        Intrinsics.checkNotNullParameter(addMateComponent, "$this$addMateComponent");
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38((C19418810rP) aLambdaS115S0400000_38.l3, 249);
        addMateComponent.getClass();
        addMateComponent.LIZIZ = aLambdaS869S0100000_38;
        addMateComponent.LIZLLL = new ALambdaS511S0200000_38((MateButton) aLambdaS115S0400000_38.l1, (Context) aLambdaS115S0400000_38.l0, 37);
        addMateComponent.LIZJ = new ALambdaS511S0200000_38((User) aLambdaS115S0400000_38.l2, (C19418810rP) aLambdaS115S0400000_38.l3, 38);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        FriendInfo friendInfo = (FriendInfo) obj;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = (RawFamiliarFriendsViewModel) aLambdaS115S0400000_38.l3;
        List<User> users = friendInfo.getUsers();
        rawFamiliarFriendsViewModel.getClass();
        RawFamiliarFriendsViewModel.xl1(users);
        ((RawFamiliarFriendsViewModel) aLambdaS115S0400000_38.l3).gl1((ObservableEmitter) aLambdaS115S0400000_38.l0, (C112Y) aLambdaS115S0400000_38.l2, friendInfo.getUsers(), (Pair) aLambdaS115S0400000_38.l1, 10);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        AddMateComponentComposer.UIComposer ui = (AddMateComponentComposer.UIComposer) obj;
        Intrinsics.checkNotNullParameter(ui, "$this$ui");
        ui.LIZ((MateButton) aLambdaS115S0400000_38.l0);
        int i = C19366610iz.LIZ;
        final MateButton mateButton = (MateButton) aLambdaS115S0400000_38.l0;
        final C19368510jI c19368510jI = ((AddMateComponentComposer) aLambdaS115S0400000_38.l3).LIZ;
        final MateButtonStyle mateButtonStyle = MateButtonStyle.STYLE_ROUND;
        final Function1 function1 = (Function1) aLambdaS115S0400000_38.l2;
        final Function0 function0 = (Function0) aLambdaS115S0400000_38.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createAddMateStateListener called with addMateButton: ");
        sb.append(mateButton);
        sb.append(", context: ");
        sb.append(c19368510jI);
        sb.append(", buttonStyle: ");
        sb.append(mateButtonStyle);
        RelationLog.i("Social_Relation_AddMateUtils", StringBuilderCache.release(sb));
        ui.LIZIZ = new InterfaceC19370110jY() { // from class: X.10iy
            public AddMateStateType LIZ;

            @Override // X.InterfaceC19370110jY
            public final void LIZ(C19366110iu state, InterfaceC19367210j5 view) {
                User user;
                String uid;
                User user2;
                String uid2;
                User user3;
                String uid3;
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(view, "view");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStateChanged called with state: ");
                sb2.append(state);
                sb2.append(", view: ");
                sb2.append(view);
                RelationLog.i("Social_Relation_AddMateUtils", StringBuilderCache.release(sb2));
                int i2 = C19366410ix.LIZ[state.LIZIZ.ordinal()];
                String str = "";
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    mateButton.setText("密友");
                                    mateButton.LIZLLL(C19366610iz.LIZ, ContextCompat.getDrawable(c19368510jI.LIZ, R.drawable.__res_0x7f082fa2));
                                    mateButton.setStyle(MateButtonStyle.STYLE_PURPLE);
                                }
                            } else {
                                mateButton.setText("朋友");
                                mateButton.LIZLLL(C19366610iz.LIZ, ContextCompat.getDrawable(c19368510jI.LIZ, R.drawable.__res_0x7f082fc7));
                                mateButton.setStyle(mateButtonStyle);
                            }
                        } else {
                            mateButton.setText("已发申请");
                            mateButton.LIZLLL(C19366610iz.LIZ, ContextCompat.getDrawable(c19368510jI.LIZ, R.drawable.__res_0x7f082f8a));
                            mateButton.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null);
                            mateButton.setStyle(mateButtonStyle);
                            if (C19366610iz.LIZJ(mateButton, this.LIZ, state, function0)) {
                                AddMateStateType addMateStateType = state.LIZIZ;
                                this.LIZ = addMateStateType;
                                C19360110hw c19360110hw = state.LIZ;
                                if (c19360110hw != null && (user3 = c19360110hw.LIZ) != null && (uid3 = user3.getUid()) != null) {
                                    str = uid3;
                                }
                                C19366610iz.LIZIZ(addMateStateType, str);
                            }
                            MateButton mateButton2 = mateButton;
                            if (mateButton2 == null || mateButton2.getVisibility() != 0) {
                                this.LIZ = null;
                            }
                        }
                    } else {
                        mateButton.setText("通过申请");
                        mateButton.LIZLLL(C19366610iz.LIZ, ContextCompat.getDrawable(c19368510jI.LIZ, R.drawable.__res_0x7f082fb5));
                        mateButton.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null);
                        mateButton.setStyle(mateButtonStyle);
                        if (C19366610iz.LIZJ(mateButton, this.LIZ, state, function0)) {
                            AddMateStateType addMateStateType2 = state.LIZIZ;
                            this.LIZ = addMateStateType2;
                            C19360110hw c19360110hw2 = state.LIZ;
                            if (c19360110hw2 != null && (user2 = c19360110hw2.LIZ) != null && (uid2 = user2.getUid()) != null) {
                                str = uid2;
                            }
                            C19366610iz.LIZIZ(addMateStateType2, str);
                        }
                        MateButton mateButton3 = mateButton;
                        if (mateButton3 == null || mateButton3.getVisibility() != 0) {
                            this.LIZ = null;
                        }
                    }
                } else {
                    mateButton.setText("加朋友");
                    mateButton.LIZLLL(C19366610iz.LIZ, ContextCompat.getDrawable(c19368510jI.LIZ, R.drawable.__res_0x7f082fb5));
                    mateButton.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null);
                    mateButton.setStyle(mateButtonStyle);
                    if (C19366610iz.LIZJ(mateButton, this.LIZ, state, function0)) {
                        AddMateStateType addMateStateType3 = state.LIZIZ;
                        this.LIZ = addMateStateType3;
                        C19360110hw c19360110hw3 = state.LIZ;
                        if (c19360110hw3 != null && (user = c19360110hw3.LIZ) != null && (uid = user.getUid()) != null) {
                            str = uid;
                        }
                        C19366610iz.LIZIZ(addMateStateType3, str);
                    }
                    MateButton mateButton4 = mateButton;
                    if (mateButton4 == null || mateButton4.getVisibility() != 0) {
                        this.LIZ = null;
                    }
                }
                function1.invoke(state);
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ClickUtils clickUtils = ClickUtils.LIZ;
        TextView textView = (TextView) aLambdaS115S0400000_38.l2;
        clickUtils.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(textView)) {
            StepAfterFansLikeVideoFavored.LJI = true;
            DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aLambdaS115S0400000_38.l3).getPopupNoticeDelegate();
            if (popupNoticeDelegate != null) {
                popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
            }
            C10H8.LJIIIZ("fanstong_favourite", C19252910Ds.LIZ().LJIJJ);
            if (StringUtilsKt.isNonNullOrEmpty(((C0MC9) aLambdaS115S0400000_38.l0).LIZJ())) {
                C0MC8.LIZ((FragmentActivity) aLambdaS115S0400000_38.l1, ((C0MC9) aLambdaS115S0400000_38.l0).LIZJ(), C19252910Ds.LIZ().LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        Integer numValueOf;
        C19252810Dr c19252810Dr = (C19252810Dr) obj;
        List<FavoritesFolderInfo> listLJFF = c19252810Dr.LJFF();
        if (listLJFF != null) {
            ((Function1) aLambdaS115S0400000_38.l2).invoke(listLJFF);
        } else {
            Function0 function0 = (Function0) aLambdaS115S0400000_38.l1;
            if (function0 != null) {
                function0.invoke();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchRemoteData: empty or null: ");
            List<FavoritesFolderInfo> listLJFF2 = c19252810Dr.LJFF();
            if (listLJFF2 != null) {
                numValueOf = Integer.valueOf(listLJFF2.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
        }
        ((FavoritesSubFragmentFolderList) aLambdaS115S0400000_38.l3).c = c19252810Dr.LIZIZ();
        ((FavoritesSubFragmentFolderList) aLambdaS115S0400000_38.l3).d = c19252810Dr.LJII();
        Function0 function02 = (Function0) aLambdaS115S0400000_38.l0;
        if (function02 != null) {
            function02.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            ((DmtTextView) aLambdaS115S0400000_38.l1).setTextColor(((LearningBookDetailFeedVideoPresenter) aLambdaS115S0400000_38.l3).a0().LIZJ(R.color.__res_0x7f060198));
            ((DmtTextView) aLambdaS115S0400000_38.l2).setTextColor(((LearningBookDetailFeedVideoPresenter) aLambdaS115S0400000_38.l3).a0().LIZJ(R.color.TextPrimary));
            ((ImageView) aLambdaS115S0400000_38.l0).setImageDrawable(((LearningBookDetailFeedVideoPresenter) aLambdaS115S0400000_38.l3).a0().LIZLLL(R.drawable.__res_0x7f0841b5));
        } else {
            ((DmtTextView) aLambdaS115S0400000_38.l1).setTextColor(((LearningBookDetailFeedVideoPresenter) aLambdaS115S0400000_38.l3).a0().LIZ(R.color.__res_0x7f060198));
            ((DmtTextView) aLambdaS115S0400000_38.l2).setTextColor(((LearningBookDetailFeedVideoPresenter) aLambdaS115S0400000_38.l3).a0().LIZ(R.color.TextPrimary));
            ((ImageView) aLambdaS115S0400000_38.l0).setImageDrawable(((LearningBookDetailFeedVideoPresenter) aLambdaS115S0400000_38.l3).a0().LIZIZ(R.drawable.__res_0x7f0841b5));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        String trackType;
        String str;
        String trackType2;
        String trackType3;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PandaLinkTag pandaLinkTag = (PandaLinkTag) aLambdaS115S0400000_38.l3;
        User user = (User) aLambdaS115S0400000_38.l1;
        String str2 = "";
        if (pandaLinkTag.LJJJLIIL()) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("author_id", user.getUid());
            UserProfileCooperationStruct userProfileCooperationStruct = user.getUserProfileCooperationStruct();
            if (userProfileCooperationStruct == null || (trackType3 = userProfileCooperationStruct.getTrackType()) == null) {
                trackType3 = "";
            }
            eventMapBuilder.appendParam("entrance_type", trackType3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_duanentrance_switch_self", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaLinkTag", "com.ss.android.ugc.aweme.profile.panda.PandaLinkTag", "mobCooperationInfoClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        } else {
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            eventMapBuilder2.appendParam("visitor_id", AccountProxyService.userService().getCurUserId());
            eventMapBuilder2.appendParam("author_id", user.getUid());
            UserProfileCooperationStruct userProfileCooperationStruct2 = user.getUserProfileCooperationStruct();
            if (userProfileCooperationStruct2 == null || (trackType = userProfileCooperationStruct2.getTrackType()) == null) {
                trackType = "";
            }
            eventMapBuilder2.appendParam("entrance_type", trackType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_duanentrance_switch_client", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaLinkTag", "com.ss.android.ugc.aweme.profile.panda.PandaLinkTag", "mobCooperationInfoClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        }
        EventMapBuilder eventMapBuilder3 = new EventMapBuilder();
        if (pandaLinkTag.LJJJLIIL()) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        eventMapBuilder3.appendParam("enter_from", str);
        UserProfileCooperationStruct userProfileCooperationStruct3 = user.getUserProfileCooperationStruct();
        if (userProfileCooperationStruct3 != null && (trackType2 = userProfileCooperationStruct3.getTrackType()) != null) {
            str2 = trackType2;
        }
        eventMapBuilder3.appendParam("link_type", str2);
        eventMapBuilder3.appendParam("author_id", user.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilder3.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaLinkTag", "com.ss.android.ugc.aweme.profile.panda.PandaLinkTag", "mobCooperationInfoClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        SmartRouter.buildRoute(((DmtTextView) aLambdaS115S0400000_38.l2).getContext(), ((UserProfileCooperationStruct) aLambdaS115S0400000_38.l0).getSchema()).open();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS115S0400000_38 r9, java.lang.Object r10) {
        /*
            X.10Dr r10 = (X.C19252810Dr) r10
            java.util.List r8 = r10.LJFF()
            r3 = 0
            if (r8 == 0) goto L72
            java.lang.Object r4 = r9.l3
            com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment r4 = (com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment) r4
            java.lang.Object r6 = r9.l1
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            java.lang.Object r7 = r9.l2
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            com.ss.android.ugc.aweme.common.adapter.BaseAdapter r1 = r4.n
            boolean r0 = r1 instanceof X.C10GV
            if (r0 == 0) goto L53
            if (r1 == 0) goto L53
            java.util.List<T> r0 = r1.mItems
            if (r0 == 0) goto L53
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r1 = r0.iterator()
        L2a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo r0 = (com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo) r0
            java.lang.Long r0 = r0.getId()
            if (r0 == 0) goto L2a
            r5.add(r0)
            goto L2a
        L40:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.addAll(r8)
            kotlin.jvm.internal.ALambdaS897S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS897S0100000_13
            r0 = 150(0x96, float:2.1E-43)
            r1.<init>(r5, r0)
            kotlin.collections.CollectionsKt.removeAll(r2, r1)
            r8 = r2
        L53:
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto Lc7
            boolean r0 = r10.LJII()
            if (r0 == 0) goto Lbf
            long r0 = r10.LIZIZ()
            r4.B = r0
            boolean r0 = r10.LJII()
            r4.C = r0
            r4.loadMore()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L70:
            if (r0 != 0) goto L98
        L72:
            java.lang.Object r0 = r9.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7b
            r0.invoke()
        L7b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetchRemoteFollowedFolderData: empty or null: "
            r1.append(r0)
            java.util.List r0 = r10.LJFF()
            if (r0 == 0) goto L92
            int r0 = r0.size()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L92:
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L98:
            java.lang.Object r2 = r9.l3
            com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment r2 = (com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment) r2
            long r0 = r10.LIZIZ()
            r2.B = r0
            java.lang.Object r1 = r9.l3
            com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment r1 = (com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment) r1
            boolean r0 = r10.LJII()
            r1.C = r0
            java.lang.Object r0 = r9.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto Lb5
            r0.invoke()
        Lb5:
            java.lang.Object r1 = r9.l3
            com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment r1 = (com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment) r1
            r0 = 0
            r1.A = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbf:
            if (r6 == 0) goto L72
            r6.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L70
        Lc7:
            r7.invoke(r8)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS115S0400000_38.invoke$3(kotlin.jvm.internal.ALambdaS115S0400000_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        Collection collection;
        C19252810Dr c19252810Dr = (C19252810Dr) obj;
        ((FavoritesListSubFragment) aLambdaS115S0400000_38.l3).K = c19252810Dr.LJII();
        ((FavoritesListSubFragment) aLambdaS115S0400000_38.l3).f9757J = c19252810Dr.LIZIZ();
        ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38((Function0) aLambdaS115S0400000_38.l1, (Function0<Unit>) c19252810Dr, (C19252810Dr) 22);
        List<FavoritesFolderInfo> listLJFF = c19252810Dr.LJFF();
        if (listLJFF != null) {
            FavoritesListSubFragment favoritesListSubFragment = (FavoritesListSubFragment) aLambdaS115S0400000_38.l3;
            Function1 function1 = (Function1) aLambdaS115S0400000_38.l2;
            C10HA c10ha = favoritesListSubFragment.I;
            if (c10ha != null && (collection = c10ha.mItems) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Long id = ((FavoritesFolderInfo) it.next()).getId();
                    if (id != null) {
                        arrayList.add(id);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(listLJFF);
                CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList2, (Function1) new ALambdaS897S0100000_13(arrayList, (List<? extends IBaseConfig>) 151));
                listLJFF = arrayList2;
            }
            if (listLJFF.isEmpty()) {
                aLambdaS563S0200000_38.invoke();
                C19270310Kk.LIZIZ.LJII("FavoritesListSubFragment subscribe result onEmpty");
            } else {
                function1.invoke(listLJFF);
                C10HA.D = !favoritesListSubFragment.K;
            }
        } else {
            C19270310Kk.LIZIZ.LJII("FavoritesListSubFragment subscribe favoritesFolderList onEmpty");
            aLambdaS563S0200000_38.invoke();
        }
        ((FavoritesListSubFragment) aLambdaS115S0400000_38.l3).F = false;
        Function0 function0 = (Function0) aLambdaS115S0400000_38.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS115S0400000_38 aLambdaS115S0400000_38, Object obj) {
        String str;
        String str2;
        Intent intent;
        Bundle extras;
        Bundle openDetailPage = (Bundle) obj;
        Intrinsics.checkNotNullParameter(openDetailPage, "$this$openDetailPage");
        openDetailPage.putString("id", ((Aweme) aLambdaS115S0400000_38.l1).getAid());
        String str3 = "folder_page";
        if (((FavoritesFolderInfoViewHolderV2) aLambdaS115S0400000_38.l3).f9763m) {
            str = "folder_page";
        } else {
            str = "folder_other_page";
        }
        openDetailPage.putString("video_from", str);
        openDetailPage.putInt("video_type999", 16);
        openDetailPage.putString("userid", AccountProxyService.userService().getCurUserId());
        openDetailPage.putInt("profile_enterprise_type", ((Aweme) aLambdaS115S0400000_38.l1).getEnterpriseType());
        if (((FavoritesFolderInfoViewHolderV2) aLambdaS115S0400000_38.l3).f9763m) {
            str2 = "folder_page";
        } else {
            str2 = "folder_other_page";
        }
        openDetailPage.putString("refer", str2);
        if (!((FavoritesFolderInfoViewHolderV2) aLambdaS115S0400000_38.l3).f9763m) {
            str3 = "folder_other_page";
        }
        openDetailPage.putString("previous_page", str3);
        String name = ((FavoritesFolderInfo) aLambdaS115S0400000_38.l2).getName();
        if (name == null) {
            name = "";
        }
        openDetailPage.putString("folder_name", name);
        openDetailPage.putSerializable("folder_info", (FavoritesFolderInfo) aLambdaS115S0400000_38.l2);
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS115S0400000_38.l0;
        int i = 0;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            i = extras.getInt("is_from_toast", 0);
        }
        openDetailPage.putInt("is_from_toast", i);
        FavoritesFolderInfo favoritesFolderInfo = ((FavoritesFolderInfoViewHolderV2) aLambdaS115S0400000_38.l3).i;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        openDetailPage.putString("to_user_id", String.valueOf(favoritesFolderInfo.getUserId()));
        openDetailPage.putString("tab_name", C19292310Sw.LIZIZ(16));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0400000_38(C19418810rP c19418810rP, MateButton mateButton, Context context, User user, int i) {
        super(1);
        this.$t = i;
        this.l3 = c19418810rP;
        this.l1 = mateButton;
        this.l0 = context;
        this.l2 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0400000_38(View view, FragmentActivity fragmentActivity, Aweme aweme, FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2, int i) {
        super(1);
        this.$t = i;
        this.l2 = view;
        this.l0 = fragmentActivity;
        this.l1 = aweme;
        this.l3 = favoritesFolderInfoViewHolderV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0400000_38(TextView textView, DuxPopupNotice.Builder builder, C0MC9 c0mc9, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l2 = textView;
        this.l3 = builder;
        this.l0 = c0mc9;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(C10EA c10ea, C10EA c10ea2, Ref.ObjectRef<Disposable> objectRef, CommentSendPresenter commentSendPresenter, BookCommentResp bookCommentResp) {
        super(1);
        this.$t = bookCommentResp;
        this.l0 = c10ea;
        this.l1 = c10ea2;
        this.l3 = objectRef;
        this.l2 = commentSendPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(AddMateExtraParams addMateExtraParams, AddMateExtraParams addMateExtraParams2, Function0<Unit> function0, Function0<Unit> function02, MateButton mateButton) {
        super(1);
        this.$t = mateButton;
        this.l1 = addMateExtraParams;
        this.l2 = addMateExtraParams2;
        this.l3 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0400000_38(DmtTextView dmtTextView, LearningBookDetailFeedVideoPresenter learningBookDetailFeedVideoPresenter, DmtTextView dmtTextView2, ImageView imageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = dmtTextView;
        this.l3 = learningBookDetailFeedVideoPresenter;
        this.l2 = dmtTextView2;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0400000_38(Aweme aweme, FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2, FavoritesFolderInfo favoritesFolderInfo, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l3 = favoritesFolderInfoViewHolderV2;
        this.l2 = favoritesFolderInfo;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS115S0400000_38(MateButton mateButton, MateButton mateButton2, AddMateComponentComposer addMateComponentComposer, Function1<? super C19366110iu, Unit> function1, Function0<Boolean> function0) {
        super(1);
        this.$t = function0;
        this.l0 = mateButton;
        this.l3 = mateButton2;
        this.l2 = addMateComponentComposer;
        this.l1 = function1;
    }
}
