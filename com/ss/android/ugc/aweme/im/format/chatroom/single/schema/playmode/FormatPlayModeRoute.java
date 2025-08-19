package com.ss.android.ugc.aweme.im.format.chatroom.single.schema.playmode;

import X.C1709300uTN;
import X.C784170Uii;
import X.InterfaceC784180Uij;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.format.abtest.FormatImVIPSchemaSetting;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FormatPlayModeRoute extends BaseActionbarRoute {
    public static final C784170Uii Companion = new Object() { // from class: X.0Uii
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("mode");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Boolean doAction(Context context, String url, Bundle bundle) {
        boolean zLIZ;
        InterfaceC784180Uij interfaceC784180Uij;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        String param = getParam("mode");
        Companion.getClass();
        if (Intrinsics.areEqual(param, FormatPlayMode.VIP.getMode())) {
            interfaceC784180Uij = new C1709300uTN() { // from class: X.0uTP
                public final C959290axg LJI;
                public final String LJII;

                {
                    C959290axg c959290axg = FormatImVIPSchemaSetting.LIZ;
                    this.LJI = (C959290axg) FormatImVIPSchemaSetting.LIZIZ.getValue();
                    this.LJII = "url_query";
                }

                @Override // X.C1709300uTN
                public final boolean LIZIZ(Context context2, Bundle bundle2, String url2) {
                    long userId;
                    String strRelease;
                    C1711350uWg c1711350uWg;
                    InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
                    FormatRoom value;
                    Owner owner;
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(bundle2, "bundle");
                    FormatPlayServiceLogic formatPlayServiceLogic = this.LJFF;
                    if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (owner = value.getOwner()) != null) {
                        userId = owner.getUserId();
                    } else {
                        userId = 0;
                    }
                    String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                    if (userId == 0) {
                        return false;
                    }
                    if (Intrinsics.areEqual(String.valueOf(userId), curUserId)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LJI.LIZ());
                        sb.append(userId);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.LJI.LIZIZ());
                        sb2.append(userId);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    Uri uri = Uri.parse(strRelease);
                    Intrinsics.checkNotNull(uri);
                    Uri.Builder builderBuildUpon = C1709300uTN.LIZLLL(uri, this.LJII).buildUpon();
                    String queryParameter = uri.getQueryParameter(this.LJII);
                    StringBuilder sb3 = new StringBuilder();
                    for (Map.Entry entry : ((LinkedHashMap) LIZJ()).entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        if (sb3.length() > 0) {
                            sb3.append("&");
                        }
                        sb3.append(str);
                        sb3.append("=");
                        sb3.append(str2);
                    }
                    String string = sb3.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(queryParameter);
                    sb4.append('&');
                    sb4.append(string);
                    builderBuildUpon.appendQueryParameter(this.LJII, StringBuilderCache.release(sb4));
                    String string2 = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    SmartRouter.buildRoute(context2, string2).open();
                    return true;
                }
            };
        } else if (Intrinsics.areEqual(param, FormatPlayMode.REVENUE.getMode())) {
            interfaceC784180Uij = new C1709300uTN() { // from class: X.0uTO
                public final String LJI = "url";

                /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0078 A[LOOP:0: B:24:0x0072->B:26:0x0078, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00a0 A[PHI: r4
                  0x00a0: PHI (r4v1 android.net.Uri$Builder) = (r4v0 android.net.Uri$Builder), (r4v3 android.net.Uri$Builder) binds: [B:34:0x009d, B:10:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
                @Override // X.C1709300uTN
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZIZ(android.content.Context r10, android.os.Bundle r11, java.lang.String r12) throws org.json.JSONException {
                    /*
                        r9 = this;
                        java.lang.String r0 = "url"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r0 = "bundle"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        android.net.Uri r1 = android.net.Uri.parse(r12)
                        java.lang.String r0 = "lynx_schema"
                        java.lang.String r0 = r1.getQueryParameter(r0)
                        r8 = 0
                        if (r0 == 0) goto L9b
                        android.net.Uri r1 = android.net.Uri.parse(r0)
                        if (r1 == 0) goto L9c
                        java.lang.String r0 = r9.LJI
                        android.net.Uri r0 = X.C1709300uTN.LIZLLL(r1, r0)
                        if (r0 == 0) goto L9c
                        android.net.Uri$Builder r4 = r0.buildUpon()
                    L29:
                        java.lang.String r0 = r9.LJI
                        java.lang.String r0 = r1.getQueryParameter(r0)
                        if (r0 == 0) goto La0
                        android.net.Uri r7 = android.net.Uri.parse(r0)
                    L35:
                        java.util.Map r0 = r9.LIZJ()
                        java.util.Map r5 = kotlin.collections.MapsKt.toMutableMap(r0)
                        com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic r0 = r9.LJFF
                        if (r0 == 0) goto L99
                        X.0uWg r1 = r0.e
                        if (r1 == 0) goto L99
                        X.04Zy r0 = r1.kl1()
                        if (r0 == 0) goto L8e
                        java.lang.Object r0 = r0.getValue()
                        com.ss.android.ugc.aweme.im.format.model.FormatRoom r0 = (com.ss.android.ugc.aweme.im.format.model.FormatRoom) r0
                        if (r0 == 0) goto L8c
                        com.ss.android.ugc.aweme.im.format.model.Owner r0 = r0.getOwner()
                        if (r0 == 0) goto L8c
                        long r0 = r0.getUserId()
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                    L61:
                        java.lang.String r6 = java.lang.String.valueOf(r0)
                        org.json.JSONObject r3 = new org.json.JSONObject
                        r3.<init>()
                        java.util.Set r0 = r5.entrySet()
                        java.util.Iterator r2 = r0.iterator()
                    L72:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto La2
                        java.lang.Object r0 = r2.next()
                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                        java.lang.Object r1 = r0.getKey()
                        java.lang.String r1 = (java.lang.String) r1
                        java.lang.Object r0 = r0.getValue()
                        r3.put(r1, r0)
                        goto L72
                    L8c:
                        if (r1 == 0) goto L99
                    L8e:
                        X.06eo r0 = r1.jl1()
                        if (r0 == 0) goto L99
                        java.lang.Object r0 = r0.getValue()
                        goto L61
                    L99:
                        r0 = r8
                        goto L61
                    L9b:
                        r1 = r8
                    L9c:
                        r4 = r8
                        if (r1 == 0) goto La0
                        goto L29
                    La0:
                        r7 = r8
                        goto L35
                    La2:
                        java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
                        java.lang.String r0 = "toString(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        java.lang.String r0 = "anchor_id"
                        r5.put(r0, r6)
                        java.lang.String r0 = "track_json_string"
                        r5.put(r0, r1)
                        if (r7 == 0) goto Le6
                        android.net.Uri$Builder r3 = r7.buildUpon()
                        if (r3 == 0) goto Le6
                        java.util.Set r0 = r5.entrySet()
                        java.util.Iterator r2 = r0.iterator()
                    Lc5:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto Le1
                        java.lang.Object r0 = r2.next()
                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                        java.lang.Object r1 = r0.getKey()
                        java.lang.String r1 = (java.lang.String) r1
                        java.lang.Object r0 = r0.getValue()
                        java.lang.String r0 = (java.lang.String) r0
                        r3.appendQueryParameter(r1, r0)
                        goto Lc5
                    Le1:
                        android.net.Uri r0 = r3.build()
                        goto Le7
                    Le6:
                        r0 = r8
                    Le7:
                        java.lang.String r1 = java.lang.String.valueOf(r0)
                        if (r4 == 0) goto Lf6
                        java.lang.String r0 = r9.LJI
                        r4.appendQueryParameter(r0, r1)
                        android.net.Uri r8 = r4.build()
                    Lf6:
                        java.lang.String r0 = java.lang.String.valueOf(r8)
                        com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r10, r0)
                        r0.open()
                        r0 = 1
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1709310uTO.LIZIZ(android.content.Context, android.os.Bundle, java.lang.String):boolean");
                }
            };
        } else if (Intrinsics.areEqual(param, FormatPlayMode.VOICE.getMode())) {
            interfaceC784180Uij = new InterfaceC784180Uij() { // from class: X.0uSG
                @Override // X.InterfaceC784180Uij
                public final boolean LIZ(Context context2, Bundle bundle2, String url2) {
                    String value;
                    String value2;
                    long jLongValue;
                    InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
                    Map<String, String> value3;
                    String str;
                    InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
                    FormatRoom value4;
                    Owner owner;
                    C1711350uWg c1711350uWg;
                    InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
                    C1711350uWg c1711350uWg2;
                    InterfaceC1702306eo<String> interfaceC1702306eoAl1;
                    C1711350uWg c1711350uWg3;
                    InterfaceC1702306eo<String> interfaceC1702306eoGl1;
                    C1711350uWg c1711350uWg4;
                    InterfaceC1702306eo<String> interfaceC1702306eoFl1;
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(bundle2, "bundle");
                    if (context2 == null) {
                        return false;
                    }
                    FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context2, FormatPlayServiceLogic.class, RipsScene.ChatRoom);
                    String value5 = null;
                    if (formatPlayServiceLogic != null && (c1711350uWg4 = formatPlayServiceLogic.e) != null && (interfaceC1702306eoFl1 = c1711350uWg4.fl1()) != null) {
                        value5 = interfaceC1702306eoFl1.getValue();
                    }
                    String str2 = "";
                    if (value5 == null) {
                        value5 = "";
                    }
                    if (formatPlayServiceLogic == null || (c1711350uWg3 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoGl1 = c1711350uWg3.gl1()) == null || (value = interfaceC1702306eoGl1.getValue()) == null) {
                        value = "";
                    }
                    if (formatPlayServiceLogic == null || (c1711350uWg2 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoAl1 = c1711350uWg2.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
                        value2 = "";
                    }
                    long userId = 0;
                    if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtIl1 = c1711350uWg.il1()) != null) {
                        jLongValue = interfaceC1162204ZtIl1.getValue().longValue();
                    } else {
                        jLongValue = 0;
                        if (formatPlayServiceLogic != null) {
                        }
                        FormatOuterService.LJIIIIZZ().LIZLLL(context2, new C838080WnT(value5, value, value2, userId, jLongValue, str2).LIZ());
                        return true;
                    }
                    C1711350uWg c1711350uWg5 = formatPlayServiceLogic.e;
                    if (c1711350uWg5 != null && (interfaceC1162704ZyKl1 = c1711350uWg5.kl1()) != null && (value4 = interfaceC1162704ZyKl1.getValue()) != null && (owner = value4.getOwner()) != null) {
                        userId = owner.getUserId();
                    }
                    C1711350uWg c1711350uWg6 = formatPlayServiceLogic.e;
                    if (c1711350uWg6 != null && (interfaceC1162704ZyDl1 = c1711350uWg6.dl1()) != null && (value3 = interfaceC1162704ZyDl1.getValue()) != null && (str = value3.get("session_id")) != null) {
                        str2 = str;
                    }
                    FormatOuterService.LJIIIIZZ().LIZLLL(context2, new C838080WnT(value5, value, value2, userId, jLongValue, str2).LIZ());
                    return true;
                }
            };
        } else {
            zLIZ = false;
            return Boolean.valueOf(zLIZ);
        }
        zLIZ = interfaceC784180Uij.LIZ(context, bundle, url);
        return Boolean.valueOf(zLIZ);
    }
}
