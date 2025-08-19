package kotlin.jvm.internal;

import X.C0T70;
import X.C544701xa;
import X.C692320Qyx;
import X.C757910ThS;
import X.InterfaceC383470Ety;
import X.InterfaceC688630Qt0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.shootmode.ShootModeManageComponent;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.mob.impl.AVExtraInfoHandlerMobHelper;
import com.ss.android.ugc.aweme.sticker.mob.impl.AVUploadPicStickerMobHelper;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS37S2100000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(VideoPublishEditModel videoPublishEditModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoPublishEditModel;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(String str, String str2, IEditDataDelegate iEditDataDelegate, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = iEditDataDelegate;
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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_msg", ((Throwable) aLambdaS37S2100000_16.l2).getMessage());
        creativeMobEvent.appendParam("key", aLambdaS37S2100000_16.s0);
        creativeMobEvent.appendParam("bytebench_config", aLambdaS37S2100000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "permission_enter");
        creativeMobEvent.appendParam("creation_id", aLambdaS37S2100000_16.s1);
        PerfStepMonitorAddParamHelperKt.LJI(creativeMobEvent, (EditReportModel) aLambdaS37S2100000_16.l2);
        C544701xa.LIZ(aLambdaS37S2100000_16.s0, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) it;
        ShootModeManageComponent shootModeManageComponent = (ShootModeManageComponent) aLambdaS37S2100000_16.l2;
        if (shootModeManageComponent.x0(shootModeManageComponent.getShortVideoContext(), aLambdaS37S2100000_16.s0, aLambdaS37S2100000_16.s1)) {
            interfaceC688630Qt0.Z6();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(((AVStickerMobHelper) aLambdaS37S2100000_16.l2).b, TuplesKt.to("panel_type", aLambdaS37S2100000_16.s0), TuplesKt.to("enter_method", aLambdaS37S2100000_16.s1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("shoot_way", ((AVUploadPicStickerMobHelper) aLambdaS37S2100000_16.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_method", aLambdaS37S2100000_16.s0);
        creativeMobEvent.appendParam("creation_id", ((AVUploadPicStickerMobHelper) aLambdaS37S2100000_16.l2).LIZ.F);
        creativeMobEvent.appendParam("prop_id", aLambdaS37S2100000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = CreativePermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", CreativePermissionMob.LIZIZ(aLambdaS37S2100000_16.s1));
        creativeMobEvent.appendParam("permission_type", aLambdaS37S2100000_16.s1);
        creativeMobEvent.appendParam("click_type", aLambdaS37S2100000_16.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        C0T70.LIZIZ(creativeMobEvent, "is_teen_mode", ProfileManager.VERSION, C692320Qyx.LIZ());
        Map map = (Map) aLambdaS37S2100000_16.l2;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                creativeMobEvent.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("reality_type", aLambdaS37S2100000_16.s1), TuplesKt.to("reality_type", aLambdaS37S2100000_16.s0), TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("reality_type", ScanMobHelper.LJI), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - ScanMobHelper.LIZJ)));
        Long l = (Long) aLambdaS37S2100000_16.l2;
        if (l != null) {
            mapMutableMapOf.put("reality_duration", String.valueOf(jCurrentTimeMillis - l.longValue()));
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        int i;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS37S2100000_16.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        FlashMobMobHelper.LIZIZ = str;
        String str2 = aLambdaS37S2100000_16.s1;
        if (str2 == null) {
            InteractStickerStruct flashMobStruct = ((IEditDataDelegate) aLambdaS37S2100000_16.l2).getShortVideoContext().getEditReportModel().getFlashMobStruct();
            if (flashMobStruct != null && (flashMobInfoStruct2 = flashMobStruct.flashMobInfo) != null) {
                str2 = flashMobInfoStruct2.text;
            } else {
                str2 = null;
            }
        }
        it.appendParam("flash_mob_title", str2);
        it.appendParam("shoot_enter_from", ((IEditDataDelegate) aLambdaS37S2100000_16.l2).getShortVideoContext().getEditReportModel().getShootEnterFrom());
        InteractStickerStruct flashMobStruct2 = ((IEditDataDelegate) aLambdaS37S2100000_16.l2).getShortVideoContext().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct2 != null && (flashMobInfoStruct = flashMobStruct2.flashMobInfo) != null) {
            i = flashMobInfoStruct.type;
        } else {
            i = 0;
        }
        it.appendParam("flash_mob_type", i);
        FlashMobMobHelper.LIZLLL(((IEditDataDelegate) aLambdaS37S2100000_16.l2).getShortVideoContext().getEditReportModel().getActivityMobJson(), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("prop_id", aLambdaS37S2100000_16.s1);
        String shootWay = ((AVExtraInfoHandlerMobHelper) aLambdaS37S2100000_16.l2).LIZ.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", shootWay);
        pairArr[2] = TuplesKt.to("carrier_type", aLambdaS37S2100000_16.s0);
        creativeMobEvent.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("prop_id", aLambdaS37S2100000_16.s1);
        String shootWay = ((AVExtraInfoHandlerMobHelper) aLambdaS37S2100000_16.l2).LIZ.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", shootWay);
        pairArr[2] = TuplesKt.to("carrier_type", aLambdaS37S2100000_16.s0);
        creativeMobEvent.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S2100000_16 aLambdaS37S2100000_16, Object obj) {
        Integer numValueOf;
        List<ImageEditBean> imageAlbumItems;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((VideoPublishEditModel) aLambdaS37S2100000_16.l2).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("poi_id", aLambdaS37S2100000_16.s1);
        creativeMobEvent.appendParam("poi_backend_type", aLambdaS37S2100000_16.s0);
        ImageAlbumData imageAlbumData = ((VideoPublishEditModel) aLambdaS37S2100000_16.l2).getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            numValueOf = Integer.valueOf(imageAlbumItems.size());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("pic_cnt", numValueOf);
        creativeMobEvent.appendParam("comment_enter_from", ((VideoPublishEditModel) aLambdaS37S2100000_16.l2).getEditReportModel().getCommentEnterFrom());
        creativeMobEvent.appendParam("comment_enter_method", ((VideoPublishEditModel) aLambdaS37S2100000_16.l2).getEditReportModel().getCommentEnterMethod());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS37S2100000_16.l2).getEditReportModel().getShootWay());
        MobUtilsKt.LJJJI((VideoPublishEditModel) aLambdaS37S2100000_16.l2, creativeMobEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(ShootModeManageComponent shootModeManageComponent, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = shootModeManageComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(AVStickerMobHelper aVStickerMobHelper, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = aVStickerMobHelper;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(Throwable th, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = th;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(String str, String str2, Long l, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(AVUploadPicStickerMobHelper aVUploadPicStickerMobHelper, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = aVUploadPicStickerMobHelper;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S2100000_16(String str, String str2, String str3, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(String str, AVExtraInfoHandlerMobHelper aVExtraInfoHandlerMobHelper, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = aVExtraInfoHandlerMobHelper;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S2100000_16(String str, EditReportModel editReportModel, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = editReportModel;
        this.s0 = str2;
    }
}
