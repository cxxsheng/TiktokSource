package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C1DRD;
import X.C534950Kri;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC419010GOi;
import X.InterfaceC741680SwN;
import Y.ACListenerS250S0200000_17;
import Y.ACListenerS251S0200000_18;
import Y.ACListenerS545S0100000_18;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class UnifyEditorConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] x;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13570m;
    public final AbstractC2274651Dts n;
    public final boolean o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final C680150QfK r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS288S0100000_18 f13571t;
    public boolean u;
    public final AObjectS288S0100000_18 v;
    public InfiniResourceMode w;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.UNIFY_EDITOR;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13570m;
    }

    public void LJJJJIZL() {
        UnifyEditorMobHelper.LJII("video_edit_page", LJJJJL(), LJJJJJL());
    }

    public final CreationData LJJJJJL() {
        return (CreationData) this.r.getValue(this, x[2]);
    }

    public final InfiniWindowsPreviewApi LJJJJLI() {
        return (InfiniWindowsPreviewApi) this.p.getValue(this, x[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public Float LJJIIJZLJL() {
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
    public int LJJIIZI() {
        int i = C534950Kri.LIZ[this.w.ordinal()];
        if (i == 1 || i != 2) {
            return R.string.__res_0x7f112133;
        }
        return R.string.__res_0x7f1107be;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public int LJJIJIIJI() {
        int i = C534950Kri.LIZ[this.w.ordinal()];
        if (i == 1 || i != 2) {
            return R.drawable.__res_0x7f083329;
        }
        return R.drawable.__res_0x7f083310;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public int LJJJ() {
        int i = C534950Kri.LIZ[this.w.ordinal()];
        if (i == 1 || i != 2) {
            return R.string.__res_0x7f112133;
        }
        return R.string.__res_0x7f1107be;
    }

    public UnifyEditorApi.Function LJJJJL() {
        if (C534950Kri.LIZ[this.w.ordinal()] == 1) {
            return UnifyEditorApi.Function.TRIM;
        }
        return UnifyEditorApi.Function.CROP;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyEditorConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyEditorConfig.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyEditorConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public void LJIIL() {
        Object objLJII = this.f13570m.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InfiniWindowsPreviewApi.class, new ALambdaS901S0100000_17(this, 749));
        MutableLiveData mutableLiveDataBd1 = LJIIJ().bd1(LJJIJIL());
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.f13571t);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(LJJIJIL());
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.v);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public boolean LJJJI() {
        if (CreationReviewerExtKt.LJLLLL(LJJJJJL()) || !this.u) {
            return false;
        }
        if ((CreationReviewerExtKt.LLZLL(LJJJJJL()) && (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) LJJJJLI().r5().getData().getOriginDataList())).getType() != InfiniResourceMode.VIDEO || CreationReviewerExtKt.LLLLLLLLL(LJJJJJL()))) || CreationReviewerExtKt.LLJL(LJJJJJL()) || CreationReviewerExtKt.LLILLL(LJJJJJL()) || CreationReviewerExtKt.LLD(LJJJJJL())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJJJJJ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJJL()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLIILII(r0)
            r2 = 1
            if (r0 == 0) goto Lc
            return r2
        Lc:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJJL()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJZI(r0)
            if (r0 == 0) goto L17
            return r2
        L17:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJJL()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJLLJ(r0)
            if (r0 == 0) goto L22
            return r2
        L22:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJJL()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLJJ(r0)
            if (r0 == 0) goto L2d
            return r2
        L2d:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJJL()
            boolean r1 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLZ(r0)
            r0 = 0
            if (r1 != 0) goto L39
            return r0
        L39:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.LJJJJLI()
            X.0SwN r0 = r0.r5()
            boolean r0 = X.C760580Tll.LJII(r0)
            if (r0 != 0) goto L98
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.LJJJJLI()
            X.0SwN r0 = r0.r5()
            boolean r0 = X.C760580Tll.LJ(r0)
            if (r0 != 0) goto L98
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.LJJJJLI()
            X.0SwN r0 = r0.r5()
            if (r0 != 0) goto Lb7
            r0 = 0
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C759160TjT.LIZLLL(r0)
            if (r0 != 0) goto L98
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJJL()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLLJIL(r0)
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r3.LJJJJLI()
            X.0Tfu r0 = r0.Ae()
            java.util.List r1 = r0.LJJIJLIJ()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L99
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L99
        L8d:
            r0 = 1
        L8e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C759160TjT.LIZLLL(r0)
            if (r0 == 0) goto Lc0
        L98:
            return r2
        L99:
            java.util.Iterator r1 = r1.iterator()
        L9d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r1.next()
            X.0SwN r0 = (X.InterfaceC741680SwN) r0
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLJLI(r0)
            if (r0 != 0) goto L9d
        Lb5:
            r0 = 0
            goto L8e
        Lb7:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLJLI(r0)
            goto L60
        Lc0:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig.LJJJJJ():boolean");
    }

    public final void LJJJJI(InterfaceC741680SwN curPack) {
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        if (LJJJJJ()) {
            LIZJ(0, true);
        } else {
            LIZJ(1, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public void onClick(View view) {
        super.onClick(view);
        if (!LJJJJ(new ACListenerS251S0200000_18(view, this, 6))) {
            LJJJJLL(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJLL(View view) {
        Context context;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            if (LJJJJJ()) {
                if (view != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                CreativeStyleToastFactory.LIZJ(context, "当前效果暂不支持使用剪裁功能");
                return;
            }
            return;
        }
        if (!LJJJJ(new ACListenerS545S0100000_18(this, 23))) {
            C680160QfL c680160QfL = this.q;
            KProperty<?>[] kPropertyArr = x;
            if (c680160QfL.getValue(this, kPropertyArr[1]) != null) {
                UnifyEditorApi unifyEditorApi = (UnifyEditorApi) this.q.getValue(this, kPropertyArr[1]);
                Intrinsics.checkNotNull(unifyEditorApi);
                unifyEditorApi.Ld0(LJJJJL());
                LJJJJIZL();
            }
        }
    }

    public final boolean LJJJJ(DialogInterface.OnClickListener onClickListener) {
        List<InterfaceC741680SwN> listLJJIJLIJ = LJJJJLI().Ae().LJJIJLIJ();
        if (!(listLJJIJLIJ instanceof Collection) || !listLJJIJLIJ.isEmpty()) {
            Iterator<T> it = listLJJIJLIJ.iterator();
            while (it.hasNext()) {
                InfiniAudioEffectData audioEffectData = ((InterfaceC741680SwN) it.next()).getData().getAudioEffectData();
                if (audioEffectData != null && audioEffectData.m971isVoiceConversion()) {
                    FragmentActivity fragmentActivityLJI = LJI();
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZ = LJI().getString(R.string.__res_0x7f112141, LJI().getString(R.string.__res_0x7f11213f));
                    c1drd.LIZ(LJI().getString(R.string.__res_0x7f110cca), null);
                    c1drd.LIZIZ(LJI().getString(R.string.__res_0x7f111e60), new ACListenerS250S0200000_17(this, onClickListener, 3));
                    CreativeStyleDialogFactory.LIZ(fragmentActivityLJI, 1211, c1drd).show();
                    return true;
                }
            }
        }
        return false;
    }

    public UnifyEditorConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13570m = diContainer;
        this.n = parentScene;
        this.o = z;
        this.p = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.q = C680170QfM.LIZIZ(diContainer, UnifyEditorApi.class);
        this.r = C680170QfM.LIZ(diContainer, CreationData.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 809));
        InfiniCropConfig infiniCropConfig = (InfiniCropConfig) this;
        this.f13571t = new AObjectS288S0100000_18(infiniCropConfig, 150);
        this.u = true;
        this.v = new AObjectS288S0100000_18(infiniCropConfig, 152);
        this.w = InfiniResourceMode.NONE;
    }
}
