package com.ss.android.ugc.aweme.interest.tab;

import X.C1229680hzn;
import X.C1229730hzs;
import X.C1230080i0R;
import X.C1231290i2O;
import X.C1231580i2r;
import X.C1231630i2w;
import X.C1BCP;
import X.InterfaceC1231300i2P;
import X.InterfaceC2268981Dkj;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes20.dex */
public final class CommonInterestTab implements InterfaceC2268981Dkj {
    public final C1231630i2w LIZ;
    public InterfaceC1231300i2P LIZIZ;
    public boolean LIZJ;
    public final C1231580i2r<String> LIZLLL;

    @Override // X.InterfaceC2268971Dki
    public final void LIZ() {
    }

    @Override // X.InterfaceC2268971Dki
    public final void LJJLIIIJL() {
    }

    @Override // X.InterfaceC2268971Dki
    public final void onCreate() {
    }

    @Override // X.InterfaceC2268971Dki
    public final void onPause() {
    }

    @Override // X.InterfaceC2268971Dki
    public final void onResume() {
    }

    @Override // X.InterfaceC2268981Dkj
    public final String title() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC2268971Dki
    public final void LIZIZ() {
        InterfaceC1231300i2P interfaceC1231300i2P = this.LIZIZ;
        if (interfaceC1231300i2P != null) {
            interfaceC1231300i2P.M70(new C1229680hzn(new C1230080i0R("back", 1)), IDispatcher.EventType.NONE);
        }
        this.LIZJ = true;
    }

    @Override // X.InterfaceC2268971Dki
    public final void onDestroy() {
        InterfaceC1231300i2P interfaceC1231300i2P;
        if (!this.LIZJ && (interfaceC1231300i2P = this.LIZIZ) != null) {
            interfaceC1231300i2P.M70(new C1229680hzn(new C1230080i0R("slide", 1)), IDispatcher.EventType.NONE);
        }
    }

    @Override // X.InterfaceC2268981Dkj
    public final Fragment fragment() {
        InterfaceC1231300i2P interfaceC1231300i2PLIZ = C1231290i2O.LIZ(C2Scene.INTEREST_SQUARE, new ALambdaS1012S0100000_26(this, 4));
        this.LIZIZ = interfaceC1231300i2PLIZ;
        LifecycleOwnerKt.getLifecycleScope(interfaceC1231300i2PLIZ.getFragment()).launchWhenStarted(new AnonymousClass1(interfaceC1231300i2PLIZ, this, null));
        return interfaceC1231300i2PLIZ.getFragment();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.interest.tab.CommonInterestTab$fragment$1", f = "CommonInterestTab.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.interest.tab.CommonInterestTab$fragment$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1231300i2P $composer;
        public int label;
        public final /* synthetic */ CommonInterestTab this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC1231300i2P interfaceC1231300i2P, CommonInterestTab commonInterestTab, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$composer = interfaceC1231300i2P;
            this.this$0 = commonInterestTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$composer, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC1231300i2P interfaceC1231300i2P = this.$composer;
                C1231630i2w c1231630i2w = this.this$0.LIZ;
                interfaceC1231300i2P.M70(new C1229730hzs(new C1BCP((String) null, c1231630i2w.LIZ, c1231630i2w.LJI.getProcessId(), 9)), IDispatcher.EventType.NONE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonInterestTab(C1231630i2w param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        C1231580i2r<String> c1231580i2r = new C1231580i2r<>(20);
        Iterator<T> it = param.LJII.iterator();
        while (it.hasNext()) {
            c1231580i2r.LIZ(it.next());
        }
        this.LIZLLL = c1231580i2r;
    }
}
