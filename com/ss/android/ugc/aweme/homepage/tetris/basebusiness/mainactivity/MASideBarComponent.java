package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C788130Up6;
import X.InterfaceC1288750jX4;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes14.dex */
public final class MASideBarComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onWindowFocusChangedFirstVisible"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MASideBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        ScrollableViewPager viewPager;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWindowFocusChangedFirstVisible, isColdStart:");
            HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
            sb.append(homeSideBarServiceProxy.isColdStart());
            ALog.i("MASideBarComponent", StringBuilderCache.release(sb));
            if (homeSideBarServiceProxy.enableLeftSideBar()) {
                homeSideBarServiceProxy.setIsColdStart(false);
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = getActivity();
                c788130Up6.getClass();
                IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
                if (iScrollSwitchAbility != null) {
                    viewPager = iScrollSwitchAbility.getViewPager();
                } else {
                    viewPager = null;
                }
                FpsMonitorFactory.Companion.create("main_side_bar_slide").LJFF(viewPager, new InterfaceC1288750jX4() { // from class: X.0XSj
                    @Override // X.InterfaceC1288750jX4
                    public final String LIZ(int i2) {
                        String strLJI;
                        if (this.LIZ.getActivity() == null || (strLJI = C2209211BRs.LIZ(this.LIZ.getActivity()).d.LJI(i2)) == null) {
                            return "";
                        }
                        return strLJI;
                    }
                });
            }
        }
    }
}
