package com.bytedance.sdk.xbridge.cn.auth;

import O.O;
import X.C1520960pZb;
import X.C1522280pbj;
import X.C1522290pbk;
import X.C1522340pbp;
import X.C1522420pbx;
import X.InterfaceC1522260pbh;
import com.GlobalProxyLancet;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthErrorCode;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthMode;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthSuccessCode;
import com.bytedance.sdk.xbridge.cn.auth.bean.FeAuthConfigSource;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes26.dex */
public final class WebAuthVerifier {
    public final ArgusWebDelegate LIZ;
    public InterfaceC1522260pbh LIZIZ = new InterfaceC1522260pbh() { // from class: X.0pbu
        @Override // X.InterfaceC1522260pbh
        public final void log(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    };
    public final ConcurrentHashMap<String, C1522280pbj> LIZJ = new ConcurrentHashMap<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(207));

    public final void LIZLLL(final String str) {
        Runnable runnable = new Runnable() { // from class: X.0pbs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.log("XBridge-auth", str);
            }
        };
        if (C1522420pbx.LIZ == null) {
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor()");
            C1522420pbx.LIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        }
        ExecutorService executorService = C1522420pbx.LIZ;
        Intrinsics.checkNotNull(executorService);
        executorService.submit(runnable);
    }

    public WebAuthVerifier(ArgusWebDelegate argusWebDelegate) {
        this.LIZ = argusWebDelegate;
    }

    public final C1520960pZb LIZIZ(String appId, C1522340pbp bridgeInfo, String callNamespace) {
        C1520960pZb c1520960pZbLIZ;
        AuthMode authMode;
        String str;
        int iLIZLLL;
        String strTake;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(bridgeInfo, "bridgeInfo");
        Intrinsics.checkNotNullParameter(callNamespace, "callNamespace");
        String str2 = bridgeInfo.LIZLLL;
        if (str2 == null) {
            c1520960pZbLIZ = new C1520960pZb(false, false, "empty url", AuthErrorCode.URL_EMPTY, null, 50);
        } else if (PermissionConfigV2Parser.LIZ.isEmpty()) {
            c1520960pZbLIZ = new C1520960pZb(true, false, "all permission config not found", null, AuthSuccessCode.NO_AUTH_PACKAGE, 42);
        } else {
            C1522280pbj c1522280pbjLIZJ = LIZJ(str2, appId, callNamespace);
            Pair<AuthBridgeAccess, Boolean> pairLIZIZ = c1522280pbjLIZJ.LIZIZ(bridgeInfo);
            AuthBridgeAccess first = pairLIZIZ.getFirst();
            boolean zBooleanValue = pairLIZIZ.getSecond().booleanValue();
            c1520960pZbLIZ = c1522280pbjLIZJ.LIZ(bridgeInfo, first);
            c1520960pZbLIZ.LJIIJJI = str2;
            if (zBooleanValue) {
                authMode = AuthMode.STANDARD_H5_V3_FORCE_PRIVATE;
            } else {
                authMode = AuthMode.STANDARD_H5_V3;
            }
            c1520960pZbLIZ.LJIIL = authMode;
            c1520960pZbLIZ.LJII = first;
            C1522290pbk c1522290pbk = c1522280pbjLIZJ.LIZ;
            c1520960pZbLIZ.LJIIJ = c1522290pbk.LJFF;
            FeAuthConfigSource feAuthConfigSource = c1522290pbk.LJI;
            Intrinsics.checkNotNullParameter(feAuthConfigSource, "<set-?>");
            c1520960pZbLIZ.LJIIIIZZ = feAuthConfigSource;
            C1522290pbk c1522290pbk2 = c1522280pbjLIZJ.LIZ;
            c1520960pZbLIZ.LJIIIZ = c1522290pbk2.LIZ;
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(c1522290pbk2.LJFF);
            if (intOrNull != null && intOrNull.intValue() > 0) {
                str = "";
            } else {
                str = callNamespace;
            }
            if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
                iLIZLLL = PermissionConfigV2Parser.LIZLLL("");
            } else {
                iLIZLLL = PermissionConfigV2Parser.LIZLLL(str);
            }
            c1520960pZbLIZ.LJI = iLIZLLL;
        }
        Boolean boolValueOf = Boolean.valueOf(c1520960pZbLIZ.LIZ);
        Integer numValueOf = Integer.valueOf(c1520960pZbLIZ.LIZ());
        String strLIZIZ = c1520960pZbLIZ.LIZIZ();
        String str3 = bridgeInfo.LIZ;
        if (str2 != null) {
            strTake = StringsKt___StringsKt.take(str2, CameraPositionSearchWaitTime.DEFAULT);
        } else {
            strTake = null;
        }
        LIZLLL(O.C("End H5 auth v3. result: ", boolValueOf, ", auth code: ", numValueOf, ", status: ", strLIZIZ, ", method name: ", str3, ", namespace: ", callNamespace, ", authUrl: ", strTake, ", fe id: ", c1520960pZbLIZ.LJIIJ));
        return c1520960pZbLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009c  */
    @kotlin.Deprecated(message = "废弃，有前端兼容性问题", replaceWith = @kotlin.ReplaceWith(expression = "checkBridgeAuthNew", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1520960pZb LIZ(java.lang.String r16, X.C1522340pbp r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.auth.WebAuthVerifier.LIZ(java.lang.String, X.0pbp, java.lang.String):X.0pZb");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1522280pbj LIZJ(java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.auth.WebAuthVerifier.LIZJ(java.lang.String, java.lang.String, java.lang.String):X.0pbj");
    }
}
