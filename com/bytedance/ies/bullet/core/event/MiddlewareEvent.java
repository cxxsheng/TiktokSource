package com.bytedance.ies.bullet.core.event;

import X.C1170100gRh;
import X.C1170180gRp;
import X.C1224980hsD;
import X.InterfaceC1506120pBf;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextKt;
import com.bytedance.ies.bullet.core.kit.bridge.Callback;
import com.bytedance.ies.bullet.core.kit.bridge.IBridge3Registry;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.xbridge.BridgeDataConverterHolder;
import com.bytedance.ies.xbridge.ConverterDir;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class MiddlewareEvent implements IEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final BulletContext LIZLLL;
    public final String LJ;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public final Object getParams() {
        return this.LIZJ;
    }

    public final void onEvent(InterfaceC1506120pBf interfaceC1506120pBf) {
        IGenericBridgeMethod iGenericBridgeMethodOt;
        C1224980hsD uriIdentifier;
        KitType kitType;
        boolean zLIZJ;
        KitType kitType2;
        C1224980hsD uriIdentifier2;
        String str;
        Function2 function2;
        String str2 = this.LIZ;
        for (KitActionType kitActionType : KitActionType.values()) {
            if (Intrinsics.areEqual(kitActionType.getActionType(), str2)) {
                Function2 function22 = null;
                if (interfaceC1506120pBf != null) {
                    iGenericBridgeMethodOt = interfaceC1506120pBf.ot(this.LIZIZ);
                    if (iGenericBridgeMethodOt != null && (iGenericBridgeMethodOt instanceof IBridgeMethod)) {
                        if (interfaceC1506120pBf != null) {
                            String str3 = this.LIZIZ;
                            JSONObject jSONObject = this.LIZJ;
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            interfaceC1506120pBf.PI(str3, jSONObject, new IBridgeMethod.ICallback() { // from class: X.0pTZ
                                @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                                public final void onComplete(JSONObject data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(this.LIZ.LJ);
                                    sb.append(" onComplete actionType:");
                                    sb.append(this.LIZ.LIZ);
                                    sb.append(", name:");
                                    sb.append(this.LIZ.LIZIZ);
                                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
                                }

                                @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                                public final void onError(int i, String message) {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(this.LIZ.LJ);
                                    sb.append(" onError actionType:");
                                    sb.append(this.LIZ.LIZ);
                                    sb.append(", code:");
                                    sb.append(i);
                                    sb.append(", message:");
                                    sb.append(message);
                                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
                                }

                                @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                                public final void onError(int i, String message, JSONObject data) {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(this.LIZ.LJ);
                                    sb.append(" onError actionType:");
                                    sb.append(this.LIZ.LIZ);
                                    sb.append(", code:");
                                    sb.append(i);
                                    sb.append(", message:");
                                    sb.append(message);
                                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
                                }
                            }, new ALambdaS915S0100000_31(this, 71));
                            return;
                        }
                        return;
                    }
                } else {
                    iGenericBridgeMethodOt = null;
                }
                if (iGenericBridgeMethodOt != null && (iGenericBridgeMethodOt instanceof IIDLGenericBridgeMethod)) {
                    BulletContext bulletContext = this.LIZLLL;
                    if (bulletContext != null && (uriIdentifier2 = bulletContext.getUriIdentifier()) != null) {
                        kitType2 = uriIdentifier2.getKitType();
                        if (kitType2 != null) {
                            int i = C1170100gRh.LIZ[kitType2.ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    str = "LYNX";
                                }
                            } else {
                                str = "WEB";
                            }
                            Map<String, Map<ConverterDir, Function2<Object, Class<?>, Object>>> map = BridgeDataConverterHolder.LIZIZ;
                            Map map2 = (Map) ((LinkedHashMap) map).get(str);
                            if (map2 != null) {
                                function2 = (Function2) map2.get(ConverterDir.INPUT);
                            } else {
                                function2 = null;
                            }
                            Map map3 = (Map) ((LinkedHashMap) map).get(str);
                            if (map3 != null) {
                                function22 = (Function2) map3.get(ConverterDir.OUTPUT);
                            }
                            IIDLGenericBridgeMethod iIDLGenericBridgeMethod = (IIDLGenericBridgeMethod) iGenericBridgeMethodOt;
                            iIDLGenericBridgeMethod.setLocalInputConverter(new ALambdaS504S0200000_31(function2, (Function2<Object, ? super Class<?>, ? extends Object>) iGenericBridgeMethodOt, (IGenericBridgeMethod) 29));
                            iIDLGenericBridgeMethod.setLocalOutputConverter(new ALambdaS504S0200000_31(function22, (Function2<Object, ? super Class<?>, ? extends Object>) iGenericBridgeMethodOt, (IGenericBridgeMethod) 30));
                            String str4 = this.LIZIZ;
                            JSONObject jSONObject2 = this.LIZJ;
                            if (jSONObject2 == null) {
                                jSONObject2 = new JSONObject();
                            }
                            interfaceC1506120pBf.PI(str4, jSONObject2, new IIDLGenericBridgeMethod.ICallback<Object>() { // from class: X.0pTY
                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onComplete(Object data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(this.LIZ.LJ);
                                    sb.append(" onComplete actionType:");
                                    sb.append(this.LIZ.LIZ);
                                    sb.append(", name:");
                                    sb.append(this.LIZ.LIZIZ);
                                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onError(int i2, String message) {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(this.LIZ.LJ);
                                    sb.append(" onError actionType:");
                                    sb.append(this.LIZ.LIZ);
                                    sb.append(", code:");
                                    sb.append(i2);
                                    sb.append(", message:");
                                    sb.append(message);
                                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onError(int i2, String message, Object data) {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(this.LIZ.LJ);
                                    sb.append(" onError actionType:");
                                    sb.append(this.LIZ.LIZ);
                                    sb.append(", code:");
                                    sb.append(i2);
                                    sb.append(", message:");
                                    sb.append(message);
                                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
                                }
                            }, new ALambdaS915S0100000_31(this, 72));
                            return;
                        }
                    } else {
                        kitType2 = null;
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown platform ");
                    sb.append(kitType2);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XView");
                    return;
                }
                BulletContext bulletContext2 = this.LIZLLL;
                if (bulletContext2 != null && (uriIdentifier = bulletContext2.getUriIdentifier()) != null && (kitType = uriIdentifier.getKitType()) != null) {
                    int i2 = C1170180gRp.LIZ[kitType.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            zLIZJ = BulletContextKt.useWebXBridge3(bulletContext2);
                        }
                    } else {
                        zLIZJ = BulletContextKt.LIZJ(bulletContext2);
                    }
                    if (zLIZJ) {
                        IBridge3Registry bridge3Registry = this.LIZLLL.getBridge3Registry();
                        if (bridge3Registry == null) {
                            return;
                        }
                        String str5 = this.LIZIZ;
                        JSONObject jSONObject3 = this.LIZJ;
                        if (jSONObject3 == null) {
                            jSONObject3 = new JSONObject();
                        }
                        bridge3Registry.handle(str5, jSONObject3, new Callback() { // from class: X.0pTa
                            @Override // com.bytedance.ies.bullet.core.kit.bridge.Callback
                            public final void invoke(Object... args) {
                                Intrinsics.checkNotNullParameter(args, "args");
                            }
                        });
                        return;
                    }
                }
                BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bridge ");
                sb2.append(this.LIZIZ);
                sb2.append(" is not support");
                String strRelease = StringBuilderCache.release(sb2);
                LogLevel logLevel = LogLevel.D;
                String TAG = this.LJ;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                bulletLogger2.printLog(strRelease, logLevel, TAG);
                return;
            }
        }
    }

    public MiddlewareEvent(String actionType, String name, JSONObject jSONObject, BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = actionType;
        this.LIZIZ = name;
        this.LIZJ = jSONObject;
        this.LIZLLL = bulletContext;
        this.LJ = MiddlewareEvent.class.getSimpleName();
    }
}
