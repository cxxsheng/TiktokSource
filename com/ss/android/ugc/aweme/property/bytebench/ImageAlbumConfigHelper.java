package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787420wVN;
import X.InterfaceC1778310wGg;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ImageAlbumConfigHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImageAlbumConfigHelper$imageAlbumConfigurationApi$2) new Function0<ImageAlbumConfiguration>() { // from class: com.ss.android.ugc.aweme.property.bytebench.ImageAlbumConfigHelper$imageAlbumConfigurationApi$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ImageAlbumConfiguration invoke() {
            InterfaceC1778310wGg interfaceC1778310wGgLIZ;
            C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
            if (c1787420wVNLIZJ == null || (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) == null) {
                return null;
            }
            return (ImageAlbumConfiguration) interfaceC1778310wGgLIZ.LIZLLL(ImageAlbumConfiguration.class);
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Integer] */
    public static int LIZ() {
        int iGlMaxTextureSize;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ImageAlbumConfiguration imageAlbumConfiguration = (ImageAlbumConfiguration) LIZ.getValue();
            if (imageAlbumConfiguration != null) {
                iGlMaxTextureSize = imageAlbumConfiguration.glMaxTextureSize();
            } else {
                iGlMaxTextureSize = 0;
            }
            callResult.value = Integer.valueOf(iGlMaxTextureSize);
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        if (iIntValue <= 0) {
            return 4096;
        }
        return iIntValue;
    }
}
