package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud;

import X.InterfaceC487460IxJ;
import android.net.Uri;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType;
import com.minigame.merge.interactgame.cloud.AwemeCloudHelper;
import com.minigame.merge.interactgame.cloud.AwemeCloudRequester;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CloudSocketInterceptor implements IWebSocketInterceptor {
    @Override // com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor
    public JSONObject interceptHeader(BdpAppContext appContext, JSONObject jSONObject, JSONObject requestExtra) throws JSONException {
        String openId;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!Intrinsics.areEqual(new AwemeCloudHelper(appContext).LIZLLL.getValue(), "wss://cloud-ws.douyin.com/ws/connect/") && (openId = ((SandboxAppService) appContext.getService(SandboxAppService.class)).getOpenId()) != null) {
            jSONObject.put("X-TT-OPENID", openId);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor
    public String interceptUrl(BdpAppContext appContext, final String url, final JSONObject requestExtra) throws InterruptedException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = url;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new AwemeCloudRequester(appContext).LIZLLL(AwemeCloudConstant$RefreshFromSource.ConnectContainer, new InterfaceC487460IxJ() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudSocketInterceptor.interceptUrl.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudSocketInterceptor$interceptUrl$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AwemeCloudConstant$ResultType.values().length];
                    try {
                        iArr[AwemeCloudConstant$ResultType.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.clo3.CloudSocketInterceptor$interceptUrl$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.NotLogin.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.int4.ha.clo3.CloudSocketInterceptor$interceptUrl$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.NetworkError.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.int4.ha.clo3.CloudSocketInterceptor$interceptUrl$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Object, java.lang.String] */
            @Override // X.InterfaceC487460IxJ
            public void onComplete(AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                int i = WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        countDownLatch.countDown();
                        throw new RuntimeException(str);
                    }
                    countDownLatch.countDown();
                    throw new RuntimeException("network unavailable");
                }
                Ref.ObjectRef<String> objectRef2 = objectRef;
                Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(JSONObjectProtectorUtils.getLong(requestExtra, "timestamp"));
                sb.append('_');
                sb.append(JSONObjectProtectorUtils.getInt(requestExtra, "taskId"));
                ?? string = builderBuildUpon.appendQueryParameter("client_sessionid", StringBuilderCache.release(sb)).appendQueryParameter("sid", extra.optString("sid")).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "parse(url).buildUpon()\n …      .build().toString()");
                objectRef2.element = string;
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        return (String) objectRef.element;
    }
}
