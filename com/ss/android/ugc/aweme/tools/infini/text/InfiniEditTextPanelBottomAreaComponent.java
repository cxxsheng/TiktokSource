package com.ss.android.ugc.aweme.tools.infini.text;

import O.O;
import X.AbstractC727430SYo;
import X.C098S;
import X.C0GNE;
import X.C0S0N;
import X.C0S4R;
import X.C0SFP;
import X.C0SIO;
import X.C0SPH;
import X.C0T2Q;
import X.C0T2U;
import X.C0T36;
import X.C1371380lgL;
import X.C181200g3;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2311811FUi;
import X.C513060JxV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C693630R2o;
import X.C694510R5y;
import X.C724810SOm;
import X.C727410SYm;
import X.C727470SYs;
import X.C727510SYw;
import X.C727530SYy;
import X.C731840SgV;
import X.C732290ShE;
import X.C733430Sj4;
import X.C733480Sj9;
import X.C733600SjL;
import X.C733960Sjv;
import X.C734130SkC;
import X.C734840SlL;
import X.C738060SqX;
import X.C739640St5;
import X.C740220Su1;
import X.C740510SuU;
import X.C740520SuV;
import X.C740530SuW;
import X.C740540SuX;
import X.C740580Sub;
import X.C740600Sud;
import X.C740630Sug;
import X.C740650Sui;
import X.C740700Sun;
import X.C740860Sv3;
import X.C740940SvB;
import X.C740950SvC;
import X.C741020SvJ;
import X.C744300T1l;
import X.C744450T2a;
import X.C759160TjT;
import X.C762210ToO;
import X.InterfaceC1882870yzK;
import X.InterfaceC679790Qek;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC732920SiF;
import X.InterfaceC733950Sju;
import X.InterfaceC734300SkT;
import X.InterfaceC737250SpE;
import X.InterfaceC738050SqW;
import X.InterfaceC738070SqY;
import X.InterfaceC740550SuY;
import X.InterfaceC740560SuZ;
import X.InterfaceC740660Suj;
import X.InterfaceC740690Sum;
import X.InterfaceC740880Sv5;
import X.InterfaceC741680SwN;
import Y.AObjectS287S0100000_17;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.View;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.text.KeyboardWatcher;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import com.ss.android.ugc.aweme.tools.infini.utils.RefreshTextStickerFrom;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.model.TextReadModel;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.sticker.text.v2.render.TextStickerRenderV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS31S0200100_17;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.ALambdaS45S0100100_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS63S0301000_17;
import kotlin.jvm.internal.ALambdaS6S0002000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class InfiniEditTextPanelBottomAreaComponent extends UISlotComponent<InterfaceC740880Sv5, InfiniEditTextPanelBottomAreaScene, C0T2Q, C740860Sv3> implements InterfaceC680210QfQ, InterfaceC740880Sv5, InterfaceC740690Sum, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] U;
    public final C680160QfL A;
    public C740520SuV B;
    public final Lazy C;
    public InterfaceC738050SqW D;
    public C740530SuW E;
    public Effect F;
    public C733600SjL G;
    public TextStickerV2 H;
    public final RenamedArrayMap I;

    /* renamed from: J, reason: collision with root package name */
    public final RenamedArrayMap f13529J;
    public final RenamedArrayMap K;
    public final RenamedArrayMap L;
    public final RenamedArrayMap M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13530O;
    public TextReadModel P;
    public final Lazy Q;
    public final C740650Sui R;
    public C740220Su1 S;
    public final Function0<InfiniEditTextPanelBottomAreaScene> T;
    public final ObjectContainer a;
    public final MutableLiveData<InterfaceC738050SqW> b;
    public final C694510R5y<C740600Sud> c;
    public final C694510R5y<AbstractC727430SYo> d;
    public final C689040Qtf<Boolean> e;
    public final C680150QfK f;
    public final Lazy g;
    public final Lazy h;
    public final C738060SqX i;
    public final List<C740630Sug> j;
    public final List<Function0<Unit>> k;
    public final List<Function0<Unit>> l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13531m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13532t;
    public final C680150QfK u;
    public final C680160QfL v;
    public final C680160QfL w;
    public final C680160QfL x;
    public final C680160QfL y;
    public final C680160QfL z;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniEditTextPanelBottomAreaComponent";
    }

    @Override // X.InterfaceC740880Sv5
    public final C740650Sui DQ0() {
        return this.R;
    }

    @Override // X.InterfaceC740880Sv5
    public final C733600SjL fP() {
        return this.G;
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
    public final Function0<InfiniEditTextPanelBottomAreaScene> getSceneInstance() {
        return this.T;
    }

    @Override // X.InterfaceC740880Sv5
    public final TextStickerV2 qG0() {
        return this.H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x092a A[PHI: r2
      0x092a: PHI (r2v64 java.lang.String) = (r2v61 java.lang.String), (r2v65 java.lang.String) binds: [B:467:0x0928, B:465:0x0924] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x093f A[PHI: r2
      0x093f: PHI (r2v62 java.lang.String) = (r2v61 java.lang.String), (r2v64 java.lang.String) binds: [B:467:0x0928, B:469:0x092c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0SjL] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0SqW, com.ss.android.ugc.tools.sticker.manager.BaseSticker] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0(long r96, com.ss.android.ugc.effectmanager.effect.model.Effect r98, java.lang.String r99, java.util.List<java.lang.String> r100, java.util.List<java.lang.String> r101, int r102, X.InterfaceC740770Suu r103) {
        /*
            Method dump skipped, instructions count: 2770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent.A0(long, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String, java.util.List, java.util.List, int, X.0Suu):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:617:0x0ab3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s1() {
        /*
            Method dump skipped, instructions count: 3067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent.s1():void");
    }

    @Override // X.InterfaceC740880Sv5
    public final MutableLiveData<Integer> Xu() {
        return X0().b;
    }

    @Override // X.InterfaceC740880Sv5
    public final boolean gE() {
        if (this.G != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0T2Q> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 823);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C740860Sv3> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 826);
    }

    public final int h1() {
        return this.i.LIZIZ();
    }

    public final boolean w1() {
        if (this.G != null) {
            return true;
        }
        return false;
    }

    public final C0SPH B0() {
        return (C0SPH) this.y.getValue(this, U[13]);
    }

    public final EditStickerAdaptApi D0() {
        return (EditStickerAdaptApi) this.s.getValue(this, U[7]);
    }

    public final InterfaceC730710Seg E0() {
        return (InterfaceC730710Seg) this.x.getValue(this, U[12]);
    }

    public final C0T36 F0() {
        return (C0T36) this.Q.getValue();
    }

    public final InterfaceC679790Qek I0() {
        return (InterfaceC679790Qek) this.q.getValue(this, U[5]);
    }

    public final InterfaceC740550SuY N0() {
        return (InterfaceC740550SuY) this.n.getValue(this, U[2]);
    }

    public final InterfaceC740560SuZ O0() {
        return (InterfaceC740560SuZ) this.p.getValue(this, U[4]);
    }

    public final KeyboardWatcher Q0() {
        return (KeyboardWatcher) this.f.getValue(this, U[0]);
    }

    public final C0GNE T0() {
        return (C0GNE) this.z.getValue(this, U[14]);
    }

    public final InfiniWindowsPreviewApi V0() {
        return (InfiniWindowsPreviewApi) this.r.getValue(this, U[6]);
    }

    public final InterfaceC737250SpE W0() {
        return (InterfaceC737250SpE) this.v.getValue(this, U[10]);
    }

    public final InfiniEditTextPanelBottomAreaScene X0() {
        return (InfiniEditTextPanelBottomAreaScene) this.h.getValue();
    }

    public final Pair<Integer, Integer> g1() {
        return (Pair) this.C.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f13532t.getValue(this, U[8]);
    }

    public final InterfaceC734300SkT i1() {
        return (InterfaceC734300SkT) this.w.getValue(this, U[11]);
    }

    public final TextStickerEditText.FillMode m1() {
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(this.i.LIZJ());
        Intrinsics.checkNotNullExpressionValue(fillMode, "getFillMode(...)");
        return fillMode;
    }

    @Override // X.InterfaceC740880Sv5
    public final boolean mA0() {
        InfiniEditTextPanelBottomAreaScene infiniEditTextPanelBottomAreaSceneX0 = X0();
        return Intrinsics.areEqual(infiniEditTextPanelBottomAreaSceneX0.o, infiniEditTextPanelBottomAreaSceneX0.k);
    }

    public final boolean D1() {
        if (this.G != null) {
            InterfaceC740560SuZ interfaceC740560SuZO0 = O0();
            C733600SjL c733600SjL = this.G;
            Intrinsics.checkNotNull(c733600SjL);
            interfaceC740560SuZO0.Cf1(c733600SjL);
            O1(null);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC740880Sv5
    public final boolean Ev() {
        C693630R2o<Boolean> c693630R2o = getState().LJIIJJI;
        if (c693630R2o != null) {
            return Intrinsics.areEqual(c693630R2o.peekContent(), Boolean.TRUE);
        }
        return false;
    }

    public final void K1() {
        c1().LJJIJLIJ(false);
        c1().LJIL(false);
        c1().LJJJJJL(false);
        c1().LJJJLL(false);
    }

    @Override // X.InterfaceC740880Sv5
    public final void L71() {
        C733600SjL c733600SjL;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        InterfaceC738050SqW interfaceC738050SqW = this.D;
        if ((interfaceC738050SqW instanceof C733600SjL) && (c733600SjL = (C733600SjL) interfaceC738050SqW) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            textTemplateStickerModel.setHasReadTextAudio(false);
        }
    }

    public final int P0() {
        List<String> list = C0S0N.LIZ;
        return C0S0N.LIZ("KEYBOARD", CreationReviewerExtKt.q0(getCreationData()));
    }

    @Override // X.InterfaceC740880Sv5
    public final void aN0() {
        if (this.H == null && this.G == null) {
            s0(this, null, null, 3);
            if (C734840SlL.LIZ()) {
                N0().qx0(true);
            }
        }
    }

    public final InterfaceC733950Sju c1() {
        return ((InterfaceC732660Shp) this.u.getValue(this, U[9])).Xw0();
    }

    public final int k1() {
        ISettingsItem settingItem;
        C2311811FUi c2311811FUi = C2311791FUg.LIZIZ;
        if (c2311811FUi != null && (settingItem = c2311811FUi.getSettingItem(CameraSettingsKey.TextStickerColor)) != null) {
            return ((Number) ISettingsItem.DefaultImpls.getValue$default(settingItem, null, 1, null)).intValue();
        }
        return -1;
    }

    public final int o1() {
        List<String> list = C0S0N.LIZ;
        return C0S0N.LIZ("TEXT_TEMPLATE", CreationReviewerExtKt.q0(getCreationData()));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C740580Sub c740580Sub = (C740580Sub) Q0().LIZIZ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c740580Sub.LIZ.getViewTreeObserver(), c740580Sub.LJ);
        c740580Sub.LIZLLL.clear();
    }

    public final float U0() {
        return ((N0().zH() / 2) * 1.0f) / V0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
    }

    public final boolean F1() {
        TextStickerV2 textStickerV2 = this.H;
        if (textStickerV2 != null && x1(textStickerV2)) {
            if (this.H != null) {
                InterfaceC679790Qek interfaceC679790QekI0 = I0();
                if (interfaceC679790QekI0 != null) {
                    TextStickerV2 textStickerV22 = this.H;
                    Intrinsics.checkNotNull(textStickerV22);
                    interfaceC679790QekI0.d8(textStickerV22);
                }
                N1(null);
                return true;
            }
            return false;
        }
        C733600SjL c733600SjL = this.G;
        if (c733600SjL == null || C741020SvJ.LIZ(c733600SjL.L.LIZIZ.getTextList()).length() != 0) {
            return false;
        }
        return D1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float p1() {
        Boolean bool;
        TextStickerV2 textStickerV2;
        C692300Qyv c692300QyvY6;
        C733600SjL c733600SjL;
        C692300Qyv c692300QyvY62;
        CreationData creationData = getCreationData();
        C0SPH c0sphB0 = B0();
        Boolean bool2 = null;
        if (c0sphB0 != null && (c692300QyvY62 = c0sphB0.Y6()) != null) {
            bool = (Boolean) c692300QyvY62.getValue();
        } else {
            bool = null;
        }
        if (C739640St5.LIZ(creationData, C098S.LIZIZ(bool)) && (c733600SjL = this.G) != null) {
            Intrinsics.checkNotNull(c733600SjL);
            return 0.5f + (c733600SjL.L.LIZIZ.getOffsetX() / 2);
        }
        CreationData creationData2 = getCreationData();
        C0SPH c0sphB02 = B0();
        if (c0sphB02 != null && (c692300QyvY6 = c0sphB02.Y6()) != null) {
            bool2 = (Boolean) c692300QyvY6.getValue();
        }
        if (!C739640St5.LIZ(creationData2, C098S.LIZIZ(bool2)) || (textStickerV2 = this.H) == null) {
            return 0.5f;
        }
        Intrinsics.checkNotNull(textStickerV2);
        return textStickerV2.LJIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float q1() {
        Boolean bool;
        TextStickerV2 textStickerV2;
        C692300Qyv c692300QyvY6;
        C733600SjL c733600SjL;
        C692300Qyv c692300QyvY62;
        CreationData creationData = getCreationData();
        C0SPH c0sphB0 = B0();
        Boolean bool2 = null;
        if (c0sphB0 != null && (c692300QyvY62 = c0sphB0.Y6()) != null) {
            bool = (Boolean) c692300QyvY62.getValue();
        } else {
            bool = null;
        }
        if (C739640St5.LIZ(creationData, C098S.LIZIZ(bool)) && (c733600SjL = this.G) != null) {
            Intrinsics.checkNotNull(c733600SjL);
            return 0.5f - (c733600SjL.L.LIZIZ.getOffsetY() / 2);
        }
        CreationData creationData2 = getCreationData();
        C0SPH c0sphB02 = B0();
        if (c0sphB02 != null && (c692300QyvY6 = c0sphB02.Y6()) != null) {
            bool2 = (Boolean) c692300QyvY6.getValue();
        }
        if (C739640St5.LIZ(creationData2, C098S.LIZIZ(bool2)) && (textStickerV2 = this.H) != null) {
            Intrinsics.checkNotNull(textStickerV2);
            return textStickerV2.LJJ();
        }
        if (C0S4R.LIZ()) {
            return 0.5f;
        }
        return U0();
    }

    public final void J1() {
        StickerContainerServiceImpl stickerContainerServiceImplPE0;
        List<BaseSticker> listLJLLI;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJJJJ;
        Set<Integer> of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 2001, 2008, 2009, 23, 3});
        InterfaceC732660Shp editStickerServiceApi = D0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (listLJJJJ = interfaceC733950SjuXw0.LJJJJ(of)) != null) {
            for (BaseSticker baseSticker : listLJJJJ) {
                if (baseSticker.LJJLI() == 3 && (baseSticker instanceof C733480Sj9)) {
                    baseSticker.LLIIIZ(true);
                    InterfaceC732920SiF infoStickerEditApi = D0().hf0().getInfoStickerEditApi();
                    if (infoStickerEditApi != null) {
                        infoStickerEditApi.SQ((C733480Sj9) baseSticker, true);
                    }
                } else {
                    baseSticker.LLIIIZ(true);
                }
            }
        }
        InterfaceC732660Shp editStickerServiceApi2 = D0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi2 != null && (stickerContainerServiceImplPE0 = editStickerServiceApi2.pE0()) != null && (listLJLLI = stickerContainerServiceImplPE0.LJLLI()) != null) {
            Iterator<BaseSticker> it = listLJLLI.iterator();
            while (it.hasNext()) {
                it.next().LLIIIZ(true);
            }
        }
    }

    public final void S1() {
        C0SFP c0sfpLLIILII;
        TextStickerModel textStickerModel;
        String audioText;
        InterfaceC737250SpE interfaceC737250SpEW0;
        List<String> readTextList;
        TextStickerModel textStickerModel2;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        String audioText2;
        String strLJIIZILJ;
        InterfaceC737250SpE interfaceC737250SpEW02;
        List<String> readTextList2;
        if (C759160TjT.LIZJ(this.e.getValue())) {
            return;
        }
        C733600SjL c733600SjL = this.G;
        String strLJIIZILJ2 = null;
        if (c733600SjL != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null && textTemplateStickerModel.getHasReadTextAudio()) {
            C733430Sj4 c733430Sj4 = c733600SjL.S;
            if (c733430Sj4 != null) {
                audioText2 = c733430Sj4.getAudioText();
            } else {
                audioText2 = null;
            }
            C733430Sj4 c733430Sj42 = c733600SjL.S;
            if (c733430Sj42 != null && (readTextList2 = c733430Sj42.getReadTextList()) != null) {
                strLJIIZILJ = C744300T1l.LJIIZILJ(readTextList2);
            } else {
                strLJIIZILJ = null;
            }
            if (!Intrinsics.areEqual(audioText2, strLJIIZILJ) && (interfaceC737250SpEW02 = W0()) != null) {
                interfaceC737250SpEW02.bN(c733600SjL);
            }
        }
        TextStickerV2 textStickerV2 = this.H;
        if (textStickerV2 != null && (c0sfpLLIILII = textStickerV2.LLIILII()) != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null && textStickerModel.getHasReadTextAudio()) {
            C0SFP c0sfpLLIILII2 = textStickerV2.LLIILII();
            if (c0sfpLLIILII2 != null && (textStickerModel2 = c0sfpLLIILII2.LIZIZ) != null) {
                audioText = textStickerModel2.getAudioText();
            } else {
                audioText = null;
            }
            TextStickerModel textStickerModel3 = textStickerV2.R;
            if (textStickerModel3 != null && (readTextList = textStickerModel3.getReadTextList()) != null) {
                strLJIIZILJ2 = C744300T1l.LJIIZILJ(readTextList);
            }
            if (!Intrinsics.areEqual(audioText, strLJIIZILJ2) && (interfaceC737250SpEW0 = W0()) != null) {
                interfaceC737250SpEW0.bN(textStickerV2);
            }
        }
    }

    @Override // X.InterfaceC740880Sv5
    public final void fE() {
        String str;
        boolean z;
        String effectId;
        boolean z2;
        Effect effect;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        List<TextContent> textList;
        String str2;
        Effect effect2;
        C732290ShE c732290ShE2;
        TextTemplateStickerModel textTemplateStickerModel2;
        List<TextContent> textList2;
        String str3;
        Map<Integer, String> map;
        C692300Qyv c692300QyvY6;
        C0SPH c0sphB0 = B0();
        boolean zLIZ = false;
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        C733600SjL c733600SjL = this.G;
        if (c733600SjL != null && (c732290ShE2 = c733600SjL.L) != null && (textTemplateStickerModel2 = c732290ShE2.LIZIZ) != null && (textList2 = textTemplateStickerModel2.getTextList()) != null) {
            z = false;
            for (TextContent textContent : textList2) {
                C740530SuW c740530SuW = this.E;
                if (c740530SuW != null && (map = c740530SuW.LJFF) != null) {
                    str3 = map.get(Integer.valueOf(textContent.getIndex()));
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, textContent.getValue())) {
                    z = true;
                }
            }
        } else {
            z = false;
        }
        CreationData creationData = getCreationData();
        C740530SuW c740530SuW2 = this.E;
        String str4 = "";
        if (c740530SuW2 == null || (effect2 = c740530SuW2.LIZ) == null || (effectId = effect2.getEffectId()) == null) {
            effectId = "";
        }
        C740530SuW c740530SuW3 = this.E;
        if (c740530SuW3 != null && (str2 = c740530SuW3.LJI) != null) {
            str4 = str2;
        }
        C733600SjL c733600SjL2 = this.G;
        if (c733600SjL2 != null && (c732290ShE = c733600SjL2.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null && (textList = textTemplateStickerModel.getTextList()) != null && textList.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        C740530SuW c740530SuW4 = this.E;
        if (c740530SuW4 != null && (effect = c740530SuW4.LIZ) != null) {
            zLIZ = C762210ToO.LIZ(effect);
        }
        TextMobUtilKt.LJIJI(creationData, str, effectId, str4, z, z2, zLIZ);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvY6;
        super.onCreate();
        if (F0().LJIIL(0)) {
            Intrinsics.checkNotNullExpressionValue(F0().LJI(), "getFontList(...)");
            if (!((ArrayList) r1).isEmpty()) {
                F0().LJIJ(0, ((C1371380lgL) ((ArrayList) F0().LJI()).get(0)).LJ);
            }
        }
        V0().Yh().observe(this, new C513060JxV(new ALambdaS901S0100000_17(this, 701)));
        if (C724810SOm.LIZ()) {
            C0SPH c0sphB0 = B0();
            if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
                c692300QyvY6.observe(this, new AObjectS287S0100000_17(this, 139));
            }
            D0().jo0().observe(this, new AObjectS287S0100000_17(this, 140));
            D0().a70().observe(this, new AObjectS287S0100000_17(this, 141));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/text/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "infiniEditTextPanelTopAreaApi", "getInfiniEditTextPanelTopAreaApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/input/InfiniEditTextPanelTopAreaApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "infiniEditTextPanelApi", "getInfiniEditTextPanelApi()Lcom/ss/android/ugc/aweme/sticker/DTextStickerEditApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "infiniEditTextTemplateLogicApi", "getInfiniEditTextTemplateLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/text/InfiniEditTextTemplateLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "infiniEditTextLogicApi", "getInfiniEditTextLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/text/InfiniEditTextLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "editStickerServiceApi", "getEditStickerServiceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/service/EditStickerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "readTextEffectApi", "getReadTextEffectApi()Lcom/ss/android/ugc/aweme/sticker/ReadTextEffectApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "textAudioTrackApi", "getTextAudioTrackApi()Lcom/ss/android/ugc/aweme/sticker/text2/audio/TextAudioTrackApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniEditTextPanelBottomAreaComponent.class, "stickerInterceptorApi", "getStickerInterceptorApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/InfiniEditStickerActionInterceptApiComponent;", 0);
        Reflection.property1(propertyReference1Impl16);
        U = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    @Override // X.InterfaceC740880Sv5
    public final void PC0(int i) {
        this.N = i;
    }

    @Override // X.InterfaceC740880Sv5
    public final void uu(boolean z) {
        this.f13530O = z;
    }

    @Override // X.InterfaceC740880Sv5
    public final void LJLJL(int i) {
        setState(new ALambdaS32S0001000_17(i, 15));
    }

    public final void C1(BaseSticker baseSticker) {
        if (C0S4R.LIZ()) {
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS542S0200000_17(this, baseSticker, 95));
        } else {
            if (baseSticker == null) {
                return;
            }
            baseSticker.LLFF(true);
        }
    }

    @Override // X.InterfaceC740880Sv5
    public final void wj1(boolean z) {
        int i;
        View view = X0().getView();
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void H1(final InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent) {
        if (!((ArrayList) infiniEditTextPanelBottomAreaComponent.j).isEmpty()) {
            infiniEditTextPanelBottomAreaComponent.setState(new ALambdaS901S0100000_17(infiniEditTextPanelBottomAreaComponent, 707));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean z = false;
        ((TextTemplateEffectHelper) infiniEditTextPanelBottomAreaComponent.g.getValue()).LJII(new ALambdaS45S0100100_17(infiniEditTextPanelBottomAreaComponent, jCurrentTimeMillis, 6), new Function1<PanelInfoModel, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent$requestTextTemplateTab$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel r11) {
                /*
                    Method dump skipped, instructions count: 263
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent$requestTextTemplateTab$3.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }

    public final void N1(TextStickerV2 textStickerV2) {
        C733600SjL c733600SjL;
        if (C724810SOm.LIZ()) {
            if (textStickerV2 != null && (c733600SjL = this.G) != null) {
                c733600SjL.G = false;
            }
            TextStickerV2 textStickerV22 = this.H;
            if (textStickerV22 != null) {
                textStickerV22.G = false;
            }
            if (textStickerV2 != null) {
                textStickerV2.G = true;
            }
        }
        this.b.setValue(textStickerV2);
        this.c.LJI(new C740600Sud(this.H, textStickerV2));
        this.H = textStickerV2;
    }

    public final void O1(C733600SjL c733600SjL) {
        TextStickerV2 textStickerV2;
        if (C724810SOm.LIZ()) {
            if (c733600SjL != null && (textStickerV2 = this.H) != null) {
                textStickerV2.G = false;
            }
            C733600SjL c733600SjL2 = this.G;
            if (c733600SjL2 != null) {
                c733600SjL2.G = false;
            }
            if (c733600SjL != null) {
                c733600SjL.G = true;
            }
        }
        this.b.setValue(c733600SjL);
        this.c.LJI(new C740600Sud(this.G, c733600SjL));
        this.G = c733600SjL;
    }

    public final Integer Z0(InterfaceC738050SqW interfaceC738050SqW) {
        TextStickerModel textStickerModel;
        if (interfaceC738050SqW instanceof C733600SjL) {
            return ((C733600SjL) interfaceC738050SqW).L.LIZIZ.getTemplateAlignModes().get(Integer.valueOf(this.N));
        }
        Integer numValueOf = null;
        if (!(interfaceC738050SqW instanceof TextStickerV2)) {
            return null;
        }
        Integer[] numArr = C744450T2a.LIZIZ;
        C0SFP c0sfpLLIILII = ((TextStickerV2) interfaceC738050SqW).LLIILII();
        if (c0sfpLLIILII != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null) {
            numValueOf = Integer.valueOf(textStickerModel.getAlignMode());
        }
        return Integer.valueOf(ArraysKt___ArraysKt.indexOf(numArr, numValueOf));
    }

    public final Integer a1(InterfaceC738050SqW interfaceC738050SqW) {
        C0SFP c0sfpLLIILII;
        TextStickerModel textStickerModel;
        if (interfaceC738050SqW instanceof C733600SjL) {
            Integer num = ((C733600SjL) interfaceC738050SqW).L.LIZIZ.getTemplateTextColors().get(Integer.valueOf(this.N));
            if (num == null || num.intValue() != -1) {
                return num;
            }
        } else if ((interfaceC738050SqW instanceof TextStickerV2) && (c0sfpLLIILII = ((TextStickerV2) interfaceC738050SqW).LLIILII()) != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null) {
            return Integer.valueOf(textStickerModel.getTextColor());
        }
        return null;
    }

    public final String d1(InterfaceC738050SqW interfaceC738050SqW) {
        if (interfaceC738050SqW instanceof C733600SjL) {
            return ((C733600SjL) interfaceC738050SqW).L.LIZIZ.getTemplateFontTypes().get(Integer.valueOf(this.N));
        }
        if (interfaceC738050SqW instanceof TextStickerV2) {
            return ((TextStickerV2) interfaceC738050SqW).LLIILII().LIZIZ.getFontType();
        }
        return null;
    }

    public final boolean x1(TextStickerV2 textStickerV2) {
        String string = C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return Intrinsics.areEqual(C744300T1l.LJIIZILJ(textStickerV2.LLIILII().LIZIZ.getTextList()), string);
    }

    public final void G1(String str) {
        Object next;
        Iterator it = ((ArrayList) this.j).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C740630Sug) next).LIZLLL, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C740630Sug c740630Sug = (C740630Sug) next;
        if (c740630Sug == null) {
            return;
        }
        if (c740630Sug.LJ != null && (!r0.isEmpty())) {
            setState(new ALambdaS901S0100000_17(c740630Sug, 704));
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            TextTemplateEffectHelper.LJFF((TextTemplateEffectHelper) this.g.getValue(), str, new ALambdaS31S0200100_17(this, jCurrentTimeMillis, c740630Sug, 3), new ALambdaS31S0200100_17(this, jCurrentTimeMillis, c740630Sug, 4));
        }
    }

    @Override // X.InterfaceC740680Sul
    public final void LJII(int i) {
        InterfaceC727360SYh interfaceC727360SYh;
        C693630R2o<Boolean> c693630R2o;
        setState(AFLambdaS373S0000000_17.get$arr$(249));
        InfiniEditTextPanelBottomAreaScene infiniEditTextPanelBottomAreaSceneX0 = X0();
        if ((Intrinsics.areEqual(infiniEditTextPanelBottomAreaSceneX0.o, infiniEditTextPanelBottomAreaSceneX0.k) || ((c693630R2o = getState().LJIIJJI) != null && Intrinsics.areEqual(c693630R2o.peekContent(), Boolean.TRUE))) && !this.f13530O && (interfaceC727360SYh = (InterfaceC727360SYh) this.o.getValue(this, U[3])) != null) {
            interfaceC727360SYh.Vz0(C740700Sun.LIZIZ);
        }
    }

    public final TextStickerEditText.FillMode b1(InterfaceC738050SqW interfaceC738050SqW) {
        TextStickerV2 textStickerV2;
        C0SFP c0sfpLLIILII;
        TextStickerModel textStickerModel;
        TextStickerModel textStickerModel2;
        Integer numValueOf = null;
        if (interfaceC738050SqW instanceof C733600SjL) {
            TextTemplateStickerModel textTemplateStickerModel = ((C733600SjL) interfaceC738050SqW).L.LIZIZ;
            if (textTemplateStickerModel.getTemplateTextModes().get(Integer.valueOf(this.N)) == null) {
                return null;
            }
            TextStickerEditText.FillMode[] fillModeArr = C0T2U.LIZ;
            Integer num = textTemplateStickerModel.getTemplateTextModes().get(Integer.valueOf(this.N));
            Intrinsics.checkNotNull(num);
            return (TextStickerEditText.FillMode) ArraysKt___ArraysKt.getOrNull(fillModeArr, num.intValue());
        }
        if (!(interfaceC738050SqW instanceof TextStickerV2) || (c0sfpLLIILII = (textStickerV2 = (TextStickerV2) interfaceC738050SqW).LLIILII()) == null || (textStickerModel = c0sfpLLIILII.LIZIZ) == null || Integer.valueOf(textStickerModel.getTextMode()) == null) {
            return null;
        }
        C0SFP c0sfpLLIILII2 = textStickerV2.LLIILII();
        if (c0sfpLLIILII2 != null && (textStickerModel2 = c0sfpLLIILII2.LIZIZ) != null) {
            numValueOf = Integer.valueOf(textStickerModel2.getTextMode());
        }
        Intrinsics.checkNotNull(numValueOf);
        return TextStickerEditText.FillMode.getFillMode(numValueOf.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC740680Sul
    public final void onKeyboardShow(int i) {
        Boolean bool;
        C692300Qyv c692300QyvY6;
        setState(AFLambdaS373S0000000_17.get$arr$(250));
        if (this.i.LIZLLL() != i && i > C740950SvC.LIZ) {
            this.i.LJFF(i);
            setState(new ALambdaS32S0001000_17(i, 14));
            CreationData creationData = getCreationData();
            C0SPH c0sphB0 = B0();
            if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
                bool = (Boolean) c692300QyvY6.getValue();
            } else {
                bool = null;
            }
            if (C739640St5.LIZ(creationData, C098S.LIZIZ(bool))) {
                V0().rL(null, C740950SvC.LIZJ(C2274291DtI.LJFF(this), V0(), getCreationData(), this.i), true, null);
            }
        }
        InterfaceC740660Suj interfaceC740660Suj = (InterfaceC740660Suj) this.A.getValue(this, U[15]);
        if (interfaceC740660Suj != null) {
            interfaceC740660Suj.LJJZ();
        }
    }

    @Override // X.InterfaceC740880Sv5
    public final void rb0(List<String> list) throws Resources.NotFoundException {
        List<BaseSticker> listLJJIIJZLJL;
        InterfaceC733950Sju interfaceC733950SjuC1 = c1();
        if (interfaceC733950SjuC1 != null && (listLJJIIJZLJL = interfaceC733950SjuC1.LJJIIJZLJL(2)) != null) {
            for (BaseSticker baseSticker : listLJJIIJZLJL) {
                if ((baseSticker instanceof TextStickerV2) && baseSticker != null && x1((TextStickerV2) baseSticker)) {
                    break;
                }
            }
            if (this.H == null) {
                s0(this, null, list, 1);
                N0().qx0(true);
                N0().dL0(1.0f);
                return;
            }
        } else if (this.H == null && this.G == null) {
            s0(this, null, list, 1);
            N0().qx0(true);
            N0().dL0(1.0f);
            return;
        }
        if (this.H == null) {
            x0(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1(C733600SjL c733600SjL) {
        Boolean bool;
        C692300Qyv c692300QyvY6;
        CreationData creationData = getCreationData();
        C0SPH c0sphB0 = B0();
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
            bool = (Boolean) c692300QyvY6.getValue();
        } else {
            bool = null;
        }
        if (!C739640St5.LIZ(creationData, C098S.LIZIZ(bool))) {
            c733600SjL.L.LIZIZ.setLayer(40001);
        }
        c733600SjL.L.LIZIZ.setOffsetX(0.0f);
        c733600SjL.L.LIZIZ.setOffsetY(C733960Sjv.LJFF(U0()));
        c733600SjL.L.LIZIZ.setRotation(0.0f);
        if (!C731840SgV.LIZ(c733600SjL)) {
            c733600SjL.L.LIZIZ.setScale(1.0f);
        }
        InterfaceC740560SuZ interfaceC740560SuZO0 = O0();
        if (interfaceC740560SuZO0 != null) {
            interfaceC740560SuZO0.Uq0(c733600SjL, g1());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1(InterfaceC738050SqW interfaceC738050SqW) {
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        if (interfaceC738050SqW instanceof TextStickerV2) {
            InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ2 = D0().jy().LJIIIIZZ();
            if (interfaceC738070SqYLJIIIIZZ2 != null && interfaceC738070SqYLJIIIIZZ2.LIZIZ() && !((TextStickerV2) interfaceC738050SqW).LLIILII().LIZIZ.isPlaceholder()) {
                this.S = C727410SYm.LIZ((BaseSticker) interfaceC738050SqW);
                return;
            }
            return;
        }
        if (!(interfaceC738050SqW instanceof C733600SjL) || (interfaceC738070SqYLJIIIIZZ = D0().jy().LJIIIIZZ()) == null || !interfaceC738070SqYLJIIIIZZ.LIZIZ()) {
            return;
        }
        BaseSticker baseSticker = (BaseSticker) interfaceC738050SqW;
        Intrinsics.checkNotNullParameter(baseSticker, "<this>");
        this.S = new C740220Su1(baseSticker.LJIL(), baseSticker.LJJ(), baseSticker.LJJJJZI(), -baseSticker.LJJJJLI());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC740690Sum
    public final void LJIIJJI(int i) {
        Boolean bool;
        C692300Qyv c692300QyvY6;
        Context context = C2274291DtI.LJFF(this);
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Settings.Secure.getInt(context.getApplicationContext().getContentResolver(), "accessibility_enabled") == 1) {
                return;
            }
        } catch (Settings.SettingNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.uti.acc33", "isaccseto", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
        }
        if (Q0().LIZJ > C740950SvC.LIZ) {
            this.i.LJFF(Q0().LIZJ);
            setState(new ALambdaS901S0100000_17(this, 702));
            CreationData creationData = getCreationData();
            C0SPH c0sphB0 = B0();
            if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
                bool = (Boolean) c692300QyvY6.getValue();
            } else {
                bool = null;
            }
            if (C739640St5.LIZ(creationData, C098S.LIZIZ(bool))) {
                V0().rL(null, C740950SvC.LIZJ(C2274291DtI.LJFF(this), V0(), getCreationData(), this.i), true, null);
            }
        }
    }

    public final void u0(C733600SjL c733600SjL) {
        Object obj;
        Object next;
        int iIndexOf;
        List<Effect> list;
        int iIndexOf2;
        if (((ArrayList) this.j).isEmpty()) {
            ((ArrayList) this.l).add(new ALambdaS542S0200000_17(this, c733600SjL, 92));
            return;
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(c733600SjL.L.LIZIZ.getTabId(), ((C740630Sug) next).LIZIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C740630Sug c740630Sug = (C740630Sug) next;
        if (c740630Sug == null || (iIndexOf = ((ArrayList) this.j).indexOf(c740630Sug)) < 0) {
            return;
        }
        if (c740630Sug.LJ != null && (!r0.isEmpty())) {
            List<Effect> list2 = c740630Sug.LJ;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((Effect) next2).getEffectId(), c733600SjL.L.LIZIZ.getEffectID())) {
                        obj = next2;
                        break;
                    }
                }
                Effect effect = (Effect) obj;
                if (effect != null && (list = c740630Sug.LJ) != null && (iIndexOf2 = list.indexOf(effect)) >= 0) {
                    this.E = new C740530SuW(effect, "", new ArrayList(), new ArrayList(), c740630Sug.LIZIZ, n1(effect.getUnzipPath(), C762210ToO.LIZ(effect)), c740630Sug.LIZ, c733600SjL.L.LIZIZ.getPresetUUIDs(), c733600SjL.L.LIZIZ.getTextExtraList());
                    setState(new ALambdaS6S0002000_17(iIndexOf, iIndexOf2, 2));
                    return;
                }
                return;
            }
            return;
        }
        setState(new ALambdaS32S0001000_17(iIndexOf, 13));
        G1(c740630Sug.LIZLLL);
        ((ArrayList) this.k).add(new ALambdaS63S0301000_17(c740630Sug, this, c733600SjL, iIndexOf, 6));
    }

    public final void x0(List<String> list) throws Resources.NotFoundException {
        List<BaseSticker> listLJJIIJZLJL;
        TextStickerV2 textStickerV2;
        String strJoinToString$default;
        TextStickerV2 textStickerV22;
        InterfaceC733950Sju interfaceC733950SjuC1 = c1();
        if (interfaceC733950SjuC1 != null && (listLJJIIJZLJL = interfaceC733950SjuC1.LJJIIJZLJL(2)) != null) {
            if ((listLJJIIJZLJL instanceof Collection) && listLJJIIJZLJL.isEmpty()) {
                return;
            }
            for (BaseSticker baseSticker : listLJJIIJZLJL) {
                if ((baseSticker instanceof TextStickerV2) && (textStickerV2 = (TextStickerV2) baseSticker) != null && x1(textStickerV2)) {
                    if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "", null, null, 0, null, null, 62, null)) == null) {
                        strJoinToString$default = "";
                    }
                    String string = C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    A1(textStickerV2, false, null, strJoinToString$default, Integer.valueOf(RefreshTextStickerFrom.BIND_EMPTY.getValue()));
                    if (Intrinsics.areEqual(string, strJoinToString$default) || !C181200g3.LIZ() || (textStickerV22 = this.H) == null || list == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(textStickerV22);
                    textStickerV22.LLIILII().LIZIZ.setTextList(list);
                    InterfaceC679790Qek interfaceC679790QekI0 = I0();
                    if (interfaceC679790QekI0 != null) {
                        TextStickerV2 textStickerV23 = this.H;
                        Intrinsics.checkNotNull(textStickerV23);
                        interfaceC679790QekI0.Bg(textStickerV23);
                    }
                    TextStickerV2 textStickerV24 = this.H;
                    if (textStickerV24 == null) {
                        return;
                    }
                    textStickerV24.LLIIZ(128);
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC740880Sv5
    public final void xY(List<String> content) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(content, "content");
        TextStickerV2 textStickerV2 = this.H;
        if (textStickerV2 != null) {
            Intrinsics.checkNotNull(textStickerV2);
            textStickerV2.LLIILII().LIZIZ.setTextList(content);
            InterfaceC679790Qek interfaceC679790QekI0 = I0();
            if (interfaceC679790QekI0 != null) {
                TextStickerV2 textStickerV22 = this.H;
                Intrinsics.checkNotNull(textStickerV22);
                interfaceC679790QekI0.Bg(textStickerV22);
            }
            if (C0SIO.LIZ()) {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(content, "", null, null, 0, null, null, 62, null);
                String string = C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) strJoinToString$default, (CharSequence) string, false, 2, (Object) null)) {
                    TextStickerV2 textStickerV23 = this.H;
                    Intrinsics.checkNotNull(textStickerV23);
                    textStickerV23.LLIIZ(128);
                } else {
                    TextStickerV2 textStickerV24 = this.H;
                    Intrinsics.checkNotNull(textStickerV24);
                    textStickerV24.LLIIZ(255);
                }
            } else if (content.contains(C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a))) {
                TextStickerV2 textStickerV25 = this.H;
                Intrinsics.checkNotNull(textStickerV25);
                textStickerV25.LLIIZ(128);
            } else {
                TextStickerV2 textStickerV26 = this.H;
                Intrinsics.checkNotNull(textStickerV26);
                textStickerV26.LLIIZ(255);
            }
            InterfaceC733950Sju interfaceC733950SjuC1 = c1();
            TextStickerV2 textStickerV27 = this.H;
            Intrinsics.checkNotNull(textStickerV27);
            interfaceC733950SjuC1.LJJIIZ(textStickerV27);
            TextStickerV2 textStickerV28 = this.H;
            Intrinsics.checkNotNull(textStickerV28);
            TextStickerModel textStickerModel = textStickerV28.LLIILII().LIZIZ;
            TextStickerV2 textStickerV29 = this.H;
            Intrinsics.checkNotNull(textStickerV29);
            textStickerModel.setPlaceholder(x1(textStickerV29));
            C694510R5y<AbstractC727430SYo> c694510R5y = this.d;
            TextStickerV2 textStickerV210 = this.H;
            Intrinsics.checkNotNull(textStickerV210);
            c694510R5y.LJI(new C727510SYw(textStickerV210));
            return;
        }
        if (!C181200g3.LIZ()) {
            return;
        }
        rb0(content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[PHI: r4 r5 r6
      0x003c: PHI (r4v4 java.lang.Integer) = (r4v2 java.lang.Integer), (r4v5 java.lang.Integer) binds: [B:74:0x0175, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r5v3 com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode) = 
      (r5v0 com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode)
      (r5v4 com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode)
     binds: [B:74:0x0175, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r6v3 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v4 java.lang.Integer) binds: [B:74:0x0175, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015a A[PHI: r4
      0x015a: PHI (r4v1 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v7 java.lang.Integer) binds: [B:63:0x0147, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0171 A[PHI: r4 r6
      0x0171: PHI (r4v2 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v6 java.lang.Integer) binds: [B:70:0x0168, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r6v1 java.lang.Integer) = (r6v0 java.lang.Integer), (r6v5 java.lang.Integer) binds: [B:70:0x0168, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R1(X.InterfaceC738050SqW r10) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent.R1(X.0SqW):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(String str) throws Resources.NotFoundException {
        Boolean bool;
        String str2;
        String effectId;
        String str3;
        boolean zLIZ;
        String value;
        String str4;
        Boolean bool2;
        Boolean bool3;
        TextStickerV2 textStickerV2;
        C692300Qyv c692300QyvY6;
        List<String> listKP0;
        float fFloatValue;
        float offsetX;
        float rotation;
        float scale;
        C740540SuX originTextSticker;
        Boolean bool4;
        TextStickerV2 textStickerV22;
        float fontSize;
        TextStickerModel textStickerModel;
        C692300Qyv c692300QyvY62;
        TextStickerV2 textStickerV23;
        TextStickerRenderV2 textStickerRenderV2;
        TextStickerViewV2 textStickerViewV2LJJIII;
        TextStickerRenderV2 textStickerRenderV22;
        TextStickerViewV2 textStickerViewV2LJJIII2;
        TextTemplateStickerModel textTemplateStickerModel;
        TextTemplateStickerModel textTemplateStickerModel2;
        TextTemplateStickerModel textTemplateStickerModel3;
        TextTemplateStickerModel textTemplateStickerModel4;
        C733600SjL c733600SjL;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel5;
        C740540SuX originTextSticker2;
        Float fLIZJ;
        C692300Qyv c692300QyvY63;
        int iIndexOf;
        int iK1;
        String string;
        C732290ShE c732290ShE2;
        TextTemplateStickerModel textTemplateStickerModel6;
        C740540SuX originTextSticker3;
        Integer numLJII;
        C732290ShE c732290ShE3;
        TextTemplateStickerModel textTemplateStickerModel7;
        C740540SuX originTextSticker4;
        C732290ShE c732290ShE4;
        TextTemplateStickerModel textTemplateStickerModel8;
        C740540SuX originTextSticker5;
        Integer numLJI;
        C732290ShE c732290ShE5;
        TextTemplateStickerModel textTemplateStickerModel9;
        C740540SuX originTextSticker6;
        Integer numLIZ;
        InterfaceC740560SuZ interfaceC740560SuZO0;
        String strNa;
        C732290ShE c732290ShE6;
        TextTemplateStickerModel textTemplateStickerModel10;
        String speakerID;
        String voiceEffectId;
        C732290ShE c732290ShE7;
        TextTemplateStickerModel textTemplateStickerModel11;
        C732290ShE c732290ShE8;
        TextTemplateStickerModel textTemplateStickerModel12;
        C692300Qyv c692300QyvY64;
        Map<Integer, String> map;
        C732290ShE c732290ShE9;
        TextTemplateStickerModel textTemplateStickerModel13;
        List<TextContent> textList;
        TextContent textContent;
        Effect effect;
        Effect effect2;
        C692300Qyv c692300QyvY65;
        if (this.G == null) {
            return;
        }
        CreationData creationData = getCreationData();
        C0SPH c0sphB0 = B0();
        Boolean bool5 = null;
        if (c0sphB0 != null && (c692300QyvY65 = c0sphB0.Y6()) != null) {
            bool = (Boolean) c692300QyvY65.getValue();
        } else {
            bool = null;
        }
        if (C098S.LIZIZ(bool)) {
            str2 = "clip_edit_page";
        } else {
            str2 = "video_edit_page";
        }
        C740530SuW c740530SuW = this.E;
        if (c740530SuW == null || (effect2 = c740530SuW.LIZ) == null || (effectId = effect2.getEffectId()) == null) {
            effectId = "";
        }
        C740530SuW c740530SuW2 = this.E;
        if (c740530SuW2 == null || (str3 = c740530SuW2.LJI) == null) {
            str3 = "";
        }
        if (c740530SuW2 != null && (effect = c740530SuW2.LIZ) != null) {
            zLIZ = C762210ToO.LIZ(effect);
        } else {
            zLIZ = false;
        }
        TextMobUtilKt.LJIILLIIL(creationData, str2, effectId, str3, str, zLIZ);
        N0().su(true);
        N0().qx0(true);
        N0().cL();
        C733600SjL c733600SjL2 = this.G;
        if (c733600SjL2 != null && (c732290ShE9 = c733600SjL2.L) != null && (textTemplateStickerModel13 = c732290ShE9.LIZIZ) != null && (textList = textTemplateStickerModel13.getTextList()) != null && (textContent = (TextContent) CollectionsKt___CollectionsKt.getOrNull(textList, 0)) != null) {
            value = textContent.getValue();
        } else {
            value = null;
        }
        C740530SuW c740530SuW3 = this.E;
        if (c740530SuW3 != null && (map = c740530SuW3.LJFF) != null) {
            str4 = map.get(0);
        } else {
            str4 = null;
        }
        CreationData creationData2 = getCreationData();
        C0SPH c0sphB02 = B0();
        if (c0sphB02 != null && (c692300QyvY64 = c0sphB02.Y6()) != null) {
            bool2 = (Boolean) c692300QyvY64.getValue();
        } else {
            bool2 = null;
        }
        if (!C739640St5.LIZ(creationData2, C098S.LIZIZ(bool2))) {
            if (value != null && value.length() > 0 && !Intrinsics.areEqual(str4, value)) {
                strNa = value;
            } else {
                strNa = N0().Na();
                if (strNa == null) {
                    strNa = "";
                }
            }
            C733600SjL c733600SjL3 = this.G;
            if (c733600SjL3 != null && (c732290ShE6 = c733600SjL3.L) != null && (textTemplateStickerModel10 = c732290ShE6.LIZIZ) != null && textTemplateStickerModel10.getHasReadTextAudio()) {
                this.P.setHasReadTextAudio(true);
                TextReadModel textReadModel = this.P;
                C733600SjL c733600SjL4 = this.G;
                if (c733600SjL4 != null && (c732290ShE8 = c733600SjL4.L) != null && (textTemplateStickerModel12 = c732290ShE8.LIZIZ) != null) {
                    speakerID = textTemplateStickerModel12.getSpeakerID();
                } else {
                    speakerID = null;
                }
                textReadModel.setSpeakerID(speakerID);
                TextReadModel textReadModel2 = this.P;
                C733600SjL c733600SjL5 = this.G;
                if (c733600SjL5 != null && (c732290ShE7 = c733600SjL5.L) != null && (textTemplateStickerModel11 = c732290ShE7.LIZIZ) != null) {
                    voiceEffectId = textTemplateStickerModel11.getVoiceEffectId();
                } else {
                    voiceEffectId = null;
                }
                textReadModel2.setVoiceEffectId(voiceEffectId);
                if (strNa != null && strNa.length() > 0) {
                    List<String> readTextList = this.P.getReadTextList();
                    if (TypeIntrinsics.isMutableList(readTextList) && readTextList != null) {
                        readTextList.clear();
                        readTextList.add(strNa);
                    }
                    InterfaceC737250SpE interfaceC737250SpEW0 = W0();
                    if (interfaceC737250SpEW0 != null) {
                        interfaceC737250SpEW0.ef0(this.R, true, true, true, null);
                    }
                }
            }
        }
        C733600SjL c733600SjL6 = this.G;
        if (c733600SjL6 != null && (interfaceC740560SuZO0 = O0()) != null) {
            interfaceC740560SuZO0.Cf1(c733600SjL6);
        }
        setState(AFLambdaS373S0000000_17.get$arr$(248));
        if (C0SIO.LIZ()) {
            this.I.clear();
            this.K.clear();
            this.f13529J.clear();
            C733600SjL c733600SjL7 = this.G;
            if (c733600SjL7 != null && (c732290ShE5 = c733600SjL7.L) != null && (textTemplateStickerModel9 = c732290ShE5.LIZIZ) != null && (originTextSticker6 = textTemplateStickerModel9.getOriginTextSticker()) != null && (numLIZ = originTextSticker6.LIZ()) != null) {
                iIndexOf = numLIZ.intValue();
            } else {
                iIndexOf = ArraysKt___ArraysKt.indexOf(C744450T2a.LIZIZ, Integer.valueOf(h1()));
            }
            C733600SjL c733600SjL8 = this.G;
            if (c733600SjL8 != null && (c732290ShE4 = c733600SjL8.L) != null && (textTemplateStickerModel8 = c732290ShE4.LIZIZ) != null && (originTextSticker5 = textTemplateStickerModel8.getOriginTextSticker()) != null && (numLJI = originTextSticker5.LJI()) != null) {
                iK1 = numLJI.intValue();
            } else {
                iK1 = k1();
            }
            C733600SjL c733600SjL9 = this.G;
            if (c733600SjL9 == null || (c732290ShE3 = c733600SjL9.L) == null || (textTemplateStickerModel7 = c732290ShE3.LIZIZ) == null || (originTextSticker4 = textTemplateStickerModel7.getOriginTextSticker()) == null || (string = originTextSticker4.LIZLLL()) == null) {
                string = this.i.LIZ.getString("last_selected_font_type", "");
                Intrinsics.checkNotNull(string);
                if (string.length() <= 0) {
                    string = null;
                }
            }
            C733600SjL c733600SjL10 = this.G;
            if (c733600SjL10 != null && (c732290ShE2 = c733600SjL10.L) != null && (textTemplateStickerModel6 = c732290ShE2.LIZIZ) != null && (originTextSticker3 = textTemplateStickerModel6.getOriginTextSticker()) != null && (numLJII = originTextSticker3.LJII()) != null) {
                numLJII.intValue();
            } else {
                m1().getFlag();
            }
            if (string != null && string.length() > 0) {
                List<C1371380lgL> listLJI = F0().LJI();
                Intrinsics.checkNotNullExpressionValue(listLJI, "getFontList(...)");
                ArrayList arrayList = (ArrayList) listLJI;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.areEqual(((C1371380lgL) it.next()).LJ, string)) {
                            F0().LJIJ(0, string);
                            break;
                        }
                    }
                }
            }
            setState(new ALambdaS6S0002000_17(iIndexOf, iK1, 4));
        } else {
            R1(null);
        }
        CreationData creationData3 = getCreationData();
        C0SPH c0sphB03 = B0();
        if (c0sphB03 != null && (c692300QyvY63 = c0sphB03.Y6()) != null) {
            bool3 = (Boolean) c692300QyvY63.getValue();
        } else {
            bool3 = null;
        }
        if (C739640St5.LIZ(creationData3, C098S.LIZIZ(bool3)) && this.G != null) {
            String string2 = C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if ((str4 != null && str4.length() > 0 && Intrinsics.areEqual(str4, value)) || (listKP0 = N0().kP0()) == null) {
                listKP0 = CollectionsKt__CollectionsKt.arrayListOf(string2);
            }
            if (Intrinsics.areEqual(listKP0, CollectionsKt__CollectionsKt.arrayListOf(string2))) {
                N0().zC("", true);
            } else {
                List<TextExtraStruct> listIf1 = N0().if1();
                if (listIf1 != null && (!listIf1.isEmpty())) {
                    N0().al(listIf1);
                }
                N0().zC(CollectionsKt___CollectionsKt.joinToString$default(listKP0, "", null, null, 0, null, null, 62, null), false);
            }
            if (C734840SlL.LIZ() && (c733600SjL = this.G) != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel5 = c732290ShE.LIZIZ) != null && (originTextSticker2 = textTemplateStickerModel5.getOriginTextSticker()) != null && (fLIZJ = originTextSticker2.LIZJ()) != null) {
                fFloatValue = fLIZJ.floatValue();
            } else {
                fFloatValue = C740940SvB.LIZIZ;
            }
            C733600SjL c733600SjL11 = this.G;
            Intrinsics.checkNotNull(c733600SjL11);
            C732290ShE c732290ShE10 = c733600SjL11.L;
            float offsetY = 0.5f;
            if (c732290ShE10 != null && (textTemplateStickerModel4 = c732290ShE10.LIZIZ) != null) {
                offsetX = (textTemplateStickerModel4.getOffsetX() / 2) + 0.5f;
            } else {
                offsetX = 0.5f;
            }
            C733600SjL c733600SjL12 = this.G;
            Intrinsics.checkNotNull(c733600SjL12);
            C732290ShE c732290ShE11 = c733600SjL12.L;
            if (c732290ShE11 != null && (textTemplateStickerModel3 = c732290ShE11.LIZIZ) != null) {
                offsetY = 0.5f - (textTemplateStickerModel3.getOffsetY() / 2);
            }
            C733600SjL c733600SjL13 = this.G;
            Intrinsics.checkNotNull(c733600SjL13);
            C732290ShE c732290ShE12 = c733600SjL13.L;
            if (c732290ShE12 != null && (textTemplateStickerModel2 = c732290ShE12.LIZIZ) != null) {
                rotation = textTemplateStickerModel2.getRotation() * (-1);
            } else {
                rotation = 0.0f;
            }
            C733600SjL c733600SjL14 = this.G;
            Intrinsics.checkNotNull(c733600SjL14);
            C732290ShE c732290ShE13 = c733600SjL14.L;
            if (c732290ShE13 != null && (textTemplateStickerModel = c732290ShE13.LIZIZ) != null) {
                scale = textTemplateStickerModel.getScale();
            } else {
                scale = 1.0f;
            }
            C733600SjL c733600SjL15 = this.G;
            Intrinsics.checkNotNull(c733600SjL15);
            int startTime = c733600SjL15.L.LIZIZ.getStartTime();
            C733600SjL c733600SjL16 = this.G;
            Intrinsics.checkNotNull(c733600SjL16);
            int endTime = c733600SjL16.L.LIZIZ.getEndTime();
            Float fValueOf = Float.valueOf(fFloatValue);
            if (C734840SlL.LIZ()) {
                C733600SjL c733600SjL17 = this.G;
                Intrinsics.checkNotNull(c733600SjL17);
                originTextSticker = c733600SjL17.L.LIZIZ.getOriginTextSticker();
            } else {
                originTextSticker = null;
            }
            TextStickerV2 textStickerV2T0 = t0(this, offsetX, offsetY, rotation, scale, listKP0, false, startTime, endTime, fValueOf, originTextSticker, new ALambdaS901S0100000_17(this, 700), 32);
            if (textStickerV2T0 != null) {
                C733600SjL c733600SjL18 = this.G;
                if (c733600SjL18 != null) {
                    textStickerV2T0.LLIIIILZ(c733600SjL18.LJJJLZIJ());
                }
                C733600SjL c733600SjL19 = this.G;
                if (c733600SjL19 != null) {
                    textStickerV2T0.LLI(c733600SjL19.LJJIIZI());
                }
            } else {
                textStickerV2T0 = null;
            }
            N1(textStickerV2T0);
            O1(null);
            TextStickerV2 textStickerV24 = this.H;
            if (textStickerV24 != null && (textStickerRenderV22 = textStickerV24.f14098Y) != null && (textStickerViewV2LJJIII2 = textStickerRenderV22.LJJIII()) != null) {
                textStickerViewV2LJJIII2.getMDrawHandler().LJIILL = true;
            }
            TextStickerV2 textStickerV25 = this.H;
            if (textStickerV25 != null) {
                textStickerV25.LLIIJI(false);
            }
            if (C0S4R.LIZ() && (textStickerV23 = this.H) != null && (textStickerRenderV2 = textStickerV23.f14098Y) != null && (textStickerViewV2LJJIII = textStickerRenderV2.LJJIII()) != null) {
                TimonTransmit.android_view_View_post(textStickerViewV2LJJIII, new Runnable() { // from class: X.0Sue
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = this.a;
                        infiniEditTextPanelBottomAreaComponent.C1(infiniEditTextPanelBottomAreaComponent.H);
                    }
                });
            }
            if (C734840SlL.LIZ()) {
                CreationData creationData4 = getCreationData();
                C0SPH c0sphB04 = B0();
                if (c0sphB04 != null && (c692300QyvY62 = c0sphB04.Y6()) != null) {
                    bool4 = (Boolean) c692300QyvY62.getValue();
                } else {
                    bool4 = null;
                }
                if (C739640St5.LIZIZ(creationData4, C098S.LIZIZ(bool4)) && (textStickerV22 = this.H) != null) {
                    C0SFP c0sfpLLIILII = textStickerV22.LLIILII();
                    if (c0sfpLLIILII != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null) {
                        fontSize = textStickerModel.getFontSize();
                    } else {
                        fontSize = C740940SvB.LIZIZ;
                    }
                    N0().dL0(fontSize / C740940SvB.LIZIZ);
                }
            }
        } else {
            if (value != null && value.length() > 0 && !Intrinsics.areEqual(str4, value) && !Intrinsics.areEqual(N0().Na(), value)) {
                List<TextExtraStruct> listIf12 = N0().if1();
                N0().jB(value);
                if (listIf12 != null && (!listIf12.isEmpty())) {
                    N0().al(listIf12);
                }
            }
            O1(null);
        }
        this.E = null;
        N0().zJ0(1.0f);
        CreationData creationData5 = getCreationData();
        C0SPH c0sphB05 = B0();
        if (c0sphB05 != null && (c692300QyvY6 = c0sphB05.Y6()) != null) {
            bool5 = (Boolean) c692300QyvY6.getValue();
        }
        if (!C739640St5.LIZ(creationData5, C098S.LIZIZ(bool5))) {
            N0().Hu("");
        }
        if (Intrinsics.areEqual(str, "click_button") && (textStickerV2 = this.H) != null) {
            this.d.LJI(new C727530SYy(textStickerV2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U1(TextStickerV2 textStickerV2, List<String> list) {
        Boolean bool;
        float fLa1;
        C692300Qyv c692300QyvY6;
        TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
        textStickerModel.setTextMode(m1().getFlag());
        textStickerModel.setTextColor(k1());
        String strLIZLLL = F0().LIZLLL(0);
        if (strLIZLLL == null) {
            strLIZLLL = "default";
        }
        textStickerModel.setFontType(strLIZLLL);
        textStickerModel.setAlignMode(h1());
        textStickerModel.setTextList(list);
        CreationData creationData = getCreationData();
        C0SPH c0sphB0 = B0();
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null) {
            bool = (Boolean) c692300QyvY6.getValue();
        } else {
            bool = null;
        }
        if (C739640St5.LIZ(creationData, C098S.LIZIZ(bool))) {
            fLa1 = 28.0f;
        } else {
            fLa1 = N0().La1();
        }
        textStickerModel.setFontSize(fLa1);
        C734130SkC.LIZIZ(textStickerModel);
        textStickerModel.setPlaceholder(x1(textStickerV2));
        InterfaceC679790Qek interfaceC679790QekI0 = I0();
        if (interfaceC679790QekI0 != null) {
            interfaceC679790QekI0.Bg(textStickerV2);
        }
    }

    @Override // X.InterfaceC740880Sv5
    public final void lH(float f, List content) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(content, "content");
        TextStickerV2 textStickerV2 = this.H;
        if (textStickerV2 != null) {
            Intrinsics.checkNotNull(textStickerV2);
            textStickerV2.LLIILII().LIZIZ.setTextList(content);
            float f2 = C740940SvB.LIZIZ * f;
            TextStickerV2 textStickerV22 = this.H;
            Intrinsics.checkNotNull(textStickerV22);
            textStickerV22.LLIILII().LIZIZ.setFontSize(f2);
            InterfaceC679790Qek interfaceC679790QekI0 = I0();
            if (interfaceC679790QekI0 != null) {
                TextStickerV2 textStickerV23 = this.H;
                Intrinsics.checkNotNull(textStickerV23);
                interfaceC679790QekI0.Bg(textStickerV23);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(content, "", null, null, 0, null, null, 62, null);
            String string = C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) strJoinToString$default, (CharSequence) string, false, 2, (Object) null)) {
                TextStickerV2 textStickerV24 = this.H;
                Intrinsics.checkNotNull(textStickerV24);
                textStickerV24.LLIIZ(128);
            } else {
                TextStickerV2 textStickerV25 = this.H;
                Intrinsics.checkNotNull(textStickerV25);
                textStickerV25.LLIIZ(255);
            }
            TextStickerV2 textStickerV26 = this.H;
            Intrinsics.checkNotNull(textStickerV26);
            TextStickerModel textStickerModel = textStickerV26.LLIILII().LIZIZ;
            TextStickerV2 textStickerV27 = this.H;
            Intrinsics.checkNotNull(textStickerV27);
            textStickerModel.setPlaceholder(x1(textStickerV27));
            C694510R5y<AbstractC727430SYo> c694510R5y = this.d;
            TextStickerV2 textStickerV28 = this.H;
            Intrinsics.checkNotNull(textStickerV28);
            c694510R5y.LJI(new C727510SYw(textStickerV28));
            if (C0S4R.LIZ()) {
                C1(this.H);
            }
        }
    }

    public static Map n1(String str, boolean z) {
        FileReader fileReader;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        String asString2;
        JsonObject asJsonObject2;
        JsonElement jsonElement2;
        JsonObject asJsonObject3;
        JsonElement jsonElement3;
        String asString3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        Throwable th = null;
        try {
            if (z) {
                new StringBuilder();
                fileReader = new FileReader(O.C(str, "/content.json"));
                try {
                    JsonArray asJsonArray = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonArray("children");
                    Intrinsics.checkNotNull(asJsonArray);
                    Iterator<JsonElement> it = asJsonArray.iterator();
                    while (it.hasNext()) {
                        JsonElement next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        JsonObject asJsonObject4 = next.getAsJsonObject().getAsJsonObject("text_params");
                        if (asJsonObject4 != null && (asJsonObject2 = asJsonObject4.getAsJsonObject()) != null && (jsonElement2 = asJsonObject2.get("richText")) != null && (asJsonObject3 = jsonElement2.getAsJsonObject()) != null && (jsonElement3 = asJsonObject3.get("text")) != null && (asString3 = jsonElement3.getAsString()) != null) {
                            linkedHashMap.put(Integer.valueOf(i), asString3);
                        }
                        i = i2;
                    }
                    CloseableKt.closeFinally(fileReader, null);
                    return linkedHashMap;
                } finally {
                }
            } else {
                new StringBuilder();
                fileReader = new FileReader(O.C(str, "/content.json"));
                try {
                    JsonArray asJsonArray2 = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonObject("root").getAsJsonArray("children");
                    Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator<JsonElement> it2 = asJsonArray2.iterator();
                    while (it2.hasNext()) {
                        JsonElement next2 = it2.next();
                        JsonPrimitive asJsonPrimitive = next2.getAsJsonObject().getAsJsonPrimitive("type");
                        if (asJsonPrimitive != null) {
                            asString2 = asJsonPrimitive.getAsString();
                        } else {
                            asString2 = null;
                        }
                        if (Intrinsics.areEqual(asString2, "text")) {
                            arrayList.add(next2);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        JsonObject asJsonObject5 = ((JsonElement) next3).getAsJsonObject().getAsJsonObject("text_params");
                        if (asJsonObject5 != null && (asJsonObject = asJsonObject5.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("text")) != null && (asString = jsonElement.getAsString()) != null) {
                            linkedHashMap.put(Integer.valueOf(i), asString);
                        }
                        i = i3;
                    }
                    CloseableKt.closeFinally(fileReader, null);
                    return linkedHashMap;
                } finally {
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.tex.inf38", "gtetemdefstr", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            CloseableKt.closeFinally(fileReader, th);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.inf38", "gtetemdefstr", "java/lang/Exception", ProfileManager.VERSION);
            return linkedHashMap;
        }
        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.inf38", "gtetemdefstr", "java/lang/Exception", ProfileManager.VERSION);
        return linkedHashMap;
    }

    @Override // X.InterfaceC740880Sv5
    public final void Kz(int i, int i2, String content) {
        String str;
        int i3 = i2;
        Intrinsics.checkNotNullParameter(content, "content");
        C733600SjL c733600SjL = this.G;
        if (c733600SjL != null) {
            if (ADVEditorExtKt.LJ(c733600SjL) && content.length() == 0) {
                str = " ";
            } else {
                str = content;
            }
            if (ADVEditorExtKt.LJ(this.G) && content.length() == 0) {
                i3 = 1;
            }
            this.M.put(Integer.valueOf(this.N), content);
            InterfaceC740560SuZ interfaceC740560SuZO0 = O0();
            if (interfaceC740560SuZO0 != null) {
                interfaceC740560SuZO0.dX0(c733600SjL, this.N, str, i, i3, g1());
            }
            this.d.LJI(new C727510SYw(c733600SjL));
        }
    }

    @Override // X.InterfaceC740880Sv5
    public final void Ne1(int i, int i2, String content) {
        TextStickerRenderV2 textStickerRenderV2;
        TextStickerViewV2 textStickerViewV2LJJIII;
        String str;
        int i3 = i2;
        Intrinsics.checkNotNullParameter(content, "content");
        C733600SjL c733600SjL = this.G;
        if (c733600SjL != null) {
            if (ADVEditorExtKt.LJ(c733600SjL) && content.length() == 0) {
                str = " ";
            } else {
                str = content;
            }
            this.M.put(Integer.valueOf(this.N), content);
            if (ADVEditorExtKt.LJ(this.G) && content.length() == 0) {
                i3 = 1;
            }
            InterfaceC740560SuZ interfaceC740560SuZO0 = O0();
            if (interfaceC740560SuZO0 != null) {
                C733600SjL c733600SjL2 = this.G;
                Intrinsics.checkNotNull(c733600SjL2);
                interfaceC740560SuZO0.dX0(c733600SjL2, this.N, str, i, i3, g1());
            }
            C694510R5y<AbstractC727430SYo> c694510R5y = this.d;
            C733600SjL c733600SjL3 = this.G;
            Intrinsics.checkNotNull(c733600SjL3);
            c694510R5y.LJI(new C727510SYw(c733600SjL3));
            return;
        }
        TextStickerV2 textStickerV2 = this.H;
        if (textStickerV2 != null) {
            Intrinsics.checkNotNull(textStickerV2);
            textStickerV2.LLIILII().LIZIZ.setTextList(CollectionsKt__CollectionsKt.arrayListOf(content));
            InterfaceC679790Qek interfaceC679790QekI0 = I0();
            if (interfaceC679790QekI0 != null) {
                TextStickerV2 textStickerV22 = this.H;
                Intrinsics.checkNotNull(textStickerV22);
                interfaceC679790QekI0.Bg(textStickerV22);
            }
            if (Intrinsics.areEqual(C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a), content)) {
                TextStickerV2 textStickerV23 = this.H;
                Intrinsics.checkNotNull(textStickerV23);
                textStickerV23.LLIIZ(128);
            } else {
                TextStickerV2 textStickerV24 = this.H;
                Intrinsics.checkNotNull(textStickerV24);
                textStickerV24.LLIIZ(255);
            }
            C694510R5y<AbstractC727430SYo> c694510R5y2 = this.d;
            TextStickerV2 textStickerV25 = this.H;
            Intrinsics.checkNotNull(textStickerV25);
            c694510R5y2.LJI(new C727510SYw(textStickerV25));
            return;
        }
        N1(t0(this, 0.5f, 0.5f, 0.0f, 1.0f, CollectionsKt__CollectionsKt.arrayListOf(content), false, 0, 0, null, null, null, 2016));
        TextStickerV2 textStickerV26 = this.H;
        if (textStickerV26 != null && (textStickerRenderV2 = textStickerV26.f14098Y) != null && (textStickerViewV2LJJIII = textStickerRenderV2.LJJIII()) != null) {
            textStickerViewV2LJJIII.getMDrawHandler().LJIILL = true;
        }
        TextStickerV2 textStickerV27 = this.H;
        if (textStickerV27 != null) {
            textStickerV27.LLIIJI(false);
        }
        TextStickerV2 textStickerV28 = this.H;
        if (textStickerV28 == null) {
            return;
        }
        this.d.LJI(new C727470SYs(textStickerV28));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(InterfaceC738050SqW interfaceC738050SqW, boolean z, InterfaceC741680SwN interfaceC741680SwN) {
        Set<Integer> of;
        BaseSticker baseSticker;
        Boolean boolValueOf;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJJIIJZLJL;
        InterfaceC732660Shp editStickerServiceApi2;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        List<BaseSticker> listLJJIIJZLJL2;
        BaseSticker baseSticker2;
        boolean z2;
        boolean z3;
        StickerContainerServiceImpl stickerContainerServiceImplPE0;
        List<BaseSticker> listLJLLI;
        InterfaceC733950Sju interfaceC733950SjuXw03;
        List<BaseSticker> listLJJJJ;
        if (z) {
            of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 2001, 2008, 2009, 3, 17});
        } else {
            of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{2001, 2008, 2009, 3, 17});
        }
        InterfaceC732660Shp editStickerServiceApi3 = D0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi3 != null && (interfaceC733950SjuXw03 = editStickerServiceApi3.Xw0()) != null && (listLJJJJ = interfaceC733950SjuXw03.LJJJJ(of)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJJJ) {
                if (!Intrinsics.areEqual(obj, interfaceC738050SqW)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BaseSticker baseSticker3 = (BaseSticker) it.next();
                if (baseSticker3.LJJLI() == 3 && (baseSticker3 instanceof C733480Sj9)) {
                    baseSticker3.LLIIIZ(false);
                    InterfaceC732920SiF infoStickerEditApi = D0().hf0().getInfoStickerEditApi();
                    if (infoStickerEditApi != null) {
                        infoStickerEditApi.SQ((C733480Sj9) baseSticker3, false);
                    }
                } else {
                    baseSticker3.LLIIIZ(false);
                }
            }
        }
        InterfaceC732660Shp editStickerServiceApi4 = D0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi4 != null && (stickerContainerServiceImplPE0 = editStickerServiceApi4.pE0()) != null && (listLJLLI = stickerContainerServiceImplPE0.LJLLI()) != null) {
            Iterator<BaseSticker> it2 = listLJLLI.iterator();
            while (it2.hasNext()) {
                it2.next().LLIIIZ(false);
            }
        }
        if (InfiniPackDataReviewerExtKt.LJJIJ(interfaceC741680SwN.getData()) && ExtensionKt.LJIIJ()) {
            boolean z4 = interfaceC738050SqW instanceof BaseSticker;
            Boolean boolValueOf2 = null;
            if (z4) {
                baseSticker = (BaseSticker) interfaceC738050SqW;
            } else {
                baseSticker = null;
            }
            if (baseSticker != null) {
                if (baseSticker.LJJLI() == 23 && C731840SgV.LIZ((BaseSticker) interfaceC738050SqW)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf = Boolean.valueOf(z3);
            } else {
                boolValueOf = null;
            }
            if (z4 && (baseSticker2 = (BaseSticker) interfaceC738050SqW) != null) {
                if (baseSticker2.LJJLI() != 23) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (editStickerServiceApi2 = D0().hf0().getEditStickerServiceApi()) != null && (interfaceC733950SjuXw02 = editStickerServiceApi2.Xw0()) != null && (listLJJIIJZLJL2 = interfaceC733950SjuXw02.LJJIIJZLJL(2)) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listLJJIIJZLJL2) {
                    if (!Intrinsics.areEqual(obj2, interfaceC738050SqW)) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ((BaseSticker) it3.next()).LLIIIZ(false);
                }
            }
            if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE) && (editStickerServiceApi = D0().hf0().getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (listLJJIIJZLJL = interfaceC733950SjuXw0.LJJIIJZLJL(23)) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listLJJIIJZLJL) {
                    BaseSticker baseSticker4 = (BaseSticker) obj3;
                    if (!Intrinsics.areEqual(baseSticker4, interfaceC738050SqW) && baseSticker4.LJJLI() == 23 && C731840SgV.LIZ(baseSticker4)) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    ((BaseSticker) it4.next()).LLIIIZ(false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void s0(com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r17, java.lang.Integer r18, java.util.List r19, int r20) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent.s0(com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent, java.lang.Integer, java.util.List, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x044e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1(X.InterfaceC738050SqW r15, boolean r16, java.lang.Integer r17, java.lang.String r18, java.lang.Integer r19) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent.A1(X.0SqW, boolean, java.lang.Integer, java.lang.String, java.lang.Integer):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditTextPanelBottomAreaComponent(C740510SuU parentScene, ObjectContainer diContainer, MutableLiveData currentEditStickerState, C694510R5y editingStickerChangedEvent, C694510R5y panelOperationEvent, C689040Qtf allowAutoUpdateTextAudio) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(currentEditStickerState, "currentEditStickerState");
        Intrinsics.checkNotNullParameter(editingStickerChangedEvent, "editingStickerChangedEvent");
        Intrinsics.checkNotNullParameter(panelOperationEvent, "panelOperationEvent");
        Intrinsics.checkNotNullParameter(allowAutoUpdateTextAudio, "allowAutoUpdateTextAudio");
        this.a = diContainer;
        this.b = currentEditStickerState;
        this.c = editingStickerChangedEvent;
        this.d = panelOperationEvent;
        this.e = allowAutoUpdateTextAudio;
        this.f = C680170QfM.LIZ(diContainer, KeyboardWatcher.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 824));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 825));
        this.i = new C738060SqX();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.f13531m = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC740550SuY.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC727360SYh.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC740560SuZ.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC679790Qek.class);
        this.r = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.s = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f13532t = C680170QfM.LIZ(diContainer, CreationData.class);
        this.u = C680170QfM.LIZ(diContainer, InterfaceC732660Shp.class);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC737250SpE.class);
        this.w = C680170QfM.LIZIZ(diContainer, InterfaceC734300SkT.class);
        this.x = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.y = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.z = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.A = C680170QfM.LIZIZ(diContainer, InterfaceC740660Suj.class);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 828));
        this.I = new RenamedArrayMap();
        this.f13529J = new RenamedArrayMap();
        this.K = new RenamedArrayMap();
        this.L = new RenamedArrayMap();
        this.M = new RenamedArrayMap();
        this.P = new TextReadModel(0, -2, 0, -2, false, -1, "", 0, null, null, new ArrayList(), null, new ArrayList(), null, null, "", false, null, null);
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(338));
        this.R = new C740650Sui(this);
        this.T = new ALambdaS848S0100000_17(this, 827);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067 A[PHI: r25
      0x0067: PHI (r25v5 java.lang.String) = (r25v1 java.lang.String), (r25v6 java.lang.String) binds: [B:35:0x0065, B:31:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0166 A[PHI: r25
      0x0166: PHI (r25v3 java.lang.String) = (r25v1 java.lang.String), (r25v5 java.lang.String) binds: [B:35:0x0065, B:37:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 t0(com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent r52, float r53, float r54, float r55, float r56, java.util.List r57, boolean r58, int r59, int r60, java.lang.Float r61, X.C740540SuX r62, kotlin.jvm.functions.Function1 r63, int r64) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent.t0(com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaComponent, float, float, float, float, java.util.List, boolean, int, int, java.lang.Float, X.0SuX, kotlin.jvm.functions.Function1, int):com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2");
    }
}
