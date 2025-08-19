package com.ss.android.ugc.aweme.tools.draftui.draftbox;

import android.content.Context;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.ButtonSubTitleBar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment$setSubTitle$1", f = "DraftBoxFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftBoxFragment$setSubTitle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $ctx;
    public final /* synthetic */ String $draftSize;
    public int label;
    public final /* synthetic */ DraftBoxFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftBoxFragment$setSubTitle$1(DraftBoxFragment draftBoxFragment, Context context, String str, Continuation<? super DraftBoxFragment$setSubTitle$1> continuation) {
        super(2, continuation);
        this.this$0 = draftBoxFragment;
        this.$ctx = context;
        this.$draftSize = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftBoxFragment$setSubTitle$1(this.this$0, this.$ctx, this.$draftSize, continuation);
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
            ButtonSubTitleBar buttonSubTitleBar = this.this$0.g;
            if (buttonSubTitleBar != null) {
                Context context = this.$ctx;
                String str = this.$draftSize;
                DmtTextView subTitleView = buttonSubTitleBar.getSubTitleView();
                if (subTitleView != null) {
                    subTitleView.setText(context.getString(R.string.__res_0x7f112651, str));
                }
                DmtTextView subTitleView2 = buttonSubTitleBar.getSubTitleView();
                if (subTitleView2 != null) {
                    subTitleView2.setVisibility(0);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
