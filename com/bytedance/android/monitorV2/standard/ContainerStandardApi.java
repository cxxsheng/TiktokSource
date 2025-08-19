package com.bytedance.android.monitorV2.standard;

import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.ContainerNativeInfo;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.util.NavigationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ContainerStandardApi {
    public static final Handler handler;
    public static final ContainerStandardApi INSTANCE = new ContainerStandardApi();
    public static final ContainerDataCache containerDataCache = ContainerDataCache.INSTANCE;
    public static Map<String, ContainerStandardAction> actionMap = new LinkedHashMap();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ContainerStandardApi_<clinit>_handler");
        handler = transmitHandler;
    }

    public final String generateIDForContainer() {
        String monitorId = NavigationUtil.generateID();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateIDForContainer [monitorId:");
        sb.append(monitorId);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(monitorId, "monitorId");
        return monitorId;
    }

    public final void invalidateID(final String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        handler.post(new Runnable() { // from class: X.0qgk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalidateID [monitorId:");
                sb.append(monitorId);
                sb.append(']');
                MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
                ContainerStandardApi.containerDataCache.clearDataById(monitorId);
            }
        });
    }

    public final View viewForContainerID(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        ContainerType attachedView = containerDataCache.getAttachedView(monitorId);
        if (attachedView != null) {
            return attachedView.getContainer();
        }
        return null;
    }

    public final void customReport(CustomInfo customInfo) {
        Unit unit;
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        ContainerDataCache containerDataCache2 = containerDataCache;
        String monitorId = customInfo.getMonitorId();
        Intrinsics.checkNotNullExpressionValue(monitorId, "customInfo.monitorId");
        ContainerType attachedView = containerDataCache2.getAttachedView(monitorId);
        if (attachedView != null) {
            String str = attachedView.LIZ;
            if (!Intrinsics.areEqual(str, "web") && !Intrinsics.areEqual(str, "lynx")) {
                HybridMultiMonitor.getInstance().customReport(customInfo);
                unit = Unit.INSTANCE;
            } else {
                ContainerStandardAction containerStandardAction = actionMap.get(attachedView.LIZ);
                if (containerStandardAction != null) {
                    containerStandardAction.customReport(attachedView.getContainer(), customInfo);
                    unit = Unit.INSTANCE;
                }
            }
            if (unit != null) {
                return;
            }
        }
        HybridMultiMonitor.getInstance().customReport(customInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1546900qFR getUnifyInfo(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "monitorId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.android.monitorV2.standard.ContainerDataCache r0 = com.bytedance.android.monitorV2.standard.ContainerStandardApi.containerDataCache
            com.bytedance.android.monitorV2.standard.ContainerType r3 = r0.getAttachedView(r5)
            java.lang.String r2 = "ContainerStandardApi"
            if (r3 == 0) goto L2a
            java.lang.String r1 = r3.LIZ
            java.lang.String r0 = "lynx"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L3a
            java.lang.String r0 = "web"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L3a
            java.lang.String r0 = "getUnifyInfo, type not register"
            com.bytedance.android.monitorV2.logger.MonitorLog.e(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L2f
        L2a:
            java.lang.String r0 = "getUnifyInfo, attachedView is null"
            com.bytedance.android.monitorV2.logger.MonitorLog.e(r2, r0)
        L2f:
            X.0qFR r1 = new X.0qFR
            com.bytedance.android.monitorV2.entity.NativeCommon r0 = new com.bytedance.android.monitorV2.entity.NativeCommon
            r0.<init>()
            r1.<init>(r0)
            return r1
        L3a:
            java.util.Map<java.lang.String, com.bytedance.android.monitorV2.standard.ContainerStandardAction> r1 = com.bytedance.android.monitorV2.standard.ContainerStandardApi.actionMap
            java.lang.String r0 = r3.LIZ
            java.lang.Object r1 = r1.get(r0)
            com.bytedance.android.monitorV2.standard.ContainerStandardAction r1 = (com.bytedance.android.monitorV2.standard.ContainerStandardAction) r1
            if (r1 == 0) goto L50
            android.view.View r0 = r3.getContainer()
            X.0qFR r1 = r1.getUnifyInfo(r0)
            if (r1 != 0) goto L5a
        L50:
            X.0qFR r1 = new X.0qFR
            com.bytedance.android.monitorV2.entity.NativeCommon r0 = new com.bytedance.android.monitorV2.entity.NativeCommon
            r0.<init>()
            r1.<init>(r0)
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.standard.ContainerStandardApi.getUnifyInfo(java.lang.String):X.0qFR");
    }

    public final boolean isContainerBase(String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        switch (field.hashCode()) {
            case -1573000044:
                if (!field.equals("view_type")) {
                    return false;
                }
                return true;
            case -907987551:
                if (!field.equals("schema")) {
                    return false;
                }
                return true;
            case -245775970:
                if (!field.equals("template_res_type")) {
                    return false;
                }
                return true;
            case -77002359:
                if (!field.equals("client_component")) {
                    return false;
                }
                return true;
            case 97555:
                if (!field.equals("biz")) {
                    return false;
                }
                return true;
            case 351608024:
                if (!field.equals("version")) {
                    return false;
                }
                return true;
            case 855478153:
                if (!field.equals("container_name")) {
                    return false;
                }
                return true;
            case 946461684:
                if (!field.equals("core_view_type")) {
                    return false;
                }
                return true;
            case 2138439450:
                if (!field.equals("container_version")) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    public final void registerAction(String name, ContainerStandardAction action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        actionMap.put(name, action);
    }

    public final void attach(String monitorId, ContainerType ct) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(ct, "ct");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach [");
        sb.append(monitorId);
        sb.append("] containerType:");
        sb.append(ct.LIZ);
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        ContainerDataCache containerDataCache2 = containerDataCache;
        containerDataCache2.attach(monitorId, ct);
        containerDataCache2.putContainerBase(monitorId, "container_id", monitorId);
        containerDataCache2.putContainerBase(monitorId, "container_type", ct.LIZ);
    }

    public final void batchCollect(String monitorId, JSONObject fields) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(fields, "fields");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchCollect [monitorId:");
        sb.append(monitorId);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        Iterator<String> itKeys = fields.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "fields.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            ContainerStandardApi containerStandardApi = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            Object obj = fields.get(it);
            Intrinsics.checkNotNullExpressionValue(obj, "fields[it]");
            containerStandardApi.handleCollect(monitorId, it, obj);
        }
    }

    private final void handleCollect(String str, String str2, Object obj) {
        ContainerStandardAction containerStandardAction;
        if (isContainerBase(str2)) {
            containerDataCache.putContainerBase(str, str2, obj);
        } else {
            containerDataCache.putContainerInfo(str, str2, obj);
        }
        ContainerType attachedView = containerDataCache.getAttachedView(str);
        if (attachedView != null && (containerStandardAction = actionMap.get(attachedView.LIZ)) != null) {
            containerStandardAction.handleCollectEvent(attachedView.getContainer(), str2, obj);
        }
    }

    public final void addContext(String monitorId, String key, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addContainerContext [monitorId:");
        sb.append(monitorId);
        sb.append("][field:");
        sb.append(key);
        sb.append("][value:");
        sb.append(i);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        containerDataCache.putContainerContext(monitorId, key, Integer.valueOf(i));
    }

    public final void collectBoolean(String monitorId, String field, boolean z) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectBoolean [monitorId:");
        sb.append(monitorId);
        sb.append("][field:");
        sb.append(field);
        sb.append("][value:");
        sb.append(z);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        handleCollect(monitorId, field, Boolean.valueOf(z));
    }

    public final void collectInt(String monitorId, String field, int i) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectInt [monitorId:");
        sb.append(monitorId);
        sb.append("][field:");
        sb.append(field);
        sb.append("][value:");
        sb.append(i);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        handleCollect(monitorId, field, Integer.valueOf(i));
    }

    public final void collectLong(String monitorId, String field, long j) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectLong [monitorId:");
        sb.append(monitorId);
        sb.append("][field:");
        sb.append(field);
        sb.append("][value:");
        sb.append(j);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        handleCollect(monitorId, field, Long.valueOf(j));
    }

    public final void collectString(String monitorId, String field, String value) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectString [monitorId:");
        sb.append(monitorId);
        sb.append("][field:");
        sb.append(field);
        sb.append("][value:");
        sb.append(value);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        handleCollect(monitorId, field, value);
    }

    private final void reportContainerErrorWithoutContainerType(String str, ContainerBase containerBase, ContainerError containerError) {
        String str2;
        String str3;
        String str4;
        CommonEvent commonEvent = new CommonEvent("containerError");
        commonEvent.LIZIZ();
        commonEvent.LJIILL = new ContainerNativeInfo();
        NativeCommon nativeCommon = new NativeCommon();
        nativeCommon.virtualAid = containerError.getVirtualAid();
        ContainerDataCache containerDataCache2 = containerDataCache;
        Object obj = containerDataCache2.getContainerInfo(str).get("url");
        if ((obj instanceof String) && (str4 = (String) obj) != null) {
            nativeCommon.url = str4;
        }
        Object obj2 = containerDataCache2.getContainerInfo(str).get("native_page");
        if ((obj2 instanceof String) && (str3 = (String) obj2) != null) {
            nativeCommon.nativePage = str3;
        }
        Object obj3 = containerDataCache2.getContainerInfo(str).get("container_type");
        if ((obj3 instanceof String) && (str2 = (String) obj3) != null) {
            nativeCommon.containerType = str2;
        }
        commonEvent.LJFF = nativeCommon;
        commonEvent.LJIILLIIL = containerError.toContainerInfo();
        commonEvent.LJII = containerBase;
        commonEvent.LIZLLL();
        TypedDataDispatcher typedDataDispatcher = DataReporter.LIZ;
        DataReporter.LJ(commonEvent, null, Boolean.TRUE);
    }

    public final void addContext(String monitorId, String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addContainerContext [monitorId:");
        sb.append(monitorId);
        sb.append("][field:");
        sb.append(key);
        sb.append("][value:");
        sb.append(value);
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        containerDataCache.putContainerContext(monitorId, key, value);
    }

    public final void getPerformance(String monitorId, int i, Function1<? super JSONObject, Unit> performanceCallback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(performanceCallback, "performanceCallback");
        ContainerType attachedView = containerDataCache.getAttachedView(monitorId);
        if (attachedView != null) {
            String str = attachedView.LIZ;
            if (!Intrinsics.areEqual(str, "lynx") && !Intrinsics.areEqual(str, "web")) {
                MonitorLog.e("ContainerStandardApi", "handleNativeInfo, type not register");
                unit = Unit.INSTANCE;
            } else {
                ContainerStandardAction containerStandardAction = actionMap.get(attachedView.LIZ);
                if (containerStandardAction != null) {
                    containerStandardAction.getPerformance(attachedView.getContainer(), i, performanceCallback);
                    unit = Unit.INSTANCE;
                }
            }
            if (unit != null) {
                return;
            }
        }
        MonitorLog.e("ContainerStandardApi", "getPerformance, attachedView is null");
    }

    public final void reportContainerError(View view, String monitorId, ContainerError error) {
        ContainerBase containerBase;
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportContainerError [monitorId:");
        sb.append(monitorId);
        sb.append("][errorCode:");
        sb.append(error.getErrCode());
        sb.append("][errorMsg:");
        sb.append(error.getErrorMsg());
        sb.append(']');
        MonitorLog.i("ContainerStandardApi", StringBuilderCache.release(sb));
        ContainerDataCache containerDataCache2 = containerDataCache;
        ContainerType attachedView = containerDataCache2.getAttachedView(monitorId);
        if (view != null) {
            containerBase = containerDataCache2.getContainerBaseByView(view);
        } else {
            containerBase = new ContainerBase((Map<String, ? extends Object>) containerDataCache2.getContainerBase(monitorId));
        }
        if (attachedView != null && actionMap.get(attachedView.LIZ) != null) {
            ContainerStandardAction containerStandardAction = actionMap.get(attachedView.LIZ);
            Intrinsics.checkNotNull(containerStandardAction);
            containerStandardAction.handleContainerError(view, monitorId, containerBase, error);
            return;
        }
        reportContainerErrorWithoutContainerType(monitorId, containerBase, error);
    }

    public final void handleNativeInfo(View view, String str, String type, JSONObject jsonObject) {
        Unit unit;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (str == null) {
            MonitorLog.e("ContainerStandardApi", "handleNativeInfo, monitorId is null");
            return;
        }
        ContainerType attachedView = containerDataCache.getAttachedView(str);
        if (attachedView != null) {
            String str2 = attachedView.LIZ;
            if (!Intrinsics.areEqual(str2, "lynx") && !Intrinsics.areEqual(str2, "web")) {
                MonitorLog.e("ContainerStandardApi", "handleNativeInfo, type not register");
                unit = Unit.INSTANCE;
            } else {
                ContainerStandardAction containerStandardAction = actionMap.get(attachedView.LIZ);
                if (containerStandardAction != null) {
                    containerStandardAction.handleNativeInfo(attachedView.getContainer(), type, jsonObject);
                    unit = Unit.INSTANCE;
                }
            }
            if (unit != null) {
                return;
            }
        }
        MonitorLog.e("ContainerStandardApi", "handleNativeInfo, attachedView is null");
    }
}
