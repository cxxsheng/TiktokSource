package com.ss.android.ugc.aweme.mate.matelist.list;

import X.C194921117s;
import X.C370810EYy;
import X.C375070EgQ;
import X.C375100EgT;
import X.InterfaceC375090EgS;
import X.InterfaceC375120EgV;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$resp$1", f = "MateListDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListDataVM$onUserListChange$resp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C375100EgT>, Object> {
    public final /* synthetic */ List<InterfaceC375120EgV> $items;
    public int label;
    public final /* synthetic */ MateListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MateListDataVM$onUserListChange$resp$1(MateListDataVM mateListDataVM, List<? extends InterfaceC375120EgV> list, Continuation<? super MateListDataVM$onUserListChange$resp$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListDataVM;
        this.$items = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListDataVM$onUserListChange$resp$1(this.this$0, this.$items, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C375100EgT> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC375090EgS interfaceC375090EgS = this.this$0.f;
            if (interfaceC375090EgS != null) {
                Intrinsics.checkNotNull(interfaceC375090EgS);
                return interfaceC375090EgS.ID(this.$items);
            }
            List<InterfaceC375120EgV> userList = this.$items;
            Intrinsics.checkNotNullParameter(userList, "userList");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (InterfaceC375120EgV interfaceC375120EgV : userList) {
                if (interfaceC375120EgV instanceof C375070EgQ) {
                    if (C194921117s.LIZIZ.isExperimentOn()) {
                        CloseFriendsDataService closeFriendsDataService = CloseFriendsDataService.INSTANCE;
                        C375070EgQ c375070EgQ = (C375070EgQ) interfaceC375120EgV;
                        if (closeFriendsDataService.LJIILJJIL(c375070EgQ.LIZ.getUid()) == CloseFriendRelationStatus.Mutual || (CloseFriendsRelationService.LIZIZ.LIZLLL() && closeFriendsDataService.LJIILJJIL(c375070EgQ.LIZ.getUid()).isForwardCf())) {
                            arrayList.add(interfaceC375120EgV);
                        }
                    }
                    arrayList2.add(interfaceC375120EgV);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            if (!arrayList.isEmpty()) {
                arrayList3.add(new C370810EYy(1));
                arrayList3.addAll(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                arrayList3.add(new C370810EYy(0));
                arrayList3.addAll(arrayList2);
            }
            return new C375100EgT(arrayList3, arrayList2.size(), arrayList.size());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
