package com.ss.android.ugc.aweme.familiar.story.consumers;

import X.AbstractC683410Qka;
import X.C0GWE;
import X.C0GWF;
import X.C0S0W;
import X.C0S0X;
import X.C0S0Y;
import X.C2268221DjV;
import X.C2301931Ewm;
import X.C2301941Ewn;
import X.C2301951Ewo;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C683420Qkb;
import X.C695070R8c;
import X.C701920RYl;
import X.C716270RwU;
import X.C765500Tth;
import X.InterfaceC419010GOi;
import X.InterfaceC420390GTq;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC683390QkY;
import X.InterfaceC690560Qw7;
import X.InterfaceC765020Tsv;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireTabName;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.CameraPrompt;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.gamora.recorder.inspire.InterceptEnterFrom;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FamiliarRecordBegForStayWorker extends AbstractC683410Qka<C683420Qkb> implements InterfaceC680210QfQ {
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f9752t;
    public static final String u;
    public static final String v;
    public final ObjectContainer a;
    public final C0S0Y b;
    public final C0S0Y c;
    public final C0S0Y d;
    public final List<Pair<C0S0Y, Integer>> e;
    public DuxMultiStylePrompt f;
    public final FragmentActivity g;
    public final ShortVideoContext h;
    public final InterfaceC690560Qw7 i;
    public final AwemeRecordControlComponent j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9753m;
    public boolean n;
    public boolean o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        String string = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d1b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        p = string;
        String string2 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d16);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        q = string2;
        r = ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), R.string.__res_0x7f110d18, (Map) null, 2, (Object) null);
        Intrinsics.checkNotNullExpressionValue(C765500Tth.LIZIZ().getString(R.string.__res_0x7f1171b4), "getString(...)");
        String string3 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d1e);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        s = string3;
        String string4 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d1f);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        f9752t = string4;
        String string5 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d10, RecordInspireTabName.LIZ.getValue());
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        u = string5;
        String string6 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d10, C765500Tth.LIZIZ().getString(R.string.__res_0x7f110442));
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        v = string6;
    }

    public final void LIZJ(C683420Qkb c683420Qkb) {
        c683420Qkb.LJ.invoke();
        DuxMultiStylePrompt duxMultiStylePrompt = this.f;
        if (duxMultiStylePrompt != null) {
            duxMultiStylePrompt.LIZJ();
        }
    }

    public FamiliarRecordBegForStayWorker(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C0S0Y(q, Integer.valueOf(R.drawable.__res_0x7f082594), true, null, null, 24);
        String str = u;
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f08258e);
        this.c = new C0S0Y(str, numValueOf, true, null, null, 24);
        this.d = new C0S0Y(v, numValueOf, true, null, null, 24);
        this.e = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(new C0S0Y(p, Integer.valueOf(R.drawable.__res_0x7f082598), false, null, null, 28), 1), new Pair(new C0S0Y(s, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, null, 28), 2), new Pair(new C0S0Y(r, Integer.valueOf(R.drawable.__res_0x7f082596), false, null, null, 28), 4)});
        this.g = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.h = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.i = (InterfaceC690560Qw7) diContainer.LJII(null, InterfaceC690560Qw7.class);
        this.j = (AwemeRecordControlComponent) diContainer.LJII(null, AwemeRecordControlComponent.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 303));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 302));
        this.f9753m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 304));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC683410Qka
    public final boolean LIZ(InterfaceC683390QkY interfaceC683390QkY) {
        Creation creation;
        int i;
        C0S0X c0s0x;
        boolean z;
        C0S0Y c0s0yLIZ;
        String strLIZIZ;
        C0S0Y c0s0yLIZ2;
        C0S0Y c0s0y;
        Pair<Boolean, InterceptEnterFrom> intercept;
        Pair<Boolean, InterceptEnterFrom> intercept2;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        CameraPrompt cameraPrompt;
        C683420Qkb event = (C683420Qkb) interfaceC683390QkY;
        Intrinsics.checkNotNullParameter(event, "event");
        ShortVideoContext shortVideoContext = event.LIZ;
        FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
        if (familiarRecordPageUtil.LIZJ() || Intrinsics.areEqual("replace_music", shortVideoContext.getEditReportModel().getShootWay()) || (((creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (cameraPrompt = feature.getCameraPrompt()) != null && Intrinsics.areEqual(cameraPrompt.getDisableFamiliarBegForStayPrompt(), Boolean.TRUE)) || familiarRecordPageUtil.LJ(C701920RYl.LIZIZ(shortVideoContext, shortVideoContext.LIZLLL()), shortVideoContext.P0, shortVideoContext.L0) || ((shortVideoContext.u1 && !shortVideoContext.b.k) || Intrinsics.areEqual(((Intent) this.a.LJII(null, Intent.class)).getStringExtra("shoot_way"), "album_tab_upload")))) {
            return false;
        }
        DuxMultiStylePrompt duxMultiStylePrompt = this.f;
        if ((duxMultiStylePrompt != null && duxMultiStylePrompt.LIZLLL()) || ((Boolean) this.j.V1.getValue()).booleanValue()) {
            return true;
        }
        if (!((C695070R8c) this.l.getValue()).LJI() && !event.LIZ.LJJIJIIJIL() && !event.LIZ.b.k) {
            i = 3;
        } else {
            i = 1;
        }
        DuxMultiStylePrompt.Style style = DuxMultiStylePrompt.Style.POP_OVER;
        if (style == DuxMultiStylePrompt.Style.ALERT_DIALOG) {
            c0s0x = new C0S0X(f9752t, null, 14);
        } else {
            c0s0x = null;
        }
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0GWF c0gwf = (C0GWF) ((InterfaceC419010GOi) objLJII).B41(C0GWF.class);
        if (c0gwf != null && (intercept2 = c0gwf.getIntercept()) != null && intercept2.getFirst().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.h.b.k) {
            Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0GWF c0gwf2 = (C0GWF) ((InterfaceC419010GOi) objLJII2).B41(C0GWF.class);
            if (c0gwf2 != null && (intercept = c0gwf2.getIntercept()) != null) {
                int i2 = C0GWE.LIZ[intercept.getSecond().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        c0s0y = this.b;
                    } else {
                        c0s0y = this.c;
                    }
                } else {
                    c0s0y = this.d;
                }
            } else {
                c0s0y = this.b;
            }
            c0s0yLIZ = C0S0Y.LIZ(c0s0y, null, new ALambdaS489S0200000_16(this, event, 80), 15);
        } else {
            Object objLJII3 = this.a.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC420390GTq interfaceC420390GTq = (InterfaceC420390GTq) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC420390GTq.class);
            if (interfaceC420390GTq != null && interfaceC420390GTq.DY0()) {
                c0s0yLIZ = C0S0Y.LIZ(this.c, null, new ALambdaS489S0200000_16(this, event, 81), 15);
            } else {
                c0s0yLIZ = C0S0Y.LIZ(this.b, null, new ALambdaS489S0200000_16(this, event, 82), 15);
            }
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c0s0yLIZ);
        this.o = false;
        this.n = false;
        for (Pair<C0S0Y, Integer> pair : this.e) {
            if ((pair.getSecond().intValue() & i) != 0) {
                C0S0Y first = pair.getFirst();
                CharSequence charSequence = first.LIZ;
                if (Intrinsics.areEqual(charSequence, p)) {
                    c0s0yLIZ2 = C0S0Y.LIZ(first, null, new ALambdaS489S0200000_16(this, event, 83), 15);
                } else if (Intrinsics.areEqual(charSequence, r)) {
                    this.n = true;
                    c0s0yLIZ2 = C0S0Y.LIZ(first, null, new ALambdaS489S0200000_16(this, event, 84), 15);
                } else if (Intrinsics.areEqual(charSequence, s)) {
                    this.o = true;
                    c0s0yLIZ2 = C0S0Y.LIZ(first, null, new ALambdaS489S0200000_16(this, event, 85), 15);
                }
                if (c0s0yLIZ2 != null) {
                    listMutableListOf.add(c0s0yLIZ2);
                }
            }
        }
        Pair pair2 = new Pair(new C0S0W(listMutableListOf, c0s0x), style);
        DuxMultiStylePrompt duxMultiStylePromptLIZJ = C716270RwU.LIZJ(this.g, (DuxMultiStylePrompt.Style) pair2.getSecond(), (C0S0W) pair2.getFirst(), event.LIZJ, null);
        this.f = duxMultiStylePromptLIZJ;
        duxMultiStylePromptLIZJ.LJFF(0, 0);
        FamiliarRecordPageUtil.LIZJ.getClass();
        ((IFamiliarToolsServiceProxy) FamiliarRecordPageUtil.LJJ.getValue()).LIZLLL();
        C2301941Ewn c2301941Ewn = C2301941Ewn.LIZ;
        boolean z2 = event.LIZIZ;
        String strLJI = FamiliarRecordPageUtil.LJI(event.LIZ);
        boolean z3 = this.n;
        DuxMultiStylePrompt duxMultiStylePrompt2 = this.f;
        String str = "";
        if (duxMultiStylePrompt2 == null || (strLIZIZ = duxMultiStylePrompt2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        boolean z4 = this.o;
        String shootWay = event.LIZ.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        String str2 = event.LIZ.F;
        Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
        c2301941Ewn.LIZJ(new C2301931Ewm(z2, strLJI, z3, strLIZIZ, ProfileManager.VERSION, z4, new C2301951Ewo(str, str2, UGCMonitor.TYPE_VIDEO, "shoot", "video_shoot_page"), null, 128));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String str, ShortVideoContext shortVideoContext, Function0<Unit> function0) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        try {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            T t3 = 0;
            if (zIsLogin) {
                t2 = 0;
            } else {
                C430840GoB c430840GoB = new C430840GoB();
                String shootWay = shortVideoContext.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = " ";
                }
                c430840GoB.LIZ.putString("shoot_way", shootWay);
                c430840GoB.LIZ.putString("content_source", "shoot");
                c430840GoB.LIZ.putString("content_type", UGCMonitor.TYPE_VIDEO);
                CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(this.g, "video_shoot_page", str, c430840GoB.LIZ)), new ALambdaS847S0100000_16(function0, (Function0<Unit>) 301));
                t2 = Unit.INSTANCE;
            }
            c420420GTt.LIZJ = t2;
            if (zIsLogin) {
                function0.invoke();
                t3 = Unit.INSTANCE;
            }
            c420420GTt.LIZIZ = t3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.sto2.con36.fam41", "chloganddonex", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
