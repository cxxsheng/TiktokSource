package com.bytedance.bdp.appbase.service.protocol.canvas;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class CanvasServiceCn extends ContextService<BdpAppContext> {

    /* loaded from: classes30.dex */
    public interface CanvasCallback {
        void onFail(Exception exc);

        void onSuccess(EngineType engineType);

        public enum EngineType {
            SONIC("sonic"),
            HELIUM("helium"),
            KRYPTON("krypton");

            public final String type;

            public final String getType() {
                return this.type;
            }

            @Override // java.lang.Enum
            public String toString() {
                return this.type;
            }

            EngineType(String str) {
                this.type = str;
            }
        }
    }

    public abstract void createCanvasEnvSync(CanvasCallback canvasCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasServiceCn(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
