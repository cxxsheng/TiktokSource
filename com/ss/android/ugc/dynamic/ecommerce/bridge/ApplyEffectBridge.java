package com.ss.android.ugc.dynamic.ecommerce.bridge;

import X.C0GDR;
import X.C0GU1;
import X.InterfaceC687550QrG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.ecommerce.bridge.ApplyEffectBridge;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class ApplyEffectBridge extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "x.studioApplyComposerEffect";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
            return;
        }
        C0GDR c0gdr = (C0GDR) contextProviderFactory.provideInstance(C0GU1.class);
        if (c0gdr == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "IEffectPlatform not found", null, 8, null);
            return;
        }
        final DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
        if (dynamicRecordContext == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "DynamicRecordContext not found", null, 8, null);
            return;
        }
        final InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
        if (interfaceC687550QrG == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "CameraApiComponent not found", null, 8, null);
            return;
        }
        String string = params.getString("effectID");
        Effect effectLIZ = dynamicRecordContext.g.LIZ(string);
        if (effectLIZ != null) {
            LIZ(callback, interfaceC687550QrG.l0().getEffectController(), dynamicRecordContext, effectLIZ);
        } else {
            c0gdr.downloadEffect(string, new IFetchEffectListener() { // from class: X.0m8Y
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (effect2 != null) {
                        ApplyEffectBridge applyEffectBridge = this.LIZ;
                        XBridgeMethod.Callback callback2 = callback;
                        InterfaceC687550QrG interfaceC687550QrG2 = interfaceC687550QrG;
                        applyEffectBridge.LIZ(callback2, interfaceC687550QrG2.l0().getEffectController(), dynamicRecordContext, effect2);
                        return;
                    }
                    XCoreBridgeMethod.onFailure$default(this.LIZ, callback, 0, "downloadEffect: response == null", null, 8, null);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ApplyEffectBridge applyEffectBridge = this.LIZ;
                    XBridgeMethod.Callback callback2 = callback;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadEffect: ");
                    sb.append(e);
                    XCoreBridgeMethod.onFailure$default(applyEffectBridge, callback2, 0, StringBuilderCache.release(sb), null, 8, null);
                }
            });
        }
        XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
    }

    public final void LIZ(XBridgeMethod.Callback callback, IEffectController iEffectController, DynamicRecordContext dynamicRecordContext, Effect effect) {
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(effect.getExtra()), "beautify")), "items");
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(jSONArray);
            ALambdaS474S0200000_1 aLambdaS474S0200000_1 = new ALambdaS474S0200000_1((List) arrayList, (List<String>) effect, (Effect) 48);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                aLambdaS474S0200000_1.invoke(jSONArray.optJSONObject(i));
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String extra = effect.getExtra();
                if (extra == null) {
                    extra = "";
                }
                arrayList2.add(new ComposerInfo(str, extra, effect.getEffectId(), null, 8));
            }
            dynamicRecordContext.h.clear();
            dynamicRecordContext.h.addAll(arrayList2);
            iEffectController.setNodesByType(arrayList2, 10000);
            XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.dy.eco1.br.ApplyEffectBridge", "applyComposer", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyComposer: ");
            sb.append(e);
            XCoreBridgeMethod.onFailure$default(this, callback, 0, StringBuilderCache.release(sb), null, 8, null);
        }
    }
}
