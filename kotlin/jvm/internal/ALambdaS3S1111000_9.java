package kotlin.jvm.internal;

import X.InterfaceC1379550ltW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS3S1111000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public String s0;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1111000_9 aLambdaS3S1111000_9, Object obj) {
        String effectListString;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InfiniEditEffectData editPageEffectData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((CreationData) aLambdaS3S1111000_9.l1).getEditorData().getPackData())).getEditPageEffectData();
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = null;
        if (editPageEffectData != null) {
            editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
        }
        Pair[] pairArr = new Pair[5];
        String shootWay = ((CreationData) aLambdaS3S1111000_9.l1).getEditReportModel().getShootWay();
        String str2 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[0] = TuplesKt.to("shoot_way", shootWay);
        pairArr[1] = TuplesKt.to("enter_from", "video_edit_page");
        String str3 = aLambdaS3S1111000_9.s0;
        if (str3 != null && str3.length() != 0) {
            str2 = str3;
        } else if (editPageSlideEffectMobModel != null && (effectListString = editPageSlideEffectMobModel.getEffectListString()) != null) {
            str2 = effectListString;
        }
        pairArr[2] = TuplesKt.to("prop_id", str2);
        pairArr[3] = TuplesKt.to("impr_position", String.valueOf(aLambdaS3S1111000_9.i3));
        if (aLambdaS3S1111000_9.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[4] = TuplesKt.to("is_multi_style", str);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1111000_9 aLambdaS3S1111000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((StickerPanelMobComponent) aLambdaS3S1111000_9.l1).getDataProvider().LJIIIIZZ()) {
            creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        } else {
            creativeMobEvent.appendParam("enter_from", "video_edit_page");
        }
        creativeMobEvent.appendParam("tab_name", aLambdaS3S1111000_9.s0);
        creativeMobEvent.appendParam("impr_position", aLambdaS3S1111000_9.i3);
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS3S1111000_9.l1).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((StickerPanelMobComponent) aLambdaS3S1111000_9.l1).getDataProvider().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", ((StickerPanelMobComponent) aLambdaS3S1111000_9.l1).getDataProvider().getContentType());
        creativeMobEvent.appendParam("content_source", ((StickerPanelMobComponent) aLambdaS3S1111000_9.l1).getDataProvider().getContentSource());
        creativeMobEvent.appendParam("is_emoji_sticker", aLambdaS3S1111000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_multi_content", ((StickerPanelMobComponent) aLambdaS3S1111000_9.l1).getDataProvider().LIZ());
        ((StickerPanelMobComponent) aLambdaS3S1111000_9.l1).getDataProvider().LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S1111000_9 aLambdaS3S1111000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) aLambdaS3S1111000_9.l1);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS3S1111000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", aLambdaS3S1111000_9.s0);
        creativeMobEvent.appendParam("is_cover_adjust", aLambdaS3S1111000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS3S1111000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_entrance", ((VideoPublishEditModel) aLambdaS3S1111000_9.l1).getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS3S1111000_9.l1));
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS3S1111000_9.l1).getEditReportModel().getContentSource());
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("photo_source", ((VideoPublishEditModel) aLambdaS3S1111000_9.l1).getEditReportModel().getPhotoSource());
        creativeMobEvent.appendParam("pic_location", aLambdaS3S1111000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S1111000_9 aLambdaS3S1111000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((InterfaceC1379550ltW) aLambdaS3S1111000_9.l1).LJIIIIZZ()) {
            creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        } else {
            creativeMobEvent.appendParam("enter_from", "video_edit_page");
        }
        creativeMobEvent.appendParam("tab_name", aLambdaS3S1111000_9.s0);
        creativeMobEvent.appendParam("impr_position", aLambdaS3S1111000_9.i3);
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS3S1111000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InterfaceC1379550ltW) aLambdaS3S1111000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", ((InterfaceC1379550ltW) aLambdaS3S1111000_9.l1).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC1379550ltW) aLambdaS3S1111000_9.l1).getContentSource());
        creativeMobEvent.appendParam("is_emoji_sticker", aLambdaS3S1111000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC1379550ltW) aLambdaS3S1111000_9.l1).LIZ());
        ((InterfaceC1379550ltW) aLambdaS3S1111000_9.l1).LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1111000_9(CreationData creationData, String str, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = creationData;
        this.s0 = str;
        this.i3 = i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1111000_9(VideoPublishEditModel videoPublishEditModel, String str, boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.z2 = z;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1111000_9(StickerPanelMobComponent stickerPanelMobComponent, String str, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = stickerPanelMobComponent;
        this.s0 = str;
        this.i3 = i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1111000_9(InterfaceC1379550ltW interfaceC1379550ltW, String str, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = interfaceC1379550ltW;
        this.s0 = str;
        this.i3 = i;
        this.z2 = z;
    }
}
