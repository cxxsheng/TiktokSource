package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicMobHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPublishMusicPanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<MusicEditMobParams> {
    public InfiniPublishMusicPanelComponent$sceneActions$1$5(Object obj) {
        super(0, obj, InfiniPublishMusicPanelComponent.class, "requireMusicMobParams", "requireMusicMobParams()Lcom/ss/android/ugc/aweme/music/event/MusicEditMobParams;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MusicEditMobParams invoke() {
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) this.receiver;
        infiniPublishMusicPanelComponent.getClass();
        MusicEditMobParams.Builder builder = new MusicEditMobParams.Builder();
        String source = CreationReviewerExtKt.LJJIJLIJ(infiniPublishMusicPanelComponent.getCreationData());
        Intrinsics.checkNotNullParameter(source, "source");
        builder.LIZIZ = source;
        builder.LIZIZ(CreationReviewerExtKt.LJJIL(infiniPublishMusicPanelComponent.getCreationData()));
        String creationId = infiniPublishMusicPanelComponent.getCreationData().getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        builder.LIZ = creationId;
        String shootWay = infiniPublishMusicPanelComponent.getCreationData().getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        builder.LIZJ = str;
        AFLambdaS315S0000000_17 from = AFLambdaS315S0000000_17.get$arr$(301);
        Intrinsics.checkNotNullParameter(from, "from");
        builder.LJ = from;
        String source2 = infiniPublishMusicPanelComponent.getCreationData().getEditReportModel().getPhotoSource();
        Intrinsics.checkNotNullParameter(source2, "source");
        builder.LJII = source2;
        String uri = infiniPublishMusicPanelComponent.getCreationData().getEditorData().getRecommendFrameZipUri();
        Intrinsics.checkNotNullParameter(uri, "uri");
        builder.LJIIJJI = uri;
        String extra = InfiniMusicMobHelper.LIZ(infiniPublishMusicPanelComponent.getCreationData(), null, null, null);
        Intrinsics.checkNotNullParameter(extra, "extra");
        builder.LJIIL = extra;
        return builder.LIZ();
    }
}
