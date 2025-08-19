package com.bytedance.dux.toast;

import X.C1111104Gc;
import X.C1920870zyc;
import X.C1CMM;
import X.C1EI8;
import X.C1EI9;
import X.C1EIA;
import X.C2337151GTu;
import X.C818180VwT;
import X.C954403hT;
import X.InterfaceC1241404mf;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.LowMauUserOptServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ToastOptConfigAb;
import com.ss.android.ugc.aweme.lancet.DuxToastLancet;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class DuxToastV2 {
    public static final DuxToastV2 INSTANCE = new DuxToastV2();
    public static WeakReference<IDuxToastOperation> LIZ;
    public static boolean LIZIZ;
    public static final Lazy LIZJ;

    public final IDuxToastOperation LJIIIIZZ(Context context, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(context, "context");
        return makeShowSystemToast$default(this, context, charSequence, null, null, 0, false, null, false, 252, null);
    }

    public final IDuxToastOperation makeShowSystemToast(Context context, CharSequence charSequence, Drawable drawable, Drawable drawable2, int i, boolean z, DuxToastLocation toastLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastLocation, "toastLocation");
        return makeShowSystemToast$default(this, context, charSequence, drawable, drawable2, i, z, toastLocation, false, 128, null);
    }

    static {
        DuxComponent duxComponent = DuxComponent.TOAST;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(49));
        LIZJ = lazy;
        DuxLargeFontHelper.LIZ(duxComponent, null);
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver((LifecycleObserver) lazy.getValue());
    }

    public static void LIZ(boolean z) {
        WeakReference<IDuxToastOperation> weakReference;
        IDuxToastOperation iDuxToastOperation;
        if (z && (weakReference = LIZ) != null && (iDuxToastOperation = weakReference.get()) != null) {
            iDuxToastOperation.dismiss();
        }
    }

    public static Drawable LIZIZ(boolean z, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i <= 0) {
            if (!z) {
                i = 56;
            } else {
                i = 12;
            }
        }
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6393B44"));
        return gradientDrawable;
    }

    public final void LJI(FragmentActivity context, DuxToastContent.DuxToastTextContent toastContent, C954403hT c954403hT, DuxToastTopLocation toastLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        Intrinsics.checkNotNullParameter(toastLocation, "toastLocation");
        LJFF(context, toastContent, c954403hT, toastLocation, 3000, true, false, false);
    }

    public final PopupToast LIZLLL(Context context, String text, boolean z, Function1<? super PopupToast, PopupToast> action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ(z);
        IDuxToastOperation iDuxToastOperationLIZJ = LIZJ(this, context, null, text, null, 0, 0, 0, 0, DuxToastStyle.DuxCustom, false, 6126);
        if (iDuxToastOperationLIZJ instanceof PopupToast) {
            action.invoke(iDuxToastOperationLIZJ);
            LIZ = new WeakReference<>(iDuxToastOperationLIZJ);
            return (PopupToast) iDuxToastOperationLIZJ;
        }
        return null;
    }

    public static PopupToast LJ(DuxToastV2 duxToastV2, Activity context, InterfaceC1241404mf interfaceC1241404mf, boolean z, boolean z2, String str, int i) {
        if ((i & 2) != 0) {
            interfaceC1241404mf = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            str = null;
        }
        duxToastV2.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(z2);
        C1CMM c1cmmLIZ = C1CMM.LJFF.LIZ(false);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0bf6, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fnp);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        if (c1cmmLIZ != null) {
            Float fLJ = c1cmmLIZ.LJ();
            if (fLJ != null) {
                textView.setTextSize(1, fLJ.floatValue());
            }
            Float fLIZLLL = c1cmmLIZ.LIZLLL();
            if (fLIZLLL != null) {
                float fFloatValue = fLIZLLL.floatValue();
                Intrinsics.checkNotNull(doubleColorBallAnimationView);
                ViewGroup.LayoutParams layoutParams = doubleColorBallAnimationView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            Float fLIZJ = c1cmmLIZ.LIZJ();
            if (fLIZJ != null) {
                float fFloatValue2 = fLIZJ.floatValue();
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        }
        PopupToast popupToast = new PopupToast(context, viewInflate);
        popupToast.showToast();
        if (!popupToast.LJIIIZ && doubleColorBallAnimationView.LIZJ()) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        LIZ = new WeakReference<>(popupToast);
        if (interfaceC1241404mf != null) {
            popupToast.allowClickable();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            float f = 44;
            ViewExtensionsKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(interfaceC1241404mf, popupToast, 1273));
        }
        if (z) {
            popupToast.allowClickable();
            popupToast.LIZ();
        }
        return popupToast;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0109 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.dux.toast.IDuxToastOperation LJFF(android.app.Activity r28, com.bytedance.dux.toast.DuxToastContent r29, com.bytedance.dux.toast.DuxToastShape r30, com.bytedance.dux.toast.DuxToastLocation r31, int r32, boolean r33, boolean r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.toast.DuxToastV2.LJFF(android.app.Activity, com.bytedance.dux.toast.DuxToastContent, com.bytedance.dux.toast.DuxToastShape, com.bytedance.dux.toast.DuxToastLocation, int, boolean, boolean, boolean):com.bytedance.dux.toast.IDuxToastOperation");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static IDuxToastOperation makeShowSystemToast$default(DuxToastV2 duxToastV2, Context context, CharSequence charSequence, Drawable drawable, Drawable drawable2, int i, boolean z, DuxToastLocation duxToastLocation, boolean z2, int i2, Object obj) {
        boolean z3 = z2;
        int i3 = i;
        Drawable drawable3 = drawable2;
        Drawable drawable4 = drawable;
        DuxToastLocation duxToastCenterLocation = duxToastLocation;
        CharSequence charSequence2 = charSequence;
        if ((i2 & 2) != 0) {
            charSequence2 = null;
        }
        if ((i2 & 4) != 0) {
            drawable4 = null;
        }
        if ((i2 & 8) != 0) {
            drawable3 = null;
        }
        boolean z4 = true;
        if ((i2 & 16) != 0) {
            i3 = 1;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        if ((i2 & 64) != 0) {
            duxToastCenterLocation = new DuxToastCenterLocation(0, 0);
        }
        if ((i2 & 128) != 0) {
            z3 = false;
        }
        duxToastV2.getClass();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (charSequence2 != null) {
            C2337151GTu.LIZIZ(i3, "system", charSequence2);
        }
        if (drawable4 == null) {
            z4 = false;
        }
        C1920870zyc c1920870zycLIZ = ToastOptConfigAb.LIZ(duxToastCenterLocation.getGravity(), currentActivity, z4);
        if (c1920870zycLIZ.LIZIZ) {
            if (currentActivity != null) {
                return C1EI8.LIZLLL(currentActivity, charSequence2, drawable4, drawable3, i3, Boolean.valueOf(z));
            }
        } else if (currentActivity != null) {
            LowMauUserOptServiceImpl.LJIIIIZZ().LIZLLL(DuxToastLancet.getToastStyle(z4), duxToastCenterLocation.getGravity(), i3, charSequence2, c1920870zycLIZ.LIZ);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(z);
        IDuxToastOperation iDuxToastOperationLIZJ = LIZJ(duxToastV2, context, drawable4, charSequence2, drawable3, duxToastCenterLocation.getGravity(), duxToastCenterLocation.getX(), duxToastCenterLocation.getY(), 0, DuxToastStyle.System, z3, 1066);
        if (iDuxToastOperationLIZJ == 0) {
            return null;
        }
        if (iDuxToastOperationLIZJ instanceof C818180VwT) {
            ((Toast) iDuxToastOperationLIZJ).setDuration(i3);
        }
        iDuxToastOperationLIZJ.makeShow(3000, 17);
        LIZ = new WeakReference<>(iDuxToastOperationLIZJ);
        return iDuxToastOperationLIZJ;
    }

    public static IDuxToastOperation LIZJ(DuxToastV2 duxToastV2, Context context, Drawable drawable, CharSequence charSequence, Drawable drawable2, int i, int i2, int i3, int i4, DuxToastStyle duxToastStyle, boolean z, int i5) {
        Drawable drawable3 = drawable;
        int i6 = i2;
        int i7 = i;
        Drawable drawable4 = drawable2;
        CharSequence charSequence2 = charSequence;
        boolean z2 = z;
        DuxToastStyle duxToastStyle2 = duxToastStyle;
        int i8 = i4;
        int i9 = i3;
        if ((i5 & 4) != 0) {
            drawable3 = null;
        }
        if ((i5 & 16) != 0) {
            charSequence2 = null;
        }
        if ((i5 & 64) != 0) {
            drawable4 = null;
        }
        if ((i5 & 128) != 0) {
            i7 = 17;
        }
        if ((i5 & 256) != 0) {
            i6 = 0;
        }
        if ((i5 & 512) != 0) {
            i9 = 0;
        }
        if ((i5 & 1024) != 0) {
            i8 = -1;
        }
        if ((i5 & 2048) != 0) {
            duxToastStyle2 = DuxToastStyle.DuxCustom;
        }
        if ((i5 & 4096) != 0) {
            z2 = false;
        }
        duxToastV2.getClass();
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c26, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r7_res_0x7f0aae49);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            C1CMM c1cmmLIZ = C1CMM.LJFF.LIZ(z2);
            if (drawable3 != null) {
                imageView.setVisibility(0);
                imageView.setImageDrawable(drawable3);
                INSTANCE.getClass();
                linearLayout.setBackground(LIZIZ(true, i8));
                float f = 16;
                float f2 = 12;
                linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                imageView.setVisibility(8);
                linearLayout.setMinimumHeight(0);
                linearLayout.setMinimumWidth(0);
                INSTANCE.getClass();
                linearLayout.setBackground(LIZIZ(false, i8));
                float f3 = 16;
                float f4 = 10;
                linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            if (c1cmmLIZ == null) {
                if (z2) {
                    Intrinsics.checkNotNull(imageView);
                    C1111104Gc.LIZ(28, 28, imageView);
                    Intrinsics.checkNotNull(textView);
                    C1111104Gc.LIZJ(textView, 14.0f);
                }
            } else {
                Float fLJFF = c1cmmLIZ.LJFF();
                if (fLJFF != null) {
                    float fFloatValue = fLJFF.floatValue();
                    Intrinsics.checkNotNull(imageView);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                Float fLJ = c1cmmLIZ.LJ();
                if (fLJ != null) {
                    textView.setTextSize(1, fLJ.floatValue());
                }
            }
            textView.setText(charSequence2);
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable4, (Drawable) null, (Drawable) null, (Drawable) null);
            if (duxToastStyle2 == DuxToastStyle.DuxCustom) {
                PopupToast popupToast = new PopupToast(context, viewInflate);
                popupToast.setShowOffset(i6, i9);
                return popupToast;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C818180VwT c818180VwT = new C818180VwT(applicationContext);
            c818180VwT.setGravity(i7, i6, i9);
            c818180VwT.setView(viewInflate);
            return c818180VwT;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.dux18", "butoa", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            ToolsExtKt.LIZ(StringBuilderCache.release(sb));
            C1EIA c1eia = C1EI9.LIZ;
            if (c1eia != null) {
                c1eia.e("DuxToastV2", "error show system toast", null);
                return null;
            }
            return null;
        }
    }
}
