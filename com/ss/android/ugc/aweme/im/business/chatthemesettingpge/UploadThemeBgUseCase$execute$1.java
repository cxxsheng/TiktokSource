package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UploadThemeBgUseCase", f = "ChatThemeDataUseCase.kt", i = {}, l = {394}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UploadThemeBgUseCase$execute$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UploadThemeBgUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThemeBgUseCase$execute$1(UploadThemeBgUseCase uploadThemeBgUseCase, Continuation<? super UploadThemeBgUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = uploadThemeBgUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
