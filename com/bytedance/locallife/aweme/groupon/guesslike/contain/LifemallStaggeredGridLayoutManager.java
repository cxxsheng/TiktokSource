package com.bytedance.locallife.aweme.groupon.guesslike.contain;

import X.C1007360cDD;
import X.C840900Ws1;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.WrapStaggeredGridLayoutManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class LifemallStaggeredGridLayoutManager extends WrapStaggeredGridLayoutManager {
    public int b;
    public final int c;
    public final Rect d;
    public final int[] e;
    public RecyclerView f;
    public int g;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getHeight() {
        int iLJIJ = LJIJ();
        this.g = iLJIJ;
        return iLJIJ;
    }

    public final int LJIJ() {
        RecyclerView recyclerView = this.f;
        if (recyclerView == null) {
            return 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, this.e);
        Rect rect = this.d;
        int[] iArr = this.e;
        rect.set(iArr[0], iArr[1], recyclerView.getWidth(), Math.min(this.e[1] + recyclerView.getHeight(), this.b));
        Rect rect2 = this.d;
        return Math.max(0, rect2.bottom - rect2.top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i) {
        Object objCreateFailure;
        try {
            super.onScrollStateChanged(i);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.lif67", "oscr1sta1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifemallStaggeredGridLayoutManager(Context context, int i, boolean z) throws Resources.NotFoundException {
        int iLIZIZ;
        boolean z2;
        Resources resources;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        String str;
        super(i, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z3 = true;
        if (NearbyUtils.LIZIZ()) {
            iLIZIZ = C1007360cDD.LIZJ();
        } else if (z) {
            int iLIZIZ2 = C840900Ws1.LIZIZ();
            Resources resources2 = ApplicationUtil.LIZ().getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "config_showNavigationBar", "bool", "android");
            int dimensionPixelSize = 0;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 > 0) {
                z2 = resources2.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
            } else {
                z2 = false;
            }
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                    str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    z3 = false;
                } else if (!Intrinsics.areEqual(str, "0")) {
                    z3 = z2;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                th = th2;
                z2 = z3;
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.scr49", "chdevhanavbar", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                z3 = z2;
                if (z3) {
                    dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                }
                iLIZIZ = iLIZIZ2 - dimensionPixelSize;
                this.b = iLIZIZ;
                this.c = C840900Ws1.LIZJ();
                this.d = new Rect();
                this.e = new int[]{0, 0};
            }
            if (z3 && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resources = ApplicationUtil.LIZ().getResources()), "navigation_bar_height", "dimen", "android")) > 0) {
                dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            }
            iLIZIZ = iLIZIZ2 - dimensionPixelSize;
        } else {
            iLIZIZ = C840900Ws1.LIZIZ();
        }
        this.b = iLIZIZ;
        this.c = C840900Ws1.LIZJ();
        this.d = new Rect();
        this.e = new int[]{0, 0};
    }
}
