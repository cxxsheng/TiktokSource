package kotlin.jvm.internal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapp.util.phonecall.PhoneCallHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class ALambdaS93S1200000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS93S1200000_11 aLambdaS93S1200000_11, Object obj) {
        Flow create = (Flow) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        create.put(aLambdaS93S1200000_11.s0, ((JsRuntime.JsFileResult) aLambdaS93S1200000_11.l2).jsExeTs);
        return (Throwable) ((AbsentValue.Value) aLambdaS93S1200000_11.l1).getV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S1200000_11 aLambdaS93S1200000_11, Object obj) {
        BaseOperateResult it = (BaseOperateResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query info fail, errMsg:");
        sb.append(it);
        BdpLogger.d("AwemServiceImpl", StringBuilderCache.release(sb));
        FollowAwemeCallback followAwemeCallback = (FollowAwemeCallback) aLambdaS93S1200000_11.l1;
        if (followAwemeCallback != null) {
            followAwemeCallback.onFailure(-1, "get follow status fail");
        }
        InnerEventHelper.mpAwemeFollowResult(((AwemeServiceImpl) aLambdaS93S1200000_11.l2).getAppContext(), null, null, aLambdaS93S1200000_11.s0, Boolean.FALSE, null, "get_follow_status_fail", "cp_function_api");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS93S1200000_11 aLambdaS93S1200000_11, Object obj) {
        Bundle bundle;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(StartProcessKey.EntryType.key, ((PreloadEntryType) aLambdaS93S1200000_11.l1).name);
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        intent.putExtra(StartProcessKey.PreloadId.key, aLambdaS93S1200000_11.s0);
        ExtraParams extraParams = (ExtraParams) aLambdaS93S1200000_11.l2;
        if (extraParams != null && (bundle = extraParams.toBundle()) != null) {
            intent.putExtra(StartProcessKey.ExtraParams.key, bundle);
        }
        return intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS93S1200000_11 aLambdaS93S1200000_11, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (((HostInfoService) ((BdpAppContext) aLambdaS93S1200000_11.l1).getService(HostInfoService.class)).getCacheHostAppUserInfo().isLogin()) {
                PhoneCallHelper.INSTANCE.requestSchemaShowDialog((BdpAppContext) aLambdaS93S1200000_11.l1, aLambdaS93S1200000_11.s0, (ExtendOperateListener) aLambdaS93S1200000_11.l2);
            } else {
                HostService hostService = (HostService) ((BdpAppContext) aLambdaS93S1200000_11.l1).getService(HostService.class);
                final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS93S1200000_11.l1;
                final String str = aLambdaS93S1200000_11.s0;
                final ExtendOperateListener extendOperateListener = (ExtendOperateListener) aLambdaS93S1200000_11.l2;
                hostService.loginHostApp(new HostService.HostAppLoginListener() { // from class: com.tt.miniapp.util.phonecall.PhoneCallHelper$makePhoneCall$1$1
                    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                    public void onLoginUnSupport() {
                        extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                    }

                    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                    public void onLoginWhenBackground() {
                        extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_APP_BACKGROUND, null));
                    }

                    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                    public void onLoginFail(String failReason) {
                        Intrinsics.checkNotNullParameter(failReason, "failReason");
                        extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_LOGIN_CANCEL, null));
                    }

                    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                    public void onLoginSuccess(BdpUserInfo userInfo) {
                        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                        PhoneCallHelper.INSTANCE.requestSchemaShowDialog(bdpAppContext, str, extendOperateListener);
                    }
                });
            }
        } else {
            PhoneCallHelper.INSTANCE.realMakePhoneCall(((BdpAppContext) aLambdaS93S1200000_11.l1).getApplicationContext(), aLambdaS93S1200000_11.s0, (ExtendOperateListener) aLambdaS93S1200000_11.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S1200000_11(PreloadEntryType preloadEntryType, String str, ExtraParams extraParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = preloadEntryType;
        this.s0 = str;
        this.l2 = extraParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S1200000_11(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, String str, ExtendOperateListener<ICallManager.CallPhoneError> extendOperateListener) {
        super(1);
        this.$t = extendOperateListener;
        this.l1 = bdpAppContext;
        this.s0 = bdpAppContext2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S1200000_11(FollowAwemeCallback followAwemeCallback, AwemeServiceImpl awemeServiceImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = followAwemeCallback;
        this.l2 = awemeServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S1200000_11(String str, String str2, JsRuntime.JsFileResult jsFileResult, AbsentValue<Throwable>.Value<Throwable> value) {
        super(1);
        this.$t = value;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = jsFileResult;
    }
}
