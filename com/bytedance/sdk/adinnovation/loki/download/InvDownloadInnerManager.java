package com.bytedance.sdk.adinnovation.loki.download;

import X.C1561350qck;
import X.InterfaceC1561360qcl;
import android.util.Pair;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public final class InvDownloadInnerManager {
    public InterfaceC1561360qcl LIZ;
    public final C1561350qck LIZIZ = new GeckoUpdateListener() { // from class: X.0qck
        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onActivateSuccess(UpdatePackage updatePackage) {
            String channel;
            super.onActivateSuccess(updatePackage);
            InterfaceC1561360qcl interfaceC1561360qcl = this.LIZ.LIZ;
            if (interfaceC1561360qcl != null) {
                if (updatePackage != null) {
                    channel = updatePackage.getChannel();
                } else {
                    channel = null;
                }
                interfaceC1561360qcl.LIZLLL(channel);
            }
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onDownloadSuccess(UpdatePackage updatePackage) {
            String channel;
            super.onDownloadSuccess(updatePackage);
            InterfaceC1561360qcl interfaceC1561360qcl = this.LIZ.LIZ;
            if (interfaceC1561360qcl != null) {
                if (updatePackage != null) {
                    channel = updatePackage.getChannel();
                    updatePackage.getStatisticModel();
                } else {
                    channel = null;
                }
                interfaceC1561360qcl.LJ(channel);
            }
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onUpdateStart(UpdatePackage updatePackage) {
            String channel;
            super.onUpdateStart(updatePackage);
            InterfaceC1561360qcl interfaceC1561360qcl = this.LIZ.LIZ;
            if (interfaceC1561360qcl != null) {
                if (updatePackage != null) {
                    channel = updatePackage.getChannel();
                } else {
                    channel = null;
                }
                interfaceC1561360qcl.LIZIZ(channel);
            }
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
            super.onCheckServerVersionFail(map, th);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
            super.onCheckServerVersionSuccess(map, map2);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
            String channel;
            super.onActivateFail(updatePackage, th);
            InterfaceC1561360qcl interfaceC1561360qcl = this.LIZ.LIZ;
            if (interfaceC1561360qcl != null) {
                String message = null;
                if (updatePackage != null) {
                    channel = updatePackage.getChannel();
                } else {
                    channel = null;
                }
                if (th != null) {
                    message = th.getMessage();
                }
                interfaceC1561360qcl.LIZ(channel, message);
            }
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
            String channel;
            super.onDownloadFail(updatePackage, th);
            InterfaceC1561360qcl interfaceC1561360qcl = this.LIZ.LIZ;
            if (interfaceC1561360qcl != null) {
                String message = null;
                if (updatePackage != null) {
                    channel = updatePackage.getChannel();
                } else {
                    channel = null;
                }
                if (th != null) {
                    message = th.getMessage();
                }
                interfaceC1561360qcl.LIZJ(channel, message);
            }
        }
    };
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 254));
}
