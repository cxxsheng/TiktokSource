package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C0R66;
import X.C0S9V;
import X.C0SG6;
import X.C0SGH;
import X.C0SGL;
import X.C0SHE;
import X.C1DU6;
import X.C699970RQy;
import X.C723090SHw;
import X.C731250SfY;
import X.InterfaceC720800S9b;
import X.InterfaceC720970S9s;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.choosemusic.MusicViewCreateServiceImpl;
import com.ss.android.ugc.aweme.frescomonitor.AmeCameraEnableAccWebImageSwitch;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.VerticalMusicPanelNewStructureView;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class InfiniMusicPanelScene extends UIScene<C0SGL, C0SG6> {
    public static final /* synthetic */ int f = 0;
    public InterfaceC720800S9b a;
    public View b;
    public final Lazy<InterfaceC720970S9s> c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 642));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(508));
    public boolean e;

    public final InterfaceC720970S9s LLJJIJIIJIL() {
        return this.c.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        InterfaceC720800S9b interfaceC720800S9b = this.a;
        if (interfaceC720800S9b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b = null;
        }
        interfaceC720800S9b.onDestroy();
    }

    public final boolean LLJJIJIL() {
        Function0<AVMusic> function0;
        Function0<Boolean> function02;
        if (getUiStates().getState().LJIIIIZZ != null || (((function0 = getUiActions().LJIIJJI) != null && function0.invoke() != null) || ((function02 = getUiActions().LJIIL) != null && function02.invoke().booleanValue()))) {
            return true;
        }
        return false;
    }

    public final boolean LLJJJ() {
        AVMusic aVMusic;
        JediIntEvent jediIntEvent = getUiStates().getState().LJFF;
        C723090SHw c723090SHw = getUiStates().getState().LJIIIIZZ;
        if (!getUiStates().getState().LJJIJLIJ) {
            if (c723090SHw != null) {
                aVMusic = c723090SHw.LIZ;
            } else {
                aVMusic = null;
            }
            if (C0S9V.LIZJ(jediIntEvent.peekContent().intValue(), aVMusic)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LLJJJIL() {
        C723090SHw c723090SHw;
        AVMusic aVMusic;
        if (!getUiStates().getState().LJJIJLIJ || (c723090SHw = getUiStates().getState().LJIIIIZZ) == null || (aVMusic = c723090SHw.LIZ) == null || aVMusic.duration <= 60000) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        InterfaceC720800S9b interfaceC720800S9b = this.a;
        InterfaceC720800S9b interfaceC720800S9b2 = null;
        if (interfaceC720800S9b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b = null;
        }
        if (interfaceC720800S9b.LJJIL() == 3) {
            InterfaceC720800S9b interfaceC720800S9b3 = this.a;
            if (interfaceC720800S9b3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            } else {
                interfaceC720800S9b2 = interfaceC720800S9b3;
            }
            interfaceC720800S9b2.LJJIII();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.zm5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.b = viewRequireViewById;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        boolean z;
        String str;
        String musicId;
        AVMusic aVMusic;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc7, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC720800S9b interfaceC720800S9b = null;
        C731250SfY uploadFrameResult = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().getUploadFrameResult(new C0SHE(null, null, null, null, 255));
        C0SGH c0sgh = getUiStates().getState().LIZIZ;
        VerticalMusicPanelNewStructureView verticalMusicPanelNewStructureViewLIZIZ = MusicViewCreateServiceImpl.LIZJ().LIZIZ(getUiStates().getState().LJJII, getUiStates().getState().LJJIII, getUiStates().getState().LJJIIJZLJL, getUiStates().getState().LJJIIZ);
        verticalMusicPanelNewStructureViewLIZIZ.M = c0sgh.LJ;
        verticalMusicPanelNewStructureViewLIZIZ.N = c0sgh.LIZLLL;
        verticalMusicPanelNewStructureViewLIZIZ.f11387O = c0sgh.LJI;
        verticalMusicPanelNewStructureViewLIZIZ.P = c0sgh.LJII;
        verticalMusicPanelNewStructureViewLIZIZ.p1 = c0sgh.LJIL;
        verticalMusicPanelNewStructureViewLIZIZ.Q = c0sgh.LJIIIZ;
        if (AmeCameraEnableAccWebImageSwitch.LIZ()) {
            verticalMusicPanelNewStructureViewLIZIZ.y1 = AFLambdaS315S0000000_17.get$arr$(300);
        }
        verticalMusicPanelNewStructureViewLIZIZ.LJ(c0sgh.LJIJJLI);
        verticalMusicPanelNewStructureViewLIZIZ.LJJIIZ(getUiStates().getState().LJIL);
        verticalMusicPanelNewStructureViewLIZIZ.g2 = c0sgh.LJIILIIL;
        verticalMusicPanelNewStructureViewLIZIZ.V = c0sgh.LJIILJJIL;
        verticalMusicPanelNewStructureViewLIZIZ.W = true;
        if (MusicSupportStreamDownload.LIZ() && TTNetInit.getEffectiveConnectionType() >= C699970RQy.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        verticalMusicPanelNewStructureViewLIZIZ.f11388X = z;
        verticalMusicPanelNewStructureViewLIZIZ.b2 = c0sgh.LJIJJ;
        verticalMusicPanelNewStructureViewLIZIZ.u2 = c0sgh.LJJ;
        verticalMusicPanelNewStructureViewLIZIZ.v2 = c0sgh.LJJI;
        verticalMusicPanelNewStructureViewLIZIZ.x2 = c0sgh.LJJIFFI;
        verticalMusicPanelNewStructureViewLIZIZ.LJJJJZI(getUiStates().getState().LJ.LIZ);
        verticalMusicPanelNewStructureViewLIZIZ.f11389Y = true;
        verticalMusicPanelNewStructureViewLIZIZ.L1 = true;
        verticalMusicPanelNewStructureViewLIZIZ.x1 = getUiStates().getState().LJJIIZI;
        if (uploadFrameResult != null) {
            str = uploadFrameResult.LIZ;
        } else {
            str = null;
        }
        verticalMusicPanelNewStructureViewLIZIZ.C1 = str;
        Boolean bool = c0sgh.LJIIJJI;
        if (bool != null) {
            bool.booleanValue();
        }
        Pair<MusicBuzModel, MusicBuzModel> pair = c0sgh.LJIIZILJ;
        MusicBuzModel musicBuzModel = c0sgh.LJIILL;
        if (musicBuzModel != null) {
            String strValueOf = String.valueOf(musicBuzModel.getMusic().getId());
            C723090SHw c723090SHw = getUiStates().getState().LJIIIIZZ;
            if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
                musicId = aVMusic.getMusicId();
            } else {
                musicId = null;
            }
            if (Intrinsics.areEqual(strValueOf, musicId)) {
                verticalMusicPanelNewStructureViewLIZIZ.LJJIIZI(musicBuzModel);
            }
            if (c0sgh.LJIIZILJ == null) {
                verticalMusicPanelNewStructureViewLIZIZ.LJIJ(CollectionsKt__CollectionsKt.mutableListOf(musicBuzModel));
            }
        }
        String str2 = c0sgh.LJIJ;
        if (str2 != null) {
            verticalMusicPanelNewStructureViewLIZIZ.Z = str2;
        }
        verticalMusicPanelNewStructureViewLIZIZ.V1 = c0sgh.LJIJI;
        verticalMusicPanelNewStructureViewLIZIZ.LJIL(getUiStates().getState().LIZIZ.LJIILLIIL.LIZ);
        this.a = verticalMusicPanelNewStructureViewLIZIZ;
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e0__res_0x7f0a24b0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        verticalMusicPanelNewStructureViewLIZIZ.LJIIJ((AppCompatActivity) activity, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C0R66.LJIIIZ(this, (ComponentActivity) activity2), null, getUiActions().LJ.invoke());
        InterfaceC720800S9b interfaceC720800S9b2 = this.a;
        if (interfaceC720800S9b2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b2 = null;
        }
        interfaceC720800S9b2.LJIJJ(new ALambdaS1004S0100000_17(this, 5));
        InterfaceC720800S9b interfaceC720800S9b3 = this.a;
        if (interfaceC720800S9b3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b3 = null;
        }
        interfaceC720800S9b3.LJJIIJZLJL(new ALambdaS848S0100000_17(this, 643));
        InterfaceC720800S9b interfaceC720800S9b4 = this.a;
        if (interfaceC720800S9b4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b4 = null;
        }
        Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
        interfaceC720800S9b4.LJIJI(MusicRecommendControl.LIZ(0, getUiStates().getState().LIZJ));
        InterfaceC720800S9b interfaceC720800S9b5 = this.a;
        if (interfaceC720800S9b5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b5 = null;
        }
        interfaceC720800S9b5.LJJIZ(new C1DU6() { // from class: X.0SGG
            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZIZ() {
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZJ() {
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZLLL(float f2, int i) {
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LJ(float f2, int i) {
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void onShowEnd() {
            }

            @Override // com.ss.android.ugc.aweme.music.ui.ITransition
            public final void LIZ() {
                if (this.LIZ.getUiStates().getState().LIZ - 1 == 0) {
                    this.LIZ.getUiActions().LIZ.invoke(1);
                }
            }
        });
        InterfaceC720800S9b interfaceC720800S9b6 = this.a;
        if (interfaceC720800S9b6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b6 = null;
        }
        interfaceC720800S9b6.LJJIJ(getUiStates().getState().LIZIZ.LIZJ);
        InterfaceC720800S9b interfaceC720800S9b7 = this.a;
        if (interfaceC720800S9b7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
            interfaceC720800S9b7 = null;
        }
        interfaceC720800S9b7.LJII(new ALambdaS848S0100000_17(this, 644));
        InterfaceC720800S9b interfaceC720800S9b8 = this.a;
        if (interfaceC720800S9b8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicChooseView");
        } else {
            interfaceC720800S9b = interfaceC720800S9b8;
        }
        interfaceC720800S9b.LJIIIZ(getUiStates().getState().LJJIJ);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJIILIIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 595), 2, null);
        if (VolumeAdjustmentOpt.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SGL) obj).LJIILJJIL;
                }
            }, null, new ALambdaS901S0100000_17(this, 606), 2, null);
        }
        if (EnableEditKitAudio.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SGL) obj).LJJIJL;
                }
            }, null, new ALambdaS901S0100000_17(this, 609), 2, null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0SGL) obj).LIZ);
            }
        }, null, new ALambdaS901S0100000_17(this, 610), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJIILL;
            }
        }, null, new ALambdaS901S0100000_17(this, 585), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJIILLIIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 586), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SGL) obj).LJIIIZ);
            }
        }, null, new ALambdaS901S0100000_17(this, 587), 2, null);
        if (EnableEditKitAudio.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$15
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Float.valueOf(((C0SGL) obj).LIZLLL);
                }
            }, null, new ALambdaS901S0100000_17(this, 588), 2, null);
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$17
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SGL) obj).LJ;
                }
            }, null, new ALambdaS901S0100000_17(this, 589), 2, null);
        } else {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$19
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Float.valueOf(((C0SGL) obj).LIZLLL);
                }
            }, null, new ALambdaS901S0100000_17(this, 590), 2, null);
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$21
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SGL) obj).LJ;
                }
            }, null, new ALambdaS901S0100000_17(this, 591), 2, null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJFF;
            }
        }, null, new ALambdaS901S0100000_17(this, 592), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0SGL) obj).LJIL);
            }
        }, null, new ALambdaS901S0100000_17(this, 593), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 594), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 596), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$31
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SGL) obj).LJJIJIL);
            }
        }, null, new ALambdaS901S0100000_17(this, 597), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$33
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJJIIJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 598), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$35
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJIIJJI;
            }
        }, null, new ALambdaS901S0100000_17(this, 599), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$37
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SGL) obj).LJIJI);
            }
        }, null, new ALambdaS901S0100000_17(this, 600), 2, null);
        if (EnableEditKitAudio.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$39
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C0SGL) obj).LJJIJIIJI);
                }
            }, null, new ALambdaS901S0100000_17(this, 601), 2, null);
        } else {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$41
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C0SGL) obj).LJIIZILJ);
                }
            }, null, new ALambdaS901S0100000_17(this, 602), 2, null);
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$43
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SGL) obj).LJIJ;
                }
            }, null, new ALambdaS901S0100000_17(this, 603), 2, null);
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$45
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C0SGL) obj).LJI);
                }
            }, null, new ALambdaS901S0100000_17(this, 604), 2, null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$47
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SGL) obj).LJJ);
            }
        }, null, new ALambdaS901S0100000_17(this, 605), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$49
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJJI;
            }
        }, null, new ALambdaS901S0100000_17(this, 607), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerPanelViewObserver$51
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SGL) obj).LJJIFFI);
            }
        }, null, new ALambdaS901S0100000_17(this, 608), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerCutViewObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 581), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerCutViewObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C0SGL) obj).LJIIJ);
            }
        }, null, new ALambdaS901S0100000_17(this, 582), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerCutViewObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SGL) obj).LJFF;
            }
        }, null, new ALambdaS901S0100000_17(this, 583), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerCutViewObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SGL) obj).LJIIL);
            }
        }, null, new ALambdaS901S0100000_17(this, 584), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelScene$registerCutViewObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SGL) obj).LJIJJLI);
            }
        }, null, new ALambdaS901S0100000_17(this, 580), 2, null);
        return viewGroup;
    }
}
