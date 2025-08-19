package com.ss.android.ugc.aweme.follow.touch;

import X.AbstractC1005910cAs;
import X.AbstractC1007290cD6;
import X.AbstractC1021500ca1;
import X.C1006820cCL;
import X.C1013470cN4;
import X.C1014070cO2;
import X.C1021060cZJ;
import X.C1021070cZK;
import X.C1021350cZm;
import X.C1021510ca2;
import X.C1021790caU;
import X.C1022310cbK;
import X.C142P;
import X.C142S;
import X.C19343610fH;
import X.C19929112rW;
import X.C20236313zy;
import X.C2397141Ilx;
import X.C964830b6c;
import X.InterfaceC1021410cZs;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.homepage.touch.ClientEnableTabType;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class FollowMsgReachClient implements InterfaceC1021410cZs {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(541));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 403));

    @Override // X.InterfaceC1021410cZs
    public final void LJIILIIL(C1021060cZJ entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
    }

    @Override // X.InterfaceC1021410cZs
    public final String getTabId() {
        return "homepage_follow";
    }

    @Override // X.InterfaceC1021410cZs
    public final ClientEnableTabType LJIIZILJ() {
        return ClientEnableTabType.TOP_AND_BOTTOM_BAR;
    }

    @Override // X.InterfaceC1021410cZs
    public final void LIZ(C1021510ca2 data) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        String str2 = data.LIZLLL;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        C142S.LJ = str2;
        Iterator<T> it = data.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1021060cZJ) next).LIZ, "follow_content_update")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1021060cZJ c1021060cZJ = (C1021060cZJ) next;
        if (c1021060cZJ != null && (str = c1021060cZJ.LIZJ) != null) {
            try {
                JsonObject jsonObject = (JsonObject) Json.INSTANCE.getGson().fromJson(str, JsonObject.class);
                C142P c142p = C142P.LIZ;
                C142P.LJIIJ = jsonObject.get("count").getAsInt();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tou.fol4", "prnotcou", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("FollowMsgReachClient", "processNoticeCount, parse error", e);
            }
        }
    }

    @Override // X.InterfaceC1021410cZs
    public final Map<String, String> LJI(C1021060cZJ entity) {
        String asString;
        String str;
        Intrinsics.checkNotNullParameter(entity, "entity");
        try {
            JsonObject jsonObject = (JsonObject) Json.INSTANCE.getGson().fromJson(entity.LIZJ, JsonObject.class);
            HashMap map = new HashMap();
            JsonElement jsonElement = jsonObject.get("anchor_user_id");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            map.put("bubble_anchor_id", asString);
            JsonElement jsonElement2 = jsonObject.get("has_sp_live_room");
            boolean z = false;
            if (jsonElement2 != null && jsonElement2.getAsBoolean()) {
                z = true;
            }
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_follow_dot_live_scene", str);
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tou.fol4", "ocol1mp", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    @Override // X.InterfaceC1021410cZs
    public final Object LJIIIZ(C1021060cZJ entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (C142P.LIZ.LJIJ().LIZ == 0) {
            Object objCreateFailure = ResultKt.createFailure(new Throwable("follow red point switch off"));
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
        if ((Intrinsics.areEqual(entity.LIZ, "follow_live_text_dot") || Intrinsics.areEqual(entity.LIZ, "follow_invaluable_live_bubble")) && !LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            Object objCreateFailure2 = ResultKt.createFailure(new Throwable("live is not available"));
            Result.m1866constructorimpl(objCreateFailure2);
            return objCreateFailure2;
        }
        if (AccountProxyService.userService().isLogin() && !TextUtils.isEmpty(AccountProxyService.userService().getCurUserId())) {
            Result.m1866constructorimpl("success");
            return "success";
        }
        Object objCreateFailure3 = ResultKt.createFailure(new Throwable("not login"));
        Result.m1866constructorimpl(objCreateFailure3);
        return objCreateFailure3;
    }

    @Override // X.InterfaceC1021410cZs
    public final boolean LJIIJ(AbstractC1021500ca1 trigger) {
        String curUserId;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (AccountProxyService.userService().isLogin() && (curUserId = AccountProxyService.userService().getCurUserId()) != null && !StringsKt__StringsKt.isBlank(curUserId)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("block request, trigger = ");
        sb.append(trigger.LIZ());
        sb.append(" Switch Status = ");
        sb.append(C142P.LIZ.LJIJ().LIZ);
        sb.append(", active label = ");
        PortraitCenterService.LJIIJ.getClass();
        sb.append(C19929112rW.LIZ().getPortraitAsInt("enter_homepage_follow_label", -1));
        sb.append(", check is Login");
        ALog.i("FollowMsgReachClient", StringBuilderCache.release(sb));
        return true;
    }

    @Override // X.InterfaceC1021410cZs
    public final Map<String, Object> LJIIIIZZ(C1006820cCL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_live_high_active", Boolean.valueOf(C2397141Ilx.LIZIZ.LJJLIIJ().LIZLLL()));
        C142P c142p = C142P.LIZ;
        linkedHashMap.put("last_enter_follow_tab_time", Long.valueOf(Long.parseLong(c142p.LJFF())));
        PortraitCenterService.LJIIJ.getClass();
        linkedHashMap.put("follow_tab_activity_level_label", Integer.valueOf(C19929112rW.LIZ().getPortraitAsInt("enter_homepage_follow_label", -1)));
        if (!Intrinsics.areEqual(context.LIZ, C1021790caU.LIZJ) && !Intrinsics.areEqual(context.LIZ, C1014070cO2.LIZJ) && c142p.LJIJ().LIZJ > 0) {
            linkedHashMap.put("no_need_follow_update_info", Boolean.TRUE);
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            linkedHashMap.put("address_book_access", Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()));
        }
        linkedHashMap.put("follow_group_id", Long.valueOf(C20236313zy.LIZ.LIZ().getId()));
        return linkedHashMap;
    }

    @Override // X.InterfaceC1021410cZs
    public final boolean LJIILJJIL(C1021060cZJ entity) {
        int asInt;
        Integer numValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(entity, "entity");
        try {
            JsonObject jsonObject = (JsonObject) Json.INSTANCE.getGson().fromJson(entity.LIZJ, JsonObject.class);
            JsonElement jsonElement = jsonObject.get("group");
            if (jsonElement != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = -1;
            }
            JsonElement jsonElement2 = jsonObject.get("count");
            String asString = null;
            if (jsonElement2 != null) {
                numValueOf = Integer.valueOf(jsonElement2.getAsInt());
            } else {
                numValueOf = null;
            }
            Integer numLJIIZILJ = entity.LJFF.LJIIZILJ();
            if (numLJIIZILJ != null) {
                iIntValue = numLJIIZILJ.intValue();
            } else {
                iIntValue = 0;
            }
            JsonElement jsonElement3 = jsonObject.get("notice_name");
            if (jsonElement3 != null) {
                asString = jsonElement3.getAsString();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
            eventMapBuilderNewBuilder.appendParam("notice_type", asString);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            eventMapBuilderNewBuilder.appendParam("author_type", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder.appendParam("number_cnt", numValueOf);
            eventMapBuilderNewBuilder.appendParam("new_source", entity.LJI.LIZ());
            eventMapBuilderNewBuilder.appendParam("is_from_message_reach", Boolean.TRUE);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient", "com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient", "logFollowTabNoticeClick", "(Lcom/ss/android/ugc/aweme/homepage/touch/MsgReachEntity;)V", "0");
            String str = "";
            if (C1022310cbK.LIZ(Integer.valueOf(asInt))) {
                if (asInt == 491) {
                    str = "popover_avatar_live";
                }
                LJIJI(this, entity, "homepage_bubble_withdraw", "click", null, str, 8);
                return false;
            }
            switch (iIntValue) {
                case 101:
                    str = "badge_dot_default";
                    break;
                case 102:
                    str = "badge_text";
                    break;
                case 103:
                    str = "badge_number";
                    break;
            }
            LJIJI(this, entity, "homepage_red_dot_withdraw", "click", str, null, 16);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tou.fol4", "lfoltabnotcl", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("FollowMsgReachClient", "logFollowTabNoticeClick, parse error", e);
            return false;
        }
    }

    @Override // X.InterfaceC1021410cZs
    public final void LJIILL(C1013470cN4 c1013470cN4, Object mrContext) {
        Intrinsics.checkNotNullParameter(mrContext, "mrContext");
    }

    @Override // X.InterfaceC1021410cZs
    public final void LJIJ(C1021060cZJ entity, int i) {
        Intrinsics.checkNotNullParameter(entity, "entity");
    }

    @Override // X.InterfaceC1021410cZs
    public final String LIZIZ(AbstractC1021500ca1 trigger, C964830b6c params) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // X.InterfaceC1021410cZs
    public final Map<String, Object> LIZJ(C1021350cZm component, C1013470cN4 c1013470cN4) {
        Intrinsics.checkNotNullParameter(component, "component");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1021410cZs
    public final Map<String, Object> LIZLLL(C1021060cZJ entity, boolean z) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1021410cZs
    public final void LJFF(C1021060cZJ entity, AbstractC1007290cD6 reason) {
        int asInt;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            JsonElement jsonElement = ((JsonObject) Json.INSTANCE.getGson().fromJson(entity.LIZJ, JsonObject.class)).get("group");
            if (jsonElement != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = -1;
            }
            C142P.LIZ.LJJIII(asInt, true, false, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tou.fol4", "ocom2fai", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("FollowMsgReachClient", "onComponentFailed, parse error", e);
        }
    }

    @Override // X.InterfaceC1021410cZs
    public final void LJIILLIIL(C1021060cZJ entity, DismissReason reason) {
        IHomeBottomTabAbility bottomTabAbility;
        String strCurrentShowTab;
        ITopTabAbility topTabAbility;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C142P.LIZ.LJJIIJZLJL();
        String strCurrentShowTab2 = null;
        C142S.LJIIJ = null;
        try {
            int asInt = ((JsonObject) Json.INSTANCE.getGson().fromJson(entity.LIZJ, JsonObject.class)).get("group").getAsInt();
            if (C1022310cbK.LIZ(Integer.valueOf(asInt))) {
                String str = "popover_avatar_live";
                if (reason == DismissReason.Timeout) {
                    if (asInt != 491) {
                        str = "";
                    }
                    LJIJI(this, entity, "homepage_red_dot_withdraw", "time_out", null, str, 8);
                    return;
                }
                if (reason == DismissReason.UserAction) {
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        strCurrentShowTab2 = bottomTabAbility2.currentShowTab();
                    }
                    if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_home") ? (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null : (topTabAbility = EzHomePage.getTopTabAbility()) == null || (strCurrentShowTab = topTabAbility.currentSelectTab(true)) == null) {
                        strCurrentShowTab = "";
                    }
                    if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_follow")) {
                        if (asInt != 491) {
                            str = "";
                        }
                        LJIJI(this, entity, "homepage_bubble_withdraw", "user_action", null, str, 8);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tou.fol4", "lbubsfa", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("FollowMsgReachClient", "logBubbleShowFail, parse error", e);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|2|99|3|(1:5)(1:15)|6|(1:8)(1:14)|9|(28:11|(1:17)|21|101|(3:23|24|(1:26)(1:27))(1:28)|29|(1:31)|32|(1:34)|93|39|40|(1:44)|45|(1:47)(1:61)|48|(1:50)(1:60)|51|(1:53)(1:59)|54|(1:56)(1:58)|57|91|62|95|(3:97|64|(3:66|(1:68)|71)(0))(5:72|73|78|(1:80)|81)|82|83)(1:18)|(1:20)(1:21)|101|(0)(0)|29|(0)|32|(0)|93|39|40|(17:42|44|45|(0)(0)|48|(0)(0)|51|(0)(0)|54|(0)(0)|57|91|62|95|(0)(0)|82|83)(0)|89|90|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e4, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.aw.fo.tou.fol4", "lfoltabnots", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.agilelogger.ALog.w("FollowMsgReachClient", "logFollowTabNoticeShow", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[Catch: Exception -> 0x00e6, TRY_LEAVE, TryCatch #4 {Exception -> 0x00e6, blocks: (B:3:0x001c, B:5:0x0032, B:6:0x0036, B:8:0x003c, B:9:0x0040, B:11:0x0050, B:13:0x005a, B:17:0x0063, B:20:0x0076, B:23:0x007e, B:18:0x006c), top: B:99:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d A[Catch: Exception -> 0x00e4, TryCatch #5 {Exception -> 0x00e4, blocks: (B:24:0x0084, B:26:0x0088, B:29:0x0095, B:31:0x00bc, B:32:0x00c1, B:34:0x00dc, B:28:0x008d), top: B:101:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc A[Catch: Exception -> 0x00e4, TryCatch #5 {Exception -> 0x00e4, blocks: (B:24:0x0084, B:26:0x0088, B:29:0x0095, B:31:0x00bc, B:32:0x00c1, B:34:0x00dc, B:28:0x008d), top: B:101:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc A[Catch: Exception -> 0x00e4, TRY_LEAVE, TryCatch #5 {Exception -> 0x00e4, blocks: (B:24:0x0084, B:26:0x0088, B:29:0x0095, B:31:0x00bc, B:32:0x00c1, B:34:0x00dc, B:28:0x008d), top: B:101:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0109 A[Catch: Exception -> 0x024e, TRY_ENTER, TryCatch #1 {Exception -> 0x024e, blocks: (B:39:0x00f1, B:42:0x0109, B:45:0x0111, B:47:0x0119, B:48:0x011d, B:50:0x0123, B:51:0x012b, B:53:0x0133, B:54:0x0137, B:56:0x013f, B:57:0x0143), top: B:93:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0119 A[Catch: Exception -> 0x024e, TryCatch #1 {Exception -> 0x024e, blocks: (B:39:0x00f1, B:42:0x0109, B:45:0x0111, B:47:0x0119, B:48:0x011d, B:50:0x0123, B:51:0x012b, B:53:0x0133, B:54:0x0137, B:56:0x013f, B:57:0x0143), top: B:93:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0123 A[Catch: Exception -> 0x024e, TryCatch #1 {Exception -> 0x024e, blocks: (B:39:0x00f1, B:42:0x0109, B:45:0x0111, B:47:0x0119, B:48:0x011d, B:50:0x0123, B:51:0x012b, B:53:0x0133, B:54:0x0137, B:56:0x013f, B:57:0x0143), top: B:93:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133 A[Catch: Exception -> 0x024e, TryCatch #1 {Exception -> 0x024e, blocks: (B:39:0x00f1, B:42:0x0109, B:45:0x0111, B:47:0x0119, B:48:0x011d, B:50:0x0123, B:51:0x012b, B:53:0x0133, B:54:0x0137, B:56:0x013f, B:57:0x0143), top: B:93:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f A[Catch: Exception -> 0x024e, TryCatch #1 {Exception -> 0x024e, blocks: (B:39:0x00f1, B:42:0x0109, B:45:0x0111, B:47:0x0119, B:48:0x011d, B:50:0x0123, B:51:0x012b, B:53:0x0133, B:54:0x0137, B:56:0x013f, B:57:0x0143), top: B:93:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1021410cZs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C1021060cZJ r56, X.AbstractC1005910cAs r57) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient.LJIIJJI(X.0cZJ, X.0cAs):void");
    }

    @Override // X.InterfaceC1021410cZs
    public final void LJII(C1021060cZJ entity, int i, C1021070cZK blocked) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(blocked, "blocked");
    }

    @Override // X.InterfaceC1021410cZs
    public final void LJIIL(List<String> fetchTabs, C1013470cN4 c1013470cN4, Object mrContext) {
        Intrinsics.checkNotNullParameter(fetchTabs, "fetchTabs");
        Intrinsics.checkNotNullParameter(mrContext, "mrContext");
    }

    @Override // X.InterfaceC1021410cZs
    public final void LJ(C1021060cZJ oldEntity, C1021060cZJ newEntity, AbstractC1005910cAs result) {
        int asInt;
        Intrinsics.checkNotNullParameter(oldEntity, "oldEntity");
        Intrinsics.checkNotNullParameter(newEntity, "newEntity");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            Json json = Json.INSTANCE;
            JsonObject jsonObject = (JsonObject) json.getGson().fromJson(newEntity.LIZJ, JsonObject.class);
            JsonElement jsonElement = jsonObject.get("group");
            if (jsonElement != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = -1;
            }
            C142P.LIZ.LJJIJIL(new NoticeCount(0, asInt, 0, null, 1, 0L, 2, 0, 0, (List) json.getGson().fromJson(jsonObject.get("interpose_aweme_id"), new TypeToken<List<? extends String>>() { // from class: X.01nF
            }.getType()), (List) json.getGson().fromJson(jsonObject.get("insert_room_ids"), new TypeToken<List<? extends String>>() { // from class: X.01nG
            }.getType()), 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1));
            C142S.LJIIJ = newEntity.LJI.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tou.fol4", "ocom2rep", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("FollowMsgReachClient", "onComponentReplace, parse error", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient r10, X.C1021060cZJ r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, int r16) {
        /*
            r2 = r15
            r4 = r14
            r0 = r16 & 8
            java.lang.String r5 = ""
            if (r0 == 0) goto L9
            r4 = r5
        L9:
            r0 = r16 & 16
            if (r0 == 0) goto Le
            r2 = r5
        Le:
            r10.getClass()
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.api.IHomepageDetailService r8 = com.ss.android.ugc.aweme.service.HomepageDetailService.LIZ()
            boolean r9 = X.C157600cF.LIZ
            r1 = 0
            if (r9 == 0) goto La7
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r6 = r0.getCurrentActivity()
            boolean r0 = r6 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto La5
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6
            if (r6 == 0) goto La5
            com.ss.android.ugc.aweme.service.TabChangeService r0 = com.ss.android.ugc.aweme.service.TabChangeServiceImpl.LIZJ()
            X.1BQH r0 = r0.LIZ(r6)
        L34:
            if (r0 == 0) goto La5
            java.lang.String r7 = r0.sc()
        L3a:
            if (r9 == 0) goto L9c
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r6 = r0.getCurrentActivity()
            boolean r0 = r6 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L49
            r1 = r6
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
        L49:
            java.lang.String r1 = r8.LJIILLIIL(r1, r7)
            java.lang.String r0 = "enter_from"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "tab_id"
            java.lang.String r0 = "homepage_follow"
            r3.appendParam(r1, r0)
            java.lang.String r1 = r11.LIZ
            if (r1 != 0) goto L5e
            r1 = r5
        L5e:
            java.lang.String r0 = "component_id"
            r3.appendParam(r0, r1)
            java.lang.String r0 = r11.LIZ
            if (r0 == 0) goto L68
            r5 = r0
        L68:
            java.lang.String r0 = "biz_id"
            r3.appendParam(r0, r5)
            java.lang.String r0 = "withdraw_reason"
            r1 = r13
            r3.appendParam(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r4)
            if (r0 == 0) goto L7e
            java.lang.String r0 = "dot_type"
            r3.appendParam(r0, r4)
        L7e:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r2)
            if (r0 == 0) goto L89
            java.lang.String r0 = "bubble_type"
            r3.appendParam(r0, r2)
        L89:
            java.util.Map r1 = r3.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient"
            java.lang.String r3 = "com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient"
            java.lang.String r4 = "logFollowNoticeWithDraw"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/homepage/touch/MsgReachEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r6 = "0"
            r0 = r12
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L9c:
            kotlin.Lazy r0 = r10.LIZ
            java.lang.Object r1 = r0.getValue()
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            goto L49
        La5:
            r7 = r1
            goto L3a
        La7:
            kotlin.Lazy r0 = r10.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0cZ4 r0 = (X.InterfaceC1020910cZ4) r0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient.LJIJI(com.ss.android.ugc.aweme.follow.touch.FollowMsgReachClient, X.0cZJ, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
