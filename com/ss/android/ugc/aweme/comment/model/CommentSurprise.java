package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class CommentSurprise implements Serializable {

    @SerializedName("dark_colour")
    public String darkColor;

    @SerializedName("emoji_key")
    public String emojiKey;

    @SerializedName("special_emoji_surprise")
    public CommentFlowerSurprise flowerSurprise;

    @SerializedName("surprise_url")
    public List<String> imageUrlList;

    @SerializedName("keyword")
    public String keyWord;

    @SerializedName("light_colour")
    public String lightColor;

    @SerializedName("particle_fall_speed_range")
    public List<Float> particleFallSpeedRange;

    @SerializedName("particle_fall_x_curve")
    public List<Float> particleFallXCurve;

    @SerializedName("particle_fall_x_range")
    public List<Float> particleFallXRange;

    @SerializedName("particle_fall_y_curve")
    public List<Float> particleFallYCurve;

    @SerializedName("particle_fall_y_range")
    public List<Float> particleFallYRange;

    @SerializedName("particle_num")
    public int particleNum;

    @SerializedName("particle_opacity_animation_start_time")
    public float particleOpacityAnimStartTime;

    @SerializedName("particle_opacity_animation_total_time")
    public int particleOpacityAnimTotalTime;

    @SerializedName("particle_opacity_range")
    public List<Float> particleOpacityRange;

    @SerializedName("particle_production_delay")
    public float particleProductionDelay;

    @SerializedName("particle_production_x_range")
    public List<Float> particleProductionXRange;

    @SerializedName("particle_size_range")
    public List<Float> particleSizeRange;

    @SerializedName("random_rotation_angle")
    public List<Float> randomRotationAngle;

    @SerializedName("show_count")
    public String showCount;

    @SerializedName("show_text")
    public String showText;

    @SerializedName("surprise_type")
    public int surpriseType;
    public int triggerType = 1;

    public final String getDarkColor() {
        return this.darkColor;
    }

    public final String getEmojiKey() {
        return this.emojiKey;
    }

    public final CommentFlowerSurprise getFlowerSurprise() {
        return this.flowerSurprise;
    }

    public final List<String> getImageUrlList() {
        return this.imageUrlList;
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public final String getLightColor() {
        return this.lightColor;
    }

    public final List<Float> getParticleFallSpeedRange() {
        return this.particleFallSpeedRange;
    }

    public final List<Float> getParticleFallXCurve() {
        return this.particleFallXCurve;
    }

    public final List<Float> getParticleFallXRange() {
        return this.particleFallXRange;
    }

    public final List<Float> getParticleFallYCurve() {
        return this.particleFallYCurve;
    }

    public final List<Float> getParticleFallYRange() {
        return this.particleFallYRange;
    }

    public final int getParticleNum() {
        return this.particleNum;
    }

    public final float getParticleOpacityAnimStartTime() {
        return this.particleOpacityAnimStartTime;
    }

    public final int getParticleOpacityAnimTotalTime() {
        return this.particleOpacityAnimTotalTime;
    }

    public final List<Float> getParticleOpacityRange() {
        return this.particleOpacityRange;
    }

    public final float getParticleProductionDelay() {
        return this.particleProductionDelay;
    }

    public final List<Float> getParticleProductionXRange() {
        return this.particleProductionXRange;
    }

    public final List<Float> getParticleSizeRange() {
        return this.particleSizeRange;
    }

    public final List<Float> getRandomRotationAngle() {
        return this.randomRotationAngle;
    }

    public final String getShowCount() {
        return this.showCount;
    }

    public final String getShowText() {
        return this.showText;
    }

    public final int getSurpriseType() {
        return this.surpriseType;
    }

    public final int getTriggerType() {
        return this.triggerType;
    }

    public final void setDarkColor(String str) {
        this.darkColor = str;
    }

    public final void setEmojiKey(String str) {
        this.emojiKey = str;
    }

    public final void setFlowerSurprise(CommentFlowerSurprise commentFlowerSurprise) {
        this.flowerSurprise = commentFlowerSurprise;
    }

    public final void setImageUrlList(List<String> list) {
        this.imageUrlList = list;
    }

    public final void setKeyWord(String str) {
        this.keyWord = str;
    }

    public final void setLightColor(String str) {
        this.lightColor = str;
    }

    public final void setParticleFallSpeedRange(List<Float> list) {
        this.particleFallSpeedRange = list;
    }

    public final void setParticleFallXCurve(List<Float> list) {
        this.particleFallXCurve = list;
    }

    public final void setParticleFallXRange(List<Float> list) {
        this.particleFallXRange = list;
    }

    public final void setParticleFallYCurve(List<Float> list) {
        this.particleFallYCurve = list;
    }

    public final void setParticleFallYRange(List<Float> list) {
        this.particleFallYRange = list;
    }

    public final void setParticleNum(int i) {
        this.particleNum = i;
    }

    public final void setParticleOpacityAnimStartTime(float f) {
        this.particleOpacityAnimStartTime = f;
    }

    public final void setParticleOpacityAnimTotalTime(int i) {
        this.particleOpacityAnimTotalTime = i;
    }

    public final void setParticleOpacityRange(List<Float> list) {
        this.particleOpacityRange = list;
    }

    public final void setParticleProductionDelay(float f) {
        this.particleProductionDelay = f;
    }

    public final void setParticleProductionXRange(List<Float> list) {
        this.particleProductionXRange = list;
    }

    public final void setParticleSizeRange(List<Float> list) {
        this.particleSizeRange = list;
    }

    public final void setRandomRotationAngle(List<Float> list) {
        this.randomRotationAngle = list;
    }

    public final void setShowCount(String str) {
        this.showCount = str;
    }

    public final void setShowText(String str) {
        this.showText = str;
    }

    public final void setSurpriseType(int i) {
        this.surpriseType = i;
    }

    public final void setTriggerType(int i) {
        this.triggerType = i;
    }
}
