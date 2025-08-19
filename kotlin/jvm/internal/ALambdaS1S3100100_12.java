package kotlin.jvm.internal;

import X.C520400KMh;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.poi.utils.LifeRateVideoStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeVideoResponse;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class ALambdaS1S3100100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3100100_12 aLambdaS1S3100100_12, Object obj) {
        CommentUploadUtils.LJIIJJI(null, aLambdaS1S3100100_12.j4, aLambdaS1S3100100_12.s1, aLambdaS1S3100100_12.s2, 0);
        CommentUploadUtils.LJIIZILJ(aLambdaS1S3100100_12.s2, aLambdaS1S3100100_12.s1, aLambdaS1S3100100_12.s0, ((Throwable) obj).getMessage());
        ((Function2) aLambdaS1S3100100_12.l3).invoke(Boolean.FALSE, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3100100_12 aLambdaS1S3100100_12, Object obj) {
        int width;
        int height;
        String videoId;
        UrlStruct cover;
        List<String> urlList;
        LifeVideoResponse lifeVideoResponse = (LifeVideoResponse) obj;
        Object objFirstOrNull = null;
        Event event = new Event("poiFileUploadSuccess", System.currentTimeMillis(), null);
        String str = aLambdaS1S3100100_12.s2;
        String str2 = aLambdaS1S3100100_12.s0;
        String str3 = aLambdaS1S3100100_12.s1;
        Pair[] pairArr = new Pair[7];
        int duration = 0;
        pairArr[0] = TuplesKt.to("id", str);
        LifeRateVideoStruct playInfo = lifeVideoResponse.getPlayInfo();
        if (playInfo != null && (cover = playInfo.getCover()) != null && (urlList = cover.getUrlList()) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
        }
        String str4 = "";
        if (objFirstOrNull == null) {
            objFirstOrNull = "";
        }
        pairArr[1] = TuplesKt.to("video_cover_url", objFirstOrNull);
        LifeRateVideoStruct playInfo2 = lifeVideoResponse.getPlayInfo();
        if (playInfo2 != null && (videoId = playInfo2.getVideoId()) != null) {
            str4 = videoId;
        }
        pairArr[2] = TuplesKt.to("vid", str4);
        LifeRateVideoStruct playInfo3 = lifeVideoResponse.getPlayInfo();
        if (playInfo3 != null) {
            width = playInfo3.getWidth();
        } else {
            width = 0;
        }
        pairArr[3] = TuplesKt.to("width", Integer.valueOf(width));
        LifeRateVideoStruct playInfo4 = lifeVideoResponse.getPlayInfo();
        if (playInfo4 != null) {
            height = playInfo4.getHeight();
        } else {
            height = 0;
        }
        pairArr[4] = TuplesKt.to("height", Integer.valueOf(height));
        LifeRateVideoStruct playInfo5 = lifeVideoResponse.getPlayInfo();
        if (playInfo5 != null) {
            duration = playInfo5.getDuration();
        }
        pairArr[5] = TuplesKt.to("duration", Integer.valueOf(duration));
        pairArr[6] = TuplesKt.to("container_id", str2);
        event.setMapParams(MapsKt__MapsKt.mutableMapOf(pairArr));
        event.setContainerID(str2);
        C520400KMh.LJIIJ(event, str3);
        EventCenter.enqueueEvent(event);
        CommentUploadUtils.LJIIJJI(lifeVideoResponse, aLambdaS1S3100100_12.j4, aLambdaS1S3100100_12.s1, aLambdaS1S3100100_12.s2, 0);
        Function2 function2 = (Function2) aLambdaS1S3100100_12.l3;
        Boolean bool = Boolean.TRUE;
        String str5 = aLambdaS1S3100100_12.s1;
        LifeRateVideoStruct playInfo6 = lifeVideoResponse.getPlayInfo();
        if (playInfo6 != null) {
            playInfo6.setPath(str5);
        }
        function2.invoke(bool, lifeVideoResponse);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS1S3100100_12) (LINE:100859907) kotlin.jvm.internal.ALambdaS1S3100100_12.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS1S3100100_12) (LINE:100859909) kotlin.jvm.internal.ALambdaS1S3100100_12.s1 java.lang.String, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS1S3100100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS1S3100100_12(long j, long j2, String str, String str2, String str3, Function2<? super Boolean, ? super LifeVideoResponse, Unit> function2) {
        long j3;
        String str4;
        lambda.$t = function2;
        lambda.j4 = j3;
        lambda.s1 = str4;
        lambda.s2 = str;
        lambda.s0 = str2;
        lambda.l3 = str3;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS1S3100100_12) (LINE:100925443) kotlin.jvm.internal.ALambdaS1S3100100_12.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS1S3100100_12) (LINE:100925445) kotlin.jvm.internal.ALambdaS1S3100100_12.s1 java.lang.String, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS1S3100100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS1S3100100_12(long j, long j2, String str, String str2, Function2<? super Boolean, ? super LifeVideoResponse, Unit> function2, String str3) {
        long j3;
        String str4;
        lambda.$t = str3;
        lambda.j4 = j3;
        lambda.s1 = str4;
        lambda.s2 = str;
        lambda.l3 = str2;
        lambda.s0 = function2;
        ?? lambda = new Lambda(1);
    }
}
