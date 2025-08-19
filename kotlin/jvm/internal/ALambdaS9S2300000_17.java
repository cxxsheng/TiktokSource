package kotlin.jvm.internal;

import X.C677710QbO;
import X.C733600SjL;
import X.C759160TjT;
import X.InterfaceC737870SqE;
import X.InterfaceC738050SqW;
import X.InterfaceC744940T3x;
import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS9S2300000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S2300000_17 aLambdaS9S2300000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesPlayerMob.LIZ(creativeMobEvent, (Aweme) aLambdaS9S2300000_17.l2, (LaunchConfig) aLambdaS9S2300000_17.l4, (Context) aLambdaS9S2300000_17.l3);
        creativeMobEvent.appendParam("enter_from", aLambdaS9S2300000_17.s0);
        creativeMobEvent.appendParam("material_cnt", MemoriesDataCenter.LIZLLL(null).size());
        creativeMobEvent.appendParam("pos", MemoriesDataCenter.LJ + 1);
        String str = aLambdaS9S2300000_17.s1;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        if (ToolThemeVideoSupportTemplate.LIZIZ()) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S2300000_17 aLambdaS9S2300000_17, Object obj) {
        Triple<Integer, Integer, Integer> triple;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        String mvSource;
        String mvType;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InterfaceC737870SqE) aLambdaS9S2300000_17.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC737870SqE) aLambdaS9S2300000_17.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_method", aLambdaS9S2300000_17.s1);
        creativeMobEvent.appendParam("content_type", ((IEditDataDelegate) aLambdaS9S2300000_17.l2).getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((IEditDataDelegate) aLambdaS9S2300000_17.l2).getMobData().getContentSource());
        String str = aLambdaS9S2300000_17.s0;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        InterfaceC738050SqW interfaceC738050SqW = (InterfaceC738050SqW) aLambdaS9S2300000_17.l4;
        Boolean boolValueOf4 = null;
        if ((interfaceC738050SqW instanceof C733600SjL) && C759160TjT.LIZLLL(Boolean.valueOf(((C733600SjL) interfaceC738050SqW).L.LIZIZ.getInPixelTemplate()))) {
            StickerMobParams stickerMobParams = ((BaseSticker) ((InterfaceC738050SqW) aLambdaS9S2300000_17.l4)).i;
            if (stickerMobParams != null) {
                boolValueOf = Boolean.valueOf(stickerMobParams.getInTemplateListPage());
            } else {
                boolValueOf = null;
            }
            if (C759160TjT.LIZLLL(boolValueOf)) {
                creativeMobEvent.appendParam("enter_from", "template_detail_page");
            } else {
                creativeMobEvent.appendParam("enter_from", "video_edit_page");
            }
            StickerMobParams stickerMobParams2 = ((BaseSticker) ((InterfaceC738050SqW) aLambdaS9S2300000_17.l4)).i;
            if (stickerMobParams2 != null) {
                boolValueOf2 = Boolean.valueOf(stickerMobParams2.getInPixelTemplate());
            } else {
                boolValueOf2 = null;
            }
            creativeMobEvent.appendParam("is_pic_template", C759160TjT.LIZLLL(boolValueOf2) ? 1 : 0);
            StickerMobParams stickerMobParams3 = ((BaseSticker) ((InterfaceC738050SqW) aLambdaS9S2300000_17.l4)).i;
            if (stickerMobParams3 != null) {
                boolValueOf3 = Boolean.valueOf(stickerMobParams3.isMattingImage());
            } else {
                boolValueOf3 = null;
            }
            creativeMobEvent.appendParam("is_matting_image", boolValueOf3);
            StickerMobParams stickerMobParams4 = ((BaseSticker) ((InterfaceC738050SqW) aLambdaS9S2300000_17.l4)).i;
            if (stickerMobParams4 != null) {
                mvSource = stickerMobParams4.getMvSource();
            } else {
                mvSource = null;
            }
            creativeMobEvent.appendParam("mv_source", mvSource);
            StickerMobParams stickerMobParams5 = ((BaseSticker) ((InterfaceC738050SqW) aLambdaS9S2300000_17.l4)).i;
            if (stickerMobParams5 != null) {
                mvType = stickerMobParams5.getMvType();
            } else {
                mvType = null;
            }
            creativeMobEvent.appendParam("mv_type", mvType);
        }
        InterfaceC744940T3x interfaceC744940T3x = VideoEditPageMobHelper.LIZ;
        if (interfaceC744940T3x == null || (triple = interfaceC744940T3x.LJJIIJZLJL()) == null) {
            triple = new Triple<>(0, 0, 0);
        }
        int iIntValue = triple.getFirst().intValue();
        int iIntValue2 = triple.getSecond().intValue();
        InterfaceC744940T3x interfaceC744940T3x2 = VideoEditPageMobHelper.LIZ;
        if (interfaceC744940T3x2 != null) {
            boolValueOf4 = Boolean.valueOf(interfaceC744940T3x2.LJIJ());
        }
        creativeMobEvent.appendParam("is_draft", C759160TjT.LIZLLL(boolValueOf4) ? 1 : 0);
        creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(iIntValue, iIntValue2, 0));
        creativeMobEvent.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
        creativeMobEvent.appendParam("is_multi_content", ((IEditDataDelegate) aLambdaS9S2300000_17.l2).getMobData().LIZ());
        creativeMobEvent.appendParam("is_subtitle", 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S2300000_17(InterfaceC737870SqE interfaceC737870SqE, String str, IEditDataDelegate iEditDataDelegate, String str2, InterfaceC738050SqW interfaceC738050SqW, int i) {
        super(1);
        this.$t = i;
        this.l3 = interfaceC737870SqE;
        this.s1 = str;
        this.l2 = iEditDataDelegate;
        this.s0 = str2;
        this.l4 = interfaceC738050SqW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S2300000_17(Aweme aweme, LaunchConfig launchConfig, Context context, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = aweme;
        this.l4 = launchConfig;
        this.l3 = context;
        this.s0 = str;
        this.s1 = str2;
    }
}
