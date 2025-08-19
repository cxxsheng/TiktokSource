package com.bytedance.timon.douyin;

import X.C0ITF;
import X.C0ITG;
import X.C1244540iNl;
import X.C1245210iOq;
import android.content.Context;
import com.bytedance.helios.api.consumer.BPEAInfo;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public final class ALogSystem implements TimonSystem {
    public final Context LIZ;
    public ALog.LogInstance LIZIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ALogSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    public ALogSystem(Context context) {
        this.LIZ = context;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(final TimonEntity timonEntity) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(PrivacyEvent.class);
        C0ITF c0itf = null;
        if (!(c0itfLIZIZ instanceof PrivacyEvent)) {
            c0itfLIZIZ = null;
        }
        final PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZIZ;
        C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
        if (c0itfLIZIZ2 instanceof C1245210iOq) {
            c0itf = c0itfLIZIZ2;
        }
        final C1245210iOq c1245210iOq = (C1245210iOq) c0itf;
        if (privacyEvent != null) {
            if (privacyEvent.LIZJ().contains("location") || privacyEvent.LIZJ().contains(UGCMonitor.TYPE_VIDEO) || privacyEvent.LIZJ().contains("audio")) {
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.timon.douyin.ALogSystem$preInvoke$$inlined$run$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String certToken;
                        boolean z;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("apiId: ");
                        sb2.append(privacyEvent.LJI());
                        sb2.append(", ");
                        sb2.append("apiName: ");
                        sb2.append(privacyEvent.LJIIIIZZ());
                        sb2.append(", ");
                        sb2.append("certToken: ");
                        BPEAInfo bPEAInfoLIZIZ = privacyEvent.LIZIZ();
                        String entryToken = null;
                        if (bPEAInfoLIZIZ != null) {
                            certToken = bPEAInfoLIZIZ.getCertToken();
                        } else {
                            certToken = null;
                        }
                        sb2.append(certToken);
                        sb2.append(", ");
                        sb2.append("entryToken: ");
                        BPEAInfo bPEAInfoLIZIZ2 = privacyEvent.LIZIZ();
                        if (bPEAInfoLIZIZ2 != null) {
                            entryToken = bPEAInfoLIZIZ2.getEntryToken();
                        }
                        sb2.append(entryToken);
                        sb2.append(", ");
                        sb2.append("isIntercept: ");
                        C1245210iOq c1245210iOq2 = c1245210iOq;
                        if (c1245210iOq2 != null) {
                            z = c1245210iOq2.a;
                        } else {
                            z = false;
                        }
                        sb2.append(z);
                        sb2.append(", ");
                        sb2.append("warningTypes: ");
                        sb2.append(privacyEvent.LJIJJLI());
                        sb.append(StringBuilderCache.release(sb2));
                        ALogSystem aLogSystem = this;
                        if (aLogSystem.LIZIZ == null) {
                            ALogConfig.Builder builder = new ALogConfig.Builder(aLogSystem.LIZ);
                            builder.setMaxDirSize(2097152);
                            builder.LJ = 1048576;
                            aLogSystem.LIZIZ = ALog.createInstance("privacy", builder.build());
                        }
                        ALog.LogInstance logInstance = aLogSystem.LIZIZ;
                        if (logInstance != null) {
                            logInstance.i("ALogSystem", sb.toString());
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (C1244540iNl.LIZ) {
                    C0ITG.LIZ(timonEntity, function0);
                    return true;
                }
                function0.invoke();
                return true;
            }
            return true;
        }
        return true;
    }
}
