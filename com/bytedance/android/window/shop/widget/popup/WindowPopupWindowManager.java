package com.bytedance.android.window.shop.widget.popup;

import X.C357840Dtj;
import X.C612270Nt8;
import X.C612290NtA;
import X.C615160Nxn;
import X.C615270Nxy;
import X.C615290Ny0;
import X.C615300Ny1;
import X.C615390NyA;
import X.C615440NyF;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class WindowPopupWindowManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PopupPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PopupPosition[] $VALUES;
        public static final PopupPosition ABOVE;
        public static final PopupPosition BELOW;
        public static final C612290NtA Companion;
        public static final Map<String, PopupPosition> map;
        public final String desc;

        public static EnumEntries<PopupPosition> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public static PopupPosition[] values() {
            return (PopupPosition[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0NtA] */
        static {
            PopupPosition popupPosition = new PopupPosition("ABOVE", 0, "above");
            ABOVE = popupPosition;
            PopupPosition popupPosition2 = new PopupPosition("BELOW", 1, "below");
            BELOW = popupPosition2;
            PopupPosition[] popupPositionArr = {popupPosition, popupPosition2};
            $VALUES = popupPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(popupPositionArr);
            Companion = new Object() { // from class: X.0NtA
            };
            PopupPosition[] popupPositionArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(popupPositionArrValues.length), 16));
            for (PopupPosition popupPosition3 : popupPositionArrValues) {
                linkedHashMap.put(popupPosition3.desc, popupPosition3);
            }
            map = linkedHashMap;
        }

        public static PopupPosition valueOf(String str) {
            return (PopupPosition) Enum.valueOf(PopupPosition.class, str);
        }

        public PopupPosition(String str, int i, String str2) {
            this.desc = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(View targetView, final WindowPopupContentGroup content, LifecycleOwner lifecycleOwner, PopupPosition relativePosition) {
        C615300Ny1 c615300Ny1;
        boolean z;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(relativePosition, "relativePosition");
        final C615390NyA c615390NyA = new C615390NyA();
        Context context = targetView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewGroup viewGroupLIZIZ = content.LIZIZ(context, new Runnable() { // from class: X.0Ny3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable = c615390NyA.LIZ;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        viewGroupLIZIZ.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        C615160Nxn c615160Nxn = content.b.LIZLLL;
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(c615160Nxn.LIZ, c615160Nxn.LIZIZ), c615160Nxn.LIZLLL), c615160Nxn.LIZJ);
        int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(((C615270Nxy) content.b.LJ).LIZJ));
        E e = content.b.LJ;
        int i = ((C615270Nxy) e).LIZLLL;
        int i2 = ((C615270Nxy) e).LJFF;
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(targetView, iArr);
        int i3 = iArr[0];
        int measuredWidth = ((targetView.getResources().getDisplayMetrics().widthPixels - i3) - viewGroupLIZIZ.getMeasuredWidth()) - iLIZIZ;
        int width = targetView.getWidth() / i2;
        if (measuredWidth >= 0) {
            int measuredWidth2 = (targetView.getMeasuredWidth() / i2) + i3;
            int i4 = C615440NyF.f;
            if (measuredWidth2 < C357840Dtj.LIZIZ(Float.valueOf(fCoerceAtLeast)) + C615440NyF.f + ((C357840Dtj.LIZIZ(Integer.valueOf(i)) * 3) / 2)) {
                c615300Ny1 = new C615300Ny1(width - iLIZIZ, (-i3) + iLIZIZ);
            } else {
                c615300Ny1 = new C615300Ny1(width - iLIZIZ, iLIZIZ);
            }
        } else {
            int i5 = -iLIZIZ;
            c615300Ny1 = new C615300Ny1((width - measuredWidth) - i5, measuredWidth + i5);
        }
        int i6 = C615440NyF.f;
        if (relativePosition == PopupPosition.BELOW) {
            z = true;
        } else {
            z = false;
        }
        int i7 = c615300Ny1.LIZ;
        U uiConfig = content.b;
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        int i8 = uiConfig.LIZJ;
        C615160Nxn c615160Nxn2 = uiConfig.LIZLLL;
        C615440NyF c615440NyF = new C615440NyF(viewGroupLIZIZ, new C615290Ny0(z, i7, i8, (int) RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(c615160Nxn2.LIZ, c615160Nxn2.LIZIZ), c615160Nxn2.LIZLLL), c615160Nxn2.LIZJ), C357840Dtj.LIZIZ(Integer.valueOf(((C615270Nxy) uiConfig.LJ).LIZIZ)), C357840Dtj.LIZIZ(Integer.valueOf(((C615270Nxy) uiConfig.LJ).LIZLLL))));
        c615440NyF.setWillNotDraw(false);
        boolean z2 = c615440NyF.b.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (z2) {
            layoutParams.gravity = 81;
            layoutParams.topMargin = c615440NyF.c + c615440NyF.b.LJ;
        } else {
            layoutParams.gravity = 49;
            layoutParams.bottomMargin = c615440NyF.c + c615440NyF.b.LJ;
        }
        c615440NyF.addView(c615440NyF.a, layoutParams);
        c615440NyF.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        final PopupWindow popupWindow = new PopupWindow();
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        popupWindow.setContentView(c615440NyF);
        if (((C615270Nxy) content.b.LJ).LJ) {
            popupWindow.setOutsideTouchable(true);
        }
        c615390NyA.LIZ = new Runnable() { // from class: X.0Ny2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0Nxz
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                    content.dispose();
                }
            }
        });
        int i9 = C612270Nt8.LIZ[relativePosition.ordinal()];
        if (i9 != 1) {
            if (i9 == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, targetView, c615300Ny1.LIZIZ, 0, 8388611);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, targetView, c615300Ny1.LIZIZ, -(targetView.getMeasuredHeight() + popupWindow.getContentView().getMeasuredHeight()), 8388611);
    }
}
