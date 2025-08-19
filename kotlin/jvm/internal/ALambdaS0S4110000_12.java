package kotlin.jvm.internal;

import X.C688270QsQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.creation.BizData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS0S4110000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4110000_12 aLambdaS0S4110000_12, Object obj) {
        ProfileNaviParam build = (ProfileNaviParam) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setDestination(2);
        build.setEnterFrom(aLambdaS0S4110000_12.s1);
        build.setEnterMethod(aLambdaS0S4110000_12.s2);
        build.setUsers(CollectionsKt__CollectionsJVMKt.listOf(new UserStruct((User) aLambdaS0S4110000_12.l4)));
        build.setNightMode(TiktokSkinHelper.isNightMode());
        build.setEffectNameEditPanel(aLambdaS0S4110000_12.s3);
        String str = aLambdaS0S4110000_12.s0;
        if (str == null) {
            str = "";
        }
        build.setApplyKey(str);
        build.setClosePageAfterDone(aLambdaS0S4110000_12.z5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4110000_12 aLambdaS0S4110000_12, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS0S4110000_12.s2);
        bizData.setStory(Boolean.TRUE);
        bizData.setCategoryDa(11);
        StorySourceType.Companion.getClass();
        bizData.setStorySourceType(Integer.valueOf(StorySourceType.SHARE_MUSIC.getType()));
        bizData.setSocialExpress(5);
        bizData.setExtraUploadFrames(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS0S4110000_12.s0));
        if (((MusicModel) aLambdaS0S4110000_12.l4).getMusic() instanceof MDMusic) {
            str = "music";
        } else {
            str = "";
        }
        bizData.setGroupType(str);
        if (aLambdaS0S4110000_12.z5) {
            str2 = "luna";
        } else {
            str2 = "music_detail";
        }
        bizData.setMusicPublishFrom(str2);
        try {
            String str5 = aLambdaS0S4110000_12.s3;
            if (str5 != null && StringUtilsKt.isNonNullOrEmpty(str5)) {
                bizData.setShareFrom(new JSONObject(aLambdaS0S4110000_12.s3).optString("aid"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mu.MusicShareVideoComposerKt$getMusicShareStoryVideoComposerNew$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!Intrinsics.areEqual(aLambdaS0S4110000_12.s1, "pgc_info")) {
            str3 = "music_share";
        } else {
            str3 = "original_song";
        }
        bizData.setMusicSelectedFrom(str3);
        BizData bizData2 = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        MusicModel musicModel = (MusicModel) aLambdaS0S4110000_12.l4;
        String str6 = aLambdaS0S4110000_12.s1;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("share_music_id", musicModel.getMusicId());
        pairArr[1] = TuplesKt.to("is_from_share", ProfileManager.VERSION);
        pairArr[2] = TuplesKt.to("share_to_story_type", "music");
        pairArr[3] = TuplesKt.to("share_to_story_enter_from", str6);
        if (Intrinsics.areEqual(str6, "music_detail_page")) {
            str4 = "click_music_publish";
        } else {
            str4 = "click_music_qs_share_button";
        }
        pairArr[4] = TuplesKt.to("share_to_story_enter_method", str4);
        bizData2.setCoreTrackParams(MapsKt__MapsKt.mutableMapOf(pairArr));
        bizData.setExternalBizData(bizData2);
        String str7 = aLambdaS0S4110000_12.s1;
        if (Intrinsics.areEqual(str7, "pgc_info")) {
            bizData.setContentType("share");
            bizData.setShootWay("music_share");
            bizData.setContentSource("upload");
        } else if (Intrinsics.areEqual(str7, "homepage_familiar")) {
            bizData.setEnterFrom(aLambdaS0S4110000_12.s1);
            bizData.setContentType("share");
            bizData.setShootWay("music_share");
            bizData.setContentSource("upload");
            bizData.setShootEnterFrom("click_music_template");
        } else {
            bizData.setEnterFrom(C688270QsQ.LIZ);
            bizData.setContentType("share");
            bizData.setShootWay("music_share");
            bizData.setContentSource("upload");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4110000_12(String str, String str2, User user, String str3, String str4, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.l4 = user;
        this.s3 = str3;
        this.s0 = str4;
        this.z5 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4110000_12(String str, String str2, MusicModel musicModel, boolean z, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.l4 = musicModel;
        this.z5 = z;
        this.s3 = str3;
        this.s1 = str4;
    }
}
