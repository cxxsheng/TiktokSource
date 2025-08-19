package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import X.AnonymousClass1006;
import X.C10CG;
import X.C192404108x;
import X.C19244810Ap;
import X.C427090Gi8;
import X.C511101sA;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadVideoAppointmentApi;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelAppointmentStatusType;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public final class PadVideoAppointmentRepository {
    public final Context LIZ;
    public volatile boolean LIZIZ;
    public Function1<? super Integer, Unit> LIZJ;
    public Function1<? super Integer, Unit> LIZLLL;
    public Function2<? super Integer, ? super ArrayList<Long>, Unit> LJ;
    public Function2<? super Integer, ? super ArrayList<String>, Unit> LJFF;
    public final Set<String> LJI = new LinkedHashSet();
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(336));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(335));

    public final PadVideoAppointmentApi LIZJ() {
        Object value = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PadVideoAppointmentApi) value;
    }

    public PadVideoAppointmentRepository(Context context) {
        this.LIZ = context;
    }

    public final void LIZIZ(List notAppointmentList) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(notAppointmentList, "notAppointmentList");
        Context context = this.LIZ;
        if (context != null && !this.LIZIZ) {
            this.LIZIZ = true;
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PadVideoAppointmentRepository$appointmentAll$1$1(notAppointmentList, this, null), 3, null);
            }
            this.LIZIZ = false;
        }
    }

    public final void LJI(List notAppointmentList) {
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(notAppointmentList, "notAppointmentList");
        Context context = this.LIZ;
        if (context != null && !this.LIZIZ) {
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PadVideoAppointmentRepository$longVideoAppointmentAll$1$1(notAppointmentList, this, null), 3, null);
            }
            this.LIZIZ = false;
        }
    }

    public static List LIZLLL(ArrayList arrayList) {
        C10CG c10cg;
        long jLongValue;
        Integer numLJII;
        String strLIZIZ;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C19244810Ap c19244810Ap = (C19244810Ap) it.next();
                if (c19244810Ap.LIZJ() instanceof C10CG) {
                    Object objLIZJ = c19244810Ap.LIZJ();
                    if ((objLIZJ instanceof C10CG) && (c10cg = (C10CG) objLIZJ) != null) {
                        Long lLJIIL = c10cg.LJIIL();
                        if (lLJIIL != null) {
                            jLongValue = lLJIIL.longValue();
                        } else {
                            jLongValue = Long.MAX_VALUE;
                        }
                        if (jLongValue > C192404108x.LIZ() && (numLJII = c10cg.LJII()) != null && numLJII.intValue() == 0 && (strLIZIZ = c10cg.LIZIZ()) != null) {
                            arrayList2.add(strLIZIZ);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public static List LJ(ArrayList arrayList) {
        C427090Gi8 c427090Gi8;
        long jLongValue;
        Long lLIZIZ;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C19244810Ap c19244810Ap = (C19244810Ap) it.next();
                if (c19244810Ap.LIZJ() instanceof C427090Gi8) {
                    Object objLIZJ = c19244810Ap.LIZJ();
                    if ((objLIZJ instanceof C427090Gi8) && (c427090Gi8 = (C427090Gi8) objLIZJ) != null) {
                        Integer numLJ = c427090Gi8.LJ();
                        int value = PadChannelAppointmentStatusType.LIVE_STATE_BEFORE.getValue();
                        if (numLJ != null && numLJ.intValue() == value && !Intrinsics.areEqual(c427090Gi8.LIZJ(), Boolean.TRUE)) {
                            Long lLIZ = c427090Gi8.LIZ();
                            long jLongValue2 = 0;
                            if (lLIZ != null) {
                                jLongValue = lLIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            AnonymousClass1006 anonymousClass1006LIZIZ = c427090Gi8.LIZIZ();
                            if (anonymousClass1006LIZIZ != null && (lLIZIZ = anonymousClass1006LIZIZ.LIZIZ()) != null) {
                                jLongValue2 = lLIZIZ.longValue();
                            }
                            arrayList2.add(new C511101sA(jLongValue, jLongValue2));
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public final void LJII(ArrayList<C19244810Ap> arrayList) {
        C427090Gi8 c427090Gi8;
        AnonymousClass1006 anonymousClass1006LIZIZ;
        Long lLIZIZ;
        this.LJI.clear();
        if (arrayList != null) {
            Iterator<C19244810Ap> it = arrayList.iterator();
            while (it.hasNext()) {
                C19244810Ap next = it.next();
                if (next.LIZJ() instanceof C427090Gi8) {
                    Object objLIZJ = next.LIZJ();
                    if ((objLIZJ instanceof C427090Gi8) && (c427090Gi8 = (C427090Gi8) objLIZJ) != null && (anonymousClass1006LIZIZ = c427090Gi8.LIZIZ()) != null && (lLIZIZ = anonymousClass1006LIZIZ.LIZIZ()) != null) {
                        String str = new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(new Date(lLIZIZ.longValue() * 1000));
                        if (!this.LJI.contains(str)) {
                            Set<String> set = this.LJI;
                            Intrinsics.checkNotNull(str);
                            set.add(str);
                            ((C427090Gi8) next.LIZJ()).LJI = true;
                        }
                    }
                }
            }
        }
    }

    public final void LIZ(int i, long j) {
        LifecycleCoroutineScope lifecycleScope;
        Context context = this.LIZ;
        if (context != null && !this.LIZIZ) {
            this.LIZIZ = true;
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PadVideoAppointmentRepository$appointment$1$1(this, i, j, null), 3, null);
        }
    }

    public final void LJFF(int i, String str) {
        LifecycleCoroutineScope lifecycleScope;
        Context context = this.LIZ;
        if (context != null && !this.LIZIZ) {
            this.LIZIZ = true;
            LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
            if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PadVideoAppointmentRepository$longVideoAppointment$1$1(i, this, str, null), 3, null);
        }
    }
}
