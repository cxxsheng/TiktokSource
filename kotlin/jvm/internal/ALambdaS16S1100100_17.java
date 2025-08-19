package kotlin.jvm.internal;

import X.C0U4F;
import X.C0U4G;
import X.C1333900kht;
import X.C21237017wz;
import X.C680150QfK;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.poi.content.photo.PoiPhotoBottomTabModule;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.AVSearchChallengeList;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerMobUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public class ALambdaS16S1100100_17 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1100100_17 aLambdaS16S1100100_17, Object obj) {
        int i;
        Integer numValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS16S1100100_17.j2);
        creativeMobEvent.appendParam("music_id", aLambdaS16S1100100_17.s0);
        if (((AVMusic) aLambdaS16S1100100_17.l1) != null) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_success", i);
        AVMusic aVMusic = (AVMusic) aLambdaS16S1100100_17.l1;
        if (aVMusic != null) {
            numValueOf = Integer.valueOf(aVMusic.duration);
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("music_length", numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S1100100_17 aLambdaS16S1100100_17, Object obj) {
        Throwable th = (Throwable) obj;
        ((HashtagStickerEditComponentV2) aLambdaS16S1100100_17.l1).x0(HashtagNetworkState.Error);
        Lazy lazy = HashtagStickerMobUtils.LIZ;
        HashtagStickerMobUtils.LJ(0, aLambdaS16S1100100_17.s0, ((HashtagStickerEditComponentV2) aLambdaS16S1100100_17.l1).q);
        String message = th.getMessage();
        Integer numValueOf = null;
        if ((th instanceof Exception) && th != null) {
            numValueOf = Integer.valueOf(C21237017wz.LIZ(th));
        }
        HashtagStickerMobUtils.LIZLLL(System.currentTimeMillis() - aLambdaS16S1100100_17.j2, 0, numValueOf, message, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S1100100_17 aLambdaS16S1100100_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", (int) aLambdaS16S1100100_17.j2);
        creativeMobEvent.appendParam("sound_effect_picker_usage", aLambdaS16S1100100_17.s0);
        creativeMobEvent.appendParam("is_advanced_edit", 1);
        creativeMobEvent.appendParam("sound_effect_id", ((MusicBuzModel) aLambdaS16S1100100_17.l1).getMusic().getMid());
        creativeMobEvent.appendParam("sound_effect_name", ((MusicBuzModel) aLambdaS16S1100100_17.l1).getMusic().getMusicName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S1100100_17 aLambdaS16S1100100_17, Object obj) {
        List<C0U4G> items;
        int i;
        AVSearchChallengeList aVSearchChallengeListLIZ = C1333900kht.LIZ((SearchSugChallengeList) obj);
        HashtagStickerEditComponentV2 hashtagStickerEditComponentV2 = (HashtagStickerEditComponentV2) aLambdaS16S1100100_17.l1;
        String str = aLambdaS16S1100100_17.s0;
        long j = aLambdaS16S1100100_17.j2;
        if (aVSearchChallengeListLIZ != null) {
            hashtagStickerEditComponentV2.getClass();
            items = aVSearchChallengeListLIZ.getItems();
        } else {
            items = null;
        }
        ((ArrayList) hashtagStickerEditComponentV2.j).clear();
        new ArrayList();
        if (items != null && !items.isEmpty() && !aVSearchChallengeListLIZ.isDisabled()) {
            i = 1;
        } else {
            i = 0;
        }
        Lazy lazy = HashtagStickerMobUtils.LIZ;
        HashtagStickerMobUtils.LJ(i, str, hashtagStickerEditComponentV2.q);
        HashtagStickerMobUtils.LIZLLL(System.currentTimeMillis() - j, 1, null, null, Integer.valueOf(i));
        if (items != null && !items.isEmpty() && !aVSearchChallengeListLIZ.isDisabled()) {
            int size = items.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0U4G c0u4g = items.get(i2);
                if (c0u4g.LIZ().challengeName.length() < 16) {
                    C0U4F c0u4fLIZ = C0U4F.LIZ(c0u4g, true);
                    List<C0U4F> list = hashtagStickerEditComponentV2.j;
                    Intrinsics.checkNotNull(c0u4fLIZ);
                    ((ArrayList) list).add(c0u4fLIZ);
                }
            }
            hashtagStickerEditComponentV2.z0(CollectionsKt___CollectionsKt.toMutableList((Collection) hashtagStickerEditComponentV2.j), HashtagNetworkState.NoMore, 1);
        } else {
            hashtagStickerEditComponentV2.z0(new ArrayList(), HashtagNetworkState.Empty, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1100100_17 aLambdaS16S1100100_17, Object obj) {
        List<String> draftList;
        String musicId;
        boolean needLoadMusic;
        String poiId;
        String poiBackendType;
        String commentEnterFrom;
        String commentEnterMethod;
        String shootWay;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        PoiPhotoBottomTabModule poiPhotoBottomTabModule = (PoiPhotoBottomTabModule) aLambdaS16S1100100_17.l1;
        C680150QfK c680150QfK = poiPhotoBottomTabModule.n;
        KProperty<?>[] kPropertyArr = PoiPhotoBottomTabModule.u;
        PoiImageEditConfig poiImageEditConfig = ((PoiCreation) c680150QfK.getValue(poiPhotoBottomTabModule, kPropertyArr[9])).getPoiImageEditConfig();
        ILocalLifeService iLocalLifeServiceLocalLifeService = execute.localLifeService();
        FragmentActivity fragmentActivityLIZJ = ((PoiPhotoBottomTabModule) aLambdaS16S1100100_17.l1).LIZJ();
        PoiImageEditConfig.Builder builder = new PoiImageEditConfig.Builder();
        String[] strArr = new String[1];
        String str = aLambdaS16S1100100_17.s0;
        if (str == null) {
            str = "";
        }
        boolean skipEditPage = false;
        strArr[0] = str;
        builder.setImageList(CollectionsKt__CollectionsKt.arrayListOf(strArr));
        Map<String, ? extends Object> logParams = null;
        if (poiImageEditConfig != null) {
            draftList = poiImageEditConfig.getDraftList();
        } else {
            draftList = null;
        }
        builder.setDraftList(draftList);
        if (poiImageEditConfig != null) {
            musicId = poiImageEditConfig.getMusicId();
        } else {
            musicId = null;
        }
        builder.setMusicId(musicId);
        if (poiImageEditConfig != null) {
            needLoadMusic = poiImageEditConfig.getNeedLoadMusic();
        } else {
            needLoadMusic = true;
        }
        builder.needLoadMusic(needLoadMusic);
        builder.setCreationId(((PoiPhotoBottomTabModule) aLambdaS16S1100100_17.l1).LJFF().F);
        builder.setRequestCode(10008);
        if (poiImageEditConfig != null) {
            poiId = poiImageEditConfig.getPoiId();
        } else {
            poiId = null;
        }
        builder.setPoiId(poiId);
        if (poiImageEditConfig != null) {
            poiBackendType = poiImageEditConfig.getPoiBackendType();
        } else {
            poiBackendType = null;
        }
        builder.setPoiBackendType(poiBackendType);
        builder.setEnterFrom("comment_shoot_page");
        builder.setEnterMethod("shoot");
        if (poiImageEditConfig != null) {
            commentEnterFrom = poiImageEditConfig.getCommentEnterFrom();
        } else {
            commentEnterFrom = null;
        }
        builder.setCommentEnterFrom(commentEnterFrom);
        if (poiImageEditConfig != null) {
            commentEnterMethod = poiImageEditConfig.getCommentEnterMethod();
        } else {
            commentEnterMethod = null;
        }
        builder.setCommentEnterMethod(commentEnterMethod);
        if (poiImageEditConfig != null) {
            logParams = poiImageEditConfig.getLogParams();
        }
        builder.setLogParams(logParams);
        PoiPhotoBottomTabModule poiPhotoBottomTabModule2 = (PoiPhotoBottomTabModule) aLambdaS16S1100100_17.l1;
        PoiImageEditConfig poiImageEditConfig2 = ((PoiCreation) poiPhotoBottomTabModule2.n.getValue(poiPhotoBottomTabModule2, kPropertyArr[9])).getPoiImageEditConfig();
        if (poiImageEditConfig2 == null || (shootWay = poiImageEditConfig2.getShootWay()) == null || shootWay.length() <= 0) {
            shootWay = "comment_page";
        }
        builder.setShootWay(shootWay);
        builder.setContentSource("shoot");
        builder.setIsIncrement(true);
        builder.setStartTime(aLambdaS16S1100100_17.j2);
        builder.setTransferEditEventName("poi_comment_shoot_transfer_edit_status");
        if (poiImageEditConfig != null) {
            skipEditPage = poiImageEditConfig.getSkipEditPage();
        }
        builder.setSkipEditPage(skipEditPage);
        builder.setOnIntentReady(new ALambdaS847S0100000_16((PoiPhotoBottomTabModule) aLambdaS16S1100100_17.l1, 398));
        builder.setOnIntentFailure(new ALambdaS843S0100000_12((PoiPhotoBottomTabModule) aLambdaS16S1100100_17.l1, 284));
        iLocalLifeServiceLocalLifeService.openPoiImageEditingActivity(fragmentActivityLIZJ, builder.build());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1100100_17(PoiPhotoBottomTabModule poiPhotoBottomTabModule, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiPhotoBottomTabModule;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1100100_17(HashtagStickerEditComponentV2 hashtagStickerEditComponentV2, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = hashtagStickerEditComponentV2;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1100100_17(long j, String str, MusicBuzModel musicBuzModel, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.l1 = musicBuzModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1100100_17(long j, String str, AVMusic aVMusic, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.l1 = aVMusic;
    }
}
