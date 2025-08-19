package kotlin.jvm.internal;

import X.C1335190kjy;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.TrendsDetailToCapcutExperiment;
import com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig;
import com.ss.android.ugc.aweme.choosepopup.EventConfig;
import com.ss.android.ugc.aweme.choosepopup.ItemConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.template.AwemeTemplate;
import com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme;
import com.ss.android.ugc.aweme.music.model.template.MusicTemplateResponse;
import com.ss.android.ugc.aweme.music.model.template.UlikeMergedTemplateStruct;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS15S0401000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0401000_28 aLambdaS15S0401000_28, Object obj) {
        Music musicO2;
        String mid;
        boolean z;
        boolean z2;
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        UlikeMergedTemplateStruct ulikeMergedTemplateStruct = (UlikeMergedTemplateStruct) aLambdaS15S0401000_28.l0;
        String tagName = ((MusicTemplateResponse) aLambdaS15S0401000_28.l2).getTagName();
        if (tagName != null && (musicO2 = ((MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3).o2()) != null && (mid = musicO2.getMid()) != null) {
            Integer coverType = ((MusicTemplateResponse) aLambdaS15S0401000_28.l2).getCoverType();
            if (coverType != null && coverType.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            Integer collectTab = ((MusicTemplateResponse) aLambdaS15S0401000_28.l2).getCollectTab();
            if (collectTab != null && collectTab.intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            AwemeTemplate awemeTemplate = new AwemeTemplate(ulikeMergedTemplateStruct, tagName, mid, z, z2);
            MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS15S0401000_28.l1;
            awemeTemplate.setAwemeType(7600);
            awemeTemplate.setAid("");
            awemeTemplate.setRepostFromGroupId(musicDetailFragmentData.getAwemeId());
            MusicDetailInterestViewHolder musicDetailInterestViewHolder = (MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3;
            musicDetailInterestViewHolder.h.el1(musicDetailInterestViewHolder.a, (MDMusic) musicDetailInterestViewHolder.o2(), awemeTemplate, "mv_try", null);
            MusicDetailInterestViewHolder musicDetailInterestViewHolder2 = (MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3;
            MusicDetailFragmentData musicDetailFragmentData2 = (MusicDetailFragmentData) aLambdaS15S0401000_28.l1;
            int i = aLambdaS15S0401000_28.i4;
            Pair[] pairArr = new Pair[2];
            if (zBooleanValue) {
                str = "button";
            } else {
                str = "banner";
            }
            pairArr[0] = TuplesKt.to("position", str);
            pairArr[1] = TuplesKt.to("mv_id", ((MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3).n);
            musicDetailInterestViewHolder2.p2("trends_page_mimic_entrance_click", musicDetailFragmentData2, 4, i, MapsKt__MapsKt.mapOf(pairArr));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0401000_28 aLambdaS15S0401000_28, Object obj) {
        boolean z;
        Music musicO2;
        String mid;
        boolean z2;
        String authorUid;
        HashMap mapHashMapOf;
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MusicDetailInterestViewHolder musicDetailInterestViewHolder = (MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3;
        MaterialStruct materialStruct = (MaterialStruct) aLambdaS15S0401000_28.l0;
        MusicTemplateResponse musicTemplateResponse = (MusicTemplateResponse) aLambdaS15S0401000_28.l2;
        MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS15S0401000_28.l1;
        musicDetailInterestViewHolder.getClass();
        Lazy lazy = TrendsDetailToCapcutExperiment.LIZIZ;
        if (((C1335190kjy) lazy.getValue()).LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            CapcutPanelConfig capcutPanelConfig = new CapcutPanelConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new ItemConfig[]{new ItemConfig(null, null, "去剪映剪同款", null, null, null, new EventConfig("trends_page_middle_page_click", MusicDetailInterestViewHolder.m2(musicDetailFragmentData, materialStruct, "middle_page", "follow_jianying_publish")), "video_cut", MapsKt__MapsKt.mapOf(TuplesKt.to("template_model", materialStruct), TuplesKt.to("download_title", "下载剪映剪同款")), Integer.valueOf(R.drawable.__res_0x7f08414e), null), new ItemConfig(null, null, "音乐拍同款", null, musicDetailInterestViewHolder.q2(materialStruct, musicDetailFragmentData), null, new EventConfig("trends_page_middle_page_click", MusicDetailInterestViewHolder.m2(musicDetailFragmentData, materialStruct, "middle_page", "follow_music_publish")), null, null, Integer.valueOf(R.drawable.__res_0x7f080f0b), null)}), null, "jianying_mv_try", "取消", new EventConfig("trends_page_middle_page_show", MusicDetailInterestViewHolder.m2(musicDetailFragmentData, materialStruct, "middle_page", null)));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(musicDetailInterestViewHolder.a, "aweme://follow_shoot/choose_popup/capcut_panel");
            smartRouteBuildRoute.withParam("config", capcutPanelConfig);
            smartRouteBuildRoute.open();
        } else {
            String tagName = musicTemplateResponse.getTagName();
            if (tagName != null && (musicO2 = musicDetailInterestViewHolder.o2()) != null && (mid = musicO2.getMid()) != null) {
                Integer coverType = musicTemplateResponse.getCoverType();
                if (coverType != null && coverType.intValue() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Aweme aweme = musicDetailFragmentData.getAweme();
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                LvTemplateAweme lvTemplateAweme = new LvTemplateAweme(materialStruct, tagName, mid, z2, authorUid);
                lvTemplateAweme.setAwemeType(7600);
                lvTemplateAweme.setAid("");
                lvTemplateAweme.setRepostFromGroupId(musicDetailFragmentData.getAwemeId());
                if (((C1335190kjy) lazy.getValue()).LIZ() == 1) {
                    mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("follow_shoot_schema", musicDetailInterestViewHolder.q2(materialStruct, musicDetailFragmentData)));
                    mapHashMapOf.putAll(MusicDetailInterestViewHolder.m2(musicDetailFragmentData, materialStruct, "jianying_page", null));
                } else {
                    mapHashMapOf = null;
                }
                musicDetailInterestViewHolder.h.el1(musicDetailInterestViewHolder.a, (MDMusic) musicDetailInterestViewHolder.o2(), lvTemplateAweme, "jianying_mv_try", mapHashMapOf);
            }
        }
        MusicDetailInterestViewHolder musicDetailInterestViewHolder2 = (MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3;
        MusicDetailFragmentData musicDetailFragmentData2 = (MusicDetailFragmentData) aLambdaS15S0401000_28.l1;
        int i = aLambdaS15S0401000_28.i4;
        Pair[] pairArr = new Pair[3];
        if (zBooleanValue) {
            str = "button";
        } else {
            str = "banner";
        }
        pairArr[0] = TuplesKt.to("position", str);
        pairArr[1] = TuplesKt.to("mv_id", ((MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3).n);
        pairArr[2] = TuplesKt.to("jianying_mv_id", ((MusicDetailInterestViewHolder) aLambdaS15S0401000_28.l3).n);
        musicDetailInterestViewHolder2.p2("trends_page_mimic_entrance_click", musicDetailFragmentData2, 7, i, MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0401000_28(UlikeMergedTemplateStruct ulikeMergedTemplateStruct, MusicTemplateResponse musicTemplateResponse, MusicDetailInterestViewHolder musicDetailInterestViewHolder, MusicDetailFragmentData musicDetailFragmentData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ulikeMergedTemplateStruct;
        this.l2 = musicTemplateResponse;
        this.l3 = musicDetailInterestViewHolder;
        this.l1 = musicDetailFragmentData;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0401000_28(MusicDetailInterestViewHolder musicDetailInterestViewHolder, MaterialStruct materialStruct, MusicTemplateResponse musicTemplateResponse, MusicDetailFragmentData musicDetailFragmentData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = musicDetailInterestViewHolder;
        this.l0 = materialStruct;
        this.l2 = musicTemplateResponse;
        this.l1 = musicDetailFragmentData;
        this.i4 = i;
    }
}
