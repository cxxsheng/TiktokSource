package kotlin.jvm.internal;

import X.C712410RqG;
import X.C733290Siq;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.text.VETextStickerPerformer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.ktv.KtvAudioParam;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniTagSticker;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS21S0100001_17 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0100001_17 aLambdaS21S0100001_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0100001_17 aLambdaS21S0100001_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        KtvTuningViewModel ktvTuningViewModel = (KtvTuningViewModel) aLambdaS21S0100001_17.l0;
        float f = aLambdaS21S0100001_17.f1;
        ktvTuningViewModel.getClass();
        MusicBgmParams musicBgmParamsLJJLI = editorPro.LJFF().LJJLI();
        if (musicBgmParamsLJJLI != null) {
            musicBgmParamsLJJLI.LJII = f;
            editorPro.LJFF().LJJJJI(musicBgmParamsLJJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0100001_17 aLambdaS21S0100001_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        TuningData tuningDataLJFF = ((KtvTuningViewModel) aLambdaS21S0100001_17.l0).c.LJFF();
        if (tuningDataLJFF != null) {
            float f = aLambdaS21S0100001_17.f1;
            KtvTuningViewModel ktvTuningViewModel = (KtvTuningViewModel) aLambdaS21S0100001_17.l0;
            KtvAudioParam voiceTrack = tuningDataLJFF.getVoiceTrack();
            if (voiceTrack != null) {
                voiceTrack.setVolume(f);
            }
            KtvAudioParam tuningAudioTrack = tuningDataLJFF.getTuningAudioTrack();
            if (tuningAudioTrack != null) {
                tuningAudioTrack.setVolume(f);
            }
            ktvTuningViewModel.XO();
            KtvTuningViewModel.jl1(editorPro, f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0100001_17 aLambdaS21S0100001_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scale_factor", Float.valueOf(aLambdaS21S0100001_17.f1));
        creativeMobEvent.appendParam("enter_from", "graffiti");
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS21S0100001_17.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS21S0100001_17.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS21S0100001_17.l0).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS21S0100001_17.l0).getContentSource());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S0100001_17 aLambdaS21S0100001_17, Object obj) {
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        return C733290Siq.LIZ(config, ((InfiniTagSticker) aLambdaS21S0100001_17.l0).getX() + aLambdaS21S0100001_17.f1, ((InfiniTagSticker) aLambdaS21S0100001_17.l0).getY(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -4, 2047);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS21S0100001_17 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS21S0100001_17.invoke$5(kotlin.jvm.internal.ALambdaS21S0100001_17, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0100001_17(KtvTuningViewModel ktvTuningViewModel, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvTuningViewModel;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0100001_17(VETextStickerPerformer vETextStickerPerformer, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = vETextStickerPerformer;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0100001_17(InfiniTagSticker infiniTagSticker, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniTagSticker;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0100001_17(FilterBean filterBean, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = filterBean;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0100001_17(float f, KtvTuningViewModel ktvTuningViewModel, int i) {
        super(1);
        this.$t = i;
        this.f1 = f;
        this.l0 = ktvTuningViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0100001_17(float f, InterfaceC744940T3x interfaceC744940T3x, int i) {
        super(1);
        this.$t = i;
        this.f1 = f;
        this.l0 = interfaceC744940T3x;
    }
}
