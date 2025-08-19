package kotlin.jvm.internal;

import X.AbstractC770040U2l;
import X.C0SZ4;
import X.C0T4Q;
import X.C0T4R;
import X.C0TLS;
import X.C2268221DjV;
import X.C428630Gkc;
import X.C679730Qee;
import X.C704590Rde;
import X.C718210Rzc;
import X.C733480Sj9;
import X.C744960T3z;
import X.C744990T4c;
import X.C745140T4r;
import X.C750150TNy;
import X.C751310TSk;
import X.C756030TeQ;
import X.C756090TeW;
import X.C763990TrG;
import X.InterfaceC428940Gl7;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import X.InterfaceC771610U8m;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.bytedance.wave.core.WaveNet;
import com.ss.android.ugc.aweme.apibean.AutoBindBasicCheckEnum;
import com.ss.android.ugc.aweme.apibean.SongLiteInfo;
import com.ss.android.ugc.aweme.apibean.StarAnchorInfoResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.model.BottomListItemType;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.imgtemplate.ExtraData;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.NoteStage;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.images.ImagesEditBeatSaveLocalEntrance;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.SaveSettingsChoicePanel;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DanmukuSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorDataManager;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBFloatField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBIntField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBLongField;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBTextField;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicAnchorComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicAnchorComponent$logLunaStarAnchorRequest$1;
import com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.view.DMTBottomListDialog;
import com.ss.android.ugc.aweme.wavepublish.normal.CompileBusinessMonitor;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ALambdaS143S1100000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(InterfaceC744940T3x interfaceC744940T3x, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC744940T3x;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(C751310TSk c751310TSk, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c751310TSk;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(InterfaceC771610U8m interfaceC771610U8m, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC771610U8m;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(AwemeDraft awemeDraft, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraft;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(ExtraData extraData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = extraData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(ImageTemplateParams imageTemplateParams, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageTemplateParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(AnchorTransData anchorTransData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorTransData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(CutVideoRootScene cutVideoRootScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = cutVideoRootScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(ChapterMob chapterMob, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = chapterMob;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(ImagesEditBeatSaveLocalEntrance imagesEditBeatSaveLocalEntrance, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imagesEditBeatSaveLocalEntrance;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishAdvancedSettingsPanelManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(PublishPrefMobComponent publishPrefMobComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishPrefMobComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(ImageEffect imageEffect, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageEffect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(InfiniWindowsPreviewApi infiniWindowsPreviewApi, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniWindowsPreviewApi;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(CompileBusinessMonitor compileBusinessMonitor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = compileBusinessMonitor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, AwemeDraft awemeDraft, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, NaviScene naviScene, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = naviScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, InfiniAudioModel infiniAudioModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = infiniAudioModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, SingleVideoPublishCoverComponent singleVideoPublishCoverComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = singleVideoPublishCoverComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, DBFloatField dBFloatField, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = dBFloatField;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, DBIntField dBIntField, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = dBIntField;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, DBLongField dBLongField, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = dBLongField;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, DBTextField dBTextField, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = dBTextField;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(String str, Object obj, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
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
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        ((Function2) aLambdaS143S1100000_18.l1).invoke(aLambdaS143S1100000_18.s0, (C0T4R) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        WaveNet it = (WaveNet) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WaveNet.LJFF(it, new C0TLS((VideoPublishEditModel) aLambdaS143S1100000_18.l1, aLambdaS143S1100000_18.s0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS143S1100000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS143S1100000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS143S1100000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS143S1100000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("toast_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS143S1100000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS143S1100000_18.l1).LIZ();
        eventMapBuilderLIZ.appendParam("action_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((PublishAdvancedSettingsPanelManager) aLambdaS143S1100000_18.l1).LIZ(creativeMobEvent);
        creativeMobEvent.appendParam("enter_from", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("enter_method", "privacy_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        contentValues.put(aLambdaS143S1100000_18.s0, ((DBFloatField) aLambdaS143S1100000_18.l1).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        contentValues.put(aLambdaS143S1100000_18.s0, ((DBIntField) aLambdaS143S1100000_18.l1).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        contentValues.put(aLambdaS143S1100000_18.s0, ((DBLongField) aLambdaS143S1100000_18.l1).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        contentValues.put(aLambdaS143S1100000_18.s0, ((DBTextField) aLambdaS143S1100000_18.l1).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS143S1100000_18.l1).getExtraData());
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS143S1100000_18.l1).getExtraData());
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, (ExtraData) aLambdaS143S1100000_18.l1);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS143S1100000_18.l1).getExtraData());
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS143S1100000_18.l1).getExtraData());
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS143S1100000_18.l1).getExtraData());
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS143S1100000_18.l1).getExtraData());
        creativeMobEvent.appendParam("music_id", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        List<CKGenericTemplateModel> list = (List) obj;
        ((InterfaceC771610U8m) aLambdaS143S1100000_18.l1).onSuccess(list);
        String str = aLambdaS143S1100000_18.s0;
        if (str != null) {
            NoteMobUtils.LJJJJLI(NoteStage.LOAD_TEMPLATE_LIST_FINISH, str, Integer.valueOf(list.size()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        UnifyEditorMobHelper.LJIILLIIL((CreationData) aLambdaS143S1100000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam("photo_ratio", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS143S1100000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_method", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NoteMobUtils.LIZIZ((CreationData) aLambdaS143S1100000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        Map mark = (Map) obj;
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        CutVideoViewModel cutVideoViewModel = ((CutVideoRootScene) aLambdaS143S1100000_18.l1).g;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        mark.put("isFromOtherPlatformOrMicroApp", String.valueOf(cutVideoViewModel.el1()));
        mark.put("IntentConstants.FROM_CHAT", String.valueOf(TextUtils.equals(aLambdaS143S1100000_18.s0, "from_chat")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("save_local_type", ((ImagesEditBeatSaveLocalEntrance) aLambdaS143S1100000_18.l1).LIZ.getSaveLocalModel().getSaveLocalType());
        creativeMobEvent.appendParam("download_path", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AbstractC770040U2l abstractC770040U2l = ((HashTagMobHelper) aLambdaS143S1100000_18.l1).e;
        if (abstractC770040U2l != null) {
            str = abstractC770040U2l.c;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str);
        creativeMobEvent.appendParam("creation_id", ((HashTagMobHelper) aLambdaS143S1100000_18.l1).a);
        creativeMobEvent.appendParam("enter_method", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("item_id", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("channel_id", C2268221DjV.LIZ().LJIILLIIL().getJarvisItemShowCid());
        creativeMobEvent.appendParam("req_id", ((InfiniAudioModel) aLambdaS143S1100000_18.l1).getMusicModel().getAiMusicLogPbImprId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        PublishCheck.LJFF(3);
        CreativeMonitorExperiment.LJII("click_post_review_hint", AFLambdaS375S0000000_18.get$arr$(84));
        PublishCheck publishCheck = PublishCheck.LIZ;
        Activity activity = (Activity) aLambdaS143S1100000_18.l1;
        String str = aLambdaS143S1100000_18.s0;
        publishCheck.getClass();
        PublishCheck.LJIIJ(activity, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        PublishCheck.LJFF(3);
        CreativeMonitorExperiment.LJII("click_post_review_hint", AFLambdaS375S0000000_18.get$arr$(86));
        PublishCheck publishCheck = PublishCheck.LIZ;
        Activity activity = (Activity) aLambdaS143S1100000_18.l1;
        String str = aLambdaS143S1100000_18.s0;
        publishCheck.getClass();
        PublishCheck.LJIIJ(activity, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = RecordPermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", RecordPermissionMob.LIZ(aLambdaS143S1100000_18.s0));
        creativeMobEvent.appendParam("permission_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        if (Intrinsics.areEqual((Boolean) aLambdaS143S1100000_18.l1, Boolean.TRUE)) {
            creativeMobEvent.appendParam("continuous_popup", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((SaveSettingsChoicePanel) aLambdaS143S1100000_18.l1).enterFrom);
        creativeMobEvent.appendParam("from_status", ((SaveSettingsChoicePanel) aLambdaS143S1100000_18.l1).originalChosenPath);
        creativeMobEvent.appendParam("to_status", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        boolean z;
        C763990TrG setState = (C763990TrG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(aLambdaS143S1100000_18.s0);
        SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = (SingleVideoPublishCoverComponent) aLambdaS143S1100000_18.l1;
        if (!singleVideoPublishCoverComponent.D0().getPublishModel().isCoverImageEdited() && !singleVideoPublishCoverComponent.O0()) {
            z = false;
        } else {
            z = true;
        }
        return C763990TrG.LIZ(setState, uIEvent, null, new UIEvent(Boolean.valueOf(z)), null, null, 501);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        boolean z;
        C763990TrG postState = (C763990TrG) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        UIEvent uIEvent = new UIEvent(aLambdaS143S1100000_18.s0);
        SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = (SingleVideoPublishCoverComponent) aLambdaS143S1100000_18.l1;
        if (!singleVideoPublishCoverComponent.D0().getPublishModel().isCoverImageEdited() && !singleVideoPublishCoverComponent.O0()) {
            z = false;
        } else {
            z = true;
        }
        return C763990TrG.LIZ(postState, uIEvent, null, new UIEvent(Boolean.valueOf(z)), null, null, 501);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DanmukuSettingItem danmukuSettingItem = (DanmukuSettingItem) aLambdaS143S1100000_18.l1;
        C0T4Q.LIZ(creativeMobEvent, danmukuSettingItem.LIZ, danmukuSettingItem.LIZIZ.getPageType());
        creativeMobEvent.appendParam("enter_from", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("enter_method", "privacy_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("anchor_type", ((AnchorTransData) aLambdaS143S1100000_18.l1).getBusinessType());
        creativeMobEvent.appendParam("anchor_source", ((AnchorTransData) aLambdaS143S1100000_18.l1).getSource());
        creativeMobEvent.appendParam("is_success", 0);
        creativeMobEvent.appendParam("failed_reason", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("anchor_id", ((AnchorTransData) aLambdaS143S1100000_18.l1).getId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        SQLiteDatabase writeDB = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(writeDB, "$this$writeDB");
        ContentValues contentValues = new ContentValues();
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS143S1100000_18.l1;
        String str = aLambdaS143S1100000_18.s0;
        contentValues.put("meta_info", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), awemeDraft.LIZ()));
        writeDB.update("local_draft", contentValues, "video_path = ?", new String[]{str});
        return contentValues;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        SQLiteDatabase writeDB = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(writeDB, "$this$writeDB");
        ContentValues contentValues = new ContentValues();
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS143S1100000_18.l1;
        String str = aLambdaS143S1100000_18.s0;
        contentValues.put("meta_info", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), awemeDraft.LIZ()));
        writeDB.update("local_draft", contentValues, "video_path = ?", new String[]{str});
        return contentValues;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C751310TSk) aLambdaS143S1100000_18.l1).LIZIZ(C428630Gkc.LIZ(aLambdaS143S1100000_18.s0));
        } else {
            ((C751310TSk) aLambdaS143S1100000_18.l1).onGetVideoCoverFailed(-1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        CoverExtKt.LJIILJJIL(((InfiniWindowsPreviewApi) aLambdaS143S1100000_18.l1).r5().getEditor().LIZ, ((InfiniWindowsPreviewApi) aLambdaS143S1100000_18.l1).r5().getData(), aLambdaS143S1100000_18.s0);
        updateClipList.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiException) && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        ((InterfaceC771610U8m) aLambdaS143S1100000_18.l1).onFail(new ExceptionResult(errorCode));
        String str = aLambdaS143S1100000_18.s0;
        if (str != null) {
            NoteMobUtils.LJJJJLI(NoteStage.LOAD_TEMPLATE_LIST_FINISH, str, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        Long templateID;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long downLoadStartTime = ((ImageEffect) aLambdaS143S1100000_18.l1).getDownLoadStartTime() - ((ImageEffect) aLambdaS143S1100000_18.l1).getClickStartTime();
        TemplateItem templateItem = ((ImageEffect) aLambdaS143S1100000_18.l1).getTemplateItem();
        if (templateItem != null) {
            templateID = templateItem.getTemplateID();
        } else {
            templateID = null;
        }
        creativeMobEvent.appendParam("duration", downLoadStartTime);
        creativeMobEvent.appendParam("retouch_id", templateID);
        creativeMobEvent.appendParam("enter_from", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        Long templateID;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long applyStartTime = ((ImageEffect) aLambdaS143S1100000_18.l1).getApplyStartTime() - ((ImageEffect) aLambdaS143S1100000_18.l1).getDownLoadEndTime();
        TemplateItem templateItem = ((ImageEffect) aLambdaS143S1100000_18.l1).getTemplateItem();
        if (templateItem != null) {
            templateID = templateItem.getTemplateID();
        } else {
            templateID = null;
        }
        creativeMobEvent.appendParam("duration", applyStartTime);
        creativeMobEvent.appendParam("retouch_id", templateID);
        creativeMobEvent.appendParam("enter_from", aLambdaS143S1100000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        boolean zCheckLocalMemoryPermission = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission((Context) aLambdaS143S1100000_18.l1);
        creativeMobEvent.appendParam("enter_from", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("click_cnt", 1);
        creativeMobEvent.appendParam("flashback_status", zCheckLocalMemoryPermission ? 1 : 0);
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, "flashback");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_note", 1);
        creativeMobEvent.appendParam("enter_from", aLambdaS143S1100000_18.s0);
        CreationData creationData = (CreationData) aLambdaS143S1100000_18.l1;
        if (creationData != null) {
            creativeMobEvent.appendParam("has_image_template", CreationReviewerExtKt.LLILII(creationData) ? 1 : 0);
            creativeMobEvent.appendParam("has_pixel_image_template", CreationReviewerExtKt.LLILIL((CreationData) aLambdaS143S1100000_18.l1) ? 1 : 0);
        } else {
            creativeMobEvent.appendParam("creation_data_is_null", 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        boolean z;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = (String) ((Map) aLambdaS143S1100000_18.l1).get("enter_from");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            Map map = (Map) aLambdaS143S1100000_18.l1;
            String strLIZ = EventHelper.LIZ("enter_from");
            if (strLIZ == null) {
                strLIZ = "";
            }
            map.put("enter_from", strLIZ);
        }
        String str3 = (String) ((Map) aLambdaS143S1100000_18.l1).get("enter_method");
        if (str3 == null || str3.length() == 0) {
            Map map2 = (Map) aLambdaS143S1100000_18.l1;
            String strLIZ2 = EventHelper.LIZ("enter_method");
            if (strLIZ2 != null) {
                str2 = strLIZ2;
            }
            map2.put("enter_method", str2);
        }
        if (ArraysKt___ArraysKt.contains(new String[]{"save_avatar", "enter_avatar_create_page", "enter_avatar_post_page", "enter_avatar_post_result_page"}, aLambdaS143S1100000_18.s0)) {
            ((Map) aLambdaS143S1100000_18.l1).put("params_for_activity", "ug_activity");
        }
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS143S1100000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("xigua_uid", XiguaPublishFragment.E);
        creativeMobEvent.appendParam("douyin_uid", XiguaPublishFragment.F);
        creativeMobEvent.appendParam("is_exclusive", XiguaPublishFragment.G);
        creativeMobEvent.appendParam("tab_name", XiguaPublishFragment.H);
        creativeMobEvent.appendParam("type", "change");
        creativeMobEvent.appendParam("is_cover_cut", (Integer) aLambdaS143S1100000_18.l1);
        creativeMobEvent.appendParam("cover_type", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("incentive_user", XiguaPublishFragment.I);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        boolean z;
        String strLIZ;
        Boolean boolValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", "publish");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS143S1100000_18.l1).LJJIII());
        creativeMobEvent.appendParam("enter_from", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("enter_method", "click_retry");
        C750150TNy c750150TNyLJJJJI = ((AwemeDraft) aLambdaS143S1100000_18.l1).LJJJJI();
        if (c750150TNyLJJJJI != null && c750150TNyLJJJJI.LJJLIIJ() != null) {
            z = true;
        } else {
            z = false;
        }
        creativeMobEvent.appendParam("is_image_group", C744960T3z.LIZ(z));
        C750150TNy c750150TNyLJJJJI2 = ((AwemeDraft) aLambdaS143S1100000_18.l1).LJJJJI();
        if (c750150TNyLJJJJI2 != null && (boolValueOf = Boolean.valueOf(c750150TNyLJJJJI2.LJJLI())) != null) {
            strLIZ = C744960T3z.LIZ(boolValueOf.booleanValue());
        } else {
            strLIZ = "0";
        }
        creativeMobEvent.appendParam("is_from_xigua_applet", strLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[4];
        String str = ((PublishPrefMobComponent) aLambdaS143S1100000_18.l1).s0().b.k;
        if (str == null) {
            str = "unknown";
        }
        pairArr[0] = TuplesKt.to("pre_page", str);
        pairArr[1] = TuplesKt.to("next_page", aLambdaS143S1100000_18.s0);
        pairArr[2] = TuplesKt.to("content_type", ((PublishPrefMobComponent) aLambdaS143S1100000_18.l1).t0().getMobData().getContentType());
        pairArr[3] = TuplesKt.to("publish_content_type", ((PublishPrefMobComponent) aLambdaS143S1100000_18.l1).t0().getMobData().getContentType());
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C718210Rzc.LIZIZ(((PublishPrefMobComponent) aLambdaS143S1100000_18.l1).t0())) {
            mapMutableMapOf.put("is_infini", ProfileManager.VERSION);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        String restoreCrashSource;
        AwemeDraftModel awemeDraftModelLJJIJ;
        ReportModel report;
        IIMMainProxy imMainProxy;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String innerPushEnterFrom = aLambdaS143S1100000_18.s0;
        if (innerPushEnterFrom == null && ((imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy()) == null || (innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom()) == null)) {
            innerPushEnterFrom = "others";
        }
        creativeMobEvent.appendParam("enter_from", innerPushEnterFrom);
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS143S1100000_18.l1;
        if (awemeDraft != null && (awemeDraftModelLJJIJ = awemeDraft.LJJIJ()) != null && (report = awemeDraftModelLJJIJ.getReport()) != null) {
            restoreCrashSource = report.getRestoreCrashSource();
        } else {
            restoreCrashSource = null;
        }
        creativeMobEvent.appendParamIfNotNull("restore_crash_source", restoreCrashSource);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("search_params", aLambdaS143S1100000_18.s0);
        creativeMobEvent.appendParam("enter_from", ((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).getEditReportModel().getShootWay());
        if (((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).Mo()) {
            creativeMobEvent.appendParam("prop_list", "");
        } else {
            creativeMobEvent.appendParam("prop_list", ((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).LJIIJJI());
        }
        if (((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).pf().length() > 0) {
            creativeMobEvent.appendParam("edit_prop_list", ((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).pf());
        }
        creativeMobEvent.appendParam("search_id_list", ((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).Gp());
        creativeMobEvent.appendParam("search_result_id_list", ((InterfaceC744940T3x) aLambdaS143S1100000_18.l1).Pj());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS143S1100000_18 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS143S1100000_18.invoke$18(kotlin.jvm.internal.ALambdaS143S1100000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) throws JSONException {
        String musicId;
        String songId;
        boolean z;
        String songId2;
        CreationData creationData;
        String songId3;
        String title;
        String songId4;
        InfiniProjectData editorData;
        InfiniAudioModel audioData;
        StarAnchorInfoResponse response = (StarAnchorInfoResponse) obj;
        InfiniMusicAnchorComponent infiniMusicAnchorComponent = (InfiniMusicAnchorComponent) aLambdaS143S1100000_18.l1;
        Intrinsics.checkNotNull(response);
        String originMusicId = aLambdaS143S1100000_18.s0;
        infiniMusicAnchorComponent.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(originMusicId, "originMusicId");
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        CreationData creationData2 = infiniMusicAnchorComponent.getCreationData();
        String title2 = null;
        if (creationData2 != null && (editorData = creationData2.getEditorData()) != null && (audioData = editorData.getAudioData()) != null) {
            musicId = audioData.getMusicId();
        } else {
            musicId = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(originMusicId, musicId);
        SongLiteInfo songLiteInfo = response.getSongLiteInfo();
        if (songLiteInfo != null) {
            songId = songLiteInfo.getSongId();
        } else {
            songId = null;
        }
        boolean z2 = false;
        if (songId != null) {
            z = true;
        } else {
            z = false;
        }
        Integer checkResult = response.getCheckResult();
        int value = AutoBindBasicCheckEnum.NO.getValue();
        if (checkResult == null || checkResult.intValue() != value) {
            z2 = true;
        }
        if (currentUserID != null) {
            InfiniMusicAnchorComponent.f.getClass();
            InfiniMusicAnchorComponent.h.getValue().LIZJ(currentUserID, Boolean.valueOf(z2));
        }
        String logValue = InfiniMusicAnchorComponent.RequestStage.AFTER_REQUEST.getLogValue();
        int iT0 = InfiniMusicAnchorComponent.t0(currentUserID);
        int iS0 = infiniMusicAnchorComponent.s0();
        String strU0 = infiniMusicAnchorComponent.u0();
        SongLiteInfo songLiteInfo2 = response.getSongLiteInfo();
        if (songLiteInfo2 != null) {
            songId2 = songLiteInfo2.getSongId();
        } else {
            songId2 = null;
        }
        CreativeMonitorExperiment.LJII("luna_star_anchor_request", new InfiniMusicAnchorComponent$logLunaStarAnchorRequest$1(logValue, iT0, iS0, strU0, originMusicId, songId2, Boolean.valueOf(zAreEqual)));
        if (z && zAreEqual && currentUserID != null) {
            InfiniMusicAnchorComponent.f.getClass();
            if (!Intrinsics.areEqual(InfiniMusicAnchorComponent.h.getValue().map().get(currentUserID), Boolean.FALSE) && !infiniMusicAnchorComponent.z0() && !infiniMusicAnchorComponent.x0() && (creationData = infiniMusicAnchorComponent.getCreationData()) != null && creationData.getCommerceModel() != null) {
                C2268221DjV.LIZ().LJJIZ();
                AnchorDataManager anchorDataManager = AnchorDataManager.LIZ;
                CreationData creationData3 = infiniMusicAnchorComponent.getCreationData();
                SongLiteInfo songLiteInfo3 = response.getSongLiteInfo();
                if (songLiteInfo3 != null) {
                    songId3 = songLiteInfo3.getSongId();
                } else {
                    songId3 = null;
                }
                SongLiteInfo songLiteInfo4 = response.getSongLiteInfo();
                if (songLiteInfo4 != null) {
                    title = songLiteInfo4.getTitle();
                } else {
                    title = null;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("create_method", "post");
                SongLiteInfo songLiteInfo5 = response.getSongLiteInfo();
                if (songLiteInfo5 != null) {
                    title2 = songLiteInfo5.getTitle();
                }
                jSONObject2.put(MiPushMessage.KEY_TITLE, title2);
                jSONObject2.put("user_level", response.getUserLevel());
                jSONObject.put(MiPushMessage.KEY_CONTENT, jSONObject2);
                jSONObject.put("is_auto_bind", true);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                Anchor anchor = new Anchor(songId3, 13006, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, title, null, 15, null, null, null, "歌曲", null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), "inner_auto_add");
                HashMap map = new HashMap();
                SongLiteInfo songLiteInfo6 = response.getSongLiteInfo();
                String str = "";
                if (songLiteInfo6 == null || (songId4 = songLiteInfo6.getSongId()) == null) {
                    songId4 = "";
                }
                map.put("star_single_song_meta_song_id", songId4);
                String userLevel = response.getUserLevel();
                if (userLevel != null) {
                    str = userLevel;
                }
                map.put("star_single_song_sub_type", str);
                anchor.setCanModifyAnchor(Boolean.TRUE);
                anchor.setPublishParams(map);
                anchor.setLifePublishFinishParams(map);
                anchorDataManager.LIZLLL(creationData3, anchor);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        boolean z;
        String strLJIIJ;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PublishModel publishModel = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJII;
        InterfaceC744940T3x interfaceC744940T3x = null;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        int publishType = publishModel.getPublishType();
        if (publishType != 0 && publishType != 7) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            InterfaceC744940T3x interfaceC744940T3x2 = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJ;
            if (interfaceC744940T3x2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x2 = null;
            }
            strLJIIJ = interfaceC744940T3x2.LJII();
        } else if (Intrinsics.areEqual("upload", aLambdaS143S1100000_18.s0)) {
            strLJIIJ = C704590Rde.LJI();
        } else {
            strLJIIJ = C704590Rde.LJIIJ();
        }
        creativeMobEvent.appendParam("resolution", strLJIIJ);
        if (C704590Rde.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_hardcode", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C704590Rde.LJIIIIZZ());
        sb.append("");
        creativeMobEvent.appendParam("bite_rate", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C704590Rde.LJIIIZ());
        sb2.append("");
        creativeMobEvent.appendParam("video_quality", StringBuilderCache.release(sb2));
        creativeMobEvent.appendParam("_perf_monitor", ProfileManager.VERSION);
        C745140T4r c745140T4r = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJI;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        creativeMobEvent.appendParam("publish_id", c745140T4r.LIZ);
        PublishModel publishModel2 = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJII;
        if (publishModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel2 = null;
        }
        creativeMobEvent.appendParam("is_edit_upload", C744960T3z.LIZ(publishModel2.isEditPrePublish()));
        PublishModel publishModel3 = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJII;
        if (publishModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel3 = null;
        }
        creativeMobEvent.appendParam("creation_id", publishModel3.getCreationId());
        PublishModel publishModel4 = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJII;
        if (publishModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel4 = null;
        }
        creativeMobEvent.appendParam("pre_publish_type", publishModel4.getPrePublishType());
        C744990T4c.LIZIZ(creativeMobEvent);
        InterfaceC744940T3x interfaceC744940T3x3 = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJ;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        creativeMobEvent.appendParam("fps", String.valueOf(interfaceC744940T3x3.LJIIZILJ()));
        InterfaceC744940T3x interfaceC744940T3x4 = ((CompileBusinessMonitor) aLambdaS143S1100000_18.l1).LJ;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
        } else {
            interfaceC744940T3x = interfaceC744940T3x4;
        }
        creativeMobEvent.appendParam("content_type", interfaceC744940T3x.getContentType());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS143S1100000_18 aLambdaS143S1100000_18, Object obj) {
        SlipAIResultType slipAIResultTypeV0;
        List<C733480Sj9> listEmptyList;
        SlipAIResultType slipAIResultTypeV02;
        C756090TeW it = (C756090TeW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DMTBottomListDialog dMTBottomListDialog = ((InfiniQuickSaveComponent) aLambdaS143S1100000_18.l1).l;
        if (dMTBottomListDialog != null) {
            dMTBottomListDialog.hideSheet();
        }
        String str = "save_as_video";
        String clickDownloadSource = null;
        boolean z = false;
        boolean z2 = true;
        if (CreationReviewerExtKt.LLJILLL(((InfiniQuickSaveComponent) aLambdaS143S1100000_18.l1).getCreationData())) {
            InfiniQuickSaveComponent infiniQuickSaveComponent = (InfiniQuickSaveComponent) aLambdaS143S1100000_18.l1;
            BottomListItemType bottomListItemType = it.LIZLLL;
            String str2 = aLambdaS143S1100000_18.s0;
            infiniQuickSaveComponent.getClass();
            int i = C756030TeQ.LIZIZ[bottomListItemType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        SaveLocalModel saveLocalModel = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                        if (saveLocalModel != null) {
                            saveLocalModel.setAiCreationSaveLocalImage(false);
                        }
                        SaveLocalModel saveLocalModel2 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                        if (saveLocalModel2 != null) {
                            saveLocalModel2.setSaveLocalLivePhoto(false);
                        }
                        SaveLocalModel saveLocalModel3 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                        if (saveLocalModel3 != null) {
                            saveLocalModel3.setSaveLocalAILivePhotoWatermark(false);
                        }
                        InterfaceC756060TeT interfaceC756060TeTU0 = infiniQuickSaveComponent.u0();
                        if (interfaceC756060TeTU0 != null) {
                            slipAIResultTypeV02 = interfaceC756060TeTU0.v0();
                        } else {
                            slipAIResultTypeV02 = null;
                        }
                        if (slipAIResultTypeV02 == SlipAIResultType.STYLE) {
                            DMTBottomListDialog dMTBottomListDialog2 = infiniQuickSaveComponent.l;
                            if ((dMTBottomListDialog2 instanceof DMTBottomListDialog) && dMTBottomListDialog2 != null) {
                                clickDownloadSource = dMTBottomListDialog2.getClickDownloadSource();
                            }
                            infiniQuickSaveComponent.E0(clickDownloadSource);
                        } else {
                            DMTBottomListDialog dMTBottomListDialog3 = infiniQuickSaveComponent.l;
                            if ((dMTBottomListDialog3 instanceof DMTBottomListDialog) && dMTBottomListDialog3 != null) {
                                dMTBottomListDialog3.getClickDownloadSource();
                            }
                            infiniQuickSaveComponent.F0();
                        }
                    }
                    VideoEditPageMobHelper.LJJIIZI(CreationReviewerExtKt.LJJIJIL(infiniQuickSaveComponent.getCreationData()), str);
                } else {
                    SaveLocalModel saveLocalModel4 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                    if (saveLocalModel4 != null) {
                        saveLocalModel4.setAiCreationSaveLocalImage(false);
                    }
                    SaveLocalModel saveLocalModel5 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                    if (saveLocalModel5 != null) {
                        saveLocalModel5.setSaveLocalLivePhoto(CreationReviewerExtKt.LLIFFJFJJ(infiniQuickSaveComponent.getCreationData()));
                    }
                    SaveLocalModel saveLocalModel6 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                    if (saveLocalModel6 != null) {
                        saveLocalModel6.setSaveLocalAILivePhotoWatermark(true);
                    }
                    DMTBottomListDialog dMTBottomListDialog4 = infiniQuickSaveComponent.l;
                    if ((dMTBottomListDialog4 instanceof DMTBottomListDialog) && dMTBottomListDialog4 != null) {
                        clickDownloadSource = dMTBottomListDialog4.getClickDownloadSource();
                    }
                    infiniQuickSaveComponent.E0(clickDownloadSource);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                List<String> listLJJII = CreationReviewerExtKt.LJJII(infiniQuickSaveComponent.getCreationData());
                if (listLJJII != null) {
                    Iterator<String> it2 = listLJJII.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next());
                    }
                }
                SaveLocalModel saveLocalModel7 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                if (saveLocalModel7 != null) {
                    saveLocalModel7.setAiSelectedSaveList(arrayList);
                }
                SaveLocalModel saveLocalModel8 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                if (saveLocalModel8 != null) {
                    if (!CreationReviewerExtKt.LLJI(infiniQuickSaveComponent.getCreationData()) && !CreationReviewerExtKt.LLJJIJIIJIL(infiniQuickSaveComponent.getCreationData()) && !CreationReviewerExtKt.LLJILJIL(infiniQuickSaveComponent.getCreationData())) {
                        z2 = false;
                    }
                    saveLocalModel8.setAiCreationSaveLocalImage(z2);
                }
                SaveLocalModel saveLocalModel9 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                if (saveLocalModel9 != null) {
                    saveLocalModel9.setSaveLocalLivePhoto(CreationReviewerExtKt.LLIFFJFJJ(infiniQuickSaveComponent.getCreationData()));
                }
                SaveLocalModel saveLocalModel10 = infiniQuickSaveComponent.getCreationData().getSaveLocalModel();
                if (saveLocalModel10 != null) {
                    saveLocalModel10.setSaveLocalAILivePhotoWatermark(false);
                }
                InterfaceC756950Tfu interfaceC756950TfuVd0 = infiniQuickSaveComponent.vd0();
                CreationData creationData = infiniQuickSaveComponent.getCreationData();
                List<InterfaceC741680SwN> listLJJIJLIJ = infiniQuickSaveComponent.vd0().LJJIJLIJ();
                InfiniSaveLocalType infiniSaveLocalType = InfiniSaveLocalType.NORMAL;
                Pair pair = TuplesKt.to(Integer.valueOf(infiniQuickSaveComponent.ik().k20().width()), Integer.valueOf(infiniQuickSaveComponent.ik().k20().height()));
                C0SZ4 infoStickerApi = infiniQuickSaveComponent.Bg1().hf0().getInfoStickerApi();
                if (infoStickerApi == null || (listEmptyList = infoStickerApi.b60()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                infiniQuickSaveComponent.A0(new C679730Qee(interfaceC756950TfuVd0, creationData, listLJJIJLIJ, infiniSaveLocalType, pair, listEmptyList), str2);
            }
            str = "current_photo";
            VideoEditPageMobHelper.LJJIIZI(CreationReviewerExtKt.LJJIJIL(infiniQuickSaveComponent.getCreationData()), str);
        } else {
            InfiniQuickSaveComponent infiniQuickSaveComponent2 = (InfiniQuickSaveComponent) aLambdaS143S1100000_18.l1;
            BottomListItemType bottomListItemType2 = it.LIZLLL;
            infiniQuickSaveComponent2.getClass();
            int i2 = C756030TeQ.LIZIZ[bottomListItemType2.ordinal()];
            if (i2 != 1) {
                if (i2 != 3) {
                    str = "";
                } else {
                    SaveLocalModel saveLocalModel11 = infiniQuickSaveComponent2.getCreationData().getSaveLocalModel();
                    if (saveLocalModel11 != null) {
                        saveLocalModel11.setAiCreationSaveLocalImage(false);
                    }
                    SaveLocalModel saveLocalModel12 = infiniQuickSaveComponent2.getCreationData().getSaveLocalModel();
                    if (saveLocalModel12 != null) {
                        saveLocalModel12.setSaveLocalLivePhoto(false);
                    }
                    InterfaceC756060TeT interfaceC756060TeTU02 = infiniQuickSaveComponent2.u0();
                    if (interfaceC756060TeTU02 != null) {
                        slipAIResultTypeV0 = interfaceC756060TeTU02.v0();
                    } else {
                        slipAIResultTypeV0 = null;
                    }
                    if (slipAIResultTypeV0 == SlipAIResultType.STYLE) {
                        DMTBottomListDialog dMTBottomListDialog5 = infiniQuickSaveComponent2.l;
                        if ((dMTBottomListDialog5 instanceof DMTBottomListDialog) && dMTBottomListDialog5 != null) {
                            clickDownloadSource = dMTBottomListDialog5.getClickDownloadSource();
                        }
                        infiniQuickSaveComponent2.E0(clickDownloadSource);
                    } else {
                        DMTBottomListDialog dMTBottomListDialog6 = infiniQuickSaveComponent2.l;
                        if ((dMTBottomListDialog6 instanceof DMTBottomListDialog) && dMTBottomListDialog6 != null) {
                            dMTBottomListDialog6.getClickDownloadSource();
                        }
                        infiniQuickSaveComponent2.F0();
                    }
                }
            } else {
                SaveLocalModel saveLocalModel13 = infiniQuickSaveComponent2.getCreationData().getSaveLocalModel();
                if (saveLocalModel13 != null) {
                    if (CreationReviewerExtKt.LLJI(infiniQuickSaveComponent2.getCreationData()) || CreationReviewerExtKt.LLJJIJIIJIL(infiniQuickSaveComponent2.getCreationData()) || CreationReviewerExtKt.LLJILJIL(infiniQuickSaveComponent2.getCreationData())) {
                        z = true;
                    }
                    saveLocalModel13.setAiCreationSaveLocalImage(z);
                }
                SaveLocalModel saveLocalModel14 = infiniQuickSaveComponent2.getCreationData().getSaveLocalModel();
                if (saveLocalModel14 != null) {
                    saveLocalModel14.setSaveLocalLivePhoto(CreationReviewerExtKt.LLIFFJFJJ(infiniQuickSaveComponent2.getCreationData()));
                }
                DMTBottomListDialog dMTBottomListDialog7 = infiniQuickSaveComponent2.l;
                if ((dMTBottomListDialog7 instanceof DMTBottomListDialog) && dMTBottomListDialog7 != null) {
                    clickDownloadSource = dMTBottomListDialog7.getClickDownloadSource();
                }
                infiniQuickSaveComponent2.E0(clickDownloadSource);
                str = "current_photo";
            }
            VideoEditPageMobHelper.LJJIIZI(CreationReviewerExtKt.LJJIJIL(infiniQuickSaveComponent2.getCreationData()), str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(SaveSettingsChoicePanel saveSettingsChoicePanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = saveSettingsChoicePanel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(HashTagMobHelper hashTagMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = hashTagMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(DanmukuSettingItem danmukuSettingItem, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = danmukuSettingItem;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(InfiniMusicAnchorComponent infiniMusicAnchorComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniMusicAnchorComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS143S1100000_18(Function2 function2, Function2<? super String, ? super C0T4R, Unit> function22, String str) {
        super(1);
        this.$t = str;
        this.l1 = function2;
        this.s0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(CreationData creationData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S1100000_18(InfiniQuickSaveComponent infiniQuickSaveComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniQuickSaveComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS143S1100000_18(Map map, Map<String, String> map2, String str) {
        super(1);
        this.$t = str;
        this.l1 = map;
        this.s0 = map2;
    }
}
