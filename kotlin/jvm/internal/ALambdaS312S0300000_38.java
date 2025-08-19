package kotlin.jvm.internal;

import X.C0MCF;
import X.C0XM7;
import X.C1050920dLT;
import X.C10AG;
import X.C10BG;
import X.C10RN;
import X.C10SC;
import X.C10YT;
import X.C10ZG;
import X.C10ZO;
import X.C10ZV;
import X.C1146020for;
import X.C1212670hYM;
import X.C1281390jLC;
import X.C1501905na;
import X.C19244810Ap;
import X.C19282510Pc;
import X.C19339210eZ;
import X.C19351310gW;
import X.C19380610lF;
import X.C19458410xn;
import X.C19458510xo;
import X.C194724110d;
import X.C19512111Fk;
import X.C1DXS;
import X.C2226908hE;
import X.C2242301Cin;
import X.C415230G9u;
import X.C556160Lkp;
import X.C845903Cc;
import X.C853780XUn;
import X.InterfaceC1477705jg;
import X.InterfaceC19353310gq;
import X.InterfaceC19375910kU;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ezviewmodel.EzViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.utils.DouyinContactPermissionDialogHelper;
import com.ss.android.ugc.aweme.contact.utils.DouyinContactPermissionDialogHelper$dialog$2$1$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock;
import com.ss.android.ugc.aweme.friends.add.ManualRelationLayout;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy;
import com.ss.android.ugc.aweme.profile.panda.bubble.CollectBubbleDotManager;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameUser;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectBottomBatchManageTask;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavBottomBatchManageTask;
import com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel;
import com.ss.android.ugc.aweme.profile.tab2.vh.components.WaterFallUserInfoComponent;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationActionLayout;
import com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import com.ss.android.ugc.aweme.userservice.jedi.repository.UserRepository;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public class ALambdaS312S0300000_38 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(C10RN c10rn, CollectBottomBatchManageTask collectBottomBatchManageTask, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c10rn;
        this.l2 = collectBottomBatchManageTask;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(C10RN c10rn, FavBottomBatchManageTask favBottomBatchManageTask, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = c10rn;
        this.l2 = favBottomBatchManageTask;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(C19458410xn c19458410xn, View view, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = c19458410xn;
        this.l1 = view;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(Context context, C1146020for c1146020for, DouyinContactPermissionDialogHelper douyinContactPermissionDialogHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1146020for;
        this.l2 = douyinContactPermissionDialogHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(View view, PandaTabLayout pandaTabLayout, View view2, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = pandaTabLayout;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(Fragment fragment, KClass kClass, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.l1 = kClass;
        this.l2 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(PandaHeaderAvatarMy pandaHeaderAvatarMy, User user, C1281390jLC c1281390jLC, int i) {
        super(0);
        this.$t = i;
        this.l2 = pandaHeaderAvatarMy;
        this.l0 = user;
        this.l1 = c1281390jLC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(RelationActionLayout relationActionLayout, LifecycleOwner lifecycleOwner, FollowStatus followStatus, int i) {
        super(0);
        this.$t = i;
        this.l2 = relationActionLayout;
        this.l0 = lifecycleOwner;
        this.l1 = followStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS312S0300000_38(BizAdapterFoldModeWrapper bizAdapterFoldModeWrapper, BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper2, Pair<Integer, Integer> pair, Object obj) {
        super(0);
        this.$t = obj;
        this.l2 = bizAdapterFoldModeWrapper;
        this.l0 = bizAdapterFoldModeWrapper2;
        this.l1 = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        C19351310gW c19351310gW = new C19351310gW((Context) aLambdaS312S0300000_38.l0, (C1146020for) aLambdaS312S0300000_38.l1);
        c19351310gW.LJI = new DouyinContactPermissionDialogHelper$dialog$2$1$1((DouyinContactPermissionDialogHelper) aLambdaS312S0300000_38.l2);
        return c19351310gW;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS312S0300000_38 aLambdaS312S0300000_38) throws Throwable {
        PandaHeaderAvatarMy pandaHeaderAvatarMy = (PandaHeaderAvatarMy) aLambdaS312S0300000_38.l2;
        pandaHeaderAvatarMy.LJLJJLL(pandaHeaderAvatarMy.LJJJJLL(), (User) aLambdaS312S0300000_38.l0, (C1281390jLC) aLambdaS312S0300000_38.l1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS312S0300000_38 aLambdaS312S0300000_38) throws Throwable {
        PandaHeaderAvatarMy pandaHeaderAvatarMy = (PandaHeaderAvatarMy) aLambdaS312S0300000_38.l2;
        pandaHeaderAvatarMy.LJLJJLL(pandaHeaderAvatarMy.LJJJJLL(), (User) aLambdaS312S0300000_38.l0, (C1281390jLC) aLambdaS312S0300000_38.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((C19458510xo) aLambdaS312S0300000_38.l2).u2(true);
        InterfaceC1477705jg interfaceC1477705jg = ((C19458510xo) aLambdaS312S0300000_38.l2).f4707t;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClickDiggItem((View) aLambdaS312S0300000_38.l1, (Aweme) aLambdaS312S0300000_38.l0, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((C19458510xo) aLambdaS312S0300000_38.l2).u2(false);
        InterfaceC1477705jg interfaceC1477705jg = ((C19458510xo) aLambdaS312S0300000_38.l2).f4707t;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClickDiggItem((View) aLambdaS312S0300000_38.l1, (Aweme) aLambdaS312S0300000_38.l0, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((C19458410xn) aLambdaS312S0300000_38.l2).u2(true);
        InterfaceC1477705jg interfaceC1477705jg = ((C19458410xn) aLambdaS312S0300000_38.l2).f4707t;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClickDiggItem((View) aLambdaS312S0300000_38.l1, (Aweme) aLambdaS312S0300000_38.l0, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((C19458410xn) aLambdaS312S0300000_38.l2).u2(false);
        InterfaceC1477705jg interfaceC1477705jg = ((C19458410xn) aLambdaS312S0300000_38.l2).f4707t;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClickDiggItem((View) aLambdaS312S0300000_38.l1, (Aweme) aLambdaS312S0300000_38.l0, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((C10RN) aLambdaS312S0300000_38.l1).b.removeObserver(((CollectBottomBatchManageTask) aLambdaS312S0300000_38.l2).f);
        ((C10RN) aLambdaS312S0300000_38.l1).b.observe((Fragment) aLambdaS312S0300000_38.l0, ((CollectBottomBatchManageTask) aLambdaS312S0300000_38.l2).f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((C10RN) aLambdaS312S0300000_38.l1).d.removeObserver(((FavBottomBatchManageTask) aLambdaS312S0300000_38.l2).g);
        ((C10RN) aLambdaS312S0300000_38.l1).d.observe((Fragment) aLambdaS312S0300000_38.l0, ((FavBottomBatchManageTask) aLambdaS312S0300000_38.l2).g);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((WaterFallUserInfoComponent) aLambdaS312S0300000_38.l2).LJJIFFI(true);
        C1DXS c1dxs = (C1DXS) ((WaterFallUserInfoComponent) aLambdaS312S0300000_38.l2).LJIIIIZZ(C1DXS.class);
        if (c1dxs != null) {
            View view = (View) aLambdaS312S0300000_38.l1;
            Aweme aweme = (Aweme) aLambdaS312S0300000_38.l0;
            InterfaceC1477705jg interfaceC1477705jg = c1dxs.LJII;
            if (interfaceC1477705jg != null) {
                interfaceC1477705jg.onClickDiggItem(view, aweme, 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((WaterFallUserInfoComponent) aLambdaS312S0300000_38.l2).LJJIFFI(false);
        C1DXS c1dxs = (C1DXS) ((WaterFallUserInfoComponent) aLambdaS312S0300000_38.l2).LJIIIIZZ(C1DXS.class);
        if (c1dxs != null) {
            View view = (View) aLambdaS312S0300000_38.l1;
            Aweme aweme = (Aweme) aLambdaS312S0300000_38.l0;
            InterfaceC1477705jg interfaceC1477705jg = c1dxs.LJII;
            if (interfaceC1477705jg != null) {
                interfaceC1477705jg.onClickDiggItem(view, aweme, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        boolean z;
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(((RelationActionLayout) aLambdaS312S0300000_38.l2).getContext());
        RelationActionLayout relationActionLayout = (RelationActionLayout) aLambdaS312S0300000_38.l2;
        C10YT c10yt = new C10YT(fragmentActivityTryAsFragmentActivity, relationActionLayout.g);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS312S0300000_38.l0;
        FollowStatus followStatus = (FollowStatus) aLambdaS312S0300000_38.l1;
        RelationItemViewMobParams relationItemViewMobParams = relationActionLayout.c;
        c10yt.LIZJ = relationItemViewMobParams.LIZ;
        if (relationItemViewMobParams.LJJI == 0) {
            z = true;
        } else {
            z = false;
        }
        c10yt.LJFF = z;
        c10yt.LJI = lifecycleOwner;
        relationActionLayout.getRecommendScene();
        c10yt.LIZLLL = followStatus;
        c10yt.LJ = relationActionLayout.c.LJJ;
        c10yt.LJII = "recommend_user_dialog";
        return c10yt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ((BizAdapterFoldModeWrapper) aLambdaS312S0300000_38.l2).notifyItemRangeChanged(((Number) ((Pair) aLambdaS312S0300000_38.l0).getFirst()).intValue(), ((Number) ((Pair) aLambdaS312S0300000_38.l0).getSecond()).intValue(), aLambdaS312S0300000_38.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        Fragment fragmentRequireParentFragment = ((Fragment) aLambdaS312S0300000_38.l0).requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        return (EzViewModel) new ViewModelProvider(fragmentRequireParentFragment).get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS312S0300000_38.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS312S0300000_38.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        Fragment fragmentRequireParentFragment = ((Fragment) aLambdaS312S0300000_38.l0).requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(fragmentRequireParentFragment, "requireParentFragment(...)");
        return (EzViewModel) new ViewModelProvider(fragmentRequireParentFragment).get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS312S0300000_38.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS312S0300000_38.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        SelfFollowerRemoveButtonCellBlock selfFollowerRemoveButtonCellBlock = (SelfFollowerRemoveButtonCellBlock) aLambdaS312S0300000_38.l2;
        View view = (View) aLambdaS312S0300000_38.l1;
        User user = (User) aLambdaS312S0300000_38.l0;
        selfFollowerRemoveButtonCellBlock.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "fans");
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("register_from", user.getRegisterFrom());
        eventMapBuilderNewBuilder.appendParam("home_enter_page", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_fans", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock", "com.ss.android.ugc.aweme.following.refactor.blocks.SelfFollowerRemoveButtonCellBlock", "tryToRemoveFans", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        if (!NetworkUtils.isNetworkAvailable(view.getContext())) {
            DuxToast.showText(view.getContext(), R.string.network_unavailable);
        } else {
            LifecycleOwner lifecycleOwner = selfFollowerRemoveButtonCellBlock.LIZLLL;
            if (lifecycleOwner != null) {
                C19512111Fk.LIZIZ.removeFollowerDelegate(lifecycleOwner, user, new AConsumerS125S0100000_38(user, 74), new AConsumerS125S0100000_38(user, 75));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        PandaNickNameUser pandaNickNameUser = (PandaNickNameUser) aLambdaS312S0300000_38.l2;
        User user = (User) aLambdaS312S0300000_38.l1;
        FollowStatus followStatus = (FollowStatus) aLambdaS312S0300000_38.l0;
        pandaNickNameUser.getClass();
        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
            C10ZG c10zg = (C10ZG) pandaNickNameUser.LJJIJ(C10ZG.class);
            if (!C10SC.LIZ(user, false) && c10zg != null) {
                c10zg.LJLJJLL(followStatus, user);
            }
        } else {
            C10ZO c10zo = (C10ZO) pandaNickNameUser.LJJIJ(C10ZO.class);
            C10ZV c10zv = null;
            if (c10zo != null && !ProfileFunctionAreaRefactorExperiment.LIZ()) {
                c10zv = c10zo.e;
            }
            if (!C10SC.LIZ(user, false) && c10zv != null) {
                c10zv.LJJIJL(followStatus, user);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        C2242301Cin c2242301Cin;
        List<User> listLJJIJL;
        User user;
        InterfaceC19375910kU interfaceC19375910kU;
        C194724110d c194724110d = (C194724110d) aLambdaS312S0300000_38.l2;
        BaseNotice baseNotice = (BaseNotice) aLambdaS312S0300000_38.l1;
        INoticeMobParams iNoticeMobParams = (INoticeMobParams) aLambdaS312S0300000_38.l0;
        WeakReference<InterfaceC19375910kU> weakReference = c194724110d.LJFF;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<InterfaceC19375910kU> weakReference2 = c194724110d.LJFF;
            if (weakReference2 != null && (interfaceC19375910kU = weakReference2.get()) != null) {
                interfaceC19375910kU.LIZIZ();
            }
            c194724110d.LIZIZ.LJ(baseNotice, iNoticeMobParams);
            BaseNotice baseNotice2 = c194724110d.LIZJ;
            if (baseNotice2 != null && (c2242301Cin = baseNotice2.interactiveGeneralNoticeStruct) != null && (listLJJIJL = c2242301Cin.LJJIJL()) != null && (user = listLJJIJL.get(0)) != null) {
                C19512111Fk.LIZIZ.removeFollower(c194724110d.LIZ, user.getUid(), user.getSecUid(), new AConsumerS125S0100000_38(c194724110d, 144), new Consumer() { // from class: X.04ZB
                    @Override // io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    }
                });
            }
            WeakReference<InterfaceC19375910kU> weakReference3 = c194724110d.LJFF;
            if (weakReference3 != null) {
                weakReference3.clear();
            }
            c194724110d.LJFF = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        ArrayList arrayList = new ArrayList();
        List<C19244810Ap> listLLLILZJ = ((C10AG) ((RecyclerView.Adapter) aLambdaS312S0300000_38.l1)).LLLILZJ();
        if (listLLLILZJ != null) {
            int size = listLLLILZJ.size();
            for (int i = 0; i < size; i++) {
                if (listLLLILZJ.get(i).LJII() == PadChannelCardDataType.AWEME.getValue()) {
                    Object objLIZJ = listLLLILZJ.get(i).LIZJ();
                    if ((objLIZJ instanceof Aweme) && objLIZJ != null) {
                        arrayList.add(objLIZJ);
                    }
                }
            }
        }
        String str = ((PadChannelNormalSection) aLambdaS312S0300000_38.l0).getMPageKey().LIZ;
        String mSectionId = ((PadChannelNormalSection) aLambdaS312S0300000_38.l0).getMSectionId();
        if (mSectionId == null) {
            mSectionId = "";
        }
        return new C10BG(arrayList, str, mSectionId, ((PadChannelNormalSection) aLambdaS312S0300000_38.l2).getMSectionCardOffset());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        String str;
        Object obj;
        C19282510Pc c19282510Pc;
        String str2;
        String str3;
        PandaTabLayout pandaTabLayout;
        ProfileTabViewModel profileTabViewModel;
        int iCl1;
        DmtTabLayout dmtTabLayout;
        DmtTabLayout dmtTabLayout2;
        DmtTabLayout.Tab tabAt;
        View customView;
        Guideline guideline;
        C853780XUn c853780XUn = ((PandaTabLayout) aLambdaS312S0300000_38.l2).r.LIZ;
        C2226908hE c2226908hE = null;
        if (c853780XUn != null) {
            str = c853780XUn.LIZJ;
        } else {
            str = null;
        }
        String str4 = "";
        int i = -1;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            DuxBadgeView duxBadgeViewLJLIL = ((PandaTabLayout) aLambdaS312S0300000_38.l2).LJLIL();
            if (duxBadgeViewLJLIL != null) {
                duxBadgeViewLJLIL.setMode(3);
            }
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIJI() > 1.0f && (profileTabViewModel = (pandaTabLayout = (PandaTabLayout) aLambdaS312S0300000_38.l2).j) != null && (iCl1 = profileTabViewModel.cl1(16)) >= 0 && (dmtTabLayout = pandaTabLayout.e) != null && iCl1 < dmtTabLayout.getTabCount() && (dmtTabLayout2 = pandaTabLayout.e) != null && (tabAt = dmtTabLayout2.getTabAt(iCl1)) != null && (customView = tabAt.getCustomView()) != null && (guideline = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.j2x)) != null) {
                guideline.setGuidelineBegin(C1501905na.LIZIZ(11));
            }
            DuxBadgeView duxBadgeViewLJLIL2 = ((PandaTabLayout) aLambdaS312S0300000_38.l2).LJLIL();
            if (duxBadgeViewLJLIL2 != null) {
                duxBadgeViewLJLIL2.LJJ(9.0f, 16);
            }
            DuxBadgeView duxBadgeViewLJLIL3 = ((PandaTabLayout) aLambdaS312S0300000_38.l2).LJLIL();
            if (duxBadgeViewLJLIL3 != null) {
                C853780XUn c853780XUn2 = ((PandaTabLayout) aLambdaS312S0300000_38.l2).r.LIZ;
                if (c853780XUn2 == null || (str3 = c853780XUn2.LIZLLL) == null) {
                    str3 = "";
                }
                duxBadgeViewLJLIL3.setText(str3);
            }
        } else {
            DuxBadgeView duxBadgeViewLJLIL4 = ((PandaTabLayout) aLambdaS312S0300000_38.l2).LJLIL();
            if (duxBadgeViewLJLIL4 != null) {
                duxBadgeViewLJLIL4.setMode(1);
            }
            C415230G9u.LIZ("状态异常。走到了要展示红点。却又不是文字或者气泡红点 plan=1");
        }
        C415230G9u.LIZ("通过频控，开始尝试展示一级收藏tab气泡红点");
        PandaTabLayout pandaTabLayout2 = (PandaTabLayout) aLambdaS312S0300000_38.l2;
        C853780XUn c853780XUn3 = pandaTabLayout2.r.LIZ;
        if (c853780XUn3 != null) {
            obj = c853780XUn3.LJFF;
        } else {
            obj = null;
        }
        if (obj instanceof C19282510Pc) {
            c19282510Pc = (C19282510Pc) obj;
        } else {
            c19282510Pc = null;
        }
        ProfileBubbleManager profileBubbleManagerLJJJJIZL = pandaTabLayout2.LJJJJIZL();
        if (c19282510Pc != null) {
            c2226908hE = c19282510Pc.LJFF;
        }
        C853780XUn c853780XUn4 = ((PandaTabLayout) aLambdaS312S0300000_38.l2).r.LIZ;
        if (c853780XUn4 != null && (str2 = c853780XUn4.LIZJ) != null) {
            str4 = str2;
        }
        if (c19282510Pc != null) {
            i = c19282510Pc.LIZ;
        }
        View view = (View) aLambdaS312S0300000_38.l0;
        profileBubbleManagerLJJJJIZL.getClass();
        ((CollectBubbleDotManager) profileBubbleManagerLJJJJIZL.LJIIJ.getValue()).LIZIZ(view, str4, i, c2226908hE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.10dO] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        String str;
        int iLIZLLL = ((C0MCF) aLambdaS312S0300000_38.l1).LIZLLL();
        String str2 = "find_friends";
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1) {
                if (iLIZLLL != 2) {
                    if (iLIZLLL != 3) {
                        String str3 = "";
                        if (iLIZLLL != 4) {
                            if (iLIZLLL == 5) {
                                Activity activity = (Activity) aLambdaS312S0300000_38.l0;
                                String str4 = ((ManualRelationLayout) aLambdaS312S0300000_38.l2).b;
                                if (str4 != null) {
                                    str3 = str4;
                                }
                                User curUser = AccountProxyService.userService().getCurUser();
                                TokenCert tokenCert = TokenCert.Companion.with("bpea-find_friends_copy_douyin_id");
                                Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
                                C0XM7.LIZ(activity, str3, curUser, tokenCert);
                            }
                        } else {
                            Activity activity2 = (Activity) aLambdaS312S0300000_38.l0;
                            ManualRelationLayout manualRelationLayout = (ManualRelationLayout) aLambdaS312S0300000_38.l2;
                            String str5 = manualRelationLayout.b;
                            if (str5 == null) {
                                str = "";
                            } else {
                                str = str5;
                            }
                            manualRelationLayout.c.getClass();
                            if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                                if (Intrinsics.areEqual(str5, "message_fans")) {
                                    str2 = "message_fans";
                                } else if (!Intrinsics.areEqual(str5, "find_friends")) {
                                    C1212670hYM.LIZIZ("enterFrom 不是 message_fans or find_friends");
                                }
                                str3 = str2;
                            } else {
                                C1212670hYM.LIZIZ("enterfrom 为空");
                            }
                            C19380610lF.LIZ(activity2, str, str3, new InterfaceC19353310gq() { // from class: X.10dO
                                @Override // X.InterfaceC19353310gq
                                public final void onFail() {
                                }

                                @Override // X.InterfaceC19353310gq
                                public final void onSuccess() {
                                    InterfaceC19331810dN userProfileTaskManager = ProfileServiceImpl.LIZ().getUserProfileTaskManager();
                                    if (userProfileTaskManager != null) {
                                        userProfileTaskManager.LJFF();
                                    }
                                }
                            });
                        }
                    } else {
                        C19380610lF.LIZJ((Activity) aLambdaS312S0300000_38.l0, AccountProxyService.userService().getCurUser(), "find_friends");
                    }
                } else {
                    C19380610lF.LJ((Activity) aLambdaS312S0300000_38.l0);
                }
            } else {
                C19380610lF.LIZIZ((Activity) aLambdaS312S0300000_38.l0, "find_friends");
            }
        } else {
            C19380610lF.LIZLLL((Activity) aLambdaS312S0300000_38.l0, "find_friends");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS312S0300000_38 aLambdaS312S0300000_38) {
        C19339210eZ c19339210eZ = (C19339210eZ) aLambdaS312S0300000_38.l0;
        int i = c19339210eZ.LIZLLL;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            C556160Lkp.LIZ.LJJIIZ(new C845903Cc(c19339210eZ.LIZ, c19339210eZ.LIZJ));
                        }
                    } else {
                        C556160Lkp.LIZ.LJJJJJL(new C845903Cc(c19339210eZ.LIZ, c19339210eZ.LIZJ));
                    }
                } else {
                    ((UserRepository) aLambdaS312S0300000_38.l2).getClass();
                    User user = new User();
                    user.setUid(c19339210eZ.LIZ);
                    user.setSecUid(c19339210eZ.LIZIZ);
                    user.setUserNotSee(((BlockUserResponse) aLambdaS312S0300000_38.l1).getBlockStatus());
                    C556160Lkp.LIZ.LJJIFFI(user);
                }
            } else {
                ((UserRepository) aLambdaS312S0300000_38.l2).getClass();
                User user2 = new User();
                user2.setUid(c19339210eZ.LIZ);
                user2.setSecUid(c19339210eZ.LIZIZ);
                user2.setUserNotShow(((BlockUserResponse) aLambdaS312S0300000_38.l1).getBlockStatus() + 1);
                C556160Lkp.LIZ.LJJJLIIL(user2);
            }
        } else {
            C556160Lkp.LIZ.LJJJZ(new C1050920dLT(c19339210eZ.LIZ, c19339210eZ.LIZIZ, ((BlockUserResponse) aLambdaS312S0300000_38.l1).getBlockStatus(), ((C19339210eZ) aLambdaS312S0300000_38.l0).LJ));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(C0MCF c0mcf, Activity activity, ManualRelationLayout manualRelationLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0mcf;
        this.l0 = activity;
        this.l2 = manualRelationLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(RecyclerView.Adapter adapter, PadChannelNormalSection padChannelNormalSection, PadChannelNormalSection padChannelNormalSection2, int i) {
        super(0);
        this.$t = i;
        this.l1 = adapter;
        this.l0 = padChannelNormalSection;
        this.l2 = padChannelNormalSection2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(C19339210eZ c19339210eZ, UserRepository userRepository, BlockUserResponse blockUserResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19339210eZ;
        this.l2 = userRepository;
        this.l1 = blockUserResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(C194724110d c194724110d, BaseNotice baseNotice, INoticeMobParams iNoticeMobParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = c194724110d;
        this.l1 = baseNotice;
        this.l0 = iNoticeMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(SelfFollowerRemoveButtonCellBlock selfFollowerRemoveButtonCellBlock, View view, User user, int i) {
        super(0);
        this.$t = i;
        this.l2 = selfFollowerRemoveButtonCellBlock;
        this.l1 = view;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(PandaNickNameUser pandaNickNameUser, User user, FollowStatus followStatus, int i) {
        super(0);
        this.$t = i;
        this.l2 = pandaNickNameUser;
        this.l1 = user;
        this.l0 = followStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(C19458510xo c19458510xo, View view, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = c19458510xo;
        this.l1 = view;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS312S0300000_38(WaterFallUserInfoComponent waterFallUserInfoComponent, View view, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = waterFallUserInfoComponent;
        this.l1 = view;
        this.l0 = aweme;
    }
}
