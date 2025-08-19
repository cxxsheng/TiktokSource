package kotlin.jvm.internal;

import X.C583750MoE;
import X.C583790MoI;
import X.C589380MxJ;
import android.content.Context;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public class ALambdaS1S1220000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1220000_14 aLambdaS1S1220000_14) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS1S1220000_14.s0);
        sb.append(" prop=");
        sb.append((PageProp) aLambdaS1S1220000_14.l1);
        sb.append(", isPage=");
        sb.append(aLambdaS1S1220000_14.z4);
        sb.append(", isContainer=");
        sb.append(aLambdaS1S1220000_14.z3);
        sb.append(", savedInfoStack=");
        sb.append(((Ref.ObjectRef) aLambdaS1S1220000_14.l2).element);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1220000_14 aLambdaS1S1220000_14) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncSaveHomepageApiResult start, timestamp = ");
        sb.append(System.currentTimeMillis());
        sb.append(", skipTrim = ");
        sb.append(aLambdaS1S1220000_14.z4);
        sb.append(", needCheck = ");
        sb.append(aLambdaS1S1220000_14.z3);
        sb.append(", tag = ");
        sb.append(aLambdaS1S1220000_14.s0);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        Pair pair = (Pair) aLambdaS1S1220000_14.l2;
        String str = (String) pair.getFirst();
        HomePageDTO homePageDTO = (HomePageDTO) pair.getSecond();
        if ((str == null || str.length() == 0) && homePageDTO == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("asyncSaveHomepageApiResult, result and dto are both null or empty, timestamp = ");
            sb2.append(System.currentTimeMillis());
            sb2.append(", skipTrim = ");
            sb2.append(aLambdaS1S1220000_14.z4);
            sb2.append(", needCheck = ");
            sb2.append(aLambdaS1S1220000_14.z3);
            sb2.append(", tag = ");
            sb2.append(aLambdaS1S1220000_14.s0);
            ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb2));
        } else if (aLambdaS1S1220000_14.z3 && ((homePageDTO == null && (homePageDTO = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), str, HomePageDTO.class)) == null) || !C583790MoI.LIZ(homePageDTO))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("asyncSaveHomepageApiResult, check failed, timestamp = ");
            sb3.append(System.currentTimeMillis());
            sb3.append(", skipTrim = ");
            sb3.append(aLambdaS1S1220000_14.z4);
            sb3.append(", tag = ");
            sb3.append(aLambdaS1S1220000_14.s0);
            ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb3));
        } else {
            C583750MoE.LJFF((Context) aLambdaS1S1220000_14.l1, TuplesKt.to(str, homePageDTO), aLambdaS1S1220000_14.s0, aLambdaS1S1220000_14.z4);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("asyncSaveHomepageApiResult end, timestamp = ");
            sb4.append(System.currentTimeMillis());
            sb4.append(", skipTrim = ");
            sb4.append(aLambdaS1S1220000_14.z4);
            sb4.append(", needCheck = ");
            sb4.append(aLambdaS1S1220000_14.z3);
            sb4.append(", tag = ");
            sb4.append(aLambdaS1S1220000_14.s0);
            ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb4));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1220000_14(String str, PageProp pageProp, boolean z, boolean z2, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = pageProp;
        this.z4 = z;
        this.z3 = z2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1220000_14(boolean z, boolean z2, boolean z3, String str, Pair<String, HomePageDTO> pair, Context context) {
        super(0);
        this.$t = context;
        this.z4 = z;
        this.z3 = z2;
        this.s0 = z3;
        this.l2 = str;
        this.l1 = pair;
    }
}
