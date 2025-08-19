package kotlin.jvm.internal;

import X.C1373530ljo;
import X.C1EKF;
import X.C724850SOq;
import X.C766730Tvg;
import X.C768970TzI;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.VideoTransNoteComposer;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS23S0000100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0000100_18(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS23S0000100_18.j0);
        creativeMobEvent.appendParam("tarot_pre_copy_task", "quickPublish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(String.valueOf(aLambdaS23S0000100_18.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        VideoTransNoteComposer videoTransNoteComposer = (VideoTransNoteComposer) obj;
        Intrinsics.checkNotNullParameter(videoTransNoteComposer, "$this$videoTransNoteComposer");
        videoTransNoteComposer.setFrameTimeInVideo(Long.valueOf(aLambdaS23S0000100_18.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS23S0000100_18.j0);
        creativeMobEvent.appendParam("tarot_pre_copy_task", "quickPublish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        C766730Tvg postState = (C766730Tvg) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C766730Tvg.LIZ(postState, 0L, aLambdaS23S0000100_18.j0, false, 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        C766730Tvg postState = (C766730Tvg) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C766730Tvg.LIZ(postState, aLambdaS23S0000100_18.j0, 0L, false, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        VideoTransNoteComposer videoTransNoteComposer = (VideoTransNoteComposer) obj;
        Intrinsics.checkNotNullParameter(videoTransNoteComposer, "$this$videoTransNoteComposer");
        videoTransNoteComposer.setFrameTimeInVideo(Long.valueOf(aLambdaS23S0000100_18.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = DraftMonitorLog.LJ;
        creativeMobEvent.appendParam("restore_duration", DraftMonitorLog.LIZIZ - DraftMonitorLog.LIZ);
        creativeMobEvent.appendParam("restore_file_duration", DraftMonitorLog.LIZJ - DraftMonitorLog.LIZIZ);
        creativeMobEvent.appendParam("jump_duration", aLambdaS23S0000100_18.j0 - DraftMonitorLog.LIZJ);
        creativeMobEvent.appendParam("total_duration", aLambdaS23S0000100_18.j0 - DraftMonitorLog.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, (int) (aLambdaS23S0000100_18.j0 / 1000), 0, null, false, false, null, null, null, null, null, null, false, false, 32763);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, false, 0, (int) aLambdaS23S0000100_18.j0, null, false, 0, 0, 2064383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, C724850SOq.LIZ(aLambdaS23S0000100_18.j0), null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262139);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS23S0000100_18 aLambdaS23S0000100_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, C724850SOq.LIZ(aLambdaS23S0000100_18.j0), null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262139);
    }
}
