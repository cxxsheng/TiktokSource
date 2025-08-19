package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C0SNM;
import X.C0SPH;
import X.C0SPJ;
import X.C0SPL;
import X.C0SPM;
import X.C0SPR;
import X.C1DRD;
import X.C1G59;
import X.C675660QVl;
import X.C675670QVm;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C718060RzN;
import X.InterfaceC1882870yzK;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC724950SPa;
import Y.ACListenerS544S0100000_17;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.AdvanceEditorExitCheckPackLockState;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.NavigationBarScene;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectPanelComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorNavigationBarComponent extends UISlotComponent<ADVEditorNavigationBarAPI, NavigationBarScene, C675660QVl, C675670QVm> implements InterfaceC1882870yzK, ADVEditorNavigationBarAPI, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<C0SPR> f13159m;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorNavigationBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI
    public final C694510R5y as0() {
        return this.f13159m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getHideAnimationRes() {
        return R.anim.__res_0x7f010442;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f010441;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C675660QVl> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 432);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C675670QVm> getSceneActions() {
        return new ALambdaS847S0100000_16(this, 985);
    }

    public final C0SPH u0() {
        return (C0SPH) this.c.getValue(this, n[1]);
    }

    public final FragmentActivity x0() {
        return (FragmentActivity) this.b.getValue(this, n[0]);
    }

    public final ADVEditorLegacyApi z0() {
        return (ADVEditorLegacyApi) this.d.getValue(this, n[2]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t0() {
        C0SPM c0spm;
        if (((Boolean) AdvanceEditorExitCheckPackLockState.LIZ.getValue()).booleanValue() && (c0spm = (C0SPM) ((InfiniWindowsPreviewApi) this.h.getValue(this, n[6])).WL().getValue()) != null && c0spm.LIZ) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(c0spm.LIZIZ, null, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(123), 31, null);
            C718060RzN c718060RzN = C718060RzN.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exit adv editor pack locked, from=");
            sb.append(c0spm.LIZJ);
            sb.append(", focusSet=");
            sb.append(strJoinToString$default);
            C1G59.LJI(c718060RzN, StringBuilderCache.release(sb));
            CreativeMonitorExperiment.LJII("adv_editor_exit_check_pack_lock_state", new ALambdaS142S1100000_17(c0spm, strJoinToString$default, 41));
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "fragmentActivity", "getFragmentActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "legacyLogicComponent", "getLegacyLogicComponent()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "advFullScreenApi", "getAdvFullScreenApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorFullScreenAPI;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "stickerPanelApi", "getStickerPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/InfiniStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "bottomBarApiV2", "getBottomBarApiV2()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorBottomBarAPIV2;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorNavigationBarComponent.class, "soundEffectPanelApi", "getSoundEffectPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectPanelComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    public final void A0() {
        if (t0()) {
            return;
        }
        if (z0().f40().getUndoRedoManager().LIZIZ()) {
            ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 433);
            FragmentActivity fragmentActivityX0 = x0();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = x0().getString(R.string.__res_0x7f111fd9);
            c1drd.LIZ.LIZ = x0().getString(R.string.__res_0x7f112124);
            c1drd.LIZ(x0().getString(R.string.__res_0x7f110cca), new ACListenerS544S0100000_17(this, 20));
            c1drd.LIZIZ(x0().getString(R.string.__res_0x7f111e60), new ACListenerS544S0100000_17(aLambdaS848S0100000_17, 21));
            CreativeStyleDialogFactory.LIZ(fragmentActivityX0, 1202, c1drd).show();
            return;
        }
        u0().YS0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r5 = this;
            super.onCreate()
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi r0 = r5.z0()
            com.ss.ugc.android.editor.core.NLEEditorContext r1 = r0.f40()
            java.lang.String r0 = "is_bottom_panel_showing"
            androidx.lifecycle.MutableLiveData r2 = X.C722920SHf.LIZIZ(r1, r0)
            kotlin.jvm.internal.ALambdaS900S0100000_16 r1 = new kotlin.jvm.internal.ALambdaS900S0100000_16
            r0 = 997(0x3e5, float:1.397E-42)
            r1.<init>(r5, r0)
            X.0cm7 r0 = new X.0cm7
            r0.<init>(r1)
            r2.observe(r5, r0)
            X.0SPH r0 = r5.u0()
            X.0Qyv r2 = r0.Y6()
            Y.AObjectS287S0100000_17 r1 = new Y.AObjectS287S0100000_17
            r0 = 75
            r1.<init>(r5, r0)
            r2.observe(r5, r1)
            boolean r0 = X.C724810SOm.LIZ()
            r4 = 7
            if (r0 == 0) goto Ld2
            X.0QfL r1 = r5.i
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarComponent.n
            r0 = r0[r4]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0Seg r0 = (X.InterfaceC730710Seg) r0
            if (r0 == 0) goto L65
            X.0Sp3 r0 = r0.hf0()
            if (r0 == 0) goto L65
            X.0SYh r0 = r0.getTextStickerEditApi()
            if (r0 == 0) goto L65
            X.0Qyv r2 = r0.df1()
            if (r2 == 0) goto L65
        L59:
            if (r2 == 0) goto L65
            Y.AObjectS287S0100000_17 r1 = new Y.AObjectS287S0100000_17
            r0 = 76
            r1.<init>(r5, r0)
            r2.observe(r5, r1)
        L65:
            X.0QfL r1 = r5.i
            kotlin.reflect.KProperty<java.lang.Object>[] r3 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarComponent.n
            r0 = r3[r4]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0Seg r0 = (X.InterfaceC730710Seg) r0
            if (r0 == 0) goto L8f
            X.0Sp3 r0 = r0.hf0()
            if (r0 == 0) goto L8f
            X.0SpE r0 = r0.getReadTextEffectApi()
            if (r0 == 0) goto L8f
            X.0Qyv r2 = r0.vn()
            if (r2 == 0) goto L8f
            Y.AObjectS287S0100000_17 r1 = new Y.AObjectS287S0100000_17
            r0 = 77
            r1.<init>(r5, r0)
            r2.observe(r5, r1)
        L8f:
            boolean r0 = X.C014V.LIZ()
            if (r0 == 0) goto Lc5
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi r0 = r5.z0()
            X.0Qyv r2 = r0.NY0()
            Y.AObjectS287S0100000_17 r1 = new Y.AObjectS287S0100000_17
            r0 = 78
            r1.<init>(r5, r0)
            r2.observe(r5, r1)
        La7:
            X.0QfL r1 = r5.g
            r0 = 5
            r0 = r3[r0]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0SPL r0 = (X.C0SPL) r0
            if (r0 == 0) goto Lc4
            X.0Qtf r2 = r0.o0()
            if (r2 == 0) goto Lc4
            Y.AObjectS287S0100000_17 r1 = new Y.AObjectS287S0100000_17
            r0 = 79
            r1.<init>(r5, r0)
            r2.observe(r5, r1)
        Lc4:
            return
        Lc5:
            java.lang.Class<com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi> r2 = com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi.class
            kotlin.jvm.internal.ALambdaS901S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS901S0100000_17
            r0 = 370(0x172, float:5.18E-43)
            r1.<init>(r5, r0)
            r5.whenReady(r5, r2, r1)
            goto La7
        Ld2:
            X.0QfL r1 = r5.i
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarComponent.n
            r0 = r0[r4]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0Seg r0 = (X.InterfaceC730710Seg) r0
            if (r0 == 0) goto L65
            X.0Sp3 r0 = r0.hf0()
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi r0 = r0.getAdvEditorTextStickerEditorApi()
            if (r0 == 0) goto L65
            X.0Qyv r2 = r0.isShowing()
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarComponent.onCreate():void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI
    public final void Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        int iS0 = s0(from, z);
        int i = getState().LIZLLL;
        if (i == 0 && iS0 == i) {
            return;
        }
        setState(new ALambdaS44S0210000_16(this, z, from, 19));
        this.f13159m.LJI(new C0SPR(from, z));
    }

    public final int s0(ADVEditorNavigationBarAPI.BarShowStateChangeFrom barShowStateChangeFrom, boolean z) {
        Object value;
        MutableLiveData mutableLiveDataTN;
        if (z) {
            return 0;
        }
        int i = C0SPJ.LIZ[barShowStateChangeFrom.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 || i == 4 || i == 5) {
                return 4;
            }
        } else {
            InterfaceC724950SPa interfaceC724950SPa = (InterfaceC724950SPa) this.j.getValue(this, n[8]);
            if (interfaceC724950SPa != null && (mutableLiveDataTN = interfaceC724950SPa.tN()) != null) {
                value = mutableLiveDataTN.getValue();
            } else {
                value = null;
            }
            if (value == BottomBarMenu.CUT) {
                return 4;
            }
        }
        return 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorNavigationBarComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.c = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.d = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.f = C680170QfM.LIZ(diContainer, C0SNM.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SPL.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC724950SPa.class);
        this.k = C680170QfM.LIZIZ(diContainer, ADVEditorSoundEffectPanelComponent.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 431));
        this.f13159m = new C694510R5y<>();
    }
}
