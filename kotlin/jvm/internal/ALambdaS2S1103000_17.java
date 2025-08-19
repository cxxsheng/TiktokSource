package kotlin.jvm.internal;

import X.C0TIK;
import X.C2268221DjV;
import X.C677710QbO;
import X.C711530Roq;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.settings.InfiniEditSettingsPanel;
import com.ss.android.ugc.gamora.editor.toolbar.EditPermissionModule;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS2S1103000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1103000_17 aLambdaS2S1103000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS2S1103000_17.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", aLambdaS2S1103000_17.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS2S1103000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("shoot_entrance", ((VideoPublishEditModel) aLambdaS2S1103000_17.l1).getEditReportModel().getStoryShootEntrance());
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS2S1103000_17.l1).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS2S1103000_17.l1));
        int i = 1;
        if (aLambdaS2S1103000_17.i4 + aLambdaS2S1103000_17.i3 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("route", ProfileManager.VERSION);
        creativeMobEvent.appendParam("original_resolution", EditPageModelExtension.LJ((VideoPublishEditModel) aLambdaS2S1103000_17.l1));
        creativeMobEvent.appendParam("click_pic_cnt", aLambdaS2S1103000_17.i2);
        if (((VideoPublishEditModel) aLambdaS2S1103000_17.l1).isEditAwemeMode()) {
            creativeMobEvent.appendParam("is_again_edit", ProfileManager.VERSION);
        } else {
            creativeMobEvent.appendParam("is_again_edit", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1103000_17 aLambdaS2S1103000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        String visiblePermissionDesc = privacyPermissionService.getVisiblePermissionDesc(aLambdaS2S1103000_17.i4, true, "public");
        String visiblePermissionDesc2 = privacyPermissionService.getVisiblePermissionDesc(aLambdaS2S1103000_17.i3, true, "public");
        creativeMobEvent.appendParam("creation_id", ((InfiniEditSettingsPanel) aLambdaS2S1103000_17.l1).LIZJ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InfiniEditSettingsPanel) aLambdaS2S1103000_17.l1).LIZJ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((InfiniEditSettingsPanel) aLambdaS2S1103000_17.l1).LIZJ.getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniEditSettingsPanel) aLambdaS2S1103000_17.l1).LIZJ));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("to_status", visiblePermissionDesc);
        creativeMobEvent.appendParam("from_status", visiblePermissionDesc2);
        creativeMobEvent.appendParam("enter_method", "publishing");
        C711530Roq mediaCount = ((InfiniEditSettingsPanel) aLambdaS2S1103000_17.l1).LIZIZ.getMediaCount();
        creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(mediaCount.LIZ, mediaCount.LIZIZ, mediaCount.LIZLLL));
        if (TextUtils.equals(aLambdaS2S1103000_17.s0, "auto")) {
            creativeMobEvent.appendParam("exit_method", aLambdaS2S1103000_17.s0);
        }
        if (aLambdaS2S1103000_17.i2 != -1) {
            C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
            Intrinsics.checkNotNull(currentUser);
            if (currentUser.LIZLLL()) {
                str = "off";
            } else {
                str = "on";
            }
            creativeMobEvent.appendParam("button_to_status_all", str);
        }
        creativeMobEvent.appendParam("is_minimalism", CreationReviewerExtKt.j0(((InfiniEditSettingsPanel) aLambdaS2S1103000_17.l1).LIZJ) ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S1103000_17 aLambdaS2S1103000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        String visiblePermissionDesc = privacyPermissionService.getVisiblePermissionDesc(aLambdaS2S1103000_17.i4, true, "public");
        String visiblePermissionDesc2 = privacyPermissionService.getVisiblePermissionDesc(aLambdaS2S1103000_17.i3, true, "public");
        creativeMobEvent.appendParam("creation_id", ((EditPermissionModule) aLambdaS2S1103000_17.l1).LIZIZ.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((EditPermissionModule) aLambdaS2S1103000_17.l1).LIZIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((EditPermissionModule) aLambdaS2S1103000_17.l1).LIZIZ.getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((EditPermissionModule) aLambdaS2S1103000_17.l1).LIZIZ));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("to_status", visiblePermissionDesc);
        creativeMobEvent.appendParam("from_status", visiblePermissionDesc2);
        creativeMobEvent.appendParam("enter_method", "publishing");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(((EditPermissionModule) aLambdaS2S1103000_17.l1).LIZIZ);
        creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(pairLJJLIIIJ.getFirst().intValue(), pairLJJLIIIJ.getSecond().intValue(), 0));
        creativeMobEvent.appendParam("is_minimalism", VideoPublishEditModelExt.LJJLIIIIJ(((EditPermissionModule) aLambdaS2S1103000_17.l1).LIZIZ) ? 1 : 0);
        if (TextUtils.equals(aLambdaS2S1103000_17.s0, "auto")) {
            creativeMobEvent.appendParam("exit_method", aLambdaS2S1103000_17.s0);
        }
        if (aLambdaS2S1103000_17.i2 != -1) {
            C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
            Intrinsics.checkNotNull(currentUser);
            if (currentUser.LIZLLL()) {
                str = "off";
            } else {
                str = "on";
            }
            creativeMobEvent.appendParam("button_to_status_all", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1103000_17(int i, int i2, InfiniEditSettingsPanel infiniEditSettingsPanel, String str, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.i4 = i;
        this.i3 = i2;
        this.l1 = infiniEditSettingsPanel;
        this.s0 = str;
        this.i2 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1103000_17(int i, int i2, EditPermissionModule editPermissionModule, String str, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.i4 = i;
        this.i3 = i2;
        this.l1 = editPermissionModule;
        this.s0 = str;
        this.i2 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S1103000_17(VideoPublishEditModel videoPublishEditModel, String str, int i, int i2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.i4 = i;
        this.i3 = i2;
        this.i2 = i3;
    }
}
