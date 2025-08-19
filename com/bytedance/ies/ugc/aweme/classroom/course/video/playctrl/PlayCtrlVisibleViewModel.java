package com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl;

import X.C842360WuN;
import android.os.Handler;
import android.os.Message;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;

/* loaded from: classes14.dex */
public final class PlayCtrlVisibleViewModel extends BaseStateViewModel<C842360WuN> {
    public boolean c = true;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 116));
    public boolean e;

    @Override // com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel
    public final C842360WuN gl1() {
        return new C842360WuN(false, false, false);
    }

    public final void ll1() {
        kl1();
        rl1();
    }

    public final void kl1() {
        QmiHandler.removeMessages2((Handler) this.d.getValue(), -1818);
    }

    public final boolean ml1() {
        return hl1().LIZ;
    }

    public final void nl1() {
        il1(new ALambdaS904S0100000_20(this, 55));
    }

    public final void ol1() {
        il1(new ALambdaS904S0100000_20(this, 56));
    }

    public final void sl1() {
        il1(new ALambdaS904S0100000_20(this, 57));
    }

    public final void pl1() {
        if (ml1()) {
            il1(AFLambdaS378S0000000_20.get$arr$(42));
        } else {
            il1(new ALambdaS904S0100000_20(this, 58));
        }
    }

    public final void tl1() {
        if (ml1()) {
            il1(AFLambdaS378S0000000_20.get$arr$(43));
        }
    }

    public final void rl1() {
        kl1();
        if (this.c) {
            Message messageObtain = Message.obtain((Handler) this.d.getValue());
            messageObtain.what = -1818;
            ((Handler) this.d.getValue()).sendMessageDelayed(messageObtain, PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void ql1(boolean z) {
        this.c = z;
        if (z && hl1().LIZIZ) {
            rl1();
        } else {
            kl1();
        }
    }

    public final void jl1(boolean z) {
        if (z) {
            if (hl1().LIZIZ) {
                this.e = true;
                il1(AFLambdaS378S0000000_20.get$arr$(40));
                kl1();
                return;
            }
            return;
        }
        if (this.e) {
            il1(AFLambdaS378S0000000_20.get$arr$(41));
            this.e = false;
        }
        rl1();
    }
}
