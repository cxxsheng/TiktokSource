package kotlin.jvm.internal;

import X.C0TW1;
import X.C0TWU;
import X.C1879630yu6;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C426320Ggt;
import X.C703450Rbo;
import X.C703520Rbv;
import X.C761460TnB;
import X.InterfaceC753170TZo;
import android.app.Activity;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEditParams;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEnterMethod;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniVideoTransNoteData;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS38S0301000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0301000_18 aLambdaS38S0301000_18, Object obj) {
        String newName = (String) obj;
        Intrinsics.checkNotNullParameter(newName, "newName");
        SimpleDraftSaveHandler simpleDraftSaveHandler = (SimpleDraftSaveHandler) aLambdaS38S0301000_18.l2;
        C426320Ggt<VideoPublishEditModel> c426320Ggt = (C426320Ggt) aLambdaS38S0301000_18.l1;
        String str = ((C0TWU) ((C0TW1) aLambdaS38S0301000_18.l0)).LIZJ.get(aLambdaS38S0301000_18.i3);
        C0TW1 c0tw1 = (C0TW1) aLambdaS38S0301000_18.l0;
        return simpleDraftSaveHandler.LJFF(c426320Ggt, str, newName, ((C0TWU) c0tw1).LJ, ((C0TWU) c0tw1).LJFF, c0tw1.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS38S0301000_18 r3, java.lang.Object r4) {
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
            if (r0 == 0) goto L46
            java.lang.Object r0 = r3.l0
            X.0Rbv r0 = (X.C703520Rbv) r0
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.LJIIIIZZ
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.STATIC
            if (r1 != r0) goto L3f
            int r0 = r0.getModeValue()
        L34:
            r4.setMode(r0)
        L37:
            int r0 = r3.i3
            r4.setVersion(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            int r0 = r0.getModeValue()
            goto L34
        L46:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 == 0) goto L67
            java.lang.Object r2 = r3.l2
            X.0yu6 r2 = (X.C1879630yu6) r2
            boolean r0 = r2 instanceof X.C1879640yu7
            r1 = 0
            if (r0 == 0) goto L5b
            X.0yu7 r2 = (X.C1879640yu7) r2
            if (r2 == 0) goto L5b
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r2.LJIIL
        L5b:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.STATIC
            if (r1 != r0) goto L67
            int r0 = r0.getModeValue()
        L63:
            r4.setMode(r0)
            goto L37
        L67:
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
            int r0 = r0.getModeValue()
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS38S0301000_18.invoke$1(kotlin.jvm.internal.ALambdaS38S0301000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0301000_18 aLambdaS38S0301000_18, Object obj) {
        CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        Activity activityLJ = C2274291DtI.LJ((InfiniThumbsComponent) aLambdaS38S0301000_18.l2);
        ALambdaS241S0300000_18 aLambdaS241S0300000_18 = new ALambdaS241S0300000_18((InfiniVideoTransNoteData) aLambdaS38S0301000_18.l0, (InfiniSelectFrameEnterMethod) aLambdaS38S0301000_18.l1, (InfiniThumbsComponent) aLambdaS38S0301000_18.l2, 116);
        C761460TnB c761460TnB = new C761460TnB(it);
        aLambdaS241S0300000_18.invoke(c761460TnB);
        interfaceC753170TZoLJJIIJ.LJJIJIIJIL(activityLJ, new InfiniSelectFrameEditParams(c761460TnB.LIZ, null, c761460TnB.LIZIZ, c761460TnB.LIZJ, c761460TnB.LIZLLL), Integer.valueOf(aLambdaS38S0301000_18.i3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0301000_18(C703450Rbo c703450Rbo, C1879630yu6 c1879630yu6, C703520Rbv c703520Rbv, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c703450Rbo;
        this.l2 = c1879630yu6;
        this.l0 = c703520Rbv;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS38S0301000_18(SimpleDraftSaveHandler simpleDraftSaveHandler, SimpleDraftSaveHandler simpleDraftSaveHandler2, C426320Ggt<VideoPublishEditModel> c426320Ggt, C0TW1 c0tw1, int i) {
        super(1);
        this.$t = i;
        this.l2 = simpleDraftSaveHandler;
        this.l1 = simpleDraftSaveHandler2;
        this.l0 = c426320Ggt;
        this.i3 = c0tw1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0301000_18(InfiniThumbsComponent infiniThumbsComponent, int i, InfiniVideoTransNoteData infiniVideoTransNoteData, InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethod, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = infiniThumbsComponent;
        this.i3 = i;
        this.l0 = infiniVideoTransNoteData;
        this.l1 = infiniSelectFrameEnterMethod;
    }
}
