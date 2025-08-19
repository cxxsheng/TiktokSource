package com.bytedance.minigame.merge.appbase.service.protocol.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class VideoService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final int SOURCE_CAMERA = 1;
    public static final int SOURCE_GALLERY = 2;
    public static final int CAUSE_NO_SUCH_FILE = 1;
    public static final int CAUSE_FILE_PERMISSION_DENIED = 2;
    public static final int CAUSE_INTERNAL_ERROR = 3;
    public static final int CAUSE_FORMAT_NOT_SUPPORT = 6;
    public static final int CAUSE_CANCEL = 7;

    public interface ResultCallback<T> {
        void onFailed(int i, String str);

        void onSucceed(T t2);
    }

    public interface ResultLessCallback {
        void onFailed(int i, String str);

        void onSucceed();
    }

    public abstract BaseOperateResult cancelPreloadVideoTask(int i);

    public abstract void chooseVideo(int i, int i2, ResultCallback<List<String>> resultCallback);

    public abstract DataFetchResult<Integer> createPreloadVideoTask(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super Exception, Unit> function2);

    public abstract void saveVideoToAlbum(String str, boolean z, ResultLessCallback resultLessCallback);

    public static final class Companion {
        public final int getCAUSE_CANCEL() {
            return VideoService.CAUSE_CANCEL;
        }

        public final int getCAUSE_FILE_PERMISSION_DENIED() {
            return VideoService.CAUSE_FILE_PERMISSION_DENIED;
        }

        public final int getCAUSE_FORMAT_NOT_SUPPORT() {
            return VideoService.CAUSE_FORMAT_NOT_SUPPORT;
        }

        public final int getCAUSE_INTERNAL_ERROR() {
            return VideoService.CAUSE_INTERNAL_ERROR;
        }

        public final int getCAUSE_NO_SUCH_FILE() {
            return VideoService.CAUSE_NO_SUCH_FILE;
        }

        public final int getSOURCE_CAMERA() {
            return VideoService.SOURCE_CAMERA;
        }

        public final int getSOURCE_GALLERY() {
            return VideoService.SOURCE_GALLERY;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
