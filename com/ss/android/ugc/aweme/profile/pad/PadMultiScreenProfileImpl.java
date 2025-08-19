package com.ss.android.ugc.aweme.profile.pad;

import X.C10RI;
import X.C1352600lC3;
import X.C19384210lp;
import X.C19384310lq;
import X.C19384510ls;
import X.C1DWW;
import X.InterfaceC19384410lr;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.PadProfilePageFragmentV2;
import com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadMultiScreenProfileImpl implements PadMultiScreenApi {
    public static volatile PadMultiScreenProfileImpl LIZIZ;
    public C19384210lp LIZ;

    public static PadMultiScreenProfileImpl LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (PadMultiScreenProfileImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PadMultiScreenProfileImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final Fragment LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new PadProfilePageFragmentV2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final int LIZIZ(Fragment fragment) {
        if (fragment instanceof InterfaceC19384410lr) {
            return ((InterfaceC19384410lr) fragment).getLevel();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final long LIZJ(Fragment fragment) {
        if (fragment instanceof InterfaceC19384410lr) {
            return ((InterfaceC19384410lr) fragment).KL();
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final long LJ(Fragment fragment) {
        if (fragment instanceof InterfaceC19384410lr) {
            return ((InterfaceC19384410lr) fragment).getStayTime();
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final boolean LJI(Fragment fragment) {
        FragmentManager childFragmentManager;
        Fragment fragmentFindFragmentById;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null && (fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.u0i)) != null) {
            return Intrinsics.areEqual(C1352600lC3.LIZ(fragmentFindFragmentById).a.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final boolean LIZLLL(Context context, Aweme aweme) {
        String authorUid;
        if ((aweme != null && aweme.isLive()) || AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            return false;
        }
        String secAuthorUid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            authorUid = null;
        }
        return LJFF(context, authorUid, secAuthorUid);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final boolean LJFF(Context context, String str, String str2) {
        String strCurrentShowTab;
        if (!C1DWW.LIZIZ.LJFF() || !(context instanceof IMainActivity) || C10RI.LJIIZILJ(str, str2)) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_familiar")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final Fragment LJII(FragmentActivity activity, Bundle bundle, String str, String str2) {
        C19384210lp c19384210lp;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1DWW c1dww = C1DWW.LIZIZ;
        if (c1dww.LIZ()) {
            c19384210lp = this.LIZ;
            if (c19384210lp == null) {
                c19384210lp = new C19384210lp();
            }
            this.LIZ = c19384210lp;
        } else {
            c19384210lp = new C19384210lp();
        }
        c19384210lp.f3951Y = str;
        c19384210lp.Z = str2;
        if (bundle == null) {
            bundle = new Bundle();
        }
        String string = bundle.getString("sec_user_id");
        if (string == null || string.length() == 0) {
            bundle.putString("sec_user_id", bundle.getString("sec_uid"));
        }
        String string2 = bundle.getString("profile_from");
        if (string2 == null || string2.length() == 0) {
            bundle.putString("profile_from", "other_user");
        }
        if (!bundle.containsKey("enable_tab_filter")) {
            bundle.putBoolean("enable_tab_filter", false);
        }
        if (Intrinsics.areEqual("related_room", bundle.getString("click_user_position"))) {
            bundle.putString("enter_method", "related_room");
        }
        if (!bundle.containsKey("hide_format_entrance")) {
            bundle.putInt("hide_format_entrance", -1);
        }
        if (!bundle.containsKey("is_now")) {
            bundle.putInt("is_now", 0);
        }
        if (!bundle.containsKey("is_prop_creator")) {
            bundle.putInt("is_prop_creator", 0);
        }
        String string3 = bundle.getString("extra_from_pre_page");
        String string4 = bundle.getString("extra_previous_page");
        if (string3 != null && string3.length() != 0) {
            bundle.putString("extra_previous_page", bundle.getString("enter_from", ""));
        } else if (string4 != null && string4.length() != 0) {
            bundle.putString("extra_previous_page", string4);
        }
        if (!bundle.containsKey("from_pre")) {
            bundle.putInt("from_pre", -1);
        }
        bundle.putBoolean("stay_time_visible_hint", true);
        c19384210lp.setArguments(bundle);
        c19384210lp.V = new C19384310lq();
        InterfaceC19384410lr.Z1.getClass();
        int i = C19384510ls.LIZIZ + 1;
        C19384510ls.LIZIZ = i;
        c19384210lp.W = i;
        if (c1dww.LIZ() && c19384210lp.isAdded()) {
            c19384210lp.clearData();
            c19384210lp.IV(str, str2);
        }
        return c19384210lp;
    }
}
