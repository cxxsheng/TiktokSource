package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import X.C0SP5;
import X.C0SSD;
import X.C0ST4;
import X.C1G59;
import X.C718060RzN;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.LiveState2;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel.MixSlotTrackPanel;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class TrackPanelScene extends UIScene<C0SSD, C0SP5> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 411));

    public final TrackPanel LLJJIJIIJIL() {
        return (TrackPanel) this.a.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroyView();
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    public final void LLJJIJIL() {
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIJI;
            }
        }, null, new ALambdaS901S0100000_17(this, 320), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIJJLI;
            }
        }, null, new ALambdaS901S0100000_17(this, 331), 2, null);
        if (getUiStates().LIZ.LJJIII) {
            LiveState<V> liveState = getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SSD) obj).LIZIZ;
                }
            });
            LiveState<V> liveState2 = getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$6
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SSD) obj).LJIL;
                }
            });
            liveState.getClass();
            Intrinsics.checkNotNullParameter(liveState2, "liveState");
            LiveState2.LIZ(new LiveState2(liveState, liveState2), this, new ALambdaS954S0100000_17(this, 76));
        } else {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$8
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SSD) obj).LIZ;
                }
            }, null, new ALambdaS901S0100000_17(this, 333), 2, null);
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 310), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIILIIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 311), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIILJJIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 312), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIILL;
            }
        }, null, new ALambdaS901S0100000_17(this, 313), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIILLIIL;
            }
        }, null, new ALambdaS901S0100000_17(this, 314), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIIZILJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 315), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJIJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 316), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LIZLLL);
            }
        }, null, new ALambdaS901S0100000_17(this, 317), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJ);
            }
        }, null, new ALambdaS901S0100000_17(this, 318), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJFF);
            }
        }, null, new ALambdaS901S0100000_17(this, 319), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$30
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJII);
            }
        }, null, new ALambdaS901S0100000_17(this, 321), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$32
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJIIIIZZ);
            }
        }, null, new ALambdaS901S0100000_17(this, 322), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$34
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJIIIZ);
            }
        }, null, new ALambdaS901S0100000_17(this, 323), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$36
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0SSD) obj).LJIIJ);
            }
        }, null, new ALambdaS901S0100000_17(this, 324), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$38
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJIIJJI);
            }
        }, null, new ALambdaS901S0100000_17(this, 325), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$40
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJJI);
            }
        }, null, new ALambdaS901S0100000_17(this, 326), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$42
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJJIFFI);
            }
        }, null, new ALambdaS901S0100000_17(this, 327), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$44
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJJII);
            }
        }, null, new ALambdaS901S0100000_17(this, 328), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$46
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0SSD) obj).LJI);
            }
        }, null, new ALambdaS901S0100000_17(this, 329), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$48
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 330), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene$initObservers$50
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SSD) obj).LJJIIJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 332), 2, null);
        LLJJIJIIJIL().setOnMuteClick(new ALambdaS848S0100000_17(this, 410));
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        MixSlotTrackPanel mixSlotTrackPanel;
        MixSlotTrackPanel mixSlotTrackPanel2;
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onActivityCreated(bundle);
        TrackPanel trackPanelLLJJIJIIJIL = LLJJIJIIJIL();
        trackPanelLLJJIJIIJIL.setOnClickNullAudioTrack(getUiActions().LIZIZ);
        trackPanelLLJJIJIIJIL.setOnAudioSlotDragBegin(getUiActions().LIZJ);
        trackPanelLLJJIJIIJIL.setOnAudioSlotDragEnd(getUiActions().LIZLLL);
        trackPanelLLJJIJIIJIL.setOnAudioCollectionTrackClick(getUiActions().LJIIJJI);
        trackPanelLLJJIJIIJIL.setOnFingerScrollStopAccessibility(getUiActions().LJ);
        ((TrackGroup) trackPanelLLJJIJIIJIL.LJI(R.id.zb__res_0x7f0aa571)).getClipHelper().LJJIJIIJIL = getUiStates().LIZ.LJJIII;
        boolean z = trackPanelLLJJIJIIJIL instanceof MixSlotTrackPanel;
        if (z && (mixSlotTrackPanel2 = (MixSlotTrackPanel) trackPanelLLJJIJIIJIL) != null) {
            mixSlotTrackPanel2.setOnLegacyLogicCallListener(getUiActions().LJFF);
        }
        trackPanelLLJJIJIIJIL.setMobService(new ALambdaS954S0100000_17(this, 75));
        if (z && (mixSlotTrackPanel = (MixSlotTrackPanel) trackPanelLLJJIJIIJIL) != null) {
            mixSlotTrackPanel.setMainTrackClipCallbackClipCallback(new C0ST4() { // from class: X.0SP6
                @Override // X.C0ST4
                public final void LIZIZ(NLETrackSlot segment) {
                    Intrinsics.checkNotNullParameter(segment, "segment");
                    Function2<String, Boolean, Unit> function2 = this.LIZ.getUiActions().LJIIIZ;
                    String uuid = segment.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    function2.invoke(uuid, Boolean.TRUE);
                }

                @Override // X.C0ST4
                public final void LIZ(NLETrackSlot segment, int i2) {
                    Intrinsics.checkNotNullParameter(segment, "segment");
                    Function2<String, Boolean, Unit> function2 = this.LIZ.getUiActions().LJII;
                    String uuid = segment.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    function2.invoke(uuid, Boolean.TRUE);
                }

                @Override // X.C0ST4
                public final void LIZJ(NLETrackSlot segment, int i2, int i3, int i4, int i5, float f) {
                    Intrinsics.checkNotNullParameter(segment, "segment");
                    Function5<String, Boolean, Integer, Integer, Integer, Unit> function5 = this.LIZ.getUiActions().LJIIIIZZ;
                    String uuid = segment.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    function5.invoke(uuid, Boolean.TRUE, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i2));
                }
            });
        }
        LLJJIJIIJIL().setScrollStateListener(getUiActions().LJIIJ);
        getUiActions().LIZ.invoke(LLJJIJIIJIL());
        if (getUiStates().LIZ.LJJIII) {
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.TrackPanelScene.onActivityCreated.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0SSD) obj).LJIJJ;
                }
            }, null, new ALambdaS901S0100000_17(this, 334), 2, null);
        } else {
            LLJJIJIL();
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C718060RzN tag = C718060RzN.LIZIZ;
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Function1<Integer, ViewGroup> function1 = getUiActions().LJIIL;
        boolean z = getUiStates().LIZ.LJJIII;
        int i3 = R.layout.__res_0x7f0d1ed5;
        if (z) {
            i = R.layout.__res_0x7f0d1ed5;
        } else {
            i = R.layout.__res_0x7f0d1edb;
        }
        ViewGroup viewGroupInvoke = function1.invoke(Integer.valueOf(i));
        if (viewGroupInvoke == null) {
            if (!getUiStates().LIZ.LJJIII) {
                i3 = R.layout.__res_0x7f0d1edb;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i3, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return viewGroupInvoke;
    }
}
