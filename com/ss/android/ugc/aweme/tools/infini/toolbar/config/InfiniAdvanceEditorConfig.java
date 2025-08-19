package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C0SPH;
import X.C0SS4;
import X.C0SS6;
import X.C0TWZ;
import X.C0UC9;
import X.C0UCM;
import X.C0UD0;
import X.C1DRD;
import X.C425560Gff;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C765500Tth;
import X.InterfaceC1386040m3z;
import X.InterfaceC418310GLq;
import X.InterfaceC715990Rw2;
import X.InterfaceC771620U8n;
import Y.ACListenerS544S0100000_17;
import Y.AObjectS155S0100000_17;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bean.ShowEditorFrom;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAdvanceEditorConfig;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniAdvanceEditorConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] E;
    public InfiniResourceMode A;
    public final AObjectS155S0100000_17 B;
    public final AObjectS155S0100000_17 C;
    public final Lazy D;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13555m;
    public final AbstractC2274651Dts n;
    public final boolean o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13556t;
    public final C680150QfK u;
    public final C680150QfK v;
    public final C680160QfL w;
    public final C680160QfL x;
    public final C680160QfL y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112133;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083329;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112133;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13555m;
    }

    public final CreationData LJJJJI() {
        return (CreationData) this.v.getValue(this, E[6]);
    }

    public final InfiniWindowsPreviewApi LJJJJIZL() {
        return (InfiniWindowsPreviewApi) this.q.getValue(this, E[1]);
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
    public final void LJIIL() {
        LJJJJIZL().Ec().observe(this.n, (Observer) this.D.getValue());
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.B);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.C);
        }
        this.n.getLifecycle().addObserver(C0SS4.a);
    }

    public final void LJJJJJL() {
        C680150QfK c680150QfK = this.u;
        KProperty<?>[] kPropertyArr = E;
        if (((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[5])).r5().getData().getMode() == InfiniPackMode.SINGLE_IMAGE) {
            return;
        }
        LJJJJ(false);
        InterfaceC771620U8n interfaceC771620U8n = (InterfaceC771620U8n) this.w.getValue(this, kPropertyArr[7]);
        if (interfaceC771620U8n != null) {
            interfaceC771620U8n.AN0();
        }
        C0SPH c0sph = (C0SPH) this.p.getValue(this, kPropertyArr[0]);
        if (c0sph != null) {
            c0sph.XB0(ShowEditorFrom.TOOLBAR);
        }
        CreationData creationDataLJJJJI = LJJJJI();
        Intrinsics.checkNotNullParameter(creationDataLJJJJI, "<this>");
        if (creationDataLJJJJI.getPublishModel().getChapter() != null) {
            Intrinsics.checkNotNull(creationDataLJJJJI.getPublishModel().getChapter());
            if (!r0.getChapterDetails().isEmpty()) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118c46, C765500Tth.LIZIZ());
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "infiniAdvanceEditorApi", "getInfiniAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "fragmentActivity", "getFragmentActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "infiniEffectApi", "getInfiniEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/InfiniEffectApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "audioEffectApi", "getAudioEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/audioeffect/InfiniAudioEffectApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "userGuideApi", "getUserGuideApi()Lcom/ss/android/ugc/aweme/tools/infini/guide/InfiniUserGuideApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "oneClickFilmSlideApi", "getOneClickFilmSlideApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/slide/OneClickFilmSlideApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniAdvanceEditorConfig.class, "aiCreationNewApi", "getAiCreationNewApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        Intent intent;
        if (CreationReviewerExtKt.LJLLLL(LJJJJI())) {
            return false;
        }
        if (((CreationReviewerExtKt.LLLLLLLLLL(LJJJJI()) || CreationReviewerExtKt.LLLFF(LJJJJI()) || LJJJJI().getEditContextModel().getContainbackgroundvideo() || LJJJJI().getEditContextModel().getShootMode() == 13 || CreationReviewerExtKt.LLLF(LJJJJI()) || LJJJJI().getEditorData().isSingleImage() || ((CreationReviewerExtKt.LLZLL(LJJJJI()) && (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) LJJJJIZL().r5().getData().getOriginDataList())).getType() != InfiniResourceMode.VIDEO || CreationReviewerExtKt.LLLLLLLLL(LJJJJI()) || CreationReviewerExtKt.LLJL(LJJJJI()))) || CreationReviewerExtKt.LLJJI(LJJJJI()) || CreationReviewerExtKt.LLD(LJJJJI()) || CreationReviewerExtKt.LLLLIL(LJJJJI()) || LJJJJJ() != InfiniResourceMode.VIDEO || C0TWZ.LIZJ(LJJJJI().getLivePhotoModel()) || InfiniPackDataReviewerExtKt.LJJJJLL(LJJJJIZL().r5().getData()) || CreationReviewerExtKt.LLLLLLJ(LJJJJI(), null))) && ((intent = LJI().getIntent()) == null || !intent.getBooleanExtra("extra_smart_video_show_cut_video", false))) || !this.z) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode LJJJJJ() {
        /*
            r4 = this;
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "advance_crash_fix_enable"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r3 = 1
            boolean r0 = r2.getBooleanValue(r3, r1, r0, r3)
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.LJJJJIZL()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            java.util.List r0 = r0.getOriginDataList()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            return r0
        L28:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.LJJJJIZL()
            X.0Tfu r0 = r0.Ae()
            java.util.List r0 = r0.LJJIJLIJ()
            int r0 = r0.size()
            if (r0 <= r3) goto L55
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.LJJJJIZL()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            java.util.List r0 = r0.getOriginDataList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r2 = r0.getType()
        L54:
            return r2
        L55:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.LJJJJIZL()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            java.util.List r0 = r0.getOriginDataList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = r0.getType()
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r2 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            if (r0 == r2) goto L54
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.LJJJJIZL()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            java.util.List r0 = r0.getOriginDataList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r1 = r0.getType()
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.IMAGE
            if (r1 != r0) goto L54
            X.0QfL r2 = r4.y
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAdvanceEditorConfig.E
            r0 = 9
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r4, r0)
            X.0GLq r0 = (X.InterfaceC418310GLq) r0
            if (r0 == 0) goto Lce
            boolean r0 = r0.isSuccess()
            if (r0 != r3) goto Lce
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LJJJJI()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLJJ(r0)
            if (r0 == 0) goto Lce
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.LJJJJIZL()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            java.util.List r1 = r0.getOriginDataList()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Ld8
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld8
        Lce:
            r3 = 0
        Lcf:
            boolean r0 = r4.o
            if (r0 != 0) goto Lf1
            if (r3 != 0) goto Lf1
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r2 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.IMAGE
            return r2
        Ld8:
            java.util.Iterator r2 = r1.iterator()
        Ldc:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r1 = r0.getType()
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            if (r1 != r0) goto Ldc
            goto Lcf
        Lf1:
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r2 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAdvanceEditorConfig.LJJJJJ():com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode");
    }

    public final void LJJJJ(boolean z) {
        C680150QfK c680150QfK = this.u;
        KProperty<?>[] kPropertyArr = E;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[5])).r5().getEditor().LJI().LJIJJ();
        if (z) {
            C0SS6 c0ss6 = (C0SS6) this.s.getValue(this, kPropertyArr[3]);
            if (c0ss6 != null) {
                c0ss6.closePanel();
            }
            ((InfiniWindowsPreviewApi) this.u.getValue(this, kPropertyArr[5])).r5().getEditor().LJI().LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        InfiniAudioEffectData audioEffectData;
        super.onClick(view);
        if (CreationReviewerExtKt.p(LJJJJI())) {
            AdvKevaHelper.LIZJ().storeBoolean("need_show_left_filter_new", false);
        }
        if (CreationReviewerExtKt.o(LJJJJI())) {
            AdvKevaHelper.LIZJ().storeBoolean("need_show_left_effect_new", false);
        }
        if (CreationReviewerExtKt.q(LJJJJI())) {
            AdvKevaHelper.LIZJ().storeBoolean("need_show_left_sound_effect_new", false);
        }
        C0SS4.a.hide();
        AdvancedEditMobHelperKt.LIZJ = System.currentTimeMillis();
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            AdvancedEditMobHelperKt.LIZJ = 0L;
            return;
        }
        C680160QfL c680160QfL = this.x;
        KProperty<?>[] kPropertyArr = E;
        C0UC9 c0uc9 = (C0UC9) c680160QfL.getValue(this, kPropertyArr[8]);
        if (c0uc9 != null) {
            c0uc9.fU(true);
        }
        final ACListenerS544S0100000_17 aCListenerS544S0100000_17 = new ACListenerS544S0100000_17(this, 36);
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LJJJJI().getEditorData().getPackData());
        if (infiniPackData != null && (audioEffectData = infiniPackData.getAudioEffectData()) != null && audioEffectData.m971isVoiceConversion()) {
            final boolean z = true;
            Context context = (Context) this.r.getValue(this, kPropertyArr[2]);
            ArrayList arrayList = new ArrayList();
            String string = context.getString(R.string.__res_0x7f11213f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
            String string2 = context.getString(R.string.__res_0x7f11213c);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, string2, null, null, 0, null, null, 62, null);
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f112141, strJoinToString$default);
            c1drd.LIZ(context.getString(R.string.__res_0x7f110cca), null);
            c1drd.LIZIZ(context.getString(R.string.__res_0x7f111e60), new DialogInterface.OnClickListener() { // from class: X.0SS3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (z) {
                        InfiniAdvanceEditorConfig infiniAdvanceEditorConfig = this.a;
                        InterfaceC715990Rw2 interfaceC715990Rw2 = (InterfaceC715990Rw2) infiniAdvanceEditorConfig.f13556t.getValue(infiniAdvanceEditorConfig, InfiniAdvanceEditorConfig.E[4]);
                        if (interfaceC715990Rw2 != null) {
                            interfaceC715990Rw2.LLZLLLL();
                        }
                    }
                    DialogInterface.OnClickListener onClickListener = aCListenerS544S0100000_17;
                    if (onClickListener != null) {
                        onClickListener.onClick(dialogInterface, i);
                    }
                }
            });
            CreativeStyleDialogFactory.LIZ(context, 1211, c1drd).show();
            return;
        }
        LJJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        InterfaceC1386040m3z interfaceC1386040m3z;
        CreationData creationData = LJJJJI();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!ABManager.getInstance().getBooleanValue(true, "studio_show_advance_editor_guide", 31744, true) || (((!CreationReviewerExtKt.p(creationData) || !AdvKevaHelper.LIZJ().getBoolean("need_show_left_filter_new", true)) && ((!CreationReviewerExtKt.o(creationData) || !AdvKevaHelper.LIZJ().getBoolean("need_show_left_effect_new", true)) && (!CreationReviewerExtKt.q(creationData) || !AdvKevaHelper.LIZJ().getBoolean("need_show_left_sound_effect_new", true)))) || smartImageView == null)) {
            return false;
        }
        FragmentActivity activity = LJI();
        Intrinsics.checkNotNullParameter(activity, "activity");
        C425560Gff c425560Gff = C0SS4.b;
        if (c425560Gff != null && (interfaceC1386040m3z = c425560Gff.LIZ) != null && interfaceC1386040m3z.isShowing()) {
            return true;
        }
        C425560Gff c425560Gff2 = C0SS4.b;
        if (c425560Gff2 != null) {
            c425560Gff2.LIZ();
        }
        C425560Gff c425560Gff3 = new C425560Gff(1034);
        C0SS4.b = c425560Gff3;
        c425560Gff3.LIZJ(activity, smartImageView, null, "");
        return true;
    }

    public InfiniAdvanceEditorConfig(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f13555m = diContainer;
        this.n = parentScene;
        this.o = z;
        this.p = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.r = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0SS6.class);
        this.f13556t = C680170QfM.LIZIZ(diContainer, InterfaceC715990Rw2.class);
        this.u = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.v = C680170QfM.LIZ(diContainer, CreationData.class);
        this.w = C680170QfM.LIZIZ(diContainer, InterfaceC771620U8n.class);
        this.x = C680170QfM.LIZIZ(diContainer, C0UD0.class);
        this.y = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.z = true;
        this.A = InfiniResourceMode.NONE;
        this.B = new AObjectS155S0100000_17(this, 62);
        this.C = new AObjectS155S0100000_17(this, 63);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 852));
    }
}
