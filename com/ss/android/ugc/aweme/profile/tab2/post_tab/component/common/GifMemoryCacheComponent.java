package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C039G;
import X.C0O4K;
import X.C1DZD;
import X.C2261691DXo;
import X.InterfaceC19307810Yv;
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
public final class GifMemoryCacheComponent extends AbsTabComponent {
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
        return "GifMemoryCacheComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZD c1dzdPy;
        C1DZD c1dzdPy2;
        if (i == 101) {
            try {
                InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
                if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
                    RecyclerView recyclerViewLJIJI = c1dzdPy.LJIJI();
                    Boolean boolIsViewValid = c1dzdPy.isViewValid();
                    if (boolIsViewValid != null && boolIsViewValid.booleanValue()) {
                        C2261691DXo.LIZ.getClass();
                        C2261691DXo.LIZJ(recyclerViewLJIJI);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.pos.com3.com.gif10", "opau", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e2);
                return;
            }
        }
        if (i == 102) {
            try {
                InterfaceC19307810Yv interfaceC19307810Yv2 = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
                if (interfaceC19307810Yv2 != null && (c1dzdPy2 = interfaceC19307810Yv2.py()) != null) {
                    RecyclerView recyclerViewLJIJI2 = c1dzdPy2.LJIJI();
                    Boolean boolIsViewValid2 = c1dzdPy2.isViewValid();
                    if (boolIsViewValid2 != null && boolIsViewValid2.booleanValue()) {
                        C2261691DXo.LIZ.getClass();
                        C2261691DXo.LIZJ(recyclerViewLJIJI2);
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.tab2.pos.com3.com.gif10", "osto", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e3);
            }
        }
    }
}
