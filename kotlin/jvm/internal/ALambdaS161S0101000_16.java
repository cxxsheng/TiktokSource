package kotlin.jvm.internal;

import X.InterfaceC679930Qey;
import X.InterfaceC705330Req;
import com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS161S0101000_16 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS161S0101000_16 aLambdaS161S0101000_16) {
        InterfaceC705330Req interfaceC705330Req = ((SessionEventDispatcherWrapper) aLambdaS161S0101000_16.l0).LIZIZ;
        if (interfaceC705330Req != null) {
            interfaceC705330Req.LJII(aLambdaS161S0101000_16.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS161S0101000_16 aLambdaS161S0101000_16) {
        InterfaceC705330Req interfaceC705330Req = ((SessionEventDispatcherWrapper) aLambdaS161S0101000_16.l0).LIZIZ;
        if (interfaceC705330Req != null) {
            interfaceC705330Req.LIZIZ(aLambdaS161S0101000_16.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS161S0101000_16 aLambdaS161S0101000_16) {
        InterfaceC679930Qey interfaceC679930Qey = ((InfiniChosenResultImpl) aLambdaS161S0101000_16.l0).f;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.T1(aLambdaS161S0101000_16.i1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS161S0101000_16 r6) {
        /*
            java.util.List<java.lang.String> r0 = X.C0QNH.LIZ
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel r1 = (com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel) r1
            int r3 = r6.i1
            boolean r0 = com.ss.android.ugc.aweme.album.settings.ILAReverseExp.LIZ()
            r6 = 0
            if (r0 != 0) goto L2e
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            boolean r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L2d
            if (r1 == 0) goto L33
            java.lang.Integer r0 = r1.getSearchBarScanLimit()
            if (r0 == 0) goto L33
            int r1 = r0.intValue()
            if (r1 <= 0) goto L33
            int r0 = com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo.LJ()
            if (r0 < r1) goto L33
        L2d:
            r6 = 1
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L33:
            double r4 = com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo.LIZLLL()
            boolean r0 = com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo.LJFF()
            if (r0 != 0) goto L61
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            double r1 = r0.LJFF()
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L61
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            int r0 = r0.LJ()
            if (r0 <= 0) goto L85
            int r1 = com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo.LIZJ()
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            int r0 = r0.LJ()
            if (r1 < r0) goto L85
        L61:
            boolean r0 = X.C0QQO.LIZIZ(r3)
            if (r0 == 0) goto L70
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            boolean r6 = r0.LIZJ()
            goto L2e
        L70:
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L2e
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L2e
            goto L2d
        L85:
            X.0ybm r3 = X.C1868270ybm.LIZJ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cur scan coverage:"
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = " minCoverage:"
            r2.append(r0)
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            double r0 = r0.LJFF()
            r2.append(r0)
            java.lang.String r0 = " . cur scan count:"
            r2.append(r0)
            int r0 = com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo.LIZJ()
            r2.append(r0)
            java.lang.String r0 = " minCount:"
            r2.append(r0)
            X.0QUJ r0 = com.ss.android.ugc.aweme.property.AlbumSearchConfig.LIZ()
            int r0 = r0.LJ()
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "AlbumSearch"
            r3.LIZIZ(r0, r1)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS161S0101000_16.invoke$3(kotlin.jvm.internal.ALambdaS161S0101000_16):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S0101000_16(InfiniChosenResultImpl infiniChosenResultImpl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = infiniChosenResultImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S0101000_16(AlbumSearchTagModel albumSearchTagModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = albumSearchTagModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S0101000_16(SessionEventDispatcherWrapper sessionEventDispatcherWrapper, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = sessionEventDispatcherWrapper;
        this.i1 = i;
    }
}
