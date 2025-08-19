package com.ss.android.ugc.aweme.draft.model;

import X.C0TO9;
import X.C0TQ2;
import X.C0TXD;
import X.C410370FwG;
import X.C411720FyR;
import X.C425890GgC;
import X.C745360T5n;
import X.C748290TGu;
import X.C748930TJg;
import X.C750060TNp;
import X.C750150TNy;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.effect.EffectListModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AigcTemplateCoverImg;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.NoteEditModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.TextModeModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes11.dex */
public class AwemeDraft extends BriefAwemeDraft {

    @SerializedName("newVersion")
    public int LJII;

    @SerializedName("nleContentPath")
    public String LJIIIIZZ;
    public Serializable LJIIJ;

    @SerializedName("infini_project_draft_data")
    public InfiniProjectDraftData LJIIJJI;

    @SerializedName("isDamage")
    public boolean LJIILJJIL;
    public transient boolean LJIILL;
    public transient C0TXD LJIILLIIL;

    @SerializedName("isDiskManageMode")
    public boolean LJIJ;

    @SerializedName("recommend_resource")
    public C0TQ2 LJIJJLI;

    @SerializedName("musicModel")
    public AVMusic LJIL;

    @SerializedName("musicPath")
    @DraftTransMark
    public String LJJ;

    @SerializedName("videoVolume")
    public int LJJI;

    @SerializedName("musicVolume")
    public int LJJIFFI;

    @SerializedName("musicStart")
    public int LJJII;

    @SerializedName("effect")
    public int LJJIII;

    @SerializedName("mEffectListModel")
    public EffectListModel LJJIIJ;

    @SerializedName("specialPoints")
    public int LJJIIJZLJL;

    @SerializedName("mReversePath")
    public String LJJIIZ;

    @SerializedName("tts_vc_ref_model")
    public TTSAndVCRefIDsModel LJJIIZI;

    @SerializedName("aweme")
    public C750060TNp LJJIJ;

    @SerializedName("videoPath")
    public String LJJIJIIJI;

    @SerializedName("voicePath")
    public String LJJIJIIJIL;

    @SerializedName("filter")
    public int LJJIJIL;

    @SerializedName("origin")
    public int LJJIJL;

    @SerializedName("videoSpeed")
    public String LJJIJLIJ;

    @SerializedName("audioTrack")
    public UrlModel LJJIL;

    @SerializedName("fiterLabel")
    public String LJJIZ;

    @SerializedName("cameraPos")
    public int LJJJ;

    @SerializedName("useBeauty")
    public int LJJJI;

    @SerializedName("maxDuration")
    public long LJJJIL;

    @SerializedName("privateVideo")
    public int LJJJJ;

    @SerializedName("faceBeauty")
    public int LJJJJI;

    @SerializedName("videoSegmentsDesc")
    public String LJJJJIZL;

    @SerializedName("hardEncode")
    public int LJJJJJ;

    @SerializedName("stickerID")
    public String LJJJJJL;

    @SerializedName("customCoverStart")
    public float LJJJJL;

    @SerializedName("duetFrom")
    public String LJJJJLI;

    @SerializedName("syncPlatforms")
    public String LJJJJLL;
    public final int LJIIIZ = -1;

    @SerializedName("draftModel")
    @SaveLocal(dbColumn = "draft_model", uniqueName = "draftModel")
    public AwemeDraftModel LJIIL = new AwemeDraftModel();

    @SerializedName("extras")
    @DraftTransMark
    @SaveLocal(dbColumn = "draft_extras", uniqueName = "extras")
    public C750150TNy LJIILIIL = new C750150TNy();

    @SerializedName("type")
    public int LJIIZILJ = 0;

    @SerializedName("mBgType")
    public BgType LJIJI = BgType.all;

    @SerializedName("timePeriodDesc")
    public int LJIJJ = -1;

    @SerializedName("attachments_paths")
    public Map<String, String> LJJJJZ = new HashMap();

    /* loaded from: classes2.dex */
    public enum BgType {
        all,
        half,
        none
    }

    public final void LLLF() {
        this.LJIILJJIL = true;
    }

    public final Map<String, String> LJIILJJIL() {
        return this.LJJJJZ;
    }

    public final UrlModel LJIILLIIL() {
        return this.LJJIL;
    }

    public final BgType LJIJ() {
        return this.LJIJI;
    }

    public final int LJIJI() {
        return this.LJJJ;
    }

    public final float LJJIIJZLJL() {
        return this.LJJJJL;
    }

    public final AwemeDraftModel LJJIJ() {
        return this.LJIIL;
    }

    public final String LJJIL() {
        return this.LJJJJLI;
    }

    public final int LJJJ() {
        return this.LJJIII;
    }

    public final EffectListModel LJJJI() {
        return this.LJJIIJ;
    }

    public final C750150TNy LJJJJI() {
        return this.LJIILIIL;
    }

    public final int LJJJJJ() {
        return this.LJJJJI;
    }

    public final int LJJJJLL() {
        return this.LJJIJIL;
    }

    public final String LJJJJZI() {
        return this.LJJIZ;
    }

    public final int LJJJZ() {
        return this.LJJJJJ;
    }

    public final InfiniProjectDraftData LJJLIIIIJ() {
        return this.LJIIJJI;
    }

    public final AVMusic LJJZ() {
        return this.LJIL;
    }

    public final String LJJZZI() {
        return this.LJJ;
    }

    public final int LJJZZIII() {
        return this.LJJII;
    }

    public final int LJL() {
        return this.LJJIFFI;
    }

    public final int LJLIIL() {
        return this.LJII;
    }

    public final String LJLIL() {
        return this.LJIIIIZZ;
    }

