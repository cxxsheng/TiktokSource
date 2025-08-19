package com.ss.android.ugc.aweme.services.audio;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public final class PackAudioInfo {

    @SerializedName("audio_effect")
    public Boolean audioEffect;

    @SerializedName("extract_audio_scene")
    public Boolean extractAudioScene;

    @SerializedName("flash_mob_text_audio")
    public Boolean flashMobTextAudio;

    @SerializedName("force_scene")
    public Boolean forceScene;

    @SerializedName("has_original_sound")
    public Boolean hasOriginalSound;

    @SerializedName("import_sound_scene")
    public Boolean importSoundScene;

    @SerializedName("text_audio")
    public Boolean textAudio;

    @SerializedName("upload_content")
    public Boolean uploadContent;

    public final Boolean getAudioEffect() {
        return this.audioEffect;
    }

    public final Boolean getExtractAudioScene() {
        return this.extractAudioScene;
    }

    public final Boolean getFlashMobTextAudio() {
        return this.flashMobTextAudio;
    }

    public final Boolean getForceScene() {
        return this.forceScene;
    }

    public final Boolean getHasOriginalSound() {
        return this.hasOriginalSound;
    }

    public final Boolean getImportSoundScene() {
        return this.importSoundScene;
    }

    public final Boolean getTextAudio() {
        return this.textAudio;
    }

    public final Boolean getUploadContent() {
        return this.uploadContent;
    }

    public final void setAudioEffect(Boolean bool) {
        this.audioEffect = bool;
    }

    public final void setExtractAudioScene(Boolean bool) {
        this.extractAudioScene = bool;
    }

    public final void setFlashMobTextAudio(Boolean bool) {
        this.flashMobTextAudio = bool;
    }

    public final void setForceScene(Boolean bool) {
        this.forceScene = bool;
    }

    public final void setHasOriginalSound(Boolean bool) {
        this.hasOriginalSound = bool;
    }

    public final void setImportSoundScene(Boolean bool) {
        this.importSoundScene = bool;
    }

    public final void setTextAudio(Boolean bool) {
        this.textAudio = bool;
    }

    public final void setUploadContent(Boolean bool) {
        this.uploadContent = bool;
    }
}
