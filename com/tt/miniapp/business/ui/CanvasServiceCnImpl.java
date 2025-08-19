package com.tt.miniapp.business.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CanvasServiceCnImpl extends CanvasServiceCn {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CanvasRenderEngineType.values().length];
            try {
                iArr[CanvasRenderEngineType.SONIC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.ui.CanvasServiceCnImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[CanvasRenderEngineType.KRYPTON.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.bu.ui.CanvasServiceCnImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasServiceCnImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn
    public void createCanvasEnvSync(final CanvasServiceCn.CanvasCallback canvasCallback) {
        CanvasServiceCn.CanvasCallback.EngineType engineType;
        Intrinsics.checkNotNullParameter(canvasCallback, "canvasCallback");
        final AbsCanvasRenderer canvasRender = ((CanvasRendererService) getAppContext().getService(CanvasRendererService.class)).getCanvasRender(null);
        if (canvasRender.isEngineReady()) {
            int i = WhenMappings.$EnumSwitchMapping$0[canvasRender.engineType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    engineType = CanvasServiceCn.CanvasCallback.EngineType.KRYPTON;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                engineType = CanvasServiceCn.CanvasCallback.EngineType.SONIC;
            }
            canvasCallback.onSuccess(engineType);
            return;
        }
        canvasRender.init(new AbsCanvasRenderer.OnInitListener() { // from class: com.tt.miniapp.business.ui.CanvasServiceCnImpl.createCanvasEnvSync.1

            /* renamed from: com.tt.miniapp.business.ui.CanvasServiceCnImpl$createCanvasEnvSync$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CanvasRenderEngineType.values().length];
                    try {
                        iArr[CanvasRenderEngineType.SONIC.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.bu.ui.CanvasServiceCnImpl$createCanvasEnvSync$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[CanvasRenderEngineType.KRYPTON.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.bu.ui.CanvasServiceCnImpl$createCanvasEnvSync$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
            public void onSuccess() {
                CanvasServiceCn.CanvasCallback.EngineType engineType2;
                int i2 = WhenMappings.$EnumSwitchMapping$0[canvasRender.engineType().ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        engineType2 = CanvasServiceCn.CanvasCallback.EngineType.KRYPTON;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    engineType2 = CanvasServiceCn.CanvasCallback.EngineType.SONIC;
                }
                canvasCallback.onSuccess(engineType2);
            }

            @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.OnInitListener
            public void onFail(Exception reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                canvasCallback.onFail(reason);
            }
        });
    }
}
