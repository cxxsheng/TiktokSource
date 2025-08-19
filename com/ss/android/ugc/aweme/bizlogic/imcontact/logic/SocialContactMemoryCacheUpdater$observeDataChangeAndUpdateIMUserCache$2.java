package com.ss.android.ugc.aweme.bizlogic.imcontact.logic;

import X.C377720Ekh;
import X.C377980El7;
import X.InterfaceC378010ElA;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.imcontact.logic.SocialContactMemoryCacheUpdater;
import com.ss.android.ugc.aweme.bizlogic.imcontact.pack.IMUserPackService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.socialrelation.pack.PackScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.logic.SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$2", f = "SocialContactMemoryCacheUpdater.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC378010ElA $provider;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$2(InterfaceC378010ElA interfaceC378010ElA, Continuation<? super SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$2> continuation) {
        super(2, continuation);
        this.$provider = interfaceC378010ElA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialContactMemoryCacheUpdater$observeDataChangeAndUpdateIMUserCache$2(this.$provider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = SocialContactMemoryCacheUpdater.LIZ;
            final InterfaceC378010ElA interfaceC378010ElA = this.$provider;
            this.label = 1;
            Object objCollect = C377720Ekh.LIZIZ.eventService().LIZ(new C377980El7()).collect(new FlowCollector() { // from class: X.0El9
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C377170Ejo c377170Ejo = (C377170Ejo) obj2;
                    if (!c377170Ejo.LIZIZ) {
                        return Unit.INSTANCE;
                    }
                    List<C377180Ejp> list = c377170Ejo.LIZJ;
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : list) {
                        C377180Ejp c377180Ejp = (C377180Ejp) t2;
                        if (c377180Ejp.LIZIZ) {
                            Lazy lazy2 = SocialContactMemoryCacheUpdater.LIZ;
                            if (((List) SocialContactMemoryCacheUpdater.LIZ.getValue()).contains(c377180Ejp.LIZ) && !c377180Ejp.LIZJ) {
                                arrayList.add(t2);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Lazy lazy3 = SocialContactMemoryCacheUpdater.LIZ;
                        InterfaceC378010ElA interfaceC378010ElA2 = interfaceC378010ElA;
                        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(161), 31, null);
                        List<String> listLIZ = interfaceC378010ElA2.LIZ();
                        C381320EqV c381320EqVLIZJ = IMUserPackService.LIZJ(new C380960Epv(PackScene.IM, "full_sync_load_memory", listLIZ, false));
                        Collection collection = c381320EqVLIZJ.LIZ;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
                        Iterator<T> it = collection.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((C378080ElH) it.next()).LIZ);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reloadMemoryCache tables:");
                        sb.append(strJoinToString$default);
                        sb.append(", idCount:");
                        sb.append(listLIZ.size());
                        sb.append(",foundUserCount: ");
                        sb.append(arrayList2.size());
                        SocialContactMemoryCacheUpdater.LIZ(StringBuilderCache.release(sb));
                        if (!arrayList2.isEmpty()) {
                            interfaceC378010ElA2.LIZJ(arrayList2);
                        }
                        Collection collection2 = c381320EqVLIZJ.LIZ;
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            String secUid = ((IMContact) ((C378080ElH) it2.next()).LIZ).getSecUid();
                            if (secUid != null) {
                                arrayList3.add(secUid);
                            }
                        }
                        List<String> listLIZIZ = interfaceC378010ElA2.LIZIZ();
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ);
                        if (!mutableList.isEmpty()) {
                            mutableList.removeAll(arrayList3);
                        }
                        if (!mutableList.isEmpty()) {
                            Collection collection3 = IMUserPackService.LIZJ(new C380960Epv(PackScene.IM, "full_sync_load_memory", mutableList, true)).LIZ;
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection3, 10));
                            Iterator<T> it3 = collection3.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(((C378080ElH) it3.next()).LIZ);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("reloadMemoryCache secIdCount origin:");
                            sb2.append(listLIZIZ.size());
                            sb2.append(" remain:");
                            sb2.append(mutableList.size());
                            sb2.append(",foundUserCount: ");
                            sb2.append(arrayList4.size());
                            SocialContactMemoryCacheUpdater.LIZ(StringBuilderCache.release(sb2));
                            if (!arrayList4.isEmpty()) {
                                interfaceC378010ElA2.LIZJ(arrayList4);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, this);
            if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
