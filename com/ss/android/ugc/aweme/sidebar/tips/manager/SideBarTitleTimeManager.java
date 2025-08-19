package com.ss.android.ugc.aweme.sidebar.tips.manager;

import X.C0XFH;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.sidebar.tips.manager.SideBarTitleTimeManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarTitleTimeManager extends ActivityTimeManager {
    public final String LIZJ;
    public final C0XFH LIZLLL;
    public final Lazy LJ;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XFE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZJ;
                Keva keva = C838810Woe.LIZ;
                SideBarTitleTimeManager sideBarTitleTimeManager = this.a;
                if (C838810Woe.LIZJ(sideBarTitleTimeManager.LIZLLL.LIZLLL(), sideBarTitleTimeManager.LIZJ)) {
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
                if (serverTime < this.a.LIZLLL.LIZ() && (strLIZJ = this.a.LIZLLL.LIZJ()) != null && strLIZJ.length() != 0) {
                    long jLIZIZ = this.a.LIZLLL.LIZIZ() - serverTime;
                    long jLIZ = this.a.LIZLLL.LIZ() - serverTime;
                    if (jLIZIZ > 0) {
                        String simpleName2 = this.a.getClass().getSimpleName();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start timer duration:");
                        sb2.append(jLIZIZ);
                        ALog.d(simpleName2, StringBuilderCache.release(sb2));
                        final SideBarTitleTimeManager sideBarTitleTimeManager2 = this.a;
                        sideBarTitleTimeManager2.LJ(jLIZIZ, new Runnable() { // from class: X.0XFI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ALog.d(sideBarTitleTimeManager2.getClass().getSimpleName(), "trigger by start timer");
                                String strLIZJ2 = sideBarTitleTimeManager2.LIZLLL.LIZJ();
                                if (strLIZJ2 != null) {
                                    SideBarTitleTimeManager sideBarTitleTimeManager3 = sideBarTitleTimeManager2;
                                    InterfaceC851170XKm interfaceC851170XKm = (InterfaceC851170XKm) sideBarTitleTimeManager3.LJ.getValue();
                                    if (interfaceC851170XKm != null) {
                                        interfaceC851170XKm.LJJJJI(new AnonymousClass0870(sideBarTitleTimeManager3.LIZLLL.LIZLLL(), strLIZJ2, true), sideBarTitleTimeManager3.LIZJ, "show_sub_title");
                                    }
                                }
                            }
                        });
                    } else {
                        String strLIZJ2 = this.a.LIZLLL.LIZJ();
                        if (strLIZJ2 != null) {
                            SideBarTitleTimeManager sideBarTitleTimeManager3 = this.a;
                            InterfaceC851170XKm interfaceC851170XKm = (InterfaceC851170XKm) sideBarTitleTimeManager3.LJ.getValue();
                            if (interfaceC851170XKm != null) {
                                interfaceC851170XKm.LJJJJI(new AnonymousClass0870(sideBarTitleTimeManager3.LIZLLL.LIZLLL(), strLIZJ2, true), sideBarTitleTimeManager3.LIZJ, "show_sub_title");
                            }
                        }
                    }
                    if (jLIZ > 0) {
                        String simpleName3 = this.a.getClass().getSimpleName();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("end timer duration:");
                        sb3.append(jLIZ);
                        ALog.d(simpleName3, StringBuilderCache.release(sb3));
                        final SideBarTitleTimeManager sideBarTitleTimeManager4 = this.a;
                        sideBarTitleTimeManager4.LJ(jLIZ, new Runnable() { // from class: X.0XFJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ALog.d(sideBarTitleTimeManager4.getClass().getSimpleName(), "trigger by end timer");
                                String strLIZJ3 = sideBarTitleTimeManager4.LIZLLL.LIZJ();
                                if (strLIZJ3 != null) {
                                    SideBarTitleTimeManager sideBarTitleTimeManager5 = sideBarTitleTimeManager4;
                                    InterfaceC851170XKm interfaceC851170XKm2 = (InterfaceC851170XKm) sideBarTitleTimeManager5.LJ.getValue();
                                    if (interfaceC851170XKm2 != null) {
                                        interfaceC851170XKm2.LJJJJI(new AnonymousClass0870(sideBarTitleTimeManager5.LIZLLL.LIZLLL(), strLIZJ3, false), sideBarTitleTimeManager5.LIZJ, "show_sub_title");
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                ALog.d(this.a.getClass().getSimpleName(), "current time >= end time");
            }
        });
    }

    public SideBarTitleTimeManager(String businessId, Fragment fragment, C0XFH subTitleConfig) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(subTitleConfig, "subTitleConfig");
        this.LIZJ = businessId;
        this.LIZLLL = subTitleConfig;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(660));
    }
}
