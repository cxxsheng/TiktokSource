package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C1259950imc;
import X.C1289400jY7;
import X.C819780Vz3;
import X.C997103oM;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes21.dex */
public final class MPFColdBootLoggerComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(9);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCrete"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_CREATE_VIEW_BEFORE, false, "onCreateViewBefore"));
        arrayList.add(new C0O4K(104, 0, State.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(105, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreated"));
        arrayList.add(new C0O4K(106, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(107, 0, State.BEFORE_SUPER_ON_RESUME, false, "beforeSuperOnResume"));
        arrayList.add(new C0O4K(108, -100, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(109, 0, State.PAGE_SELECTED, false, "onPageSelected"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFColdBootLoggerComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            if (c1259950imc.LJ) {
                c1259950imc.LIZLLL("main_page_fragment_create_duration", false);
                return;
            }
            return;
        }
        if (i == 102) {
            C1259950imc c1259950imc2 = C997103oM.LIZ;
            if (c1259950imc2.LJ) {
                c1259950imc2.LJI("main_page_fragment_create_duration", false);
                c1259950imc2.LIZLLL("main_page_fragment_create_to_create_view", false);
                c1259950imc2.LIZLLL("main_page_fragment_create_to_focus", false);
                return;
            }
            return;
        }
        if (i == 103) {
            C1259950imc c1259950imc3 = C997103oM.LIZ;
            if (c1259950imc3.LJ) {
                c1259950imc3.LJI("main_page_fragment_create_to_create_view", false);
                c1259950imc3.LIZLLL("main_page_fragment_create_view_duration", false);
                return;
            }
            return;
        }
        if (i == 104) {
            C1259950imc c1259950imc4 = C997103oM.LIZ;
            if (c1259950imc4.LJ) {
                c1259950imc4.LJI("main_page_fragment_create_view_duration", false);
                c1259950imc4.LIZLLL("main_page_fragment_create_view_to_view_created", false);
                return;
            }
            return;
        }
        String string = null;
        View view = null;
        if (i == 105) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewCreated view=");
            Fragment fragment = getFragment();
            if (fragment != null) {
                view = fragment.getView();
            }
            sb.append(view);
            sb.append(" savedInstanceState=");
            sb.append(bundle);
            StringBuilderCache.release(sb);
            C1259950imc c1259950imc5 = C997103oM.LIZ;
            if (c1259950imc5.LJ) {
                c1259950imc5.LJI("main_page_fragment_create_view_to_view_created", false);
                c1259950imc5.LIZLLL("main_page_fragment_view_created_duration", false);
                return;
            }
            return;
        }
        if (i == 106) {
            C1259950imc c1259950imc6 = C997103oM.LIZ;
            if (c1259950imc6.LJ) {
                c1259950imc6.LJI("main_page_fragment_view_created_duration", false);
                c1259950imc6.LIZLLL("main_page_fragment_view_created_to_main_create", false);
                return;
            }
            return;
        }
        if (i == 107) {
            C1259950imc c1259950imc7 = C997103oM.LIZ;
            if (c1259950imc7.LJ) {
                c1259950imc7.LJI("main_fragment_view_created_to_main_page_resume", false);
                c1259950imc7.LIZLLL("main_page_fragment_resume_duration", false);
                return;
            }
            return;
        }
        if (i != 108 && i == 109) {
            if (bundle != null) {
                string = bundle.getString("pageName");
            }
            if (!TextUtils.equals(string, "page_feed")) {
                C1259950imc c1259950imc8 = C997103oM.LIZ;
                c1259950imc8.LJ = false;
                WarmBootLogger.LIZ = false;
                boolean z2 = JankDataManager.LJFF;
                C819780Vz3.LIZ().getClass();
                c1259950imc8.LJII = false;
                C1289400jY7.LIZ();
            }
        }
    }
}
