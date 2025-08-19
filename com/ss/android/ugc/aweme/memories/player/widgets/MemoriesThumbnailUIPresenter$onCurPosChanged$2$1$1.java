package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C1386960m5T;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.widgets.MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1", f = "MemoriesThumbnailUIModule.kt", i = {}, l = {486}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LocalThemeVideoMemoryAweme $localThemeVideoMemoryAweme;
    public final /* synthetic */ View $themeVideoSegmentAdjustView;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C1386960m5T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1(LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme, View view, C1386960m5T c1386960m5T, Continuation<? super MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1> continuation) {
        super(2, continuation);
        this.$localThemeVideoMemoryAweme = localThemeVideoMemoryAweme;
        this.$themeVideoSegmentAdjustView = view;
        this.this$0 = c1386960m5T;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1(this.$localThemeVideoMemoryAweme, this.$themeVideoSegmentAdjustView, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view;
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
        C1386960m5T c1386960m5T;
        TextView textView;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c1386960m5T = (C1386960m5T) this.L$2;
                localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) this.L$1;
                view = (View) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IMemoriesThemeVideoService iMemoriesThemeVideoServiceThemeVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService();
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2 = this.$localThemeVideoMemoryAweme;
            if (localThemeVideoMemoryAweme2 == null) {
                this.$themeVideoSegmentAdjustView.setVisibility(8);
                return Unit.INSTANCE;
            }
            MemoriesThemeVideoServerInfo serverInfo = localThemeVideoMemoryAweme2.getServerInfo();
            view = this.$themeVideoSegmentAdjustView;
            localThemeVideoMemoryAweme = this.$localThemeVideoMemoryAweme;
            c1386960m5T = this.this$0;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1 memoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1 = new MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1(iMemoriesThemeVideoServiceThemeVideoService, serverInfo, null);
            this.L$0 = view;
            this.L$1 = localThemeVideoMemoryAweme;
            this.L$2 = c1386960m5T;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, memoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        view.setVisibility(0);
        MemoriesPlayerMob.LJIIL(localThemeVideoMemoryAweme, c1386960m5T.w, c1386960m5T.f3299m, localThemeVideoMemoryAweme.getMemoryInfo().getAssets().size(), null);
        Context context = c1386960m5T.f3299m;
        if (context != null && (textView = c1386960m5T.j) != null) {
            String string = context.getString(R.string.__res_0x7f1157b4, Integer.valueOf(iIntValue));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(string);
        }
        return Unit.INSTANCE;
    }
}
