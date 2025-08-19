package kotlin.jvm.internal;

import X.C0U4F;
import X.C1178590gfO;
import X.C1343570kxU;
import X.C1344930kzg;
import X.C1345550l0g;
import X.C1345560l0h;
import X.InterfaceC1331240kdb;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixCreationUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecommendWordMob;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flashmob.FlashMobTypeExtraData;
import com.ss.android.ugc.aweme.utils.flashmob.FlashMobStickerUtils;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ALambdaS56S1300000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0l0k] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S1300000_28 aLambdaS56S1300000_28, Object obj) {
        SearchResultActivity searchResultActivity;
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS56S1300000_28.l1;
        if (fragmentActivity instanceof SearchResultActivity) {
            searchResultActivity = (SearchResultActivity) fragmentActivity;
        } else {
            searchResultActivity = null;
        }
        if (searchResultActivity != null && searchResultActivity.x == null && ServiceManagerExt.getOrNull(IMusicExternalService.class) != null && searchResultActivity.x == null) {
            C1178590gfO c1178590gfO = new C1178590gfO(searchResultActivity);
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) ViewModelProviders.of(searchResultActivity).get(MusicPlayHelper.class);
            c1178590gfO.LIZIZ = musicPlayHelper;
            musicPlayHelper.h.observe(searchResultActivity, c1178590gfO.LJ, false);
            searchResultActivity.x = c1178590gfO;
        }
        if (((Music) aLambdaS56S1300000_28.l2).getBindChallengeId() != null && !Intrinsics.areEqual(((Music) aLambdaS56S1300000_28.l2).getBindChallengeId(), "0") && ((Music) aLambdaS56S1300000_28.l2).getChallenge() == null) {
            final MusicPlayHelper musicPlayHelper2 = (MusicPlayHelper) aLambdaS56S1300000_28.l3;
            final Music music = (Music) aLambdaS56S1300000_28.l2;
            final String str = aLambdaS56S1300000_28.s0;
            musicPlayHelper2.h.setValue(new C1345550l0g(1, new C1345560l0h(music.convertToMusicModel(), null), str, 4));
            ChallengeDetailServiceImpl.LIZ().LJIILJJIL(music.getBindChallengeId(), music.getMid(), music, new InterfaceC1331240kdb() { // from class: X.0l0k
                @Override // X.InterfaceC1331240kdb
                public final void LIZ() {
                    MusicPlayHelper musicPlayHelper3 = musicPlayHelper2;
                    MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
                    Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
                    String str2 = str;
                    musicPlayHelper3.sl1();
                    musicPlayHelper3.h.postValue(new C1345550l0g(3, 100, 0, new C1345560l0h(musicModelConvertToMusicModel, null), str2));
                }

                @Override // X.InterfaceC1331240kdb
                public final void LIZIZ(Challenge challenge) {
                    music.setChallenge(challenge);
                }
            });
        } else {
            MusicPlayHelper musicPlayHelper3 = (MusicPlayHelper) aLambdaS56S1300000_28.l3;
            MusicModel musicModelConvertToMusicModel = ((Music) aLambdaS56S1300000_28.l2).convertToMusicModel();
            Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
            String str2 = aLambdaS56S1300000_28.s0;
            musicPlayHelper3.sl1();
            musicPlayHelper3.h.postValue(new C1345550l0g(3, 100, 0, new C1345560l0h(musicModelConvertToMusicModel, null), str2));
        }
        ((MusicPlayHelper) aLambdaS56S1300000_28.l3).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S1300000_28 aLambdaS56S1300000_28, Object obj) {
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", (Map) aLambdaS56S1300000_28.l3), TuplesKt.to("hotspot_params", (Map) aLambdaS56S1300000_28.l1), TuplesKt.to("trending_topic", aLambdaS56S1300000_28.s0), TuplesKt.to("trending_topic_connect_words", aLambdaS56S1300000_28.s0), TuplesKt.to("push_id", ((C1344930kzg) aLambdaS56S1300000_28.l2).LJIIZILJ), TuplesKt.to("start_enter_from", ((C1344930kzg) aLambdaS56S1300000_28.l2).LJIJ), TuplesKt.to("btm", ((C1344930kzg) aLambdaS56S1300000_28.l2).LJIJJLI));
        SearchMixCreationUtils.LJ((Map) aLambdaS56S1300000_28.l3, mapMutableMapOf);
        activity.setActivityMobJson(GsonProtectorUtils.toJson(new Gson(), mapMutableMapOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS56S1300000_28 aLambdaS56S1300000_28, Object obj) {
        String queryId;
        String imprId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) aLambdaS56S1300000_28.l3;
        C0U4F c0u4f = (C0U4F) aLambdaS56S1300000_28.l1;
        hashTagMobHelper.getClass();
        creativeMobEvent.appendParam("words_content", HashTagMobHelper.al1(c0u4f));
        creativeMobEvent.appendParam("words_position", ((Integer) aLambdaS56S1300000_28.l2).toString());
        creativeMobEvent.appendParam("words_source", "sug");
        creativeMobEvent.appendParam("search_position", "challenge_create");
        creativeMobEvent.appendParam("raw_query", ((HashTagMobHelper) aLambdaS56S1300000_28.l3).d);
        creativeMobEvent.appendParam("rank", GeckoXAdapter.INVALID_BUCKET_ID);
        RecommendWordMob recommendWordMob = ((HashTagMobHelper) aLambdaS56S1300000_28.l3).c;
        if (recommendWordMob != null) {
            queryId = recommendWordMob.getQueryId();
        } else {
            queryId = null;
        }
        creativeMobEvent.appendParam("query_id", queryId);
        creativeMobEvent.appendParam("group_id", aLambdaS56S1300000_28.s0);
        LogPbBean logPbBean = ((HashTagMobHelper) aLambdaS56S1300000_28.l3).b;
        if (logPbBean != null && !((C0U4F) aLambdaS56S1300000_28.l1).LJIIIIZZ) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = "";
        }
        creativeMobEvent.appendParam("impr_id", imprId);
        ((HashTagMobHelper) aLambdaS56S1300000_28.l3).Zk1(creativeMobEvent, (C0U4F) aLambdaS56S1300000_28.l1);
        HashTagMobHelper hashTagMobHelper2 = (HashTagMobHelper) aLambdaS56S1300000_28.l3;
        C0U4F c0u4f2 = (C0U4F) aLambdaS56S1300000_28.l1;
        hashTagMobHelper2.getClass();
        if (c0u4f2 != null && (c0u4f2.LIZLLL & 1) > 0) {
            creativeMobEvent.appendParam("tag_type", "hot");
        }
        HashTagMobHelper hashTagMobHelper3 = (HashTagMobHelper) aLambdaS56S1300000_28.l3;
        C0U4F c0u4f3 = (C0U4F) aLambdaS56S1300000_28.l1;
        hashTagMobHelper3.getClass();
        if (c0u4f3 != null && (c0u4f3.LIZLLL & 2) > 0) {
            creativeMobEvent.appendParam("tag_type", "commercial");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS56S1300000_28 aLambdaS56S1300000_28, Object obj) {
        String queryId;
        String imprId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) aLambdaS56S1300000_28.l3;
        C0U4F c0u4f = (C0U4F) aLambdaS56S1300000_28.l1;
        hashTagMobHelper.getClass();
        creativeMobEvent.appendParam("words_content", HashTagMobHelper.al1(c0u4f));
        creativeMobEvent.appendParam("words_position", ((Integer) aLambdaS56S1300000_28.l2).toString());
        creativeMobEvent.appendParam("words_source", "sug");
        creativeMobEvent.appendParam("search_position", "challenge_create");
        creativeMobEvent.appendParam("raw_query", ((HashTagMobHelper) aLambdaS56S1300000_28.l3).d);
        creativeMobEvent.appendParam("rank", GeckoXAdapter.INVALID_BUCKET_ID);
        RecommendWordMob recommendWordMob = ((HashTagMobHelper) aLambdaS56S1300000_28.l3).c;
        if (recommendWordMob != null) {
            queryId = recommendWordMob.getQueryId();
        } else {
            queryId = null;
        }
        creativeMobEvent.appendParam("query_id", queryId);
        creativeMobEvent.appendParam("group_id", aLambdaS56S1300000_28.s0);
        LogPbBean logPbBean = ((HashTagMobHelper) aLambdaS56S1300000_28.l3).b;
        if (logPbBean != null && !((C0U4F) aLambdaS56S1300000_28.l1).LJIIIIZZ) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = "";
        }
        creativeMobEvent.appendParam("impr_id", imprId);
        ((HashTagMobHelper) aLambdaS56S1300000_28.l3).Zk1(creativeMobEvent, (C0U4F) aLambdaS56S1300000_28.l1);
        HashTagMobHelper hashTagMobHelper2 = (HashTagMobHelper) aLambdaS56S1300000_28.l3;
        C0U4F c0u4f2 = (C0U4F) aLambdaS56S1300000_28.l1;
        hashTagMobHelper2.getClass();
        if (c0u4f2 != null && (c0u4f2.LIZLLL & 1) > 0) {
            creativeMobEvent.appendParam("tag_type", "hot");
        }
        HashTagMobHelper hashTagMobHelper3 = (HashTagMobHelper) aLambdaS56S1300000_28.l3;
        C0U4F c0u4f3 = (C0U4F) aLambdaS56S1300000_28.l1;
        hashTagMobHelper3.getClass();
        if (c0u4f3 != null && (c0u4f3.LIZLLL & 2) > 0) {
            creativeMobEvent.appendParam("tag_type", "commercial");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS56S1300000_28 aLambdaS56S1300000_28, Object obj) {
        int iIntValue;
        String enterMethodValue;
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        List<TextExtraStruct> textExtra;
        String str2;
        FlashMobInfoStruct flashMobInfoStruct3;
        FeedParam feedParam;
        Integer num;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str3 = aLambdaS56S1300000_28.s0;
        int i = 0;
        if (str3 != null && str3.length() > 0) {
            it.appendParam("previous_page", aLambdaS56S1300000_28.s0);
        }
        Aweme aweme = (Aweme) aLambdaS56S1300000_28.l1;
        if (aweme != null && (num = aweme.isMultiContent) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        it.appendParam("is_multi_content", iIntValue);
        InteractStickerParams interactStickerParams = (InteractStickerParams) aLambdaS56S1300000_28.l3;
        if (interactStickerParams != null && (feedParam = interactStickerParams.LJIJ) != null) {
            enterMethodValue = feedParam.getEnterMethodValue();
        } else {
            enterMethodValue = null;
        }
        it.appendParam("enter_method", enterMethodValue);
        Aweme aweme2 = (Aweme) aLambdaS56S1300000_28.l1;
        if (aweme2 != null && (textExtra = aweme2.getTextExtra()) != null) {
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS56S1300000_28.l2;
            FlashMobStickerUtils flashMobStickerUtils = FlashMobStickerUtils.INSTANCE;
            if (interactStickerStruct == null || (flashMobInfoStruct3 = interactStickerStruct.flashMobInfo) == null || (str2 = flashMobInfoStruct3.text) == null) {
                str2 = "";
            }
            it.appendParam("if_flash_same_hashtag", flashMobStickerUtils.isSameHashTagWithFlashTitle(textExtra, str2) ? 1 : 0);
        }
        InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) aLambdaS56S1300000_28.l2;
        if (interactStickerStruct2 != null && (flashMobInfoStruct2 = interactStickerStruct2.flashMobInfo) != null) {
            i = flashMobInfoStruct2.type;
        }
        it.appendParam("flash_mob_type", i);
        FlashMobTypeExtraData.Companion companion = FlashMobTypeExtraData.Companion;
        InteractStickerStruct interactStickerStruct3 = (InteractStickerStruct) aLambdaS56S1300000_28.l2;
        if (interactStickerStruct3 != null && (flashMobInfoStruct = interactStickerStruct3.flashMobInfo) != null) {
            str = flashMobInfoStruct.typeExtra;
        } else {
            str = null;
        }
        FlashMobTypeExtraData flashMobTypeExtraDataFromJson = companion.fromJson(str);
        if (flashMobTypeExtraDataFromJson != null) {
            try {
                Integer annualMemoryType = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().getAnnualMemoryType(flashMobTypeExtraDataFromJson.LIZ());
                if (annualMemoryType != null) {
                    it.appendParam(MiPushMessage.KEY_TITLE, "activity");
                    it.appendParam("yearbook_flashback_cnt_case", annualMemoryType.intValue());
                    it.appendParam("activity_type", "annual_memory");
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.fla.FlashMobMobHelper$mobStickerCommon$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c2 A[PHI: r0
      0x00c2: PHI (r0v99 com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) = 
      (r0v98 com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct)
      (r0v106 com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct)
     binds: [B:5:0x00a7, B:9:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS56S1300000_28 r2, java.lang.Object r3) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS56S1300000_28.invoke$5(kotlin.jvm.internal.ALambdaS56S1300000_28, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S1300000_28(HashTagMobHelper hashTagMobHelper, C0U4F c0u4f, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = hashTagMobHelper;
        this.l1 = c0u4f;
        this.l2 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S1300000_28(FragmentActivity fragmentActivity, Music music, MusicPlayHelper musicPlayHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l2 = music;
        this.l3 = musicPlayHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S1300000_28(C1343570kxU c1343570kxU, ReuseMobParamModel reuseMobParamModel, RecordPresetResource recordPresetResource, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1343570kxU;
        this.l2 = reuseMobParamModel;
        this.l1 = recordPresetResource;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS56S1300000_28(Map map, Map<String, String> map2, Map<String, String> map3, String str, C1344930kzg c1344930kzg) {
        super(1);
        this.$t = c1344930kzg;
        this.l3 = map;
        this.l1 = map2;
        this.s0 = map3;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S1300000_28(String str, Aweme aweme, InteractStickerParams interactStickerParams, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
        this.l3 = interactStickerParams;
        this.l2 = interactStickerStruct;
    }
}
