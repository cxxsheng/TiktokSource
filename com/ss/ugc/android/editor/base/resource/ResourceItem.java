package com.ss.ugc.android.editor.base.resource;

import android.graphics.Bitmap;
import java.util.List;

/* loaded from: classes10.dex */
public class ResourceItem {
    public int alignType;
    public String animationType;
    public List<Float> color;
    public List<ResourceItem> dep;
    public int drawableIcon;
    public Long duration;
    public String extra;
    public String hint;
    public String icon;
    public boolean isNegativeAdjust;
    public String mask;
    public String name;
    public int order;
    public boolean overlap;
    public String path;
    public List<Integer> rgb;
    public String selectedIcon;
    public String singer;
    public String stickerType;
    public StyleBean style;
    public String tags;
    public Bitmap videoFrame;
    public String resourceId = "";
    public Float blurRadius = Float.valueOf(0.0f);

    public static class StyleBean {
        public List<Float> backgroundColor;
        public List<Float> outlineColor;
        public List<Float> shadowColor;
        public List<Float> textColor;

        public List<Float> getBackgroundColor() {
            return this.backgroundColor;
        }

        public List<Float> getOutlineColor() {
            return this.outlineColor;
        }

        public List<Float> getShadowColor() {
            return this.shadowColor;
        }

        public List<Float> getTextColor() {
            return this.textColor;
        }

        public void setBackgroundColor(List<Float> list) {
            this.backgroundColor = list;
        }

        public void setOutlineColor(List<Float> list) {
            this.outlineColor = list;
        }

        public void setShadowColor(List<Float> list) {
            this.shadowColor = list;
        }

        public void setTextColor(List<Float> list) {
            this.textColor = list;
        }
    }

    public int getAlignType() {
        return this.alignType;
    }

    public String getAnimationType() {
        return this.animationType;
    }

    public Float getBlurRadius() {
        return this.blurRadius;
    }

    public List<Float> getColor() {
        return this.color;
    }

    public List<ResourceItem> getDep() {
        return this.dep;
    }

    public int getDrawableIcon() {
        return this.drawableIcon;
    }

    public Long getDuration() {
        return this.duration;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getHint() {
        return this.hint;
    }

    public String getIcon() {
        return this.icon;
    }

    public boolean getIsNegativeAdjust() {
        return this.isNegativeAdjust;
    }

    public String getMask() {
        return this.mask;
    }

    public String getName() {
        return this.name;
    }

    public int getOrder() {
        return this.order;
    }

    public String getPath() {
        return this.path;
    }

    public String getResourceId() {
        return this.resourceId;
    }

    public String getSelectedIcon() {
        return this.selectedIcon;
    }

    public String getSinger() {
        return this.singer;
    }

    public String getStickerType() {
        return this.stickerType;
    }

    public StyleBean getStyle() {
        return this.style;
    }

    public String getTags() {
        return this.tags;
    }

    public Bitmap getVideoFrame() {
        return this.videoFrame;
    }

    public void setAlignType(int i) {
        this.alignType = i;
    }

    public void setAnimationType(String str) {
        this.animationType = str;
    }

    public void setBlurRadius(Float f) {
        this.blurRadius = f;
    }

    public void setColor(List<Float> list) {
        this.color = list;
    }

    public void setDep(List<ResourceItem> list) {
        this.dep = list;
    }

    public void setDrawableIcon(int i) {
        this.drawableIcon = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setHint(String str) {
        this.hint = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setIsNegativeAdjust(boolean z) {
        this.isNegativeAdjust = z;
    }

    public void setMask(String str) {
        this.mask = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setResourceId(String str) {
        this.resourceId = str;
    }

    public void setSelectedIcon(String str) {
        this.selectedIcon = str;
    }

    public void setSinger(String str) {
        this.singer = str;
    }

    public void setStickerType(String str) {
        this.stickerType = str;
    }

    public void setStyle(StyleBean styleBean) {
        this.style = styleBean;
    }

    public void setTags(String str) {
        this.tags = str;
    }

    public void setVideoFrame(Bitmap bitmap) {
        this.videoFrame = bitmap;
    }

    public void setDuration(long j) {
        this.duration = Long.valueOf(j);
    }
}
