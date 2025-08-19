package com.ss.android.ugc.aweme.shortvideo.edit.effect;

import X.AbstractViewOnClickListenerC1395280mIt;
import X.C0GU1;
import X.C0GX3;
import X.C0R1K;
import X.C0R66;
import X.C0S1H;
import X.C0S1J;
import X.C0S71;
import X.C1105804Eb;
import X.C1327960kYJ;
import X.C1367360lZr;
import X.C1485805kz;
import X.C1776250wDM;
import X.C1AN8;
import X.C1ANX;
import X.C1AQG;
import X.C1FMM;
import X.C1G59;
import X.C20786516Fo;
import X.C2182511ANa;
import X.C2182521ANb;
import X.C2182531ANc;
import X.C2182571ANg;
import X.C2182711ANu;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C701050RVc;
import X.C713310Rri;
import X.C714970RuO;
import X.C715290Ruu;
import X.C741540Sw9;
import X.C741550SwA;
import X.C741620SwH;
import X.C741630SwI;
import X.C756190Teg;
import X.C841800WtT;
import X.C908020Zcz;
import X.HandlerC285110Azi;
import X.InterfaceC1378630ls2;
import X.InterfaceC2182651ANo;
import X.InterfaceC680210QfQ;
import X.InterfaceC699510RPe;
import X.InterfaceC716520Rwt;
import X.InterfaceC720390S7m;
import X.InterfaceC730710Seg;
import X.InterfaceC734140SkD;
import X.RunnableC2182561ANf;
import X.RunnableC2182611ANk;
import Y.ACListenerS565S0100000_46;
import Y.ACallableS227S0000000_46;
import Y.AObjectS182S0100000_46;
import Y.AObserverS247S0100000_17;
import Y.AObserverS273S0100000_46;
import Y.ARunnableS382S0100000_46;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EditEffectPreferences;
import com.ss.android.ugc.aweme.effect.EffectDataConfig;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.NoScrollViewPager;
import com.ss.android.ugc.aweme.effect.VEEffectSeekLayout;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.setting.EnableShoot3MinOptimize;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.CutVideoReverseVideoGenerator;
import com.ss.android.ugc.aweme.shortvideo.edit.VEReverseVideoGeneratorV2;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.EffectChooseVideoCoverView;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.statusview.AVStatusView;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class EditEffectScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C680150QfK h;
    public final Lazy i;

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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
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

    public final C2182511ANa LLJJIJIIJIL() {
        return (C2182511ANa) this.i.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        QmiHandler.removeCallbacksAndMessages2(LLJJIJIIJIL().LJI, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditEffectScene.class, "videoPublishEditModel", "getVideoPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        C2182511ANa c2182511ANaLLJJIJIIJIL = LLJJIJIIJIL();
        RunnableC2182561ANf runnableC2182561ANf = c2182511ANaLLJJIJIIJIL.LJJIIZ;
        if (runnableC2182561ANf != null) {
            c2182511ANaLLJJIJIIJIL.LJI.post(runnableC2182561ANf);
        }
        RunnableC2182611ANk runnableC2182611ANk = c2182511ANaLLJJIJIIJIL.LJJIIZI;
        if (runnableC2182611ANk != null) {
            c2182511ANaLLJJIJIIJIL.LJI.post(runnableC2182611ANk);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        C1AN8 c1an8;
        C2182571ANg c2182571ANg;
        super.onDestroy();
        C2182511ANa c2182511ANaLLJJIJIIJIL = LLJJIJIIJIL();
        C0S1H c0s1h = c2182511ANaLLJJIJIIJIL.LJJIFFI;
        if (c0s1h != null && (c2182571ANg = c2182511ANaLLJJIJIIJIL.LJJIIJ) != null) {
            c0s1h.LLIIIZ(c2182571ANg);
        }
        if ((c2182511ANaLLJJIJIIJIL.LJIJJLI.getAdapter() instanceof C1AN8) && (c1an8 = (C1AN8) c2182511ANaLLJJIJIIJIL.LJIJJLI.getAdapter()) != null) {
            c1an8.g.dispose();
        }
        C756190Teg c756190Teg = c2182511ANaLLJJIJIIJIL.LJJJJZ;
        if (c756190Teg != null) {
            C0GU1 c0gu1 = c756190Teg.LIZ;
            if (c0gu1 != null) {
                c0gu1.destroy();
            }
            c756190Teg.LIZ = null;
        }
        C741540Sw9 c741540Sw9 = c2182511ANaLLJJIJIIJIL.LJJIJIIJI;
        if (c741540Sw9 != null) {
            c741540Sw9.e.onDestroy();
        }
    }

    public EditEffectScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditEffectViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 16));
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC1378630ls2.class);
        this.f = GamoraAlsExtKt.LIZIZ(this, InterfaceC734140SkD.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC720390S7m.class);
        this.h = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(554));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        long j2;
        super.onActivityCreated(bundle);
        C2182511ANa c2182511ANaLLJJIJIIJIL = LLJJIJIIJIL();
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activityRequireActivity;
        InterfaceC716520Rwt interfaceC716520Rwt = (InterfaceC716520Rwt) this.c.getValue();
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue();
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) this.h.getValue(this, j[0]);
        c2182511ANaLLJJIJIIJIL.LJJIJIL = fragmentActivity;
        c2182511ANaLLJJIJIIJIL.LJII = this;
        c2182511ANaLLJJIJIIJIL.LJJIJL = interfaceC716520Rwt;
        c2182511ANaLLJJIJIIJIL.LJJIJLIJ = interfaceC730710Seg;
        c2182511ANaLLJJIJIIJIL.LIZ = videoPublishEditModel;
        if (fragmentActivity instanceof C0GX3) {
            c2182511ANaLLJJIJIIJIL.LJJJLIIL = (C0GX3) fragmentActivity;
        } else {
            InterfaceC699510RPe uiService = C2268221DjV.LIZ().getUiService();
            FragmentActivity fragmentActivity2 = c2182511ANaLLJJIJIIJIL.LJJIJIL;
            uiService.getClass();
            c2182511ANaLLJJIJIIJIL.LJJJLIIL = C701050RVc.LIZ(fragmentActivity2);
        }
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LJFF(this, fragmentActivity, false));
        QmiHandler.setName2(handlerC285110Azi, "VEEffectHelper_initData_handler");
        c2182511ANaLLJJIJIIJIL.LJJJJL = handlerC285110Azi;
        HandlerC285110Azi handlerC285110Azi2 = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi2, "VEEffectHelper_initData_mSafeHandler");
        c2182511ANaLLJJIJIIJIL.LJI = handlerC285110Azi2;
        c2182511ANaLLJJIJIIJIL.LJJJJJL = c2182511ANaLLJJIJIIJIL.LJJJJLL.Sh();
        c2182511ANaLLJJIJIIJIL.LJJJJJ = c2182511ANaLLJJIJIIJIL.LJJJJLL.getFirstFrameBitmap();
        c2182511ANaLLJJIJIIJIL.LJJIFFI = c2182511ANaLLJJIJIIJIL.LJJJJLL.gi().getValue();
        if (EnableShoot3MinOptimize.enableOptimize() && c2182511ANaLLJJIJIIJIL.LIZ.getEditContextModel().getShootMode() == 14) {
            j2 = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        } else {
            j2 = 60000;
        }
        C1ANX.LIZ = (int) j2;
        final C2182511ANa c2182511ANaLLJJIJIIJIL2 = LLJJIJIIJIL();
        View viewFindViewById = findViewById(R.id.wv_);
        c2182511ANaLLJJIJIIJIL2.LJJIJ = viewFindViewById;
        c2182511ANaLLJJIJIIJIL2.LJJLIIIJILLIZJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.wv3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5393B44"));
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(12.0f));
        c2182511ANaLLJJIJIIJIL2.LJJLIIIJILLIZJL.setBackground(gradientDrawable);
        c2182511ANaLLJJIJIIJIL2.LJJLIIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.wv6);
        c2182511ANaLLJJIJIIJIL2.LJIIIIZZ = (VEEffectSeekLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.hkn);
        c2182511ANaLLJJIJIIJIL2.LJIIIZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.xnc);
        c2182511ANaLLJJIJIIJIL2.LJIIJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.e6n);
        c2182511ANaLLJJIJIIJIL2.LJIIJJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.iv_play);
        c2182511ANaLLJJIJIIJIL2.LJIIL = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.wbs);
        c2182511ANaLLJJIJIIJIL2.LJIILIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id._18k_res_0x7f0ab72f);
        c2182511ANaLLJJIJIIJIL2.LJIILJJIL = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.hkm);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id._4lc_res_0x7f0ac673);
        c2182511ANaLLJJIJIIJIL2.LJIILL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.pw7);
        c2182511ANaLLJJIJIIJIL2.LJIILLIIL = (AVStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.l7m);
        c2182511ANaLLJJIJIIJIL2.LJIIZILJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id._4gq_res_0x7f0ac5b9);
        c2182511ANaLLJJIJIIJIL2.LJIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id._1um_res_0x7f0ab501);
        c2182511ANaLLJJIJIIJIL2.LJIJI = (NoScrollViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.viewpager);
        c2182511ANaLLJJIJIIJIL2.LJIJJ = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.wn6);
        c2182511ANaLLJJIJIIJIL2.LJIJJLI = (EffectChooseVideoCoverView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id.dkh);
        VideoEditView videoEditView = (VideoEditView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2182511ANaLLJJIJIIJIL2.LJJIJ, R.id._4e3_res_0x7f0ac574);
        c2182511ANaLLJJIJIIJIL2.LJIL = videoEditView;
        videoEditView.setFirstFrameVisibleLiveData(c2182511ANaLLJJIJIIJIL2.LJJJJJL);
        c2182511ANaLLJJIJIIJIL2.LJIL.setFirstFrameBitmapLiveData(c2182511ANaLLJJIJIIJIL2.LJJJJJ);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c2182511ANaLLJJIJIIJIL2.LJJIJ, new View.OnTouchListener() { // from class: X.1ANm
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        AbstractViewOnClickListenerC1395280mIt abstractViewOnClickListenerC1395280mIt = new AbstractViewOnClickListenerC1395280mIt() { // from class: X.1ANd
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View view) {
                C2182511ANa c2182511ANa = c2182511ANaLLJJIJIIJIL2;
                C713310Rri c713310Rri = (C713310Rri) c2182511ANa.LIZJ.getValue();
                if (c713310Rri != null && c713310Rri.LJI == 0) {
                    return;
                }
                int id = view.getId();
                if (id == R.id.iv_play) {
                    c2182511ANa.LIZLLL();
                    return;
                }
                if (id == R.id._1um_res_0x7f0ab501) {
                    if (c2182511ANa.LJJJJ.equals(c2182511ANa.LJJJJI) && (c2182511ANa.LJ.getValue() == 0 || ((C714970RuO.LJIIIZ().equals(c2182511ANa.LJ.getValue()) && c2182511ANa.LJJJ == null) || ((C714970RuO) c2182511ANa.LJ.getValue()).equals(c2182511ANa.LJJJ)))) {
                        c2182511ANa.LJJJJIZL = 1;
                        c2182511ANa.LJIILJJIL();
                        c2182511ANa.LJIJJLI();
                        return;
                    }
                    FragmentActivity fragmentActivity3 = c2182511ANa.LJJIJIL;
                    if (fragmentActivity3 == null) {
                        return;
                    }
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZIZ = c2182511ANa.LJJIJIL.getString(R.string.__res_0x7f11258d);
                    c1drd.LIZ(c2182511ANa.LJJIJIL.getString(R.string.__res_0x7f110cca), null);
                    c1drd.LIZIZ(c2182511ANa.LJJIJIL.getString(R.string.__res_0x7f11258c), new ACListenerS565S0100000_46(c2182511ANa, 9));
                    CreativeStyleDialogFactory.LIZ(fragmentActivity3, 1217, c1drd).show();
                    return;
                }
                if (id == R.id._4gq_res_0x7f0ac5b9) {
                    c2182511ANa.LJJJJIZL = 2;
                    c2182511ANa.LJIILJJIL();
                    c2182511ANa.LJIJJLI();
                    c2182511ANa.LJIJ();
                    return;
                }
                if (id != R.id._4lc_res_0x7f0ac673) {
                    return;
                }
                if (c2182511ANa.LJIIIIZZ()) {
                    c2182511ANa.LJIIJ();
                } else {
                    c2182511ANa.LIZLLL();
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2182511ANaLLJJIJIIJIL2.LJIIJJI, abstractViewOnClickListenerC1395280mIt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, abstractViewOnClickListenerC1395280mIt);
        ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AccessibilityDelegateCompat() { // from class: X.0lxs
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (c2182511ANaLLJJIJIIJIL2.LJIIJJI.getVisibility() == 0) {
                    accessibilityNodeInfoCompat.setText(c2182511ANaLLJJIJIIJIL2.LJIIJJI.getContext().getString(R.string.__res_0x7f1185d7));
                } else {
                    accessibilityNodeInfoCompat.setText(c2182511ANaLLJJIJIIJIL2.LJIIJJI.getContext().getString(R.string.__res_0x7f11863a));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2182511ANaLLJJIJIIJIL2.LJIJ, abstractViewOnClickListenerC1395280mIt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2182511ANaLLJJIJIIJIL2.LJIIZILJ, abstractViewOnClickListenerC1395280mIt);
        c2182511ANaLLJJIJIIJIL2.LJJIIJZLJL = ColorUtils.setAlphaComponent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c2182511ANaLLJJIJIIJIL2.LJJIJIL.getResources(), R.color.__res_0x7f061a9c), 204);
        c2182511ANaLLJJIJIIJIL2.LJIIIIZZ.setVideoDuration(c2182511ANaLLJJIJIIJIL2.LJJIFFI.LJJJJI());
        c2182511ANaLLJJIJIIJIL2.LJJII(0, false);
        c2182511ANaLLJJIJIIJIL2.LJIIIIZZ.setNormalColor(0);
        c2182511ANaLLJJIJIIJIL2.LJIIIIZZ.setOverlayColor(c2182511ANaLLJJIJIIJIL2.LJJIIJZLJL);
        AVStatusView aVStatusView = c2182511ANaLLJJIJIIJIL2.LJIILLIIL;
        int i = 1;
        if (aVStatusView != null) {
            C1327960kYJ c1327960kYJLIZ = C1327960kYJ.LIZ(c2182511ANaLLJJIJIIJIL2.LJJIJIL);
            c1327960kYJLIZ.LJ = 1;
            C2268221DjV.LIZ().getUiService().getClass();
            aVStatusView.LIZJ(c1327960kYJLIZ, C1485805kz.LIZ.LIZ);
        }
        C1AQG c1aqg = new C1AQG() { // from class: X.1ANt
            @Override // X.C1AQG
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C1AQG
            public final Effect LIZIZ(Queue<Effect> queue) {
                return null;
            }

            @Override // X.C1AQG
            public final void LIZJ() {
            }
        };
        C741550SwA c741550SwA = new C741550SwA();
        c741550SwA.LIZ = 3;
        c741550SwA.LIZIZ = c1aqg;
        c741550SwA.LIZJ = EffectPlatformExtension.LIZ(C2268221DjV.LIZIZ());
        C1FMM c1fmmLIZ = c741550SwA.LIZ();
        FragmentManager supportFragmentManager = c2182511ANaLLJJIJIIJIL2.LJJIJIL.getSupportFragmentManager();
        FragmentActivity fragmentActivity3 = c2182511ANaLLJJIJIIJIL2.LJJIJIL;
        C741540Sw9 c741540Sw9 = new C741540Sw9(supportFragmentManager, fragmentActivity3, c1fmmLIZ, new EffectDataConfig(fragmentActivity3));
        c2182511ANaLLJJIJIIJIL2.LJJIJIIJI = c741540Sw9;
        c741540Sw9.f = C2268221DjV.LIZ().LJJZZIII().LIZ();
        C2268221DjV.LIZ().LJJJJZ().initDownloadableModel();
        c2182511ANaLLJJIJIIJIL2.LJJIJIIJI.h = !c2182511ANaLLJJIJIIJIL2.LJJIFFI();
        c2182511ANaLLJJIJIIJIL2.LJIJI.setOffscreenPageLimit(1);
        c2182511ANaLLJJIJIIJIL2.LJIJI.setNoScroll(true);
        c2182511ANaLLJJIJIIJIL2.LJIJJ.setDefaultAddTab(false);
        c2182511ANaLLJJIJIIJIL2.LJIJJ.setupWithViewPager(c2182511ANaLLJJIJIIJIL2.LJIJI);
        c2182511ANaLLJJIJIIJIL2.LJIJI.clearOnPageChangeListeners();
        c2182511ANaLLJJIJIIJIL2.LJIJI.addOnPageChangeListener(new C1367360lZr(c2182511ANaLLJJIJIIJIL2.LJIJJ));
        C2182521ANb c2182521ANb = new C2182521ANb(c2182511ANaLLJJIJIIJIL2);
        c2182511ANaLLJJIJIIJIL2.LJJJJZI = c2182521ANb;
        c2182511ANaLLJJIJIIJIL2.LJIJI.addOnPageChangeListener(c2182521ANb);
        EditEffectPreferences editEffectPreferences = (EditEffectPreferences) new C841800WtT().LIZ(CukaieManifest.LIZ(), EditEffectPreferences.class);
        int iLJFF = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJFF();
        if (iLJFF != editEffectPreferences.getResourceVersion(-1)) {
            editEffectPreferences.setResourceVersion(iLJFF);
            C2268221DjV.LIZ().LJJZZI().LIZ();
            Task.callInBackground(new ACallableS227S0000000_46(0));
        }
        c2182511ANaLLJJIJIIJIL2.LJIL(true);
        if (c2182511ANaLLJJIJIIJIL2.LJJJJZ == null) {
            c2182511ANaLLJJIJIIJIL2.LJJJJZ = new C756190Teg();
        }
        c2182511ANaLLJJIJIIJIL2.LJJJJZ.LIZ(new C2182531ANc(c2182511ANaLLJJIJIIJIL2));
        if (c2182511ANaLLJJIJIIJIL2.LIZIZ == null) {
            if (c2182511ANaLLJJIJIIJIL2.LIZ.isMultiVideoEdit()) {
                c2182511ANaLLJJIJIIJIL2.LIZIZ = new CutVideoReverseVideoGenerator(c2182511ANaLLJJIJIIJIL2.LJJIFFI, C0S71.LIZJ(c2182511ANaLLJJIJIIJIL2.LIZ.multiEditVideoRecordData.curMultiEditVideoRecordData), c2182511ANaLLJJIJIIJIL2.LIZ.getPreviewInfo());
            } else if (!c2182511ANaLLJJIJIIJIL2.LIZ.isFastImport() && !c2182511ANaLLJJIJIIJIL2.LIZ.isCutSameVideoType()) {
                c2182511ANaLLJJIJIIJIL2.LIZIZ = new VEReverseVideoGeneratorV2(c2182511ANaLLJJIJIIJIL2.LJJIFFI, c2182511ANaLLJJIJIIJIL2.LIZ.getPreviewInfo());
                C1G59.LIZJ(C1776250wDM.LIZIZ, "generate reverse video ,using old api");
            } else {
                c2182511ANaLLJJIJIIJIL2.LIZIZ = new VEReverseVideoGeneratorV2(c2182511ANaLLJJIJIIJIL2.LJJIFFI, c2182511ANaLLJJIJIIJIL2.LIZ.getPreviewInfo());
                C1G59.LIZJ(C1776250wDM.LIZIZ, "generate reverse video ,using new api");
            }
        }
        c2182511ANaLLJJIJIIJIL2.LJIIJJI.setVisibility(8);
        EffectChooseVideoCoverView effectChooseVideoCoverView = c2182511ANaLLJJIJIIJIL2.LJIJJLI;
        C1105804Eb c1105804Eb = effectChooseVideoCoverView.c;
        if (c1105804Eb != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1105804Eb, null);
            effectChooseVideoCoverView.c.setVisibility(8);
        }
        c2182511ANaLLJJIJIIJIL2.LJIJJLI.setLayoutManager(new LinearLayoutManager(c2182511ANaLLJJIJIIJIL2.LJJIJIL, 0, false));
        if (c2182511ANaLLJJIJIIJIL2.LIZ.isMvThemeVideoType()) {
            c2182511ANaLLJJIJIIJIL2.LJJJJJL.setValue(Boolean.TRUE);
        }
        TimonTransmit.android_view_View_post(c2182511ANaLLJJIJIIJIL2.LJIJJLI, new ARunnableS382S0100000_46(c2182511ANaLLJJIJIIJIL2, 10));
        c2182511ANaLLJJIJIIJIL2.LJIIIIZZ.setOnCursorSeekListener(new C741630SwI(c2182511ANaLLJJIJIIJIL2));
        c2182511ANaLLJJIJIIJIL2.LJJII = new C741620SwH(c2182511ANaLLJJIJIIJIL2);
        C908020Zcz<C713310Rri> c908020ZczHi = c2182511ANaLLJJIJIIJIL2.LJJJJLL.hi();
        c2182511ANaLLJJIJIIJIL2.LIZJ = c908020ZczHi;
        c908020ZczHi.observe(c2182511ANaLLJJIJIIJIL2.LJII, new AObserverS273S0100000_46(c2182511ANaLLJJIJIIJIL2, 7));
        c2182511ANaLLJJIJIIJIL2.LJFF = c2182511ANaLLJJIJIIJIL2.LJJJJLL.ii();
        MutableLiveData<C715290Ruu> previewControl = c2182511ANaLLJJIJIIJIL2.LJJJJLL.getPreviewControl();
        c2182511ANaLLJJIJIIJIL2.LIZLLL = previewControl;
        previewControl.observe(c2182511ANaLLJJIJIIJIL2.LJII, new AObserverS273S0100000_46(c2182511ANaLLJJIJIIJIL2, 8));
        C0S1J<C714970RuO> c0s1jEi = c2182511ANaLLJJIJIIJIL2.LJJJJLL.ei();
        c2182511ANaLLJJIJIIJIL2.LJ = c0s1jEi;
        C714970RuO value = c0s1jEi.getValue();
        if (value != null) {
            String str = value.a;
            str.getClass();
            switch (str.hashCode()) {
                case 49:
                    if (str.equals(ProfileManager.VERSION)) {
                        EffectPointModel effectPointModel = new EffectPointModel();
                        c2182511ANaLLJJIJIIJIL2.LJJIL = effectPointModel;
                        effectPointModel.setType(2);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setStartPoint((int) value.b);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setEndPoint((int) value.c);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setKey(C2182711ANu.LJ().get(i).key);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setName(C2182711ANu.LJ().get(i).name);
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        i = 2;
                        EffectPointModel effectPointModel2 = new EffectPointModel();
                        c2182511ANaLLJJIJIIJIL2.LJJIL = effectPointModel2;
                        effectPointModel2.setType(2);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setStartPoint((int) value.b);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setEndPoint((int) value.c);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setKey(C2182711ANu.LJ().get(i).key);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setName(C2182711ANu.LJ().get(i).name);
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        i = 3;
                        EffectPointModel effectPointModel22 = new EffectPointModel();
                        c2182511ANaLLJJIJIIJIL2.LJJIL = effectPointModel22;
                        effectPointModel22.setType(2);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setStartPoint((int) value.b);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setEndPoint((int) value.c);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setKey(C2182711ANu.LJ().get(i).key);
                        c2182511ANaLLJJIJIIJIL2.LJJIL.setName(C2182711ANu.LJ().get(i).name);
                        break;
                    }
                    break;
            }
        }
        c2182511ANaLLJJIJIIJIL2.LJJJJLI.Zk1().observe(c2182511ANaLLJJIJIIJIL2.LJII, new AObserverS247S0100000_17(c2182511ANaLLJJIJIIJIL2, 2));
        ((LiveData) c2182511ANaLLJJIJIIJIL2.LJJJJLI.k.getValue()).observe(c2182511ANaLLJJIJIIJIL2.LJII, new AObserverS247S0100000_17(c2182511ANaLLJJIJIIJIL2, 1));
        c2182511ANaLLJJIJIIJIL2.LJJJJLL.fi().observe(c2182511ANaLLJJIJIIJIL2.LJII, new AObserverS247S0100000_17(c2182511ANaLLJJIJIIJIL2, 3));
        c2182511ANaLLJJIJIIJIL2.LJJJJLL.n4().observe(c2182511ANaLLJJIJIIJIL2.LJII, new AObserverS247S0100000_17(c2182511ANaLLJJIJIIJIL2, 0));
        c2182511ANaLLJJIJIIJIL2.LJJJJ = c2182511ANaLLJJIJIIJIL2.LJJJJLL.ci();
        ((LiveData) c2182511ANaLLJJIJIIJIL2.LJJJJLI.e.getValue()).observe(c2182511ANaLLJJIJIIJIL2.LJII, new AObserverS273S0100000_46(c2182511ANaLLJJIJIIJIL2, 6));
        c2182511ANaLLJJIJIIJIL2.LJIIJ();
        LLJJIJIIJIL().LJJJLZIJ = new InterfaceC2182651ANo() { // from class: X.1ANj
            @Override // X.InterfaceC2182651ANo
            public final void LIZ() {
                C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.LIZ.c.getValue()).Ll().getValue();
                if (c0s1h != null) {
                    ((InterfaceC720390S7m) this.LIZ.g.getValue()).of(c0s1h.getDuration());
                }
            }
        };
        ((LiveData) LLJJIJIIJIL().LJJJJLI.f.getValue()).observe(this, new AObjectS182S0100000_46(this, 226));
        ((LiveData) LLJJIJIIJIL().LJJJJLI.l.getValue()).observe(this, new AObjectS182S0100000_46(this, 227));
        InterfaceC1378630ls2 interfaceC1378630ls2 = (InterfaceC1378630ls2) this.e.getValue();
        if (interfaceC1378630ls2 != null) {
            interfaceC1378630ls2.AJ0(LLJJIJIIJIL());
        }
        selectNonNullSubscribe((JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene.onActivityCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditEffectState) obj).getSetVideoLength();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 24));
        selectNonNullSubscribe((JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene.onActivityCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditEffectState) obj).getRegenerateReverseVideo();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 136));
        selectNonNullSubscribe((JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene.onActivityCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditEffectState) obj).getEnableTimeEffect();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 137));
        selectNonNullSubscribe((JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene.onActivityCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditEffectState) obj).getRefreshCorerView();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 23));
        selectNonNullSubscribe((JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene.onActivityCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditEffectState) obj).getEffectPointModelStack();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 135));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc0, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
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
