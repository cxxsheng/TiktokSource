package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob;

import X.C1002310c54;
import X.C547560LSt;
import X.C972830bJW;
import X.C975750bOE;
import X.C979750bUg;
import X.C987290bgq;
import X.C989900bl3;
import X.C995440btz;
import X.C995480bu3;
import X.C997300bwz;
import X.C998170byO;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyHalfDialogMobHelper {
    public static final C972830bJW<NearbyHalfDialogMobHelper> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(62));
    public static final HashSet<String> LIZLLL = SetsKt__SetsKt.hashSetOf("content_url");
    public final NearbyPageType LIZ;
    public long LIZIZ;

    public final void LJII() {
        HashMap map = new HashMap();
        map.put("page_type", String.valueOf(this.LIZ.getServerCode()));
        map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZ));
        LIZIZ(map);
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            map.put("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
        }
        C1002310c54.LIZJ("nearby_half_screen_will_close", map);
    }

    public NearbyHalfDialogMobHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder) {
        C998170byO.LIZ(eventMapBuilder, "nearby_undertake");
        C998170byO.LIZ(eventMapBuilder, "nearby_half_screen");
        C998170byO.LIZ(eventMapBuilder, "nearby_subpage");
    }

    public static void LIZIZ(Map map) {
        C998170byO.LIZ(map, "nearby_undertake");
        C998170byO.LIZ(map, "nearby_half_screen");
        C998170byO.LIZ(map, "nearby_subpage");
    }

    public static void LJFF(NearbyPageType pageType) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        HashMap map = new HashMap();
        map.put("enter_from", C979750bUg.LJIIJ(pageType));
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(pageType);
        if (nearbyEnterStatusHelperLIZ != null && (strLIZIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZIZ()) != null) {
            map.put("enter_method", strLIZIZ);
        }
        map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
        map.put("page_type", String.valueOf(pageType.getServerCode()));
        LIZIZ(map);
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            map.put("life_extra_info", C987290bgq.LIZIZ(pageType));
        }
        C1002310c54.LIZJ("full_life_mall_channel", map);
    }

    public final void LIZJ(EventMapBuilder eventMapBuilder, C995440btz c995440btz) {
        int i;
        eventMapBuilder.appendParam("trigger_source", c995440btz.LIZ);
        eventMapBuilder.appendParam("style", c995440btz.LIZJ);
        eventMapBuilder.appendParam("attach_view_id", c995440btz.LIZLLL);
        eventMapBuilder.appendParam("setting_data_from", c995440btz.LJ);
        eventMapBuilder.appendParam("cold_start", C547560LSt.LIZ(c995440btz.LJFF));
        eventMapBuilder.appendParam("page_type", C979750bUg.LJI(this.LIZ));
        Boolean bool = c995440btz.LJI;
        if (bool != null) {
            if (bool.booleanValue()) {
                i = 1;
            } else {
                i = 2;
            }
            eventMapBuilder.appendParam("nearby_type", i);
        }
        Intrinsics.checkNotNull(eventMapBuilder);
        LIZ(eventMapBuilder);
        for (Map.Entry entry : ((LinkedHashMap) C987290bgq.LIZ(this.LIZ)).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
    }

    public final void LJIIIZ(final String str, final String str2, final boolean z) {
        final NearbyHalfScreenStruct halfScreen;
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.LIZ);
        if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0brY
                public CallbackRunnable _d_p;
                public final /* synthetic */ int c = 2;

                @Override // java.lang.Runnable
                public final void run() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                    eventMapBuilderNewBuilder.appendParam("style", halfScreen.getStyle());
                    eventMapBuilderNewBuilder.appendParam("attach_view_id", halfScreen.getId());
                    eventMapBuilderNewBuilder.appendParam("cache_type", this.c);
                    String str3 = str;
                    boolean z2 = z;
                    String str4 = str2;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper = this;
                    if (str3 != null) {
                        eventMapBuilderNewBuilder.appendParam("location_cache_type", str3);
                    }
                    if (!z2 && str4 != null) {
                        eventMapBuilderNewBuilder.appendParam("err_msg", str4);
                    }
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    nearbyHalfDialogMobHelper.getClass();
                    NearbyHalfDialogMobHelper.LIZ(eventMapBuilderNewBuilder);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("nearby_half_screen_cache_monitor", mapBuilder);
                }
            });
        }
    }

    public final void LIZLLL(final C995440btz showResult, final long j, final String str, final String str2, final Integer num) {
        Intrinsics.checkNotNullParameter(showResult, "showResult");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bu1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper = this.a;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", showResult.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("redirected", num);
                nearbyHalfDialogMobHelper.LIZJ(eventMapBuilderNewBuilder, showResult);
                String str3 = str;
                long j2 = j;
                String str4 = str2;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper2 = this.a;
                if (StringUtilsKt.isNonNullOrEmpty(str3)) {
                    eventMapBuilderNewBuilder.appendParam("content_schema", str3);
                }
                if (j2 > 0) {
                    eventMapBuilderNewBuilder.appendParam("duration", j2);
                }
                if (StringUtilsKt.isNonNullOrEmpty(str4)) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str4);
                }
                nearbyHalfDialogMobHelper2.getClass();
                NearbyHalfDialogMobHelper.LIZ(eventMapBuilderNewBuilder);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_half_screen_content_load", mapBuilder);
            }
        });
    }

    public static void LJI(final NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper, final C995440btz showResult, String str, Boolean bool, String str2, String str3, boolean z, int i) {
        final boolean z2 = z;
        final String str4 = str2;
        final Boolean bool2 = bool;
        final String str5 = str;
        final String str6 = null;
        if ((i & 2) != 0) {
            str5 = null;
        }
        final String str7 = null;
        if ((i & 8) != 0) {
            bool2 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) == 0) {
            str6 = str3;
        }
        if ((i & 64) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(showResult, "showResult");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bu0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1B2O fragment;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper2 = this.a;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", showResult.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("is_login", C547560LSt.LIZ(Boolean.valueOf(AccountProxyService.userService().isLogin())));
                nearbyHalfDialogMobHelper2.LIZJ(eventMapBuilderNewBuilder, showResult);
                C995440btz c995440btz = showResult;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper3 = this.a;
                String str8 = str5;
                String str9 = str7;
                Boolean bool3 = bool2;
                String str10 = str4;
                String str11 = str6;
                boolean z3 = z2;
                if (c995440btz.LIZIZ == 1) {
                    eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - nearbyHalfDialogMobHelper3.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("on_right_tab", C547560LSt.LIZ(Boolean.valueOf(C980830bWQ.LIZJ(nearbyHalfDialogMobHelper3.LIZ))));
                }
                if (StringUtilsKt.isNonNullOrEmpty(str8)) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str8);
                }
                if (Intrinsics.areEqual(str8, "content_schema_invalid") || Intrinsics.areEqual(str8, "content_page_empty")) {
                    eventMapBuilderNewBuilder.appendParam("content_schema", str9);
                }
                if (bool3 != null) {
                    bool3.booleanValue();
                    eventMapBuilderNewBuilder.appendParam("pre_parse", C547560LSt.LIZ(bool3));
                }
                if (str10 != null) {
                    eventMapBuilderNewBuilder.appendParam("enter_from", str10);
                }
                if (str11 != null) {
                    eventMapBuilderNewBuilder.appendParam("enter_method", str11);
                }
                eventMapBuilderNewBuilder.appendParam("half_type", "common");
                eventMapBuilderNewBuilder.appendParam("use_annie_x", C547560LSt.LIZ(Boolean.valueOf(z3)));
                NearbyPageType nearbyPageType = nearbyHalfDialogMobHelper3.LIZ;
                if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                    eventMapBuilderNewBuilder.appendParam("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(this.a.LIZ);
                if (interfaceC983780bbBLIZ != null) {
                    fragment = interfaceC983780bbBLIZ.getFragment();
                } else {
                    fragment = null;
                }
                if (fragment != null) {
                    Intrinsics.checkNotNull(mapBuilder);
                    C1008860cFd.LJIILLIIL(fragment, "nearby_half_screen_show_result", "c941399.d0", mapBuilder);
                } else {
                    Intrinsics.checkNotNull(mapBuilder);
                    C1002310c54.LIZJ("nearby_half_screen_show_result", mapBuilder);
                }
            }
        });
    }

    public static void LJIIIIZZ(final NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper, final int i, final int i2, final String attachViewId, final String type, String str, Object obj, int i3) {
        final String str2 = str;
        final Object obj2 = null;
        if ((i3 & 16) != 0) {
            str2 = null;
        }
        if ((i3 & 32) == 0) {
            obj2 = obj;
        }
        Intrinsics.checkNotNullParameter(attachViewId, "attachViewId");
        Intrinsics.checkNotNullParameter(type, "type");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01zK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", i);
                eventMapBuilderNewBuilder.appendParam("style", i2);
                eventMapBuilderNewBuilder.appendParam("attach_view_id", attachViewId);
                eventMapBuilderNewBuilder.appendParam("type", type);
                String str3 = str2;
                Object obj3 = obj2;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper2 = nearbyHalfDialogMobHelper;
                if (str3 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str3);
                }
                if (obj3 != null) {
                    eventMapBuilderNewBuilder.appendParam("action", obj3);
                }
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                nearbyHalfDialogMobHelper2.getClass();
                NearbyHalfDialogMobHelper.LIZ(eventMapBuilderNewBuilder);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_half_screen_jsb_monitor", mapBuilder);
            }
        });
    }

    public final void LJ(int i, final long j, final String attachViewId, final int i2, final boolean z, final Integer num, final String str, final boolean z2) {
        Intrinsics.checkNotNullParameter(attachViewId, "attachViewId");
        final C995440btz c995440btzLIZ = C995480bu3.LIZ(i, new Function1<C995440btz, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper$mobDialogShowStatus$mobParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C995440btz c995440btz) {
                C995440btz build = c995440btz;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.LIZJ = i2;
                String str2 = attachViewId;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                build.LIZLLL = str2;
                build.LJ = num;
                build.LJFF = Boolean.valueOf(z);
                build.LJI = Boolean.valueOf(z2);
                return Unit.INSTANCE;
            }
        });
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bu2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper = this.a;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", j);
                String str2 = str;
                if (str2 == null) {
                    str2 = "default";
                }
                eventMapBuilderNewBuilder.appendParam("close_type", str2);
                nearbyHalfDialogMobHelper.LIZJ(eventMapBuilderNewBuilder, c995440btzLIZ);
                this.a.getClass();
                eventMapBuilderNewBuilder.appendParam("adjust_horizontal_times", 0);
                this.a.getClass();
                eventMapBuilderNewBuilder.appendParam("adjust_vertical_times", 0);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_half_screen_show_duration", mapBuilder);
            }
        });
    }
}
