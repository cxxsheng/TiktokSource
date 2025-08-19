package kotlin.jvm.internal;

import X.C1740710vI2;
import X.C515720K4h;
import X.InterfaceC1745160vPD;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.vesdk.VEUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS66S2100000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS66S2100000_12 aLambdaS66S2100000_12) {
        IAVProcessService.IProcessCallback iProcessCallback = (IAVProcessService.IProcessCallback) aLambdaS66S2100000_12.l2;
        if (iProcessCallback != null) {
            iProcessCallback.finish(Integer.valueOf(VEUtils.extractVideo(aLambdaS66S2100000_12.s0, aLambdaS66S2100000_12.s1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS66S2100000_12 aLambdaS66S2100000_12) {
        C515720K4h c515720K4hEncodeLivePhoto = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().encodeLivePhoto(aLambdaS66S2100000_12.s0, aLambdaS66S2100000_12.s1, 0L);
        if (c515720K4hEncodeLivePhoto.LIZJ != 0) {
            ((Function1) aLambdaS66S2100000_12.l2).invoke(Boolean.FALSE);
        }
        if (!c515720K4hEncodeLivePhoto.LIZIZ) {
            InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
            Context contextLIZJ = C1740710vI2.LIZJ();
            String str = (String) CollectionsKt___CollectionsKt.first((List) c515720K4hEncodeLivePhoto.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DOUYIN_LP_");
            sb.append(System.currentTimeMillis());
            avTools.LIZLLL(contextLIZJ, str, StringBuilderCache.release(sb), null, null);
        }
        ((Function1) aLambdaS66S2100000_12.l2).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS66S2100000_12(IAVProcessService.IProcessCallback iProcessCallback, IAVProcessService.IProcessCallback<Integer> iProcessCallback2, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l2 = iProcessCallback;
        this.s0 = iProcessCallback2;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS66S2100000_12(String str, String str2, String str3, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
    }
}
