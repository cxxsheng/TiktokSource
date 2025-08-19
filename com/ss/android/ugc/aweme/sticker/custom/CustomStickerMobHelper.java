package com.ss.android.ugc.aweme.sticker.custom;

import X.C1G59;
import X.C418520GMl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfigHelper;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS1S5000000_4;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CustomStickerMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI() {
        CreativeMonitorExperiment.LJII("sticker_cutout_mobile_model_load", AFLambdaS371S0000000_16.get$arr$(367));
    }

    public static void LJII() {
        CreativeMonitorExperiment.LJII("sticker_cutout_mobile_model_load_success", AFLambdaS371S0000000_16.get$arr$(368));
    }

    public static void LJIIIZ(boolean z) {
        CreativeMonitorExperiment.LJII("sticker_cutout_mobile_model_init_result", new ALambdaS26S0010000_16(z, 59));
    }

    public static void LJIIJ(boolean z) {
        CreativeMonitorExperiment.LJII("sticker_cutout_mobile_model_load_result", new ALambdaS26S0010000_16(z, 60));
    }

    public static void LJIIJJI(boolean z) {
        CreativeMonitorExperiment.LJII("sticker_cutout_mobile_model_start_result", new ALambdaS26S0010000_16(z, 61));
    }

    public static void LJIIIIZZ(String str, String str2) {
        CreativeMonitorExperiment.LJII("custom_sticker_edit_page_show", new ALambdaS23S2000000_16(str2, str, 9));
    }

    public static void LJIIL(final int i, final long j) {
        CreativeMonitorExperiment.LJII("sticker_cutout_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper$mobStickerCutoutTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("time", j);
                Lazy lazy = SaliencyCutoutConfigHelper.LIZ;
                creativeMobEvent.appendParam("custom_cutout_model_type", SaliencyCutoutConfigHelper.LIZJ(i));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final String str, final String str2, final String str3) {
        CreativeMonitorExperiment.LJII("custom_sticker_edit_page_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper$mobClickCustomAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str2);
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("click", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(final int i, final String str, final String str2) {
        CreativeMonitorExperiment.LJII("custom_sticker_cutout_error", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper$mobCutoutError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("message", str);
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam(PushMessageHelper.ERROR_MESSAGE, str2);
                return Unit.INSTANCE;
            }
        });
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomStickerMobHelper.kt # mobCutoutError: message=");
        sb.append(str);
        sb.append(", error_code=");
        sb.append(i);
        sb.append(", error_message=");
        sb.append(str2);
        C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
    }

    public static void LJ(final String str, final String str2, final String str3, final String str4) {
        CreativeMonitorExperiment.LJII("click_remove_background", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper$mobClickRemove$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", "video_edit_page");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("content_source", str2);
                creativeMobEvent.appendParam("content_type", str3);
                creativeMobEvent.appendParam("creation_id", str4);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5) {
        CreativeMonitorExperiment.LJII("choose_diy_prop_material", new ALambdaS1S5000000_4(str, str2, str3, str4, str5, 0));
    }

    public static void LIZLLL(String shootWay, String contentSource, String contentType, String creationId, String entrance, TrackingContext trackingContext) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        CreativeMonitorExperiment.LJFF("click_diy_prop_entrance", trackingContext, new ALambdaS1S5000000_4(shootWay, contentSource, contentType, creationId, entrance, 1));
    }

    public static void LIZIZ(final String str, final String str2, final String str3, final boolean z, final String str4, final String str5, final Boolean bool) {
        CreativeMonitorExperiment.LJII("click_diy_prop_confirm", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper$mobClickConfirm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str6;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", "video_edit_page");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("content_source", str2);
                creativeMobEvent.appendParam("content_type", str3);
                creativeMobEvent.appendParam("remove_background", z ? 1 : 0);
                creativeMobEvent.appendParam("creation_id", str4);
                creativeMobEvent.appendParam("entrance", str5);
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    str6 = ProfileManager.VERSION;
                } else {
                    str6 = "0";
                }
                creativeMobEvent.appendParam("is_social_camera", str6);
                return Unit.INSTANCE;
            }
        });
    }
}
