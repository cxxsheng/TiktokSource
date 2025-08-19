package com.ss.android.ugc.aweme.music.uipack.view.helper;

import X.C13320053b;
import X.C13321053c;
import X.C13322053d;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.graphics.Point;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class MusicPanelPopoverHelper {
    public static void LIZ(Activity activity, View targetView, int i, Point pressPoint, int i2, final Function1 clickAction) {
        int i3;
        float fMin;
        double d;
        int i4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(pressPoint, "pressPoint");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        C13322053d c13322053d = new C13322053d(activity);
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 4) {
                    c13322053d.LIZ(Integer.valueOf(R.drawable.__res_0x7f0833d2), "重命名", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper$showWithPopover$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            clickAction.invoke(3);
                            return Unit.INSTANCE;
                        }
                    });
                    c13322053d.LIZ(Integer.valueOf(R.drawable.__res_0x7f0833d1), "删除", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper$showWithPopover$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            clickAction.invoke(1);
                            return Unit.INSTANCE;
                        }
                    });
                }
            } else {
                c13322053d.LIZ(Integer.valueOf(R.drawable.__res_0x7f0833d1), "删除", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper$showWithPopover$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        clickAction.invoke(1);
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            c13322053d.LIZ(Integer.valueOf(R.drawable.__res_0x7f0833d0), activity.getResources().getString(R.string.__res_0x7f112368), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.music.uipack.view.helper.MusicPanelPopoverHelper$showWithPopover$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    clickAction.invoke(2);
                    return Unit.INSTANCE;
                }
            });
        }
        C13321053c c13321053c = new C13321053c(c13322053d.LIZ);
        c13321053c.b = c13322053d.LIZIZ;
        c13321053c.setOrientation(1);
        Iterator<C13320053b> it = c13321053c.b.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            C13320053b next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C13320053b c13320053b = next;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c13321053c.getContext()), R.layout.__res_0x7f0d0c0d, c13321053c, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
            PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS16S0200000_2(c13320053b, c13321053c, 817));
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.jqf).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            float f = 16;
            layoutParams2.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.nc5);
            float f2 = 24;
            appCompatImageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            appCompatImageView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
            appCompatTextView.setTypeface(null, 1);
            if (i5 == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
            } else if (i5 == c13321053c.b.size() - 1) {
                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
            }
            if (c13320053b.LIZ != 0) {
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(c13320053b.LIZ);
            } else {
                appCompatImageView.setVisibility(4);
            }
            CharSequence charSequence = c13320053b.LIZIZ;
            if (charSequence != null) {
                appCompatTextView.setText(charSequence);
            }
            c13321053c.addView(popoverMenuLinearLayout, new LinearLayout.LayoutParams(-1, -2));
            i5 = i6;
        }
        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
        builder.setUseDefaultView(false);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(targetView.getContext(), R.color.__res_0x7f06012a));
        builder.LIZ(80);
        builder.setView(c13321053c);
        builder.LJJIIJZLJL = true;
        builder.setNeedShadow(true);
        builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(targetView.getContext(), R.color.__res_0x7f060265);
        DuxPopover duxPopoverBuild = builder.build();
        duxPopoverBuild.setEnableAutoDismiss(false);
        duxPopoverBuild.setOutsideTouchable(true);
        duxPopoverBuild.setFocusable(true);
        c13321053c.setOnItemClickListener(new ALambdaS857S0100000_26(duxPopoverBuild, 435));
        int[] iArr = {targetView.getMeasuredWidth(), targetView.getMeasuredHeight()};
        int measuredWidth = duxPopoverBuild.getMeasuredWidth();
        int i7 = DuxPopoverLayout.C * 2;
        int[] iArr2 = {measuredWidth - i7, duxPopoverBuild.LJIIIZ() - i7};
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        View contentView = duxPopoverBuild.getContentView();
        Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type com.bytedance.dux.popover.DuxPopoverLayout");
        DuxPopoverLayout duxPopoverLayout = (DuxPopoverLayout) contentView;
        int i8 = pressPoint.x;
        int i9 = iArr[0];
        if (i8 < i9 / 2) {
            int i10 = iArr2[0];
            i3 = i8 - (i10 / 2);
            if (i3 - iRoundToInt > 0) {
                d = i10;
                fMin = (float) (d / 2.0d);
            } else {
                fMin = Math.max(i8 - iRoundToInt, 0);
                i3 = iRoundToInt;
            }
        } else {
            int i11 = i9 - iRoundToInt;
            int i12 = iArr2[0];
            int i13 = i12 / 2;
            if (i8 < i11 - i13) {
                i3 = i8 - i13;
                d = i12;
                fMin = (float) (d / 2.0d);
            } else {
                i3 = i11 - i12;
                fMin = Math.min(i12 - (i11 - i8), i12 - duxPopoverLayout.getBubbleOffset());
            }
        }
        if (i == 80) {
            i4 = -(targetView.getMeasuredHeight() - pressPoint.y);
        } else {
            i4 = pressPoint.y;
        }
        PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, targetView, i, false, fMin, i3, i4, false);
    }
}
