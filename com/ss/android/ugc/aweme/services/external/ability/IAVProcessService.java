package com.ss.android.ugc.aweme.services.external.ability;

import android.graphics.Bitmap;
import android.os.CancellationSignal;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IAVProcessService {

    public interface CompiledCallBack {
        void onCompiledError(Throwable th);

        void onCompiledProgress(float f);

        void onCompiledResult(CompileResult compileResult);

        void onCompiledVideoCover(String str);

        void onCompiledVideoFailed(int i, int i2, float f, String str);

        void onCompiledVideoSuccess(String str);
    }

    public static final class DefaultImpls {
        public static String getBDUploadSDKConfigDir(IAVProcessService iAVProcessService) {
            return "";
        }
    }

    /* loaded from: classes11.dex */
    public interface ICompileListenerEncoder {
        void onCannel();

        void onEncoderDataAvailable(Object obj, byte[] bArr, long j, int i, boolean z);
    }

    public interface IProcessCallback<T> {
        void finish(T t2);
    }

    void addWaterMark(Bitmap bitmap, IProcessCallback<Bitmap> iProcessCallback);

    void compileVideo(CompileParam compileParam, CompiledCallBack compiledCallBack, Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit> function4);

    void compileVideo(String str, String str2, String str3, String str4, CompileEncodeSettings compileEncodeSettings, CancellationSignal cancellationSignal, Object obj, ICommentCompileListener iCommentCompileListener);

    void compressPhoto(String str, Integer num, Integer num2, IProcessCallback<String> iProcessCallback);

    void createWaterMarkImages(String str, String str2, String str3, String str4, boolean z, IProcessCallback<String[]> iProcessCallback);

    String getBDUploadSDKConfigDir();

    void getImVideoFirstFramePath(String str, String str2, int i, int i2, Function1<? super Boolean, Unit> function1);

    String getVideoFirstFramePath(String str);

    void initBDUploadSDKConfigDir();

    void muteVideo(String str, String str2, IProcessCallback<Integer> iProcessCallback);

    void remuxVideo(String str, String str2, IProcessCallback<Integer> iProcessCallback);

    void savePhoto(String str, String str2, boolean z, IProcessCallback<Boolean> iProcessCallback);

    public static final class CompileEncodeSettings {
        public final int crf;
        public final int frameRate;
        public final int resolution;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.resolution), Integer.valueOf(this.frameRate), Integer.valueOf(this.crf)};
        }

        public final CompileEncodeSettings copy(int i, int i2, int i3) {
            return new CompileEncodeSettings(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CompileEncodeSettings) {
                return CheckNpe.checkEqual(((CompileEncodeSettings) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IAVProcessService$CompileEncodeSettings:%s,%s,%s", getObjects());
        }

        public final int getCrf() {
            return this.crf;
        }

        public final int getFrameRate() {
            return this.frameRate;
        }

        public final int getResolution() {
            return this.resolution;
        }

        public CompileEncodeSettings() {
            this(960, 30, 28);
        }

        public CompileEncodeSettings(int i, int i2, int i3) {
            this.resolution = i;
            this.frameRate = i2;
            this.crf = i3;
        }
    }

    /* loaded from: classes30.dex */
    public static final class CompileParam {
        public boolean compressOpt;
        public boolean isSendRaw;
        public boolean needCompress;
        public boolean needSoftEncode;
        public String rawVideoPath = "";
        public int videoWidth = -1;
        public int videoHeight = -1;
        public int maxCheckPicWidth = -1;
        public int maxCheckPicHeight = -1;
        public int maxBps = 4194304;
        public int maxFps = 30;
        public int compressRate = 120;
        public int maxVideoWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
        public int maxVideoHeight = OpenOptimizeTakePhotoMaxH.OPTION_H;

        public final boolean getCompressOpt() {
            return this.compressOpt;
        }

        public final int getCompressRate() {
            return this.compressRate;
        }

        public final int getMaxBps() {
            return this.maxBps;
        }

        public final int getMaxCheckPicHeight() {
            return this.maxCheckPicHeight;
        }

        public final int getMaxCheckPicWidth() {
            return this.maxCheckPicWidth;
        }

        public final int getMaxFps() {
            return this.maxFps;
        }

        public final int getMaxVideoHeight() {
            return this.maxVideoHeight;
        }

        public final int getMaxVideoWidth() {
            return this.maxVideoWidth;
        }

        public final boolean getNeedCompress() {
            return this.needCompress;
        }

        public final boolean getNeedSoftEncode() {
            return this.needSoftEncode;
        }

        public final String getRawVideoPath() {
            return this.rawVideoPath;
        }

        public final int getVideoHeight() {
            return this.videoHeight;
        }

        public final int getVideoWidth() {
            return this.videoWidth;
        }

        public final boolean isSendRaw() {
            return this.isSendRaw;
        }

        public String toString() {
            return "CompileParam(rawVideoPath='" + this.rawVideoPath + "', videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", maxCheckPicWidth=" + this.maxCheckPicWidth + ", maxCheckPicHeight=" + this.maxCheckPicHeight + ", needCompress=" + this.needCompress + ", maxBps=" + this.maxBps + ", maxFps=" + this.maxFps + ", compressRate=" + this.compressRate + ", maxVideoWidth=" + this.maxVideoWidth + ", maxVideoHeight=" + this.maxVideoHeight + ", compressOpt=" + this.compressOpt + ')';
        }

        public final void setCompressOpt(boolean z) {
            this.compressOpt = z;
        }

        public final void setCompressRate(int i) {
            this.compressRate = i;
        }

        public final void setMaxBps(int i) {
            this.maxBps = i;
        }

        public final void setMaxCheckPicHeight(int i) {
            this.maxCheckPicHeight = i;
        }

        public final void setMaxCheckPicWidth(int i) {
            this.maxCheckPicWidth = i;
        }

        public final void setMaxFps(int i) {
            this.maxFps = i;
        }

        public final void setMaxVideoHeight(int i) {
            this.maxVideoHeight = i;
        }

        public final void setMaxVideoWidth(int i) {
            this.maxVideoWidth = i;
        }

        public final void setNeedCompress(boolean z) {
            this.needCompress = z;
        }

        public final void setNeedSoftEncode(boolean z) {
            this.needSoftEncode = z;
        }

        public final void setSendRaw(boolean z) {
            this.isSendRaw = z;
        }

        public final void setVideoHeight(int i) {
            this.videoHeight = i;
        }

        public final void setVideoWidth(int i) {
            this.videoWidth = i;
        }

        public final void setRawVideoPath(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.rawVideoPath = str;
        }
    }

    /* loaded from: classes30.dex */
    public static final class CompileResult {
        public String checkPic;
        public String thumbnailPath;
        public String videoMd5;
        public String videoPath;
        public int videoWidth = -1;
        public int videoHeight = -1;

        public final String getCheckPic() {
            return this.checkPic;
        }

        public final String getThumbnailPath() {
            return this.thumbnailPath;
        }

        public final int getVideoHeight() {
            return this.videoHeight;
        }

        public final String getVideoMd5() {
            return this.videoMd5;
        }

        public final String getVideoPath() {
            return this.videoPath;
        }

        public final int getVideoWidth() {
            return this.videoWidth;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CompileResult{videoPath=");
            sb.append(this.videoPath);
            sb.append(", videoMd5=");
            sb.append(this.videoMd5);
            sb.append(", checkPic=");
            sb.append(this.checkPic);
            sb.append(", thumbnailPath=");
            sb.append(this.thumbnailPath);
            sb.append(", width=");
            sb.append(this.videoWidth);
            sb.append(", height=");
            sb.append(this.videoHeight);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public final void setCheckPic(String str) {
            this.checkPic = str;
        }

        public final void setThumbnailPath(String str) {
            this.thumbnailPath = str;
        }

        public final void setVideoHeight(int i) {
            this.videoHeight = i;
        }

        public final void setVideoMd5(String str) {
            this.videoMd5 = str;
        }

        public final void setVideoPath(String str) {
            this.videoPath = str;
        }

        public final void setVideoWidth(int i) {
            this.videoWidth = i;
        }
    }

    public static final class VideoInfo {
        public final int bitrate;
        public final int duration;
        public final String formatName;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.bitrate), Integer.valueOf(this.duration), this.formatName};
        }

        public final VideoInfo copy(int i, int i2, String formatName) {
            Intrinsics.checkNotNullParameter(formatName, "formatName");
            return new VideoInfo(i, i2, formatName);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoInfo) {
                return CheckNpe.checkEqual(((VideoInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IAVProcessService$VideoInfo:%s,%s,%s", getObjects());
        }

        public final int getBitrate() {
            return this.bitrate;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final String getFormatName() {
            return this.formatName;
        }

        public VideoInfo() {
            this(0, 0, "");
        }

        public VideoInfo(int i, int i2, String formatName) {
            Intrinsics.checkNotNullParameter(formatName, "formatName");
            this.bitrate = i;
            this.duration = i2;
            this.formatName = formatName;
        }
    }

    public interface ICommentCompileListener {
        void onCompileProgress(float f);

        void onCompileResult(boolean z, int i, String str, String str2, int i2, float f);

        void onGetFileInfo(VideoInfo videoInfo);

        public static final class DefaultImpls {
            public static void onCompileProgress(ICommentCompileListener iCommentCompileListener, float f) {
            }

            public static void onGetFileInfo(ICommentCompileListener iCommentCompileListener, VideoInfo fileInfo) {
                Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
            }

            public static /* synthetic */ void onCompileResult$default(ICommentCompileListener iCommentCompileListener, boolean z, int i, String str, String str2, int i2, float f, int i3, Object obj) {
                if (obj == null) {
                    if ((i3 & 2) != 0) {
                        i = -1;
                    }
                    if ((i3 & 4) != 0) {
                        str = "";
                    }
                    if ((i3 & 8) != 0) {
                        str2 = null;
                    }
                    if ((i3 & 16) != 0) {
                        i2 = 0;
                    }
                    if ((i3 & 32) != 0) {
                        f = 0.0f;
                    }
                    iCommentCompileListener.onCompileResult(z, i, str, str2, i2, f);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCompileResult");
            }
        }
    }
}
