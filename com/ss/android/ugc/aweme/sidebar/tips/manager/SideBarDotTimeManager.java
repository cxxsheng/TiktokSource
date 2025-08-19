package com.ss.android.ugc.aweme.sidebar.tips.manager;

import X.C0XFA;
import X.InterfaceC829820Wa9;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.sidebar.tips.manager.SideBarDotTimeManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarDotTimeManager extends ActivityTimeManager {
    public final String LIZJ;
    public final C0XFA LIZLLL;
    public final Lazy LJ;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XFC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Keva keva = C838810Woe.LIZ;
                SideBarDotTimeManager sideBarDotTimeManager = this.a;
                if (C838810Woe.LIZ(sideBarDotTimeManager.LIZLLL.LIZLLL(), sideBarDotTimeManager.LIZJ)) {
                    return;
                }
                long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                if (serverTime <= 0) {
                    TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                }
                if (serverTime <= 0) {
                    String simpleName = this.a.getClass().getSimpleName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("server time is ");
                    sb.append(serverTime);
                    sb.append(", use local time");
                    ALog.d(simpleName, StringBuilderCache.release(sb));
                    serverTime = System.currentTimeMillis() / 1000;
                }
                if (serverTime >= this.a.LIZLLL.LIZ()) {
                    ALog.d(this.a.getClass().getSimpleName(), "current time >= end time");
                    return;
                }
                long jLIZJ = this.a.LIZLLL.LIZJ() - serverTime;
                long jLIZ = this.a.LIZLLL.LIZ() - serverTime;
                if (jLIZJ > 0) {
                    String simpleName2 = this.a.getClass().getSimpleName();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start timer duration:");
                    sb2.append(jLIZJ);
                    ALog.d(simpleName2, StringBuilderCache.release(sb2));
                    final SideBarDotTimeManager sideBarDotTimeManager2 = this.a;
                    sideBarDotTimeManager2.LJ(jLIZJ, new Runnable() { // from class: X.0XFD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ALog.d(sideBarDotTimeManager2.getClass().getSimpleName(), "trigger by start timer");
                            InterfaceC829820Wa9 interfaceC829820Wa9LJFF = sideBarDotTimeManager2.LJFF();
                            if (interfaceC829820Wa9LJFF != null) {
                                SideBarDotTimeManager sideBarDotTimeManager3 = sideBarDotTimeManager2;
                                interfaceC829820Wa9LJFF.LJJJJI(new C0XF8(sideBarDotTimeManager3.LIZLLL.LIZLLL(), true), sideBarDotTimeManager3.LIZJ, "show_dot_tip");
                            }
                            InterfaceC829820Wa9 interfaceC829820Wa9LJFF2 = sideBarDotTimeManager2.LJFF();
                            if (interfaceC829820Wa9LJFF2 != null) {
                                SideBarDotTimeManager sideBarDotTimeManager4 = sideBarDotTimeManager2;
                                interfaceC829820Wa9LJFF2.LJJJJI(new C0XF8(sideBarDotTimeManager4.LIZLLL.LIZLLL(), true), sideBarDotTimeManager4.LIZJ, "show_outer_dot");
                            }
                        }
                    });
                } else {
                    InterfaceC829820Wa9 interfaceC829820Wa9LJFF = this.a.LJFF();
                    if (interfaceC829820Wa9LJFF != null) {
                        SideBarDotTimeManager sideBarDotTimeManager3 = this.a;
                        interfaceC829820Wa9LJFF.LJJJJI(new C0XF8(sideBarDotTimeManager3.LIZLLL.LIZLLL(), true), sideBarDotTimeManager3.LIZJ, "show_dot_tip");
                    }
                    InterfaceC829820Wa9 interfaceC829820Wa9LJFF2 = this.a.LJFF();
                    if (interfaceC829820Wa9LJFF2 != null) {
                        SideBarDotTimeManager sideBarDotTimeManager4 = this.a;
                        interfaceC829820Wa9LJFF2.LJJJJI(new C0XF8(sideBarDotTimeManager4.LIZLLL.LIZLLL(), true), sideBarDotTimeManager4.LIZJ, "show_outer_dot");
                    }
                }
                if (jLIZ > 0) {
                    String simpleName3 = this.a.getClass().getSimpleName();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("end timer duration:");
                    sb3.append(jLIZ);
                    ALog.d(simpleName3, StringBuilderCache.release(sb3));
                    final SideBarDotTimeManager sideBarDotTimeManager5 = this.a;
                    sideBarDotTimeManager5.LJ(jLIZ, new Runnable() { // from class: X.0XFB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ALog.d(sideBarDotTimeManager5.getClass().getSimpleName(), "trigger by end timer");
                            InterfaceC829820Wa9 interfaceC829820Wa9LJFF3 = sideBarDotTimeManager5.LJFF();
                            if (interfaceC829820Wa9LJFF3 != null) {
                                SideBarDotTimeManager sideBarDotTimeManager6 = sideBarDotTimeManager5;
                                interfaceC829820Wa9LJFF3.LJJJJI(new C0XF8(sideBarDotTimeManager6.LIZLLL.LIZLLL(), false), sideBarDotTimeManager6.LIZJ, "show_dot_tip");
                            }
                            InterfaceC829820Wa9 interfaceC829820Wa9LJFF4 = sideBarDotTimeManager5.LJFF();
                            if (interfaceC829820Wa9LJFF4 != null) {
                                SideBarDotTimeManager sideBarDotTimeManager7 = sideBarDotTimeManager5;
                                interfaceC829820Wa9LJFF4.LJJJJI(new C0XF8(sideBarDotTimeManager7.LIZLLL.LIZLLL(), false), sideBarDotTimeManager7.LIZJ, "show_outer_dot");
                            }
                        }
                    });
                }
            }
        });
    }

    public final InterfaceC829820Wa9 LJFF() {
        return (InterfaceC829820Wa9) this.LJ.getValue();
    }

    public SideBarDotTimeManager(String businessId, Fragment fragment, C0XFA dotTipConfig) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dotTipConfig, "dotTipConfig");
        this.LIZJ = businessId;
        this.LIZLLL = dotTipConfig;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(659));
    }
}
