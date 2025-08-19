package com.ss.android.ugc.aweme.search.utils;

import X.C2220608gD;
import X.C2220808gF;
import X.C2289508rK;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.ButtonBuilder;
import com.ss.android.ugc.aweme.local_test.services.IPanelController;
import com.ss.android.ugc.aweme.local_test.services.ISearchInfoView;
import com.ss.android.ugc.aweme.local_test.services.PanelItemInfo;
import com.ss.android.ugc.aweme.local_test.services.SwitchBuilder;
import com.ss.android.ugc.aweme.search.absettings.AllowRunAsyncParallel;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchTestEnv {
    public static final boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static MutableLiveData<C2220808gF> LIZLLL;

    static {
        boolean z;
        boolean zLJIIJJI = SearchTool.LJIIJJI();
        LIZ = zLJIIJJI;
        if (zLJIIJJI && ((Boolean) AllowRunAsyncParallel.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
    }

    public static void LIZIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!LIZ) {
            return;
        }
        ISearchInfoView searchInfoView = LocalTest.get().getSearchInfoView();
        if (searchInfoView != null) {
            searchInfoView.addTextInjector(activity, AFLambdaS319S0000000_21.get$arr$(555));
        }
        IPanelController searchPanel = LocalTest.get().getSearchPanel();
        if (searchPanel != null) {
            searchPanel.registerButton(activity, new ButtonBuilder() { // from class: X.0hMV
                @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                public final PanelItemInfo initPanelInfo() {
                    return new ButtonBuilder.Companion.ButtonInfo(new ALambdaS833S0100000_2(activity, 379), "查看Lynx错误", "", "jiangzilai.zilai");
                }
            });
        }
        IPanelController searchPanel2 = LocalTest.get().getSearchPanel();
        if (searchPanel2 != null) {
            searchPanel2.registerButton(activity, new ButtonBuilder() { // from class: X.0hMW
                @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                public final PanelItemInfo initPanelInfo() {
                    return new ButtonBuilder.Companion.ButtonInfo(new ALambdaS852S0100000_21(activity, 1000), "清空Lynx错误", "", "jiangzilai.zilai");
                }
            });
        }
    }

    public static void LIZ(final ViewGroup root, final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(root, "root");
        if (!LIZ) {
            return;
        }
        final C2220608gD c2220608gD = new C2220608gD(activity);
        MutableLiveData<C2220808gF> mutableLiveData = new MutableLiveData<>();
        LIZLLL = mutableLiveData;
        mutableLiveData.observe(activity, new C2289508rK(new ALambdaS888S0100000_4(c2220608gD, 676)));
        IPanelController searchPanel = LocalTest.get().getSearchPanel();
        if (searchPanel != null) {
            searchPanel.registerSwitch(activity, new SwitchBuilder() { // from class: X.0hKT
                @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                public final PanelItemInfo initPanelInfo() {
                    boolean z;
                    if (root.indexOfChild(c2220608gD) != -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new SwitchBuilder.Companion.SwitchButtonInfo(z, new ALambdaS227S0300000_4(root, c2220608gD, activity, 34), "展示自动播放触发线", "触发线会动态更新", "jiangzilai");
                }
            });
        }
    }
}
