package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C0K3I;
import X.C0SI6;
import X.C0SI7;
import X.C0SKU;
import X.C0SNO;
import X.C0SPD;
import X.C0SPE;
import X.C0SPH;
import X.C0SPL;
import X.C0SPV;
import X.C0SQA;
import X.C1G59;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C718060RzN;
import X.C721170SAm;
import X.C722920SHf;
import X.C723000SHn;
import X.C723060SHt;
import X.C724310SMo;
import X.C724500SNh;
import X.C724960SPb;
import X.C725070SPm;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC724840SOp;
import X.InterfaceC724950SPa;
import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import Y.AObjectS74S0200000_17;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.funchandler.VideoFunctionHandler;
import com.ss.android.ugc.aweme.davinci.bottom.panel.TransitionViewModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarManager;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarSceneV2;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.editor.base.viewmodel.FragmentType;
import com.ss.ugc.android.editor.bottom.viewmodel.AudioViewModel;
import com.ss.ugc.android.editor.bottom.viewmodel.CutViewModel;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorBottomBarComponentV2 extends UISlotComponent<InterfaceC724950SPa, BottomBarSceneV2, C725070SPm, C724960SPb> implements InterfaceC724950SPa, C0SNO, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13153m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final Lazy p;
    public final MutableLiveData<BottomBarMenu> q;
    public BottomBarMenu r;
    public final List<C0SQA> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13154t;
    public final Lazy u;
    public final String v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.v;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getHideAnimationRes() {
        return R.anim.__res_0x7f01043e;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f01043d;
    }

    @Override // X.InterfaceC724950SPa
    public final MutableLiveData tN() {
        return this.q;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C725070SPm> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 416);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C724960SPb> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 419);
    }

    public final ADVEditorLegacyApi A0() {
        return (ADVEditorLegacyApi) this.c.getValue(this, z[0]);
    }

    public final C0SI7 B0() {
        return (C0SI7) this.j.getValue(this, z[9]);
    }

    public final ADVEditorStickerApi D0() {
        return (ADVEditorStickerApi) this.h.getValue(this, z[7]);
    }

    @Override // X.InterfaceC724950SPa
    public final C721170SAm aT0() {
        return (C721170SAm) this.x.getValue();
    }

    @Override // X.InterfaceC724950SPa
    public final VideoFunctionHandler fB0() {
        return (VideoFunctionHandler) this.w.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.o.getValue(this, z[14]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroy();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    public final ADVEditorNavigationBarAPI t0() {
        return (ADVEditorNavigationBarAPI) this.n.getValue(this, z[13]);
    }

    public final C0SPE u0() {
        return (C0SPE) this.g.getValue(this, z[6]);
    }

    @Override // X.InterfaceC724950SPa
    public final C0SPV uC0() {
        return (C0SPV) this.y.getValue();
    }

    public final EditStickerAdaptApi x0() {
        return (EditStickerAdaptApi) this.d.getValue(this, z[1]);
    }

    public final FragmentActivity z0() {
        return (FragmentActivity) this.p.getValue();
    }

    @Override // X.C0SNO
    public final void LLLLZLLIL() throws Exception {
        int iDip2Px;
        C723060SHt c723060SHt = TransitionViewModel.Companion;
        FragmentActivity fragmentActivityZ0 = z0();
        c723060SHt.getClass();
        TransitionViewModel transitionViewModelLIZ = C723060SHt.LIZ(fragmentActivityZ0);
        try {
            iDip2Px = C2274291DtI.LJ(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700ea);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.uic1.adv15", "showTransition", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            iDip2Px = (int) UIUtils.dip2Px(48.0f);
        }
        transitionViewModelLIZ.getPanelMinHeight().setValue(Integer.valueOf(((C0SPH) this.f.getValue(this, z[5])).Oe() - iDip2Px));
        fB0().LIZIZ((C724500SNh) this.u.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "editStickerPanelApi", "getEditStickerPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/InfiniStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "subtitleApi", "getSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "consoleAPI", "getConsoleAPI()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorConsoleAPI;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "advanceTrackApi", "getAdvanceTrackApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "stickerAbilityApi", "getStickerAbilityApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/textsticker/ADVEditorStickerApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "infiniFilterApi", "getInfiniFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorMusicPanelApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "soundEffectPanelApi", "getSoundEffectPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectPanelApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "soundEffectLogicApi", "getSoundEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "advNavigationBar", "getAdvNavigationBar()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorNavigationBarAPI;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(ADVEditorBottomBarComponentV2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl15);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveData<Boolean> liveDataLIZLLL;
        super.onCreate();
        NLEEditorContext nLEEditorContextF40 = A0().f40();
        C722920SHf.LIZIZ(nLEEditorContextF40, "selected_track_slot_event").observe(this, new AObjectS74S0200000_17(nLEEditorContextF40, this, 5));
        C722920SHf.LIZIZ(nLEEditorContextF40, "delete_slot_event").observe(this, new AObjectS155S0100000_17(this, 41));
        C722920SHf.LIZIZ(nLEEditorContextF40, "add_text_click_event").observe(this, new AObjectS155S0100000_17(this, 42));
        C722920SHf.LIZIZ(nLEEditorContextF40, "auto_subtitle_click_event").observe(this, new AObjectS155S0100000_17(this, 43));
        C722920SHf.LIZIZ(nLEEditorContextF40, "auto_subtitle_edit_event").observe(this, new AObjectS155S0100000_17(this, 44));
        C722920SHf.LIZIZ(nLEEditorContextF40, "auto_subtitle_style_event").observe(this, new AObjectS155S0100000_17(this, 45));
        C722920SHf.LIZIZ(nLEEditorContextF40, "add_sticker_click_event").observe(this, new AObjectS155S0100000_17(this, 46));
        C722920SHf.LIZIZ(nLEEditorContextF40, "auto_subtitle_delete_event").observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 348)));
        C722920SHf.LIZIZ(nLEEditorContextF40, "text_edit_event").observe(this, new AObjectS155S0100000_17(this, 47));
        C722920SHf.LIZIZ(nLEEditorContextF40, "text_audio_event").observe(this, new AObjectS155S0100000_17(this, 29));
        C722920SHf.LIZIZ(nLEEditorContextF40, "text_style_event").observe(this, new AObjectS155S0100000_17(this, 30));
        C722920SHf.LIZIZ(nLEEditorContextF40, "text_copy_event").observe(this, new AObjectS155S0100000_17(this, 31));
        C722920SHf.LIZIZ(nLEEditorContextF40, "text_delete_event").observe(this, new AObjectS155S0100000_17(this, 32));
        C722920SHf.LIZIZ(nLEEditorContextF40, "text_apply_current_event").observe(this, new AObjectS155S0100000_17(this, 33));
        C722920SHf.LIZIZ(nLEEditorContextF40, "text_apply_all_event").observe(this, new AObjectS155S0100000_17(this, 34));
        C722920SHf.LIZIZ(nLEEditorContextF40, "sticker_replace_event").observe(this, new AObjectS155S0100000_17(this, 35));
        C722920SHf.LIZIZ(nLEEditorContextF40, "sticker_copy_event").observe(this, new AObjectS155S0100000_17(this, 36));
        C722920SHf.LIZIZ(nLEEditorContextF40, "sticker_mirror_event").observe(this, new AObjectS155S0100000_17(this, 37));
        C722920SHf.LIZIZ(nLEEditorContextF40, "sticker_delete_event").observe(this, new AObjectS155S0100000_17(this, 38));
        C722920SHf.LIZIZ(nLEEditorContextF40, "sticker_apply_current_event").observe(this, new AObjectS155S0100000_17(this, 39));
        C722920SHf.LIZIZ(nLEEditorContextF40, "sticker_apply_all_event").observe(this, new AObjectS155S0100000_17(this, 40));
        InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.i.getValue(this, z[8]);
        if (infiniFilterApi != null && (liveDataLIZLLL = infiniFilterApi.LIZLLL()) != null) {
            liveDataLIZLLL.observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 347)));
        }
        C723000SHn c723000SHn = AudioViewModel.Companion;
        FragmentActivity fragmentActivityZ0 = z0();
        c723000SHn.getClass();
        AudioViewModel audioViewModelLIZ = C723000SHn.LIZ(fragmentActivityZ0);
        audioViewModelLIZ.getShow().observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 349)));
        audioViewModelLIZ.getHide().observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 350)));
        C0SKU c0sku = CutViewModel.Companion;
        FragmentActivity fragmentActivityZ02 = z0();
        c0sku.getClass();
        CutViewModel cutViewModelLIZ = C0SKU.LIZ(fragmentActivityZ02);
        cutViewModelLIZ.getShow().observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 351)));
        cutViewModelLIZ.getHide().observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 352)));
        C723060SHt c723060SHt = TransitionViewModel.Companion;
        FragmentActivity fragmentActivityZ03 = z0();
        c723060SHt.getClass();
        TransitionViewModel transitionViewModelLIZ = C723060SHt.LIZ(fragmentActivityZ03);
        transitionViewModelLIZ.getShow().observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 353)));
        transitionViewModelLIZ.getHide().observe(this, new C0K3I(new ALambdaS901S0100000_17(this, 354)));
        Iterator it = ((ArrayList) ((BottomBarManager) this.f13154t.getValue()).f).iterator();
        while (it.hasNext()) {
            AbsBottomBarItemConfig absBottomBarItemConfig = (AbsBottomBarItemConfig) it.next();
            if (!absBottomBarItemConfig.a) {
                absBottomBarItemConfig.LJI();
                absBottomBarItemConfig.a = true;
            }
            absBottomBarItemConfig.c = (BottomBarManager) this.f13154t.getValue();
            if (!absBottomBarItemConfig.b) {
                if (absBottomBarItemConfig.e.getValue() == 0) {
                    absBottomBarItemConfig.LIZ(absBottomBarItemConfig.LJIIIZ(), false);
                }
                absBottomBarItemConfig.b = true;
            }
        }
        ((BottomBarManager) this.f13154t.getValue()).d.LJ(new AObjectS287S0100000_17(this, 80));
    }

    @Override // X.C0SNO
    public final void setVisible(boolean z2) {
        setState(new ALambdaS27S0010000_17(z2, 7));
    }

    public static ADVEditorNavigationBarAPI.BarShowStateChangeFrom s0(FragmentType fragmentType) {
        int i = C724310SMo.LIZ[fragmentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return ADVEditorNavigationBarAPI.BarShowStateChangeFrom.VOLUME;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return ADVEditorNavigationBarAPI.BarShowStateChangeFrom.TRANSITION;
            }
            return ADVEditorNavigationBarAPI.BarShowStateChangeFrom.SPEED;
        }
        return ADVEditorNavigationBarAPI.BarShowStateChangeFrom.FADE;
    }

    @Override // X.InterfaceC724950SPa
    public final void Pr(BottomBarMenu bottomBarMenu, String str) {
        C0SPE c0speU0;
        if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new BottomBarMenu[]{BottomBarMenu.MUSIC, BottomBarMenu.ADD_MUSIC, BottomBarMenu.ADD_SOUND_EFFECT}), bottomBarMenu) && (c0speU0 = u0()) != null) {
            c0speU0.p21();
        }
        ((BottomBarManager) this.f13154t.getValue()).LIZJ(bottomBarMenu, new ALambdaS142S1100000_17(this, str, 40));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorBottomBarComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.d = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        C680170QfM.LIZIZ(diContainer, C0SPL.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        C680170QfM.LIZIZ(diContainer, C0SPD.class);
        this.f = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SPE.class);
        this.h = C680170QfM.LIZIZ(diContainer, ADVEditorStickerApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.j = C680170QfM.LIZ(diContainer, C0SI7.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0SI6.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC724840SOp.class);
        this.f13153m = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.n = C680170QfM.LIZ(diContainer, ADVEditorNavigationBarAPI.class);
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 417));
        BottomBarMenu bottomBarMenu = BottomBarMenu.DEFAULT;
        this.q = new MutableLiveData<>(bottomBarMenu);
        this.r = bottomBarMenu;
        this.s = new ArrayList();
        this.f13154t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 418));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(259));
        this.v = "ADVEditorBottomBarComponentV2";
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 421));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 415));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 420));
    }
}
