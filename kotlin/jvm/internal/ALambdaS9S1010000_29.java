package kotlin.jvm.internal;

import X.C1387290m60;
import X.C1387700m6f;
import X.C368401Ol;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelState;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS9S1010000_29 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S1010000_29 aLambdaS9S1010000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("link_type", aLambdaS9S1010000_29.s0);
        creativeMobEvent.appendParam("is_same_system", aLambdaS9S1010000_29.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1010000_29 aLambdaS9S1010000_29, Object obj) {
        EditStickerPanelState setState = (EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediPairEvent<>(TuplesKt.to(Boolean.valueOf(aLambdaS9S1010000_29.z1), aLambdaS9S1010000_29.s0)), setState.selectEffectEvent, setState.locationErrorEvent, setState.temperatureErrorEvent, setState.launchChooseImageActivityEvent, setState.launchSearchPanel, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS9S1010000_29 aLambdaS9S1010000_29, Object obj) {
        com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState setState = (com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediPairEvent<>(TuplesKt.to(Boolean.valueOf(aLambdaS9S1010000_29.z1), aLambdaS9S1010000_29.s0)), setState.selectEffectEvent, setState.locationErrorEvent, setState.temperatureErrorEvent, setState.launchChooseImageActivityEvent, setState.launchSearchPanel, setState.hidePanelEvent, setState.refreshCustomStickerEvent, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1010000_29 aLambdaS9S1010000_29, Object obj) {
        C368401Ol c368401Ol = (C368401Ol) obj;
        if (c368401Ol.LIZ() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report local memory permission status : ");
            sb.append(aLambdaS9S1010000_29.z1);
            sb.append(" fail! msg: ");
            sb.append(c368401Ol.LIZIZ());
            C1387700m6f.LJ(StringBuilderCache.release(sb));
        } else {
            Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
            Keva kevaLIZIZ = C1387290m60.LIZIZ();
            if (kevaLIZIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("last_time_permission_status_");
                sb2.append(aLambdaS9S1010000_29.s0);
                kevaLIZIZ.storeBoolean(StringBuilderCache.release(sb2), aLambdaS9S1010000_29.z1);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("report local memory permission status: ");
            sb3.append(aLambdaS9S1010000_29.z1);
            sb3.append(" success!");
            C1387700m6f.LIZ(StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1010000_29(String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1010000_29(boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }
}
