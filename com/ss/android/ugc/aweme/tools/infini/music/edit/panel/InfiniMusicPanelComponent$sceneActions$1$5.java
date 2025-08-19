package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.AnonymousClass0199;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicMobHelper;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<MusicEditMobParams> {
    public InfiniMusicPanelComponent$sceneActions$1$5(Object obj) {
        super(0, obj, InfiniMusicPanelComponent.class, "requireMusicMobParams", "requireMusicMobParams()Lcom/ss/android/ugc/aweme/music/event/MusicEditMobParams;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MusicEditMobParams invoke() {
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        infiniMusicPanelComponent.getClass();
        MusicEditMobParams.Builder builder = new MusicEditMobParams.Builder();
        String source = CreationReviewerExtKt.LJJIJLIJ(infiniMusicPanelComponent.B);
        Intrinsics.checkNotNullParameter(source, "source");
        builder.LIZIZ = source;
        builder.LIZIZ(CreationReviewerExtKt.LJJIL(infiniMusicPanelComponent.B));
        builder.LJIIJ = MobUtilsKt.LJJJJZ(infiniMusicPanelComponent.B);
        String creationId = infiniMusicPanelComponent.B.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        builder.LIZ = creationId;
        String shootWay = infiniMusicPanelComponent.B.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        builder.LIZJ = str;
        AFLambdaS315S0000000_17 from = AFLambdaS315S0000000_17.get$arr$(299);
        Intrinsics.checkNotNullParameter(from, "from");
        builder.LJ = from;
        String source2 = infiniMusicPanelComponent.B.getEditReportModel().getPhotoSource();
        Intrinsics.checkNotNullParameter(source2, "source");
        builder.LJII = source2;
        String extra = InfiniMusicMobHelper.LIZ(infiniMusicPanelComponent.B, null, null, null);
        Intrinsics.checkNotNullParameter(extra, "extra");
        builder.LJIIL = extra;
        builder.LJIILJJIL = infiniMusicPanelComponent.B.getEditReportModel().getCoreTrackParams().get("from_clip_id");
        builder.LJIILL = infiniMusicPanelComponent.B.getEditReportModel().getCoreTrackParams().get("from_material_id");
        if (AnonymousClass0199.LIZ()) {
            String uri = infiniMusicPanelComponent.B.getEditorData().getRecommendFrameZipUri();
            Intrinsics.checkNotNullParameter(uri, "uri");
            builder.LJIIJJI = uri;
        }
        return builder.LIZ();
    }
}
