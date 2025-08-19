package com.ss.android.ugc.aweme.tools.infini.music.edit;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0QTZ;
import X.C0SG2;
import X.C0SGT;
import X.C0SH6;
import X.C0SM6;
import X.C0SPH;
import X.C0T61;
import X.C2274291DtI;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C691690Qxw;
import X.C693630R2o;
import X.C694510R5y;
import X.C702960Rb1;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC703640Rc7;
import X.InterfaceC703650Rc8;
import X.InterfaceC722570SFw;
import X.InterfaceC725620SRp;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import Y.AObjectS286S0100000_16;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.model.MatchedPGCSoundInfo;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.music.MusicApplyType;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS6S0220000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InfiniMusicEntranceComponent extends UISlotComponent<InterfaceC722570SFw, InfiniMusicEntranceScene, C691690Qxw, C0QTZ> implements InterfaceC680210QfQ, InterfaceC722570SFw, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final Lazy k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13427m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final Lazy p;
    public final String q;
    public final Function0<C691690Qxw> r;
    public final Function0<C0QTZ> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13428t;
    public boolean u;
    public final C680160QfL v;
    public final C679470QeE w;

    @Override // X.InterfaceC722570SFw
    public final void Lb0() {
    }

    @Override // X.InterfaceC722570SFw
    public final void Y21() {
    }

    @Override // X.InterfaceC722570SFw
    public final MutableLiveData BR0() {
        return this.f13428t;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.w;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C691690Qxw> getDefaultStates() {
        return this.r;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QTZ> getSceneActions() {
        return this.s;
    }

    public final C0SGT A0() {
        return (C0SGT) this.e.getValue(this, x[1]);
    }

    @Override // X.InterfaceC722570SFw
    public final String H40() {
        return String.valueOf(getState().LJFF);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, x[5]);
    }

    public final C0SPH u0() {
        return (C0SPH) this.l.getValue(this, x[8]);
    }

    public final InfiniMusicPreloadApi x0() {
        return (InfiniMusicPreloadApi) this.f.getValue(this, x[2]);
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.i.getValue(this, x[6]);
    }

    public final MusicApplyType B0() {
        EditorComposer infiniEditor;
        Music music;
        MusicApplyType applyType;
        if (getCreationData().fromDraft()) {
            return MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT;
        }
        Creation creation = getCreationData().getCreation();
        if (creation == null || (infiniEditor = creation.getInfiniEditor()) == null || (music = infiniEditor.getMusic()) == null || (applyType = music.getApplyType()) == null) {
            return MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT;
        }
        return applyType;
    }

    public final boolean E0() {
        if (!EnableEditKitAudio.LIZ()) {
            return true;
        }
        return StringExtKt.isNotNullOrEmpty(z0().r5().getEditor().LJIIJJI().LLIIZ(AudioParams.Type.EDITOR_MUSIC));
    }

    public final void F0() {
        boolean z;
        boolean z2;
        if (!VolumeAdjustmentOpt.LIZ()) {
            return;
        }
        AVMusic aVMusicPeekContent = getState().LIZIZ.peekContent();
        C0SGT c0sgtA0 = A0();
        boolean z3 = true;
        if (c0sgtA0 != null && c0sgtA0.B10()) {
            z = true;
        } else {
            z = false;
        }
        if (aVMusicPeekContent == null && !z && !getState().LIZJ.peekContent().booleanValue()) {
            z2 = false;
        } else {
            z2 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUsingTemplateMusic:");
        sb.append(z);
        sb.append(" music:");
        if (aVMusicPeekContent == null) {
            z3 = false;
        }
        sb.append(z3);
        sb.append(" loading:");
        sb.append(getState().LIZJ.peekContent().booleanValue());
        StringBuilderCache.release(sb);
        setState(new ALambdaS6S0220000_16(this, aVMusicPeekContent, z2, z, 4));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "musicPanelComponent", "getMusicPanelComponent()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "templateMusicApi", "getTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "infiniCustomLoadingApi", "getInfiniCustomLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/flow/InfiniCustomLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniMusicEntranceComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void D0() {
        this.f13428t.setValue(Boolean.TRUE);
        if (this.n.getValue(this, x[9]) != InfiniScenario.PUBLISH_PREVIEW) {
            z0().f9().observe(this, new AObjectS286S0100000_16(this, 566));
        }
        boolean z = false;
        if (RecordMicrophoneOpt.LIZ()) {
            Lazy lazy = VolumePromptFrequencyControl.LIZ;
            VolumePromptFrequencyControl.LIZIZ = TimeUnit.DAYS.toMillis(((Number) this.p.getValue()).longValue());
            if (VolumePromptFrequencyControl.LIZ(false)) {
                z0().Yh().observe(this, new C702960Rb1(new ALambdaS900S0100000_16(this, 1085)));
            }
        }
        String uploadPath = getCreationData().getEditorData().getAudioData().getMusicModel().getUploadPath();
        if (uploadPath == null || uploadPath.length() == 0) {
            z = true;
        }
        CreativeMonitorExperiment.LJFF("show_music_entrance", C0T61.LIZJ(getCreationData()), new ALambdaS86S0110000_16(this, !z, 41));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0118  */
    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent.onCreate():void");
    }

    public final void t0() {
        C0SH6 c0sh6;
        if (VolumeAdjustmentOpt.LIZ() && A0() != null) {
            C0SGT c0sgtA0 = A0();
            if (c0sgtA0 != null) {
                c0sgtA0.XF(getState().LIZIZ.peekContent());
            }
        } else {
            ((InfiniMusicPanelComponentApi) this.d.getValue(this, x[0])).xV(null, C0SG2.LIZ, null);
            if (EnableEditKitAudio.LIZ()) {
                getCreationData().getAdvanceEditorModel().setAdvanceBgm(null);
            }
        }
        C0SPH c0sphU0 = u0();
        if (c0sphU0 != null) {
            c0sphU0.VT(false);
        }
        C0SH6 c0sh62 = (C0SH6) this.k.getValue();
        if (c0sh62 != null && c0sh62.Ua() && (c0sh6 = (C0SH6) this.k.getValue()) != null) {
            c0sh6.is0();
        }
        z0().r5().getEditor().LJIIJJI().LJJLIIIJ();
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("enter_from", "video_edit_page");
        pairArr[1] = TuplesKt.to("enter_method", "click_outer_cross");
        pairArr[2] = TuplesKt.to("content_source", CreationReviewerExtKt.LJJIJLIJ(getCreationData()));
        pairArr[3] = TuplesKt.to("content_type", CreationReviewerExtKt.LJJIL(getCreationData()));
        String creationId = getCreationData().getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        pairArr[4] = TuplesKt.to("creation_id", creationId);
        pairArr[5] = TuplesKt.to("mix_type", "none");
        String musicId = getCreationData().getEditorData().getAudioData().getMusicId();
        if (musicId == null) {
            musicId = "";
        }
        pairArr[6] = TuplesKt.to("music_id", musicId);
        String shootWay = getCreationData().getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[7] = TuplesKt.to("shoot_way", shootWay);
        pairArr[8] = TuplesKt.to("photo_source", getCreationData().getEditReportModel().getPhotoSource());
        String selectedFrom = getCreationData().getEditorData().getAudioData().getMusicModel().getSelectedFrom();
        if (selectedFrom != null) {
            str = selectedFrom;
        }
        pairArr[9] = TuplesKt.to("music_selected_from", str);
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        int mMusicRecType = getCreationData().getEditorData().getAudioData().getMusicModel().getMMusicRecType();
        if (mMusicRecType > -1) {
            mapMutableMapOf.put("music_rec_type", String.valueOf(mMusicRecType));
        }
        CreativeMonitorExperiment.LJII("unselect_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent$mobUnselect$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapMutableMapOf);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC722570SFw
    public final void showLoading(boolean z) {
        if (!Intrinsics.areEqual(this.f13428t.getValue(), Boolean.FALSE) && !((Boolean) ((C693630R2o) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent.showLoading.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C691690Qxw) obj).LIZJ;
            }
        }).getValue()).peekContent()).booleanValue()) {
            setState(new ALambdaS26S0010000_16(z, 68));
        }
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC703650Rc8 interfaceC703650Rc8 = (InterfaceC703650Rc8) findReadyComponent(this, InterfaceC703650Rc8.class);
        if (interfaceC703650Rc8 != null && interfaceC703650Rc8.Uc() && reason == UIAreaManagerReason.FirstActive) {
            return false;
        }
        if (reason != UIAreaManagerReason.FirstActive && reason != UIAreaManagerReason.UnifyAIGCLoadingPermanent && reason != UIAreaManagerReason.SlotEdit) {
            this.f13428t.setValue(Boolean.TRUE);
            return true;
        }
        D0();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f13428t.setValue(Boolean.FALSE);
        if (RecordMicrophoneOpt.LIZ()) {
            setState(AFLambdaS371S0000000_16.get$arr$(463));
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMusicEntranceComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e1a;
        this.d = C680170QfM.LIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SGT.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1051));
        this.l = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.f13427m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1050));
        this.n = C680170QfM.LIZ(diContainer, InfiniScenario.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC703640Rc7.class);
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(787));
        this.q = "InfiniMusicEntranceComponent";
        this.r = new ALambdaS847S0100000_16(this, 1049);
        this.s = new ALambdaS847S0100000_16(this, 1052);
        this.f13428t = new MutableLiveData<>();
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.w = new C679470QeE(AreaType.EDITOR_TOP, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CharSequence s0(AVMusic aVMusic, AdvanceEditorModel advanceEditorModel) {
        boolean z;
        boolean z2;
        boolean z3;
        C694510R5y c694510R5yZZ;
        String string;
        boolean z4 = false;
        if (advanceEditorModel != null && advanceEditorModel.getShowAudioEditTip() && StringExtKt.isNotNullOrEmpty(advanceEditorModel.getAudioEditTipTitle()) && u0() != null && E0()) {
            try {
                if (EnableEditKitAudio.LIZ()) {
                    string = C2274291DtI.LJ(this).getResources().getString(R.string.__res_0x7f110360);
                } else {
                    string = C2274291DtI.LJ(this).getResources().getString(R.string.__res_0x7f11035f, advanceEditorModel.getAudioEditTipTitle());
                }
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.mu.edi.inf52", "centfmu", "java/lang/Throwable", ProfileManager.VERSION);
                return "我剪辑的音频";
            }
        }
        String showInfo = null;
        zLIZLLL = false;
        boolean zLIZLLL = false;
        if (aVMusic == null) {
            C0SGT c0sgtA0 = A0();
            if (c0sgtA0 != null && (c694510R5yZZ = c0sgtA0.zZ()) != null) {
                zLIZLLL = c694510R5yZZ.LIZLLL();
            }
            if (zLIZLLL) {
                z4 = true;
            }
            if (VolumeAdjustmentOpt.LIZ() && z4) {
                return "模板默认配乐";
            }
            try {
                String string2 = C2274291DtI.LJ(this).getResources().getString(R.string.__res_0x7f11138e);
                Intrinsics.checkNotNull(string2);
                return string2;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.mu.edi.inf52", "centfmu", "java/lang/Throwable", ProfileManager.VERSION);
                return "选择音乐";
            }
        }
        StringBuilder sb = new StringBuilder("");
        String str = aVMusic.musicName;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(aVMusic.musicName);
            String str2 = aVMusic.authorName;
            if (str2 != null && str2.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                sb.append('-');
                sb.append(aVMusic.authorName);
            }
        } else {
            String str3 = aVMusic.authorName;
            if (str3 != null && str3.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                sb.append(aVMusic.authorName);
            }
        }
        MatchedPGCSoundInfo matchedPGCSoundInfo = aVMusic.matchedPGCSoundInfo;
        if (matchedPGCSoundInfo != null) {
            showInfo = matchedPGCSoundInfo.getShowInfo();
        }
        if (!aVMusic.isPgc() && !TextUtils.isEmpty(showInfo)) {
            sb.append(C2274291DtI.LJ(this).getResources().getString(R.string.__res_0x7f116041, showInfo));
        }
        return sb;
    }
}
