package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.AbstractC2274651Dts;
import X.AbstractC425590Gfi;
import X.C04DD;
import X.C0RDW;
import X.C0TQY;
import X.C0TSE;
import X.C0U2N;
import X.C0U93;
import X.C0UCM;
import X.C1373490ljk;
import X.C1374920lm3;
import X.C1395010mIS;
import X.C2268221DjV;
import X.C3162014j;
import X.C420420GTt;
import X.C425570Gfg;
import X.C430240GnD;
import X.C430840GoB;
import X.C680160QfL;
import X.C680170QfM;
import X.C705340Rer;
import X.C756070TeU;
import X.C768780Tyz;
import X.InterfaceC1394960mIN;
import X.InterfaceC497690JWy;
import X.InterfaceC756270Teo;
import X.InterfaceC762920TpX;
import X.InterfaceC765020Tsv;
import X.InterfaceC767530Twy;
import Y.AObjectS155S0100000_17;
import Y.AObjectS156S0100000_18;
import Y.AObjectS287S0100000_17;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.music.edit.VolumePromptFrequencyControl;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniShareMsgConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.guide.IMShareMsgGuideManger;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class InfiniShareMsgConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final C04DD A;
    public final AObjectS156S0100000_18 B;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13566m;
    public final AbstractC2274651Dts n;
    public final CreationData o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13567t;
    public final AObjectS155S0100000_17 u;
    public boolean v;
    public final AObjectS155S0100000_17 w;
    public boolean x;
    public final AObjectS155S0100000_17 y;
    public final AObjectS156S0100000_18 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SHARE_MSG;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13566m;
    }

    public final InterfaceC762920TpX LJJJJ() {
        return (InterfaceC762920TpX) this.f13567t.getValue(this, C[4]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        float f;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        return Float.valueOf(f);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (EditToolbarSupportShareMsg.LIZ() && !C0TQY.LJI(this.o) && this.v) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIJLIJ() {
        InterfaceC762920TpX interfaceC762920TpXLJJJJ;
        MutableLiveData mutableLiveDataXf;
        if (C3162014j.LIZ() == 0 || !CreationReviewerExtKt.x0(this.o) || C756070TeU.LIZ() || (interfaceC762920TpXLJJJJ = LJJJJ()) == null || (mutableLiveDataXf = interfaceC762920TpXLJJJJ.Xf()) == null) {
            return false;
        }
        return Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniShareMsgConfig.class, "imShareApi", "getImShareApi()Lcom/ss/android/ugc/aweme/tools/infini/im/InfiniIMShareApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniShareMsgConfig.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniShareMsgConfig.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniShareMsgConfig.class, "socialTextApi", "getSocialTextApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextAdapterRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniShareMsgConfig.class, "quickSaveApi", "getQuickSaveApi()Lcom/ss/android/ugc/aweme/tools/infini/quicksave/InfiniQuickSaveApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        boolean z;
        boolean z2;
        List<C1395010mIS> listLJIIIIZZ;
        List<C1395010mIS> listLJIIIIZZ2;
        if (VolumePromptFrequencyControl.LIZJ) {
            return false;
        }
        Lazy lazy = IMShareMsgGuideManger.LIZ;
        if (IMShareMsgGuideManger.LIZ(CreationReviewerExtKt.LLLZ(this.o))) {
            return false;
        }
        InterfaceC1394960mIN interfaceC1394960mIN = this.d;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ2 = interfaceC1394960mIN.LJIIIIZZ()) != null) {
            Iterator<T> it = listLJIIIIZZ2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C1395010mIS) next).a == OptimizeEditToolbarLocalPosition.SHARE_MSG) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        InterfaceC1394960mIN interfaceC1394960mIN2 = this.d;
        if (interfaceC1394960mIN2 != null && (listLJIIIIZZ = interfaceC1394960mIN2.LJIIIIZZ()) != null) {
            Iterator<T> it2 = listLJIIIIZZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C1395010mIS) next2).a == OptimizeEditToolbarLocalPosition.SAVE_LOCAL) {
                    if (next2 != null) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        if (!z || z2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        MutableLiveData mutableLiveDataXf;
        MutableLiveData mutableLiveDataXf2;
        if (C3162014j.LIZ() == 1 && CreationReviewerExtKt.x0(this.o)) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ = LJJJJ();
            if (interfaceC762920TpXLJJJJ != null && (mutableLiveDataXf2 = interfaceC762920TpXLJJJJ.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf2.getValue(), Boolean.TRUE)) {
                return R.string.__res_0x7f110e40;
            }
            return R.string.__res_0x7f110e45;
        }
        if (C3162014j.LIZ() == 2 && CreationReviewerExtKt.x0(this.o)) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ2 = LJJJJ();
            if (interfaceC762920TpXLJJJJ2 != null && (mutableLiveDataXf = interfaceC762920TpXLJJJJ2.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE)) {
                return R.string.__res_0x7f110e40;
            }
            return R.string.__res_0x7f110e43;
        }
        return R.string.__res_0x7f110e47;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        MutableLiveData mutableLiveDataXf;
        MutableLiveData mutableLiveDataXf2;
        if (C3162014j.LIZ() == 1 && CreationReviewerExtKt.x0(this.o)) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ = LJJJJ();
            if (interfaceC762920TpXLJJJJ != null && (mutableLiveDataXf2 = interfaceC762920TpXLJJJJ.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf2.getValue(), Boolean.TRUE)) {
                if (C756070TeU.LIZ()) {
                    return -1;
                }
                return R.drawable.__res_0x7f08303d;
            }
            return R.drawable.__res_0x7f08318a;
        }
        if (C3162014j.LIZ() == 2 && CreationReviewerExtKt.x0(this.o)) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ2 = LJJJJ();
            if (interfaceC762920TpXLJJJJ2 != null && (mutableLiveDataXf = interfaceC762920TpXLJJJJ2.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE)) {
                if (C756070TeU.LIZ()) {
                    return -1;
                }
                return R.drawable.__res_0x7f08303d;
            }
            return R.drawable.__res_0x7f083189;
        }
        return R.drawable.__res_0x7f0828ba;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        MutableLiveData mutableLiveDataXf;
        MutableLiveData mutableLiveDataXf2;
        if (C3162014j.LIZ() == 1 && CreationReviewerExtKt.x0(this.o)) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ = LJJJJ();
            if (interfaceC762920TpXLJJJJ != null && (mutableLiveDataXf2 = interfaceC762920TpXLJJJJ.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf2.getValue(), Boolean.TRUE)) {
                return R.string.__res_0x7f110e40;
            }
            return R.string.__res_0x7f110e45;
        }
        if (C3162014j.LIZ() == 2 && CreationReviewerExtKt.x0(this.o)) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ2 = LJJJJ();
            if (interfaceC762920TpXLJJJJ2 != null && (mutableLiveDataXf = interfaceC762920TpXLJJJJ2.Xf()) != null && Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE)) {
                return R.string.__res_0x7f110e40;
            }
            return R.string.__res_0x7f110e43;
        }
        return R.string.__res_0x7f110e47;
    }

    public final boolean LJJJJI() {
        C0U93 c0u93LJ;
        List<C1373490ljk> listLIZIZ;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.r.getValue(this, C[2]);
        if (interfaceC767530Twy != null && (c0u93LJ = C768780Tyz.LJ(interfaceC767530Twy)) != null && (listLIZIZ = c0u93LJ.LIZIZ()) != null && (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty())) {
            for (C1373490ljk c1373490ljk : listLIZIZ) {
                if (c1373490ljk.LIZJ && (c1373490ljk.LIZ instanceof C0UCM)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C705340Rer<Boolean> c705340RerF2;
        C0U93 c0u93LJ;
        C1374920lm3 c1374920lm3LIZJ;
        InterfaceC762920TpX interfaceC762920TpXLJJJJ;
        MutableLiveData mutableLiveDataUG0;
        MutableLiveData mutableLiveDataXf;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SHARE_MSG;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.u);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.w);
        }
        if (C3162014j.LIZ() != 0 && CreationReviewerExtKt.x0(this.o)) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ2 = LJJJJ();
            if (interfaceC762920TpXLJJJJ2 != null && (mutableLiveDataXf = interfaceC762920TpXLJJJJ2.Xf()) != null) {
                mutableLiveDataXf.observe(this.n, this.y);
            }
            if (C756070TeU.LIZ() && (interfaceC762920TpXLJJJJ = LJJJJ()) != null && (mutableLiveDataUG0 = interfaceC762920TpXLJJJJ.UG0()) != null) {
                mutableLiveDataUG0.observe(this.n, this.z);
            }
        }
        C680160QfL c680160QfL = this.r;
        KProperty<?>[] kPropertyArr = C;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LJ = C768780Tyz.LJ(interfaceC767530Twy)) != null && (c1374920lm3LIZJ = c0u93LJ.LIZJ()) != null) {
            c1374920lm3LIZJ.observe(this.n, this.B);
        }
        C0U2N c0u2n = (C0U2N) this.s.getValue(this, kPropertyArr[3]);
        if (c0u2n != null && (c705340RerF2 = c0u2n.F2()) != null) {
            c705340RerF2.observe(this.n, new AObjectS287S0100000_17(this, 146));
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LIZLLL(View view) {
        if (!C756070TeU.LIZ()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(view, 806));
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(View view) {
        if (!C756070TeU.LIZ() && view != null) {
            view.clearAnimation();
            view.startAnimation(SaveLocalExtendedKt.LIZ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            C430840GoB c430840GoB = new C430840GoB();
            c430840GoB.LIZ.putString("shoot_way", this.o.getEditReportModel().getShootWay());
            c430840GoB.LIZ.putString("content_source", CreationReviewerExtKt.LJJIJLIJ(this.o));
            c430840GoB.LIZ.putString("content_type", CreationReviewerExtKt.LJJIL(this.o));
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", "share_btn", c430840GoB.LIZ)), new ALambdaS849S0100000_18(this, 807));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            CreativeMonitorExperiment.LJII("edit_page_share_btn", new ALambdaS901S0100000_17(this, 748));
            InterfaceC756270Teo interfaceC756270Teo = (InterfaceC756270Teo) this.p.getValue(this, C[0]);
            if (interfaceC756270Teo != null) {
                interfaceC756270Teo.S6(false);
            }
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }

    public InfiniShareMsgConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13566m = diContainer;
        this.n = parentScene;
        this.o = (CreationData) diContainer.LJII(null, CreationData.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC756270Teo.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0U2N.class);
        this.f13567t = C680170QfM.LIZIZ(diContainer, InterfaceC762920TpX.class);
        this.u = new AObjectS155S0100000_17(this, 66);
        this.v = true;
        this.w = new AObjectS155S0100000_17(this, 68);
        this.y = new AObjectS155S0100000_17(this, 67);
        this.z = new AObjectS156S0100000_18(this, 22);
        this.A = new C04DD();
        this.B = new AObjectS156S0100000_18(this, 23);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Gfg, X.0Gfi] */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (LJJJJI()) {
            Lazy lazy = IMShareMsgGuideManger.LIZ;
            if (!IMShareMsgGuideManger.LIZ(CreationReviewerExtKt.LLLZ(this.o)) && smartImageView != null) {
                FragmentActivity activity = LJI();
                boolean zLLLZ = CreationReviewerExtKt.LLLZ(this.o);
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!IMShareMsgGuideManger.LIZ(zLLLZ)) {
                    C425570Gfg c425570Gfg = IMShareMsgGuideManger.LIZJ;
                    if (c425570Gfg != null) {
                        c425570Gfg.LIZ();
                    }
                    ?? r2 = new AbstractC425590Gfi() { // from class: X.0Gfg
                        @Override // X.AbstractC425590Gfi
                        public final void LIZJ(FragmentActivity activity2, View icon, View view2, String str) {
                            Intrinsics.checkNotNullParameter(activity2, "activity");
                            Intrinsics.checkNotNullParameter(icon, "icon");
                            InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
                            if (interfaceC1386040m3z != null) {
                                interfaceC1386040m3z.LIZ();
                            }
                            C1386130m48 c1386130m48 = new C1386130m48();
                            C1386110m46 c1386110m46 = c1386130m48.LIZ;
                            c1386110m46.LIZLLL = true;
                            c1386110m46.LJJII = false;
                            c1386110m46.LJIIZILJ = true;
                            c1386110m46.LJ = true;
                            c1386110m46.LIZIZ = PageSessionHandleDelay.DEFAULT;
                            c1386130m48.LIZ(-1);
                            c1386130m48.LIZ.LJIIL = activity2.getString(R.string.__res_0x7f118124);
                            c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity2.getResources(), R.color.TextReverse));
                            c1386130m48.LIZ.LJFF = true;
                            int i = -((int) UIUtils.dip2Px(activity2, 4.0f));
                            C1386110m46 c1386110m462 = c1386130m48.LIZ;
                            c1386110m462.LJI = i;
                            c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0Gfh
                                @Override // X.InterfaceC1386190m4E
                                public final void bubbleDismiss() {
                                    this.LIZ.LIZ = null;
                                }
                            };
                            InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity2, 1603, c1386130m48);
                            interfaceC1386040m3zLIZ.LJIILIIL(icon, 3, true);
                            this.LIZ = interfaceC1386040m3zLIZ;
                        }
                    };
                    IMShareMsgGuideManger.LIZJ = r2;
                    r2.LIZJ(activity, smartImageView, null, "");
                    if (zLLLZ) {
                        ((Keva) IMShareMsgGuideManger.LIZIZ.getValue()).storeBoolean("key_show", true);
                    } else {
                        ((Keva) IMShareMsgGuideManger.LIZ.getValue()).storeBoolean("key_show", true);
                    }
                    this.x = true;
                    TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0Tyu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InfiniShareMsgConfig infiniShareMsgConfig = this.a;
                            if (infiniShareMsgConfig.x) {
                                C425570Gfg c425570Gfg2 = IMShareMsgGuideManger.LIZJ;
                                if (c425570Gfg2 != null) {
                                    c425570Gfg2.LIZIZ();
                                }
                                infiniShareMsgConfig.x = false;
                            }
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                }
            }
        }
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        boolean zAreEqual;
        MutableLiveData mutableLiveDataXf;
        super.LJJJIL(smartImageView, view, view2, view3);
        if (C756070TeU.LIZ()) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJ = LJJJJ();
            if (interfaceC762920TpXLJJJJ != null && (mutableLiveDataXf = interfaceC762920TpXLJJJJ.Xf()) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                if ((smartImageView instanceof ImageView) && smartImageView != null) {
                    smartImageView.setImageDrawable(this.A);
                    return;
                }
                return;
            }
            if (!(smartImageView instanceof ImageView) || smartImageView == null) {
                return;
            }
            smartImageView.setImageResource(LJJIJIIJI());
        }
    }
}
