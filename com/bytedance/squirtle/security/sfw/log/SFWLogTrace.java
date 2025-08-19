package com.bytedance.squirtle.security.sfw.log;

import X.C1235020i8P;
import X.C1235350i8w;
import X.C1241050iI8;
import X.C1241060iI9;
import X.C1241100iID;
import X.C607502Ik;
import X.HandlerC1235990i9y;
import X.InterfaceC1241000iI3;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.squirtle.security.sfw.config.SfwUploadSettings;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS122S1000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SFWLogTrace {
    public static final C1235350i8w LIZ = SfwUploadSettings.LIZ();
    public static final InterfaceC1241000iI3 LIZIZ = C607502Ik.LIZIZ(1, "sfw_cache_desc");
    public static C1241100iID LIZJ;
    public static C1241050iI8 LIZLLL;
    public static boolean LJ;
    public static String LJFF;
    public static final HandlerC1235990i9y LJI;

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("sec_behavior");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0i9y
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) throws JSONException {
                C1241100iID c1241100iID;
                C1241100iID c1241100iID2;
                super.handleMessage(message);
                if (!SFWLogTrace.LJ) {
                    return;
                }
                int i = message.what;
                if (i != 0) {
                    if (i == 1 && (c1241100iID2 = SFWLogTrace.LIZJ) != null) {
                        c1241100iID2.LIZ(false);
                        return;
                    }
                    return;
                }
                Object obj = message.obj;
                Object orNull = null;
                if (!(obj instanceof C1235020i8P)) {
                    obj = null;
                }
                C1235020i8P c1235020i8P = (C1235020i8P) obj;
                if (c1235020i8P == null || (c1241100iID = SFWLogTrace.LIZJ) == null) {
                    return;
                }
                LinkedList<String> linkedList = c1241100iID.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ct", c1235020i8P.LIZIZ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1235020i8P.LIZLLL());
                sb.append('|');
                sb.append(c1235020i8P.LIZJ());
                sb.append('|');
                sb.append(c1235020i8P.LJ());
                jSONObject.put("ev", StringBuilderCache.release(sb));
                Gson gson = C1242220iK1.LIZ;
                jSONObject.put("ep", new JSONObject(C1242220iK1.LIZJ(c1235020i8P.LJFF())));
                Context contextLIZ = C1236250iAO.LIZ();
                if (!(contextLIZ instanceof Application)) {
                    contextLIZ = null;
                }
                if (!C710202jB.LIZIZ((Application) contextLIZ)) {
                    String strLIZ = C710202jB.LIZ();
                    if (strLIZ != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        String packageName = C1236250iAO.LIZ().getPackageName();
                        Intrinsics.checkExpressionValueIsNotNull(packageName, "getAppContext().packageName");
                        sb2.append(packageName);
                        sb2.append(':');
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{StringBuilderCache.release(sb2)}, false, 0, 6, (Object) null);
                        if (listSplit$default != null) {
                            orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
                        }
                    }
                    jSONObject.put("pn", orNull);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "upload.toString()");
                linkedList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                c1241100iID.LIZ(false);
            }
        };
        QmiHandler.setName2(transmitHandler, "SFWLogTrace_<clinit>");
        LJI = (HandlerC1235990i9y) transmitHandler;
    }

    public static void LIZLLL(String str) {
        if (!LJ) {
            return;
        }
        C1241100iID c1241100iID = LIZJ;
        if (c1241100iID != null) {
            c1241100iID.LIZ(true);
        }
        LIZIZ.LIZLLL();
        C1241050iI8 c1241050iI8 = LIZLLL;
        if (c1241050iI8 != null) {
            c1241050iI8.LIZ(str, new ALambdaS122S1000000_27(str, 2));
        }
    }

    public static void LIZ(C1235020i8P c1235020i8P) {
        if (LJ) {
            C1235350i8w c1235350i8w = LIZ;
            if (c1235350i8w.LIZJ()) {
                String strLJ = c1235020i8P.LJ();
                if (strLJ != null && strLJ.length() != 0) {
                    if (c1235350i8w.LIZ().contains(strLJ)) {
                        return;
                    }
                } else {
                    List<String> list = c1235350i8w.LIZLLL().get(c1235020i8P.LIZLLL());
                    if (list == null || !list.contains(c1235020i8P.LIZJ())) {
                        return;
                    }
                }
                HandlerC1235990i9y handlerC1235990i9y = LJI;
                Message messageObtain = Message.obtain();
                messageObtain.obj = c1235020i8P;
                messageObtain.what = 0;
                handlerC1235990i9y.sendMessage(messageObtain);
            }
        }
    }

    public static C1241060iI9 LIZIZ(String str) {
        InterfaceC1241000iI3 interfaceC1241000iI3 = LIZIZ;
        int i = interfaceC1241000iI3.getInt("version", 2);
        long j = interfaceC1241000iI3.getLong("pkg_version", -1L);
        String string = interfaceC1241000iI3.getString("sfw_id");
        if (string == null) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "UUID.randomUUID()\n                .toString()");
            Locale locale = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
            string = string2.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(string, "(this as java.lang.String).toUpperCase(locale)");
        }
        return new C1241060iI9(i, interfaceC1241000iI3.getInt("upload_range", 0), interfaceC1241000iI3.getInt("upload_sequence", 0), string, j, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r16) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.sfw.log.SFWLogTrace.LIZJ(android.content.Context):void");
    }
}
