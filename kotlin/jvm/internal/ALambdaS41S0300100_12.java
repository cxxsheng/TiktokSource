package kotlin.jvm.internal;

import X.C1002310c54;
import X.C427220GiL;
import X.C520280KLv;
import X.InterfaceC520310KLy;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.split.FamiliarTopAdapter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiImageIndexUpdateMethod$handle$1$1;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes5.dex */
public class ALambdaS41S0300100_12 extends Lambda implements Function2 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0300100_12 aLambdaS41S0300100_12, Object obj, Object obj2) {
        DiffUtil.DiffResult diff = (DiffUtil.DiffResult) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(diff, "diff");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg_split all diff get result use time ");
        sb.append(System.currentTimeMillis() - aLambdaS41S0300100_12.j3);
        sb.append(", oldSize=");
        sb.append(((List) aLambdaS41S0300100_12.l1).size());
        sb.append(", newSize=");
        sb.append(((List) aLambdaS41S0300100_12.l0).size());
        IMLog.i(StringBuilderCache.release(sb));
        FamiliarTopAdapter familiarTopAdapter = (FamiliarTopAdapter) aLambdaS41S0300100_12.l2;
        familiarTopAdapter.mItems = (List) aLambdaS41S0300100_12.l0;
        diff.dispatchUpdatesTo(new AdapterListUpdateCallback(familiarTopAdapter));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0300100_12 aLambdaS41S0300100_12, Object obj, Object obj2) {
        String message;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        String musicId = null;
        BuildersKt__Builders_commonKt.launch$default(((C520280KLv) aLambdaS41S0300100_12.l2).d, null, null, new XPoiImageIndexUpdateMethod$handle$1$1(zBooleanValue, (CompletionBlock) aLambdaS41S0300100_12.l0, th, null), 3, null);
        C520280KLv c520280KLv = (C520280KLv) aLambdaS41S0300100_12.l2;
        AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS41S0300100_12.l1;
        c520280KLv.getClass();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("update_status", C427220GiL.LIZ(zBooleanValue));
        pairArr[1] = TuplesKt.to("action_type", "update");
        pairArr[2] = TuplesKt.to("pic_count", String.valueOf(aVPublishInfo.getImageList().size()));
        AVMusic music = aVPublishInfo.getMusic();
        if (music != null) {
            musicId = music.getMusicId();
        }
        String str = "";
        if (musicId == null) {
            musicId = "";
        }
        pairArr[3] = TuplesKt.to("music_id", musicId);
        pairArr[4] = TuplesKt.to("comment_id", aVPublishInfo.getCreationId());
        if (th != null && (message = th.getMessage()) != null) {
            str = message;
        }
        pairArr[5] = TuplesKt.to("error_msg", str);
        C1002310c54.LIZJ("poi_comment_draft_pic_action", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS41S0300100_12) (LINE:84017155) kotlin.jvm.internal.ALambdaS41S0300100_12.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS41S0300100_12) (LINE:84017157) kotlin.jvm.internal.ALambdaS41S0300100_12.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS41S0300100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS41S0300100_12(long j, long j2, List<? extends Object> list, List<? extends Object> list2, FamiliarTopAdapter familiarTopAdapter) {
        long j3;
        Object obj;
        lambda.$t = familiarTopAdapter;
        lambda.j3 = j3;
        lambda.l1 = obj;
        lambda.l0 = list;
        lambda.l2 = list2;
        ?? lambda = new Lambda(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS41S0300100_12) (LINE:84082691) kotlin.jvm.internal.ALambdaS41S0300100_12.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS41S0300100_12) (LINE:84082693) kotlin.jvm.internal.ALambdaS41S0300100_12.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS41S0300100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS41S0300100_12(long j, long j2, C520280KLv c520280KLv, AVPublishInfo aVPublishInfo, CompletionBlock<InterfaceC520310KLy> completionBlock) {
        long j3;
        Object obj;
        lambda.$t = completionBlock;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = c520280KLv;
        lambda.l0 = aVPublishInfo;
        ?? lambda = new Lambda(2);
    }
}
