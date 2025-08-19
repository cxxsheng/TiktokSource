package com.ss.android.ugc.aweme.profile.page.delegate;

import X.AbstractC19287710Rc;
import X.C10RI;
import X.C10S4;
import X.C10TZ;
import X.C1352600lC3;
import X.C1682830tmg;
import X.C19295510Uc;
import X.InterfaceC19280110Oe;
import X.InterfaceC19289810Rx;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfilePageDelegateMy extends ProfilePageFragmentV2.ProfilePageDelegate {
    public static final /* synthetic */ int LJ = 0;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 544));
    public Aweme LIZLLL;

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Aweme LJ() {
        return this.LIZLLL;
    }

    public final MyPandaFragment LJIIZILJ() {
        return (MyPandaFragment) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming LJIIIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnPageSwipStart;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJJI(boolean z) {
        if (C19295510Uc.LIZIZ(LJIIZILJ())) {
            LJIIZILJ().GV().c.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJ(boolean z) {
        MyPandaFragment myPandaFragmentLJIIZILJ = LJIIZILJ();
        if (myPandaFragmentLJIIZILJ.isAdded() && C10RI.LJIIJ(myPandaFragmentLJIIZILJ.FV()) != null) {
            C1352600lC3.LIZ(myPandaFragmentLJIIZILJ).e.setValue(Boolean.valueOf(!z));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIL(boolean z) {
        ProfileTabManager profileTabManagerLJIILJJIL;
        InterfaceC19289810Rx interfaceC19289810Rx;
        if (this.LIZLLL == null || !z) {
            return;
        }
        LJIIZILJ().CV();
        C10TZ c10tz = LJIIZILJ().f;
        if (c10tz != null && (profileTabManagerLJIILJJIL = c10tz.LJIILJJIL()) != null && (interfaceC19289810Rx = (InterfaceC19289810Rx) profileTabManagerLJIILJJIL.LJ(InterfaceC19289810Rx.class)) != null) {
            interfaceC19289810Rx.Pb0();
        }
        Aweme aweme = this.LIZLLL;
        Intrinsics.checkNotNull(aweme);
        C1682830tmg.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIIIZZ(Aweme aweme) {
        PandaMyRoot pandaMyRoot;
        PandaProfileMyPager pandaProfileMyPager;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = aweme;
        MyPandaFragment myPandaFragmentLJIIZILJ = LJIIZILJ();
        myPandaFragmentLJIIZILJ.getClass();
        C10TZ c10tz = myPandaFragmentLJIIZILJ.f;
        if (c10tz != null && (pandaMyRoot = (PandaMyRoot) c10tz.LIZLLL(PandaMyRoot.class)) != null && (pandaProfileMyPager = pandaMyRoot.A) != null) {
            pandaProfileMyPager.h = aweme;
            ProfileTabManager profileTabManagerLJLJJLL = pandaProfileMyPager.LJLJJLL();
            profileTabManagerLJLJJLL.LJFF = aweme;
            Iterator it = ((ArrayList) profileTabManagerLJLJJLL.LJIILL).iterator();
            while (it.hasNext()) {
                AbstractC19287710Rc abstractC19287710Rc = (AbstractC19287710Rc) it.next();
                if ((abstractC19287710Rc instanceof InterfaceC19280110Oe) && abstractC19287710Rc != null) {
                    abstractC19287710Rc.setAweme(aweme);
                }
            }
            if (!pandaProfileMyPager.l && !pandaProfileMyPager.o && aweme.getAwemeType() == 122 && !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                int iLJLI = pandaProfileMyPager.LJLI(24);
                C10S4.LIZ("landing to moment tab due to aweme");
                pandaProfileMyPager.x = true;
                pandaProfileMyPager.LJLJJLL().LJJIIJ("auto");
                pandaProfileMyPager.LJJLJLI(iLJLI);
                return;
            }
            if (!pandaProfileMyPager.x) {
                return;
            }
            User userLJLIL = pandaProfileMyPager.LJLIL();
            pandaProfileMyPager.x = false;
            pandaProfileMyPager.LJJZ(userLJLIL);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Fragment LJII(Bundle bundle, Aweme aweme) {
        String string;
        if (bundle != null) {
            string = bundle.getString("from_page", "");
        } else {
            string = null;
        }
        if (TextUtils.equals(string, "graphic_detail")) {
            LJIIZILJ().setArguments(bundle);
        }
        return LJIIZILJ();
    }
}
