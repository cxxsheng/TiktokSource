package com.ss.android.ugc.aweme.shortvideo;

import X.C1339120kqJ;
import X.C1776250wDM;
import X.C1G59;
import X.C2318591FiY;
import X.C410370FwG;
import X.C701490RWu;
import X.InterfaceC701430RWo;
import Y.AObjectS110S0000000_16;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.model.DraftEditTransferModel;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.aigc.AIGCData;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.ShootStageModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.GameDuetResource;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.model.StoryFestivalModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.recordsticker.RecordGrootModel;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.ImGroupStickerStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.LoudnessEqualizationModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public class ShortVideoContext implements Parcelable, InterfaceC701430RWo {
    public static final Parcelable.Creator<ShortVideoContext> CREATOR = new Parcelable.Creator<ShortVideoContext>() { // from class: X.0RWd
        @Override // android.os.Parcelable.Creator
        public final ShortVideoContext[] newArray(int i) {
            return new ShortVideoContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShortVideoContext createFromParcel(Parcel parcel) {
            return new ShortVideoContext(parcel);
        }
    };
    public ScanParam A;
    public int A4;
    public String A5;
    public final boolean A6;
    public String B;
    public int B4;
    public Boolean B5;
    public String B6;
    public String C;
    public String C1;
    public CameraShootMode C2;
    public CanvasVideoData C3;
    public ArrayList<String> C4;
    public long C5;
    public String C6;
    public String D;
    public final AVUploadMiscInfoStruct D4;
    public final long D5;
    public String D6;
    public String E;
    public DraftEditTransferModel E4;
    public float E5;
    public RecordPerfData E6;
    public String F;
    public AVMusicWaveBean F4;
    public SmartVideoModel F5;
    public boolean F6;
    public int G;
    public boolean G2;
    public boolean G3;
    public boolean G4;
    public ArrayList<MediaModel> G5;
    public ReuseMobParamModel G6;
    public CreationParamsConfig H;
    public RecordModel H0;
    public boolean H1;
    public boolean H2;
    public boolean H3;
    public boolean H4;
    public SingleImageCoverBitmapData H5;
    public PropInfoData H6;
    public String I;
    public String I4;
    public boolean I5;
    public boolean I6;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12354J;
    public boolean J4;
    public boolean J5;
    public RecordStickerModel J6;
    public boolean K;
    public final ArrayList<Integer> K4;
    public boolean K5;
    public Boolean K6;
    public String L;
    public CommerceModel L0;
    public RecordPresetResource L1;
    public String L4;
    public boolean L5;
    public boolean L6;
    public String M;
    public int M4;
    public ArrayList<String> M5;
    public RecordInspireModel M6;
    public String N;
    public float N4;
    public String N5;
    public int N6;

    /* renamed from: O, reason: collision with root package name */
    public ShareContext f12355O;
    public int O4;
    public String O5;
    public int O6;
    public POIModel P;
    public ChallengeCenter P0;
    public String P1;
    public int P2;
    public EditGameModel P3;
    public final ArrayList<String> P4;
    public int P5;
    public boolean P6;
    public String Q;
    public String Q4;
    public String Q5;
    public final boolean Q6;
    public boolean R;
    public boolean R4;
    public boolean R5;
    public boolean R6;
    public AutoPlayType S;
    public String S4;
    public MultiSegmentPropExtra S5;
    public boolean S6;
    public String T;
    public boolean T1;
    public BeautifySegmentInfo T2;
    public String T4;
    public String T5;
    public String T6;
    public boolean U;
    public String U4;
    public boolean U5;
    public Creation U6;
    public boolean V;
    public int V0;
    public String V1;
    public final ArrayList<String> V2;
    public final ExtraSession V3;
    public String V4;
    public List<Effect> V5;
    public AIGCData V6;
    public AnchorNoteModel W;
    public boolean W4;
    public int W5;
    public boolean W6;

    /* renamed from: X, reason: collision with root package name */
    public SocialData f12356X;
    public int X4;
    public LoudnessEqualizationModel X5;
    public long X6;

    /* renamed from: Y, reason: collision with root package name */
    public EditReportModel f12357Y;
    public String Y4;
    public GrootStickerModel Y5;
    public EditInsertPropParam Y6;
    public PublishModel Z;
    public String Z4;
    public final HashMap<String, String> Z5;
    public ArrayList<String> Z6;
    public int a;
    public final boolean a5;
    public final HashMap<String, String> a6;
    public ArrayList<String> a7;
    public final CameraComponentModel b;
    public List<User> b1;
    public ArrayList<String> b2;
    public String b4;
    public boolean b5;
    public final RecordGrootModel b6;
    public ArrayList<String> b7;
    public UrlModel c;
    public boolean c5;
    public final boolean c6;
    public ArrayList<String> c7;
    public String d;
    public String d5;
    public final GrootModelResultStruct<GrootDetailInfoStruct> d6;
    public RedPacketInfo d7;
    public int e;
    public String e5;
    public String e6;
    public boolean e7;
    public int f;
    public User f5;
    public RapidRedPacketModel f6;
    public boolean f7;
    public String g;
    public List<User> g1;
    public final AVChallenge g2;
    public boolean g5;
    public boolean g6;
    public boolean g7;
    public SlideImageTemplateModel h;
    public User h5;
    public String h6;
    public DemonstrationContent h7;
    public final SlideGenericTemplateModel i;
    public boolean i5;
    public String i6;
    public long i7;
    public int j;
    public PublishExternalModel j5;
    public String j6;
    public double j7;
    public UnModifyPublishParams k;
    public MicroAppModel k4;
    public NearbyModel k5;
    public volatile boolean k6;
    public boolean k7;
    public int l;
    public boolean l4;
    public AspectRatioData l5;
    public volatile boolean l6;
    public String l7;

    /* renamed from: m, reason: collision with root package name */
    public int f12358m;
    public boolean m4;
    public String m5;
    public String m6;
    public UrlModel n;
    public boolean n4;
    public String n5;
    public String n6;
    public int o;
    public LivePhotoModel o3;
    public LiveDuetParam o4;
    public String o5;
    public String o6;
    public Music p;
    public int p1;
    public List<TaskMentionedUser> p2;
    public DuetSwitchMainContext p4;
    public final String p5;
    public int p6;
    public Music q;
    public boolean q4;
    public String q5;
    public String q6;
    public String r;
    public boolean r4;
    public String r5;
    public int r6;
    public CommentVideoModel s;
    public String s4;
    public boolean s5;
    public Boolean s6;

    /* renamed from: t, reason: collision with root package name */
    public QuestionInfoModel f12359t;
    public String t4;
    public String t5;
    public boolean t6;
    public ImGroupStickerStruct u;
    public boolean u1;
    public String u2;
    public final StoryFestivalModel u4;
    public String u5;
    public boolean u6;
    public InteractStickerStruct v;
    public boolean v1;
    public String v2;
    public ExtraMentionUserModel v4;
    public String v5;
    public boolean v6;
    public Effect w;
    public UrlModel w4;
    public String w5;
    public final LowQualityModel w6;
    public String x;
    public boolean x1;
    public int x2;
    public ArrayList<String> x4;
    public ArrayList<AIEffectCaptionModel> x5;
    public DyLiteParams x6;
    public String y;
    public boolean y1;
    public CameraShootMode y2;
    public final ArrayList<String> y4;
    public boolean y5;
    public boolean y6;
    public Boolean z;
    public int z4;
    public String z5;
    public String z6;

    public static String LJLLILLLL(int i) {
        return i == 2 ? UGCMonitor.TYPE_PHOTO : i == 5 ? "live" : i == 8 ? UGCMonitor.TYPE_VIDEO : i == 9 ? "text" : i == 10 ? "video_15" : i == 11 ? "video_60" : i == 12 ? "status" : i == 13 ? "green_screen" : i == 14 ? "video_180" : i == 15 ? "fast_shoot" : i == 17 ? "micro_game" : "";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Creation LJFF() {
        return this.U6;
    }

    public final int LJIILL() {
        return this.B4;
    }

    public final QuestionInfoModel LJIIZILJ() {
        return this.f12359t;
    }

    @Override // X.InterfaceC701430RWo
    public final boolean getRapidIsShowRedPackSticker() {
        return this.g6;
    }

    @Override // X.InterfaceC701430RWo
    public final PublishExternalModel getRapidPublishExternalModel() {
        return this.j5;
    }

    public final ShortVideoSegments LIZLLL() {
        return this.b.LIZ();
    }

    public final ShortVideoSegments LJI() {
        return this.b.LIZIZ();
    }

    public final long LJII() {
        return this.b.LIZJ();
    }

    public final DuetContext LJIIIIZZ() {
        return this.b.s;
    }

    public final InteractStickerStruct LJIIIZ() {
        return this.f12357Y.getFlashMobStruct();
    }

    public final long LJIIL() {
        return this.b.b;
    }

    public final long LJIILIIL() {
        return this.b.LIZLLL();
    }

    public final RetakeVideoContext LJIL() {
        return this.b.C;
    }

    public final Workspace LJJII() {
        return this.b.j;
    }

    public final String LJJIII() {
        return this.b.D;
    }

    public final boolean LJJIIJ() {
        return this.b.s.s;
    }

    public final boolean LJJIJ() {
        if (this.o4 != null) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIIJIL() {
        if (this.S5 != null) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJL() {
        return this.b.k;
    }

    public final boolean LJJJ() {
        return this.b.LJFF();
    }

    public final boolean LJLLLL() {
        return this.b.LJII();
    }

    public final String getMusicPath() {
        return this.b.getMusicPath();
    }

    @Override // X.InterfaceC701430RWo
    public final EditReportModel getRapidEditReportModel() {
        return getEditReportModel();
    }

    public final boolean isMuted() {
        return this.b.isMuted();
    }

    public final boolean LIZ() {
        return C701490RWu.LIZ(this.b.g, new AObjectS110S0000000_16(1));
    }

    public final AIGCData LIZJ() {
        if (this.V6 == null) {
            this.V6 = new AIGCData(null, null);
        }
        return this.V6;
    }

    public final AnchorNoteModel LJ() {
        if (this.W == null) {
            this.W = new AnchorNoteModel();
        }
        return this.W;
    }

    public final LivePhotoModel LJIIJJI() {
        if (this.o3 == null) {
            this.o3 = new LivePhotoModel();
        }
        return this.o3;
    }

    public final RecordPerfData LJIILJJIL() {
        if (this.E6 == null) {
            this.E6 = new RecordPerfData();
        }
        return this.E6;
    }

    public final PropInfoData LJIILLIIL() {
        if (this.H6 == null) {
            this.H6 = new PropInfoData();
        }
        return this.H6;
    }

    public final RecordModel LJIJJ() {
        if (this.H0 == null) {
            this.H0 = new RecordModel();
        }
        return this.H0;
    }

    public final RecordStickerModel LJIJJLI() {
        if (this.J6 == null) {
            this.J6 = new RecordStickerModel();
        }
        return this.J6;
    }

    public final ScanParam LJJ() {
        if (this.A == null) {
            this.A = new ScanParam();
        }
        return this.A;
    }

    public final SmartVideoModel LJJIFFI() {
        if (this.F5 == null) {
            this.F5 = new SmartVideoModel();
        }
        return this.F5;
    }

    public final boolean LJJIIZ() {
        return TextUtils.equals(this.f12357Y.getShootWay(), "jianying_mv_h5");
    }

    public final boolean LJJIJIIJI() {
        if (this.x2 == 27) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIL() {
        if (this.z4 == 50) {
            return true;
        }
        return false;
    }

    public final boolean LJJJI() {
        int i = this.N6;
        if (i != 90 && i != 270) {
            return false;
        }
        return true;
    }

    public final PublishModel getPublishModel() {
        if (this.Z == null) {
            this.Z = new PublishModel();
        }
        return this.Z;
    }

    public final SocialData getSocialData() {
        if (this.f12356X == null) {
            this.f12356X = new SocialData();
        }
        return this.f12356X;
    }

    public final boolean LIZIZ() {
        RecordPresetResource recordPresetResource = this.L1;
        if (recordPresetResource != null) {
            if (recordPresetResource.getEffectId() != null || this.L1.getMusicId() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final TimeSpeedModelExtension LJIIJ() {
        ShortVideoSegments shortVideoSegmentsLIZIZ = this.b.LIZIZ();
        if (shortVideoSegmentsLIZIZ.isEmpty()) {
            return null;
        }
        return shortVideoSegmentsLIZIZ.get(shortVideoSegmentsLIZIZ.size() - 1);
    }

    public final AVChallenge LJIJ() {
        ChallengeCenter challengeCenter = this.P0;
        if (challengeCenter == null) {
            return null;
        }
        IChallengeCenter.Type type = IChallengeCenter.Type.RECORD;
        if (challengeCenter.getChallenges(type).size() <= 0) {
            return null;
        }
        return this.P0.getChallenges(type).get(0);
    }

    public final List<AVChallenge> LJIJI() {
        ChallengeCenter challengeCenter = this.P0;
        if (challengeCenter == null) {
            return new ArrayList();
        }
        return challengeCenter.getChallenges(IChallengeCenter.Type.RECORD);
    }

    public final ShootStageModel LJJI() {
        ShootStageModel shootStageModel = getEditReportModel().getShootStageModel();
        if (shootStageModel == null) {
            ShootStageModel shootStageModel2 = new ShootStageModel();
            getEditReportModel().setShootStageModel(shootStageModel2);
            return shootStageModel2;
        }
        return shootStageModel;
    }

    public final Boolean LJJIIJZLJL() {
        AIGCData aIGCData = this.V6;
        if (aIGCData != null && aIGCData.getLoraCamera() != null) {
            return this.V6.getLoraCamera().isFromAIGCCamera();
        }
        return Boolean.FALSE;
    }

    public final boolean LJJIJLIJ() {
        int i = this.x2;
        if (i != 10 && i != 11 && i != 14) {
            return false;
        }
        return true;
    }

    public final boolean LJJIL() {
        int i = this.x2;
        if (i != 8 && i != 10 && i != 11 && i != 14) {
            return false;
        }
        return true;
    }

    public final boolean LJJIZ() {
        DyLiteParams dyLiteParams = this.x6;
        if (dyLiteParams != null && dyLiteParams.isThemeRecord() != null) {
            return this.x6.isThemeRecord().booleanValue();
        }
        return false;
    }

    public final boolean LJJJIL() {
        if (LJJIIJ()) {
            return true;
        }
        if (LJLLLL() && !LJJIIZI(this.b.s.j)) {
            return true;
        }
        return false;
    }

    public final boolean LJLLLLLL() {
        if (LJLLLL() && !LJJIIJ() && LJJIIZI(this.b.s.j)) {
            return true;
        }
        return false;
    }

    public final void LJJJJ() {
        RetakeVideoContext retakeVideoContext;
        CameraComponentModel cameraComponentModel = this.b;
        if (cameraComponentModel.k && !C410370FwG.LIZ(cameraComponentModel.h) && (retakeVideoContext = cameraComponentModel.C) != null) {
            try {
                int i = retakeVideoContext.c;
                if (i >= 0 && i < cameraComponentModel.g.size()) {
                    cameraComponentModel.g.remove(i);
                    cameraComponentModel.g.addAll(i, cameraComponentModel.h);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cam8", "ret9seg1chad", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final EditReportModel getEditReportModel() {
        if (this.f12357Y == null) {
            EditReportModel editReportModel = new EditReportModel();
            this.f12357Y = editReportModel;
            editReportModel.setContentType(UGCMonitor.TYPE_VIDEO);
            this.f12357Y.setContentSource("shoot");
            this.f12357Y.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        }
        return this.f12357Y;
    }

    public final void LJJJJI(String str) {
        this.Y4 = str;
    }

    public final void LJJJJIZL(int i) {
        this.X4 = i;
    }

    public final void LJJJJJ(AnchorNoteModel anchorNoteModel) {
        this.W = anchorNoteModel;
    }

    public final void LJJJJJL(AutoPlayType autoPlayType) {
        this.S = autoPlayType;
    }

    public final void LJJJJL(ChallengeCenter challengeCenter) {
        this.P0 = challengeCenter;
    }

    public final void LJJJJLL(ImGroupStickerStruct imGroupStickerStruct) {
        this.u = imGroupStickerStruct;
    }

    public final void LJJJJZ(Creation creation) {
        this.U6 = creation;
    }

    public final void LJJJLIIL(CreationParamsConfig creationParamsConfig) {
        this.H = creationParamsConfig;
    }

    public final void LJJJLZIJ(DemonstrationContent demonstrationContent) {
        this.h7 = demonstrationContent;
    }

    public final void LJJL(String str) {
        this.D = str;
    }

    public final void LJJLI(String str) {
        this.C = str;
    }

    public final void LJJLIIIIJ(String str) {
        this.E = str;
    }

    public final void LJJLIIIJ(int i) {
        this.G = i;
    }

    public final void LJJLIIIJILLIZJL(EditReportModel editReportModel) {
        this.f12357Y = editReportModel;
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        this.H3 = z;
    }

    public final void LJJLIIJ(LiveDuetParam liveDuetParam) {
        this.o4 = liveDuetParam;
    }

    public final void LJJLJLI(String str) {
        this.T = str;
    }

    public final void LJJLL(POIModel pOIModel) {
        this.P = pOIModel;
    }

    public final void LJJZZI(int i) {
        this.B4 = i;
    }

    public final void LJJZZIII(QuestionInfoModel questionInfoModel) {
        this.f12359t = questionInfoModel;
    }

    public final void LJLI(String str) {
        this.O5 = str;
    }

    public final void LJLIIIL(boolean z) {
        this.y6 = z;
    }

    public final void LJLIIL(ScanParam scanParam) {
        this.A = scanParam;
    }

    public final void LJLIL(boolean z) {
        this.I6 = z;
    }

    public final void LJLILLLLZI(SocialData socialData) {
        this.f12356X = socialData;
    }

    public final void LJLJJI(ArrayList<String> arrayList) {
        this.Z6 = arrayList;
    }

    public final void LJLJJL(ArrayList<String> arrayList) {
        this.a7 = arrayList;
    }

    public final void LJLJL(ArrayList<String> arrayList) {
        this.b7 = arrayList;
    }

    public final void LJLJLJ(ArrayList<String> arrayList) {
        this.c7 = arrayList;
    }

    public final void LJLJLLL(String str) {
        this.z6 = str;
    }

    public final void LJJJJZI(String str) {
        this.F = str;
        this.b.I = str;
    }

    public final void LJJJLL(boolean z) {
        this.b.x = z;
    }

    public final void LJJJZ(ShortVideoSegments shortVideoSegments) {
        this.b.g = shortVideoSegments;
    }

    public final void LJJLIIIJJI(boolean z) {
        this.b.f12345O = z;
    }

    public final void LJJLIIIJJIZ(InteractStickerStruct interactStickerStruct) {
        this.f12357Y.setFlashMobStruct(interactStickerStruct);
    }

    public final void LJJLIIIJL(GameDuetResource gameDuetResource) {
        this.b.A = gameDuetResource;
    }

    public final void LJJLIIIJLJLI(int i) {
        this.b.f = i;
    }

    public final void LJLJJLL(boolean z) {
        this.b.G = z;
    }

    public final void LJLL(Workspace workspace) {
        this.b.j = workspace;
    }

    public final void setMusicStart(int i) {
        this.b.f12347t = i;
    }

    public final void LJJLIL(boolean z) {
        boolean z2;
        CameraComponentModel cameraComponentModel = this.b;
        if (!z && !LJJIJIIJIL()) {
            z2 = false;
        } else {
            z2 = true;
        }
        cameraComponentModel.E = z2;
    }

    public final void LJL(AVChallenge aVChallenge) {
        ChallengeCenter challengeCenter = this.P0;
        if (challengeCenter != null) {
            challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge);
        }
    }

    public final void LJJLJ(long j) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maxDuration:");
        sb.append(j);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        this.b.b = j;
    }

    public final void LJJZ(String str) {
        if (this.H == null) {
            this.H = new CreationParamsConfig();
        }
        this.H.setPhotoExtractOriginFramePath(str);
    }

    public final void LJLLI(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
            C1G59.LIZJ(C1776250wDM.LIZIZ, "music path is URL");
        }
        this.b.D = str;
    }

    public static boolean LJJIIZI(String str) {
        if (!TextUtils.equals(str, "new_left") && !TextUtils.equals(str, "new_right") && !TextUtils.equals(str, "new_down") && !TextUtils.equals(str, "new_up") && !TextUtils.equals(str, "picture_in_picture") && !TextUtils.isEmpty(str)) {
            return false;
        }
        return true;
    }

    public final void setMuted(boolean z) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortVideoContext#setMuted ");
        sb.append(this.b.isMuted());
        sb.append(" -> ");
        sb.append(z);
        ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
        CameraComponentModel cameraComponentModel = this.b;
        cameraComponentModel.n = z;
        if (cameraComponentModel.s.s && z) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "duet sing mute mic");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension> LJLLL(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLL(java.lang.String):java.util.ArrayList");
    }

    public ShortVideoContext(CameraComponentModel cameraComponentModel) {
        this.l = -1;
        this.B = "0";
        this.f12354J = true;
        this.R = true;
        this.S = AutoPlayType.AUTO_PLAY_TYPE_DEFAULT;
        this.U = true;
        this.b2 = new ArrayList<>();
        this.y2 = null;
        this.C2 = CameraShootMode.SHOOT_MODE_PHOTO;
        this.G2 = false;
        this.H2 = false;
        this.V2 = new ArrayList<>();
        this.o3 = null;
        this.G3 = false;
        this.H3 = false;
        this.V3 = new ExtraSession();
        this.b4 = "";
        this.p4 = null;
        this.x4 = new ArrayList<>();
        this.y4 = new ArrayList<>();
        this.z4 = 0;
        this.A4 = 0;
        this.B4 = 1;
        this.C4 = new ArrayList<>();
        this.D4 = new AVUploadMiscInfoStruct();
        this.F4 = null;
        this.G4 = false;
        this.H4 = false;
        this.I4 = null;
        this.J4 = false;
        this.K4 = new ArrayList<>();
        this.M4 = 0;
        this.N4 = -1.0f;
        this.O4 = 0;
        this.P4 = new ArrayList<>();
        this.R4 = false;
        this.S4 = null;
        this.T4 = null;
        this.V4 = "";
        this.W4 = false;
        this.i5 = false;
        this.m5 = "";
        this.n5 = "";
        this.o5 = "";
        this.p5 = "";
        this.q5 = "0";
        this.r5 = "";
        this.x5 = new ArrayList<>();
        this.z5 = "none";
        this.A5 = "";
        Boolean bool = Boolean.FALSE;
        this.B5 = bool;
        this.C5 = 0L;
        this.F5 = new SmartVideoModel();
        this.G5 = new ArrayList<>();
        this.I5 = false;
        this.J5 = false;
        this.K5 = false;
        this.L5 = false;
        this.M5 = new ArrayList<>();
        this.N5 = null;
        this.O5 = null;
        this.P5 = -1;
        this.Q5 = null;
        this.R5 = false;
        this.T5 = "";
        this.U5 = true;
        this.Y5 = new GrootStickerModel();
        this.Z5 = new HashMap<>();
        this.a6 = new HashMap<>();
        this.b6 = null;
        this.d6 = null;
        this.m6 = null;
        this.n6 = null;
        this.o6 = null;
        this.p6 = -1;
        this.q6 = null;
        this.r6 = -1;
        this.s6 = null;
        this.v6 = false;
        this.x6 = null;
        this.y6 = false;
        this.A6 = false;
        this.C6 = "";
        this.D6 = "";
        this.E6 = null;
        this.F6 = false;
        this.G6 = null;
        this.H6 = null;
        this.I6 = false;
        this.J6 = null;
        this.K6 = bool;
        this.L6 = false;
        this.M6 = null;
        this.N6 = -1;
        this.O6 = -1;
        this.P6 = false;
        this.Q6 = true;
        this.R6 = false;
        this.S6 = false;
        this.W6 = false;
        this.X6 = 15000L;
        this.j7 = -1.0d;
        this.k7 = true;
        this.l7 = "";
        this.b = cameraComponentModel;
    }

    public ShortVideoContext(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        this.l = -1;
        this.B = "0";
        this.f12354J = true;
        this.R = true;
        this.S = AutoPlayType.AUTO_PLAY_TYPE_DEFAULT;
        this.U = true;
        this.b2 = new ArrayList<>();
        this.y2 = null;
        this.C2 = CameraShootMode.SHOOT_MODE_PHOTO;
        this.G2 = false;
        this.H2 = false;
        this.V2 = new ArrayList<>();
        this.o3 = null;
        this.G3 = false;
        this.H3 = false;
        this.V3 = new ExtraSession();
        this.b4 = "";
        this.p4 = null;
        this.x4 = new ArrayList<>();
        this.y4 = new ArrayList<>();
        this.z4 = 0;
        this.A4 = 0;
        this.B4 = 1;
        this.C4 = new ArrayList<>();
        this.D4 = new AVUploadMiscInfoStruct();
        this.F4 = null;
        this.G4 = false;
        this.H4 = false;
        this.I4 = null;
        this.J4 = false;
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.K4 = arrayList;
        this.M4 = 0;
        this.N4 = -1.0f;
        this.O4 = 0;
        this.P4 = new ArrayList<>();
        this.R4 = false;
        this.S4 = null;
        this.T4 = null;
        this.V4 = "";
        this.W4 = false;
        this.i5 = false;
        this.m5 = "";
        this.n5 = "";
        this.o5 = "";
        this.p5 = "";
        this.q5 = "0";
        this.r5 = "";
        this.x5 = new ArrayList<>();
        this.z5 = "none";
        this.A5 = "";
        Boolean bool = Boolean.FALSE;
        this.B5 = bool;
        this.C5 = 0L;
        this.F5 = new SmartVideoModel();
        this.G5 = new ArrayList<>();
        this.I5 = false;
        this.J5 = false;
        this.K5 = false;
        this.L5 = false;
        this.M5 = new ArrayList<>();
        this.N5 = null;
        this.O5 = null;
        this.P5 = -1;
        this.Q5 = null;
        this.R5 = false;
        this.T5 = "";
        this.U5 = true;
        this.Y5 = new GrootStickerModel();
        HashMap<String, String> map = new HashMap<>();
        this.Z5 = map;
        HashMap<String, String> map2 = new HashMap<>();
        this.a6 = map2;
        this.b6 = null;
        this.d6 = null;
        this.m6 = null;
        this.n6 = null;
        this.o6 = null;
        this.p6 = -1;
        this.q6 = null;
        this.r6 = -1;
        this.s6 = null;
        this.v6 = false;
        this.x6 = null;
        this.y6 = false;
        this.A6 = false;
        this.C6 = "";
        this.D6 = "";
        this.E6 = null;
        this.F6 = false;
        this.G6 = null;
        this.H6 = null;
        this.I6 = false;
        this.J6 = null;
        this.K6 = bool;
        this.L6 = false;
        this.M6 = null;
        this.N6 = -1;
        this.O6 = -1;
        this.P6 = false;
        this.Q6 = true;
        this.R6 = false;
        this.S6 = false;
        this.W6 = false;
        this.X6 = 15000L;
        this.j7 = -1.0d;
        this.k7 = true;
        this.l7 = "";
        this.b = (CameraComponentModel) parcel.readParcelable(CameraComponentModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.G2 = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.H3 = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.e7 = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.f7 = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.g7 = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.q4 = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.r4 = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.H2 = z8;
        this.c = (UrlModel) parcel.readSerializable();
        this.e = parcel.readInt();
        this.N6 = parcel.readInt();
        this.O6 = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readString();
        this.F = parcel.readString();
        this.G = parcel.readInt();
        this.H = (CreationParamsConfig) parcel.readSerializable();
        this.Z4 = parcel.readString();
        this.s = (CommentVideoModel) parcel.readSerializable();
        this.f12359t = (QuestionInfoModel) parcel.readSerializable();
        this.C1 = parcel.readString();
        this.L1 = (RecordPresetResource) parcel.readParcelable(RecordPresetResource.class.getClassLoader());
        this.V1 = parcel.readString();
        this.s4 = parcel.readString();
        this.b2 = parcel.createStringArrayList();
        this.g2 = (AVChallenge) parcel.readParcelable(AVChallenge.class.getClassLoader());
        this.p2 = parcel.createTypedArrayList(TaskMentionedUser.CREATOR);
        this.u2 = parcel.readString();
        this.v2 = parcel.readString();
        this.x2 = parcel.readInt();
        this.C2 = (CameraShootMode) parcel.readParcelable(CameraShootMode.class.getClassLoader());
        this.Z = (PublishModel) parcel.readParcelable(PublishModel.class.getClassLoader());
        this.P0 = (ChallengeCenter) parcel.readParcelable(IChallengeCenter.class.getClassLoader());
        this.V0 = parcel.readInt();
        this.b1 = (List) parcel.readSerializable();
        this.g1 = (List) parcel.readSerializable();
        this.p1 = parcel.readInt();
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.u1 = z9;
        this.A4 = parcel.readInt();
        this.P3 = (EditGameModel) parcel.readSerializable();
        this.L0 = (CommerceModel) parcel.readSerializable();
        this.P = (POIModel) parcel.readParcelable(POIModel.class.getClassLoader());
        this.V3 = (ExtraSession) parcel.readParcelable(ExtraSession.class.getClassLoader());
        this.k4 = (MicroAppModel) parcel.readSerializable();
        if (parcel.readInt() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.l4 = z10;
        this.u4 = (StoryFestivalModel) parcel.readParcelable(StoryFestivalModel.class.getClassLoader());
        this.v4 = (ExtraMentionUserModel) parcel.readSerializable();
        this.x4 = parcel.createStringArrayList();
        this.C4 = parcel.createStringArrayList();
        this.D4 = (AVUploadMiscInfoStruct) parcel.readSerializable();
        this.E4 = (DraftEditTransferModel) parcel.readParcelable(DraftEditTransferModel.class.getClassLoader());
        this.w4 = (UrlModel) parcel.readSerializable();
        this.f12355O = (ShareContext) parcel.readSerializable();
        this.t4 = parcel.readString();
        this.M4 = parcel.readInt();
        this.N4 = parcel.readFloat();
        parcel.readList(arrayList, Integer.class.getClassLoader());
        this.L4 = parcel.readString();
        this.d = parcel.readString();
        this.n = (UrlModel) parcel.readSerializable();
        this.X4 = parcel.readInt();
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.a5 = z11;
        this.d5 = parcel.readString();
        this.e5 = parcel.readString();
        this.f5 = (User) parcel.readSerializable();
        this.h5 = (User) parcel.readSerializable();
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.v1 = z12;
        this.l5 = (AspectRatioData) parcel.readParcelable(AspectRatioData.class.getClassLoader());
        this.m5 = parcel.readString();
        this.n5 = parcel.readString();
        this.o5 = parcel.readString();
        this.p5 = parcel.readString();
        this.q5 = parcel.readString();
        this.r5 = parcel.readString();
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.s5 = z13;
        this.j5 = (PublishExternalModel) parcel.readParcelable(PublishExternalModel.class.getClassLoader());
        this.k5 = (NearbyModel) parcel.readParcelable(NearbyModel.class.getClassLoader());
        this.f12356X = (SocialData) parcel.readParcelable(SocialData.class.getClassLoader());
        this.z5 = parcel.readString();
        this.t5 = parcel.readString();
        this.u5 = parcel.readString();
        this.v5 = parcel.readString();
        this.w5 = parcel.readString();
        parcel.readList(this.x5, AIEffectCaptionModel.class.getClassLoader());
        this.D5 = parcel.readLong();
        this.E5 = parcel.readFloat();
        this.P5 = parcel.readInt();
        this.Q5 = parcel.readString();
        if (parcel.readByte() == 1) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.R5 = z14;
        this.S4 = parcel.readString();
        this.o4 = (LiveDuetParam) parcel.readParcelable(LiveDuetParam.class.getClassLoader());
        this.b4 = parcel.readString();
        this.S5 = (MultiSegmentPropExtra) parcel.readParcelable(MultiSegmentPropExtra.class.getClassLoader());
        this.I = parcel.readString();
        if (parcel.readByte() == 1) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.f12354J = z15;
        if (parcel.readByte() == 1) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.K = z16;
        this.L = parcel.readString();
        this.M = parcel.readString();
        this.N = parcel.readString();
        this.z4 = parcel.readInt();
        this.H5 = (SingleImageCoverBitmapData) parcel.readParcelable(SingleImageCoverBitmapData.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.k6 = z17;
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.l6 = z18;
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.J5 = z19;
        byte b = parcel.readByte();
        if (b == -1) {
            this.s6 = null;
        } else {
            if (b != 0) {
                z20 = true;
            } else {
                z20 = false;
            }
            this.s6 = Boolean.valueOf(z20);
        }
        this.W5 = parcel.readInt();
        this.f6 = (RapidRedPacketModel) parcel.readParcelable(RapidRedPacketModel.class.getClassLoader());
        this.h6 = parcel.readString();
        this.i6 = parcel.readString();
        this.j6 = parcel.readString();
        parcel.readMap(map, HashMap.class.getClassLoader());
        parcel.readMap(map2, HashMap.class.getClassLoader());
        this.d6 = (GrootModelResultStruct) parcel.readSerializable();
        this.b6 = (RecordGrootModel) parcel.readSerializable();
        this.f12357Y = (EditReportModel) parcel.readSerializable();
        if (parcel.readByte() != 0) {
            z21 = true;
        } else {
            z21 = false;
        }
        this.c6 = z21;
        this.m6 = parcel.readString();
        this.n6 = parcel.readString();
        this.o6 = parcel.readString();
        this.p6 = parcel.readInt();
        this.v = (InteractStickerStruct) parcel.readSerializable();
        this.w6 = (LowQualityModel) parcel.readParcelable(LowQualityModel.class.getClassLoader());
        this.T6 = parcel.readString();
        this.Y4 = parcel.readString();
        if (parcel.readByte() != 0) {
            z22 = true;
        } else {
            z22 = false;
        }
        this.y6 = z22;
        if (parcel.readByte() != 0) {
            z23 = true;
        } else {
            z23 = false;
        }
        this.v6 = z23;
        this.z6 = parcel.readString();
        this.e6 = parcel.readString();
        this.W = (AnchorNoteModel) parcel.readParcelable(AnchorNoteModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z24 = true;
        } else {
            z24 = false;
        }
        this.y5 = z24;
        if (parcel.readByte() != 0) {
            z25 = true;
        } else {
            z25 = false;
        }
        this.A6 = z25;
        if (parcel.readByte() != 0) {
            z26 = true;
        } else {
            z26 = false;
        }
        this.R4 = z26;
        this.B6 = parcel.readString();
        this.X5 = (LoudnessEqualizationModel) parcel.readSerializable();
        this.U6 = (Creation) parcel.readSerializable();
        this.o = parcel.readInt();
        if (parcel.readByte() != 0) {
            z27 = true;
        } else {
            z27 = false;
        }
        this.G4 = z27;
        if (parcel.readByte() != 0) {
            z28 = true;
        } else {
            z28 = false;
        }
        this.H4 = z28;
        if (parcel.readByte() != 0) {
            z29 = true;
        } else {
            z29 = false;
        }
        this.J4 = z29;
        this.I4 = parcel.readString();
        this.k = (UnModifyPublishParams) parcel.readParcelable(UnModifyPublishParams.class.getClassLoader());
        this.q6 = parcel.readString();
        this.d7 = (RedPacketInfo) parcel.readParcelable(RedPacketInfo.class.getClassLoader());
        this.V2 = parcel.createStringArrayList();
        this.Z6 = parcel.createStringArrayList();
        this.a7 = parcel.createStringArrayList();
        this.b7 = parcel.createStringArrayList();
        this.c7 = parcel.createStringArrayList();
        this.A = (ScanParam) parcel.readParcelable(ScanParam.class.getClassLoader());
        this.h = (SlideImageTemplateModel) parcel.readParcelable(SlideImageTemplateModel.class.getClassLoader());
        this.I6 = parcel.readByte() != 0;
        this.H0 = (RecordModel) parcel.readParcelable(RecordModel.class.getClassLoader());
        this.i = (SlideGenericTemplateModel) parcel.readParcelable(SlideGenericTemplateModel.class.getClassLoader());
        this.Y6 = (EditInsertPropParam) parcel.readParcelable(EditInsertPropParam.class.getClassLoader());
        this.J6 = (RecordStickerModel) parcel.readParcelable(RecordStickerModel.class.getClassLoader());
        this.V6 = (AIGCData) parcel.readParcelable(AIGCData.class.getClassLoader());
        this.p4 = (DuetSwitchMainContext) parcel.readParcelable(DuetSwitchMainContext.class.getClassLoader());
        this.M6 = (RecordInspireModel) parcel.readParcelable(RecordInspireModel.class.getClassLoader());
        this.P1 = parcel.readString();
    }

    public static boolean LJLLJ(Boolean bool, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[shouldSkipOptimizeRecommendFrame]: source = ");
        sb.append(str);
        sb.append(" isPlastic = ");
        sb.append(bool);
        ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb));
        if (bool.booleanValue() || !Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "optimize_recommend_frame_tarot_white_list_enable", 31744, false)).booleanValue() || "upload_entrance".equals(str)) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
        parcel.writeInt(this.G2 ? 1 : 0);
        parcel.writeInt(this.H3 ? 1 : 0);
        parcel.writeInt(this.e7 ? 1 : 0);
        parcel.writeInt(this.f7 ? 1 : 0);
        parcel.writeInt(this.g7 ? 1 : 0);
        parcel.writeByte(this.q4 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.r4 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.H2 ? 1 : 0);
        parcel.writeSerializable(this.c);
        parcel.writeInt(this.e);
        parcel.writeInt(this.N6);
        parcel.writeInt(this.O6);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.F);
        parcel.writeInt(this.G);
        parcel.writeSerializable(this.H);
        parcel.writeString(this.Z4);
        parcel.writeSerializable(this.s);
        parcel.writeSerializable(this.f12359t);
        parcel.writeString(this.C1);
        parcel.writeParcelable(this.L1, i);
        parcel.writeString(this.V1);
        parcel.writeString(this.s4);
        parcel.writeStringList(this.b2);
        parcel.writeParcelable(this.g2, i);
        parcel.writeTypedList(this.p2);
        parcel.writeString(this.u2);
        parcel.writeString(this.v2);
        parcel.writeInt(this.x2);
        parcel.writeParcelable(this.C2, i);
        parcel.writeParcelable(this.Z, i);
        parcel.writeParcelable(this.P0, i);
        parcel.writeInt(this.V0);
        parcel.writeSerializable((Serializable) this.b1);
        parcel.writeSerializable((Serializable) this.g1);
        parcel.writeInt(this.p1);
        parcel.writeByte(this.u1 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.A4);
        parcel.writeSerializable(this.P3);
        parcel.writeSerializable(this.L0);
        parcel.writeParcelable(this.P, i);
        parcel.writeParcelable(this.V3, i);
        parcel.writeSerializable(this.k4);
        parcel.writeInt(this.l4 ? 1 : 0);
        parcel.writeParcelable(this.u4, i);
        parcel.writeSerializable(this.v4);
        parcel.writeStringList(this.x4);
        parcel.writeStringList(this.C4);
        parcel.writeSerializable(this.D4);
        parcel.writeParcelable(this.E4, i);
        parcel.writeSerializable(this.w4);
        parcel.writeSerializable(this.f12355O);
        parcel.writeString(this.t4);
        parcel.writeInt(this.M4);
        parcel.writeFloat(this.N4);
        parcel.writeList(this.K4);
        parcel.writeString(this.L4);
        parcel.writeString(this.d);
        parcel.writeSerializable(this.n);
        parcel.writeInt(this.X4);
        parcel.writeByte(this.a5 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.d5);
        parcel.writeString(this.e5);
        parcel.writeSerializable(this.f5);
        parcel.writeSerializable(this.h5);
        parcel.writeByte(this.v1 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.l5, i);
        parcel.writeString(this.m5);
        parcel.writeString(this.n5);
        parcel.writeString(this.o5);
        parcel.writeString(this.p5);
        parcel.writeString(this.q5);
        parcel.writeString(this.r5);
        parcel.writeByte(this.s5 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.j5, i);
        parcel.writeParcelable(this.k5, i);
        parcel.writeParcelable(getSocialData(), i);
        parcel.writeString(this.z5);
        parcel.writeString(this.t5);
        parcel.writeString(this.u5);
        parcel.writeString(this.v5);
        parcel.writeString(this.w5);
        parcel.writeList(this.x5);
        parcel.writeLong(this.D5);
        parcel.writeFloat(this.E5);
        parcel.writeInt(this.P5);
        parcel.writeString(this.Q5);
        parcel.writeByte(this.R5 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.S4);
        parcel.writeParcelable(this.o4, i);
        parcel.writeString(this.b4);
        parcel.writeParcelable(this.S5, i);
        parcel.writeString(this.I);
        parcel.writeByte(this.f12354J ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.K ? (byte) 1 : (byte) 0);
        parcel.writeString(this.L);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
        parcel.writeInt(this.z4);
        parcel.writeParcelable(this.H5, i);
        parcel.writeByte(this.k6 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.l6 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.J5 ? (byte) 1 : (byte) 0);
        Boolean bool = this.s6;
        if (bool == null) {
            parcel.writeByte((byte) -1);
        } else {
            parcel.writeByte(bool.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.W5);
        parcel.writeParcelable(this.f6, i);
        parcel.writeString(this.h6);
        parcel.writeString(this.i6);
        parcel.writeString(this.j6);
        parcel.writeMap(this.Z5);
        parcel.writeMap(this.a6);
        parcel.writeSerializable(this.d6);
        parcel.writeSerializable(this.b6);
        parcel.writeSerializable(this.f12357Y);
        parcel.writeByte(this.c6 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.m6);
        parcel.writeString(this.n6);
        parcel.writeString(this.o6);
        parcel.writeInt(this.p6);
        parcel.writeSerializable(this.v);
        parcel.writeParcelable(this.w6, i);
        parcel.writeString(this.T6);
        parcel.writeString(this.Y4);
        parcel.writeByte(this.y6 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.v6 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.z6);
        parcel.writeString(this.e6);
        parcel.writeParcelable(this.W, i);
        parcel.writeByte(this.y5 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A6 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.R4 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.B6);
        parcel.writeSerializable(this.X5);
        parcel.writeSerializable(this.U6);
        parcel.writeInt(this.o);
        parcel.writeByte(this.G4 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.H4 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.J4 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.I4);
        parcel.writeParcelable(this.k, i);
        parcel.writeString(this.q6);
        parcel.writeParcelable(this.d7, i);
        parcel.writeStringList(this.V2);
        parcel.writeStringList(this.Z6);
        parcel.writeStringList(this.a7);
        parcel.writeStringList(this.b7);
        parcel.writeStringList(this.c7);
        parcel.writeParcelable(this.A, i);
        parcel.writeParcelable(this.h, i);
        parcel.writeByte(this.I6 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.H0, i);
        parcel.writeParcelable(this.i, i);
        parcel.writeParcelable(this.Y6, i);
        parcel.writeParcelable(this.J6, i);
        parcel.writeParcelable(this.V6, i);
        parcel.writeParcelable(this.p4, i);
        parcel.writeParcelable(this.M6, i);
        parcel.writeString(this.P1);
    }
}
