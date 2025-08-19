package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.C0RDW;
import X.C0UCM;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C438850H2q;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C760560Tlj;
import X.C760580Tll;
import X.InterfaceC1374430llG;
import X.InterfaceC419010GOi;
import X.InterfaceC497690JWy;
import X.InterfaceC731710SgI;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import X.InterfaceC761440Tn9;
import X.InterfaceC764340Trp;
import X.InterfaceC764920Tsl;
import X.InterfaceC765020Tsv;
import X.InterfaceC768210Ty4;
import X.InterfaceC768230Ty6;
import X.InterfaceC768240Ty7;
import X.InterfaceC768250Ty8;
import Y.AObjectS156S0100000_18;
import android.app.Application;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.EnhanceBasicCommonConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniAIEnhanceConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] G;
    public final AObjectS156S0100000_18 A;
    public final AObjectS156S0100000_18 B;
    public final AObjectS156S0100000_18 C;
    public final AObjectS156S0100000_18 D;
    public final AObjectS156S0100000_18 E;
    public long F;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13551m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final Lazy q;
    public final Lazy r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13552t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final Lazy w;
    public final Lazy x;
    public boolean y;
    public final AObjectS156S0100000_18 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f118c3a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f118c3a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.AI_ENHANCE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13551m;
    }

    public final InterfaceC768230Ty6 LJJJJI() {
        return (InterfaceC768230Ty6) this.u.getValue(this, G[9]);
    }

    public final CreationData LJJJJIZL() {
        return (CreationData) this.o.getValue(this, G[0]);
    }

    public final InterfaceC768240Ty7 LJJJJJ() {
        return (InterfaceC768240Ty7) this.v.getValue(this, G[10]);
    }

    public final InfiniWindowsPreviewApi LJJJJJL() {
        return (InfiniWindowsPreviewApi) this.p.getValue(this, G[2]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        float f;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            f = 0.3f;
        } else {
            f = 1.0f;
        }
        return Float.valueOf(f);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (!C760580Tll.LJIILIIL(LJJJJJL().r5()) && !LJJJJLI()) {
            return R.drawable.__res_0x7f082716;
        }
        return R.drawable.__res_0x7f082719;
    }

    public final void LJJJJLL() {
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.s.getValue(this, G[3]);
        if (interfaceC761440Tn9 != null && interfaceC761440Tn9.YH(LJJJJJL().r5(), InfiniAIEditConflictType.AI_ENHANCE)) {
            LJJJJ(true);
            return;
        }
        if (!C760560Tlj.LIZLLL(LJJJJIZL(), LJJJJJL().r5())) {
            LJJJJ(true);
        } else {
            LJJJJ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        this.b.observe(this.n, this.C);
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.AI_ENHANCE;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.z);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.A);
        }
        MutableLiveData mutableLiveDataSK0 = LJIIJ().SK0(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataSK0 != null) {
            mutableLiveDataSK0.observe(this.n, this.B);
        }
        Object objLJII = this.f13551m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC764920Tsl.class, new ALambdaS902S0100000_18(this, 800));
        Object objLJII2 = this.f13551m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC761440Tn9.class, new ALambdaS902S0100000_18(this, 801));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        InterfaceC756060TeT interfaceC756060TeT;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 802));
        boolean z = false;
        if (this.y && ((EnhanceBasicCommonConfig) lazy.getValue()).getEnable() && AIEnhanceSwitch.LJ()) {
            if (C760560Tlj.LIZJ(LJJJJIZL(), LJJJJJL().r5())) {
                if (C760560Tlj.LIZLLL(LJJJJIZL(), LJJJJJL().r5()) && (((interfaceC756060TeT = (InterfaceC756060TeT) this.r.getValue()) == null || (!interfaceC756060TeT.N91())) && C760560Tlj.LJ(LJJJJIZL()))) {
                    z = true;
                }
            }
        }
        if (LJJJJLI()) {
            return true;
        }
        return z;
    }

    public final boolean LJJJJLI() {
        InterfaceC768240Ty7 interfaceC768240Ty7LJJJJJ;
        if (!((EnhanceBasicCommonConfig) LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 801)).getValue()).getEnable() || !AIEnhanceSwitch.LJ() || InfiniPackDataReviewerExtKt.LJJJ(LJJJJJL().r5().getData()) || (interfaceC768240Ty7LJJJJJ = LJJJJJ()) == null || !interfaceC768240Ty7LJJJJJ.l01()) {
            return false;
        }
        if (!C760560Tlj.LIZJ(LJJJJIZL(), LJJJJJL().r5())) {
            return false;
        }
        if (!C760560Tlj.LIZLLL(LJJJJIZL(), LJJJJJL().r5())) {
            return false;
        }
        if ((((InterfaceC756060TeT) this.r.getValue()) != null && !(!r0.N91())) || !C760560Tlj.LJ(LJJJJIZL())) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "eraseGetSourceApi", "getEraseGetSourceApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseSourceInfoApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "aiEnhanceApplyApi", "getAiEnhanceApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/AiEnhanceApplyApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "aiEnhancePanelApi", "getAiEnhancePanelApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/panel/AiEnhancePanelApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "cropSupportDataApi", "getCropSupportDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/utils/CropSupportDataApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "aiEnhanceQuickSwitchApi", "getAiEnhanceQuickSwitchApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/quick/AiEnhanceQuickSwitchApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniAIEnhanceConfig.class, "enhanceCompatDraftApi", "getEnhanceCompatDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/draft/EditAiEnhanceCompatDraftApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    public final void LJJJJ(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else if (!C760580Tll.LJIILIIL(LJJJJJL().r5()) && !LJJJJLI()) {
            i = 3;
        } else {
            i = 2;
        }
        LIZJ(i, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJL(Context context) {
        InterfaceC768230Ty6 interfaceC768230Ty6LJJJJI;
        AIEnhancePerfHelper.LIZ("Start: onClick", null);
        boolean z = true;
        if (LJJJJLI()) {
            InterfaceC768240Ty7 interfaceC768240Ty7LJJJJJ = LJJJJJ();
            if (interfaceC768240Ty7LJJJJJ != null) {
                interfaceC768240Ty7LJJJJJ.t81();
            }
            LJIIJ().WA(OptimizeEditToolbarLocalPosition.AI_ENHANCE, 1);
            return;
        }
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        if (!C438850H2q.LIZ(applicationLIZIZ)) {
            CreativeStyleToastFactory.LIZJ(context, "当前网络不可用");
            return;
        }
        if (Intrinsics.areEqual(((EnhanceBasicCommonConfig) this.x.getValue()).getStyle(), "adjust_bar")) {
            InterfaceC768250Ty8 interfaceC768250Ty8 = (InterfaceC768250Ty8) this.f13552t.getValue(this, G[7]);
            if (interfaceC768250Ty8 != null) {
                interfaceC768250Ty8.LJJLIIIJ();
            }
            CreationData creationData = LJJJJIZL();
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            InfiniEditPageMobKt.LIZJ(C2268221DjV.LIZ().LJJIIJ().LJJJI(null, creationData), true);
            return;
        }
        Integer num = (Integer) this.b.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aiEnhanceQuickSwitchApi is Null: ");
        if (LJJJJI() != null) {
            z = false;
        }
        sb.append(z);
        AIEnhancePerfHelper.LIZ(StringBuilderCache.release(sb), null);
        if (num == null) {
            return;
        }
        if (num.intValue() == 3) {
            InterfaceC768230Ty6 interfaceC768230Ty6LJJJJI2 = LJJJJI();
            if (interfaceC768230Ty6LJJJJI2 == null) {
                return;
            }
            interfaceC768230Ty6LJJJJI2.nm0();
            return;
        }
        if (num.intValue() != 2 || (interfaceC768230Ty6LJJJJI = LJJJJI()) == null) {
            return;
        }
        interfaceC768230Ty6LJJJJI.VW();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        String strJx;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) this.s.getValue(this, G[3]);
            if (interfaceC761440Tn9 != null && (strJx = interfaceC761440Tn9.Jx(LJJJJJL().r5(), InfiniAIEditConflictType.AI_ENHANCE)) != null) {
                CreativeStyleToastFactory.LIZJ(LJI(), strJx);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.F < 600) {
            return;
        }
        this.F = jCurrentTimeMillis;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        Context context = null;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", (String) t3, 12)), new ALambdaS543S0200000_18(this, view, 87));
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            if (view != null) {
                context = view.getContext();
            }
            LJJJJL(context);
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AIEnhanceSwitch.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AIEnhanceSwitch.LIZJ();
    }

    public InfiniAIEnhanceConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13551m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.p = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 798));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 799));
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC768210Ty4.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC1374430llG.class);
        this.f13552t = C680170QfM.LIZIZ(diContainer, InterfaceC768250Ty8.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC764340Trp.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC768230Ty6.class);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC768240Ty7.class);
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(669));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 800));
        this.y = true;
        this.z = new AObjectS156S0100000_18(this, 44);
        this.A = new AObjectS156S0100000_18(this, 51);
        this.B = new AObjectS156S0100000_18(this, 49);
        this.C = new AObjectS156S0100000_18(this, 43);
        this.D = new AObjectS156S0100000_18(this, 46);
        this.E = new AObjectS156S0100000_18(this, 41);
    }
}
