package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1723450uqC;
import X.C1730050v0q;
import X.C20433714qi;
import X.InterfaceC1726190uuc;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public abstract class BaseActionbarRoute implements IRouteAction, InterfaceC1726190uuc {
    public Bundle bundle;
    public final Lazy uri$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 502));
    public String url;

    public abstract Object doAction(Context context, String str, Bundle bundle);

    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    private final Uri getUri() {
        return (Uri) this.uri$delegate.getValue();
    }

    public final SessionInfo getSessionInfo() {
        Serializable serializable;
        Bundle bundle = this.bundle;
        if (bundle != null) {
            serializable = bundle.getSerializable("session_info");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof SessionInfo)) {
            return null;
        }
        return (SessionInfo) serializable;
    }

    private final boolean checkValid() {
        Iterator<T> it = checkMustHadParam().iterator();
        while (it.hasNext()) {
            String param = getParam((String) it.next());
            if (param == null || param.length() == 0) {
                return false;
            }
        }
        return true;
    }

    public final void appendMsgResponseMobParams(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        fillParamsFromSessionInfoLogExtra(intent, "enter_chat_time", "is_message_unread", "unread_message_cnt");
    }

    public final String getParam(String key) {
        Uri uri;
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = this.bundle;
        if (bundle != null) {
            return bundle.getString(key);
        }
        if (getUri() == null || (uri = getUri()) == null) {
            return null;
        }
        return uri.getQueryParameter(key);
    }

    private final void fillParamsFromSessionInfoLogExtra(Intent intent, String... strArr) {
        Map<String, String> logExtras;
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo != null && (logExtras = sessionInfo.getLogExtras()) != null) {
            for (String str : strArr) {
                String str2 = logExtras.get(str);
                if (str2 != null) {
                    intent.putExtra(str, str2);
                }
            }
        }
    }

    private final boolean isClickExit(String str, SessionInfo sessionInfo) {
        Conversation conversationLJII;
        String param;
        Integer intOrNull;
        String scene;
        long jLongValue;
        Long longOrNull;
        if (sessionInfo != null && (conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId())) != null && (param = getParam("click_exit_days")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(param)) != null && intOrNull.intValue() >= 1 && (scene = getParam("scene_name")) != null && scene.length() != 0) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            long j = jCurrentTimeMillis + jLongValue;
            Map<String, String> localExt = conversationLJII.getLocalExt();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("a:s_acb_click_exit_expire_time/");
            sb.append(scene);
            String str2 = localExt.get(StringBuilderCache.release(sb));
            if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null && j < longOrNull.longValue()) {
                return true;
            }
        }
        return false;
    }

    private final void markClickExitRecord(Context context, String str) {
        String param;
        Integer intOrNull;
        int iIntValue;
        long jLongValue;
        String param2 = getParam("scene_name");
        if (param2 != null && (param = getParam("click_exit_days")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(param)) != null && (iIntValue = intOrNull.intValue()) >= 1) {
            String param3 = getParam("conversation_id");
            if (param3 == null) {
                param3 = "";
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(param3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jCurrentTimeMillis + jLongValue + (iIntValue * 86400000));
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markClickExitRecord, scene=");
            sb.append(param2);
            sb.append(", das=");
            sb.append(iIntValue);
            IMLog.i(StringBuilderCache.release(sb));
            if (conversationLJII != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("a:s_acb_click_exit_expire_time/");
                sb2.append(param2);
                ConversationExtKt.LLLFZ(conversationLJII, StringBuilderCache.release(sb2), String.valueOf(calendar.getTimeInMillis()), null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007d A[Catch: all -> 0x00ae, TryCatch #0 {all -> 0x00ae, blocks: (B:21:0x0037, B:23:0x0045, B:25:0x004b, B:26:0x004f, B:28:0x0055, B:30:0x005b, B:33:0x0063, B:35:0x006b, B:37:0x0071, B:38:0x0075, B:40:0x007d, B:41:0x0091, B:45:0x00a8), top: B:54:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isSupport(java.lang.String r8, X.C1726000uuJ r9) {
        /*
            r7 = this;
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.length()
            r5 = 0
            if (r0 != 0) goto Ld
            return r5
        Ld:
            r7.url = r8
            boolean r0 = r7.checkValid()
            if (r0 != 0) goto L16
            return r5
        L16:
            r6 = 0
            if (r9 == 0) goto L22
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r9.LIZ
        L1b:
            boolean r0 = r7.isClickExit(r8, r0)
            if (r0 == 0) goto L24
            return r5
        L22:
            r0 = r6
            goto L1b
        L24:
            if (r9 == 0) goto L35
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r3 = r9.LIZ
        L28:
            android.net.Uri r1 = android.net.Uri.parse(r8)
            java.lang.String r0 = "exeunt"
            java.lang.String r1 = r1.getQueryParameter(r0)
            if (r1 == 0) goto Lc0
            goto L37
        L35:
            r3 = r6
            goto L28
        L37:
            java.lang.Class<X.0uuH> r0 = X.C1725980uuH.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LIZ(r1, r0)     // Catch: java.lang.Throwable -> Lae
            X.0uuH r2 = (X.C1725980uuH) r2     // Catch: java.lang.Throwable -> Lae
            boolean r0 = r2.LIZLLL()     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto La8
            X.14qf r1 = X.C1723450uqC.LIZ()     // Catch: java.lang.Throwable -> Lae
            if (r3 == 0) goto La5
            java.lang.String r0 = r3.getConversationId()     // Catch: java.lang.Throwable -> Lae
        L4f:
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto La2
            java.util.Map r3 = r0.getLocalKV()     // Catch: java.lang.Throwable -> Lae
            if (r3 == 0) goto La2
            java.lang.String r2 = r2.LIZ()     // Catch: java.lang.Throwable -> Lae
            if (r2 != 0) goto L91
            java.lang.String r0 = ""
        L63:
            java.lang.Object r0 = r3.get(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto La2
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto La2
            long r1 = r0.longValue()     // Catch: java.lang.Throwable -> Lae
        L75:
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lae
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto Lc0
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "lastShowTime="
            r3.append(r0)     // Catch: java.lang.Throwable -> Lae
            r3.append(r1)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)     // Catch: java.lang.Throwable -> Lae
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)     // Catch: java.lang.Throwable -> Lae
            goto La7
        L91:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "a:exeunt:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            r1.append(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lae
            goto L63
        La2:
            r1 = 0
            goto L75
        La5:
            r0 = r6
            goto L4f
        La7:
            return r5
        La8:
            java.lang.String r0 = "is not support dimen"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)     // Catch: java.lang.Throwable -> Lae
            return r5
        Lae:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.cha.inp.act2.sc.sup5"
            java.lang.String r0 = "canexe6snow"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 14
            X.C559630LqQ.LJI(r4, r5, r5, r0)
            return r5
        Lc0:
            if (r9 == 0) goto Lc4
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r6 = r9.LIZ
        Lc4:
            boolean r0 = r7.doIsSupport(r8, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute.isSupport(java.lang.String, X.0uuJ):boolean");
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (str != null && str.length() != 0) {
            this.url = str;
            this.bundle = bundle;
            if (!checkValid()) {
                return Boolean.FALSE;
            }
            markClickExitRecord(context, str);
            SupportSchemaUtils.LIZJ("click_btn", str, getParam("conversation_id"));
            if (bundle == null) {
                bundle = new Bundle();
            }
            return doAction(context, str, bundle);
        }
        return Boolean.FALSE;
    }
}
