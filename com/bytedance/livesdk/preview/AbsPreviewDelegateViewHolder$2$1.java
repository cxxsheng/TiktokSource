package com.bytedance.livesdk.preview;

import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public final /* synthetic */ class AbsPreviewDelegateViewHolder$2$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public AbsPreviewDelegateViewHolder$2$1(Object obj) {
        super(1, obj, AbsPreviewDelegateViewHolder.class, "judgeAllViewLoadedWhenAsync", "judgeAllViewLoadedWhenAsync(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) this.receiver;
        absPreviewDelegateViewHolder.getClass();
        if (num != null && num.intValue() == 0 && absPreviewDelegateViewHolder.LJIIIZ) {
            if (absPreviewDelegateViewHolder.LJIIIIZZ) {
                absPreviewDelegateViewHolder.LJIJJ();
            }
            Lazy<LivePreviewVHMonitor> lazy = LivePreviewVHMonitor.LIZJ;
            absPreviewDelegateViewHolder.LJIIL();
        }
    }
}
