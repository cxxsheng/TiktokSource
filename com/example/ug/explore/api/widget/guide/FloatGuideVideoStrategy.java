package com.example.ug.explore.api.widget.guide;

import X.AbstractC464630I3u;
import X.C1112760exD;
import X.C1112790exG;
import X.C1122320fCd;
import X.C146100aO;
import X.C1669160tQd;
import X.InterfaceC934300aJN;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FloatGuideVideoStrategy extends AbstractC464630I3u {
    public static final /* synthetic */ int LJ = 0;
    public final C1112760exD LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    public FloatGuideVideoStrategy(C1112760exD config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 91));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC464630I3u
    public final void LIZIZ(Context context, final Function0<Unit> onFinish, final Function0<Unit> onCancel, Bundle bundle) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        C1112760exD c1112760exD = this.LIZ;
        final InterfaceC934300aJN interfaceC934300aJN = c1112760exD.LIZJ;
        final AppWidgetKey appWidgetKey = c1112760exD.LIZ;
        c1112760exD.LIZJ = new InterfaceC934300aJN() { // from class: X.0aJO
            @Override // X.InterfaceC934300aJN
            public final void LIZIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FloatGuideVideoStrategy onBackToApp, widget: ");
                sb.append(appWidgetKey.getValue());
                ALog.d("FloatGuideVideoStrategy", StringBuilderCache.release(sb));
                InterfaceC934300aJN interfaceC934300aJN2 = interfaceC934300aJN;
                if (interfaceC934300aJN2 != null) {
                    interfaceC934300aJN2.LIZIZ();
                }
                onCancel.invoke();
            }

            @Override // X.InterfaceC934300aJN
            public final void LIZJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FloatGuideVideoStrategy onClickCloseButton, widget: ");
                sb.append(appWidgetKey.getValue());
                ALog.d("FloatGuideVideoStrategy", StringBuilderCache.release(sb));
                InterfaceC934300aJN interfaceC934300aJN2 = interfaceC934300aJN;
                if (interfaceC934300aJN2 != null) {
                    interfaceC934300aJN2.LIZJ();
                }
                onCancel.invoke();
            }

            @Override // X.InterfaceC934300aJN
            public final void onFailed() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FloatGuideVideoStrategy onFailed, widget: ");
                sb.append(appWidgetKey.getValue());
                ALog.d("FloatGuideVideoStrategy", StringBuilderCache.release(sb));
                InterfaceC934300aJN interfaceC934300aJN2 = interfaceC934300aJN;
                if (interfaceC934300aJN2 != null) {
                    interfaceC934300aJN2.onFailed();
                }
                onFinish.invoke();
            }

            @Override // X.InterfaceC934300aJN
            public final void onFirstFrame() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FloatGuideVideoStrategy onFirstFrame, widget: ");
                sb.append(appWidgetKey.getValue());
                ALog.d("FloatGuideVideoStrategy", StringBuilderCache.release(sb));
                InterfaceC934300aJN interfaceC934300aJN2 = interfaceC934300aJN;
                if (interfaceC934300aJN2 != null) {
                    interfaceC934300aJN2.onFirstFrame();
                }
            }

            @Override // X.InterfaceC934300aJN
            public final void onShow() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FloatGuideVideoStrategy onShow, widget: ");
                sb.append(appWidgetKey.getValue());
                ALog.d("FloatGuideVideoStrategy", StringBuilderCache.release(sb));
                InterfaceC934300aJN interfaceC934300aJN2 = interfaceC934300aJN;
                if (interfaceC934300aJN2 != null) {
                    interfaceC934300aJN2.onShow();
                }
                C0I3S.LJIJJLI(appWidgetKey, "show", 0.0d);
            }

            @Override // X.InterfaceC934300aJN
            public final void LIZ(int i) throws NumberFormatException {
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(i / 100)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                double d = Double.parseDouble(str);
                AppWidgetKey appWidgetKey2 = appWidgetKey;
                if (this.LIZLLL) {
                    d = 1.0d;
                }
                C0I3S.LJIJJLI(appWidgetKey2, "close", d);
            }

            @Override // X.InterfaceC934300aJN
            public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                this.LIZLLL = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayCompletedFirstTime sourceId is ");
                sb.append(str);
                sb.append(", playerEvent: ");
                sb.append(playerEvent);
                ALog.d("FloatGuideVideoStrategy", StringBuilderCache.release(sb));
            }
        };
        if (C1669160tQd.LIZIZ()) {
            WidgetServiceImpl.LJIILJJIL().LJI(context, this.LIZ);
            return;
        }
        String strInvoke = null;
        if (C1122320fCd.LIZ(context) && C146100aO.LIZ) {
            Function0<String> function0 = this.LIZ.LIZIZ.LIZLLL;
            if (function0 != null) {
                strInvoke = function0.invoke();
            }
            if (StringUtilKt.isNotNullOrEmpty(strInvoke)) {
                WidgetServiceImpl.LJIILJJIL().LJII(context, this.LIZ);
                return;
            }
        }
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver((C1112790exG) this.LIZJ.getValue());
        }
        this.LIZIZ = C1669160tQd.LIZ(context);
    }
}
