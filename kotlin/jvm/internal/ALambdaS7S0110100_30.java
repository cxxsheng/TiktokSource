package kotlin.jvm.internal;

import X.C1465310o7q;
import X.C1467150oAo;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ALambdaS7S0110100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0110100_30 aLambdaS7S0110100_30, Object obj) {
        Bitmap snapshot = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        C1465310o7q.LJFF("GameCastAbility", "get snapshot success");
        final long j = aLambdaS7S0110100_30.j2;
        final C1467150oAo c1467150oAo = (C1467150oAo) aLambdaS7S0110100_30.l0;
        final boolean z = aLambdaS7S0110100_30.z1;
        new LiveBlurProcessor(2, ScreenUtils.getScreenWidth() / ScreenUtils.getScreenHeight(), new LiveBlurProcessor.ProcessorListener() { // from class: X.0oB0
            @Override // com.bytedance.android.livesdk.utils.LiveBlurProcessor.ProcessorListener
            public final void processorFinish(Object obj2) {
                C1465310o7q.LJFF("GameCastAbility", "get blur bitmap, duration=", Long.valueOf(System.currentTimeMillis() - j));
                if (obj2 != null) {
                    c1467150oAo.LIZLLL((Bitmap) obj2, z);
                }
            }
        }).process(snapshot, new PlatformBitmapFactory() { // from class: X.0wEH
            @Override // com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory
            public final CloseableReference<Bitmap> createBitmapInternal(int i, int i2, Bitmap.Config config) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                CloseableReference<Bitmap> closeableReferenceOf = CloseableReference.of(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new ResourceReleaser() { // from class: X.0wEI
                    @Override // com.facebook.common.references.ResourceReleaser
                    public final /* bridge */ /* synthetic */ void release(Object obj2) {
                    }
                });
                Intrinsics.checkNotNullExpressionValue(closeableReferenceOf, "of(...)");
                return closeableReferenceOf;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS7S0110100_30 r13, java.lang.Object r14) {
        /*
            X.12M5 r14 = (X.C12M5) r14
            java.lang.String r0 = "resp"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            DATA r0 = r14.LIZJ
            com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisibleResponseV2 r0 = (com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisibleResponseV2) r0
            com.bytedance.android.livesdk.message.model.AudienceEntranceInfo r1 = r0.a
            r11 = 0
            if (r1 == 0) goto L4b
            boolean r0 = r13.z1
            X.0o8g r3 = X.C1468340oCj.LIZ(r1, r0)
        L16:
            DATA r0 = r14.LIZJ
            com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisibleResponseV2 r0 = (com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisibleResponseV2) r0
            com.bytedance.android.livesdk.message.model.AudienceEntranceInfo r0 = r0.a
            if (r0 == 0) goto L49
            int r0 = r0.q
            r2 = 1
            if (r0 != r2) goto L49
        L23:
            java.lang.Object r0 = r13.l0
            com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior r0 = (com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior) r0
            X.0o6O r4 = r0.LIZJ(r3)
            java.lang.Object r0 = r13.l0
            com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior r0 = (com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior) r0
            X.0o8M r5 = r0.LIZLLL()
            r6 = 0
            r7 = r2 ^ 1
            r8 = 1
            long r9 = android.os.SystemClock.elapsedRealtime()
            long r0 = r13.j2
            long r9 = r9 - r0
            java.lang.String r13 = r14.logId
            r14 = 192(0xc0, float:2.69E-43)
            r12 = r11
            com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils.LJFF(r4, r5, r6, r7, r8, r9, r11, r12, r13, r14)
            if (r2 != 0) goto L4d
            return r11
        L49:
            r2 = 0
            goto L23
        L4b:
            r3 = r11
            goto L16
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S0110100_30.invoke$0(kotlin.jvm.internal.ALambdaS7S0110100_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0110100_30(long j, C1467150oAo c1467150oAo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = c1467150oAo;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0110100_30(boolean z, AudienceInteractPlayBehavior audienceInteractPlayBehavior, long j, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = audienceInteractPlayBehavior;
        this.j2 = j;
    }
}
