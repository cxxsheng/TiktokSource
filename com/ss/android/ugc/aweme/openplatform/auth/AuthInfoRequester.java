package com.ss.android.ugc.aweme.openplatform.auth;

import X.C0LIM;
import X.C0LJ9;
import X.C19926612r7;
import X.C20132513jE;
import X.C2334621GKb;
import X.C2334661GKf;
import X.C535900KtF;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.network.AuthApi;
import com.ss.android.ugc.aweme.openplatform.settings.OpenConfigAuthBean;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AuthInfoRequester {
    public static final Lazy<ConcurrentHashMap<String, C19926612r7>> LJI;
    public static final AtomicBoolean LJII;
    public static final Lazy<C20132513jE> LJIIIIZZ;
    public final AuthorizationRequest LIZ;
    public final AuthParams LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(716));
        LJII = new AtomicBoolean(false);
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(715));
    }

    public AuthInfoRequester(AuthorizationRequest request, AuthParams authParams) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(authParams, "authParams");
        this.LIZ = request;
        this.LIZIZ = authParams;
        String str = request.clientKey;
        this.LIZJ = str == null ? "" : str;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 482));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 483));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 481));
    }

    public final void LIZIZ(String str, AuthInfoV4Response authInfoV4Response) {
        String strLJ;
        int iLIZLLL;
        int iLIZ;
        String string;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334621GKb c2334621GKbLIZJ;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334621GKb c2334621GKbLIZJ2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI3;
        C2334621GKb c2334621GKbLIZJ3;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("params_for_special", "uc_login");
        eventJsonBuilderNewBuilder.addValuePair("client_key", this.LIZIZ.LIZJ());
        if (authInfoV4Response == null || (c2334661GKfLJJLIIIJLJLI3 = authInfoV4Response.LJJLIIIJLJLI()) == null || (c2334621GKbLIZJ3 = c2334661GKfLJJLIIIJLJLI3.LIZJ()) == null || (strLJ = c2334621GKbLIZJ3.LJ()) == null) {
            strLJ = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_name", strLJ);
        if (authInfoV4Response != null && (c2334661GKfLJJLIIIJLJLI2 = authInfoV4Response.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ2 = c2334661GKfLJJLIIIJLJLI2.LIZJ()) != null) {
            iLIZLLL = c2334621GKbLIZJ2.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        eventJsonBuilderNewBuilder.addValuePair("client_type", Integer.valueOf(iLIZLLL));
        if (authInfoV4Response != null && (c2334661GKfLJJLIIIJLJLI = authInfoV4Response.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ = c2334661GKfLJJLIIIJLJLI.LIZJ()) != null) {
            iLIZ = c2334621GKbLIZJ.LIZ();
        } else {
            iLIZ = 0;
        }
        eventJsonBuilderNewBuilder.addValuePair("client_app_type", Integer.valueOf(iLIZ));
        eventJsonBuilderNewBuilder.addValuePair("is_login", (Integer) 1);
        eventJsonBuilderNewBuilder.addValuePair("panel_type", "full");
        eventJsonBuilderNewBuilder.addValuePair("enter_method", this.LIZIZ.LJ());
        eventJsonBuilderNewBuilder.addValuePair("is_new_process", (Integer) 1);
        eventJsonBuilderNewBuilder.addValuePair("enter_from", this.LIZIZ.LIZLLL());
        eventJsonBuilderNewBuilder.addValuePair("auth_source", this.LIZIZ.LIZIZ());
        eventJsonBuilderNewBuilder.addValuePair("sdk_version", this.LIZIZ.LJII());
        Bundle bundleLJFF = this.LIZIZ.LJFF();
        String string2 = null;
        if (bundleLJFF != null) {
            string2 = bundleLJFF.getString("is_micro_game", "0");
        }
        eventJsonBuilderNewBuilder.addValuePair("is_micro_game", string2);
        Bundle bundleLJFF2 = this.LIZIZ.LJFF();
        if (bundleLJFF2 != null && (string = bundleLJFF2.getString("mob_extra_params")) != null && string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventJsonBuilderNewBuilder.addValuePair(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.aut49", "me", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester", "com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester", "mobEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/openplatform/entity/auth/AuthInfoV4Response;)V", "0");
    }

    public final void LIZ(boolean z, boolean z2, boolean z3, Function1<? super AuthInfoV4Response, Unit> action) {
        boolean zLJIILLIIL;
        int i;
        String string;
        Intrinsics.checkNotNullParameter(action, "action");
        FormBody.Builder builder = new FormBody.Builder();
        builder.add("client_key", this.LIZJ);
        builder.add("scope", (String) this.LIZLLL.getValue());
        String str = (String) this.LJ.getValue();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        builder.add("template_ids", str);
        boolean z4 = false;
        if (!z) {
            zLJIILLIIL = this.LIZIZ.LJIILLIIL();
        } else {
            zLJIILLIIL = false;
        }
        builder.add("not_skip_confirm", String.valueOf(zLJIILLIIL));
        String str3 = (String) this.LIZIZ.LJIJJ.getValue();
        if (str3 == null) {
            str3 = "";
        }
        builder.add("comment_id", str3);
        if (((Boolean) this.LIZIZ.LJJIFFI.getValue()).booleanValue() && !z3) {
            i = 4;
        } else if (this.LIZIZ.LJIILJJIL() == AuthLevelViewModel.AUTHFROM.JSB) {
            i = 1;
        } else {
            i = 0;
        }
        builder.add("auth_container", String.valueOf(i));
        builder.add("source_from", (String) this.LJFF.getValue());
        String strLJIIIZ = this.LIZIZ.LJIIIZ();
        if (strLJIIIZ == null) {
            strLJIIIZ = "";
        }
        builder.add(MiPushMessage.KEY_EXTRA, strLJIIIZ);
        builder.add("agreement_id", (String) this.LIZIZ.LJIILJJIL.getValue());
        builder.add("proto_show", String.valueOf(((Boolean) this.LIZIZ.LJIILL.getValue()).booleanValue()));
        builder.add("custom_auth_style_id", (String) this.LIZIZ.LJJ.getValue());
        if (this.LIZIZ.LJIILJJIL() == AuthLevelViewModel.AUTHFROM.QR_CODE) {
            builder.add("qr_token", this.LIZIZ.LJIIJJI());
        }
        String str4 = (String) this.LIZIZ.LJJIZ.getValue();
        if (str4 != null && str4.length() > 0) {
            String str5 = (String) this.LIZIZ.LJJIZ.getValue();
            if (str5 != null) {
                str2 = str5;
            }
            builder.add("forward_open_id", str2);
        }
        List<String> authInfoRequestExtraParams = C0LIM.LIZ().getAuthInfoRequestExtraParams();
        if (authInfoRequestExtraParams != null) {
            for (String str6 : authInfoRequestExtraParams) {
                Bundle bundleLJFF = this.LIZIZ.LJFF();
                if (bundleLJFF != null && (string = bundleLJFF.getString(str6)) != null && string.length() > 0) {
                    builder.add(str6, string);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add request param, key=");
                    sb.append(str6);
                    sb.append(" value=");
                    sb.append(string);
                    C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb));
                }
            }
        }
        FormBody formBodyBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(formBodyBuild, "build(...)");
        StringBuilder sb2 = new StringBuilder("sec_user_id=");
        sb2.append(AccountProxyService.userService().getCurSecUserId());
        int size = formBodyBuild.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb2.append(formBodyBuild.name(i2));
            sb2.append("=");
            sb2.append(formBodyBuild.value(i2));
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("geneRequestKey requestParams=");
        sb3.append(string2);
        C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb3));
        String strHexDigest = Md5Utils.hexDigest(string2);
        if (strHexDigest != null) {
            string2 = strHexDigest;
        }
        if (!z2) {
            OpenConfigAuthBean openConfigAuthBean = C0LIM.LIZ;
            OpenConfigAuthBean openConfigAuthBean2 = (OpenConfigAuthBean) SettingsManager.getInstance().getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, C0LIM.LIZ);
            if (openConfigAuthBean2 == null) {
                openConfigAuthBean2 = new OpenConfigAuthBean(1, 168, 1, 0, 1, null, null, 2, 1, "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fauthorize%2Fdouyin_auth_lynx%2Fpages%2Findex%2Ftemplate.js&channel=douyin_auth_lynx&bundle=pages/index/template.js&accessKey=5fb33cde3ebff01c8433ddc22aac0816&hide_nav_bar=true&block_back_press=1&loader_name=forest&enable_preload=main&enable_prefetch=1&enable_code_cache=1&bdhm_bid=douyin_open_lynx_auth&bdhm_pid=index_v1", new String[]{"sdk", "jsb", "native", "scan", "schema", "template", "native_landscape"}, new String[]{"half", "full"}, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("snssdk1128", "snssdk2329", "sslocal", "snssdk8663"), 1, 0, 0, 0, 0, null, 1, 1, 1);
            }
            if (openConfigAuthBean2.getReuseAuthInfo() == 1) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getAuthInfoFromCache requestKey=");
                sb4.append(string2);
                sb4.append(" start");
                C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb4));
                C19926612r7 c19926612r7Remove = LJI.getValue().remove(string2);
                if (c19926612r7Remove != null && c19926612r7Remove.LIZ()) {
                    z4 = true;
                }
                if (z4) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getAuthInfoFromCache success requestKey=");
                    sb5.append(string2);
                    sb5.append(' ');
                    sb5.append(c19926612r7Remove);
                    C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb5));
                    AuthInfoV4Response authInfoV4Response = c19926612r7Remove.LIZLLL;
                    if (authInfoV4Response != null) {
                        LIZIZ("aweme_auth_get_auth_info_success", authInfoV4Response);
                        action.invoke(authInfoV4Response);
                        return;
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("getAuthInfoFromCache fail requestKey=");
                    sb6.append(string2);
                    sb6.append(' ');
                    C535900KtF.LJ("AuthInfoManager", StringBuilderCache.release(sb6));
                }
            }
        }
        final ALambdaS165S1100000_40 aLambdaS165S1100000_40 = new ALambdaS165S1100000_40((Function1) action, (Function1<? super AuthInfoV4Response, Unit>) string2, (String) 19);
        AuthApi.LIZ.getClass();
        C0LJ9.LIZ().getAuthLevelInfoV4(formBodyBuild).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SingleObserver<AuthInfoV4Response>() { // from class: X.1GKe
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
            @Override // io.reactivex.SingleObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onError(java.lang.Throwable r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r1 = "AuthInfoManager"
                    java.lang.String r0 = "handleAuthInfoError"
                    X.C535900KtF.LIZJ(r1, r0, r4)
                    com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester r2 = r3.a
                    java.lang.String r1 = "aweme_auth_get_auth_info_failed"
                    r0 = 0
                    r2.LIZIZ(r1, r0)
                    com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester r0 = r3.a
                    kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response, kotlin.Unit> r2 = r2
                    r0.getClass()
                    boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    if (r0 == 0) goto L41
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r4 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r4
                    java.lang.Object r1 = r4.getRawResponse()
                    if (r1 == 0) goto L2f
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response
                    if (r0 == 0) goto L2f
                L2b:
                    r2.invoke(r1)
                    return
                L2f:
                    com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response r1 = new com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response
                    r1.<init>()
                    int r0 = r4.getErrorCode()
                    r1.status_code = r0
                    java.lang.String r0 = r4.getErrorMsg()
                    r1.status_msg = r0
                    goto L2b
                L41:
                    com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response r1 = new com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response
                    r1.<init>()
                    r0 = -3
                    r1.status_code = r0
                    java.lang.String r0 = "网络异常,请重试"
                    r1.status_msg = r0
                    r2.invoke(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2334651GKe.onError(java.lang.Throwable):void");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(AuthInfoV4Response authInfoV4Response2) {
                PageInfo pageInfoLIZIZ;
                PageInfo pageInfoLIZJ;
                PageInfo pageInfoLIZ;
                AuthInfoV4Response t2 = authInfoV4Response2;
                Intrinsics.checkNotNullParameter(t2, "t");
                C535900KtF.LJ("AuthInfoManager", "requestAuthLevelInfo success");
                this.a.LIZIZ("aweme_auth_get_auth_info_success", t2);
                C2334661GKf c2334661GKfLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                if (c2334661GKfLJJLIIIJLJLI != null) {
                    C2334671GKg c2334671GKgLJIIJ = c2334661GKfLJJLIIIJLJLI.LJIIJ();
                    if (c2334671GKgLJIIJ != null && (pageInfoLIZ = c2334671GKgLJIIJ.LIZ()) != null) {
                        pageInfoLIZ.setLocalAuthLevel(1);
                    }
                    C2334671GKg c2334671GKgLJIIJ2 = c2334661GKfLJJLIIIJLJLI.LJIIJ();
                    if (c2334671GKgLJIIJ2 != null && (pageInfoLIZJ = c2334671GKgLJIIJ2.LIZJ()) != null) {
                        pageInfoLIZJ.setLocalAuthLevel(2);
                    }
                    C2334671GKg c2334671GKgLJIIJ3 = c2334661GKfLJJLIIIJLJLI.LJIIJ();
                    if (c2334671GKgLJIIJ3 != null && (pageInfoLIZIZ = c2334671GKgLJIIJ3.LIZIZ()) != null) {
                        pageInfoLIZIZ.setLocalAuthLevel(3);
                    }
                }
                aLambdaS165S1100000_40.invoke(t2);
            }
        });
    }
}
