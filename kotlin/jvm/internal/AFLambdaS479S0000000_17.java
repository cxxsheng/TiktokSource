package kotlin.jvm.internal;

import X.C737430SpW;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function3;

/* loaded from: classes10.dex */
public class AFLambdaS479S0000000_17 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS479S0000000_17 get$arr$(int i) {
        AFLambdaS479S0000000_17 aFLambdaS479S0000000_17 = (AFLambdaS479S0000000_17) arr$.get(i);
        if (aFLambdaS479S0000000_17 != null) {
            return aFLambdaS479S0000000_17;
        }
        arr$.compareAndSet(i, null, new AFLambdaS479S0000000_17(i));
        return (AFLambdaS479S0000000_17) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS479S0000000_17(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS479S0000000_17 aFLambdaS479S0000000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String stickerUuid = (String) obj2;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageEditItemScene:getStickerRotate] index: ");
        sb.append(iIntValue);
        sb.append(" uuid: ");
        sb.append(stickerUuid);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS479S0000000_17 aFLambdaS479S0000000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String stickerUuid = (String) obj2;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageEditItemScene:getStickerScale] index: ");
        sb.append(iIntValue);
        sb.append(" uuid: ");
        sb.append(stickerUuid);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return Float.valueOf(1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS479S0000000_17 aFLambdaS479S0000000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String stickerUuid = (String) obj2;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageEditItemScene:getStickerRotate] index: ");
        sb.append(iIntValue);
        sb.append(" uuid: ");
        sb.append(stickerUuid);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return Float.valueOf(0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS479S0000000_17 aFLambdaS479S0000000_17, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String stickerUuid = (String) obj2;
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageEditItemScene:getStickerScale] index: ");
        sb.append(iIntValue);
        sb.append(" uuid: ");
        sb.append(stickerUuid);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return Float.valueOf(1.0f);
    }
}
