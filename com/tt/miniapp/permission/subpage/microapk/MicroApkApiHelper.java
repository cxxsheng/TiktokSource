package com.tt.miniapp.permission.subpage.microapk;

import X.C0J6G;
import X.C0J6I;
import X.C476070Iew;
import X.C476090Iey;
import X.C476100Iez;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsMicroApkConfig;
import com.tt.miniapp.event.Event;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MicroApkApiHelper {
    public static final MicroApkApiHelper INSTANCE = new MicroApkApiHelper();

    public interface MicroApkApiListener {
        void fail(Integer num, String str);

        void success(C0J6I c0j6i);
    }

    public final void requestUploadUser(final BdpAppContext bdpAppContext, MicroApkApiListener microApkApiListener) {
        MicroApkApiHelper$requestUploadUser$listenerWrapper$1 microApkApiHelper$requestUploadUser$listenerWrapper$1 = new MicroApkApiHelper$requestUploadUser$listenerWrapper$1(microApkApiListener, bdpAppContext);
        if (bdpAppContext == null) {
            microApkApiHelper$requestUploadUser$listenerWrapper$1.fail(-1, "mAppContext == null");
            return;
        }
        Chain<NetResult<C476070Iew>> chainRequestUploadUser = new AbsMicroApkConfig() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestUploadUser$microApkConfig$1
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public String getHostSessionParam() {
                String hostClientSessionId = ((AwemeService) this.$mAppContext.getService(AwemeService.class)).getHostClientSessionId();
                if (hostClientSessionId == null) {
                    return "";
                }
                return hostClientSessionId;
            }

            {
                super(this.$mAppContext);
            }
        }.requestUploadUser();
        chainRequestUploadUser.runOnIO();
        Chain<N> map = chainRequestUploadUser.map(new ALambdaS948S0100000_11(microApkApiHelper$requestUploadUser$listenerWrapper$1, 604));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(microApkApiHelper$requestUploadUser$listenerWrapper$1, 605);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestUploadUser$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void requestGetProactiveMsgConfig(final BdpAppContext bdpAppContext, MicroApkApiListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MicroApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1 microApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1 = new MicroApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1(listener, bdpAppContext);
        if (bdpAppContext == null) {
            microApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1.fail(-1, "mAppContext == null");
            return;
        }
        Chain<NetResult<C0J6I>> chainRequestGetProactiveMsgConfig = new AbsMicroApkConfig() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestGetProactiveMsgConfig$microApkConfig$1
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public String getHostSessionParam() {
                String hostClientSessionId = ((AwemeService) this.$mAppContext.getService(AwemeService.class)).getHostClientSessionId();
                if (hostClientSessionId == null) {
                    return "";
                }
                return hostClientSessionId;
            }

            {
                super(this.$mAppContext);
            }
        }.requestGetProactiveMsgConfig();
        chainRequestGetProactiveMsgConfig.runOnIO();
        Chain<N> map = chainRequestGetProactiveMsgConfig.map(new ALambdaS948S0100000_11(microApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1, 600));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(microApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1, 601);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestGetProactiveMsgConfig$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void reportMicroApkApiError(BdpAppContext bdpAppContext, String apiName, boolean z, Integer num, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Event.Builder builder = Event.builder("mp_add_desktop_method_result", bdpAppContext, null, null);
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        builder.kv("result_type", str2);
        builder.kv("api", apiName);
        builder.kv("code", num);
        builder.kv("message", str);
        builder.flush();
    }

    public final void requestSetProactiveMsgConfig(final BdpAppContext bdpAppContext, boolean z, long j, long j2, MicroApkApiListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1 microApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1 = new MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1(listener, bdpAppContext);
        if (bdpAppContext == null) {
            microApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1.fail(-1, "mAppContext == null");
            return;
        }
        AbsMicroApkConfig absMicroApkConfig = new AbsMicroApkConfig() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestSetProactiveMsgConfig$microApkConfig$1
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public String getHostSessionParam() {
                String hostClientSessionId = ((AwemeService) this.$mAppContext.getService(AwemeService.class)).getHostClientSessionId();
                if (hostClientSessionId == null) {
                    return "";
                }
                return hostClientSessionId;
            }

            {
                super(this.$mAppContext);
            }
        };
        C0J6G c0j6g = new C0J6G();
        c0j6g.LIZ = Boolean.valueOf(z);
        c0j6g.LIZIZ = Long.valueOf(j);
        c0j6g.LIZJ = Long.valueOf(j2);
        Chain<NetResult<C476090Iey>> chainRequestSetProactiveMsgConfig = absMicroApkConfig.requestSetProactiveMsgConfig(new C476100Iez(c0j6g));
        chainRequestSetProactiveMsgConfig.runOnIO();
        Chain<N> map = chainRequestSetProactiveMsgConfig.map(new ALambdaS948S0100000_11(microApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1, 602));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(microApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1, 603);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestSetProactiveMsgConfig$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }
}
