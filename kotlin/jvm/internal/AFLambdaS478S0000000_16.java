package kotlin.jvm.internal;

import X.C0R8W;
import X.C678150Qc6;
import X.C678590Qco;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public class AFLambdaS478S0000000_16 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(3);
    public final int $t;

    public static AFLambdaS478S0000000_16 get$arr$(int i) {
        AFLambdaS478S0000000_16 aFLambdaS478S0000000_16 = (AFLambdaS478S0000000_16) arr$.get(i);
        if (aFLambdaS478S0000000_16 != null) {
            return aFLambdaS478S0000000_16;
        }
        arr$.compareAndSet(i, null, new AFLambdaS478S0000000_16(i));
        return (AFLambdaS478S0000000_16) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS478S0000000_16(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS478S0000000_16 aFLambdaS478S0000000_16, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNull(obj3);
        return new C0R8W((Optional) obj, (Optional) obj2, obj3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS478S0000000_16 aFLambdaS478S0000000_16, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((MediaData) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS478S0000000_16 aFLambdaS478S0000000_16, Object obj, Object obj2, Object obj3) {
        List<MediaModel> listSubList;
        C678590Qco c678590Qco = (C678590Qco) obj2;
        C678590Qco c678590Qco2 = (C678590Qco) obj3;
        Intrinsics.checkNotNullParameter((C678150Qc6) obj, "<unused var>");
        if (c678590Qco == null || (listSubList = c678590Qco.LIZIZ) == null || !(!listSubList.isEmpty())) {
            return null;
        }
        if (listSubList.size() >= 40) {
            listSubList = listSubList.subList(0, 40);
        }
        if (c678590Qco2 != null) {
            return C678590Qco.LIZ(c678590Qco2, listSubList);
        }
        if (c678590Qco == null) {
            return null;
        }
        return C678590Qco.LIZ(c678590Qco, listSubList);
    }
}
