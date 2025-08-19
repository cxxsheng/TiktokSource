package com.ss.android.ugc.aweme.commercialize.egg.impl.quick.search;

import X.AbstractC21547119Ec;
import X.C21547019Eb;
import X.C21547919Ek;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SearchEggUIModule extends QUIModule {
    public final FrameLayout a;
    public ViewGroup b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchEggUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C21547919Ek());
        qGroupPresenter.add(new C21547019Eb());
        qGroupPresenter.add(new AbstractC21547119Ec() { // from class: X.19Ej
            public SmartImageView e;
            public FrameLayout f;

            @Override // X.AbstractC21547119Ec
            public final void V(C1570610qrg model) {
                Intrinsics.checkNotNullParameter(model, "model");
                FrameLayout frameLayout = this.f;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.e);
                }
            }

            @Override // X.AbstractC21547119Ec
            public final boolean b0(C1570610qrg model) {
                Intrinsics.checkNotNullParameter(model, "model");
                int i = model.a;
                if (i == 1 || i == 3) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC21547119Ec
            public final void T(C1570610qrg model) {
                FrameLayout frameLayout;
                QLiveData<Integer> qLiveData;
                QLiveData<Integer> qLiveData2;
                QLiveData<Integer> qLiveData3;
                QLiveData<Boolean> qLiveData4;
                Intrinsics.checkNotNullParameter(model, "model");
                FragmentActivity activity = model.d.getActivity();
                if (activity == null || (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hkr)) == null) {
                    return;
                }
                this.f = frameLayout;
                C21547619Eh c21547619Eh = this.a;
                if (c21547619Eh != null && (qLiveData4 = c21547619Eh.c) != null) {
                    qLiveData4.setValue(Boolean.TRUE);
                }
                SmartImageView smartImageView = new SmartImageView(model.d.getContext());
                this.e = smartImageView;
                smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                if (C19779412Kf.LIZJ(activity, model.b, model.e)) {
                    a0(true);
                    C21547619Eh c21547619Eh2 = this.a;
                    if (c21547619Eh2 != null && (qLiveData3 = c21547619Eh2.e) != null) {
                        qLiveData3.setValue(1);
                        return;
                    }
                    return;
                }
                if (C1883930z12.LIZIZ(Uri.parse(model.b))) {
                    Y(1, "preload_result", null);
                    C21547619Eh c21547619Eh3 = this.a;
                    if (c21547619Eh3 != null && (qLiveData2 = c21547619Eh3.e) != null) {
                        qLiveData2.setValue(2);
                    }
                    a0(true);
                    return;
                }
                C21547619Eh c21547619Eh4 = this.a;
                if (c21547619Eh4 != null && (qLiveData = c21547619Eh4.e) != null) {
                    qLiveData.setValue(0);
                }
                Y(null, "preload_start", null);
                C1883930z12.LIZJ(model.b, new InterfaceC1883950z14() { // from class: X.19Ei
                    @Override // X.InterfaceC1883950z14
                    public final void LIZIZ() {
                        a0(true);
                        Y(1, "preload_result", null);
                    }

                    @Override // X.InterfaceC1883950z14
                    public final void LIZ() {
                        a0(false);
                        Y(0, "preload_result", "img load fail");
                        C21547819Ej c21547819Ej = this.LIZ;
                        c21547819Ej.getClass();
                        ThreadUtils.runOnUiThread(new RunnableC21547219Ed(c21547819Ej, "img load fail"));
                    }
                });
            }

            @Override // X.AbstractC21547119Ec
            public final void W(final C1570610qrg model) {
                SmartImageView smartImageView;
                DraweeController controller;
                Animatable animatable;
                Intrinsics.checkNotNullParameter(model, "model");
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (C19779412Kf.LIZJ(context, model.b, model.e)) {
                    Context context2 = getView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    String str = model.e;
                    Intrinsics.checkNotNull(str);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C19779412Kf.LIZIZ(context2, str));
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.into(this.e);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.callerId("SearchFrescoEggPresenter");
                    lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.19Em
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable2) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            Context context3;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if (view != null && (context3 = view.getContext()) != null) {
                                String str2 = model.e;
                                Intrinsics.checkNotNull(str2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(C19779412Kf.LIZIZ(context3, str2));
                            }
                        }
                    });
                } else {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(model.b);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    SmartImageView smartImageView2 = this.e;
                    if (smartImageView2 != null) {
                        smartImageView2.setController(abstractDraweeControllerBuild);
                    }
                }
                FrameLayout frameLayout = this.f;
                if (frameLayout != null) {
                    frameLayout.addView(this.e, -1, -1);
                }
                if (model.a == 3 && (smartImageView = this.e) != null && (controller = smartImageView.getController()) != null && (animatable = controller.getAnimatable()) != null && !animatable.isRunning()) {
                    animatable.start();
                }
            }
        });
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchEggUIModule(FrameLayout viewRoot) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(viewRoot, "viewRoot");
        this.a = viewRoot;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19Eu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup = this.a.b;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2fcc, this.a, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.hkr);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            viewGroup2 = null;
        }
        this.b = viewGroup2;
        return this.a;
    }
}
