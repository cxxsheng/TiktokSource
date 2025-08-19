package kotlin.jvm.internal;

import X.C041T;
import X.C05DQ;
import X.C098S;
import X.C0KL2;
import X.C0LKR;
import X.C0MC9;
import X.C0QTT;
import X.C10E0;
import X.C10E4;
import X.C10E9;
import X.C10EA;
import X.C10EI;
import X.C10EL;
import X.C10EN;
import X.C10EW;
import X.C10EY;
import X.C10GU;
import X.C10H8;
import X.C10MG;
import X.C1214150hak;
import X.C1349230l6c;
import X.C1349240l6d;
import X.C1490390omI;
import X.C19252910Ds;
import X.C19253010Dt;
import X.C19253910Ec;
import X.C19254110Ee;
import X.C19259310Ge;
import X.C19270310Kk;
import X.C19285510Qg;
import X.C19292310Sw;
import X.C19345910fe;
import X.C19360110hw;
import X.C19365910is;
import X.C19366110iu;
import X.C19367510j8;
import X.C19380010l9;
import X.C19409410pt;
import X.C19420210rd;
import X.C194760111n;
import X.C194761111o;
import X.C194762111p;
import X.C194763111q;
import X.C194764111r;
import X.C378970Emi;
import X.C970150bFC;
import X.InterfaceC19370110jY;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.CommentSendPresenter;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.BookUserCommentStruct;
import com.bytedance.ies.ugc.aweme.book.book.share.BookShareToDailyDialog;
import com.bytedance.ies.ugc.aweme.book.book.view.LearningBookRatingBar;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.book.model.BookCommentResp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogMobParams;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogLongClick;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseVideos2FavoritesPanel;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesFollowedListSubFragment;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentFolderList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.following.ui.viewmodel.OtherFollowerRelationViewModel;
import com.ss.android.ugc.aweme.following.ui.viewmodel.OtherFollowingRelationViewModel;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.mate.add.MateButtonStyle;
import com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum;
import com.ss.android.ugc.aweme.pad_impl.homepage.grid.PadHomepageGridServiceImpl;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManagerV2;
import com.ss.android.ugc.aweme.profile.model.ShowIdentifyAuthInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.identify.PandaIdentityInfo;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.PrivateMixViewHolder;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreview;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp;
import com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.userview.AddMateComponentComposer;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommentStruct;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class ALambdaS261S0300000_38 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(C10EA c10ea, CommentSendPresenter commentSendPresenter, C19254110Ee c19254110Ee, int i) {
        super(1);
        this.$t = i;
        this.l0 = c10ea;
        this.l2 = commentSendPresenter;
        this.l1 = c19254110Ee;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(C10EA c10ea, C10EA c10ea2, CommentSendPresenter commentSendPresenter, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = c10ea;
        this.l2 = c10ea2;
        this.l1 = commentSendPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(C19380010l9 c19380010l9, C19380010l9 c19380010l92, Ref.BooleanRef booleanRef, Ref.ObjectRef<DialogFragment> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = c19380010l9;
        this.l1 = c19380010l92;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(ViewGroup viewGroup, ViewGroup viewGroup2, C378970Emi c378970Emi, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = viewGroup;
        this.l1 = viewGroup2;
        this.l0 = c378970Emi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(DuxTextView duxTextView, ShowIdentifyAuthInfo showIdentifyAuthInfo, PandaIdentityInfo pandaIdentityInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = duxTextView;
        this.l0 = showIdentifyAuthInfo;
        this.l2 = pandaIdentityInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(ChooseFavoritesFolderDialogLongClick chooseFavoritesFolderDialogLongClick, FavoritesFolderInfo favoritesFolderInfo, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = chooseFavoritesFolderDialogLongClick;
        this.l1 = favoritesFolderInfo;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(FavoritesFollowedListSubFragment favoritesFollowedListSubFragment, FavoritesFollowedListSubFragment favoritesFollowedListSubFragment2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l2 = favoritesFollowedListSubFragment;
        this.l1 = favoritesFollowedListSubFragment2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(FavoritesListSubFragment favoritesListSubFragment, FavoritesListSubFragment favoritesListSubFragment2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l2 = favoritesListSubFragment;
        this.l1 = favoritesListSubFragment2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(FavoritesSubFragmentFolderList favoritesSubFragmentFolderList, FavoritesSubFragmentFolderList favoritesSubFragmentFolderList2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l2 = favoritesSubFragmentFolderList;
        this.l1 = favoritesSubFragmentFolderList2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(Aweme aweme, C10GU c10gu, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l2 = c10gu;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(Aweme aweme, C19259310Ge c19259310Ge, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l2 = c19259310Ge;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(OtherFollowerRelationViewModel otherFollowerRelationViewModel, OtherFollowerRelationViewModel otherFollowerRelationViewModel2, List<? extends Object> list, Function1<? super List<Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = otherFollowerRelationViewModel;
        this.l1 = otherFollowerRelationViewModel2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(OtherFollowingRelationViewModel otherFollowingRelationViewModel, OtherFollowingRelationViewModel otherFollowingRelationViewModel2, List<? extends Object> list, Function1<? super List<Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = otherFollowingRelationViewModel;
        this.l1 = otherFollowingRelationViewModel2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(SelfFollowerRelationViewModel selfFollowerRelationViewModel, SelfFollowerRelationViewModel selfFollowerRelationViewModel2, List<? extends Object> list, Function1<? super List<Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = selfFollowerRelationViewModel;
        this.l1 = selfFollowerRelationViewModel2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(SelfFollowingRelationViewModel selfFollowingRelationViewModel, SelfFollowingRelationViewModel selfFollowingRelationViewModel2, List<? extends Object> list, Function1<? super List<Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = selfFollowingRelationViewModel;
        this.l1 = selfFollowingRelationViewModel2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(MateButton mateButton, AddMateComponentComposer addMateComponentComposer, AddMateExtraParams addMateExtraParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = mateButton;
        this.l2 = addMateComponentComposer;
        this.l1 = addMateExtraParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(CombineMixListResponse combineMixListResponse, View view, C10MG c10mg, int i) {
        super(1);
        this.$t = i;
        this.l1 = combineMixListResponse;
        this.l0 = view;
        this.l2 = c10mg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(FeatureConfig featureConfig, FeatureConfig featureConfig2, FeatureConfig featureConfig3, int i) {
        super(1);
        this.$t = i;
        this.l1 = featureConfig;
        this.l0 = featureConfig2;
        this.l2 = featureConfig3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(List list, List<? extends Object> list2, List<Object> list3, List<Object> list4) {
        super(1);
        this.$t = list4;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(Function0 function0, Function0<Unit> function02, Function0<Unit> function03, AddMateExtraParams addMateExtraParams) {
        super(1);
        this.$t = addMateExtraParams;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = function03;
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
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C19367510j8 logic = (C19367510j8) obj;
        Intrinsics.checkNotNullParameter(logic, "$this$logic");
        final Function0 function0 = (Function0) aLambdaS261S0300000_38.l1;
        final Function0 function02 = (Function0) aLambdaS261S0300000_38.l2;
        final AddMateExtraParams addMateExtraParams = (AddMateExtraParams) aLambdaS261S0300000_38.l0;
        Function3<Activity, C19345910fe, C19366110iu, Boolean> function3 = new Function3<Activity, C19345910fe, C19366110iu, Boolean>() { // from class: com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils$createAddMateComponentForHomepage$1$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Boolean invoke(Activity activity, C19345910fe c19345910fe, C19366110iu c19366110iu) {
                String uid;
                User user;
                String uid2;
                User user2;
                User user3;
                String uid3;
                Activity activity2 = activity;
                C19345910fe config = c19345910fe;
                C19366110iu state = c19366110iu;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(state, "state");
                function0.invoke();
                int i = C19365910is.LIZ[state.LIZIZ.ordinal()];
                boolean z = true;
                if (i != 1 && i != 2) {
                    String str = "";
                    if (i != 3) {
                        int i2 = AddMateUtils.LIZ;
                        AddMateExtraParams addMateExtraParams2 = addMateExtraParams;
                        AddMateStateType addMateStateType = state.LIZIZ;
                        C19360110hw c19360110hw = state.LIZ;
                        if (c19360110hw != null && (user3 = c19360110hw.LIZ) != null && (uid3 = user3.getUid()) != null) {
                            str = uid3;
                        }
                        AddMateUtils.LIZJ(addMateExtraParams2, addMateStateType, str);
                        z = false;
                    } else if (activity2 != null) {
                        AddMateExtraParams addMateExtraParams3 = addMateExtraParams;
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity2, activity2.getString(R.string.__res_0x7f116f8e), null, null, 0, false, null, false, 252, null);
                        int i3 = AddMateUtils.LIZ;
                        C19360110hw c19360110hw2 = state.LIZ;
                        if (c19360110hw2 == null || (user2 = c19360110hw2.LIZ) == null || (uid = user2.getUid()) == null) {
                            uid = "";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("application_sent_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils", "com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils", "mobClickMateForwardApplied", "(Ljava/lang/String;)V", "0");
                        AddMateStateType addMateStateType2 = state.LIZIZ;
                        C19360110hw c19360110hw3 = state.LIZ;
                        if (c19360110hw3 != null && (user = c19360110hw3.LIZ) != null && (uid2 = user.getUid()) != null) {
                            str = uid2;
                        }
                        AddMateUtils.LIZJ(addMateExtraParams3, addMateStateType2, str);
                    }
                } else {
                    function02.invoke();
                }
                return Boolean.valueOf(z);
            }
        };
        logic.getClass();
        logic.LIZ = function3;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelationService.INSTANCE.socialProfileService().LIZIZ((RemarkEditDialogConfig) aLambdaS261S0300000_38.l0, (RemarkEditDialogMobParams) aLambdaS261S0300000_38.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C10EN.LIZLLL(1, ((Throwable) obj).getMessage());
        Disposable disposable = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).o;
        if (disposable != null) {
            disposable.dispose();
        }
        ((CommentSendPresenter) aLambdaS261S0300000_38.l2).c0((C10EA) aLambdaS261S0300000_38.l0, (BookCommentResp) aLambdaS261S0300000_38.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        Throwable th = (Throwable) obj;
        ((FavoritesSubFragmentFolderList) aLambdaS261S0300000_38.l2).d = false;
        Function0 function0 = (Function0) aLambdaS261S0300000_38.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Function0 function02 = (Function0) aLambdaS261S0300000_38.l0;
        if (function02 != null) {
            function02.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch remote folder failed: ");
        sb.append(th);
        CrashlyticsWrapper.log("FFFFolderList", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        AddMateComponentComposer addMateComponent = (AddMateComponentComposer) obj;
        Intrinsics.checkNotNullParameter(addMateComponent, "$this$addMateComponent");
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38((C19420210rd) aLambdaS261S0300000_38.l2, 247);
        addMateComponent.getClass();
        addMateComponent.LIZIZ = aLambdaS869S0100000_38;
        addMateComponent.LIZLLL = new ALambdaS922S0100000_38((MateButton) aLambdaS261S0300000_38.l0, 337);
        addMateComponent.LIZJ = new ALambdaS511S0200000_38((User) aLambdaS261S0300000_38.l1, (C19420210rd) aLambdaS261S0300000_38.l2, 36);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C194764111r setListState = (C194764111r) obj;
        Intrinsics.checkNotNullParameter(setListState, "$this$setListState");
        return C194764111r.LIZ(setListState, CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) aLambdaS261S0300000_38.l1, (Iterable) aLambdaS261S0300000_38.l0), (Iterable) aLambdaS261S0300000_38.l2), false, true, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C19380010l9) aLambdaS261S0300000_38.l2).getClass();
        C19380010l9.LIZ("click_know");
        ((Ref.BooleanRef) aLambdaS261S0300000_38.l1).element = true;
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aLambdaS261S0300000_38.l0).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C19409410pt build = (C19409410pt) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        CardEntryManagerV2 cardEntryManagerV2 = (CardEntryManagerV2) aLambdaS261S0300000_38.l2;
        build.LIZ = cardEntryManagerV2.LIZ;
        build.LIZIZ = (FragmentActivity) aLambdaS261S0300000_38.l0;
        build.LIZLLL = (User) aLambdaS261S0300000_38.l1;
        build.LJ = cardEntryManagerV2.LJFF;
        build.LJI = cardEntryManagerV2.LJII;
        build.LJIIIIZZ = cardEntryManagerV2.LJIIJJI;
        build.LJIIIZ = cardEntryManagerV2.LJIIL;
        build.LJIIJ = cardEntryManagerV2.LJIILIIL;
        build.LJII = cardEntryManagerV2.LJIIIIZZ;
        build.LIZJ = cardEntryManagerV2;
        build.LJFF = cardEntryManagerV2.LJI;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        AddMateComponentComposer.UIComposer ui = (AddMateComponentComposer.UIComposer) obj;
        Intrinsics.checkNotNullParameter(ui, "$this$ui");
        ui.LIZ((MateButton) aLambdaS261S0300000_38.l0);
        final MateButton mateButton = (MateButton) aLambdaS261S0300000_38.l0;
        final AddMateComponentComposer addMateComponentComposer = (AddMateComponentComposer) aLambdaS261S0300000_38.l2;
        final AddMateExtraParams addMateExtraParams = (AddMateExtraParams) aLambdaS261S0300000_38.l1;
        ui.LIZIZ = new InterfaceC19370110jY() { // from class: X.10iw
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
                int i = C19366210iv.LIZ[state.LIZIZ.ordinal()];
                String str = "";
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    mateButton.setText("密友");
                                    mateButton.LIZLLL(AddMateUtils.LIZ, ContextCompat.getDrawable(addMateComponentComposer.LIZ.LIZ, R.drawable.__res_0x7f082fa2));
                                    if (!MateAndFollowCoexistExp.LIZ()) {
                                        MateButton mateButton2 = mateButton;
                                        Drawable drawable = ContextCompat.getDrawable(addMateComponentComposer.LIZ.LIZ, R.drawable.__res_0x7f082acb);
                                        ProfileLargeFontModeUtil.LIZ.getClass();
                                        mateButton2.LJ(ProfileLargeFontModeUtil.LJIILIIL(12), drawable);
                                    }
                                    mateButton.setStyle(MateButtonStyle.STYLE_PURPLE);
                                    return;
                                }
                                return;
                            }
                            mateButton.setText("朋友");
                            mateButton.LIZLLL(AddMateUtils.LIZ, ContextCompat.getDrawable(addMateComponentComposer.LIZ.LIZ, R.drawable.__res_0x7f082fc7));
                            if (!MateAndFollowCoexistExp.LIZ()) {
                                MateButton mateButton3 = mateButton;
                                Drawable drawable2 = ContextCompat.getDrawable(addMateComponentComposer.LIZ.LIZ, R.drawable.__res_0x7f082acb);
                                ProfileLargeFontModeUtil.LIZ.getClass();
                                mateButton3.LJ(ProfileLargeFontModeUtil.LJIILIIL(12), drawable2);
                            }
                            mateButton.setStyle(MateButtonStyle.STYLE_FRESH);
                            return;
                        }
                        mateButton.setText("已发申请");
                        mateButton.LIZLLL(AddMateUtils.LIZ, ContextCompat.getDrawable(addMateComponentComposer.LIZ.LIZ, R.drawable.__res_0x7f082f8a));
                        MateButton mateButton4 = mateButton;
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        mateButton4.LJ(ProfileLargeFontModeUtil.LJIILIIL(12), null);
                        mateButton.setStyle(MateButtonStyle.STYLE_FRESH);
                        if (AddMateUtils.LJ(mateButton, this.LIZ, state)) {
                            AddMateStateType addMateStateType = state.LIZIZ;
                            this.LIZ = addMateStateType;
                            AddMateExtraParams addMateExtraParams2 = addMateExtraParams;
                            C19360110hw c19360110hw = state.LIZ;
                            if (c19360110hw != null && (user3 = c19360110hw.LIZ) != null && (uid3 = user3.getUid()) != null) {
                                str = uid3;
                            }
                            AddMateUtils.LIZLLL(addMateExtraParams2, addMateStateType, str);
                        }
                        MateButton mateButton5 = mateButton;
                        if (mateButton5 != null && mateButton5.getVisibility() == 0) {
                            return;
                        }
                        this.LIZ = null;
                        return;
                    }
                    mateButton.setText("通过申请");
                    mateButton.LIZLLL(AddMateUtils.LIZ, ContextCompat.getDrawable(addMateComponentComposer.LIZ.LIZ, R.drawable.__res_0x7f082fb5));
                    MateButton mateButton6 = mateButton;
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    mateButton6.LJ(ProfileLargeFontModeUtil.LJIILIIL(12), null);
                    mateButton.setStyle(MateButtonStyle.STYLE_FRESH);
                    if (AddMateUtils.LJ(mateButton, this.LIZ, state)) {
                        AddMateStateType addMateStateType2 = state.LIZIZ;
                        this.LIZ = addMateStateType2;
                        AddMateExtraParams addMateExtraParams3 = addMateExtraParams;
                        C19360110hw c19360110hw2 = state.LIZ;
                        if (c19360110hw2 != null && (user2 = c19360110hw2.LIZ) != null && (uid2 = user2.getUid()) != null) {
                            str = uid2;
                        }
                        AddMateUtils.LIZLLL(addMateExtraParams3, addMateStateType2, str);
                    }
                    MateButton mateButton7 = mateButton;
                    if (mateButton7 != null && mateButton7.getVisibility() == 0) {
                        return;
                    }
                    this.LIZ = null;
                    return;
                }
                mateButton.setText("加朋友");
                mateButton.LIZLLL(AddMateUtils.LIZ, ContextCompat.getDrawable(addMateComponentComposer.LIZ.LIZ, R.drawable.__res_0x7f082fb5));
                MateButton mateButton8 = mateButton;
                ProfileLargeFontModeUtil.LIZ.getClass();
                mateButton8.LJ(ProfileLargeFontModeUtil.LJIILIIL(12), null);
                mateButton.setStyle(MateButtonStyle.STYLE_FRESH);
                if (AddMateUtils.LJ(mateButton, this.LIZ, state)) {
                    AddMateStateType addMateStateType3 = state.LIZIZ;
                    this.LIZ = addMateStateType3;
                    AddMateExtraParams addMateExtraParams4 = addMateExtraParams;
                    C19360110hw c19360110hw3 = state.LIZ;
                    if (c19360110hw3 != null && (user = c19360110hw3.LIZ) != null && (uid = user.getUid()) != null) {
                        str = uid;
                    }
                    AddMateUtils.LIZLLL(addMateExtraParams4, addMateStateType3, str);
                }
                MateButton mateButton9 = mateButton;
                if (mateButton9 != null && mateButton9.getVisibility() == 0) {
                    return;
                }
                this.LIZ = null;
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        Throwable th = (Throwable) obj;
        ((FavoritesFollowedListSubFragment) aLambdaS261S0300000_38.l2).C = false;
        Function0 function0 = (Function0) aLambdaS261S0300000_38.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Function0 function02 = (Function0) aLambdaS261S0300000_38.l0;
        if (function02 != null) {
            function02.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch remote followed folder failed: ");
        sb.append(th);
        CrashlyticsWrapper.log("FavoritesFollowedListSubFragment", StringBuilderCache.release(sb));
        ((FavoritesFollowedListSubFragment) aLambdaS261S0300000_38.l2).A = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, io.reactivex.disposables.Disposable] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        CommentSendPresenter commentSendPresenter = (CommentSendPresenter) aLambdaS261S0300000_38.l2;
        C10EA c10ea = (C10EA) aLambdaS261S0300000_38.l0;
        BookCommentResp bookCommentResp = (BookCommentResp) aLambdaS261S0300000_38.l1;
        commentSendPresenter.b0(c10ea);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C10EL.LIZ(c10ea).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS261S0300000_38(c10ea, (C10EA) commentSendPresenter, (CommentSendPresenter) objectRef, (Ref.ObjectRef<Disposable>) 3), 9), new AConsumerS125S0100000_38((Function1) new ALambdaS115S0400000_38(c10ea, (C10EA) objectRef, (Ref.ObjectRef<Disposable>) commentSendPresenter, (CommentSendPresenter) bookCommentResp, (BookCommentResp) 0), 9));
        C10EN.LIZLLL(0, null);
        Disposable disposable = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).o;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C194763111q setPayloadState = (C194763111q) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        C194764111r<Object> c194764111r = ((OtherFollowerRelationViewModel) aLambdaS261S0300000_38.l2).fl1().LJIIJJI;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS261S0300000_38.l1);
        ((Function1) aLambdaS261S0300000_38.l0).invoke(mutableList);
        return C194763111q.LJIIIZ(setPayloadState, false, 0, 0L, false, 0, 0, false, 0, null, C194764111r.LIZ(c194764111r, mutableList, false, false, 6), ((OtherFollowerRelationViewModel) aLambdaS261S0300000_38.l2).fl1().LJIIL + 1, null, false, false, 0, 124927);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C194762111p setPayloadState = (C194762111p) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        C194764111r<Object> c194764111r = ((OtherFollowingRelationViewModel) aLambdaS261S0300000_38.l2).dl1().LJIJJ;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS261S0300000_38.l1);
        ((Function1) aLambdaS261S0300000_38.l0).invoke(mutableList);
        return C194762111p.LJIIIIZZ(setPayloadState, false, 0, null, false, 0, 0L, 0L, false, 0, 0, null, C194764111r.LIZ(c194764111r, mutableList, false, false, 6), ((OtherFollowingRelationViewModel) aLambdaS261S0300000_38.l2).dl1().LJIJJLI + 1, null, false, false, 0, 249855);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C194761111o setPayloadState = (C194761111o) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        C194764111r<Object> c194764111r = ((SelfFollowerRelationViewModel) aLambdaS261S0300000_38.l2).fl1().LJIIJJI;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS261S0300000_38.l1);
        ((Function1) aLambdaS261S0300000_38.l0).invoke(mutableList);
        return C194761111o.LJIIIZ(setPayloadState, false, 0, 0L, false, 0, 0, false, 0, null, C194764111r.LIZ(c194764111r, mutableList, false, false, 6), ((SelfFollowerRelationViewModel) aLambdaS261S0300000_38.l2).fl1().LJIIL + 1, null, false, false, 0, null, 0, 0, null, null, null, 8382463);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C194760111n setPayloadState = (C194760111n) obj;
        Intrinsics.checkNotNullParameter(setPayloadState, "$this$setPayloadState");
        C194764111r<Object> c194764111r = ((SelfFollowingRelationViewModel) aLambdaS261S0300000_38.l2).dl1().LJIJJ;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) aLambdaS261S0300000_38.l1);
        ((Function1) aLambdaS261S0300000_38.l0).invoke(mutableList);
        return C194760111n.LJIIIIZZ(setPayloadState, false, 0, null, false, 0, 0L, 0L, false, 0, 0, null, C194764111r.LIZ(c194764111r, mutableList, false, false, 6), ((SelfFollowingRelationViewModel) aLambdaS261S0300000_38.l2).dl1().LJIJJLI + 1, null, false, false, 0, 0, 0, 4182015);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        PageCameraDSL camera = (PageCameraDSL) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.setComponentLoadMode(ComponentLoadMode.INCREASE);
        LifeCreationAssetMethod lifeCreationAssetMethod = (LifeCreationAssetMethod) aLambdaS261S0300000_38.l2;
        C0KL2 c0kl2 = (C0KL2) aLambdaS261S0300000_38.l0;
        lifeCreationAssetMethod.getClass();
        ArrayList arrayList = new ArrayList();
        if (C041T.LIZ(c0kl2.getCameraTips())) {
            arrayList.add("life_comment_camera_tips");
        }
        camera.setCustomTag(arrayList);
        camera.basic(new ALambdaS511S0200000_38((C0KL2) aLambdaS261S0300000_38.l0, (LifeCreationAssetMethod) aLambdaS261S0300000_38.l2, 99));
        camera.feature(AFLambdaS396S0000000_38.get$arr$(328));
        ((Creation) aLambdaS261S0300000_38.l1).setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(562)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(15);
        C1214150hak.LJIIIZ(500.0f, textView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("推荐创建“");
        sb.append(((C0MC9) aLambdaS261S0300000_38.l0).LIZJ());
        sb.append("”收藏夹 去创建");
        textView.setText(StringBuilderCache.release(sb));
        C05DQ.LIZ(textView, "去创建", ResUtilKt.getColor(R.color.__res_0x7f060156), new ALambdaS115S0400000_38(textView, (DuxPopupNotice.Builder) aLambdaS261S0300000_38.l2, (C0MC9) aLambdaS261S0300000_38.l0, (FragmentActivity) aLambdaS261S0300000_38.l1, 2), null, 18);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C19253010Dt c19253010Dt = (C19253010Dt) obj;
        if (c19253010Dt != null && Intrinsics.areEqual(c19253010Dt.LIZ(), Boolean.TRUE)) {
            ((ChooseFavoritesFolderDialogLongClick) aLambdaS261S0300000_38.l2).getCallback().invoke((ChooseFavoritesFolderDialogLongClick) aLambdaS261S0300000_38.l2, 3, (FavoritesFolderInfo) aLambdaS261S0300000_38.l1);
            Aweme aweme = (Aweme) aLambdaS261S0300000_38.l0;
            if (aweme != null) {
                ChooseFavoritesFolderDialogLongClick chooseFavoritesFolderDialogLongClick = (ChooseFavoritesFolderDialogLongClick) aLambdaS261S0300000_38.l2;
                if (aweme.getCollectStatus() != 1) {
                    IAwemeService iAwemeService = chooseFavoritesFolderDialogLongClick.awemeService;
                    if (iAwemeService != null) {
                        iAwemeService.LJIIJ(1, aweme);
                    }
                    C10H8.LIZ();
                }
            }
        } else {
            DmtToast.makeNeutralToast(((ChooseFavoritesFolderDialogLongClick) aLambdaS261S0300000_38.l2).getContext(), "收藏失败,请重试").show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        Throwable th = (Throwable) obj;
        FavoritesListSubFragment favoritesListSubFragment = (FavoritesListSubFragment) aLambdaS261S0300000_38.l2;
        favoritesListSubFragment.K = false;
        favoritesListSubFragment.F = false;
        Function0 function0 = (Function0) aLambdaS261S0300000_38.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Function0 function02 = (Function0) aLambdaS261S0300000_38.l0;
        if (function02 != null) {
            function02.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch remote folder failed: ");
        sb.append(th);
        CrashlyticsWrapper.log("FavoritesSubXXX", StringBuilderCache.release(sb));
        C19270310Kk c19270310Kk = C19270310Kk.LIZIZ;
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        c19270310Kk.LJIIJ(message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        Intent intent;
        Bundle extras;
        Bundle openDetailPage = (Bundle) obj;
        Intrinsics.checkNotNullParameter(openDetailPage, "$this$openDetailPage");
        openDetailPage.putString("id", ((Aweme) aLambdaS261S0300000_38.l1).getAid());
        openDetailPage.putString("video_from", "folder_page");
        openDetailPage.putInt("video_type999", 16);
        openDetailPage.putString("userid", AccountProxyService.userService().getCurUserId());
        openDetailPage.putInt("profile_enterprise_type", ((Aweme) aLambdaS261S0300000_38.l1).getEnterpriseType());
        openDetailPage.putString("refer", "folder_page");
        openDetailPage.putString("previous_page", "folder_page");
        FavoritesFolderInfo favoritesFolderInfo = ((C19259310Ge) aLambdaS261S0300000_38.l2).i;
        FavoritesFolderInfo favoritesFolderInfo2 = null;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        String name = favoritesFolderInfo.getName();
        if (name == null) {
            name = "";
        }
        openDetailPage.putString("folder_name", name);
        FavoritesFolderInfo favoritesFolderInfo3 = ((C19259310Ge) aLambdaS261S0300000_38.l2).i;
        if (favoritesFolderInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
        } else {
            favoritesFolderInfo2 = favoritesFolderInfo3;
        }
        openDetailPage.putString("folder_id", String.valueOf(favoritesFolderInfo2.getId()));
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS261S0300000_38.l0;
        int i = 0;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            i = extras.getInt("is_from_toast", 0);
        }
        openDetailPage.putInt("is_from_toast", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        Intent intent;
        Bundle extras;
        Bundle openDetailPage = (Bundle) obj;
        Intrinsics.checkNotNullParameter(openDetailPage, "$this$openDetailPage");
        openDetailPage.putString("id", ((Aweme) aLambdaS261S0300000_38.l1).getAid());
        openDetailPage.putString("video_from", "follow_folder_page");
        openDetailPage.putInt("video_type999", 16);
        openDetailPage.putString("userid", AccountProxyService.userService().getCurUserId());
        openDetailPage.putInt("profile_enterprise_type", ((Aweme) aLambdaS261S0300000_38.l1).getEnterpriseType());
        openDetailPage.putString("refer", "follow_folder_page");
        openDetailPage.putString("previous_page", "follow_folder_page");
        FavoritesFolderInfo favoritesFolderInfo = ((C10GU) aLambdaS261S0300000_38.l2).g;
        FavoritesFolderInfo favoritesFolderInfo2 = null;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        String name = favoritesFolderInfo.getName();
        if (name == null) {
            name = "";
        }
        openDetailPage.putString("folder_name", name);
        FavoritesFolderInfo favoritesFolderInfo3 = ((C10GU) aLambdaS261S0300000_38.l2).g;
        if (favoritesFolderInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo3 = null;
        }
        openDetailPage.putString("folder_id", String.valueOf(favoritesFolderInfo3.getId()));
        FavoritesFolderInfo favoritesFolderInfo4 = ((C10GU) aLambdaS261S0300000_38.l2).g;
        if (favoritesFolderInfo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
        } else {
            favoritesFolderInfo2 = favoritesFolderInfo4;
        }
        openDetailPage.putString("to_user_id", String.valueOf(favoritesFolderInfo2.getUserId()));
        openDetailPage.putString("tab_name", C19292310Sw.LIZIZ(16));
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS261S0300000_38.l0;
        int i = 0;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            i = extras.getInt("is_from_toast", 0);
        }
        openDetailPage.putInt("is_from_toast", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        String uid;
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRouter.buildRoute(((DuxTextView) aLambdaS261S0300000_38.l1).getContext(), ((ShowIdentifyAuthInfo) aLambdaS261S0300000_38.l0).getUrl()).open();
        ShowIdentifyAuthInfo showIdentifyAuthInfo = (ShowIdentifyAuthInfo) aLambdaS261S0300000_38.l0;
        User user = ((PandaIdentityInfo) aLambdaS261S0300000_38.l2).f;
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (((PandaIdentityInfo) aLambdaS261S0300000_38.l2).LJJJLIIL()) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C19285510Qg c19285510Qg = new C19285510Qg(showIdentifyAuthInfo, uid, curUserId, str);
        JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(c19285510Qg.LIZ.getMobInfo());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c19285510Qg.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("user_id", c19285510Qg.LIZJ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", c19285510Qg.LIZIZ);
        C1490390omI.LIZ(eventMapBuilderNewBuilder, jSONObjectOrNull);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_office_certification", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identify.IdentifyInfoMobUtil", "com.ss.android.ugc.aweme.profile.panda.identify.IdentifyInfoMobUtil", "mobIdentifyInfoClick", "(Lcom/ss/android/ugc/aweme/profile/panda/identify/IdentifyInfoMobClickStruct;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        String str;
        long jCurrentTimeMillis;
        String str2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = PrivateMixViewHolder.b;
        CombineMixListResponse combineMixListResponse = (CombineMixListResponse) aLambdaS261S0300000_38.l1;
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("private_album_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.PrivateMixViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.PrivateMixViewHolder$Companion", "mobPrivateAlbumEntranceClick", "(Lcom/ss/android/ugc/aweme/profile/panda/network/response/CombineMixListResponse;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((View) aLambdaS261S0300000_38.l0).getContext(), "//aweme/private_list");
        smartRouteBuildRoute.withParam("enter_from", ((C10MG) aLambdaS261S0300000_38.l2).LIZ);
        smartRouteBuildRoute.withParam("has_recent_delete_entrance", ((C10MG) aLambdaS261S0300000_38.l2).LIZIZ);
        smartRouteBuildRoute.open();
        CombineMixListResponse combineMixListResponse2 = (CombineMixListResponse) aLambdaS261S0300000_38.l1;
        Long lLJ = ProfileTabDismissManager.LJ(10);
        if (lLJ != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - lLJ.longValue();
        } else {
            jCurrentTimeMillis = -1;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        int i2 = 1;
        if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 10001) {
            str2 = "guide";
        } else {
            str2 = "album_entrance";
        }
        eventMapBuilderNewBuilder2.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder2.appendParam("guide_duration", jCurrentTimeMillis);
        if (jCurrentTimeMillis <= -1) {
            i2 = 0;
        }
        eventMapBuilderNewBuilder2.appendParam("is_click_guide", i2);
        eventMapBuilderNewBuilder2.appendParam("is_old_tab", ProfileTabDismissManager.LIZ(10) ? 1 : 0);
        eventMapBuilderNewBuilder2.appendParam("private_album_item_cnt", combineMixListResponse2.getAwemeCombineCount());
        eventMapBuilderNewBuilder2.appendParam("recycle_bin_item_cnt", combineMixListResponse2.getRecycleAwemeCount());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_private_album", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.PrivateMixViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.PrivateMixViewHolder$Companion", "mobEnterPrivateAlbum", "(Lcom/ss/android/ugc/aweme/profile/panda/network/response/CombineMixListResponse;)V", "0");
        ProfileTabDismissManager.LIZJ(10);
        ProfileTabDismissManager.LJIIJ(10, ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        PagePublish pagePublish;
        PageEditor pageEditor;
        PageCamera pageCamera;
        PageAlbum pageAlbum;
        C0QTT merge = (C0QTT) obj;
        Intrinsics.checkNotNullParameter(merge, "$this$merge");
        FeatureConfig featureConfig = (FeatureConfig) aLambdaS261S0300000_38.l1;
        if (featureConfig != null) {
            FeatureConfig featureConfig2 = (FeatureConfig) aLambdaS261S0300000_38.l0;
            if (featureConfig2 != null && (pageAlbum = featureConfig2.getPageAlbum()) != null) {
                merge.LIZ(pageAlbum);
            } else {
                pageAlbum = CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(577)).getPageAlbum();
            }
            featureConfig.setPageAlbum(pageAlbum);
        }
        FeatureConfig featureConfig3 = (FeatureConfig) aLambdaS261S0300000_38.l1;
        PagePreview pagePreview = null;
        if (featureConfig3 != null) {
            FeatureConfig featureConfig4 = (FeatureConfig) aLambdaS261S0300000_38.l2;
            if (featureConfig4 != null) {
                pageCamera = featureConfig4.getPageCamera();
            } else {
                pageCamera = null;
            }
            featureConfig3.setPageCamera(pageCamera);
        }
        FeatureConfig featureConfig5 = (FeatureConfig) aLambdaS261S0300000_38.l1;
        if (featureConfig5 != null) {
            FeatureConfig featureConfig6 = (FeatureConfig) aLambdaS261S0300000_38.l2;
            if (featureConfig6 != null) {
                pageEditor = featureConfig6.getPageEditor();
            } else {
                pageEditor = null;
            }
            featureConfig5.setPageEditor(pageEditor);
        }
        FeatureConfig featureConfig7 = (FeatureConfig) aLambdaS261S0300000_38.l1;
        if (featureConfig7 != null) {
            FeatureConfig featureConfig8 = (FeatureConfig) aLambdaS261S0300000_38.l2;
            if (featureConfig8 != null) {
                pagePublish = featureConfig8.getPagePublish();
            } else {
                pagePublish = null;
            }
            featureConfig7.setPagePublish(pagePublish);
        }
        FeatureConfig featureConfig9 = (FeatureConfig) aLambdaS261S0300000_38.l1;
        if (featureConfig9 != null) {
            FeatureConfig featureConfig10 = (FeatureConfig) aLambdaS261S0300000_38.l2;
            if (featureConfig10 != null) {
                pagePreview = featureConfig10.getPagePreview();
            }
            featureConfig9.setPagePreview(pagePreview);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        String uid;
        String uid2;
        String nickname;
        List listMutableListOf;
        String uid3;
        String nickname2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        IExternalConversationService conversationService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService();
        Intrinsics.checkNotNullExpressionValue(conversationService, "<get-conversationService>(...)");
        Context context = ((ViewGroup) aLambdaS261S0300000_38.l2).getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        User userLJIIIIZZ = ((C378970Emi) aLambdaS261S0300000_38.l1).LJIIIIZZ();
        if (userLJIIIIZZ != null) {
            uid = userLJIIIIZZ.getUid();
        } else {
            uid = null;
        }
        c0lkr.LIZIZ = uid;
        c0lkr.LJI = "friend_application_list";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS261S0300000_38.l0;
        C378970Emi c378970Emi = (C378970Emi) aLambdaS261S0300000_38.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindReferStyle reply onClick, applyMsg: ");
        sb.append((String) objectRef.element);
        sb.append(", uid: ");
        User userLJIIIIZZ2 = c378970Emi.LJIIIIZZ();
        if (userLJIIIIZZ2 != null) {
            uid2 = userLJIIIIZZ2.getUid();
        } else {
            uid2 = null;
        }
        sb.append(uid2);
        sb.append(", nickname: ");
        User userLJIIIIZZ3 = c378970Emi.LJIIIIZZ();
        if (userLJIIIIZZ3 != null) {
            nickname = userLJIIIIZZ3.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", status: ");
        sb.append(c378970Emi.LJII());
        RelationLog.i("Social_Friends_MateApplyNoticeViewHolder", StringBuilderCache.release(sb));
        businessExtra.setNeedHalfScreen(true);
        businessExtra.setAutoFocus(true);
        T t2 = objectRef.element;
        if (t2 != 0) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(t2);
        } else {
            listMutableListOf = null;
        }
        User userLJIIIIZZ4 = c378970Emi.LJIIIIZZ();
        if (userLJIIIIZZ4 != null) {
            uid3 = userLJIIIIZZ4.getUid();
        } else {
            uid3 = null;
        }
        Long lValueOf = Long.valueOf(DataTransferHelperKt.LJFF(uid3));
        User userLJIIIIZZ5 = c378970Emi.LJIIIIZZ();
        if (userLJIIIIZZ5 != null) {
            nickname2 = userLJIIIIZZ5.getNickname();
        } else {
            nickname2 = null;
        }
        if (c378970Emi.LJII() == MateApplyStatusEnum.MATE_APPLY_CHECKING.getValue() || c378970Emi.LJII() == MateApplyStatusEnum.MATE_APPLY_ADDED_EXPIRED.getValue() || c378970Emi.LJII() == MateApplyStatusEnum.MATE_APPLY_ADDED_FIRST.getValue()) {
            z = true;
        }
        businessExtra.setFastReplyRefInfo(conversationService.LJJII(listMutableListOf, lValueOf, nickname2, z));
        c0lkr.LJIIIIZZ = businessExtra;
        conversationService.LJIILL(context, c0lkr.LIZ(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        String str;
        Boolean boolValueOf;
        boolean z;
        C10EY c10eyLIZ;
        String strLIZLLL;
        C10EA c10ea;
        C10E4 c10e4;
        Function0<Unit> function0;
        MutableLiveData<C10EA> mutableLiveData;
        C10EA c10ea2;
        C10EA c10ea3;
        C10EY c10ey;
        C10EA c10ea4;
        C10EY c10ey2;
        String str2;
        String str3;
        Integer numValueOf;
        MutableLiveData<BookUserCommentStruct> mutableLiveData2;
        BookUserCommentStruct value;
        C10EA c10ea5;
        C10EI c10ei;
        BookCommentResp bookCommentResp = (BookCommentResp) obj;
        C10EN.LIZ((C10EA) aLambdaS261S0300000_38.l0, bookCommentResp);
        Disposable disposable = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).p;
        if (disposable != null) {
            disposable.dispose();
        }
        bookCommentResp.setClickUidForFe(((CommentSendPresenter) aLambdaS261S0300000_38.l2).j);
        C19254110Ee c19254110Ee = (C19254110Ee) aLambdaS261S0300000_38.l1;
        if (c19254110Ee != null && (c10ea5 = c19254110Ee.b) != null && (c10ei = c10ea5.LIZLLL) != null) {
            c10ei.LIZ = bookCommentResp;
        }
        C10EA c10ea6 = (C10EA) aLambdaS261S0300000_38.l0;
        BookDetailParams bookDetailParams = c10ea6.LIZ;
        CommentStruct comment = bookCommentResp.getComment();
        BookDetailParams bookDetailParams2 = null;
        if (comment != null) {
            str = comment.cid;
        } else {
            str = null;
        }
        boolean z2 = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).a0().c;
        LearningBookDetailViewModel learningBookDetailViewModelZ = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).Z();
        if (learningBookDetailViewModelZ != null && (mutableLiveData2 = learningBookDetailViewModelZ.A) != null && (value = mutableLiveData2.getValue()) != null) {
            boolValueOf = Boolean.valueOf(C10E0.LIZ(value));
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (((C10EA) aLambdaS261S0300000_38.l0).LIZLLL instanceof C10E9)) {
            z = true;
        } else {
            z = false;
        }
        C10EW.LJFF(bookDetailParams, c10ea6, str, z2, z);
        if (bookCommentResp.status_code == 0) {
            C19254110Ee c19254110Ee2 = (C19254110Ee) aLambdaS261S0300000_38.l1;
            if (c19254110Ee2 != null && (c10ea4 = c19254110Ee2.b) != null && (c10ey2 = c10ea4.LIZIZ) != null) {
                c10eyLIZ = C10EY.LIZ(c10ey2);
                if (c10eyLIZ != null) {
                    CommentSendPresenter commentSendPresenter = (CommentSendPresenter) aLambdaS261S0300000_38.l2;
                    CommentStruct comment2 = bookCommentResp.getComment();
                    if (comment2 != null) {
                        str2 = comment2.cid;
                    } else {
                        str2 = null;
                    }
                    c10eyLIZ.LJIIIIZZ(str2);
                    CommentStruct comment3 = bookCommentResp.getComment();
                    if (comment3 != null) {
                        str3 = comment3.text;
                    } else {
                        str3 = null;
                    }
                    c10eyLIZ.LJIIIZ(str3);
                    LearningBookRatingBar learningBookRatingBar = commentSendPresenter.l;
                    if (learningBookRatingBar != null) {
                        numValueOf = Integer.valueOf(learningBookRatingBar.getRating());
                    } else {
                        numValueOf = null;
                    }
                    c10eyLIZ.LJIIJ(String.valueOf(numValueOf));
                    c10eyLIZ.LJIILJJIL(AccountProxyService.userService().getCurUser().getNickname());
                    c10eyLIZ.LJIIJJI();
                }
            } else {
                c10eyLIZ = null;
            }
            C19254110Ee c19254110Ee3 = (C19254110Ee) aLambdaS261S0300000_38.l1;
            if (c19254110Ee3 == null || (c10ea3 = c19254110Ee3.b) == null || (c10ey = c10ea3.LIZIZ) == null || (strLIZLLL = c10ey.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            C19254110Ee c19254110Ee4 = (C19254110Ee) aLambdaS261S0300000_38.l1;
            C1349240l6d c1349240l6d = new C1349240l6d(strLIZLLL);
            c1349240l6d.LJFF = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fknowledge_reactlynx%2Fknowledge_reactlynx%2Fpages%2Fbook_comment_share%2Ftemplate.js&channel=knowledge_reactlynx&bundle=pages/book_comment_share/template.js&dynamic=3";
            if (c19254110Ee4 != null && (c10ea2 = c19254110Ee4.b) != null) {
                bookDetailParams2 = c10ea2.LIZ;
            }
            c1349240l6d.LIZJ = bookDetailParams2;
            c1349240l6d.LIZIZ = c10eyLIZ;
            c1349240l6d.LJ = C19253910Ec.LIZ;
            final C1349230l6c c1349230l6cLIZ = c1349240l6d.LIZ();
            LearningBookDetailViewModel learningBookDetailViewModelZ2 = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).Z();
            if (learningBookDetailViewModelZ2 != null && (mutableLiveData = learningBookDetailViewModelZ2.w) != null) {
                mutableLiveData.setValue((C10EA) aLambdaS261S0300000_38.l0);
            }
            if (((CommentSendPresenter) aLambdaS261S0300000_38.l2).a0().c) {
                final CommentSendPresenter commentSendPresenter2 = (CommentSendPresenter) aLambdaS261S0300000_38.l2;
                commentSendPresenter2.f7599m.postDelayed(new Runnable() { // from class: X.0l6i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = commentSendPresenter2.getQContext().context();
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BookShareToDailyDialog(currentActivity, c1349230l6cLIZ));
                    }
                }, 500L);
            }
            C19254110Ee c19254110Ee5 = (C19254110Ee) aLambdaS261S0300000_38.l1;
            if (c19254110Ee5 != null && (c10ea = c19254110Ee5.b) != null && (c10e4 = c10ea.LJ) != null && (function0 = c10e4.LIZJ) != null) {
                function0.invoke();
            }
        } else {
            ((CommentSendPresenter) aLambdaS261S0300000_38.l2).c0((C10EA) aLambdaS261S0300000_38.l0, bookCommentResp);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS261S0300000_38 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS261S0300000_38.invoke$21(kotlin.jvm.internal.ALambdaS261S0300000_38, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        String str;
        Boolean boolValueOf;
        boolean z;
        MutableLiveData<C10EA> mutableLiveData;
        C10EY c10eyLIZ;
        String strLIZLLL;
        Function0<Unit> function0;
        MutableLiveData<C10EA> mutableLiveData2;
        String str2;
        String str3;
        MutableLiveData<BookUserCommentStruct> mutableLiveData3;
        BookUserCommentStruct value;
        BookCommentResp bookCommentResp = (BookCommentResp) obj;
        C10EN.LIZ((C10EA) aLambdaS261S0300000_38.l0, bookCommentResp);
        bookCommentResp.setClickUidForFe(((CommentSendPresenter) aLambdaS261S0300000_38.l2).j);
        C10EA c10ea = (C10EA) aLambdaS261S0300000_38.l0;
        C10EI c10ei = c10ea.LIZLLL;
        if (c10ei != null) {
            c10ei.LIZ = bookCommentResp;
        }
        BookDetailParams bookDetailParams = c10ea.LIZ;
        CommentStruct comment = bookCommentResp.getComment();
        Integer numValueOf = null;
        if (comment != null) {
            str = comment.cid;
        } else {
            str = null;
        }
        boolean z2 = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).a0().c;
        LearningBookDetailViewModel learningBookDetailViewModelZ = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).Z();
        if (learningBookDetailViewModelZ != null && (mutableLiveData3 = learningBookDetailViewModelZ.A) != null && (value = mutableLiveData3.getValue()) != null) {
            boolValueOf = Boolean.valueOf(C10E0.LIZ(value));
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (((C10EA) aLambdaS261S0300000_38.l0).LIZLLL instanceof C10E9)) {
            z = true;
        } else {
            z = false;
        }
        C10EW.LJFF(bookDetailParams, c10ea, str, z2, z);
        if (bookCommentResp.status_code == 0) {
            C10EY c10ey = ((C10EA) aLambdaS261S0300000_38.l0).LIZIZ;
            if (c10ey != null) {
                c10eyLIZ = C10EY.LIZ(c10ey);
                if (c10eyLIZ != null) {
                    CommentSendPresenter commentSendPresenter = (CommentSendPresenter) aLambdaS261S0300000_38.l2;
                    CommentStruct comment2 = bookCommentResp.getComment();
                    if (comment2 != null) {
                        str2 = comment2.cid;
                    } else {
                        str2 = null;
                    }
                    c10eyLIZ.LJIIIIZZ(str2);
                    CommentStruct comment3 = bookCommentResp.getComment();
                    if (comment3 != null) {
                        str3 = comment3.text;
                    } else {
                        str3 = null;
                    }
                    c10eyLIZ.LJIIIZ(str3);
                    LearningBookRatingBar learningBookRatingBar = commentSendPresenter.l;
                    if (learningBookRatingBar != null) {
                        numValueOf = Integer.valueOf(learningBookRatingBar.getRating());
                    }
                    c10eyLIZ.LJIIJ(String.valueOf(numValueOf));
                    c10eyLIZ.LJIILJJIL(AccountProxyService.userService().getCurUser().getNickname());
                    c10eyLIZ.LJIIJJI();
                }
            } else {
                c10eyLIZ = null;
            }
            C10EY c10ey2 = ((C10EA) aLambdaS261S0300000_38.l0).LIZIZ;
            if (c10ey2 == null || (strLIZLLL = c10ey2.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            C10EA c10ea2 = (C10EA) aLambdaS261S0300000_38.l0;
            C1349240l6d c1349240l6d = new C1349240l6d(strLIZLLL);
            c1349240l6d.LJFF = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fknowledge_reactlynx%2Fknowledge_reactlynx%2Fpages%2Fbook_comment_share%2Ftemplate.js&channel=knowledge_reactlynx&bundle=pages/book_comment_share/template.js&dynamic=3";
            c1349240l6d.LIZJ = c10ea2.LIZ;
            c1349240l6d.LIZIZ = c10eyLIZ;
            c1349240l6d.LJ = C19253910Ec.LIZ;
            final C1349230l6c c1349230l6cLIZ = c1349240l6d.LIZ();
            LearningBookDetailViewModel learningBookDetailViewModelZ2 = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).Z();
            if (learningBookDetailViewModelZ2 != null && (mutableLiveData2 = learningBookDetailViewModelZ2.w) != null) {
                mutableLiveData2.setValue((C10EA) aLambdaS261S0300000_38.l0);
            }
            if (((CommentSendPresenter) aLambdaS261S0300000_38.l2).a0().c) {
                final CommentSendPresenter commentSendPresenter2 = (CommentSendPresenter) aLambdaS261S0300000_38.l2;
                commentSendPresenter2.f7599m.postDelayed(new Runnable() { // from class: X.0l6j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = commentSendPresenter2.getQContext().context();
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BookShareToDailyDialog(currentActivity, c1349230l6cLIZ));
                    }
                }, 500L);
            }
            C10E4 c10e4 = ((C10EA) aLambdaS261S0300000_38.l0).LJ;
            if (c10e4 != null && (function0 = c10e4.LIZJ) != null) {
                function0.invoke();
            }
        } else {
            C10EI c10ei2 = ((C10EA) aLambdaS261S0300000_38.l0).LIZLLL;
            if (c10ei2 != null) {
                BookCommentResp bookCommentResp2 = new BookCommentResp(null, "", "");
                CommentSendPresenter commentSendPresenter3 = (CommentSendPresenter) aLambdaS261S0300000_38.l2;
                bookCommentResp2.status_code = -1;
                bookCommentResp2.setClickUidForFe(commentSendPresenter3.j);
                c10ei2.LIZ = bookCommentResp2;
            }
            LearningBookDetailViewModel learningBookDetailViewModelZ3 = ((CommentSendPresenter) aLambdaS261S0300000_38.l2).Z();
            if (learningBookDetailViewModelZ3 != null && (mutableLiveData = learningBookDetailViewModelZ3.w) != null) {
                mutableLiveData.postValue((C10EA) aLambdaS261S0300000_38.l0);
            }
        }
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS261S0300000_38.l1).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS261S0300000_38 aLambdaS261S0300000_38, Object obj) {
        C970150bFC c970150bFC = (C970150bFC) obj;
        DmtStatusView dmtStatusView = ((ChooseVideos2FavoritesPanel) aLambdaS261S0300000_38.l2).statusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.setVisibility(4);
        FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) c970150bFC.LIZ;
        if (favoritesFolderInfo != null) {
            C19252910Ds.LIZ().LJFF = favoritesFolderInfo;
        }
        FavoritesFolderInfo folder = (FavoritesFolderInfo) aLambdaS261S0300000_38.l0;
        long size = ((List) aLambdaS261S0300000_38.l1).size();
        Intrinsics.checkNotNullParameter(folder, "folder");
        Bundle bundle = C19252910Ds.LIZ().LJIIZILJ;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_to_favorite_folder", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("folder_name", String.valueOf(folder.getName())), TuplesKt.to("folder_id", String.valueOf(folder.getId())), TuplesKt.to("video_cnt", String.valueOf(size)), TuplesKt.to("enter_from", bundle.getString("mob_panel_enter_from", "")), TuplesKt.to("click_position", bundle.getString("mob_panel_evoke_by", ""))), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onAddVideoToFavoritesFolder", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;J)V", ProfileManager.VERSION);
        if (TextUtils.equals(C19252910Ds.LIZ().LIZIZ, "favorite_page") && TextUtils.equals(C19252910Ds.LIZ().LIZJ, "favorite_page")) {
            ((ChooseVideos2FavoritesPanel) aLambdaS261S0300000_38.l2).openFolderDetailPage((FavoritesFolderInfo) aLambdaS261S0300000_38.l0);
        } else {
            DmtToast.makeNeutralToast(((ChooseVideos2FavoritesPanel) aLambdaS261S0300000_38.l2).getContext(), ((ChooseVideos2FavoritesPanel) aLambdaS261S0300000_38.l2).getString(R.string.__res_0x7f117c7b, Integer.valueOf(((List) aLambdaS261S0300000_38.l1).size()))).show();
        }
        ChooseVideos2FavoritesPanel chooseVideos2FavoritesPanel = (ChooseVideos2FavoritesPanel) aLambdaS261S0300000_38.l2;
        chooseVideos2FavoritesPanel.callback.invoke(chooseVideos2FavoritesPanel.getDialog(), 0, c970150bFC.LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(CardEntryManagerV2 cardEntryManagerV2, FragmentActivity fragmentActivity, User user, int i) {
        super(1);
        this.$t = i;
        this.l2 = cardEntryManagerV2;
        this.l0 = fragmentActivity;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(CommentSendPresenter commentSendPresenter, C10EA c10ea, BookCommentResp bookCommentResp, int i) {
        super(1);
        this.$t = i;
        this.l2 = commentSendPresenter;
        this.l0 = c10ea;
        this.l1 = bookCommentResp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(RemarkEditViewV2 remarkEditViewV2, RemarkEditDialogConfig remarkEditDialogConfig, RemarkEditDialogMobParams remarkEditDialogMobParams, int i) {
        super(1);
        this.$t = i;
        this.l2 = remarkEditViewV2;
        this.l0 = remarkEditDialogConfig;
        this.l1 = remarkEditDialogMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(LifeCreationAssetMethod lifeCreationAssetMethod, C0KL2 c0kl2, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l2 = lifeCreationAssetMethod;
        this.l0 = c0kl2;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(C19420210rd c19420210rd, MateButton mateButton, User user, int i) {
        super(1);
        this.$t = i;
        this.l2 = c19420210rd;
        this.l0 = mateButton;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(ChooseVideos2FavoritesPanel chooseVideos2FavoritesPanel, ChooseVideos2FavoritesPanel chooseVideos2FavoritesPanel2, FavoritesFolderInfo favoritesFolderInfo, List<String> list) {
        super(1);
        this.$t = list;
        this.l2 = chooseVideos2FavoritesPanel;
        this.l0 = chooseVideos2FavoritesPanel2;
        this.l1 = favoritesFolderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS261S0300000_38(C0MC9 c0mc9, DuxPopupNotice.Builder builder, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0mc9;
        this.l2 = builder;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS261S0300000_38(FeedItemFragmentVM feedItemFragmentVM, FeedItemFragmentVM feedItemFragmentVM2, PadHomepageGridServiceImpl padHomepageGridServiceImpl, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = feedItemFragmentVM;
        this.l2 = feedItemFragmentVM2;
        this.l1 = padHomepageGridServiceImpl;
    }
}
