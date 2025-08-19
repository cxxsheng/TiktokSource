package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.AbstractC2274651Dts;
import X.C0SH7;
import X.C1G59;
import X.C513140Jxd;
import X.C680150QfK;
import X.C680170QfM;
import X.C724850SOq;
import X.C768950TzG;
import X.C768960TzH;
import X.C769070TzS;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC732090Sgu;
import X.InterfaceC756950Tfu;
import X.InterfaceC768890TzA;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class UnifyAdjustRangeUIComponent extends UIStateComponent<InterfaceC768890TzA, C768960TzH, C768950TzG> implements InterfaceC768890TzA, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public double h;
    public final MutableLiveData<Pair<Long, Long>> i;
    public final C680150QfK j;
    public InterfaceC732090Sgu k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13579m;
    public int n;
    public final Lazy o;
    public final Function0<C768960TzH> p;
    public final Function0<C768950TzG> q;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C768960TzH> getDefaultStates() {
        return this.p;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C768950TzG> getSceneActions() {
        return this.q;
    }

    @Override // X.InterfaceC768890TzA
    public final MutableLiveData yM0() {
        return this.i;
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, r[0]);
    }

    public final Scene u0() {
        return (Scene) this.o.getValue();
    }

    public final UnifyEditorApi x0() {
        return (UnifyEditorApi) this.e.getValue(this, r[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().L40().observe(this, new C513140Jxd(new ALambdaS902S0100000_18(this, 818)));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyAdjustRangeUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyAdjustRangeUIComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyAdjustRangeUIComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyAdjustRangeUIComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyAdjustRangeUIComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyAdjustRangeUIComponent.class, "videoFrameCache", "getVideoFrameCache()Lcom/ss/ugc/android/editor/track/frame/VideoFrameCache;", 0);
        Reflection.property1(propertyReference1Impl6);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC768890TzA
    public final void hide() {
        if (!this.a.isShowing(u0())) {
            return;
        }
        if (this.a.isShowing(u0())) {
            this.a.hide(u0(), R.anim.bottom_out);
        }
        if (this.h != 0.0d) {
            C0SH7 c0sh7 = (C0SH7) this.f.getValue(this, r[2]);
            VEVolumeChangeOp vEVolumeChangeOpOfMusic = VEVolumeChangeOp.ofMusic((float) this.h);
            Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic, "ofMusic(...)");
            c0sh7.eV0(vEVolumeChangeOpOfMusic);
        }
        x0().tq(UnifyEditorApi.UIVisibilityEventScene.TRIM_RANGE_ADJUSTING, true, 240L);
        t0().r5().getEditor().LJIJJ.invoke().LJ().LJJLIIIJ();
        this.k = null;
    }

    public final void s0(long j) {
        InterfaceC732090Sgu interfaceC732090Sgu = this.k;
        if (interfaceC732090Sgu != null) {
            ClipTrimDecoration clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ();
            C769070TzS c769070TzS = C769070TzS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnifyAdjustRangeUIComponent confirm: newStart ");
            sb.append(j);
            C1G59.LIZJ(c769070TzS, StringBuilderCache.release(sb));
            interfaceC732090Sgu.LJIIJJI(clipTrimDecorationLJJIJ.getSpeedInTrack(), j, j + clipTrimDecorationLJJIJ.getTrimDuration(), clipTrimDecorationLJJIJ.getStartTimeInTrack(), clipTrimDecorationLJJIJ.getEndTimeInTrack(), "UnifyAdjustAdjustPlaytime");
            t0().r5().getEditor().LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipTrimDecoration.class));
            t0().r5().getEditor().LIZLLL().LJJZZI();
        }
    }

    @Override // X.InterfaceC768890TzA
    public final void yt0(NLETrackSlot nLETrackSlot) throws Resources.NotFoundException {
        ClipTrimDecoration clipTrimDecorationLJJIJ;
        ClipTrimDecoration clipTrimDecorationLJJIJ2;
        if (nLETrackSlot == null || this.a.isShowing(u0())) {
            return;
        }
        if (this.a.isAdded(u0())) {
            this.a.show(u0(), R.anim.bottom_in);
        } else {
            this.a.add(this.b, u0(), u0().getClass().getName(), R.anim.bottom_in);
        }
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = r;
        this.h = ((InterfaceC756950Tfu) c680150QfK.getValue(this, kPropertyArr[4])).getData().getAudioData().getMusicModel().getMusicVolume();
        C0SH7 c0sh7 = (C0SH7) this.f.getValue(this, kPropertyArr[2]);
        VEVolumeChangeOp vEVolumeChangeOpOfMusic = VEVolumeChangeOp.ofMusic(0.0f);
        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfMusic, "ofMusic(...)");
        c0sh7.eV0(vEVolumeChangeOpOfMusic);
        x0().tq(UnifyEditorApi.UIVisibilityEventScene.TRIM_RANGE_ADJUSTING, false, 240L);
        t0().r5().getEditor();
        this.l = C724850SOq.LIZ(t0().fc1());
        t0().r5().getEditor().LJIJJ.invoke().LJ().LJLILLLLZI(nLETrackSlot.getUUID());
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = t0().r5().getEditor().LJIIJ();
        String uuid = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIJ(uuid);
        this.k = interfaceC732090SguLJJLIIJ;
        if (interfaceC732090SguLJJLIIJ != null && (clipTrimDecorationLJJIJ2 = interfaceC732090SguLJJLIIJ.LJJIJ()) != null) {
            this.f13579m = (int) clipTrimDecorationLJJIJ2.getResourceStartTime();
            this.n = (int) clipTrimDecorationLJJIJ2.getStartTimeInTrack();
        }
        Pair pair = TuplesKt.to(nLETrackSlot, Integer.valueOf(this.f13579m));
        C769070TzS c769070TzS = C769070TzS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyAdjustRangeUIComponent show: resourceStartTime:");
        sb.append(this.f13579m);
        sb.append(" startTimeInTrack ");
        sb.append(this.n);
        C1G59.LIZJ(c769070TzS, StringBuilderCache.release(sb));
        setState(new ALambdaS491S0200000_18(pair, (Pair<? extends NLETrackSlot, Integer>) this, (UnifyAdjustRangeUIComponent) 256));
        InterfaceC732090Sgu interfaceC732090Sgu = this.k;
        if (interfaceC732090Sgu != null && (clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ()) != null) {
            this.i.setValue(TuplesKt.to(Long.valueOf(C724850SOq.LIZ(t0().fc1()) - clipTrimDecorationLJJIJ.getStartTimeInTrack()), Long.valueOf(clipTrimDecorationLJJIJ.getTrimDuration())));
        }
    }

    public UnifyAdjustRangeUIComponent(ObjectContainer diContainer, UnifyEditorPanelRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id._3sr_res_0x7f0ac152;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.f = C680170QfM.LIZ(diContainer, C0SH7.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.i = new MutableLiveData<>();
        this.j = C680170QfM.LIZ(diContainer, VideoFrameCache.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 824));
        this.p = new ALambdaS849S0100000_18(this, 823);
        this.q = new ALambdaS849S0100000_18(this, 825);
    }
}
