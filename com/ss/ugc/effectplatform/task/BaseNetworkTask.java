package com.ss.ugc.effectplatform.task;

import X.AbstractC2317351FgY;
import X.C2315881FeB;
import X.C2318031Fhe;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BaseNetworkTask<T, R extends AbstractC2317351FgY<T>> extends BaseTask {
    public final INetworkClient LJIIIZ;
    public final IJsonConverter LJIIJ;
    public final CallbackManager LJIIJJI;
    public final String LJIIL;
    public final boolean LJIILIIL;
    public final int LJIILJJIL;
    public String LJIILL;

    public abstract NetRequest LJIIIZ();

    public String LJIIJ(String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return response;
    }

    public int LJIIJJI() {
        return BuildConfig.VERSION_CODE;
    }

    public int LJIIL() {
        return 1;
    }

    public R LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(stream, "stream");
        return null;
    }

    public abstract R LJIL(IJsonConverter iJsonConverter, String str);

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50((BaseNetworkTask) this, 463));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026f  */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    @Override // com.ss.ugc.effectplatform.task.BaseTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZLLL() {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.BaseNetworkTask.LIZLLL():void");
    }

    public final void LJIILLIIL(ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        String str = this.LJIIL;
        if (str != null) {
            IEffectPlatformBaseListener<T> iEffectPlatformBaseListenerLIZ = this.LJIIJJI.LIZ(str);
            if (iEffectPlatformBaseListenerLIZ != null) {
                iEffectPlatformBaseListenerLIZ.onFail(null, exceptionResult);
            }
            this.LJIIJJI.LIZJ(this.LJIIL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJI(AbstractC2317351FgY result) {
        String str;
        Intrinsics.checkNotNullParameter(result, "result");
        Object responseData = result.getResponseData();
        if (responseData != null && (str = this.LJIIL) != null) {
            IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIIJJI.LIZ(str);
            if (iEffectPlatformBaseListenerLIZ != 0) {
                iEffectPlatformBaseListenerLIZ.onSuccess(responseData);
            }
            this.LJIIJJI.LIZJ(this.LJIIL);
        }
    }

    public final Pair<R, String> LJIJJ(NetResponse netResponse, IJsonConverter iJsonConverter) throws NetException {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZ = C2315881FeB.LIZ(netResponse.LIZIZ);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        LJIIJ(strLIZ);
        if (strLIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            AbstractC2317351FgY abstractC2317351FgYLJIL = LJIL(iJsonConverter, strLIZ);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FetchList][ID: ");
            sb.append((Object) this.LJIIL);
            sb.append("][");
            sb.append(getTag());
            sb.append("][Json解析][String - ");
            sb.append(jCurrentTimeMillis2);
            sb.append("][Json - ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis3);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
            return new Pair<>(abstractC2317351FgYLJIL, strLIZ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[LogId:");
        sb2.append(this.LJIILL);
        sb2.append("][");
        sb2.append(getTag());
        sb2.append("][net response returned empty response!][LogId:");
        sb2.append(this.LJIILL);
        sb2.append("][errorMsg: ");
        sb2.append((Object) netResponse.LIZLLL);
        sb2.append(']');
        throw new NetException(-2, StringBuilderCache.release(sb2));
    }

    public void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        if (this.LJIIL != null) {
            LJIIIIZZ(new ALambdaS575S0200000_50((BaseNetworkTask) this, exceptionResult, (ExceptionResult) 84));
        }
    }

    public final void LJIILIIL(long j, long j2, long j3) {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FetchList][ID: ");
        sb.append((Object) this.LJIIL);
        sb.append("][");
        sb.append(getTag());
        sb.append("][Net - ");
        sb.append(j2 - j);
        sb.append("][Json - ");
        sb.append(j3 - j2);
        sb.append("][Disk - ");
        sb.append(System.currentTimeMillis() - j3);
        sb.append("][Total - ");
        sb.append(System.currentTimeMillis() - j);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease);
    }

    public void LJIIZILJ(long j, long j2, long j3, R result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Object responseData = result.getResponseData();
        if (responseData != null && this.LJIIL != null) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, (BaseNetworkTask<int, R>) responseData, 85));
        }
    }

    public /* synthetic */ BaseNetworkTask(INetworkClient iNetworkClient, IJsonConverter iJsonConverter, CallbackManager callbackManager, String str, boolean z) {
        this(iNetworkClient, iJsonConverter, callbackManager, str, z, 0);
    }

    public void LJIJ(long j, long j2, long j3, String json, R result) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(result, "result");
        LJIIZILJ(j, j2, j3, result);
    }

    public void LJIILJJIL(long j, long j2, long j3, String str, String str2, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        LJIILL(str, str2, exceptionResult);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseNetworkTask(INetworkClient iNetworkClient, IJsonConverter iJsonConverter, CallbackManager callbackManager, String str, boolean z, int i) {
        super(str, callbackManager);
        Intrinsics.checkNotNullParameter(callbackManager, "callbackManager");
        this.LJIIIZ = iNetworkClient;
        this.LJIIJ = iJsonConverter;
        this.LJIIJJI = callbackManager;
        this.LJIIL = str;
        this.LJIILIIL = z;
        this.LJIILJJIL = i;
        this.LJIILL = "";
    }
}
