package kotlin.jvm.internal;

import X.C759160TjT;
import X.InterfaceC1379550ltW;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS0S6211000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i9;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public boolean z8;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S6211000_29 aLambdaS0S6211000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().LJIIIIZZ()) {
            creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        } else {
            creativeMobEvent.appendParam("enter_from", "video_edit_page");
        }
        creativeMobEvent.appendParam("tab_name", aLambdaS0S6211000_29.s4);
        creativeMobEvent.appendParam("sticker_type", aLambdaS0S6211000_29.s5);
        String str = "custom";
        if (!TextUtils.equals(aLambdaS0S6211000_29.s5, "custom")) {
            str = aLambdaS0S6211000_29.s1;
        }
        creativeMobEvent.appendParam("sticker_select_from", str);
        creativeMobEvent.appendParam("creation_id", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getEditContextModel().getCreationId());
        String str2 = aLambdaS0S6211000_29.s0;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("prop_id", str2);
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getEditReportModel().getContentType());
        creativeMobEvent.appendParam("scene_id", 1002);
        creativeMobEvent.appendParam("creation_id", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("category_name", "sticker");
        creativeMobEvent.appendParam("content_type", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getContentType());
        creativeMobEvent.appendParam("content_source", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getContentSource());
        creativeMobEvent.appendParam("enter_method", "click");
        creativeMobEvent.appendParam("draft_id", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("after_search", aLambdaS0S6211000_29.z8 ? 1 : 0);
        creativeMobEvent.appendParam("impr_position", aLambdaS0S6211000_29.i9);
        creativeMobEvent.appendParam("music_id", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().getMusicId());
        creativeMobEvent.appendParam("is_multi_content", ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().LIZ());
        String str3 = aLambdaS0S6211000_29.s2;
        if (str3 != null) {
            creativeMobEvent.appendParam("sub_tab_name", str3);
        }
        EditStickerPanelMobHelperKt.LIZ(aLambdaS0S6211000_29.s5, ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().LJ(), creativeMobEvent);
        String str4 = aLambdaS0S6211000_29.s3;
        if (str4 != null && !TextUtils.isEmpty(str4)) {
            creativeMobEvent.appendParam("tab_id", aLambdaS0S6211000_29.s3);
        }
        creativeMobEvent.appendParam("is_emoji_sticker", C759160TjT.LIZLLL((Boolean) aLambdaS0S6211000_29.l6) ? 1 : 0);
        creativeMobEvent.appendParam("prop_content_type", "sticker");
        ((StickerPanelMobComponent) aLambdaS0S6211000_29.l7).getDataProvider().LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S6211000_29 aLambdaS0S6211000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).LJIIIIZZ()) {
            creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        } else {
            creativeMobEvent.appendParam("enter_from", "video_edit_page");
        }
        creativeMobEvent.appendParam("tab_name", aLambdaS0S6211000_29.s4);
        creativeMobEvent.appendParam("sticker_type", aLambdaS0S6211000_29.s5);
        String str = "custom";
        if (!TextUtils.equals(aLambdaS0S6211000_29.s5, "custom")) {
            str = aLambdaS0S6211000_29.s1;
        }
        creativeMobEvent.appendParam("sticker_select_from", str);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getEditContextModel().getCreationId());
        String str2 = aLambdaS0S6211000_29.s0;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("prop_id", str2);
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getEditReportModel().getContentType());
        creativeMobEvent.appendParam("scene_id", 1002);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("category_name", "sticker");
        creativeMobEvent.appendParam("content_type", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getContentSource());
        creativeMobEvent.appendParam("enter_method", "click");
        creativeMobEvent.appendParam("draft_id", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("after_search", aLambdaS0S6211000_29.z8 ? 1 : 0);
        creativeMobEvent.appendParam("impr_position", aLambdaS0S6211000_29.i9);
        creativeMobEvent.appendParam("music_id", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).getMusicId());
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).LIZ());
        String str3 = aLambdaS0S6211000_29.s2;
        if (str3 != null) {
            creativeMobEvent.appendParam("sub_tab_name", str3);
        }
        EditStickerPanelMobHelperKt.LIZ(aLambdaS0S6211000_29.s5, ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).LJ(), creativeMobEvent);
        String str4 = aLambdaS0S6211000_29.s3;
        if (str4 != null && !TextUtils.isEmpty(str4)) {
            creativeMobEvent.appendParam("tab_id", aLambdaS0S6211000_29.s3);
        }
        creativeMobEvent.appendParam("is_emoji_sticker", C759160TjT.LIZLLL((Boolean) aLambdaS0S6211000_29.l7) ? 1 : 0);
        creativeMobEvent.appendParam("prop_content_type", "sticker");
        ((InterfaceC1379550ltW) aLambdaS0S6211000_29.l6).LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S6211000_29(InterfaceC1379550ltW interfaceC1379550ltW, String str, String str2, String str3, String str4, boolean z, int i, String str5, String str6, Boolean bool, int i2) {
        super(1);
        this.$t = i2;
        this.l6 = interfaceC1379550ltW;
        this.s4 = str;
        this.s5 = str2;
        this.s1 = str3;
        this.s0 = str4;
        this.z8 = z;
        this.i9 = i;
        this.s2 = str5;
        this.s3 = str6;
        this.l7 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S6211000_29(StickerPanelMobComponent stickerPanelMobComponent, String str, String str2, String str3, String str4, boolean z, int i, String str5, String str6, Boolean bool, int i2) {
        super(1);
        this.$t = i2;
        this.l7 = stickerPanelMobComponent;
        this.s4 = str;
        this.s5 = str2;
        this.s1 = str3;
        this.s0 = str4;
        this.z8 = z;
        this.i9 = i;
        this.s2 = str5;
        this.s3 = str6;
        this.l6 = bool;
    }
}
