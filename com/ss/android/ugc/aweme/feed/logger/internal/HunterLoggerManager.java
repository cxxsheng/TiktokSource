package com.ss.android.ugc.aweme.feed.logger.internal;

import X.C01RA;
import X.C022S;
import X.InterfaceC1240890iHs;
import Y.AObjectS527S0100000_50;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IAppContextAbility;
import com.ss.android.ugc.aweme.common.ability.AppContextAbility;
import com.ss.android.ugc.aweme.feed.logger.IHunterLoggerService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class HunterLoggerManager implements IHunterLoggerService {
    public static volatile HunterLoggerManager LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01RE
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(((Boolean) C01RD.LIZ.getValue()).booleanValue());
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS527S0100000_50(this, 3));

    public static HunterLoggerManager LIZLLL() {
        if (LIZJ == null) {
            synchronized (HunterLoggerManager.class) {
                if (LIZJ == null) {
                    LIZJ = new HunterLoggerManager();
                }
            }
        }
        return LIZJ;
    }

    public static IHunterLoggerService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHunterLoggerService.class, false);
        if (serviceFromMap != null) {
            return (IHunterLoggerService) serviceFromMap;
        }
        return LIZLLL();
    }

    public static C022S LIZJ(String str) {
        if (((Boolean) C01RA.LIZ.getValue()).booleanValue()) {
            IAppContextAbility iAppContextAbilityLIZ = AppContextAbility.LIZ();
            Intrinsics.checkNotNull(iAppContextAbilityLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppContextAbility");
            ALog.setDebug(false);
            ALogConfig.Builder builder = new ALogConfig.Builder(iAppContextAbilityLIZ.getApplicationContext());
            builder.LJ = 262144;
            builder.LJIILIIL = 256;
            final ALog.LogInstance logInstanceCreateInstance = ALog.createInstance(str, builder.build());
            if (logInstanceCreateInstance == null) {
                return new C022S() { // from class: X.022T
                    @Override // X.C022S
                    public final void LIZLLL() {
                    }

                    @Override // X.C022S
                    public final void debug(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALog.d(tag, msg);
                    }

                    @Override // X.C022S
                    public final void info(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALog.i(tag, msg);
                    }

                    @Override // X.C022S
                    public final void warn(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALog.w(tag, msg);
                    }

                    @Override // X.C022S
                    public final void error(String tag, String msg, Throwable th) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALog.e(tag, msg, th);
                    }
                };
            }
            return new C022S(logInstanceCreateInstance) { // from class: X.0zPy
                public final ALog.LogInstance LIZ;

                @Override // X.C022S
                public final void LIZLLL() {
                }

                {
                    Intrinsics.checkNotNullParameter(logInstanceCreateInstance, "instance");
                    this.LIZ = logInstanceCreateInstance;
                }

                @Override // X.C022S
                public final void debug(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    this.LIZ.d(tag, msg);
                }

                @Override // X.C022S
                public final void info(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    this.LIZ.i(tag, msg);
                }

                @Override // X.C022S
                public final void warn(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    this.LIZ.w(tag, msg);
                }

                @Override // X.C022S
                public final void error(String tag, String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (th == null) {
                        this.LIZ.e(tag, msg);
                        return;
                    }
                    ALog.LogInstance logInstance = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(msg);
                    sb.append(" \n ");
                    sb.append(Log.getStackTraceString(th));
                    logInstance.e(tag, StringBuilderCache.release(sb));
                }
            };
        }
        return new C022S() { // from class: X.022T
            @Override // X.C022S
            public final void LIZLLL() {
            }

            @Override // X.C022S
            public final void debug(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.d(tag, msg);
            }

            @Override // X.C022S
            public final void info(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.i(tag, msg);
            }

            @Override // X.C022S
            public final void warn(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.w(tag, msg);
            }

            @Override // X.C022S
            public final void error(String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.e(tag, msg, th);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.logger.IHunterLoggerService
    public final InterfaceC1240890iHs LIZ(final String businessTag, final String str, String str2) {
        Intrinsics.checkNotNullParameter(businessTag, "businessTag");
        if (!((Boolean) this.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(businessTag);
            sb.append('-');
            sb.append(str);
            final String strRelease = StringBuilderCache.release(sb);
            return new InterfaceC1240890iHs(strRelease) { // from class: X.01g3
                public final String LIZ;

                @Override // X.InterfaceC1240890iHs
                public final void LIZLLL() {
                }

                {
                    Intrinsics.checkNotNullParameter(strRelease, "tag");
                    this.LIZ = strRelease;
                }

                @Override // X.InterfaceC1240890iHs
                public final void LIZ(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.i(this.LIZ, message);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LIZJ(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.d(this.LIZ, message);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LIZIZ(String message, Throwable th) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    ALog.e(this.LIZ, message);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJ(String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    EnsureManager.ensureNotReachHere(th, msg);
                }

                @Override // X.InterfaceC1240890iHs
                public final void debug(String tag, String str3) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ALog.d(tag, str3);
                }

                @Override // X.InterfaceC1240890iHs
                public final void info(String tag, String str3) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ALog.i(tag, str3);
                }

                @Override // X.InterfaceC1240890iHs
                public final void warn(String tag, String str3) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ALog.w(tag, str3);
                }

                @Override // X.InterfaceC1240890iHs
                public final void d(String str3, String str4) {
                    String str5 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append(' ');
                    sb2.append(str4);
                    ALog.d(str5, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void w(String str3, String str4) {
                    String str5 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append(' ');
                    sb2.append(str4);
                    ALog.w(str5, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void i(String str3, String str4) {
                    String str5 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append(' ');
                    sb2.append(str4);
                    ALog.i(str5, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void error(String tag, String str3, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ALog.e(tag, str3, th);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJFF(String str3, String str4, JSONObject jSONObject) {
                    String str5 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append(' ');
                    sb2.append(str4);
                    sb2.append(' ');
                    sb2.append(jSONObject);
                    ALog.i(str5, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void i(String str3, String str4, String str5) {
                    String str6 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append(' ');
                    sb2.append(str4);
                    sb2.append(' ');
                    sb2.append(str5);
                    ALog.i(str6, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void e(String str3, String str4, Throwable th) {
                    String str5 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append(' ');
                    sb2.append(str4);
                    ALog.e(str5, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb2)).toString(), th);
                }

                @Override // X.InterfaceC1240890iHs
                public final void i(String str3, String str4, Map<String, String> map) {
                    boolean z;
                    if (map != null && !map.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        String str5 = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str3);
                        sb2.append(' ');
                        sb2.append(str4);
                        sb2.append(' ');
                        sb2.append(new JSONObject(map));
                        ALog.i(str5, StringBuilderCache.release(sb2));
                        return;
                    }
                    String str6 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str3);
                    sb3.append(' ');
                    sb3.append(str4);
                    ALog.i(str6, StringBuilderCache.release(sb3));
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJII(String str3, String str4, Map<String, String> map, Throwable th) {
                    boolean z;
                    if (map != null && !map.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        String str5 = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str3);
                        sb2.append(' ');
                        sb2.append(str4);
                        sb2.append(' ');
                        sb2.append(new JSONObject(map));
                        ALog.e(str5, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb2)).toString(), th);
                        return;
                    }
                    String str6 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str3);
                    sb3.append(' ');
                    sb3.append(str4);
                    ALog.e(str6, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb3)).toString(), th);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJI(String str3, String str4, String str5, String str6, String str7, int i, JSONObject jSONObject) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    if (i != 3) {
                        if (i != 5) {
                            if (i != 6) {
                                String str8 = this.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str3);
                                sb2.append(' ');
                                sb2.append(str4);
                                sb2.append(' ');
                                sb2.append(str5);
                                sb2.append(' ');
                                sb2.append(str6);
                                sb2.append(' ');
                                sb2.append(str7);
                                sb2.append(' ');
                                if (jSONObject != null) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                }
                                sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                ALog.i(str8, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb2)).toString());
                                return;
                            }
                            String str9 = this.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str3);
                            sb3.append(' ');
                            sb3.append(str4);
                            sb3.append(' ');
                            sb3.append(str5);
                            sb3.append(' ');
                            sb3.append(str6);
                            sb3.append(' ');
                            sb3.append(str7);
                            sb3.append(' ');
                            if (jSONObject != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            }
                            sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            ALog.e(str9, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb3)).toString());
                            return;
                        }
                        String str10 = this.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str3);
                        sb4.append(' ');
                        sb4.append(str4);
                        sb4.append(' ');
                        sb4.append(str5);
                        sb4.append(' ');
                        sb4.append(str6);
                        sb4.append(' ');
                        sb4.append(str7);
                        sb4.append(' ');
                        if (jSONObject != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        sb4.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        ALog.w(str10, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb4)).toString());
                        return;
                    }
                    String str11 = this.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(str3);
                    sb5.append(' ');
                    sb5.append(str4);
                    sb5.append(' ');
                    sb5.append(str5);
                    sb5.append(' ');
                    sb5.append(str6);
                    sb5.append(' ');
                    sb5.append(str7);
                    sb5.append(' ');
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    sb5.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    ALog.d(str11, StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb5)).toString());
                }
            };
        }
        if (str2 != null && str2.length() != 0) {
            final C022S c022sLIZJ = LIZJ(str2);
            return new InterfaceC1240890iHs(c022sLIZJ, businessTag, str) { // from class: X.022R
                public final C022S LIZ;
                public final String LIZIZ;

                @Override // X.InterfaceC1240890iHs
                public final void LIZLLL() {
                    this.LIZ.LIZLLL();
                }

                @Override // X.InterfaceC1240890iHs
                public final void LIZ(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.LIZ.info(this.LIZIZ, message);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LIZJ(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.LIZ.debug(this.LIZIZ, message);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LIZIZ(String message, Throwable th) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    this.LIZ.error(this.LIZIZ, message, null);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJ(String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    EnsureManager.ensureNotReachHere(th, msg);
                }

                @Override // X.InterfaceC1240890iHs
                public final void d(String str3, String str4) {
                    this.LIZ.debug(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null));
                }

                @Override // X.InterfaceC1240890iHs
                public final void i(String str3, String str4) {
                    this.LIZ.info(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null));
                }

                @Override // X.InterfaceC1240890iHs
                public final void w(String str3, String str4) {
                    this.LIZ.warn(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null));
                }

                @Override // X.InterfaceC1240890iHs
                public final void debug(String tag, String str3) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    C022S c022s = this.LIZ;
                    String str4 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(tag);
                    sb2.append("] ");
                    sb2.append(str3);
                    c022s.debug(str4, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void info(String tag, String str3) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    C022S c022s = this.LIZ;
                    String str4 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(tag);
                    sb2.append("] ");
                    sb2.append(str3);
                    c022s.info(str4, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void warn(String tag, String str3) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    C022S c022s = this.LIZ;
                    String str4 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(tag);
                    sb2.append("] ");
                    sb2.append(str3);
                    c022s.warn(str4, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJFF(String str3, String str4, JSONObject jSONObject) {
                    this.LIZ.info(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, jSONObject));
                }

                @Override // X.InterfaceC1240890iHs
                public final void e(String str3, String str4, Throwable th) {
                    this.LIZ.error(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null), th);
                }

                {
                    String strValueOf;
                    Intrinsics.checkNotNullParameter(c022sLIZJ, "instance");
                    Intrinsics.checkNotNullParameter(businessTag, "hunterLoggerBusinessTag");
                    this.LIZ = c022sLIZJ;
                    if (str != null && str.length() != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(businessTag);
                        sb2.append('-');
                        sb2.append(str);
                        strValueOf = StringBuilderCache.release(sb2);
                    } else {
                        strValueOf = String.valueOf(businessTag);
                    }
                    this.LIZIZ = strValueOf;
                }

                @Override // X.InterfaceC1240890iHs
                public final void error(String tag, String str3, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    C022S c022s = this.LIZ;
                    String str4 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(tag);
                    sb2.append("] ");
                    sb2.append(str3);
                    c022s.error(str4, StringBuilderCache.release(sb2), th);
                }

                @Override // X.InterfaceC1240890iHs
                public final void i(String str3, String str4, String str5) throws JSONException {
                    String strLIZ;
                    if (str5 != null && str5.length() != 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("item_ids_need_show", str5);
                        strLIZ = C543101xK.LIZ(str3, str4, null, null, null, jSONObject);
                    } else {
                        strLIZ = C543101xK.LIZ(str3, str4, null, null, null, null);
                    }
                    this.LIZ.info(this.LIZIZ, strLIZ);
                }

                @Override // X.InterfaceC1240890iHs
                public final void i(String str3, String str4, Map<String, String> map) {
                    String strLIZ;
                    if (map != null && !map.isEmpty()) {
                        strLIZ = C543101xK.LIZ(str3, str4, null, null, null, new JSONObject(map));
                    } else {
                        strLIZ = C543101xK.LIZ(str3, str4, null, null, null, null);
                    }
                    this.LIZ.info(this.LIZIZ, strLIZ);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJII(String str3, String str4, Map<String, String> map, Throwable th) {
                    String strLIZ;
                    if (map != null && !map.isEmpty()) {
                        strLIZ = C543101xK.LIZ(str3, str4, null, null, null, new JSONObject(map));
                    } else {
                        strLIZ = C543101xK.LIZ(str3, str4, null, null, null, null);
                    }
                    this.LIZ.error(this.LIZIZ, strLIZ, th);
                }

                @Override // X.InterfaceC1240890iHs
                public final void LJI(String str3, String str4, String str5, String str6, String str7, int i, JSONObject jSONObject) {
                    String strLIZ = C543101xK.LIZ(str3, str4, str5, str6, str7, jSONObject);
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i == 6) {
                                    this.LIZ.error(this.LIZIZ, strLIZ, null);
                                    return;
                                }
                                return;
                            }
                            this.LIZ.warn(this.LIZIZ, strLIZ);
                            return;
                        }
                        this.LIZ.info(this.LIZIZ, strLIZ);
                        return;
                    }
                    this.LIZ.debug(this.LIZIZ, strLIZ);
                }
            };
        }
        final C022S c022s = (C022S) this.LIZIZ.getValue();
        return new InterfaceC1240890iHs(c022s, businessTag, str) { // from class: X.022R
            public final C022S LIZ;
            public final String LIZIZ;

            @Override // X.InterfaceC1240890iHs
            public final void LIZLLL() {
                this.LIZ.LIZLLL();
            }

            @Override // X.InterfaceC1240890iHs
            public final void LIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.LIZ.info(this.LIZIZ, message);
            }

            @Override // X.InterfaceC1240890iHs
            public final void LIZJ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.LIZ.debug(this.LIZIZ, message);
            }

            @Override // X.InterfaceC1240890iHs
            public final void LIZIZ(String message, Throwable th) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.LIZ.error(this.LIZIZ, message, null);
            }

            @Override // X.InterfaceC1240890iHs
            public final void LJ(String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                EnsureManager.ensureNotReachHere(th, msg);
            }

            @Override // X.InterfaceC1240890iHs
            public final void d(String str3, String str4) {
                this.LIZ.debug(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null));
            }

            @Override // X.InterfaceC1240890iHs
            public final void i(String str3, String str4) {
                this.LIZ.info(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null));
            }

            @Override // X.InterfaceC1240890iHs
            public final void w(String str3, String str4) {
                this.LIZ.warn(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null));
            }

            @Override // X.InterfaceC1240890iHs
            public final void debug(String tag, String str3) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                C022S c022s2 = this.LIZ;
                String str4 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(tag);
                sb2.append("] ");
                sb2.append(str3);
                c022s2.debug(str4, StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1240890iHs
            public final void info(String tag, String str3) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                C022S c022s2 = this.LIZ;
                String str4 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(tag);
                sb2.append("] ");
                sb2.append(str3);
                c022s2.info(str4, StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1240890iHs
            public final void warn(String tag, String str3) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                C022S c022s2 = this.LIZ;
                String str4 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(tag);
                sb2.append("] ");
                sb2.append(str3);
                c022s2.warn(str4, StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1240890iHs
            public final void LJFF(String str3, String str4, JSONObject jSONObject) {
                this.LIZ.info(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, jSONObject));
            }

            @Override // X.InterfaceC1240890iHs
            public final void e(String str3, String str4, Throwable th) {
                this.LIZ.error(this.LIZIZ, C543101xK.LIZ(str3, str4, null, null, null, null), th);
            }

            {
                String strValueOf;
                Intrinsics.checkNotNullParameter(c022s, "instance");
                Intrinsics.checkNotNullParameter(businessTag, "hunterLoggerBusinessTag");
                this.LIZ = c022s;
                if (str != null && str.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(businessTag);
                    sb2.append('-');
                    sb2.append(str);
                    strValueOf = StringBuilderCache.release(sb2);
                } else {
                    strValueOf = String.valueOf(businessTag);
                }
                this.LIZIZ = strValueOf;
            }

            @Override // X.InterfaceC1240890iHs
            public final void error(String tag, String str3, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                C022S c022s2 = this.LIZ;
                String str4 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(tag);
                sb2.append("] ");
                sb2.append(str3);
                c022s2.error(str4, StringBuilderCache.release(sb2), th);
            }

            @Override // X.InterfaceC1240890iHs
            public final void i(String str3, String str4, String str5) throws JSONException {
                String strLIZ;
                if (str5 != null && str5.length() != 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("item_ids_need_show", str5);
                    strLIZ = C543101xK.LIZ(str3, str4, null, null, null, jSONObject);
                } else {
                    strLIZ = C543101xK.LIZ(str3, str4, null, null, null, null);
                }
                this.LIZ.info(this.LIZIZ, strLIZ);
            }

            @Override // X.InterfaceC1240890iHs
            public final void i(String str3, String str4, Map<String, String> map) {
                String strLIZ;
                if (map != null && !map.isEmpty()) {
                    strLIZ = C543101xK.LIZ(str3, str4, null, null, null, new JSONObject(map));
                } else {
                    strLIZ = C543101xK.LIZ(str3, str4, null, null, null, null);
                }
                this.LIZ.info(this.LIZIZ, strLIZ);
            }

            @Override // X.InterfaceC1240890iHs
            public final void LJII(String str3, String str4, Map<String, String> map, Throwable th) {
                String strLIZ;
                if (map != null && !map.isEmpty()) {
                    strLIZ = C543101xK.LIZ(str3, str4, null, null, null, new JSONObject(map));
                } else {
                    strLIZ = C543101xK.LIZ(str3, str4, null, null, null, null);
                }
                this.LIZ.error(this.LIZIZ, strLIZ, th);
            }

            @Override // X.InterfaceC1240890iHs
            public final void LJI(String str3, String str4, String str5, String str6, String str7, int i, JSONObject jSONObject) {
                String strLIZ = C543101xK.LIZ(str3, str4, str5, str6, str7, jSONObject);
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 6) {
                                this.LIZ.error(this.LIZIZ, strLIZ, null);
                                return;
                            }
                            return;
                        }
                        this.LIZ.warn(this.LIZIZ, strLIZ);
                        return;
                    }
                    this.LIZ.info(this.LIZIZ, strLIZ);
                    return;
                }
                this.LIZ.debug(this.LIZIZ, strLIZ);
            }
        };
    }
}
