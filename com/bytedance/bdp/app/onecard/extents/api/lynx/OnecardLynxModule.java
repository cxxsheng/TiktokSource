package com.bytedance.bdp.app.onecard.extents.api.lynx;

import X.C1C27;
import X.C1C28;
import X.InterfaceC1809530x52;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.jsbridge.LynxContextModule;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OnecardLynxModule extends LynxContextModule {
    public static final C1C27 Companion = new Object() { // from class: X.1C27
    };
    public C1C28 apiAcceptorHolder;
    public final LynxContext lynxContext;
    public Object param;

    public final C1C28 getApiAcceptorHolder() {
        return this.apiAcceptorHolder;
    }

    public final LynxContext getLynxContext() {
        return this.lynxContext;
    }

    public final Object getParam() {
        return this.param;
    }

    public final void setApiAcceptorHolder(C1C28 c1c28) {
        this.apiAcceptorHolder = c1c28;
    }

    public final void setParam(Object obj) {
        this.param = obj;
    }

    private final InterfaceC1809530x52 convertCallback(final Callback callback) {
        if (callback != null) {
            return new InterfaceC1809530x52() { // from class: X.1C26
                @Override // X.InterfaceC1809530x52
                public final void invoke(Object obj) {
                    callback.invoke(obj);
                }
            };
        }
        return null;
    }

    private final List<Object> convertReadableArrayToList(ReadableArray readableArray) {
        ArrayList<Object> ret = readableArray.toArrayList();
        Intrinsics.checkExpressionValueIsNotNull(ret, "ret");
        int size = ret.size();
        for (int i = 0; i < size; i++) {
            Object objConvertReadableArrayToList = ret.get(i);
            if (objConvertReadableArrayToList instanceof ReadableMap) {
                objConvertReadableArrayToList = convertReadableMapToMap((ReadableMap) objConvertReadableArrayToList);
            } else if (objConvertReadableArrayToList instanceof ReadableArray) {
                objConvertReadableArrayToList = convertReadableArrayToList((ReadableArray) objConvertReadableArrayToList);
            }
            ret.set(i, objConvertReadableArrayToList);
        }
        return ret;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Map<String, Object> convertReadableMapToMap(ReadableMap readableMap) {
        if (readableMap != 0) {
            HashMap map = (HashMap) readableMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object key : map.keySet()) {
                Object objConvertReadableArrayToList = map.get(key);
                if (objConvertReadableArrayToList instanceof Double) {
                    Number number = (Number) objConvertReadableArrayToList;
                    if (number.doubleValue() <= UserPublishActiveness.INVALID_VALUE && number.doubleValue() >= Integer.MIN_VALUE) {
                        objConvertReadableArrayToList = Integer.valueOf((int) number.doubleValue());
                    } else {
                        objConvertReadableArrayToList = Long.valueOf((long) number.doubleValue());
                    }
                } else if (objConvertReadableArrayToList instanceof ReadableMap) {
                    objConvertReadableArrayToList = convertReadableMapToMap((ReadableMap) objConvertReadableArrayToList);
                } else if (objConvertReadableArrayToList instanceof ReadableArray) {
                    objConvertReadableArrayToList = convertReadableArrayToList((ReadableArray) objConvertReadableArrayToList);
                }
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, objConvertReadableArrayToList);
            }
            return linkedHashMap;
        }
        return null;
    }

    public OnecardLynxModule(LynxContext lynxContext, Object obj) {
        super(lynxContext);
        this.lynxContext = lynxContext;
        this.param = obj;
        if (obj != null) {
            C1C28 c1c28 = (C1C28) obj;
            this.apiAcceptorHolder = c1c28;
            c1c28.LIZ.inject(lynxContext);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.bdp.app.onecard.extents.api.base.ApiAcceptorHolder");
    }

    @LynxMethod
    public final String invoke(String str, ReadableMap readableMap, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/bdp/app/onecard/extents/api/lynx/OnecardLynxModule", "invoke", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)Ljava/lang/String;"}, str, readableMap, callback)) {
            return "";
        }
        BdpLogger.i("OnecardLynxModule", "invoke apiName: " + str + ", params: " + readableMap);
        String strLIZIZ = this.apiAcceptorHolder.LIZ.LIZIZ(str, convertReadableMapToMap(readableMap), convertCallback(callback));
        lynxBridgeHook.hookReturn(strLIZIZ);
        return strLIZIZ;
    }
}
