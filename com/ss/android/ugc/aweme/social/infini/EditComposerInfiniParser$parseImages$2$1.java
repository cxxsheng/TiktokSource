package com.ss.android.ugc.aweme.social.infini;

import X.C432140GqH;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1", f = "EditComposerInfiniParser.kt", i = {0}, l = {101, 286}, m = "invokeSuspend", n = {"infiniComposer"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class EditComposerInfiniParser$parseImages$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ CanvasVideoData $canvasVideoData;
    public final /* synthetic */ CancellableContinuation<InfiniComposer> $continuation;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ boolean $isForPreview;
    public final /* synthetic */ boolean $isNote;
    public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $pathList;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C432140GqH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerInfiniParser$parseImages$2$1(C432140GqH c432140GqH, Intent intent, CancellableContinuation<? super InfiniComposer> cancellableContinuation, Ref.ObjectRef<ArrayList<String>> objectRef, Activity activity, boolean z, CanvasVideoData canvasVideoData, boolean z2, Continuation<? super EditComposerInfiniParser$parseImages$2$1> continuation) {
        super(2, continuation);
        this.this$0 = c432140GqH;
        this.$intent = intent;
        this.$continuation = cancellableContinuation;
        this.$pathList = objectRef;
        this.$activity = activity;
        this.$isNote = z;
        this.$canvasVideoData = canvasVideoData;
        this.$isForPreview = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerInfiniParser$parseImages$2$1(this.this$0, this.$intent, this.$continuation, this.$pathList, this.$activity, this.$isNote, this.$canvasVideoData, this.$isForPreview, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1$5", f = "EditComposerInfiniParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ CanvasVideoData $canvasVideoData;
        public final /* synthetic */ CancellableContinuation<InfiniComposer> $continuation;
        public final /* synthetic */ Ref.ObjectRef<InfiniComposer> $infiniComposer;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ boolean $isForPreview;
        public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $pathList;
        public int label;
        public final /* synthetic */ C432140GqH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Intent intent, Ref.ObjectRef<ArrayList<String>> objectRef, C432140GqH c432140GqH, boolean z, Activity activity, CanvasVideoData canvasVideoData, CancellableContinuation<? super InfiniComposer> cancellableContinuation, Ref.ObjectRef<InfiniComposer> objectRef2, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$pathList = objectRef;
            this.this$0 = c432140GqH;
            this.$isForPreview = z;
            this.$activity = activity;
            this.$canvasVideoData = canvasVideoData;
            this.$continuation = cancellableContinuation;
            this.$infiniComposer = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$intent, this.$pathList, this.this$0, this.$isForPreview, this.$activity, this.$canvasVideoData, this.$continuation, this.$infiniComposer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x017a  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x021b  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x021e  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0221  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0225  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instructions count: 659
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0193  */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v24, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67, types: [com.ss.android.ugc.aweme.services.composer.edit.EditorCanvasConfigCompat] */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93, types: [com.ss.android.ugc.aweme.services.composer.edit.EditorCanvasConfigCompat] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1$2", f = "EditComposerInfiniParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InfiniComposer>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ boolean $isNote;
        public int label;
        public final /* synthetic */ C432140GqH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C432140GqH c432140GqH, Activity activity, boolean z, Intent intent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c432140GqH;
            this.$activity = activity;
            this.$isNote = z;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$activity, this.$isNote, this.$intent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InfiniComposer> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:196:0x04a0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 1198
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.EditComposerInfiniParser$parseImages$2$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
