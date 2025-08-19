package com.ss.android.ugc.aweme.socialrelation.read.query;

import X.AbstractC381960ErX;
import X.C194804113f;
import X.C381860ErN;
import X.C382160Err;
import X.C382560EsV;
import X.C382570EsW;
import X.C382600EsZ;
import X.C382740Esn;
import X.C383170EtU;
import X.InterfaceC383090EtM;
import X.InterfaceC383120EtP;
import X.InterfaceC383150EtS;
import Y.ACallableS106S0200000_8;
import Y.AFunctionS442S0100000_8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalQueryImpl<P extends AbstractC381960ErX, T> implements InterfaceC383150EtS<P, T> {
    public final InterfaceC383120EtP<P, T> LIZ;
    public final boolean LIZIZ;

    @Override // X.InterfaceC383150EtS
    public final InterfaceC383090EtM LIZLLL(C381860ErN params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C383170EtU.LIZ(LIZ(params));
    }

    @Override // X.InterfaceC383150EtS
    public final C382600EsZ LJ(C381860ErN params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return LJFF("getByStorageSync", params);
    }

    public final Observable<C382600EsZ<T>> LIZ(P params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Observable<T> observableOnErrorReturn = Observable.fromCallable(new ACallableS106S0200000_8(this, params, 7)).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(302), 9));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        return observableOnErrorReturn;
    }

    @Override // X.InterfaceC383150EtS
    public final C382600EsZ LIZIZ(C381860ErN params) {
        Object objCreateFailure;
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            objCreateFailure = this.LIZ.LIZIZ(params);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc7.rea4.que1.loc24", "gbmem2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            obj = null;
        } else {
            obj = objCreateFailure;
        }
        if (Result.m1873isSuccessimpl(objCreateFailure) && obj != null) {
            return C382570EsW.LIZJ(obj, C382160Err.LIZIZ);
        }
        C382740Esn.LIZIZ(this.LIZ.getDataTag(), "getMemory error, params:" + params + ", " + Result.m1869exceptionOrNullimpl(objCreateFailure));
        return C382570EsW.LIZ(C382560EsV.LIZ(Result.m1869exceptionOrNullimpl(objCreateFailure)), C382160Err.LIZIZ);
    }

    public LocalQueryImpl(InterfaceC383120EtP<P, T> dataProvider, boolean z) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
        this.LIZIZ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C382600EsZ<T> LJFF(String str, P p) {
        Object objCreateFailure;
        Object obj;
        C382600EsZ<T> c382600EsZLIZ;
        String dataTag = this.LIZ.getDataTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" start, params:");
        sb.append(p);
        C382740Esn.LIZIZ(dataTag, StringBuilderCache.release(sb));
        C194804113f c194804113f = new C194804113f(this.LIZ.getDataTag(), "read_file", p.LIZ);
        try {
            objCreateFailure = this.LIZ.LIZJ(p);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc7.rea4.que1.loc24", "gsto2inn", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            obj = null;
        } else {
            obj = objCreateFailure;
        }
        if (Result.m1873isSuccessimpl(objCreateFailure) && obj != null) {
            String dataTag2 = this.LIZ.getDataTag();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" success, params:");
            sb2.append(p);
            sb2.append(", resp:");
            sb2.append(this.LIZ.LIZLLL(obj));
            C382740Esn.LIZIZ(dataTag2, StringBuilderCache.release(sb2));
            c382600EsZLIZ = C382570EsW.LIZJ(obj, C382160Err.LIZIZ);
        } else {
            String dataTag3 = this.LIZ.getDataTag();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(" error, params:");
            sb3.append(p);
            sb3.append(", ");
            sb3.append(Result.m1869exceptionOrNullimpl(objCreateFailure));
            C382740Esn.LIZIZ(dataTag3, StringBuilderCache.release(sb3));
            c382600EsZLIZ = C382570EsW.LIZ(C382560EsV.LIZ(Result.m1869exceptionOrNullimpl(objCreateFailure)), C382160Err.LIZIZ);
        }
        if (this.LIZIZ) {
            c194804113f.LIZ(c382600EsZLIZ.LIZJ());
        }
        return c382600EsZLIZ;
    }
}
