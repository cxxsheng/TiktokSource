package com.ss.android.ugc.aweme.davinci.mob;

import X.C0SN8;
import X.C711600Rox;
import X.C712140Rpp;
import X.C713050RrI;
import X.C722920SHf;
import X.InterfaceC744940T3x;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS20S1201000_17;
import kotlin.jvm.internal.ALambdaS22S0000100_17;
import kotlin.jvm.internal.ALambdaS45S0210000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AdvancedMobEventService implements C0SN8 {
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public final NLEEditorContext LJIILJJIL() {
        return (NLEEditorContext) this.LIZJ.getValue();
    }

    public final InterfaceC744940T3x LJIILL() {
        return (InterfaceC744940T3x) this.LIZIZ.getValue();
    }

    @Override // X.C0SN8
    public final void LJIILIIL() {
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            Map<String, String> nleEventMap = C711600Rox.LIZ(LJIILJJIL());
            Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
            CreativeMonitorExperiment.LJII("adjust_transfer", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) nleEventMap, (Map<String, String>) 30));
        }
    }

    @Override // X.C0SN8
    public final void LJI() {
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(LJIILJJIL());
            mapLIZ.put("material_cnt", String.valueOf(C712140Rpp.LIZ(C722920SHf.LJIIJ(LJIILJJIL()), C722920SHf.LJIILJJIL(LJIILJJIL().getMainTrack()))));
            CreativeMonitorExperiment.LJII("too_long_toast", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) mapLIZ, (Map<String, String>) 37));
        }
    }

    @Override // X.C0SN8
    public final void LJII(long j) {
        AdvancedEditMobHelperKt.LJIILLIIL(j);
    }

    @Override // X.C0SN8
    public final void LIZJ(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_move_video_clip_duration", new ALambdaS22S0000100_17(j, 7));
    }

    @Override // X.C0SN8
    public final void LJIIIZ(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_trim_video_clip_duration", new ALambdaS22S0000100_17(j, 8));
    }

    @Override // X.C0SN8
    public final void LJIIJ(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_add_video_clip_duration", new ALambdaS22S0000100_17(j, 2));
    }

    @Override // X.C0SN8
    public final void LJ(String aciton) {
        Intrinsics.checkNotNullParameter(aciton, "aciton");
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            CreativeMonitorExperiment.LJII("click_redo", new ALambdaS142S1100000_17(aciton, interfaceC744940T3xLJIILL, 1));
        }
    }

    @Override // X.C0SN8
    public final void LJFF(int i) {
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            Map<String, String> nleEventMap = C711600Rox.LIZ(LJIILJJIL());
            Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
            CreativeMonitorExperiment.LJII("adjust_video_order", new ALambdaS68S0201000_17(i, (int) interfaceC744940T3xLJIILL, (InterfaceC744940T3x) nleEventMap, (Map<String, String>) 1));
        }
    }

    @Override // X.C0SN8
    public final void LJIIJJI(String aciton) {
        Intrinsics.checkNotNullParameter(aciton, "aciton");
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            CreativeMonitorExperiment.LJII("click_undo", new ALambdaS142S1100000_17(aciton, interfaceC744940T3xLJIILL, 2));
        }
    }

    public AdvancedMobEventService(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 63));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 62));
    }

    @Override // X.C0SN8
    public final void LIZLLL(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(LJIILJJIL());
            mapLIZ.putAll(extraParams);
            CreativeMonitorExperiment.LJII("select_material", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) mapLIZ, (Map<String, String>) 29));
        }
    }

    @Override // X.C0SN8
    public final void LJIIIIZZ(boolean z) {
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(LJIILJJIL());
            mapLIZ.put("material_cnt", String.valueOf(C712140Rpp.LIZ(C722920SHf.LJIIJ(LJIILJJIL()), C722920SHf.LJIILJJIL(LJIILJJIL().getMainTrack()))));
            CreativeMonitorExperiment.LJII("change_origin_mode", new ALambdaS45S0210000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) z, (boolean) mapLIZ, (Map<String, String>) 0));
        }
    }

    @Override // X.C0SN8
    public final void LIZIZ(final int i, final boolean z) {
        final InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            final Map<String, String> nleEventMap = C711600Rox.LIZ(LJIILJJIL());
            Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
            CreativeMonitorExperiment.LJII("adjust_material_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$adjustMaterialDuration$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String str;
                    String str2;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    if (z) {
                        str = "front";
                    } else {
                        str = "back";
                    }
                    int i2 = i;
                    if (i2 > 0) {
                        str2 = "long";
                    } else if (i2 < 0) {
                        str2 = "short";
                    } else {
                        str2 = "none";
                    }
                    EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL(interfaceC744940T3xLJIILL);
                    eventMapBuilderLJJIJIIJIL.appendParam("adjust_type", str);
                    eventMapBuilderLJJIJIIJIL.appendParam("drag_type", str2);
                    eventMapBuilderLJJIJIIJIL.appendParam(nleEventMap);
                    eventMapBuilderLJJIJIIJIL.appendParam("enter_from", "clip_edit_page");
                    creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.C0SN8
    public final void LIZ(int i, boolean z, boolean z2) {
        InterfaceC744940T3x interfaceC744940T3xLJIILL;
        String str;
        if (z) {
            InterfaceC744940T3x interfaceC744940T3xLJIILL2 = LJIILL();
            if (interfaceC744940T3xLJIILL2 != null) {
                Map<String, String> eventMap = C711600Rox.LIZ(LJIILJJIL());
                Intrinsics.checkNotNullParameter(eventMap, "eventMap");
                CreativeMonitorExperiment.LJII("drag_canvas", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL2, (InterfaceC744940T3x) eventMap, (Map<String, String>) 36));
                return;
            }
            return;
        }
        if ((!z2 && i == 0) || (interfaceC744940T3xLJIILL = LJIILL()) == null) {
            return;
        }
        if (i != -1) {
            if (i != 1) {
                str = "none";
            } else {
                str = "zoom_in";
            }
        } else {
            str = "zoom_out";
        }
        Map<String, String> eventMap2 = C711600Rox.LIZ(LJIILJJIL());
        Intrinsics.checkNotNullParameter(eventMap2, "eventMap");
        CreativeMonitorExperiment.LJII("adjust_canvas", new ALambdaS20S1201000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) str, (String) (z2 ? 1 : 0), (int) eventMap2, (Map<String, String>) 0));
    }

    @Override // X.C0SN8
    public final void LJIIL(NLETrackSlot slot, long j, long j2, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(slot, "slot");
        InterfaceC744940T3x interfaceC744940T3xLJIILL = LJIILL();
        if (interfaceC744940T3xLJIILL != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_same_track", String.valueOf(z ? 1 : 0));
            linkedHashMap.put("original_material_duration", String.valueOf(j));
            linkedHashMap.putAll(C711600Rox.LIZ(LJIILJJIL()));
            linkedHashMap.put("material_duration", String.valueOf(j2));
            TrackPanelSlotType trackPanelSlotTypeLIZIZ = ADVEditorExtKt.LIZIZ(C722920SHf.LJIIJ(LJIILJJIL()), slot);
            if (trackPanelSlotTypeLIZIZ == null) {
                i = -1;
            } else {
                i = C713050RrI.LIZ[trackPanelSlotTypeLIZIZ.ordinal()];
            }
            switch (i) {
                case -1:
                    return;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    CreativeMonitorExperiment.LJII("adjust_audio_order", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) linkedHashMap, (Map<String, String>) 9));
                    return;
                case 2:
                    CreativeMonitorExperiment.LJII("adjust_prop_order", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) linkedHashMap, (Map<String, String>) 11));
                    return;
                case 3:
                    CreativeMonitorExperiment.LJII("adjust_text_order", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) linkedHashMap, (Map<String, String>) 13));
                    return;
                case 4:
                    CreativeMonitorExperiment.LJII("adjust_subtitle_order", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) linkedHashMap, (Map<String, String>) 12));
                    return;
                case 5:
                    CreativeMonitorExperiment.LJII("adjust_effect_order", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) linkedHashMap, (Map<String, String>) 10));
                    return;
                case 6:
                    CreativeMonitorExperiment.LJII("adjust_subtitle_order", new ALambdaS490S0200000_17(interfaceC744940T3xLJIILL, (InterfaceC744940T3x) linkedHashMap, (Map<String, String>) 12));
                    return;
            }
        }
    }
}
