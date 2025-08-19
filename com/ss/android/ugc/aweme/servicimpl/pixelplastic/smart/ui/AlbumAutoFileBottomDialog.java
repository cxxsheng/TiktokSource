package com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui;

import X.C1273304ro;
import X.C2382161I6x;
import X.C2382171I6y;
import X.InterfaceC1235804ll;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmKeva;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AlbumAutoFileBottomDialog extends BottomSheetDialog {
    public static final C2382171I6y Companion = new Object() { // from class: X.1I6y
    };
    public final Activity context;
    public int currentProgressStatus;
    public int currentProgressValue;
    public InterfaceC1235804ll loadingAction;
    public final Lazy loadingUI$delegate;
    public final Lazy mainHandler$delegate;
    public final Lazy runnable$delegate;
    public final Lazy uiConfig$delegate;

    @Override // android.app.Dialog
    public final Activity getContext() {
        return this.context;
    }

    public final AlbumAutoFilmLoadingUi getLoadingUI() {
        return (AlbumAutoFilmLoadingUi) this.loadingUI$delegate.getValue();
    }

    public final Handler getMainHandler() {
        return (Handler) this.mainHandler$delegate.getValue();
    }

    public final Runnable getRunnable() {
        return (Runnable) this.runnable$delegate.getValue();
    }

    public final C2382161I6x getUiConfig() {
        return (C2382161I6x) this.uiConfig$delegate.getValue();
    }

    public final void retryProcess() {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS883S0100000_52(this, 180));
    }

    public final void injectLoadingAction(InterfaceC1235804ll action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.loadingAction = action;
    }

    public final void updateProgressStatus(int i) {
        this.currentProgressStatus = i;
        this.currentProgressValue = 0;
    }

    public final void dismiss(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        dismiss();
        QmiHandler.removeCallbacks2(getMainHandler(), getRunnable());
        updateProgressStatus(1);
    }

    public final void show(List<? extends MediaModel> medias) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, (AlbumAutoFileBottomDialog) medias, (List<? extends MediaModel>) 58));
    }

    public final void updateProgressText(int i) {
        AlbumAutoFilmLoadingUi loadingUI = getLoadingUI();
        TextView textView = loadingUI.LJI;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        TextView textView2 = loadingUI.LJI;
        if (textView2 != null) {
            textView2.setContentDescription(textView2.getText());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumAutoFileBottomDialog(Activity context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.loadingUI$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 179));
        this.uiConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(385));
        this.currentProgressStatus = 1;
        this.mainHandler$delegate = LazyKt__LazyJVMKt.lazy((AlbumAutoFileBottomDialog$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui.AlbumAutoFileBottomDialog$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AlbumAutoFileBottomDialog$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.runnable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 181));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        super.onCreate(bundle);
        getLoadingUI().getClass();
        setContentView(R.layout.__res_0x7f0d0b67);
        AlbumAutoFilmLoadingUi loadingUI = getLoadingUI();
        AppCompatDelegate delegate = getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate, "getDelegate(...)");
        loadingUI.getClass();
        loadingUI.LIZIZ = delegate.findViewById(R.id.e2__res_0x7f0a2500);
        loadingUI.LIZJ = (ImageView) delegate.findViewById(R.id.dwp);
        loadingUI.LIZLLL = delegate.findViewById(R.id.e3b);
        loadingUI.LJ = (SmartImageView) delegate.findViewById(R.id.pwq);
        loadingUI.LJFF = delegate.findViewById(R.id.pwz);
        loadingUI.LJI = (TextView) delegate.findViewById(R.id.u2h);
        loadingUI.LJII = (TextView) delegate.findViewById(R.id._0mg_res_0x7f0aad5c);
        loadingUI.LJIIIIZZ = (TextView) delegate.findViewById(R.id.fv4);
        loadingUI.LJIIIZ = delegate.findViewById(R.id.r2x);
        loadingUI.LJIIJ = (TextView) delegate.findViewById(R.id.v6k);
        loadingUI.LJIIJJI = (TextView) delegate.findViewById(R.id.v6h);
        View viewFindViewById = getDelegate().findViewById(R.id.root);
        if (viewFindViewById != null) {
            C1273304ro.LIZ(this, viewFindViewById);
        }
        AlbumAutoFilmLoadingUi loadingUI2 = getLoadingUI();
        InterfaceC1235804ll action = this.loadingAction;
        if (action == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingAction");
            action = null;
        }
        loadingUI2.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        View view = loadingUI2.LIZIZ;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = UIUtils.getScreenHeight(loadingUI2.LIZ) / 3;
            layoutParams.width = UIUtils.getScreenWidth(loadingUI2.LIZ);
            View view2 = loadingUI2.LIZIZ;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        Lazy lazy = AlbumAutoFilmKeva.LIZ;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Keva) value).getBoolean("firs_show_tip", true)) {
            Object value2 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((Keva) value2).storeBoolean("firs_show_tip", false);
            TextView textView = loadingUI2.LJII;
            if (textView != null) {
                textView.setText(loadingUI2.LIZ().LJ());
            }
            TextView textView2 = loadingUI2.LJII;
            if (textView2 != null) {
                textView2.setContentDescription(loadingUI2.LIZ().LJ());
            }
            TextView textView3 = loadingUI2.LJIIIIZZ;
            if (textView3 != null) {
                textView3.setText(loadingUI2.LIZ().LJI());
            }
            TextView textView4 = loadingUI2.LJIIIIZZ;
            if (textView4 != null) {
                textView4.setContentDescription(loadingUI2.LIZ().LJI());
            }
        } else {
            TextView textView5 = loadingUI2.LJII;
            if (textView5 != null) {
                textView5.setText(loadingUI2.LIZ().LJ());
            }
            TextView textView6 = loadingUI2.LJII;
            if (textView6 != null) {
                textView6.setContentDescription(loadingUI2.LIZ().LJ());
            }
            TextView textView7 = loadingUI2.LJIIIIZZ;
            if (textView7 != null) {
                textView7.setText(loadingUI2.LIZ().LJFF());
            }
            TextView textView8 = loadingUI2.LJIIIIZZ;
            if (textView8 != null) {
                textView8.setContentDescription(loadingUI2.LIZ().LJFF());
            }
        }
        View view3 = loadingUI2.LJFF;
        if (view3 != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "rotation", 0.0f, 360.0f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(666L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.start();
        }
        ImageView imageView = loadingUI2.LIZJ;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(action, 3752));
        }
        TextView textView9 = loadingUI2.LJIIJJI;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS16S0200000_2(loadingUI2, action, 999));
        }
        setCancelable(false);
    }

    public final void updateErrorUI(final String titleStr, final boolean z) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.ui.AlbumAutoFileBottomDialog.updateErrorUI.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str;
                AlbumAutoFilmLoadingUi loadingUI = AlbumAutoFileBottomDialog.this.getLoadingUI();
                String titleStr2 = titleStr;
                boolean z2 = z;
                loadingUI.getClass();
                Intrinsics.checkNotNullParameter(titleStr2, "titleStr");
                loadingUI.LJIIL = z2;
                if (z2) {
                    str = "重新选择";
                } else {
                    str = "重试";
                }
                TextView textView = loadingUI.LJIIJ;
                if (textView != null) {
                    textView.setText(titleStr2);
                }
                TextView textView2 = loadingUI.LJIIJ;
                if (textView2 != null) {
                    textView2.setContentDescription(titleStr2);
                }
                TextView textView3 = loadingUI.LJIIJJI;
                if (textView3 != null) {
                    textView3.setText(str);
                }
                TextView textView4 = loadingUI.LJIIJJI;
                if (textView4 != null) {
                    textView4.setContentDescription(str);
                }
                View view = loadingUI.LJIIIZ;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = loadingUI.LIZLLL;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
