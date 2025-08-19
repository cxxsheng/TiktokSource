package com.ss.android.ugc.aweme.tools.draft.database.tables;

import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBFieldBuilder;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBFloatField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBIntField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBLongField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBTextField;

/* loaded from: classes11.dex */
public final class DraftEntity extends BaseTableEntity {
    public final DBTextField attachmentsPaths;
    public final DBTextField audioTrack;
    public final DBTextField aweme;
    public final DBIntField cameraPoi;
    public final DBFloatField customCoverStart;
    public final DBTextField draftExtras;
    public final DBTextField draftModel;
    public final DBTextField duetFrom;
    public final DBIntField effect;
    public final DBTextField effectList;
    public final DBIntField faceBeauty;
    public final DBIntField filter;
    public final DBTextField filterLabel;
    public final DBIntField hardEncode;
    public final DBIntField isPrivate;
    public final DBLongField maxDuration;
    public final DBTextField metaInfo;
    public final DBTextField music;
    public final DBTextField musicEffect;
    public final DBTextField musicEffectSegments;
    public final DBTextField musicId;
    public final DBTextField musicPath;
    public final DBIntField musicStart;
    public final DBIntField musicVolume;
    public final DBIntField newVersion;
    public final DBIntField origin;
    public final DBTextField outputWavPath;
    public final DBTextField photoMovie;
    public final DBTextField primaryKey;
    public final DBTextField reversePath;
    public final DBTextField segmentSdk;
    public final DBTextField segmentVideo;
    public final DBIntField specialPoints;
    public final DBTextField stickerId;
    public final DBTextField stickerPath;
    public final DBTextField syncPlatforms;
    public final DBLongField time;
    public final DBIntField useBeauty;
    public final DBTextField userId;
    public final DBIntField videoHeight;
    public final DBTextField videoSpeed;
    public final DBIntField videoVolume;
    public final DBIntField videoWidth;
    public final DBIntField visibility;
    public final DBTextField voicePath;

    public final DBTextField getAttachmentsPaths() {
        return this.attachmentsPaths;
    }

    public final DBTextField getAudioTrack() {
        return this.audioTrack;
    }

    public final DBTextField getAweme() {
        return this.aweme;
    }

    public final DBIntField getCameraPoi() {
        return this.cameraPoi;
    }

    public final DBFloatField getCustomCoverStart() {
        return this.customCoverStart;
    }

    public final DBTextField getDraftExtras() {
        return this.draftExtras;
    }

    public final DBTextField getDraftModel() {
        return this.draftModel;
    }

    public final DBTextField getDuetFrom() {
        return this.duetFrom;
    }

    public final DBIntField getEffect() {
        return this.effect;
    }

    public final DBTextField getEffectList() {
        return this.effectList;
    }

    public final DBIntField getFaceBeauty() {
        return this.faceBeauty;
    }

    public final DBIntField getFilter() {
        return this.filter;
    }

    public final DBTextField getFilterLabel() {
        return this.filterLabel;
    }

    public final DBIntField getHardEncode() {
        return this.hardEncode;
    }

    public final DBLongField getMaxDuration() {
        return this.maxDuration;
    }

    public final DBTextField getMetaInfo() {
        return this.metaInfo;
    }

    public final DBTextField getMusic() {
        return this.music;
    }

    public final DBTextField getMusicEffect() {
        return this.musicEffect;
    }

    public final DBTextField getMusicEffectSegments() {
        return this.musicEffectSegments;
    }

    public final DBTextField getMusicId() {
        return this.musicId;
    }

    public final DBTextField getMusicPath() {
        return this.musicPath;
    }

    public final DBIntField getMusicStart() {
        return this.musicStart;
    }

    public final DBIntField getMusicVolume() {
        return this.musicVolume;
    }

    public final DBIntField getNewVersion() {
        return this.newVersion;
    }

    public final DBIntField getOrigin() {
        return this.origin;
    }

    public final DBTextField getOutputWavPath() {
        return this.outputWavPath;
    }

    public final DBTextField getPhotoMovie() {
        return this.photoMovie;
    }

    public final DBTextField getPrimaryKey() {
        return this.primaryKey;
    }

    public final DBTextField getReversePath() {
        return this.reversePath;
    }

    public final DBTextField getSegmentSdk() {
        return this.segmentSdk;
    }

    public final DBTextField getSegmentVideo() {
        return this.segmentVideo;
    }

    public final DBIntField getSpecialPoints() {
        return this.specialPoints;
    }

    public final DBTextField getStickerId() {
        return this.stickerId;
    }

    public final DBTextField getStickerPath() {
        return this.stickerPath;
    }

    public final DBTextField getSyncPlatforms() {
        return this.syncPlatforms;
    }

    public final DBLongField getTime() {
        return this.time;
    }

    public final DBIntField getUseBeauty() {
        return this.useBeauty;
    }

    public final DBTextField getUserId() {
        return this.userId;
    }

    public final DBIntField getVideoHeight() {
        return this.videoHeight;
    }

