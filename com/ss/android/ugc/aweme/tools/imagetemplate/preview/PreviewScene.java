package com.ss.android.ugc.aweme.tools.imagetemplate.preview;

import X.C0R1K;
import X.C0UBK;
import X.C0UC1;
import X.C0UC3;
import X.C0UC4;
import X.C0XNL;
import X.C1363400lTT;
import X.C1DRD;
import X.C1G59;
import X.C20845416av;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C714280RtH;
import X.C739260SsT;
import X.C772500UBx;
import X.InterfaceC1363420lTV;
import X.InterfaceC1381230lwE;
import X.InterfaceC2384541IGb;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC714290RtI;
import X.InterfaceC739300SsX;
import X.InterfaceC770830U5m;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS545S0100000_18;
import Y.AConsumerS116S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.TextLayer;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateActivityResult;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.EditDataHolder;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.tools.imagetemplate.errors.DataOutputError;
import com.ss.android.ugc.aweme.tools.imagetemplate.preview.PreviewScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.TextWatcherEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class PreviewScene extends Scene implements BaseJediView, InterfaceC680210QfQ, View.OnClickListener, InterfaceC714290RtI {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer a;
    public final C772500UBx b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public ConstraintLayout f;
    public NLEImagePreviewView g;
    public FrameLayout h;
    public LinearLayout i;
    public TextWatcherEditText j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public C739260SsT f13123m;
    public TextLayer n;
    public final C0UC4 o;
    public final C0UC4 p;
    public final C0UC4 q;
    public final C0UC4 r;
    public final HashSet<InterfaceC770830U5m> s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f13124t;
    public final Lazy u;
    public InterfaceC679930Qey v;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final void LLJJIJIL() {
        InterfaceC679930Qey interfaceC679930Qey = this.v;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.v = null;
    }

    public final C0UC1 LLJJJIL() {
        return (C0UC1) this.d.getValue(this, w[1]);
    }

    public final float LLJJL() {
        return ((Number) this.u.getValue()).floatValue();
    }

    public final FrameLayout LLJLIL() {
        return (FrameLayout) this.c.getValue(this, w[0]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewScene.class, "mTopLayerContainer", "getMTopLayerContainer()Landroid/widget/FrameLayout;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewScene.class, "mPageNavigator", "getMPageNavigator()Lcom/ss/android/ugc/aweme/tools/imagetemplate/utils/PageNavigator;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PreviewScene.class, "mBackPressProcessorManager", "getMBackPressProcessorManager()Lcom/ss/android/ugc/aweme/tools/imagetemplate/utils/BackPressProcessorManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C714280RtH c714280RtH = (C714280RtH) this.e.getValue(this, w[2]);
        c714280RtH.getClass();
        c714280RtH.LIZ.remove(this);
        this.p.LIZ();
        this.q.LIZ();
        this.r.LIZ();
        this.o.LIZ();
        LLJJIJIL();
    }

    @Override // X.InterfaceC714290RtI
    public final boolean onBackPressed() {
        String templateId;
        String str = this.b.d;
        NLEImagePreviewView nLEImagePreviewView = this.g;
        String templateId2 = null;
        if (nLEImagePreviewView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
            nLEImagePreviewView = null;
        }
        TemplateData curTemplateData = nLEImagePreviewView.getCurTemplateData();
        if (curTemplateData != null) {
            templateId = curTemplateData.getTemplateId();
        } else {
            templateId = null;
        }
        if (TextUtils.equals(str, templateId) && !this.b.e) {
            return false;
        }
        ImageTemplateParams imageTemplateParamsLIZ = this.b.LIZ();
        NLEImagePreviewView nLEImagePreviewView2 = this.g;
        if (nLEImagePreviewView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
            nLEImagePreviewView2 = null;
        }
        TemplateData curTemplateData2 = nLEImagePreviewView2.getCurTemplateData();
        if (curTemplateData2 != null) {
            templateId2 = curTemplateData2.getTemplateId();
        }
        MobHelper.LIZJ(imageTemplateParamsLIZ, templateId2);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = "你的编辑效果将不被保存";
        c1drd.LIZIZ("继续", new ACListenerS545S0100000_18(this, 15));
        c1drd.LIZ("取消", new ACListenerS545S0100000_18(this, 16));
        CreativeStyleDialogFactory.LIZ(activity, 1305, c1drd).show();
        return true;
    }

    public final void LLJJJ() {
        if (this.n == null) {
            return;
        }
        View view = null;
        this.n = null;
        TextWatcherEditText textWatcherEditText = this.j;
        if (textWatcherEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEdtInput");
            textWatcherEditText = null;
        }
        textWatcherEditText.setOnTextChangeListener(null);
        TextView textView = this.k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvCancel");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.l;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvSave");
            textView2 = null;
        }
        textView2.setVisibility(0);
        Animator animator = this.f13124t;
        if (animator != null) {
            animator.end();
        }
        LinearLayout linearLayout = this.i;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLlInputContainer");
            linearLayout = null;
        }
        if (linearLayout.getTranslationY() == LLJJL()) {
            FrameLayout frameLayout = this.h;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFlInputMainContainer");
            } else {
                view = frameLayout;
            }
            view.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLlInputContainer");
            linearLayout2 = null;
        }
        Property property = View.TRANSLATION_Y;
        float[] fArr = new float[2];
        LinearLayout linearLayout3 = this.i;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLlInputContainer");
        } else {
            view = linearLayout3;
        }
        fArr[0] = view.getTranslationY();
        fArr[1] = LLJJL();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property, fArr);
        objectAnimatorOfFloat.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lw9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                PreviewScene previewScene = this.a;
                FrameLayout frameLayout2 = null;
                previewScene.f13124t = null;
                FrameLayout frameLayout3 = previewScene.h;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFlInputMainContainer");
                } else {
                    frameLayout2 = frameLayout3;
                }
                frameLayout2.setVisibility(8);
            }
        });
        objectAnimatorOfFloat.start();
        this.f13124t = objectAnimatorOfFloat;
    }

    /* loaded from: classes11.dex */
    public final class OnPreviewInitCallback implements InterfaceC1381230lwE {
        /* JADX WARN: Type inference failed for: r6v0, types: [X.0UBw] */
        @Override // X.InterfaceC1381230lwE
        public final void LIZ() {
            C739260SsT c739260SsT = PreviewScene.this.f13123m;
            String templateId = null;
            if (c739260SsT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayerBubbleManager");
                c739260SsT = null;
            }
            c739260SsT.LIZ();
            C772500UBx c772500UBx = PreviewScene.this.b;
            final EditDataHolder editDataHolder = c772500UBx.c;
            if (editDataHolder != null) {
                Intrinsics.checkNotNull(editDataHolder);
            } else if (c772500UBx.LIZ().getPrevEditDataPath() != null && PreviewScene.this.b.LIZ().getImgTemplateId() != null && PreviewScene.this.b.LIZ().getMediaId() != null) {
                String prevEditDataPath = PreviewScene.this.b.LIZ().getPrevEditDataPath();
                Intrinsics.checkNotNull(prevEditDataPath);
                String imgTemplateId = PreviewScene.this.b.LIZ().getImgTemplateId();
                Intrinsics.checkNotNull(imgTemplateId);
                String mediaId = PreviewScene.this.b.LIZ().getMediaId();
                Intrinsics.checkNotNull(mediaId);
                editDataHolder = new EditDataHolder(prevEditDataPath, new TemplateData(imgTemplateId, mediaId), PreviewScene.this.b.LIZ().getOriginImgPath());
            } else {
                editDataHolder = null;
            }
            if (editDataHolder != null) {
                PreviewScene.this.r.LIZ();
                PreviewScene previewScene = PreviewScene.this;
                previewScene.LLJLLIL("加载中", new ALambdaS849S0100000_18(previewScene, 393));
                PreviewScene previewScene2 = PreviewScene.this;
                C0UC4 c0uc4 = previewScene2.r;
                final NLEImagePreviewView nLEImagePreviewView = previewScene2.g;
                if (nLEImagePreviewView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView = null;
                }
                final PreviewScene previewScene3 = PreviewScene.this;
                final ?? r6 = new C0UC3<Boolean>() { // from class: X.0UBw
                    @Override // X.C0UC3
                    public final void onComplete(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        previewScene3.LLJJIJIL();
                        String templateId2 = null;
                        if (!zBooleanValue) {
                            CreativeStyleToastFactory.LIZJ(previewScene3.getActivity(), "图片打开失败");
                            previewScene3.LLJJJIL().LIZ(null);
                            return;
                        }
                        PreviewScene previewScene4 = previewScene3;
                        C772500UBx c772500UBx2 = previewScene4.b;
                        NLEImagePreviewView nLEImagePreviewView2 = previewScene4.g;
                        if (nLEImagePreviewView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                            nLEImagePreviewView2 = null;
                        }
                        TemplateData curTemplateData = nLEImagePreviewView2.getCurTemplateData();
                        if (curTemplateData != null) {
                            templateId2 = curTemplateData.getTemplateId();
                        }
                        c772500UBx2.d = templateId2;
                        Iterator<InterfaceC770830U5m> it = previewScene3.s.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ();
                        }
                    }
                };
                nLEImagePreviewView.getClass();
                ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                ResourceManager resourceManager = nLEImagePreviewView.c;
                String mediaId2 = editDataHolder.getTemplate().getMediaId();
                C0UC3<C0UBK> c0uc3 = new C0UC3<C0UBK>() { // from class: X.0UBv
                    @Override // X.C0UC3
                    public final void onComplete(C0UBK c0ubk) throws Throwable {
                        C0UBK c0ubk2 = c0ubk;
                        if (c0ubk2 == null) {
                            r6.onComplete(Boolean.FALSE);
                            return;
                        }
                        NLEImagePreviewView nLEImagePreviewView2 = nLEImagePreviewView;
                        nLEImagePreviewView2.d.LIZJ(nLEImagePreviewView2.b);
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(editDataHolder.getEditDataPath()));
                        Throwable th = null;
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            NLEImagePreviewView nLEImagePreviewView3 = nLEImagePreviewView;
                            ResourceManager resourceManager2 = nLEImagePreviewView3.c;
                            String str = resourceManager2.LIZIZ;
                            resourceManager2.LIZIZ = c0ubk2.LIZIZ;
                            nLEImagePreviewView3.b = NLEImage.LJIILIIL(text);
                            NLEImagePreviewView nLEImagePreviewView4 = nLEImagePreviewView;
                            NLEImage nLEImage = nLEImagePreviewView4.b;
                            if (nLEImage != null && nLEImagePreviewView4.d.LIZ(nLEImage)) {
                                NLEImage nLEImage2 = nLEImagePreviewView.b;
                                Intrinsics.checkNotNull(nLEImage2);
                                if (nLEImage2.LJIIL() == 0) {
                                    nLEImagePreviewView.LIZ();
                                    nLEImagePreviewView.a = editDataHolder.getOriginImgPath();
                                    nLEImagePreviewView.j = editDataHolder.getTemplate();
                                    r6.onComplete(Boolean.TRUE);
                                    return;
                                }
                            }
                            nLEImagePreviewView.c.LIZIZ = str;
                            r6.onComplete(Boolean.FALSE);
                        } catch (Throwable th2) {
                            try {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ima1.w.NLEImagePreviewView$openEditData$1", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            try {
                                throw th2;
                            } catch (Throwable th4) {
                                th = th4;
                                th = th2;
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th;
                            }
                        }
                    }
                };
                imageTemplateUtils.getClass();
                c0uc4.LIZ = ImageTemplateUtils.LJFF(resourceManager, mediaId2, null, c0uc3);
                return;
            }
            NLEImagePreviewView nLEImagePreviewView2 = PreviewScene.this.g;
            if (nLEImagePreviewView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                nLEImagePreviewView2 = null;
            }
            if (!nLEImagePreviewView2.LJ(PreviewScene.this.b.LIZ().getOriginImgPath())) {
                CreativeStyleToastFactory.LIZJ(PreviewScene.this.getActivity(), "图片打开失败");
                PreviewScene.this.LLJJJIL().LIZ(null);
                return;
            }
            PreviewScene previewScene4 = PreviewScene.this;
            C772500UBx c772500UBx2 = previewScene4.b;
            NLEImagePreviewView nLEImagePreviewView3 = previewScene4.g;
            if (nLEImagePreviewView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                nLEImagePreviewView3 = null;
            }
            TemplateData curTemplateData = nLEImagePreviewView3.getCurTemplateData();
            if (curTemplateData != null) {
                templateId = curTemplateData.getTemplateId();
            }
            c772500UBx2.d = templateId;
            Iterator<InterfaceC770830U5m> it = PreviewScene.this.s.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }

        public OnPreviewInitCallback() {
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, PreviewScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public PreviewScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C772500UBx(diContainer);
        this.c = C680170QfM.LIZ(diContainer, FrameLayout.class);
        this.d = C680170QfM.LIZ(diContainer, C0UC1.class);
        this.e = C680170QfM.LIZ(diContainer, C714280RtH.class);
        this.o = new C0UC4();
        this.p = new C0UC4();
        this.q = new C0UC4();
        this.r = new C0UC4();
        this.s = new HashSet<>();
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 977));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // com.bytedance.scene.Scene
    public final void onSaveInstanceState(Bundle outState) {
        String absolutePath;
        NLEImage nLEImage;
        String strNLEImage_save;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C772500UBx c772500UBx = this.b;
        c772500UBx.getClass();
        File file = new File(c772500UBx.LIZ().getOutputDir());
        NLEImagePreviewView nLEImagePreviewView = null;
        if ((file.exists() || file.mkdirs()) && (absolutePath = new File(file, "tmp_edit_data.data").getAbsolutePath()) != null) {
            NLEImagePreviewView nLEImagePreviewView2 = this.g;
            if (nLEImagePreviewView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                nLEImagePreviewView2 = null;
            }
            nLEImagePreviewView2.getClass();
            if (nLEImagePreviewView2.LIZLLL() && (nLEImage = nLEImagePreviewView2.b) != null && (strNLEImage_save = NLEImageSwigJNI.NLEImage_save(nLEImage.LIZ, nLEImage)) != null) {
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(absolutePath)));
                    try {
                        bufferedWriter.write(strNLEImage_save);
                        CloseableKt.closeFinally(bufferedWriter, null);
                        C772500UBx c772500UBx2 = this.b;
                        NLEImagePreviewView nLEImagePreviewView3 = this.g;
                        if (nLEImagePreviewView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                        } else {
                            nLEImagePreviewView = nLEImagePreviewView3;
                        }
                        TemplateData curTemplateData = nLEImagePreviewView.getCurTemplateData();
                        if (curTemplateData != null) {
                            c772500UBx2.c = new EditDataHolder(absolutePath, curTemplateData, this.b.LIZ().getOriginImgPath());
                        }
                    } finally {
                        th = th;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.w.nle2", "exp4edd", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C20845416av.LIZIZ, e);
                }
            }
        }
        C772500UBx c772500UBx3 = this.b;
        c772500UBx3.getClass();
        outState.putSerializable("key_restore_edit_data_holder", c772500UBx3.c);
        outState.putString("key_init_img_template_id", c772500UBx3.d);
        outState.putBoolean("key_has_layer_edited", c772500UBx3.e);
    }

    public final void LLJLLIL(String str, Function0<Unit> function0) {
        Activity activity = getActivity();
        if (activity != null) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = str;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(function0, 4222);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1107, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.v = interfaceC679930QeyLIZ;
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public static void LLJJIJIIJIL(final PreviewScene previewScene, View v) {
        previewScene.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        TextWatcherEditText textWatcherEditText = null;
        String templateId = null;
        String templateId2 = null;
        if (id != R.id.i7__res_0x7f0a3ee5 && id != R.id.lku) {
            if (id == R.id.tv_cancel) {
                if (!previewScene.onBackPressed()) {
                    previewScene.LLJJJIL().LIZ(null);
                }
                ImageTemplateParams imageTemplateParamsLIZ = previewScene.b.LIZ();
                NLEImagePreviewView nLEImagePreviewView = previewScene.g;
                if (nLEImagePreviewView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView = null;
                }
                TemplateData curTemplateData = nLEImagePreviewView.getCurTemplateData();
                if (curTemplateData != null) {
                    templateId = curTemplateData.getTemplateId();
                }
                MobHelper.LIZLLL(imageTemplateParamsLIZ, templateId);
            } else if (id == R.id._4gq_res_0x7f0ac5b9) {
                previewScene.o.LIZ();
                NLEImagePreviewView nLEImagePreviewView2 = previewScene.g;
                if (nLEImagePreviewView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView2 = null;
                }
                TemplateData curTemplateData2 = nLEImagePreviewView2.getCurTemplateData();
                if (curTemplateData2 != null) {
                    ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                    Activity activity = previewScene.getActivity();
                    Intrinsics.checkNotNull(activity);
                    ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(previewScene, 394);
                    imageTemplateUtils.getClass();
                    Dialog dialogLJIIJJI = ImageTemplateUtils.LJIIJJI(activity, aLambdaS849S0100000_18);
                    previewScene.o.LIZ = Single.create(new SingleOnSubscribe() { // from class: X.0UBt
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter<C0UBN> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            ImageTemplateUtils imageTemplateUtils2 = ImageTemplateUtils.LIZ;
                            ImageTemplateParams imageTemplateParamsLIZ2 = this.LIZ.b.LIZ();
                            imageTemplateUtils2.getClass();
                            C0UBN c0ubnLJ = ImageTemplateUtils.LJ(imageTemplateParamsLIZ2);
                            if (c0ubnLJ != null) {
                                NLEImagePreviewView nLEImagePreviewView3 = this.LIZ.g;
                                if (nLEImagePreviewView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                                    nLEImagePreviewView3 = null;
                                }
                                if (nLEImagePreviewView3.LIZIZ(c0ubnLJ)) {
                                    it.onSuccess(c0ubnLJ);
                                    return;
                                }
                            }
                            it.onError(new DataOutputError());
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS241S0300000_18(previewScene, dialogLJIIJJI, curTemplateData2, 59), 124), new AConsumerS116S0100000_29((Function1) new ALambdaS491S0200000_18(previewScene, dialogLJIIJJI, 118), 124));
                } else {
                    previewScene.LLJJJIL().LIZ(new ImageTemplateActivityResult.ClearTemplate(previewScene.b.LIZ().getOriginImgPath()));
                }
                ImageTemplateParams imageTemplateParamsLIZ2 = previewScene.b.LIZ();
                NLEImagePreviewView nLEImagePreviewView3 = previewScene.g;
                if (nLEImagePreviewView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView3 = null;
                }
                TemplateData curTemplateData3 = nLEImagePreviewView3.getCurTemplateData();
                if (curTemplateData3 != null) {
                    templateId2 = curTemplateData3.getTemplateId();
                }
                MobHelper.LJIJJ(imageTemplateParamsLIZ2, templateId2);
            }
        } else {
            previewScene.LLJJJ();
            TextWatcherEditText textWatcherEditText2 = previewScene.j;
            if (textWatcherEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEdtInput");
            } else {
                textWatcherEditText = textWatcherEditText2;
            }
            textWatcherEditText.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + previewScene.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.pre2.PreviewScene", "com_ss_android_ugc_aweme_tools_imagetemplate_preview_PreviewScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.cp8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.f = (ConstraintLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.u_f_res_0x7f0a8b3d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.g = (NLEImagePreviewView) viewRequireViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.i7__res_0x7f0a3ee5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.ptv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.hjb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (TextWatcherEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewRequireViewById3 = requireViewById(R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.k = (TextView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._4gq_res_0x7f0ac5b9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.l = (TextView) viewRequireViewById4;
        ConstraintLayout constraintLayout = this.f;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClContainer");
            constraintLayout = null;
        }
        this.f13123m = new C739260SsT(constraintLayout);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        new C1363400lTT(activity, null, null).LIZIZ(new InterfaceC1363420lTV() { // from class: X.0lw6
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i) {
                PreviewScene previewScene = this.a;
                if (previewScene.n == null) {
                    return;
                }
                previewScene.LLJJJ();
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i) {
                PreviewScene previewScene = this.a;
                if (previewScene.n == null) {
                    return;
                }
                LinearLayout linearLayout = previewScene.i;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLlInputContainer");
                    linearLayout = null;
                }
                if (linearLayout.getVisibility() == 0) {
                    linearLayout.setTranslationY(linearLayout.getTranslationY() - i);
                }
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i) {
                PreviewScene previewScene = this.a;
                if (previewScene.n == null) {
                    return;
                }
                Animator animator = previewScene.f13124t;
                if (animator != null) {
                    animator.end();
                }
                PreviewScene previewScene2 = this.a;
                LinearLayout linearLayout = previewScene2.i;
                LinearLayout linearLayout2 = null;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLlInputContainer");
                    linearLayout = null;
                }
                Property property = View.TRANSLATION_Y;
                float[] fArr = new float[2];
                LinearLayout linearLayout3 = this.a.i;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLlInputContainer");
                } else {
                    linearLayout2 = linearLayout3;
                }
                fArr[0] = linearLayout2.getTranslationY();
                fArr[1] = this.a.LLJJL() - i;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr);
                final PreviewScene previewScene3 = this.a;
                objectAnimatorOfFloat.setDuration(100L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lwA
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        previewScene3.f13124t = null;
                    }
                });
                objectAnimatorOfFloat.start();
                previewScene2.f13124t = objectAnimatorOfFloat;
            }
        });
        C739260SsT c739260SsT = this.f13123m;
        if (c739260SsT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayerBubbleManager");
            c739260SsT = null;
        }
        c739260SsT.LJFF = new InterfaceC739300SsX() { // from class: X.0lw5
            @Override // X.InterfaceC739300SsX
            public final void LIZIZ(String layerId) {
                String templateId;
                NLEImage nLEImage;
                Intrinsics.checkNotNullParameter(layerId, "layerId");
                ImageTemplateParams imageTemplateParamsLIZ = this.LIZ.b.LIZ();
                NLEImagePreviewView nLEImagePreviewView = this.LIZ.g;
                String strLIZJ = null;
                if (nLEImagePreviewView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView = null;
                }
                TemplateData curTemplateData = nLEImagePreviewView.getCurTemplateData();
                if (curTemplateData != null) {
                    templateId = curTemplateData.getTemplateId();
                } else {
                    templateId = null;
                }
                NLEImagePreviewView nLEImagePreviewView2 = this.LIZ.g;
                if (nLEImagePreviewView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView2 = null;
                }
                MobHelper.LJIIIIZZ(imageTemplateParamsLIZ, nLEImagePreviewView2.LIZJ(layerId), templateId);
                NLEImagePreviewView nLEImagePreviewView3 = this.LIZ.g;
                if (nLEImagePreviewView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView3 = null;
                }
                nLEImagePreviewView3.getClass();
                if (nLEImagePreviewView3.LIZLLL() && (nLEImage = nLEImagePreviewView3.b) != null && nLEImage.LIZIZ(layerId) == 0) {
                    nLEImage.LJIIL();
                    Layer layer = nLEImagePreviewView3.h.LIZ;
                    if (layer != null) {
                        strLIZJ = layer.LIZJ();
                    }
                    if (TextUtils.equals(layerId, strLIZJ)) {
                        nLEImagePreviewView3.LIZ();
                    }
                }
            }

            @Override // X.InterfaceC739300SsX
            public final void LIZ(String layerId) {
                String templateId;
                NLEImage nLEImage;
                Layer layerPrevious;
                TextLayer textLayerLJIILIIL;
                Intrinsics.checkNotNullParameter(layerId, "layerId");
                ImageTemplateParams imageTemplateParamsLIZ = this.LIZ.b.LIZ();
                NLEImagePreviewView nLEImagePreviewView = this.LIZ.g;
                TextWatcherEditText textWatcherEditText = null;
                if (nLEImagePreviewView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView = null;
                }
                TemplateData curTemplateData = nLEImagePreviewView.getCurTemplateData();
                if (curTemplateData != null) {
                    templateId = curTemplateData.getTemplateId();
                } else {
                    templateId = null;
                }
                MobHelper.LJIIIZ(imageTemplateParamsLIZ, NLEImagePreviewView.LayerType.TEXT, templateId);
                PreviewScene previewScene = this.LIZ;
                NLEImagePreviewView nLEImagePreviewView2 = previewScene.g;
                if (nLEImagePreviewView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                    nLEImagePreviewView2 = null;
                }
                nLEImagePreviewView2.getClass();
                int length = 0;
                if (nLEImagePreviewView2.LIZLLL() && (nLEImage = nLEImagePreviewView2.b) != null) {
                    LayerVector layerVectorLJFF = nLEImage.LJFF();
                    ListIterator<Layer> listIterator = layerVectorLJFF.listIterator(layerVectorLJFF.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            layerPrevious = listIterator.previous();
                            Layer layer = layerPrevious;
                            if (Intrinsics.areEqual(layer.LJIIIIZZ(), NLEImageSwigJNI.TextLayer_typeName_get()) && TextUtils.equals(layer.LIZJ(), layerId)) {
                                break;
                            }
                        } else {
                            layerPrevious = null;
                            break;
                        }
                    }
                    Layer layer2 = layerPrevious;
                    if (layer2 != null && (textLayerLJIILIIL = TextLayer.LJIILIIL(layer2)) != null) {
                        previewScene.n = textLayerLJIILIIL;
                        final PreviewScene previewScene2 = this.LIZ;
                        NLEImagePreviewView nLEImagePreviewView3 = previewScene2.g;
                        if (nLEImagePreviewView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                            nLEImagePreviewView3 = null;
                        }
                        nLEImagePreviewView3.LIZ();
                        FrameLayout frameLayout = previewScene2.h;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mFlInputMainContainer");
                            frameLayout = null;
                        }
                        frameLayout.setVisibility(0);
                        LinearLayout linearLayout = previewScene2.i;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLlInputContainer");
                            linearLayout = null;
                        }
                        linearLayout.setTranslationY(previewScene2.LLJJL());
                        TextWatcherEditText textWatcherEditText2 = previewScene2.j;
                        if (textWatcherEditText2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEdtInput");
                            textWatcherEditText2 = null;
                        }
                        textWatcherEditText2.setOnTextChangeListener(null);
                        final TextLayer textLayer = previewScene2.n;
                        if (textLayer != null) {
                            textWatcherEditText2.setText(textLayer.LJIILJJIL());
                            Editable text = textWatcherEditText2.getText();
                            if (text != null) {
                                length = text.length();
                            }
                            textWatcherEditText2.setSelection(length);
                            textWatcherEditText2.setOnTextChangeListener(new InterfaceC841520Wt1() { // from class: X.0lw7
                                @Override // X.InterfaceC841520Wt1
                                public final void LIZ(String text2) {
                                    NLEImage nLEImage2;
                                    Intrinsics.checkNotNullParameter(text2, "text");
                                    TextLayer textLayer2 = textLayer;
                                    NLEImageSwigJNI.TextLayer_setText(textLayer2.LIZJ, textLayer2, text2);
                                    NLEImagePreviewView nLEImagePreviewView4 = previewScene2.g;
                                    if (nLEImagePreviewView4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                                        nLEImagePreviewView4 = null;
                                    }
                                    TextLayer layer3 = textLayer;
                                    nLEImagePreviewView4.getClass();
                                    Intrinsics.checkNotNullParameter(layer3, "layer");
                                    if (nLEImagePreviewView4.LIZLLL() && (nLEImage2 = nLEImagePreviewView4.b) != null && nLEImage2.LJIILJJIL(layer3) == 0) {
                                        nLEImage2.LJIIL();
                                    }
                                }
                            });
                        }
                        TextView textView2 = previewScene2.k;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mTvCancel");
                            textView2 = null;
                        }
                        textView2.setVisibility(4);
                        TextView textView3 = previewScene2.l;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mTvSave");
                            textView3 = null;
                        }
                        textView3.setVisibility(4);
                        TextWatcherEditText textWatcherEditText3 = this.LIZ.j;
                        if (textWatcherEditText3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEdtInput");
                        } else {
                            textWatcherEditText = textWatcherEditText3;
                        }
                        textWatcherEditText.LIZIZ();
                    }
                }
            }
        };
        NLEImagePreviewView nLEImagePreviewView = this.g;
        if (nLEImagePreviewView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
            nLEImagePreviewView = null;
        }
        nLEImagePreviewView.setOnPreviewPreparedCallback(new OnPreviewInitCallback());
        NLEImagePreviewView nLEImagePreviewView2 = this.g;
        if (nLEImagePreviewView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
            nLEImagePreviewView2 = null;
        }
        nLEImagePreviewView2.setOnLayerGestureCallback(new InterfaceC2384541IGb() { // from class: X.0UC7
            @Override // X.InterfaceC2384541IGb
            public final void LIZJ(String str) {
                if (str != null) {
                    C739260SsT c739260SsT2 = this.LIZ.f13123m;
                    if (c739260SsT2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayerBubbleManager");
                        c739260SsT2 = null;
                    }
                    c739260SsT2.LIZ();
                    this.LIZ.b.e = true;
                }
            }

            @Override // X.InterfaceC2384541IGb
            public final void LIZIZ(String str, MotionEvent e) {
                boolean z;
                C735700Smj c735700Smj;
                String templateId;
                Intrinsics.checkNotNullParameter(e, "e");
                if (str != null) {
                    NLEImagePreviewView nLEImagePreviewView3 = this.LIZ.g;
                    if (nLEImagePreviewView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                        nLEImagePreviewView3 = null;
                    }
                    NLEImagePreviewView.LayerType layerTypeLIZJ = nLEImagePreviewView3.LIZJ(str);
                    if (layerTypeLIZJ != NLEImagePreviewView.LayerType.BACKGROUND) {
                        NLEImagePreviewView nLEImagePreviewView4 = this.LIZ.g;
                        if (nLEImagePreviewView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                            nLEImagePreviewView4 = null;
                        }
                        nLEImagePreviewView4.getClass();
                        if (nLEImagePreviewView4.LIZLLL()) {
                            float[] fArr = new float[8];
                            NLEImage nLEImage = nLEImagePreviewView4.b;
                            if (nLEImage != null && nLEImage.LJ(str, fArr) == 0) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(nLEImagePreviewView4.e, new int[2]);
                                int i = 0;
                                do {
                                    fArr[i] = fArr[i] + r4[i % 2];
                                    i++;
                                } while (i < 8);
                                C739260SsT c739260SsT2 = this.LIZ.f13123m;
                                if (c739260SsT2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mLayerBubbleManager");
                                    c739260SsT2 = null;
                                }
                                if (layerTypeLIZJ == NLEImagePreviewView.LayerType.TEXT) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Point point = new Point((int) e.getRawX(), (int) e.getRawY());
                                c739260SsT2.getClass();
                                c739260SsT2.LIZ();
                                if (z) {
                                    c735700Smj = c739260SsT2.LIZIZ;
                                } else {
                                    c735700Smj = c739260SsT2.LIZJ;
                                }
                                c739260SsT2.LIZ = new C739290SsW(str, c735700Smj);
                                if (fArr.length == 8) {
                                    float degrees = (float) Math.toDegrees((float) Math.atan((fArr[7] - fArr[5]) / (fArr[6] - fArr[4])));
                                    float f = 2;
                                    float f2 = (fArr[2] + fArr[6]) / f;
                                    float f3 = (fArr[1] + fArr[5]) / f;
                                    double d = 2;
                                    float fSqrt = (float) Math.sqrt(((float) Math.pow(r3 - fArr[4], d)) + ((float) Math.pow(fArr[7] - fArr[5], d)));
                                    float fSqrt2 = (float) Math.sqrt(((float) Math.pow(fArr[6] - fArr[0], d)) + ((float) Math.pow(fArr[7] - fArr[1], d)));
                                    RectF rectF = new RectF((-fSqrt) / 2.0f, fSqrt2 / 2.0f, fSqrt / 2.0f, (-fSqrt2) / 2.0f);
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(90.0f);
                                    matrix.postTranslate(f2, f3);
                                    matrix.mapRect(rectF);
                                    Pair pair = TuplesKt.to(rectF, Float.valueOf(degrees - 90));
                                    if (pair != null) {
                                        RectF rectF2 = (RectF) pair.getFirst();
                                        float fFloatValue = ((Number) pair.getSecond()).floatValue();
                                        C739290SsW c739290SsW = c739260SsT2.LIZ;
                                        Intrinsics.checkNotNull(c739290SsW);
                                        c739290SsW.LIZIZ.LIZLLL(rectF2, point.x, point.y, fFloatValue, 0.0f, false);
                                        c739260SsT2.LIZLLL.postDelayed(c739260SsT2.LJ, PageSessionHandleDelay.DEFAULT);
                                    }
                                }
                                ImageTemplateParams imageTemplateParamsLIZ = this.LIZ.b.LIZ();
                                NLEImagePreviewView nLEImagePreviewView5 = this.LIZ.g;
                                if (nLEImagePreviewView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                                    nLEImagePreviewView5 = null;
                                }
                                TemplateData curTemplateData = nLEImagePreviewView5.getCurTemplateData();
                                if (curTemplateData != null) {
                                    templateId = curTemplateData.getTemplateId();
                                } else {
                                    templateId = null;
                                }
                                MobHelper.LJIIJ(imageTemplateParamsLIZ, layerTypeLIZJ, templateId);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                C739260SsT c739260SsT3 = this.LIZ.f13123m;
                if (c739260SsT3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayerBubbleManager");
                    c739260SsT3 = null;
                }
                c739260SsT3.LIZ();
            }

            @Override // X.InterfaceC2384541IGb
            public final void LIZ(String str, boolean z, boolean z2, boolean z3) {
                if (str != null) {
                    String templateId = null;
                    if (!z3 && !z2) {
                        if (z) {
                            ImageTemplateParams imageTemplateParamsLIZ = this.LIZ.b.LIZ();
                            NLEImagePreviewView nLEImagePreviewView3 = this.LIZ.g;
                            if (nLEImagePreviewView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                                nLEImagePreviewView3 = null;
                            }
                            TemplateData curTemplateData = nLEImagePreviewView3.getCurTemplateData();
                            if (curTemplateData != null) {
                                templateId = curTemplateData.getTemplateId();
                            }
                            MobHelper.LJIIL(imageTemplateParamsLIZ, templateId);
                            return;
                        }
                        return;
                    }
                    ImageTemplateParams imageTemplateParamsLIZ2 = this.LIZ.b.LIZ();
                    NLEImagePreviewView nLEImagePreviewView4 = this.LIZ.g;
                    if (nLEImagePreviewView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPvPreview");
                        nLEImagePreviewView4 = null;
                    }
                    TemplateData curTemplateData2 = nLEImagePreviewView4.getCurTemplateData();
                    if (curTemplateData2 != null) {
                        templateId = curTemplateData2.getTemplateId();
                    }
                    MobHelper.LJIIJJI(imageTemplateParamsLIZ2, templateId);
                }
            }
        });
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlInputMainContainer");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJLIL(), R.id.lku), this);
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvCancel");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        TextView textView3 = this.l;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvSave");
        } else {
            textView = textView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        C714280RtH c714280RtH = (C714280RtH) this.e.getValue(this, w[2]);
        c714280RtH.getClass();
        c714280RtH.LIZ.add(this);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (bundle != null) {
            C772500UBx c772500UBx = this.b;
            c772500UBx.getClass();
            c772500UBx.c = (EditDataHolder) bundle.getSerializable("key_restore_edit_data_holder");
            c772500UBx.d = bundle.getString("key_init_img_template_id");
            c772500UBx.e = bundle.getBoolean("key_has_layer_edited");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e63, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
