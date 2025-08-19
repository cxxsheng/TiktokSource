package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class CanvasClip implements Serializable {
    public final String businessId;
    public final int duration;
    public final Boolean enable;
    public String originAudioBusinessId;
    public final String originalPath;
    public final int resourceHeight;
    public final String resourcePath;
    public int resourceType;
    public final int resourceWidth;
    public final int rotation;
    public String uuid;
    public final float volume;

    public abstract /* synthetic */ void addDecoration(INLEDecoration iNLEDecoration);

    public abstract /* synthetic */ <IMPL extends INLEDecoration> IMPL getDecoration(Class<IMPL> cls);

    public abstract /* synthetic */ Map<String, INLEDecoration> getDecorationMap();

    public final String getBusinessId() {
        return this.businessId;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getOriginAudioBusinessId() {
        return this.originAudioBusinessId;
    }

    public final String getOriginalPath() {
        return this.originalPath;
    }

    public final int getResourceHeight() {
        return this.resourceHeight;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final int getResourceType() {
        return this.resourceType;
    }

    public final int getResourceWidth() {
        return this.resourceWidth;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final float getVolume() {
        return this.volume;
    }

    public final void setResourceType(int i) {
        this.resourceType = i;
    }

    public final void setOriginAudioBusinessId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originAudioBusinessId = str;
    }

    public final void updateUUID(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.uuid = uuid;
    }

    public CanvasClip(String businessId, String resourcePath, String originalPath, int i, int i2, int i3, int i4, int i5, String uuid, float f, Boolean bool) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(originalPath, "originalPath");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.businessId = businessId;
        this.resourcePath = resourcePath;
        this.originalPath = originalPath;
        this.resourceType = i;
        this.rotation = i2;
        this.resourceWidth = i3;
        this.resourceHeight = i4;
        this.duration = i5;
        this.volume = f;
        this.enable = bool;
        this.uuid = uuid;
        this.originAudioBusinessId = "";
    }
}
