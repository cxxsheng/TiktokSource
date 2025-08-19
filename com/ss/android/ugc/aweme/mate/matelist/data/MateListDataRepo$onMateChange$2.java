package com.ss.android.ugc.aweme.mate.matelist.data;

import X.C103N;
import X.C103O;
import X.C382920Et5;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$onMateChange$2", f = "MateListDataRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListDataRepo$onMateChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Boolean, ? extends List<? extends User>>>, Object> {
    public final /* synthetic */ C103O $event;
    public int label;
    public final /* synthetic */ MateListDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataRepo$onMateChange$2(MateListDataRepo mateListDataRepo, C103O c103o, Continuation<? super MateListDataRepo$onMateChange$2> continuation) {
        super(2, continuation);
        this.this$0 = mateListDataRepo;
        this.$event = c103o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListDataRepo$onMateChange$2(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Boolean, ? extends List<? extends User>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Boolean, ? extends List<? extends User>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Boolean, ? extends List<? extends User>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zRemoveAll;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MateListDataRepo mateListDataRepo = this.this$0;
            C103O c103o = this.$event;
            mateListDataRepo.getClass();
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            List<User> listLJ = mateListDataRepo.LJ();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                String uid = ((User) it.next()).getUid();
                if (uid == null) {
                    uid = "";
                }
                arrayList2.add(uid);
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
            for (C103N c103n : c103o.LIZ) {
                if (c103n.LIZIZ) {
                    User user = c103n.LJ;
                    if (!set.contains(c103n.LIZ) && user != null) {
                        arrayList.add(user);
                    }
                } else {
                    linkedHashMap.put(c103n.LIZ, c103n);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) mateListDataRepo.LJ());
            boolean z = true;
            if (!linkedHashMap.isEmpty()) {
                zRemoveAll = CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new Function1<User, Boolean>() { // from class: com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$modifyUserListAfterMateChange$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(User user2) {
                        User it2 = user2;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return Boolean.valueOf(linkedHashMap.containsKey(it2.getUid()));
                    }
                });
                MateListDataRepo.LJI("onMateChange, delete " + CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.keySet(), null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(265), 31, null) + ", found=" + zRemoveAll);
            } else {
                zRemoveAll = false;
            }
            if (!arrayList.isEmpty()) {
                ((C382920Et5) mateListDataRepo.LIZLLL.getValue()).LIZJ(arrayList);
                mutableList.addAll(0, arrayList);
                MateListDataRepo.LJI("onMateChange, add " + CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, (MateListDataRepo$modifyUserListAfterMateChange$4) new Function1<User, CharSequence>() { // from class: com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$modifyUserListAfterMateChange$4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(User user2) {
                        User it2 = user2;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        String uid2 = it2.getUid();
                        if (uid2 == null) {
                            return "";
                        }
                        return uid2;
                    }
                }, 31, null));
            } else {
                z = zRemoveAll;
                if (!z) {
                    MateListDataRepo.LJI("onMateChange, but list not change");
                }
            }
            return TuplesKt.to(Boolean.valueOf(z), mutableList);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
