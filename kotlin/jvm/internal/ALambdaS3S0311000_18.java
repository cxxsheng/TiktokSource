package kotlin.jvm.internal;

import X.C0S1H;
import X.C1879630yu6;
import X.C703450Rbo;
import X.C703520Rbv;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS3S0311000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS3S0311000_18 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer r4 = (com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer) r4
            java.lang.String r0 = "$this$livePhoto"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r2 = r3.l1
            X.0Rbo r2 = (X.C703450Rbo) r2
            java.lang.Object r0 = r3.l2
            X.0yu6 r0 = (X.C1879630yu6) r0
            X.0yvc r0 = r0.LIZ
            java.lang.String r1 = r0.toString()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo.LIZ
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo.LIZJ
            X.C1880800yvz.LIZ(r2, r4, r1, r0)
            com.ss.android.ugc.aweme.infini.LivePhotoCompileSwitchConfig r0 = com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch.LIZ()
            boolean r0 = r0.getRefactorLiveComposerBuilder()
            if (r0 == 0) goto L4c
            boolean r0 = r3.z3
            if (r0 != 0) goto L45
            java.lang.Object r0 = r3.l0
            X.0Rbv r0 = (X.C703520Rbv) r0
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.LJIIIIZZ
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.STATIC
            if (r1 == r0) goto L45
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            int r0 = r0.getModeValue()
        L3a:
            r4.setMode(r0)
        L3d:
            int r0 = r3.i4
            r4.setVersion(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.STATIC
            int r0 = r0.getModeValue()
            goto L3a
        L4c:
            boolean r0 = r3.z3
            if (r0 != 0) goto L69
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 == 0) goto L73
            java.lang.Object r2 = r3.l2
            X.0yu6 r2 = (X.C1879630yu6) r2
            boolean r0 = r2 instanceof X.C1879640yu7
            r1 = 0
            if (r0 == 0) goto L65
            X.0yu7 r2 = (X.C1879640yu7) r2
            if (r2 == 0) goto L65
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r2.LJIIL
        L65:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.STATIC
            if (r1 != r0) goto L73
        L69:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.STATIC
            int r0 = r0.getModeValue()
        L6f:
            r4.setMode(r0)
            goto L3d
        L73:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            int r0 = r0.getModeValue()
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S0311000_18.invoke$0(kotlin.jvm.internal.ALambdaS3S0311000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0311000_18 aLambdaS3S0311000_18, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishPitayaHelper  prePublishInference juddge: ");
        sb.append(zBooleanValue);
        PublishPitayaHelper.LIZ(StringBuilderCache.release(sb));
        if (!EditPagePrePublishController.LIZJ) {
            EditPagePrePublishController.LJII("cancel_when_pitaya_judge");
        } else if (zBooleanValue) {
            EditPagePrePublishController.LJIIJ((Activity) aLambdaS3S0311000_18.l0, aLambdaS3S0311000_18.i4, (VideoPublishEditModel) aLambdaS3S0311000_18.l1, (C0S1H) aLambdaS3S0311000_18.l2, aLambdaS3S0311000_18.z3);
        } else {
            PublishPitayaHelper.LIZ("pitaya judge false,not start prePublish");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0311000_18(Activity activity, int i, VideoPublishEditModel videoPublishEditModel, C0S1H c0s1h, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = activity;
        this.i4 = i;
        this.l1 = videoPublishEditModel;
        this.l2 = c0s1h;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0311000_18(C703450Rbo c703450Rbo, C1879630yu6 c1879630yu6, boolean z, C703520Rbv c703520Rbv, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c703450Rbo;
        this.l2 = c1879630yu6;
        this.z3 = z;
        this.l0 = c703520Rbv;
        this.i4 = i;
    }
}
