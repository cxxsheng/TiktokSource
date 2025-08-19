package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadAuthKeyConfigV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes5.dex */
public class ALambdaS5S0111000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0111000_12 aLambdaS5S0111000_12, Object obj) {
        boolean z;
        UploadAuthKeyConfigV2 uploadAuthKeyConfigV2 = (UploadAuthKeyConfigV2) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAuthKey type:");
        sb.append(aLambdaS5S0111000_12.i2);
        sb.append(" success, forceFetch:");
        sb.append(aLambdaS5S0111000_12.z1);
        sb.append(' ');
        if (uploadAuthKeyConfigV2 != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        IMLog.i("UploadAuthKeyPreloadServiceLogical", StringBuilderCache.release(sb));
        ExtensionsKt.LIZLLL((CancellableContinuation) aLambdaS5S0111000_12.l0, uploadAuthKeyConfigV2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0111000_12 aLambdaS5S0111000_12, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAuthKey type:");
        sb.append(aLambdaS5S0111000_12.i2);
        sb.append(" failed, forceFetch: ");
        sb.append(aLambdaS5S0111000_12.z1);
        sb.append(' ');
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        IMLog.i("UploadAuthKeyPreloadServiceLogical", StringBuilderCache.release(sb));
        ExtensionsKt.LIZLLL((CancellableContinuation) aLambdaS5S0111000_12.l0, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS5S0111000_12 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.services.composer.edit.StickerDsl r4 = (com.ss.android.ugc.aweme.services.composer.edit.StickerDsl) r4
            java.lang.String r0 = "$this$stickers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r3.z1
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean r0 = X.C0LEE.LIZJ()
            X.0LCW r0 = r0.getMultiImageConfig()
            r1 = 0
            if (r0 == 0) goto L7d
            java.util.List r2 = r0.LIZJ()
        L1a:
            int r0 = r3.i2
            if (r0 <= 0) goto L37
            com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean r0 = X.C0LEE.LIZJ()
            X.0LCW r0 = r0.getMultiImageConfig()
            if (r0 == 0) goto L2c
            java.lang.String r1 = r0.LIZ()
        L2c:
            java.lang.String r0 = "first"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L37
        L34:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L37:
            r1 = 1
            if (r2 == 0) goto L34
            java.lang.String r0 = "custom"
            boolean r0 = r2.contains(r0)
            if (r0 != r1) goto L4b
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZ(r4, r0)
            if (r2 == 0) goto L34
        L4b:
            java.lang.String r0 = "hashtag"
            boolean r0 = r2.contains(r0)
            if (r0 != r1) goto L5c
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZIZ(r4, r0)
            if (r2 == 0) goto L34
        L5c:
            java.lang.String r0 = "mention"
            boolean r0 = r2.contains(r0)
            if (r0 != r1) goto L6d
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZJ(r4, r0)
            if (r2 == 0) goto L34
        L6d:
            java.lang.String r0 = "poi"
            boolean r0 = r2.contains(r0)
            if (r0 != r1) goto L34
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZLLL(r4, r0)
            goto L34
        L7d:
            r2 = r1
            goto L1a
        L7f:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZ(r4, r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZIZ(r4, r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZJ(r4, r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r0
            com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt.LIZLLL(r4, r0)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S0111000_12.invoke$2(kotlin.jvm.internal.ALambdaS5S0111000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0111000_12(int i, int i2, boolean z, CancellableContinuation<? super UploadAuthKeyConfigV2> cancellableContinuation) {
        super(1);
        this.$t = cancellableContinuation;
        this.i2 = i;
        this.z1 = i2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0111000_12(boolean z, int i, ShareDataWrapService shareDataWrapService, int i2) {
        super(1);
        this.$t = i2;
        this.z1 = z;
        this.i2 = i;
        this.l0 = shareDataWrapService;
    }
}
