package com.ss.android.ugc.aweme.following.ui;

import android.view.View;
import android.widget.TextView;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.following.ui.FollowRelationTabFragment$updateTitle$1$1", f = "FollowRelationTabFragment.kt", i = {}, l = {590}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class FollowRelationTabFragment$updateTitle$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DuxTabLayout.Tab $it;
    public int label;
    public final /* synthetic */ FollowRelationTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowRelationTabFragment$updateTitle$1$1(FollowRelationTabFragment followRelationTabFragment, DuxTabLayout.Tab tab, Continuation<? super FollowRelationTabFragment$updateTitle$1$1> continuation) {
        super(2, continuation);
        this.this$0 = followRelationTabFragment;
        this.$it = tab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FollowRelationTabFragment$updateTitle$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TextView textView;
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
            FollowRelationTabFragment followRelationTabFragment = this.this$0;
            this.label = 1;
            obj = followRelationTabFragment.zV(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        View customView = this.$it.getCustomView();
        if ((customView instanceof DmtTextView) && (textView = (TextView) customView) != null) {
            textView.setText(str);
        }
        View customView2 = this.$it.getCustomView();
        if ((customView2 instanceof DmtTextView) && customView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", 按钮");
            customView2.setContentDescription(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
