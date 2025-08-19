package kotlin.jvm.internal;

import X.C146D;
import X.C1569150qpK;
import X.C21615119bm;
import X.InterfaceC1564960qiZ;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class ALambdaS13S0600000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0600000_31 aLambdaS13S0600000_31) {
        View rootView;
        Aweme aweme = (Aweme) aLambdaS13S0600000_31.l2;
        C1569150qpK c1569150qpK = (C1569150qpK) aLambdaS13S0600000_31.l5;
        C146D c146d = (C146D) aLambdaS13S0600000_31.l4;
        Context context = (Context) aLambdaS13S0600000_31.l3;
        C21615119bm c21615119bm = (C21615119bm) aLambdaS13S0600000_31.l1;
        InterfaceC1564960qiZ interfaceC1564960qiZ = (InterfaceC1564960qiZ) aLambdaS13S0600000_31.l0;
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        String strLJII = c1569150qpK.LJII();
        if (c146d != null) {
            rootView = c146d.getRootView();
        } else {
            rootView = null;
        }
        AdLynxCardManager.LIZ.LJIIJ(c1569150qpK, aweme, context, iAdOpenUtilsServiceLIZ.LJJIJL(rootView, aweme, strLJII), c21615119bm, interfaceC1564960qiZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a7 A[Catch: all -> 0x00c7, TryCatch #0 {all -> 0x00c7, blocks: (B:2:0x0000, B:4:0x002e, B:6:0x0038, B:8:0x0059, B:9:0x008d, B:11:0x0099, B:13:0x00a7), top: B:22:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS13S0600000_31 r9) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS13S0600000_31.invoke$0(kotlin.jvm.internal.ALambdaS13S0600000_31):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a7 A[Catch: all -> 0x00c7, TryCatch #0 {all -> 0x00c7, blocks: (B:2:0x0000, B:4:0x002e, B:6:0x0038, B:8:0x0059, B:9:0x008d, B:11:0x0099, B:13:0x00a7), top: B:22:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS13S0600000_31 r9) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS13S0600000_31.invoke$1(kotlin.jvm.internal.ALambdaS13S0600000_31):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S0600000_31(BaseBridgeCall baseBridgeCall, BaseBridgeCall<INPUT> baseBridgeCall2, BridgeCallContext bridgeCallContext, BDXBridge<INPUT, OUTPUT> bDXBridge, INPUT input, IDLXBridgeMethod iDLXBridgeMethod, BridgeResultCallback<OUTPUT> bridgeResultCallback) {
        super(0);
        this.$t = bridgeResultCallback;
        this.l0 = baseBridgeCall;
        this.l1 = baseBridgeCall2;
        this.l5 = bridgeCallContext;
        this.l4 = bDXBridge;
        this.l3 = input;
        this.l2 = iDLXBridgeMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0600000_31(Aweme aweme, C1569150qpK c1569150qpK, C146D c146d, Context context, C21615119bm c21615119bm, InterfaceC1564960qiZ interfaceC1564960qiZ, int i) {
        super(0);
        this.$t = i;
        this.l2 = aweme;
        this.l5 = c1569150qpK;
        this.l4 = c146d;
        this.l3 = context;
        this.l1 = c21615119bm;
        this.l0 = interfaceC1564960qiZ;
    }
}
