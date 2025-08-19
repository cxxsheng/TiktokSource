package com.ss.android.ugc.aweme.im.live;

import X.AbstractC1859050yMu;
import X.C09E0;
import X.C1748690vUu;
import X.C1EWD;
import X.C20455414uD;
import X.C20455514uE;
import X.C20455614uF;
import X.C428601er;
import X.C786320UmB;
import X.InterfaceC505010JkW;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class IMLiveStatusRepository extends ViewModel implements InterfaceC505010JkW {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(680));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(682));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(681));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(359));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 175));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(566));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(603));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(565));

    public final Map<String, C20455614uF> Yk1() {
        return (Map) this.a.getValue();
    }

    public final Map<Long, C786320UmB> Zk1() {
        return (Map) this.c.getValue();
    }

    public final Map<Long, C20455514uE> al1() {
        return (Map) this.b.getValue();
    }

    @Override // X.InterfaceC505010JkW
    public void clearCache() {
        Yk1().clear();
        al1().clear();
    }

    public final void dl1() {
        String str;
        int iIntValue = 0;
        if (((Boolean) this.h.getValue()).booleanValue()) {
            Map<Long, C20455514uE> mapAl1 = al1();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Long, C20455514uE> entry : mapAl1.entrySet()) {
                if (entry.getValue().LIZ == 1) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C20455414uD c20455414uD = ((C20455514uE) ((Map.Entry) it.next()).getValue()).LJ;
                if (c20455414uD == null || (str = c20455414uD.LIZLLL) == null) {
                    str = null;
                    if (c20455414uD != null) {
                        String str2 = c20455414uD.LIZJ;
                        if (str2 == null) {
                            if (c20455414uD != null) {
                                str = c20455414uD.LIZ;
                            }
                        } else {
                            str = str2;
                        }
                    }
                }
                arrayList.add(str);
            }
            ((LiveData) this.g.getValue()).postValue(arrayList);
            return;
        }
        Map<Long, C20455514uE> mapAl12 = al1();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<Long, C20455514uE> entry2 : mapAl12.entrySet()) {
            if (entry2.getValue().LIZ == 1) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
        Iterator it2 = linkedHashMap2.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((Number) ((Map.Entry) it2.next()).getKey()).longValue()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("living list ");
        Keva keva = C428601er.LIZ;
        sb.append(C428601er.LIZIZ(arrayList2));
        C1EWD.LIZJ(4, "IMLiveStatusViewModel", StringBuilderCache.release(sb));
        LiveData liveData = (LiveData) this.f.getValue();
        Integer num = (Integer) ((LiveData) this.f.getValue()).getValue();
        if (num != null) {
            iIntValue = num.intValue();
        }
        liveData.postValue(Integer.valueOf(iIntValue + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> C20455514uE cl1(T t2) {
        int iLJJ;
        AbstractC1859050yMu abstractC1859050yMu;
        String strLJIIZILJ;
        C20455614uF c20455614uF;
        C20455514uE c20455514uE;
        Set<String> set;
        String str;
        String str2;
        SessionInteract sessionInteract;
        boolean z = t2 instanceof AbstractC1859050yMu;
        if (z) {
            iLJJ = ((AbstractC1859050yMu) t2).LJJ();
        } else {
            if (t2 instanceof SessionInteract) {
                iLJJ = ((SessionInteract) t2).b;
            }
            return null;
        }
        if (((!(t2 instanceof SessionInteract) || (sessionInteract = (SessionInteract) t2) == null || (strLJIIZILJ = sessionInteract.a) == null) && (!z || (abstractC1859050yMu = (AbstractC1859050yMu) t2) == null || (strLJIIZILJ = abstractC1859050yMu.LJIIZILJ()) == null)) || (c20455614uF = Yk1().get(strLJIIZILJ)) == null || (c20455514uE = al1().get(Long.valueOf(c20455614uF.LIZ))) == null) {
            return null;
        }
        C20455414uD c20455414uD = c20455514uE.LJ;
        if (c20455414uD != null) {
            set = c20455414uD.LIZIZ;
        } else {
            set = null;
        }
        if (C1748690vUu.LIZIZ(set)) {
            Intrinsics.checkNotNull(set);
            if (!set.contains(strLJIIZILJ)) {
                return null;
            }
            return c20455514uE;
        }
        if (c20455514uE.LIZ == 2 && iLJJ == 0) {
            C20455414uD c20455414uD2 = c20455514uE.LJ;
            if (c20455414uD2 != null) {
                str2 = c20455414uD2.LIZJ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, strLJIIZILJ)) {
                return c20455514uE;
            }
        }
        C20455414uD c20455414uD3 = c20455514uE.LJ;
        if (c20455414uD3 != null) {
            str = c20455414uD3.LIZLLL;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, strLJIIZILJ)) {
            return null;
        }
        return c20455514uE;
    }

    public Room bl1(long j, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C786320UmB c786320UmB = Zk1().get(Long.valueOf(j));
        if (c786320UmB != null && SystemClock.uptimeMillis() - c786320UmB.LIZIZ < ((Number) this.e.getValue()).longValue()) {
            try {
                return (Room) C09E0.LIZ().fromJson((JsonElement) c786320UmB.LIZ, Room.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.l.iml", "gimlivro", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        return null;
    }

    public final void el1(long j, int i, long j2, long j3, C20455414uD certificate) {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        C20455514uE c20455514uE = al1().get(Long.valueOf(j));
        if (c20455514uE != null) {
            c20455514uE.LJFF = c20455514uE.LIZ;
            c20455514uE.LIZ = i;
            c20455514uE.LIZIZ = j2;
            c20455514uE.LJ = certificate;
            c20455514uE.LIZJ = j3;
            return;
        }
        al1().put(Long.valueOf(j), new C20455514uE(i, j2, j3, j, certificate));
    }
}
