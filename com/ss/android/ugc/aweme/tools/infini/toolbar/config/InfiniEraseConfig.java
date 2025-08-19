package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.C0GLT;
import X.C0RDW;
import X.C0UCM;
import X.C2268221DjV;
import X.C425560Gff;
import X.C513110Jxa;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C760300TlJ;
import X.C760560Tlj;
import X.C768190Ty2;
import X.C768220Ty5;
import X.InterfaceC418310GLq;
import X.InterfaceC419010GOi;
import X.InterfaceC731710SgI;
import X.InterfaceC744940T3x;
import X.InterfaceC753170TZo;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import X.InterfaceC761440Tn9;
import X.InterfaceC761990To2;
import X.InterfaceC764920Tsl;
import X.InterfaceC768210Ty4;
import Y.AObjectS156S0100000_18;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseKV;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class InfiniEraseConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] E;
    public final AObjectS156S0100000_18 A;
    public final AObjectS156S0100000_18 B;
    public final AObjectS156S0100000_18 C;
    public final AObjectS156S0100000_18 D;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13559m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13560t;
    public final C680160QfL u;
    public final C680160QfL v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final AObjectS156S0100000_18 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112c14;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f082684;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112c14;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.ERASE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13559m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.p.getValue(this, E[1]);
    }

    public final InterfaceC761440Tn9 LJJJJI() {
        return (InterfaceC761440Tn9) this.v.getValue(this, E[8]);
    }

    public final InfiniWindowsPreviewApi LJJJJIZL() {
        return (InfiniWindowsPreviewApi) this.r.getValue(this, E[3]);
    }

    public final void LJJJJJ() {
        if (this.y) {
            C425560Gff c425560Gff = C768220Ty5.LIZ;
            if (c425560Gff != null) {
                c425560Gff.LIZIZ();
            }
            this.y = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        if (EditEraseKV.LIZ().getBoolean("aigc_edit_erase_toolbar_guide", false) || !this.w || this.o.getValue(this, E[0]) == null) {
            return false;
        }
        return true;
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
    public final int LJJIII() {
        InfiniPackLivePhotoData livePhotoData;
        Integer numValueOf;
        if (!CreationReviewerExtKt.LLLJL(LJJJJ()) || (livePhotoData = LJJJJIZL().r5().getData().getLivePhotoData()) == null || (numValueOf = Integer.valueOf(livePhotoData.getMode())) == null) {
            return 1;
        }
        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
            return 1;
        }
        return 0;
    }

    public final void LJJJJL() {
        InterfaceC761440Tn9 interfaceC761440Tn9LJJJJI = LJJJJI();
        if (interfaceC761440Tn9LJJJJI != null && interfaceC761440Tn9LJJJJI.YH(LJJJJIZL().r5(), InfiniAIEditConflictType.AI_ERASE)) {
            LIZJ(0, true);
            return;
        }
        if (!C760560Tlj.LIZLLL(LJJJJ(), LJJJJIZL().r5())) {
            LIZJ(0, true);
        } else {
            LIZJ(1, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.ERASE;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.A);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.B);
        }
        LJIIJ().K40().observe(this.n, this.z);
        LJJJJIZL().Yh().observe(this.n, new C513110Jxa(new ALambdaS902S0100000_18(this, 803)));
    }

    public final void LJJJJJL() {
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        CreationData creationDataLJJJJ = LJJJJ();
        C680150QfK c680150QfK = this.q;
        KProperty<?>[] kPropertyArr = E;
        InterfaceC744940T3x interfaceC744940T3xLJJIJ = interfaceC753170TZoLJJIIJ.LJJIJ(creationDataLJJJJ, ((InterfaceC756950Tfu) c680150QfK.getValue(this, kPropertyArr[2])).LJJIJLIJ().indexOf(LJJJJIZL().r5()));
        InterfaceC768210Ty4 interfaceC768210Ty4 = (InterfaceC768210Ty4) this.s.getValue(this, kPropertyArr[4]);
        if (interfaceC768210Ty4 != null) {
            interfaceC768210Ty4.Xa1(new C768190Ty2(this));
        }
        InfiniEditPageMobKt.LJ(interfaceC744940T3xLJJIJ);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEraseConfig.class, "eraserApi", "getEraserApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEraseConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEraseConfig.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEraseConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniEraseConfig.class, "eraseGetSourceApi", "getEraseGetSourceApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseSourceInfoApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniEraseConfig.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniEraseConfig.class, "livePhotoApi", "getLivePhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/livephoto/InfiniLivePhotoApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniEraseConfig.class, "syncAICreationApi", "getSyncAICreationApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniEraseConfig.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!EditEraseSwitch.LIZLLL()) {
            LJJJJJ();
            return false;
        }
        Object objLJII = this.f13559m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).B41(C0GLT.class);
        Object objLJII2 = this.f13559m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC756060TeT interfaceC756060TeT = (InterfaceC756060TeT) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC756060TeT.class);
        if (this.w) {
            if (C760560Tlj.LIZJ(LJJJJ(), LJJJJIZL().r5())) {
                if (C760560Tlj.LIZLLL(LJJJJ(), LJJJJIZL().r5()) && ((interfaceC756060TeT == null || (!interfaceC756060TeT.N91())) && C760560Tlj.LJ(LJJJJ()) && !C760300TlJ.LIZIZ(LJJJJIZL().r5().getData()))) {
                    return true;
                }
            }
        }
        LJJJJJ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        LJJJJJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r9) {
        /*
            r8 = this;
            super.onClick(r9)
            androidx.lifecycle.MutableLiveData r0 = r8.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L31
            int r0 = r0.intValue()
            if (r0 != 0) goto L31
            X.0Tn9 r2 = r8.LJJJJI()
            if (r2 == 0) goto L30
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r8.LJJJJIZL()
            X.0SwN r1 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType r0 = com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType.AI_ERASE
            java.lang.String r1 = r2.Jx(r1, r0)
            if (r1 == 0) goto L30
            androidx.fragment.app.FragmentActivity r0 = r8.LJI()
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r0, r1)
        L30:
            return
        L31:
            X.0QfL r1 = r8.u
            kotlin.reflect.KProperty<java.lang.Object>[] r3 = com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniEraseConfig.E
            r2 = 7
            r0 = r3[r2]
            java.lang.Object r0 = r1.getValue(r8, r0)
            X.0GLq r0 = (X.InterfaceC418310GLq) r0
            r6 = 0
            if (r0 == 0) goto L7e
            boolean r1 = r0.Jk()
            r0 = 1
            if (r1 != r0) goto L7e
        L48:
            r5 = 0
            if (r0 == 0) goto L80
            androidx.fragment.app.FragmentActivity r7 = r8.LJI()
            X.0Qbc r6 = new X.0Qbc
            r6.<init>()
            X.0QfL r1 = r8.u
            r0 = r3[r2]
            java.lang.Object r0 = r1.getValue(r8, r0)
            X.0GLq r0 = (X.InterfaceC418310GLq) r0
            if (r0 == 0) goto L64
            java.lang.String r5 = r0.uz0()
        L64:
            X.0Qbd r0 = r6.LIZ
            r0.LIZ = r5
            X.0QXt r4 = new X.0QXt
            r2 = 0
            r1 = 6
            r0 = 17
            r4.<init>(r0, r2, r1)
            X.0Qbd r0 = r6.LIZ
            r0.LIZJ = r4
            X.0QkT r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZ(r7, r6)
            r0.show()
            return
        L7e:
            r0 = 0
            goto L48
        L80:
            X.0GTt r4 = new X.0GTt
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            if (r0 == 0) goto L92
            X.0JWy r0 = r0.getAccountService()
            if (r0 == 0) goto L92
            boolean r6 = r0.isLogin()
        L92:
            r4.<init>(r6)
            if (r6 != 0) goto Lc0
            X.0GnD r3 = new X.0GnD
            androidx.fragment.app.FragmentActivity r2 = r8.LJI()
            java.lang.String r1 = "video_edit_page"
            r0 = 12
            r3.<init>(r2, r1, r5, r0)
            X.09Aw r2 = com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt.LJ(r4, r3)
            kotlin.jvm.internal.ALambdaS849S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS849S0100000_18
            r0 = 803(0x323, float:1.125E-42)
            r1.<init>(r8, r0)
            com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt.LIZJ(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        Lb4:
            r4.LIZJ = r0
            if (r6 == 0) goto Lbd
            r8.LJJJJJL()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        Lbd:
            r4.LIZIZ = r5
            return
        Lc0:
            r0 = r5
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniEraseConfig.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (this.x) {
            return false;
        }
        if (!EditEraseKV.LIZ().getBoolean("aigc_edit_erase_toolbar_guide", false) && smartImageView != null) {
            FragmentActivity activity = LJI();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!EditEraseKV.LIZ().getBoolean("aigc_edit_erase_toolbar_guide", false)) {
                C425560Gff c425560Gff = C768220Ty5.LIZ;
                if (c425560Gff != null) {
                    c425560Gff.LIZ();
                }
                C425560Gff c425560Gff2 = new C425560Gff(1033);
                C768220Ty5.LIZ = c425560Gff2;
                c425560Gff2.LIZJ(activity, smartImageView, null, "消除笔");
                EditEraseKV.LIZ().storeBoolean("aigc_edit_erase_toolbar_guide", true);
                this.y = true;
                TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0Ty3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJJJJ();
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
        return this.y;
    }

    public InfiniEraseConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13559m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC761990To2.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.r = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC768210Ty4.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.f13560t = C680170QfM.LIZIZ(diContainer, InterfaceC764920Tsl.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.w = true;
        this.z = new AObjectS156S0100000_18(this, 31);
        this.A = new AObjectS156S0100000_18(this, 26);
        this.B = new AObjectS156S0100000_18(this, 30);
        this.C = new AObjectS156S0100000_18(this, 28);
        this.D = new AObjectS156S0100000_18(this, 25);
    }
}
