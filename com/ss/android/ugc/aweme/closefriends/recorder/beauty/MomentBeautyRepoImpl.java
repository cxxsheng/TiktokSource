package com.ss.android.ugc.aweme.closefriends.recorder.beauty;

import X.C0GDR;
import X.C1771850w6G;
import X.C413780G4f;
import Y.ACallableS107S0200000_9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentBeautyRepoImpl;
import com.ss.android.ugc.aweme.services.camera.effect.IMomentBeautyRepo;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MomentBeautyRepoImpl implements IMomentBeautyRepo {
    public final String LIZ;
    public final Set<String> LIZIZ;
    public final Map<String, Effect> LIZJ;
    public final PublishSubject<Result<List<Effect>>> LIZLLL;
    public final Lazy LJ;

    @Override // com.ss.android.ugc.aweme.services.camera.effect.IMomentBeautyRepo
    public final Observable observeResourceLoadResult() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.effect.IMomentBeautyRepo
    public final void fetch() {
        C1771850w6G.LJI("moment_beauty_repo", "fetch start");
        C413780G4f.LJ(new IFetchEffectChannelListener() { // from class: X.0GEC
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                MomentBeautyRepoImpl momentBeautyRepoImpl = this.LIZ;
                ACallableS107S0200000_9 aCallableS107S0200000_9 = new ACallableS107S0200000_9(effectChannelResponse, momentBeautyRepoImpl, 0);
                momentBeautyRepoImpl.getClass();
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(aCallableS107S0200000_9, (Callable<Unit>) 45));
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "moment_beauty_repo"
                    java.lang.String r1 = "fetch onFail"
                    X.C1771850w6G.LJI(r0, r1)
                    if (r4 == 0) goto L18
                    java.lang.Exception r0 = r4.getException()
                    if (r0 == 0) goto L12
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                L12:
                    java.lang.Exception r2 = r4.getException()
                    if (r2 != 0) goto L1d
                L18:
                    java.lang.RuntimeException r2 = new java.lang.RuntimeException
                    r2.<init>(r1)
                L1d:
                    com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentBeautyRepoImpl r0 = r3.LIZ
                    io.reactivex.subjects.PublishSubject<kotlin.Result<java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect>>> r1 = r0.LIZLLL
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r2)
                    kotlin.Result.m1866constructorimpl(r0)
                    kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
                    r1.onNext(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0GEC.onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult):void");
            }
        }, (C0GDR) this.LJ.getValue(), this.LIZ);
    }

    public MomentBeautyRepoImpl(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = panel;
        this.LIZIZ = new LinkedHashSet();
        this.LIZJ = new LinkedHashMap();
        PublishSubject<Result<List<Effect>>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(215));
    }

    public final void LIZ(List<String> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyResourceReady :");
        sb.append(list.size());
        C1771850w6G.LJI("moment_beauty_repo", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object obj = ((LinkedHashMap) this.LIZJ).get(it.next());
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        PublishSubject<Result<List<Effect>>> publishSubject = this.LIZLLL;
        Result.m1866constructorimpl(arrayList);
        publishSubject.onNext(Result.m1865boximpl(arrayList));
    }
}
