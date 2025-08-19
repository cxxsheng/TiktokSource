package com.ss.android.ugc.aweme.poi.profile;

import X.C1002310c54;
import X.C19408410pj;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.profile.GroupBuyingEntryService;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class GroupBuyingEntryService implements InterfaceC19407610pb {
    public static final GroupBuyingEntryService a = new GroupBuyingEntryService();
    public static String b;
    public static boolean c;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public final JSONObject LIZ(C19408410pj c19408410pj) {
        String str;
        CardEntry cardEntry;
        try {
            if (c19408410pj == null || (cardEntry = c19408410pj.LIZLLL) == null || (str = cardEntry.cardData) == null) {
                str = "";
            }
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pr.gro2", "gcard", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LIZIZ(C19408410pj c19408410pj) {
        String uid;
        User user;
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(X.C19408410pj r6) {
        /*
            r5 = this;
            r2 = 0
            if (r6 == 0) goto L4
            goto L6
        L4:
            r1 = r2
            goto L10
        L6:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r6.LJ     // Catch: org.json.JSONException -> L18
            if (r1 == 0) goto L4
            java.lang.String r0 = "life_trace_session_id"
            java.lang.Object r1 = r1.get(r0)     // Catch: org.json.JSONException -> L18
        L10:
            boolean r0 = r1 instanceof java.lang.String     // Catch: org.json.JSONException -> L18
            if (r0 == 0) goto L26
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2     // Catch: org.json.JSONException -> L18
            return r2
        L18:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.pr.gro2"
            java.lang.String r0 = "gtra1sesid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = ""
        L26:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.profile.GroupBuyingEntryService.LIZLLL(X.10pj):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    public final void LJ(C19408410pj c19408410pj) throws JSONException {
        Object obj;
        String str;
        Object obj2;
        Number number;
        String uid;
        String uid2;
        String uid3;
        User user;
        User user2;
        User user3;
        User user4;
        JSONObject jSONObjectLIZ;
        Map<String, Object> map;
        String strOpt = "mcars";
        String strLIZIZ = LIZIZ(c19408410pj);
        String uid4 = null;
        if (c19408410pj != null && (map = c19408410pj.LJ) != null) {
            obj = map.get("PARAM_IS_NEW_PROFILE_STYLE");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            str = "new";
        } else {
            str = "old";
        }
        try {
            JSONObject jSONObjectLIZ2 = LIZ(c19408410pj);
            if (jSONObjectLIZ2 != null) {
                obj2 = jSONObjectLIZ2.get("product_cnt");
            } else {
                obj2 = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pr.gro2", "mcars", "java/lang/Exception", ProfileManager.VERSION);
            obj2 = 0;
        }
        try {
            jSONObjectLIZ = LIZ(c19408410pj);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.pr.gro2", strOpt, "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jSONObjectLIZ != null) {
            strOpt = jSONObjectLIZ.opt("life_homepage_type");
            number = strOpt;
        } else {
            number = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZIZ);
        if (c19408410pj != null && (user4 = c19408410pj.LIZJ) != null) {
            uid = user4.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("merchant_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("action_type", "banner");
        eventMapBuilderNewBuilder.appendParam("page_type", str);
        eventMapBuilderNewBuilder.appendParam("product_cnt", obj2);
        if (c19408410pj != null && (user3 = c19408410pj.LIZJ) != null) {
            uid2 = user3.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
        if (number instanceof Integer) {
            if (number.intValue() == 0 || 1 == number.intValue()) {
                eventMapBuilderNewBuilder.appendParam("life_homepage_type", number);
                if (c19408410pj != null && (user = c19408410pj.LIZJ) != null) {
                    uid3 = user.getUid();
                } else {
                    uid3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("pro_user_id", uid3);
            }
            if (2 == number.intValue()) {
                eventMapBuilderNewBuilder.appendParam("life_homepage_type", number);
                if (c19408410pj != null && (user2 = c19408410pj.LIZJ) != null) {
                    uid4 = user2.getUid();
                }
                eventMapBuilderNewBuilder.appendParam("assi_user_id", uid4);
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("more_project_entrance_show", mapBuilder);
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        final JSONObject jSONObject = (JSONObject) IMExtKt.LJIJJLI(new ALambdaS869S0100000_38(c19408410pj, 503), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        return new InterfaceC19408910po(jSONObject) { // from class: X.114j
            public boolean a;

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                String str = GroupBuyingEntryService.b;
                if (str != null) {
                    PoiServiceImpl.LLJJJJLIIL().LIZIZ(str);
                }
                GroupBuyingEntryService.b = null;
            }

            {
                Object objValueOf;
                boolean zBooleanValue;
                if (jSONObject == null) {
                    objValueOf = null;
                } else {
                    try {
                        objValueOf = Boolean.valueOf(jSONObject.optBoolean("enable_preload"));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pr.GroupBuyingEntryService$initCardEntry$1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        objValueOf = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objValueOf);
                    }
                }
                Result.m1866constructorimpl(objValueOf);
                Boolean bool = (Boolean) (Result.m1872isFailureimpl(objValueOf) ? null : objValueOf);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.a = zBooleanValue;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                Object objCreateFailure;
                boolean zBooleanValue;
                String str;
                iProfileCardEntryView2.LIZJ(c19408410pj2);
                Object obj = null;
                try {
                    CardEntry cardEntry = c19408410pj2.LIZLLL;
                    if (cardEntry != null) {
                        str = cardEntry.cardData;
                    } else {
                        str = null;
                    }
                    JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str);
                    if (jSONObjectOrNull != null) {
                        objCreateFailure = Boolean.valueOf(jSONObjectOrNull.optBoolean("enable_preload"));
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pr.GroupBuyingEntryService$initCardEntry$1", "oucarep", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.a = zBooleanValue;
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) throws JSONException {
                if (z) {
                    GroupBuyingEntryService.a.LJ(c19408410pj2);
                    if (this.a) {
                        IHunterPreActiveService.LIZ.getClass();
                        C1561810qdU.LIZIZ.LIZ("poi_merchant_shop_show", "homepage_card_entry", new ArrayList());
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:68:0x00ff  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0103  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0112  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0114  */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
            @Override // X.InterfaceC19408910po
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJFF(X.C19408410pj r22, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r23, androidx.fragment.app.FragmentActivity r24) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 827
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C194834114j.LJFF(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):boolean");
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) throws JSONException {
                if (z2) {
                    if (z && !GroupBuyingEntryService.c) {
                        GroupBuyingEntryService.a.LJ(c19408410pj2);
                        GroupBuyingEntryService.c = true;
                        return;
                    }
                    return;
                }
                GroupBuyingEntryService.c = false;
            }
        };
    }
}
