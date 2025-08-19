package kotlin.jvm.internal;

import X.C1399070mP0;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS24S0100001_29 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS24S0100001_29 r3, java.lang.Object r4) {
        /*
            X.0mP0 r4 = (X.C1399070mP0) r4
            android.graphics.Bitmap r2 = r4.LIZ
            if (r2 == 0) goto L4a
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter r0 = (com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter) r0
            java.lang.String r1 = r0.n
            java.lang.String r0 = r0.k
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter r0 = (com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter) r0
            com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView r1 = r0.l
            if (r1 == 0) goto L20
            r0 = 0
            r1.setVisibility(r0)
        L20:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter r0 = (com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter) r0
            com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView r1 = r0.l
            if (r1 == 0) goto L2d
            float r0 = r3.f1
            r1.setProgress(r0)
        L2d:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter r0 = (com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter) r0
            com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView r1 = r0.l
            if (r1 == 0) goto L3c
            com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig r0 = r0.h
            boolean r0 = r0.j
            r1.setUseThumbSeekBar(r0)
        L3c:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter r0 = (com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter) r0
            com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView r0 = r0.l
            if (r0 == 0) goto L47
            r0.setImageBitmap(r2)
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4a:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter r0 = (com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter) r0
            com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView r1 = r0.l
            if (r1 == 0) goto L56
            r0 = 0
            r1.setImageDrawable(r0)
        L56:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter r0 = (com.ss.android.ugc.aweme.o.oseekbar.presenter.FramePreviewPresenter) r0
            com.ss.android.ugc.aweme.o.oseekbar.view.RoundImageView r1 = r0.l
            if (r1 == 0) goto L47
            r0 = 8
            r1.setVisibility(r0)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS24S0100001_29.invoke$0(kotlin.jvm.internal.ALambdaS24S0100001_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0100001_29 aLambdaS24S0100001_29, Object obj) {
        Bitmap bitmap;
        C1399070mP0 c1399070mP0 = (C1399070mP0) obj;
        if (c1399070mP0 != null && (bitmap = c1399070mP0.LIZ) != null) {
            RoundImageView roundImageView = ((FramePreviewPresenter) aLambdaS24S0100001_29.l0).l;
            if (roundImageView != null) {
                roundImageView.setVisibility(0);
            }
            RoundImageView roundImageView2 = ((FramePreviewPresenter) aLambdaS24S0100001_29.l0).l;
            if (roundImageView2 != null) {
                roundImageView2.setProgress(aLambdaS24S0100001_29.f1);
            }
            FramePreviewPresenter framePreviewPresenter = (FramePreviewPresenter) aLambdaS24S0100001_29.l0;
            RoundImageView roundImageView3 = framePreviewPresenter.l;
            if (roundImageView3 != null) {
                roundImageView3.setUseThumbSeekBar(framePreviewPresenter.h.j);
            }
            RoundImageView roundImageView4 = ((FramePreviewPresenter) aLambdaS24S0100001_29.l0).l;
            if (roundImageView4 != null) {
                roundImageView4.setImageBitmap(bitmap);
            }
        } else {
            RoundImageView roundImageView5 = ((FramePreviewPresenter) aLambdaS24S0100001_29.l0).l;
            if (roundImageView5 != null) {
                roundImageView5.setImageDrawable(null);
            }
            RoundImageView roundImageView6 = ((FramePreviewPresenter) aLambdaS24S0100001_29.l0).l;
            if (roundImageView6 != null) {
                roundImageView6.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0100001_29(FramePreviewPresenter framePreviewPresenter, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = framePreviewPresenter;
        this.f1 = f;
    }
}
