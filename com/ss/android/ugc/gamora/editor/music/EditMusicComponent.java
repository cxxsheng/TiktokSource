package com.ss.android.ugc.gamora.editor.music;

import X.AbstractC2274651Dts;
import X.C0S1H;
import X.C0SGI;
import X.C680150QfK;
import X.C680170QfM;
import X.C680400Qfj;
import X.C715310Ruw;
import X.InterfaceC2260691DTs;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC719860S5l;
import X.InterfaceC720800S9b;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.gamora.editor.music.EditMusicScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditMusicComponent extends UiComponent<EditMusicViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final C0SGI j;
    public EditMusicViewModel k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13852m;
    public boolean n;
    public Disposable o;
    public final Function1<Lifecycle, EditMusicViewModel> p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13853t;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditMusicViewModel> x0() {
        return this.p;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        E0().LLJLLIL().hide();
    }

    public final VideoPublishEditModel D0() {
        return (VideoPublishEditModel) this.q.getValue(this, u[0]);
    }

    public final EditMusicScene E0() {
        return (EditMusicScene) this.l.getValue();
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditMusicComponent.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditMusicComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditMusicComponent.class, "editToolbarApi", "getEditToolbarApi()Lcom/ss/android/ugc/gamora/editor/toolbar/EditToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        Activity activityRequireActivity = abstractC2274651Dts.requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C680400Qfj.LIZIZ(abstractC2274651Dts, (ComponentActivity) activityRequireActivity, SceneExtensionsKt.LJ(abstractC2274651Dts)).LIZ(EditMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        EditMusicViewModel editMusicViewModel = (EditMusicViewModel) jediViewModelLIZ;
        this.k = editMusicViewModel;
        if (editMusicViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editMusicViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicComponent.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getClearSelectedMusicForce();
            }
        }, null, new ALambdaS954S0100000_17(this, 109), 2, null);
        EditMusicViewModel editMusicViewModel2 = this.k;
        if (editMusicViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel2 = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editMusicViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicComponent.onCreate.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getPreloadMusicEvent();
            }
        }, null, new ALambdaS954S0100000_17(this, 110), 2, null);
        EditMusicViewModel editMusicViewModel3 = this.k;
        if (editMusicViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel3 = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editMusicViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicComponent.onCreate.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getSelectMusic();
            }
        }, null, new ALambdaS953S0100000_16(this, 94), 2, null);
        EditMusicViewModel editMusicViewModel4 = this.k;
        if (editMusicViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel4 = null;
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, editMusicViewModel4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.music.EditMusicComponent.onCreate.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getShowEditMusicTip();
            }
        }, null, new ALambdaS954S0100000_17(this, 111), 2, null);
        ((InterfaceC719860S5l) this.s.getValue(this, u[2])).Wj0().observe(this, new AObjectS287S0100000_17(this, BalanceExecutionNormalLow.ID));
        if (VideoPublishEditModelExt.LJJJJ(D0())) {
            this.j.LIZ.LIZ();
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        long duration;
        final EditMusicScene editMusicSceneE0 = E0();
        C0S1H c0s1h = (C0S1H) editMusicSceneE0.LLJJL().Ll().getValue();
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL = editMusicSceneE0.LLJLLIL();
        if (c0s1h != null) {
            duration = c0s1h.getDuration();
        } else {
            duration = 0;
        }
        interfaceC720800S9bLLJLLIL.setVideoDuration(duration);
        editMusicSceneE0.LLJLLL();
        if (editMusicSceneE0.LLJLIL().isOriginTextMode()) {
            editMusicSceneE0.LLJLLIL().setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        }
        if (!editMusicSceneE0.LLJLLIL().isShowing()) {
            editMusicSceneE0.LLJLLIL().show();
        }
        if (editMusicSceneE0.LLJLIL().getAdvanceEditorModel().isAdvancedEditDraft()) {
            editMusicSceneE0.LLJLLIL().LJJIJIIJIL(editMusicSceneE0.LLJLIL().getAdvanceEditorModel().getShowAudioEditTip());
            editMusicSceneE0.LLJLLIL().LJJIJIIJI(editMusicSceneE0.LLJLIL().getAdvanceEditorModel().getAudioEditTipTitle());
        }
        if (editMusicSceneE0.LLJLIL().isImageEditMode()) {
            editMusicSceneE0.LLJLLIL().LIZ(100);
        }
        if (editMusicSceneE0.LLJLIL().getEditMusicModel().isPropPageMusic()) {
            editMusicSceneE0.LLJLIL().getEditMusicModel().setPropPageMusic(false);
        }
        if (editMusicSceneE0.n.getFirst().booleanValue()) {
            MusicPanelContentView musicPanelContentViewLJJJ = editMusicSceneE0.LLJLLIL().LJJJ();
            if (musicPanelContentViewLJJJ != null) {
                musicPanelContentViewLJJJ.LJIILIIL(editMusicSceneE0.n.getSecond().booleanValue());
            }
            editMusicSceneE0.n = Pair.copy$default(editMusicSceneE0.n, Boolean.FALSE, null, 2, null);
        }
        if (editMusicSceneE0.LLJLIL().getMusicPath() != null) {
            editMusicSceneE0.LLJLLIL().LIZJ(editMusicSceneE0.LLJLIL().musicVolume);
        }
        InterfaceC720800S9b interfaceC720800S9bLLJLLIL2 = editMusicSceneE0.LLJLLIL();
        editMusicSceneE0.LLJLIL();
        interfaceC720800S9bLLJLLIL2.LJJJJ();
        editMusicSceneE0.LLJLLIL().LIZIZ(editMusicSceneE0.LLJLIL().voiceVolume);
        C0S1H c0s1h2 = (C0S1H) editMusicSceneE0.LLJJL().Ll().getValue();
        if (c0s1h2 != null) {
            C715310Ruw.LIZLLL("getOriginMuteVolume", c0s1h2, new ALambdaS901S0100000_17(editMusicSceneE0, 834));
        }
        editMusicSceneE0.LLJLLIL().LJJ(editMusicSceneE0.LLJLIL().getEditMusicModel().getVoiceVolumeDisable());
        if (editMusicSceneE0.LLJLIL().isImageEditMode() || editMusicSceneE0.LLJLIL().isOriginTextMode()) {
            editMusicSceneE0.LLJLLIL().LJIILL(false);
        }
        editMusicSceneE0.LLJJJ();
        editMusicSceneE0.LLJLLIL().LJI(new InterfaceC2260691DTs() { // from class: X.0RvJ
            public String a = "";

            @Override // X.InterfaceC2260691DTs
            public final void LJJJJIZL() {
            }

            @Override // X.InterfaceC2260691DTs
            public final void LLLLLIL(float f) {
            }

            @Override // X.InterfaceC2260691DTs
            public final void v(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.a = type;
            }

            @Override // X.InterfaceC2260691DTs
            public final void q(float f) {
                EditMusicScene editMusicScene = editMusicSceneE0;
                String volumeBarType = this.a;
                editMusicScene.getClass();
                Intrinsics.checkNotNullParameter(volumeBarType, "volumeBarType");
                CreativeMonitorExperiment.LJII(MobUtilsKt.LJJL(editMusicScene.LLJLIL(), "music_tab_edit_volume"), new ALambdaS18S1101000_16(volumeBarType, editMusicScene, (int) (f * 100), 10));
            }

            @Override // X.InterfaceC2260691DTs
            public final void LJJIIJZLJL(float f, boolean z) {
                EditMusicScene editMusicScene = editMusicSceneE0;
                if (!editMusicScene.LLJLIL().enableMusic() || editMusicScene.LLJJJIL()) {
                    C0S1H c0s1h3 = (C0S1H) editMusicScene.LLJJL().Ll().getValue();
                    if (c0s1h3 != null) {
                        C715310Ruw.LIZLLL("openOriginVolume", c0s1h3, new ALambdaS901S0100000_17(editMusicScene, 831));
                    }
                    InterfaceC716520Rwt interfaceC716520RwtLLJJL = editMusicScene.LLJJL();
                    VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(f);
                    Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
                    interfaceC716520RwtLLJJL.XL0(vEVolumeChangeOpOfVoice);
                }
                if (editMusicScene.l) {
                    editMusicScene.LLJLIL().voiceVolume = f;
                }
                if (z) {
                    int smartVideoType = editMusicScene.LLJLIL().getSmartVideoType();
                    if (smartVideoType != 0 && smartVideoType != 2) {
                        return;
                    }
                    EditMusicViewModel editMusicViewModel = editMusicScene.o;
                    if (editMusicViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                        editMusicViewModel = null;
                    }
                    editMusicViewModel.b = f;
                }
            }

            @Override // X.InterfaceC2260691DTs
            public final void f(float f, boolean z) {
                EditMusicScene editMusicScene = editMusicSceneE0;
                if (editMusicScene.LLJLIL().enableMusic() && !editMusicScene.LLJJJIL()) {
                    InterfaceC716520Rwt interfaceC716520RwtLLJJL = editMusicScene.LLJJL();
                    VEVolumeChangeOp vEVolumeChangeOpOfMusic = VEVolumeChangeOp.ofMusic(f);
                    Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic, "ofMusic(...)");
                    interfaceC716520RwtLLJJL.XL0(vEVolumeChangeOpOfMusic);
                } else if (editMusicScene.LLJLIL().getMusicPath() != null) {
                    InterfaceC716520Rwt interfaceC716520RwtLLJJL2 = editMusicScene.LLJJL();
                    VEVolumeChangeOp vEVolumeChangeOpOfMusic2 = VEVolumeChangeOp.ofMusic(f);
                    Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic2, "ofMusic(...)");
                    interfaceC716520RwtLLJJL2.XL0(vEVolumeChangeOpOfMusic2);
                }
                editMusicScene.LLJLIL().musicVolume = f;
            }
        });
        editMusicSceneE0.LLJLLIL().LJIL(editMusicSceneE0.x.LIZ);
        this.f13852m = true;
    }

    public EditMusicComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, C0SGI musicSelectionConfig) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(musicSelectionConfig, "musicSelectionConfig");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = musicSelectionConfig;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 989));
        this.p = new ALambdaS901S0100000_17(this, 830);
        this.q = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.r = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.s = C680170QfM.LIZ(diContainer, InterfaceC719860S5l.class);
        this.f13853t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 988));
    }
}
