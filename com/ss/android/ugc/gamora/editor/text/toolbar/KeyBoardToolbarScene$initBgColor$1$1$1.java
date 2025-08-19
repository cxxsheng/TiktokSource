package com.ss.android.ugc.gamora.editor.text.toolbar;

import X.C1023170cci;
import X.C2268221DjV;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1$1$1", f = "KeyBoardToolbarScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class KeyBoardToolbarScene$initBgColor$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $forceShowImageBg;
    public final /* synthetic */ Ref.ObjectRef<String> $showBgColor;
    public final /* synthetic */ Ref.ObjectRef<String> $showBgImageId;
    public int label;
    public final /* synthetic */ KeyBoardToolbarScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardToolbarScene$initBgColor$1$1$1(KeyBoardToolbarScene keyBoardToolbarScene, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, boolean z, Continuation<? super KeyBoardToolbarScene$initBgColor$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = keyBoardToolbarScene;
        this.$showBgColor = objectRef;
        this.$showBgImageId = objectRef2;
        this.$forceShowImageBg = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KeyBoardToolbarScene$initBgColor$1$1$1(this.this$0, this.$showBgColor, this.$showBgImageId, this.$forceShowImageBg, continuation);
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
            this.this$0.LLJJIJIL().LJFF(true);
            BgChangeUtil bgChangeUtilLLJJIJIL = this.this$0.LLJJIJIL();
            String str = this.$showBgColor.element;
            if (str == null) {
                str = "";
            }
            C1023170cci c1023170cciLIZ = bgChangeUtilLLJJIJIL.LIZ(str, this.$showBgImageId.element);
            if (this.$forceShowImageBg) {
                this.this$0.LLJJIJIL().LJI(c1023170cciLIZ);
            }
            this.this$0.LLJLIL(c1023170cciLIZ);
            this.this$0.LLJJL().Md1(c1023170cciLIZ.LIZ, c1023170cciLIZ.LIZIZ, c1023170cciLIZ.LIZJ);
            this.this$0.LLJJJ().zV0(c1023170cciLIZ.LIZ, c1023170cciLIZ.LIZJ);
            BgChangeUtil bgChangeUtilLLJJIJIL2 = this.this$0.LLJJIJIL();
            int iLIZIZ = this.this$0.LLJJIJIL().LIZIZ(c1023170cciLIZ.LIZ, c1023170cciLIZ.LIZJ);
            if (iLIZIZ >= 0) {
                if (iLIZIZ <= bgChangeUtilLLJJIJIL2.LJII.size() - 1) {
                    bgChangeUtilLLJJIJIL2.LIZLLL = iLIZIZ;
                }
            } else {
                bgChangeUtilLLJJIJIL2.getClass();
            }
            if (c1023170cciLIZ.LIZLLL) {
                CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1165b8));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
