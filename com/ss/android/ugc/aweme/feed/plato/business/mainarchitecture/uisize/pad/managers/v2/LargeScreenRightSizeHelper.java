package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2;

import X.C01JN;
import X.C0ULC;
import X.C14HE;
import X.C1BTL;
import X.C814800Vr1;
import X.C814870Vr8;
import X.C814890VrA;
import X.C920003bv;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class LargeScreenRightSizeHelper {
    public static final int LIZ = ((Number) FeedLargeScreenAdaption.LIZJ.getValue()).intValue();

    public static Observer LIZ(final View view) {
        if (view == null) {
            return null;
        }
        final int statusBarHeight = UIUtils.getStatusBarHeight(view.getContext());
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bat) == null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bay) == null) {
            return null;
        }
        BreakPointConfig breakPointConfig = new BreakPointConfig(view);
        breakPointConfig.setOrientation(2);
        return C814870Vr8.LIZ(breakPointConfig, new Function1<C814890VrA, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper$addAutoPlayViewObserver$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C814890VrA c814890VrA) {
                View view2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Object objCreateFailure;
                float fFloatValue;
                C814890VrA bp = c814890VrA;
                Intrinsics.checkNotNullParameter(bp, "bp");
                WeakReference<View> weakReference = bp.LJ;
                TextView textView = null;
                if (weakReference != null && (view2 = weakReference.get()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bay)) != null) {
                    int i = LargeScreenRightSizeHelper.LIZ;
                    float fLIZJ = LargeScreenRightSizeHelper.LIZJ(bp.LIZJ.getContent().LIZIZ, 7);
                    UiSizeChangeExtKt.LJIILJJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Float.valueOf(60.0f), Float.valueOf(56.0f), fLIZJ);
                    UiSizeChangeExtKt.LJIILJJIL(UiSizeChangeExtKt.LJIIZILJ(R.id.bas, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), Float.valueOf(60.0f), Float.valueOf(56.0f), fLIZJ);
                    UiSizeChangeExtKt.LJIILJJIL(UiSizeChangeExtKt.LJIIZILJ(R.id.bav, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), Float.valueOf(24.0f), Float.valueOf(24.0f), fLIZJ);
                    UiSizeChangeExtKt.LJI(UiSizeChangeExtKt.LJIIZILJ(R.id.bau, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), null, Float.valueOf(7.0f), Float.valueOf(15.0f), null, fLIZJ);
                    View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.bax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    if (viewLJIIZILJ instanceof TextView) {
                        textView = (TextView) viewLJIIZILJ;
                    }
                    if (textView != null) {
                        try {
                            objCreateFailure = Float.valueOf(textView.getResources().getDimension(R.dimen.__res_0x7f07020d));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.pad1.man15.v2.LargeScreenRightSizeHelper$addAutoPlayViewObserver$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Float fValueOf = Float.valueOf(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = fValueOf;
                        }
                        textView.setTextSize(0, ((Number) objCreateFailure).floatValue() * fLIZJ);
                    }
                    int i2 = LargeScreenRightSizeHelper.LIZ;
                    VerticalScale verticalScale = bp.LIZJ.getContent().LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
                    Intrinsics.checkNotNullParameter(verticalScale, "<this>");
                    int i3 = C0ULC.LIZ[verticalScale.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    fFloatValue = C01JN.LIZLLL.get(3).floatValue();
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                fFloatValue = C01JN.LIZLLL.get(2).floatValue();
                            }
                        } else {
                            fFloatValue = C01JN.LIZLLL.get(1).floatValue();
                        }
                    } else {
                        fFloatValue = C01JN.LIZLLL.get(0).floatValue();
                    }
                    int i4 = C14HE.LJIIL;
                    C920003bv.LIZ.getClass();
                    IMExtKt.setBottomMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue + C14HE.LJIIJ(r7) + 40 + 12 + 10 + 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    if (C1BTL.LIZIZ.LJIIJJI()) {
                        if (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fLIZJ) + iRoundToInt + statusBarHeight >= view.getHeight()) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static float LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C814800Vr1 c814800Vr1 = PadFeedBreakPoint.Companion;
        Integer height = Integer.valueOf(MathKt__MathJVMKt.roundToInt(context.getResources().getDisplayMetrics().heightPixels / context.getResources().getDisplayMetrics().density));
        c814800Vr1.getClass();
        Intrinsics.checkNotNullParameter(height, "height");
        return LIZJ(C814800Vr1.LIZ(new BreakPointClass(height.intValue())).getContent().LIZIZ, i);
    }

    public static float LIZJ(VerticalScale verticalScale, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(verticalScale, "<this>");
        int i3 = C0ULC.LIZ[verticalScale.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                i2 = 3;
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i2 = 2;
                }
            } else {
                i2 = 1;
            }
        } else {
            i2 = 0;
        }
        int i4 = LIZ;
        if (i4 != 1) {
            if (i4 != 2) {
                List<Float> list = C01JN.LIZJ.get(Integer.valueOf(i));
                Intrinsics.checkNotNull(list);
                return list.get(i2).floatValue();
            }
            List<Float> list2 = C01JN.LIZIZ.get(Integer.valueOf(i));
            Intrinsics.checkNotNull(list2);
            return list2.get(i2).floatValue();
        }
        List<Float> list3 = C01JN.LIZ.get(Integer.valueOf(i));
        Intrinsics.checkNotNull(list3);
        return list3.get(i2).floatValue();
    }
}
