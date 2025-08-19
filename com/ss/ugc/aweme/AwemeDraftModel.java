package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.commerce.APPModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.MicroApp;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.AudioModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import com.ss.ugc.aweme.creative.CommentPublishModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.CutSameModel;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DraftModel;
import com.ss.ugc.aweme.creative.DualCameraModel;
import com.ss.ugc.aweme.creative.DuetModel;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.GameModel;
import com.ss.ugc.aweme.creative.ImageVideoTimeModel;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.InteractionViewStickerModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.MusicModel;
import com.ss.ugc.aweme.creative.NewMomentDraftModel;
import com.ss.ugc.aweme.creative.NoteEditModel;
import com.ss.ugc.aweme.creative.OriginTextModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.PropModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.ReactionModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.creative.ScanObjectModel;
import com.ss.ugc.aweme.creative.SecurityModel;
import com.ss.ugc.aweme.creative.ShareModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShootModel;
import com.ss.ugc.aweme.creative.SmartMovieModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.creative.StoryModel;
import com.ss.ugc.aweme.creative.TextModeModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import com.ss.ugc.aweme.creative.VideoModel;
import com.ss.ugc.aweme.global.GlobalModel;
import com.ss.ugc.aweme.imgtemplate.ImageTemplateData;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.ss.ugc.aweme.tech.TechModel;
import com.ss.ugc.aweme.ug.UgModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AwemeDraftModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AwemeDraftModel> CREATOR = new Parcelable.Creator<AwemeDraftModel>() { // from class: X.0TO1
        @Override // android.os.Parcelable.Creator
        public final AwemeDraftModel[] newArray(int i) {
            return new AwemeDraftModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AwemeDraftModel createFromParcel(Parcel parcel) {
            FilterModel filterModelCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            DuetModel duetModel = (DuetModel) parcel.readSerializable();
            BeautyModel beautyModel = (BeautyModel) parcel.readSerializable();
            MusicModel musicModel = (MusicModel) parcel.readSerializable();
            LiveModel liveModel = (LiveModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            SmartVideoModel smartVideoModel = (SmartVideoModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            SecurityModel securityModel = (SecurityModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            TextModeModel textModeModel = (TextModeModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            PropModel propModel = (PropModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            ReportModel reportModel = (ReportModel) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                filterModelCreateFromParcel = null;
            } else {
                filterModelCreateFromParcel = FilterModel.CREATOR.createFromParcel(parcel);
            }
            FilterModel filterModel = filterModelCreateFromParcel;
            CutSameModel cutSameModel = (CutSameModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            NearbyModel nearbyModel = (NearbyModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            CommerceModel commerceModel = (CommerceModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            ImportModel importModel = (ImportModel) parcel.readSerializable();
            MVModel mVModel = (MVModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            ShootModel shootModel = (ShootModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            VideoModel videoModel = (VideoModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            DraftModel draftModel = (DraftModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            PermissionModel permissionModel = (PermissionModel) parcel.readSerializable();
            ContextModel contextModel = (ContextModel) parcel.readSerializable();
            GameModel gameModel = (GameModel) parcel.readSerializable();
            ShareModel shareModel = (ShareModel) parcel.readSerializable();
            ChallengeModel challengeModel = (ChallengeModel) parcel.readSerializable();
            TranscodingModel transcodingModel = (TranscodingModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            PublishModel publishModel = (PublishModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            CaptionModel captionModel = (CaptionModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            InteractionViewStickerModel interactionViewStickerModel = (InteractionViewStickerModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            AudioModel audioModel = (AudioModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            StoryModel storyModel = (StoryModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            POIModel pOIModel = (POIModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            ReactionModel reactionModel = (ReactionModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            MicroApp microApp = (MicroApp) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            RedPacketModel redPacketModel = (RedPacketModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            UgModel ugModel = (UgModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            SocialData socialData = (SocialData) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            TechModel techModel = (TechModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            GlobalModel globalModel = (GlobalModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            QuickStoryModel quickStoryModel = (QuickStoryModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            APPModel aPPModel = (APPModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            SmartMovieModel smartMovieModel = (SmartMovieModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            SmartScanModel smartScanModel = (SmartScanModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            DyLiteParams dyLiteParams = (DyLiteParams) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            AdvanceEditorModel advanceEditorModel = (AdvanceEditorModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(AwemeDraftModel.class.getClassLoader()));
            }
            return new AwemeDraftModel(duetModel, beautyModel, musicModel, liveModel, smartVideoModel, securityModel, textModeModel, propModel, reportModel, filterModel, cutSameModel, nearbyModel, commerceModel, importModel, mVModel, shootModel, videoModel, draftModel, permissionModel, contextModel, gameModel, shareModel, challengeModel, transcodingModel, publishModel, captionModel, interactionViewStickerModel, audioModel, storyModel, pOIModel, reactionModel, microApp, redPacketModel, ugModel, socialData, techModel, globalModel, quickStoryModel, aPPModel, smartMovieModel, smartScanModel, dyLiteParams, advanceEditorModel, arrayList, (AudioAlgorithmModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (RecordModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (OriginTextModel) parcel.readSerializable(), (ScanObjectModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (DualCameraModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (LivePhotoDraftModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (CommentPublishModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (ShareToStoryModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (UnModifyPublishParams) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (AIGCStickerModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (NoteEditModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (NewMomentDraftModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (RecordInspireModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (DemonstrationContent) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()), (ImageVideoTimeModel) parcel.readParcelable(AwemeDraftModel.class.getClassLoader()));
        }
    };

    @SerializedName("advance_editor_model")
    public AdvanceEditorModel advanceEditorModel;

    @SerializedName("aigc_sticker_model")
    public AIGCStickerModel aigcStickerModel;

    /* renamed from: app, reason: collision with root package name */
    @SerializedName("app")
    public APPModel f14176app;

    @SerializedName("audio")
    public AudioModel audio;

    @SerializedName("audio_algorithm")
    public AudioAlgorithmModel audioAlgorithm;

    @SerializedName("beauty")
    public BeautyModel beauty;

    @SerializedName("caption")
    public CaptionModel caption;

    @SerializedName("challenge")
    public ChallengeModel challenge;

    @SerializedName("comment_publish_model")
    public CommentPublishModel commentPublishModel;

    @SerializedName("commerce")
    public CommerceModel commerce;

    @SerializedName("context")
    public ContextModel context;

    @SerializedName("cutsame")
    public CutSameModel cutsame;

    @SerializedName("demonstration_content")
    public DemonstrationContent demonstrationContent;

    @SerializedName("draft")
    public DraftModel draft;

    @SerializedName("dual_camera_model")
    public DualCameraModel dualCameraModel;

    @SerializedName("duet")
    public DuetModel duet;

    @SerializedName("dy_lite_params")
    public DyLiteParams dyLiteParams;

    @SerializedName("filter")
    public FilterModel filter;

    @SerializedName("game")
    public GameModel game;

    @SerializedName("global")
    public GlobalModel global;

    @SerializedName("image_template_data")
    public List<ImageTemplateData> imageTemplateData;

    @SerializedName("image_video_time_model")
    public ImageVideoTimeModel imageVideoTimeModel;

    /* renamed from: import, reason: not valid java name */
    @SerializedName("import")
    public ImportModel f78import;

    @SerializedName("interaction_view_sticker")
    public InteractionViewStickerModel interactionViewSticker;

    @SerializedName("live")
    public LiveModel live;

    @SerializedName("live_photo_draft_model")
    public LivePhotoDraftModel livePhotoDraftModel;

    @SerializedName("micro_app")
    public MicroApp microApp;

    @SerializedName("music")
    public MusicModel music;

    @SerializedName("mv")
    public MVModel mv;

    @SerializedName("nearby")
    public NearbyModel nearby;

    @SerializedName("new_moment_draft_model")
    public NewMomentDraftModel newMomentDraftModel;

    @SerializedName("note_edit_model")
    public NoteEditModel noteEditModel;

    @SerializedName("origin_text_model")
    public OriginTextModel originTextModel;

    @SerializedName("permission")
    public PermissionModel permission;

    @SerializedName("poi")
    public POIModel poi;

    @SerializedName("prop")
    public PropModel prop;

    @SerializedName("publish")
    public PublishModel publish;

    @SerializedName("quick_story")
    public QuickStoryModel quickStory;

    @SerializedName("reaction_model")
    public ReactionModel reactionModel;

    @SerializedName("record_inspire_model")
    public RecordInspireModel recordInspireModel;

    @SerializedName("record_model")
    public RecordModel recordModel;

    @SerializedName("red_packet")
    public RedPacketModel redPacket;

    @SerializedName("report")
    public ReportModel report;

    @SerializedName("scan_object_model")
    public ScanObjectModel scanObjectModel;

    @SerializedName("security")
    public SecurityModel security;

    @SerializedName("share")
    public ShareModel share;

    @SerializedName("share_to_story_model")
    public ShareToStoryModel shareToStoryModel;

    @SerializedName("shoot")
    public ShootModel shoot;

    @SerializedName("smart_movie_model")
    public SmartMovieModel smartMovieModel;

    @SerializedName("smart_scan_model")
    public SmartScanModel smartScanModel;

    @SerializedName("smart_video")
    public SmartVideoModel smartVideo;

    @SerializedName("social")
    public SocialData social;

    @SerializedName("story")
    public StoryModel story;

    @SerializedName("tech")
    public TechModel tech;

    @SerializedName("textmode")
    public TextModeModel textmode;

    @SerializedName("transcoding")
    public TranscodingModel transcoding;

    @SerializedName("ug")
    public UgModel ug;

    @SerializedName("un_modify_publish_params")
    public UnModifyPublishParams unModifyPublishParams;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public VideoModel video;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.duet);
        dest.writeSerializable(this.beauty);
        dest.writeSerializable(this.music);
        dest.writeParcelable(this.live, i);
        dest.writeParcelable(this.smartVideo, i);
        dest.writeParcelable(this.security, i);
        dest.writeParcelable(this.textmode, i);
        dest.writeParcelable(this.prop, i);
        dest.writeSerializable(this.report);
        FilterModel filterModel = this.filter;
        if (filterModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            filterModel.writeToParcel(dest, i);
        }
        dest.writeParcelable(this.cutsame, i);
        dest.writeParcelable(this.nearby, i);
        dest.writeParcelable(this.commerce, i);
        dest.writeSerializable(this.f78import);
        dest.writeParcelable(this.mv, i);
        dest.writeParcelable(this.shoot, i);
        dest.writeParcelable(this.video, i);
        dest.writeParcelable(this.draft, i);
        dest.writeSerializable(this.permission);
        dest.writeSerializable(this.context);
        dest.writeSerializable(this.game);
        dest.writeSerializable(this.share);
        dest.writeSerializable(this.challenge);
        dest.writeParcelable(this.transcoding, i);
        dest.writeParcelable(this.publish, i);
        dest.writeParcelable(this.caption, i);
        dest.writeParcelable(this.interactionViewSticker, i);
        dest.writeParcelable(this.audio, i);
        dest.writeParcelable(this.story, i);
        dest.writeParcelable(this.poi, i);
        dest.writeParcelable(this.reactionModel, i);
        dest.writeParcelable(this.microApp, i);
        dest.writeParcelable(this.redPacket, i);
        dest.writeParcelable(this.ug, i);
        dest.writeParcelable(this.social, i);
        dest.writeParcelable(this.tech, i);
        dest.writeParcelable(this.global, i);
        dest.writeParcelable(this.quickStory, i);
        dest.writeParcelable(this.f14176app, i);
        dest.writeParcelable(this.smartMovieModel, i);
        dest.writeParcelable(this.smartScanModel, i);
        dest.writeParcelable(this.dyLiteParams, i);
        dest.writeParcelable(this.advanceEditorModel, i);
        List<ImageTemplateData> list = this.imageTemplateData;
        dest.writeInt(list.size());
        Iterator<ImageTemplateData> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeParcelable(this.audioAlgorithm, i);
        dest.writeParcelable(this.recordModel, i);
        dest.writeSerializable(this.originTextModel);
        dest.writeParcelable(this.scanObjectModel, i);
        dest.writeParcelable(this.dualCameraModel, i);
        dest.writeParcelable(this.livePhotoDraftModel, i);
        dest.writeParcelable(this.commentPublishModel, i);
        dest.writeParcelable(this.shareToStoryModel, i);
        dest.writeParcelable(this.unModifyPublishParams, i);
        dest.writeParcelable(this.aigcStickerModel, i);
        dest.writeParcelable(this.noteEditModel, i);
        dest.writeParcelable(this.newMomentDraftModel, i);
        dest.writeParcelable(this.recordInspireModel, i);
        dest.writeParcelable(this.demonstrationContent, i);
        dest.writeParcelable(this.imageVideoTimeModel, i);
    }

    public final AdvanceEditorModel getAdvanceEditorModel() {
        return this.advanceEditorModel;
    }

    public final AIGCStickerModel getAigcStickerModel() {
        return this.aigcStickerModel;
    }

    public final APPModel getApp() {
        return this.f14176app;
    }

    public final AudioModel getAudio() {
        return this.audio;
    }

    public final AudioAlgorithmModel getAudioAlgorithm() {
        return this.audioAlgorithm;
    }

    public final BeautyModel getBeauty() {
        return this.beauty;
    }

    public final CaptionModel getCaption() {
        return this.caption;
    }

    public final ChallengeModel getChallenge() {
        return this.challenge;
    }

    public final CommentPublishModel getCommentPublishModel() {
        return this.commentPublishModel;
    }

    public final CommerceModel getCommerce() {
        return this.commerce;
    }

    public final ContextModel getContext() {
        return this.context;
    }

    public final CutSameModel getCutsame() {
        return this.cutsame;
    }

    public final DemonstrationContent getDemonstrationContent() {
        return this.demonstrationContent;
    }

    public final DraftModel getDraft() {
        return this.draft;
    }

    public final DualCameraModel getDualCameraModel() {
        return this.dualCameraModel;
    }

    public final DuetModel getDuet() {
        return this.duet;
    }

    public final DyLiteParams getDyLiteParams() {
        return this.dyLiteParams;
    }

    public final FilterModel getFilter() {
        return this.filter;
    }

    public final GameModel getGame() {
        return this.game;
    }

    public final GlobalModel getGlobal() {
        return this.global;
    }

    public final List<ImageTemplateData> getImageTemplateData() {
        return this.imageTemplateData;
    }

    public final ImageVideoTimeModel getImageVideoTimeModel() {
        return this.imageVideoTimeModel;
    }

    public final ImportModel getImport() {
        return this.f78import;
    }

    public final InteractionViewStickerModel getInteractionViewSticker() {
        return this.interactionViewSticker;
    }

    public final LiveModel getLive() {
        return this.live;
    }

    public final LivePhotoDraftModel getLivePhotoDraftModel() {
        return this.livePhotoDraftModel;
    }

    public final MicroApp getMicroApp() {
        return this.microApp;
    }

    public final MusicModel getMusic() {
        return this.music;
    }

    public final MVModel getMv() {
        return this.mv;
    }

    public final NearbyModel getNearby() {
        return this.nearby;
    }

    public final NewMomentDraftModel getNewMomentDraftModel() {
        return this.newMomentDraftModel;
    }

    public final NoteEditModel getNoteEditModel() {
        return this.noteEditModel;
    }

    public final OriginTextModel getOriginTextModel() {
        return this.originTextModel;
    }

    public final PermissionModel getPermission() {
        return this.permission;
    }

    public final POIModel getPoi() {
        return this.poi;
    }

    public final PropModel getProp() {
        return this.prop;
    }

    public final PublishModel getPublish() {
        return this.publish;
    }

    public final QuickStoryModel getQuickStory() {
        return this.quickStory;
    }

    public final ReactionModel getReactionModel() {
        return this.reactionModel;
    }

    public final RecordInspireModel getRecordInspireModel() {
        return this.recordInspireModel;
    }

    public final RecordModel getRecordModel() {
        return this.recordModel;
    }

    public final RedPacketModel getRedPacket() {
        return this.redPacket;
    }

    public final ReportModel getReport() {
        return this.report;
    }

    public final ScanObjectModel getScanObjectModel() {
        return this.scanObjectModel;
    }

    public final SecurityModel getSecurity() {
        return this.security;
    }

    public final ShareModel getShare() {
        return this.share;
    }

    public final ShareToStoryModel getShareToStoryModel() {
        return this.shareToStoryModel;
    }

    public final ShootModel getShoot() {
        return this.shoot;
    }

    public final SmartMovieModel getSmartMovieModel() {
        return this.smartMovieModel;
    }

    public final SmartScanModel getSmartScanModel() {
        return this.smartScanModel;
    }

    public final SmartVideoModel getSmartVideo() {
        return this.smartVideo;
    }

    public final SocialData getSocial() {
        return this.social;
    }

    public final StoryModel getStory() {
        return this.story;
    }

    public final TechModel getTech() {
        return this.tech;
    }

    public final TextModeModel getTextmode() {
        return this.textmode;
    }

    public final TranscodingModel getTranscoding() {
        return this.transcoding;
    }

    public final UgModel getUg() {
        return this.ug;
    }

    public final UnModifyPublishParams getUnModifyPublishParams() {
        return this.unModifyPublishParams;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public AwemeDraftModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAdvanceEditorModel(AdvanceEditorModel advanceEditorModel) {
        this.advanceEditorModel = advanceEditorModel;
    }

    public final void setAigcStickerModel(AIGCStickerModel aIGCStickerModel) {
        this.aigcStickerModel = aIGCStickerModel;
    }

    public final void setApp(APPModel aPPModel) {
        this.f14176app = aPPModel;
    }

    public final void setAudio(AudioModel audioModel) {
        this.audio = audioModel;
    }

    public final void setAudioAlgorithm(AudioAlgorithmModel audioAlgorithmModel) {
        this.audioAlgorithm = audioAlgorithmModel;
    }

    public final void setBeauty(BeautyModel beautyModel) {
        this.beauty = beautyModel;
    }

    public final void setCaption(CaptionModel captionModel) {
        this.caption = captionModel;
    }

    public final void setChallenge(ChallengeModel challengeModel) {
        this.challenge = challengeModel;
    }

    public final void setCommentPublishModel(CommentPublishModel commentPublishModel) {
        this.commentPublishModel = commentPublishModel;
    }

    public final void setCommerce(CommerceModel commerceModel) {
        this.commerce = commerceModel;
    }

    public final void setContext(ContextModel contextModel) {
        this.context = contextModel;
    }

    public final void setCutsame(CutSameModel cutSameModel) {
        this.cutsame = cutSameModel;
    }

    public final void setDemonstrationContent(DemonstrationContent demonstrationContent) {
        this.demonstrationContent = demonstrationContent;
    }

    public final void setDraft(DraftModel draftModel) {
        this.draft = draftModel;
    }

    public final void setDualCameraModel(DualCameraModel dualCameraModel) {
        this.dualCameraModel = dualCameraModel;
    }

    public final void setDuet(DuetModel duetModel) {
        this.duet = duetModel;
    }

    public final void setDyLiteParams(DyLiteParams dyLiteParams) {
        this.dyLiteParams = dyLiteParams;
    }

    public final void setFilter(FilterModel filterModel) {
        this.filter = filterModel;
    }

    public final void setGame(GameModel gameModel) {
        this.game = gameModel;
    }

    public final void setGlobal(GlobalModel globalModel) {
        this.global = globalModel;
    }

    public final void setImageVideoTimeModel(ImageVideoTimeModel imageVideoTimeModel) {
        this.imageVideoTimeModel = imageVideoTimeModel;
    }

    public final void setImport(ImportModel importModel) {
        this.f78import = importModel;
    }

    public final void setInteractionViewSticker(InteractionViewStickerModel interactionViewStickerModel) {
        this.interactionViewSticker = interactionViewStickerModel;
    }

    public final void setLive(LiveModel liveModel) {
        this.live = liveModel;
    }

    public final void setLivePhotoDraftModel(LivePhotoDraftModel livePhotoDraftModel) {
        this.livePhotoDraftModel = livePhotoDraftModel;
    }

    public final void setMicroApp(MicroApp microApp) {
        this.microApp = microApp;
    }

    public final void setMusic(MusicModel musicModel) {
        this.music = musicModel;
    }

    public final void setMv(MVModel mVModel) {
        this.mv = mVModel;
    }

    public final void setNearby(NearbyModel nearbyModel) {
        this.nearby = nearbyModel;
    }

    public final void setNewMomentDraftModel(NewMomentDraftModel newMomentDraftModel) {
        this.newMomentDraftModel = newMomentDraftModel;
    }

    public final void setNoteEditModel(NoteEditModel noteEditModel) {
        this.noteEditModel = noteEditModel;
    }

    public final void setOriginTextModel(OriginTextModel originTextModel) {
        this.originTextModel = originTextModel;
    }

    public final void setPermission(PermissionModel permissionModel) {
        this.permission = permissionModel;
    }

    public final void setPoi(POIModel pOIModel) {
        this.poi = pOIModel;
    }

    public final void setProp(PropModel propModel) {
        this.prop = propModel;
    }

    public final void setPublish(PublishModel publishModel) {
        this.publish = publishModel;
    }

    public final void setQuickStory(QuickStoryModel quickStoryModel) {
        this.quickStory = quickStoryModel;
    }

    public final void setReactionModel(ReactionModel reactionModel) {
        this.reactionModel = reactionModel;
    }

    public final void setRecordInspireModel(RecordInspireModel recordInspireModel) {
        this.recordInspireModel = recordInspireModel;
    }

    public final void setRecordModel(RecordModel recordModel) {
        this.recordModel = recordModel;
    }

    public final void setRedPacket(RedPacketModel redPacketModel) {
        this.redPacket = redPacketModel;
    }

    public final void setReport(ReportModel reportModel) {
        this.report = reportModel;
    }

    public final void setScanObjectModel(ScanObjectModel scanObjectModel) {
        this.scanObjectModel = scanObjectModel;
    }

    public final void setSecurity(SecurityModel securityModel) {
        this.security = securityModel;
    }

    public final void setShare(ShareModel shareModel) {
        this.share = shareModel;
    }

    public final void setShareToStoryModel(ShareToStoryModel shareToStoryModel) {
        this.shareToStoryModel = shareToStoryModel;
    }

    public final void setShoot(ShootModel shootModel) {
        this.shoot = shootModel;
    }

    public final void setSmartMovieModel(SmartMovieModel smartMovieModel) {
        this.smartMovieModel = smartMovieModel;
    }

    public final void setSmartScanModel(SmartScanModel smartScanModel) {
        this.smartScanModel = smartScanModel;
    }

    public final void setSmartVideo(SmartVideoModel smartVideoModel) {
        this.smartVideo = smartVideoModel;
    }

    public final void setSocial(SocialData socialData) {
        this.social = socialData;
    }

    public final void setStory(StoryModel storyModel) {
        this.story = storyModel;
    }

    public final void setTech(TechModel techModel) {
        this.tech = techModel;
    }

    public final void setTextmode(TextModeModel textModeModel) {
        this.textmode = textModeModel;
    }

    public final void setTranscoding(TranscodingModel transcodingModel) {
        this.transcoding = transcodingModel;
    }

    public final void setUg(UgModel ugModel) {
        this.ug = ugModel;
    }

    public final void setUnModifyPublishParams(UnModifyPublishParams unModifyPublishParams) {
        this.unModifyPublishParams = unModifyPublishParams;
    }

    public final void setVideo(VideoModel videoModel) {
        this.video = videoModel;
    }

    public final void setImageTemplateData(List<ImageTemplateData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imageTemplateData = list;
    }

    public AwemeDraftModel(DuetModel duetModel, BeautyModel beautyModel, MusicModel musicModel, LiveModel liveModel, SmartVideoModel smartVideoModel, SecurityModel securityModel, TextModeModel textModeModel, PropModel propModel, ReportModel reportModel, FilterModel filterModel, CutSameModel cutSameModel, NearbyModel nearbyModel, CommerceModel commerceModel, ImportModel importModel, MVModel mVModel, ShootModel shootModel, VideoModel videoModel, DraftModel draftModel, PermissionModel permissionModel, ContextModel contextModel, GameModel gameModel, ShareModel shareModel, ChallengeModel challengeModel, TranscodingModel transcodingModel, PublishModel publishModel, CaptionModel captionModel, InteractionViewStickerModel interactionViewStickerModel, AudioModel audioModel, StoryModel storyModel, POIModel pOIModel, ReactionModel reactionModel, MicroApp microApp, RedPacketModel redPacketModel, UgModel ugModel, SocialData socialData, TechModel techModel, GlobalModel globalModel, QuickStoryModel quickStoryModel, APPModel aPPModel, SmartMovieModel smartMovieModel, SmartScanModel smartScanModel, DyLiteParams dyLiteParams, AdvanceEditorModel advanceEditorModel, List<ImageTemplateData> imageTemplateData, AudioAlgorithmModel audioAlgorithmModel, RecordModel recordModel, OriginTextModel originTextModel, ScanObjectModel scanObjectModel, DualCameraModel dualCameraModel, LivePhotoDraftModel livePhotoDraftModel, CommentPublishModel commentPublishModel, ShareToStoryModel shareToStoryModel, UnModifyPublishParams unModifyPublishParams, AIGCStickerModel aIGCStickerModel, NoteEditModel noteEditModel, NewMomentDraftModel newMomentDraftModel, RecordInspireModel recordInspireModel, DemonstrationContent demonstrationContent, ImageVideoTimeModel imageVideoTimeModel) {
        Intrinsics.checkNotNullParameter(imageTemplateData, "imageTemplateData");
        this.duet = duetModel;
        this.beauty = beautyModel;
        this.music = musicModel;
        this.live = liveModel;
        this.smartVideo = smartVideoModel;
        this.security = securityModel;
        this.textmode = textModeModel;
        this.prop = propModel;
        this.report = reportModel;
        this.filter = filterModel;
        this.cutsame = cutSameModel;
        this.nearby = nearbyModel;
        this.commerce = commerceModel;
        this.f78import = importModel;
        this.mv = mVModel;
        this.shoot = shootModel;
        this.video = videoModel;
        this.draft = draftModel;
        this.permission = permissionModel;
        this.context = contextModel;
        this.game = gameModel;
        this.share = shareModel;
        this.challenge = challengeModel;
        this.transcoding = transcodingModel;
        this.publish = publishModel;
        this.caption = captionModel;
        this.interactionViewSticker = interactionViewStickerModel;
        this.audio = audioModel;
        this.story = storyModel;
        this.poi = pOIModel;
        this.reactionModel = reactionModel;
        this.microApp = microApp;
        this.redPacket = redPacketModel;
        this.ug = ugModel;
        this.social = socialData;
        this.tech = techModel;
        this.global = globalModel;
        this.quickStory = quickStoryModel;
        this.f14176app = aPPModel;
        this.smartMovieModel = smartMovieModel;
        this.smartScanModel = smartScanModel;
        this.dyLiteParams = dyLiteParams;
        this.advanceEditorModel = advanceEditorModel;
        this.imageTemplateData = imageTemplateData;
        this.audioAlgorithm = audioAlgorithmModel;
        this.recordModel = recordModel;
        this.originTextModel = originTextModel;
        this.scanObjectModel = scanObjectModel;
        this.dualCameraModel = dualCameraModel;
        this.livePhotoDraftModel = livePhotoDraftModel;
        this.commentPublishModel = commentPublishModel;
        this.shareToStoryModel = shareToStoryModel;
        this.unModifyPublishParams = unModifyPublishParams;
        this.aigcStickerModel = aIGCStickerModel;
        this.noteEditModel = noteEditModel;
        this.newMomentDraftModel = newMomentDraftModel;
        this.recordInspireModel = recordInspireModel;
        this.demonstrationContent = demonstrationContent;
        this.imageVideoTimeModel = imageVideoTimeModel;
    }
}
