package com.bytedance.bdp.app.miniapp.se.video;

/* loaded from: classes30.dex */
public final class InvalidPoiInfoError extends VideoProcessError {
    public InvalidPoiInfoError() {
        super("poi_id and poi_name are required");
    }
}
