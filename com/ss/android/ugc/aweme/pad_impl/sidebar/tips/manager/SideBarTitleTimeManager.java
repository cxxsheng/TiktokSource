package com.ss.android.ugc.aweme.pad_impl.sidebar.tips.manager;

import X.C831720WdD;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.pad_impl.sidebar.tips.manager.SideBarTitleTimeManager;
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
    public final C831720WdD LIZLLL;
    public final Lazy LJ;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0XEk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZJ;
                Keva keva = C829260WYf.LIZ;
                SideBarTitleTimeManager sideBarTitleTimeManager = this.a;
                String businessId = sideBarTitleTimeManager.LIZJ;
                long jLIZLLL = sideBarTitleTimeManager.LIZLLL.LIZLLL();
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                Keva keva2 = C829260WYf.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sub_title_has_shown_");
                sb.append(businessId);
                if (jLIZLLL <= keva2.getLong(StringBuilderCache.release(sb), 0L)) {
                    return;
                }
                long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                if (serverTime <= 0) {
                    TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                }
                if (serverTime < this.a.LIZLLL.LIZ() && (strLIZJ = this.a.LIZLLL.LIZJ()) != null && strLIZJ.length() != 0) {
                    long jLIZIZ = this.a.LIZLLL.LIZIZ() - serverTime;
                    long jLIZ = this.a.LIZLLL.LIZ() - serverTime;
                    if (jLIZIZ > 0) {
                        String simpleName = this.a.getClass().getSimpleName();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start timer duration:");
                        sb2.append(jLIZIZ);
                        ALog.d(simpleName, StringBuilderCache.release(sb2));
                        final SideBarTitleTimeManager sideBarTitleTimeManager2 = this.a;
                        sideBarTitleTimeManager2.LJ(jLIZIZ, new Runnable() { // from class: X.0XEl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ALog.d(sideBarTitleTimeManager2.getClass().getSimpleName(), "trigger by start timer");
                                InterfaceC851170XKm interfaceC851170XKm = (InterfaceC851170XKm) sideBarTitleTimeManager2.LJ.getValue();
                                if (interfaceC851170XKm != null) {
                                    SideBarTitleTimeManager sideBarTitleTimeManager3 = sideBarTitleTimeManager2;
                                    interfaceC851170XKm.LJJJJI(new C21066086z(sideBarTitleTimeManager3.LIZLLL.LIZLLL(), sideBarTitleTimeManager2.LIZLLL.LIZJ(), true), sideBarTitleTimeManager3.LIZJ, "show_sub_title");
                                }
                            }
                        });
                    } else {
                        InterfaceC851170XKm interfaceC851170XKm = (InterfaceC851170XKm) this.a.LJ.getValue();
                        if (interfaceC851170XKm != null) {
                            SideBarTitleTimeManager sideBarTitleTimeManager3 = this.a;
                            interfaceC851170XKm.LJJJJI(new C21066086z(sideBarTitleTimeManager3.LIZLLL.LIZLLL(), this.a.LIZLLL.LIZJ(), true), sideBarTitleTimeManager3.LIZJ, "show_sub_title");
                        }
                    }
                    if (jLIZ > 0) {
                        String simpleName2 = this.a.getClass().getSimpleName();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("end timer duration:");
                        sb3.append(jLIZ);
                        ALog.d(simpleName2, StringBuilderCache.release(sb3));
                        final SideBarTitleTimeManager sideBarTitleTimeManager4 = this.a;
                        sideBarTitleTimeManager4.LJ(jLIZ, new Runnable() { // from class: X.0XEm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ALog.d(sideBarTitleTimeManager4.getClass().getSimpleName(), "trigger by end timer");
                                InterfaceC851170XKm interfaceC851170XKm2 = (InterfaceC851170XKm) sideBarTitleTimeManager4.LJ.getValue();
                                if (interfaceC851170XKm2 != null) {
                                    SideBarTitleTimeManager sideBarTitleTimeManager5 = sideBarTitleTimeManager4;
                                    interfaceC851170XKm2.LJJJJI(new C21066086z(sideBarTitleTimeManager5.LIZLLL.LIZLLL(), sideBarTitleTimeManager4.LIZLLL.LIZJ(), false), sideBarTitleTimeManager5.LIZJ, "show_sub_title");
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

    public SideBarTitleTimeManager(String businessId, Fragment fragment, C831720WdD subTitleConfig) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(subTitleConfig, "subTitleConfig");
        this.LIZJ = businessId;
        this.LIZLLL = subTitleConfig;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(512));
    }
}
