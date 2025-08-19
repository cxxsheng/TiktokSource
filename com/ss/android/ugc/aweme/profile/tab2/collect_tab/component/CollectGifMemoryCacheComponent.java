package com.ss.android.ugc.aweme.profile.tab2.collect_tab.component;

import X.C039G;
import X.C0O4K;
import X.C10RM;
import X.C1DZJ;
import X.C2261691DXo;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes44.dex */
public final class CollectGifMemoryCacheComponent extends AbsTabComponent {
    public static final /* synthetic */ Collection e;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_STOP, false, "onStop"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "CollectGifMemoryCacheComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZJ c1dzjXn;
        C1DZJ c1dzjXn2;
        if (i == 101) {
            try {
                C10RM c10rm = (C10RM) LIZJ(C10RM.class);
                if (c10rm != null && (c1dzjXn = c10rm.xn()) != null) {
                    RecyclerView recyclerViewLJIJI = c1dzjXn.LJIJI();
                    Boolean boolIsViewValid = c1dzjXn.isViewValid();
                    if (boolIsViewValid != null && boolIsViewValid.booleanValue()) {
                        C2261691DXo.LIZ.getClass();
                        C2261691DXo.LIZJ(recyclerViewLJIJI);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.col2.com3.col27", "opau", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e2);
                return;
            }
        }
        if (i == 102) {
            try {
                C10RM c10rm2 = (C10RM) LIZJ(C10RM.class);
                if (c10rm2 != null && (c1dzjXn2 = c10rm2.xn()) != null) {
                    RecyclerView recyclerViewLJIJI2 = c1dzjXn2.LJIJI();
                    Boolean boolIsViewValid2 = c1dzjXn2.isViewValid();
                    if (boolIsViewValid2 != null && boolIsViewValid2.booleanValue()) {
                        C2261691DXo.LIZ.getClass();
                        C2261691DXo.LIZJ(recyclerViewLJIJI2);
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.tab2.col2.com3.col27", "osto", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e3);
            }
        }
    }
}
