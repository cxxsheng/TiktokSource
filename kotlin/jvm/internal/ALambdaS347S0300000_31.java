package kotlin.jvm.internal;

import X.C1504760p9T;
import X.C1509930pHo;
import X.C1541590q6s;
import X.C1561180qcT;
import X.C1574420qxp;
import X.InterfaceC1565110qio;
import X.InterfaceC21510018zv;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ad.sheo.resource.ResourceResult;
import com.bytedance.android.ad.sheo.resource.SHDefaultResourceLoader;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public class ALambdaS347S0300000_31 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS347S0300000_31 aLambdaS347S0300000_31, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (zBooleanValue) {
            ((InterfaceC21510018zv) aLambdaS347S0300000_31.l2).onEvent(new C1574420qxp(true));
            ((LokiComponentContextHolder) aLambdaS347S0300000_31.l0).LJ.LJIIIIZZ().LJ((InterfaceC21510018zv) aLambdaS347S0300000_31.l2);
            ((InterfaceC1565110qio) aLambdaS347S0300000_31.l1).onSuccess(msg);
        } else {
            ((InterfaceC1565110qio) aLambdaS347S0300000_31.l1).onFailed(0, msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS347S0300000_31 aLambdaS347S0300000_31, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        String cdnUrl = ((SHDefaultResourceLoader.LynxResourceConfig) aLambdaS347S0300000_31.l1).getCdnUrl();
        if (cdnUrl == null || cdnUrl.length() == 0) {
            if (zBooleanValue) {
                Function1 function1 = (Function1) aLambdaS347S0300000_31.l0;
                SHDefaultResourceLoader sHDefaultResourceLoader = (SHDefaultResourceLoader) aLambdaS347S0300000_31.l2;
                function1.invoke(sHDefaultResourceLoader.toResult(sHDefaultResourceLoader.loadGeckoFileStream((SHDefaultResourceLoader.LynxResourceConfig) aLambdaS347S0300000_31.l1), null));
            } else {
                Function1 function12 = (Function1) aLambdaS347S0300000_31.l0;
                SHDefaultResourceLoader sHDefaultResourceLoader2 = (SHDefaultResourceLoader) aLambdaS347S0300000_31.l2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check update failed, msg-info:: ");
                sb.append(str);
                function12.invoke(sHDefaultResourceLoader2.toResult(null, new Exception(StringBuilderCache.release(sb))));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS347S0300000_31 aLambdaS347S0300000_31, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        InputStream inputStreamLoadGeckoFileStream = ((SHDefaultResourceLoader) aLambdaS347S0300000_31.l2).loadGeckoFileStream((SHDefaultResourceLoader.LynxResourceConfig) aLambdaS347S0300000_31.l1);
        if (!zBooleanValue && inputStreamLoadGeckoFileStream == null) {
            Function1 function1 = (Function1) aLambdaS347S0300000_31.l0;
            SHDefaultResourceLoader sHDefaultResourceLoader = (SHDefaultResourceLoader) aLambdaS347S0300000_31.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check update failed, msg-info: ");
            sb.append(str);
            function1.invoke(sHDefaultResourceLoader.toResult(null, new Exception(StringBuilderCache.release(sb))));
        } else {
            ((Function1) aLambdaS347S0300000_31.l0).invoke(((SHDefaultResourceLoader) aLambdaS347S0300000_31.l2).toResult(inputStreamLoadGeckoFileStream, null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS347S0300000_31 aLambdaS347S0300000_31, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        String str2 = ((C1561180qcT) aLambdaS347S0300000_31.l1).LIZLLL;
        if (str2 == null || str2.length() == 0) {
            if (zBooleanValue) {
                ((Function1) aLambdaS347S0300000_31.l0).invoke(ResourceLoader.LJIIIZ(((ResourceLoader) aLambdaS347S0300000_31.l2).LJFF((C1561180qcT) aLambdaS347S0300000_31.l1), null));
            } else {
                Function1 function1 = (Function1) aLambdaS347S0300000_31.l0;
                ResourceLoader resourceLoader = (ResourceLoader) aLambdaS347S0300000_31.l2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check update failed, msg-info:: ");
                sb.append(str);
                Exception exc = new Exception(StringBuilderCache.release(sb));
                resourceLoader.getClass();
                function1.invoke(ResourceLoader.LJIIIZ(null, exc));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS347S0300000_31 aLambdaS347S0300000_31, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        File fileLJFF = ((ResourceLoader) aLambdaS347S0300000_31.l2).LJFF((C1561180qcT) aLambdaS347S0300000_31.l1);
        if (zBooleanValue || (fileLJFF != null && fileLJFF.exists())) {
            Function1 function1 = (Function1) aLambdaS347S0300000_31.l0;
            ((ResourceLoader) aLambdaS347S0300000_31.l2).getClass();
            function1.invoke(ResourceLoader.LJIIIZ(fileLJFF, null));
        } else {
            Function1 function12 = (Function1) aLambdaS347S0300000_31.l0;
            ResourceLoader resourceLoader = (ResourceLoader) aLambdaS347S0300000_31.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check update failed, msg-info: ");
            sb.append(str);
            Exception exc = new Exception(StringBuilderCache.release(sb));
            resourceLoader.getClass();
            function12.invoke(ResourceLoader.LJIIIZ(null, exc));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS347S0300000_31 aLambdaS347S0300000_31, Object obj, Object obj2) {
        String s = (String) obj;
        IGenericBridgeMethod iBridge = (IGenericBridgeMethod) obj2;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(iBridge, "iBridge");
        int i = C1504760p9T.LIZ[iBridge.getAccess().ordinal()];
        List<String> list = null;
        if (i != 1) {
            if (i == 2) {
                WebEngineGlobalConfig webEngineGlobalConfig = (WebEngineGlobalConfig) aLambdaS347S0300000_31.l0;
                if (webEngineGlobalConfig != null) {
                    list = webEngineGlobalConfig.LJIILIIL;
                }
                if ((true ^ ((List) aLambdaS347S0300000_31.l1).contains(s)) && list != null) {
                    list.add(s);
                }
            }
        } else {
            WebEngineGlobalConfig webEngineGlobalConfig2 = (WebEngineGlobalConfig) aLambdaS347S0300000_31.l0;
            if (webEngineGlobalConfig2 != null) {
                list = webEngineGlobalConfig2.LJIIL;
            }
            if ((true ^ ((List) aLambdaS347S0300000_31.l2).contains(s)) && list != null) {
                list.add(s);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS347S0300000_31 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.String r5 = (java.lang.String) r5
            java.util.Map r6 = (java.util.Map) r6
            if (r5 == 0) goto Lc
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            r0.element = r5
        Lc:
            java.lang.Object r1 = r4.l2
            com.bytedance.android.anniex.web.AnnieXWebKit r1 = (com.bytedance.android.anniex.web.AnnieXWebKit) r1
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r1.performForestDelayPreload(r0)
            java.lang.Object r0 = r4.l2
            com.bytedance.android.anniex.web.AnnieXWebKit r0 = (com.bytedance.android.anniex.web.AnnieXWebKit) r0
            X.0paw r3 = r0.n
            r2 = 1
            if (r3 == 0) goto L59
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r1 = r0.element
            java.lang.String r1 = (java.lang.String) r1
            com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate r0 = r3.LIZ
            boolean r0 = r0.isDelegateLoadUrl(r1)
            if (r0 != r2) goto L59
            java.lang.Object r0 = r4.l2
            com.bytedance.android.anniex.web.AnnieXWebKit r0 = (com.bytedance.android.anniex.web.AnnieXWebKit) r0
            X.0paw r3 = r0.n
            if (r3 == 0) goto L56
            java.lang.Object r2 = r4.l1
            com.bytedance.ies.bullet.kit.web.SSWebView r2 = (com.bytedance.ies.bullet.kit.web.SSWebView) r2
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r1 = r0.element
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "webView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate r0 = r3.LIZ
            r0.delegateLoadUrl(r2, r1, r6)
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L59:
            if (r6 == 0) goto L71
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L71
            java.lang.Object r1 = r4.l1
            com.bytedance.ies.bullet.kit.web.SSWebView r1 = (com.bytedance.ies.bullet.kit.web.SSWebView) r1
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            java.lang.String r0 = (java.lang.String) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(r1, r0, r6)
            goto L56
        L71:
            java.lang.Object r1 = r4.l1
            com.bytedance.ies.bullet.kit.web.SSWebView r1 = (com.bytedance.ies.bullet.kit.web.SSWebView) r1
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            java.lang.String r0 = (java.lang.String) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(r1, r0)
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS347S0300000_31.invoke$2(kotlin.jvm.internal.ALambdaS347S0300000_31, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS347S0300000_31 aLambdaS347S0300000_31, Object obj, Object obj2) {
        String sessionId;
        CommonConfig commonConfig;
        BulletContainerView view = (BulletContainerView) obj;
        CacheType type = (CacheType) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        ((AbsPopupFragment) aLambdaS347S0300000_31.l2).setPopupContentView(view);
        ((AbsPopupFragment) aLambdaS347S0300000_31.l2).setStatusView(view, (Uri) aLambdaS347S0300000_31.l1);
        String sessionId2 = null;
        C1541590q6s c1541590q6s = null;
        if (type == CacheType.NONE) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            String sessionId3 = ((AbsPopupFragment) aLambdaS347S0300000_31.l2).getConfig().getSessionId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load uri. schema: ");
            sb.append((Uri) aLambdaS347S0300000_31.l1);
            bulletLogger.printCoreLog(sessionId3, StringBuilderCache.release(sb), "XPopup", LogLevel.I);
            IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
            if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && commonConfig.LJJZZIII()) {
                FragmentActivity activity = ((AbsPopupFragment) aLambdaS347S0300000_31.l2).getActivity();
                if (activity != null) {
                    c1541590q6s = new C1541590q6s(activity);
                }
                view.setActivityWrapper(c1541590q6s);
            }
            view.loadUri((Uri) aLambdaS347S0300000_31.l1, (Bundle) aLambdaS347S0300000_31.l0, ((AbsPopupFragment) aLambdaS347S0300000_31.l2).getConfig().getBulletContext(), C1509930pHo.LIZ(((AbsPopupFragment) aLambdaS347S0300000_31.l2).getConfig().getSessionId()), (AbsPopupFragment) aLambdaS347S0300000_31.l2);
        } else {
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Hit preRender, old ");
            PopupFragmentConfig config = ((AbsPopupFragment) aLambdaS347S0300000_31.l2).getConfig();
            if (config != null) {
                sessionId = config.getSessionId();
            } else {
                sessionId = null;
            }
            sb2.append(sessionId);
            sb2.append(", new ");
            BulletContext bulletContext = view.getBulletContext();
            if (bulletContext != null) {
                sessionId2 = bulletContext.getSessionId();
            }
            sb2.append(sessionId2);
            bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XPopup");
            view.addLifeCycleListener((AbsPopupFragment) aLambdaS347S0300000_31.l2);
            view.onFetchFromPreRenderPool();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS347S0300000_31(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, AnnieXWebKit annieXWebKit, SSWebView sSWebView) {
        super(2);
        this.$t = sSWebView;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = annieXWebKit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS347S0300000_31(WebEngineGlobalConfig webEngineGlobalConfig, WebEngineGlobalConfig webEngineGlobalConfig2, List<String> list, List<String> list2) {
        super(2);
        this.$t = list2;
        this.l0 = webEngineGlobalConfig;
        this.l2 = webEngineGlobalConfig2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS347S0300000_31(InterfaceC21510018zv interfaceC21510018zv, LokiComponentContextHolder lokiComponentContextHolder, InterfaceC1565110qio interfaceC1565110qio, int i) {
        super(2);
        this.$t = i;
        this.l2 = interfaceC21510018zv;
        this.l0 = lokiComponentContextHolder;
        this.l1 = interfaceC1565110qio;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS347S0300000_31(ResourceLoader resourceLoader, C1561180qcT c1561180qcT, Function1 function1, int i) {
        super(2);
        this.$t = i;
        this.l2 = resourceLoader;
        this.l1 = c1561180qcT;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS347S0300000_31(AbsPopupFragment absPopupFragment, Uri uri, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l2 = absPopupFragment;
        this.l1 = uri;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS347S0300000_31(SHDefaultResourceLoader.LynxResourceConfig lynxResourceConfig, SHDefaultResourceLoader.LynxResourceConfig lynxResourceConfig2, Function1<? super ResourceResult, Unit> function1, SHDefaultResourceLoader sHDefaultResourceLoader) {
        super(2);
        this.$t = sHDefaultResourceLoader;
        this.l1 = lynxResourceConfig;
        this.l0 = lynxResourceConfig2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS347S0300000_31(SHDefaultResourceLoader sHDefaultResourceLoader, SHDefaultResourceLoader sHDefaultResourceLoader2, SHDefaultResourceLoader.LynxResourceConfig lynxResourceConfig, Function1<? super ResourceResult, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = sHDefaultResourceLoader;
        this.l1 = sHDefaultResourceLoader2;
        this.l0 = lynxResourceConfig;
    }
}
