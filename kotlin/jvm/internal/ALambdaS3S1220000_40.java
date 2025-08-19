package kotlin.jvm.internal;

import X.C13SD;
import X.C13SE;
import X.C20101313eC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS3S1220000_40 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1220000_40 aLambdaS3S1220000_40) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMedias ,sceneId = ");
        sb.append(aLambdaS3S1220000_40.s0);
        sb.append(",mediaList = ");
        List list = (List) aLambdaS3S1220000_40.l1;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" , reset = ");
        sb.append(aLambdaS3S1220000_40.z4);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        DVideoPreloadManager dVideoPreloadManager = (DVideoPreloadManager) aLambdaS3S1220000_40.l2;
        List list2 = (List) aLambdaS3S1220000_40.l1;
        dVideoPreloadManager.LJJZ(aLambdaS3S1220000_40.s0, aLambdaS3S1220000_40.z4, aLambdaS3S1220000_40.z3, list2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1220000_40 aLambdaS3S1220000_40) {
        List arrayList;
        C13SE c13se = (C13SE) aLambdaS3S1220000_40.l1;
        if (c13se == null || (arrayList = (List) ((C13SD) c13se).LIZ.get()) == null) {
            arrayList = new ArrayList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMediasOpt ,sceneId = ");
        sb.append(aLambdaS3S1220000_40.s0);
        sb.append(",mediaList = ");
        sb.append(Integer.valueOf(arrayList.size()));
        sb.append(" , reset = ");
        sb.append(aLambdaS3S1220000_40.z4);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        ((DVideoPreloadManager) aLambdaS3S1220000_40.l2).LJJZ(aLambdaS3S1220000_40.s0, aLambdaS3S1220000_40.z4, aLambdaS3S1220000_40.z3, arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S1220000_40 aLambdaS3S1220000_40) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SM add media to SC ,sceneId = ");
        sb.append(aLambdaS3S1220000_40.s0);
        sb.append(",mediaList = ");
        List list = (List) aLambdaS3S1220000_40.l1;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" , reset = ");
        sb.append(aLambdaS3S1220000_40.z4);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        IPreloader iPreloader = ((DVideoPreloadManager) aLambdaS3S1220000_40.l2).LIZLLL;
        List list2 = (List) aLambdaS3S1220000_40.l1;
        iPreloader.LJJIJL(aLambdaS3S1220000_40.s0, aLambdaS3S1220000_40.z4, aLambdaS3S1220000_40.z3, list2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1220000_40(C13SE c13se, String str, boolean z, DVideoPreloadManager dVideoPreloadManager, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l1 = c13se;
        this.s0 = str;
        this.z4 = z;
        this.l2 = dVideoPreloadManager;
        this.z3 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S1220000_40(String str, String str2, List<SimVideoUrlModel> list, boolean z, DVideoPreloadManager dVideoPreloadManager, boolean z2) {
        super(0);
        this.$t = z2 ? 1 : 0;
        this.s0 = str;
        this.l1 = str2;
        this.z4 = list;
        this.l2 = z;
        this.z3 = dVideoPreloadManager;
    }
}
