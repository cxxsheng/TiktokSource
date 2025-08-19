package com.ss.bytertc.engine.live;

import com.ss.bytertc.engine.data.Position;

/* loaded from: classes8.dex */
public class MixedStreamLayoutRegionConfig {
    public double cornerRadius;
    public byte[] imageWaterMark;
    public boolean isLocalUser;
    public int locationX;
    public int locationY;
    public int zOrder;
    public String userID = "";
    public String roomID = "";
    public String wtnStreamID = "";
    public int width = 360;
    public int height = 640;
    public double alpha = 1.0d;
    public MixedStreamMediaType mediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_AUDIO_AND_VIDEO;
    public MixedStreamRenderMode renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_HIDDEN;
    public MixedStreamVideoType streamType = MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_MAIN;
    public MixedStreamLayoutRegionType regionContentType = MixedStreamLayoutRegionType.MIXED_STREAM_LAYOUT_REGION_TYPE_VIDEO_STREAM;
    public MixedStreamLayoutRegionImageWaterMarkConfig imageWaterMarkConfig = new MixedStreamLayoutRegionImageWaterMarkConfig(0, 0);
    public MixedStreamAlternateImageFillMode alternateImageFillMode = MixedStreamAlternateImageFillMode.FIT;
    public String alternateImageURL = "";
    public Position spatialPosition = new Position();
    public boolean applySpatialAudio = true;
    public SourceCrop sourceCrop = new SourceCrop();
    public boolean videoEnhancement = false;
    public int superResolutionMode = 0;
    public boolean ignoreRtcSei = false;
    public int volume = 100;
    public int targetDb = 0;
}
