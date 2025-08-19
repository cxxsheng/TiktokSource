package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic;

import X.C0RK7;
import X.C1112660ex3;
import X.C1395270mIs;
import X.C765450Ttc;
import X.InterfaceC757740ThB;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS10S0600000_18;
import kotlin.jvm.internal.ALambdaS34S1101000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter$startHandleTemplate$1", f = "SingleLogicPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SingleLogicPresenter$startHandleTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ InterfaceC757740ThB $callBack;
    public final /* synthetic */ SingleCutSameLogicParams $cutSameLogicParams;
    public int label;
    public final /* synthetic */ SingleLogicPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLogicPresenter$startHandleTemplate$1(SingleLogicPresenter singleLogicPresenter, Activity activity, SingleCutSameLogicParams singleCutSameLogicParams, InterfaceC757740ThB interfaceC757740ThB, Continuation<? super SingleLogicPresenter$startHandleTemplate$1> continuation) {
        super(2, continuation);
        this.this$0 = singleLogicPresenter;
        this.$activity = activity;
        this.$cutSameLogicParams = singleCutSameLogicParams;
        this.$callBack = interfaceC757740ThB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleLogicPresenter$startHandleTemplate$1(this.this$0, this.$activity, this.$cutSameLogicParams, this.$callBack, continuation);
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
            SingleLogicPresenter singleLogicPresenter = this.this$0;
            if (singleLogicPresenter.h) {
                return Unit.INSTANCE;
            }
            singleLogicPresenter.g = 1001;
            Activity activity = this.$activity;
            SingleCutSameLogicParams singleCutSameLogicParams = this.$cutSameLogicParams;
            boolean z = singleCutSameLogicParams.f;
            String str = singleCutSameLogicParams.b;
            Intrinsics.checkNotNull(str);
            final SingleCutSameLogicParams singleCutSameLogicParams2 = this.$cutSameLogicParams;
            String str2 = singleCutSameLogicParams2.c;
            final InterfaceC757740ThB interfaceC757740ThB = this.$callBack;
            final SingleLogicPresenter singleLogicPresenter2 = this.this$0;
            final Activity activity2 = this.$activity;
            C765450Ttc.LIZIZ(activity, z, str, str2, new C1112660ex3() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter$startHandleTemplate$1.1
                @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                public final void onProgress(final float f, String str3) {
                    final SingleLogicPresenter singleLogicPresenter3 = singleLogicPresenter2;
                    final InterfaceC757740ThB interfaceC757740ThB2 = interfaceC757740ThB;
                    C1395270mIs.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter$startHandleTemplate$1$1$onProgress$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            SingleLogicPresenter singleLogicPresenter4 = singleLogicPresenter3;
                            int i = (int) (singleLogicPresenter4.j * f);
                            singleLogicPresenter4.i = i;
                            InterfaceC757740ThB interfaceC757740ThB3 = interfaceC757740ThB2;
                            if (interfaceC757740ThB3 != null) {
                                interfaceC757740ThB3.onProgress(i);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }

                @Override // X.C1112660ex3
                public final void LIZLLL(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
                    ToolsLogUtil.i(C0RK7.LIZIZ, "SingleLogicPresenter", "downloadTemplate onSuccess");
                    InterfaceC757740ThB interfaceC757740ThB2 = interfaceC757740ThB;
                    if (interfaceC757740ThB2 != null) {
                        interfaceC757740ThB2.LIZIZ(arrayList2);
                    }
                }

                @Override // X.C1112660ex3
                public final void LIZJ(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
                    ToolsLogUtil.i(C0RK7.LIZIZ, "SingleLogicPresenter", "downloadTemplate onPreSuccess");
                    SingleLogicPresenter singleLogicPresenter3 = singleLogicPresenter2;
                    singleLogicPresenter3.d = this.LIZ;
                    singleLogicPresenter3.e = this.LIZLLL;
                    C1395270mIs.LIZLLL(0L, new ALambdaS10S0600000_18(singleLogicPresenter3, (SingleLogicPresenter) singleCutSameLogicParams2, (SingleCutSameLogicParams) activity2, (Activity) arrayList, (ArrayList<MediaItem>) arrayList2, (ArrayList<TextItem>) interfaceC757740ThB, (InterfaceC757740ThB) 1));
                }

                @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                public final void onError(int i, String str3) {
                    C0RK7 c0rk7 = C0RK7.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadTemplate onError ");
                    sb.append(i);
                    sb.append(", ");
                    sb.append(str3);
                    ToolsLogUtil.e(c0rk7, "SingleLogicPresenter", StringBuilderCache.release(sb));
                    C1395270mIs.LIZLLL(0L, new ALambdaS34S1101000_18(interfaceC757740ThB, i, str3, 2));
                }
            }, null, 3);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
