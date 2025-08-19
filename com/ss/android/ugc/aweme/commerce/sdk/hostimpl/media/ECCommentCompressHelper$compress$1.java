package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import X.C530930KlE;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper$compress$1", f = "ECCommentCompressHelper.kt", i = {0, 0, 1, 1}, l = {140, 158, 166}, m = "invokeSuspend", n = {"$this$launch", "imageInfos", "imageCompressResult", "videoInfos"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes45.dex */
public final class ECCommentCompressHelper$compress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Pair<? extends ArrayList<C530930KlE>, ? extends ArrayList<String>>, Unit> $callback;
    public final /* synthetic */ String $dstDir;
    public final /* synthetic */ Fragment $fragment;
    public final /* synthetic */ ArrayList<String> $images;
    public final /* synthetic */ ArrayList<String> $videos;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECCommentCompressHelper$compress$1(ArrayList<String> arrayList, ArrayList<String> arrayList2, String str, Fragment fragment, Function1<? super Pair<? extends ArrayList<C530930KlE>, ? extends ArrayList<String>>, Unit> function1, Continuation<? super ECCommentCompressHelper$compress$1> continuation) {
        super(2, continuation);
        this.$images = arrayList;
        this.$videos = arrayList2;
        this.$dstDir = str;
        this.$fragment = fragment;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ECCommentCompressHelper$compress$1 eCCommentCompressHelper$compress$1 = new ECCommentCompressHelper$compress$1(this.$images, this.$videos, this.$dstDir, this.$fragment, this.$callback, continuation);
        eCCommentCompressHelper$compress$1.L$0 = obj;
        return eCCommentCompressHelper$compress$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper$compress$1$5", f = "ECCommentCompressHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper$compress$1$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Pair<? extends ArrayList<C530930KlE>, ? extends ArrayList<String>>, Unit> $callback;
        public final /* synthetic */ ArrayList<C530930KlE> $imageCompressResult;
        public final /* synthetic */ ArrayList<String> $videoPaths;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function1<? super Pair<? extends ArrayList<C530930KlE>, ? extends ArrayList<String>>, Unit> function1, ArrayList<C530930KlE> arrayList, ArrayList<String> arrayList2, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$imageCompressResult = arrayList;
            this.$videoPaths = arrayList2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$callback, this.$imageCompressResult, this.$videoPaths, continuation);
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
                this.$callback.invoke(new Pair<>(this.$imageCompressResult, this.$videoPaths));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0156 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper$compress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
