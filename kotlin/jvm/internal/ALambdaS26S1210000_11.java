package kotlin.jvm.internal;

import android.widget.CompoundButton;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpMultipart;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.permission.subpage.LifeServicePermissionSettingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS26S1210000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S1210000_11 aLambdaS26S1210000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return jsc.exeJsFileIfNot(aLambdaS26S1210000_11.s0, (Long) aLambdaS26S1210000_11.l2, aLambdaS26S1210000_11.z3, (Function0) aLambdaS26S1210000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S1210000_11 aLambdaS26S1210000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.errInfo.errCode == DefLocalErrorCode.success.code) {
            ((LifeServicePermissionSettingActivity) aLambdaS26S1210000_11.l2).recordPermissionBooleanResult(aLambdaS26S1210000_11.s0, aLambdaS26S1210000_11.z3);
            ((LifeServicePermissionSettingActivity) aLambdaS26S1210000_11.l2).mpSettingClick(aLambdaS26S1210000_11.s0, aLambdaS26S1210000_11.z3);
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update address auth info fail, errMsg:");
        sb.append(param.errInfo.msg);
        sb.append(", errCode:");
        sb.append(param.errInfo.errCode);
        BdpLogger.d("LifeServicePermissionSettingActivity", StringBuilderCache.release(sb));
        return Integer.valueOf(BdpPool.postMain(new ALambdaS78S0210000_11((CompoundButton) aLambdaS26S1210000_11.l1, aLambdaS26S1210000_11.z3, (LifeServicePermissionSettingActivity) aLambdaS26S1210000_11.l2, 9)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d4, code lost:
    
        if (r1.exists() != false) goto L26;
     */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, com.bytedance.bdp.appbase.base.network.BdpMultipart] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS26S1210000_11 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS26S1210000_11.invoke$0(kotlin.jvm.internal.ALambdaS26S1210000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1210000_11(LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity, String str, boolean z, CompoundButton compoundButton, int i) {
        super(2);
        this.$t = i;
        this.l2 = lifeServicePermissionSettingActivity;
        this.s0 = str;
        this.z3 = z;
        this.l1 = compoundButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S1210000_11(String str, String str2, Long l, boolean z, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.s0 = str;
        this.l2 = str2;
        this.z3 = l;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S1210000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<BdpMultipart> objectRef2, ShareRequester shareRequester, String str, boolean z) {
        super(2);
        this.$t = z ? 1 : 0;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.s0 = shareRequester;
        this.z3 = str;
    }
}
