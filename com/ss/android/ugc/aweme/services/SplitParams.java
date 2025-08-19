package com.ss.android.ugc.aweme.services;

import android.content.Context;
import com.ss.android.ugc.aweme.services.ISDKService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SplitParams {
    public ISDKService.SplitCallback callback;
    public Context context;
    public int minDuration;
    public String targetAudioFile;
    public String targetVideoFile;
    public boolean useSplitVideo;
    public String videoPath;
    public String workspace;

    private Object[] getObjects() {
        return new Object[]{this.context, Integer.valueOf(this.minDuration), this.workspace, this.videoPath, this.targetAudioFile, this.targetVideoFile, Boolean.valueOf(this.useSplitVideo), this.callback};
    }

    public final SplitParams copy(Context context, int i, String workspace, String videoPath, String targetAudioFile, String targetVideoFile, boolean z, ISDKService.SplitCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(targetAudioFile, "targetAudioFile");
        Intrinsics.checkNotNullParameter(targetVideoFile, "targetVideoFile");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new SplitParams(context, i, workspace, videoPath, targetAudioFile, targetVideoFile, z, callback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SplitParams) {
            return CheckNpe.checkEqual(((SplitParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SplitParams:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final ISDKService.SplitCallback getCallback() {
        return this.callback;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getMinDuration() {
        return this.minDuration;
    }

    public final String getTargetAudioFile() {
        return this.targetAudioFile;
    }

    public final String getTargetVideoFile() {
        return this.targetVideoFile;
    }

    public final boolean getUseSplitVideo() {
        return this.useSplitVideo;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final String getWorkspace() {
        return this.workspace;
    }

    public final void setMinDuration(int i) {
        this.minDuration = i;
    }

    public final void setUseSplitVideo(boolean z) {
        this.useSplitVideo = z;
    }

    public final void setCallback(ISDKService.SplitCallback splitCallback) {
        Intrinsics.checkNotNullParameter(splitCallback, "<set-?>");
        this.callback = splitCallback;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setTargetAudioFile(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetAudioFile = str;
    }

    public final void setTargetVideoFile(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetVideoFile = str;
    }

    public final void setVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoPath = str;
    }

    public final void setWorkspace(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workspace = str;
    }

    public SplitParams(Context context, int i, String workspace, String videoPath, String targetAudioFile, String targetVideoFile, boolean z, ISDKService.SplitCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(targetAudioFile, "targetAudioFile");
        Intrinsics.checkNotNullParameter(targetVideoFile, "targetVideoFile");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.minDuration = i;
        this.workspace = workspace;
        this.videoPath = videoPath;
        this.targetAudioFile = targetAudioFile;
        this.targetVideoFile = targetVideoFile;
        this.useSplitVideo = z;
        this.callback = callback;
    }
}
