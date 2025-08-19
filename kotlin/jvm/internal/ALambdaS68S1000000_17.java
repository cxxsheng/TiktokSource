package kotlin.jvm.internal;

import X.C0SSD;
import X.C0T3S;
import X.C1EHE;
import X.C693630R2o;
import X.C711890RpQ;
import X.C712410RqG;
import X.C730400SeB;
import X.C730420SeD;
import X.InterfaceC718610S0q;
import X.InterfaceC731370Sfk;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleState;
import com.ss.android.ugc.gamora.editor.v2.sticker.mob.StickerRefactorMobUtils;
import com.ss.android.ugc.gamora.editor.volume.EditVolumeState;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS68S1000000_17 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S1000000_17(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        InterfaceC718610S0q api = (InterfaceC718610S0q) obj;
        Intrinsics.checkNotNullParameter(api, "api");
        api.Lt0(aLambdaS68S1000000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        InterfaceC731370Sfk api = (InterfaceC731370Sfk) obj;
        Intrinsics.checkNotNullParameter(api, "api");
        api.RY(aLambdaS68S1000000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C730400SeB data = (C730400SeB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C730420SeD c730420SeD = new C730420SeD(aLambdaS68S1000000_17.s0);
        data.getClass();
        data.LJFF = c730420SeD;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        editorPro.LIZJ().LJJLIIIJILLIZJL(new C711890RpQ(aLambdaS68S1000000_17.s0, NLEResType.IMAGE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - StickerRefactorMobUtils.LIZ);
        creativeMobEvent.appendParam("event_type", aLambdaS68S1000000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        EditVolumeState setState = (EditVolumeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS68S1000000_17.s0, setState.voiceTitle, setState.musicVolume, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        EditVolumeState setState = (EditVolumeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.musicTitle, aLambdaS68S1000000_17.s0, setState.musicVolume, setState.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", aLambdaS68S1000000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS68S1000000_17.s0 == null) {
            str = "result-1";
        } else {
            str = "result-0";
        }
        creativeMobEvent.appendParam("cover_step", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        TextStickerV2 it = (TextStickerV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LLIILII().LIZIZ.getStickerNleUuid(), aLambdaS68S1000000_17.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, null, new C693630R2o(aLambdaS68S1000000_17.s0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108859);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        EditSubtitleState setState = (EditSubtitleState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.ui, setState.showExitUi, setState.showRetryUi, setState.requestUploadAuthKeyState, setState.uploadState, setState.submitState, setState.removeSubtitleEvent, setState.recognizeSuccess, setState.translateSuccess, setState.canTranslateIntoMandarin, setState.isUsingMandarin, aLambdaS68S1000000_17.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        FilterParams filterParams = new FilterParams(FilterParams.Type.MULTI_SEGMENT);
        filterParams.LIZJ(aLambdaS68S1000000_17.s0, Float.valueOf(1.0f), "multi_segments");
        editorPro.LJ().LJJJLZIJ(filterParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, aLambdaS68S1000000_17.s0, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, -33554433, 114687);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, aLambdaS68S1000000_17.s0, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, new UIEvent(Unit.INSTANCE), null, null, null, -33554433, 122879);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, new UIEvent(aLambdaS68S1000000_17.s0), null, null, null, null, null, -1, 129023);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, new UIEvent(aLambdaS68S1000000_17.s0), null, null, null, null, null, null, null, null, -1, 130815);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, false, 0, false, new UIEvent(aLambdaS68S1000000_17.s0), null, null, null, null, null, null, null, null, null, null, null, false, false, null, 536866815);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        NLEModel nleModel = (NLEModel) obj;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayListLJJLIIIJLLLLLLLZ);
        }
        String str = aLambdaS68S1000000_17.s0;
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (Intrinsics.areEqual(((NLENode) next).getUUID(), str)) {
                if (next != null) {
                    return CollectionsKt__CollectionsJVMKt.listOf(next);
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS68S1000000_17 aLambdaS68S1000000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, aLambdaS68S1000000_17.s0, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -134217729, 131071);
    }
}
