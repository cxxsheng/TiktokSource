package com.ss.android.ugc.aweme.mate.matelist.data;

import X.C09B3;
import X.C382910Et4;
import X.C390610FDc;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$fetchUserActive$2", f = "MateListDataRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListDataRepo$fetchUserActive$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<User> $fetchList;
    public int label;
    public final /* synthetic */ MateListDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataRepo$fetchUserActive$2(MateListDataRepo mateListDataRepo, List<User> list, Continuation<? super MateListDataRepo$fetchUserActive$2> continuation) {
        super(2, continuation);
        this.this$0 = mateListDataRepo;
        this.$fetchList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListDataRepo$fetchUserActive$2(this.this$0, this.$fetchList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C09B3<Integer> c09b3Xu;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C390610FDc c390610FDc = (C390610FDc) this.this$0.LJ.getValue();
            List<User> userList = this.$fetchList;
            ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this.this$0, 359);
            c390610FDc.getClass();
            Intrinsics.checkNotNullParameter(userList, "userList");
            LifecycleOwner lifecycleOwner = c390610FDc.LIZ;
            if (lifecycleOwner != null) {
                c390610FDc.LIZ();
                MateListUtils.LJI("mate_list_repo", "list_repo: fetchUserActive start");
                c390610FDc.LIZLLL = false;
                IUserActiveViewModel iUserActiveViewModel = c390610FDc.LIZIZ;
                if (iUserActiveViewModel != null) {
                    iUserActiveViewModel.l80(userList, UserActiveFetchScene.FRIEND_LIST, 0);
                }
                IUserActiveViewModel iUserActiveViewModel2 = c390610FDc.LIZIZ;
                if (iUserActiveViewModel2 != null && (c09b3Xu = iUserActiveViewModel2.xu()) != null) {
                    c09b3Xu.observe(lifecycleOwner, new C382910Et4(new ALambdaS231S0300000_8(c390610FDc, (C390610FDc) userList, (List<User>) aLambdaS839S0100000_8, (Function0<Unit>) 34)));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
