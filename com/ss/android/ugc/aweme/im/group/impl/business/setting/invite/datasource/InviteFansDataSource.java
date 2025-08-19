package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.datasource;

import X.C0LU6;
import X.C0LUF;
import X.InterfaceC375520Eh9;
import Y.AConsumerS96S0100000_8;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class InviteFansDataSource implements C0LU6<IMContact> {
    public final int LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(210));
    public Disposable LIZJ;

    @Override // X.C0LU6
    public final void onInit() {
    }

    @Override // X.C0LU6
    public final void onRelease() {
    }

    @Override // X.C0LU6
    public final Unit LIZIZ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Unit LIZJ() {
        return Unit.INSTANCE;
    }

    public InviteFansDataSource(int i) {
        this.LIZ = i;
    }

    @Override // X.C0LU6
    public final Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Object LJ(String str, List<? extends IMContact> list, Continuation<? super C0LUF<IMContact>> continuation) {
        return new C0LUF(str, CollectionsKt__CollectionsKt.emptyList(), false, 0L);
    }

    @Override // X.C0LU6
    public final Object LJFF(int i, long j, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = ((FansRepository.FansListApi) this.LIZIZ.getValue()).getInviteFansList(this.LIZ, (int) j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8((Continuation) safeContinuation, 195), 9), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8((Continuation) safeContinuation, 196), 9));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.C0LU6
    public final Object LIZ(int i, String str, long j, Continuation continuation) {
        List<InterfaceC375520Eh9> listLIZIZ = PlatformAbility.LIZIZ.getFollowRelation().LIZIZ(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZIZ) {
            if (obj instanceof IMContact) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC375520Eh9 interfaceC375520Eh9 = (InterfaceC375520Eh9) it.next();
            Intrinsics.checkNotNull(interfaceC375520Eh9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
            arrayList2.add(interfaceC375520Eh9);
        }
        return new C0LUF(str, arrayList2, false, 0L);
    }
}
