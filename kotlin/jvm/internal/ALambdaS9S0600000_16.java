package kotlin.jvm.internal;

import X.C695360R9f;
import android.animation.Animator;
import android.content.Context;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImplV2;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.InfiniComposerConfigParser;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS9S0600000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:419:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x08d7 A[PHI: r3 r18
      0x08d7: PHI (r3v4 int) = (r3v3 int), (r3v15 int) binds: [B:551:0x08d3, B:418:0x06fc] A[DONT_GENERATE, DONT_INLINE]
      0x08d7: PHI (r18v2 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r18v1 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r18v12 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:551:0x08d3, B:418:0x06fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x08dc A[PHI: r3 r15 r18
      0x08dc: PHI (r3v5 int) = (r3v4 int), (r3v14 int) binds: [B:554:0x08d8, B:421:0x0706] A[DONT_GENERATE, DONT_INLINE]
      0x08dc: PHI (r15v1 int) = (r15v0 int), (r15v9 int) binds: [B:554:0x08d8, B:421:0x0706] A[DONT_GENERATE, DONT_INLINE]
      0x08dc: PHI (r18v3 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r18v2 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r18v11 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:554:0x08d8, B:421:0x0706] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:559:0x08e1 A[PHI: r2 r3 r15 r18
      0x08e1: PHI (r2v6 int) = (r2v5 int), (r2v23 int) binds: [B:557:0x08dd, B:424:0x0710] A[DONT_GENERATE, DONT_INLINE]
      0x08e1: PHI (r3v6 int) = (r3v5 int), (r3v13 int) binds: [B:557:0x08dd, B:424:0x0710] A[DONT_GENERATE, DONT_INLINE]
      0x08e1: PHI (r15v2 int) = (r15v1 int), (r15v8 int) binds: [B:557:0x08dd, B:424:0x0710] A[DONT_GENERATE, DONT_INLINE]
      0x08e1: PHI (r18v4 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r18v3 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r18v10 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:557:0x08dd, B:424:0x0710] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x08e6 A[PHI: r2 r3 r14 r15 r18
      0x08e6: PHI (r2v7 int) = (r2v6 int), (r2v22 int) binds: [B:560:0x08e2, B:427:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x08e6: PHI (r3v7 int) = (r3v6 int), (r3v12 int) binds: [B:560:0x08e2, B:427:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x08e6: PHI (r14v1 int) = (r14v0 int), (r14v5 int) binds: [B:560:0x08e2, B:427:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x08e6: PHI (r15v3 int) = (r15v2 int), (r15v7 int) binds: [B:560:0x08e2, B:427:0x071a] A[DONT_GENERATE, DONT_INLINE]
      0x08e6: PHI (r18v5 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r18v4 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r18v9 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:560:0x08e2, B:427:0x071a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:565:0x08eb A[PHI: r1 r2 r3 r14 r15 r18
      0x08eb: PHI (r1v29 int) = (r1v28 int), (r1v33 int) binds: [B:563:0x08e7, B:430:0x0724] A[DONT_GENERATE, DONT_INLINE]
      0x08eb: PHI (r2v8 int) = (r2v7 int), (r2v21 int) binds: [B:563:0x08e7, B:430:0x0724] A[DONT_GENERATE, DONT_INLINE]
      0x08eb: PHI (r3v8 int) = (r3v7 int), (r3v11 int) binds: [B:563:0x08e7, B:430:0x0724] A[DONT_GENERATE, DONT_INLINE]
      0x08eb: PHI (r14v2 int) = (r14v1 int), (r14v4 int) binds: [B:563:0x08e7, B:430:0x0724] A[DONT_GENERATE, DONT_INLINE]
      0x08eb: PHI (r15v4 int) = (r15v3 int), (r15v6 int) binds: [B:563:0x08e7, B:430:0x0724] A[DONT_GENERATE, DONT_INLINE]
      0x08eb: PHI (r18v6 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r18v5 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r18v8 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:563:0x08e7, B:430:0x0724] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS9S0600000_16 r29) {
        /*
            Method dump skipped, instructions count: 2477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS9S0600000_16.invoke$1(kotlin.jvm.internal.ALambdaS9S0600000_16):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0600000_16 aLambdaS9S0600000_16) {
        ((RecordRatioImplV2) aLambdaS9S0600000_16.l5).LJIJJLI((RoundedCornerMaskView) aLambdaS9S0600000_16.l4, (C695360R9f) aLambdaS9S0600000_16.l0, (C695360R9f) aLambdaS9S0600000_16.l3, (Function1) aLambdaS9S0600000_16.l2, (Function1) aLambdaS9S0600000_16.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S0600000_16(RecordRatioImplV2 recordRatioImplV2, RecordRatioImplV2 recordRatioImplV22, RoundedCornerMaskView roundedCornerMaskView, C695360R9f c695360R9f, C695360R9f c695360R9f2, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l5 = recordRatioImplV2;
        this.l4 = recordRatioImplV22;
        this.l0 = roundedCornerMaskView;
        this.l3 = c695360R9f;
        this.l2 = c695360R9f2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0600000_16(Creation creation, InfiniComposerConfigParser infiniComposerConfigParser, AlbumComposer albumComposer, ComposerServiceImpl composerServiceImpl, Context context, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l3 = creation;
        this.l1 = infiniComposerConfigParser;
        this.l0 = albumComposer;
        this.l5 = composerServiceImpl;
        this.l4 = context;
        this.l2 = obj;
    }
}
