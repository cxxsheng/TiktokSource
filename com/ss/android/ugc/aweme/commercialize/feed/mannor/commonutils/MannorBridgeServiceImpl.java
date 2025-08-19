package com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils;

import X.AbstractC1565540qjV;
import X.C146D;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C191N;
import X.C191O;
import X.C191P;
import X.C21400218iD;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.componentutils.NewConvertAreaUtils;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils;
import com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorBridgeServiceImpl implements IMannorBridgeService {
    public static volatile MannorBridgeServiceImpl LIZIZ;
    public final ConcurrentHashMap<String, C191N> LIZ = new ConcurrentHashMap<>();

    public static MannorBridgeServiceImpl LJIIIZ() {
        if (LIZIZ == null) {
            synchronized (MannorBridgeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MannorBridgeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IMannorBridgeService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMannorBridgeService.class, false);
        if (serviceFromMap != null) {
            return (IMannorBridgeService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    public final boolean LJ(String uuid, String type) {
        C191N c191n;
        C146D c146d;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.LIZ.containsKey(uuid) && (c191n = this.LIZ.get(uuid)) != null && (c146d = c191n.LIZ) != null && (aweme = c146d.getAweme()) != null) {
            Context context = c191n.LIZ.getContext();
            if (Intrinsics.areEqual(type, "1254")) {
                return C191O.LIZ(context, aweme);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    public final void LIZ(String uuid, String type, JSONObject params) {
        C146D c146d;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.LIZ.containsKey(uuid)) {
            return;
        }
        C191N c191n = this.LIZ.get(uuid);
        Aweme aweme = null;
        if (c191n != null) {
            c146d = c191n.LIZ;
            C146D c146d2 = c191n.LIZ;
            if (c146d2 != null) {
                aweme = c146d2.getAweme();
            }
        } else {
            c146d = null;
        }
        if (Intrinsics.areEqual(type, "1253")) {
            int iLIZIZ = C191P.LIZIZ(aweme);
            if (iLIZIZ != 8) {
                if (iLIZIZ == 18) {
                    C191P.LJI(c146d);
                    return;
                }
                return;
            }
            C191P.LIZLLL(c146d);
            return;
        }
        if (!Intrinsics.areEqual(type, "1254")) {
            return;
        }
        C191O.LIZJ(c146d);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    public final void LIZJ(String uuid, String type, JSONObject params) {
        C191N c191n;
        C146D c146d;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZ.containsKey(uuid) && (c191n = this.LIZ.get(uuid)) != null && (c146d = c191n.LIZ) != null && (aweme = c146d.getAweme()) != null) {
            Context context = c146d.getContext();
            Fragment fragment = c146d.getFragment();
            if (Intrinsics.areEqual(type, "1253")) {
                int iLIZIZ = C191P.LIZIZ(aweme);
                if (iLIZIZ != 8) {
                    if (iLIZIZ == 18) {
                        C191P.LJII(context, fragment, aweme);
                        return;
                    }
                    return;
                }
                C191P.LJ(context, fragment, aweme);
                return;
            }
            if (!Intrinsics.areEqual(type, "1254")) {
                return;
            }
            C191O.LIZLLL(context, fragment, aweme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054 A[PHI: r8
      0x0054: PHI (r8v1 com.ss.android.ugc.aweme.feed.model.Aweme) = (r8v0 com.ss.android.ugc.aweme.feed.model.Aweme), (r8v8 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:23:0x0051, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[PHI: r8 r9
      0x0058: PHI (r8v2 com.ss.android.ugc.aweme.feed.model.Aweme) = (r8v1 com.ss.android.ugc.aweme.feed.model.Aweme), (r8v7 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:26:0x0055, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r9v1 android.content.Context) = (r9v0 android.content.Context), (r9v5 android.content.Context) binds: [B:26:0x0055, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c A[PHI: r8 r9 r11
      0x005c: PHI (r8v3 com.ss.android.ugc.aweme.feed.model.Aweme) = (r8v2 com.ss.android.ugc.aweme.feed.model.Aweme), (r8v6 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:29:0x0059, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r9v2 android.content.Context) = (r9v1 android.content.Context), (r9v4 android.content.Context) binds: [B:29:0x0059, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r11v1 X.19bm) = (r11v0 X.19bm), (r11v3 X.19bm) binds: [B:29:0x0059, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.191N] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r15, org.json.JSONObject r16, java.lang.String r17, com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl.AnonymousClass1 r18) {
        /*
            r14 = this;
            java.lang.String r0 = "params"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "iLokiReturnIpc"
            r4 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r6 = 1
            if (r15 == 0) goto La7
            int r0 = r15.length()
            if (r0 == 0) goto La7
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.191N> r0 = r14.LIZ
            boolean r0 = r0.containsKey(r15)
            if (r0 == 0) goto La7
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.191N> r0 = r14.LIZ
            java.lang.Object r5 = r0.get(r15)
            X.191N r5 = (X.C191N) r5
            r10 = 0
            if (r5 == 0) goto L50
            X.146D r0 = r5.LIZ
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r0.getAweme()
        L37:
            X.146D r0 = r5.LIZ
            if (r0 == 0) goto L54
            android.content.Context r9 = r0.getContext()
        L3f:
            X.146D r0 = r5.LIZ
            if (r0 == 0) goto L58
            X.19bm r11 = r0.LIZLLL()
        L47:
            X.146D r0 = r5.LIZ
            if (r0 == 0) goto L5c
            X.0qiZ r12 = r0.LJ()
            goto L5d
        L50:
            r8 = r10
            if (r5 == 0) goto L54
            goto L37
        L54:
            r9 = r10
            if (r5 == 0) goto L58
            goto L3f
        L58:
            r11 = r10
            if (r5 == 0) goto L5c
            goto L47
        L5c:
            r12 = r10
        L5d:
            r5 = r17
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.Exception -> L94
            com.google.gson.Gson r7 = r0.getGson()     // Catch: java.lang.Exception -> L94
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)     // Catch: java.lang.Exception -> L94
            java.lang.Class<X.0qpK> r0 = X.C1569150qpK.class
            java.lang.Object r7 = r7.fromJson(r1, r0)     // Catch: java.lang.Exception -> L94
            X.0qpK r7 = (X.C1569150qpK) r7     // Catch: java.lang.Exception -> L94
            if (r8 == 0) goto L8c
            if (r9 == 0) goto L8c
            if (r7 == 0) goto L8c
            if (r11 == 0) goto L86
            if (r12 == 0) goto L86
            com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager r0 = com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager.LIZ
            r0.getClass()
            r13 = r10
            com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager.LJIIJJI(r7, r8, r9, r10, r11, r12, r13)
        L86:
            if (r5 == 0) goto L8b
            r4.LIZ(r5, r10, r10, r6)
        L8b:
            return
        L8c:
            if (r5 == 0) goto L93
            java.lang.String r0 = "aweme or context or model is null"
            r4.LIZ(r5, r2, r0, r3)
        L93:
            return
        L94:
            r8 = move-exception
            java.lang.String r7 = "c.s.a.u.aw.com1.f.man1.com42.man6"
            java.lang.String r6 = "felea3morbutcl"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r1, r0)
            if (r5 == 0) goto La7
            java.lang.String r0 = "params parse error"
            r4.LIZ(r5, r2, r0, r3)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.mannor.commonutils.MannorBridgeServiceImpl.LIZIZ(java.lang.String, org.json.JSONObject, java.lang.String, com.ss.android.ugc.aweme.miniapp.ad.BdpMannorAdServiceImpl$mannorAdJump$1):void");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    public final void LJII(String uuid, JSONObject params, String str, BdpMannorAdServiceImpl.AnonymousClass4 iLokiReturnIpc) throws JSONException {
        C146D c146d;
        Context context;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iLokiReturnIpc, "iLokiReturnIpc");
        if (!this.LIZ.containsKey(uuid)) {
            return;
        }
        C191N c191n = this.LIZ.get(uuid);
        if (c191n != null) {
            c146d = c191n.LIZ;
        } else {
            c146d = null;
        }
        String strOptString = params.optString("schema");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() == 0) {
            if (str != null) {
                iLokiReturnIpc.LIZ(str, 0, "schema is empty", false);
                return;
            }
            return;
        }
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJII(params.optString("creative_id"));
        c1554270qRK.LJIILL(params.optString("log_extra"));
        c1554270qRK.LJIJ(strOptString);
        c1554270qRK.LJIILLIIL(strOptString);
        c1554270qRK.LJJIFFI(strOptString);
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        if (c146d != null && (context = c146d.getContext()) != null) {
            ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LIZIZ(c1554520qRj, context).execute();
            if (str != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg", "success");
                iLokiReturnIpc.LIZ(str, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), true);
            } else {
                return;
            }
        } else if (str == null) {
            return;
        }
        iLokiReturnIpc.LIZ(str, 0, "context is NULL", false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    public final void LIZLLL(String uuid, String type, JSONObject params, final String str, final BdpMannorAdServiceImpl.AnonymousClass2 iLokiReturnIpc) {
        C191N c191n;
        C146D c146d;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iLokiReturnIpc, "iLokiReturnIpc");
        if (this.LIZ.containsKey(uuid) && (c191n = this.LIZ.get(uuid)) != null && (c146d = c191n.LIZ) != null) {
            AbstractC1565540qjV abstractC1565540qjV = new AbstractC1565540qjV() { // from class: X.191L
                @Override // X.InterfaceC1565110qio
                public final void onRawSuccess(JSONObject jSONObject) {
                    String str2 = str;
                    if (str2 != null) {
                        iLokiReturnIpc.LIZ(str2, null, String.valueOf(jSONObject), true);
                    }
                }

                @Override // X.InterfaceC1565110qio
                public final void onSuccess(Object obj) {
                    String str2 = str;
                    if (str2 != null) {
                        iLokiReturnIpc.LIZ(str2, null, String.valueOf(obj), true);
                    }
                }

                @Override // X.InterfaceC1565110qio
                public final void onFailed(int i, String str2) {
                    String str3 = str;
                    if (str3 != null) {
                        iLokiReturnIpc.LIZ(str3, Integer.valueOf(i), str2, false);
                    }
                }

                @Override // X.InterfaceC1565110qio
                public final void onSuccess(Object obj, int i, String str2) {
                    String str3 = str;
                    if (str3 != null) {
                        iLokiReturnIpc.LIZ(str3, null, str2, true);
                    }
                }
            };
            if (Intrinsics.areEqual(type, "1282")) {
                NewConvertAreaUtils.LIZ(c146d, params, abstractC1565540qjV);
                if (str != null) {
                    iLokiReturnIpc.LIZ(str, null, "success", true);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    public final void LJFF(String uuid, String type, JSONObject params, final String str, final BdpMannorAdServiceImpl.AnonymousClass3 iLokiReturnIpc) {
        C191N c191n;
        C146D c146d;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iLokiReturnIpc, "iLokiReturnIpc");
        if (this.LIZ.containsKey(uuid) && (c191n = this.LIZ.get(uuid)) != null && (c146d = c191n.LIZ) != null && (aweme = c146d.getAweme()) != null) {
            Context context = c191n.LIZ.getContext();
            AbstractC1565540qjV abstractC1565540qjV = new AbstractC1565540qjV() { // from class: X.191M
                @Override // X.InterfaceC1565110qio
                public final void onRawSuccess(JSONObject jSONObject) {
                    String str2 = str;
                    if (str2 != null) {
                        iLokiReturnIpc.LIZ(str2, null, String.valueOf(jSONObject), true);
                    }
                }

                @Override // X.InterfaceC1565110qio
                public final void onSuccess(Object obj) {
                    String str2 = str;
                    if (str2 != null) {
                        iLokiReturnIpc.LIZ(str2, null, String.valueOf(obj), true);
                    }
                }

                @Override // X.InterfaceC1565110qio
                public final void onFailed(int i, String str2) {
                    String str3 = str;
                    if (str3 != null) {
                        iLokiReturnIpc.LIZ(str3, Integer.valueOf(i), str2, false);
                    }
                }

                @Override // X.InterfaceC1565110qio
                public final void onSuccess(Object obj, int i, String str2) {
                    String str3 = str;
                    if (str3 != null) {
                        iLokiReturnIpc.LIZ(str3, null, str2, true);
                    }
                }
            };
            if (Intrinsics.areEqual(type, "1253")) {
                int iLIZIZ = C191P.LIZIZ(aweme);
                if (iLIZIZ != 8) {
                    if (iLIZIZ == 18) {
                        C191P.LJFF(context, aweme, params);
                        if (str != null) {
                            iLokiReturnIpc.LIZ(str, null, "success", true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C191P.LIZJ(context, aweme, params);
                if (str == null) {
                    return;
                }
                iLokiReturnIpc.LIZ(str, null, "success", true);
                return;
            }
            if (!Intrinsics.areEqual(type, "1254")) {
                return;
            }
            C191O.LIZIZ(aweme, context, params, abstractC1565540qjV);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IMannorBridgeService
    public final void LJI(final Context context, String uuid, String str, String str2, String str3) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (uuid.length() != 0 && !this.LIZ.containsKey(uuid)) {
            final Aweme aweme = new Aweme();
            aweme.setAd(true);
            AwemeRawAd awemeRawAd = new AwemeRawAd();
            try {
                objCreateFailure = (AwemeAdData) GsonUtil.fromJson(str, AwemeAdData.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.man1.com42.man6", "sto1addfipc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Object obj = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            awemeRawAd.adData = (AwemeAdData) objCreateFailure;
            try {
                objCreateFailure2 = (StyleTemplate) GsonUtil.fromJson(str2, StyleTemplate.class);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.f.man1.com42.man6", "sto1addfipc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            awemeRawAd.styleTemplate = (StyleTemplate) obj;
            awemeRawAd.setLogExtra(str3);
            AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
            AwemeRawAdMigrationUtils.LIZLLL(AwemeRawAdExtensions.LIZIZ(aweme));
            this.LIZ.put(uuid, new C191N(new C146D() { // from class: X.0aBA
                @Override // X.C146D
                public final String LIZ() {
                    return null;
                }

                @Override // X.C146D
                public final Object LIZIZ() {
                    return null;
                }

                @Override // X.C146D
                public final Surface LJFF() {
                    return null;
                }

                @Override // X.C146D
                public final BaseAdFeedComponent LJI(InterfaceC944310aZW componentEnum) {
                    Intrinsics.checkNotNullParameter(componentEnum, "componentEnum");
                    return null;
                }

                @Override // X.C146D
                public final int LJII() {
                    return -1;
                }

                @Override // X.C146D
                public final String getEventType() {
                    return null;
                }

                @Override // X.C146D
                public final Fragment getFragment() {
                    return null;
                }

                @Override // X.C146D
                public final int getPageType() {
                    return -1;
                }

                @Override // X.C146D
                public final InterfaceC1564960qiZ LJ() {
                    return new InterfaceC1564960qiZ() { // from class: X.0aBB
                        @Override // X.InterfaceC1564960qiZ
                        public final void LIZ(int i) {
                        }

                        @Override // X.InterfaceC1564960qiZ
                        public final /* synthetic */ void LIZIZ() {
                        }
                    };
                }

                @Override // X.C146D
                public final C191X LJIIIZ() {
                    return C191X.LJIILIIL;
                }

                @Override // X.C146D
                public final Aweme getAweme() {
                    return aweme;
                }

                @Override // X.C146D
                public final Context getContext() {
                    return context;
                }

                @Override // X.C146D
                public final View getRootView() {
                    return new View(context);
                }

                @Override // X.C146D
                public final C21615119bm LIZLLL() {
                    C21615119bm c21615119bm = new C21615119bm();
                    c21615119bm.LIZJ(context, aweme);
                    return c21615119bm;
                }

                @Override // X.C146D
                public final Handler LJIIIIZZ(int i, Function1<? super Message, Unit> function1) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "MannorBridgeServiceImpl$storeAdDataFromIPC$dataProvider$1_getHandler");
                    return transmitHandler;
                }
            }));
        }
    }
}
