package com.ss.android.ugc.aweme.account.preload;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.preload.Preloader", f = "Preloader.kt", i = {}, l = {71, 74}, m = TrackLoadSettingsAtom.TYPE, n = {}, s = {})
/* loaded from: classes54.dex */
public final class Preloader$load$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ Preloader<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Preloader$load$1(Preloader<T> preloader, Continuation<? super Preloader$load$1> continuation) {
        super(continuation);
        this.this$0 = preloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
