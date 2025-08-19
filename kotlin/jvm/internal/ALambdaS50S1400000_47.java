package kotlin.jvm.internal;

import X.C2228841C5f;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CallContainerApiHandler;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudDownloadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler;
import com.tt.miniapp.cloud.CallContainerService;
import com.tt.miniapp.cloud.CloudPrefetchTask;
import com.tt.miniapp.cloud.CloudRequest;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes43.dex */
public class ALambdaS50S1400000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S1400000_47 aLambdaS50S1400000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpNetResponse second = ((CallContainerService) ((CallContainerApiHandler) aLambdaS50S1400000_47.l4).LIZLLL.getValue()).queryPrefetchResult((CloudRequest) aLambdaS50S1400000_47.l2).getSecond();
        if (second != null) {
            ((CallContainerApiHandler) aLambdaS50S1400000_47.l4).LIZIZ((CloudRequest) aLambdaS50S1400000_47.l2, second, "waitCache");
        } else {
            ((Runnable) aLambdaS50S1400000_47.l1).run();
        }
        ((CloudPrefetchTask) aLambdaS50S1400000_47.l3).setRequesting(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS50S1400000_47 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS50S1400000_47.invoke$1(kotlin.jvm.internal.ALambdaS50S1400000_47, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS50S1400000_47 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS50S1400000_47.invoke$2(kotlin.jvm.internal.ALambdaS50S1400000_47, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1400000_47(CloudDownloadFileApiHandler cloudDownloadFileApiHandler, AbsCloudDownloadFileApiHandler.ParamParser paramParser, File file, ApiInvokeInfo apiInvokeInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l4 = cloudDownloadFileApiHandler;
        this.l3 = paramParser;
        this.l2 = file;
        this.l1 = apiInvokeInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1400000_47(com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudDownloadFileApiHandler cloudDownloadFileApiHandler, C2228841C5f c2228841C5f, File file, ApiInvokeInfo apiInvokeInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l4 = cloudDownloadFileApiHandler;
        this.l3 = c2228841C5f;
        this.l2 = file;
        this.l1 = apiInvokeInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1400000_47(CallContainerApiHandler callContainerApiHandler, CloudRequest cloudRequest, String str, Runnable runnable, CloudPrefetchTask cloudPrefetchTask, int i) {
        super(2);
        this.$t = i;
        this.l4 = callContainerApiHandler;
        this.l2 = cloudRequest;
        this.s0 = str;
        this.l1 = runnable;
        this.l3 = cloudPrefetchTask;
    }
}