    public final DBTextField getVideoSpeed() {
        return this.videoSpeed;
    }

    public final DBIntField getVideoVolume() {
        return this.videoVolume;
    }

    public final DBIntField getVideoWidth() {
        return this.videoWidth;
    }

    public final DBIntField getVisibility() {
        return this.visibility;
    }

    public final DBTextField getVoicePath() {
        return this.voicePath;
    }

    public final DBIntField isPrivate() {
        return this.isPrivate;
    }

    public DraftEntity() {
        super("local_draft");
        DBFieldBuilder dBFieldBuilder = new DBFieldBuilder("video_path");
        dBFieldBuilder.isPrimaryKey(true);
        dBFieldBuilder.allowNull(false);
        this.primaryKey = dBFieldBuilder.textField(null);
        this.userId = new DBFieldBuilder("user_id").textField(null);
        DBFieldBuilder dBFieldBuilder2 = new DBFieldBuilder("time");
        dBFieldBuilder2.allowNull(false);
        this.time = dBFieldBuilder2.longField(null);
        this.metaInfo = new DBFieldBuilder("meta_info").textField(null);
        DBFieldBuilder dBFieldBuilder3 = new DBFieldBuilder("aweme");
        dBFieldBuilder3.allowNull(false);
        this.aweme = dBFieldBuilder3.textField(null);
        this.musicPath = new DBFieldBuilder("music_path").textField(null);
        this.voicePath = new DBFieldBuilder("voice_path").textField(null);
        DBFieldBuilder dBFieldBuilder4 = new DBFieldBuilder("video_volume");
        dBFieldBuilder4.allowNull(false);
        this.videoVolume = dBFieldBuilder4.intField(null);
        DBFieldBuilder dBFieldBuilder5 = new DBFieldBuilder("music_volume");
        dBFieldBuilder5.allowNull(false);
        this.musicVolume = dBFieldBuilder5.intField(null);
        DBFieldBuilder dBFieldBuilder6 = new DBFieldBuilder("filter");
        dBFieldBuilder6.allowNull(false);
        this.filter = dBFieldBuilder6.intField(null);
        this.music = new DBFieldBuilder("music").textField(null);
        DBFieldBuilder dBFieldBuilder7 = new DBFieldBuilder("music_start");
        dBFieldBuilder7.allowNull(false);
        this.musicStart = dBFieldBuilder7.intField(null);
        this.effect = new DBFieldBuilder("effect").intField(null);
        this.origin = new DBFieldBuilder("origin").intField(null);
        this.faceBeauty = new DBFieldBuilder("face_beauty").intField(null);
        this.segmentVideo = new DBFieldBuilder("segment_video").textField(null);
        this.segmentSdk = new DBFieldBuilder("segment_sdk").textField(null);
        this.hardEncode = new DBFieldBuilder("hard_encode").intField(null);
        this.specialPoints = new DBFieldBuilder("special_points").intField(null);
        this.stickerId = new DBFieldBuilder("sticker_id").textField(null);
        this.musicId = new DBFieldBuilder("music_id").textField(null);
        this.stickerPath = new DBFieldBuilder("sticker_path").textField(null);
        this.effectList = new DBFieldBuilder("effect_list").textField(null);
        this.cameraPoi = new DBFieldBuilder("camera_poi").intField(null);
        this.filterLabel = new DBFieldBuilder("filter_label").textField(null);
        this.useBeauty = new DBFieldBuilder("beauty_label").intField(null);
        this.reversePath = new DBFieldBuilder("reverse_path").textField(null);
        this.musicEffect = new DBFieldBuilder("music_effect").textField(null);
        this.videoSpeed = new DBFieldBuilder("video_speed").textField(null);
        this.musicEffectSegments = new DBFieldBuilder("music_effect_segments").textField(null);
        this.isPrivate = new DBFieldBuilder("is_private").intField(null);
        this.maxDuration = new DBFieldBuilder("max_duration").longField(null);
        this.audioTrack = new DBFieldBuilder("audio_track").textField(null);
        this.newVersion = new DBFieldBuilder("new_version").intField(null);
        this.outputWavPath = new DBFieldBuilder("output_wav_path").textField(null);
        this.customCoverStart = new DBFieldBuilder("custom_cover_start").floatField(null);
        this.videoWidth = new DBFieldBuilder("video_width").intField(540);
        this.videoHeight = new DBFieldBuilder("video_height").intField(960);
        this.duetFrom = new DBFieldBuilder("duet_from").textField(null);
        this.syncPlatforms = new DBFieldBuilder("sync_platforms").textField(null);
        this.photoMovie = new DBFieldBuilder("photo_movie").textField(null);
        this.draftExtras = new DBFieldBuilder("draft_extras").textField(null);
        this.draftModel = new DBFieldBuilder("draft_model").textField(null);
        this.attachmentsPaths = new DBFieldBuilder("attachments_paths").textField(null);
        this.visibility = new DBFieldBuilder("visibility").intField(null);
    }
}
