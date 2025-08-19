package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import X.AbstractC2274651Dts;
import X.C0SI6;
import X.C1DUQ;
import X.C2402071Itu;
import X.C680150QfK;
import X.C680170QfM;
import X.C692300Qyv;
import X.C724900SOv;
import X.C724910SOw;
import X.C725230SQc;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC724840SOp;
import Y.AObjectS287S0100000_17;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorSoundEffectPanelComponent extends UISlotComponent<C0SI6, ADVEditorSoundEffectPanelScene, C724910SOw, C724900SOv> implements InterfaceC680210QfQ, C0SI6, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public long g;
    public final C692300Qyv<Boolean> h;
    public final Function0<C724910SOw> i;
    public final Function0<C724900SOv> j;
    public final String k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C724910SOw> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C724900SOv> getSceneActions() {
        return this.j;
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, l[4]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((ADVEditorLegacyApi) this.e.getValue(this, l[3])).NY0().observe(this, new AObjectS287S0100000_17(this, 114));
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = l;
        ((C1DUQ) c680150QfK.getValue(this, kPropertyArr[1])).I10(getState().LIZLLL);
        setState(AFLambdaS373S0000000_17.get$arr$(226));
        ((ADVEditorNavigationBarAPI) this.d.getValue(this, kPropertyArr[2])).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.SOUND_EFFECT_PANEL, true);
        this.h.LJFF(Boolean.FALSE);
        super.hide();
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        super.show();
        ik().mj(C2402071Itu.LIZIZ);
        setState(AFLambdaS373S0000000_17.get$arr$(227));
        ((ADVEditorNavigationBarAPI) this.d.getValue(this, l[2])).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.SOUND_EFFECT_PANEL, false);
        this.g = ik().fc1();
        this.h.LJFF(Boolean.TRUE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorSoundEffectPanelComponent.class, "soundEffectLogicApi", "getSoundEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorSoundEffectPanelComponent.class, "soundEffectDataApi", "getSoundEffectDataApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectDataApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorSoundEffectPanelComponent.class, "advNavigationBar", "getAdvNavigationBar()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorNavigationBarAPI;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorSoundEffectPanelComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorSoundEffectPanelComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final String s0(String str) {
        for (C725230SQc c725230SQc : getState().LJ) {
            if (Intrinsics.areEqual(c725230SQc.LIZ(), str)) {
                String strLIZIZ = c725230SQc.LIZIZ();
                if (strLIZIZ == null) {
                    return "";
                }
                return strLIZIZ;
            }
        }
        return "";
    }

    @Override // X.C0SI6
    public final void t31(NLETrackSlot selectedSlot) {
        Intrinsics.checkNotNullParameter(selectedSlot, "selectedSlot");
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) selectedSlot.LJJLIIIJILLIZJL());
        if (nLESegmentAudioDynamicCast != null) {
            MusicBuzModel musicBuzModel = new MusicBuzModel();
            musicBuzModel.setLocalPath(nLESegmentAudioDynamicCast.getAVFile().LJ());
            String extra = selectedSlot.getExtra("slot_extra_sound_category_id");
            Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
            musicBuzModel.setCategoryID(extra);
            Music music = new Music();
            music.setMusicName(nLESegmentAudioDynamicCast.getAVFile().LJI());
            long j = 1000;
            music.setDuration((int) ((nLESegmentAudioDynamicCast.getAVFile().getDuration() / j) / j));
            music.setMid(selectedSlot.getExtra("slot_extra_music_id"));
            musicBuzModel.setMusic(music);
            setState(new ALambdaS901S0100000_17(musicBuzModel, 617));
        }
        show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorSoundEffectPanelComponent(AbstractC2274651Dts groupScene, ObjectContainer diContainer) {
        super(groupScene);
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC724840SOp.class);
        this.c = C680170QfM.LIZ(diContainer, C1DUQ.class);
        this.d = C680170QfM.LIZ(diContainer, ADVEditorNavigationBarAPI.class);
        this.e = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.h = new C692300Qyv<>(Boolean.FALSE);
        this.i = AFLambdaS315S0000000_17.get$arr$(304);
        this.j = new ALambdaS848S0100000_17(this, 653);
        this.k = "ADVEditorSoundEffectPanelComponent";
    }
}
