package kotlin.jvm.internal;

import X.C2339531GbE;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.AddressSDKLog;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ALambdaS196S1200000_51 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS196S1200000_51 aLambdaS196S1200000_51, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((Throwable) obj, "<anonymous parameter 0>");
        DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = (DeclarativeVideoPlayBoxViewBaseImpl) aLambdaS196S1200000_51.l2;
        declarativeVideoPlayBoxViewBaseImpl.mVideoUrl = aLambdaS196S1200000_51.s0;
        declarativeVideoPlayBoxViewBaseImpl.initVideoContainer();
        ((DeclarativeVideoPlayBoxViewBaseImpl) aLambdaS196S1200000_51.l2).legacyPlay((Function0) aLambdaS196S1200000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS196S1200000_51 aLambdaS196S1200000_51, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        String str = (String) obj2;
        if (jSONObject != null) {
            AddressSDK addressSDK = AddressSDK.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSession success: request=");
            sb.append(aLambdaS196S1200000_51.s0);
            sb.append(" return=");
            sb.append(C2339531GbE.LIZIZ(jSONObject));
            AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
            AddressSDK.LJIILLIIL((JSONObject) aLambdaS196S1200000_51.l2, jSONObject);
            synchronized (addressSDK) {
                AddressSDK.LIZIZ.LIZLLL.LIZIZ = jSONObject;
            }
            IResultCallback iResultCallback = (IResultCallback) aLambdaS196S1200000_51.l1;
            if (iResultCallback != null) {
                IResultCallback.DefaultImpls.onSuccess$default(iResultCallback, null, 1, null);
            }
        } else {
            synchronized (AddressSDK.LIZ) {
                AddressSDK.LIZIZ.LIZLLL.LIZ();
            }
            IResultCallback iResultCallback2 = (IResultCallback) aLambdaS196S1200000_51.l1;
            if (iResultCallback2 != null) {
                iResultCallback2.onFailed(0, str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS196S1200000_51(DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl, DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl2, String str, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l2 = declarativeVideoPlayBoxViewBaseImpl;
        this.s0 = declarativeVideoPlayBoxViewBaseImpl2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1200000_51(String str, JSONObject jSONObject, IResultCallback iResultCallback, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l2 = jSONObject;
        this.l1 = iResultCallback;
    }
}
