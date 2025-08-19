package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.AbstractC2274651Dts;
import X.AbstractC720850S9g;
import X.AbstractC722690SGi;
import X.C0RPZ;
import X.C0SG6;
import X.C0SGH;
import X.C0SGL;
import X.C0SH6;
import X.C0SH7;
import X.C0U93;
import X.C1373290ljQ;
import X.C1AOH;
import X.C1DU3;
import X.C1DWL;
import X.C1G59;
import X.C2259771DQe;
import X.C2268221DjV;
import X.C432510Gqs;
import X.C512940JxJ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C701580RXd;
import X.C715440Rv9;
import X.C720890S9k;
import X.C720900S9l;
import X.C721720SCp;
import X.C722740SGn;
import X.C723090SHw;
import X.C759160TjT;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC2260621DTl;
import X.InterfaceC2260691DTs;
import X.InterfaceC429620GmD;
import X.InterfaceC429660GmH;
import X.InterfaceC429680GmJ;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC715990Rw2;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC736600SoB;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.ReplaceMusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectLegacyKt;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS29S1110000_17;
import kotlin.jvm.internal.ALambdaS38S2100000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* loaded from: classes10.dex */
public final class InfiniPublishMusicPanelComponent extends UISlotComponent<InfiniMusicPanelComponentApi, InfiniMusicPanelScene, C0SGL, C0SG6> implements InterfaceC680210QfQ, InfiniMusicPanelComponentApi, InterfaceC2260621DTl, InterfaceC2260691DTs, C1DU3, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final Lazy i;
    public InterfaceC756950Tfu j;
    public final Lazy k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13434m;
    public C0SGH n;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> o;
    public final Lazy p;
    public final Function0<C0SGL> q;
    public final Function0<C0SG6> r;
    public Job s;

    /* renamed from: t, reason: collision with root package name */
    public long f13435t;
    public final String u;
    public final C694510R5y<AVMusic> v;
    public final C694510R5y<AVMusic> w;
    public final MutableLiveData<AVMusic> x;
    public final C694510R5y y;

    @Override // X.InterfaceC2260621DTl
    public final void LJJIL(MusicBuzModel musicBuzModel) {
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJJIZ() {
    }

    @Override // X.InterfaceC2260691DTs
    public final void LJJJJIZL() {
    }

    @Override // X.C1DU3
    public final void LLILLJJLI(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
    }

    @Override // X.InterfaceC2260621DTl
    public final void LLJJIJIL() {
    }

    @Override // X.InterfaceC2260621DTl
    public final void LLL() {
    }

    @Override // X.InterfaceC2260691DTs
    public final void LLLLLIL(float f) {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void Mn(boolean z2, boolean z3) {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void OS() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void Pl0(boolean z2, InfiniMusicPanelComponentApi.DisableChangeVoiceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.InterfaceC2260621DTl
    public final boolean Ti() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void XQ0() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void c01(float f, boolean z2, boolean z3) {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void fV(boolean z2) {
    }

    @Override // X.InterfaceC2260691DTs
    public final void q(float f) {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void showLoading(boolean z2) {
    }

    @Override // X.InterfaceC2260691DTs
    public final void v(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void vF(AVMusic aVMusic) {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void wf1() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final MutableLiveData bF0() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final C694510R5y c41() {
        return this.v;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SGL> getDefaultStates() {
        return this.q;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.u;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SG6> getSceneActions() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final C694510R5y jm() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final C694510R5y zj0() {
        return this.y;
    }

    public final C0SH7 A0() {
        return (C0SH7) this.b.getValue(this, z[0]);
    }

    public final InterfaceC730710Seg B0() {
        return (InterfaceC730710Seg) this.h.getValue(this, z[7]);
    }

    public final C0SH6 D0() {
        return (C0SH6) this.i.getValue();
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, z[2]);
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJLILLLLZI() {
        setState(new ALambdaS901S0100000_17(this, 613));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void Um0() {
        setState(AFLambdaS373S0000000_17.get$arr$(213));
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.f13434m.getValue(this, z[9]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.l.getValue(this, z[8]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        setState(AFLambdaS373S0000000_17.get$arr$(214));
        super.hide();
    }

    @Override // X.InterfaceC2260621DTl
    public final void j() {
        setState(AFLambdaS373S0000000_17.get$arr$(217));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.s;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final InfiniAudioModel s0() {
        return getCreationData().getEditorData().getAudioData();
    }

    public final void t0() {
        this.n = C0SGH.LIZ(this.n, false, null, false, 67076095);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void xc1() {
        setState(AFLambdaS373S0000000_17.get$arr$(215));
    }

    public final InterfaceC429780GmT z0() {
        return (InterfaceC429780GmT) this.e.getValue(this, z[3]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final boolean Bb1() {
        if (!CreationReviewerExtKt.g(getCreationData())) {
            return false;
        }
        return C715440Rv9.LIZ(F0());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final boolean wr0() {
        return getCreationData().getEditorData().getAudioData().getHasOperatedOriginVoiceByUser();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        MutableLiveData mutableLiveDataUX;
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        super.onCreate();
        this.j = InfiniProjectLegacyKt.LIZ(getCreationData(), null);
        InfiniMusicPreloadApi infiniMusicPreloadApi = (InfiniMusicPreloadApi) this.f.getValue(this, z[4]);
        if (infiniMusicPreloadApi != null) {
            infiniMusicPreloadApi.tF().observe(this, new C512940JxJ(new ALambdaS901S0100000_17(this, 614)));
            infiniMusicPreloadApi.lu(infiniMusicPreloadApi.Ve1().LIZ(C720900S9l.LIZIZ));
        }
        InterfaceC730710Seg interfaceC730710SegB0 = B0();
        if (interfaceC730710SegB0 != null && (liveDataCe = interfaceC730710SegB0.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
            interfaceC733950SjuInvoke.LJI(new InterfaceC736600SoB() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent.onCreate.2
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
                        InfiniPublishMusicPanelComponent.this.setState(AFLambdaS373S0000000_17.get$arr$(219));
                    }
                }

                @Override // X.InterfaceC736600SoB
                public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
                    Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                    if (baseSticker != null && baseSticker.LJJLI() == 3) {
                        InfiniPublishMusicPanelComponent.this.xc1();
                    }
                }
            });
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = F0();
        if (infiniWindowsPreviewApiF0 != null && (mutableLiveDataUX = infiniWindowsPreviewApiF0.uX()) != null) {
            mutableLiveDataUX.observe(this, new C512940JxJ(new ALambdaS901S0100000_17(this, 615)));
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        C0U93 c0u93LIZLLL;
        InterfaceC429620GmD<InterfaceC429680GmJ> interfaceC429620GmDIi1;
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.show();
        setState(AFLambdaS373S0000000_17.get$arr$(225));
        InterfaceC429780GmT interfaceC429780GmTZ0 = z0();
        if (interfaceC429780GmTZ0 != null && (interfaceC429620GmDZo0 = interfaceC429780GmTZ0.zo0()) != null) {
            interfaceC429620GmDZo0.LIZIZ((InfiniPublishMusicPanelComponent$onKeyDownListener$2$1) this.k.getValue());
        }
        InterfaceC429780GmT interfaceC429780GmTZ02 = z0();
        if (interfaceC429780GmTZ02 != null && (interfaceC429620GmDIi1 = interfaceC429780GmTZ02.ii1()) != null) {
            interfaceC429620GmDIi1.LIZIZ((InterfaceC429660GmH) this.p.getValue());
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.c.getValue(this, z[1]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.MusicPanel);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = F0();
        if (infiniWindowsPreviewApiF0 != null) {
            infiniWindowsPreviewApiF0.rV("MusicPanel", true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "infiniAudioEffectApi", "getInfiniAudioEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/audioeffect/InfiniAudioEffectApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "infiniSubtitleApi", "getInfiniSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniPublishMusicPanelComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl10);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void fv0(boolean z2) {
        setState(new ALambdaS27S0010000_17(z2, 15));
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJJJ(MusicBuzModel musicBuzModel) {
        setState(AFLambdaS373S0000000_17.get$arr$(216));
        InfiniEditPageMobKt.LIZLLL(getCreationData());
    }

    @Override // X.InterfaceC2260621DTl
    public final void g0(boolean z2) {
        getCreationData().getEditorData().getAudioData().getMusicModel().setVoiceVolumeDisable(z2);
        setState(new ALambdaS27S0010000_17(z2, 14));
    }

    public final int I0(InfiniMusicPlayInfo infiniMusicPlayInfo) {
        long playDuration;
        if (infiniMusicPlayInfo.LIZLLL) {
            playDuration = infiniMusicPlayInfo.LIZIZ;
        } else if ((!CreationReviewerExtKt.LLLJ(getCreationData()) || (CreationReviewerExtKt.LLZZZIL(getCreationData()) && !CreationReviewerExtKt.LLZZZZ(getCreationData()))) && !CreationReviewerExtKt.j(getCreationData())) {
            playDuration = A0().getPlayDuration();
        } else {
            playDuration = infiniMusicPlayInfo.LIZIZ;
        }
        return (int) playDuration;
    }

    @Override // X.InterfaceC2260621DTl
    public final void LLLLZIL(boolean z2) {
        Boolean boolValueOf;
        if (z2 && CreationReviewerExtKt.LLZZLLIL(getCreationData()) && B0() != null && D0() != null) {
            InterfaceC730710Seg interfaceC730710SegB0 = B0();
            if (interfaceC730710SegB0 != null) {
                boolValueOf = Boolean.valueOf(interfaceC730710SegB0.Ua());
            } else {
                boolValueOf = null;
            }
            if (C759160TjT.LIZLLL(boolValueOf)) {
                setState(AFLambdaS373S0000000_17.get$arr$(223));
                return;
            } else {
                setState(AFLambdaS373S0000000_17.get$arr$(224));
                return;
            }
        }
        setState(AFLambdaS373S0000000_17.get$arr$(222));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void h4(boolean z2) {
        AVMusic aVMusic;
        C0U93 c0u93LIZLLL;
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        super.show();
        InterfaceC429780GmT interfaceC429780GmTZ0 = z0();
        if (interfaceC429780GmTZ0 != null && (interfaceC429620GmDZo0 = interfaceC429780GmTZ0.zo0()) != null) {
            interfaceC429620GmDZo0.LIZIZ((InfiniPublishMusicPanelComponent$onKeyDownListener$2$1) this.k.getValue());
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.c.getValue(this, z[1]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.MusicPanel);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiF0 = F0();
        if (infiniWindowsPreviewApiF0 != null) {
            infiniWindowsPreviewApiF0.rV("MusicPanel", true);
        }
        C723090SHw musicInfo = s0().getMusicInfo();
        if (musicInfo != null && (aVMusic = musicInfo.LIZ) != null) {
            setState(new ALambdaS490S0200000_17(this, aVMusic, 356));
        }
        LJJJ(null);
    }

    public final void u0(AVChooseMusicResult aVChooseMusicResult) {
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
                s0().getMusicModel().setEnableMusicLoop(aVChooseMusicResult.isLoopSwitchOn());
                AVMusic music2 = aVChooseMusicResult.getMusic();
                Intrinsics.checkNotNull(music2);
                InfiniMusicPlayInfo infiniMusicPlayInfoE0 = E0(music2, aVChooseMusicResult.isApplyWholeMusic(), aVChooseMusicResult.getMusicStart());
                Integer musicPlayDuration = aVChooseMusicResult.getMusicPlayDuration();
                if (musicPlayDuration != null) {
                    jIntValue = musicPlayDuration.intValue();
                } else {
                    jIntValue = infiniMusicPlayInfoE0.LIZIZ;
                }
                x0(aVChooseMusicResult.getMusic(), C722740SGn.LIZ, InfiniMusicPlayInfo.copy$default(infiniMusicPlayInfoE0, 0L, jIntValue, false, false, 0, 29, null));
                EditMusicModel musicModel = s0().getMusicModel();
                if (TextUtils.isEmpty(aVChooseMusicResult.getMusicOrigin())) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("edit_page_");
                    sb.append(aVChooseMusicResult.getMusicOrigin());
                    strRelease = StringBuilderCache.release(sb);
                }
                musicModel.setSelectedFrom(strRelease);
            } else {
                x0(null, C722740SGn.LIZ, null);
            }
            if (aVChooseMusicResult.isFromCutMusic()) {
                getCreationData().getEditorData().getAudioData().getMusicModel().setEditMusicFrom("post_find_music");
                return;
            }
            return;
        }
        C723090SHw musicInfo = s0().getMusicInfo();
        if (musicInfo != null) {
            aVMusic = musicInfo.LIZ;
        } else {
            aVMusic = null;
        }
        C722740SGn c722740SGn = C722740SGn.LIZ;
        if (musicInfo != null) {
            infiniMusicPlayInfo = musicInfo.LIZJ;
        }
        x0(aVMusic, c722740SGn, infiniMusicPlayInfo);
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
        boolean z2 = false;
        AVChallenge aVChallenge = (AVChallenge) CollectionsKt___CollectionsKt.getOrNull(getCreationData().getEditChallengeModel().getChallengeList(), 0);
        String strInvoke = null;
        if (aVChallenge != null) {
            str = aVChallenge.cid;
        } else {
            str = null;
        }
        C723090SHw musicInfo = s0().getMusicInfo();
        if (musicInfo != null) {
            aVMusic = musicInfo.LIZ;
        } else {
            aVMusic = null;
        }
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        RecommendForChooseMusic recommendForChooseMusicLIZ = MusicRecommendControl.LIZ(0, getCreationData().getEditContextModel().isClassicMvMode());
        Bundle bundle = new Bundle();
        AVChallenge aVChallenge2 = C701580RXd.LIZ;
        if (aVChallenge2 != null) {
            bundle.putString("challenge", aVChallenge2.cid);
        } else if (str != null) {
            bundle.putString("challenge", str);
        }
        if (!TextUtils.isEmpty(s0().getMusicModel().getFirstStickerMusicIds())) {
            bundle.putString("first_sticker_music_ids", s0().getMusicModel().getFirstStickerMusicIds());
        }
        boolean zLLLJ = CreationReviewerExtKt.LLLJ(getCreationData());
        boolean zLLLJ2 = CreationReviewerExtKt.LLLJ(getCreationData());
        if (CreationReviewerExtKt.LLLJ(getCreationData())) {
            playDuration = 60000;
        } else {
            playDuration = (int) A0().getPlayDuration();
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
        aVChooseMusicRequest.LJJLJLI(getCreationData().getEditContextModel().isPhotoMvMode());
        aVChooseMusicRequest.LJJJJJL(true);
        aVChooseMusicRequest.LJJJJJ(bundle);
        aVChooseMusicRequest.LJLJL(playDuration);
        aVChooseMusicRequest.LJJJLL(playDuration);
        aVChooseMusicRequest.LJJJJL(zLLLJ);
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
        aVChooseMusicRequest.LJLILLLLZI(getCreationData().getEditReportModel().getShootWay());
        aVChooseMusicRequest.LJLIL(getCreationData().getEditContextModel().getShootMode());
        aVChooseMusicRequest.LJJJLIIL(getCreationData().getEditContextModel().getCreationId());
        Function0<String> function0 = musicEditMobParams.LJ;
        if (function0 != null) {
            strInvoke = function0.invoke();
        }
        aVChooseMusicRequest.LJJL(strInvoke);
        aVChooseMusicRequest.LJJLJ(Boolean.valueOf(getCreationData().getEditContextModel().isPhotoMvMode()));
        aVChooseMusicRequest.LJJJJZI(CreationReviewerExtKt.LJJIL(getCreationData()));
        aVChooseMusicRequest.LJJZ();
        aVChooseMusicRequest.LJJJLZIJ(String.valueOf(getCreationData().getEditReportModel().getDraftId()));
        aVChooseMusicRequest.LJJLIIIJJI();
        if (C2268221DjV.LIZ().getCommerceService().shouldUseCommerceMusic()) {
            aVChooseMusicRequest.LJJJJLL();
        }
        C723090SHw musicInfo2 = s0().getMusicInfo();
        if (musicInfo2 != null && (infiniMusicPlayInfo = musicInfo2.LIZJ) != null) {
            i = (int) infiniMusicPlayInfo.LIZ;
        } else {
            i = 0;
        }
        aVChooseMusicRequest.LJLIIL(i);
        aVChooseMusicRequest.LJJJJ(s0().getMusicModel().getUseWholeMusic());
        if (CreationReviewerExtKt.LLLJ(getCreationData()) && !CreationReviewerExtKt.LLZZZIL(getCreationData())) {
            z2 = true;
        }
        aVChooseMusicRequest.LJJLIIIJ(z2);
        aVChooseMusicRequest.LJJLIIIJILLIZJL();
        aVChooseMusicRequest.LJLI();
        aVChooseMusicRequest.LJLJJI(zLLLJ2);
        aVChooseMusicRequest.LJJLIIIIJ(playDuration);
        c1aohLJLJLLL.LJJIFFI(activity, aVChooseMusicRequest, new ALambdaS901S0100000_17(this, 612), new ALambdaS848S0100000_17(this, 648));
    }

    @Override // X.InterfaceC2260691DTs
    public final void LJJIIJZLJL(float f, boolean z2) {
        C0SH7 c0sh7A0 = A0();
        VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(f);
        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
        c0sh7A0.eV0(vEVolumeChangeOpOfVoice);
    }

    @Override // X.InterfaceC2260691DTs
    public final void f(float f, boolean z2) {
        C0SH7 c0sh7A0 = A0();
        VEVolumeChangeOp vEVolumeChangeOpOfMusic = VEVolumeChangeOp.ofMusic(f);
        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic, "ofMusic(...)");
        c0sh7A0.eV0(vEVolumeChangeOpOfMusic);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi
    public final void xV(AVMusic aVMusic, AbstractC722690SGi scenario, InfiniMusicPlayInfo infiniMusicPlayInfo) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        t0();
        x0(aVMusic, scenario, infiniMusicPlayInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    @Override // X.InterfaceC2260621DTl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r5, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r6, java.lang.String r7) {
        /*
            r4 = this;
            r3 = 0
            if (r6 == 0) goto L3a
            com.ss.android.ugc.aweme.shortvideo.AVMusic r2 = X.C1DWL.LIZ(r6)
            if (r2 == 0) goto L3b
            r2.path = r7
            r1 = r2
        Lc:
            if (r5 == 0) goto L37
            r0 = 2
            if (r5 == r0) goto L34
            r0 = 3
            if (r5 == r0) goto L31
            X.0SGn r0 = X.C722740SGn.LIZ
        L16:
            r4.x0(r1, r0, r3)
            if (r2 == 0) goto L30
            java.lang.String r2 = r2.getMusicId()
            java.lang.String r0 = "<get-musicId>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            kotlin.jvm.internal.ALambdaS141S1100000_16 r1 = new kotlin.jvm.internal.ALambdaS141S1100000_16
            r0 = 63
            r1.<init>(r4, r2, r0)
            java.lang.String r0 = "use_music"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
        L30:
            return
        L31:
            X.0SGf r0 = X.C722660SGf.LIZ
            goto L16
        L34:
            X.0SGd r0 = X.C722640SGd.LIZ
            goto L16
        L37:
            X.0SGg r0 = X.C722670SGg.LIZ
            goto L16
        L3a:
            r2 = r3
        L3b:
            r1 = r3
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent.LJIIL(int, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, java.lang.String):void");
    }

    public final InfiniMusicPlayInfo E0(AVMusic aVMusic, boolean z2, long j) {
        long jMin;
        long j2 = aVMusic.duration;
        if (z2) {
            return new InfiniMusicPlayInfo(0L, j2, true, true, 0);
        }
        if (CreationReviewerExtKt.LLLJ(getCreationData()) && !CreationReviewerExtKt.LLZZZIL(getCreationData())) {
            jMin = Math.min(60000L, j2);
        } else {
            jMin = Math.min(A0().getPlayDuration(), j2);
        }
        return new InfiniMusicPlayInfo(j, jMin, true, false, 0);
    }

    public final void x0(AVMusic aVMusic, AbstractC722690SGi abstractC722690SGi, InfiniMusicPlayInfo infiniMusicPlayInfo) {
        String musicId;
        String name;
        long j;
        InfiniMusicPlayInfo infiniMusicPlayInfo2;
        long j2;
        InfiniMusicPlayInfo infiniMusicPlayInfo3;
        String musicId2;
        InfiniMusicPlayInfo infiniMusicPlayInfoCopy$default = infiniMusicPlayInfo;
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doOnChooseMusic: id=");
        String musicId3 = null;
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
        sb.append(", scenario ");
        sb.append(abstractC722690SGi);
        C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
        if (this.n.LJIILL != null) {
            if (aVMusic != null) {
                musicId2 = aVMusic.getMusicId();
            } else {
                musicId2 = null;
            }
            MusicBuzModel musicBuzModel = this.n.LJIILL;
            if (musicBuzModel != null) {
                musicId3 = C1DWL.LIZ(musicBuzModel).getMusicId();
            }
            if (Intrinsics.areEqual(musicId2, musicId3)) {
                t0();
                return;
            }
        }
        this.v.LJI(aVMusic);
        s0().setMusic(aVMusic, abstractC722690SGi, null);
        A0().Rq0(s0().getMusicInfo(), true);
        if (infiniMusicPlayInfoCopy$default != null) {
            if (infiniMusicPlayInfoCopy$default.LIZIZ == -1) {
                C723090SHw musicInfo = s0().getMusicInfo();
                if (musicInfo != null && (infiniMusicPlayInfo3 = musicInfo.LIZJ) != null) {
                    j2 = infiniMusicPlayInfo3.LIZIZ;
                } else {
                    j2 = infiniMusicPlayInfoCopy$default.LIZIZ;
                }
                infiniMusicPlayInfoCopy$default = InfiniMusicPlayInfo.copy$default(infiniMusicPlayInfoCopy$default, 0L, j2, false, false, 0, 29, null);
            }
            A0().LJJLIIIJJI(infiniMusicPlayInfoCopy$default);
        }
        C723090SHw musicInfo2 = s0().getMusicInfo();
        if (musicInfo2 != null && (infiniMusicPlayInfo2 = musicInfo2.LIZJ) != null) {
            j = infiniMusicPlayInfo2.LIZ;
        } else {
            j = 0;
        }
        this.f13435t = j;
        s0().getMusicModel().setEditMusicFrom("none");
        this.w.LJI(aVMusic);
        s0().getMusicModel().setEditMusicFrom("none");
        if (aVMusic != null) {
            setState(new ALambdaS490S0200000_17(this, aVMusic, 354));
        } else {
            setState(new ALambdaS901S0100000_17(this, 611));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniPublishMusicPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, Function1 function1) {
        Pair pair;
        boolean z2;
        long j;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        String enterMethod;
        ReplaceMusicModel replaceMusicModel;
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        C680160QfL c680160QfLLIZIZ = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f = c680160QfLLIZIZ;
        C680170QfM.LIZIZ(diContainer, InterfaceC715990Rw2.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 646));
        String originMusicId = null;
        function1.invoke(new C0RPZ(null));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 649));
        this.l = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f13434m = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        if (s0().getMusicModel().getSingleSongMusic() != null && s0().getMusicModel().getSingleSongMergedMusic() != null) {
            C2259771DQe c2259771DQe = MusicBuzModel.Companion;
            Music singleSongMusic = s0().getMusicModel().getSingleSongMusic();
            Intrinsics.checkNotNull(singleSongMusic);
            c2259771DQe.getClass();
            MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(singleSongMusic);
            Music singleSongMergedMusic = s0().getMusicModel().getSingleSongMergedMusic();
            Intrinsics.checkNotNull(singleSongMergedMusic);
            pair = new Pair(musicBuzModelLIZ, C2259771DQe.LIZ(singleSongMergedMusic));
        } else {
            pair = null;
        }
        boolean z3 = true;
        if (ABManager.getInstance().getBooleanValue(true, "ban_music_change_use_similar_music", 31744, false) && (replaceMusicModel = getCreationData().getPassThroughData().getReplaceMusicModel()) != null) {
            originMusicId = replaceMusicModel.getOriginMusicId();
        }
        InfiniMusicPreloadApi infiniMusicPreloadApi = (InfiniMusicPreloadApi) c680160QfLLIZIZ.getValue(this, z[4]);
        AbstractC720850S9g abstractC720850S9gVe1 = (infiniMusicPreloadApi == null || (abstractC720850S9gVe1 = infiniMusicPreloadApi.Ve1()) == null) ? C720890S9k.LIZIZ : abstractC720850S9gVe1;
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        if (editReportModel != null && (enterMethod = editReportModel.getEnterMethod()) != null && enterMethod.equals("ulike_sync_post")) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = false;
        this.n = new C0SGH(this, this, this, z3, z3, z3, z4, null, z4, 0 == true ? 1 : 0, abstractC720850S9gVe1, pair, originMusicId, z4, z4, z4, z2, z4, 59834136);
        this.o = new MutableLiveData<>();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 647));
        this.q = new ALambdaS848S0100000_17(this, 645);
        this.r = new ALambdaS848S0100000_17(this, 650);
        C723090SHw musicInfo = s0().getMusicInfo();
        if (musicInfo != null && (infiniMusicPlayInfo = musicInfo.LIZJ) != null) {
            j = infiniMusicPlayInfo.LIZ;
        } else {
            j = 0;
        }
        this.f13435t = j;
        this.u = "InfiniPublishMusicPanelComponent";
        this.v = new C694510R5y<>();
        this.w = new C694510R5y<>();
        this.x = new MutableLiveData<>();
        this.y = new C694510R5y();
    }

    @Override // X.C1DU3
    public final void LLII(MusicBuzModel musicBuzModel, int i, int i2, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        s0().getMusicModel().setMMusicShowRank(i + 1);
        EditMusicModel musicModel = s0().getMusicModel();
        if (!Intrinsics.areEqual(tabName, "recommend")) {
            i2 = -1;
        }
        musicModel.setMMusicRecType(i2);
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJIJJ(MusicBuzModel musicBuzModel, String categoryName, boolean z2, boolean z3, boolean z4) {
        Effect effectFI0;
        String effectId;
        AVMusic aVMusicLIZ;
        String lrcUrl;
        Effect effectFI02;
        String effectId2;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        String str = "";
        if (z2) {
            Effect effectFI03 = null;
            if (musicBuzModel != null && (aVMusicLIZ = C1DWL.LIZ(musicBuzModel)) != null && (lrcUrl = aVMusicLIZ.getLrcUrl()) != null && lrcUrl.length() != 0 && aVMusicLIZ != null && aVMusicLIZ.getMusicId() != null) {
                C0SH6 c0sh6D0 = D0();
                if (c0sh6D0 != null && (effectFI02 = c0sh6D0.FI0()) != null && (effectId2 = effectFI02.getEffectId()) != null) {
                    str = effectId2;
                }
                StickerMobParams stickerMobParams = new StickerMobParams("music", "lyric", -1, "", "", "", str, "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
                C0SH6 c0sh6D02 = D0();
                if (c0sh6D02 != null) {
                    C0SH6 c0sh6D03 = D0();
                    if (c0sh6D03 != null) {
                        effectFI03 = c0sh6D03.FI0();
                    }
                    c0sh6D02.d71(aVMusicLIZ, effectFI03, null, z4, stickerMobParams, new ALambdaS29S1110000_17(z3, this, categoryName, 2));
                    return;
                }
                return;
            }
            return;
        }
        if (z3) {
            C0SH6 c0sh6D04 = D0();
            if (c0sh6D04 != null && (effectFI0 = c0sh6D04.FI0()) != null && (effectId = effectFI0.getEffectId()) != null) {
                str = effectId;
            }
            CreativeMonitorExperiment.LJII("prop_delete", new ALambdaS38S2100000_17(categoryName, this, str, 9));
        }
        C0SH6 c0sh6D05 = D0();
        if (c0sh6D05 == null) {
            return;
        }
        c0sh6D05.is0();
    }
}
