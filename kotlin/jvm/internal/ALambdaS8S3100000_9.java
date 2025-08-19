package kotlin.jvm.internal;

import X.C418540GMn;
import X.C711530Roq;
import X.InterfaceC1379550ltW;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS8S3100000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(CoCreateMobParam coCreateMobParam, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = coCreateMobParam;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
    }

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        save.setOnPreSave(new AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1(aLambdaS8S3100000_9.s1, aLambdaS8S3100000_9.s2, (Effect) aLambdaS8S3100000_9.l3, aLambdaS8S3100000_9.s0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        Map<String, String> linkedHashMap;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS8S3100000_9.s2);
        bizData.setCreationId(aLambdaS8S3100000_9.s0);
        bizData.setEnterFrom("mv_page");
        String trackingParams = ((HalfMovieDetailFragment) aLambdaS8S3100000_9.l3).getTrackingParams();
        if (trackingParams == null || (linkedHashMap = ((HalfMovieDetailFragment) aLambdaS8S3100000_9.l3).toMutableMap(trackingParams)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        bizData.setCoreTrackParams(linkedHashMap);
        bizData.mainShoot(new ALambdaS79S1000000_28(aLambdaS8S3100000_9.s1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[7];
        String str = ((CoCreateMobParam) aLambdaS8S3100000_9.l3).c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("creation_id", str);
        String str3 = ((CoCreateMobParam) aLambdaS8S3100000_9.l3).b;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", str3);
        String str4 = ((CoCreateMobParam) aLambdaS8S3100000_9.l3).d;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("content_type", str4);
        String str5 = ((CoCreateMobParam) aLambdaS8S3100000_9.l3).a;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[3] = TuplesKt.to("enter_from", str2);
        pairArr[4] = TuplesKt.to("to_user_id", aLambdaS8S3100000_9.s2);
        pairArr[5] = TuplesKt.to("from_status", aLambdaS8S3100000_9.s0);
        pairArr[6] = TuplesKt.to("to_status", aLambdaS8S3100000_9.s1);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        String contentType;
        String strMvTypeStr;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS8S3100000_9.s2);
        creativeMobEvent.appendParam("mv_source", aLambdaS8S3100000_9.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS8S3100000_9.s0);
        NewMvItem newMvItem = (NewMvItem) aLambdaS8S3100000_9.l3;
        Long lValueOf = null;
        if (newMvItem != null) {
            contentType = newMvItem.getContentType();
        } else {
            contentType = null;
        }
        creativeMobEvent.appendParam("content_type", contentType);
        NewMvItem newMvItem2 = (NewMvItem) aLambdaS8S3100000_9.l3;
        if (newMvItem2 != null) {
            strMvTypeStr = newMvItem2.mvTypeStr();
        } else {
            strMvTypeStr = null;
        }
        creativeMobEvent.appendParam("mv_type", strMvTypeStr);
        NewMvItem newMvItem3 = (NewMvItem) aLambdaS8S3100000_9.l3;
        if (newMvItem3 != null && newMvItem3.isJianying()) {
            creativeMobEvent.appendParam("jianying_mv_id", ((NewMvItem) aLambdaS8S3100000_9.l3).getId());
        } else {
            NewMvItem newMvItem4 = (NewMvItem) aLambdaS8S3100000_9.l3;
            if (newMvItem4 != null) {
                lValueOf = Long.valueOf(newMvItem4.getId());
            }
            creativeMobEvent.appendParam("mv_id", lValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS8S3100000_9.s1);
        creativeMobEvent.appendParam("sticker_type", aLambdaS8S3100000_9.s2);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC1379550ltW) aLambdaS8S3100000_9.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS8S3100000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC1379550ltW) aLambdaS8S3100000_9.l3).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC1379550ltW) aLambdaS8S3100000_9.l3).getContentSource());
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC1379550ltW) aLambdaS8S3100000_9.l3).LIZ());
        creativeMobEvent.appendParam("prop_id", aLambdaS8S3100000_9.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        String strLJIIJ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS8S3100000_9.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS8S3100000_9.s2);
        creativeMobEvent.appendParam("prop_id", aLambdaS8S3100000_9.s1);
        Effect effect = (Effect) aLambdaS8S3100000_9.l3;
        Boolean boolValueOf = null;
        if (effect != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect);
        } else {
            strLJIIJ = null;
        }
        creativeMobEvent.appendParam("aigc_type", strLJIIJ);
        Effect effect2 = (Effect) aLambdaS8S3100000_9.l3;
        if (effect2 != null) {
            boolValueOf = Boolean.valueOf(C418540GMn.LJJJLZIJ(effect2));
        }
        creativeMobEvent.appendParam("is_multi_content", boolValueOf);
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C711530Roq mediaCount = ((CreationData) aLambdaS8S3100000_9.l3).getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS8S3100000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS8S3100000_9.l3));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS8S3100000_9.l3));
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        String str = aLambdaS8S3100000_9.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        String str3 = aLambdaS8S3100000_9.s1;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("template_name", str3);
        String str4 = aLambdaS8S3100000_9.s2;
        if (str4 != null) {
            str2 = str4;
        }
        creativeMobEvent.appendParam("template_type", str2);
        creativeMobEvent.appendParam("type", "cutout_template");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("is_success", aLambdaS8S3100000_9.s2);
        pairArr[1] = TuplesKt.to("is_load_more", aLambdaS8S3100000_9.s1);
        String str5 = aLambdaS8S3100000_9.s0;
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        pairArr[2] = TuplesKt.to("error_info", str5);
        CoCreateMobParam coCreateMobParam = (CoCreateMobParam) aLambdaS8S3100000_9.l3;
        if (coCreateMobParam == null || (str = coCreateMobParam.c) == null) {
            str = "";
        }
        pairArr[3] = TuplesKt.to("creation_id", str);
        CoCreateMobParam coCreateMobParam2 = (CoCreateMobParam) aLambdaS8S3100000_9.l3;
        if (coCreateMobParam2 == null || (str2 = coCreateMobParam2.b) == null) {
            str2 = "";
        }
        pairArr[4] = TuplesKt.to("shoot_way", str2);
        CoCreateMobParam coCreateMobParam3 = (CoCreateMobParam) aLambdaS8S3100000_9.l3;
        if (coCreateMobParam3 == null || (str3 = coCreateMobParam3.d) == null) {
            str3 = "";
        }
        pairArr[5] = TuplesKt.to("content_type", str3);
        CoCreateMobParam coCreateMobParam4 = (CoCreateMobParam) aLambdaS8S3100000_9.l3;
        if (coCreateMobParam4 != null && (str4 = coCreateMobParam4.a) != null) {
            str6 = str4;
        }
        pairArr[6] = TuplesKt.to("enter_from", str6);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS8S3100000_9 aLambdaS8S3100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tab_name", aLambdaS8S3100000_9.s1);
        creativeMobEvent.appendParam("sticker_type", aLambdaS8S3100000_9.s2);
        creativeMobEvent.appendParam("creation_id", ((StickerPanelMobComponent) aLambdaS8S3100000_9.l3).getDataProvider().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS8S3100000_9.l3).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((StickerPanelMobComponent) aLambdaS8S3100000_9.l3).getDataProvider().getContentType());
        creativeMobEvent.appendParam("content_source", ((StickerPanelMobComponent) aLambdaS8S3100000_9.l3).getDataProvider().getContentSource());
        creativeMobEvent.appendParam("is_multi_content", ((StickerPanelMobComponent) aLambdaS8S3100000_9.l3).getDataProvider().LIZ());
        creativeMobEvent.appendParam("prop_id", aLambdaS8S3100000_9.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(String str, String str2, StickerPanelMobComponent stickerPanelMobComponent, String str3, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.l3 = stickerPanelMobComponent;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(String str, String str2, InterfaceC1379550ltW interfaceC1379550ltW, String str3, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.l3 = interfaceC1379550ltW;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(String str, String str2, String str3, NewMvItem newMvItem, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s1 = str2;
        this.s0 = str3;
        this.l3 = newMvItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(String str, String str2, Effect effect, String str3, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.l3 = effect;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(String str, String str2, HalfMovieDetailFragment halfMovieDetailFragment, String str3, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.l3 = halfMovieDetailFragment;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(String str, String str2, String str3, CoCreateMobParam coCreateMobParam, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.s1 = str2;
        this.s0 = str3;
        this.l3 = coCreateMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(String str, String str2, String str3, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
        this.l3 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3100000_9(CreationData creationData, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = creationData;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
