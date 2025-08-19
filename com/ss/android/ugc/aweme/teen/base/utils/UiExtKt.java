package com.ss.android.ugc.aweme.teen.base.utils;

import X.C1305130jxU;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class UiExtKt {
    public static final Context LJI() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static final int LJIIL() {
        return ScreenUtils.getScreenHeight(LJI());
    }

    public static final int LJIILIIL() {
        return ScreenUtils.getScreenWidth(LJI());
    }

    public static final Boolean LJIJ() {
        if (!NetworkUtils.isNetworkAvailable(LJI())) {
            LJIJI(Integer.valueOf(R.string.__res_0x7f11891f));
            return null;
        }
        return Boolean.TRUE;
    }

    public static final void LJIILL(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void LJIILLIIL(View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static final Boolean LIZIZ(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static final int LJII(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJI(), i);
    }

    public static final Drawable LJIIIZ(int i) {
        return ContextCompat.getDrawable(LJI(), i);
    }

    public static final String LJIILJJIL(int i) {
        String string = LJI().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final boolean LJIIZILJ(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public static final <T> Lazy<T> LJJI(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) initializer);
    }

    public static final int LJIIIIZZ(int i) {
        try {
            return LJI().getResources().getDimensionPixelSize(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.UiExtKt", "getDimensionPixelSize", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            return 0;
        }
    }

    public static final ViewGroup.MarginLayoutParams LJIIJJI(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return null;
        }
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    public static final void LJIJI(Integer num) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && num != null) {
            num.intValue();
            DmtToast.makeNeutralToast(LJI(), num.intValue()).show();
        }
    }

    public static final FragmentActivity LJIIJ(Context context) {
        ContextWrapper contextWrapper;
        int i = 20;
        while (true) {
            i--;
            if (i <= 0 || (context instanceof FragmentActivity)) {
                break;
            }
            if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                context = contextWrapper.getBaseContext();
            } else {
                context = null;
            }
        }
        if (!(context instanceof FragmentActivity)) {
            context = null;
        }
        return (FragmentActivity) context;
    }

    public static final void LJIJJ(View view) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(view.performHapticFeedback(0, 2));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ba.ut.UiExtKt", "saf1per1hapfee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    public static final Activity getActivity(Context context) {
        ContextWrapper contextWrapper;
        int i = 20;
        while (true) {
            i--;
            if (i <= 0 || (context instanceof Activity)) {
                break;
            }
            if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                context = contextWrapper.getBaseContext();
            } else {
                context = null;
            }
        }
        if (!(context instanceof Activity)) {
            context = null;
        }
        return (Activity) context;
    }

    public static final void LIZJ(final float f, View view) {
        if (view != null) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JF
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view2, Outline outline) {
                    if (view2 != null && outline != null) {
                        outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                    }
                }
            });
            view.setClipToOutline(true);
        }
    }

    public static final void LJJ(TextView textView, CharSequence charSequence) {
        if (textView != null) {
            LJJIFFI(textView, !TextUtils.isEmpty(charSequence));
            textView.setText(charSequence);
        }
    }

    public static final void LJJIFFI(View view, boolean z) {
        int i;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static final void LIZ(final Fragment fragment, final Function0 onBackPressed) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback() { // from class: X.0FT6
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                if (!onBackPressed.invoke().booleanValue()) {
                    setEnabled(false);
                    fragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
                try {
                    C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.UiExtKt$addOnBackPressed$callback$1", "com_ss_android_ugc_aweme_teen_base_utils_UiExtKt$addOnBackPressed$callback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
            }
        };
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(fragment, onBackPressedCallback);
        }
    }

    public static final void LIZLLL(View view, Function1<? super ViewGroup.LayoutParams, Unit> block) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(block, "block");
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            block.invoke(layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final void LJ(View view, Function1<? super ViewGroup.MarginLayoutParams, Unit> block) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(block, "block");
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
            block.invoke(layoutParams);
            layoutParams2 = layoutParams;
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }

    @Deprecated(message = "导致wrangler 无法定位到真实代码块", replaceWith = @ReplaceWith(expression = "checkDoubleClick", imports = {"import com.ss.android.ugc.aweme.teen.base.utils.checkDoubleClick"}))
    public static final void LJIL(View view, Function1<? super View, Unit> clickBlock) {
        Intrinsics.checkNotNullParameter(clickBlock, "clickBlock");
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, clickBlock, 1107));
        }
    }

    public static final <VH extends RecyclerView.ViewHolder, T> void LJIJJLI(RecyclerView.Adapter<VH> adapter, C1305130jxU<T> notifyModel) {
        Intrinsics.checkNotNullParameter(adapter, "<this>");
        Intrinsics.checkNotNullParameter(notifyModel, "notifyModel");
        try {
            switch (notifyModel.LIZ) {
                case 0:
                    adapter.notifyDataSetChanged();
                    break;
                case 1:
                    Integer num = notifyModel.LIZJ;
                    if (num != null) {
                        adapter.notifyItemChanged(num.intValue());
                        break;
                    }
                    break;
                case 2:
                    Integer num2 = notifyModel.LIZJ;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        adapter.notifyItemInserted(iIntValue);
                        adapter.notifyItemRangeChanged(iIntValue, (notifyModel.LIZIZ.size() - 1) - iIntValue);
                        break;
                    }
                    break;
                case 3:
                    Integer num3 = notifyModel.LIZJ;
                    if (num3 != null) {
                        int iIntValue2 = num3.intValue();
                        adapter.notifyItemRemoved(iIntValue2);
                        adapter.notifyItemRangeChanged(iIntValue2, (notifyModel.LIZIZ.size() + 1) - iIntValue2);
                        break;
                    }
                    break;
                case 4:
                    Integer num4 = notifyModel.LIZJ;
                    if (num4 != null) {
                        int iIntValue3 = num4.intValue();
                        Integer num5 = notifyModel.LIZLLL;
                        if (num5 != null) {
                            adapter.notifyItemRangeChanged(iIntValue3, num5.intValue());
                            break;
                        }
                    }
                    break;
                case 5:
                    Integer num6 = notifyModel.LIZJ;
                    if (num6 != null) {
                        int iIntValue4 = num6.intValue();
                        Integer num7 = notifyModel.LIZLLL;
                        if (num7 != null) {
                            adapter.notifyItemRangeInserted(iIntValue4, num7.intValue());
                            break;
                        }
                    }
                    break;
                case 6:
                    Integer num8 = notifyModel.LIZJ;
                    if (num8 != null) {
                        int iIntValue5 = num8.intValue();
                        Integer num9 = notifyModel.LIZLLL;
                        if (num9 != null) {
                            adapter.notifyItemRangeRemoved(iIntValue5, num9.intValue());
                            break;
                        }
                    }
                    break;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.UiExtKt", "setNotifyModel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final <T> Disposable LJFF(Observable<T> observable, final Function1<? super Throwable, Unit> function1, Function1<? super T, Unit> function12) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Disposable disposableSubscribe = observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS911S0100000_27(function12, (Function1<? super String, Unit>) 76), 103), new AConsumerS115S0100000_28((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.teen.base.utils.UiExtKt$defaultSubscribe$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws Throwable {
                Throwable th2 = th;
                if (!(th2 instanceof ApiException) && !(th2 instanceof IOException)) {
                    throw th2;
                }
                Function1<Throwable, Unit> function13 = function1;
                if (function13 != null) {
                    function13.invoke(th2);
                }
                return Unit.INSTANCE;
            }
        }, 103));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
