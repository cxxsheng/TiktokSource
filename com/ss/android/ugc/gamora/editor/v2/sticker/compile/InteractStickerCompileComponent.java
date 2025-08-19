package com.ss.android.ugc.gamora.editor.v2.sticker.compile;

import X.C0RMJ;
import X.C0TMS;
import X.C0U8H;
import X.C1G59;
import X.C418520GMl;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC722080SDz;
import X.InterfaceC734140SkD;
import X.InterfaceC737360SpP;
import X.InterfaceC737570Spk;
import X.InterfaceC737580Spl;
import X.InterfaceC737810Sq8;
import X.InterfaceC738150Sqg;
import X.InterfaceC738620SrR;
import X.InterfaceC738680SrX;
import X.InterfaceC738860Srp;
import X.InterfaceC738870Srq;
import X.InterfaceC739320SsZ;
import Y.AComparatorS70S0000000_17;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.sticker.text.InteractTextStickerUtilsKt;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InteractStickerCompileComponent extends LogicComponent<InterfaceC722080SDz> implements InterfaceC722080SDz, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final InteractStickerCompileComponent h;
    public final String i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, j[2]);
    }

    public final IEditDataDelegate s0() {
        return (IEditDataDelegate) this.f.getValue(this, j[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractStickerCompileComponent.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractStickerCompileComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InteractStickerCompileComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC722080SDz
    public final void yN() {
        C418520GMl tag = C418520GMl.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC738870Srq interfaceC738870Srq = (InterfaceC738870Srq) findReadyComponent(this, InterfaceC738870Srq.class);
        if (interfaceC738870Srq != null) {
            interfaceC738870Srq.lv0(s0());
        }
        PublishModel publishModel = s0().getShortVideoContext().getPublishModel();
        InterfaceC738860Srp interfaceC738860Srp = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC738680SrX.class);
        if (interfaceC738860Srp != null) {
            publishModel.setMentionTextList(CollectionsKt___CollectionsKt.toMutableList((Collection) interfaceC738860Srp.LLJ()));
        }
        InterfaceC738860Srp interfaceC738860Srp2 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC738150Sqg.class);
        if (interfaceC738860Srp2 != null) {
            publishModel.setHashtagTextList(CollectionsKt___CollectionsKt.toMutableList((Collection) interfaceC738860Srp2.LLJ()));
        }
    }

    @Override // X.InterfaceC722080SDz
    public final void compile() {
        List<InteractStickerStruct> listLLD;
        ArrayList arrayList = new ArrayList();
        ALambdaS954S0100000_17 aLambdaS954S0100000_17 = new ALambdaS954S0100000_17(s0().LJLLL().LJ(), 145);
        ALambdaS954S0100000_17 aLambdaS954S0100000_172 = new ALambdaS954S0100000_17(this, 144);
        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) findReadyComponent(this, InterfaceC734140SkD.class);
        if (interfaceC734140SkD != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(InteractTextStickerUtilsKt.LIZJ(CollectionsKt___CollectionsKt.sortedWith(interfaceC734140SkD.Bu0(null), new AComparatorS70S0000000_17(6)), CollectionsKt___CollectionsKt.sortedWith(interfaceC734140SkD.TG(), new AComparatorS70S0000000_17(7)), aLambdaS954S0100000_17, aLambdaS954S0100000_172));
            arrayList.addAll(arrayList2);
        }
        InterfaceC738860Srp interfaceC738860Srp = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC738150Sqg.class);
        if (interfaceC738860Srp != null) {
            arrayList.addAll(interfaceC738860Srp.LLILLIZIL(aLambdaS954S0100000_17, aLambdaS954S0100000_172));
        }
        InterfaceC738860Srp interfaceC738860Srp2 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC738680SrX.class);
        if (interfaceC738860Srp2 != null) {
            arrayList.addAll(interfaceC738860Srp2.LLILLIZIL(aLambdaS954S0100000_17, aLambdaS954S0100000_172));
        }
        InterfaceC738860Srp interfaceC738860Srp3 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC737580Spl.class);
        if (interfaceC738860Srp3 != null) {
            arrayList.addAll(interfaceC738860Srp3.LLILLIZIL(aLambdaS954S0100000_17, aLambdaS954S0100000_172));
        }
        InterfaceC738860Srp interfaceC738860Srp4 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC737810Sq8.class);
        if (interfaceC738860Srp4 != null) {
            arrayList.addAll(interfaceC738860Srp4.LLILLIZIL(aLambdaS954S0100000_17, aLambdaS954S0100000_172));
        }
        InterfaceC738860Srp interfaceC738860Srp5 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC739320SsZ.class);
        if (interfaceC738860Srp5 != null) {
            arrayList.addAll(interfaceC738860Srp5.LLILLIZIL(aLambdaS954S0100000_17, aLambdaS954S0100000_172));
        }
        InterfaceC737360SpP interfaceC737360SpPLJZ = s0().LJZ();
        Object objLJII = this.a.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        arrayList.addAll(interfaceC737360SpPLJZ.LIZJ((FragmentActivity) objLJII));
        InterfaceC738860Srp interfaceC738860Srp6 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC737570Spk.class);
        if (interfaceC738860Srp6 != null) {
            arrayList.addAll(interfaceC738860Srp6.LLILLIZIL(aLambdaS954S0100000_17, aLambdaS954S0100000_172));
        }
        InterfaceC738860Srp interfaceC738860Srp7 = (InterfaceC738860Srp) findReadyComponent(this, C0RMJ.class);
        if (interfaceC738860Srp7 != null) {
            List<InteractStickerStruct> listLLILLIZIL = interfaceC738860Srp7.LLILLIZIL(aLambdaS954S0100000_17, aLambdaS954S0100000_172);
            if (listLLILLIZIL == null) {
                listLLILLIZIL = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listLLILLIZIL);
        }
        List<InteractStickerStruct> listLJIIJJI = s0().LJZ().LJIIJJI();
        if (listLJIIJJI != null) {
            arrayList.addAll(listLJIIJJI);
        }
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) findReadyComponent(this, EditSlideSlipBottomStickerApi.class);
        if (editSlideSlipBottomStickerApi != null) {
            arrayList.addAll(editSlideSlipBottomStickerApi.LLD());
        }
        C0U8H c0u8h = (C0U8H) findReadyComponent(this, C0U8H.class);
        if (c0u8h != null && (listLLD = c0u8h.LLD()) != null) {
            arrayList.addAll(listLLD);
        }
        C418520GMl tag = C418520GMl.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC738870Srq interfaceC738870Srq = (InterfaceC738870Srq) findReadyComponent(this, InterfaceC738870Srq.class);
        if (interfaceC738870Srq != null) {
            interfaceC738870Srq.lv0(s0());
        }
        s0().LJZI(C0TMS.LJIJI(s0().mo829if(), arrayList, InteractTrackPage.TRACK_PAGE_EDIT));
        PublishModel publishModel = s0().getShortVideoContext().getPublishModel();
        InterfaceC738860Srp interfaceC738860Srp8 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC738680SrX.class);
        if (interfaceC738860Srp8 != null) {
            publishModel.setMentionTextList(CollectionsKt___CollectionsKt.toMutableList((Collection) interfaceC738860Srp8.LLJ()));
        }
        InterfaceC738860Srp interfaceC738860Srp9 = (InterfaceC738860Srp) findReadyComponent(this, InterfaceC738150Sqg.class);
        if (interfaceC738860Srp9 != null) {
            publishModel.setHashtagTextList(CollectionsKt___CollectionsKt.toMutableList((Collection) interfaceC738860Srp9.LLJ()));
        }
    }

    public InteractStickerCompileComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZIZ(this, InterfaceC739320SsZ.class);
        this.c = GamoraAlsExtKt.LIZIZ(this, InterfaceC738870Srq.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC738620SrR.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1060));
        C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.f = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.g = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.h = this;
        this.i = "InteractStickerCompileComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
    @Override // X.InterfaceC722080SDz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void EB(com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData r8) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.compile.InteractStickerCompileComponent.EB(com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0150  */
    @Override // X.InterfaceC722080SDz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.model.InteractStickerData g00(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.compile.InteractStickerCompileComponent.g00(java.lang.String):com.ss.android.ugc.aweme.sticker.model.InteractStickerData");
    }
}
