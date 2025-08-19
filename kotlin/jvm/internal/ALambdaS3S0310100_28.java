package kotlin.jvm.internal;

import X.C1313320kAh;
import X.C1313330kAi;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumModel;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchMix;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS3S0310100_28 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0310100_28 aLambdaS3S0310100_28, Object obj) {
        TeenSearchAlbumResponse teenSearchAlbumResponse = (TeenSearchAlbumResponse) obj;
        if (teenSearchAlbumResponse.status_code == 0) {
            ((TeenSearchAlbumModel) aLambdaS3S0310100_28.l2).handleResponse(teenSearchAlbumResponse);
        } else {
            ((TeenSearchAlbumModel) aLambdaS3S0310100_28.l2).handleException(new Throwable(teenSearchAlbumResponse.status_msg));
        }
        if (!aLambdaS3S0310100_28.z3) {
            TeenSearchAlbumModel.LJIIZILJ((TeenSearchAlbumModel) aLambdaS3S0310100_28.l2, (C1313330kAi) aLambdaS3S0310100_28.l1, teenSearchAlbumResponse, null, System.currentTimeMillis() - aLambdaS3S0310100_28.j4, (HashMap) aLambdaS3S0310100_28.l0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0310100_28 aLambdaS3S0310100_28, Object obj) {
        Throwable th = (Throwable) obj;
        ((TeenSearchAlbumModel) aLambdaS3S0310100_28.l2).handleException(th);
        if (!aLambdaS3S0310100_28.z3) {
            TeenSearchAlbumModel.LJIIZILJ((TeenSearchAlbumModel) aLambdaS3S0310100_28.l2, (C1313330kAi) aLambdaS3S0310100_28.l1, null, th, System.currentTimeMillis() - aLambdaS3S0310100_28.j4, (HashMap) aLambdaS3S0310100_28.l0, 2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0310100_28 aLambdaS3S0310100_28, Object obj) {
        TeenSearchMix teenSearchMix = (TeenSearchMix) obj;
        ((TeenSearchAwemeModel) aLambdaS3S0310100_28.l2).handleResponse(teenSearchMix);
        if (!aLambdaS3S0310100_28.z3) {
            TeenSearchAwemeModel.LJIIZILJ((TeenSearchAwemeModel) aLambdaS3S0310100_28.l2, (C1313320kAh) aLambdaS3S0310100_28.l1, teenSearchMix, null, System.currentTimeMillis() - aLambdaS3S0310100_28.j4, (HashMap) aLambdaS3S0310100_28.l0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S0310100_28 aLambdaS3S0310100_28, Object obj) {
        Throwable th = (Throwable) obj;
        ((TeenSearchAwemeModel) aLambdaS3S0310100_28.l2).handleException(th);
        if (!aLambdaS3S0310100_28.z3) {
            TeenSearchAwemeModel.LJIIZILJ((TeenSearchAwemeModel) aLambdaS3S0310100_28.l2, (C1313320kAh) aLambdaS3S0310100_28.l1, null, th, System.currentTimeMillis() - aLambdaS3S0310100_28.j4, (HashMap) aLambdaS3S0310100_28.l0, 2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S0310100_28) (LINE:100859915) kotlin.jvm.internal.ALambdaS3S0310100_28.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS3S0310100_28(TeenSearchAwemeModel teenSearchAwemeModel, TeenSearchAwemeModel teenSearchAwemeModel2, boolean z, C1313320kAh c1313320kAh, long j, HashMap<String, String> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l2 = teenSearchAwemeModel;
        this.z3 = teenSearchAwemeModel2;
        this.l1 = z;
        this.j4 = c1313320kAh;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S0310100_28) (LINE:100925451) kotlin.jvm.internal.ALambdaS3S0310100_28.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS3S0310100_28(TeenSearchAlbumModel teenSearchAlbumModel, TeenSearchAlbumModel teenSearchAlbumModel2, boolean z, C1313330kAi c1313330kAi, long j, HashMap<String, String> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l2 = teenSearchAlbumModel;
        this.z3 = teenSearchAlbumModel2;
        this.l1 = z;
        this.j4 = c1313330kAi;
        this.l0 = obj;
    }
}
