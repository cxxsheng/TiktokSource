package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C08VK;
import X.C0MYI;
import X.C1707880uR5;
import X.C1717290ugG;
import X.C2171008Vt;
import X.InterfaceC2170908Vs;
import android.view.View;
import android.view.ViewStub;
import com.bytedance.im.core.model.Message;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class BasicReadSendStatusUI implements C0MYI {
    public final C08VK a;
    public final C2171008Vt b;
    public final Lazy c;
    public View d;
    public boolean e;
    public InterfaceC2170908Vs f;
    public Disposable g;
    public Boolean h;

    public abstract void LIZJ(Message message, C1717290ugG c1717290ugG);

    public abstract void LJFF(View view);

    public void LJ() {
        View view = this.d;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
    }

    @Override // X.C0MYI
    public final void detach() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        LJ();
    }

    public final void LIZIZ(Function0<Unit> block) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(block, "block");
        if (!this.e) {
            ViewStub viewStub = (ViewStub) this.c.getValue();
            if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                LJFF(viewInflate);
                boolean zIsWallpaperFinalSet = this.a.isWallpaperFinalSet();
                if (!Intrinsics.areEqual(this.h, Boolean.valueOf(zIsWallpaperFinalSet))) {
                    this.h = Boolean.valueOf(zIsWallpaperFinalSet);
                }
                this.e = true;
            } else {
                viewInflate = null;
            }
            this.d = viewInflate;
        }
        if (this.e) {
            block.invoke();
        }
    }

    public BasicReadSendStatusUI(C08VK sendStatusInitializer, C2171008Vt context) {
        Intrinsics.checkNotNullParameter(sendStatusInitializer, "sendStatusInitializer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = sendStatusInitializer;
        this.b = context;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 322));
    }

    public void LIZLLL(Message msg, InterfaceC2170908Vs controller) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(controller, "controller");
        View view = this.d;
        if (view != null) {
            C1707880uR5.LJFF(view);
        }
    }

    @Override // X.C0MYI
    public void LIZ(Message msg, InterfaceC2170908Vs controller) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (!Intrinsics.areEqual(this.f, controller) && this.g != null) {
            LJ();
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.g = null;
        }
        this.f = controller;
        Disposable disposable2 = this.g;
        if (disposable2 == null || disposable2.isDisposed()) {
            this.g = controller.LJIIIIZZ(new ALambdaS477S0200000_4(this, msg, 39));
        }
        if (this.e) {
            boolean zIsWallpaperFinalSet = this.a.isWallpaperFinalSet();
            if (!Intrinsics.areEqual(this.h, Boolean.valueOf(zIsWallpaperFinalSet))) {
                this.h = Boolean.valueOf(zIsWallpaperFinalSet);
            }
        }
        LIZLLL(msg, controller);
    }
}
