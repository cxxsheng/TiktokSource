package kotlin.jvm.internal;

import X.C0XF5;
import X.C0XUX;
import X.C0XUZ;
import X.C0XV2;
import X.C826370WNc;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ScrollTarget;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ScrollToLesson;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.ies.ugc.aweme.photos.state.CreateRuleMather;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.campaign.UGCaptionHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ALambdaS69S2100000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S2100000_20 aLambdaS69S2100000_20) {
        return new ScrollToLesson(aLambdaS69S2100000_20.s0, aLambdaS69S2100000_20.s1, (ScrollTarget) aLambdaS69S2100000_20.l2, System.currentTimeMillis());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S2100000_20 aLambdaS69S2100000_20) {
        String str = aLambdaS69S2100000_20.s0;
        String strLJIIJJI = ((C0XV2) aLambdaS69S2100000_20.l2).LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        C0XUZ c0xuz = new C0XUZ(str, strLJIIJJI, null, ((C0XV2) aLambdaS69S2100000_20.l2).LJIIIZ(), ((C0XV2) aLambdaS69S2100000_20.l2).LJI(), false, ((C0XV2) aLambdaS69S2100000_20.l2).LJIIJ(), false, null, null, 932);
        C0XF5 sideBarEntranceAbility = HomeSideBarServiceProxy.INSTANCE.getSideBarEntranceAbility(AppMonitor.INSTANCE.getCurrentActivity());
        if (sideBarEntranceAbility == null) {
            return null;
        }
        String str2 = aLambdaS69S2100000_20.s1;
        final C0XV2 c0xv2 = (C0XV2) aLambdaS69S2100000_20.l2;
        sideBarEntranceAbility.showCaption(str2, c0xuz, new C0XUX() { // from class: X.0XV1
            @Override // X.C0XUX
            public final void onClickClose() {
            }

            @Override // X.C0XUX
            public final void LIZ() {
                String first;
                String strCurrentShowTab;
                ITopTabAbility topTabAbility;
                Map<String, Pair<String, List<String>>> currentShowTabNameMapId;
                Pair<String, List<String>> pair;
                ALog.d("UGCaptionHelper", "show Caption success");
                UGCaptionHelper uGCaptionHelper = UGCaptionHelper.LIZ;
                C0XV2 c0xv22 = c0xv2;
                uGCaptionHelper.getClass();
                String strLIZ = c0xv22.LIZ();
                if (strLIZ != null) {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 == null || (strCurrentShowTab = topTabAbility2.currentShowTab()) == null || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (currentShowTabNameMapId = topTabAbility.getCurrentShowTabNameMapId()) == null || (pair = currentShowTabNameMapId.get(strCurrentShowTab)) == null || (first = pair.getFirst()) == null) {
                        first = "";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("activity_name", strLIZ);
                    eventMapBuilderNewBuilder.appendParam("enter_from", first);
                    eventMapBuilderNewBuilder.appendParam("tab_id", "homepage_left_sidebar");
                    eventMapBuilderNewBuilder.appendParam("caption_type", c0xv22.LJ());
                    eventMapBuilderNewBuilder.appendParam("foreignization_type", "deformation_bubble");
                    eventMapBuilderNewBuilder.appendParam("amount", c0xv22.LIZIZ());
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    UGCaptionHelper.LIZ(c0xv22.LJIIIIZZ(), eventMapBuilderNewBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_video_caption_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.UGCaptionHelper", "com.ss.android.ugc.campaign.UGCaptionHelper", "mobShow", "(Lcom/ss/android/ugc/campaign/model/Caption;)V", "0");
                }
            }

            @Override // X.C0XUX
            public final void LIZJ(String str3) {
                ALog.d("UGCaptionHelper", "Caption click");
            }

            @Override // X.C0XUX
            public final void LIZLLL(CaptionShowFailedReason reason, String str3) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show Caption fail:");
                sb.append(reason);
                ALog.d("UGCaptionHelper", StringBuilderCache.release(sb));
                if (reason.ordinal() == CaptionShowFailedReason.NO_BUSINESS_ID_IN_SIDEBAR.ordinal() && (strLIZJ = c0xv2.LIZJ()) != null) {
                    DmtToast.makeNeutralToast(AppMonitor.INSTANCE.getCurrentActivity(), strLIZJ, 1).show();
                }
            }

            @Override // X.C0XUX
            public final void LIZIZ(CaptionDismissReason reason, String str3) {
                String first;
                String strCurrentShowTab;
                ITopTabAbility topTabAbility;
                Map<String, Pair<String, List<String>>> currentShowTabNameMapId;
                Pair<String, List<String>> pair;
                Intrinsics.checkNotNullParameter(reason, "reason");
                ALog.d("UGCaptionHelper", "dismiss Caption");
                UGCaptionHelper uGCaptionHelper = UGCaptionHelper.LIZ;
                C0XV2 c0xv22 = c0xv2;
                uGCaptionHelper.getClass();
                String strLIZ = c0xv22.LIZ();
                if (strLIZ != null) {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 == null || (strCurrentShowTab = topTabAbility2.currentShowTab()) == null || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (currentShowTabNameMapId = topTabAbility.getCurrentShowTabNameMapId()) == null || (pair = currentShowTabNameMapId.get(strCurrentShowTab)) == null || (first = pair.getFirst()) == null) {
                        first = "";
                    }
                    int iOrdinal = reason.ordinal();
                    if (iOrdinal == CaptionDismissReason.CLICK_CLOSE_ICON.ordinal()) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("activity_name", strLIZ);
                        eventMapBuilderNewBuilder.appendParam("enter_from", first);
                        eventMapBuilderNewBuilder.appendParam("tab_id", "homepage_left_sidebar");
                        eventMapBuilderNewBuilder.appendParam("click_type", "close");
                        eventMapBuilderNewBuilder.appendParam("amount", c0xv22.LIZIZ());
                        eventMapBuilderNewBuilder.appendParam("caption_type", c0xv22.LJ());
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        UGCaptionHelper.LIZ(c0xv22.LJIIIIZZ(), eventMapBuilderNewBuilder);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_video_caption_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.UGCaptionHelper", "com.ss.android.ugc.campaign.UGCaptionHelper", "mobClick", "(Lcom/ss/android/ugc/campaign/model/Caption;Lcom/ss/android/ugc/aweme/homepage/caption/CaptionDismissReason;)V", "0");
                        return;
                    }
                    if (iOrdinal != CaptionDismissReason.CLICK_CAPTION.ordinal()) {
                        return;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("activity_name", strLIZ);
                    eventMapBuilderNewBuilder2.appendParam("enter_from", first);
                    eventMapBuilderNewBuilder2.appendParam("tab_id", "homepage_left_sidebar");
                    eventMapBuilderNewBuilder2.appendParam("click_type", "valid_click");
                    eventMapBuilderNewBuilder2.appendParam("amount", c0xv22.LIZIZ());
                    eventMapBuilderNewBuilder2.appendParam("caption_type", c0xv22.LJ());
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                    UGCaptionHelper.LIZ(c0xv22.LJIIIIZZ(), eventMapBuilderNewBuilder2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_video_caption_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.campaign.UGCaptionHelper", "com.ss.android.ugc.campaign.UGCaptionHelper", "mobClick", "(Lcom/ss/android/ugc/campaign/model/Caption;Lcom/ss/android/ugc/aweme/homepage/caption/CaptionDismissReason;)V", "0");
                }
            }
        }, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S2100000_20 aLambdaS69S2100000_20) {
        HashMap<String, Object> map;
        HashMap<String, HashMap<String, Object>> map2 = ((CreateRuleMather) aLambdaS69S2100000_20.l2).LIZIZ;
        String str = aLambdaS69S2100000_20.s0;
        String str2 = aLambdaS69S2100000_20.s1;
        if (map2 == null) {
            map = null;
        } else {
            String strLIZ = C826370WNc.LIZ(str);
            String strLIZ2 = C826370WNc.LIZ(str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(':');
            sb.append(strLIZ2);
            map = map2.get(StringBuilderCache.release(sb));
            if (map == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZ);
                sb2.append(":*");
                map = map2.get(StringBuilderCache.release(sb2));
                if (map == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("*:");
                    sb3.append(strLIZ2);
                    map = map2.get(StringBuilderCache.release(sb3));
                    if (map == null) {
                        map = map2.get("*:*");
                    }
                }
            }
        }
        HashMap<String, Object> map3 = map;
        if (map3 == null) {
            return null;
        }
        if (MuteModeService.LIZIZ.LIZIZ()) {
            HashMap map4 = new HashMap(map3);
            map4.put("muted", Boolean.TRUE);
            Lazy lazy = PhotosALog.LIZ;
            PhotosALog.LIZ("PhotosStateService", "全局静音模式开始，手动将当前场景设置为mute");
            return map4;
        }
        return map3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S2100000_20(String str, String str2, ScrollTarget scrollTarget, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = scrollTarget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S2100000_20(String str, C0XV2 c0xv2, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = c0xv2;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S2100000_20(CreateRuleMather createRuleMather, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = createRuleMather;
        this.s0 = str;
        this.s1 = str2;
    }
}
