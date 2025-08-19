package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home;

import X.C047S;
import X.C1018970cVw;
import X.C1111104Gc;
import X.C1366300lY9;
import X.C1366370lYG;
import X.C1366380lYH;
import X.C1366520lYV;
import Y.ACListenerS40S0100000_2;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public /* synthetic */ class HomeController$initController$1 extends FunctionReferenceImpl implements Function1<C1366520lYV, Unit> {
    public HomeController$initController$1(Object obj) {
        super(1, obj, HomeController.class, "showPopover", "showPopover(Lcom/ss/android/ugc/aweme/commerce/sdk/assistant/viewmodel/ShoppingGuideEvent$ShowPopoverEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1366520lYV c1366520lYV) throws Throwable {
        invoke2(c1366520lYV);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.jvm.internal.ALambdaS860S0100000_29] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1366520lYV p0) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        HomeController homeController = (HomeController) this.receiver;
        FragmentActivity activity = homeController.LIZIZ.getActivity();
        if (activity != null && !p0.LIZ.isEmpty()) {
            List<C1018970cVw> list = p0.LIZ;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            boolean z = 0;
            builder.setUseDefaultView(false);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06012b));
            builder.LJJIIJZLJL = true;
            builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
            C1366370lYG c1366370lYG = new C1366370lYG(activity);
            c1366370lYG.LJ = true;
            for (C1018970cVw c1018970cVw : list) {
                c1366370lYG.LIZJ.add(new C1366380lYH(c1018970cVw.LIZJ(), c1018970cVw.LIZLLL(), new ALambdaS246S0300000_23(c1018970cVw, (C1018970cVw) homeController, (HomeController) objectRef, (Ref.ObjectRef<Function0<Unit>>) 23)));
            }
            C1366300lY9 c1366300lY9 = new C1366300lY9(c1366370lYG.LIZ);
            c1366300lY9.k = c1366370lYG.LIZJ;
            c1366300lY9.setPressedWithArrow(false);
            c1366300lY9.setForceDark(false);
            c1366300lY9.setForceLight(c1366370lYG.LJ);
            c1366300lY9.j = (Lambda) c1366370lYG.LIZIZ;
            c1366300lY9.setMinWidth(c1366370lYG.LIZLLL);
            c1366300lY9.setAdaptLargeFont((Boolean) null);
            c1366300lY9.setLimitLargeFontScale(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1366300lY9.getContext()), R.layout.__res_0x7f0d078e, c1366300lY9, true);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1366300lY9, R.id.ubo);
            if (c1366300lY9.getMinWidth() > 0) {
                viewGroup.setMinimumWidth(c1366300lY9.getMinWidth());
            }
            Iterator<C1366380lYH> it = c1366300lY9.k.iterator();
            int i = 0;
            while (it.hasNext()) {
                C1366380lYH next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1366380lYH c1366380lYH = next;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1366300lY9.getContext()), R.layout.__res_0x7f0d0787, viewGroup, z);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS40S0100000_2(c1366380lYH, 1639));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.jqf);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.nc5);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
                if (i == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                }
                if (c1366300lY9.k.size() == 1) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.ONLY_ONE);
                } else if (i == 0) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
                } else if (i == c1366300lY9.k.size() - 1) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
                }
                c1366300lY9.LIZJ(popoverMenuLinearLayout);
                if (c1366380lYH.LIZ != null) {
                    smartImageView.setVisibility(0);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c1366380lYH.LIZ);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    smartImageView.setVisibility(8);
                }
                CharSequence charSequence = c1366380lYH.LIZIZ;
                if (charSequence != null) {
                    textView.setText(charSequence);
                }
                if (c1366300lY9.getForceDark()) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1366300lY9.getContext(), R.color.__res_0x7f060095);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    smartImageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                    popoverMenuLinearLayout.setForceDark(true);
                } else if (c1366300lY9.getForceLight()) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1366300lY9.getContext(), R.color.TextReverse);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    smartImageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
                    popoverMenuLinearLayout.setForceLight(true);
                }
                if (c1366380lYH.LIZJ) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1366300lY9.getContext(), R.color.__res_0x7f0601e7);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                    smartImageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23));
                }
                c1366300lY9.j.invoke(popoverMenuLinearLayout);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                Intrinsics.checkNotNull(smartImageView);
                if (c1366300lY9.getAdaptLargeFont()) {
                    ViewGroup.LayoutParams layoutParams = popoverMenuLinearLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(popoverMenuLinearLayout, layoutParams);
                        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if (layoutParams2 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                            float f = 14;
                            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                            ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                            if (layoutParams3 != null) {
                                float f2 = 24;
                                layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                if (c1366300lY9.getLimitLargeFontScale()) {
                    C1111104Gc.LIZ(24, 24, smartImageView);
                    Intrinsics.checkNotNull(textView);
                    C1111104Gc.LIZJ(textView, 15.0f);
                }
                viewGroup.addView(popoverMenuLinearLayout);
                i = i2;
                z = 0;
            }
            c1366300lY9.setElevation(100.0f);
            builder.setView(c1366300lY9);
            builder.LIZ(80);
            DuxPopover duxPopoverBuild = builder.build();
            objectRef.element = new ALambdaS860S0100000_29(duxPopoverBuild, 220);
            PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, p0.LIZIZ, 80, true, 0.0f, z, C047S.LIZ(4), z);
        }
    }
}
