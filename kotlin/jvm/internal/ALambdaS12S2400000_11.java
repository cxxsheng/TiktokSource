package kotlin.jvm.internal;

import android.content.Context;
import android.net.Uri;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.impl.handler.scene.AbsOperateSceneApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.scene.OperateSceneApiHandler;
import com.tt.miniapp.tmatest.BaseBundleHotUpdateHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS12S2400000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S2400000_11 aLambdaS12S2400000_11) {
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        final String str = aLambdaS12S2400000_11.s0;
        final String str2 = aLambdaS12S2400000_11.s1;
        final JSONObject jSONObject = (JSONObject) aLambdaS12S2400000_11.l4;
        final AbsOperateSceneApiHandler.ParamParser paramParser = (AbsOperateSceneApiHandler.ParamParser) aLambdaS12S2400000_11.l3;
        final OperateSceneApiHandler operateSceneApiHandler = (OperateSceneApiHandler) aLambdaS12S2400000_11.l5;
        final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS12S2400000_11.l2;
        bdpAwemeService.operateScene(str, str2, jSONObject, new BdpAwemeService.IOperateSceneListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.scene.OperateSceneApiHandler$handleApi$operation$1$1
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.IOperateSceneListener
            public void onResult(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("api: ");
                sb.append(str2);
                sb.append(" params: ");
                sb.append(jSONObject);
                sb.append(" code: ");
                sb.append(i);
                sb.append(" result: ");
                sb.append(errMsg);
                BdpLogger.d("OperateSceneApiHandler", StringBuilderCache.release(sb));
                if (i == 0) {
                    if (paramParser.isCheckScene()) {
                        OperateSceneApiHandler operateSceneApiHandler2 = operateSceneApiHandler;
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("isExist", Boolean.TRUE);
                        operateSceneApiHandler2.callbackOk(sandboxJsonObject);
                        return;
                    }
                    operateSceneApiHandler.callbackOk();
                    return;
                }
                operateSceneApiHandler.feedDirectNativeGameExitReason(bdpAppContext, str, true);
                AbsAsyncApiHandler.callbackFail$default(operateSceneApiHandler, errMsg, 0, 2, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S2400000_11 aLambdaS12S2400000_11) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("polling httpUrl=");
            sb.append(aLambdaS12S2400000_11.s1);
            BdpLogger.d("BaseBundleHotUpdateHelper", StringBuilderCache.release(sb));
        }
        BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with((Context) aLambdaS12S2400000_11.l2);
        if (Intrinsics.areEqual(((Uri) aLambdaS12S2400000_11.l5).getQueryParameter("onlyRestart"), "true")) {
            BaseBundleHotUpdateHelper.INSTANCE.restartMiniApp((Context) aLambdaS12S2400000_11.l2, aLambdaS12S2400000_11.s0);
        } else {
            BaseBundleHotUpdateHelper.INSTANCE.polling(aLambdaS12S2400000_11.s1, bdpNetworkManagerWith, (Context) aLambdaS12S2400000_11.l2, aLambdaS12S2400000_11.s0, ((Long) aLambdaS12S2400000_11.l3).longValue(), ((Integer) aLambdaS12S2400000_11.l4).intValue(), BaseBundleHotUpdateHelper.mPollingId.incrementAndGet());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S2400000_11(String str, String str2, JSONObject jSONObject, AbsOperateSceneApiHandler.ParamParser paramParser, OperateSceneApiHandler operateSceneApiHandler, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l4 = jSONObject;
        this.l3 = paramParser;
        this.l5 = operateSceneApiHandler;
        this.l2 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S2400000_11(String str, Context context, Uri uri, String str2, Long l, Integer num, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.l2 = context;
        this.l5 = uri;
        this.s0 = str2;
        this.l3 = l;
        this.l4 = num;
    }
}
