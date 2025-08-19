package com.ss.android.ugc.aweme.feed.model;

import androidx.core.view.MotionEventCompat;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.ugc.aweme.AllowRecordTimeScope;
import com.ss.ugc.aweme.PrivacyInfoStruct;

/* loaded from: classes49.dex */
public final class ProtobufVideoControlV2Adapter extends ProtoAdapter<VideoControl> {

    public static final class ProtoBuilder {
        public Boolean allow_douplus;
        public Boolean allow_download;
        public Boolean allow_duet;
        public Boolean allow_dynamic_wallpaper;
        public Boolean allow_music;
        public Boolean allow_project_screen;
        public Boolean allow_react;
        public Boolean allow_record;
        public AllowRecordTimeScope allow_record_time_scope;
        public Boolean allow_share;
        public Boolean allow_stitch;
        public String disable_project_screen_reason;
        public String disable_record_reason;
        public Boolean download_ignore_visibility;
        public PrivacyInfoStruct download_info;
        public Integer download_setting;
        public Integer draft_progress_bar;
        public Boolean duet_ignore_visibility;
        public PrivacyInfoStruct duet_info;
        public Integer prevent_download_type;
        public Integer screencast_only;
        public Boolean share_grayed;
        public Boolean share_ignore_visibility;
        public Integer share_type;
        public Integer show_progress_bar;
        public Integer timer_status;
    }

