package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.AbstractC2274651Dts;
import X.AbstractC720850S9g;
import X.AbstractC722690SGi;
import X.C0S08;
import X.C0SG6;
import X.C0SGH;
import X.C0SGL;
import X.C0SGM;
import X.C0SGT;
import X.C0SGY;
import X.C0SH6;
import X.C0SH7;
import X.C0SIA;
import X.C0SIB;
import X.C0SKJ;
import X.C0SM6;
import X.C0SMM;
import X.C0SPH;
import X.C0TSE;
import X.C0U8H;
import X.C0U93;
import X.C0UAC;
import X.C0UCM;
import X.C1029110cmI;
import X.C1346280l1r;
import X.C1373290ljQ;
import X.C1395270mIs;
import X.C1AOH;
import X.C1DU3;
import X.C1DWL;
import X.C1G59;
import X.C2259771DQe;
import X.C2268221DjV;
import X.C2402071Itu;
import X.C425660Gfp;
import X.C427420Gif;
import X.C432510Gqs;
import X.C639020OvB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701580RXd;
import X.C715440Rv9;
import X.C720890S9k;
import X.C720900S9l;
import X.C721060SAb;
import X.C721720SCp;
import X.C722620SGb;
import X.C722640SGd;
import X.C722650SGe;
import X.C722660SGf;
import X.C722670SGg;
import X.C722740SGn;
import X.C722750SGo;
import X.C723090SHw;
import X.C725650SRs;
import X.C725690SRw;
import X.C759160TjT;
import X.C762070ToA;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC2260621DTl;
import X.InterfaceC2260691DTs;
import X.InterfaceC418310GLq;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC715990Rw2;
import X.InterfaceC725620SRp;
import X.InterfaceC729650Scy;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC736600SoB;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import X.InterfaceC771270U7e;
import X.InterfaceC771550U8g;
import Y.ACListenerS544S0100000_17;
import Y.ACListenerS72S1100000_17;
import Y.AObjectS287S0100000_17;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editframe.InfiniRecordMusicPanelOptimize;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.ReplaceMusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bean.ShowEditorFrom;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudioFixImageUseTemplateOriginVoice;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.audio.AllMusicVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicTypeAdvMusic;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicMobHelper;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS16S0120000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS29S1110000_17;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS7S0000001_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* loaded from: classes10.dex */
public final class InfiniMusicPanelComponent extends UISlotComponent<InfiniMusicPanelComponentApi, InfiniMusicPanelScene, C0SGL, C0SG6> implements InterfaceC680210QfQ, InfiniMusicPanelComponentApi, InterfaceC2260621DTl, C1DU3, C0SKJ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] V;
    public final Lazy A;
    public final CreationData B;
    public final C680150QfK C;
    public final C680150QfK D;
    public final Set<InfiniMusicPanelComponentApi.DisableChangeVoiceReason> E;
    public final Lazy F;
    public final Lazy G;
    public C0SGH H;
    public final Function0<C0SGL> I;

    /* renamed from: J, reason: collision with root package name */
    public final Function0<C0SG6> f13430J;
    public Job K;
    public long L;
    public List<InfiniWindow> M;
    public final String N;

    /* renamed from: O, reason: collision with root package name */
    public C725690SRw f13431O;
    public final C680160QfL P;
    public final C680160QfL Q;
    public final C694510R5y<AVMusic> R;
    public final C694510R5y<AVMusic> S;
    public final MutableLiveData<AVMusic> T;
    public final C694510R5y<Boolean> U;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13432m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13433t;
    public final Lazy u;
    public final Lazy v;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> w;
    public AVMusic x;
    public int y;
    public final Lazy z;

    @Override // X.InterfaceC2260621DTl
    public final void LJJIL(MusicBuzModel musicBuzModel) {
    }

    @Override // X.C1DU3
    public final void LLILLJJLI(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
    }

    @Override // X.InterfaceC2260621DTl
    public final void LLL() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void OS() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final MutableLiveData bF0() {
        return this.T;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final C694510R5y c41() {
        return this.R;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SGL> getDefaultStates() {
        return this.I;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.N;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SG6> getSceneActions() {
        return this.f13430J;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final C694510R5y jm() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final C694510R5y zj0() {
        return this.U;
    }

    public final InterfaceC429780GmT A0() {
        return (InterfaceC429780GmT) this.g.getValue(this, V[5]);
    }

    public final C0SPH B0() {
        return (C0SPH) this.o.getValue(this, V[14]);
    }

    public final InterfaceC725620SRp E0() {
        return (InterfaceC725620SRp) this.c.getValue(this, V[1]);
    }

    public final InterfaceC730710Seg F0() {
        return (InterfaceC730710Seg) this.f13433t.getValue(this, V[21]);
    }

    public final C0SGT I0() {
        return (C0SGT) this.q.getValue(this, V[18]);
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJJIZ() {
        C0SPH c0sphB0 = B0();
        if (c0sphB0 != null) {
            c0sphB0.VT(true);
        }
    }

    @Override // X.InterfaceC2260621DTl
    public final void LLJJIJIL() {
        CreativeStyleToastFactory.LIZJ(getActivity(), "该音乐不支持卡点");
    }

    public final C0SH7 N0() {
        return (C0SH7) this.b.getValue(this, V[0]);
    }

    public final C0SH6 O0() {
        return (C0SH6) this.v.getValue();
    }

    public final C0SM6 P0() {
        return (C0SM6) this.n.getValue(this, V[13]);
    }

    public final InfiniMusicPreloadApi U0() {
        return (InfiniMusicPreloadApi) this.h.getValue(this, V[6]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void Um0() {
        setState(AFLambdaS373S0000000_17.get$arr$(BuildConfig.VERSION_CODE));
    }

    public final InterfaceC729650Scy V0() {
        return (InterfaceC729650Scy) this.f.getValue(this, V[4]);
    }

    public final InfiniWindowsPreviewApi W0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, V[3]);
    }

    public final UndoRedoApi X0() {
        return (UndoRedoApi) this.r.getValue(this, V[19]);
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.D.getValue(this, V[23]);
    }

    public final long getPlayDuration() {
        return N0().getPlayDuration();
    }

    @Override // X.InterfaceC2260621DTl
    public final void j() {
        setState(AFLambdaS373S0000000_17.get$arr$(197));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.K;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.C.getValue(this, V[22]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void wf1() {
        setState(AFLambdaS373S0000000_17.get$arr$(195));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final boolean wr0() {
        return this.B.getEditorData().getAudioData().getHasOperatedOriginVoiceByUser();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void xc1() {
        setState(AFLambdaS373S0000000_17.get$arr$(194));
    }

    @Override // X.InterfaceC2260621DTl
    public final boolean Ti() {
        boolean zTi;
        C0SM6 c0sm6P0 = P0();
        if (c0sm6P0 != null) {
            zTi = c0sm6P0.Ti();
        } else {
            zTi = false;
        }
        h1(this, "music_beat_changed", false, 6);
        return zTi;
    }

    public final boolean d1() {
        C0S08 c0s08 = (C0S08) getDiContainer().LJIILIIL(null, C0S08.class);
        if (c0s08 != null && c0s08.LJI != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        setState(AFLambdaS373S0000000_17.get$arr$(193));
        this.U.LJI(Boolean.FALSE);
        super.hide();
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJLILLLLZI() {
        C0SGT c0sgtI0;
        if (VolumeAdjustmentOpt.LIZ() && (c0sgtI0 = I0()) != null && c0sgtI0.B10()) {
            setState(new ALambdaS901S0100000_17(this, 547));
        } else {
            setState(new ALambdaS901S0100000_17(this, 548));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void XQ0() {
        InterfaceC725620SRp interfaceC725620SRpE0;
        setState(new ALambdaS901S0100000_17(this, 576));
        if (EnableEditKitAudio.LIZ() && ((Boolean) EnableEditKitAudioFixImageUseTemplateOriginVoice.LIZ.getValue()).booleanValue() && (interfaceC725620SRpE0 = E0()) != null) {
            interfaceC725620SRpE0.LN();
        }
    }

    public final boolean c1() {
        if ((!CreationReviewerExtKt.LLLJ(this.B) || (CreationReviewerExtKt.LLZZZIL(this.B) && !CreationReviewerExtKt.LLZZZZ(this.B))) && !CreationReviewerExtKt.j(this.B)) {
            return false;
        }
        return true;
    }

    public final int s0() {
        if (CreationReviewerExtKt.LLIZLLLIL(this.B) || (!this.E.isEmpty())) {
            return 0;
        }
        if (!CreationReviewerExtKt.LLD(this.B) && !CreationReviewerExtKt.LJIJJ(this.B)) {
            return !CreationReviewerExtKt.LLLJ(this.B) ? 1 : 0;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final boolean Bb1() {
        Aweme aweme;
        C762070ToA c762070ToAXB;
        if (EnableEditKitAudio.LIZ()) {
            InterfaceC725620SRp interfaceC725620SRpE0 = E0();
            if (interfaceC725620SRpE0 == null || (c762070ToAXB = interfaceC725620SRpE0.XB()) == null) {
                return false;
            }
            return Intrinsics.areEqual(c762070ToAXB.getValue(), Boolean.TRUE);
        }
        if (CreationReviewerExtKt.LLLJ(this.B)) {
            return false;
        }
        if (CreationReviewerExtKt.j(this.B)) {
            if (C427420Gif.LIZ() && this.B.getPassThroughData().getReplaceMusicModel() != null && ((aweme = (Aweme) this.F.getValue()) == null || !aweme.isUseMusic)) {
                return false;
            }
            return true;
        }
        if (!this.E.isEmpty()) {
            return false;
        }
        if (CreationReviewerExtKt.LLIILII(this.B) || CreationReviewerExtKt.LJIJJ(this.B)) {
            return true;
        }
        return C715440Rv9.LIZ(W0());
    }

    public final boolean g1() {
        C0U8H c0u8h;
        Effect currentEffect;
        InterfaceC771270U7e interfaceC771270U7e;
        Effect currentEffect2;
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.j.getValue(this, V[9]);
        if ((((editSlideSlipBottomStickerApi != null && (currentEffect2 = editSlideSlipBottomStickerApi.getCurrentEffect()) != null && GenericTemplateExtKt.isTemplateTypeOfGeneric(currentEffect2)) || ((c0u8h = (C0U8H) findReadyComponent(this, C0U8H.class)) != null && (currentEffect = c0u8h.getCurrentEffect()) != null && GenericTemplateExtKt.isTemplateTypeOfGeneric(currentEffect))) && InfiniPackDataReviewerExtKt.LJIJI(W0().r5().getData())) || ((interfaceC771270U7e = (InterfaceC771270U7e) findReadyComponent(this, InterfaceC771270U7e.class)) != null && interfaceC771270U7e.O91() != null)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        C0U93 c0u93LIZLLL;
        super.show();
        setState(AFLambdaS373S0000000_17.get$arr$(209));
        this.U.LJI(Boolean.TRUE);
        A0().zo0().LIZIZ((InfiniMusicPanelComponent$onKeyDownListener$2$1) this.z.getValue());
        A0().ii1().LIZIZ((InterfaceC429660GmH) this.A.getValue());
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, V[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.MusicPanel);
        }
        if (!W0().isPlaying()) {
            W0().rW(C2402071Itu.LIZIZ);
        }
        if (!EnableEditKitAudio.LIZ() && this.B.getAdvanceEditorModel().isAdvancedEditDraft()) {
            setState(new ALambdaS901S0100000_17(this.B.getEditorData().getAudioData().getMusicModel(), 577));
        }
        CreativeLoginDSLKt.LJFF();
        if (this.T.getValue() != null && getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent$checkAdvEditAudioCanCutMusic$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJIIIIZZ;
            }
        }).getValue() == null) {
            setState(new ALambdaS901S0100000_17(this, 543));
        }
        if (!g1() && !CreationReviewerExtKt.J0(this.B)) {
            setState(AFLambdaS373S0000000_17.get$arr$(189));
        } else {
            setState(AFLambdaS373S0000000_17.get$arr$(188));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "infiniAudioEffectApi", "getInfiniAudioEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/audioeffect/InfiniAudioEffectApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "infiniSubtitleApi", "getInfiniSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "genericTemplateCoreApi", "getGenericTemplateCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/logic/GenericTemplateCoreApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "effectMusicConsumeApi", "getEffectMusicConsumeApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/music/EffectMusicConsumeApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "slideLogicApi", "getSlideLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/BaseSlideLogicApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "genericTemplateMusicApi", "getGenericTemplateMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/IGenericTemplateMusicApi;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "undoRedoApi", "getUndoRedoApi()Lcom/ss/android/ugc/aweme/tools/infini/core/undo/UndoRedoApi;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "aiCreationNewApi", "getAiCreationNewApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(InfiniMusicPanelComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl26);
        V = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26};
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b1() {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent.b1():boolean");
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yZZ;
        C694510R5y c694510R5yCo;
        MutableLiveData mutableLiveDataAB;
        C692300Qyv c692300QyvEC0;
        C762070ToA c762070ToAXB;
        MutableLiveData musicVolume;
        MutableLiveData mutableLiveDataVG;
        MutableLiveData musicInfo;
        MutableLiveData mutableLiveDataUA0;
        MutableLiveData mutableLiveDataKD;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        super.onCreate();
        this.M = W0().Ky();
        W0().nT(this);
        InfiniMusicPreloadApi infiniMusicPreloadApiU0 = U0();
        if (infiniMusicPreloadApiU0 != null) {
            infiniMusicPreloadApiU0.tF().observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 550)));
            infiniMusicPreloadApiU0.lu(infiniMusicPreloadApiU0.Ve1().LIZ(C720900S9l.LIZIZ));
            infiniMusicPreloadApiU0.kX().observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 552)));
        }
        InterfaceC730710Seg interfaceC730710SegF0 = F0();
        if (interfaceC730710SegF0 != null && (liveDataCe = interfaceC730710SegF0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJI(new InterfaceC736600SoB() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent.onCreate.2
                @Override // X.InterfaceC736600SoB
                public final void LJLLLLLL() {
                }

                @Override // X.InterfaceC736600SoB
                public final void LLLLLJIL(BaseSticker baseSticker, String str) {
                    C721720SCp.LIZIZ(baseSticker, str);
                }

                @Override // X.InterfaceC736600SoB
                public final void LLJLIL(BaseSticker sticker, String packUuid) {
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                    if (sticker.LJJLI() == 3) {
                        InfiniMusicPanelComponent.this.setState(AFLambdaS373S0000000_17.get$arr$(202));
                    }
                }

                @Override // X.InterfaceC736600SoB
                public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
                    Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                    if (baseSticker != null && baseSticker.LJJLI() == 3) {
                        InfiniMusicPanelComponent.this.xc1();
                    }
                }
            });
        }
        C0SM6 c0sm6P0 = P0();
        if (c0sm6P0 != null && (mutableLiveDataKD = c0sm6P0.KD()) != null) {
            mutableLiveDataKD.observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 563)));
        }
        C0SM6 c0sm6P02 = P0();
        if (c0sm6P02 != null && (mutableLiveDataUA0 = c0sm6P02.uA0()) != null) {
            mutableLiveDataUA0.observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 565)));
        }
        C1395270mIs.LIZJ(0L, new ALambdaS848S0100000_17(this, 639));
        W0().Ec().observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 568)));
        if (EditorPerfOptSwitch.LIZ().getEditMusicCutOpt() || ((Boolean) InfiniRecordMusicPanelOptimize.LIZ.getValue()).booleanValue()) {
            W0().Yh().observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 570)));
        }
        if (EnableEditKitAudio.LIZ()) {
            InterfaceC725620SRp interfaceC725620SRpE0 = E0();
            if (interfaceC725620SRpE0 != null && (musicInfo = interfaceC725620SRpE0.getMusicInfo()) != null) {
                musicInfo.observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 572)));
            }
            InterfaceC725620SRp interfaceC725620SRpE02 = E0();
            if (interfaceC725620SRpE02 != null && (mutableLiveDataVG = interfaceC725620SRpE02.vG()) != null) {
                mutableLiveDataVG.observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 574)));
            }
            InterfaceC725620SRp interfaceC725620SRpE03 = E0();
            if (interfaceC725620SRpE03 != null && (musicVolume = interfaceC725620SRpE03.getMusicVolume()) != null) {
                musicVolume.observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 554)));
            }
            InterfaceC725620SRp interfaceC725620SRpE04 = E0();
            if (interfaceC725620SRpE04 != null && (c762070ToAXB = interfaceC725620SRpE04.XB()) != null) {
                c762070ToAXB.observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 555)));
            }
            this.T.observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 557)));
        } else {
            N0().Zu0().observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 558)));
            N0().nZ0().observe(this, new C1029110cmI(new ALambdaS901S0100000_17(this, 559)));
        }
        C0SPH c0sphB0 = B0();
        if (c0sphB0 != null && (c692300QyvEC0 = c0sphB0.EC0()) != null) {
            c692300QyvEC0.observe(this, new AObjectS287S0100000_17(this, 108));
        }
        if (RecordMicrophoneOpt.LIZ()) {
            setState(new ALambdaS901S0100000_17(this, 561));
        }
        if (VolumeAdjustmentOpt.LIZ()) {
            C0SGT c0sgtI0 = I0();
            if (c0sgtI0 != null && (mutableLiveDataAB = c0sgtI0.AB()) != null) {
                mutableLiveDataAB.observe(this, new AObjectS287S0100000_17(this, 109));
            }
            C0SGT c0sgtI02 = I0();
            if (c0sgtI02 != null && (c694510R5yCo = c0sgtI02.co()) != null) {
                c694510R5yCo.observe(this, new AObjectS287S0100000_17(this, 110));
            }
            C0SGT c0sgtI03 = I0();
            if (c0sgtI03 != null && (c694510R5yZZ = c0sgtI03.zZ()) != null) {
                c694510R5yZZ.observe(this, new AObjectS287S0100000_17(this, 111));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void fV(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 10));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void fv0(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 12));
    }

    public final int Z0(InfiniMusicPlayInfo infiniMusicPlayInfo) {
        long playDuration;
        if (infiniMusicPlayInfo.LIZLLL || c1()) {
            playDuration = infiniMusicPlayInfo.LIZIZ;
        } else {
            playDuration = getPlayDuration();
        }
        return (int) playDuration;
    }

    @Override // X.InterfaceC2260621DTl
    public final void g0(boolean z) {
        this.B.getEditorData().getAudioData().getMusicModel().setVoiceVolumeDisable(z);
        setState(new ALambdaS27S0010000_17(z, 11));
    }

    public final String D0(AdvanceEditorModel advanceEditorModel) {
        if ((advanceEditorModel != null && advanceEditorModel.isAdvancedEditDraft()) || (CreationReviewerExtKt.s(this.B) && advanceEditorModel != null && Intrinsics.areEqual(advanceEditorModel.isAdvancedEditCheckPointDraft(), Boolean.TRUE))) {
            return advanceEditorModel.getAudioEditTipTitle();
        }
        return null;
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJJJ(MusicBuzModel musicBuzModel) {
        if (musicBuzModel != null && musicBuzModel.isAdvEditorMusic()) {
            hide();
            C0SPH c0sphB0 = B0();
            if (c0sphB0 != null) {
                c0sphB0.XB0(ShowEditorFrom.MUSIC_PANEL);
            }
        } else {
            setState(AFLambdaS373S0000000_17.get$arr$(196));
        }
        InfiniEditPageMobKt.LIZLLL(this.B);
    }

    public final float a1(Float f) {
        if (g1()) {
            return W0().r5().getEditor().LJI().Y4();
        }
        if (f != null) {
            return f.floatValue();
        }
        return (float) vd0().getData().getAudioData().getMusicModel().getVoiceVolume();
    }

    public final boolean i1(AdvanceEditorModel advanceEditorModel) {
        if (EnableEditKitAudio.LIZ()) {
            return false;
        }
        if ((advanceEditorModel == null || !advanceEditorModel.isAdvancedEditDraft()) && (!CreationReviewerExtKt.s(this.B) || advanceEditorModel == null || !Intrinsics.areEqual(advanceEditorModel.isAdvancedEditCheckPointDraft(), Boolean.TRUE))) {
            return false;
        }
        return advanceEditorModel.getShowAudioEditTip();
    }

    @Override // X.InterfaceC2260621DTl
    public final void LLLLZIL(boolean z) {
        Boolean boolValueOf;
        if (z && !CreationReviewerExtKt.G0(this.B) && CreationReviewerExtKt.LLZZLLIL(this.B) && F0() != null && O0() != null) {
            InterfaceC730710Seg interfaceC730710SegF0 = F0();
            if (interfaceC730710SegF0 != null) {
                boolValueOf = Boolean.valueOf(interfaceC730710SegF0.Ua());
            } else {
                boolValueOf = null;
            }
            if (C759160TjT.LIZLLL(boolValueOf)) {
                setState(AFLambdaS373S0000000_17.get$arr$(207));
                return;
            } else {
                setState(AFLambdaS373S0000000_17.get$arr$(208));
                return;
            }
        }
        setState(AFLambdaS373S0000000_17.get$arr$(206));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void h4(boolean z) {
        AVMusic aVMusic;
        C0U93 c0u93LIZLLL;
        super.show();
        A0().zo0().LIZIZ((InfiniMusicPanelComponent$onKeyDownListener$2$1) this.z.getValue());
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, V[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.MusicPanel);
        }
        C723090SHw musicInfo = vd0().getMusicInfo();
        if (musicInfo != null && (aVMusic = musicInfo.LIZ) != null) {
            setState(new ALambdaS490S0200000_17(this, aVMusic, 353));
        }
        LJJJ(null);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void showLoading(boolean z) {
        if (((Number) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent.showLoading.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0SGL) obj).LIZ);
            }
        }).getValue()).intValue() == 0) {
            return;
        }
        if (z) {
            ToolsLogUtil.d(C432510Gqs.LIZIZ, "EditMusicStream", "editor pause");
            N0().pauseMusic();
        } else if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            ToolsLogUtil.d(C432510Gqs.LIZIZ, "EditMusicStream", "editor play");
            N0().resumeMusic();
        }
        setState(new ALambdaS27S0010000_17(z, 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void vF(AVMusic aVMusic) {
        C694510R5y c694510R5yVg0;
        AVMusic aVMusic2;
        ArrayList arrayList = new ArrayList();
        C0SGT c0sgtI0 = I0();
        if (c0sgtI0 != null && (c694510R5yVg0 = c0sgtI0.vg0()) != null && (aVMusic2 = (AVMusic) c694510R5yVg0.LIZLLL()) != null) {
            arrayList.add(C1DWL.LIZIZ(aVMusic2));
        }
        if (aVMusic != null) {
            arrayList.add(C1DWL.LIZIZ(aVMusic));
        }
        if (!arrayList.isEmpty()) {
            setState(new ALambdaS901S0100000_17(arrayList, (List<String>) 579));
        } else {
            setState(AFLambdaS373S0000000_17.get$arr$(210));
        }
    }

    public final void t0(AVChooseMusicResult aVChooseMusicResult) {
        AVMusic aVMusic;
        long jIntValue;
        String strRelease;
        AVMusic music;
        InfiniMusicPlayInfo infiniMusicPlayInfo = null;
        if (aVChooseMusicResult != null) {
            if (aVChooseMusicResult.getMusic() != null) {
                String musicLocalPath = aVChooseMusicResult.getMusicLocalPath();
                if (musicLocalPath != null && (music = aVChooseMusicResult.getMusic()) != null) {
                    music.path = musicLocalPath;
                }
                vd0().getData().getAudioData().getMusicModel().setEnableMusicLoop(aVChooseMusicResult.isLoopSwitchOn());
                AVMusic music2 = aVChooseMusicResult.getMusic();
                Intrinsics.checkNotNull(music2);
                InfiniMusicPlayInfo infiniMusicPlayInfoQ0 = Q0(music2, aVChooseMusicResult.isApplyWholeMusic(), aVChooseMusicResult.getMusicStart());
                Integer musicPlayDuration = aVChooseMusicResult.getMusicPlayDuration();
                if (musicPlayDuration != null) {
                    jIntValue = musicPlayDuration.intValue();
                } else {
                    jIntValue = infiniMusicPlayInfoQ0.LIZIZ;
                }
                InfiniMusicPlayInfo infiniMusicPlayInfoCopy$default = InfiniMusicPlayInfo.copy$default(infiniMusicPlayInfoQ0, 0L, jIntValue, false, false, 0, 29, null);
                AVMusic music3 = aVChooseMusicResult.getMusic();
                C722740SGn c722740SGn = C722740SGn.LIZ;
                aVChooseMusicResult.getMusicOrigin();
                u0(music3, c722740SGn, infiniMusicPlayInfoCopy$default);
                EditMusicModel musicModel = vd0().getData().getAudioData().getMusicModel();
                if (TextUtils.isEmpty(aVChooseMusicResult.getMusicOrigin())) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("edit_page_");
                    sb.append(aVChooseMusicResult.getMusicOrigin());
                    strRelease = StringBuilderCache.release(sb);
                }
                musicModel.setSelectedFrom(strRelease);
                this.B.getEditReportModel().setSearchParams(aVChooseMusicResult.getSearchParams());
            } else {
                u0(null, C722740SGn.LIZ, null);
            }
            if (aVChooseMusicResult.isFromCutMusic()) {
                this.B.getEditorData().getAudioData().getMusicModel().setEditMusicFrom("edit_find_music");
            }
            hide();
            return;
        }
        if (EnableEditKitAudio.LIZ()) {
            return;
        }
        C723090SHw musicInfo = vd0().getMusicInfo();
        if (musicInfo != null) {
            aVMusic = musicInfo.LIZ;
        } else {
            aVMusic = null;
        }
        C722740SGn c722740SGn2 = C722740SGn.LIZ;
        if (musicInfo != null) {
            infiniMusicPlayInfo = musicInfo.LIZJ;
        }
        u0(aVMusic, c722740SGn2, infiniMusicPlayInfo);
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJIILIIL(MusicEditMobParams musicEditMobParams) {
        String str;
        AVMusic aVMusic;
        int playDuration;
        String id;
        String type;
        String extra;
        int i;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        Intrinsics.checkNotNullParameter(musicEditMobParams, "musicEditMobParams");
        boolean z = false;
        AVChallenge aVChallenge = (AVChallenge) CollectionsKt___CollectionsKt.getOrNull(this.B.getEditChallengeModel().getChallengeList(), 0);
        String strInvoke = null;
        if (aVChallenge != null) {
            str = aVChallenge.cid;
        } else {
            str = null;
        }
        C723090SHw musicInfo = vd0().getMusicInfo();
        if (musicInfo != null) {
            aVMusic = musicInfo.LIZ;
        } else {
            aVMusic = null;
        }
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        RecommendForChooseMusic recommendForChooseMusicLIZ = MusicRecommendControl.LIZ(0, this.B.getEditContextModel().isClassicMvMode());
        Bundle bundle = new Bundle();
        AVChallenge aVChallenge2 = C701580RXd.LIZ;
        if (aVChallenge2 != null) {
            bundle.putString("challenge", aVChallenge2.cid);
        } else if (str != null) {
            bundle.putString("challenge", str);
        }
        if (!TextUtils.isEmpty(vd0().getData().getAudioData().getMusicModel().getFirstStickerMusicIds())) {
            bundle.putString("first_sticker_music_ids", vd0().getData().getAudioData().getMusicModel().getFirstStickerMusicIds());
        }
        boolean zG0 = CreationReviewerExtKt.G0(this.B);
        boolean zG02 = CreationReviewerExtKt.G0(this.B);
        if (CreationReviewerExtKt.G0(this.B)) {
            playDuration = 60000;
        } else {
            playDuration = (int) getPlayDuration();
        }
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        FragmentActivity activity = getActivity();
        AVChooseMusicRequest aVChooseMusicRequest = new AVChooseMusicRequest();
        String string = getActivity().getString(R.string.__res_0x7f11113d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVChooseMusicRequest.LJLJJLL(string);
        aVChooseMusicRequest.LJJJJLI(getActivity().getString(R.string.__res_0x7f11079a));
        aVChooseMusicRequest.LJLIIIL(aVMusic);
        aVChooseMusicRequest.LJJLIIIJLLLLLLLZ(0);
        aVChooseMusicRequest.LJJLJLI(this.B.getEditContextModel().isPhotoMvMode());
        aVChooseMusicRequest.LJJJJJL(true);
        aVChooseMusicRequest.LJJJJJ(bundle);
        aVChooseMusicRequest.LJLJL(playDuration);
        aVChooseMusicRequest.LJJJLL(playDuration);
        aVChooseMusicRequest.LJJJJL(zG0);
        if (recommendForChooseMusicLIZ != null) {
            id = recommendForChooseMusicLIZ.getId();
        } else {
            id = null;
        }
        aVChooseMusicRequest.LJJZZIII(id);
        if (recommendForChooseMusicLIZ != null) {
            type = recommendForChooseMusicLIZ.getType();
        } else {
            type = null;
        }
        aVChooseMusicRequest.LJL(type);
        if (recommendForChooseMusicLIZ != null) {
            extra = recommendForChooseMusicLIZ.getExtra();
        } else {
            extra = null;
        }
        aVChooseMusicRequest.LJJZZI(extra);
        aVChooseMusicRequest.LJLILLLLZI(this.B.getEditReportModel().getShootWay());
        aVChooseMusicRequest.LJLIL(this.B.getEditContextModel().getShootMode());
        aVChooseMusicRequest.LJJJLIIL(this.B.getEditContextModel().getCreationId());
        Function0<String> function0 = musicEditMobParams.LJ;
        if (function0 != null) {
            strInvoke = function0.invoke();
        }
        aVChooseMusicRequest.LJJL(strInvoke);
        aVChooseMusicRequest.LJJLJ(Boolean.valueOf(this.B.getEditContextModel().isPhotoMvMode()));
        aVChooseMusicRequest.LJJJJZI(CreationReviewerExtKt.LJJIL(this.B));
        aVChooseMusicRequest.LJJLIIIJLJLI(MobUtilsKt.LJJJJZ(this.B));
        aVChooseMusicRequest.LJJZ();
        aVChooseMusicRequest.LJJJLZIJ(String.valueOf(this.B.getEditReportModel().getDraftId()));
        aVChooseMusicRequest.LJJLIIIJJI();
        if (C2268221DjV.LIZ().getCommerceService().shouldUseCommerceMusic()) {
            aVChooseMusicRequest.LJJJJLL();
        }
        C723090SHw musicInfo2 = vd0().getMusicInfo();
        if (musicInfo2 != null && (infiniMusicPlayInfo = musicInfo2.LIZJ) != null) {
            i = (int) infiniMusicPlayInfo.LIZ;
        } else {
            i = 0;
        }
        aVChooseMusicRequest.LJLIIL(i);
        aVChooseMusicRequest.LJJJJ(vd0().getData().getAudioData().getMusicModel().getUseWholeMusic());
        if (c1() || !vd0().LIZJ() || CreationReviewerExtKt.F0(this.B) || CreationReviewerExtKt.LLLLLZIL(this.B)) {
            z = true;
        }
        aVChooseMusicRequest.LJJLIIIJ(z);
        aVChooseMusicRequest.LJJLIIIJILLIZJL();
        aVChooseMusicRequest.LJLI();
        aVChooseMusicRequest.LJLJJI(zG02);
        aVChooseMusicRequest.LJJLIIIIJ(playDuration);
        aVChooseMusicRequest.LJLJLJ(this.B.getEditorData().getRecommendFrameZipUri());
        c1aohLJLJLLL.LJJIFFI(activity, aVChooseMusicRequest, new ALambdaS901S0100000_17(this, 546), new ALambdaS848S0100000_17(this, 638));
    }

    @Override // X.C0SKJ
    public final void LJLJLLL(InfiniWindowsDealerView dealerView, List<InfiniWindow> windows) {
        Intrinsics.checkNotNullParameter(dealerView, "dealerView");
        Intrinsics.checkNotNullParameter(windows, "windows");
        this.M = windows;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void Pl0(boolean z, InfiniMusicPanelComponentApi.DisableChangeVoiceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            this.E.remove(reason);
        } else {
            this.E.add(reason);
        }
        setState(new ALambdaS901S0100000_17(this, 578));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void Mn(boolean z, boolean z2) {
        float voiceVolume;
        if (z) {
            z0(this, 0.0f, z2, false, 12);
        } else {
            if (vd0().getData().getAudioData().getMusicModel().getVoiceVolume() == 0.0d) {
                voiceVolume = 1.0f;
            } else {
                voiceVolume = (float) vd0().getData().getAudioData().getMusicModel().getVoiceVolume();
            }
            z0(this, voiceVolume, z2, false, 12);
        }
        g0(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMusicPanelComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Pair pair;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        String enterMethod;
        ReplaceMusicModel replaceMusicModel;
        ReplaceMusicModel replaceMusicModel2;
        Aweme aweme;
        Integer awemeType;
        ReplaceMusicModel replaceMusicModel3;
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC715990Rw2.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC771270U7e.class);
        this.f13432m = C680170QfM.LIZIZ(diContainer, InterfaceC771550U8g.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.p = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        C680170QfM.LIZIZ(diContainer, C0UAC.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0SGT.class);
        this.r = C680170QfM.LIZIZ(diContainer, UndoRedoApi.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0SMM.class);
        this.f13433t = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 636));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 635));
        this.w = new MutableLiveData<>();
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 640));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 637));
        InterfaceC2260691DTs interfaceC2260691DTs = new InterfaceC2260691DTs() { // from class: X.0SH8
            public boolean a;

            @Override // X.InterfaceC2260691DTs
            public final void LJJJJIZL() {
            }

            @Override // X.InterfaceC2260691DTs
            public final void LLLLLIL(float f) {
                InterfaceC2260691DTs.A2.getClass();
                LIZ("origin");
            }

            @Override // X.InterfaceC2260691DTs
            public final void q(float f) {
                InterfaceC2260691DTs.A2.getClass();
                LIZ("music");
            }

            public final void LIZ(String str) {
                String str2;
                if (EnableEditKitAudio.LIZ()) {
                    if (this.a) {
                        FragmentActivity activity = this.b.getActivity();
                        C1DRD c1drd = new C1DRD();
                        C2260271DSc c2260271DSc = c1drd.LIZ;
                        c2260271DSc.LJIILLIIL = false;
                        c2260271DSc.LIZIZ = "确认应用音量到全片";
                        InterfaceC2260691DTs.A2.getClass();
                        if (Intrinsics.areEqual(str, "music")) {
                            str2 = "此项调整将改变所有音乐音量";
                        } else {
                            str2 = "此项调整将改变所有原声音量";
                        }
                        c1drd.LIZ.LIZ = str2;
                        c1drd.LIZ("取消", new ACListenerS544S0100000_17(this.b, 24));
                        c1drd.LIZIZ("确认", new ACListenerS72S1100000_17(this.b, str, 0));
                        CreativeStyleDialogFactory.LIZ(activity, 4040, c1drd).show();
                        InfiniMusicMobHelper.LJ(this.b.B);
                        return;
                    }
                    UndoRedoApi undoRedoApiX0 = this.b.X0();
                    if (undoRedoApiX0 != null) {
                        undoRedoApiX0.Ez(null, null, ActionType.CHANGE_VOLUME);
                    }
                    INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = this.b.W0().r5().getEditor().LJIIJJI();
                    NLEModel nLEModelLJIIIZ = this.b.W0().r5().getEditor().LIZ.LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                    iNLEMusicEditorRuntimeLJIIJJI.LJFF(nLEModelLJIIIZ);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:76:0x01ed  */
            @Override // X.InterfaceC2260691DTs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void v(java.lang.String r11) {
                /*
                    Method dump skipped, instructions count: 499
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0SH8.v(java.lang.String):void");
            }

            @Override // X.InterfaceC2260691DTs
            public final void LJJIIJZLJL(float f, boolean z5) {
                InfiniMusicPanelComponent.z0(this.b, f, z5, true, 8);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2260691DTs
            public final void f(float f, boolean z5) {
                C0SGT c0sgtI0;
                Float fValueOf;
                InterfaceC725620SRp interfaceC725620SRpE0;
                MutableLiveData musicVolume;
                C0SIB c0sib;
                if (EnableEditKitAudio.LIZ()) {
                    InterfaceC725620SRp interfaceC725620SRpE02 = this.b.E0();
                    if (interfaceC725620SRpE02 != null && (musicVolume = interfaceC725620SRpE02.getMusicVolume()) != null && (c0sib = (C0SIB) musicVolume.getValue()) != null) {
                        fValueOf = Float.valueOf(c0sib.LIZ);
                    } else {
                        fValueOf = null;
                    }
                    if (!Intrinsics.areEqual(fValueOf, f) && (interfaceC725620SRpE0 = this.b.E0()) != null) {
                        interfaceC725620SRpE0.dr(new C0SIA(AllMusicVolumeChangeType.LIZ, f, new C0SGY(z5, false, false, 6)));
                        return;
                    }
                    return;
                }
                C0SH7 c0sh7N0 = this.b.N0();
                VEVolumeChangeOp vEVolumeChangeOpOfMusic = VEVolumeChangeOp.ofMusic(f);
                Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic, "ofMusic(...)");
                c0sh7N0.eV0(vEVolumeChangeOpOfMusic);
                if (!VolumeAdjustmentOpt.LIZ() || !CreationReviewerExtKt.LLIILII(this.b.B) || (c0sgtI0 = this.b.I0()) == null) {
                    return;
                }
                c0sgtI0.sr(f);
            }
        };
        String originMusicId = null;
        CreationData creationData = (CreationData) diContainer.LJII(null, CreationData.class);
        this.B = creationData;
        this.C = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.D = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.E = new LinkedHashSet();
        if (vd0().getData().getAudioData().getMusicModel().getSingleSongMusic() != null && vd0().getData().getAudioData().getMusicModel().getSingleSongMergedMusic() != null) {
            C2259771DQe c2259771DQe = MusicBuzModel.Companion;
            Music singleSongMusic = vd0().getData().getAudioData().getMusicModel().getSingleSongMusic();
            Intrinsics.checkNotNull(singleSongMusic);
            c2259771DQe.getClass();
            MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(singleSongMusic);
            Music singleSongMergedMusic = vd0().getData().getAudioData().getMusicModel().getSingleSongMergedMusic();
            Intrinsics.checkNotNull(singleSongMergedMusic);
            pair = new Pair(musicBuzModelLIZ, C2259771DQe.LIZ(singleSongMergedMusic));
        } else {
            pair = null;
        }
        boolean z5 = true;
        if (creationData.getPassThroughData().getReplaceMusicModel() != null && (!ABManager.getInstance().getBooleanValue(true, "ban_music_change_use_similar_music", 31744, false) || (replaceMusicModel3 = creationData.getPassThroughData().getReplaceMusicModel()) == null || (originMusicId = replaceMusicModel3.getOriginMusicId()) == null)) {
            originMusicId = "";
        }
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 631));
        this.F = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 634));
        this.G = lazy2;
        boolean zQu = V0().Qu();
        boolean zAH = V0().AH();
        boolean zRr = V0().Rr();
        Integer numBq = V0().bq();
        boolean zUW0 = V0().UW0();
        InfiniMusicPreloadApi infiniMusicPreloadApiU0 = U0();
        AbstractC720850S9g abstractC720850S9gVe1 = (infiniMusicPreloadApiU0 == null || (abstractC720850S9gVe1 = infiniMusicPreloadApiU0.Ve1()) == null) ? C720890S9k.LIZIZ : abstractC720850S9gVe1;
        if (V0().Dh1() && CreationReviewerExtKt.LJIILLIIL(creationData) && creationData.getPassThroughData().getReplaceMusicModel() == null && !CreationReviewerExtKt.Z(creationData) && !d1()) {
            z = true;
        } else {
            z = false;
        }
        if (creationData.getPassThroughData().getReplaceMusicModel() == null || (((((replaceMusicModel = creationData.getPassThroughData().getReplaceMusicModel()) != null && (awemeType = replaceMusicModel.getAwemeType()) != null && awemeType.intValue() == 68) || ((replaceMusicModel2 = creationData.getPassThroughData().getReplaceMusicModel()) != null && replaceMusicModel2.getVoiceVid() != null)) && (!C427420Gif.LIZ() || !C1346280l1r.LIZ((Aweme) lazy.getValue()) || ((aweme = (Aweme) lazy.getValue()) != null && aweme.isUseMusic))) || ((Boolean) lazy2.getValue()).booleanValue())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (creationData.getCutSameEditData() == null && ((creationData.getEditorData().getPackData().size() > 1 || creationData.getEditorData().isSingleVideoWithMultiMaterials()) && (((CreationReviewerExtKt.j(creationData) && !creationData.getEditorData().isOnePhoto()) || !CreationReviewerExtKt.j(creationData)) && !CreationReviewerExtKt.LLD(creationData) && V0().JR0() && !CreationReviewerExtKt.LJIIIIZZ(creationData) && !d1()))) {
            z3 = true;
        } else {
            z3 = false;
        }
        EditReportModel editReportModel = creationData.getEditReportModel();
        if (editReportModel != null && (enterMethod = editReportModel.getEnterMethod()) != null && enterMethod.equals("ulike_sync_post")) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.H = new C0SGH(this, interfaceC2260691DTs, this, z5, zQu, zAH, zRr, numBq, zUW0, null, abstractC720850S9gVe1, pair, originMusicId, z, z2, z3, z4, false, 58783768);
        this.I = new ALambdaS848S0100000_17(this, 632);
        this.f13430J = new ALambdaS848S0100000_17(this, 641);
        C723090SHw musicInfo = vd0().getData().getAudioData().getMusicInfo();
        if (musicInfo != null && (infiniMusicPlayInfo = musicInfo.LIZJ) != null) {
            j = infiniMusicPlayInfo.LIZ;
        } else {
            j = 0;
        }
        this.L = j;
        this.N = "InfiniMusicPanelComponent";
        this.P = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.Q = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.R = new C694510R5y<>();
        this.S = new C694510R5y<>();
        this.T = new MutableLiveData<>();
        this.U = new C694510R5y<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void xV(AVMusic aVMusic, AbstractC722690SGi scenario, InfiniMusicPlayInfo infiniMusicPlayInfo) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        this.H = C0SGH.LIZ(this.H, false, null, false, 67076095);
        u0(aVMusic, scenario, infiniMusicPlayInfo);
    }

    public final InfiniMusicPlayInfo Q0(AVMusic aVMusic, boolean z, long j) {
        long jMin;
        long j2 = aVMusic.duration;
        if (z) {
            return new InfiniMusicPlayInfo(0L, j2, true, true, 0);
        }
        if (c1()) {
            jMin = Math.min(60000L, j2);
        } else {
            jMin = Math.min(getPlayDuration(), j2);
        }
        return new InfiniMusicPlayInfo(j, jMin, true, false, 0);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void c01(float f, boolean z, boolean z2) {
        boolean z3;
        setState(new ALambdaS7S0000001_17(f, 1));
        z0(this, f, z, z2, 8);
        if (z) {
            if (f == 0.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            g0(z3);
            return;
        }
        setState(new ALambdaS7S0000001_17(f, 2));
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJIIL(int i, MusicBuzModel musicBuzModel, String str) {
        AVMusic aVMusicLIZ;
        InfiniMusicPlayInfo infiniMusicPlayInfoQ0;
        AbstractC722690SGi abstractC722690SGi;
        AVMusic aVMusic = null;
        if (musicBuzModel != null) {
            aVMusicLIZ = C1DWL.LIZ(musicBuzModel);
        } else {
            aVMusicLIZ = null;
        }
        if (aVMusicLIZ != null) {
            Z0(Q0(aVMusicLIZ, vd0().getData().getAudioData().getMusicModel().getUseWholeMusic(), 0L));
            musicBuzModel.getMusic().getDuration();
            C721060SAb.LIZIZ(str, musicBuzModel.getMusic());
            aVMusicLIZ.getChorus();
            aVMusicLIZ.getPreviewStartTime();
            infiniMusicPlayInfoQ0 = Q0(aVMusicLIZ, vd0().getData().getAudioData().getMusicModel().getUseWholeMusic(), ((Number) C639020OvB.LIZIZ().getFirst()).longValue());
            aVMusicLIZ.path = str;
            aVMusicLIZ.setMusicPriority(99);
            aVMusic = aVMusicLIZ;
        } else {
            infiniMusicPlayInfoQ0 = null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            abstractC722690SGi = C722740SGn.LIZ;
                        } else {
                            abstractC722690SGi = C722650SGe.LIZ;
                        }
                    } else {
                        abstractC722690SGi = C722660SGf.LIZ;
                    }
                } else {
                    abstractC722690SGi = C722640SGd.LIZ;
                }
            } else {
                abstractC722690SGi = C722750SGo.LIZ;
            }
        } else {
            abstractC722690SGi = C722670SGg.LIZ;
        }
        u0(aVMusic, abstractC722690SGi, infiniMusicPlayInfoQ0);
        if (aVMusicLIZ != null) {
            String musicId = aVMusicLIZ.getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
            CreativeMonitorExperiment.LJII("use_music", new ALambdaS141S1100000_16(this, musicId, 62));
        }
    }

    public final void u0(AVMusic aVMusic, AbstractC722690SGi abstractC722690SGi, InfiniMusicPlayInfo infiniMusicPlayInfo) {
        List<MusicBuzModel> list;
        AVMusic aVMusic2;
        boolean z;
        if (VolumeAdjustmentOpt.LIZ()) {
            C723090SHw c723090SHw = getState().LJIIIIZZ;
            Boolean boolValueOf = null;
            if (c723090SHw != null) {
                aVMusic2 = c723090SHw.LIZ;
            } else {
                aVMusic2 = null;
            }
            C0SGT c0sgtI0 = I0();
            if (c0sgtI0 != null) {
                c0sgtI0.Rv(aVMusic);
            }
            if (aVMusic != null && aVMusic.isTemplateMusic) {
                if (aVMusic2 != null || this.T.getValue() != null) {
                    x0(null, abstractC722690SGi, infiniMusicPlayInfo);
                }
                setState(AFLambdaS373S0000000_17.get$arr$(191));
                return;
            }
            x0(aVMusic, abstractC722690SGi, infiniMusicPlayInfo);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doOnChooseMusic ");
            if (aVMusic != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(' ');
            C0SGT c0sgtI02 = I0();
            if (c0sgtI02 != null) {
                boolValueOf = Boolean.valueOf(c0sgtI02.B10());
            }
            sb.append(boolValueOf);
            StringBuilderCache.release(sb);
            if (aVMusic != null) {
                return;
            }
            C0SGT c0sgtI03 = I0();
            if (c0sgtI03 != null && c0sgtI03.B10()) {
                return;
            }
            Um0();
            return;
        }
        x0(aVMusic, abstractC722690SGi, infiniMusicPlayInfo);
        if (!EnableEditKitAudio.LIZ() || aVMusic != null || this.T.getValue() != null || (list = getState().LJJIIJ) == null) {
            return;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((MusicBuzModel) it.next()).isAdvEditorMusic()) {
                Um0();
                MapModeKtxKt.runOnUiThread(this, 200L, new ALambdaS848S0100000_17(this, 633));
                return;
            }
        }
    }

    public final void x0(AVMusic aVMusic, AbstractC722690SGi abstractC722690SGi, InfiniMusicPlayInfo infiniMusicPlayInfo) {
        String musicId;
        String name;
        Boolean boolValueOf;
        boolean z;
        long j;
        C0SGT c0sgtI0;
        InfiniMusicPlayInfo infiniMusicPlayInfo2;
        long j2;
        InfiniMusicPlayInfo infiniMusicPlayInfo3;
        if (EnableEditKitAudio.LIZ()) {
            if (aVMusic != null && aVMusic.isAdvEditorMusic) {
                x0(null, abstractC722690SGi, null);
                this.B.getEditorData().getAudioData().setMusic(null, C722620SGb.LIZ, null);
                InterfaceC725620SRp interfaceC725620SRpE0 = E0();
                if (interfaceC725620SRpE0 != null) {
                    interfaceC725620SRpE0.QB(new C725650SRs(PlayMusicTypeAdvMusic.LIZ, null, true));
                }
                C0SMM c0smm = (C0SMM) this.s.getValue(this, V[20]);
                if (c0smm != null) {
                    c0smm.vY(W0().r5(), "apply_adv_music_from_music_panel", DataBindingBizType.TYPE_AUDIO);
                }
                this.T.setValue(aVMusic);
                return;
            }
            if (StringExtKt.isNotNullOrEmpty(W0().r5().getEditor().LJIIJJI().LLIIZ(AudioParams.Type.EDITOR_MUSIC))) {
                C0SPH c0sphB0 = B0();
                if (c0sphB0 != null) {
                    c0sphB0.VT(false);
                }
                this.T.setValue(null);
            }
        }
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyTrack doOnChooseMusic:id=");
        if (aVMusic != null) {
            musicId = aVMusic.getMusicId();
        } else {
            musicId = null;
        }
        sb.append(musicId);
        sb.append(' ');
        if (aVMusic != null) {
            name = aVMusic.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(", isTemplateMusic:");
        if (aVMusic != null) {
            boolValueOf = Boolean.valueOf(aVMusic.isTemplateMusic);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
        this.R.LJI(aVMusic);
        Boolean boolValueOf2 = null;
        vd0().getData().getAudioData().setMusic(aVMusic, abstractC722690SGi, null);
        N0().Rq0(vd0().getMusicInfo(), true);
        if (infiniMusicPlayInfo != null) {
            C723090SHw musicInfo = vd0().getData().getAudioData().getMusicInfo();
            if (musicInfo != null && (infiniMusicPlayInfo3 = musicInfo.LIZJ) != null) {
                j2 = infiniMusicPlayInfo3.LIZIZ;
            } else {
                j2 = infiniMusicPlayInfo.LIZIZ;
            }
            z = true;
            N0().LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(infiniMusicPlayInfo, 0L, j2, false, false, 0, 29, null));
        } else {
            z = true;
        }
        C723090SHw musicInfo2 = vd0().getData().getAudioData().getMusicInfo();
        if (musicInfo2 != null && (infiniMusicPlayInfo2 = musicInfo2.LIZJ) != null) {
            j = infiniMusicPlayInfo2.LIZ;
        } else {
            j = 0;
        }
        this.L = j;
        vd0().getData().getAudioData().getMusicModel().setEditMusicFrom("none");
        this.S.LJI(aVMusic);
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.B.getEditorData().getPackData());
        if (aVMusic != null) {
            boolValueOf2 = Boolean.valueOf(aVMusic.isAdvEditorMusic);
        }
        infiniPackData.setUseAdvancedEditAudio(boolValueOf2);
        if (aVMusic != null) {
            Ref.FloatRef floatRef = new Ref.FloatRef();
            float musicVolume = (float) vd0().getData().getAudioData().getMusicModel().getMusicVolume();
            floatRef.element = musicVolume;
            if (musicVolume == 0.0f) {
                floatRef.element = 1.0f;
            }
            setState(new ALambdaS240S0300000_17(this, floatRef, aVMusic, 151));
        } else if (VolumeAdjustmentOpt.LIZ() && (c0sgtI0 = I0()) != null && c0sgtI0.B10() == z) {
            setState(new ALambdaS901S0100000_17(this, 544));
        } else {
            setState(new ALambdaS901S0100000_17(this, 545));
        }
        h1(this, "music_changed", Intrinsics.areEqual(abstractC722690SGi, C722620SGb.LIZ), 2);
    }

    public static void h1(InfiniMusicPanelComponent infiniMusicPanelComponent, String str, boolean z, int i) {
        boolean z2;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) infiniMusicPanelComponent.p.getValue(infiniMusicPanelComponent, V[16]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.MUSIC, str, new ALambdaS16S0120000_17(z2, infiniMusicPanelComponent, z, 1), null, C425660Gfp.LIZ(infiniMusicPanelComponent.B));
        }
    }

    @Override // X.C1DU3
    public final void LLII(MusicBuzModel musicBuzModel, int i, int i2, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        vd0().getData().getAudioData().getMusicModel().setMMusicShowRank(i + 1);
        EditMusicModel musicModel = vd0().getData().getAudioData().getMusicModel();
        if (!Intrinsics.areEqual(tabName, "recommend")) {
            i2 = -1;
        }
        musicModel.setMMusicRecType(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z0(InfiniMusicPanelComponent infiniMusicPanelComponent, final float f, boolean z, final boolean z2, int i) {
        Float fValueOf;
        InterfaceC725620SRp interfaceC725620SRpE0;
        MutableLiveData mutableLiveDataVG;
        C0SIB c0sib;
        if ((i & 4) != 0) {
            z2 = false;
        }
        infiniMusicPanelComponent.getClass();
        if (EnableEditKitAudio.LIZ()) {
            InterfaceC725620SRp interfaceC725620SRpE02 = infiniMusicPanelComponent.E0();
            if (interfaceC725620SRpE02 != null && (mutableLiveDataVG = interfaceC725620SRpE02.vG()) != null && (c0sib = (C0SIB) mutableLiveDataVG.getValue()) != null) {
                fValueOf = Float.valueOf(c0sib.LIZ);
            } else {
                fValueOf = null;
            }
            if (!Intrinsics.areEqual(fValueOf, f) && (interfaceC725620SRpE0 = infiniMusicPanelComponent.E0()) != null) {
                interfaceC725620SRpE0.dr(new C0SIA(VoiceVolumeChangeType.LIZ, f, new C0SGY(z, false, z2)));
                return;
            }
            return;
        }
        if (infiniMusicPanelComponent.g1()) {
            VolumeAdjustmentOpt.LIZ();
            C680160QfL c680160QfL = infiniMusicPanelComponent.j;
            KProperty<?>[] kPropertyArr = V;
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) c680160QfL.getValue(infiniMusicPanelComponent, kPropertyArr[9]);
            if (editSlideSlipBottomStickerApi != null) {
                editSlideSlipBottomStickerApi.LJJJJL(f, z);
            }
            C0U8H c0u8h = (C0U8H) infiniMusicPanelComponent.k.getValue(infiniMusicPanelComponent, kPropertyArr[10]);
            if (c0u8h != null) {
                c0u8h.LJJJJL(f, z);
            }
            InterfaceC771270U7e interfaceC771270U7e = (InterfaceC771270U7e) infiniMusicPanelComponent.l.getValue(infiniMusicPanelComponent, kPropertyArr[11]);
            if (interfaceC771270U7e != null) {
                interfaceC771270U7e.LJJJJL(f, z);
            }
            infiniMusicPanelComponent.setState(new Function1<C0SGL, C0SGL>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent$doOnVoiceVolumeChanged$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ C0SGL invoke(C0SGL c0sgl) {
                    C0SGL setState = c0sgl;
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return C0SGL.LIZ(setState, 0, null, 0.0f, new C0SGM(f, z2, 4), null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -17, 63);
                }
            });
        }
        C0SH7 c0sh7N0 = infiniMusicPanelComponent.N0();
        VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(f);
        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
        c0sh7N0.eV0(vEVolumeChangeOpOfVoice);
        InterfaceC771550U8g interfaceC771550U8g = (InterfaceC771550U8g) infiniMusicPanelComponent.f13432m.getValue(infiniMusicPanelComponent, V[12]);
        if (interfaceC771550U8g == null) {
            return;
        }
        interfaceC771550U8g.qY(f, z);
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJIJJ(MusicBuzModel musicBuzModel, String categoryName, boolean z, boolean z2, boolean z3) {
        Effect effectFI0;
        String effectId;
        AVMusic aVMusicLIZ;
        String lrcUrl;
        Effect effectFI02;
        String effectId2;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        String str = "";
        if (z) {
            Effect effectFI03 = null;
            if (musicBuzModel != null && (aVMusicLIZ = C1DWL.LIZ(musicBuzModel)) != null && (lrcUrl = aVMusicLIZ.getLrcUrl()) != null && lrcUrl.length() != 0 && aVMusicLIZ != null && aVMusicLIZ.getMusicId() != null) {
                C0SH6 c0sh6O0 = O0();
                if (c0sh6O0 != null && (effectFI02 = c0sh6O0.FI0()) != null && (effectId2 = effectFI02.getEffectId()) != null) {
                    str = effectId2;
                }
                StickerMobParams stickerMobParams = new StickerMobParams("music", "lyric", -1, "", "", "", str, "", false, false, "", -1, MobUtilsKt.LJJJJZ(this.B), CreationReviewerExtKt.LJJIL(this.B), CreationReviewerExtKt.LJJIJLIJ(this.B), false, false, false, false, false, null, null);
                C0SH6 c0sh6O02 = O0();
                if (c0sh6O02 != null) {
                    C0SH6 c0sh6O03 = O0();
                    if (c0sh6O03 != null) {
                        effectFI03 = c0sh6O03.FI0();
                    }
                    c0sh6O02.d71(aVMusicLIZ, effectFI03, null, z3, stickerMobParams, new ALambdaS29S1110000_17(z2, this, categoryName, 1));
                    return;
                }
                return;
            }
            return;
        }
        if (z2) {
            C0SH6 c0sh6O04 = O0();
            if (c0sh6O04 != null && (effectFI0 = c0sh6O04.FI0()) != null && (effectId = effectFI0.getEffectId()) != null) {
                str = effectId;
            }
            CreativeMonitorExperiment.LJII("prop_delete", new ALambdaS33S2100000_9(categoryName, this, str, 25));
        }
        C0SH6 c0sh6O05 = O0();
        if (c0sh6O05 == null) {
            return;
        }
        c0sh6O05.is0();
    }
}
