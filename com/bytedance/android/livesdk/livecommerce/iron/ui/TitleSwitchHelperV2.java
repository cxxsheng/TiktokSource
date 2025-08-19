package com.bytedance.android.livesdk.livecommerce.iron.ui;

import X.C192175100c;
import X.C1GMA;
import X.C2347041GnL;
import X.C321390Cc2;
import X.C621700OJx;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.ec.model.live.ECElementCountDown;
import com.bytedance.android.ec.model.live.ECUICountDown;
import com.bytedance.android.livesdk.livecommerce.network.response.ECBackgroundAnimationType;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS131S1200000_51;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TitleSwitchHelperV2 {
    public final ECCustomizedElementView LIZ;
    public final C2347041GnL LIZIZ;
    public final Function2<String, String, Unit> LIZJ;
    public final Function2<C1GMA, String, Unit> LIZLLL;
    public final boolean LJ;
    public final Integer LJFF;
    public int LJI;
    public int LJII;
    public long LJIIIIZZ;
    public final TitleSwitchHelperV2$switchAction$1 LJIIIZ;

    public final void LIZJ() {
        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, this.LJIIIZ);
        ECCustomizedElementView eCCustomizedElementView = this.LIZ;
        ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(this, 77);
        if (ViewCompat.isAttachedToWindow(eCCustomizedElementView)) {
            aLambdaS882S0100000_51.invoke();
        }
    }

    public final void LIZ() {
        long jLongValue;
        List<C621700OJx> listLIZIZ = this.LIZIZ.LIZIZ();
        if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
            LIZIZ(listLIZIZ.get(0), this.LIZIZ.LIZJ());
            C192175100c c192175100cLIZ = this.LIZIZ.LIZ();
            if (c192175100cLIZ != null) {
                Long lLIZ = c192175100cLIZ.LIZ();
                if (lLIZ != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 5;
                }
                this.LJIIIIZZ = jLongValue;
                int iLIZJ = c192175100cLIZ.LIZJ();
                if (iLIZJ == ECBackgroundAnimationType.NUMBER.getType()) {
                    Long lLIZIZ = c192175100cLIZ.LIZIZ();
                    if (lLIZIZ != null && lLIZIZ.longValue() > 0 && listLIZIZ.size() > 1) {
                        LIZJ();
                        return;
                    }
                    return;
                }
                if (iLIZJ != ECBackgroundAnimationType.INFINITE.getType() || listLIZIZ.size() <= 1) {
                    return;
                }
                LIZJ();
            }
        }
    }

    public final void LIZIZ(C621700OJx c621700OJx, C1GMA c1gma) {
        ECCustomizedElement eCCustomizedElement;
        ECElementCountDown elementCountDown;
        List<ECCustomizedElement> fallbackBlocks;
        Object next;
        ECUICountDown uiCountDown;
        ECElementCountDown elementCountDown2;
        List<ECCustomizedElement> fallbackBlocks2;
        View view;
        String strLIZIZ = c621700OJx.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() > 0) {
            if (this.LJ) {
                Object parent = this.LIZ.getParent();
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    C321390Cc2.LIZIZ(view, null, null, new ALambdaS131S1200000_51(this, strLIZIZ, c621700OJx, 1));
                }
            } else {
                C321390Cc2.LIZIZ(this.LIZ, null, null, new ALambdaS131S1200000_51(this, strLIZIZ, c621700OJx, 2));
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        List<ECCustomizedElement> listLIZ = c621700OJx.LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ECCustomizedElement) next).getUiCountDown() != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            eCCustomizedElement = (ECCustomizedElement) next;
            if (eCCustomizedElement != null && (uiCountDown = eCCustomizedElement.getUiCountDown()) != null) {
                long startTime = uiCountDown.getStartTime();
                if ((jElapsedRealtime >= uiCountDown.getEndTime() || startTime > jElapsedRealtime) && (elementCountDown2 = eCCustomizedElement.getElementCountDown()) != null && (fallbackBlocks2 = elementCountDown2.getFallbackBlocks()) != null) {
                    Integer num = this.LJFF;
                    if (num != null && num.intValue() > 0) {
                        this.LIZ.LIZIZ(num.intValue(), fallbackBlocks2);
                    } else {
                        this.LIZ.LIZ(fallbackBlocks2, true);
                    }
                    if (Unit.INSTANCE == null) {
                    }
                }
            }
            this.LIZLLL.invoke(c1gma, this.LIZ.getShowContent());
        }
        eCCustomizedElement = null;
        List<ECCustomizedElement> listLIZ2 = c621700OJx.LIZ();
        if (listLIZ2 != null) {
            Integer num2 = this.LJFF;
            if (num2 != null && num2.intValue() > 0) {
                this.LIZ.LIZIZ(num2.intValue(), listLIZ2);
            } else {
                this.LIZ.LIZ(listLIZ2, true);
            }
        }
        if (eCCustomizedElement != null && (elementCountDown = eCCustomizedElement.getElementCountDown()) != null && (fallbackBlocks = elementCountDown.getFallbackBlocks()) != null) {
            this.LIZ.setCountDownEndCallback(new ALambdaS324S0300000_51(this, (TitleSwitchHelperV2) fallbackBlocks, (List<ECCustomizedElement>) c1gma, (C1GMA) 9));
        }
        this.LIZLLL.invoke(c1gma, this.LIZ.getShowContent());
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelperV2$switchAction$1] */
    public TitleSwitchHelperV2(ECCustomizedElementView view, C2347041GnL bannerComponent, String roomId, Function2 clickCallback, Function2 showCallback, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bannerComponent, "bannerComponent");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        this.LIZ = view;
        this.LIZIZ = bannerComponent;
        this.LIZJ = clickCallback;
        this.LIZLLL = showCallback;
        this.LJ = z;
        this.LJFF = num;
        this.LJIIIIZZ = 5L;
        this.LJIIIZ = new Runnable() { // from class: com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelperV2$switchAction$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLongValue;
                Long lLIZIZ;
                List<C621700OJx> listLIZIZ = this.a.LIZIZ.LIZIZ();
                if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                    return;
                }
                TitleSwitchHelperV2 titleSwitchHelperV2 = this.a;
                int i = titleSwitchHelperV2.LJI + 1;
                titleSwitchHelperV2.LJI = i;
                if (i >= listLIZIZ.size()) {
                    TitleSwitchHelperV2 titleSwitchHelperV22 = this.a;
                    titleSwitchHelperV22.LJI = 0;
                    titleSwitchHelperV22.LJII++;
                }
                if (!ViewCompat.isAttachedToWindow(this.a.LIZ)) {
                    return;
                }
                C192175100c c192175100cLIZ = this.a.LIZIZ.LIZ();
                if (c192175100cLIZ == null || c192175100cLIZ.LIZJ() != ECBackgroundAnimationType.INFINITE.getType()) {
                    TitleSwitchHelperV2 titleSwitchHelperV23 = this.a;
                    long j = titleSwitchHelperV23.LJII;
                    C192175100c c192175100cLIZ2 = titleSwitchHelperV23.LIZIZ.LIZ();
                    if (c192175100cLIZ2 != null && (lLIZIZ = c192175100cLIZ2.LIZIZ()) != null) {
                        jLongValue = lLIZIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (j >= jLongValue) {
                        TitleSwitchHelperV2 titleSwitchHelperV24 = this.a;
                        titleSwitchHelperV24.getClass();
                        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, titleSwitchHelperV24.LJIIIZ);
                        return;
                    }
                }
                ViewPropertyAnimator duration = this.a.LIZ.animate().alpha(0.0f).setDuration(300L);
                AnimatorUtilsKt.doOnEnd(duration, new ALambdaS523S0200000_51(this.a, (TitleSwitchHelperV2) listLIZIZ, (List<C621700OJx>) 5));
                duration.start();
            }
        };
    }
}
