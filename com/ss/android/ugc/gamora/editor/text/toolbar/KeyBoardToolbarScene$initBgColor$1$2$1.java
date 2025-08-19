package com.ss.android.ugc.gamora.editor.text.toolbar;

import X.C1023170cci;
import X.C2268221DjV;
import X.InterfaceC720000S5z;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1$2$1", f = "KeyBoardToolbarScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class KeyBoardToolbarScene$initBgColor$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1023170cci $bgData;
    public final /* synthetic */ boolean $forceShowImageBg;
    public int label;
    public final /* synthetic */ KeyBoardToolbarScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardToolbarScene$initBgColor$1$2$1(boolean z, KeyBoardToolbarScene keyBoardToolbarScene, C1023170cci c1023170cci, Continuation<? super KeyBoardToolbarScene$initBgColor$1$2$1> continuation) {
        super(2, continuation);
        this.$forceShowImageBg = z;
        this.this$0 = keyBoardToolbarScene;
        this.$bgData = c1023170cci;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KeyBoardToolbarScene$initBgColor$1$2$1(this.$forceShowImageBg, this.this$0, this.$bgData, continuation);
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
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1165b8));
            if (this.$forceShowImageBg) {
                this.this$0.LLJJIJIL().LJI(this.$bgData);
            }
            this.this$0.LLJLIL(this.$bgData);
            InterfaceC720000S5z interfaceC720000S5zLLJJJ = this.this$0.LLJJJ();
            C1023170cci c1023170cci = this.$bgData;
            interfaceC720000S5zLLJJJ.zV0(c1023170cci.LIZ, c1023170cci.LIZJ);
            BgChangeUtil bgChangeUtilLLJJIJIL = this.this$0.LLJJIJIL();
            BgChangeUtil bgChangeUtilLLJJIJIL2 = this.this$0.LLJJIJIL();
            C1023170cci c1023170cci2 = this.$bgData;
            int iLIZIZ = bgChangeUtilLLJJIJIL2.LIZIZ(c1023170cci2.LIZ, c1023170cci2.LIZJ);
            if (iLIZIZ >= 0) {
                if (iLIZIZ <= bgChangeUtilLLJJIJIL.LJII.size() - 1) {
                    bgChangeUtilLLJJIJIL.LIZLLL = iLIZIZ;
                }
            } else {
                bgChangeUtilLLJJIJIL.getClass();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
