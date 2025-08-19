package com.bytedance.ies.ugc.aweme.cube.delegate;

import X.C1509930pHo;
import X.C1526580pif;
import X.C1527310pjq;
import X.C1527340pjt;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use CubeInstance instead")
/* loaded from: classes26.dex */
public final class PoiLynxDelegate extends DefaultLynxDelegate {
    public final Context ctx;
    public Map<String, Object> customGlobalProps;
    public LynxBDXBridge lynxBDXBridge;
    public final C1526580pif lynxKitInitParams;
    public final C1527310pjq lynxRenderCallback;

    public final Context getCtx() {
        return this.ctx;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate
    public LynxBDXBridge getLynxBDXBridge() {
        return this.lynxBDXBridge;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public C1527310pjq provideRenderCallback() {
        return this.lynxRenderCallback;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public Map<String, C1527340pjt> createLynxModule() {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public C1526580pif provideLynxInitParams() {
        C1526580pif c1526580pif = this.lynxKitInitParams;
        if (c1526580pif == null) {
            return new C1526580pif();
        }
        return c1526580pif;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public Map<String, Object> generateGlobalProps() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(super.generateGlobalProps());
        linkedHashMap.putAll(this.customGlobalProps);
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate
    public void setLynxBDXBridge(LynxBDXBridge lynxBDXBridge) {
        this.lynxBDXBridge = lynxBDXBridge;
    }

    public final void putCustomGlobalProps(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        this.customGlobalProps.putAll(props);
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public void release(IKitViewService kitViewService) {
        LynxBDXBridge lynxBDXBridge;
        Intrinsics.checkNotNullParameter(kitViewService, "kitViewService");
        super.release(kitViewService);
        if (!CubeSettings.LIZ() && (lynxBDXBridge = getLynxBDXBridge()) != null) {
            lynxBDXBridge.release();
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public void injectLynxBuilder(LynxViewBuilder viewBuilder) {
        String str;
        Intrinsics.checkNotNullParameter(viewBuilder, "viewBuilder");
        C1526580pif c1526580pif = this.lynxKitInitParams;
        if (c1526580pif == null || (str = c1526580pif.LJIJJ) == null) {
            str = "";
        }
        setLynxBDXBridge(new LynxBDXBridge(this.ctx, str));
        LynxBDXBridge lynxBDXBridge = getLynxBDXBridge();
        if (lynxBDXBridge != null) {
            lynxBDXBridge.LJI(viewBuilder);
        }
    }

    @Override // com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate, X.AbstractC1526910pjC
    public void onLynxViewCreated(View view) {
        String str;
        List<MethodFinder> listCreateMethodFinder;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof LynxView) {
            C1526580pif c1526580pif = this.lynxKitInitParams;
            if (c1526580pif == null || (str = c1526580pif.LJIJJ) == null) {
                str = "";
            }
            ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(str);
            IBridgeService iBridgeService = (IBridgeService) getService().getService(IBridgeService.class);
            if (iBridgeService != null && (listCreateMethodFinder = iBridgeService.createMethodFinder(contextProviderFactoryLIZ)) != null) {
                for (MethodFinder methodFinder : listCreateMethodFinder) {
                    LynxBDXBridge lynxBDXBridge = getLynxBDXBridge();
                    if (lynxBDXBridge != null) {
                        lynxBDXBridge.addCustomMethodFinder(methodFinder);
                    }
                }
            }
            LynxBDXBridge lynxBDXBridge2 = getLynxBDXBridge();
            if (lynxBDXBridge2 != null) {
                lynxBDXBridge2.LIZLLL((LynxView) view);
            }
            LynxBDXBridge lynxBDXBridge3 = getLynxBDXBridge();
            if (lynxBDXBridge3 != null) {
                lynxBDXBridge3.registerService(ContextProviderFactory.class, contextProviderFactoryLIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiLynxDelegate(Context ctx, BaseBulletService service, IServiceToken context, C1526580pif c1526580pif, C1527310pjq lynxRenderCallback) {
        super(service, context);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxRenderCallback, "lynxRenderCallback");
        this.ctx = ctx;
        this.lynxKitInitParams = c1526580pif;
        this.lynxRenderCallback = lynxRenderCallback;
        this.customGlobalProps = new LinkedHashMap();
    }
}
