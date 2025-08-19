package com.ss.android.ugc.aweme.openplatform.commonability.handler.ability;

import X.C0LEV;
import X.C0LG1;
import X.C0LG2;
import X.C0LG4;
import X.C0LG6;
import X.C0LG8;
import X.C0LG9;
import X.C0LGA;
import X.C0LGB;
import X.C0LHO;
import X.C535900KtF;
import X.C543730LEa;
import X.C544600LHj;
import X.C544620LHl;
import X.C544680LHr;
import X.InterfaceC544550LHe;
import X.InterfaceC544590LHi;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class JumpProfileHandler implements InterfaceC544590LHi {
    public final InterfaceC544590LHi LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC544590LHi
    public final C544620LHl LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC544590LHi
    public final Object LIZLLL(String str, List list, InterfaceC544550LHe interfaceC544550LHe, ContinuationImpl continuationImpl) {
        return this.LIZ.LIZLLL(str, list, interfaceC544550LHe, continuationImpl);
    }

    @Override // X.InterfaceC544590LHi
    public final Context getContext() {
        return this.LIZ.getContext();
    }

    @Override // X.InterfaceC544590LHi
    public final C544600LHj getRequest() {
        return this.LIZ.getRequest();
    }

    @Override // X.InterfaceC544590LHi
    public final String getScope() {
        return this.LIZ.getScope();
    }

    @Override // X.InterfaceC544590LHi
    public final Object requestCheckPermission(C0LG1 c0lg1, Continuation<? super Unit> continuation) {
        return this.LIZ.requestCheckPermission(c0lg1, continuation);
    }

    @Override // X.InterfaceC544590LHi
    public final boolean LIZJ() {
        if (TextUtils.isEmpty(this.LIZ.LIZIZ().LIZIZ)) {
            C535900KtF.LJ(this.LIZIZ, "targetOpenId is empty");
            this.LIZ.LIZIZ().LIZ(20002, "targetOpenId is empty", null);
            return false;
        }
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC544590LHi
    public final C0LG1 LIZ() {
        if (this.LIZ.LIZIZ().LJ) {
            C0LG1 c0lg1 = new C0LG1(null, null, null, null, null);
            C544680LHr c544680LHr = new C544680LHr(null, null, "android");
            c544680LHr.LIZJ(this.LIZ.getRequest().LIZLLL);
            c544680LHr.LIZIZ(this.LIZ.getRequest().callerPackage);
            c0lg1.LIZJ(c544680LHr);
            C0LEV c0lev = new C0LEV();
            c0lev.LIZ(getRequest().LIZLLL);
            c0lg1.LJIIIZ(c0lev);
            C0LG8 c0lg8 = new C0LG8();
            c0lg8.LIZIZ(getRequest().LIZLLL);
            c0lg8.LIZJ(CollectionsKt__CollectionsKt.mutableListOf(getScope()));
            c0lg1.LJII(c0lg8);
            return c0lg1;
        }
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC544590LHi
    public final boolean LJFF() {
        String strLIZIZ;
        C0LG4 c0lg4LIZ;
        C0LG4 c0lg4LIZ2;
        C0LG2 c0lg2LJ;
        C0LGA c0lgaLJI;
        C0LG6 c0lg6LJ;
        Map<String, Boolean> mapLIZ;
        if (this.LIZ.LIZIZ().LJ) {
            C543730LEa c543730LEa = this.LIZ.LIZIZ().LJIIJ;
            if (c543730LEa == null) {
                LIZIZ().LIZ(20001, "Unknown", null);
                return false;
            }
            C0LG2 c0lg2LJ2 = c543730LEa.LJ();
            if (c0lg2LJ2 != null && (c0lg4LIZ2 = c0lg2LJ2.LIZ()) != null && c0lg4LIZ2.LJ()) {
                C543730LEa c543730LEa2 = LIZIZ().LJIIJ;
                if (c543730LEa2 != null && (c0lg2LJ = c543730LEa2.LJ()) != null && (c0lgaLJI = c0lg2LJ.LJI()) != null && (c0lg6LJ = c0lgaLJI.LJ()) != null && (mapLIZ = c0lg6LJ.LIZ()) != null && Intrinsics.areEqual(mapLIZ.get(getScope()), Boolean.TRUE)) {
                    return true;
                }
                C544620LHl c544620LHlLIZIZ = LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Not enough permissions to operation., not scope=");
                sb.append(getScope());
                c544620LHlLIZIZ.LIZ(20003, StringBuilderCache.release(sb), null);
                return false;
            }
            C0LG2 c0lg2LJ3 = c543730LEa.LJ();
            if (c0lg2LJ3 == null || (c0lg4LIZ = c0lg2LJ3.LIZ()) == null || (strLIZIZ = c0lg4LIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            C544620LHl c544620LHlLIZIZ2 = LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZIZ);
            sb2.append(",app identity not match");
            c544620LHlLIZIZ2.LIZ(20041, StringBuilderCache.release(sb2), null);
            return false;
        }
        return this.LIZ.LJFF();
    }

    public final JSONObject LJI() throws JSONException {
        String strLJFF;
        String str;
        String string;
        C0LG2 c0lg2LJ;
        C0LGB c0lgbLJIIIIZZ;
        C0LG9 c0lg9LJ;
        JSONObject jSONObject = new JSONObject();
        try {
            C543730LEa c543730LEa = this.LIZ.LIZIZ().LJIIJ;
            Integer numValueOf = null;
            if (c543730LEa != null && (c0lg2LJ = c543730LEa.LJ()) != null && (c0lgbLJIIIIZZ = c0lg2LJ.LJIIIIZZ()) != null && (c0lg9LJ = c0lgbLJIIIIZZ.LJ()) != null) {
                strLJFF = c0lg9LJ.LJFF();
            } else {
                strLJFF = null;
            }
            jSONObject.put("client_name", strLJFF);
            jSONObject.put("sdk_version", this.LIZ.getRequest().LJI);
            if (C0LHO.LIZ()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_cold_start", str);
            Bundle bundle = this.LIZ.getRequest().extras;
            if (bundle == null) {
                string = null;
            } else {
                string = bundle.getString("opensdk_type");
            }
            jSONObject.put("opensdk_type", string);
            Bundle bundle2 = this.LIZ.getRequest().extras;
            if (bundle2 != null) {
                numValueOf = Integer.valueOf(bundle2.getInt("custom_max_video_count"));
            }
            jSONObject.put("external_app_display_video_num", numValueOf);
            jSONObject.put("is_open_platform", ProfileManager.VERSION);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com24.ha.abi.jum3", "buexj", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public JumpProfileHandler(InterfaceC544590LHi delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = "JumpProfileHandler";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[Catch: Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:25:0x006b, B:26:0x006e, B:28:0x0072, B:30:0x0075, B:33:0x0080, B:36:0x0089), top: B:46:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:25:0x006b, B:26:0x006e, B:28:0x0072, B:30:0x0075, B:33:0x0080, B:36:0x0089), top: B:46:0x006b }] */
    @Override // X.InterfaceC544590LHi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.commonability.handler.ability.JumpProfileHandler.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJII(String str, JSONObject jSONObject) {
        if (!Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "open_platform");
        eventMapBuilderNewBuilder.appendParam("enter_method", "open_platform_jump_profile");
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        eventMapBuilderNewBuilder.appendParam("client_key", this.LIZ.getRequest().LIZLLL);
        eventMapBuilderNewBuilder.appendParam("dysdk_open_id", this.LIZ.LIZIZ().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("open_platform_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_homepage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.commonability.handler.ability.JumpProfileHandler", "com.ss.android.ugc.aweme.openplatform.commonability.handler.ability.JumpProfileHandler", "mobHostProfile", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
