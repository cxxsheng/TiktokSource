package kotlin.jvm.internal;

import X.AbstractC751550TTi;
import X.C0GHI;
import X.C0TEN;
import X.C718210Rzc;
import X.C744930T3w;
import X.C751560TTj;
import X.C756240Tel;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.applet.publish.AuthorPermission;
import com.ss.android.ugc.aweme.applet.publish.ExtraParam;
import com.ss.android.ugc.aweme.applet.publish.UploadVideo;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.DuetAndSharePermissionModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ALambdaS39S2100000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(ImageTemplateParams imageTemplateParams, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = imageTemplateParams;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(CreationData creationData, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(String str, Activity activity, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = activity;
        this.s0 = str2;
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
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        UnifyEditorMobHelper.LJIILLIIL((CreationData) aLambdaS39S2100000_18.l2, creativeMobEvent);
        creativeMobEvent.appendParam("material_type", aLambdaS39S2100000_18.s1);
        creativeMobEvent.appendParam("material_duration", aLambdaS39S2100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS39S2100000_18.l2).getExtraData());
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS39S2100000_18.s1);
        creativeMobEvent.appendParam("click_type", aLambdaS39S2100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS39S2100000_18.l2).getExtraData());
        creativeMobEvent.appendParam("tab_name", aLambdaS39S2100000_18.s1);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS39S2100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS39S2100000_18.l2).getExtraData());
        creativeMobEvent.appendParam("tab_name", aLambdaS39S2100000_18.s1);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS39S2100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", "0");
        creativeMobEvent.appendParam("creation_id", aLambdaS39S2100000_18.s0);
        creativeMobEvent.appendParam("publish_net_id", aLambdaS39S2100000_18.s1);
        creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, ((C751560TTj) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LIZIZ);
        creativeMobEvent.appendParam("sdk_version", ((AbstractC751550TTi) aLambdaS39S2100000_18.l2).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS39S2100000_18.l2).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS39S2100000_18.s0);
        String str = aLambdaS39S2100000_18.s1;
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            eventMapBuilderLIZ.appendParam("is_with_content", str);
        }
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        DuxPopupNotice.Builder noticeShowHook = (DuxPopupNotice.Builder) obj;
        Intrinsics.checkNotNullParameter(noticeShowHook, "$this$noticeShowHook");
        noticeShowHook.setLeftTitle(aLambdaS39S2100000_18.s1);
        noticeShowHook.setRightTitle("查看");
        noticeShowHook.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(409));
        noticeShowHook.setDuration(8000L);
        noticeShowHook.setLeftIcon(R.drawable.__res_0x7f082d41);
        noticeShowHook.setPopViewClickAction(new ALambdaS143S1100000_18((Activity) aLambdaS39S2100000_18.l2, aLambdaS39S2100000_18.s0, 24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LightningMobKt.LIZ(it, C718210Rzc.LIZ(((AllowShareSettingItem) aLambdaS39S2100000_18.l2).LIZ), ((AllowShareSettingItem) aLambdaS39S2100000_18.l2).LJIILJJIL);
        it.appendParam("enter_method", "publishing");
        AllowShareSettingItem allowShareSettingItem = (AllowShareSettingItem) aLambdaS39S2100000_18.l2;
        String str2 = aLambdaS39S2100000_18.s0;
        allowShareSettingItem.getClass();
        String str3 = "private";
        if (Intrinsics.areEqual("3", str2)) {
            str = "friends";
        } else if (Intrinsics.areEqual(ProfileManager.VERSION, str2)) {
            str = "private";
        } else {
            str = "public";
        }
        it.appendParam("from_status", str);
        AllowShareSettingItem allowShareSettingItem2 = (AllowShareSettingItem) aLambdaS39S2100000_18.l2;
        String str4 = aLambdaS39S2100000_18.s1;
        allowShareSettingItem2.getClass();
        if (Intrinsics.areEqual("3", str4)) {
            str3 = "friends";
        } else if (!Intrinsics.areEqual(ProfileManager.VERSION, str4)) {
            str3 = "public";
        }
        it.appendParam("to_status", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C744930T3w) aLambdaS39S2100000_18.l2).LIZ(it);
        it.appendParam("enter_method", "publishing");
        C744930T3w c744930T3w = (C744930T3w) aLambdaS39S2100000_18.l2;
        String str2 = aLambdaS39S2100000_18.s0;
        c744930T3w.getClass();
        String str3 = "private";
        if (Intrinsics.areEqual(str2, "3")) {
            str = "friends";
        } else if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
            str = "private";
        } else {
            str = "public";
        }
        it.appendParam("from_status", str);
        C744930T3w c744930T3w2 = (C744930T3w) aLambdaS39S2100000_18.l2;
        String str4 = aLambdaS39S2100000_18.s1;
        c744930T3w2.getClass();
        if (Intrinsics.areEqual(str4, "3")) {
            str3 = "friends";
        } else if (!Intrinsics.areEqual(str4, ProfileManager.VERSION)) {
            str3 = "public";
        }
        it.appendParam("to_status", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuetAndSharePermissionModel duetAndSharePermissionModel = (DuetAndSharePermissionModel) aLambdaS39S2100000_18.l2;
        LightningMobKt.LIZ(it, duetAndSharePermissionModel.shortVideoContext, duetAndSharePermissionModel.LJFF());
        it.appendParam("enter_method", "publishing");
        DuetAndSharePermissionModel duetAndSharePermissionModel2 = (DuetAndSharePermissionModel) aLambdaS39S2100000_18.l2;
        String str = aLambdaS39S2100000_18.s0;
        duetAndSharePermissionModel2.getClass();
        it.appendParam("from_status", DuetAndSharePermissionModel.LIZLLL(str));
        DuetAndSharePermissionModel duetAndSharePermissionModel3 = (DuetAndSharePermissionModel) aLambdaS39S2100000_18.l2;
        String str2 = aLambdaS39S2100000_18.s1;
        duetAndSharePermissionModel3.getClass();
        it.appendParam("to_status", DuetAndSharePermissionModel.LIZLLL(str2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuetAndSharePermissionModel duetAndSharePermissionModel = (DuetAndSharePermissionModel) aLambdaS39S2100000_18.l2;
        LightningMobKt.LIZ(it, duetAndSharePermissionModel.shortVideoContext, duetAndSharePermissionModel.LJFF());
        it.appendParam("enter_method", "publishing");
        DuetAndSharePermissionModel duetAndSharePermissionModel2 = (DuetAndSharePermissionModel) aLambdaS39S2100000_18.l2;
        String str = aLambdaS39S2100000_18.s0;
        duetAndSharePermissionModel2.getClass();
        it.appendParam("from_status", DuetAndSharePermissionModel.LIZLLL(str));
        DuetAndSharePermissionModel duetAndSharePermissionModel3 = (DuetAndSharePermissionModel) aLambdaS39S2100000_18.l2;
        String str2 = aLambdaS39S2100000_18.s1;
        duetAndSharePermissionModel3.getClass();
        it.appendParam("to_status", DuetAndSharePermissionModel.LIZLLL(str2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((PublishData) aLambdaS39S2100000_18.l2).getCreationId());
        creativeMobEvent.appendParam("shoot_way", C718210Rzc.LIZ((PublishData) aLambdaS39S2100000_18.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_method", C718210Rzc.LIZ((PublishData) aLambdaS39S2100000_18.l2).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("content_type", C0TEN.LJII((PublishData) aLambdaS39S2100000_18.l2));
        if (((PublishData) aLambdaS39S2100000_18.l2).getBusinessType().LIZIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_reedit", str);
        creativeMobEvent.appendParam("enter_from", aLambdaS39S2100000_18.s0);
        creativeMobEvent.appendParam("is_grey", aLambdaS39S2100000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LightningMobKt.LIZ(it, C718210Rzc.LIZ(((AllowDuetSettingItem) aLambdaS39S2100000_18.l2).LIZ), ((AllowDuetSettingItem) aLambdaS39S2100000_18.l2).LJIILJJIL);
        it.appendParam("enter_method", "publishing");
        AllowDuetSettingItem allowDuetSettingItem = (AllowDuetSettingItem) aLambdaS39S2100000_18.l2;
        String str2 = aLambdaS39S2100000_18.s0;
        allowDuetSettingItem.getClass();
        String str3 = "private";
        if (Intrinsics.areEqual("3", str2)) {
            str = "friends";
        } else if (Intrinsics.areEqual(ProfileManager.VERSION, str2)) {
            str = "private";
        } else {
            str = "public";
        }
        it.appendParam("from_status", str);
        AllowDuetSettingItem allowDuetSettingItem2 = (AllowDuetSettingItem) aLambdaS39S2100000_18.l2;
        String str4 = aLambdaS39S2100000_18.s1;
        allowDuetSettingItem2.getClass();
        if (Intrinsics.areEqual("3", str4)) {
            str3 = "friends";
        } else if (!Intrinsics.areEqual(ProfileManager.VERSION, str4)) {
            str3 = "public";
        }
        it.appendParam("to_status", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        IIMMainProxy imMainProxy;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String innerPushEnterFrom = aLambdaS39S2100000_18.s0;
        if (innerPushEnterFrom == null && ((imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy()) == null || (innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom()) == null)) {
            innerPushEnterFrom = "others";
        }
        creativeMobEvent.appendParam("enter_from", innerPushEnterFrom);
        creativeMobEvent.appendParam("click_position", aLambdaS39S2100000_18.s1);
        AbstractC751550TTi abstractC751550TTi = (AbstractC751550TTi) aLambdaS39S2100000_18.l2;
        if (abstractC751550TTi instanceof C756240Tel) {
            creativeMobEvent.appendParam("exit_result", "success");
            creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, String.valueOf(((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LIZJ));
            creativeMobEvent.appendParam("exit_dur_s", (System.currentTimeMillis() - ((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LIZIZ) / 1000);
            creativeMobEvent.appendParam("lost_status", ((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LJII);
        } else if (abstractC751550TTi instanceof C751560TTj) {
            creativeMobEvent.appendParam("exit_result", "failed");
            creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, ((C751560TTj) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LIZIZ);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", ProfileManager.VERSION);
        creativeMobEvent.appendParam("creation_id", aLambdaS39S2100000_18.s0);
        creativeMobEvent.appendParam("publish_net_id", aLambdaS39S2100000_18.s1);
        creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, String.valueOf(((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LIZJ));
        creativeMobEvent.appendParam("sdk_version", ((AbstractC751550TTi) aLambdaS39S2100000_18.l2).LIZ);
        creativeMobEvent.appendParam("times", ((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LIZIZ);
        creativeMobEvent.appendParam("lost_importance", ((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LIZLLL);
        creativeMobEvent.appendParam("lost_status", ((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LJII);
        creativeMobEvent.appendParam("lost_description", String.valueOf(((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LJ));
        creativeMobEvent.appendParam("lost_pss", ((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LJFF);
        creativeMobEvent.appendParam("lost_rss", ((C756240Tel) ((AbstractC751550TTi) aLambdaS39S2100000_18.l2)).LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S2100000_18 aLambdaS39S2100000_18, Object obj) {
        Boolean boolValueOf;
        boolean z;
        Double dValueOf;
        UploadVideo uploadVideo;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        try {
            Bundle bundle = ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).C;
            Intrinsics.checkNotNull(bundle);
            String string = bundle.getString("key_extra_string_info", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            JSONObject jSONObject = new JSONObject(string);
            creativeMobEvent.appendParam("xigua_uid", JSONObjectProtectorUtils.getString(jSONObject, "xigua_uid"));
            creativeMobEvent.appendParam("douyin_uid", JSONObjectProtectorUtils.getString(jSONObject, "douyin_uid"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$recordClickPublishFromEdit$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C0GHI.LIZIZ, e);
        }
        AuthorPermission authorPermission = ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).vV().getAuthorPermission();
        String title = null;
        if (authorPermission != null) {
            boolValueOf = Boolean.valueOf(authorPermission.isVideoExclusive());
        } else {
            boolValueOf = null;
        }
        creativeMobEvent.appendParam("is_exclusive", boolValueOf);
        creativeMobEvent.appendParam("tab_name", "creation_center");
        creativeMobEvent.appendParam("video_status", "published");
        ExtraParam extra_param = ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).vV().getExtra_param();
        int i = 1;
        if (extra_param != null && extra_param.isLandScape()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            creativeMobEvent.appendParam("video_screen_type", "landscape");
        } else {
            creativeMobEvent.appendParam("video_screen_type", "vertical");
        }
        ExtraParam extra_param2 = ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).vV().getExtra_param();
        if (extra_param2 != null && (uploadVideo = extra_param2.getUploadVideo()) != null) {
            dValueOf = Double.valueOf(uploadVideo.getDuration());
        } else {
            dValueOf = null;
        }
        creativeMobEvent.appendParam("total_video_time", dValueOf);
        creativeMobEvent.appendParam("cover_type", ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).A);
        String string2 = ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).xV().getMEditText().getText().toString();
        ExtraParam extra_param3 = ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).vV().getExtra_param();
        if (extra_param3 != null) {
            title = extra_param3.getTitle();
        }
        if (Intrinsics.areEqual(string2, title)) {
            creativeMobEvent.appendParam("title_edit", "no_edit");
        } else {
            creativeMobEvent.appendParam("title_edit", "edited");
        }
        creativeMobEvent.appendParam("stay_time", System.currentTimeMillis() - ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).z);
        if (((XiguaPublishFragment) aLambdaS39S2100000_18.l2).FV().getMSwitch().getVisibility() == 8) {
            creativeMobEvent.appendParam("is_video_original", 2);
        } else if (((XiguaPublishFragment) aLambdaS39S2100000_18.l2).FV().getMSwitch().isChecked()) {
            creativeMobEvent.appendParam("is_video_original", 1);
        } else {
            creativeMobEvent.appendParam("is_video_original", 0);
        }
        if (!((XiguaPublishFragment) aLambdaS39S2100000_18.l2).AV().getMSwitch().isChecked()) {
            creativeMobEvent.appendParam("is_video_exclusive", 0);
        } else {
            creativeMobEvent.appendParam("is_video_exclusive", 1);
        }
        ExtraParam extra_param4 = ((XiguaPublishFragment) aLambdaS39S2100000_18.l2).vV().getExtra_param();
        if (extra_param4 != null && extra_param4.isRewardProject()) {
            i = 2;
        }
        creativeMobEvent.appendParam("incentive_user", i);
        if (Intrinsics.areEqual("micro_app_my_video_publish_result", aLambdaS39S2100000_18.s0)) {
            creativeMobEvent.appendParam("result", aLambdaS39S2100000_18.s1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(AllowShareSettingItem allowShareSettingItem, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = allowShareSettingItem;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(C744930T3w c744930T3w, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c744930T3w;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(DuetAndSharePermissionModel duetAndSharePermissionModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = duetAndSharePermissionModel;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(PublishData publishData, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = publishData;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(AllowDuetSettingItem allowDuetSettingItem, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = allowDuetSettingItem;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(ChapterMob chapterMob, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = chapterMob;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(XiguaPublishFragment xiguaPublishFragment, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = xiguaPublishFragment;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S2100000_18(String str, String str2, AbstractC751550TTi abstractC751550TTi, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = abstractC751550TTi;
    }
}
