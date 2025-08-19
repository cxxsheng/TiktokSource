package com.ss.android.ugc.aweme.video.simkit;

import X.C13OG;
import X.C1678390tfW;
import X.C1698560uC3;
import X.C20065813Wj;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.PaymentDashEncryptPlayExp;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class BusinessPlayInterceptor implements IBusinessPlayInterceptor {
    public static final C20065813Wj Companion = new Object() { // from class: X.13Wj
    };
    public static final Keva keva;
    public static String lastId;
    public static final long lastPosition;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13Wj] */
    static {
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        keva = repo;
        lastId = repo.getString("play_progress_system_notify_id", null);
        lastPosition = repo.getLong("play_progress_system_notify_position", -1L);
    }

    private final String getCallStack() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        StringBuilder sb = new StringBuilder();
        Iterator it = ArrayIteratorKt.iterator(stackTrace);
        while (it.hasNext()) {
            StackTraceElement stackTraceElement = (StackTraceElement) it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(stackTraceElement.getClassName());
            sb2.append('.');
            sb2.append(stackTraceElement.getMethodName());
            sb2.append('(');
            sb2.append(stackTraceElement.getFileName());
            sb2.append(':');
            sb2.append(stackTraceElement.getLineNumber());
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            sb.append("\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
    public long getInitialStartTime(String str) {
        if (StringExtKt.isNotNullOrEmpty(str) && Intrinsics.areEqual(lastId, str)) {
            Companion.getClass();
            Keva keva2 = keva;
            keva2.erase("play_progress_system_notify_id");
            keva2.erase("play_progress_system_notify_position");
            lastId = null;
            return lastPosition;
        }
        return IBusinessPlayInterceptor.CC.$default$getInitialStartTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
    public /* bridge */ /* synthetic */ Boolean checkPreRenderInvalid(String str, PrepareData prepareData) {
        return Boolean.valueOf(m983checkPreRenderInvalid(str, prepareData));
    }

    @JvmStatic
    public static final void save(String str, long j) {
        Companion.getClass();
        if (str != null) {
            Keva keva2 = keva;
            keva2.storeString("play_progress_system_notify_id", str);
            keva2.storeLong("play_progress_system_notify_position", j);
        }
    }

    /* renamed from: checkPreRenderInvalid, reason: collision with other method in class */
    public boolean m983checkPreRenderInvalid(String str, PrepareData prepareData) {
        long j;
        if (PlayletPlayFailedRefreshSettings.LIZ().LIZ()) {
            C1678390tfW c1678390tfW = C1678390tfW.LIZIZ;
            if (prepareData != null) {
                j = prepareData.LJJJJIZL;
            } else {
                j = 0;
            }
            if (!c1678390tfW.LIZ(j, str, "pre_render")) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void mobDashNoAkEvent(String str, PrepareData prepareData) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("format", "dash");
        String str3 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("aid", str);
        if (prepareData != null && (str2 = prepareData.LJI) != null) {
            str3 = str2;
        }
        eventMapBuilderNewBuilder.appendParam("vid", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_no_ak", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor", "com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor", "mobDashNoAkEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/playerkit/model/PrepareData;)V", "0");
    }

    private final void mobMp4NoAkEvent(String str, C1698560uC3 c1698560uC3) {
        String str2;
        String str3;
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("format", "mp4");
        String str5 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("aid", str);
        if (c1698560uC3 == null || (str2 = c1698560uC3.LIZJ) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("vid", str2);
        if (c1698560uC3 != null && (str4 = c1698560uC3.LIZIZ) != null) {
            str5 = str4;
        }
        eventMapBuilderNewBuilder.appendParam("ak", str5);
        if (c1698560uC3 != null && c1698560uC3.LIZLLL) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("un_paid", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_no_ak", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor", "com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor", "mobMp4NoAkEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/playerkit/model/PaymentMp4AkData;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
    public Boolean checkDashEncryptAkInvalid(String str, PrepareData prepareData) {
        String str2;
        boolean z;
        SimBitRate simBitRate;
        DashPlayInfo dashPlayInfo;
        C13OG c13ogLIZ;
        SimBitRate simBitRate2;
        DashPlayInfo dashPlayInfo2;
        C13OG c13ogLIZ2;
        String str3;
        Lazy lazy = PaymentDashEncryptPlayExp.LIZ;
        if (((Boolean) PaymentDashEncryptPlayExp.LIZ.getValue()).booleanValue()) {
            String videoExtra = null;
            if (prepareData != null) {
                str2 = prepareData.LJJJLIIL;
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                boolean z2 = true;
                if (prepareData != null && (str3 = prepareData.LJJJLIIL) != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "playlet", false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (prepareData != null && (dashPlayInfo2 = prepareData.LJJJJLL) != null && (c13ogLIZ2 = dashPlayInfo2.LIZ()) != null) {
                        simBitRate = c13ogLIZ2.LIZ;
                    } else {
                        simBitRate = null;
                    }
                    if (simBitRate != null) {
                        if (prepareData != null && (dashPlayInfo = prepareData.LJJJJLL) != null && (c13ogLIZ = dashPlayInfo.LIZ()) != null && (simBitRate2 = c13ogLIZ.LIZ) != null) {
                            videoExtra = simBitRate2.getVideoExtra();
                        }
                        if (!TextUtils.isEmpty(videoExtra)) {
                            try {
                                JSONObject jSONObject = new JSONObject(new JSONObject(new JSONObject(videoExtra).optString("sub_info")).optString("encrypt_info"));
                                boolean zOptBoolean = jSONObject.optBoolean("encrypt");
                                String strOptString = jSONObject.optString("spade_a");
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                if (zOptBoolean && TextUtils.isEmpty(strOptString)) {
                                    String callStack = getCallStack();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("checkDashEncryptAkInvalid intercept: ");
                                    sb.append(callStack);
                                    ALog.e("BusinessPlayInterceptor", StringBuilderCache.release(sb));
                                    try {
                                        mobDashNoAkEvent(str, prepareData);
                                    } catch (Exception e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim2.bus12", "chdasenc1akinv4", "java/lang/Exception", ProfileManager.VERSION);
                                        return Boolean.valueOf(z2);
                                    }
                                } else {
                                    z2 = false;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z2 = false;
                            }
                            return Boolean.valueOf(z2);
                        }
                    }
                }
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00db  */
    @Override // com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean checkMp4EncryptAkInvalid(java.lang.String r9, com.ss.android.ugc.playerkit.model.PrepareData r10) {
        /*
            r8 = this;
            r5 = 0
            if (r10 == 0) goto L18
            com.ss.android.ugc.playerkit.model.SimPlayOption r0 = r10.LJZL
            if (r0 == 0) goto L18
            if (r10 == 0) goto L61
            com.ss.android.ugc.playerkit.model.SimPlayOption r0 = r10.LJZL
            if (r0 == 0) goto L13
            X.0uC3 r0 = r0.LJIIJJI
            if (r0 != 0) goto L18
            if (r10 == 0) goto L61
        L13:
            com.ss.android.ugc.playerkit.model.SimPlayOption r0 = r10.LJZL
        L15:
            r8.mobNoPaymentMp4AkData(r9, r0, r10)
        L18:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.PaymentMp4EncryptPlayExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le0
            if (r10 == 0) goto L5f
            com.ss.android.ugc.playerkit.model.SimPlayOption r0 = r10.LJZL
            if (r0 == 0) goto L5f
            X.0uC3 r1 = r0.LJIIJJI
        L2e:
            java.lang.String r4 = "checkDashEncryptAkInvalid intercept: "
            java.lang.String r3 = "BusinessPlayInterceptor"
            if (r1 == 0) goto L63
            boolean r0 = r1.LJ
            if (r0 == 0) goto Le0
            boolean r0 = r1.LIZ
            if (r0 == 0) goto Le0
            java.lang.String r0 = r1.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Le0
            r8.mobMp4NoAkEvent(r9, r1)
            java.lang.String r1 = r8.getCallStack()
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            com.ss.android.agilelogger.ALog.e(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L5f:
            r1 = r5
            goto L2e
        L61:
            r0 = r5
            goto L15
        L63:
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r0.getAwemeById(r9)
            if (r7 == 0) goto Le0
            boolean r0 = r7.isSeriesAweme()
            if (r0 == 0) goto Le0
            com.ss.android.ugc.aweme.feed.model.Video r0 = r7.getVideo()
            r6 = 1
            if (r0 == 0) goto Le0
            java.util.List r0 = r0.getBitRate()
            if (r0 == 0) goto Le0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r6) goto Le0
            com.ss.android.ugc.aweme.feed.model.Video r0 = r7.getVideo()
            if (r0 == 0) goto Ldd
            java.util.List r0 = r0.getBitRate()
            if (r0 == 0) goto Ldd
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.BitRate r2 = (com.ss.android.ugc.aweme.feed.model.BitRate) r2
            if (r2 == 0) goto Lde
            java.lang.String r1 = r2.format
        L9e:
            java.lang.String r0 = "mp4"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Le0
            com.ss.ugc.aweme.EntVideoDetailStruct r0 = r7.entVideoDetail
            if (r0 == 0) goto Le0
            boolean r0 = r0.isEntEncryptVideo
            if (r0 != r6) goto Le0
            if (r2 == 0) goto Ldb
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r2.getPlayAddr()
            if (r0 == 0) goto Ldb
            java.lang.String r0 = r0.getaK()
        Lba:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Le0
            r8.mobMp4NoAkEvent(r9, r5)
            java.lang.String r1 = r8.getCallStack()
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            com.ss.android.agilelogger.ALog.e(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Ldb:
            r0 = r5
            goto Lba
        Ldd:
            r2 = r5
        Lde:
            r1 = r5
            goto L9e
        Le0:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor.checkMp4EncryptAkInvalid(java.lang.String, com.ss.android.ugc.playerkit.model.PrepareData):java.lang.Boolean");
    }

    private final void mobNoPaymentMp4AkData(String str, SimPlayOption simPlayOption, PrepareData prepareData) {
        String str2;
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (simPlayOption == null || (str2 = simPlayOption.LIZ) == null) {
            str2 = "unknown";
        }
        eventMapBuilderNewBuilder.appendParam("from", str2);
        String str4 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("aid", str);
        if (simPlayOption == null || (str3 = simPlayOption.LIZIZ) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("format", str3);
        String str5 = prepareData.LJJJLIIL;
        if (str5 == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("tag", str5);
        String str6 = prepareData.LJJJLL;
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("sub_tag", str6);
        String str7 = prepareData.LJJJLZIJ;
        if (str7 != null) {
            str4 = str7;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_no_payment_mp4_ak_data", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor", "com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor", "mobNoPaymentMp4AkData", "(Ljava/lang/String;Lcom/ss/android/ugc/playerkit/model/SimPlayOption;Lcom/ss/android/ugc/playerkit/model/PrepareData;)V", "0");
    }
}
