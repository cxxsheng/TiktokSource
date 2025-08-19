package com.ss.android.ugc.aweme.tools.infini.text;

import X.AbstractC740640Suh;
import X.C098S;
import X.C0SIO;
import X.C0SPH;
import X.C0T36;
import X.C0T3P;
import X.C0T3S;
import X.C0U2N;
import X.C2182101ALl;
import X.C2182111ALm;
import X.C513070JxW;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C706770RhA;
import X.C724810SOm;
import X.C731310Sfe;
import X.C733600SjL;
import X.C739640St5;
import X.C740510SuU;
import X.C740890Sv6;
import X.C744300T1l;
import X.InterfaceC1882870yzK;
import X.InterfaceC2182151ALq;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC734140SkD;
import X.InterfaceC734300SkT;
import X.InterfaceC737250SpE;
import X.InterfaceC738050SqW;
import X.InterfaceC738150Sqg;
import X.InterfaceC738680SrX;
import X.InterfaceC740550SuY;
import X.InterfaceC740660Suj;
import X.InterfaceC740880Sv5;
import X.InterfaceC741680SwN;
import X.InterfaceC762350Toc;
import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSizeSlider;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.ab.EnableFixStickerInfoGsonANR;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText;
import com.ss.android.ugc.aweme.text.KeyboardWatcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.text.view.InfiniTextAutomaticErrorCorrectionView;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.ALambdaS7S0000001_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniEditTextPanelTopAreaComponent extends UISlotComponent<InterfaceC740550SuY, C0T3P, C0T3S, C740890Sv6> implements InterfaceC680210QfQ, InterfaceC740550SuY, InterfaceC1882870yzK {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13537t;
    public final ObjectContainer a;
    public final MutableLiveData<InterfaceC738050SqW> b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13538m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final Lazy q;
    public final Function0<C0T3P> r;
    public final AObjectS155S0100000_17 s;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniEditTextPanelTopAreaComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C0T3P> getSceneInstance() {
        return this.r;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0T3S> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 842);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C740890Sv6> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 847);
    }

    @Override // X.InterfaceC740550SuY
    public final AppCompatEditText kA0() {
        return B0().a;
    }

    @Override // X.InterfaceC740550SuY
    public final boolean yi1() {
        return B0().F;
    }

    public final InterfaceC737250SpE A0() {
        return (InterfaceC737250SpE) this.i.getValue(this, f13537t[6]);
    }

    public final C0T3P B0() {
        return (C0T3P) this.q.getValue();
    }

    public final InterfaceC740660Suj D0() {
        return (InterfaceC740660Suj) this.p.getValue(this, f13537t[13]);
    }

    @Override // X.InterfaceC740550SuY
    public final void LJJLIIIJLLLLLLLZ() {
        setState(AFLambdaS373S0000000_17.get$arr$(259));
    }

    @Override // X.InterfaceC740550SuY
    public final String Na() {
        return B0().Na();
    }

    @Override // X.InterfaceC740550SuY
    public final void QQ0() {
        HashTagMentionEditText hashTagMentionEditText = B0().w;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.requestFocus();
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void e1() {
        setState(AFLambdaS373S0000000_17.get$arr$(255));
    }

    @Override // X.InterfaceC740550SuY
    public final void gP0() {
        InfiniTextAutomaticErrorCorrectionView infiniTextAutomaticErrorCorrectionView = B0().A;
        if (infiniTextAutomaticErrorCorrectionView != null) {
            infiniTextAutomaticErrorCorrectionView.getTextCorrectConfig();
        }
    }

    public final CreationData getCreationData() {
        return (CreationData) this.n.getValue(this, f13537t[11]);
    }

    @Override // X.InterfaceC740550SuY
    public final void kZ0() {
        setState(AFLambdaS373S0000000_17.get$arr$(254));
    }

    public final C0SPH s0() {
        return (C0SPH) this.f13538m.getValue(this, f13537t[10]);
    }

    public final InterfaceC740880Sv5 x0() {
        return (InterfaceC740880Sv5) this.e.getValue(this, f13537t[2]);
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.l.getValue(this, f13537t[9]);
    }

    @Override // X.InterfaceC740550SuY
    public final void cL() {
        C0T3P c0t3pB0 = B0();
        FrameLayout frameLayout = c0t3pB0.p;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = c0t3pB0.p;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
    }

    @Override // X.InterfaceC740550SuY
    public final List<String> kP0() {
        HashTagMentionEditText hashTagMentionEditText = B0().z;
        if (hashTagMentionEditText == null) {
            return null;
        }
        TextStickerTextWrap textStickerTextWrapLIZLLL = C744300T1l.LIZLLL(null, hashTagMentionEditText);
        if (!textStickerTextWrapLIZLLL.isValid()) {
            return null;
        }
        return C744300T1l.LJIILL(textStickerTextWrapLIZLLL);
    }

    @Override // X.InterfaceC740550SuY
    public final int zH() {
        int height;
        int height2 = B0().getView().getHeight();
        ConstraintLayout constraintLayout = B0().v;
        if (constraintLayout != null) {
            height = constraintLayout.getHeight();
        } else {
            height = 0;
        }
        return height2 - height;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean E0() {
        Boolean bool;
        C692300Qyv c692300QyvY6;
        CreationData creationData = getCreationData();
        C0SPH c0sphS0 = s0();
        if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null) {
            bool = (Boolean) c692300QyvY6.getValue();
        } else {
            bool = null;
        }
        if (!C739640St5.LIZ(creationData, C098S.LIZIZ(bool)) && !x0().Ev()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC740550SuY
    public final float La1() {
        int editFontSize;
        C0T3P c0t3pB0 = B0();
        if (Intrinsics.areEqual(c0t3pB0.getUiStates().getState().LJIIJ, Boolean.TRUE)) {
            HashTagMentionEditText hashTagMentionEditText = c0t3pB0.w;
            if (hashTagMentionEditText != null) {
                return hashTagMentionEditText.getTextSize();
            }
            editFontSize = C0T3P.I;
        } else {
            HashTagMentionEditText hashTagMentionEditText2 = c0t3pB0.a;
            if (hashTagMentionEditText2 != null) {
                editFontSize = hashTagMentionEditText2.getEditFontSize();
            } else {
                return 0.0f;
            }
        }
        return editFontSize;
    }

    @Override // X.InterfaceC740550SuY
    public final List<TextExtraStruct> if1() {
        C0T3P c0t3pB0 = B0();
        if (Intrinsics.areEqual(c0t3pB0.getUiStates().getState().LJIIJ, Boolean.TRUE)) {
            HashTagMentionEditText hashTagMentionEditText = c0t3pB0.w;
            if (hashTagMentionEditText != null) {
                return hashTagMentionEditText.getTextExtraStructListWithHashTagWithoutListen();
            }
            return null;
        }
        HashTagMentionEditText hashTagMentionEditText2 = c0t3pB0.a;
        if (hashTagMentionEditText2 != null) {
            return hashTagMentionEditText2.getTextExtraStructListWithHashTagWithoutListen();
        }
        return null;
    }

    @Override // X.InterfaceC740550SuY
    public final List<String> jC() {
        List<String> listLJIILL;
        HashTagMentionEditText hashTagMentionEditText = B0().a;
        if (hashTagMentionEditText != null) {
            TextStickerTextWrap textStickerTextWrapLIZLLL = C744300T1l.LIZLLL(null, hashTagMentionEditText);
            if (textStickerTextWrapLIZLLL.isValid() && (listLJIILL = C744300T1l.LJIILL(textStickerTextWrapLIZLLL)) != null) {
                return listLJIILL;
            }
        }
        return CollectionsKt__CollectionsKt.arrayListOf("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Float t0() {
        C731310Sfe c731310Sfe;
        Pair pair = (Pair) z0().Q10().LIZLLL();
        if (pair != null && (c731310Sfe = (C731310Sfe) pair.getSecond()) != null) {
            return Float.valueOf(c731310Sfe.LIZLLL);
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/text/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "infiniEditTextPanelApi", "getInfiniEditTextPanelApi()Lcom/ss/android/ugc/aweme/sticker/DTextStickerEditApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "infiniEditTextPanelBottomAreaApi", "getInfiniEditTextPanelBottomAreaApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/input/InfiniEditTextPanelBottomAreaApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "textStickerApi", "getTextStickerApi()Lcom/ss/android/ugc/aweme/sticker/TextStickerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "hashTagStickerApi", "getHashTagStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/hashtag/HashTagStickerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "mentionStickerApi", "getMentionStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/mention/MentionStickerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "readTextEffectApi", "getReadTextEffectApi()Lcom/ss/android/ugc/aweme/sticker/ReadTextEffectApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "textAudioTrackApi", "getTextAudioTrackApi()Lcom/ss/android/ugc/aweme/sticker/text2/audio/TextAudioTrackApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "socialTextControlApi", "getSocialTextControlApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextAdapterRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniEditTextPanelTopAreaComponent.class, "stickerInterceptApi", "getStickerInterceptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/InfiniEditStickerActionInterceptApiComponent;", 0);
        Reflection.property1(propertyReference1Impl14);
        f13537t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvY6;
        InterfaceC737250SpE interfaceC737250SpEA0;
        C694510R5y c694510R5yJ90;
        super.onCreate();
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = f13537t;
        KeyboardWatcher keyboardWatcher = (KeyboardWatcher) c680160QfL.getValue(this, kPropertyArr[0]);
        if (keyboardWatcher != null) {
            keyboardWatcher.LIZ();
        }
        if (this.o.getValue(this, kPropertyArr[12]) != null && (interfaceC737250SpEA0 = A0()) != null && (c694510R5yJ90 = interfaceC737250SpEA0.j90()) != null) {
            c694510R5yJ90.observe(this, new AObjectS287S0100000_17(this, 142));
        }
        if (C0SIO.LIZ()) {
            z0().Q10().observe(this, new AObjectS287S0100000_17(this, 143));
        }
        if (C724810SOm.LIZ()) {
            C0SPH c0sphS0 = s0();
            if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null) {
                c692300QyvY6.observe(this, new AObjectS287S0100000_17(this, 144));
            }
            if (!C0SIO.LIZ()) {
                z0().Q10().observe(this, new AObjectS287S0100000_17(this, 145));
            }
            Lazy lazy = EnableFixStickerInfoGsonANR.LIZ;
            this.b.observe(this, new C513070JxW(new ALambdaS901S0100000_17(this, 729)));
        }
        InterfaceC740660Suj interfaceC740660SujD0 = D0();
        if (interfaceC740660SujD0 != null) {
            interfaceC740660SujD0.LLF(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Float, Float> u0() {
        int iLJIIIZ;
        int iLJI;
        float f;
        C694510R5y c694510R5yQ10;
        Pair pair;
        C731310Sfe c731310Sfe;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        InterfaceC762350Toc interfaceC762350TocLJJIII;
        PreviewRenderInfo previewInfo;
        InterfaceC741680SwN interfaceC741680SwNR52;
        PackEditorRuntime editor2;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ2;
        InterfaceC762350Toc interfaceC762350TocLJJIII2;
        PreviewRenderInfo previewInfo2;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiZ0 = z0();
        if (infiniWindowsPreviewApiZ0 != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApiZ0.r5()) != null && (editor2 = interfaceC741680SwNR52.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ2 = editor2.LJIIJ()) != null && (interfaceC762350TocLJJIII2 = iNLEMainTrackEditorRuntimeLJIIJ2.LJJIII()) != null && (previewInfo2 = interfaceC762350TocLJJIII2.getPreviewInfo()) != null) {
            iLJIIIZ = previewInfo2.getCanvasWidthOnSurface();
        } else {
            iLJIIIZ = C706770RhA.LJIIIZ(B0().getView().getContext());
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiZ02 = z0();
        if (infiniWindowsPreviewApiZ02 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiZ02.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null && (interfaceC762350TocLJJIII = iNLEMainTrackEditorRuntimeLJIIJ.LJJIII()) != null && (previewInfo = interfaceC762350TocLJJIII.getPreviewInfo()) != null) {
            iLJI = previewInfo.getCanvasHeightOnSurface();
        } else {
            iLJI = C706770RhA.LJI(B0().getView().getContext());
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiZ03 = z0();
        if (infiniWindowsPreviewApiZ03 != null && (c694510R5yQ10 = infiniWindowsPreviewApiZ03.Q10()) != null && (pair = (Pair) c694510R5yQ10.LIZLLL()) != null && (c731310Sfe = (C731310Sfe) pair.getSecond()) != null) {
            f = c731310Sfe.LIZLLL;
        } else {
            f = 1.0f;
        }
        return new Pair<>(Float.valueOf(iLJIIIZ * f), Float.valueOf(iLJI * f));
    }

    @Override // X.InterfaceC740550SuY
    public final void M20(C733600SjL textTemplateSticker) {
        Intrinsics.checkNotNullParameter(textTemplateSticker, "textTemplateSticker");
        B0().LLL(textTemplateSticker);
    }

    @Override // X.InterfaceC740550SuY
    public final void TS(int i) {
        HashTagMentionEditText hashTagMentionEditText = B0().a;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setFontSize(i);
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void ZY0(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 20));
    }

    @Override // X.InterfaceC740550SuY
    public final void dL0(float f) {
        TextSizeSlider textSizeSlider = B0().b;
        if (textSizeSlider != null) {
            textSizeSlider.setProgress(f);
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void hV(int i) {
        setState(new ALambdaS32S0001000_17(i, 16));
    }

    @Override // X.InterfaceC740550SuY
    public final void jB(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        setState(new ALambdaS68S1000000_17(content, 12));
    }

    @Override // X.InterfaceC740550SuY
    public final void su(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 18));
    }

    @Override // X.InterfaceC740550SuY
    public final void zJ0(float f) {
        setState(new ALambdaS7S0000001_17(f, 5));
    }

    @Override // X.InterfaceC740550SuY
    public final void Hu(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C0T3P c0t3pB0 = B0();
        c0t3pB0.getClass();
        c0t3pB0.D = true;
        HashTagMentionEditText hashTagMentionEditText = c0t3pB0.f2278t;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setText(content);
            hashTagMentionEditText.setSelection(hashTagMentionEditText.length());
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void Vn0(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C0T3P c0t3pB0 = B0();
        c0t3pB0.getClass();
        c0t3pB0.E = true;
        HashTagMentionEditText hashTagMentionEditText = c0t3pB0.a;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setText(content);
        }
    }

    public final void F0(AbstractC740640Suh abstractC740640Suh) {
        InterfaceC727360SYh interfaceC727360SYh;
        InterfaceC740660Suj interfaceC740660SujD0 = D0();
        if ((interfaceC740660SujD0 == null || !interfaceC740660SujD0.ld1(abstractC740640Suh.LIZ)) && (interfaceC727360SYh = (InterfaceC727360SYh) this.d.getValue(this, f13537t[1])) != null) {
            interfaceC727360SYh.Vz0(abstractC740640Suh);
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void al(List<? extends TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C0T3P c0t3pB0 = B0();
        c0t3pB0.getClass();
        if (Intrinsics.areEqual(c0t3pB0.getUiStates().getState().LJIIJ, Boolean.TRUE)) {
            HashTagMentionEditText hashTagMentionEditText = c0t3pB0.w;
            if (hashTagMentionEditText instanceof MentionEditText) {
                Intrinsics.checkNotNull(hashTagMentionEditText, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText");
                hashTagMentionEditText.setTextExtraList(list);
                return;
            }
            return;
        }
        HashTagMentionEditText hashTagMentionEditText2 = c0t3pB0.a;
        if (!(hashTagMentionEditText2 instanceof MentionEditText)) {
            return;
        }
        Intrinsics.checkNotNull(hashTagMentionEditText2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.mention.MentionEditText");
        hashTagMentionEditText2.setTextExtraList(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC740550SuY
    public final void qx0(boolean z) {
        Boolean bool;
        C692300Qyv c692300QyvY6;
        CreationData creationData = getCreationData();
        C0SPH c0sphS0 = s0();
        if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null) {
            bool = (Boolean) c692300QyvY6.getValue();
        } else {
            bool = null;
        }
        if (!C739640St5.LIZIZ(creationData, C098S.LIZIZ(bool))) {
            setState(AFLambdaS373S0000000_17.get$arr$(262));
        } else {
            setState(new ALambdaS27S0010000_17(z, 19));
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void wW(InterfaceC2182151ALq interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        C0T3P c0t3pB0 = B0();
        c0t3pB0.getClass();
        TextSizeSlider textSizeSlider = c0t3pB0.b;
        if (textSizeSlider != null) {
            C2182111ALm c2182111ALm = textSizeSlider.f;
            c2182111ALm.getClass();
            C2182101ALl<?> c2182101ALl = c2182111ALm.LIZIZ;
            if (c2182101ALl != null && !((ArrayList) c2182101ALl.LJFF).contains(interceptor)) {
                ((ArrayList) c2182101ALl.LJFF).add(interceptor);
            }
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void zC(String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        C0T3P c0t3pB0 = B0();
        c0t3pB0.getClass();
        c0t3pB0.D = z;
        HashTagMentionEditText hashTagMentionEditText = c0t3pB0.w;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setText(content);
            hashTagMentionEditText.setSelection(hashTagMentionEditText.length());
        }
    }

    @Override // X.InterfaceC740550SuY
    public final void nv(int i, TextStickerEditText.FillMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        C0T3P c0t3pB0 = B0();
        c0t3pB0.getClass();
        HashTagMentionEditText hashTagMentionEditText = c0t3pB0.a;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setFontType(C0T36.LJIIIIZZ().LIZLLL(0));
        }
        HashTagMentionEditText hashTagMentionEditText2 = c0t3pB0.a;
        if (hashTagMentionEditText2 != null) {
            hashTagMentionEditText2.LIZJ(i, mode);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditTextPanelTopAreaComponent(C740510SuU parentScene, ObjectContainer diContainer, MutableLiveData currentEditStickerState, C694510R5y panelOperationEvent) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(currentEditStickerState, "currentEditStickerState");
        Intrinsics.checkNotNullParameter(panelOperationEvent, "panelOperationEvent");
        this.a = diContainer;
        this.b = currentEditStickerState;
        this.c = C680170QfM.LIZIZ(diContainer, KeyboardWatcher.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC727360SYh.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC740880Sv5.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC734140SkD.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC738150Sqg.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC738680SrX.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC737250SpE.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC734300SkT.class);
        this.k = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.l = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13538m = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.n = C680170QfM.LIZ(diContainer, CreationData.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0U2N.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC740660Suj.class);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(340));
        this.r = new ALambdaS848S0100000_17(this, 848);
        this.s = new AObjectS155S0100000_17(this, 61);
    }
}
