package com.bytedance.forest.utils.io;

import X.AbstractC1530860ppZ;
import X.C1530790ppS;
import X.C1530850ppY;
import X.InterfaceC1531120ppz;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import java.io.InputStream;

/* loaded from: classes26.dex */
public final class ForestWebStreamingBuffer extends ForestBuffer {
    @Override // com.bytedance.forest.model.ForestBuffer, X.AbstractC1530570pp6
    public InputStream provideInputStream(Response response) {
        if (response.LJIILLIIL.getScene() == Scene.WEB_MAIN_DOCUMENT && response.LJIILLIIL.getStreamingLoad() && !isCacheReady$forest_release() && AbstractC1530860ppZ.initCache$forest_release$default(this, null, 1, null)) {
            response.LJIILIIL = true;
            return new C1530790ppS(this, response);
        }
        return super.provideInputStream(response);
    }

    public ForestWebStreamingBuffer(InterfaceC1531120ppz interfaceC1531120ppz, C1530850ppY c1530850ppY) {
        super(interfaceC1531120ppz, c1530850ppY);
    }
}
