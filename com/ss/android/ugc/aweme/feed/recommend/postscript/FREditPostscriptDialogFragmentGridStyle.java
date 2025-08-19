package com.ss.android.ugc.aweme.feed.recommend.postscript;

import X.C0G0B;
import X.C1D2H;
import X.C1D2J;
import X.C1D2K;
import X.C1D2L;
import X.C1D2N;
import X.C1D2P;
import X.C1D2V;
import X.C2256591DDy;
import X.C2397761Imx;
import X.C967230bAU;
import X.InterfaceC2256511DDq;
import Y.AConsumerS135S0100000_48;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class FREditPostscriptDialogFragmentGridStyle extends FREditPostscriptDialogFragment implements InterfaceC2256511DDq {
    public static final C1D2P Companion = new Object() { // from class: X.1D2P
    };
    public ViewPropertyAnimator dismissAnimator;
    public Disposable dismissErrorDisposable;
    public View errorInfo;
    public C1D2N inputController;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/recommend/postscript/FREditPostscriptDialogFragmentGridStyle";
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FREditPostscriptDialogFragmentGridStyle";
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment
    public int layoutId() {
        return R.layout.__res_0x7f0d10bc;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment
    public void initKeyboardListener() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return;
        }
        super.initKeyboardListener();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, null, null, false, false, false, false, false, false, 2047);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment
    public String getPostscriptText() {
        CharSequence input;
        String string;
        String string2;
        C1D2N c1d2n = this.inputController;
        if (c1d2n == null || (input = c1d2n.getInput()) == null || (string = input.toString()) == null || (string2 = StringsKt__StringsKt.trim((CharSequence) string).toString()) == null) {
            return "";
        }
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment
    public void onShow() {
        View viewFindViewById;
        super.onShow();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060121));
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            gradientDrawable.setCornerRadii(new float[]{fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f});
            viewFindViewById.setBackground(gradientDrawable);
        }
        C1D2N c1d2n = this.inputController;
        if (c1d2n != null) {
            c1d2n.LJI();
        }
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return currentPageSize.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragmentGridStyle$initInputView$1$3$1] */
    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment
    public void initInputView(View rootView) {
        View viewAsView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Context context = getContext();
        C1D2N c1d2n = null;
        String aid = null;
        if (context != null) {
            C1D2K c1d2k = C1D2K.LIZIZ;
            Set<String> set = FRPostscriptUtils.LIZ;
            C1D2H c1d2hLIZIZ = FRPostscriptUtils.LIZIZ(context, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 116, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 2);
            C1D2J c1d2jLIZJ = FRPostscriptUtils.LIZJ(context);
            c1d2jLIZJ.LJIIIZ = true;
            C1D2L c1d2lLIZJ = c1d2k.LIZJ(context);
            c1d2lLIZJ.LIZLLL = Integer.valueOf(R.drawable.__res_0x7f081e6a);
            c1d2lLIZJ.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187);
            String strLIZ = C967230bAU.LIZ();
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            c1d2lLIZJ.LIZ = strLIZ;
            c1d2lLIZJ.LIZJ = 80;
            c1d2lLIZJ.LJFF = new TextView.OnEditorActionListener() { // from class: X.0hYU
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        if (i != 6) {
                            return false;
                        }
                        this.a.dismissAllowingStateLoss();
                        return true;
                    }
                    this.a.submitPostscript();
                    return true;
                }
            };
            c1d2lLIZJ.LJIIIIZZ = new ALambdaS879S0100000_48(this, 140);
            C1D2N c1d2nLIZLLL = c1d2k.LIZLLL(c1d2hLIZIZ, c1d2jLIZJ, c1d2lLIZJ, context);
            c1d2nLIZLLL.LJ(new C1D2V() { // from class: com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragmentGridStyle$initInputView$1$3$1
                @Override // X.C1D2V
                public final void onTextChange(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                }

                @Override // X.C1D2V
                public final void LIZ(boolean z) {
                    if (z) {
                        ViewPropertyAnimator viewPropertyAnimator = this.LIZ.dismissAnimator;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.cancel();
                        }
                        Disposable disposable = this.LIZ.dismissErrorDisposable;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        View view = this.LIZ.errorInfo;
                        if (view != null) {
                            view.setAlpha(1.0f);
                        }
                        FREditPostscriptDialogFragmentGridStyle fREditPostscriptDialogFragmentGridStyle = this.LIZ;
                        Observable<Long> observableTimer = Observable.timer(5L, TimeUnit.SECONDS);
                        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                        fREditPostscriptDialogFragmentGridStyle.dismissErrorDisposable = C0G0B.LIZ(observableTimer).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this.LIZ, 119), 22));
                        return;
                    }
                    ViewPropertyAnimator viewPropertyAnimator2 = this.LIZ.dismissAnimator;
                    if (viewPropertyAnimator2 != null) {
                        viewPropertyAnimator2.cancel();
                    }
                    Disposable disposable2 = this.LIZ.dismissErrorDisposable;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    View view2 = this.LIZ.errorInfo;
                    if (view2 == null) {
                        return;
                    }
                    view2.setAlpha(0.0f);
                }
            });
            FREditPostscriptDialogFragment.Companion.getClass();
            Map<String, String> map = FREditPostscriptDialogFragment.draftCache;
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            String str = map.get(aid);
            if (str == null) {
                str = "";
            }
            c1d2nLIZLLL.setContent(str);
            c1d2nLIZLLL.LIZLLL(str.length());
            c1d2n = c1d2nLIZLLL;
        }
        this.inputController = c1d2n;
        if (c1d2n != null && (viewAsView = c1d2n.asView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.n_i_res_0x7f0a5fae)) != null) {
            viewGroup.addView(viewAsView, new FrameLayout.LayoutParams(-2, -2, 17));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PushSettings pushSettingsCache;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unv);
        if (textView != null && (pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache()) != null && pushSettingsCache.LLLZLL() == 1) {
            textView.setText("粉丝可见");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS932S0100000_48(this, 120));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.submit);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(true);
        }
        this.errorInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hvp);
    }
}
