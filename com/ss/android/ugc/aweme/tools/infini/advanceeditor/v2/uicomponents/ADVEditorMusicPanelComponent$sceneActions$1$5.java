package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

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
public /* synthetic */ class ADVEditorMusicPanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<MusicEditMobParams> {
    public ADVEditorMusicPanelComponent$sceneActions$1$5(Object obj) {
        super(0, obj, ADVEditorMusicPanelComponent.class, "requireMusicMobParams", "requireMusicMobParams()Lcom/ss/android/ugc/aweme/music/event/MusicEditMobParams;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MusicEditMobParams invoke() {
        ADVEditorMusicPanelComponent aDVEditorMusicPanelComponent = (ADVEditorMusicPanelComponent) this.receiver;
        aDVEditorMusicPanelComponent.getClass();
        MusicEditMobParams.Builder builder = new MusicEditMobParams.Builder();
        String source = CreationReviewerExtKt.LJJIJLIJ(aDVEditorMusicPanelComponent.getCreationData());
        Intrinsics.checkNotNullParameter(source, "source");
        builder.LIZIZ = source;
        builder.LIZIZ(CreationReviewerExtKt.LJJIL(aDVEditorMusicPanelComponent.getCreationData()));
        builder.LJIIJ = MobUtilsKt.LJJJJZ(aDVEditorMusicPanelComponent.getCreationData());
        String creationId = aDVEditorMusicPanelComponent.getCreationData().getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        builder.LIZ = creationId;
        String shootWay = aDVEditorMusicPanelComponent.getCreationData().getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        builder.LIZJ = str;
        AFLambdaS315S0000000_17 from = AFLambdaS315S0000000_17.get$arr$(263);
        Intrinsics.checkNotNullParameter(from, "from");
        builder.LJ = from;
        String source2 = aDVEditorMusicPanelComponent.getCreationData().getEditReportModel().getPhotoSource();
        Intrinsics.checkNotNullParameter(source2, "source");
        builder.LJII = source2;
        String extra = InfiniMusicMobHelper.LIZ(aDVEditorMusicPanelComponent.getCreationData(), null, null, null);
        Intrinsics.checkNotNullParameter(extra, "extra");
        builder.LJIIL = extra;
        builder.LJIILIIL = true;
        if (AnonymousClass0199.LIZ()) {
            String uri = aDVEditorMusicPanelComponent.getCreationData().getEditorData().getRecommendFrameZipUri();
            Intrinsics.checkNotNullParameter(uri, "uri");
            builder.LJIIJJI = uri;
        }
        return builder.LIZ();
    }
}
