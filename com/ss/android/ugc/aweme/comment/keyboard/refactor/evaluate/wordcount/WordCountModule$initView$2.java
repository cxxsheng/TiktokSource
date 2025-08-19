package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount;

import X.AbstractC1049740dJZ;
import X.C1049730dJY;
import X.C1049760dJb;
import X.C1055130dSG;
import X.C1063160dfD;
import X.InterfaceC1049520dJD;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.wordcount.WordCountModule$initView$2", f = "WordCountModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class WordCountModule$initView$2 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ WordCountModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordCountModule$initView$2(WordCountModule wordCountModule, Continuation<? super WordCountModule$initView$2> continuation) {
        super(2, continuation);
        this.this$0 = wordCountModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WordCountModule$initView$2 wordCountModule$initView$2 = new WordCountModule$initView$2(this.this$0, continuation);
        wordCountModule$initView$2.L$0 = obj;
        return wordCountModule$initView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        C1055130dSG c1055130dSGYd;
        CommentInputParam commentInputParam;
        BravoInputConfig bravoInputConfig;
        WordCountConfig wordCountConfig;
        int style;
        int inputMaxWordCount;
        WordCountConfig wordCountConfig2;
        WordCountConfig wordCountConfig3;
        C1055130dSG c1055130dSGYd2;
        CommentInputParam commentInputParam2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            BravoInputConfig bravoInputConfig2 = null;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            boolean zIsAlwaysShow = false;
            if (obj2 instanceof C1049730dJY) {
                WordCountModule wordCountModule = this.this$0;
                boolean z = c1063160dfD.LIZ instanceof C1049730dJY;
                InterfaceC1049520dJD interfaceC1049520dJD = wordCountModule.e.B;
                if (interfaceC1049520dJD != null && (c1055130dSGYd2 = interfaceC1049520dJD.yd()) != null && (commentInputParam2 = c1055130dSGYd2.h) != null) {
                    bravoInputConfig2 = commentInputParam2.LJIIJ;
                }
                CommentWordCountView commentWordCountView = wordCountModule.f8985m;
                if (commentWordCountView != null) {
                    if (bravoInputConfig2 != null && (wordCountConfig3 = bravoInputConfig2.getWordCountConfig()) != null) {
                        style = wordCountConfig3.getStyle();
                    } else {
                        style = 0;
                    }
                    commentWordCountView.setStyle(style);
                    InputFunctionConfig inputFunctionConfig = wordCountModule.e.A;
                    if (inputFunctionConfig != null) {
                        inputMaxWordCount = inputFunctionConfig.getInputMaxWordCount();
                    } else {
                        inputMaxWordCount = 100;
                    }
                    commentWordCountView.setCountLimit(inputMaxWordCount);
                    if (bravoInputConfig2 != null && (wordCountConfig2 = bravoInputConfig2.getWordCountConfig()) != null) {
                        zIsAlwaysShow = wordCountConfig2.isAlwaysShow();
                    }
                    commentWordCountView.setAlwaysShow(zIsAlwaysShow);
                    commentWordCountView.LIZ(wordCountModule.n);
                }
            } else if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                WordCountModule wordCountModule2 = this.this$0;
                InterfaceC1049520dJD interfaceC1049520dJD2 = wordCountModule2.e.B;
                if (interfaceC1049520dJD2 != null && (c1055130dSGYd = interfaceC1049520dJD2.yd()) != null && (commentInputParam = c1055130dSGYd.h) != null && (bravoInputConfig = commentInputParam.LJIIJ) != null && (wordCountConfig = bravoInputConfig.getWordCountConfig()) != null && !wordCountConfig.getEnable()) {
                    CommentWordCountView commentWordCountView2 = wordCountModule2.f8985m;
                    if (commentWordCountView2 != null) {
                        commentWordCountView2.setVisibility(8);
                    }
                } else {
                    CommentWordCountView commentWordCountView3 = wordCountModule2.f8985m;
                    if (commentWordCountView3 != null) {
                        commentWordCountView3.setVisibility(0);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
