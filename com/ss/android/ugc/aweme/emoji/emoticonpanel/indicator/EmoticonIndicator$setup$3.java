package com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator;

import X.C1844710xzm;
import X.C960920b0J;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.BgColorParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator.EmoticonIndicator$setup$3", f = "EmoticonIndicator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonIndicator$setup$3 extends SuspendLambda implements Function2<C960920b0J, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmoticonIndicator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonIndicator$setup$3(EmoticonIndicator emoticonIndicator, Continuation<? super EmoticonIndicator$setup$3> continuation) {
        super(2, continuation);
        this.this$0 = emoticonIndicator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonIndicator$setup$3 emoticonIndicator$setup$3 = new EmoticonIndicator$setup$3(this.this$0, continuation);
        emoticonIndicator$setup$3.L$0 = obj;
        return emoticonIndicator$setup$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C960920b0J c960920b0J, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c960920b0J, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C960920b0J c960920b0J = (C960920b0J) this.L$0;
            if (c960920b0J.LIZ) {
                this.this$0.LJFF.setBackgroundColor(0);
            } else if (this.this$0.LIZIZ.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                IIMInternalService.Companion.getClass();
                if (C1844710xzm.LIZ().getExperimentService().LLIIII()) {
                    BgColorParams bgColorParams = this.this$0.LIZIZ.customBgColor;
                    if (bgColorParams == null || !bgColorParams.getDisableModifyIndicatorDarkColor()) {
                        this.this$0.LJFF.setBackgroundColor(C1844710xzm.LIZ().getExperimentService().LLFZ());
                    }
                } else {
                    this.this$0.LJFF.setBackgroundResource(R.color.BGPrimary);
                }
            }
            EmoticonIndicator emoticonIndicator = this.this$0;
            boolean z = c960920b0J.LIZ;
            RemoteImageView remoteImageView = emoticonIndicator.LJII;
            if (remoteImageView != null) {
                if (z) {
                    remoteImageView.setPadding(remoteImageView.getPaddingLeft(), UnitUtils.dp2px(8.0d), remoteImageView.getPaddingRight(), UnitUtils.dp2px(8.0d));
                } else {
                    remoteImageView.setPadding(remoteImageView.getPaddingLeft(), UnitUtils.dp2px(5.0d), remoteImageView.getPaddingRight(), UnitUtils.dp2px(11.0d));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
