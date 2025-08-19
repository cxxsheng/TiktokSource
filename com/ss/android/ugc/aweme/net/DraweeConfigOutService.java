package com.ss.android.ugc.aweme.net;

import X.C1878550ysM;
import X.C1878560ysN;
import X.C1886880z5n;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.facebook.common.internal.Supplier;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilderSupplier;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.fackbook.drawee.IDraweeConfigOutService;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoLazyInit;

/* loaded from: classes32.dex */
public class DraweeConfigOutService implements IDraweeConfigOutService {
    public static volatile DraweeConfigOutService LIZ;

    public static DraweeConfigOutService LIZIZ() {
        if (LIZ == null) {
            synchronized (DraweeConfigOutService.class) {
                if (LIZ == null) {
                    LIZ = new DraweeConfigOutService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.fackbook.drawee.IDraweeConfigOutService
    public final Supplier<? extends AbstractDraweeControllerBuilder<?, ?, ?, ?>> LIZ() {
        if (!ABFrescoLazyInit.LIZ()) {
            return null;
        }
        C1878550ysM c1878550ysM = new C1878550ysM();
        c1878550ysM.LIZ(new C1886880z5n());
        return new PipelineDraweeControllerBuilderSupplier(AppContextManager.INSTANCE.getApplicationContext(), new C1878560ysN(c1878550ysM));
    }
}
