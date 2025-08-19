package kotlin.jvm.internal;

import X.C1501120p3b;
import X.C2333131GEi;
import X.C2333141GEj;
import X.C2333271GEw;
import X.C970260bFN;
import android.util.LruCache;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadErrorCode;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS57S0100100_31 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        C2333131GEi updateTimingInfo = (C2333131GEi) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        C2333131GEi.LIZ(updateTimingInfo, aLambdaS57S0100100_31.j1, ((CubeInternalSchemaModel) aLambdaS57S0100100_31.l0).schemaCost);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        C2333131GEi updateTimingInfo = (C2333131GEi) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        C2333131GEi.LIZ(updateTimingInfo, aLambdaS57S0100100_31.j1, ((CubeInternalSchemaModel) aLambdaS57S0100100_31.l0).schemaCost);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        C2333141GEj updateTimingInfo = (C2333141GEj) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        C2333141GEj.LIZ(updateTimingInfo, aLambdaS57S0100100_31.j1, ((com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS57S0100100_31.l0).schemaCost);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        C2333141GEj updateTimingInfo = (C2333141GEj) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        C2333141GEj.LIZ(updateTimingInfo, aLambdaS57S0100100_31.j1, ((com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS57S0100100_31.l0).schemaCost);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        ((Boolean) obj).booleanValue();
        Function1 function1 = (Function1) aLambdaS57S0100100_31.l0;
        LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
        function1.invoke(PetInviteCache.LIZJ(aLambdaS57S0100100_31.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        C970260bFN c970260bFN = (C970260bFN) obj;
        if (c970260bFN == null) {
            ((Function1) aLambdaS57S0100100_31.l0).invoke(null);
        } else {
            LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
            PetInviteCache.LJI(c970260bFN, true, new ALambdaS57S0100100_31((Function1) aLambdaS57S0100100_31.l0, (Function1<? super JsonObject, Unit>) aLambdaS57S0100100_31.j1, 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        C2333131GEi updateTimingInfo = (C2333131GEi) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        updateTimingInfo.x = aLambdaS57S0100100_31.j1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("============> openTime:");
        sb.append(updateTimingInfo.d);
        sb.append(",bindTime:");
        sb.append(updateTimingInfo.x);
        ALog.d("Cube", StringBuilderCache.release(sb));
        long j = 0;
        if (updateTimingInfo.d <= 0) {
            updateTimingInfo.d = updateTimingInfo.x;
        }
        long j2 = aLambdaS57S0100100_31.j1;
        CubeInternalSchemaModel cubeInternalSchemaModel = (CubeInternalSchemaModel) aLambdaS57S0100100_31.l0;
        if (cubeInternalSchemaModel != null) {
            j = cubeInternalSchemaModel.schemaCost;
        }
        C2333131GEi.LIZ(updateTimingInfo, j2, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) {
        C2333141GEj updateTimingInfo = (C2333141GEj) obj;
        Intrinsics.checkNotNullParameter(updateTimingInfo, "$this$updateTimingInfo");
        updateTimingInfo.x = aLambdaS57S0100100_31.j1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("============> openTime:");
        sb.append(updateTimingInfo.d);
        sb.append(",bindTime:");
        sb.append(updateTimingInfo.x);
        C2333271GEw.LIZ(StringBuilderCache.release(sb));
        long j = 0;
        if (updateTimingInfo.d <= 0) {
            updateTimingInfo.d = updateTimingInfo.x;
        }
        long j2 = aLambdaS57S0100100_31.j1;
        com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel = (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS57S0100100_31.l0;
        if (cubeInternalSchemaModel != null) {
            j = cubeInternalSchemaModel.schemaCost;
        }
        C2333141GEj.LIZ(updateTimingInfo, j2, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0100100_31 aLambdaS57S0100100_31, Object obj) throws JSONException {
        PreloadItem it = (PreloadItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PreloadItem) aLambdaS57S0100100_31.l0).LJIILLIIL = System.currentTimeMillis() - aLambdaS57S0100100_31.j1;
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it);
        sb.append(" callback ");
        sb.append(((PreloadItem) aLambdaS57S0100100_31.l0).LIZIZ);
        sb.append(", rlDuration ");
        sb.append(((PreloadItem) aLambdaS57S0100100_31.l0).LJIIZILJ);
        sb.append(", memDuration ");
        sb.append(((PreloadItem) aLambdaS57S0100100_31.l0).LJIJ);
        sb.append(", totalDuration ");
        sb.append(((PreloadItem) aLambdaS57S0100100_31.l0).LJIILLIIL);
        preloadLogger.i(StringBuilderCache.release(sb));
        if (it.LJIJI != PreloadErrorCode.None) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(it);
            sb2.append(" error ");
            sb2.append(it.LJIJI);
            sb2.append(", ");
            sb2.append(it.LJIJJ);
            PreloadLogger.LIZIZ(StringBuilderCache.release(sb2));
            if (it.LJIJI == PreloadErrorCode.Crash) {
                PreloadV2 preloadV2 = PreloadV2.LIZ;
                String str = ((PreloadItem) aLambdaS57S0100100_31.l0).LIZIZ;
                String str2 = it.LJIJJ;
                preloadV2.getClass();
                PreloadV2.LJIIIIZZ(str, str2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0100100_31(com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = cubeInternalSchemaModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS57S0100100_31) (LINE:50528256) kotlin.jvm.internal.ALambdaS57S0100100_31.$t int, block:B:2:0x0000 */
    public ALambdaS57S0100100_31(Function1 function1, Function1<? super JsonObject, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0100100_31(CubeInternalSchemaModel cubeInternalSchemaModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = cubeInternalSchemaModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0100100_31(PreloadItem preloadItem, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = preloadItem;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0100100_31(long j, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0100100_31(long j, CubeInternalSchemaModel cubeInternalSchemaModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = cubeInternalSchemaModel;
    }
}
