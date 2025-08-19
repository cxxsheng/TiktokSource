package com.ss.android.ugc.aweme.bullet.bridge.framework;

import X.AbstractC1506330pC0;
import X.InterfaceC1215940hdd;
import android.R;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class RefreshFeedsFlowMethod extends AbstractC1506330pC0 implements InterfaceC1215940hdd {
    public final String a;
    public boolean b;
    public final Lazy c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Activity activity;
        Map map;
        super.release();
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, null);
            Object tag = activity.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347);
            if ((tag instanceof Map) && (map = (Map) tag) != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    ((FEDataContainer) ((Map.Entry) it.next()).getValue()).onDestroy();
                }
            }
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347, null);
        }
    }

    @Override // X.InterfaceC1215940hdd
    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        sendEvent("notification", params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshFeedsFlowMethod(ContextProviderFactory contextProviderFactory) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "mainArch.refreshFeedsFlow";
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.bullet.bridge.framework.RefreshFeedsFlowMethod$parser$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(Boolean.TYPE, new JsonDeserializer<Boolean>() { // from class: com.ss.android.ugc.aweme.bullet.bridge.framework.RefreshFeedsFlowMethod$parser$2.1
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
                    @Override // com.google.gson.JsonDeserializer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Boolean deserialize(com.google.gson.JsonElement r7, java.lang.reflect.Type r8, com.google.gson.JsonDeserializationContext r9) {
                        /*
                            r6 = this;
                            r5 = 1
                            if (r7 == 0) goto Lb
                            int r0 = r7.getAsInt()     // Catch: java.lang.Exception -> L11
                            if (r0 != r5) goto Lb
                            r0 = 1
                            goto Lc
                        Lb:
                            r0 = 0
                        Lc:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L11
                            return r0
                        L11:
                            r0 = move-exception
                            java.lang.String r4 = "c.s.a.u.aw.bul.br.fra1.RefreshFeedsFlowMethod$parser$2$1"
                            java.lang.String r3 = "des2"
                            java.lang.String r2 = "java/lang/Exception"
                            java.lang.String r1 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
                            if (r7 == 0) goto L20
                            goto L22
                        L20:
                            r5 = 0
                            goto L28
                        L22:
                            boolean r0 = r7.getAsBoolean()     // Catch: java.lang.Exception -> L2d
                            if (r0 != r5) goto L20
                        L28:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Exception -> L2d
                            return r0
                        L2d:
                            r0 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.RefreshFeedsFlowMethod$parser$2.AnonymousClass1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                    }
                });
                if (this.this$0.b) {
                    JsonDeserializer<Long> jsonDeserializer = new JsonDeserializer<Long>() { // from class: com.ss.android.ugc.aweme.bullet.bridge.framework.RefreshFeedsFlowMethod$parser$2$2$longAdapter$1
                        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
                        @Override // com.google.gson.JsonDeserializer
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Long deserialize(com.google.gson.JsonElement r9, java.lang.reflect.Type r10, com.google.gson.JsonDeserializationContext r11) throws java.lang.NumberFormatException {
                            /*
                                r8 = this;
                                r6 = 0
                                if (r9 == 0) goto L5
                                goto L8
                            L5:
                                r0 = 0
                                goto Lc
                            L8:
                                long r0 = r9.getAsLong()     // Catch: java.lang.Exception -> L11
                            Lc:
                                java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L11
                                return r0
                            L11:
                                r0 = move-exception
                                java.lang.String r5 = "c.s.a.u.aw.bul.br.fra1.RefreshFeedsFlowMethod$parser$2$2$longAdapter$1"
                                java.lang.String r4 = "des2"
                                java.lang.String r3 = "java/lang/Exception"
                                java.lang.String r2 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r4, r3, r2)
                                if (r9 == 0) goto L20
                                goto L23
                            L20:
                                r0 = 0
                                goto L2d
                            L23:
                                java.lang.String r0 = r9.getAsString()     // Catch: java.lang.Exception -> L32
                                if (r0 == 0) goto L20
                                long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L32
                            L2d:
                                java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L32
                                return r0
                            L32:
                                r0 = move-exception
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r4, r3, r2)
                                java.lang.Long r0 = java.lang.Long.valueOf(r6)
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.RefreshFeedsFlowMethod$parser$2$2$longAdapter$1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                        }
                    };
                    Class cls = Long.TYPE;
                    gsonBuilder.registerTypeAdapter(cls, jsonDeserializer);
                    gsonBuilder.registerTypeAdapter(cls, jsonDeserializer);
                }
                return gsonBuilder.create();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r12, X.InterfaceC537170KvI r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.framework.RefreshFeedsFlowMethod.handle(org.json.JSONObject, X.0KvI):void");
    }
}
