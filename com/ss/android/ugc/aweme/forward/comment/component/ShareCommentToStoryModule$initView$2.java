package com.ss.android.ugc.aweme.forward.comment.component;

import X.AbstractC1049740dJZ;
import X.C1049760dJb;
import X.C1063160dfD;
import android.widget.LinearLayout;
import com.bytedance.dux.widget.DuxCheckBox;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.forward.comment.component.ShareCommentToStoryModule$initView$2", f = "ShareCommentToStoryModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class ShareCommentToStoryModule$initView$2 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ShareCommentToStoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommentToStoryModule$initView$2(ShareCommentToStoryModule shareCommentToStoryModule, Continuation<? super ShareCommentToStoryModule$initView$2> continuation) {
        super(2, continuation);
        this.this$0 = shareCommentToStoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareCommentToStoryModule$initView$2 shareCommentToStoryModule$initView$2 = new ShareCommentToStoryModule$initView$2(this.this$0, continuation);
        shareCommentToStoryModule$initView$2.L$0 = obj;
        return shareCommentToStoryModule$initView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                ShareCommentToStoryModule shareCommentToStoryModule = this.this$0;
                DuxCheckBox duxCheckBox = shareCommentToStoryModule.f;
                if (duxCheckBox != null) {
                    duxCheckBox.setChecked(false);
                }
                LinearLayout linearLayout = shareCommentToStoryModule.e;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
