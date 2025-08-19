package com.ss.android.ugc.aweme.album.api.impl;

import X.C1879630yu6;
import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl$startGoNext$10", f = "InfiniChosenResultImpl.kt", i = {}, l = {466}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InfiniChosenResultImpl$startGoNext$10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $data;
    public final /* synthetic */ boolean $isNotePath;
    public final /* synthetic */ ArrayList<LivePhotoMode> $livePhotoState;
    public final /* synthetic */ Ref.ObjectRef<List<C1879630yu6>> $packMedias;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public final /* synthetic */ ArrayList<C1879630yu6> $sortedTarotModelList;
    public final /* synthetic */ Function0<Unit> $success;
    public final /* synthetic */ List<C1879630yu6> $tarotModels;
    public int label;
    public final /* synthetic */ InfiniChosenResultImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniChosenResultImpl$startGoNext$10(InfiniChosenResultImpl infiniChosenResultImpl, Ref.ObjectRef<List<C1879630yu6>> objectRef, boolean z, Intent intent, ShortVideoContext shortVideoContext, ArrayList<LivePhotoMode> arrayList, ArrayList<C1879630yu6> arrayList2, List<? extends C1879630yu6> list, Function0<Unit> function0, Continuation<? super InfiniChosenResultImpl$startGoNext$10> continuation) {
        super(2, continuation);
        this.this$0 = infiniChosenResultImpl;
        this.$packMedias = objectRef;
        this.$isNotePath = z;
        this.$data = intent;
        this.$shortVideoContext = shortVideoContext;
        this.$livePhotoState = arrayList;
        this.$sortedTarotModelList = arrayList2;
        this.$tarotModels = list;
        this.$success = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniChosenResultImpl$startGoNext$10(this.this$0, this.$packMedias, this.$isNotePath, this.$data, this.$shortVideoContext, this.$livePhotoState, this.$sortedTarotModelList, this.$tarotModels, this.$success, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0273 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0256 A[EDGE_INSN: B:97:0x0256->B:77:0x0256 BREAK  A[LOOP:2: B:52:0x01d0->B:100:0x01d0], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl$startGoNext$10.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
