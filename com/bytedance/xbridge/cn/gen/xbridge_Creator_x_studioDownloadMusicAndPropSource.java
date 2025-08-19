package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS190S1200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class xbridge_Creator_x_studioDownloadMusicAndPropSource {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0m8E
            public final String a = "x.studioDownloadMusicAndPropSource";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = XCollectionsKt.optString(params, "effectID", "");
                final String strOptString = XCollectionsKt.optString(params, "musicID", "");
                boolean zOptBoolean = XCollectionsKt.optBoolean(params, "useLocal", false);
                if (!zOptBoolean && ((CharSequence) objectRef.element).length() == 0) {
                    XCoreBridgeMethod.onFailure$default(this, callback, -3, "effect id is empty", null, 8, null);
                    return;
                }
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
                    return;
                }
                final C706280RgN c706280RgN = (C706280RgN) contextProviderFactory.provideInstance(C706280RgN.class);
                if (c706280RgN == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "BulletViewProvider not found", null, 8, null);
                    return;
                }
                final DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "RecordContextProvider not found", null, 8, null);
                    return;
                }
                C0GU1 c0gu1 = (C0GU1) contextProviderFactory.provideInstance(C0GU1.class);
                if (c0gu1 == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "IEffectPlatform not found", null, 8, null);
                    return;
                }
                if (zOptBoolean) {
                    if (dynamicRecordContext.b != null) {
                        C1388880m8Z.LIZJ(c706280RgN, 100, 0, 0, "success");
                        XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                        return;
                    }
                    ?? r0 = dynamicRecordContext.a;
                    if (r0 == 0) {
                        XCoreBridgeMethod.onFailure$default(this, callback, 0, "use local, effect id is empty", null, 8, null);
                        C1388880m8Z.LIZJ(c706280RgN, 0, 1, -1, "use local, effect id is empty");
                        return;
                    }
                    objectRef.element = r0;
                }
                C2268221DjV.LIZ().LJIILLIIL().getEffectService().stickerFetcher(c0gu1).fetchEffect((String) objectRef.element, "", new IEffectDownloadProgressListener() { // from class: X.0m7n
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        String strLIZIZ;
                        Effect effect2 = effect;
                        if (effect2 != null) {
                            DynamicRecordContext dynamicRecordContext2 = dynamicRecordContext;
                            Ref.ObjectRef<String> objectRef2 = objectRef;
                            String str = strOptString;
                            C706280RgN c706280RgN2 = c706280RgN;
                            dynamicRecordContext2.b = effect2;
                            dynamicRecordContext2.a = objectRef2.element;
                            if (str.length() != 0 && ((strLIZIZ = StickerBindMusicKeva.LIZIZ(str)) == null || strLIZIZ.length() == 0)) {
                                C2268221DjV.LIZ().LJIILLIIL().getEffectService().createStickerMusicFetcher().LIZIZ(str, new ALambdaS860S0100000_29(c706280RgN2, 1177), AFLambdaS365S0000000_12.get$arr$(921), new ALambdaS190S1200000_29(c706280RgN2, dynamicRecordContext2, str, 1), true);
                                return;
                            } else {
                                dynamicRecordContext2.c = str;
                                C1388880m8Z.LIZJ(c706280RgN2, 100, 0, 0, "success");
                                return;
                            }
                        }
                        C1388880m8Z.LIZJ(c706280RgN, 0, 1, -1, "effect is null");
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        C706280RgN c706280RgN2 = c706280RgN;
                        int errorCode = e.getErrorCode();
                        String msg = e.getMsg();
                        Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                        C1388880m8Z.LIZJ(c706280RgN2, 0, 1, errorCode, msg);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                    public final void onProgress(Effect effect, int i, long j) {
                        C1388880m8Z.LIZJ(c706280RgN, i, -1, 0, "progress");
                    }
                });
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
