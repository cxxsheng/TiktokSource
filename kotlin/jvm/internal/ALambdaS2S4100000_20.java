package kotlin.jvm.internal;

import X.C1243490iM4;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuSettingPanelVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS2S4100000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S4100000_20 aLambdaS2S4100000_20, Object obj) {
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap((Map) aLambdaS2S4100000_20.l4);
        mutableMap.putAll((Map) obj);
        C1243490iM4.LIZIZ().LIZIZ(aLambdaS2S4100000_20.s2, aLambdaS2S4100000_20.s0, aLambdaS2S4100000_20.s3, aLambdaS2S4100000_20.s1, mutableMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S4100000_20 aLambdaS2S4100000_20, Object obj) {
        DanmakuSettingPanelVM vm = (DanmakuSettingPanelVM) obj;
        Intrinsics.checkNotNullParameter(vm, "vm");
        vm.e = (Aweme) aLambdaS2S4100000_20.l4;
        vm.c = aLambdaS2S4100000_20.s1;
        vm.d = aLambdaS2S4100000_20.s2;
        vm.b = aLambdaS2S4100000_20.s3;
        vm.a = aLambdaS2S4100000_20.s0;
        vm.f = false;
        vm.l = vm.Zk1().LJIIZILJ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S4100000_20(Map map, String str, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.l4 = map;
        this.s2 = str;
        this.s0 = str2;
        this.s3 = str3;
        this.s1 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S4100000_20(Aweme aweme, String str, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.l4 = aweme;
        this.s1 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.s0 = str4;
    }
}
