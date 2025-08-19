package com.tt.miniapp.video.plugin.feature.darkwatermark;

import X.C0JU5;
import X.C0JU6;
import X.C0JU7;
import X.C0JU9;
import X.C0JUA;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.util.NetUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes4.dex */
public final class DarkWaterMarkRequester extends C0JU5 {
    public static final Companion Companion = new Companion();
    public static final HashMap<String, DarkWaterMarkRequester> requesterMap = new HashMap<>();
    public final Lazy cacheDataSp$delegate;
    public final Lazy cacheDataSpEditor$delegate;
    public Function1<? super List<String>, Unit> callback;
    public final String keyName;

    public final String getKeyName() {
        return this.keyName;
    }

    private final SharedPreferences.Editor getCacheDataSpEditor() {
        return (SharedPreferences.Editor) this.cacheDataSpEditor$delegate.getValue();
    }

    public final SharedPreferences getCacheDataSp() {
        return (SharedPreferences) this.cacheDataSp$delegate.getValue();
    }

    public final void cancelRequest() {
        BdpLogger.i("DarkWaterMarkRequester", "onRequestComplete cancelRequest");
        this.callback = null;
    }

    public static final class Companion {
        public final DarkWaterMarkRequester obtain(MiniAppContext miniAppContext) {
            Application applicationContext;
            AppInfo appInfo;
            String appId;
            if (miniAppContext == null || (applicationContext = miniAppContext.getApplicationContext()) == null || (appInfo = miniAppContext.getAppInfo()) == null || (appId = appInfo.getAppId()) == null) {
                return null;
            }
            String openId = ((SandboxAppService) miniAppContext.getService(SandboxAppService.class)).getOpenId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_data_");
            sb.append(appId);
            sb.append(openId);
            String strRelease = StringBuilderCache.release(sb);
            HashMap<String, DarkWaterMarkRequester> map = DarkWaterMarkRequester.requesterMap;
            DarkWaterMarkRequester darkWaterMarkRequester = map.get(strRelease);
            if (darkWaterMarkRequester == null) {
                DarkWaterMarkRequester darkWaterMarkRequester2 = new DarkWaterMarkRequester(strRelease, applicationContext);
                map.put(strRelease, darkWaterMarkRequester2);
                return darkWaterMarkRequester2;
            }
            return darkWaterMarkRequester;
        }
    }

    public DarkWaterMarkRequester(String keyName, Context context) {
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(context, "context");
        this.keyName = keyName;
        this.cacheDataSp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, 671));
        this.cacheDataSpEditor$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 672));
    }

    public final void onRequestComplete(String str, C0JUA c0jua) {
        List<String> list;
        C0JU9 c0ju9;
        List<String> list2;
        C0JU9 c0ju92;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestComplete ");
        if (c0jua != null && (c0ju92 = c0jua.LIZIZ) != null) {
            list = c0ju92.LIZ;
        } else {
            list = null;
        }
        sb.append(list);
        sb.append(", ");
        sb.append(this.callback);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("DarkWaterMarkRequester", objArr);
        if (c0jua != null && (c0ju9 = c0jua.LIZIZ) != null && (list2 = c0ju9.LIZ) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorPutStringSet = getCacheDataSpEditor().putStringSet(this.keyName, CollectionsKt___CollectionsKt.toSet(list2));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.keyName);
            sb2.append("_request_time");
            editorPutStringSet.putLong(StringBuilderCache.release(sb2), jCurrentTimeMillis).apply();
            Function1<? super List<String>, Unit> function1 = this.callback;
            if (function1 != null) {
                function1.invoke(list2);
            }
        }
        this.callback = null;
    }

    public final void requestImage(final MiniAppContext miniAppContext, Function1<? super List<String>, Unit> callback) {
        AppInfo appInfo;
        final String appId;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (miniAppContext != null && (appInfo = miniAppContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null) {
            final String openId = ((SandboxAppService) miniAppContext.getService(SandboxAppService.class)).getOpenId();
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences cacheDataSp = getCacheDataSp();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.keyName);
            sb.append("_request_time");
            if (jCurrentTimeMillis - cacheDataSp.getLong(StringBuilderCache.release(sb), 0L) > 21600000) {
                getCacheDataSpEditor().remove(this.keyName).apply();
                BdpLogger.d("DarkWaterMarkRequester", "requestImage, clear cache");
            }
            Set<String> stringSet = getCacheDataSp().getStringSet(this.keyName, null);
            if (stringSet != null) {
                BdpLogger.d("DarkWaterMarkRequester", "requestImage, use cache");
                callback.invoke(CollectionsKt___CollectionsKt.toList(stringSet));
            } else {
                this.callback = callback;
                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkRequester.requestImage.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jLongValue;
                        if (!NetUtil.isConnect(miniAppContext.getApplicationContext())) {
                            this.onRequestComplete(appId, null);
                            return;
                        }
                        String appId2 = BdpAppInfoUtil.getInstance().getAppId();
                        if (appId2 == null) {
                            appId2 = "";
                        }
                        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(appId);
                        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId(appId)");
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(deviceId);
                        if (longOrNull != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        final C0JU6 c0ju6 = new C0JU6(appId, appId2, jLongValue);
                        c0ju6.LIZLLL = openId;
                        DarkWaterMarkRequester darkWaterMarkRequester = this;
                        C0JU7 c0ju7 = new C0JU7(c0ju6);
                        final DarkWaterMarkRequester darkWaterMarkRequester2 = this;
                        final String str = appId;
                        darkWaterMarkRequester.requestGetDarkWaterMark(c0ju7, new RequestCallback<C0JUA>() { // from class: com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkRequester.requestImage.2.1
                            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                            public void onResult(NetResult<C0JUA> result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("requestImage request:");
                                sb2.append(c0ju6.LIZ());
                                sb2.append(". result:");
                                sb2.append(result.origin);
                                BdpLogger.i("DarkWaterMarkRequester", StringBuilderCache.release(sb2));
                                C0JUA c0jua = result.data;
                                if (c0jua != null) {
                                    Intrinsics.checkNotNull(c0jua);
                                    if (c0jua.LIZ == 0) {
                                        darkWaterMarkRequester2.onRequestComplete(str, result.data);
                                        return;
                                    }
                                }
                                darkWaterMarkRequester2.onRequestComplete(str, null);
                            }
                        });
                    }
                });
            }
        }
    }
}
