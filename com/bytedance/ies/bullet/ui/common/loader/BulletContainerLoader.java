package com.bytedance.ies.bullet.ui.common.loader;

import X.C1161080gD9;
import X.C1170120gRj;
import X.C1509930pHo;
import X.C1512050pLE;
import X.C1526470piU;
import X.InterfaceC1161110gDC;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletSchemeContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.RLReportController;
import com.bytedance.ies.bullet.core.common.DebugConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.SessionInfo;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletContainerLoader implements IServiceToken {
    public final IServiceContext a;
    public KitType b;
    public String c;
    public IKitViewService d;
    public boolean e;

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final String getBid() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final IServiceContext getServiceContext() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final Map<Class<?>, Object> getAllDependency() {
        return IServiceToken.DefaultImpls.getAllDependency(this);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final <T> T getDependency(Class<T> cls) {
        return (T) IServiceToken.DefaultImpls.getDependency(this, cls);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final <T extends IBulletService> T getService(Class<T> cls) {
        return (T) IServiceToken.DefaultImpls.getService(this, cls);
    }

    public final boolean LIZ(KitType kitType) {
        int i = C1170120gRj.LIZ[kitType.ordinal()];
        if (i != 1) {
            if (i != 2 || IServiceToken.DefaultImpls.getService(this, IWebKitService.class) == null) {
                return false;
            }
        } else if (IServiceToken.DefaultImpls.getService(this, ILynxKitService.class) == null) {
            return false;
        }
        return true;
    }

    public final KitType LIZLLL(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1772600516) {
                if (iHashCode != 3213448) {
                    if (iHashCode == 99617003 && scheme.equals("https")) {
                        return KitType.WEB;
                    }
                } else if (scheme.equals("http")) {
                    return KitType.WEB;
                }
            } else if (scheme.equals("lynxview")) {
                return KitType.LYNX;
            }
        }
        return KitType.UNKNOWN;
    }

    public BulletContainerLoader(IServiceContext context, String bid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.a = context;
        this.b = KitType.UNKNOWN;
        this.c = bid;
    }

    public final IKitViewService LJ(String str, KitType kitType) {
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        if (IConditionCallKt.enableAnnieXBulletFallback()) {
            IKitViewService iKitViewService = this.d;
            if (iKitViewService != null && !this.e) {
                return iKitViewService;
            }
        } else {
            IKitViewService iKitViewService2 = this.d;
            if (iKitViewService2 != null) {
                return iKitViewService2;
            }
        }
        IKitViewService iKitViewServiceCreateKitView = null;
        if (kitType == KitType.LYNX && str != null) {
            ILynxKitService iLynxKitService = (ILynxKitService) IServiceToken.DefaultImpls.getService(this, ILynxKitService.class);
            if (iLynxKitService != null) {
                iKitViewServiceCreateKitView = iLynxKitService.createKitViewWithSessionId(str, this);
            }
            this.d = iKitViewServiceCreateKitView;
        } else if (kitType == KitType.WEB) {
            if (str != null) {
                IWebKitService iWebKitService = (IWebKitService) IServiceToken.DefaultImpls.getService(this, IWebKitService.class);
                if (iWebKitService != null) {
                    iKitViewServiceCreateKitView = iWebKitService.createKitViewWithSessionId(str, this);
                }
            } else {
                IKitService iKitService = (IKitService) IServiceToken.DefaultImpls.getService(this, IWebKitService.class);
                if (iKitService != null) {
                    iKitViewServiceCreateKitView = iKitService.createKitView(this);
                }
            }
            this.d = iKitViewServiceCreateKitView;
        }
        return this.d;
    }

    public final void LJFF(BulletContext context, Uri uri, Bundle bundle, IBulletLifeCycle lifeCycle) {
        IServiceContext serviceContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        RLReportController.INSTANCE.initRLConfig(this.c);
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(context.getSessionId());
        DebugConfig debugConfig = DebugConfig.INSTANCE;
        String str = this.c;
        debugConfig.getClass();
        DebugInfo debugInfoLIZ = DebugConfig.LIZ(str);
        context.setBid(this.c);
        contextProviderFactoryLIZ.registerWeakHolder(DebugInfo.class, debugInfoLIZ);
        if (!context.getUseCardMode()) {
            context.getMonitorCallback().LJJIII("lynx_install_dynamic_feature", new ALambdaS862S0100000_31(this, 212));
        }
        Uri value = new UrlParam(context.getSchemaModelUnion().LIZ, "url").getValue();
        List<String> listEmptyList = (List) new C1512050pLE(context.getSchemaModelUnion().LIZ, "packages", null).getValue();
        IServiceContext serviceContext2 = context.getServiceContext();
        if (serviceContext2 != null) {
            serviceContext2.putDependency(SessionInfo.class, new SessionInfo(context.getSessionId()));
        }
        if (value != null) {
            String value2 = new StringParam(context.getSchemaModelUnion().LIZ, "prefix", null).getValue();
            if (value2 != null && (!TextUtils.isEmpty(value2)) && (serviceContext = context.getServiceContext()) != null) {
                serviceContext.putDependency(C1526470piU.class, new C1526470piU(value2));
            }
            BulletSchemeContext schemeContext = context.getSchemeContext();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            schemeContext.LIZIZ = listEmptyList;
            if (!context.getUseCardMode() && IServiceToken.DefaultImpls.getService(this, InterfaceC1161110gDC.class) != null) {
                InterfaceC1161110gDC interfaceC1161110gDC = (InterfaceC1161110gDC) IServiceToken.DefaultImpls.getService(this, InterfaceC1161110gDC.class);
                if (interfaceC1161110gDC != null) {
                    context.getContainerContext().LJIILIIL.setDuration(System.currentTimeMillis());
                    context.getContainerContext().LJIILIIL.setLoaderTasksReady(Boolean.FALSE);
                    interfaceC1161110gDC.LJJI(context, new C1161080gD9(context, this, value, bundle, lifeCycle));
                }
            } else {
                LIZJ(context, value, bundle, lifeCycle);
            }
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        lifeCycle.onLoadFail(uri, new Throwable("container_error: uri parse failed"));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.bytedance.ies.bullet.core.BulletContext r21, android.net.Uri r22, final android.os.Bundle r23, final com.bytedance.ies.bullet.core.IBulletLifeCycle r24) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.loader.BulletContainerLoader.LIZJ(com.bytedance.ies.bullet.core.BulletContext, android.net.Uri, android.os.Bundle, com.bytedance.ies.bullet.core.IBulletLifeCycle):void");
    }

    public final void LIZIZ(BulletContext bulletContext, Bundle bundle, Uri uri, KitType kitType, Throwable th, IBulletLifeCycle iBulletLifeCycle) {
        Uri value;
        String message;
        String message2;
        String message3;
        if (LIZLLL(uri) == KitType.WEB) {
            value = null;
        } else {
            value = new UrlParam(bulletContext.getSchemaModelUnion().LIZ, "fallback_url").getValue();
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String sessionId = bulletContext.getSessionId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fallback triggered reason: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(". origin_url:");
        sb.append(uri);
        sb.append(", fallbackUri= ");
        sb.append(value);
        bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "XView", LogLevel.W);
        if (value != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(kitType);
            sb2.append(" load failed,message=");
            if (th != null) {
                message3 = th.getMessage();
            } else {
                message3 = null;
            }
            sb2.append(message3);
            iBulletLifeCycle.onFallback(value, new Throwable(StringBuilderCache.release(sb2)));
            this.e = true;
            LIZJ(bulletContext, value, bundle, iBulletLifeCycle);
            SLMonitorCompat.LJIIJJI(SLMonitorCompat.LIZ, bulletContext.getSessionId(), value.toString(), null, 4);
            return;
        }
        if (th == null || (message2 = th.getMessage()) == null) {
            message2 = "fall back failed";
        }
        iBulletLifeCycle.onLoadFail(uri, new Throwable(message2));
    }
}
