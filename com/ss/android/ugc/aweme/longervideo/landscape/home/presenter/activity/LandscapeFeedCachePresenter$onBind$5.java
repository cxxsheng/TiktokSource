package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.AbstractC2342008zn;
import X.C08D0;
import X.C2341908zm;
import X.C2372909Bk;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeFeedCachePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeFeedCachePresenter$onBind$5", f = "LandscapeFeedCachePresenter.kt", i = {0}, l = {53}, m = "invokeSuspend", n = {"$this$safeLaunch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class LandscapeFeedCachePresenter$onBind$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LandscapeFeedCachePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCachePresenter$onBind$5(LandscapeFeedCachePresenter landscapeFeedCachePresenter, Continuation<? super LandscapeFeedCachePresenter$onBind$5> continuation) {
        super(2, continuation);
        this.this$0 = landscapeFeedCachePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LandscapeFeedCachePresenter$onBind$5 landscapeFeedCachePresenter$onBind$5 = new LandscapeFeedCachePresenter$onBind$5(this.this$0, continuation);
        landscapeFeedCachePresenter$onBind$5.L$0 = obj;
        return landscapeFeedCachePresenter$onBind$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        String id;
        String id2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            LandscapeFeedCacheManager landscapeFeedCacheManager = LandscapeFeedCacheManager.LIZ;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = landscapeFeedCacheManager.LJI(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final List list = (List) obj;
        CoroutineScopeKt.ensureActive(coroutineScope);
        if (list.isEmpty()) {
            return Unit.INSTANCE;
        }
        C2341908zm.LIZJ(new AbstractC2342008zn() { // from class: X.08zk
            @Override // X.AbstractC2342008zn
            public final String LIZ() {
                return "rendered";
            }
        });
        LandscapeFeedCachePresenter landscapeFeedCachePresenter = this.this$0;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            id = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strLIZJ = ((C08D0) next).LIZJ();
            LandscapeFeedItem landscapeFeedItem = landscapeFeedCachePresenter.V().A;
            if (landscapeFeedItem != null) {
                id = landscapeFeedItem.getId();
            }
            if (!Intrinsics.areEqual(strLIZJ, id)) {
                arrayList.add(next);
            }
        }
        LandscapeFeedCachePresenter landscapeFeedCachePresenter2 = this.this$0;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            LandscapeFeedItem landscapeFeedItemLJJIII = landscapeFeedCachePresenter2.V().jl1().LJJIII(((C08D0) it2.next()).LIZJ());
            if (landscapeFeedItemLJJIII != null) {
                arrayList2.add(landscapeFeedItemLJJIII);
            }
        }
        if (arrayList2.isEmpty()) {
            LandscapeFeedCachePresenter landscapeFeedCachePresenter3 = this.this$0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    String strLIZJ2 = ((C08D0) it3.next()).LIZJ();
                    LandscapeFeedItem landscapeFeedItem2 = landscapeFeedCachePresenter3.V().A;
                    if (landscapeFeedItem2 != null) {
                        id2 = landscapeFeedItem2.getId();
                    } else {
                        id2 = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ2, id2)) {
                        MutableLiveData<String> mutableLiveData = this.this$0.V().f11116X;
                        LandscapeFeedItem landscapeFeedItem3 = this.this$0.V().A;
                        if (landscapeFeedItem3 != null) {
                            id = landscapeFeedItem3.getId();
                        }
                        mutableLiveData.setValue(id);
                    }
                }
            }
        } else {
            C2372909Bk c2372909BkJl1 = this.this$0.V().jl1();
            final LandscapeFeedCachePresenter landscapeFeedCachePresenter4 = this.this$0;
            Runnable runnable = new Runnable() { // from class: X.08E6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String id3;
                    landscapeFeedCachePresenter4.V().Il1();
                    List<C08D0> list2 = list;
                    LandscapeFeedCachePresenter landscapeFeedCachePresenter5 = landscapeFeedCachePresenter4;
                    String id4 = null;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        return;
                    }
                    Iterator<T> it4 = list2.iterator();
                    while (it4.hasNext()) {
                        String strLIZJ3 = ((C08D0) it4.next()).LIZJ();
                        LandscapeFeedItem landscapeFeedItem4 = landscapeFeedCachePresenter5.V().A;
                        if (landscapeFeedItem4 != null) {
                            id3 = landscapeFeedItem4.getId();
                        } else {
                            id3 = null;
                        }
                        if (Intrinsics.areEqual(strLIZJ3, id3)) {
                            MutableLiveData<String> mutableLiveData2 = landscapeFeedCachePresenter4.V().f11116X;
                            LandscapeFeedItem landscapeFeedItem5 = landscapeFeedCachePresenter4.V().A;
                            if (landscapeFeedItem5 != null) {
                                id4 = landscapeFeedItem5.getId();
                            }
                            mutableLiveData2.setValue(id4);
                            return;
                        }
                    }
                }
            };
            c2372909BkJl1.getClass();
            List<LandscapeFeedItem> listLJIIL = c2372909BkJl1.LJIIL();
            listLJIIL.removeAll(arrayList2);
            c2372909BkJl1.LJJIFFI(listLJIIL, QDataChangeType.REMOVE, runnable);
        }
        return Unit.INSTANCE;
    }
}
