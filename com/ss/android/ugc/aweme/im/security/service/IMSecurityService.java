package com.ss.android.ugc.aweme.im.security.service;

import X.C0WJB;
import X.C15KU;
import X.C15KZ;
import X.C1729700v0H;
import X.C1831510xeU;
import X.C205135158o;
import X.C20544515Km;
import X.C2241781Chx;
import X.C2241801Chz;
import X.C568800MCl;
import X.C580930Mjg;
import X.C825540WJx;
import android.app.Activity;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.net.ExamReportApi;
import com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.SkyEyeByteSyncEnable;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.SkyEyeGlobalDialogLaunchDelay;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.SkyEyeInterventionModel;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel.StandardFloaterPanel;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeSettingsConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.security.IIMSecurityService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class IMSecurityService implements IIMSecurityService {
    public static volatile IMSecurityService LIZ;

    public static IMSecurityService LJIIJ() {
        if (LIZ == null) {
            synchronized (IMSecurityService.class) {
                if (LIZ == null) {
                    LIZ = new IMSecurityService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LIZ() {
        ExamReportApi.LIZ.getClass();
        ExamReportApi.Companion.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final boolean LJFF() {
        return ((Boolean) SkyEyeByteSyncEnable.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LJIIIIZZ() {
        RealNameManager.LIZ.getClass();
        RealNameManager.LIZIZ(8400);
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LIZIZ() {
        IMLog.i("byte sync init");
        C580930Mjg.LIZJ(new Runnable() { // from class: X.15Kc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C15KV.LIZ.getClass();
                if (!C15KV.LIZJ) {
                    IMLog.i("mark ready");
                    C15KV.LIZJ = true;
                    if (C15KV.LIZLLL.length() <= 0) {
                        C15KV.LIZ();
                    }
                }
            }
        }, ((Number) SkyEyeGlobalDialogLaunchDelay.LIZ.getValue()).longValue());
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LIZJ(int i) {
        RealNameManager.LIZLLL(i);
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final String LJ(IMContact contact, String str) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        return C1729700v0H.LJIILL(contact, true, "contact.name", str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LJI(String decisionConf, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(decisionConf, "decisionConf");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
        C825540WJx.LIZ(validTopActivity, decisionConf, new C0WJB() { // from class: X.08Bv
            @Override // X.C0WJB
            public final void LIZ(int i, JSONObject jSONObject) {
                callback.invoke(Boolean.FALSE);
            }

            @Override // X.C0WJB
            public final void onSuccess(int i, JSONObject jSONObject) {
                callback.invoke(Boolean.TRUE);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LJIIIZ(LifecycleOwner owner, C205135158o observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C15KU.LIZ.getClass();
        MutableLiveData<String> mutableLiveData = C15KU.LIZJ;
        mutableLiveData.observe(owner, observer);
        if (!Intrinsics.areEqual(mutableLiveData.getValue(), observer.a)) {
            String str = observer.a;
            if (Intrinsics.areEqual(str, str)) {
                observer.b.invoke(observer.a);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LJII(String secUid, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (secUid.length() != 0 && data.length != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("secUid=");
            sb.append(secUid);
            sb.append(" mySecUid=");
            sb.append(C568800MCl.LIZJ());
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(secUid, C568800MCl.LIZJ())) {
                return;
            }
            try {
                final JSONObject jSONObject = new JSONObject(new String(data, Charsets.UTF_8));
                C580930Mjg.LIZIZ(new Runnable() { // from class: X.15KY
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Code restructure failed: missing block: B:101:0x03e2, code lost:
                    
                        if (kotlin.jvm.internal.Intrinsics.areEqual(r10.LIZ.LIZ(), r3.LIZ()) == false) goto L145;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:102:0x03e4, code lost:
                    
                        if (r11 == null) goto L105;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:103:0x03e6, code lost:
                    
                        X.C15KU.LIZJ.setValue(r2);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:104:0x03eb, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:105:0x03ec, code lost:
                    
                        r9 = r1.getStringArray(r6.LIZIZ, new java.lang.String[0]);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, "getStringArray(...)");
                        r0 = kotlin.collections.ArraysKt___ArraysKt.toMutableList(r9);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:106:0x0403, code lost:
                    
                        if (r0.size() < 1) goto L120;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:107:0x0405, code lost:
                    
                        r10 = (X.C20544515Km) kotlin.collections.CollectionsKt__MutableCollectionsKt.removeFirst(r8);
                        r0.remove(r10.LIZIZ);
                        r11 = com.bytedance.memoryx.StringBuilderCache.get();
                        r11.append("drop cache, ");
                        r11.append(r10.LIZ.LIZLLL());
                        r11.append('-');
                        r11.append(r10.LIZ.LIZ());
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i("SkyEyeFloater", com.bytedance.memoryx.StringBuilderCache.release(r11));
                        r11 = X.C15KU.LIZ;
                        r12 = r10.LIZ.LIZJ();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:108:0x043f, code lost:
                    
                        if (r12 != null) goto L110;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:109:0x0441, code lost:
                    
                        r12 = "";
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:110:0x0443, code lost:
                    
                        r13 = r10.LIZ.LIZLLL();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:111:0x0449, code lost:
                    
                        if (r13 != null) goto L113;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:112:0x044b, code lost:
                    
                        r13 = "";
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:113:0x044d, code lost:
                    
                        r9 = r10.LIZ.LIZ();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:114:0x0453, code lost:
                    
                        if (r9 == null) goto L121;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:115:0x0455, code lost:
                    
                        r14 = r9.longValue();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:116:0x0459, code lost:
                    
                        r16 = r10.LIZ.getExtra();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:117:0x045f, code lost:
                    
                        if (r16 != null) goto L119;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:118:0x0461, code lost:
                    
                        r16 = "";
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:119:0x0463, code lost:
                    
                        r11.getClass();
                        r10 = com.bytedance.memoryx.StringBuilderCache.get();
                        r10.append("scene(");
                        r10.append(r12);
                        r10.append(") toastCode(");
                        r10.append(r13);
                        r10.append(") bizId(");
                        r10.append(r14);
                        r10.append(')');
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i("SkyEyeFloater", com.bytedance.memoryx.StringBuilderCache.release(r10));
                        com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi.LIZ.getClass();
                        X.C1831510xeU.LIZJ(com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi.Companion.LIZ().uploadFloaterResult(r12, r13, r14, r16, 6, ""), new X.C20544015Kh(), null);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:120:0x04a6, code lost:
                    
                        r0.add(r5);
                        r1.storeStringArray(r6.LIZIZ, (java.lang.String[]) r0.toArray(new java.lang.String[0]));
                        r8.add(new X.C20544515Km(r3, r5));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:121:0x04c1, code lost:
                    
                        r14 = 0;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:63:0x0221, code lost:
                    
                        r9 = r13.getStringArray(r12.LIZIZ, new java.lang.String[0]);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, "getStringArray(...)");
                        r9 = kotlin.collections.ArraysKt___ArraysKt.toMutableList(r9);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:64:0x0243, code lost:
                    
                        if (r9.size() < ((java.lang.Number) com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.SkyEyeGlobalDialogMaxCacheCount.LIZ.getValue()).intValue()) goto L66;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:65:0x0245, code lost:
                    
                        r15 = (X.C20544415Kl) kotlin.collections.CollectionsKt__MutableCollectionsKt.removeFirst(r17);
                        r9.remove(r15.LIZIZ);
                        r14 = com.bytedance.memoryx.StringBuilderCache.get();
                        r14.append("drop cache, ");
                        r14.append(r15.LIZ.LIZLLL());
                        r14.append('-');
                        r14.append(r15.LIZ.LIZ());
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(com.bytedance.memoryx.StringBuilderCache.release(r14));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:66:0x0277, code lost:
                    
                        r9.add(r11);
                        r13.storeStringArray(r12.LIZIZ, (java.lang.String[]) r9.toArray(new java.lang.String[0]));
                        r17.add(new X.C20544415Kl(r10, r11));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:92:0x033e, code lost:
                    
                        if (r11 != null) goto L93;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:95:0x039d, code lost:
                    
                        r6 = X.C15KU.LIZIZ;
                        r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r8);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "toString(...)");
                        r6.getClass();
                        r1 = r6.LIZIZ();
                        r8 = r6.LIZ(r1);
                        r12 = r8.iterator();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:97:0x03bb, code lost:
                    
                        if (r12.hasNext() == false) goto L140;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:98:0x03bd, code lost:
                    
                        r11 = r12.next();
                        r10 = r11;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:99:0x03d2, code lost:
                    
                        if (kotlin.jvm.internal.Intrinsics.areEqual(r10.LIZ.LIZLLL(), r3.LIZLLL()) == false) goto L144;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
                    /* JADX WARN: Removed duplicated region for block: B:42:0x0180  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x01b9  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 1264
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C15KY.run():void");
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sec.se.ims38", "hskyeysyd", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e("handleSkyEyeSyncData failed", th);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSecurityService
    public final void LIZLLL(C2241781Chx c2241781Chx, String scene) {
        C20544515Km next;
        Long lLIZ;
        long j;
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C2241801Chz c2241801ChzLJJLL = PlatformAbility.LIZIZ.getSocialNotice().LJJLL(c2241781Chx);
        if (c2241801ChzLJJLL != null) {
            C15KU.LIZ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check for scene:");
            sb.append(scene);
            IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb));
            C15KZ c15kz = C15KU.LIZIZ;
            c15kz.getClass();
            Iterator<C20544515Km> it = c15kz.LIZ(c15kz.LIZIZ()).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C20544515Km c20544515Km = next;
                    if (scene.length() > 0 && Intrinsics.areEqual(scene, c20544515Km.LIZ.LIZJ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20544515Km c20544515Km2 = next;
            if (c20544515Km2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("consume next, priority(");
                sb2.append(c20544515Km2.LIZ.LIZIZ());
                sb2.append(')');
                IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb2));
                C15KU c15ku = C15KU.LIZ;
                SkyEyeSettingsConfig skyEyeSettingsConfig = c20544515Km2.LIZ;
                c15ku.getClass();
                final String strLIZLLL = skyEyeSettingsConfig.LIZLLL();
                if (strLIZLLL != null && (lLIZ = skyEyeSettingsConfig.LIZ()) != null) {
                    final long jLongValue = lLIZ.longValue();
                    String strLIZJ = skyEyeSettingsConfig.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    String extra = skyEyeSettingsConfig.getExtra();
                    if (extra == null) {
                        extra = "";
                    }
                    final C15KZ c15kz2 = C15KU.LIZIZ;
                    c15kz2.getClass();
                    Keva kevaLIZIZ = c15kz2.LIZIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c15kz2.LIZLLL);
                    sb3.append('-');
                    sb3.append(strLIZLLL);
                    sb3.append('-');
                    sb3.append(jLongValue);
                    int i = kevaLIZIZ.getInt(StringBuilderCache.release(sb3), 0);
                    if (i != 1 && i != 2) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("saved result is not success，");
                        sb4.append(strLIZLLL);
                        sb4.append('-');
                        sb4.append(jLongValue);
                        IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb4));
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(c15kz2.LJ);
                        sb5.append('-');
                        sb5.append(strLIZLLL);
                        sb5.append('-');
                        sb5.append(jLongValue);
                        String string = kevaLIZIZ.getString(StringBuilderCache.release(sb5), "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        if (string.length() == 0) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("saved content on found，");
                            sb6.append(strLIZLLL);
                            sb6.append('-');
                            sb6.append(jLongValue);
                            IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb6));
                        } else {
                            if (i == 1) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("do re-upload content(");
                                sb7.append(string);
                                sb7.append(')');
                                IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb7));
                                IImSkyEyeGlobalApi.LIZ.getClass();
                                j = jLongValue;
                                C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadFloaterResult(strLIZJ, strLIZLLL, jLongValue, extra, 1, string), new ApiObserver<BaseResponse>() { // from class: X.15KX
                                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                                    public final void LIZJ(BaseResponse baseResponse) {
                                        BaseResponse baseResponse2 = baseResponse;
                                        if (baseResponse2 != null && baseResponse2.status_code == 0) {
                                            IMLog.i("SkyEyeFloater", "re-upload done");
                                            C15KZ c15kz3 = c15kz2;
                                            String toastCode = strLIZLLL;
                                            long j2 = jLongValue;
                                            c15kz3.getClass();
                                            Intrinsics.checkNotNullParameter(toastCode, "toastCode");
                                            Keva kevaLIZIZ2 = c15kz3.LIZIZ();
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append(c15kz3.LIZLLL);
                                            sb8.append('-');
                                            sb8.append(toastCode);
                                            sb8.append('-');
                                            sb8.append(j2);
                                            kevaLIZIZ2.storeInt(StringBuilderCache.release(sb8), 2);
                                            c15kz2.LIZLLL(jLongValue, strLIZLLL);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super((LifecycleOwner) null);
                                    }
                                }, null);
                            } else {
                                j = jLongValue;
                            }
                            IMLog.i("SkyEyeFloater", "no need to handle, has processed");
                            Keva kevaLIZIZ2 = c15kz2.LIZIZ();
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(c15kz2.LIZLLL);
                            sb8.append('-');
                            sb8.append(strLIZLLL);
                            sb8.append('-');
                            sb8.append(j);
                            if (kevaLIZIZ2.getInt(StringBuilderCache.release(sb8), 0) != 2) {
                                return;
                            }
                            c15kz2.LIZLLL(j, strLIZLLL);
                            return;
                        }
                    }
                    long j2 = c15kz2.LIZIZ().getLong(c15kz2.LIZJ, 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                    if (j2 != 0 && jCurrentTimeMillis < c15kz2.LJII && jCurrentTimeMillis > 0) {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("but interval is small than ");
                        sb9.append(c15kz2.LJII);
                        sb9.append((char) 65292);
                        sb9.append(strLIZLLL);
                        sb9.append('-');
                        sb9.append(jLongValue);
                        IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb9));
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        IMLog.i("SkyEyeFloater", "no need to handle, time limit");
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("scene(");
                        sb10.append(strLIZJ);
                        sb10.append(") toastCode(");
                        sb10.append(strLIZLLL);
                        sb10.append(") bizId(");
                        sb10.append(jLongValue);
                        sb10.append(')');
                        IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb10));
                        IImSkyEyeGlobalApi.LIZ.getClass();
                        C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadFloaterResult(strLIZJ, strLIZLLL, jLongValue, extra, 5, ""), new ApiObserver<BaseResponse>() { // from class: X.15Kj
                            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                            public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
                            }
                        }, null);
                        return;
                    }
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("query config，scene(");
                    sb11.append(strLIZJ);
                    sb11.append(") toastCode(");
                    sb11.append(strLIZLLL);
                    sb11.append(") bizId(");
                    sb11.append(jLongValue);
                    sb11.append(')');
                    IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb11));
                    final WeakReference weakReference = new WeakReference(c2241801ChzLJJLL);
                    final String str = strLIZJ;
                    final String str2 = extra;
                    ApiObserver<SkyEyeInterventionModel> apiObserver = new ApiObserver<SkyEyeInterventionModel>() { // from class: X.15KQ
                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onError(e);
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("onError ");
                            sb12.append(Log.getStackTraceString(e));
                            IMLog.e("SkyEyeFloater", StringBuilderCache.release(sb12));
                            C15KU c15ku2 = C15KU.LIZ;
                            String str3 = str;
                            String str4 = strLIZLLL;
                            long j3 = jLongValue;
                            String str5 = str2;
                            c15ku2.getClass();
                            C15KU.LIZ(j3, str3, str4, str5);
                        }

                        @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                        public final void LIZJ(SkyEyeInterventionModel skyEyeInterventionModel) throws Throwable {
                            int iIntValue;
                            SkyEyeInterventionModel skyEyeInterventionModel2 = skyEyeInterventionModel;
                            C15KU.LIZ.getClass();
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("process: config=");
                            SkyEyeContentConfig skyEyeContentConfigLJJLIIIJLJLI = null;
                            if (skyEyeInterventionModel2 != null) {
                                skyEyeContentConfigLJJLIIIJLJLI = skyEyeInterventionModel2.LJJLIIIJLJLI();
                            }
                            sb12.append(skyEyeContentConfigLJJLIIIJLJLI);
                            IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb12));
                            if (skyEyeInterventionModel2 != null) {
                                SkyEyeContentConfig skyEyeContentConfigLJJLIIIJLJLI2 = skyEyeInterventionModel2.LJJLIIIJLJLI();
                                if (skyEyeInterventionModel2 != null) {
                                    Integer numLJJLIIIJLLLLLLLZ = skyEyeInterventionModel2.LJJLIIIJLLLLLLLZ();
                                    if (numLJJLIIIJLLLLLLLZ != null && numLJJLIIIJLLLLLLLZ.intValue() == 2) {
                                        IMLog.i("SkyEyeFloater", "process, drop current");
                                        C15KU.LIZIZ.LIZLLL(jLongValue, strLIZLLL);
                                        return;
                                    }
                                    Integer numLJJLIIIJLLLLLLLZ2 = skyEyeInterventionModel2.LJJLIIIJLLLLLLLZ();
                                    if (numLJJLIIIJLLLLLLLZ2 != null && numLJJLIIIJLLLLLLLZ2.intValue() == 3) {
                                        IMLog.i("SkyEyeFloater", "process, ignore current");
                                        return;
                                    }
                                    Integer numLJJLIIIJLLLLLLLZ3 = skyEyeInterventionModel2.LJJLIIIJLLLLLLLZ();
                                    if (numLJJLIIIJLLLLLLLZ3 != null && numLJJLIIIJLLLLLLLZ3.intValue() == 1 && skyEyeContentConfigLJJLIIIJLJLI2 != null) {
                                        IMLog.i("SkyEyeFloater", "process, query config success");
                                        C15KP c15kp = weakReference.get();
                                        if (c15kp == null) {
                                            return;
                                        }
                                        String str3 = strLIZLLL;
                                        long j3 = jLongValue;
                                        String str4 = str;
                                        String str5 = str2;
                                        StringBuilder sb13 = StringBuilderCache.get();
                                        sb13.append("process, show floater, toastCode(");
                                        sb13.append(str3);
                                        sb13.append(") bizId(");
                                        sb13.append(j3);
                                        sb13.append(')');
                                        IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb13));
                                        C20544815Kp c20544815Kp = new Object() { // from class: X.15Kp
                                        };
                                        Integer numLIZLLL = skyEyeContentConfigLJJLIIIJLJLI2.LIZLLL();
                                        if (numLIZLLL != null) {
                                            iIntValue = numLIZLLL.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        c20544815Kp.getClass();
                                        if (iIntValue == 2100) {
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c15kp.getContainer().getContext()), R.layout.__res_0x7f0d1c82, c15kp.getContainer(), false);
                                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                            StandardFloaterPanel standardFloaterPanel = new StandardFloaterPanel(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c15kp);
                                            C15KM c15km = new C15KM(str4, str3, j3, str5, skyEyeContentConfigLJJLIIIJLJLI2);
                                            SkyEyeUiConfig skyEyeUiConfigLIZJ = c15km.LJ.LIZJ();
                                            if (skyEyeUiConfigLIZJ == null) {
                                                return;
                                            }
                                            standardFloaterPanel.LIZIZ = c15km;
                                            standardFloaterPanel.LIZLLL(skyEyeUiConfigLIZJ);
                                            standardFloaterPanel.LIZ.LJIILIIL(standardFloaterPanel);
                                            return;
                                        }
                                        StringBuilder sb14 = StringBuilderCache.get();
                                        sb14.append("unknown uiType ");
                                        sb14.append(iIntValue);
                                        Logger.throwException(new IllegalArgumentException(StringBuilderCache.release(sb14)));
                                        return;
                                    }
                                }
                            }
                            IMLog.i("SkyEyeFloater", "process, query config failed");
                            C15KU.LIZ(jLongValue, str, strLIZLLL, str2);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super((LifecycleOwner) null);
                        }
                    };
                    IImSkyEyeGlobalApi.LIZ.getClass();
                    C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().fetchFloaterConfig(strLIZJ, strLIZLLL, jLongValue, str2, c15kz2.LIZJ(jLongValue, c15kz2.LIZIZ(), strLIZLLL)), apiObserver, null);
                }
            }
        }
    }
}
