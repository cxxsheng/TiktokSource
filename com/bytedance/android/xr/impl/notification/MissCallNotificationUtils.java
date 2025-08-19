package com.bytedance.android.xr.impl.notification;

import X.AbstractC1812260x9R;
import X.AbstractC1820110xM6;
import X.C1757200vid;
import X.C1819790xLa;
import X.C1819860xLh;
import X.C1824700xTV;
import X.InterfaceC1815200xEB;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1820120xM7;
import com.bytedance.android.xr.api.IXrDouyinApi;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.common.notification.XrCommonNotificationChecker;
import com.bytedance.android.xr.common.notification.XrNotificationRequestManager;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback;
import com.bytedance.android.xr.xrsdk_api.model.MissCallType;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.android.xrsdk.api.host.storage.IXQKevaApiFactory;
import com.bytedance.android.xrtc.host.storage.XQKevaApiFactoryImpl;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS29S1400000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class MissCallNotificationUtils {
    public static final MissCallNotificationUtils LIZ = new MissCallNotificationUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MissCallNotificationUtils$xrDouyinApi$2) new Function0<C1819790xLa>() { // from class: com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$xrDouyinApi$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1819790xLa invoke() {
            return C1819790xLa.LIZ;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MissCallNotificationUtils$xrAppEnvapi$2) new Function0<IXrAppEnvApi>() { // from class: com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$xrAppEnvapi$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IXrAppEnvApi invoke() {
            return XrAppEnvImpl.LIZ();
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MissCallNotificationUtils$xqKeva$2) new Function0<InterfaceC1815200xEB>() { // from class: com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$xqKeva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC1815200xEB invoke() {
            IXQKevaApiFactory iXQKevaApiFactoryLIZIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQKevaApiFactory.class, false);
            if (serviceFromMap != null) {
                iXQKevaApiFactoryLIZIZ = (IXQKevaApiFactory) serviceFromMap;
            } else {
                iXQKevaApiFactoryLIZIZ = XQKevaApiFactoryImpl.LIZIZ();
            }
            return iXQKevaApiFactoryLIZIZ.LIZ("xrtc");
        }
    });
    public static Boolean LJ;

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo r7, X.C1824700xTV r8) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.MissCallNotificationUtils.LIZ(com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo, X.0xTV):void");
    }

    public static void LIZLLL(final VoipMissCallInfo voipMissCallInfo, final String str, C1824700xTV c1824700xTV) {
        if (c1824700xTV == null) {
            Long uid = voipMissCallInfo.getUid();
            Intrinsics.checkNotNull(uid);
            long jLongValue = uid.longValue();
            String secUid = voipMissCallInfo.getSecUid();
            Intrinsics.checkNotNull(secUid);
            XrUserManager.LJI(jLongValue, secUid, new AbstractC1812260x9R() { // from class: X.0xJO
                @Override // X.AbstractC1812260x9R, X.InterfaceC1818620xJh
                public final void LIZ(C1824700xTV user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    super.LIZ(user);
                    MissCallNotificationUtils missCallNotificationUtils = MissCallNotificationUtils.LIZ;
                    VoipMissCallInfo voipMissCallInfo2 = voipMissCallInfo;
                    String str2 = str;
                    missCallNotificationUtils.getClass();
                    MissCallNotificationUtils.LIZJ(voipMissCallInfo2, str2, user);
                }
            });
            return;
        }
        LIZJ(voipMissCallInfo, str, c1824700xTV);
    }

    public static void LJ(final VoipMissCallInfo voipMissCallInfo, final String str, C1824700xTV c1824700xTV) {
        boolean z;
        IXrDouyinApi iXrDouyinApi = (IXrDouyinApi) LIZIZ.getValue();
        long count = voipMissCallInfo.getCount();
        Integer type = voipMissCallInfo.getType();
        int value = MissCallType.VIDEO.getValue();
        if (type != null && type.intValue() == value) {
            z = true;
        } else {
            z = false;
        }
        AbstractC1820110xM6 abstractC1820110xM6CreateXrMissCallNotification = iXrDouyinApi.createXrMissCallNotification(c1824700xTV, count, z, voipMissCallInfo, new InterfaceC1820120xM7() { // from class: X.0xLb
            @Override // X.InterfaceC1820120xM7
            public final void LIZ(AbstractC1820110xM6 widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
            }

            @Override // X.InterfaceC1820120xM7
            public final void onShow() {
            }
        }, "xrtc_token");
        if (abstractC1820110xM6CreateXrMissCallNotification != null) {
            XrNotificationRequestManager.LIZ.LJIIIZ(new C1819860xLh(abstractC1820110xM6CreateXrMissCallNotification, new XrCommonNotificationChecker() { // from class: com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$sendNotificationRequest$notificationRequest$1
                /* JADX WARN: Removed duplicated region for block: B:55:0x00fa  */
                @Override // com.bytedance.android.xr.common.notification.XrCommonNotificationChecker, X.InterfaceC1820180xMD
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(X.AbstractC1820110xM6 r12) {
                    /*
                        Method dump skipped, instructions count: 254
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$sendNotificationRequest$notificationRequest$1.LIZ(X.0xM6):boolean");
                }
            }));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Pair] */
    public static void LIZJ(VoipMissCallInfo voipMissCallInfo, String str, C1824700xTV c1824700xTV) {
        InterfaceC1817040xH9 interfaceC1817040xH9LJ;
        long jLongValue;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = voipMissCallInfo.getLastActiveTime();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        ?? LJIIIIZZ = XrHostUtils.LJIIIIZZ(longRef.element);
        objectRef.element = LJIIIIZZ;
        if (!((Boolean) LJIIIIZZ.getFirst()).booleanValue() && voipMissCallInfo.needFetchOnlineStatus() && (interfaceC1817040xH9LJ = XrHostUtils.LJ()) != null && interfaceC1817040xH9LJ.LJJI()) {
            String secUid = voipMissCallInfo.getSecUid();
            Intrinsics.checkNotNull(secUid);
            Long lLJFF = XrHostUtils.LJFF(secUid);
            if (lLJFF != null) {
                jLongValue = lLJFF.longValue();
            } else {
                jLongValue = 0;
            }
            longRef.element = jLongValue;
            ?? LJIIIIZZ2 = XrHostUtils.LJIIIIZZ(jLongValue);
            objectRef.element = LJIIIIZZ2;
            if (((Boolean) LJIIIIZZ2.getFirst()).booleanValue()) {
                voipMissCallInfo.setLastActiveTime(longRef.element);
                voipMissCallInfo.setOnline(true);
                LJ(voipMissCallInfo, str, c1824700xTV);
                return;
            }
            final String secUid2 = voipMissCallInfo.getSecUid();
            Intrinsics.checkNotNull(secUid2);
            final ALambdaS29S1400000_36 aLambdaS29S1400000_36 = new ALambdaS29S1400000_36(longRef, (Ref.LongRef) voipMissCallInfo, (VoipMissCallInfo) objectRef, (Ref.ObjectRef<Pair<Boolean, String>>) str, (String) c1824700xTV, (C1824700xTV) 0);
            Intrinsics.checkNotNullParameter(secUid2, "secUid");
            ArrayList arrayList = new ArrayList();
            arrayList.add(secUid2);
            IXrUserActiveCallback iXrUserActiveCallback = new IXrUserActiveCallback() { // from class: X.0vjl
                @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback
                public final void LIZ(Throwable th) {
                    XrRtcLogger.LIZ.LJI("MissCallNotificationUtils", th.getMessage());
                    aLambdaS29S1400000_36.invoke(0L);
                }

                @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback
                public final void LIZIZ(Map<String, Long> lastActiveTimeMap) {
                    long jLongValue2;
                    Intrinsics.checkNotNullParameter(lastActiveTimeMap, "lastActiveTimeMap");
                    Long l = lastActiveTimeMap.get(secUid2);
                    if (l != null) {
                        jLongValue2 = l.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    aLambdaS29S1400000_36.invoke(Long.valueOf(jLongValue2));
                }
            };
            InterfaceC1817040xH9 interfaceC1817040xH9LJ2 = XrHostUtils.LJ();
            if (interfaceC1817040xH9LJ2 == null) {
                return;
            }
            interfaceC1817040xH9LJ2.LJIILL(arrayList, new C1757200vid(iXrUserActiveCallback));
            return;
        }
        voipMissCallInfo.setOnline(((Boolean) ((Pair) objectRef.element).getFirst()).booleanValue());
        LJ(voipMissCallInfo, str, c1824700xTV);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(int r7, long r8, java.lang.Long r10, java.lang.String r11) throws org.json.JSONException {
        /*
            kotlin.Lazy r0 = com.bytedance.android.xr.impl.ab.XrMissNotificationShowExpDebug.LIZ
            com.bytedance.android.xr.impl.env.XrEnvImpl r0 = com.bytedance.android.xr.impl.env.XrEnvImpl.LIZ
            r0.getClass()
            X.0xF0 r0 = X.C1815710xF0.LIZJ
            r0.getClass()
            if (r11 == 0) goto L41
            X.0xEB r2 = r0.LJ()     // Catch: java.lang.Exception -> L35
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "xr_miss_call_remind_last_room_info_"
            r1.append(r0)     // Catch: java.lang.Exception -> L35
            r1.append(r11)     // Catch: java.lang.Exception -> L35
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = ""
            java.lang.String r1 = r2.getString(r1, r0)     // Catch: java.lang.Exception -> L35
            com.google.gson.Gson r0 = X.C1815290xEK.LIZ     // Catch: java.lang.Exception -> L35
            java.lang.Class<X.0xLS> r0 = X.C1819710xLS.class
            java.lang.Object r0 = X.C1817140xHJ.LIZIZ(r0, r1)     // Catch: java.lang.Exception -> L35
            X.0xLS r0 = (X.C1819710xLS) r0     // Catch: java.lang.Exception -> L35
            if (r0 != 0) goto L46
            goto L41
        L35:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.x.ut.xrk"
            java.lang.String r0 = "gmis1calrem2i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L41:
            X.0xLS r0 = new X.0xLS
            r0.<init>()
        L46:
            long r4 = r0.LIZJ()
            if (r10 == 0) goto L54
            long r2 = r10.longValue()
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 == 0) goto L5c
        L54:
            long r2 = r0.LIZ()
            int r1 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r1 > 0) goto L87
        L5c:
            long r4 = r0.LIZJ()
            if (r10 == 0) goto Lc0
            long r2 = r10.longValue()
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 != 0) goto Lc0
            long r5 = java.lang.System.currentTimeMillis()
            long r1 = r0.LIZIZ()
            long r5 = r5 - r1
            kotlin.Lazy r1 = com.bytedance.android.xr.xrsdkapi.base.setting.XrMissCallRemindDiscardSetting.LIZ
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            long r3 = r1.longValue()
            r1 = 1000(0x3e8, float:1.401E-42)
            long r1 = (long) r1
            long r3 = r3 * r1
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto Lc0
        L87:
            r4 = 1
        L88:
            com.bytedance.android.xr.log.XrRtcLogger r3 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "roomId: "
            r2.append(r1)
            r2.append(r10)
            java.lang.String r1 = ", lastCallTime: "
            r2.append(r1)
            r2.append(r8)
            java.lang.String r1 = ", type: "
            r2.append(r1)
            r2.append(r7)
            java.lang.String r1 = ", lastRemindInfo: "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = ", canShow: "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "MissCallNotificationUtils"
            r3.LJI(r0, r1)
            return r4
        Lc0:
            r4 = 0
            java.lang.String r1 = X.C1817500xHt.LIZ
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "type"
            r2.put(r1, r7)
            java.lang.String r1 = "xr_miss_call_remind_discard"
            X.C1817500xHt.LJJIIZI(r1, r2)
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.MissCallNotificationUtils.LIZIZ(int, long, java.lang.Long, java.lang.String):boolean");
    }
}