    public final String LJLLJ() {
        return this.LJJIIZ;
    }

    public final int LLF() {
        return this.LJJIIJZLJL;
    }

    public final String LLFII() {
        return this.LJJJJJL;
    }

    public final String LLIFFJFJJ() {
        return this.LJJJJLL;
    }

    public final TTSAndVCRefIDsModel LLII() {
        return this.LJJIIZI;
    }

    public final int LLIIIJ() {
        return this.LJIJJ;
    }

    public final int LLIIIZ() {
        return this.LJIIZILJ;
    }

    public final int LLIIJI() {
        return this.LJJJI;
    }

    public final String LLIL() {
        return this.LJJIJIIJI;
    }

    public final String LLILL() {
        return this.LJJIJLIJ;
    }

    public final int LLILLIZIL() {
        return this.LJJI;
    }

    public final String LLILLJJLI() {
        return this.LJJIJIIJIL;
    }

    public final boolean LLILZLL() {
        return this.LJIILJJIL;
    }

    public final boolean LLIZLLLIL() {
        return this.LJIJ;
    }

    public final CanvasVideoData LJIJJ() {
        return this.LJIILIIL.LJIILIIL();
    }

    public final CommentVideoModel LJIL() {
        return this.LJIILIIL.LJIJ();
    }

    public final DefaultSelectStickerPoi LJJIIZ() {
        return this.LJIILIIL.LJJIJLIJ;
    }

    public final int LJJIIZI() {
        return this.LJIILIIL.LJJIJIIJIL();
    }

    public final int LJJIJIIJIL() {
        return this.LJIILIIL.LLIIIL();
    }

    public final EditPageSlideEffectMobModel LJJIZ() {
        return this.LJIILIIL.LJJJJJ();
    }

    public final ArrayList<Effect> LJJJIL() {
        return this.LJIILIIL.LJJJJJL();
    }

    public final GrootModelResultStruct<GrootDetailInfoStruct> LJJJLL() {
        return this.LJIILIIL.LJJLIIIJL();
    }

    public final ArrayList<ImportVideoInfo> LJJLI() {
        return this.LJIILIIL.LJJLJ();
    }

    public final KtvRecordParam LJJLIIIJLJLI() {
        return this.LJIILIIL.LJJZ();
    }

    public final String LJJLIIJ() {
        return this.LJIILIIL.LJLI();
    }

    public final MultiEditVideoStatusRecordData LJJLJLI() {
        return this.LJIILIIL.LJLJI();
    }

    public final String LJLILLLLZI() {
        return this.LJIILIIL.LJLLI();
    }

    public final NoteEditModel LJLJI() {
        return this.LJIIL.getNoteEditModel();
    }

    public final int LJLJLLL() {
        return this.LJIILIIL.LLI();
    }

    public final QuestionInfoModel LJLL() {
        return this.LJIILIIL.LLIFFJFJJ();
    }

    public final Effect LJLLL() {
        return this.LJIILIIL.LLIIJI();
    }

    public final String LJLLLL() {
        return this.LJIILIIL.LLIIJLIL();
    }

    public final SlideGenericTemplateModel LJZ() {
        return this.LJIILIIL.LLIL();
    }

    public final SlideImageTemplateModel LJZI() {
        return this.LJIILIIL.LLILII();
    }

    public final int LLIIJLIL() {
        return this.LJIILIIL.LLJJL();
    }

    public final int LLIIL() {
        return this.LJIILIIL.LLJJLIIIJLLLLLLLZ();
    }

    public final boolean LJIIL() {
        return C748290TGu.LIZLLL(this.LJIIL.getLive());
    }

    public final C750060TNp LJIIZILJ() {
        if (this.LJJIJ == null) {
            this.LJJIJ = new C750060TNp();
        }
        return this.LJJIJ;
    }

