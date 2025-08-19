package com.ss.android.ugc.aweme.sticker;

import X.C20648115kC;
import X.C2255171D8m;
import X.InterfaceC20648015kB;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS722S0100000_42;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.DailyStickerDialogGuide;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS169S1100000_44;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes38.dex */
public final class DailyStickerDialogGuide extends BottomSheetDialog {
    public InterfaceC20648015kB mGuideListener;
    public final Lazy stickIconView$delegate;
    public final Lazy stickTitleView$delegate;

    private final int getViewId() {
        return R.layout.__res_0x7f0d1029;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
    }

    public void setGuideListener(InterfaceC20648015kB guideListener) {
        Intrinsics.checkNotNullParameter(guideListener, "guideListener");
    }

    public void closeGuide() {
        dismiss();
    }

    public final SmartImageView getStickIconView() {
        return (SmartImageView) this.stickIconView$delegate.getValue();
    }

    public final TextView getStickTitleView() {
        return (TextView) this.stickTitleView$delegate.getValue();
    }

    private final void initView() {
        bindView(R.id.y3t, new ALambdaS873S0100000_42(this, 590));
        View viewBindView = bindView(R.id.y3y, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewBindView).setText(BrandService.INSTANCE.getString(R.string.__res_0x7f11229e));
        View viewBindView2 = bindView(R.id.y3u, null);
        Intrinsics.checkNotNull(viewBindView2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewBindView2;
        String string = textView.getContext().getString(R.string.__res_0x7f116784);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(string);
        View viewBindView3 = bindView(R.id.y3v, null);
        Intrinsics.checkNotNull(viewBindView3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewBindView3;
        String string2 = textView2.getContext().getString(R.string.__res_0x7f116781);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        textView2.setText(string2);
        View viewBindView4 = bindView(R.id.y3w, null);
        Intrinsics.checkNotNull(viewBindView4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewBindView4;
        String string3 = textView3.getContext().getString(R.string.__res_0x7f116782);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textView3.setText(string3);
        View viewBindView5 = bindView(R.id.y3s, new ALambdaS873S0100000_42(this, 591));
        Intrinsics.checkNotNull(viewBindView5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView4 = (TextView) viewBindView5;
        String string4 = textView4.getContext().getString(R.string.__res_0x7f118d6d);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        textView4.setText(string4);
    }

    public void showGuide(C20648115kC param) {
        Intrinsics.checkNotNullParameter(param, "param");
        throw null;
    }

    private final void fetchEffectInfo(String str) {
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS169S1100000_44(this, str, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyStickerDialogGuide(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.stickIconView$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 592));
        this.stickTitleView$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 593));
    }

    private final void traceGuideShow(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("content_type", "daily_sticker");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_shoot_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.DailyStickerDialogGuide", "com.ss.android.ugc.aweme.sticker.DailyStickerDialogGuide", "traceGuideShow", "(Ljava/lang/String;)V", "0");
    }

    public final void showEffectInfo(final Effect effect) {
        C2255171D8m c2255171D8m = C2255171D8m.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0lXA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isShowing()) {
                    return;
                }
                List<String> url_list = effect.getIcon_url().getUrl_list();
                if (!(!url_list.isEmpty())) {
                    url_list = null;
                }
                if (url_list != null) {
                    DailyStickerDialogGuide dailyStickerDialogGuide = this.a;
                    dailyStickerDialogGuide.getStickIconView().setBackgroundColor(0);
                    dailyStickerDialogGuide.getStickIconView().setImageURI(url_list.get(0));
                }
                TextView stickTitleView = this.a.getStickTitleView();
                stickTitleView.setText(effect.getName());
                stickTitleView.setBackgroundColor(0);
            }
        };
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            runnable.run();
        } else {
            C2255171D8m.LIZIZ.post(runnable);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getViewId());
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
        initView();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS722S0100000_42(this, 19));
    }

    public final View bindView(int i, Function0<Unit> function0) {
        View viewFindViewById = findViewById(i);
        Intrinsics.checkNotNull(viewFindViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(function0, 4043));
        return viewFindViewById;
    }
}
