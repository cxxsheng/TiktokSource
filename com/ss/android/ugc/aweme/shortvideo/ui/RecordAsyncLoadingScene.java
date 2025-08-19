package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractC2275091Dua;
import X.AbstractC2275221Dun;
import X.C0GE0;
import X.C0JX2;
import X.C0R0E;
import X.C0R1K;
import X.C1G59;
import X.C680170QfM;
import X.C693630R2o;
import X.C703150RbK;
import X.InterfaceC680210QfQ;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordAsyncLoadingScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.disposables.Disposable;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class RecordAsyncLoadingScene extends UIScene<Unit, Unit> implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C0R0E Companion;
    public final Lazy aigcStickerService$delegate;
    public boolean clickExit;
    public final ObjectContainer diContainer;
    public Disposable disposable;
    public String effectId;
    public LinearLayout loadHintLayout;
    public TextView loadHintTv;
    public ProgressBar loadingProgressBar;
    public TextView loadingProgressTv;
    public String loadingStatus;
    public ImageView mBackView;
    public SmartImageView mImageView;
    public LinearLayout mLinearLayout;
    public String photoPath;
    public TextView retryTextView;
    public View rootView;
    public final AbstractC2275091Dua sceneAnimatorExecutor;
    public final ReadOnlyProperty shortVideoContext$delegate;
    public FrameLayout slideSlipView;
    public long startTime;
    public StatusBarView statusBarView;
    public LinearLayout stillLoadLayout;
    public String taskErrorInfo;
    public final Lazy taskId$delegate;

    @Override // X.InterfaceC680210QfQ
    public ObjectContainer getDiContainer() {
        return this.diContainer;
    }

    public final AbstractC2275091Dua getSceneAnimatorExecutor() {
        return this.sceneAnimatorExecutor;
    }

    @Override // com.bytedance.scene.Scene
    public void onStop() {
        super.onStop();
    }

    public final void dispose() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    private final C0JX2 getAigcStickerService() {
        return (C0JX2) this.aigcStickerService$delegate.getValue();
    }

    private final String getTaskId() {
        return (String) this.taskId$delegate.getValue();
    }

    private final void mobEnterAIPage() {
        CreativeMonitorExperiment.LJII("enter_ai_generate_page", new ALambdaS900S0100000_16(this, 667));
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public /* bridge */ /* synthetic */ IReceiver getReceiver() {
        getReceiver();
        return this;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.shortVideoContext$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroy() {
        if (!this.clickExit) {
            finish("back_press");
        }
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0R0E] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordAsyncLoadingScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0R0E
        };
    }

    public final void removeScene() {
        NavigationScene navigationScene;
        Scene parentScene = getParentScene();
        if (!(parentScene instanceof NavigationScene) || (navigationScene = (NavigationScene) parentScene) == null || !C703150RbK.LIZ(navigationScene, this)) {
            return;
        }
        this.clickExit = true;
        navigationScene.remove(this);
    }

    private final void initListener() {
        ImageView imageView = this.mBackView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3955));
        }
        LinearLayout linearLayout = this.loadHintLayout;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 3956));
        }
        SmartImageView smartImageView = this.mImageView;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 3957));
        }
        this.disposable = getAigcStickerService().calculateProgress(getTaskId(), new ALambdaS900S0100000_16(this, 666));
    }

    private final void initData() {
        String string;
        EditReportModel editReportModel;
        String string2;
        String string3;
        Bundle arguments = getArguments();
        String currentEffect = null;
        if (arguments != null) {
            string = arguments.getString("sticker_id");
        } else {
            string = null;
        }
        this.effectId = string;
        if (string == null || string.length() == 0) {
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
                currentEffect = editReportModel.getCurrentEffect();
            }
            this.effectId = currentEffect;
        }
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string2 = arguments2.getString("loading_state")) == null) {
            string2 = "";
        }
        this.taskErrorInfo = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("origin_path")) != null) {
            str = string3;
        }
        this.photoPath = str;
        C1G59.LIZJ(C0GE0.LIZIZ, "loading : init data");
        refreshSurfaceView();
        resetView(this.taskErrorInfo);
        mobEnterAIPage();
    }

    private final void refreshSurfaceView() {
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        if (FileUtils.LIZJ(AsyncAIEffectUtils.LJFF)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(FileAdapterUtils.LJII(AsyncAIEffectUtils.LJFF));
            lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLIZJ.into(this.mImageView);
            lightenImageRequestBuilderLIZJ.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(new File(AsyncAIEffectUtils.LJI));
            AsyncAIEffectUtils.LJI = "";
            return;
        }
        if (FileUtils.LIZJ(AsyncAIEffectUtils.LJI)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ2 = Lighten.LIZJ(FileAdapterUtils.LJII(AsyncAIEffectUtils.LJI));
            lightenImageRequestBuilderLIZJ2.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLIZJ2.blur(new BlurOptions(25));
            lightenImageRequestBuilderLIZJ2.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLIZJ2.into(this.mImageView);
            lightenImageRequestBuilderLIZJ2.display();
            return;
        }
        SmartImageView smartImageView = this.mImageView;
        if (smartImageView == null) {
            return;
        }
        smartImageView.setPlaceholderImage(R.color.__res_0x7f0603d9);
    }

    private final void initView() {
        this.rootView = findViewById(R.id.root_view);
        this.slideSlipView = (FrameLayout) findViewById(R.id.wit);
        this.mBackView = (ImageView) findViewById(R.id.a5s);
        this.loadingProgressTv = (TextView) findViewById(R.id.a5y);
        this.loadingProgressBar = (ProgressBar) findViewById(R.id.loading);
        this.mImageView = (SmartImageView) findViewById(R.id.zj9);
        this.loadHintLayout = (LinearLayout) findViewById(R.id.a5v);
        this.loadHintTv = (TextView) findViewById(R.id.a5w);
        this.retryTextView = (TextView) findViewById(R.id.a5t);
        this.mLinearLayout = (LinearLayout) findViewById(R.id.a5x);
        this.stillLoadLayout = (LinearLayout) findViewById(R.id.a5z);
        StatusBarView statusBarView = (StatusBarView) findViewById(R.id.status_bar);
        this.statusBarView = statusBarView;
        if (statusBarView != null) {
            statusBarView.setBackgroundResource(R.color.__res_0x7f0603d9);
        }
    }

    public <VM1 extends JediViewModel<S1>, S1 extends State> S1 getState(VM1 vm1) {
        return (S1) BaseJediView.DefaultImpls.LIZIZ(this, vm1);
    }

    private final void mobExitAIPage(String str) {
        CreativeMonitorExperiment.LJII("exit_ai_generate_page", new ALambdaS141S1100000_16(this, str, 35));
    }

    private final void resetUIHeight(final boolean z) {
        LinearLayout linearLayout = this.mLinearLayout;
        if (linearLayout != null) {
            TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0QNF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity = this.a.getActivity();
                    if (activity != null) {
                        RecordAsyncLoadingScene recordAsyncLoadingScene = this.a;
                        boolean z2 = z;
                        int screenHeight = UIUtils.getScreenHeight(activity);
                        float fDip2Px = UIUtils.dip2Px(activity, 89.0f);
                        float fDip2Px2 = UIUtils.dip2Px(activity, 79.0f);
                        float fDip2Px3 = UIUtils.dip2Px(activity, 28.0f);
                        if (recordAsyncLoadingScene.slideSlipView == null) {
                            return;
                        }
                        if (z2) {
                            int i = (int) ((screenHeight - fDip2Px2) - fDip2Px);
                            LinearLayout linearLayout2 = recordAsyncLoadingScene.mLinearLayout;
                            if (linearLayout2 != null) {
                                C679090Qdc.LIZJ(linearLayout2, null, null, null, Integer.valueOf(i / 3));
                                return;
                            }
                            return;
                        }
                        int i2 = (int) ((screenHeight - fDip2Px2) - fDip2Px3);
                        LinearLayout linearLayout3 = recordAsyncLoadingScene.mLinearLayout;
                        if (linearLayout3 == null) {
                            return;
                        }
                        C679090Qdc.LIZJ(linearLayout3, null, null, null, Integer.valueOf(i2 / 3));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.als.ui.UIScene, X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public void onCreate(Bundle bundle) {
        this.startTime = System.currentTimeMillis();
        super.onCreate(bundle);
    }

    public final void changeUILoading(final int i) {
        ProgressBar progressBar = this.loadingProgressBar;
        if (progressBar != null) {
            TimonTransmit.android_view_View_post(progressBar, new Runnable() { // from class: X.0R01
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity = this.a.getActivity();
                    if (activity != null) {
                        RecordAsyncLoadingScene recordAsyncLoadingScene = this.a;
                        int i2 = i;
                        TextView textView = recordAsyncLoadingScene.loadingProgressTv;
                        if (textView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i2);
                            sb.append('%');
                            textView.setText(StringBuilderCache.release(sb));
                        }
                        int iDip2Px = (int) ((i2 / 100.0f) * UIUtils.dip2Px(activity, 160.0f));
                        int iDip2Px2 = (int) UIUtils.dip2Px(activity, 5.0f);
                        if (i2 == 0) {
                            ProgressBar progressBar2 = recordAsyncLoadingScene.loadingProgressBar;
                            if (progressBar2 != null) {
                                IndicatorExternalsKt.LIZ(progressBar2, iDip2Px);
                            }
                            ProgressBar progressBar3 = recordAsyncLoadingScene.loadingProgressBar;
                            if (progressBar3 != null) {
                                progressBar3.setProgress(0);
                                return;
                            }
                            return;
                        }
                        if (i2 < 46) {
                            ProgressBar progressBar4 = recordAsyncLoadingScene.loadingProgressBar;
                            if (progressBar4 != null) {
                                IndicatorExternalsKt.LIZ(progressBar4, iDip2Px + iDip2Px2);
                            }
                            ProgressBar progressBar5 = recordAsyncLoadingScene.loadingProgressBar;
                            if (progressBar5 == null) {
                                return;
                            }
                            progressBar5.setProgress(i2 + 4);
                            return;
                        }
                        if (i2 < 51) {
                            ProgressBar progressBar6 = recordAsyncLoadingScene.loadingProgressBar;
                            if (progressBar6 != null) {
                                IndicatorExternalsKt.LIZ(progressBar6, (int) UIUtils.dip2Px(activity, 80.0f));
                            }
                            ProgressBar progressBar7 = recordAsyncLoadingScene.loadingProgressBar;
                            if (progressBar7 == null) {
                                return;
                            }
                            progressBar7.setProgress(50);
                            return;
                        }
                        ProgressBar progressBar8 = recordAsyncLoadingScene.loadingProgressBar;
                        if (progressBar8 != null) {
                            IndicatorExternalsKt.LIZ(progressBar8, iDip2Px);
                        }
                        ProgressBar progressBar9 = recordAsyncLoadingScene.loadingProgressBar;
                        if (progressBar9 == null) {
                            return;
                        }
                        progressBar9.setProgress(i2);
                    }
                }
            });
        }
        if (i == 100) {
            this.loadingStatus = "success";
            mobExitAIPage("success_click");
        }
    }

    public RecordAsyncLoadingScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.diContainer = diContainer;
        this.taskErrorInfo = "";
        this.shortVideoContext$delegate = C680170QfM.LIZ(getDiContainer(), ShortVideoContext.class);
        this.taskId$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(599));
        this.loadingStatus = "loading";
        this.photoPath = "";
        this.aigcStickerService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(435));
        final AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(598);
        this.sceneAnimatorExecutor = new AbstractC2275221Dun(aFLambdaS314S0000000_16) { // from class: X.08Hz
            public final Function0<Unit> LIZJ;

            @Override // X.AbstractC2275091Dua
            public final void LJ(Class from, Class to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
            }

            @Override // X.AbstractC2275221Dun
            public final void LJI() {
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS314S0000000_16, "onPushAnimEnd");
                this.LIZJ = aFLambdaS314S0000000_16;
            }

            @Override // X.AbstractC2275221Dun
            public final Animator LJII(C2275191Duk from, C2275191Duk c2275191Duk) {
                Intrinsics.checkNotNullParameter(from, "from");
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                from.LIZ.setTranslationY(r1.getMeasuredHeight());
                valueAnimatorOfFloat.setDuration(0L);
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                return valueAnimatorOfFloat;
            }

            @Override // X.AbstractC2275221Dun
            public final Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk to) {
                Intrinsics.checkNotNullParameter(to, "to");
                View view = to.LIZ;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 259));
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                return valueAnimatorOfFloat;
            }
        };
    }

    public final void finish(String str) {
        NavigationScene navigationScene;
        Scene parentScene = getParentScene();
        if (!(parentScene instanceof NavigationScene) || (navigationScene = (NavigationScene) parentScene) == null || !C703150RbK.LIZ(navigationScene, this)) {
            return;
        }
        mobExitAIPage(str);
        if (Intrinsics.areEqual(this.loadingStatus, "loading")) {
            RecordPageUIComponent recordPageUIComponent = (RecordPageUIComponent) getDiContainer().LJIILIIL(null, RecordPageUIComponent.class);
            if (recordPageUIComponent != null) {
                Intent intent = new Intent();
                AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
                recordPageUIComponent.onActivityResult(16, 17, intent.putExtra("async_origin_path", AsyncAIEffectUtils.LJFF));
            }
        } else {
            RecordPageUIComponent recordPageUIComponent2 = (RecordPageUIComponent) getDiContainer().LJIILIIL(null, RecordPageUIComponent.class);
            if (recordPageUIComponent2 != null) {
                recordPageUIComponent2.onActivityResult(16, 0, null);
            }
        }
        this.clickExit = true;
        navigationScene.remove(this);
    }

    public final void resetView(String status) {
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        resetUIHeight(z);
        ProgressBar progressBar = this.loadingProgressBar;
        if (progressBar != null) {
            IndicatorExternalsKt.LIZ(progressBar, (int) UIUtils.dip2Px(getActivity(), 0.0f));
        }
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loading : resetView ");
        sb.append(status);
        C1G59.LIZJ(c0ge0, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(status, "")) {
            LinearLayout linearLayout = this.stillLoadLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.loadHintLayout;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView = this.retryTextView;
            if (textView != null) {
                textView.setVisibility(8);
            }
            this.loadingStatus = "loading";
        } else if (Intrinsics.areEqual(status, "network_failed")) {
            TextView textView2 = this.retryTextView;
            if (textView2 != null) {
                textView2.setText("生成失败，点击屏幕重新尝试");
            }
            LinearLayout linearLayout3 = this.stillLoadLayout;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.loadHintLayout;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            TextView textView3 = this.retryTextView;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            this.loadingStatus = "fail";
        }
        LinearLayout linearLayout5 = this.mLinearLayout;
        if (linearLayout5 != null) {
            linearLayout5.setVisibility(0);
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
        initListener();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d00d6, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
