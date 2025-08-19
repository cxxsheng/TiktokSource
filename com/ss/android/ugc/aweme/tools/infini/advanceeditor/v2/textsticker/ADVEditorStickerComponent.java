package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker;

import X.AnonymousClass0111;
import X.C0K3H;
import X.C0S4R;
import X.C0SPE;
import X.C0SPL;
import X.C0SZ2;
import X.C0SZ4;
import X.C0SZ7;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C716190RwM;
import X.C719500S4b;
import X.C721190SAo;
import X.C722920SHf;
import X.C724810SOm;
import X.C727410SYm;
import X.C727480SYt;
import X.C727540SYz;
import X.C731450Sfs;
import X.C732290ShE;
import X.C733090SiW;
import X.C733290Siq;
import X.C733480Sj9;
import X.C733600SjL;
import X.C733610SjM;
import X.C736360Snn;
import X.C737260SpF;
import X.C740220Su1;
import X.C744300T1l;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC732660Shp;
import X.InterfaceC732920SiF;
import X.InterfaceC733950Sju;
import X.InterfaceC737250SpE;
import X.InterfaceC738050SqW;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.StickerMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorStickerComponent extends LogicComponent<ADVEditorStickerApi> implements ADVEditorStickerApi, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13149t;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final MutableLiveData<BaseSticker> l;

    /* renamed from: m, reason: collision with root package name */
    public final C692300Qyv<Boolean> f13150m;
    public Long n;
    public View o;
    public C0SZ7 p;
    public C740220Su1 q;
    public boolean r;
    public final Lazy s;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final C692300Qyv getHasReadTextAudio() {
        return this.f13150m;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final MutableLiveData pU0() {
        return this.l;
    }

    public final InfiniWindowsPreviewApi B0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, f13149t[2]);
    }

    public final InfiniSubtitleApi E0() {
        return (InfiniSubtitleApi) this.g.getValue(this, f13149t[4]);
    }

    public final C0SPE F0() {
        return (C0SPE) this.i.getValue(this, f13149t[6]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.k.getValue(this, f13149t[8]);
    }

    public final ADVEditorNavigationBarAPI u0() {
        return (ADVEditorNavigationBarAPI) this.j.getValue(this, f13149t[7]);
    }

    public final EditStickerAdaptApi x0() {
        return (EditStickerAdaptApi) this.d.getValue(this, f13149t[1]);
    }

    public final ADVEditorLegacyApi z0() {
        return (ADVEditorLegacyApi) this.f.getValue(this, f13149t[3]);
    }

    public final InterfaceC733950Sju D0() {
        InterfaceC732660Shp editStickerServiceApi = x0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null) {
            return editStickerServiceApi.Xw0();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final boolean H9() {
        String str;
        BaseSticker value = this.l.getValue();
        if (!(value instanceof C733610SjM) || (str = ((C733610SjM) value).b1) == null) {
            return false;
        }
        InfiniSubtitleApi infiniSubtitleApiE0 = E0();
        if (infiniSubtitleApiE0 != null) {
            infiniSubtitleApiE0.jc(str);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void LLLFZ() {
        C0SZ4 infoStickerApi;
        BaseSticker value = this.l.getValue();
        if ((value instanceof C733480Sj9) && (infoStickerApi = x0().hf0().getInfoStickerApi()) != null) {
            infoStickerApi.LL0((C733480Sj9) value);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void ek1() {
        InterfaceC733950Sju interfaceC733950SjuM6;
        BaseSticker value = this.l.getValue();
        if (value != null && (interfaceC733950SjuM6 = x0().M6(value.j)) != null) {
            interfaceC733950SjuM6.LJJJ(value);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        wp(false);
        InterfaceC737250SpE readTextEffectApi = x0().hf0().getReadTextEffectApi();
        if (readTextEffectApi != null) {
            readTextEffectApi.Yb0(null);
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (!AnonymousClass0111.LIZ()) {
            C727540SYz c727540SYz = (C727540SYz) this.s.getValue();
            QmiHandler.removeCallbacks2(c727540SYz.LIZIZ, c727540SYz.LIZJ);
        }
        if (C0S4R.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuD0 = D0();
            if (interfaceC733950SjuD0 != null) {
                interfaceC733950SjuD0.LJIILJJIL(C731450Sfs.LIZ);
            }
            InterfaceC733950Sju interfaceC733950SjuD02 = D0();
            if (interfaceC733950SjuD02 != null) {
                interfaceC733950SjuD02.LJII();
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        InterfaceC733950Sju interfaceC733950SjuD0;
        super.onResume();
        if (!AnonymousClass0111.LIZ()) {
            C727540SYz c727540SYz = (C727540SYz) this.s.getValue();
            c727540SYz.LIZIZ.post(c727540SYz.LIZJ);
        }
        if (C0S4R.LIZ() && (interfaceC733950SjuD0 = D0()) != null) {
            interfaceC733950SjuD0.LJIILJJIL(C727480SYt.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void rs0() {
        C0SPL c0spl;
        if (PN() == null) {
            CreativeStyleToastFactory.LIZJ((Context) this.c.getValue(this, f13149t[0]), "当前位置无法添加");
        } else if (PN() != null && (c0spl = (C0SPL) this.h.getValue(this, f13149t[5])) != null) {
            c0spl.LJJLIIJ("advance_add_sticker", true);
        }
    }

    public final Pair<Integer, Integer> PN() {
        int duration = x0().jy().LJIIJJI().getDuration();
        int playProgress = x0().jy().LJIIJJI().getPlayProgress();
        int i = duration - playProgress;
        if (i > 3000) {
            return TuplesKt.to(Integer.valueOf(playProgress), Integer.valueOf(playProgress + 3000));
        }
        if (i >= 100) {
            return TuplesKt.to(Integer.valueOf(playProgress), Integer.valueOf(duration));
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorStickerComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "previewWindowApi", "getPreviewWindowApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "subtitleApi", "getSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "editStickerPanelApi", "getEditStickerPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/InfiniStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "trackApi", "getTrackApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "advNavigationBar", "getAdvNavigationBar()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorNavigationBarAPI;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorStickerComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl9);
        f13149t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void O41() {
        C733090SiW c733090SiW;
        String str;
        NLETrack first;
        BaseSticker value = this.l.getValue();
        if (!(value instanceof C733090SiW) || (str = (c733090SiW = (C733090SiW) value).f2227Y) == null) {
            return;
        }
        NLEModel nLEModelLJIIIZ = B0().r5().getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        Pair<NLETrack, NLETrackSlot> pairLIZJ = C719500S4b.LIZJ(nLEModelLJIIIZ, str);
        x0().jy().getEditor().LJII();
        InterfaceC732920SiF infoStickerEditApi = x0().hf0().getInfoStickerEditApi();
        if (infoStickerEditApi != null) {
            infoStickerEditApi.kW(str, c733090SiW.j);
        }
        x0().jy().getEditor().LJLLLLLL();
        NLETrackSlot second = null;
        x0().jy().getEditor().LJIIIZ(null, null, ActionType.DELETE_SUB_TILE_STICKER.getNameId());
        NLEEditorContext nLEEditorContextF40 = z0().f40();
        NLETrackType nLETrackType = NLETrackType.STICKER;
        if (pairLIZJ != null) {
            first = pairLIZJ.getFirst();
            second = pairLIZJ.getSecond();
        } else {
            first = null;
        }
        C722920SHf.LJIJI(nLEEditorContextF40, "delete_slot_event", new C721190SAo(nLETrackType, first, second));
        InfiniSubtitleApi infiniSubtitleApiE0 = E0();
        if (infiniSubtitleApiE0 != null) {
            infiniSubtitleApiE0.Aa();
        }
        wp(true);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void Wp0() {
        BaseSticker value = this.l.getValue();
        if (value instanceof TextStickerV2) {
            ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi = x0().hf0().getAdvEditorTextStickerAbilityApi();
            if (advEditorTextStickerAbilityApi != null) {
                advEditorTextStickerAbilityApi.Fb1((TextStickerV2) value, 0, -2, B0().r5().getData().getUuid());
            }
            value.D = 0;
            x0().jy().getEditor().LJIIIZ(null, null, ActionType.EDIT_TEXT_STICKER.getNameId());
            CreationData creationData = getCreationData();
            if (creationData != null) {
                StickerMobHelper.LJ(creationData);
            }
        } else if (value instanceof C733600SjL) {
            ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2 = x0().hf0().getAdvEditorTextStickerAbilityApi();
            if (advEditorTextStickerAbilityApi2 != null) {
                advEditorTextStickerAbilityApi2.AV0((C733600SjL) value, 0, -2, B0().r5().getData().getUuid());
            }
            value.D = 0;
            x0().jy().getEditor().LJIIIZ(null, null, ActionType.EDIT_TEXT_STICKER.getNameId());
            CreationData creationData2 = getCreationData();
            if (creationData2 != null) {
                StickerMobHelper.LJ(creationData2);
            }
        } else {
            x0().jy().getEditor().LJII();
            if (value != null) {
                value.LLIIJLIL(0, -2);
            }
            x0().jy().getEditor().LJLLLLLL();
            if (value != null) {
                value.D = 0;
            }
            x0().jy().getEditor().LJIIIZ(null, null, ActionType.EDIT_INFO_STICKER.getNameId());
            if (value == null) {
                return;
            }
        }
        N0(value, null);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void MT0() {
        BaseSticker value = this.l.getValue();
        Pair<Long, Long> playTimeInTrack = B0().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJ().getPlayTimeInTrack();
        if (value instanceof TextStickerV2) {
            ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi = x0().hf0().getAdvEditorTextStickerAbilityApi();
            if (advEditorTextStickerAbilityApi != null) {
                advEditorTextStickerAbilityApi.Fb1((TextStickerV2) value, (int) playTimeInTrack.getFirst().longValue(), (int) playTimeInTrack.getSecond().longValue(), B0().r5().getData().getUuid());
            }
            value.D = 1;
            x0().jy().getEditor().LJIIIZ(null, null, ActionType.EDIT_TEXT_STICKER.getNameId());
            CreationData creationData = getCreationData();
            if (creationData != null) {
                StickerMobHelper.LIZLLL(creationData);
            }
        } else if (value instanceof C733600SjL) {
            ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2 = x0().hf0().getAdvEditorTextStickerAbilityApi();
            if (advEditorTextStickerAbilityApi2 != null) {
                advEditorTextStickerAbilityApi2.AV0((C733600SjL) value, (int) playTimeInTrack.getFirst().longValue(), (int) playTimeInTrack.getSecond().longValue(), B0().r5().getData().getUuid());
            }
            value.D = 1;
            x0().jy().getEditor().LJIIIZ(null, null, ActionType.EDIT_TEXT_STICKER.getNameId());
            CreationData creationData2 = getCreationData();
            if (creationData2 != null) {
                StickerMobHelper.LIZLLL(creationData2);
            }
        } else {
            x0().jy().getEditor().LJII();
            if (value != null) {
                value.LLIIJLIL((int) playTimeInTrack.getFirst().longValue(), (int) playTimeInTrack.getSecond().longValue());
            }
            x0().jy().getEditor().LJLLLLLL();
            if (value != null) {
                value.D = 1;
            }
            x0().jy().getEditor().LJIIIZ(null, null, ActionType.EDIT_INFO_STICKER.getNameId());
            if (value == null) {
                return;
            }
        }
        N0(value, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Object parent;
        C694510R5y c694510R5yIc0;
        C692300Qyv c692300QyvDf1;
        MutableLiveData mutableLiveDataAI0;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        MutableLiveData mutableLiveDataLJJJJL;
        View view;
        Function0 function0;
        View view2;
        super.onCreate();
        Pair pair = (Pair) x0().Ak().getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (pair != null && (function0 = (Function0) pair.getSecond()) != null && (view2 = (View) function0.invoke()) != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._03i_res_0x7f0ab01e);
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS54S0100000_17(this, 63));
        }
        InterfaceC732660Shp editStickerServiceApi = x0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (mutableLiveDataLJJJJL = interfaceC733950SjuXw0.LJJJJL()) != null) {
            mutableLiveDataLJJJJL.observe(this, new AObjectS287S0100000_17(this, 65));
        }
        if (!AnonymousClass0111.LIZ()) {
            ((C727540SYz) this.s.getValue()).LIZLLL = new C0SZ2() { // from class: X.0SYn
                @Override // X.C0SZ2
                public final void LIZ() {
                    Pair pair2;
                    InterfaceC733950Sju interfaceC733950SjuD0;
                    InterfaceC733950Sju interfaceC733950SjuD02;
                    InterfaceC733950Sju interfaceC733950SjuXw02;
                    List<BaseSticker> listLJLLI;
                    boolean z;
                    InterfaceC732660Shp editStickerServiceApi2 = this.LIZ.x0().hf0().getEditStickerServiceApi();
                    if (editStickerServiceApi2 != null && (interfaceC733950SjuXw02 = editStickerServiceApi2.Xw0()) != null && (listLJLLI = interfaceC733950SjuXw02.LJLLI()) != null) {
                        ADVEditorStickerComponent aDVEditorStickerComponent = this.LIZ;
                        for (BaseSticker baseSticker : listLJLLI) {
                            long jFc1 = aDVEditorStickerComponent.B0().fc1();
                            boolean z2 = true;
                            if (baseSticker.w && baseSticker.LJJIIZ()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (baseSticker.LJJJLZIJ() * 1000 > jFc1 || (baseSticker.LJJIIZI() != -2 && baseSticker.LJJIIZI() * 1000 != 0 && jFc1 > (baseSticker.LJJIIZI() * 1000) + 1)) {
                                z2 = false;
                            }
                            if (!baseSticker.LJJJJL() && z) {
                                baseSticker.LLIIIZ(z2);
                            }
                        }
                    }
                    BaseSticker value = this.LIZ.l.getValue();
                    if (value == null) {
                        return;
                    }
                    long jFc12 = this.LIZ.B0().fc1();
                    Object obj = null;
                    if (value instanceof C733090SiW) {
                        C733090SiW c733090SiW = (C733090SiW) value;
                        Iterator<T> it = c733090SiW.W.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C0SFO) next).LIZIZ.getStickerUuid(), c733090SiW.f2227Y)) {
                                obj = next;
                                break;
                            }
                        }
                        C0SFO c0sfo = (C0SFO) obj;
                        if (c0sfo == null || (pair2 = TuplesKt.to(Integer.valueOf(c0sfo.LIZ.LJIILIIL), Integer.valueOf(c0sfo.LIZ.LJIILJJIL))) == null) {
                            pair2 = TuplesKt.to(0, 0);
                        }
                    } else if (value instanceof C733610SjM) {
                        C733610SjM c733610SjM = (C733610SjM) value;
                        Iterator<T> it2 = c733610SjM.V0.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((C732290ShE) next2).LIZIZ.getUuid(), c733610SjM.b1)) {
                                obj = next2;
                                break;
                            }
                        }
                        C732290ShE c732290ShE = (C732290ShE) obj;
                        if (c732290ShE == null || (pair2 = TuplesKt.to(Integer.valueOf(c732290ShE.LIZIZ.getStartTime()), Integer.valueOf(c732290ShE.LIZIZ.getEndTime()))) == null) {
                            pair2 = TuplesKt.to(0, 0);
                        }
                    } else {
                        pair2 = TuplesKt.to(Integer.valueOf(value.LJJJLZIJ()), Integer.valueOf(value.LJJIIZI()));
                    }
                    int iIntValue = ((Number) pair2.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair2.getSecond()).intValue();
                    if (jFc12 >= iIntValue * 1000 && (iIntValue2 == 0 || iIntValue2 == -2 || jFc12 <= iIntValue2 * 1000)) {
                        ADVEditorStickerComponent aDVEditorStickerComponent2 = this.LIZ;
                        if (C0S4R.LIZ() && (interfaceC733950SjuD02 = aDVEditorStickerComponent2.D0()) != null) {
                            interfaceC733950SjuD02.LJJJ(value);
                        }
                        if (!C0S4R.LIZ() && !value.LJLIL()) {
                            if (value.LJJLI() == 5 && (value instanceof C733480Sj9)) {
                                C733480Sj9 c733480Sj9 = (C733480Sj9) value;
                                c733480Sj9.f2231O.LJJIIZ().getHelpBoxView().LJIJ();
                                if (!c733480Sj9.L.LIZ.LJJIIJ) {
                                    c733480Sj9.f2231O.LJJIIZ().getHelpBoxView().LJI();
                                }
                            }
                            if (value.LJJLI() == 0 && (value instanceof C733480Sj9)) {
                                ((C733480Sj9) value).f2231O.LJJIIZ().getHelpBoxView().LJIIZILJ();
                            }
                            if (value.LJJLI() == 11 && (value instanceof C733480Sj9)) {
                                ((C733480Sj9) value).f2231O.LJJIIZ().getHelpBoxView().LJIIZILJ();
                            }
                            value.LLIIJI(false);
                            return;
                        }
                        return;
                    }
                    ADVEditorStickerComponent aDVEditorStickerComponent3 = this.LIZ;
                    if (C0S4R.LIZ() && (interfaceC733950SjuD0 = aDVEditorStickerComponent3.D0()) != null) {
                        interfaceC733950SjuD0.LJII();
                    }
                    if (C0S4R.LIZ() || !value.LJLIL()) {
                        return;
                    }
                    value.LJLIIL();
                }
            };
        }
        C0SZ4 infoStickerApi = x0().hf0().getInfoStickerApi();
        if (infoStickerApi != null && (mutableLiveDataAI0 = infoStickerApi.AI0()) != null) {
            mutableLiveDataAI0.observe(this, new C0K3H(new ALambdaS901S0100000_17(this, 335)));
        }
        C722920SHf.LIZIZ(z0().f40(), "selected_track_slot_event").observe(this, new AObjectS287S0100000_17(this, 66));
        this.l.observe(this, new C0K3H(new ALambdaS901S0100000_17(this, 337)));
        if (C724810SOm.LIZ()) {
            InterfaceC727360SYh textStickerEditApi = x0().hf0().getTextStickerEditApi();
            if (textStickerEditApi != null && (c692300QyvDf1 = textStickerEditApi.df1()) != null) {
                c692300QyvDf1.observe(this, new AObjectS287S0100000_17(this, 67));
            }
            x0().a70().observe(this, new AObjectS287S0100000_17(this, 68));
            x0().jo0().observe(this, new AObjectS287S0100000_17(this, 69));
            InterfaceC727360SYh textStickerEditApi2 = x0().hf0().getTextStickerEditApi();
            if (textStickerEditApi2 != null && (c694510R5yIc0 = textStickerEditApi2.Ic0()) != null) {
                c694510R5yIc0.observe(this, new AObjectS287S0100000_17(this, 70));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void zz0(C737260SpF enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        x0().TP(enterParams);
    }

    public final void I0(InterfaceC738050SqW interfaceC738050SqW) {
        Pair<C0SZ7, C740220Su1> pairT0 = t0(interfaceC738050SqW);
        C0SZ7 first = pairT0.getFirst();
        C740220Su1 second = pairT0.getSecond();
        this.p = first;
        this.q = second;
        C716190RwM c716190RwM = C716190RwM.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markCurrentEditingTargetState state:");
        sb.append(first);
        sb.append(", position:");
        sb.append(second);
        c716190RwM.LIZ(StringBuilderCache.release(sb));
    }

    public ADVEditorStickerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "ADVEditorStickerAbilityComponent";
        this.c = C680170QfM.LIZ(diContainer, Activity.class);
        this.d = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SPL.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0SPE.class);
        this.j = C680170QfM.LIZ(diContainer, ADVEditorNavigationBarAPI.class);
        this.k = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.l = new MutableLiveData<>();
        this.f13150m = new C692300Qyv<>(Boolean.FALSE);
        this.n = 0L;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 412));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C740220Su1 A0(InterfaceC738050SqW interfaceC738050SqW) throws Resources.NotFoundException {
        String string = C2274291DtI.LJFF(this).getResources().getString(R.string.__res_0x7f11719a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (interfaceC738050SqW instanceof TextStickerV2) {
            TextStickerV2 textStickerV2 = (TextStickerV2) interfaceC738050SqW;
            if (Intrinsics.areEqual(C744300T1l.LJIIZILJ(textStickerV2.LLIILII().LIZIZ.getTextList()), string)) {
                C733290Siq c733290Siq = textStickerV2.a;
                return new C740220Su1(c733290Siq.LIZ, c733290Siq.LIZIZ, c733290Siq.LJIIIIZZ, c733290Siq.LJII);
            }
            return C727410SYm.LIZ((BaseSticker) interfaceC738050SqW);
        }
        if (interfaceC738050SqW instanceof C733600SjL) {
            return C727410SYm.LIZ((BaseSticker) interfaceC738050SqW);
        }
        return null;
    }

    public final Pair<C0SZ7, C740220Su1> t0(InterfaceC738050SqW interfaceC738050SqW) throws Resources.NotFoundException {
        C740220Su1 c740220Su1A0;
        Object objLi1 = null;
        if (interfaceC738050SqW instanceof TextStickerV2) {
            ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi = x0().hf0().getAdvEditorTextStickerAbilityApi();
            if (advEditorTextStickerAbilityApi != null) {
                objLi1 = advEditorTextStickerAbilityApi.ha0((TextStickerV2) interfaceC738050SqW);
            }
            c740220Su1A0 = A0(interfaceC738050SqW);
        } else if (interfaceC738050SqW instanceof C733600SjL) {
            ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2 = x0().hf0().getAdvEditorTextStickerAbilityApi();
            if (advEditorTextStickerAbilityApi2 != null) {
                objLi1 = advEditorTextStickerAbilityApi2.Li1((C733600SjL) interfaceC738050SqW);
            }
            c740220Su1A0 = A0(interfaceC738050SqW);
        } else {
            c740220Su1A0 = null;
        }
        return new Pair<>(objLi1, c740220Su1A0);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void wp(boolean z) {
        boolean z2;
        C0SPE c0speF0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        if (this.l.getValue() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        BaseSticker value = this.l.getValue();
        if (value != null) {
            value.LJLIIL();
        }
        if (C0S4R.LIZ() && (editStickerServiceApi = x0().hf0().getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null) {
            interfaceC733950SjuXw0.LJII();
        }
        if (this.l.getValue() != null) {
            if (AnonymousClass0111.LIZ()) {
                BaseSticker value2 = this.l.getValue();
                if (value2 instanceof C733090SiW) {
                    ((C733090SiW) value2).f2227Y = null;
                }
                if (value2 instanceof C733610SjM) {
                    ((C733610SjM) value2).b1 = null;
                }
            }
            this.l.setValue(null);
        }
        this.n = null;
        if (z2 && z && (c0speF0 = F0()) != null) {
            c0speF0.f0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd  */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void It(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi.CopyStickerFrom r8) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent.It(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi$CopyStickerFrom):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0151  */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.tools.sticker.manager.BaseSticker r7) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent.h2(com.ss.android.ugc.tools.sticker.manager.BaseSticker):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wb0(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi.RemoveStickerFrom r9) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent.wb0(com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi$RemoveStickerFrom):void");
    }

    public final void P0(C733480Sj9 c733480Sj9, String str) {
        if (!AnonymousClass0111.LIZ() && (c733480Sj9 instanceof C733090SiW)) {
            ((C733090SiW) c733480Sj9).f2227Y = str;
        }
        x0().jy().getEditor().LJJIJL(str, null, new ALambdaS490S0200000_17(this, c733480Sj9, 123));
    }

    public final void O0(C733610SjM c733610SjM, TextTemplateStickerModel textTemplateStickerModel) {
        c733610SjM.b1 = textTemplateStickerModel.getUuid();
        x0().jy().getEditor().LJI(textTemplateStickerModel.getUuid(), B0().r5().getData().getUuid(), new ALambdaS240S0300000_17(this, textTemplateStickerModel, c733610SjM, 49));
        if (!B0().isPlaying()) {
            B0().Ci0();
        }
    }

    public final void Q0(InterfaceC738050SqW interfaceC738050SqW, ActionType actionType) {
        C740220Su1 c740220Su1;
        C716190RwM c716190RwM = C716190RwM.LIZJ;
        c716190RwM.LIZ("tryMarkDoneForTextPanel: called");
        Pair<C0SZ7, C740220Su1> pairT0 = t0(interfaceC738050SqW);
        C0SZ7 first = pairT0.getFirst();
        C740220Su1 second = pairT0.getSecond();
        if (this.p != null && (c740220Su1 = this.q) != null) {
            if (Intrinsics.areEqual(c740220Su1, second) && Intrinsics.areEqual(this.p, first)) {
                c716190RwM.LIZ("tryMarkDoneForTextPanel: done not called");
                return;
            } else {
                c716190RwM.LIZ("tryMarkDoneForTextPanel: stickers has diff, done called");
                B0().r5().getEditor().LJIIZILJ().LJLZ(null, null, actionType.getNameId());
                return;
            }
        }
        c716190RwM.LJ("tryMarkDoneForTextPanel: Snapshot == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N0(com.ss.android.ugc.tools.sticker.manager.BaseSticker r5, java.lang.String r6) {
        /*
            r4 = this;
            X.0SPE r0 = r4.F0()
            if (r0 != 0) goto L7
            return
        L7:
            X.0SPE r1 = r4.F0()
            if (r1 == 0) goto L12
            com.ss.android.ugc.aweme.shortvideo.infini.EditMode r0 = com.ss.android.ugc.aweme.shortvideo.infini.EditMode.STICKER
            r1.oh1(r0)
        L12:
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi r0 = r4.z0()
            com.ss.ugc.android.editor.core.NLEEditorContext r3 = r0.f40()
            boolean r0 = r5 instanceof X.C733480Sj9
            r2 = 0
            if (r0 == 0) goto L80
            boolean r0 = r5 instanceof X.C733090SiW
            if (r0 == 0) goto L75
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r6)
            if (r0 != 0) goto L3f
            X.0Sj9 r5 = (X.C733480Sj9) r5
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.B0()
            long r0 = r0.fc1()
            int r0 = X.C724850SOq.LIZ(r0)
            X.0SZB r0 = r5.LLIILII(r0)
            if (r0 == 0) goto Lc8
            java.lang.String r6 = r0.LIZIZ
        L3f:
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r1 = r3.getSelectedTrackSlot()
            if (r1 == 0) goto L4d
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = X.C722920SHf.LJIIJ(r3)
            com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType r2 = com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt.LIZIZ(r0, r1)
        L4d:
            if (r6 != 0) goto L69
            com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType r0 = com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType.NLE_RENDER_INFO_STICKER
            if (r2 == r0) goto L5f
            com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType r0 = com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType.TEXT
            if (r2 == r0) goto L5f
            com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType r0 = com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType.SUBTITLE
            if (r2 == r0) goto L5f
            com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType r0 = com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType.SUBTITLE_TEXT_TEMPLATE
            if (r2 != r0) goto L68
        L5f:
            X.0SPE r0 = r4.F0()
            if (r0 == 0) goto L68
            r0.f0()
        L68:
            return
        L69:
            X.0SPE r1 = r4.F0()
            if (r1 == 0) goto L68
            com.ss.ugc.android.editor.track.widget.TrackStyle r0 = com.ss.ugc.android.editor.track.widget.TrackStyle.CLIP
            r1.EG0(r6, r0)
            return
        L75:
            X.0Sj9 r5 = (X.C733480Sj9) r5
            X.0SFO r0 = r5.L
            com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel r0 = r0.LIZIZ
            java.lang.String r6 = r0.getStickerUuid()
            goto L3f
        L80:
            boolean r0 = r5 instanceof com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2
            if (r0 == 0) goto L91
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r5 = (com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2) r5
            X.0SFP r0 = r5.LLIILII()
            com.ss.android.ugc.tools.sticker.text.TextStickerModel r0 = r0.LIZIZ
            java.lang.String r6 = r0.getStickerNleUuid()
            goto L3f
        L91:
            boolean r0 = r5 instanceof X.C733610SjM
            if (r0 == 0) goto Lb8
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r6)
            if (r0 != 0) goto L3f
            X.0SjM r5 = (X.C733610SjM) r5
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r4.B0()
            long r0 = r0.fc1()
            int r0 = X.C724850SOq.LIZ(r0)
            X.0ShE r0 = r5.LLILIL(r0)
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto Lc8
            java.lang.String r6 = r0.getUuid()
            goto L3f
        Lb8:
            boolean r0 = r5 instanceof X.C733600SjL
            if (r0 == 0) goto Lc8
            X.0SjL r5 = (X.C733600SjL) r5
            X.0ShE r0 = r5.L
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            java.lang.String r6 = r0.getUuid()
            goto L3f
        Lc8:
            r6 = r2
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent.N0(com.ss.android.ugc.tools.sticker.manager.BaseSticker, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    public final void UP(BaseSticker baseSticker, boolean z) {
        String uuid;
        TextTemplateStickerModel textTemplateStickerModel;
        InterfaceC733950Sju interfaceC733950SjuM6;
        C736360Snn c736360SnnLJIIIZ;
        if (!Intrinsics.areEqual(this.l.getValue(), baseSticker)) {
            this.l.setValue(baseSticker);
            if (baseSticker != null) {
                if (baseSticker instanceof C733480Sj9) {
                    C733480Sj9 c733480Sj9 = (C733480Sj9) baseSticker;
                    if (x0().jy().getEditor().LJLJLLL(c733480Sj9.L.LIZIZ.getStickerUuid(), c733480Sj9.j)) {
                        x0().jy().getEditor().LJJJJZI(c733480Sj9.L.LIZIZ.getStickerUuid(), c733480Sj9.j);
                    }
                }
                if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ() && (interfaceC733950SjuM6 = x0().M6(baseSticker.j)) != null && (c736360SnnLJIIIZ = interfaceC733950SjuM6.LJIIIZ()) != null) {
                    c736360SnnLJIIIZ.LJIILIIL(baseSticker);
                }
            }
        }
        this.n = Long.valueOf(B0().fc1() / 1000);
        if (ADVEditorExtKt.LJI(baseSticker) && (baseSticker instanceof C733610SjM)) {
            if (z) {
                C733610SjM c733610SjM = (C733610SjM) baseSticker;
                Long l = this.n;
                Intrinsics.checkNotNull(l);
                C732290ShE c732290ShELLILIL = c733610SjM.LLILIL((int) l.longValue());
                if (c732290ShELLILIL != null && (textTemplateStickerModel = c732290ShELLILIL.LIZIZ) != null) {
                    uuid = textTemplateStickerModel.getUuid();
                } else {
                    uuid = null;
                }
                c733610SjM.b1 = uuid;
            } else {
                return;
            }
        } else if (!z) {
            return;
        }
        if (baseSticker != null) {
            N0(baseSticker, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void lN(boolean r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.tools.sticker.manager.BaseSticker> r0 = r5.l
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.tools.sticker.manager.BaseSticker r3 = (com.ss.android.ugc.tools.sticker.manager.BaseSticker) r3
            if (r3 != 0) goto Lb
            return
        Lb:
            boolean r0 = com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt.LJI(r3)
            r4 = 1
            r2 = 0
            if (r0 == 0) goto Lb9
            boolean r0 = r3 instanceof X.C733610SjM
            if (r0 == 0) goto Lb9
            if (r6 != 0) goto L9f
            if (r7 != 0) goto Lae
            if (r8 != 0) goto Lae
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI r1 = r5.u0()
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI$BarShowStateChangeFrom r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI.BarShowStateChangeFrom.CLICK_EDIT_SUBTITLE
            r1.Gd(r0, r2)
        L26:
            r5.wp(r4)
            r4 = 0
            if (r8 == 0) goto L51
            X.0SjM r3 = (X.C733610SjM) r3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r5.B0()
            long r1 = r0.fc1()
            int r0 = (int) r1
            int r0 = r0 / 1000
            X.0ShE r0 = r3.LLILIL(r0)
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r1 = r5.E0()
            if (r1 == 0) goto L50
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L4d
            java.lang.String r4 = r0.getUuid()
        L4d:
            r1.yR(r4)
        L50:
            return
        L51:
            if (r6 == 0) goto L6d
            X.0SjM r3 = (X.C733610SjM) r3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r5.B0()
            long r1 = r0.fc1()
            int r0 = (int) r1
            int r0 = r0 / 1000
            r3.LLILIL(r0)
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r0 = r5.E0()
            if (r0 == 0) goto L50
            r0.dh()
            return
        L6d:
            if (r7 == 0) goto L94
            X.0SjM r3 = (X.C733610SjM) r3
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r5.B0()
            long r1 = r0.fc1()
            int r0 = (int) r1
            int r0 = r0 / 1000
            X.0ShE r0 = r3.LLILIL(r0)
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r1 = r5.E0()
            if (r1 == 0) goto L50
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            if (r0 == 0) goto L90
            java.lang.String r4 = r0.getUuid()
        L90:
            r1.yR(r4)
            return
        L94:
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r1 = r5.E0()
            if (r1 == 0) goto L50
            r0 = 1
            r1.w81(r2, r0)
            return
        L9f:
            if (r7 != 0) goto Lae
            if (r8 != 0) goto Lae
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI r1 = r5.u0()
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI$BarShowStateChangeFrom r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI.BarShowStateChangeFrom.CLICK_EDIT_SUBTITLE
            r1.Gd(r0, r2)
            goto L26
        Lae:
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI r1 = r5.u0()
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI$BarShowStateChangeFrom r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI.BarShowStateChangeFrom.CLICK_SINGLE_EDIT_SUBTITLE
            r1.Gd(r0, r2)
            goto L26
        Lb9:
            if (r6 != 0) goto Ld5
            if (r7 != 0) goto Ld5
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI r1 = r5.u0()
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI$BarShowStateChangeFrom r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI.BarShowStateChangeFrom.CLICK_EDIT_SUBTITLE
            r1.Gd(r0, r2)
        Lc6:
            r5.wp(r4)
            if (r6 == 0) goto Ldf
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r0 = r5.E0()
            if (r0 == 0) goto L50
            r0.dh()
            return
        Ld5:
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI r1 = r5.u0()
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI$BarShowStateChangeFrom r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI.BarShowStateChangeFrom.BATCH_SUBTITLE
            r1.Gd(r0, r2)
            goto Lc6
        Ldf:
            if (r7 == 0) goto Leb
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r0 = r5.E0()
            if (r0 == 0) goto L50
            r0.dh()
            return
        Leb:
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r1 = r5.E0()
            if (r1 == 0) goto L50
            r0 = 1
            r1.w81(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent.lN(boolean, boolean, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (X.C02JH.LIZ(r1, r0) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        if (X.C02JH.LIZ(r1, r0) == true) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(final X.InterfaceC738050SqW r10, boolean r11, final kotlin.jvm.functions.Function0<kotlin.Unit> r12) {
        /*
            r9 = this;
            r4 = r10
            boolean r0 = r4 instanceof X.C733600SjL
            r3 = 1
            if (r0 == 0) goto L4c
            kotlin.Pair r0 = r9.t0(r4)
            java.lang.Object r2 = r0.getFirst()
            X.0SZ7 r2 = (X.C0SZ7) r2
            r0.getSecond()
            r0 = r4
            X.0SjL r0 = (X.C733600SjL) r0
            X.0ShE r0 = r0.L
            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r0 = r0.LIZIZ
            boolean r0 = r0.getHasReadTextAudio()
            if (r0 == 0) goto L3c
            X.0SZ7 r0 = r9.p
            if (r0 == 0) goto L89
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L89
            if (r2 == 0) goto L32
            java.util.List r0 = r2.LIZ()
            if (r0 != 0) goto L36
        L32:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L36:
            boolean r0 = X.C02JH.LIZ(r1, r0)
            if (r0 != r3) goto L89
        L3c:
            boolean r0 = r9.r
            if (r0 == 0) goto L49
            com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.ADD_TEXT_STICKER
        L42:
            r9.Q0(r4, r0)
            r12.invoke()
        L48:
            return
        L49:
            com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.EDIT_TEXT_STICKER
            goto L42
        L4c:
            boolean r0 = r4 instanceof com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2
            if (r0 == 0) goto L3c
            kotlin.Pair r0 = r9.t0(r4)
            java.lang.Object r2 = r0.getFirst()
            X.0SZ7 r2 = (X.C0SZ7) r2
            r0.getSecond()
            r0 = r4
            com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2 r0 = (com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2) r0
            X.0SFP r0 = r0.LLIILII()
            com.ss.android.ugc.tools.sticker.text.TextStickerModel r0 = r0.LIZIZ
            boolean r0 = r0.getHasReadTextAudio()
            if (r0 == 0) goto L3c
            X.0SZ7 r0 = r9.p
            if (r0 == 0) goto L89
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L89
            if (r2 == 0) goto L7e
            java.util.List r0 = r2.LIZ()
            if (r0 != 0) goto L82
        L7e:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L82:
            boolean r0 = X.C02JH.LIZ(r1, r0)
            if (r0 != r3) goto L89
            goto L3c
        L89:
            com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi r0 = r9.x0()
            X.0Sp3 r0 = r0.hf0()
            X.0SpE r3 = r0.getReadTextEffectApi()
            if (r3 == 0) goto L48
            r6 = 0
            X.0SYl r8 = new X.0SYl
            r8.<init>()
            r5 = r11
            r7 = r6
            r3.ef0(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerComponent.s0(X.0SqW, boolean, kotlin.jvm.functions.Function0):void");
    }
}
