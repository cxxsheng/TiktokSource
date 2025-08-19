package com.bytedance.grecorder.base.codec;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;

/* loaded from: classes30.dex */
public class VideoConfig {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LJI;
    public int LIZLLL = 30;
    public int LJ = 1;
    public final int LJFF = -1;
    public final int LJII = 2;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoEncoderConfig{, frameRate=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", bitRate=");
        sb.append(this.LIZJ);
        sb.append(", mMatchScreen=");
        sb.append(false);
        sb.append(", mIFrameInterval=");
        sb.append(this.LJ);
        sb.append(", mFrameSize=");
        sb.append(this.LJFF);
        sb.append(", mResolutionType=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setIFrameInterval(int i) {
        this.LJ = Math.max(1, i);
    }

    public static VideoConfig createVideoConfig(Context context, int i) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            return createVideoConfig(i, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        return new VideoConfig();
    }

    public static VideoConfig createVideoConfig(int i, int i2, int i3) {
        float f;
        VideoConfig videoConfig = new VideoConfig();
        if (i2 > i3) {
            int iMin = Math.min(i2, OpenOptimizeTakePhotoMaxH.OPTION_H);
            if (iMin != i2) {
                i3 = (i3 * iMin) / i2;
                i2 = iMin;
            }
        } else {
            int iMin2 = Math.min(i3, OpenOptimizeTakePhotoMaxH.OPTION_H);
            if (iMin2 != i3) {
                i2 = (i2 * iMin2) / i3;
                i3 = iMin2;
            }
        }
        if (i != 0) {
            if (i != 1) {
                f = 1.0f;
            } else {
                f = 0.75f;
            }
        } else {
            f = 0.5f;
        }
        int i4 = (((int) (i3 * f)) / 2) * 2;
        int i5 = (((int) (i2 * f)) / 2) * 2;
        videoConfig.LIZ = i5;
        videoConfig.LIZIZ = i4;
        videoConfig.LIZJ = i4 * i5 * 4;
        videoConfig.LIZLLL = 30;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createVideoConfig: ");
        sb.append(videoConfig);
        RecorderLog.LJI("VideoEncoderConfig", StringBuilderCache.release(sb));
        return videoConfig;
    }
}
