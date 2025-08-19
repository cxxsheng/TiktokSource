package com.ss.android.ugc.aweme.homepage.tab.business.bottom;

import X.C1229440hzP;
import X.C2207811BMi;
import X.C2208711BPu;
import X.C2210251BVs;
import X.C2308821FIv;
import X.InterfaceC2210261BVt;
import com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabFpsMonitorExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabMemoryMonitorExp;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.BottomTabDelegate;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeBottomTabServiceImpl implements IHomeBottomTabService {
    public static volatile HomeBottomTabServiceImpl LIZ;

    public static HomeBottomTabServiceImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (HomeBottomTabServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeBottomTabServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final boolean LIZLLL() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final boolean LJIIIIZZ() {
        return HomepageTabFpsMonitorExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final boolean LIZJ() {
        return ((Boolean) HomepageTabMemoryMonitorExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final void LJI(long j) {
        C1229440hzP.LIZ = j;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final String LJII(String str) {
        return C2208711BPu.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2207811BMi.LIZIZ.LIZLLL("BaseBottomHomeTab", msg);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final void logE(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2207811BMi.LIZIZ.LIZ("BaseBottomHomeTab", msg);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final int LIZIZ(Boolean bool, boolean z, boolean z2) {
        return C2308821FIv.LIZ.LIZIZ(bool, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    public final InterfaceC2210261BVt LJFF(C2210251BVs bottomTab, String tabType, boolean z) {
        Intrinsics.checkNotNullParameter(bottomTab, "bottomTab");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return new BottomTabDelegate(bottomTab, tabType, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    @Override // com.ss.android.ugc.aweme.api.tab.bottom.IHomeBottomTabService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.content.Context r13, java.lang.String r14, com.ss.android.ugc.aweme.homepage.ui.view.MainTab r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.business.bottom.HomeBottomTabServiceImpl.LJ(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.homepage.ui.view.MainTab):void");
    }
}
