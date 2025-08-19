package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import X.AbstractC843600WwN;
import X.C843460Ww9;
import X.C843480WwB;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VideoTipsViewModel extends BaseStateViewModel<VideoTipsState> implements WeakHandler.IHandler {
    public final VideoTipsState c = new VideoTipsState(null, false);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 125));
    public final boolean e = true;

    @Override // com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel
    public final VideoTipsState gl1() {
        return this.c;
    }

    public final void jl1() {
        if (hl1().isShowingTip()) {
            il1(AFLambdaS378S0000000_20.get$arr$(44));
        }
        QmiHandler.removeMessages2((Handler) this.d.getValue(), 0);
    }

    public final void kl1(TipType... types) {
        TipType tipType;
        Intrinsics.checkNotNullParameter(types, "types");
        C843460Ww9 showTip = hl1().getShowTip();
        if (showTip != null && (tipType = showTip.LIZIZ) != null && ArraysKt___ArraysKt.contains(types, tipType)) {
            jl1();
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        C843460Ww9 c843460Ww9 = null;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 0) {
            VideoTipsState videoTipsStateHl1 = hl1();
            C843460Ww9 showTip = videoTipsStateHl1.getShowTip();
            if (showTip != null) {
                c843460Ww9 = showTip.LJI;
            }
            if (videoTipsStateHl1.isShowingTip() && c843460Ww9 != null) {
                C843480WwB conflictStrategy = new AbstractC843600WwN() { // from class: X.0WwB
                    @Override // X.AbstractC843600WwN
                    public final boolean LIZ(C843460Ww9 currentTip, C843460Ww9 newTip) {
                        Intrinsics.checkNotNullParameter(currentTip, "currentTip");
                        Intrinsics.checkNotNullParameter(newTip, "newTip");
                        return true;
                    }
                };
                CharSequence text = c843460Ww9.LIZ;
                TipType type = c843460Ww9.LIZIZ;
                int i = c843460Ww9.LIZLLL;
                int i2 = c843460Ww9.LJ;
                Long l = c843460Ww9.LJFF;
                C843460Ww9 c843460Ww92 = c843460Ww9.LJI;
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(conflictStrategy, "conflictStrategy");
                ll1(new C843460Ww9(text, type, conflictStrategy, i, i2, l, c843460Ww92));
                return;
            }
            jl1();
        }
    }

    public final void ll1(C843460Ww9 newTip) {
        Intrinsics.checkNotNullParameter(newTip, "newTip");
        if (!this.e) {
            return;
        }
        VideoTipsState videoTipsStateHl1 = hl1();
        if (!videoTipsStateHl1.isShowingTip() || videoTipsStateHl1.getShowTip() == null || newTip.LIZJ.LIZ(videoTipsStateHl1.getShowTip(), newTip)) {
            il1(new ALambdaS904S0100000_20(newTip, 61));
            QmiHandler.removeMessages2((Handler) this.d.getValue(), 0);
            if (newTip.LJFF != null) {
                ((Handler) this.d.getValue()).sendEmptyMessageDelayed(0, newTip.LJFF.longValue());
            }
        }
    }

    public final void ml1(CharSequence text, TipType type, Long l, AbstractC843600WwN conflictStrategy, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(conflictStrategy, "conflictStrategy");
        ll1(new C843460Ww9(text, type, conflictStrategy, i, i2, l, null));
    }
}
