package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.user;

import X.C098S;
import X.C19293210Tf;
import X.C19361310i8;
import X.C2262381Da5;
import X.C2262581DaP;
import X.C2262741Daf;
import X.C2262751Dag;
import X.InterfaceC2262811Dam;
import X.InterfaceC2262901Dav;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.experiment.SmartPostLoadExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent;
import com.ss.android.ugc.aweme.profile.util.SmartPostLoadCntHelper;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PostTabListActionUserComponent extends PostTabListActionComponent {
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabListActionUserComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent, X.InterfaceC2263171DbM
    public final void tt() {
        super.tt();
        tryRefreshList();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent
    public final String LJJIII() {
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        if (postLocateAwemePresenterCe1 != null) {
            return postLocateAwemePresenterCe1.LJIIJJI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent
    public final int LJJIIJ() {
        if (SmartPostLoadExp.LIZ()) {
            return SmartPostLoadCntHelper.LIZ(SmartPostLoadCntHelper.PostLoadType.REFRESH, new ALambdaS932S0100000_48(this, 383));
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent
    public final int LJJII() {
        PostAwemeModel postAwemeModel;
        if (!SmartPostLoadExp.LIZ()) {
            return 0;
        }
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        Boolean boolValueOf = null;
        if ((absPostAwemeModelOT instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModelOT) != null) {
            boolValueOf = Boolean.valueOf(postAwemeModel.f11851t);
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return 0;
        }
        return SmartPostLoadCntHelper.LIZ(SmartPostLoadCntHelper.PostLoadType.LOAD_MORE, new ALambdaS932S0100000_48(this, 382));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent, X.InterfaceC1334200kiN
    public final void ow(int i) {
        Fragment parentFragment;
        Fragment fragment = this.b;
        if (fragment != null) {
            parentFragment = fragment.getParentFragment();
        } else {
            parentFragment = null;
        }
        Fragment fragmentVW0 = VW0(parentFragment);
        if (fragmentVW0 != null && fragmentVW0.getUserVisibleHint()) {
            C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
            if (c2262381Da5LJIIJ != null) {
                c2262381Da5LJIIJ.LJIIIIZZ = i;
            }
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = LJJJ();
            c2262751Dag.LIZIZ = 2;
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            Fragment fragment2 = this.b;
            if (fragment2 != null) {
                C19293210Tf.LIZ(fragment2, LJIJJLI()).LJIIL(c19361310i8LIZ);
            }
            InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
            if (interfaceC2262811DamQK0 != null) {
                PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
                Intrinsics.checkNotNull(postAwemeAdapterLJIILIIL);
                interfaceC2262811DamQK0.zp(new C2262581DaP(2, null, -1L, postAwemeAdapterLJIILIIL.p2, 0, null, ProfileManager.VERSION, false, false, 0, null, null, ReportExperiment.REPORT_RANDOM_MAX));
            }
        }
    }

    public final void LJJIIZI(Map map) {
        Integer numValueOf;
        int awemeCount;
        User user;
        String str;
        User user2;
        InterfaceC2262901Dav interfaceC2262901DavYb = yb();
        if (interfaceC2262901DavYb == null) {
            return;
        }
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        Aweme aweme = null;
        if (c2262381Da5LJIIJ != null) {
            numValueOf = Integer.valueOf(c2262381Da5LJIIJ.LIZIZ);
        } else {
            numValueOf = null;
        }
        int iFindFirstVisibleItemPosition = interfaceC2262901DavYb.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = interfaceC2262901DavYb.findLastVisibleItemPosition();
        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
        int iLLZLLLL = 0;
        if (c2262741DafLJJIFFI != null && (user2 = c2262741DafLJJIFFI.LIZ) != null) {
            awemeCount = user2.getAwemeCount();
        } else {
            awemeCount = 0;
        }
        C2262741Daf c2262741DafLJJIFFI2 = LJJIFFI();
        if (c2262741DafLJJIFFI2 != null) {
            user = c2262741DafLJJIFFI2.LIZ;
        } else {
            user = null;
        }
        map.put("user", user);
        C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
        if (c2262381Da5LJIIJ2 != null) {
            str = c2262381Da5LJIIJ2.LJIIZILJ;
        } else {
            str = null;
        }
        map.put("enter_from", str);
        map.put("post_total_count", Integer.valueOf(awemeCount));
        map.put("min_aweme_index", Integer.valueOf(iFindFirstVisibleItemPosition));
        map.put("max_aweme_index", Integer.valueOf(iFindLastVisibleItemPosition));
        map.put("load_times", numValueOf);
        PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
        if (postAwemeAdapterLJIILIIL != null) {
            iLLZLLLL = postAwemeAdapterLJIILIIL.LLZLLLL();
        }
        map.put("load_count", Integer.valueOf(iLLZLLLL));
        C2262381Da5 c2262381Da5LJIIJ3 = LJIIJ();
        if (c2262381Da5LJIIJ3 != null) {
            aweme = c2262381Da5LJIIJ3.LJII;
        }
        map.put("aweme", aweme);
    }
}
