package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base;

import X.C1509930pHo;
import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.DialogFragment;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.ContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IContainerAbility;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.BizExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.CJAnnieBizManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public interface ITTPayAnnieService {
    String getFromCJQuery(ISchemaData iSchemaData, String str);

    ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer);

    public static final class DefaultImpls {
        public static AbsBulletMonitorCallback LIZIZ(ContextProviderFactory contextProviderFactory) {
            BulletContext bulletContext;
            if (contextProviderFactory != null && (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) != null) {
                return bulletContext.getMonitorCallback();
            }
            return null;
        }

        public static void LJIIJ(CJEvent event) {
            IEventHelper eventHelper;
            Intrinsics.checkNotNullParameter(event, "event");
            ContainerService containerService = (ContainerService) CJServiceManagerKt.getCJService(ContainerService.class);
            if (containerService != null && (eventHelper = containerService.getEventHelper()) != null) {
                eventHelper.publishEvent(event);
            }
        }

        public static String LJ(ISchemaData receiver, String key) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(key, "key");
            return receiver.getOriginUrl().getQueryParameter(key);
        }

        public static String LIZLLL(ISchemaData receiver, String key) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(key, "key");
            String str = receiver.getQueryItems().get("ttpay_annie_query");
            if (str == null) {
                str = "";
            }
            Uri uriBuild = new Uri.Builder().encodedQuery(str).build();
            if (uriBuild != null) {
                return uriBuild.getQueryParameter(key);
            }
            return null;
        }

        public static ISchemaData LJII(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            BulletContext bulletContext;
            ISchemaData schemaData;
            if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (schemaData = bulletContext.getSchemaData()) == null) {
                if (iContainer == null) {
                    return null;
                }
                ISchemaData schemaData2 = iContainer.getSchemaData();
                if (schemaData2 == null) {
                    if (iContainer == null) {
                        return null;
                    }
                    return iContainer.getCurrentSchema();
                }
                return schemaData2;
            }
            return schemaData;
        }

        public static State LJIIIZ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            String containerId;
            State state;
            ContextProviderFactory contextProviderFactory2;
            ContextProviderFactory contextProviderFactory3;
            String containerId2 = null;
            if ((contextProviderFactory == null || (state = (State) contextProviderFactory.provideInstance(State.class)) == null) && (iContainer == null || (contextProviderFactory3 = iContainer.getContextProviderFactory()) == null || (state = (State) contextProviderFactory3.provideInstance(State.class)) == null)) {
                if (iContainer != null) {
                    containerId = iContainer.getContainerId();
                } else {
                    containerId = null;
                }
                state = (State) C1509930pHo.LIZ(containerId).provideInstance(State.class);
                if (state == null) {
                    state = new State();
                    if (contextProviderFactory != null) {
                        contextProviderFactory.registerProvider(State.class, new ALambdaS862S0100000_31(state, 88));
                    } else {
                        if (iContainer != null && (contextProviderFactory2 = iContainer.getContextProviderFactory()) != null) {
                            contextProviderFactory2.registerProvider(State.class, new ALambdaS862S0100000_31(state, 89));
                            return state;
                        }
                        if (iContainer != null) {
                            containerId2 = iContainer.getContainerId();
                        }
                        C1509930pHo.LIZ(containerId2).registerProvider(State.class, new ALambdaS862S0100000_31(state, 90));
                        return state;
                    }
                }
            }
            return state;
        }

        public static ContainerContext LIZ(ITTPayAnnieService iTTPayAnnieService, final ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            Uri originUrl;
            IBulletContainer iBulletContainer;
            IBulletActivityWrapper activityWrapper;
            ISchemaData schemaData = iTTPayAnnieService.getSchemaData(contextProviderFactory, iContainer);
            Activity activity = null;
            if (schemaData != null) {
                originUrl = schemaData.getOriginUrl();
            } else {
                originUrl = null;
            }
            String strValueOf = String.valueOf(originUrl);
            if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (activityWrapper = iBulletContainer.getActivityWrapper()) != null) {
                activity = activityWrapper.getActivity();
            }
            ContainerContext containerContext = new ContainerContext(strValueOf, activity);
            containerContext.setContainer(new IContainerAbility() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService$createBizContainerContext$1
                @Override // com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IContainerAbility
                public final void close() {
                    IBulletContainer iBulletContainer2;
                    IBulletActivityWrapper activityWrapper2;
                    Activity activity2;
                    DialogFragment dialogFragment;
                    ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                    if (contextProviderFactory2 != null && (dialogFragment = (DialogFragment) contextProviderFactory2.provideInstance(TTPayAbsPopupFragment.class)) != null) {
                        dialogFragment.dismiss();
                        return;
                    }
                    ContextProviderFactory contextProviderFactory3 = contextProviderFactory;
                    if (contextProviderFactory3 == null || (iBulletContainer2 = (IBulletContainer) contextProviderFactory3.provideInstance(IBulletContainer.class)) == null || (activityWrapper2 = iBulletContainer2.getActivityWrapper()) == null || (activity2 = activityWrapper2.getActivity()) == null) {
                        return;
                    }
                    CJPayKotlinExtensionsKt.safeFinish(activity2);
                }
            });
            return containerContext;
        }

        public static BizExtension LIZJ(ITTPayAnnieService iTTPayAnnieService, ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            String fromCJQuery;
            IBizExtension iBizExtension;
            ISchemaData schemaData = iTTPayAnnieService.getSchemaData(contextProviderFactory, iContainer);
            if (schemaData == null || (fromCJQuery = iTTPayAnnieService.getFromCJQuery(schemaData, "cj_biz")) == null) {
                return null;
            }
            CJAnnieBizManager.LIZ.getClass();
            Class<? extends IBizExtension> cls = CJAnnieBizManager.LIZIZ.get(fromCJQuery);
            if (cls == null || (iBizExtension = (IBizExtension) CJServiceManagerKt.getOrNull(cls)) == null) {
                return null;
            }
            return new BizExtension(iBizExtension);
        }

        public static String LJFF(ITTPayAnnieService iTTPayAnnieService, ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            String host;
            String str;
            Boolean boolValueOf;
            IBulletContainer iBulletContainer;
            IKitViewService kitView;
            KitType kitType;
            String tag;
            Boolean boolValueOf2;
            Uri originUrl;
            ISchemaData schemaData = iTTPayAnnieService.getSchemaData(contextProviderFactory, iContainer);
            if (schemaData != null && (originUrl = schemaData.getOriginUrl()) != null) {
                host = originUrl.getHost();
            } else {
                host = null;
            }
            if (host != null && (boolValueOf2 = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "lynxview", false, 2, (Object) null))) != null && boolValueOf2.booleanValue()) {
                str = "lynx";
            } else {
                str = "webview";
                if (host == null || (boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webview", false, 2, (Object) null))) == null || !boolValueOf.booleanValue()) {
                    str = "unknown";
                }
            }
            if (contextProviderFactory != null && (iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (kitView = iBulletContainer.getKitView()) != null && (kitType = kitView.getKitType()) != null && (tag = kitType.getTag()) != null) {
                return tag;
            }
            return str;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String LJI(com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService r5, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r6, com.bytedance.android.anniex.base.container.IContainer r7) {
            /*
                com.bytedance.ies.bullet.service.schema.ISchemaData r0 = r5.getSchemaData(r6, r7)
                r6 = 0
                if (r0 == 0) goto L69
                android.net.Uri r2 = r0.getOriginUrl()
                if (r2 == 0) goto L6a
                java.lang.String r5 = r2.getHost()
            L11:
                r4 = 2
                r3 = 0
                if (r5 == 0) goto L32
                java.lang.String r0 = "_popup"
                boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r3, r4, r6)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                if (r0 == 0) goto L32
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L32
                java.lang.String r1 = "popup"
            L29:
                if (r7 == 0) goto L6c
                java.lang.String r0 = r7.getViewType()
                if (r0 == 0) goto L6c
                return r0
            L32:
                java.lang.String r1 = "webview"
                java.lang.String r0 = "lynxview"
                java.lang.String[] r0 = new java.lang.String[]{r1, r0}
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r5)
                if (r0 == 0) goto L47
                java.lang.String r1 = "page"
                goto L29
            L47:
                if (r5 == 0) goto L66
                java.lang.String r0 = "webcast_"
                boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r0, r3, r4, r6)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                if (r0 == 0) goto L66
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L66
                if (r2 == 0) goto L66
                java.lang.String r0 = "type"
                java.lang.String r1 = r2.getQueryParameter(r0)
                if (r1 == 0) goto L66
                goto L29
            L66:
                java.lang.String r1 = "unknown"
                goto L29
            L69:
                r2 = r6
            L6a:
                r5 = r6
                goto L11
            L6c:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService.DefaultImpls.LJI(com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.base.container.IContainer):java.lang.String");
        }

        public static Map<String, Object> LJIIIIZZ(ITTPayAnnieService iTTPayAnnieService, ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            Uri originUrl;
            String scheme;
            ISchemaData schemaData = iTTPayAnnieService.getSchemaData(contextProviderFactory, iContainer);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string = null;
            if (schemaData != null) {
                originUrl = schemaData.getOriginUrl();
                if (originUrl != null) {
                    string = originUrl.toString();
                }
            } else {
                originUrl = null;
            }
            String str = "";
            if (string == null) {
                string = "";
            }
            String queryParameter = CJSchemaExtensionKt.getQueryParameter(string, "url");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String strLIZIZ = CJSchemaExtensionKt.LIZIZ(queryParameter);
            if (originUrl == null || (scheme = originUrl.getScheme()) == null) {
                scheme = "";
            }
            String strHost = CJSchemaExtensionKt.host(queryParameter);
            if (strHost == null) {
                strHost = "";
            }
            String strPath = CJSchemaExtensionKt.path(queryParameter);
            if (strPath != null) {
                str = strPath;
            }
            linkedHashMap.put("schema", string);
            linkedHashMap.put("full_url", queryParameter);
            linkedHashMap.put("url", strLIZIZ);
            linkedHashMap.put("protocol", scheme);
            linkedHashMap.put("host", strHost);
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            return linkedHashMap;
        }
    }
}
