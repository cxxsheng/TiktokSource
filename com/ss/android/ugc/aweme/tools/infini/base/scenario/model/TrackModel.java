package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import X.C503050JhM;
import X.C766810Tvo;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class TrackModel implements Serializable {
    public static final C766810Tvo Companion = new Object() { // from class: X.0Tvo
    };
    public final String TAG;
    public final String externalTrackName;
    public final boolean isMainTrackModel;
    public MainTrackMode mode;
    public final PreviewRenderInfo renderInfo;

    @SerializedName("track")
    public CanvasTrack track;

    public abstract /* synthetic */ Observable<C503050JhM> getFirstFrame(Context context, PreviewFrameConfig previewFrameConfig, Function1<? super String, Unit> function1);

    public final MainTrackMode getMode() {
        return this.mode;
    }

    public PreviewRenderInfo getPreviewRenderInfo() {
        return this.renderInfo;
    }

    public final PreviewRenderInfo getRenderInfo() {
        return this.renderInfo;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public boolean isMainTrackModel() {
        return this.isMainTrackModel;
    }

    public CanvasTrack getTrack() {
        CanvasTrack canvasTrack = this.track;
        Intrinsics.checkNotNull(canvasTrack);
        return canvasTrack;
    }

    public String getTrackName() {
        if (isMainTrackModel()) {
            return "InfiniMainTrackName";
        }
        return this.externalTrackName;
    }

    public final void updateMode(MainTrackMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
    }

    public TrackModel(CanvasTrack canvasTrack, PreviewRenderInfo renderInfo, boolean z, String externalTrackName, MainTrackMode mode) {
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        Intrinsics.checkNotNullParameter(externalTrackName, "externalTrackName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.track = canvasTrack;
        this.renderInfo = renderInfo;
        this.isMainTrackModel = z;
        this.externalTrackName = externalTrackName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainTrack_");
        sb.append(getClass().getSimpleName());
        this.TAG = StringBuilderCache.release(sb);
        this.mode = mode;
    }
}
