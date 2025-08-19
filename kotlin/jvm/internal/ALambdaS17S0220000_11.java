package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.tt.option.share.ShareInfoModel;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS17S0220000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0220000_11 aLambdaS17S0220000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((ShareRequester) aLambdaS17S0220000_11.l1).LJIIJ((ShareInfoModel) aLambdaS17S0220000_11.l0, aLambdaS17S0220000_11.z2, aLambdaS17S0220000_11.z3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0220000_11 aLambdaS17S0220000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((ShareRequester) aLambdaS17S0220000_11.l1).LJIIJ((ShareInfoModel) aLambdaS17S0220000_11.l0, aLambdaS17S0220000_11.z2, aLambdaS17S0220000_11.z3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S0220000_11 aLambdaS17S0220000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((UnityGameWebGLLauncher) aLambdaS17S0220000_11.l1).getNeedDownloadedFilesWithJsCore((Map) aLambdaS17S0220000_11.l0, aLambdaS17S0220000_11.z3, aLambdaS17S0220000_11.z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0220000_11(ShareRequester shareRequester, ShareInfoModel shareInfoModel, boolean z, boolean z2, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.l0 = shareInfoModel;
        this.z2 = z;
        this.z3 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S0220000_11(UnityGameWebGLLauncher unityGameWebGLLauncher, UnityGameWebGLLauncher unityGameWebGLLauncher2, Map<String, Object> map, boolean z, boolean z2) {
        super(2);
        this.$t = z2 ? 1 : 0;
        this.l1 = unityGameWebGLLauncher;
        this.l0 = unityGameWebGLLauncher2;
        this.z3 = map;
        this.z2 = z;
    }
}
