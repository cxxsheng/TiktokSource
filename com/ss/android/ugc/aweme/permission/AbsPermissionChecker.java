package com.ss.android.ugc.aweme.permission;

import X.AbstractC20722515wC;
import X.C086000Dv;
import X.C086300Dy;
import X.C20690415r1;
import X.C20722415wB;
import X.C20722615wD;
import X.C20722715wE;
import X.C20722915wG;
import X.C20723115wI;
import X.C20723215wJ;
import X.InterfaceC1349550l78;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.privacy.model.PrivacyActionType;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public abstract class AbsPermissionChecker<T extends C20690415r1> implements InterfaceC1349550l78<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 530));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 532));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 531));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 529));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((AbsPermissionChecker) this, 443));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((AbsPermissionChecker) this, 442));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((AbsPermissionChecker) this, 441));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((AbsPermissionChecker) this, 440));

    public abstract String LJ();

    public abstract boolean LJFF();

    public abstract boolean LJI();

    public abstract void LJIIIIZZ(List<C20722715wE<T>> list);

    public abstract PrivacyActionType LJIIJJI();

    public abstract void LJIIL(List<C20722715wE<T>> list);

    public void LIZIZ(List<C20722715wE<T>> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
    }

    public final void LIZJ(T t2) {
        if ((LJIIJJI() != PrivacyActionType.DOWNLOAD || !C086000Dv.LIZ) && (LJIIJJI() != PrivacyActionType.DUET || !C086300Dy.LIZ)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AbsPermissionChecker$diff$1(this, t2, null), 2, null);
    }

    public final boolean LJII(T t2) {
        VideoControl videoControl;
        VideoControl videoControl2;
        int i = C20722915wG.LIZ[LJIIJJI().ordinal()];
        if (i != 1) {
            if (i == 2) {
                Aweme aweme = t2.LIZ;
                if (aweme != null && (videoControl2 = aweme.getVideoControl()) != null && videoControl2.duetInfo != null) {
                    return true;
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        Aweme aweme2 = t2.LIZ;
        if (aweme2 != null && (videoControl = aweme2.getVideoControl()) != null && videoControl.downloadInfo != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ(T checkParams) {
        List<C20722715wE<T>> list;
        boolean z;
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        if (LJFF()) {
            LIZJ(checkParams);
        }
        if (LJII(checkParams)) {
            list = (List) this.LIZJ.getValue();
        } else {
            list = (List) this.LIZLLL.getValue();
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            for (C20722715wE<T> c20722715wE : list) {
                if (c20722715wE.LIZJ.invoke(checkParams).booleanValue()) {
                    LJIIIZ(checkParams, c20722715wE);
                    z = true;
                    break;
                }
            }
            z = false;
        }
        return !z;
    }

    public final C20723115wI LIZLLL(T checkParams) {
        List list;
        Object next;
        List list2;
        Object next2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        if (LJFF()) {
            LIZJ(checkParams);
        }
        if (LJII(checkParams)) {
            list = (List) this.LJ.getValue();
        } else {
            list = (List) this.LJI.getValue();
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C20722715wE) next).LIZJ.invoke(checkParams).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C20722715wE<T> c20722715wE = (C20722715wE) next;
        if (c20722715wE != null) {
            LJIIIZ(checkParams, c20722715wE);
            return new C20723115wI(ActionStatus.HIDDEN, null);
        }
        if (LJII(checkParams)) {
            list2 = (List) this.LJFF.getValue();
        } else {
            list2 = (List) this.LJII.getValue();
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((C20722715wE) next2).LIZJ.invoke(checkParams).booleanValue()) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C20722715wE<T> c20722715wE2 = (C20722715wE) next2;
        if (c20722715wE2 != null) {
            LJIIIZ(checkParams, c20722715wE2);
            AbstractC20722515wC<T> abstractC20722515wC = c20722715wE2.LIZIZ;
            Intrinsics.checkNotNullParameter(abstractC20722515wC, "<this>");
            if (abstractC20722515wC instanceof C20722415wB) {
                ActionStatus actionStatus = ActionStatus.GRAYED;
                C20722415wB c20722415wB = (C20722415wB) abstractC20722515wC;
                String strInvoke = c20722415wB.LIZ.invoke(checkParams);
                Function1<T, Integer> function1 = c20722415wB.LIZIZ;
                if (function1 != null) {
                    iIntValue = function1.invoke(checkParams).intValue();
                } else {
                    iIntValue = 0;
                }
                return new C20723115wI(actionStatus, new C20723215wJ(strInvoke, iIntValue));
            }
            if (abstractC20722515wC instanceof C20722615wD) {
                return new C20723115wI(ActionStatus.HIDDEN, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new C20723115wI(ActionStatus.NORMAL, null);
    }

    public final void LJIIIZ(T t2, C20722715wE<T> c20722715wE) {
        String aid;
        String string;
        if (!LJI() && ((Boolean) ObjMemoryOptAB.LIZJ.getValue()).booleanValue()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(t2.LIZIZ);
            sb.append(':');
            sb.append(c20722715wE.LIZ);
            sb.append(',');
            sb.append(LJ());
            sb.append(" aid:");
            Aweme aweme = t2.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(t2.LIZIZ);
            sb2.append(':');
            sb2.append(c20722715wE.LIZ);
            sb2.append(',');
            sb2.append(LJ());
            sb2.append(" aweme:");
            Aweme aweme2 = t2.LIZ;
            if (aweme2 != null) {
                string = aweme2.toString();
            } else {
                string = null;
            }
            sb2.append(string);
            String logInfo = sb2.toString();
            Intrinsics.checkNotNullParameter(logInfo, "logInfo");
            RelationLog.i("合拍与下载权限校验", logInfo);
            if (!LJI()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AbsPermissionChecker$showToast$1(string2, null), 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.per.abs75", "landtip", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
