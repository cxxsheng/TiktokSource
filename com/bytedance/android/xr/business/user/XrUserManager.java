package com.bytedance.android.xr.business.user;

import X.AbstractC1817840xIR;
import X.C1814670xDK;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824700xTV;
import X.InterfaceC1813200xAx;
import X.InterfaceC1817040xH9;
import X.InterfaceC1818620xJh;
import X.InterfaceC1819490xL6;
import X.InterfaceC1837660xoP;
import android.util.Log;
import com.bytedance.android.xferrari.network.utils.XQExceptionMonitor;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.impl.user.XrUserImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class XrUserManager {
    public static final ConcurrentHashMap<Long, C1824700xTV> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, C1814670xDK> LIZIZ = new ConcurrentHashMap<>();
    public static final Map<Long, String> LIZJ = new LinkedHashMap();

    public static C1824700xTV LIZ() {
        IXrUserApi iXrUserApiLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrUserApi.class, false);
        if (serviceFromMap != null) {
            iXrUserApiLIZ = (IXrUserApi) serviceFromMap;
        } else {
            iXrUserApiLIZ = XrUserImpl.LIZ();
        }
        if (iXrUserApiLIZ != null) {
            return iXrUserApiLIZ.getCurrentUser();
        }
        return null;
    }

    public static long LIZJ() {
        String strLJI;
        C1824700xTV c1824700xTVLIZ = LIZ();
        if (c1824700xTVLIZ != null && (strLJI = c1824700xTVLIZ.LJI()) != null) {
            return Long.parseLong(strLJI);
        }
        return -1L;
    }

    public static boolean LIZLLL(Long l) {
        if (l != null) {
            l.longValue();
            if (l.longValue() == LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJ(String str, String str2) {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrUserImpl, uid=");
        sb.append(str);
        sb.append(", secUid=");
        sb.append(str2);
        XrRtcMonitorHelper.LJJIII(str, str2, 1, 1, 0, Log.getStackTraceString(new IllegalArgumentException(StringBuilderCache.release(sb))));
        XQExceptionMonitor.Module module = XQExceptionMonitor.Module.QUERY_USER_INFO;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("XrUserImpl query user info failed, uid=");
        sb2.append(str);
        sb2.append(", secUid=");
        sb2.append(str2);
        XQExceptionMonitor.LIZ("XrUserManager failed", module, new IllegalArgumentException(StringBuilderCache.release(sb2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0xAy] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.xr.business.user.XrUserManager$queryUser$1] */
    public static void LJFF(final long j, final String secId, final Function1 onQueryResultCallback) {
        Intrinsics.checkNotNullParameter(secId, "secId");
        Intrinsics.checkNotNullParameter(onQueryResultCallback, "onQueryResultCallback");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        final String uid = String.valueOf(j);
        final ?? r2 = new InterfaceC1813200xAx() { // from class: com.bytedance.android.xr.business.user.XrUserManager$queryUser$1
            @Override // X.InterfaceC1813200xAx
            public final void LIZ(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryUser onQueryError error = ");
                sb.append(t2.getMessage());
                C1822560xQ3.LIZLLL(xrRtcLogger, "XrUserManager", StringBuilderCache.release(sb), null, 4);
                onQueryResultCallback.invoke(null);
            }

            @Override // X.InterfaceC1813200xAx
            public final void LIZIZ(C1814670xDK c1814670xDK) {
                if (c1814670xDK == null) {
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrUserManager", "queryUser user == null", null, 4);
                } else if (c1814670xDK.LJ != null && c1814670xDK.LIZJ != null) {
                    XrUserManager.LIZIZ.put(Long.valueOf(j), c1814670xDK);
                }
                C1822620xQ9.LIZLLL(new ALambdaS561S0200000_36((Function1) onQueryResultCallback, (Function1<? super C1814670xDK, Unit>) c1814670xDK, (C1814670xDK) 30));
            }
        };
        Intrinsics.checkNotNullParameter(uid, "uid");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != 0) {
            interfaceC1817040xH9LJ.LJJIIJZLJL(uid, secId, new InterfaceC1837660xoP<C1814670xDK>() { // from class: X.0xAy
                @Override // X.InterfaceC1837660xoP
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
                    XrHostUtils.LJI(2, uid, secId, false);
                    r2.LIZ(throwable);
                }

                @Override // X.InterfaceC1837660xoP
                public final void onResult(C1814670xDK c1814670xDK) {
                    boolean z;
                    C1814670xDK c1814670xDK2 = c1814670xDK;
                    InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
                    String str = uid;
                    String str2 = secId;
                    if (c1814670xDK2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    XrHostUtils.LJI(2, str, str2, z);
                    r2.LIZIZ(c1814670xDK2);
                }
            });
        }
    }

    public static void LJI(final long j, String str, final InterfaceC1818620xJh callback) {
        final String str2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1824700xTV c1824700xTV = LIZ.get(Long.valueOf(j));
        if (c1824700xTV != null) {
            callback.LIZ(c1824700xTV);
            return;
        }
        if (str != null && str.length() != 0) {
            str2 = str;
        } else {
            str2 = (String) ((LinkedHashMap) LIZJ).get(Long.valueOf(j));
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryXrUser userId = ");
        sb.append(j);
        sb.append(" secId = ");
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrUserManager", StringBuilderCache.release(sb), null, 4);
        String str3 = "";
        if (XrConfigFetchImpl.LJJJJI().LJJIL()) {
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJIIJ(1, null, String.valueOf(j), str2);
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            String strValueOf = String.valueOf(j);
            if (str2 != null) {
                str3 = str2;
            }
            XrHostUtils.LJIIIZ(strValueOf, str3, new AbstractC1817840xIR(j, callback, str2) { // from class: X.0xI5
                public final /* synthetic */ InterfaceC1818620xJh LIZIZ;
                public final /* synthetic */ String LIZJ;
                public final /* synthetic */ long LIZLLL;

                @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
                public final void LIZ(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("queryXrUserOpt onQueryError error = ");
                    sb2.append(t2.getMessage());
                    C1822560xQ3.LIZLLL(xrRtcLogger2, "XrUserManager", StringBuilderCache.release(sb2), null, 4);
                    String str4 = this.LIZJ;
                    if (str4 != null && str4.length() != 0) {
                        InterfaceC1818620xJh interfaceC1818620xJh = this.LIZ.get();
                        if (interfaceC1818620xJh != null) {
                            long j2 = this.LIZLLL;
                            XrUserManager.LJII(Long.valueOf(j2), this.LIZJ, 7, 4, interfaceC1818620xJh);
                            return;
                        }
                        return;
                    }
                    InterfaceC1818620xJh interfaceC1818620xJh2 = this.LIZ.get();
                    if (interfaceC1818620xJh2 == null) {
                        return;
                    }
                    interfaceC1818620xJh2.onFail(t2.getMessage());
                }

                @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
                public final void LIZIZ(C1824700xTV c1824700xTV2) {
                    boolean z;
                    C20956082t c20956082tLIZ;
                    String str4 = this.LIZJ;
                    int i = 1;
                    if (str4 != null && str4.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        if (c1824700xTV2 == null || c1824700xTV2.LIZJ() == null || (c20956082tLIZ = c1824700xTV2.LIZ()) == null || c20956082tLIZ.LIZ() == null) {
                            if (c1824700xTV2 != null) {
                                C20956082t c20956082tLIZ2 = c1824700xTV2.LIZ();
                                if (c20956082tLIZ2 != null && c20956082tLIZ2.LIZ() != null) {
                                    i = 2;
                                } else {
                                    i = 3;
                                }
                            }
                            InterfaceC1818620xJh interfaceC1818620xJh = this.LIZ.get();
                            if (interfaceC1818620xJh != null) {
                                XrUserManager.LJII(Long.valueOf(this.LIZLLL), this.LIZJ, 3, i, interfaceC1818620xJh);
                                return;
                            }
                            return;
                        }
                    } else if (c1824700xTV2 == null) {
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrUserManager", "queryXrUserOpt user == null", null, 4);
                        this.LIZIZ.onFail("未查询到该用户信息");
                        return;
                    }
                    XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
                    XrRtcMonitorHelper.LJJIIJ(6, null, String.valueOf(this.LIZLLL), this.LIZJ);
                    this.LIZIZ.LIZ(c1824700xTV2);
                    String strLJFF = c1824700xTV2.LJFF();
                    if (strLJFF == null) {
                        return;
                    }
                    XrUserManager.LIZJ.put(Long.valueOf(this.LIZLLL), strLJFF);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(callback);
                    this.LIZIZ = callback;
                    this.LIZJ = str2;
                }
            });
            return;
        }
        if (Intrinsics.areEqual(RtcConfig.LJIILJJIL, "aweme") && str2 == null) {
            LJ(String.valueOf(j), str);
            callback.onFail("用户sec_uid不能为空");
            return;
        }
        InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
        String strValueOf2 = String.valueOf(j);
        if (str2 == null) {
            str2 = "";
        }
        XrHostUtils.LJIIIZ(strValueOf2, str2, new AbstractC1817840xIR(callback) { // from class: X.0xI9
            @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
            public final void LIZ(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("queryXrUser onQueryError error = ");
                sb2.append(t2.getMessage());
                C1822560xQ3.LIZLLL(xrRtcLogger2, "XrUserManager", StringBuilderCache.release(sb2), null, 4);
                InterfaceC1818620xJh interfaceC1818620xJh = this.LIZ.get();
                if (interfaceC1818620xJh != null) {
                    interfaceC1818620xJh.onFail(t2.getMessage());
                }
            }

            @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
            public final void LIZIZ(C1824700xTV c1824700xTV2) {
                if (c1824700xTV2 == null) {
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrUserManager", "queryXrUser user == null", null, 4);
                    InterfaceC1818620xJh interfaceC1818620xJh = this.LIZ.get();
                    if (interfaceC1818620xJh != null) {
                        interfaceC1818620xJh.onFail("未查询到该用户信息");
                        return;
                    }
                    return;
                }
                InterfaceC1818620xJh interfaceC1818620xJh2 = this.LIZ.get();
                if (interfaceC1818620xJh2 != null) {
                    interfaceC1818620xJh2.LIZ(c1824700xTV2);
                }
                String strLJFF = c1824700xTV2.LJFF();
                if (strLJFF == null) {
                    return;
                }
                XrUserManager.LIZJ.put(Long.valueOf(j), strLJFF);
            }
        });
    }

    public static void LIZIZ(String conversationId, String str, Long l, Function1 callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (l == null) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrUserManager", "getGroupMember error imUid is null", null, 4);
            return;
        }
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        long jLongValue = l.longValue();
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ == null) {
            return;
        }
        interfaceC1817040xH9LJ.LJIJ(jLongValue, conversationId, str, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0xIO] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.xr.business.user.XrUserManager$queryXrUserFromNet$1] */
    public static void LJII(final Long l, final String secUid, int i, final int i2, final InterfaceC1818620xJh interfaceC1818620xJh) {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRtcMonitorHelper.LJJIIJ(i, Integer.valueOf(i2), String.valueOf(l), secUid);
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        final String strValueOf = String.valueOf(l);
        final ?? r2 = new AbstractC1817840xIR(interfaceC1818620xJh) { // from class: com.bytedance.android.xr.business.user.XrUserManager$queryXrUserFromNet$1
            @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
            public final void LIZ(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryXrUser onQueryError error = ");
                sb.append(t2.getMessage());
                C1822560xQ3.LIZLLL(xrRtcLogger, "XrUserManager", StringBuilderCache.release(sb), null, 4);
                C1822620xQ9.LIZLLL(new ALambdaS561S0200000_36(this, t2, 31));
            }

            @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
            public final void LIZIZ(C1824700xTV c1824700xTV) {
                Long longOrNull;
                if (c1824700xTV == null) {
                    C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrUserManager", "queryXrUserFromNet user == null", null, 4);
                    InterfaceC1818620xJh interfaceC1818620xJh2 = this.LIZ.get();
                    if (interfaceC1818620xJh2 != null) {
                        interfaceC1818620xJh2.onFail("未查询到该用户信息");
                        return;
                    }
                    return;
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryXrUserFromNet user = ");
                sb.append(c1824700xTV);
                C1822560xQ3.LIZLLL(xrRtcLogger, "XrUserManager", StringBuilderCache.release(sb), null, 4);
                if (c1824700xTV.LIZJ() != null && c1824700xTV.LIZ() != null) {
                    XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
                    XrRtcMonitorHelper.LJJIIJ(5, Integer.valueOf(i2), String.valueOf(l), secUid);
                    String strLJI = c1824700xTV.LJI();
                    if (strLJI != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJI)) != null) {
                        String str = secUid;
                        long jLongValue = longOrNull.longValue();
                        XrUserManager.LIZ.put(Long.valueOf(jLongValue), c1824700xTV);
                        XrUserManager.LIZJ.put(Long.valueOf(jLongValue), str);
                    }
                }
                C1822620xQ9.LIZLLL(new ALambdaS561S0200000_36(this, c1824700xTV, 32));
            }
        };
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != 0) {
            interfaceC1817040xH9LJ.LJJIJ(strValueOf, secUid, new InterfaceC1837660xoP<C1824700xTV>() { // from class: X.0xIO
                @Override // X.InterfaceC1837660xoP
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
                    XrHostUtils.LJI(3, strValueOf, secUid, false);
                    r2.LIZ(throwable);
                }

                @Override // X.InterfaceC1837660xoP
                public final void onResult(C1824700xTV c1824700xTV) {
                    boolean z;
                    C1824700xTV c1824700xTV2 = c1824700xTV;
                    InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
                    String str = strValueOf;
                    String str2 = secUid;
                    if (c1824700xTV2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    XrHostUtils.LJI(3, str, str2, z);
                    r2.LIZIZ(c1824700xTV2);
                }
            });
        }
    }
}
