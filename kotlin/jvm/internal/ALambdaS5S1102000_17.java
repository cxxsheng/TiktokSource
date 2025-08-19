package kotlin.jvm.internal;

import X.C712410RqG;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.TextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS5S1102000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1102000_17 aLambdaS5S1102000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS5S1102000_17.l1);
        eventMapBuilderLIZ.appendParam("select_from", aLambdaS5S1102000_17.s0);
        eventMapBuilderLIZ.appendParam("at_cnt", aLambdaS5S1102000_17.i2);
        eventMapBuilderLIZ.appendParam("tag_cnt", aLambdaS5S1102000_17.i3);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1102000_17 aLambdaS5S1102000_17, Object obj) {
        Map<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS5S1102000_17.l1);
        eventMapBuilderLIZ.appendParam("select_from", aLambdaS5S1102000_17.s0);
        eventMapBuilderLIZ.appendParam("at_cnt", aLambdaS5S1102000_17.i2);
        eventMapBuilderLIZ.appendParam("tag_cnt", aLambdaS5S1102000_17.i3);
        Map<String, Map<String, String>> mapLIZIZ = ((VideoTextStickerInputLayoutHelper) aLambdaS5S1102000_17.l1).LIZ.getMobData().LIZIZ();
        if (mapLIZIZ != null && (map = mapLIZIZ.get("add_hashtag_at_sticker")) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                eventMapBuilderLIZ.appendParam(entry.getKey(), entry.getValue());
            }
        }
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S1102000_17 aLambdaS5S1102000_17, Object obj) {
        float f;
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        MusicBgmParams musicBgmParamsLJJLI = editorPro.LJFF().LJJLI();
        if (musicBgmParamsLJJLI != null) {
            f = musicBgmParamsLJJLI.LJII;
        } else {
            f = 1.0f;
            musicBgmParamsLJJLI = new MusicBgmParams();
        }
        String str = aLambdaS5S1102000_17.s0;
        int i = aLambdaS5S1102000_17.i3;
        int i2 = aLambdaS5S1102000_17.i2;
        musicBgmParamsLJJLI.LJIIZILJ = MusicBgmParams.MVType.MV_MUSIC;
        musicBgmParamsLJJLI.LIZIZ = str;
        musicBgmParamsLJJLI.LJII = f;
        long j = i;
        musicBgmParamsLJJLI.LJFF = j;
        long j2 = i2;
        musicBgmParamsLJJLI.LJI = j2;
        musicBgmParamsLJJLI.LIZLLL = j;
        musicBgmParamsLJJLI.LJ = j2;
        editorPro.LJFF().LJJJJI(null);
        editorPro.LJFF().LJJJJI(musicBgmParamsLJJLI);
        ((Ref.IntRef) aLambdaS5S1102000_17.l1).element = 1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1102000_17(TextStickerInputLayoutHelper textStickerInputLayoutHelper, String str, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = textStickerInputLayoutHelper;
        this.s0 = str;
        this.i2 = i;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1102000_17(Ref.IntRef intRef, String str, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = intRef;
        this.s0 = str;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1102000_17(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper, String str, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = videoTextStickerInputLayoutHelper;
        this.s0 = str;
        this.i2 = i;
        this.i3 = i2;
    }
}
