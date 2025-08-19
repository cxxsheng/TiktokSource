package com.bytedance.ies.ugc.aweme.tempo.impl.bridge;

import X.AbstractC812540VnN;
import X.C1868210ybg;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.BulletPreloadBridge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletPreloadBridge extends AbstractC812540VnN {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 219));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e7  */
    @Override // X.AbstractC812540VnN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List<?> r17) throws java.lang.NumberFormatException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.tempo.impl.bridge.BulletPreloadBridge.LIZ(java.util.List):java.lang.Object");
    }

    public final void LJ(Context context, FunctionToken functionToken) {
        IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get("default_bid", IWebPreCreateService.class);
        if (iWebPreCreateService == null) {
            BulletLogger.INSTANCE.printLog("Preload fail, PreCreate service = null", LogLevel.I, "XPreload");
            if (functionToken != null) {
                LIZLLL(functionToken, -1, "Preload Fail, PreCreate service = null");
                return;
            }
            return;
        }
        BulletLogger.INSTANCE.printLog("Start PreCreate", LogLevel.I, "XPreload");
        iWebPreCreateService.submitPreCreateWebView(context);
        if (functionToken == null) {
            return;
        }
        LIZLLL(functionToken, 1, "Preload Success");
    }

    public final void LIZLLL(FunctionToken functionToken, int i, String str) {
        Card card;
        C1868210ybg c1868210ybg = this.LIZ;
        Object obj = null;
        if (c1868210ybg != null) {
            obj = c1868210ybg.LJFF;
        }
        if ((obj instanceof Card) && (card = (Card) obj) != null && card.LJI()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", Integer.valueOf(i));
            linkedHashMap.put("msg", str);
            functionToken.invoke(linkedHashMap);
        }
    }

    public final void LJFF(Context context, Uri uri, long j, final FunctionToken functionToken) {
        IPreRenderService iPreRenderService = (IPreRenderService) this.LIZIZ.getValue();
        if (iPreRenderService != null) {
            iPreRenderService.preRender(uri, context, j * 1000, new IPreRenderCallback() { // from class: X.0pso
                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onSuccess(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    BulletLogger.INSTANCE.printLog("PreRender Success", LogLevel.I, "XPreload");
                    FunctionToken functionToken2 = functionToken;
                    if (functionToken2 != null) {
                        this.LIZLLL(functionToken2, 1, "Preload Success");
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onFailed(PoolResult result, String str) {
                    String str2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    int i = C1532890psq.LIZ[result.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    str2 = "NULL";
                                } else {
                                    str2 = "FAIL_EXCEPTION";
                                }
                            } else {
                                str2 = "FAIL_INVALID";
                            }
                        } else {
                            str2 = "FAIL_LOAD_ERROR";
                        }
                    } else {
                        str2 = "FAIL_EXISTS";
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreRender Failed ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreload");
                    FunctionToken functionToken2 = functionToken;
                    if (functionToken2 != null) {
                        BulletPreloadBridge bulletPreloadBridge = this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PoolResult:");
                        sb2.append(str2);
                        sb2.append(',');
                        if (str == null) {
                            str = "Preload Fail";
                        }
                        sb2.append(str);
                        bulletPreloadBridge.LIZLLL(functionToken2, -1, StringBuilderCache.release(sb2));
                    }
                }
            });
        }
        if (this.LIZIZ.getValue() == null && functionToken != null) {
            LIZLLL(functionToken, -1, "poolservice = null");
        }
    }
}
