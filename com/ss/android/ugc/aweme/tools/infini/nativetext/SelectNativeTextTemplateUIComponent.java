package com.ss.android.ugc.aweme.tools.infini.nativetext;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0RVP;
import X.C1020003s3;
import X.C1395410mJ6;
import X.C1395470mJC;
import X.C1395490mJE;
import X.C1395520mJH;
import X.C1DRD;
import X.C2260271DSc;
import X.C2274291DtI;
import X.C2301201Evb;
import X.C2301291Evk;
import X.C620802Nn;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C744300T1l;
import X.InterfaceC1395400mJ5;
import X.InterfaceC1395430mJ8;
import X.InterfaceC1395510mJG;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC739710StC;
import X.InterfaceC739780StJ;
import X.InterfaceC740100Stp;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import Y.AObjectS288S0100000_18;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.setting.NativeTextSwitchPreLoadLimit;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.nativetext.SelectNativeTextTemplateUIComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class SelectNativeTextTemplateUIComponent extends UISlotComponent<InterfaceC1395510mJG, SelectNativeTextTemplateBridgeScene, C2301201Evb, C1395490mJE> implements InterfaceC1395510mJG, InterfaceC1882870yzK, IActionConfig, InterfaceC762870TpS, C0RVP, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public String j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C679470QeE f13439m;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJI() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJIII(String str) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final C2301291Evk LJJLJLI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLIIL(String clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLLILLLL(float f, float f2) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLILZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJILJILJ(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJJIII() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLJLLIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLLII(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZJ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLJL(SlipEffect slipEffect) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLIL() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void cancelEffect() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void d(String str, boolean z) {
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "NativeTextMode";
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void l(Effect effect) {
    }

    @Override // X.C0RVP
    public final void onDownloading(Effect effect, Bundle bundle) {
    }

    @Override // X.C0RVP
    public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
    }

    @Override // X.C0RVP
    public final void onProgress(Effect effect, int i, Bundle bundle) {
    }

    @Override // X.C0RVP
    public final void onSuccess(Effect effect, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void s(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void startMonitorFps(String str) {
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.f13439m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2301201Evb> getDefaultStates() {
        return new ALambdaS881S0100000_50(this, 347);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1395490mJE> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 1009);
    }

    public final InterfaceC739780StJ A0() {
        return (InterfaceC739780StJ) this.c.getValue(this, n[1]);
    }

    public final InterfaceC739710StC B0() {
        return (InterfaceC739710StC) this.d.getValue(this, n[2]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, n[5]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        setState(AFLambdaS387S0000000_29.get$arr$(325));
        super.hide();
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        super.show();
        setState(AFLambdaS387S0000000_29.get$arr$(326));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680160QfL c680160QfL = this.b;
        KProperty<?>[] kPropertyArr = n;
        InterfaceC740100Stp interfaceC740100Stp = (InterfaceC740100Stp) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC740100Stp != null) {
            interfaceC740100Stp.Sb0(true, new InterfaceC1395400mJ5() { // from class: com.ss.android.ugc.aweme.tools.infini.nativetext.SelectNativeTextTemplateUIComponent$initData$1
                @Override // X.InterfaceC1395400mJ5
                public final void onError(String error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // X.InterfaceC1395400mJ5
                public final void onSuccess(List<GenericTemplate> panels) {
                    Intrinsics.checkNotNullParameter(panels, "panels");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = panels.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C1395470mJC((GenericTemplate) it.next()));
                    }
                    this.LIZ.getClass();
                    SelectNativeTextTemplateUIComponent.s0(arrayList, false);
                    this.LIZ.setState(new ALambdaS913S0100000_29(arrayList, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 939));
                    if (this.LIZ.getCreationData().fromDraft()) {
                        this.LIZ.D0();
                    }
                }
            });
        }
        B0().En0().observe(this, new AObjectS288S0100000_18(this, 135));
        ((InterfaceC730710Seg) this.f.getValue(this, kPropertyArr[4])).hf0().waitWhenReady(InterfaceC732660Shp.class, new ALambdaS902S0100000_18(this, 723));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "textApi", "getTextApi()Lcom/ss/android/ugc/aweme/text/TextInputLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "editInputApi", "getEditInputApi()Lcom/ss/android/ugc/aweme/tools/infini/nativetext/EditTextInputApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "nativeTextApi", "getNativeTextApi()Lcom/ss/android/ugc/aweme/tools/infini/nativetext/NativeTextEditApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "draftApi", "getDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(SelectNativeTextTemplateUIComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl8);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final void D0() {
        NativeTextTemplateModel templateItem;
        List<SlipEffect> list = getState().LIZJ;
        InfiniNativeTextData nativeTextData = ((InfiniWindowsPreviewApi) this.e.getValue(this, n[3])).r5().getData().getNativeTextData();
        Long lValueOf = null;
        if (nativeTextData != null) {
            templateItem = nativeTextData.getTemplateItem();
            if (templateItem != null) {
                lValueOf = Long.valueOf(templateItem.getTemplateId());
            }
        } else {
            templateItem = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (templateItem != null && !C1020003s3.LIZIZ(strValueOf)) {
            C1395410mJ6.LIZIZ.put(strValueOf, templateItem);
        }
        int iIntValue = -1;
        if (StringExtKt.isNotNullOrEmpty(strValueOf)) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SlipEffect slipEffect = (SlipEffect) obj;
                if ((slipEffect instanceof C1395470mJC) && Intrinsics.areEqual(((C1395470mJC) slipEffect).LIZ.getEffectId(), strValueOf)) {
                    intRef.element = i;
                }
                i = i2;
            }
            if (intRef.element != -1) {
                setState(new ALambdaS913S0100000_29(intRef, 938));
            }
        }
        UIEvent<Integer> uIEvent = getState().LIZLLL;
        if (uIEvent != null) {
            iIntValue = uIEvent.LIZ.intValue();
        }
        this.k = iIntValue;
        if (iIntValue == 0) {
            E0(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    public final void E0(boolean z) {
        List<SlipEffect> list = getState().LIZJ;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect>");
        List listAsMutableList = TypeIntrinsics.asMutableList(list);
        listAsMutableList.remove(0);
        s0(listAsMutableList, z);
        setState(new ALambdaS913S0100000_29(listAsMutableList, (List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>>) 940));
    }

    public final int z0(String str) {
        int i = 0;
        for (SlipEffect slipEffect : getState().LIZJ) {
            if ((slipEffect instanceof C1395470mJC) && Intrinsics.areEqual(((C1395470mJC) slipEffect).LIZ.getEffectId(), str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJJJJ(int i, SlipEffect slipEffect) {
        IActionConfig.DefaultImpls.onSlotMaskViewClick(this, i, slipEffect);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLIZLLLIL(Long l, String str) {
        IActionConfig.DefaultImpls.mobApplyStepTime(this, str, l);
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        show();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void n(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        A0().LJJLIIIIJ(true);
    }

    public static void s0(List list, boolean z) {
        int i;
        if (z) {
            i = R.drawable.__res_0x7f0833d5;
        } else {
            i = R.drawable.__res_0x7f0833d4;
        }
        list.add(0, new C1395520mJH(i));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLIILIL(int i, SlipEffect slipEffect) {
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String title;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        String str = "";
        if (slipEffect instanceof C1395470mJC) {
            CreationData creationData = getCreationData();
            C1395470mJC c1395470mJC = (C1395470mJC) slipEffect;
            String effectId = c1395470mJC.LIZ.getEffectId();
            Effect effect = c1395470mJC.LIZ;
            if ((effect instanceof GenericTemplate) && (genericTemplate = (GenericTemplate) effect) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (title = genericTemplateModel.getTitle()) != null) {
                str = title;
            }
            NativeTextMobHelper.LJIIJ(creationData, effectId, str);
            return;
        }
        if (!(slipEffect instanceof C1395520mJH)) {
            return;
        }
        NativeTextMobHelper.LJIIJ(getCreationData(), "", "custom");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectNativeTextTemplateUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC740100Stp.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC739780StJ.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC739710StC.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f13439m = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.LOW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.String] */
    public final void t0(boolean z, final Pair pair) {
        List<String> contentOfEachLine;
        NativeTextTemplateModel nativeTextTemplateModel;
        final String id = TimeZone.getDefault().getID();
        new ArrayList().add(pair);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        NativeTextContentData nativeTextContentDataOy = B0().Oy();
        if (nativeTextContentDataOy != null) {
            contentOfEachLine = nativeTextContentDataOy.getContentOfEachLine();
        } else {
            contentOfEachLine = null;
        }
        ?? LJIIZILJ = C744300T1l.LJIIZILJ(contentOfEachLine);
        objectRef.element = LJIIZILJ;
        if (C1395410mJ6.LIZ(LJIIZILJ, (String) pair.getFirst()) && (nativeTextTemplateModel = C1395410mJ6.LIZIZ.get(pair.getFirst())) != null) {
            x0(this, pair, jCurrentTimeMillis, nativeTextTemplateModel, true);
            return;
        }
        if (!NetUtils.LIZJ(C2274291DtI.LJFF(this))) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this), "网络异常，请重试");
            MapModeKtxKt.runOnUiThread(this, 100L, new ALambdaS860S0100000_29(this, 1008));
            return;
        }
        if (((String) objectRef.element).length() > 140 && z && !this.l) {
            this.l = true;
            Context contextLJFF = C2274291DtI.LJFF(this);
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LJIILLIIL = false;
            c2260271DSc.LIZIZ = "输入超过140字";
            c2260271DSc.LIZ = "模板支持140字，超出部分将被隐藏";
            c1drd.LIZIZ("知道了", new DialogInterface.OnClickListener() { // from class: X.0mJD
                /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    objectRef2.element = C1395410mJ6.LIZIZ(objectRef2.element);
                    SelectNativeTextTemplateUIComponent selectNativeTextTemplateUIComponent = this;
                    Ref.ObjectRef<String> objectRef3 = objectRef;
                    Pair<String, String> pair2 = pair;
                    SelectNativeTextTemplateUIComponent.u0(jCurrentTimeMillis, selectNativeTextTemplateUIComponent, id, pair2, objectRef3);
                }
            });
            CreativeStyleDialogFactory.LIZ(contextLJFF, 4041, c1drd).show();
            return;
        }
        objectRef.element = C1395410mJ6.LIZIZ((String) objectRef.element);
        u0(jCurrentTimeMillis, this, id, pair, objectRef);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJI(List<? extends Effect> list, List<String> list2, List<Integer> list3) {
        IActionConfig.DefaultImpls.mobPropSkip(this, list, list2, list3);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLFFF(SlipBottomStatus slipBottomStatus, String str, boolean z) {
        IActionConfig.DefaultImpls.LIZLLL(slipBottomStatus, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a(String str, int i, Effect effect) {
        IActionConfig.DefaultImpls.LIZIZ(effect, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLZLL(SlipEffect slipEffect, Effect effect, C0RVP c0rvp, ApplyEffectConfig config) {
        String title;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String title2;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        Intrinsics.checkNotNullParameter(config, "config");
        String str = "";
        if (slipEffect instanceof C1395470mJC) {
            if (this.k == 0) {
                E0(false);
            }
            C1395470mJC c1395470mJC = (C1395470mJC) slipEffect;
            String effectId = c1395470mJC.LIZ.getEffectId();
            Effect effect2 = c1395470mJC.LIZ;
            if (!(effect2 instanceof GenericTemplate) || (genericTemplate2 = (GenericTemplate) effect2) == null || (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) == null || (title = genericTemplateModel2.getTitle()) == null) {
                title = "";
            }
            t0(true, TuplesKt.to(effectId, title));
            CreationData creationData = getCreationData();
            String effectId2 = c1395470mJC.LIZ.getEffectId();
            Effect effect3 = c1395470mJC.LIZ;
            if ((effect3 instanceof GenericTemplate) && (genericTemplate = (GenericTemplate) effect3) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (title2 = genericTemplateModel.getTitle()) != null) {
                str = title2;
            }
            NativeTextMobHelper.LIZIZ(creationData, effectId2, str);
        } else if ((slipEffect instanceof C1395520mJH) && this.k != 0) {
            B0().Lx(null);
            E0(true);
            this.k = 0;
            NativeTextMobHelper.LIZIZ(getCreationData(), "", "custom");
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLZI(boolean z, View view, float f, int i, int i2) {
        IActionConfig.DefaultImpls.showBubbleView(this, z, view, f, i, i2);
    }

    public static final void x0(SelectNativeTextTemplateUIComponent selectNativeTextTemplateUIComponent, Pair<String, String> pair, long j, NativeTextTemplateModel nativeTextTemplateModel, boolean z) {
        selectNativeTextTemplateUIComponent.k = selectNativeTextTemplateUIComponent.z0(pair.getFirst());
        C620802Nn.LIZ(new ALambdaS554S0200000_29(selectNativeTextTemplateUIComponent, nativeTextTemplateModel, 106));
        NativeTextMobHelper.LJIIJJI(System.currentTimeMillis() - j, pair.getFirst(), z);
        C680150QfK c680150QfK = selectNativeTextTemplateUIComponent.i;
        KProperty<?>[] kPropertyArr = n;
        ((InterfaceC756950Tfu) c680150QfK.getValue(selectNativeTextTemplateUIComponent, kPropertyArr[7])).LIZ(true);
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) selectNativeTextTemplateUIComponent.h.getValue(selectNativeTextTemplateUIComponent, kPropertyArr[6]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.yA0(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u0(final long j, final SelectNativeTextTemplateUIComponent selectNativeTextTemplateUIComponent, String str, final Pair pair, Ref.ObjectRef objectRef) {
        int i;
        String title;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        int i2;
        selectNativeTextTemplateUIComponent.j = String.valueOf(System.currentTimeMillis());
        selectNativeTextTemplateUIComponent.A0().cD0(new ALambdaS860S0100000_29(selectNativeTextTemplateUIComponent, 1007));
        String str2 = (String) objectRef.element;
        int iZ0 = selectNativeTextTemplateUIComponent.z0((String) pair.getFirst());
        int iLimit = NativeTextSwitchPreLoadLimit.limit();
        ArrayList arrayList = new ArrayList();
        List<SlipEffect> list = selectNativeTextTemplateUIComponent.getState().LIZJ;
        ArrayList arrayList2 = null;
        if (!list.isEmpty()) {
            int size = list.size();
            if (iLimit == -1 || (i = iZ0 - iLimit) < 0) {
                i = 0;
            }
            if (iLimit != -1 && (i2 = iLimit + iZ0) <= size) {
                size = i2;
            }
            while (i < size) {
                if (i != iZ0) {
                    SlipEffect slipEffect = list.get(i);
                    if (slipEffect instanceof C1395470mJC) {
                        C1395470mJC c1395470mJC = (C1395470mJC) slipEffect;
                        String effectId = c1395470mJC.LIZ.getEffectId();
                        Effect effect = c1395470mJC.LIZ;
                        if (!(effect instanceof GenericTemplate) || (genericTemplate = (GenericTemplate) effect) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (title = genericTemplateModel.getTitle()) == null) {
                            title = "";
                        }
                        arrayList.add(TuplesKt.to(effectId, title));
                    }
                }
                i++;
            }
            arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!C1395410mJ6.LIZ(str2, (String) ((Pair) next).getFirst())) {
                    arrayList2.add(next);
                }
            }
        }
        InterfaceC740100Stp interfaceC740100Stp = (InterfaceC740100Stp) selectNativeTextTemplateUIComponent.b.getValue(selectNativeTextTemplateUIComponent, n[0]);
        if (interfaceC740100Stp != null) {
            String str3 = selectNativeTextTemplateUIComponent.j;
            Intrinsics.checkNotNull(str3);
            String str4 = (String) objectRef.element;
            Intrinsics.checkNotNull(str);
            interfaceC740100Stp.bJ0(str3, str4, pair, arrayList2, str, selectNativeTextTemplateUIComponent.getCreationData().getEditContextModel().getCreationId(), true, new InterfaceC1395430mJ8() { // from class: X.0mJB
                @Override // X.InterfaceC1395430mJ8
                public final void LIZ(NativeTextTemplateModel item, String sign) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(sign, "sign");
                    this.LIZ.A0().hideLoading();
                    if (!Intrinsics.areEqual(sign, this.LIZ.j)) {
                        return;
                    }
                    SelectNativeTextTemplateUIComponent.x0(this.LIZ, pair, j, item, false);
                }

                @Override // X.InterfaceC1395430mJ8
                public final void onError(String error, String sign) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    Intrinsics.checkNotNullParameter(sign, "sign");
                    if (!Intrinsics.areEqual(sign, this.LIZ.j)) {
                        return;
                    }
                    this.LIZ.A0().hideLoading();
                    CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this.LIZ), "生成失败，请重试");
                    SelectNativeTextTemplateUIComponent selectNativeTextTemplateUIComponent2 = this.LIZ;
                    MapModeKtxKt.runOnUiThread(selectNativeTextTemplateUIComponent2, 100L, new ALambdaS860S0100000_29(selectNativeTextTemplateUIComponent2, 1008));
                }
            });
        }
    }
}
