package com.bytedance.ies.ugc.aweme.classroom.note;

import X.InterfaceC844030Wx4;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$2", f = "NoteEditImageListPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NoteEditImageListPresenter$initComponent$3$2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NoteEditImageListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteEditImageListPresenter$initComponent$3$2(NoteEditImageListPresenter noteEditImageListPresenter, Continuation<? super NoteEditImageListPresenter$initComponent$3$2> continuation) {
        super(2, continuation);
        this.this$0 = noteEditImageListPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoteEditImageListPresenter$initComponent$3$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$2$1", f = "NoteEditImageListPresenter.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super Bitmap>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ NoteEditImageListPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NoteEditImageListPresenter noteEditImageListPresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = noteEditImageListPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Bitmap> producerScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                ProducerScope producerScope = (ProducerScope) this.L$0;
                InterfaceC844030Wx4 interfaceC844030Wx4 = (InterfaceC844030Wx4) this.this$0.p.getValue();
                if (interfaceC844030Wx4 != null) {
                    interfaceC844030Wx4.LIZIZ(QPresenterKt.getContext(this.this$0), new ALambdaS892S0100000_8(producerScope, (ProducerScope<? super Bitmap>) 97));
                }
                ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(producerScope, (ProducerScope<? super Bitmap>) 74);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, aLambdaS835S0100000_4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$2$2", f = "NoteEditImageListPresenter.kt", i = {0}, l = {98}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Bitmap, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ NoteEditImageListPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NoteEditImageListPresenter noteEditImageListPresenter, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = noteEditImageListPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Bitmap bitmap, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(bitmap, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #0 {all -> 0x0077, blocks: (B:12:0x0034, B:13:0x0037, B:15:0x003b, B:18:0x0041, B:20:0x0063, B:23:0x0069), top: B:31:0x0034 }] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #0 {all -> 0x0077, blocks: (B:12:0x0034, B:13:0x0037, B:15:0x003b, B:18:0x0041, B:20:0x0063, B:23:0x0069), top: B:31:0x0034 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r0 = 1
                if (r1 == 0) goto L18
                if (r1 != r0) goto L10
                java.lang.Object r3 = r5.L$0
                android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
                goto L34
            L10:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L18:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r3 = r5.L$0
                android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
                r5.L$0 = r3     // Catch: java.lang.Throwable -> L79
                r5.label = r0     // Catch: java.lang.Throwable -> L79
                kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L79
                com.bytedance.ies.ugc.aweme.classroom.note.NoteImageSaveHelper$saveBitmap$2 r1 = new com.bytedance.ies.ugc.aweme.classroom.note.NoteImageSaveHelper$saveBitmap$2     // Catch: java.lang.Throwable -> L79
                r0 = 0
                r1.<init>(r3, r0)     // Catch: java.lang.Throwable -> L79
                java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)     // Catch: java.lang.Throwable -> L79
                if (r6 != r4) goto L37
                return r4
            L34:
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L77
            L37:
                java.io.File r6 = (java.io.File) r6     // Catch: java.lang.Throwable -> L77
                if (r6 != 0) goto L41
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L77
                r3.recycle()
                return r0
            L41:
                com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter r0 = r5.this$0     // Catch: java.lang.Throwable -> L77
                X.0M03 r0 = r0.y0()     // Catch: java.lang.Throwable -> L77
                X.0X7q r2 = r0.getData()     // Catch: java.lang.Throwable -> L77
                com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewItem r1 = new com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewItem     // Catch: java.lang.Throwable -> L77
                com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter r0 = r5.this$0     // Catch: java.lang.Throwable -> L77
                X.0WwY r0 = r0.o0()     // Catch: java.lang.Throwable -> L77
                java.util.HashMap r0 = r0.Zk1()     // Catch: java.lang.Throwable -> L77
                r1.<init>(r6, r0)     // Catch: java.lang.Throwable -> L77
                r2.add(r1)     // Catch: java.lang.Throwable -> L77
                com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter r2 = r5.this$0     // Catch: java.lang.Throwable -> L77
                androidx.recyclerview.widget.RecyclerView r1 = r2.r     // Catch: java.lang.Throwable -> L77
                if (r1 != 0) goto L69
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L77
                r3.recycle()
                return r0
            L69:
                X.0FBX r0 = new X.0FBX     // Catch: java.lang.Throwable -> L77
                r0.<init>()     // Catch: java.lang.Throwable -> L77
                t.TimonTransmit.android_view_View_post(r1, r0)     // Catch: java.lang.Throwable -> L77
                r3.recycle()
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L77:
                r0 = move-exception
                goto L7a
            L79:
                r0 = move-exception
            L7a:
                r3.recycle()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$2.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.y0().getData().size() >= 9) {
                DuxToast.showText(QPresenterKt.getContext(this.this$0), "最多插入9张图片");
                return Unit.INSTANCE;
            }
            FlowKt.launchIn(FlowKt.onEach(FlowKt.callbackFlow(new AnonymousClass1(this.this$0, null)), new AnonymousClass2(this.this$0, null)), LifecycleOwnerKt.getLifecycleScope(this.this$0.c0()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
