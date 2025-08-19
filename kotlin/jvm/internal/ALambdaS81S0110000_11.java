package kotlin.jvm.internal;

import X.C0IUX;
import X.C477680IhX;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpVersionInfoService;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.Serializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.tt.miniapp.jsbridge.NativeBridgeAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public class ALambdaS81S0110000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS81S0110000_11 aLambdaS81S0110000_11, Object obj) {
        C0IUX it = (C0IUX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S0110000_11 aLambdaS81S0110000_11, Object obj) {
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        objectSerializer.key("nativeSDKVersion").value(MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
        String updateVersionStr = ((BaseBundleModel) aLambdaS81S0110000_11.l0).getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
        Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
        objectSerializer.key("sdkVersion").value(updateVersionStr);
        String tTWebviewVersionStr = ((BdpVersionInfoService) BdpManager.getInst().getService(BdpVersionInfoService.class)).getTTWebviewVersionStr();
        if (tTWebviewVersionStr == null) {
            tTWebviewVersionStr = "";
        }
        objectSerializer.key("ttWebviewVersion").value(tTWebviewVersionStr);
        objectSerializer.key("isNewPredefine").value(true);
        objectSerializer.key("useNativeBridge").value(NativeBridgeAB.available(((BaseBundleModel) aLambdaS81S0110000_11.l0).getBaseBundleModel()));
        if (aLambdaS81S0110000_11.z1) {
            Serializer serializerKey = objectSerializer.key("enableStrategyDebug");
            C477680IhX c477680IhX = RegulusManager.LIZ;
            serializerKey.value(RegulusManager.LJIIJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0110000_11(SearchBackgroundConfig searchBackgroundConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchBackgroundConfig;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS81S0110000_11(BaseBundleModel baseBundleModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseBundleModel;
        this.z1 = z;
    }
}