    public final C0TO9 LJJIJL() {
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy != null) {
            return c750150TNy.LJJIJL();
        }
        return null;
    }

    public final InfoStickerModel LJJLIIIJ() {
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy != null) {
            return c750150TNy.LJJLL();
        }
        return null;
    }

    public final boolean LJJLIIIJJI() {
        if (this.LJIIL.getOriginTextModel() != null) {
            return true;
        }
        return false;
    }

    public final String LJJLJ() {
        if (LJJLJLI() == null) {
            return null;
        }
        return LJJLJLI().coverImagePath;
    }

    public final int LJJLL() {
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy == null) {
            return 0;
        }
        return c750150TNy.LJJJJZ;
    }

    public final String LJLJJI() {
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy != null) {
            return c750150TNy.LJLLILLLL();
        }
        return null;
    }

    public final int LLIIIILZ() {
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy == null) {
            return 0;
        }
        return c750150TNy.LLJJIJI().intValue();
    }

    public final boolean LLILLL() {
        RedPacketInfo redPacketInfoLJLLILLLL = LJLLILLLL();
        if (redPacketInfoLJLLILLLL != null && redPacketInfoLJLLILLLL.isCouponRp()) {
            return true;
        }
        return false;
    }

    public final boolean LLJJI() {
        if (this.LJIIL.getLive() != null) {
            return true;
        }
        return false;
    }

    public final boolean LLJJJJ() {
        if (LJLLILLLL() != null) {
            return true;
        }
        return false;
    }

    public final boolean LLJL() {
        int i = this.LJIIZILJ;
        if (i == 0 || i == 1 || i == 4 || i == 6) {
            return true;
        }
        return false;
    }

    public final UrlModel LJIILL() {
        if (this.LJIIL.getAudio() != null) {
            return this.LJIIL.getAudio().getAudioTrack();
        }
        return this.LJJIL;
    }

    public final List<AVChallenge> LJIJJLI() {
        if (this.LJIIL.getChallenge() != null) {
            return this.LJIIL.getChallenge().getChallengeList();
        }
        return LJIIZILJ().LIZJ;
    }

    public final String LJJ() {
        if (this.LJIIL.getReport() != null) {
            return this.LJIIL.getReport().getContentSource();
        }
        return this.LJIILIIL.LJIL();
    }

    public final String LJJI() {
        if (this.LJIIL.getReport() != null) {
            return this.LJIIL.getReport().getContentType();
        }
        return this.LJIILIIL.LJJ();
    }

    public final ContextModel LJJIFFI() {
        if (this.LJIIL.getContext() == null) {
            this.LJIIL.setContext(new ContextModel());
        }
        return this.LJIIL.getContext();
    }

    public final CoverPublishModel LJJII() {
        if (this.LJIIL.getPublish() != null) {
            return this.LJIIL.getPublish().getCoverPublishModel();
        }
        return this.LJIILIIL.LJJIFFI();
    }

    public final float LJJIIJ() {
        if (this.LJIIL.getPublish() != null) {
            return this.LJIIL.getPublish().getCoverTsp();
        }
        return this.LJJJJL;
    }

    public final String LJJIJIIJI() {
        if (TextUtils.isEmpty(LIZIZ())) {
            LJIIIIZZ(LJJIII());
        }
        return LIZIZ();
    }

    public final String LJJIJLIJ() {
        if (this.LJIIL.getDuet() != null) {
            return this.LJIIL.getDuet().getDuetItemId();
        }
        return this.LJJJJLI;
    }

    public final ExtractFramesModel LJJJJ() {
        if (this.LJIIL.getSecurity() != null) {
            return this.LJIIL.getSecurity().getExtractFramesModel();
        }
        return this.LJIILIIL.LJJJJZ();
    }

    public final int LJJJJIZL() {
        if (this.LJIIL.getBeauty() != null) {
            return this.LJIIL.getBeauty().getFaceBeauty();
        }
        return this.LJJJJI;
    }

    public final int LJJJJJL() {
        if (this.LJIIL.getFilter() != null) {
            return this.LJIIL.getFilter().getFilter();
        }
        return this.LJJIJIL;
    }

    public final String LJJJJL() {
        if (this.LJIIL.getShoot() != null) {
            this.LJIIL.getShoot().getCurFilterIds();
        }
        return this.LJIILIIL.LJJJLIIL();
    }

    public final float LJJJJLI() {
        double dLJJJLL = this.LJIILIIL.LJJJLL();
        if (!Double.isNaN(dLJJJLL) && !Double.isInfinite(dLJJJLL)) {
            return this.LJIILIIL.LJJJLL();
        }
        return -1.0f;
    }

    public final String LJJJJZ() {
        if (this.LJIIL.getFilter() != null) {
            return this.LJIIL.getFilter().getFilterLocalPath();
        }
        return this.LJIILIIL.LJJJLZIJ();
    }

    public final int LJJJLIIL() {
        if (this.LJIIL.getImport() != null) {
            return this.LJIIL.getImport().getFrom();
        }
        return this.LJIILIIL.LJJL();
    }

    public final int LJJJLZIJ() {
        if (this.LJIIL.getVideo() != null) {
            return this.LJIIL.getVideo().getHardEncode();
        }
        return this.LJJJJJ;
    }

    public final ImageAlbumData LJJL() {
        if (this.LJIIL.getImport() != null) {
            return this.LJIIL.getImport().getImageData();
        }
        return this.LJIILIIL.LJJLIIJ();
    }

    public final boolean LJJLIIIJILLIZJL() {
        if (this.LJIIL.getVideo() != null) {
            return this.LJIIL.getVideo().isNewComerVideo();
        }
        return this.LJIILIIL.LLLIIL();
    }

    public final boolean LJJLIIIJJIZ() {
        if (this.LJIIL.getContext() != null) {
            return this.LJIIL.getContext().isPhotoMvMode();
        }
        return this.LJIILIIL.LLLIILIL();
    }

    public final LiveModel LJJLIIIJLLLLLLLZ() {
        if (this.LJIIL.getLive() != null) {
            return this.LJIIL.getLive();
        }
        return DataTransferHelperKt.LIZIZ(this.LJIILIIL.LJL());
    }

    public final long LJJLIL() {
        if (this.LJIIL.getContext() != null) {
            return (long) this.LJIIL.getContext().getMaxDuration();
        }
        return this.LJJJIL;
    }

    public final MvCreateVideoData LJLI() {
        if (this.LJIIL.getMv() != null) {
            return this.LJIIL.getMv().getMvCreateVideoData();
        }
        return this.LJIILIIL.LJLJLLL();
    }

    public final String LJLIIIL() {
        if (this.LJIIL.getSmartMovieModel() != null) {
            return this.LJIIL.getSmartMovieModel().getNleDraftPath();
        }
        return "";
    }

    public final int LJLJJL() {
        if (this.LJIIL.getContext() != null) {
            return this.LJIIL.getContext().getOriginal();
        }
        return this.LJJIJL;
    }

    public final String LJLJJLL() {
        if (this.LJIIL.getPoi() != null) {
            return this.LJIIL.getPoi().getPoiId();
        }
        return this.LJIILIIL.LLF();
    }

    public final PublishModel LJLJLJ() {
        if (this.LJIIL.getPublish() == null) {
            this.LJIIL.setPublish(new PublishModel());
        }
        return this.LJIIL.getPublish();
    }

    public final int LJLLI() {
        if (this.LJIIL.getContext() != null) {
            return this.LJIIL.getContext().getRecordMode();
        }
        return this.LJIILIIL.LLIIIILZ();
    }

    public final RedPacketInfo LJLLILLLL() {
        if (this.LJIIL.getRedPacket() != null) {
            return this.LJIIL.getRedPacket().getRedPacketInfo();
        }
        return this.LJIILIIL.LLIIIJ();
    }

    public final int LJLLLLLL() {
        if (this.LJIIL.getContext() != null) {
            return this.LJIIL.getContext().getShootMode();
        }
        return this.LJIILIIL.LLIILZL();
    }

    public final String LJLZ() {
        if (this.LJIIL.getReport() != null) {
            return this.LJIIL.getReport().getShootWay();
        }
        return this.LJIILIIL.LLIIZ();
    }

    public final List<MediaModel> LJZL() {
        if (this.LJIIL.getSmartMovieModel() != null) {
            return this.LJIIL.getSmartMovieModel().getSmSelectedMedia();
        }
        return new ArrayList();
    }

    public final String LL() {
        if (C410370FwG.LIZ(LJZL())) {
            return null;
        }
        return LJZL().get(0).getFileLocalUriPath();
    }

    public final StaticImageVideoContext LLFF() {
        if (this.LJIIL.getImport() != null) {
            return this.LJIIL.getImport().getStaticImageVideoContext();
        }
        return this.LJIILIIL.LLILZ();
    }

    public final String LLFFF() {
        if (this.LJIIL.getShoot() != null) {
            String stickerId = this.LJIIL.getShoot().getStickerId();
            if (!TextUtils.isEmpty(stickerId)) {
                return stickerId;
            }
        }
        return this.LJJJJJL;
    }

    public final String LLFZ() {
        if (this.LJIIL.getSmartVideo() != null) {
            return this.LJIIL.getSmartVideo().getSvSelectedTemplate();
        }
        return this.LJIILIIL.LLJILJILJ();
    }

    public final String LLI() {
        if (this.LJIIL.getShare() != null) {
            return this.LJIIL.getShare().getSyncPlatForms();
        }
        return this.LJJJJLL;
    }

    public final List<TextExtraStruct> LLIIII() {
        if (this.LJIIL.getPublish() != null) {
            return this.LJIIL.getPublish().getTextExtra();
        }
        return null;
    }

    public final String LLIIIL() {
        if (this.LJIIL.getPublish() != null) {
            return this.LJIIL.getPublish().getText();
        }
        return LJIIZILJ().LIZJ();
    }

    public final VideoImageMixFastImportData LLIILZL() {
        if (this.LJIIL.getImport() != null) {
            return this.LJIIL.getImport().getVideoImageMixFastImportData();
        }
        return this.LJIILIIL.LLJLILLLLZIIL();
    }

    public final String LLILIL() {
        if (this.LJIIL.getShoot() != null) {
            return this.LJIIL.getShoot().getVideoSpeed();
        }
        return this.LJJIJLIJ;
    }

    public final boolean LLILZIL() {
        if (!LLILZ() && LJJIJIL() != 1024) {
            return false;
        }
        return true;
    }

    public final boolean LLIZ() {
        if (this.LJIIL.getMusic() == null) {
            return false;
        }
        return Boolean.TRUE.equals(this.LJIIL.getMusic().getDisableMusicModule());
    }

    public final boolean LLJI() {
        if (this.LJIIL.getDuet() != null && this.LJIIL.getDuet().isDuetSing()) {
            return true;
        }
        return false;
    }

    public final boolean LLJIJIL() {
        if (this.LJIIL.getDuet() != null && this.LJIIL.getDuet().isDuetUpload()) {
            return true;
        }
        return false;
    }

    public final boolean LLJILJIL() {
        if (this.LJIIL.getVideo() != null) {
            return this.LJIIL.getVideo().isFastImportVideo();
        }
        return this.LJIILIIL.LLLFZ();
    }

    public final boolean LLJJ() {
        if (LJJIJIL() == 1032 && LJLI() != null) {
            return true;
        }
        return false;
    }

    public final boolean LLJJIII() {
        AVMusic aVMusic = this.LJIL;
        if (aVMusic != null && aVMusic.getMusicType() == MusicModel.MusicType.LOCAL.ordinal()) {
            return true;
        }
        return false;
    }

    public final boolean LLJJIJIL() {
        AVMusic aVMusic = this.LJIL;
        if (aVMusic != null && !TextUtils.isEmpty(aVMusic.getName())) {
            return true;
        }
        return false;
    }

    public final Boolean LLJJJJJIL() {
        if (this.LJIIL.getSmartMovieModel() != null) {
            return this.LJIIL.getSmartMovieModel().isSmartMovieMode();
        }
        return Boolean.FALSE;
    }

    public final boolean LLJJJJLIIL() {
        if (this.LJIIL.getSmartScanModel() == null) {
            return false;
        }
        return this.LJIIL.getSmartScanModel().isSmartScan();
    }

    public final boolean LLJJLIIIJLLLLLLLZ() {
        if (this.LJIIL.getImport() != null) {
            return this.LJIIL.getImport().isStickPointMode();
        }
        return this.LJIILIIL.LLLIZZ();
    }

    public final String LJJIII() {
        if (this.LJIIL.getContext() != null) {
            String creationId = this.LJIIL.getContext().getCreationId();
            if (TextUtils.isEmpty(creationId)) {
                String string = UUID.randomUUID().toString();
                this.LJIILIIL.LLLLIIL(string);
                return string;
            }
            return creationId;
        }
        String strLJJII = this.LJIILIIL.LJJII();
        if (TextUtils.isEmpty(strLJJII)) {
            String string2 = UUID.randomUUID().toString();
            this.LJIILIIL.LLLLIIL(string2);
            return string2;
        }
        return strLJJII;
    }

    public final int LJJIJIL() {
        int draftType;
        C425890GgC c425890GgCLIZ = LIZ();
        if (c425890GgCLIZ != null && c425890GgCLIZ.LIZJ() != null) {
            return c425890GgCLIZ.LIZJ().intValue();
        }
        if (this.LJIIL.getContext() != null && (draftType = this.LJIIL.getContext().getDraftType()) != -1) {
            return draftType;
        }
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy == null) {
            return -1;
        }
        return c750150TNy.LJJIJIL();
    }

    public final boolean LJJLIIIJL() {
        if (this.LJIIL.getTextmode() == null) {
            this.LJIIL.setTextmode(new TextModeModel());
        }
        TextModeModel textmode = this.LJIIL.getTextmode();
        if (textmode == null) {
            return false;
        }
        return textmode.isTextMode();
    }

    public final int LJLJL() {
        if (this.LJIIL.getPermission() != null) {
            return C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.DRAFT_GETTER, LJJIII()), this.LJIIL.getPermission());
        }
        return this.LJJJJ;
    }

    public final int LLD() {
        if (this.LJIIL.getSocial() != null) {
            return this.LJIIL.getSocial().getExtraSocialExpressType();
        }
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy == null) {
            return 0;
        }
        return c750150TNy.LLILLJJLI().intValue();
    }

    public final String LLILII() {
        if (this.LJIIL.getShoot() != null && !TextUtils.isEmpty(this.LJIIL.getShoot().getVideoSegmentsdesc())) {
            return this.LJIIL.getShoot().getVideoSegmentsdesc();
        }
        return this.LJJJJIZL;
    }

    public final boolean LLJ() {
        if (this.LJIIL.getDuet() != null) {
            return !TextUtils.isEmpty(this.LJIIL.getDuet().getDuetItemId());
        }
        return !TextUtils.isEmpty(LJJIJLIJ());
    }

    public final boolean LLJILJILJ() {
        ImageAlbumData imageAlbumDataLJJL = LJJL();
        if (this.LJIIL.getImport() != null) {
            if (imageAlbumDataLJJL == null || imageAlbumDataLJJL.getImageAlbumItems().size() < 1) {
                return false;
            }
            return true;
        }
        if (this.LJIILIIL.LJJLIIJ() == null || this.LJIILIIL.LJJLIIJ().getImageAlbumItems().size() < 1) {
            return false;
        }
        return true;
    }

    public final boolean LLJJIJI() {
        if (this.LJIIL.getImport() != null) {
            if (this.LJIIL.getImport().getPhotoCount() > 0 && this.LJIIL.getImport().getVideoCount() > 0) {
                return true;
            }
            return false;
        }
        if (this.LJIILIIL.LJZI() > 0 && this.LJIILIIL.LLJL() > 0) {
            return true;
        }
        return false;
    }

    public final boolean LLJJIJIIJIL() {
        if (LJLLLLLL() != 13 && LJJLJLI() != null && LJJLJLI().curMultiEditVideoRecordData != null && LJJLJLI().isSupportMultiEdit) {
            return true;
        }
        return false;
    }

    public final boolean LLJJJ() {
        if (LJJIJIL() != -1 && LJJIJIL() != 1) {
            if (LJJIJIL() != 17 && LJJIJIL() != 10 && LJJIJIL() != 1025 && !LLJJ()) {
                return false;
            }
            return true;
        }
        EnsureManager.ensureNotReachHere("draft type is known!!");
        if (LJLI() == null) {
            return false;
        }
        return true;
    }

    public final boolean LLJJJIL() {
        if (LJIJJ() != null && LJIJJ().getExtra() != null && LJIJJ().getExtra().getFromRecordType() == 3) {
            return true;
        }
        return false;
    }

    public final boolean LLJJL() {
        if (this.LJIIL.getImport() != null) {
            if (this.LJIIL.getImport().getStaticImageVideoContext() != null) {
                return true;
            }
            return false;
        }
        if (this.LJIILIIL.LLILZ() != null) {
            return true;
        }
        return false;
    }

    public final boolean LLILZ() {
        boolean z;
        boolean z2;
        int iLJJIJIL = LJJIJIL();
        if (this.LJIIL.getSmartVideo() != null && !TextUtils.isEmpty(this.LJIIL.getSmartVideo().getSvSelectedTemplate()) && !this.LJIIL.getSmartVideo().getSvSelectedMedia().isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJIIL.getCutsame() != null && !TextUtils.isEmpty(this.LJIIL.getCutsame().getCutSameId())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (iLJJIJIL == 1028 || iLJJIJIL == 1030 || iLJJIJIL == 1029 || z2 || z) {
            return true;
        }
        return false;
    }

    public final boolean LLJILLL() {
        if (LJJIJIL() != 1038 && LJJIJIL() != 1050 && LJJIJIL() != 1054 && LJJIJIL() != 1051 && LJJIJIL() != 1052 && LJJIJIL() != 1055 && LJJIJIL() != 1053 && LJJIJIL() != 1056 && LJJIJIL() != 1057 && LJJIJIL() != 1058 && LJJIJIL() != 1061 && LJJIJIL() != 1059) {
            return false;
        }
        return true;
    }

    public final int LJIILIIL() {
        if (this.LJIILIIL.LJL() != null && this.LJIILIIL.LJL().getType() != null) {
            String type = this.LJIILIIL.LJL().getType();
            type.getClass();
            if (!type.equals(EnterInfiniBlockUtil.LIVE_BACK_RECORD)) {
                if (!type.equals(EnterInfiniBlockUtil.LIVE_HIGHLIGHT)) {
                    return 14;
                }
                return 13;
            }
            return 20;
        }
        if (this.LJIILIIL.LLILZ() != null) {
            return 21;
        }
        if (LJIJJ() != null) {
            return 1027;
        }
        if (LLJJJJJIL().booleanValue()) {
            return 1035;
        }
        if (LJIJJ() != null) {
            return 17;
        }
        if (this.LJIILIIL.LLLJ()) {
            return 1025;
        }
        if (!this.LJIILIIL.LLL() && this.LJIILIIL.LJLJLLL() == null) {
            if (this.LJIILIIL.LJJIIJ() != null) {
                return 1024;
            }
            if (LLJ()) {
                return 1022;
            }
            if (LJLJJL() != 0 && LJJJLIIL() == 3) {
                if (this.LJIILIIL.LLIIIILZ() == 1) {
                    return 7;
                }
                int iLLJZ = this.LJIILIIL.LLJZ();
                if (iLLJZ == 5) {
                    return 5;
                }
                if (iLLJZ == 7) {
                    return 8;
                }
                if (iLLJZ != 8) {
                    return 0;
                }
                return 9;
            }
            return 1026;
        }
        return 10;
    }

    public final String LLIILII() {
        boolean z;
        String editCoverPath;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        NleCoverEditDraftModel nleCoverEditDraftModel2;
        String editCoverPath2;
        if (this.LJIIL.getPublish() != null) {
            AwemeDraftModel awemeDraftModel = this.LJIIL;
            Intrinsics.checkNotNullParameter(awemeDraftModel, "<this>");
            PublishModel publish = awemeDraftModel.getPublish();
            if (publish != null && (nleCoverEditDraftModel2 = publish.getNleCoverEditDraftModel()) != null && (editCoverPath2 = nleCoverEditDraftModel2.getEditCoverPath()) != null && editCoverPath2.length() != 0) {
                z = true;
            } else {
                z = false;
            }
            String aigcResultImg = null;
            if (z) {
                PublishModel publish2 = awemeDraftModel.getPublish();
                if (publish2 != null && (nleCoverEditDraftModel = publish2.getNleCoverEditDraftModel()) != null) {
                    editCoverPath = nleCoverEditDraftModel.getEditCoverPath();
                } else {
                    editCoverPath = null;
                }
                if (FileUtils.LIZJ(editCoverPath)) {
                    return this.LJIIL.getPublish().getNleCoverEditDraftModel().getEditCoverPath();
                }
            }
            AwemeDraftModel awemeDraftModel2 = this.LJIIL;
            if (awemeDraftModel2 != null && awemeDraftModel2.getPublish() != null && this.LJIIL.getPublish().getCoverImgModel() != null) {
                CoverImgModel coverImgModel = this.LJIIL.getPublish().getCoverImgModel();
                Intrinsics.checkNotNullParameter(coverImgModel, "<this>");
                AigcTemplateCoverImg aigcTemplateCoverImg = coverImgModel.getAigcTemplateCoverImg();
                if (aigcTemplateCoverImg != null) {
                    aigcResultImg = aigcTemplateCoverImg.getAigcResultImg();
                }
                if (!TextUtils.isEmpty(aigcResultImg)) {
                    return aigcResultImg;
                }
            }
            return this.LJIIL.getPublish().getCoverImagePath();
        }
        return this.LJIILIIL.LLJLIL();
    }

    public final ArrayList<TimeSpeedModelExtension> LLIIZ() {
        if (this.LJIILIIL.LJLJI() != null) {
            if (Lists.notEmpty(this.LJIILIIL.LJLJI().editCutSegments)) {
                return this.LJIILIIL.LJLJI().editCutSegments;
            }
            return this.LJIILIIL.LJLJI().originalSegments;
        }
        String txt = LLILII();
        if (!TextUtils.isEmpty(txt)) {
            Intrinsics.checkNotNullParameter(txt, "txt");
            try {
                return C411720FyR.LIZ(txt);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dr.mo.sho40", "str7tispe1mod4", "java/lang/Exception", ProfileManager.VERSION);
                ArrayList<TimeSpeedModelExtension> arrayList = new ArrayList<>();
                if (!TextUtils.isEmpty(txt)) {
                    String[] strArr = (String[]) new Regex("\\$").split(txt, 0).toArray(new String[0]);
                    if (strArr.length > 0) {
                        for (String str : strArr) {
                            String[] strArr2 = (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(str, 0).toArray(new String[0]);
                            if (strArr2.length == 2) {
                                try {
                                    arrayList.add(new TimeSpeedModelExtension(Integer.parseInt(strArr2[0]), Float.parseFloat(strArr2[1]), null, null, null));
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dr.mo.sho40", "str7tispe1mod4ol", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            if (strArr2.length == 3) {
                                try {
                                    arrayList.add(new TimeSpeedModelExtension(Integer.parseInt(strArr2[0]), Float.parseFloat(strArr2[1]), strArr2[2], null, null));
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.dr.mo.sho40", "str7tispe1mod4ol", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeDraft{, aweme=");
        sb.append(LJIIZILJ());
        sb.append(", musicModel=");
        sb.append(this.LJIL);
        sb.append(", videoPath='");
        sb.append(this.LJJIJIIJI);
        sb.append('\'');
        sb.append(", musicPath='");
        sb.append(this.LJJ);
        sb.append('\'');
        sb.append(", voicePath='");
        sb.append(this.LJJIJIIJIL);
        sb.append('\'');
        sb.append(", videoVolume=");
        sb.append(this.LJJI);
        sb.append(", musicVolume=");
        sb.append(this.LJJIFFI);
        sb.append(", filter=");
        sb.append(LJJJJJL());
        sb.append(", musicStart=");
        sb.append(this.LJJII);
        sb.append(", effect=");
        sb.append(this.LJJIII);
        sb.append(", origin=");
        sb.append(LJLJJL());
        sb.append(", videoSpeed='");
        sb.append(LLILIL());
        sb.append('\'');
        sb.append(", audioTrack=");
        sb.append(LJIILL());
        sb.append(", fiterLabel='");
        sb.append(this.LJJIZ);
        sb.append('\'');
        sb.append(", cameraPos=");
        sb.append(this.LJJJ);
        sb.append(", useBeauty=");
        sb.append(this.LJJJI);
        sb.append(", type=");
        sb.append(this.LJIIZILJ);
        sb.append(", privateVideo=");
        sb.append(LJLJL());
        sb.append(", maxDuration=");
        sb.append(LJJLIL());
        sb.append(", faceBeauty=");
        sb.append(LJJJJIZL());
        sb.append(", userId='");
        sb.append(LJ());
        sb.append('\'');
        sb.append(", time=");
        sb.append(LIZLLL());
        sb.append(", videoSegmentsDesc='");
        sb.append(LLILII());
        sb.append('\'');
        sb.append(", hardEncode=");
        sb.append(LJJJLZIJ());
        sb.append(", specialPoints=");
        sb.append(this.LJJIIJZLJL);
        sb.append(", stickerID='");
        sb.append(LLFFF());
        sb.append('\'');
        sb.append(", newVersion=");
        sb.append(this.LJII);
        sb.append(", customCoverStart=");
        sb.append(LJJIIJ());
        sb.append(", duetFrom='");
        sb.append(LJJIJLIJ());
        sb.append('\'');
        sb.append(", syncPlatforms='");
        sb.append(LLI());
        sb.append('\'');
        sb.append(", from='");
        sb.append(LJJJLIIL());
        sb.append('\'');
        sb.append(", extras=");
        sb.append(this.LJIILIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LLJLIL(Map<String, String> map) {
        this.LJJJJZ = map;
    }

    public final void LLJLILLLLZIIL(UrlModel urlModel) {
        this.LJJIL = urlModel;
    }

    public final void LLJLL(C750060TNp c750060TNp) {
        this.LJJIJ = c750060TNp;
    }

    public final void LLJLLIL(BgType bgType) {
        this.LJIJI = bgType;
    }

    public final void LLJLLL(int i) {
        this.LJJJ = i;
    }

    public final void LLLFFI(boolean z) {
        this.LJIJ = z;
    }

    public final void LLLI(AwemeDraftModel awemeDraftModel) {
        this.LJIIL = awemeDraftModel;
    }

    public final void LLLIIIIL(String str) {
        this.LJJJJLI = str;
    }

    public final void LLLIIIL(int i) {
        this.LJJIII = i;
    }

    public final void LLLIIL(EffectListModel effectListModel) {
        this.LJJIIJ = effectListModel;
    }

    public final void LLLILZ(int i) {
        this.LJJJJI = i;
    }

    public final void LLLILZJ(int i) {
        this.LJJIJIL = i;
    }

    public final void LLLIZZ(String str) {
        this.LJJIZ = str;
    }

    public final void LLLJL(int i) {
        this.LJJJJJ = i;
    }

    public final void LLLLII(InfiniProjectData infiniProjectData) {
        this.LJIIJJI = infiniProjectData;
    }

    public final void LLLLIL(long j) {
        this.LJJJIL = j;
    }

    public final void LLLLJI(AVMusic aVMusic) {
        this.LJIL = aVMusic;
    }

    public final void LLLLL(String str) {
        this.LJJ = str;
    }

    public final void LLLLLIL(int i) {
        this.LJJII = i;
    }

    public final void LLLLLILLIL(int i) {
        this.LJJIFFI = i;
    }

    public final void LLLLLJIL(int i) {
        this.LJII = i;
    }

    public final void LLLLLJLJLL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LLLLLLL(int i) {
        this.LJJIJL = i;
    }

    public final void LLLLLLLZIL(int i) {
        this.LJJJJ = i;
    }

    public final void LLLLLZ(int i) {
        this.LJJIJIL = i;
    }

    public final void LLLLLZL(String str) {
        this.LJJIIZ = str;
    }

    public final void LLLLZLL(int i) {
        this.LJJIIJZLJL = i;
    }

    public final void LLLLZLLLI(String str) {
        this.LJJJJLL = str;
    }

    public final void LLLZ(TTSAndVCRefIDsModel tTSAndVCRefIDsModel) {
        this.LJJIIZI = tTSAndVCRefIDsModel;
    }

    public final void LLLZIIL(int i) {
        this.LJIJJ = i;
    }

    public final void LLLZIL(int i) {
        this.LJIIZILJ = i;
    }

    public final void LLLZL(int i) {
        this.LJJJI = i;
    }

    public final void LLZ(String str) {
        this.LJJIJLIJ = str;
    }

    public final void LLZIL(int i) {
        this.LJJI = i;
    }

    public final void LLZILL(String str) {
        this.LJJIJIIJIL = str;
    }

    public final void LLJZ(CanvasVideoData canvasVideoData) {
        this.LJIILIIL.LLLLII(canvasVideoData);
    }

    public final void LLJZIJLIL(CommentVideoModel commentVideoModel) {
        this.LJIILIIL.LLLLIIIILLL(commentVideoModel);
    }

    public final void LLLFF(DefaultSelectStickerPoi defaultSelectStickerPoi) {
        this.LJIILIIL.LJJIJLIJ = defaultSelectStickerPoi;
    }

    public final void LLLII(int i) {
        this.LJIILIIL.LLLZLL(i);
    }

    public final void LLLIIII(C0TO9 c0to9) {
        this.LJIILIIL.LLLLIILLL(c0to9);
    }

    public final void LLLIILIL(ArrayList<Effect> arrayList) {
        this.LJIILIIL.LLLLLJIL(arrayList);
    }

    public final void LLLJIL(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct) {
        this.LJIILIIL.LLLLLLLLLL(grootModelResultStruct);
    }

    public final void LLLL(ArrayList<ImportVideoInfo> arrayList) {
        this.LJIILIIL.LLLLLLZ(arrayList);
    }

    public final void LLLLIIIILLL(InfoStickerModel infoStickerModel) {
        this.LJIILIIL.LLLLLZ(infoStickerModel);
    }

    public final void LLLLIIL(KtvRecordParam ktvRecordParam) {
        this.LJIILIIL.LLLLLZIL(ktvRecordParam);
    }

    public final void LLLLIILL(LiveModel liveModel) {
        this.LJIIL.setLive(liveModel);
    }

    public final void LLLLIILLL(String str) {
        this.LJIILIIL.LLLLLZL(str);
    }

    public final void LLLLILI(MultiEditVideoStatusRecordData multiEditVideoStatusRecordData) {
        this.LJIILIIL.LLLLZ(multiEditVideoStatusRecordData);
    }

    public final void LLLLJ(int i) {
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy != null) {
            c750150TNy.LJJJJZ = i;
        }
    }

    public final void LLLLLL(String str) {
        this.LJIILIIL.LLLLZIL(str);
    }

    public final void LLLLLLIL(NoteEditModel noteEditModel) {
        this.LJIIL.setNoteEditModel(noteEditModel);
    }

    public final void LLLLLLJ(String str) {
        this.LJIILIIL.LLLLZLL(str);
    }

    public final void LLLLLLLLL(EditPreviewInfo editPreviewInfo) {
        this.LJIILIIL.LLLLZLLLI(editPreviewInfo);
    }

    public final void LLLLLLLLLL(List<EditVideoSegment> list) {
        this.LJIILIIL.LLLZ(list);
    }

    public final void LLLLLLZ(int i) {
        this.LJIILIIL.LLLZI(i);
    }

    public final void LLLLLLZZ(QuestionInfoModel questionInfoModel) {
        this.LJIILIIL.LLLZIIL(questionInfoModel);
    }

    public final void LLLLZI(Effect effect) {
        this.LJIILIIL.LLLZLZ(effect);
    }

    public final void LLLLZIL(String str) {
        this.LJIILIIL.LLLZZ(str);
    }

    public final void LLLZLL(int i) {
        this.LJIILIIL.LLZLL(i);
    }

    public final void LLLZLZ(int i) {
        this.LJIILIIL.LLZLLIL(i);
    }

    public final void LLL(String str) {
        ContextModel contextModelLJJIFFI = LJJIFFI();
        if (contextModelLJJIFFI != null) {
            contextModelLJJIFFI.setCreationId(str);
        }
        this.LJIILIIL.LLLLIIL(str);
    }

    public final void LLLZI(int i) {
        this.LJIILIIL.LLZILL(Integer.valueOf(i));
    }

    public final void LLLZZ(String str) {
        this.LJJIJIIJI = str;
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy != null) {
            c750150TNy.LLLLIL(str);
        }
    }

    public final void LLLFZ(int i) {
        if (this.LJIIL.getReport() != null) {
            this.LJIIL.getReport().setDraftId(i);
        }
        this.LJIILIIL.LLLLIILL(i);
    }

    public final void LLLILZLLLI(float f) {
        double d = f;
        if (!Double.isNaN(d) && !Double.isInfinite(d)) {
            this.LJIILIIL.LLLLLL(f);
        }
    }

    public final void LLLLLZIL(RedPacketInfo redPacketInfo) {
        if (this.LJIIL.getRedPacket() != null) {
            this.LJIIL.getRedPacket().setRedPacketInfo(redPacketInfo);
        }
        C750150TNy c750150TNy = this.LJIILIIL;
        if (c750150TNy != null) {
            c750150TNy.LLLZL(redPacketInfo);
        }
    }

    public final void LLLLZ(String str) {
        AwemeDraftModel awemeDraftModel = this.LJIIL;
        if (awemeDraftModel == null) {
            return;
        }
        POIModel poi = awemeDraftModel.getPoi();
        if (poi == null) {
            poi = new POIModel();
            awemeDraftModel.setPoi(poi);
        }
        poi.setSaveLocation(str);
    }

    public final void LLLLZLLIL(String str) {
        if (this.LJIIL.getShoot() != null) {
            this.LJIIL.getShoot().setStickerId(str);
        }
        this.LJJJJJL = str;
    }

    public final void LLLZZIL(String str) {
        if (this.LJIIL.getShoot() != null && !TextUtils.isEmpty(str)) {
            this.LJIIL.getShoot().setVideoSegmentsdesc(str);
        }
        this.LJJJJIZL = str;
    }

    public final void LLLIL(C750150TNy c750150TNy) {
        if (c750150TNy != null) {
            this.LJIILIIL = c750150TNy;
        } else {
            this.LJIILIIL = new C750150TNy();
        }
        C750150TNy c750150TNy2 = this.LJIILIIL;
        if (c750150TNy2 != null && !TextUtils.isEmpty(c750150TNy2.LJJIJLIJ())) {
            LLLZZ(this.LJIILIIL.LJJIJLIJ());
        }
    }

    public final void LLLJ(String str) {
        if (this.LJIIL.getFilter() != null) {
            FilterModel filter = this.LJIIL.getFilter();
            this.LJIIL.setFilter(new FilterModel(filter.getEditFilterId(), filter.getEditedWithLightingFilter(), filter.getFilterIntensity(), str, filter.getFilter(), filter.getSelectedFilterResId(), filter.getEditFilterLabel(), filter.getEditFilterName(), filter.getSlotId()));
            return;
        }
        this.LJIILIIL.LLLLLLIL(str);
    }
}
