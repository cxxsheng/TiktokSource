package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Canvas implements Slab, Serializable {
    public String apiDownloadUrl;
    public Background background;
    public Pair<Float, Float> bias;
    public Integer borderColor;
    public CanvasNewStyleConfig canvasNewStyleConfig;
    public CanvasNewStyleInputParam canvasNewStyleInputParam;
    public Gesture gesture;
    public InteractInfo interactInfo;
    public boolean isDurationChangeWithMusic;
    public Pair<Float, Float> leftTopPoint;
    public List<String> remoteVideoResourceId;
    public String remoteVideoScene;
    public Pair<Float, Float> rightBottomPoint;
    public Float rotation;
    public Float scale;
    public ArrayList<Segment> segments;
    public Pair<Integer, Integer> size;
    public int type;
    public Pair<Float, Float> scaleRange = new Pair<>(Float.valueOf(0.25f), Float.valueOf(10.0f));
    public int duration = 10000;
    public Integer borderSize = 0;

    public final String getApiDownloadUrl() {
        return this.apiDownloadUrl;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final Pair<Float, Float> getBias() {
        return this.bias;
    }

    public final Integer getBorderColor() {
        return this.borderColor;
    }

    public final Integer getBorderSize() {
        return this.borderSize;
    }

    public final CanvasNewStyleConfig getCanvasNewStyleConfig() {
        return this.canvasNewStyleConfig;
    }

    public final CanvasNewStyleInputParam getCanvasNewStyleInputParam() {
        return this.canvasNewStyleInputParam;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final Gesture getGesture() {
        return this.gesture;
    }

    public final InteractInfo getInteractInfo() {
        return this.interactInfo;
    }

    public final Pair<Float, Float> getLeftTopPoint() {
        return this.leftTopPoint;
    }

    public final List<String> getRemoteVideoResourceId() {
        return this.remoteVideoResourceId;
    }

    public final String getRemoteVideoScene() {
        return this.remoteVideoScene;
    }

    public final Pair<Float, Float> getRightBottomPoint() {
        return this.rightBottomPoint;
    }

    public final Float getRotation() {
        return this.rotation;
    }

    public final Float getScale() {
        return this.scale;
    }

    public final Pair<Float, Float> getScaleRange() {
        return this.scaleRange;
    }

    public final ArrayList<Segment> getSegments() {
        return this.segments;
    }

    public final Pair<Integer, Integer> getSize() {
        return this.size;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isDurationChangeWithMusic() {
        return this.isDurationChangeWithMusic;
    }

    public Canvas() {
        Float fValueOf = Float.valueOf(-2.0f);
        this.leftTopPoint = TuplesKt.to(fValueOf, fValueOf);
        this.rightBottomPoint = TuplesKt.to(fValueOf, fValueOf);
        this.segments = new ArrayList<>();
    }

    public final void setApiDownloadUrl(String str) {
        this.apiDownloadUrl = str;
    }

    public final void setBias(Pair<Float, Float> pair) {
        this.bias = pair;
    }

    public final void setBorderColor(Integer num) {
        this.borderColor = num;
    }

    public final void setBorderSize(Integer num) {
        this.borderSize = num;
    }

    public final void setCanvasNewStyleConfig(CanvasNewStyleConfig canvasNewStyleConfig) {
        this.canvasNewStyleConfig = canvasNewStyleConfig;
    }

    public final void setCanvasNewStyleInputParam(CanvasNewStyleInputParam canvasNewStyleInputParam) {
        this.canvasNewStyleInputParam = canvasNewStyleInputParam;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setDurationChangeWithMusic(boolean z) {
        this.isDurationChangeWithMusic = z;
    }

    public final void setRemoteVideoResourceId(List<String> list) {
        this.remoteVideoResourceId = list;
    }

    public final void setRemoteVideoScene(String str) {
        this.remoteVideoScene = str;
    }

    public final void setRotation(Float f) {
        this.rotation = f;
    }

    public final void setScale(Float f) {
        this.scale = f;
    }

    public final void setSize(Pair<Integer, Integer> pair) {
        this.size = pair;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setLeftTopPoint(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.leftTopPoint = pair;
    }

    public final void setRightBottomPoint(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.rightBottomPoint = pair;
    }

    public final void setScaleRange(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.scaleRange = pair;
    }

    public final Background background(Function1<? super Background, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Background background = new Background();
        initSlab(background, init);
        return background;
    }

    public final Gesture gesture(Function1<? super Gesture, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Gesture gesture = new Gesture();
        initSlab(gesture, init);
        return gesture;
    }

    public final InteractInfo interactInfo(Function1<? super InteractInfo, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InteractInfo interactInfo = new InteractInfo();
        initSlab(interactInfo, init);
        return interactInfo;
    }

    public final Segment segment(Function1<? super Segment, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Segment segment = new Segment();
        init.invoke(segment);
        this.segments.add(segment);
        return segment;
    }

    private final <T extends Slab> T initSlab(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        if (t2 instanceof Gesture) {
            this.gesture = (Gesture) t2;
        } else {
            if (t2 instanceof Background) {
                this.background = (Background) t2;
                return t2;
            }
            if (t2 instanceof InteractInfo) {
                this.interactInfo = (InteractInfo) t2;
                return t2;
            }
        }
        return t2;
    }
}
