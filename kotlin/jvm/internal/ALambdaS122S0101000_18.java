package kotlin.jvm.internal;

import X.C0U3P;
import X.C0U5Y;
import X.C0U87;
import X.C0U9G;
import X.C0U9R;
import X.C1EKF;
import X.C544310LGg;
import X.C693630R2o;
import X.C759900Tkf;
import X.C765500Tth;
import X.C770720U5b;
import X.InterfaceC760890TmG;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.privacy.DismissAction;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.ui.DuetPermissionDialog;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ALambdaS122S0101000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(int i, C0U9G c0u9g, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c0u9g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(int i, CreationData creationData, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS122S0101000_18(int i, int i2, List<? extends NLETrackSlot> list) {
        super(1);
        this.$t = list;
        this.i1 = i;
        this.l0 = i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        PublishCallback invokeCallback = (PublishCallback) obj;
        Intrinsics.checkNotNullParameter(invokeCallback, "$this$invokeCallback");
        invokeCallback.onProgress(aLambdaS122S0101000_18.i1, (PublishModel) aLambdaS122S0101000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        PublishCallback invokeCallback = (PublishCallback) obj;
        Intrinsics.checkNotNullParameter(invokeCallback, "$this$invokeCallback");
        invokeCallback.onProgress(aLambdaS122S0101000_18.i1, (PublishModel) aLambdaS122S0101000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        updatePackList.LJ(aLambdaS122S0101000_18.i1, ((C0U87) aLambdaS122S0101000_18.l0).LIZ);
        return ((C0U87) aLambdaS122S0101000_18.l0).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) throws JSONException {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "json");
        json.put("show_anchor", aLambdaS122S0101000_18.i1);
        json.put("jy_aweme_version", C765500Tth.LJ());
        if (aLambdaS122S0101000_18.i1 == 0 && Intrinsics.areEqual((Boolean) aLambdaS122S0101000_18.l0, Boolean.TRUE)) {
            json.put("has_replace", 1);
        } else if (aLambdaS122S0101000_18.i1 == 1) {
            json.remove("has_replace");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) aLambdaS122S0101000_18.l0).LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        return C1EKF.LIZ(setState, null, aLambdaS122S0101000_18.i1, 0, null, false, false, false, null, null, null, null, arrayListLJJLIIJ, null, false, null, 0, 0, 258045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, aLambdaS122S0101000_18.i1, 0, null, false, false, false, null, null, null, null, (List) aLambdaS122S0101000_18.l0, null, false, null, 0, 0, 258045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, aLambdaS122S0101000_18.i1, 0, null, false, false, false, null, null, new UIEvent(Unit.INSTANCE), null, (List) aLambdaS122S0101000_18.l0, null, true, null, 0, 0, 240637);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, aLambdaS122S0101000_18.i1, 0, null, false, false, false, null, null, null, null, (List) aLambdaS122S0101000_18.l0, null, false, null, 0, 0, 258045);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        DismissAction action = (DismissAction) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == DismissAction.CONFIRM) {
            ((DuetPermissionDialog) aLambdaS122S0101000_18.l0).doDuetSetting(aLambdaS122S0101000_18.i1);
            CreativeMonitorExperiment.LJII("allow_duet_notify_click", AFLambdaS375S0000000_18.get$arr$(92));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C0U3P setState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U3P.LIZ(setState, false, null, null, new UIEvent(new C759900Tkf(aLambdaS122S0101000_18.i1, CoverExtKt.LJIIJ(((CreationData) aLambdaS122S0101000_18.l0).getEditorData().getPackData().get(aLambdaS122S0101000_18.i1), false))), null, 3071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(Integer.valueOf(aLambdaS122S0101000_18.i1), Integer.valueOf(((C0U9G) aLambdaS122S0101000_18.l0).LJFF)), new C693630R2o(Unit.INSTANCE), null, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(Integer.valueOf(aLambdaS122S0101000_18.i1), Integer.valueOf(((C0U9G) aLambdaS122S0101000_18.l0).LJFF)), new C693630R2o(Unit.INSTANCE), null, 207);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, null, new Pair(Integer.valueOf(aLambdaS122S0101000_18.i1), Integer.valueOf(((C0U9G) aLambdaS122S0101000_18.l0).LJFF)), null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        String str;
        String str2;
        String str3;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("dou_plus_source", "douyin");
        creativeMobEvent.appendParam("dou_plus_sub_source", "origin_entrance");
        DisplayPosition displayPosition = (DisplayPosition) aLambdaS122S0101000_18.l0;
        DisplayPosition displayPosition2 = DisplayPosition.PUBLISH_EXTEND_AREA;
        if (displayPosition == displayPosition2) {
            str = "camera_post";
        } else {
            str = "camera_post_settings";
        }
        creativeMobEvent.appendParam("dou_plus_medium", str);
        if (((DisplayPosition) aLambdaS122S0101000_18.l0) == displayPosition2) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("dou_plus_entrance_type", str2);
        if (((DisplayPosition) aLambdaS122S0101000_18.l0) == displayPosition2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "2";
        }
        creativeMobEvent.appendParam("dou_plus_entrance_level", str3);
        creativeMobEvent.appendParam("dou_plus_entrance_seq", String.valueOf(aLambdaS122S0101000_18.i1));
        creativeMobEvent.appendParam("dou_plus_referer", "camera_publish");
        creativeMobEvent.appendParam("target_step", ProfileManager.VERSION);
        creativeMobEvent.appendParam("click_icon_time", String.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        TemplateListCallback.TemplateResult it = (TemplateListCallback.TemplateResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C770720U5b.LIZ[it.ordinal()] == 1) {
            try {
                ((TemplateListScene) aLambdaS122S0101000_18.l0).LLJLIL(-1);
                RecyclerView recyclerView = ((TemplateListScene) aLambdaS122S0101000_18.l0).g;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(aLambdaS122S0101000_18.i1);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if (viewHolderFindViewHolderForAdapterPosition instanceof C0U5Y) {
                    ((C0U5Y) viewHolderFindViewHolderForAdapterPosition).c.setVisibility(8);
                }
                ((TemplateListScene) aLambdaS122S0101000_18.l0).LLJLLL();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene$onRecyclerViewItemClick$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C544310LGg.LIZJ.LJII(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS122S0101000_18 aLambdaS122S0101000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(VideoSyncMob.VideoSyncParams.CLICK_TYPE.getValue(), aLambdaS122S0101000_18.i1);
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        String str2 = "on";
        if (videoSyncModel.isOpenOriginal()) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("original_content_status", str);
        if (!videoSyncModel.isOpenExclusive()) {
            str2 = "off";
        }
        creativeMobEvent.appendParam("exclusive_status", str2);
        creativeMobEvent.appendParam(VideoSyncMob.VideoSyncParams.AUTHOR_PLAN_STATUS.getValue(), ((VideoSyncStruct) aLambdaS122S0101000_18.l0).getRewardAuthorType());
        String value = VideoSyncMob.VideoSyncParams.VIDEO_DURATION.getValue();
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((VideoSyncStruct) aLambdaS122S0101000_18.l0).getVideoLength())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        creativeMobEvent.appendParam(value, str3);
        creativeMobEvent.appendParam(VideoSyncMob.VideoSyncParams.VIDEO_LANDSCAPE_STATUS.getValue(), ((VideoSyncStruct) aLambdaS122S0101000_18.l0).getLandScapeStatus());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(DisplayPosition displayPosition, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = displayPosition;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(TemplateListScene templateListScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = templateListScene;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(C0U87 c0u87, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0u87;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(NLETrack nLETrack, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = nLETrack;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(DuetPermissionDialog duetPermissionDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = duetPermissionDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(int i, Boolean bool, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(int i, PublishModel publishModel, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = publishModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0101000_18(int i, VideoSyncStruct videoSyncStruct, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = videoSyncStruct;
    }
}
