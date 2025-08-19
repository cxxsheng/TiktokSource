package kotlin.jvm.internal;

import X.AbstractC722690SGi;
import X.C0SA6;
import X.C0T70;
import X.C0UD0;
import X.C427770GjE;
import X.C694510R5y;
import X.C733290Siq;
import X.C737240SpD;
import X.C739410Ssi;
import X.InterfaceC738150Sqg;
import X.InterfaceC738680SrX;
import Y.AObjectS14S0310000_17;
import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.restore.HashTagStickerRestoreComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.restore.MentionStickerRestoreComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class ALambdaS23S0310000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0310000_17 aLambdaS23S0310000_17, Object obj) {
        final List urlList = (List) obj;
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        final AVMusic aVMusic = (AVMusic) aLambdaS23S0310000_17.l0;
        final InfiniMusicPreloadComponent infiniMusicPreloadComponent = (InfiniMusicPreloadComponent) aLambdaS23S0310000_17.l2;
        final boolean z = aLambdaS23S0310000_17.z3;
        final Function3 function3 = (Function3) aLambdaS23S0310000_17.l1;
        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$checkAndRestoreInfiniDraftOld$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                UrlModel urlModel;
                AVMusic aVMusic2 = aVMusic;
                if (aVMusic2 != null && (urlModel = aVMusic2.playUrl) != null) {
                    urlModel.setUrlList(urlList);
                }
                infiniMusicPreloadComponent.t0(aVMusic, z, function3);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0310000_17 aLambdaS23S0310000_17, Object obj) {
        C0UD0 it = (C0UD0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C694510R5y c694510R5yK20 = it.K20();
        InfiniMusicPreloadComponent infiniMusicPreloadComponent = (InfiniMusicPreloadComponent) aLambdaS23S0310000_17.l2;
        c694510R5yK20.observe(infiniMusicPreloadComponent, new AObjectS14S0310000_17(infiniMusicPreloadComponent, (AVMusic) aLambdaS23S0310000_17.l0, aLambdaS23S0310000_17.z3, (AbstractC722690SGi) aLambdaS23S0310000_17.l1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S0310000_17 aLambdaS23S0310000_17, Object obj) {
        float f;
        float fLIZIZ;
        C733290Siq it = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS23S0310000_17.z3) {
            f = 0.5f;
            fLIZIZ = C737240SpD.LIZIZ((Context) aLambdaS23S0310000_17.l1, ((HashTagStickerRestoreComponent) aLambdaS23S0310000_17.l2).x0(), (InterfaceC738680SrX) ((HashTagStickerRestoreComponent) aLambdaS23S0310000_17.l2).e.getValue());
        } else {
            f = ((AVChallenge) aLambdaS23S0310000_17.l0).initOffsetX;
            fLIZIZ = ((AVChallenge) aLambdaS23S0310000_17.l0).initOffsetY;
        }
        return C733290Siq.LIZ(it, f, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -4, 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS23S0310000_17 aLambdaS23S0310000_17, Object obj) {
        float f;
        float fLIZIZ;
        C733290Siq config = (C733290Siq) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        if (aLambdaS23S0310000_17.z3) {
            f = 0.5f;
            fLIZIZ = C737240SpD.LIZIZ((Context) aLambdaS23S0310000_17.l0, (InterfaceC738150Sqg) ((MentionStickerRestoreComponent) aLambdaS23S0310000_17.l2).e.getValue(), ((MentionStickerRestoreComponent) aLambdaS23S0310000_17.l2).t0());
        } else {
            f = ((C739410Ssi) aLambdaS23S0310000_17.l1).LIZIZ;
            fLIZIZ = ((C739410Ssi) aLambdaS23S0310000_17.l1).LIZJ;
        }
        C739410Ssi c739410Ssi = (C739410Ssi) aLambdaS23S0310000_17.l1;
        return C733290Siq.LIZ(config, f, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, c739410Ssi.LIZLLL, c739410Ssi.LJ, 0, 0, 0, 0, false, false, false, false, false, false, null, false, false, false, -24580, 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0310000_17 aLambdaS23S0310000_17, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventJsonBuilder eventJsonBuilderLIZLLL = C0SA6.LIZLLL((VideoPublishEditModel) aLambdaS23S0310000_17.l2, (Function0) aLambdaS23S0310000_17.l0);
        C0T70.LIZLLL(eventJsonBuilderLIZLLL, C0SA6.LIZIZ((Function0) aLambdaS23S0310000_17.l0));
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS23S0310000_17.l2;
        Function0 getContentType = (Function0) aLambdaS23S0310000_17.l1;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(getContentType, "getContentType");
        C0T70.LIZLLL(eventJsonBuilderLIZLLL, C0SA6.LJ((String) getContentType.invoke(), VideoPublishEditModelExtKt.LJJJI(videoPublishEditModel)));
        eventJsonBuilderLIZLLL.addValuePair("music_id", ((VideoPublishEditModel) aLambdaS23S0310000_17.l2).musicId);
        eventJsonBuilderLIZLLL.addValuePair("shoot_entrance", C427770GjE.LIZ((VideoPublishEditModel) aLambdaS23S0310000_17.l2, "shoot_entrance"));
        if (((VideoPublishEditModel) aLambdaS23S0310000_17.l2).getPreviewInfo().getVideoList().size() > 1) {
            str = "multiple_content";
        } else {
            str = "single_content";
        }
        eventJsonBuilderLIZLLL.addValuePair("upload_type", str);
        String str3 = "sync_on";
        if (aLambdaS23S0310000_17.z3) {
            str2 = "sync_on";
        } else {
            str2 = "sync_off";
        }
        eventJsonBuilderLIZLLL.addValuePair("sync_mode", str2);
        Iterator it = ((Iterable) ((Function0) aLambdaS23S0310000_17.l0).invoke()).iterator();
        int i = 0;
        while (it.hasNext()) {
            i += (int) ((VideoSegment) it.next()).c;
        }
        eventJsonBuilderLIZLLL.addValuePair("content_duration_ms", Integer.valueOf(i));
        eventJsonBuilderLIZLLL.addValuePair("local_time_ms", Long.valueOf(System.currentTimeMillis()));
        if (!aLambdaS23S0310000_17.z3) {
            str3 = "sync_off";
        }
        eventJsonBuilderLIZLLL.addValuePair("to_status", str3);
        eventJsonBuilderLIZLLL.addValuePair("is_draft", Boolean.valueOf(((VideoPublishEditModel) aLambdaS23S0310000_17.l2).isRealDraft()));
        JSONObject jSONObjectBuild = eventJsonBuilderLIZLLL.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        creativeMobEvent.appendParam(CreativeMonitorExperiment.LJIILJJIL(jSONObjectBuild));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0310000_17(InfiniMusicPreloadComponent infiniMusicPreloadComponent, AVMusic aVMusic, boolean z, AbstractC722690SGi abstractC722690SGi, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniMusicPreloadComponent;
        this.l0 = aVMusic;
        this.z3 = z;
        this.l1 = abstractC722690SGi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S0310000_17(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, Function0<? extends List<? extends VideoSegment>> function0, Function0<String> function02, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = videoPublishEditModel;
        this.l0 = videoPublishEditModel2;
        this.l1 = function0;
        this.z3 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS23S0310000_17(AVMusic aVMusic, AVMusic aVMusic2, InfiniMusicPreloadComponent infiniMusicPreloadComponent, boolean z, Function3<? super AVMusic, ? super Boolean, ? super AbstractC722690SGi, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l0 = aVMusic;
        this.l2 = aVMusic2;
        this.z3 = infiniMusicPreloadComponent;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0310000_17(boolean z, C739410Ssi c739410Ssi, Context context, MentionStickerRestoreComponent mentionStickerRestoreComponent, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l1 = c739410Ssi;
        this.l0 = context;
        this.l2 = mentionStickerRestoreComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0310000_17(boolean z, AVChallenge aVChallenge, Context context, HashTagStickerRestoreComponent hashTagStickerRestoreComponent, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l0 = aVChallenge;
        this.l1 = context;
        this.l2 = hashTagStickerRestoreComponent;
    }
}
