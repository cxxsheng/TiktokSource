package com.ss.android.ugc.aweme.sidebar.bubble;

import X.C0XSC;
import X.InterfaceC1036180cxh;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.bubble.BaseSideBarBubbleManager;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarBubbleDurationExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public abstract class BaseSideBarBubbleManager {
    public final Fragment LIZ;
    public final int LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public long LJI;
    public String LJII;
    public DuxPopover LJIIIIZZ;

    public BaseSideBarBubbleManager(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 724));
        this.LJ = "";
        this.LJI = -1L;
        this.LJII = "";
    }

    public final C0XSC LIZIZ(View anchorView, DuxPopover bubble) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(anchorView, iArr);
        int screenWidth = 0;
        int measuredWidth = iArr[0] + (anchorView.getMeasuredWidth() / 2);
        int measuredWidth2 = bubble.getMeasuredWidth();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (iArr[1] + anchorView.getMeasuredHeight() + iRoundToInt + bubble.LJIIIZ() > ScreenUtils.getScreenHeight(this.LIZ.getContext())) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            i = 48;
        } else {
            i = 80;
        }
        int i3 = measuredWidth2 / 2;
        int i4 = measuredWidth - this.LIZIZ;
        if (i3 > i4) {
            screenWidth = i3 - i4;
        } else if (i3 > (ScreenUtils.getScreenWidth(this.LIZ.getContext()) - measuredWidth) - this.LIZIZ) {
            screenWidth = ((ScreenUtils.getScreenWidth(this.LIZ.getContext()) - measuredWidth) - this.LIZIZ) - i3;
        } else {
            i2 = 0;
            return new C0XSC(i, screenWidth, iRoundToInt, i2);
        }
        i2 = -screenWidth;
        return new C0XSC(i, screenWidth, iRoundToInt, i2);
    }

    public final DuxPopover LIZ(final String businessId, String text, final IHomePageBubbleListener iHomePageBubbleListener, final String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
        FragmentActivity activity = this.LIZ.getActivity();
        DuxPopover duxPopoverBuild = null;
        if (activity != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setUseDefaultView(true);
            builder.LJFF = true;
            builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.ConstTextInverse);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060e08));
            builder.showAsDropDown(true);
            builder.setAutoDismissDelayMillis(((Number) SideBarBubbleDurationExp.LIZ.getValue()).longValue());
            builder.setTextSize(13.0f);
            builder.LJJ = 12.0f;
            builder.setNeedArrow(true);
            builder.setBubbleText(text);
            builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0XSA
                @Override // X.InterfaceC1036180cxh
                public final void bubbleShow() {
                    BaseSideBarBubbleManager baseSideBarBubbleManager = this.LIZ;
                    baseSideBarBubbleManager.LIZLLL = true;
                    String str2 = businessId;
                    baseSideBarBubbleManager.LJ = str2;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    baseSideBarBubbleManager.LJII = str2;
                    BaseSideBarBubbleManager baseSideBarBubbleManager2 = this.LIZ;
                    baseSideBarBubbleManager2.LJFF = str;
                    baseSideBarBubbleManager2.LJI = SystemClock.elapsedRealtime();
                    IHomePageBubbleListener iHomePageBubbleListener2 = iHomePageBubbleListener;
                    if (iHomePageBubbleListener2 != null) {
                        iHomePageBubbleListener2.onResult(0);
                    }
                }
            };
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0XSB
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    BaseSideBarBubbleManager baseSideBarBubbleManager = this.LIZ;
                    baseSideBarBubbleManager.LIZLLL = false;
                    baseSideBarBubbleManager.LJIIIIZZ = null;
                    baseSideBarBubbleManager.getClass();
                    baseSideBarBubbleManager.LJII = "";
                    IHomePageBubbleListener iHomePageBubbleListener2 = iHomePageBubbleListener;
                    if (iHomePageBubbleListener2 != null) {
                        iHomePageBubbleListener2.onDismiss();
                    }
                }
            });
            builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0XSD
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                public final void clickBubble() {
                    this.LIZ.LIZLLL = false;
                    IHomePageBubbleListener iHomePageBubbleListener2 = iHomePageBubbleListener;
                    if (iHomePageBubbleListener2 != null) {
                        iHomePageBubbleListener2.onClick();
                    }
                }
            });
            duxPopoverBuild = builder.build();
        }
        this.LJIIIIZZ = duxPopoverBuild;
        return duxPopoverBuild;
    }
}
