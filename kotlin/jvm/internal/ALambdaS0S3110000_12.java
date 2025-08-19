package kotlin.jvm.internal;

import X.C218600m5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettings;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS0S3110000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3110000_12 aLambdaS0S3110000_12, Object obj) {
        ProfileNaviParam build = (ProfileNaviParam) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setDestination(1);
        build.setEnterMethod(aLambdaS0S3110000_12.s1);
        build.setEnterFrom(aLambdaS0S3110000_12.s0);
        build.setEnterScene(aLambdaS0S3110000_12.s2);
        build.setUsers(CollectionsKt__CollectionsJVMKt.listOf(new UserStruct((User) aLambdaS0S3110000_12.l3)));
        build.setAutoSwitchAvatar(C218600m5.LIZ);
        build.setFontEndSchema(CloneXVirtualAvatarSettings.LIZ().getCloneXSummerActivityPageSchema());
        build.setClosePageAfterDone(aLambdaS0S3110000_12.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S3110000_12 aLambdaS0S3110000_12, Object obj) {
        String trendsPassThroughJson;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootEnterFrom(((HalfStickerPropDetailFragment) aLambdaS0S3110000_12.l3).getPropAnchorType());
        bizData.setEnterFrom(((HalfStickerPropDetailFragment) aLambdaS0S3110000_12.l3).getPropAnchorType());
        bizData.setShootWay(((HalfStickerPropDetailFragment) aLambdaS0S3110000_12.l3).getPropAnchorType());
        bizData.setImageTemplateSticker(Boolean.valueOf(aLambdaS0S3110000_12.z4));
        bizData.activity(new ALambdaS3S3000000_12(aLambdaS0S3110000_12.s2, aLambdaS0S3110000_12.s0, aLambdaS0S3110000_12.s1, 9));
        bizData.setFromGroupId(((HalfStickerPropDetailFragment) aLambdaS0S3110000_12.l3).getFromGroupId());
        HashMap map = new HashMap();
        FollowShotDetailParam followShotDetailParam = ((HalfStickerPropDetailFragment) aLambdaS0S3110000_12.l3).followShotDetailParam;
        if (followShotDetailParam != null) {
            trendsPassThroughJson = followShotDetailParam.getTrendsPassThroughJson();
        } else {
            trendsPassThroughJson = null;
        }
        CommonUtilsKt.LIZ(map, trendsPassThroughJson);
        bizData.setCoreTrackParams(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S3110000_12 aLambdaS0S3110000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS2S2110000_12(aLambdaS0S3110000_12.z4, (ShortVideoContext) aLambdaS0S3110000_12.l3, aLambdaS0S3110000_12.s2, aLambdaS0S3110000_12.s1, 4)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS0S2111000_12(12345, (ShortVideoContext) aLambdaS0S3110000_12.l3, aLambdaS0S3110000_12.s0, aLambdaS0S3110000_12.z4, (String) null, 1)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS82S0110000_12((InfiniIMShareModel) null, false, 27)));
        creation.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS896S0100000_12((ShortVideoContext) aLambdaS0S3110000_12.l3, 951)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S3110000_12 aLambdaS0S3110000_12, Object obj) {
        Object objFirstOrNull;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootEnterFrom(((StickerPropDetailFragment) aLambdaS0S3110000_12.l3).getPropAnchorType());
        bizData.setEnterFrom(((StickerPropDetailFragment) aLambdaS0S3110000_12.l3).getPropAnchorType());
        bizData.setShootWay(((StickerPropDetailFragment) aLambdaS0S3110000_12.l3).getPropAnchorType());
        bizData.setImageTemplateSticker(Boolean.valueOf(aLambdaS0S3110000_12.z4));
        bizData.activity(new ALambdaS3S3000000_12(aLambdaS0S3110000_12.s2, aLambdaS0S3110000_12.s0, aLambdaS0S3110000_12.s1, 8));
        bizData.setFromGroupId(((StickerPropDetailFragment) aLambdaS0S3110000_12.l3).G);
        Pair[] pairArr = new Pair[1];
        ArrayList<String> stickerIdList = ((StickerPropDetailFragment) aLambdaS0S3110000_12.l3).getStickerIdList();
        String trendsPassThroughJson = null;
        if (stickerIdList == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) stickerIdList)) == null) {
            objFirstOrNull = "";
        }
        pairArr[0] = TuplesKt.to("prop_id", objFirstOrNull);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        FollowShotDetailParam followShotDetailParam = ((StickerPropDetailFragment) aLambdaS0S3110000_12.l3).L;
        if (followShotDetailParam != null) {
            trendsPassThroughJson = followShotDetailParam.getTrendsPassThroughJson();
        }
        CommonUtilsKt.LIZ(mapMutableMapOf, trendsPassThroughJson);
        bizData.setCoreTrackParams(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3110000_12 aLambdaS0S3110000_12, Object obj) {
        String str;
        String str2;
        String str3;
        BizData bizData = (BizData) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCategoryDA(11);
        StorySourceType.Companion.getClass();
        bizData.setStorySourceType(Integer.valueOf(StorySourceType.SHARE_MUSIC.getType()));
        bizData.setSocialExpress(5);
        bizData.setRelatedReviewContents(null);
        bizData.setExtraUploadFrames(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS0S3110000_12.s0));
        if (((MusicModel) aLambdaS0S3110000_12.l3).getMusic() instanceof MDMusic) {
            str = "music";
        } else {
            str = "";
        }
        bizData.setGroupType(str);
        if (aLambdaS0S3110000_12.z4) {
            str2 = "luna";
        } else {
            str2 = "music_detail";
        }
        bizData.setMusicPublishFrom(str2);
        try {
            String str4 = aLambdaS0S3110000_12.s2;
            if (str4 != null && StringUtilsKt.isNonNullOrEmpty(str4)) {
                bizData.setShareFrom(new JSONObject(aLambdaS0S3110000_12.s2).optString("aid"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposer$1$5", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(aLambdaS0S3110000_12.s1, "pgc_info")) {
            bizData.setMusicSelectedFrom("original_song");
        } else {
            bizData.setMusicSelectedFrom("music_share");
        }
        com.ss.ugc.aweme.creation.BizData bizData2 = new com.ss.ugc.aweme.creation.BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        MusicModel musicModel = (MusicModel) aLambdaS0S3110000_12.l3;
        String str5 = aLambdaS0S3110000_12.s1;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("share_music_id", musicModel.getMusicId());
        pairArr[1] = TuplesKt.to("is_from_share", ProfileManager.VERSION);
        pairArr[2] = TuplesKt.to("share_to_story_type", "music");
        pairArr[3] = TuplesKt.to("share_to_story_enter_from", str5);
        if (Intrinsics.areEqual(str5, "music_detail_page")) {
            str3 = "click_music_publish";
        } else {
            str3 = "click_music_qs_share_button";
        }
        pairArr[4] = TuplesKt.to("share_to_story_enter_method", str3);
        bizData2.setCoreTrackParams(MapsKt__MapsKt.mutableMapOf(pairArr));
        bizData.setExternalBizData(bizData2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3110000_12(String str, MusicModel musicModel, boolean z, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = musicModel;
        this.z4 = z;
        this.s2 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3110000_12(boolean z, ShortVideoContext shortVideoContext, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.z4 = z;
        this.l3 = shortVideoContext;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3110000_12(String str, String str2, String str3, User user, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.s2 = str3;
        this.l3 = user;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3110000_12(StickerPropDetailFragment stickerPropDetailFragment, boolean z, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = stickerPropDetailFragment;
        this.z4 = z;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3110000_12(HalfStickerPropDetailFragment halfStickerPropDetailFragment, boolean z, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = halfStickerPropDetailFragment;
        this.z4 = z;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
    }
}
