package com.ss.android.ugc.aweme.longervideo.landscape.split.fragment;

import X.C1977407i5;
import X.C2319108w6;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.fragment.CoCreatorPanelFragment$setData$1", f = "CoCreatorPanelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoCreatorPanelFragment$setData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ FragmentActivity $fragmentActivity;
    public final /* synthetic */ String $fromPage;
    public int label;
    public final /* synthetic */ C2319108w6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorPanelFragment$setData$1(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, C2319108w6 c2319108w6, Continuation<? super CoCreatorPanelFragment$setData$1> continuation) {
        super(2, continuation);
        this.$fragmentActivity = fragmentActivity;
        this.$aweme = aweme;
        this.$eventType = str;
        this.$fromPage = str2;
        this.this$0 = c2319108w6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoCreatorPanelFragment$setData$1(this.$fragmentActivity, this.$aweme, this.$eventType, this.$fromPage, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TextView textView;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DuxBasicPanel duxBasicPanelLIZJ = CoCreatorPanel.Companion.LIZJ(this.$fragmentActivity, this.$aweme, this.$eventType, this.$fromPage, true, MapsKt__MapsJVMKt.mapOf(new Pair("is_landscape_status", ProfileManager.VERSION)), 48);
            if (duxBasicPanelLIZJ != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.this$0.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.container, duxBasicPanelLIZJ);
                Boxing.boxInt(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
            }
            C1977407i5.LIZ(this.$aweme, "click_name", "", MapsKt__MapsJVMKt.mapOf(new Pair("is_landscape_status", ProfileManager.VERSION)));
            View view = this.this$0.getView();
            if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12q_res_0x7f0ab645)) != null) {
                int iLIZLLL = CoCreatorUtils.LIZLLL(this.$aweme);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iLIZLLL);
                sb.append("人共同创作");
                textView.setText(StringBuilderCache.release(sb));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
