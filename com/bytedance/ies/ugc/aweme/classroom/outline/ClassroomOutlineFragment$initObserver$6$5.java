package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.C780510Uco;
import X.C844420Wxh;
import X.InterfaceC780500Ucn;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$6$5", f = "ClassroomOutlineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment$initObserver$6$5 extends SuspendLambda implements Function2<LoadState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClassroomOutlineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlineFragment$initObserver$6$5(ClassroomOutlineFragment classroomOutlineFragment, Continuation<? super ClassroomOutlineFragment$initObserver$6$5> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomOutlineFragment$initObserver$6$5 classroomOutlineFragment$initObserver$6$5 = new ClassroomOutlineFragment$initObserver$6$5(this.this$0, continuation);
        classroomOutlineFragment$initObserver$6$5.L$0 = obj;
        return classroomOutlineFragment$initObserver$6$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LoadState loadState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(loadState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C780510Uco c780510Uco;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LoadState loadState = (LoadState) this.L$0;
            ClassroomOutlineFragment classroomOutlineFragment = this.this$0;
            classroomOutlineFragment.getClass();
            int i = C844420Wxh.LIZ[loadState.ordinal()];
            int i2 = 0;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Iterator<InterfaceC780500Ucn> it = classroomOutlineFragment.wV().getData().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (it.next() instanceof C780510Uco) {
                                if (i2 > -1) {
                                    classroomOutlineFragment.wV().LIZJ(i2);
                                }
                            } else {
                                i2++;
                            }
                        }
                        classroomOutlineFragment.xV().LLLLLL(true, true);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    Iterator<InterfaceC780500Ucn> it2 = classroomOutlineFragment.wV().getData().iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (it2.next() instanceof C780510Uco) {
                            if (i3 > -1) {
                                InterfaceC780500Ucn interfaceC780500Ucn = classroomOutlineFragment.wV().get(i3);
                                if (!(interfaceC780500Ucn instanceof C780510Uco) || (c780510Uco = (C780510Uco) interfaceC780500Ucn) == null || !c780510Uco.LIZ) {
                                    classroomOutlineFragment.wV().LIZLLL(i3, new C780510Uco(true));
                                }
                            }
                        } else {
                            i3++;
                        }
                    }
                }
            } else {
                Iterator<InterfaceC780500Ucn> it3 = classroomOutlineFragment.wV().getData().iterator();
                int i4 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (it3.next() instanceof C780510Uco) {
                        if (i4 > -1) {
                            classroomOutlineFragment.wV().LIZLLL(i4, new C780510Uco(false));
                        }
                    } else {
                        i4++;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
