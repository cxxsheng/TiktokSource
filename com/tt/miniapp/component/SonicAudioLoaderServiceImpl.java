package com.tt.miniapp.component;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.audio.SonicAudioLoaderService;
import com.bytedance.sonic.base.SonicApp;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicAudioLoaderServiceImpl implements SonicAudioLoaderService {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;

    public static final class Companion {
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicAudioLoaderService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicAudioLoaderService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicAudioLoaderService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        SonicAudioLoaderService.DefaultImpls.onInit(this, sonicApp);
    }

    public SonicAudioLoaderServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.sonic.audio.SonicAudioLoaderService
    public void load(final String url, final SonicAudioLoaderService.ISonicAudioLoaderListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load audio, url=");
        sb.append(url);
        BdpLogger.i("SonicAudioLoaderServiceI", StringBuilderCache.release(sb));
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        Chain<N> map = chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.tt.miniapp.component.SonicAudioLoaderServiceImpl.load.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj) throws IOException {
                InputStream realStream;
                Flow map2 = flow;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                if (url.length() == 0) {
                    throw new IllegalArgumentException("url is empty");
                }
                BdpNetResponse bdpNetResponse = BdpNetworkManager.Companion.with(this.appContext.getApplicationContext()).get(this.appContext, url, BdpFromSource.sonic);
                long jContentLength = bdpNetResponse.contentLength();
                if (jContentLength > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get audio response, length=");
                    sb2.append(jContentLength);
                    BdpLogger.i("SonicAudioLoaderServiceI", StringBuilderCache.release(sb2));
                    listener.onResponse((int) jContentLength);
                    BdpResponseBody body = bdpNetResponse.getBody();
                    if (body != null) {
                        realStream = body.getRealStream();
                    } else {
                        realStream = null;
                    }
                    byte[] bArr = new byte[8192];
                    if (realStream != null) {
                        while (true) {
                            int i = realStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            listener.onData(bArr, i);
                        }
                    }
                    listener.onEnd();
                    BdpLogger.i("SonicAudioLoaderServiceI", "load audio finished");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("response is empty");
            }
        });
        final ALambdaS972S0100000_35 aLambdaS972S0100000_35 = new ALambdaS972S0100000_35(listener, 46);
        map.catchJava(Exception.class, new ICnCall() { // from class: com.tt.miniapp.component.SonicAudioLoaderServiceImpl$load$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Exception param, Flow flow) {
                Function2 function2 = aLambdaS972S0100000_35;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }
}
