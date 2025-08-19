package com.bytedance.ies.ugc.aweme.commercialize.splash.log;

import X.C1554520qRj;
import X.C1565020qif;
import X.C18NI;
import X.C18NK;
import X.C18OP;
import X.C18OQ;
import X.C18OR;
import X.C18OS;
import X.C18OT;
import X.C18OU;
import X.C18OV;
import X.C21288218Cn;
import X.C21316218Nh;
import X.C21316418Nj;
import X.C502780Jgv;
import X.InterfaceC1565080qil;
import X.InterfaceC502750Jgs;
import X.InterfaceC787820Uob;
import X.RunnableC21316318Ni;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.SplashAdClickMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashAdClickMonitor {
    public C18NK LIZ;
    public C18NI LIZJ;
    public String LIZLLL;
    public PageStateMachine LJ;
    public int LIZIZ = -1;
    public final RunnableC21316318Ni LJFF = new Runnable() { // from class: X.18Ni
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            SplashAdLogger.COMMON.i("splash_ad_click_tracer", "timeoutTask");
            this.a.LIZ(new C18MI("click", 21009));
            this.a.LJ();
            SplashAdClickMonitor splashAdClickMonitor = this.a;
            C18NK c18nk = splashAdClickMonitor.LIZ;
            if (c18nk != null) {
                c18nk.LIZIZ();
            }
            splashAdClickMonitor.LIZ = null;
            splashAdClickMonitor.LIZLLL = null;
        }
    };
    public final C21316218Nh LJI = new InterfaceC502750Jgs() { // from class: X.18Nh
        @Override // X.InterfaceC502750Jgs
        public final void LIZIZ(String str) {
            if (this.LIZ.LIZ != null) {
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle_deeplink: ");
                sb.append(str);
                splashAdLogger.i("splash_ad_click_tracer", StringBuilderCache.release(sb));
            }
        }

        @Override // X.InterfaceC502750Jgs
        public void onLogAdEvent(String str, String str2) {
            if (this.LIZ.LIZ != null) {
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" : ");
                sb.append(str2);
                splashAdLogger.i("splash_ad_click_tracer", StringBuilderCache.release(sb));
            }
        }

        @Override // X.InterfaceC502750Jgs
        public void onSendAdEvent(String creativeId, String label) {
            Intrinsics.checkNotNullParameter(creativeId, "creativeId");
            Intrinsics.checkNotNullParameter(label, "label");
            if (Intrinsics.areEqual(this.LIZ.LIZLLL, creativeId)) {
                if (Intrinsics.areEqual(label, "detail_show") || Intrinsics.areEqual(label, "label_receive")) {
                    this.LIZ.LIZ(new C21288218Cn(label, Boolean.TRUE));
                }
            }
        }

        @Override // X.InterfaceC502750Jgs
        public final void LIZ(String creativeId, String str, boolean z) {
            Intrinsics.checkNotNullParameter(creativeId, "creativeId");
            if (Intrinsics.areEqual(this.LIZ.LIZLLL, creativeId)) {
                this.LIZ.LIZ(new C21288218Cn("handle_ecom_url", Boolean.valueOf(z)));
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle_ecom_url: ");
                sb.append(str);
                splashAdLogger.i("splash_ad_click_tracer", StringBuilderCache.release(sb));
            }
        }
    };
    public final C21316418Nj LJII = new InterfaceC787820Uob() { // from class: X.18Nj
        @Override // X.InterfaceC787820Uob
        public final void S1(int i, ConvertPageType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (this.a.LIZIZ == -1) {
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                splashAdLogger.i("splash_ad_click_tracer", "onEnterConvertPage");
                SplashAdClickMonitor splashAdClickMonitor = this.a;
                splashAdClickMonitor.LIZIZ = i;
                if (splashAdClickMonitor.LIZ != null) {
                    splashAdClickMonitor.LIZ(new C21288218Cn("enter_page", type));
                    splashAdLogger.i("splash_ad_click_tracer", "removeTimeoutTask");
                    ThreadUtils.LIZ(splashAdClickMonitor.LJFF);
                }
            }
        }

        @Override // X.InterfaceC787820Uob
        public final void Gg(int i, long j, ConvertPageType type) {
            String string;
            Intrinsics.checkNotNullParameter(type, "type");
            if (i == this.a.LIZIZ) {
                SplashAdLogger.COMMON.i("splash_ad_click_tracer", "onLeaveConvertPage");
                SplashAdClickMonitor splashAdClickMonitor = this.a;
                if (splashAdClickMonitor.LIZ != null) {
                    splashAdClickMonitor.LJ();
                    splashAdClickMonitor.LIZ(new C21288218Cn("success", Boolean.TRUE));
                    splashAdClickMonitor.LIZ(new C21288218Cn("duration", Long.valueOf(j)));
                    splashAdClickMonitor.LIZ(new C21288218Cn("leave_page", type));
                    C18NK c18nk = splashAdClickMonitor.LIZ;
                    if (c18nk != null) {
                        c18nk.LIZIZ();
                    }
                    String str = null;
                    splashAdClickMonitor.LIZ = null;
                    splashAdClickMonitor.LIZLLL = null;
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    C18NI c18ni = splashAdClickMonitor.LIZJ;
                    if (c18ni == null || (string = Long.valueOf(c18ni.LJ).toString()) == null) {
                        string = "";
                    }
                    C18NI c18ni2 = splashAdClickMonitor.LIZJ;
                    if (c18ni2 != null) {
                        str = c18ni2.LJIIIIZZ;
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", "convert_page_stay_time", string, str, "", null);
                    c19818112ZcLIZ.LIZJ(Long.valueOf(j), "stay_time");
                    c19818112ZcLIZ.LJIIIZ();
                }
                this.a.LIZIZ = -1;
            }
        }
    };
    public final C18OP LJIIIIZZ = new InterfaceC1565080qil() { // from class: X.18OP
        @Override // X.InterfaceC1565080qil
        public final void LIZ(C1554520qRj params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (this.LIZ.LIZLLL(params)) {
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                splashAdLogger.i("splash_ad_click_tracer", "onFail");
                SplashAdClickMonitor splashAdClickMonitor = this.LIZ;
                if (splashAdClickMonitor.LIZ != null) {
                    splashAdLogger.i("splash_ad_click_tracer", "removeTimeoutTask");
                    ThreadUtils.LIZ(splashAdClickMonitor.LJFF);
                    splashAdClickMonitor.LIZ(new C21288218Cn("router_success", Boolean.FALSE));
                    C18NK c18nk = splashAdClickMonitor.LIZ;
                    if (c18nk != null) {
                        c18nk.LIZIZ();
                    }
                    splashAdClickMonitor.LIZ = null;
                    splashAdClickMonitor.LIZLLL = null;
                }
            }
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [X.18NH, X.18NK] */
        @Override // X.InterfaceC1565080qil
        public final void LIZJ(C1554520qRj params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (this.LIZ.LIZLLL(params)) {
                SplashAdLogger.COMMON.i("splash_ad_click_tracer", "onPrepare");
                SplashAdClickMonitor splashAdClickMonitor = this.LIZ;
                if (splashAdClickMonitor.LIZ == null) {
                    ?? r1 = new C18NH() { // from class: X.18NK
                        @Override // X.C18NH
                        public final String LIZJ() {
                            return "splash_ad_click_tracer";
                        }

                        @Override // X.C18NH
                        public final void LIZLLL() {
                        }

                        @Override // X.C18NH
                        public final List<AbstractC21287518Cg> LJ() {
                            return CollectionsKt__CollectionsJVMKt.listOf(new C21287618Ch());
                        }
                    };
                    splashAdClickMonitor.LIZ = r1;
                    r1.LJFF(splashAdClickMonitor.LIZJ);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0090, code lost:
        
            ((java.util.ArrayList) X.C502780Jgv.LIZIZ).add(new java.lang.ref.WeakReference(r3));
         */
        @Override // X.InterfaceC1565080qil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(X.C1554520qRj r9) {
            /*
                Method dump skipped, instructions count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C18OP.LIZIZ(X.0qRj):void");
        }

        @Override // X.InterfaceC1565080qil
        public final void LIZLLL(C1554520qRj params, String handler) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(handler, "handler");
            if (this.LIZ.LIZLLL(params)) {
                SplashAdLogger.COMMON.i("splash_ad_click_tracer", "onSuccess");
                SplashAdClickMonitor splashAdClickMonitor = this.LIZ;
                splashAdClickMonitor.getClass();
                splashAdClickMonitor.LIZ(new C21288218Cn("handler", handler));
                splashAdClickMonitor.LIZ(new C21288218Cn("router_success", Boolean.TRUE));
            }
        }
    };

    public static final class PageStateMachine {
        public final C18OV LIZ;
        public C18OR LIZIZ;
        public final Lazy LIZJ;
        public FragmentActivity LIZLLL;
        public final CompositeDisposable LJ;
        public final C18OT LJFF;
        public final AObjectS181S0100000_44 LJI;

        /* JADX WARN: Type inference failed for: r0v4, types: [X.18OT] */
        public PageStateMachine() {
            C18OV c18ov = new C18OV(this);
            this.LIZ = c18ov;
            this.LIZIZ = new C18OS(c18ov);
            this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 33));
            this.LJ = new CompositeDisposable();
            this.LJFF = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.18OT
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                    C18OV c18ov2;
                    C18OU c18ou;
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(f, "f");
                    super.onFragmentDetached(fm, f);
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFragmentDetached: ");
                    sb.append(f);
                    sb.append('}');
                    splashAdLogger.d("splash_ad_click_tracer", StringBuilderCache.release(sb));
                    SplashAdClickMonitor.PageStateMachine pageStateMachine = this.a;
                    C18OU pageInfo = C18OW.LIZIZ(f);
                    pageStateMachine.getClass();
                    Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
                    C18OR c18or = pageStateMachine.LIZIZ;
                    if ((c18or instanceof C18OX) && c18or != null && (c18ou = (c18ov2 = c18or.LIZ).LIZJ) != null && c18ou.LIZ == pageInfo.LIZ) {
                        c18or.LIZIZ.LIZ(new C18OS(c18ov2));
                        long jCurrentTimeMillis = System.currentTimeMillis() - c18ou.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stay duration: ");
                        sb2.append(jCurrentTimeMillis);
                        splashAdLogger.d("splash_ad_click_tracer", StringBuilderCache.release(sb2));
                        InterfaceC787820Uob interfaceC787820Uob = c18or.LIZ.LIZLLL;
                        if (interfaceC787820Uob != null) {
                            interfaceC787820Uob.Gg(c18ou.LIZ, jCurrentTimeMillis, ConvertPageType.LANDING_PAGE);
                        }
                    }
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(f, "f");
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onFragmentAttached(fm, f, context);
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFragmentAttached: ");
                    sb.append(f);
                    sb.append(' ');
                    sb.append(f.getParentFragment());
                    sb.append('}');
                    splashAdLogger.d("splash_ad_click_tracer", StringBuilderCache.release(sb));
                    this.a.LIZIZ(C18OW.LIZIZ(f));
                }
            };
            this.LJI = new AObjectS181S0100000_44(this, 8);
        }

        public final void LIZ(C18OR state) {
            Intrinsics.checkNotNullParameter(state, "state");
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeState: from ");
            sb.append(this.LIZIZ);
            sb.append(" to ");
            sb.append(state);
            sb.append('}');
            splashAdLogger.d("splash_ad_click_tracer", StringBuilderCache.release(sb));
            this.LIZIZ = state;
        }

        public final void LIZIZ(C18OU pageInfo) {
            Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
            C18OR c18or = this.LIZIZ;
            if ((c18or instanceof C18OQ) && c18or != null) {
                final C18OV c18ov = c18or.LIZ;
                C18OU c18ou = c18ov.LIZIZ;
                if (c18ou != null && pageInfo.LIZ == c18ou.LIZ) {
                    return;
                }
                c18ov.LIZJ = pageInfo;
                c18or.LIZIZ.LIZ(new C18OR(c18ov) { // from class: X.18OX
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c18ov);
                        Intrinsics.checkNotNullParameter(c18ov, "stateContext");
                    }
                });
                InterfaceC787820Uob interfaceC787820Uob = c18or.LIZ.LIZLLL;
                if (interfaceC787820Uob == null) {
                    return;
                }
                interfaceC787820Uob.S1(pageInfo.LIZ, ConvertPageType.LANDING_PAGE);
            }
        }
    }

    public static boolean LIZJ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_splash_ad_click_tracer", false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.dis39", "dis4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return !((Boolean) objCreateFailure).booleanValue();
    }

    public final void LIZIZ() {
        if (!LIZJ()) {
            return;
        }
        SplashAdLogger.COMMON.i("splash_ad_click_tracer", "end");
        C18OP routerListener = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(routerListener, "routerListener");
        ArrayList arrayList = (ArrayList) C1565020qif.LIZIZ;
        if (arrayList.contains(routerListener)) {
            arrayList.remove(routerListener);
        }
    }

    public final void LJ() {
        C21316218Nh c21316218Nh = this.LJI;
        if (c21316218Nh != null) {
            Iterator it = ((ArrayList) C502780Jgv.LIZIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Reference) next).get(), c21316218Nh)) {
                    if (next != null) {
                        ((ArrayList) C502780Jgv.LIZIZ).remove(next);
                    }
                }
            }
        }
        PageStateMachine pageStateMachine = this.LJ;
        if (pageStateMachine != null) {
            pageStateMachine.LJ.dispose();
            FragmentActivity fragmentActivity = pageStateMachine.LIZLLL;
            if (fragmentActivity != null) {
                fragmentActivity.getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(pageStateMachine.LJFF);
                SplashAdServices.LJ().LJIIIIZZ(fragmentActivity, pageStateMachine.LJI);
            }
        }
    }

    public final void LIZ(C21288218Cn c21288218Cn) {
        C18NK c18nk = this.LIZ;
        if (c18nk != null) {
            c18nk.LIZ(c21288218Cn);
        }
    }

    public final boolean LIZLLL(C1554520qRj c1554520qRj) {
        String awesomeSplashId;
        String awesomeSplashId2;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(c1554520qRj.LIZ.LIZ);
        String str = null;
        if (awemeSplashInfoLJIILLIIL != null) {
            awesomeSplashId = awemeSplashInfoLJIILLIIL.getAwesomeSplashId();
        } else {
            awesomeSplashId = null;
        }
        boolean zAreEqual = true;
        if (awesomeSplashId != null && awesomeSplashId.length() != 0) {
            AwemeSplashInfo awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(c1554520qRj.LIZ.LIZ);
            if (awemeSplashInfoLJIILLIIL2 != null) {
                awesomeSplashId2 = awemeSplashInfoLJIILLIIL2.getAwesomeSplashId();
            } else {
                awesomeSplashId2 = null;
            }
            C18NI c18ni = this.LIZJ;
            if (c18ni != null) {
                str = c18ni.LIZLLL;
            }
            zAreEqual = Intrinsics.areEqual(awesomeSplashId2, str);
            if (zAreEqual) {
            }
            return zAreEqual;
        }
        C18NI c18ni2 = this.LIZJ;
        if (c18ni2 == null || c1554520qRj.LIZ.LIZIZ != c18ni2.LJ) {
            return false;
        }
        this.LIZLLL = String.valueOf(c1554520qRj.LIZ.LIZIZ);
        return zAreEqual;
    }
}
