package com.ss.android.ugc.aweme.location.permission.bottombarv2;

import X.AbstractC1535220pwb;
import X.C1535730pxQ;
import android.net.Uri;
import com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes26.dex */
public final class PoiAnnixLifeCycleService implements IAnnieXLifecycleConfigService {
    public final String a = "PoiAnnixLifeCycleService";

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService
    public final void LJJIJIIJI() {
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService
    public final AbstractC1535220pwb LJJJJI(Uri uri) {
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService
    public final C1535730pxQ LJJIJL() {
        return new C1535730pxQ() { // from class: X.0pxK
            @Override // X.C1535730pxQ
            public final void LIZ(IContainer iContainer) {
                String containerId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDestroy: ");
                String bid = null;
                if (iContainer != null) {
                    containerId = iContainer.getContainerId();
                } else {
                    containerId = null;
                }
                sb.append(containerId);
                sb.append("    ");
                if (iContainer != null) {
                    bid = iContainer.getBid();
                }
                sb.append(bid);
                StringBuilderCache.release(sb);
                if (iContainer != null) {
                    EventBusWrapper.post(new C1536040pxv(iContainer.getBid(), iContainer.getContainerId(), 6));
                }
            }

            @Override // X.C1535730pxQ
            public final void LIZIZ(IContainer iContainer) {
                String containerId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart: ");
                String bid = null;
                if (iContainer != null) {
                    containerId = iContainer.getContainerId();
                } else {
                    containerId = null;
                }
                sb.append(containerId);
                sb.append("    ");
                if (iContainer != null) {
                    bid = iContainer.getBid();
                }
                sb.append(bid);
                StringBuilderCache.release(sb);
                if (iContainer != null) {
                    EventBusWrapper.post(new C1536040pxv(iContainer.getBid(), iContainer.getContainerId(), 2));
                }
            }
        };
    }
}
