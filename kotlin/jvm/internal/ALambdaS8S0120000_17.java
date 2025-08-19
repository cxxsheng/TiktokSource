package kotlin.jvm.internal;

import X.C0SQN;
import X.C0SSD;
import X.C0T3S;
import X.C724450SNc;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS8S0120000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S0120000_17 aLambdaS8S0120000_17, Object obj) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS13S0220000_17((InfiniMusicPreloadComponent) aLambdaS8S0120000_17.l0, (InfiniMusicPreloadComponent) aLambdaS8S0120000_17.z1, aLambdaS8S0120000_17.z2, (boolean) obj, (List<String>) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0120000_17 aLambdaS8S0120000_17, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LIZ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LIZJ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LJFF);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        creativeMobEvent.appendParam("text_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LJ);
        boolean z = aLambdaS8S0120000_17.z2;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_text", str2);
        if (!aLambdaS8S0120000_17.z1) {
            str3 = "0";
        }
        creativeMobEvent.appendParam("is_time_set", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0120000_17 aLambdaS8S0120000_17, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LIZ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LIZJ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LJFF);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        creativeMobEvent.appendParam("text_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS8S0120000_17.l0).LJ);
        boolean z = aLambdaS8S0120000_17.z2;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_text", str2);
        if (!aLambdaS8S0120000_17.z1) {
            str3 = "0";
        }
        creativeMobEvent.appendParam("is_time_set", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0120000_17 aLambdaS8S0120000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel model = (VideoPublishEditModel) aLambdaS8S0120000_17.l0;
        boolean z = aLambdaS8S0120000_17.z2;
        boolean z2 = aLambdaS8S0120000_17.z1;
        Intrinsics.checkNotNullParameter(model, "model");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", model.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", model.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(model));
        eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(model));
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("is_diy_prop", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_text_reading", z2 ? 1 : 0);
        if (model.isTextMode) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        eventMapBuilderNewBuilder.appendParam("text_type", str);
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S0120000_17 aLambdaS8S0120000_17, Object obj) {
        C0SSD setState = (C0SSD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SSD.LIZ(setState, null, null, null, false, false, false, false, false, false, false, 0, false, null, null, null, null, null, null, null, null, null, new UIEvent(new C0SQN((C724450SNc) aLambdaS8S0120000_17.l0, aLambdaS8S0120000_17.z1, aLambdaS8S0120000_17.z2)), null, null, false, false, null, 534773759);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS8S0120000_17 aLambdaS8S0120000_17, Object obj) {
        boolean z;
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean boolValueOf = Boolean.valueOf(aLambdaS8S0120000_17.z1);
        Boolean boolValueOf2 = Boolean.valueOf(aLambdaS8S0120000_17.z1);
        Boolean boolValueOf3 = Boolean.valueOf(aLambdaS8S0120000_17.z1);
        if (aLambdaS8S0120000_17.z2 && !((InfiniEditTextPanelTopAreaComponent) aLambdaS8S0120000_17.l0).x0().gE()) {
            z = true;
        } else {
            z = false;
        }
        return C0T3S.LIZ(setState, null, null, null, boolValueOf, boolValueOf2, null, boolValueOf3, Boolean.valueOf(z), Boolean.valueOf(aLambdaS8S0120000_17.z1), Boolean.valueOf(aLambdaS8S0120000_17.z1), Boolean.valueOf(!aLambdaS8S0120000_17.z1), null, null, null, null, null, null, null, null, null, null, 67098711);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0120000_17 aLambdaS8S0120000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        IEditDataDelegate editData = (IEditDataDelegate) aLambdaS8S0120000_17.l0;
        boolean z = aLambdaS8S0120000_17.z2;
        boolean z2 = aLambdaS8S0120000_17.z1;
        Intrinsics.checkNotNullParameter(editData, "editData");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", editData.getShortVideoContext().getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", editData.getShortVideoContext().getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_type", editData.getMobData().getContentType());
        eventMapBuilderNewBuilder.appendParam("content_source", editData.getMobData().getContentSource());
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("is_diy_prop", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_text_reading", z2 ? 1 : 0);
        if (editData.LJLLILLLL().LJJI()) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        eventMapBuilderNewBuilder.appendParam("text_type", str);
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0120000_17(EditInfoStickerConfigure editInfoStickerConfigure, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = editInfoStickerConfigure;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0120000_17(C724450SNc c724450SNc, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c724450SNc;
        this.z1 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0120000_17(VideoPublishEditModel videoPublishEditModel, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0120000_17(InfiniMusicPreloadComponent infiniMusicPreloadComponent, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniMusicPreloadComponent;
        this.z1 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0120000_17(IEditDataDelegate iEditDataDelegate, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = iEditDataDelegate;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0120000_17(boolean z, boolean z2, InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.z2 = z2;
        this.l0 = infiniEditTextPanelTopAreaComponent;
    }
}
