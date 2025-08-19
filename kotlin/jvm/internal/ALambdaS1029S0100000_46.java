package kotlin.jvm.internal;

import X.C1BUJ;
import X.C1BXW;
import X.C1BXY;
import X.C2210601BXb;
import X.C2210611BXc;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ui_for_d.api.ProfileNaviChangeRoleBottomSheet;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.view.ProfileNaviActivity;
import com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment;
import com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviChangeBgBottomSheet;
import com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment;
import com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes42.dex */
public class ALambdaS1029S0100000_46 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1029S0100000_46(C1BXW c1bxw, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1bxw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1029S0100000_46(ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = profileNaviMultipleRolesFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1029S0100000_46(ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = profileNaviVirtualRoleFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1029S0100000_46(ProfileNaviEditorFragment profileNaviEditorFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = profileNaviEditorFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1029S0100000_46(ProfileNaviChangeRoleBottomSheet profileNaviChangeRoleBottomSheet, int i) {
        super(3);
        this.$t = i;
        this.l0 = profileNaviChangeRoleBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1029S0100000_46(ProfileNaviChangeBgBottomSheet profileNaviChangeBgBottomSheet, int i) {
        super(3);
        this.$t = i;
        this.l0 = profileNaviChangeBgBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1029S0100000_46(ProfileNaviActivity profileNaviActivity, int i) {
        super(3);
        this.$t = i;
        this.l0 = profileNaviActivity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1029S0100000_46 aLambdaS1029S0100000_46, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List<UserStruct> searchedRoles = (List) obj2;
        Set<UserStruct> currentRoles = (Set) obj3;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(searchedRoles, "searchedRoles");
        Intrinsics.checkNotNullParameter(currentRoles, "currentRoles");
        ((ProfileNaviChangeRoleBottomSheet) aLambdaS1029S0100000_46.l0).updateListView(searchedRoles, currentRoles);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1029S0100000_46 aLambdaS1029S0100000_46, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List<? extends Effect> bgs = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(bgs, "bgs");
        ((ProfileNaviChangeBgBottomSheet) aLambdaS1029S0100000_46.l0).updateListView(bgs, (Effect) obj3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1029S0100000_46 aLambdaS1029S0100000_46, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = (ProfileNaviUserConfigureModel) obj2;
        List list = (List) obj3;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (profileNaviUserConfigureModel != null && list != null) {
            String avatarId = profileNaviUserConfigureModel.getAvatarId();
            boolean z = false;
            if (avatarId != null && avatarId.length() > 0) {
                z = true;
            }
            ProfileNaviActivity profileNaviActivity = (ProfileNaviActivity) aLambdaS1029S0100000_46.l0;
            Integer num = profileNaviActivity.j;
            if (num != null) {
                profileNaviActivity.d4(num.intValue(), z);
                profileNaviActivity.j = null;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1029S0100000_46 aLambdaS1029S0100000_46, Object obj, Object obj2, Object obj3) {
        String unzipPath;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Effect effect = (Effect) obj3;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (Intrinsics.areEqual((Boolean) obj2, Boolean.TRUE) && effect != null && (unzipPath = effect.getUnzipPath()) != null && unzipPath.length() != 0) {
            ((ProfileNaviMultipleRolesFragment) aLambdaS1029S0100000_46.l0).getEditorViewModel().el1(effect, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1029S0100000_46 aLambdaS1029S0100000_46, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = (ProfileNaviUserConfigureModel) obj2;
        List list = (List) obj3;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (((ProfileNaviVirtualRoleFragment) aLambdaS1029S0100000_46.l0).uV().Yk1(selectSubscribe).isMyself()) {
            if (profileNaviUserConfigureModel != null) {
                ((ProfileNaviVirtualRoleFragment) aLambdaS1029S0100000_46.l0).getEditorViewModel().Cl1(profileNaviUserConfigureModel);
            }
        } else if (list != null && !list.isEmpty()) {
            ((ProfileNaviVirtualRoleFragment) aLambdaS1029S0100000_46.l0).getEditorViewModel().Cl1((ProfileNaviUserConfigureModel) list.get(0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1029S0100000_46 aLambdaS1029S0100000_46, Object obj, Object obj2, Object obj3) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ProfileNaviUserConfigureModel profileNaviUserConfigureModel = (ProfileNaviUserConfigureModel) obj2;
        List list = (List) obj3;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (profileNaviUserConfigureModel != null && list != null && (!list.isEmpty())) {
            ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModelWV = ((ProfileNaviMultipleRolesFragment) aLambdaS1029S0100000_46.l0).wV();
            FragmentActivity fragmentActivityRequireActivity = ((ProfileNaviMultipleRolesFragment) aLambdaS1029S0100000_46.l0).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (profileNaviMultipleRolesViewModelWV.Yk1(fragmentActivityRequireActivity).getRolesChangeFinished()) {
                ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModelWV2 = ((ProfileNaviMultipleRolesFragment) aLambdaS1029S0100000_46.l0).wV();
                FragmentActivity fragmentActivityRequireActivity2 = ((ProfileNaviMultipleRolesFragment) aLambdaS1029S0100000_46.l0).requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                profileNaviMultipleRolesViewModelWV2.Yk1(fragmentActivityRequireActivity2).setRolesChangeFinished(false);
                ProfileNaviEditorViewModel editorViewModel = ((ProfileNaviMultipleRolesFragment) aLambdaS1029S0100000_46.l0).getEditorViewModel();
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                mutableList.add(0, profileNaviUserConfigureModel);
                editorViewModel.Dl1(1, mutableList);
            } else {
                ProfileNaviEditorViewModel editorViewModel2 = ((ProfileNaviMultipleRolesFragment) aLambdaS1029S0100000_46.l0).getEditorViewModel();
                List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                mutableList2.add(0, profileNaviUserConfigureModel);
                editorViewModel2.Dl1(null, mutableList2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1029S0100000_46 aLambdaS1029S0100000_46, Object obj, Object obj2, Object obj3) {
        C2210601BXb pzResult = (C2210601BXb) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BadgeTask badgeTask = (BadgeTask) obj3;
        Intrinsics.checkNotNullParameter(pzResult, "pzResult");
        Intrinsics.checkNotNullParameter(badgeTask, "badgeTask");
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.k60(badgeTask.LIZ, badgeTask.LIZLLL, pzResult.LIZ, pzResult.LIZIZ);
        }
        if (zBooleanValue) {
            badgeTask.getClass();
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVerifyBadge async, task invalidate. type:");
            sb.append(badgeTask.LIZLLL);
            sb.append(" tabId:");
            sb.append(badgeTask.LIZ);
            sb.append("  componentId: ");
            sb.append(badgeTask.LIZIZ);
            c1buj.LJIIIIZZ("BadgeTask", StringBuilderCache.release(sb));
            C2210611BXc.LIZJ.LJIIIIZZ(badgeTask.LIZ, badgeTask.LIZIZ, badgeTask.LIZLLL, "TaskCancel", badgeTask.LJIIIZ);
        } else if (!pzResult.LIZ.LJ()) {
            badgeTask.getClass();
            C2210611BXc.LIZJ.LJIIIIZZ(badgeTask.LIZ, badgeTask.LIZIZ, badgeTask.LIZLLL, "VerifyFailed", "");
        }
        C1BXW c1bxw = (C1BXW) aLambdaS1029S0100000_46.l0;
        if (c1bxw != null) {
            c1bxw.LJIILIIL(badgeTask.LIZ, badgeTask);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x013a, code lost:
    
        ((com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment) r9.l0).wV().cl1((X.C2186041AaF) kotlin.collections.CollectionsKt___CollectionsKt.first((java.util.List) r4));
     */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.1Aae] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS1029S0100000_46 r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1029S0100000_46.invoke$4(kotlin.jvm.internal.ALambdaS1029S0100000_46, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS1029S0100000_46 r13, java.lang.Object r14, java.lang.Object r15, java.lang.Object r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1120
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1029S0100000_46.invoke$2(kotlin.jvm.internal.ALambdaS1029S0100000_46, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
