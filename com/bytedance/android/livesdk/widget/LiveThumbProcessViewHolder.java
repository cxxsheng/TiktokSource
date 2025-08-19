package com.bytedance.android.livesdk.widget;

import X.C1718006hL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1715406gv;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layout.IViewPool;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveThumbProcessViewHolder {
    public final ViewGroup LIZ;
    public final IProgressCastService LIZIZ;
    public final DataCenter LIZJ;
    public View LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final CompositeDisposable LJIIJ;
    public Animator LJIIJJI;
    public Animator LJIIL;
    public String LJIILIIL;
    public final InterfaceC1715406gv LJIILJJIL;

    public final PlayerSeekBar LIZIZ() {
        return (PlayerSeekBar) this.LJIIIZ.getValue();
    }

    public final TextView LIZJ() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView LIZLLL() {
        Object value = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView LJ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final boolean LJFF() {
        IProgressCastService iProgressCastService = this.LIZIZ;
        if (iProgressCastService == null || !iProgressCastService.isByteMatchCasting(this.LIZJ)) {
            return false;
        }
        return true;
    }

    public final void LIZ(Disposable disposable) {
        this.LJIIJ.add(disposable);
    }

    public final <T extends View> T LJII(int i) {
        View view = this.LIZLLL;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
    }

    public final View LJI(int i, Context context) throws Throwable {
        if (context instanceof AppCompatActivity) {
            return IViewPool.CC.inflate$default(ViewPools.obtainViewPool((AppCompatActivity) context), i, null, false, 6, null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this.LIZ, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public LiveThumbProcessViewHolder(Context context, C1718006hL mVSProgressContext, ViewGroup parent, IProgressCastService iProgressCastService, int i, DataCenter dataCenter) throws Throwable {
        InterfaceC1715406gv progressCastStreamShiftService;
        View viewLJI;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        Observable<Long> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mVSProgressContext, "mVSProgressContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
        this.LIZIZ = iProgressCastService;
        this.LIZJ = dataCenter;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 447));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 451));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 450));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 452));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(this, 449));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 448));
        this.LJIIJ = new CompositeDisposable();
        this.LJIILIIL = "null";
        View view = null;
        if (iProgressCastService != null) {
            progressCastStreamShiftService = iProgressCastService.getProgressCastStreamShiftService();
        } else {
            progressCastStreamShiftService = null;
        }
        this.LJIILJJIL = progressCastStreamShiftService;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    viewLJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3f29, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewLJI, "inflate(...)");
                } else {
                    viewLJI = LJI(R.layout.__res_0x7f0d3f2a, context);
                }
            } else {
                viewLJI = LJI(R.layout.__res_0x7f0d3f3c, context);
            }
        } else {
            viewLJI = LJI(R.layout.__res_0x7f0d3f29, context);
        }
        this.LIZLLL = viewLJI;
        if (viewLJI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewLJI = null;
        }
        parent.addView(viewLJI, 0);
        PlayerSeekBar playerSeekBarLIZIZ = LIZIZ();
        if (playerSeekBarLIZIZ != null) {
            playerSeekBarLIZIZ.setThumbShow(false);
            playerSeekBarLIZIZ.setTouchAble(false);
        }
        Disposable disposableSubscribe3 = mVSProgressContext.al1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, mVSProgressContext, 143), 624));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LIZ(disposableSubscribe3);
        LIZ(DataContextExtensionKt.LIZ(mVSProgressContext.pl1(), new ALambdaS887S0100000_3(this, 949)));
        Disposable disposableSubscribe4 = mVSProgressContext.pl1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 950), 624));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
        LIZ(disposableSubscribe4);
        LIZ(DataContextExtensionKt.LIZ(mVSProgressContext.ol1(), new ALambdaS476S0200000_3(this, mVSProgressContext, 144)));
        if (progressCastStreamShiftService != null) {
            InterfaceC1162204Zt<Long> interfaceC1162204ZtLIZ = progressCastStreamShiftService.LIZ();
            if (interfaceC1162204ZtLIZ != null && (observableOnValueChanged2 = interfaceC1162204ZtLIZ.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 951), 624))) != null) {
                LIZ(disposableSubscribe2);
            }
            InterfaceC1162204Zt<Long> interfaceC1162204ZtE = progressCastStreamShiftService.E();
            if (interfaceC1162204ZtE != null && (observableOnValueChanged = interfaceC1162204ZtE.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 952), 624))) != null) {
                LIZ(disposableSubscribe);
            }
        }
        View view2 = this.LIZLLL;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view2;
        }
        UtilityKotlinExtentionsKt.LJIJI(view);
    }
}
