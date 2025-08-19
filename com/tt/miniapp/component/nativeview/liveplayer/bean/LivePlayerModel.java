package com.tt.miniapp.component.nativeview.liveplayer.bean;

import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.api.ComponentSignatureEntity;
import java.io.Serializable;

/* loaded from: classes43.dex */
public class LivePlayerModel implements Serializable {
    public boolean autoplay;
    public String data;
    public boolean fixed;
    public boolean hasAutoplay;
    public boolean hasFixed;
    public boolean hasHidden;
    public boolean hasMuted;
    public boolean hasObjectFit;
    public boolean hasOrientation;
    public boolean hasPosition;
    public boolean hasShowCastingButton;
    public boolean hasShowLoading;
    public boolean hasSignature;
    public boolean hasSrc;
    public boolean hasZIndex;
    public boolean hidden;
    public boolean isAdComponent;
    public String livePlayerControlId;
    public String livePlayerId;
    public int mComponentId;
    public boolean muted;
    public String objectFit = "contain";
    public String orientation = "vertical";
    public ComponentPositionEntity position;
    public String renderType;
    public String shareMode;
    public boolean showCastingButton;
    public boolean showLoading;
    public ComponentSignatureEntity signature;
    public String src;
    public int webViewId;
    public int zIndex;
}
