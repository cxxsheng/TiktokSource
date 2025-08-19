package com.bytedance.locallife.tempo2.view.css;

import X.InterfaceC838550WoE;
import android.graphics.Typeface;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.view.css.FontManager$loadTypeface$1", f = "FontManager.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {161, 82, 116}, m = "invokeSuspend", n = {"key$iv", "$this$withLock_u24default$iv$iv", "result$iv", "beforeLockTimestamp$iv", "key$iv", "$this$withLock_u24default$iv$iv", "result$iv"}, s = {"L$0", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2"})
/* loaded from: classes14.dex */
public final class FontManager$loadTypeface$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ File $fontFile;
    public final /* synthetic */ InterfaceC838550WoE $listener;
    public final /* synthetic */ LogMonitor $logMonitor;
    public final /* synthetic */ String $uri;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontManager$loadTypeface$1(String str, LogMonitor logMonitor, InterfaceC838550WoE interfaceC838550WoE, File file, Continuation<? super FontManager$loadTypeface$1> continuation) {
        super(2, continuation);
        this.$uri = str;
        this.$logMonitor = logMonitor;
        this.$listener = interfaceC838550WoE;
        this.$fontFile = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontManager$loadTypeface$1(this.$uri, this.$logMonitor, this.$listener, this.$fontFile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.tempo2.view.css.FontManager$loadTypeface$1$1", f = "FontManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.tempo2.view.css.FontManager$loadTypeface$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC838550WoE $listener;
        public final /* synthetic */ Typeface $typeface;
        public final /* synthetic */ String $uri;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Typeface typeface, InterfaceC838550WoE interfaceC838550WoE, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uri = str;
            this.$typeface = typeface;
            this.$listener = interfaceC838550WoE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$uri, this.$typeface, this.$listener, continuation);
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
                FontManager.LIZIZ.put(this.$uri, this.$typeface);
                this.$listener.LIZ(this.$typeface);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x01a7: INVOKE (r4 I:kotlinx.coroutines.sync.Mutex), (r6 I:java.lang.Object) INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:17236391), block:B:94:0x01a7 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.css.FontManager$loadTypeface$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
