package com.ss.android.ugc.aweme.social.camera.text.component;

import X.C0T0H;
import X.C1376050lns;
import X.C1FTP;
import X.C512330JwK;
import X.C680160QfL;
import X.C680170QfM;
import X.C706770RhA;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC737140Sp3;
import X.InterfaceC740550SuY;
import android.os.Trace;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTextSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class InfiniSocialTextEditTextViewAdapterComponent extends LogicComponent<C0T0H> implements C0T0H, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680160QfL b;
    public ObjectContainer c;
    public final C680160QfL d;
    public int e;
    public int f;
    public boolean g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextEditTextViewAdapterComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC740550SuY z0() {
        ObjectContainer objectContainer = this.c;
        if (objectContainer == null) {
            return null;
        }
        Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        return (InterfaceC740550SuY) ((InterfaceC419010GOi) objLJII).B41(InterfaceC740550SuY.class);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialTextEditTextViewAdapterComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSocialTextEditTextViewAdapterComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void D0() {
        final AppCompatEditText appCompatEditTextKA0;
        InterfaceC740550SuY interfaceC740550SuYZ0 = z0();
        if (interfaceC740550SuYZ0 != null && (appCompatEditTextKA0 = interfaceC740550SuYZ0.kA0()) != null) {
            C1376050lns.LIZIZ(C1FTP.LIZIZ + C1FTP.LIZJ, appCompatEditTextKA0);
            final ALambdaS522S0200000_50 aLambdaS522S0200000_50 = new ALambdaS522S0200000_50(appCompatEditTextKA0, this, 52);
            final ViewTreeObserver viewTreeObserver = appCompatEditTextKA0.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e23
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        boolean zBooleanValue;
                        try {
                            try {
                                if (viewTreeObserver.isAlive()) {
                                    zBooleanValue = aLambdaS522S0200000_50.invoke(appCompatEditTextKA0).booleanValue();
                                } else {
                                    zBooleanValue = true;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.ExtKt$doSthAndSkipPreDraw$1", "com_ss_android_ugc_aweme_social_camera_ExtKt$doSthAndSkipPreDraw$1__onPreDraw$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                C1G59.LJIILIIL(C756860Tfl.LIZIZ, "doOnPreDrawOnce fail e = " + e);
                                if (viewTreeObserver.isAlive()) {
                                    zBooleanValue = true;
                                } else {
                                    zBooleanValue = true;
                                }
                            }
                            if (viewTreeObserver.isAlive()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                            }
                            if (!zBooleanValue) {
                                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077320e23.class.getName());
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("predraw false ");
                                sb.append(strCheckClassName);
                                Trace.beginSection(StringBuilderCache.release(sb));
                                OnPreDrawLancet.cancelCount++;
                                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("predraw false ");
                                sb2.append(strCheckClassName);
                                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                    OnPreDrawLancet.cancelCount = 0;
                                    int i = OnPreDrawLancet.reportCount;
                                    OnPreDrawLancet.reportCount = i + 1;
                                    if (i % ReportExperiment.MASK_REPORT == 0) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("OnPreDrawLancet ");
                                        sb3.append(strCheckClassName);
                                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                    }
                                }
                                Trace.endSection();
                                return zBooleanValue;
                            }
                            OnPreDrawLancet.cancelCount = 0;
                            return zBooleanValue;
                        } catch (Throwable th) {
                            if (viewTreeObserver.isAlive()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                            }
                            throw th;
                        }
                    }
                });
            }
        }
    }

    @Override // X.C0T0H
    public final void LJLLJ() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        MutableLiveData mutableLiveDataZv;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.b.getValue(this, h[0]);
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) != null && (mutableLiveDataZv = textStickerEditApi.zv()) != null) {
            mutableLiveDataZv.observe(this, new C512330JwK(new ALambdaS934S0100000_50(this, 223)));
        }
    }

    public final void u0() {
        Float fValueOf;
        InterfaceC740550SuY interfaceC740550SuYZ0;
        AppCompatEditText appCompatEditTextKA0;
        Log.INSTANCE.d("InfiniSocialTextEditTextViewAdapterComponent", "calScrollListenerEnable call");
        this.g = false;
        InterfaceC740550SuY interfaceC740550SuYZ02 = z0();
        if (interfaceC740550SuYZ02 != null) {
            fValueOf = Float.valueOf(interfaceC740550SuYZ02.La1());
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, 12.0f) && (interfaceC740550SuYZ0 = z0()) != null && (appCompatEditTextKA0 = interfaceC740550SuYZ0.kA0()) != null) {
            TimonTransmit.android_view_View_postDelayed(appCompatEditTextKA0, new Runnable() { // from class: X.1FTR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Log.INSTANCE.d("InfiniSocialTextEditTextViewAdapterComponent", "calScrollListenerEnable set value to true");
                    this.a.g = true;
                }
            }, 500L);
        }
    }

    public final int x0() {
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorSticker sticker;
        FeatureEditorTextSticker textSticker;
        Integer editTextDefaultTextSizeInDp;
        CreationData creationData = (CreationData) this.d.getValue(this, h[1]);
        if (creationData != null && (featureConfig = creationData.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (sticker = feature.getSticker()) != null && (textSticker = sticker.getTextSticker()) != null && (editTextDefaultTextSizeInDp = textSticker.getEditTextDefaultTextSizeInDp()) != null) {
            return editTextDefaultTextSizeInDp.intValue();
        }
        return 33;
    }

    public final int t0() {
        AppCompatEditText appCompatEditTextKA0;
        View view;
        InterfaceC740550SuY interfaceC740550SuYZ0 = z0();
        if (interfaceC740550SuYZ0 == null || (appCompatEditTextKA0 = interfaceC740550SuYZ0.kA0()) == null) {
            return 0;
        }
        Object parent = appCompatEditTextKA0.getParent();
        if (!(parent instanceof ViewGroup) || (view = (View) parent) == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(view.getHeight());
        if (numValueOf.intValue() <= 0) {
            return 0;
        }
        int iIntValue = numValueOf.intValue();
        int i = C1FTP.LIZ;
        Integer numValueOf2 = Integer.valueOf(((iIntValue - C1FTP.LIZIZ) - C1FTP.LIZJ) - C1FTP.LIZLLL);
        if (numValueOf2.intValue() <= 0) {
            return 0;
        }
        int iIntValue2 = numValueOf2.intValue();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calMaxHeight parentHeight = ");
        sb.append(iIntValue);
        sb.append(", maxHeight = ");
        sb.append(iIntValue2);
        log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb));
        return iIntValue2;
    }

    public final int s0() {
        AppCompatEditText appCompatEditTextKA0;
        InterfaceC740550SuY interfaceC740550SuYZ0;
        String strNa;
        InterfaceC740550SuY interfaceC740550SuYZ02 = z0();
        if (interfaceC740550SuYZ02 != null && (appCompatEditTextKA0 = interfaceC740550SuYZ02.kA0()) != null && (interfaceC740550SuYZ0 = z0()) != null && (strNa = interfaceC740550SuYZ0.Na()) != null) {
            int length = strNa.length();
            TextPaint paint = appCompatEditTextKA0.getPaint();
            int iLJIIIZ = C706770RhA.LJIIIZ(appCompatEditTextKA0.getContext());
            int i = C1FTP.LIZ;
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(strNa, 0, length, paint, iLJIIIZ - (C1FTP.LIZ * 2)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(appCompatEditTextKA0.getLineSpacingExtra(), appCompatEditTextKA0.getLineSpacingMultiplier()).setIncludePad(appCompatEditTextKA0.getIncludeFontPadding()).build();
            Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
            Integer numValueOf = Integer.valueOf(staticLayoutBuild.getHeight());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                int paddingTop = appCompatEditTextKA0.getPaddingTop();
                int paddingBottom = appCompatEditTextKA0.getPaddingBottom();
                int i2 = iIntValue + paddingTop + paddingBottom;
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("expectHeight cal textHeight = ");
                sb.append(iIntValue);
                sb.append(", paddingTop = ");
                sb.append(paddingTop);
                sb.append(", paddingBottom = ");
                sb.append(paddingBottom);
                sb.append(", totalHeight = ");
                sb.append(i2);
                log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb));
                return i2;
            }
        }
        return 0;
    }

    public InfiniSocialTextEditTextViewAdapterComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.e = x0();
        this.f = (int) (x0() * 2.6666667f);
    }

    @Override // X.C0T0H
    public final void LLF(ObjectContainer childDiContainer) {
        Intrinsics.checkNotNullParameter(childDiContainer, "childDiContainer");
        this.c = childDiContainer;
        Object objLJII = childDiContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC740550SuY.class, new ALambdaS934S0100000_50(this, 224));
    }

    public final void A0(int i) {
        InterfaceC740550SuY interfaceC740550SuYZ0;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryIncreaseFontSize recursiveDepth = ");
        sb.append(i);
        sb.append(", _________________________________________________________________________");
        log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb));
        if (i <= 20 && (interfaceC740550SuYZ0 = z0()) != null) {
            float fLa1 = interfaceC740550SuYZ0.La1();
            if (fLa1 >= this.e) {
                return;
            }
            int iS0 = s0();
            int iT0 = t0();
            if (iS0 != 0 && iT0 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryIncreaseFontSize expectHeight = ");
                sb2.append(iS0);
                sb2.append(", maxHeight = ");
                sb2.append(iT0);
                log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb2));
                if (iS0 < iT0) {
                    int i2 = ((int) fLa1) + 1;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryIncreaseFontSize, expand nextSize = ");
                    sb3.append(i2);
                    sb3.append(", ____________________________________________________________________");
                    log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb3));
                    this.f = (int) (x0() * 2.6666667f);
                    InterfaceC740550SuY interfaceC740550SuYZ02 = z0();
                    if (interfaceC740550SuYZ02 != null) {
                        interfaceC740550SuYZ02.TS(i2);
                    }
                    A0(i + 1);
                }
            }
        }
    }

    public final void B0(int i) {
        InterfaceC740550SuY interfaceC740550SuYZ0;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryReduceFontSize recursiveDepth = ");
        sb.append(i);
        sb.append(", _________________________________________________________________________");
        log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb));
        if (i <= 20 && (interfaceC740550SuYZ0 = z0()) != null) {
            float fLa1 = interfaceC740550SuYZ0.La1();
            if (fLa1 <= 12.0f) {
                return;
            }
            int iS0 = s0();
            int iT0 = t0();
            if (iS0 != 0 && iT0 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryReduceFontSize expectHeight = ");
                sb2.append(iS0);
                sb2.append(", maxHeight = ");
                sb2.append(iT0);
                sb2.append(", ");
                log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb2));
                if (iS0 > iT0) {
                    int i2 = ((int) fLa1) - 1;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryReduceFontSize, shrink nextSize = ");
                    sb3.append(i2);
                    sb3.append(", ____________________________________________________________________");
                    log.d("InfiniSocialTextEditTextViewAdapterComponent", StringBuilderCache.release(sb3));
                    this.f = i2;
                    InterfaceC740550SuY interfaceC740550SuYZ02 = z0();
                    if (interfaceC740550SuYZ02 != null) {
                        interfaceC740550SuYZ02.TS(i2);
                    }
                    B0(i + 1);
                }
            }
        }
    }
}
