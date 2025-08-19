package com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter;

import X.C1300700jqL;
import X.C194921117s;
import X.C1DAD;
import X.C1DAI;
import X.C1DAJ;
import X.C1DAR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.experiment.FriendsDailyAfterPublishPermissionDialogCloseFriendsCellContent;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.CommonVisiblePermissionItemPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.CloseFriendsViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CloseFriendsNewPermissionPresenter extends CommonVisiblePermissionItemPresenter {
    public final C1DAD LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.C1DAW
    public final C1DAJ LJIIIIZZ() {
        return this.LJII;
    }

    public final CloseFriendsViewModel LJIIL() {
        return (CloseFriendsViewModel) this.LJIIIIZZ.getValue();
    }

    @Override // X.C1DAW, X.C0WTE
    public final void onCreate() {
        CloseFriendsViewModel closeFriendsViewModelLJIIL = LJIIL();
        if (closeFriendsViewModelLJIIL != null) {
            closeFriendsViewModelLJIIL.Yk1();
        }
    }

    @Override // X.C1DAW
    public final void LJIIJJI() {
        super.LJIIJJI();
        C1300700jqL c1300700jqLLJI = LJI();
        if (c1300700jqLLJI != null) {
            c1300700jqLLJI.Yk1(this.LIZIZ.LIZIZ.getValue());
        }
        LIZLLL();
    }

    public final void LJIILIIL() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Fragment fragment;
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("scene_permission_panel", "video_privacy_close_friends_popup");
        LifecycleOwner outerLifecycleOwner = this.LIZ.getOuterLifecycleOwner();
        if (!(outerLifecycleOwner instanceof Fragment) || (fragment = (Fragment) outerLifecycleOwner) == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            LifecycleOwner outerLifecycleOwner2 = this.LIZ.getOuterLifecycleOwner();
            if (!(outerLifecycleOwner2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) outerLifecycleOwner2) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
                return;
            }
        }
        C194921117s.LIZIZ.LJIILLIIL(supportFragmentManager, "", closeFriendsInviteDialogConfig, new ALambdaS879S0100000_48(this, 437));
    }

    @Override // X.C1DAW
    public final void LJIIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C194921117s.LIZIZ.LJI(owner, new ALambdaS932S0100000_48(this, 347));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1DAD, X.1DAI] */
    public CloseFriendsNewPermissionPresenter(final C1DAR permissionItemParams, final PermissionPanelParams params) {
        super(permissionItemParams, params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        ?? r2 = new C1DAI(permissionItemParams, params) { // from class: X.1DAD
            @Override // X.C1DAI
            public final String LJFF() {
                StringBuilder sb = new StringBuilder();
                String strLIZ = AnonymousClass1165.LIZ("close_friends");
                Lazy lazy = FriendsDailyAfterPublishPermissionDialogCloseFriendsCellContent.LIZ;
                if (StringExtKt.isNotNullOrEmpty((String) lazy.getValue())) {
                    sb.append((String) lazy.getValue());
                } else if (strLIZ != null && strLIZ.length() != 0) {
                    sb.append(strLIZ);
                } else {
                    sb.append(LIZJ(R.string.__res_0x7f116bdc));
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(permissionItemParams, params);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
            }
        };
        r2.LJIIIZ = new ALambdaS932S0100000_48(this, 348);
        this.LJII = r2;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS573S0200000_48(this, params, 73));
    }
}
