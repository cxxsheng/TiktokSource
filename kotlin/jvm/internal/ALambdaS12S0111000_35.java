package kotlin.jvm.internal;

import android.content.res.Resources;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiServiceImpl;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS12S0111000_35 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0111000_35 aLambdaS12S0111000_35) throws Resources.NotFoundException {
        if (aLambdaS12S0111000_35.z1) {
            RemoteDebugStatusView remoteDebugStatusView = (RemoteDebugStatusView) aLambdaS12S0111000_35.l0;
            remoteDebugStatusView.setConnected(remoteDebugStatusView.getMRemoteDebugManager().getServerType(), ((RemoteDebugStatusView) aLambdaS12S0111000_35.l0).getMRemoteDebugManager().getMIsPerformanceTest());
        } else {
            ((RemoteDebugStatusView) aLambdaS12S0111000_35.l0).setConnectRetry(aLambdaS12S0111000_35.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0111000_35 aLambdaS12S0111000_35) {
        ((TitleBarService) ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS12S0111000_35.l0).getAppContext().getService(TitleBarService.class)).setMenuButtonVisibility(aLambdaS12S0111000_35.z1);
        if (aLambdaS12S0111000_35.z1) {
            CollectionsKt__MutableCollectionsKt.removeAll(((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS12S0111000_35.l0).capsuleObservedWebViewIdList, new ALambdaS18S0001000_1(aLambdaS12S0111000_35.i2, 56));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("capsuleObservedWebViewIdList remove id=");
            sb.append(aLambdaS12S0111000_35.i2);
            sb.append(";list=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS12S0111000_35.l0).capsuleObservedWebViewIdList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb));
        } else {
            if (!((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS12S0111000_35.l0).capsuleObservedWebViewIdList.contains(Integer.valueOf(aLambdaS12S0111000_35.i2))) {
                ((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS12S0111000_35.l0).capsuleObservedWebViewIdList.add(Integer.valueOf(aLambdaS12S0111000_35.i2));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("capsuleObservedWebViewIdList add id=");
            sb2.append(aLambdaS12S0111000_35.i2);
            sb2.append(";list=");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(((InnerConfigNaviToolStatusUiServiceImpl) aLambdaS12S0111000_35.l0).capsuleObservedWebViewIdList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            BdpLogger.d("InnerConfigNaviToolStatusUiServiceImpl", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0111000_35(InnerConfigNaviToolStatusUiServiceImpl innerConfigNaviToolStatusUiServiceImpl, boolean z, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = innerConfigNaviToolStatusUiServiceImpl;
        this.z1 = z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0111000_35(boolean z, RemoteDebugStatusView remoteDebugStatusView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.z1 = z;
        this.l0 = remoteDebugStatusView;
        this.i2 = i;
    }
}
