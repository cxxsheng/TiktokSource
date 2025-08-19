package com.bytedance.bdp.app.miniapp.business.security.censor;

import X.InterfaceC2227461Bzx;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class InfoCensorService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class CensorScene {
            public static final /* synthetic */ CensorScene[] $VALUES;
            public static final CensorScene ExitGuideWindowInfo;
            public final long scene = 1;

            public static CensorScene valueOf(String str) {
                return (CensorScene) Enum.valueOf(CensorScene.class, str);
            }

            public static CensorScene[] values() {
                return (CensorScene[]) $VALUES.clone();
            }

            public final long getScene() {
                return this.scene;
            }

            static {
                CensorScene censorScene = new CensorScene();
                ExitGuideWindowInfo = censorScene;
                $VALUES = new CensorScene[]{censorScene};
            }
        }
    }

    public abstract void censorInfo(Companion.CensorScene censorScene, List<String> list, List<String> list2, InterfaceC2227461Bzx interfaceC2227461Bzx);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoCensorService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
