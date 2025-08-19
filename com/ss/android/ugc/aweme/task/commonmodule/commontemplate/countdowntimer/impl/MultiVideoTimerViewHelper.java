package com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl;

import X.C04CR;
import X.C04CS;
import X.C1039703vE;
import X.C1084620eDp;
import X.C1103580eiP;
import X.C1103720eid;
import X.C1103870eis;
import X.C1104030ej8;
import X.C964510b66;
import X.InterfaceC1103710eic;
import X.InterfaceC1104120ejH;
import X.InterfaceC1106670enO;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS81S0100100_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class MultiVideoTimerViewHelper implements InterfaceC1103710eic {
    public ITask LIZIZ;
    public C1104030ej8 LIZJ;
    public long LIZLLL;
    public Function0<Unit> LJ;
    public int LJFF;
    public long LJI;
    public boolean LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public Function1<? super String, Boolean> LJIIL;
    public boolean LIZ = true;
    public final C04CS<CountDownTimerFloatView> LJIILIIL = new C04CS<>(new ALambdaS909S0100000_25(this, 198));

    @Override // X.InterfaceC1103710eic
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1103710eic
    public final void LJIIJJI(Object obj) {
    }

    @Override // X.InterfaceC1103710eic
    public final boolean isFold() {
        return this.LJII;
    }

    @Override // X.InterfaceC1103710eic
    public final void LIZ() {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 335);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    @Override // X.InterfaceC1103710eic
    public final void LJ() {
        C1103580eiP c1103580eiP;
        ITask iTask = this.LIZIZ;
        if (iTask instanceof C1103580eiP) {
            c1103580eiP = (C1103580eiP) iTask;
        } else {
            c1103580eiP = null;
        }
        C1103870eis.LIZJ(c1103580eiP, this.LJII);
    }

    @Override // X.InterfaceC1103710eic
    public final void onPause() {
        C1103580eiP c1103580eiP;
        ITask iTask = this.LIZIZ;
        if (iTask instanceof C1103580eiP) {
            c1103580eiP = (C1103580eiP) iTask;
        } else {
            c1103580eiP = null;
        }
        C1103870eis.LIZJ(c1103580eiP, this.LJII);
    }

    @Override // X.InterfaceC1103710eic
    public final void LIZIZ() {
        C1103580eiP c1103580eiP;
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 338);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
        ITask iTask = this.LIZIZ;
        if (iTask instanceof C1103580eiP) {
            c1103580eiP = (C1103580eiP) iTask;
        } else {
            c1103580eiP = null;
        }
        C1103870eis.LIZJ(c1103580eiP, this.LJII);
    }

    @Override // X.InterfaceC1103710eic
    public final void LJFF() {
        C1103580eiP c1103580eiP;
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 337);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
        ITask iTask = this.LIZIZ;
        if (iTask instanceof C1103580eiP) {
            c1103580eiP = (C1103580eiP) iTask;
        } else {
            c1103580eiP = null;
        }
        C1103870eis.LIZJ(c1103580eiP, this.LJII);
    }

    @Override // X.InterfaceC1103710eic
    public final View getView() {
        Object objLJIILLIIL = LJIILLIIL(AppMonitor.INSTANCE.getCurrentActivity());
        if (objLJIILLIIL instanceof View) {
            return (View) objLJIILLIIL;
        }
        return null;
    }

    @Override // X.InterfaceC1103710eic
    public final void LJII() {
        Iterator<Map.Entry<C04CR, CountDownTimerFloatView>> it = this.LJIILIIL.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            CountDownTimerFloatView value = it.next().getValue();
            if (value != null) {
                value.LJJIIJZLJL();
            }
        }
    }

    public final void LJIJ() {
        C1103580eiP c1103580eiP;
        long jLongValue;
        C964510b66 c964510b66LIZJ;
        Long lLIZ;
        ITask iTask = this.LIZIZ;
        if ((iTask instanceof C1103580eiP) && (c1103580eiP = (C1103580eiP) iTask) != null && c1103580eiP.LJFF == ITask.State.INIT) {
            C1103720eid c1103720eidLJIJI = c1103580eiP.LIZJ.LJIJI();
            if (c1103720eidLJIJI != null && (c964510b66LIZJ = c1103720eidLJIJI.LIZJ()) != null && (lLIZ = c964510b66LIZJ.LIZ()) != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle new task init post:");
            sb.append(jLongValue);
            ALog.i("VideoTimerViewHelper", StringBuilderCache.release(sb));
            ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(c1103580eiP, 339);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            threadPoolUtils.getClass();
            ThreadPoolUtils.LIZ(jLongValue * 1000, timeUnit, aLambdaS856S0100000_25);
        }
    }

    @Override // X.InterfaceC1103710eic
    public final void LIZLLL(long j) {
        this.LIZLLL = j;
    }

    @Override // X.InterfaceC1103710eic
    public final void LJI(Function1<? super String, Boolean> function1) {
        this.LJIIL = function1;
    }

    @Override // X.InterfaceC1103710eic
    public final void LJIIIIZZ(C1104030ej8 c1104030ej8) {
        this.LIZJ = c1104030ej8;
    }

    @Override // X.InterfaceC1103710eic
    public final void LJIIIZ(Function0<Unit> function0) {
        this.LJ = function0;
    }

    @Override // X.InterfaceC1103710eic
    public final void LJIIJ(ITask iTask) {
        this.LIZIZ = iTask;
    }

    @Override // X.InterfaceC1103710eic
    public final void LJIILIIL(Function1<? super String, Boolean> function1) {
        this.LJIIL = function1;
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 336);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    public final float LJIILJJIL(Context context) {
        if (context instanceof Activity) {
            if (C1084620eDp.LIZ((Activity) context)) {
                return this.LJIIJ;
            }
            return this.LJIIIIZZ;
        }
        return 0.0f;
    }

    public final float LJIILL(Context context) {
        if (context instanceof Activity) {
            if (C1084620eDp.LIZ((Activity) context)) {
                return this.LJIIJJI;
            }
            return this.LJIIIZ;
        }
        return 0.0f;
    }

    public final InterfaceC1104120ejH LJIILLIIL(Activity activity) {
        FragmentActivity fragmentActivity = null;
        if (activity == null) {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj instanceof InterfaceC1106670enO)) {
                obj = null;
            }
            InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) obj;
            if (interfaceC1106670enO != null) {
                activity = interfaceC1106670enO.getCurrentActivity();
            } else {
                activity = null;
            }
        }
        C04CS<CountDownTimerFloatView> c04cs = this.LJIILIIL;
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        }
        return c04cs.LIZLLL(fragmentActivity);
    }

    @Override // X.InterfaceC1103710eic
    public final void LJIIL(long j, long j2) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS81S0100100_25 aLambdaS81S0100100_25 = new ALambdaS81S0100100_25(j, this, 1);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS81S0100100_25);
    }
}