    public ProtobufVideoControlV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, VideoControl.class);
    }

    public Boolean allow_douplus(VideoControl videoControl) {
        return videoControl.allowDouplus;
    }

    public Boolean allow_download(VideoControl videoControl) {
        return videoControl.allowDownload;
    }

    public Boolean allow_project_screen(VideoControl videoControl) {
        return videoControl.allowProjectScreen;
    }

    public AllowRecordTimeScope allow_record_time_scope(VideoControl videoControl) {
        return videoControl.allowRecordTimeScope;
    }

    public Boolean allow_share(VideoControl videoControl) {
        return videoControl.allowShare;
    }

    public Boolean allow_stitch(VideoControl videoControl) {
        return videoControl.allowStitch;
    }

    public String disable_project_screen_reason(VideoControl videoControl) {
        return videoControl.disableProjectScreenReason;
    }

    public String disable_record_reason(VideoControl videoControl) {
        return videoControl.disableRecordReason;
    }

    public Boolean download_ignore_visibility(VideoControl videoControl) {
        return videoControl.downloadIgnoreVisibility;
    }

    public PrivacyInfoStruct download_info(VideoControl videoControl) {
        return videoControl.downloadInfo;
    }

    public Boolean duet_ignore_visibility(VideoControl videoControl) {
        return videoControl.duetIgnoreVisibility;
    }

    public PrivacyInfoStruct duet_info(VideoControl videoControl) {
        return videoControl.duetInfo;
    }

    public Boolean share_grayed(VideoControl videoControl) {
        return videoControl.shareGrayed;
    }

    public Boolean share_ignore_visibility(VideoControl videoControl) {
        return videoControl.shareIgnoreVisibility;
    }

    public Boolean allow_duet(VideoControl videoControl) {
        return Boolean.valueOf(videoControl.isAllowDuet);
    }

    public Boolean allow_dynamic_wallpaper(VideoControl videoControl) {
        return Boolean.valueOf(videoControl.isAllowDynamicWallpaper);
    }

    public Boolean allow_music(VideoControl videoControl) {
        return Boolean.valueOf(videoControl.isAllowMusic);
    }

    public Boolean allow_react(VideoControl videoControl) {
        return Boolean.valueOf(videoControl.isAllowReact);
    }

    public Boolean allow_record(VideoControl videoControl) {
        return Boolean.valueOf(videoControl.allowRecord);
    }

    public Integer download_setting(VideoControl videoControl) {
        return Integer.valueOf(videoControl.downloadSetting);
    }

    public Integer draft_progress_bar(VideoControl videoControl) {
        return Integer.valueOf(videoControl.draftProgressBar);
    }

    public Integer prevent_download_type(VideoControl videoControl) {
        return Integer.valueOf(videoControl.preventDownloadType);
    }

    public Integer screencast_only(VideoControl videoControl) {
        return Integer.valueOf(videoControl.screencastOnly);
    }

    public Integer share_type(VideoControl videoControl) {
        return Integer.valueOf(videoControl.shareType);
    }

    public Integer show_progress_bar(VideoControl videoControl) {
        return Integer.valueOf(videoControl.showProgressBar);
    }

    public Integer timer_status(VideoControl videoControl) {
        return Integer.valueOf(videoControl.timerStatus);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(VideoControl videoControl) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, allow_download(videoControl));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, share_type(videoControl)) + protoAdapter2.encodedSizeWithTag(3, show_progress_bar(videoControl)) + protoAdapter2.encodedSizeWithTag(4, draft_progress_bar(videoControl)) + protoAdapter.encodedSizeWithTag(5, allow_duet(videoControl)) + protoAdapter.encodedSizeWithTag(6, allow_react(videoControl)) + protoAdapter2.encodedSizeWithTag(7, prevent_download_type(videoControl)) + protoAdapter.encodedSizeWithTag(8, allow_dynamic_wallpaper(videoControl)) + protoAdapter2.encodedSizeWithTag(9, timer_status(videoControl)) + protoAdapter.encodedSizeWithTag(10, allow_music(videoControl)) + protoAdapter.encodedSizeWithTag(11, allow_stitch(videoControl)) + protoAdapter.encodedSizeWithTag(12, allow_douplus(videoControl)) + protoAdapter2.encodedSizeWithTag(13, download_setting(videoControl)) + protoAdapter.encodedSizeWithTag(14, allow_share(videoControl)) + protoAdapter.encodedSizeWithTag(15, share_grayed(videoControl)) + protoAdapter.encodedSizeWithTag(16, download_ignore_visibility(videoControl)) + protoAdapter.encodedSizeWithTag(17, duet_ignore_visibility(videoControl)) + protoAdapter.encodedSizeWithTag(18, share_ignore_visibility(videoControl));
        ProtoAdapter<PrivacyInfoStruct> protoAdapter3 = PrivacyInfoStruct.ADAPTER;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(19, download_info(videoControl)) + protoAdapter3.encodedSizeWithTag(20, duet_info(videoControl)) + protoAdapter.encodedSizeWithTag(21, allow_project_screen(videoControl));
        ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(22, disable_project_screen_reason(videoControl)) + protoAdapter2.encodedSizeWithTag(23, screencast_only(videoControl)) + protoAdapter.encodedSizeWithTag(24, allow_record(videoControl)) + protoAdapter4.encodedSizeWithTag(25, disable_record_reason(videoControl)) + AllowRecordTimeScope.ADAPTER.encodedSizeWithTag(26, allow_record_time_scope(videoControl));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public VideoControl decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.allow_download = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.share_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.show_progress_bar = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.draft_progress_bar = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.allow_duet = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.allow_react = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.prevent_download_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.allow_dynamic_wallpaper = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.timer_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.allow_music = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.allow_stitch = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.allow_douplus = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.download_setting = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 14:
                        protoBuilder.allow_share = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 15:
                        protoBuilder.share_grayed = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 16:
                        protoBuilder.download_ignore_visibility = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        protoBuilder.duet_ignore_visibility = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 18:
                        protoBuilder.share_ignore_visibility = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 19:
                        protoBuilder.download_info = PrivacyInfoStruct.ADAPTER.decode(protoReader);
                        break;
                    case 20:
                        protoBuilder.duet_info = PrivacyInfoStruct.ADAPTER.decode(protoReader);
                        break;
                    case 21:
                        protoBuilder.allow_project_screen = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        protoBuilder.disable_project_screen_reason = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        protoBuilder.screencast_only = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 24:
                        protoBuilder.allow_record = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        protoBuilder.disable_record_reason = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 26:
                        protoBuilder.allow_record_time_scope = AllowRecordTimeScope.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                VideoControl videoControl = new VideoControl();
                Boolean bool = protoBuilder.allow_download;
                if (bool != null) {
                    videoControl.allowDownload = bool;
                }
                Integer num = protoBuilder.share_type;
                if (num != null) {
                    videoControl.shareType = num.intValue();
                }
                Integer num2 = protoBuilder.show_progress_bar;
                if (num2 != null) {
                    videoControl.showProgressBar = num2.intValue();
                }
                Integer num3 = protoBuilder.draft_progress_bar;
                if (num3 != null) {
                    videoControl.draftProgressBar = num3.intValue();
                }
                Boolean bool2 = protoBuilder.allow_duet;
                if (bool2 != null) {
                    videoControl.isAllowDuet = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.allow_react;
                if (bool3 != null) {
                    videoControl.isAllowReact = bool3.booleanValue();
                }
                Integer num4 = protoBuilder.prevent_download_type;
                if (num4 != null) {
                    videoControl.preventDownloadType = num4.intValue();
                }
                Boolean bool4 = protoBuilder.allow_dynamic_wallpaper;
                if (bool4 != null) {
                    videoControl.isAllowDynamicWallpaper = bool4.booleanValue();
                }
                Integer num5 = protoBuilder.timer_status;
                if (num5 != null) {
                    videoControl.timerStatus = num5.intValue();
                }
                Boolean bool5 = protoBuilder.allow_music;
                if (bool5 != null) {
                    videoControl.isAllowMusic = bool5.booleanValue();
                }
                Boolean bool6 = protoBuilder.allow_stitch;
                if (bool6 != null) {
                    videoControl.allowStitch = bool6;
                }
                Boolean bool7 = protoBuilder.allow_douplus;
                if (bool7 != null) {
                    videoControl.allowDouplus = bool7;
                }
                Integer num6 = protoBuilder.download_setting;
                if (num6 != null) {
                    videoControl.downloadSetting = num6.intValue();
                }
                Boolean bool8 = protoBuilder.allow_share;
                if (bool8 != null) {
                    videoControl.allowShare = bool8;
                }
                Boolean bool9 = protoBuilder.share_grayed;
                if (bool9 != null) {
                    videoControl.shareGrayed = bool9;
                }
                Boolean bool10 = protoBuilder.download_ignore_visibility;
                if (bool10 != null) {
                    videoControl.downloadIgnoreVisibility = bool10;
                }
                Boolean bool11 = protoBuilder.duet_ignore_visibility;
                if (bool11 != null) {
                    videoControl.duetIgnoreVisibility = bool11;
                }
                Boolean bool12 = protoBuilder.share_ignore_visibility;
                if (bool12 != null) {
                    videoControl.shareIgnoreVisibility = bool12;
                }
                PrivacyInfoStruct privacyInfoStruct = protoBuilder.download_info;
                if (privacyInfoStruct != null) {
                    videoControl.downloadInfo = privacyInfoStruct;
                }
                PrivacyInfoStruct privacyInfoStruct2 = protoBuilder.duet_info;
                if (privacyInfoStruct2 != null) {
                    videoControl.duetInfo = privacyInfoStruct2;
                }
                Boolean bool13 = protoBuilder.allow_project_screen;
                if (bool13 != null) {
                    videoControl.allowProjectScreen = bool13;
                }
                String str = protoBuilder.disable_project_screen_reason;
                if (str != null) {
                    videoControl.disableProjectScreenReason = str;
                }
                Integer num7 = protoBuilder.screencast_only;
                if (num7 != null) {
                    videoControl.screencastOnly = num7.intValue();
                }
                Boolean bool14 = protoBuilder.allow_record;
                if (bool14 != null) {
                    videoControl.allowRecord = bool14.booleanValue();
                }
                String str2 = protoBuilder.disable_record_reason;
                if (str2 != null) {
                    videoControl.disableRecordReason = str2;
                }
                AllowRecordTimeScope allowRecordTimeScope = protoBuilder.allow_record_time_scope;
                if (allowRecordTimeScope != null) {
                    videoControl.allowRecordTimeScope = allowRecordTimeScope;
                }
                return videoControl;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, VideoControl videoControl) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 1, allow_download(videoControl));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 2, share_type(videoControl));
        protoAdapter2.encodeWithTag(protoWriter, 3, show_progress_bar(videoControl));
        protoAdapter2.encodeWithTag(protoWriter, 4, draft_progress_bar(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 5, allow_duet(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 6, allow_react(videoControl));
        protoAdapter2.encodeWithTag(protoWriter, 7, prevent_download_type(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 8, allow_dynamic_wallpaper(videoControl));
        protoAdapter2.encodeWithTag(protoWriter, 9, timer_status(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 10, allow_music(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 11, allow_stitch(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 12, allow_douplus(videoControl));
        protoAdapter2.encodeWithTag(protoWriter, 13, download_setting(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 14, allow_share(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 15, share_grayed(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 16, download_ignore_visibility(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 17, duet_ignore_visibility(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 18, share_ignore_visibility(videoControl));
        ProtoAdapter<PrivacyInfoStruct> protoAdapter3 = PrivacyInfoStruct.ADAPTER;
        protoAdapter3.encodeWithTag(protoWriter, 19, download_info(videoControl));
        protoAdapter3.encodeWithTag(protoWriter, 20, duet_info(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 21, allow_project_screen(videoControl));
        ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
        protoAdapter4.encodeWithTag(protoWriter, 22, disable_project_screen_reason(videoControl));
        protoAdapter2.encodeWithTag(protoWriter, 23, screencast_only(videoControl));
        protoAdapter.encodeWithTag(protoWriter, 24, allow_record(videoControl));
        protoAdapter4.encodeWithTag(protoWriter, 25, disable_record_reason(videoControl));
        AllowRecordTimeScope.ADAPTER.encodeWithTag(protoWriter, 26, allow_record_time_scope(videoControl));
    }
}
