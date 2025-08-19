package kotlin.jvm.internal;

import X.C1807950x2U;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.se.video.FileNotExistError;
import com.bytedance.bdp.app.miniapp.se.video.FileNotReadableError;
import com.bytedance.bdp.app.miniapp.se.video.FilePathIllegalError;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.app.miniapp.se.video.utils.CheckFilePathError;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.util.BdpMediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.offlinezip.OfflineZipUpdateManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public class ALambdaS238S1100000_35 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S1100000_35(Context context, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S1100000_35(String str, VideoPublishInfo videoPublishInfo, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = videoPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS238S1100000_35(VideoPublishInfo videoPublishInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = videoPublishInfo;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS238S1100000_35 aLambdaS238S1100000_35, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        OfflineZipUpdateManager.initStartRt = SystemClock.elapsedRealtime();
        OfflineZipUpdateManager offlineZipUpdateManager = OfflineZipUpdateManager.INSTANCE;
        offlineZipUpdateManager.useLatestResources((Context) aLambdaS238S1100000_35.l1);
        offlineZipUpdateManager.unzipInternalOfflineZipIfNeeded((Context) aLambdaS238S1100000_35.l1);
        offlineZipUpdateManager.unzipExternalOfflineModule((Context) aLambdaS238S1100000_35.l1);
        OfflineZipUpdateManager.offlineZipPreloadId = aLambdaS238S1100000_35.s0;
        OfflineZipUpdateManager.initEndRt = SystemClock.elapsedRealtime();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS238S1100000_35 aLambdaS238S1100000_35, Object obj, Object obj2) {
        int mediaDuration;
        Flow map = (Flow) obj;
        String realFilePath = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(realFilePath, "realFilePath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real video path: ");
        sb.append(realFilePath);
        BdpLogger.i("miniapp_video_process_VideoPathProcessor", StringBuilderCache.release(sb));
        VideoPublishInfo videoPublishInfo = (VideoPublishInfo) aLambdaS238S1100000_35.l1;
        int i = 2147483646;
        if (StringsKt__StringsJVMKt.startsWith$default(aLambdaS238S1100000_35.s0, "ttfile://", false, 2, null) && (mediaDuration = BdpMediaUtil.getMediaDuration(realFilePath)) > 0) {
            i = mediaDuration;
        }
        return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, videoPublishInfo.title, realFilePath, videoPublishInfo.taskIds, i, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, videoPublishInfo.customStickers, videoPublishInfo.mentionTitleMarkers, videoPublishInfo.hashtagTitleMarkers, videoPublishInfo.extra);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS238S1100000_35 aLambdaS238S1100000_35, Object obj, Object obj2) throws FileNotExistError, FileNotReadableError, FilePathIllegalError {
        CheckFilePathError error = (CheckFilePathError) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check video file path error: ");
        sb.append(error.getErrorMsg());
        BdpLogger.e("miniapp_video_process_VideoPathProcessor", StringBuilderCache.release(sb));
        int i = C1807950x2U.LIZ[error.getErrorType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw new FilePathIllegalError(aLambdaS238S1100000_35.s0, error.getErrorMsg());
                }
                throw new FileNotExistError(aLambdaS238S1100000_35.s0, error.getErrorMsg());
            }
            throw new FileNotReadableError(aLambdaS238S1100000_35.s0, error.getErrorMsg());
        }
        throw new FilePathIllegalError(aLambdaS238S1100000_35.s0, error.getErrorMsg());
    }
}
