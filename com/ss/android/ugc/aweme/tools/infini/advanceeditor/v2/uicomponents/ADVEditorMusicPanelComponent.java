package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C0K3L;
import X.C0SG6;
import X.C0SGH;
import X.C0SGL;
import X.C0SI7;
import X.C0SIW;
import X.C0SPE;
import X.C0SPH;
import X.C1748690vUu;
import X.C1AOH;
import X.C1DU3;
import X.C1DWL;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C701580RXd;
import X.C710490RnA;
import X.C712020Rpd;
import X.C720890S9k;
import X.C721170SAm;
import X.C721520SBv;
import X.C722920SHf;
import X.C723090SHw;
import X.InterfaceC1882870yzK;
import X.InterfaceC2260621DTl;
import X.InterfaceC2260691DTs;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC724950SPa;
import X.InterfaceC725620SRp;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorMusicPanelComponent extends UISlotComponent<C0SI7, InfiniMusicPanelScene, C0SGL, C0SG6> implements InterfaceC680210QfQ, C0SI7, InterfaceC2260621DTl, InterfaceC2260691DTs, C1DU3, InterfaceC1882870yzK {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13157t;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13158m;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> n;
    public final Lazy o;
    public final C0SGH p;
    public final String q;
    public final Function0<C0SGL> r;
    public final Function0<C0SG6> s;

    @Override // X.InterfaceC2260621DTl
    public final void LJIJJ(MusicBuzModel musicBuzModel, String categoryName, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
    }

    @Override // X.InterfaceC2260691DTs
    public final void LJJIIJZLJL(float f, boolean z) {
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJJIZ() {
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJJJ(MusicBuzModel musicBuzModel) {
    }

    @Override // X.InterfaceC2260691DTs
    public final void LJJJJIZL() {
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJLILLLLZI() {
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

    @Override // X.InterfaceC2260621DTl
    public final void LLLLZIL(boolean z) {
    }

    @Override // X.InterfaceC2260621DTl
    public final boolean Ti() {
        return false;
    }

    @Override // X.InterfaceC2260691DTs
    public final void f(float f, boolean z) {
    }

    @Override // X.InterfaceC2260621DTl
    public final void g0(boolean z) {
    }

    @Override // X.InterfaceC2260621DTl
    public final void j() {
    }

    @Override // X.InterfaceC2260691DTs
    public final void q(float f) {
    }

    @Override // X.InterfaceC2260691DTs
    public final void v(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SGL> getDefaultStates() {
        return this.r;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SG6> getSceneActions() {
        return this.s;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, f13157t[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        z0().LIZIZ().LJII();
    }

    public final InterfaceC429780GmT t0() {
        return (InterfaceC429780GmT) this.f.getValue(this, f13157t[4]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, f13157t[3]);
    }

    public final InterfaceC756950Tfu x0() {
        return (InterfaceC756950Tfu) this.c.getValue(this, f13157t[1]);
    }

    public final LifecycleAwareMusicPlayer z0() {
        return (LifecycleAwareMusicPlayer) this.k.getValue();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        u0().Yh().observe(this, new C0K3L(new ALambdaS901S0100000_17(this, 367)));
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        setState(AFLambdaS373S0000000_17.get$arr$(119));
        t0().ii1().LIZJ((InterfaceC429660GmH) this.o.getValue());
        super.hide();
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        C721170SAm c721170SAmAT0;
        Fragment fragment;
        super.show();
        C680150QfK c680150QfK = this.h;
        KProperty<?>[] kPropertyArr = f13157t;
        ((ADVEditorNavigationBarAPI) c680150QfK.getValue(this, kPropertyArr[7])).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.MUSIC_PANEL, false);
        setState(AFLambdaS373S0000000_17.get$arr$(122));
        t0().zo0().LIZIZ((ADVEditorMusicPanelComponent$onKeyDownListener$2$1) this.f13158m.getValue());
        t0().ii1().LIZIZ((InterfaceC429660GmH) this.o.getValue());
        InterfaceC724950SPa interfaceC724950SPa = (InterfaceC724950SPa) this.j.getValue(this, kPropertyArr[9]);
        if (interfaceC724950SPa != null && (c721170SAmAT0 = interfaceC724950SPa.aT0()) != null && (fragment = c721170SAmAT0.LIZJ) != null && fragment.isAdded()) {
            c721170SAmAT0.LIZIZ.getClass();
            C0SIW.LIZ(fragment);
            c721170SAmAT0.LIZJ = null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "trackPanelApi", "getTrackPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "advNavigationBar", "getAdvNavigationBar()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorNavigationBarAPI;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorMusicPanelComponent.class, "bottomBarComponentV2", "getBottomBarComponentV2()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorBottomBarAPIV2;", 0);
        Reflection.property1(propertyReference1Impl10);
        f13157t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    public final boolean s0() {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLEEditorContext nLEEditorContextF40 = ((ADVEditorLegacyApi) this.d.getValue(this, f13157t[2])).f40();
        List<NLETrack> listLIZ = C710490RnA.LIZ(C722920SHf.LJIIJ(nLEEditorContextF40));
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            NLETrack nLETrack = (NLETrack) next;
            if (Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "BGM") || Intrinsics.areEqual(C712020Rpd.LIZIZ(nLETrack), "EDITOR_MUSIC")) {
                arrayList.add(next);
            }
        }
        if (!this.l) {
            if (!C1748690vUu.LIZIZ(arrayList) && C722920SHf.LJIIIIZZ(nLEEditorContextF40) <= 0) {
                return true;
            }
            return false;
        }
        NLETrack selectedTrack = nLEEditorContextF40.getSelectedTrack();
        if (selectedTrack != null && C721520SBv.LJIILIIL(selectedTrack)) {
            return false;
        }
        NLETrack selectedTrack2 = nLEEditorContextF40.getSelectedTrack();
        if (selectedTrack2 != null && (arrayListLJJLIIIJLLLLLLLZ = selectedTrack2.LJJLIIIJLLLLLLLZ()) != null && arrayListLJJLIIIJLLLLLLLZ.size() > 1) {
            return false;
        }
        NLETrack selectedTrack3 = nLEEditorContextF40.getSelectedTrack();
        if (selectedTrack3 == null || selectedTrack3.LJ() <= 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0SI7
    public final void Dp(MusicBuzModel musicBuzModel) {
        String mid;
        Music music;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showWithMusic musicId=");
        if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        sb.append(mid);
        StringBuilderCache.release(sb);
        this.l = true;
        show();
        setState(new ALambdaS901S0100000_17(musicBuzModel, 368));
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJIILIIL(MusicEditMobParams musicEditMobParams) {
        String str;
        String id;
        String type;
        String extra;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        Intrinsics.checkNotNullParameter(musicEditMobParams, "musicEditMobParams");
        int i = 0;
        AVChallenge aVChallenge = (AVChallenge) CollectionsKt___CollectionsKt.getOrNull(getCreationData().getEditChallengeModel().getChallengeList(), 0);
        String strInvoke = null;
        if (aVChallenge != null) {
            str = aVChallenge.cid;
        } else {
            str = null;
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
        if (!TextUtils.isEmpty(x0().getData().getAudioData().getMusicModel().getFirstStickerMusicIds())) {
            bundle.putString("first_sticker_music_ids", x0().getData().getAudioData().getMusicModel().getFirstStickerMusicIds());
        }
        boolean zG0 = CreationReviewerExtKt.G0(getCreationData());
        boolean zG02 = CreationReviewerExtKt.G0(getCreationData());
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activityLJ;
        AVChooseMusicRequest aVChooseMusicRequest = new AVChooseMusicRequest();
        String string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f11113d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVChooseMusicRequest.LJLJJLL(string);
        aVChooseMusicRequest.LJJJJLI(C2274291DtI.LJ(this).getString(R.string.__res_0x7f11079a));
        aVChooseMusicRequest.LJLIIIL(null);
        aVChooseMusicRequest.LJJLIIIJLLLLLLLZ(0);
        aVChooseMusicRequest.LJJLJLI(getCreationData().getEditContextModel().isPhotoMvMode());
        aVChooseMusicRequest.LJJJJJL(true);
        aVChooseMusicRequest.LJJJJJ(bundle);
        aVChooseMusicRequest.LJLJL(60000);
        aVChooseMusicRequest.LJJJLL(60000);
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
        aVChooseMusicRequest.LJJLIIIJLJLI(MobUtilsKt.LJJJJZ(getCreationData()));
        aVChooseMusicRequest.LJJZ();
        aVChooseMusicRequest.LJJJLZIJ(String.valueOf(getCreationData().getEditReportModel().getDraftId()));
        aVChooseMusicRequest.LJJLIIIJJI();
        if (C2268221DjV.LIZ().getCommerceService().shouldUseCommerceMusic()) {
            aVChooseMusicRequest.LJJJJLL();
        }
        C723090SHw musicInfo = x0().getMusicInfo();
        if (musicInfo != null && (infiniMusicPlayInfo = musicInfo.LIZJ) != null) {
            i = (int) infiniMusicPlayInfo.LIZ;
        }
        aVChooseMusicRequest.LJLIIL(i);
        aVChooseMusicRequest.LJJJJ(x0().getData().getAudioData().getMusicModel().getUseWholeMusic());
        aVChooseMusicRequest.LJJLIIIJ(CreationReviewerExtKt.F0(getCreationData()));
        aVChooseMusicRequest.LJJLIIIJILLIZJL();
        aVChooseMusicRequest.LJLI();
        aVChooseMusicRequest.LJLJJI(zG02);
        aVChooseMusicRequest.LJJLIIIIJ(60000);
        aVChooseMusicRequest.LJLJLJ(getCreationData().getEditorData().getRecommendFrameZipUri());
        c1aohLJLJLLL.LJJIFFI(fragmentActivity, aVChooseMusicRequest, new ALambdaS901S0100000_17(this, 365), new ALambdaS848S0100000_17(this, 428));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080 A[PHI: r3
      0x0080: PHI (r3v6 java.lang.String) = (r3v0 java.lang.String), (r3v7 java.lang.String) binds: [B:25:0x007e, B:23:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[PHI: r3
      0x0086: PHI (r3v5 java.lang.String) = (r3v0 java.lang.String), (r3v6 java.lang.String) binds: [B:25:0x007e, B:27:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[PHI: r2 r3
      0x0089: PHI (r2v0 java.lang.String) = (r2v28 java.lang.String), (r2v29 java.lang.String) binds: [B:29:0x0087, B:27:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r3v1 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String) binds: [B:29:0x0087, B:27:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2260621DTl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r38) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorMusicPanelComponent.LJJIL(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ADVEditorMusicPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        boolean z;
        String enterMethod;
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        C680170QfM.LIZ(diContainer, C0SPH.class);
        this.g = C680170QfM.LIZ(diContainer, C0SPE.class);
        this.h = C680170QfM.LIZ(diContainer, ADVEditorNavigationBarAPI.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC724950SPa.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 426));
        this.f13158m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 429));
        this.n = new MutableLiveData<>();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 427));
        C720890S9k c720890S9k = C720890S9k.LIZIZ;
        EditReportModel editReportModel = getCreationData().getEditReportModel();
        if (editReportModel != null && (enterMethod = editReportModel.getEnterMethod()) != null && enterMethod.equals("ulike_sync_post")) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = false;
        boolean z3 = true;
        this.p = new C0SGH(this, this, this, z2, z3, z3, z3, 0, z3, Boolean.FALSE, c720890S9k, null, null == true ? 1 : 0, z2, z2, z2, z, z3, 45056);
        this.q = "ADVEditorMusicPanelComponent";
        this.r = new ALambdaS848S0100000_17(this, 425);
        this.s = new ALambdaS848S0100000_17(this, 430);
    }

    @Override // X.InterfaceC2260621DTl
    public final void LJIIL(int i, MusicBuzModel musicBuzModel, String str) {
        if (musicBuzModel == null) {
            if (z0().LIZJ()) {
                z0().LIZLLL();
                z0().LJII();
                return;
            }
            return;
        }
        setState(new ALambdaS490S0200000_17(this, C1DWL.LIZ(musicBuzModel), 125));
    }

    @Override // X.C1DU3
    public final void LLII(MusicBuzModel musicBuzModel, int i, int i2, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (z0().LIZJ()) {
            z0().LIZLLL();
            z0().LJII();
        }
        z0().LJ(musicBuzModel, 0, musicBuzModel.getDuration(), true);
    }
}
