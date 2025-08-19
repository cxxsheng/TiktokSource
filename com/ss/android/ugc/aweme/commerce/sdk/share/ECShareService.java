package com.ss.android.ugc.aweme.commerce.sdk.share;

import X.C0O4A;
import X.C1027390cjW;
import X.C1034750cvO;
import X.C1034760cvP;
import X.C1034770cvQ;
import X.C1034780cvR;
import X.C1034790cvS;
import X.C1034800cvT;
import X.C1034810cvU;
import X.C1034820cvV;
import X.C1034890cvc;
import X.C1034900cvd;
import X.C1034920cvf;
import X.C550160Lb9;
import X.C603802Gz;
import X.C617090O2e;
import X.InterfaceC1034840cvX;
import X.InterfaceC20666515nA;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.model.GoodShareParam;
import com.bytedance.android.shopping.model.ProductDetailGoodShareParams;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.backflow.IShareShoppingDialog;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.ShareShoppingDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS114S1300000_24;
import kotlin.jvm.internal.ALambdaS31S2300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECShareService implements InterfaceC20666515nA {
    public static final Lazy<ECShareService> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(263));
    public final int LIZ = 2;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(265));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(269));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(270));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(264));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(268));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(267));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(271));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(266));

    public final C1034800cvT LJJIIJ() {
        return (C1034800cvT) this.LJ.getValue();
    }

    public final C1034750cvO LJJIIJZLJL() {
        return (C1034750cvO) this.LIZIZ.getValue();
    }

    public final C1034780cvR LJJIIZ() {
        return (C1034780cvR) this.LJIIIIZZ.getValue();
    }

    public final C1034770cvQ LJJIIZI() {
        return (C1034770cvQ) this.LJI.getValue();
    }

    public final C1034760cvP LJJIJ() {
        return (C1034760cvP) this.LJFF.getValue();
    }

    public final C1034810cvU LJJIJIIJI() {
        return (C1034810cvU) this.LIZJ.getValue();
    }

    public final C1034790cvS LJJIJL() {
        return (C1034790cvS) this.LIZLLL.getValue();
    }

    public final C1034820cvV LJJIJLIJ() {
        return (C1034820cvV) this.LJII.getValue();
    }

    @Override // X.InterfaceC20666515nA
    public final boolean LJ() {
        Object obj = Boolean.FALSE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_add_bcm_for_showcase", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_ENABLE_BCM_FOR_SHOWCASE", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Boolean) obj).booleanValue();
    }

    @Override // X.InterfaceC20666515nA
    public final boolean LJFF() {
        Object obj = Boolean.FALSE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_add_bcm_for_goods", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_ENABLE_BCM_FOR_GOODS", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Boolean) obj).booleanValue();
    }

    @Override // X.InterfaceC20666515nA
    public final boolean LJIIJ() {
        Object obj = Boolean.FALSE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_add_bcm_for_shop", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_ENABLE_BCM_FOR_SHOP", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Boolean) obj).booleanValue();
    }

    @Override // X.InterfaceC20666515nA
    public final boolean LJIJI() {
        Object obj = Boolean.FALSE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_add_bcm_for_video", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_ENABLE_BCM_FOR_VIDEO", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Boolean) obj).booleanValue();
    }

    @Override // X.InterfaceC20666515nA
    public final String LJIJ(int i) {
        if (i == this.LIZ) {
            return "im_share_group";
        }
        return "chat_merge";
    }

    @Override // X.InterfaceC20666515nA
    public final void LJIILLIIL(String str) {
        JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
        if (jSONObjectLJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C617090O2e.LIZ(linkedHashMap, jSONObjectLJ);
            if ((!linkedHashMap.isEmpty()) && Intrinsics.areEqual(linkedHashMap.get("is_ec_shopping"), ProfileManager.VERSION)) {
                linkedHashMap.put("user_id", ECUserService.INSTANCE.getCurrentUserId());
                linkedHashMap.put("share_type", "share_to_story");
                linkedHashMap.put("share_object", "share_to_story");
                linkedHashMap.put("share_content", "product_detail");
                linkedHashMap.put("share_action_type", "click");
                C1034890cvc c1034890cvc = new C1034890cvc();
                c1034890cvc.LIZ(linkedHashMap);
                c1034890cvc.LJI();
            }
        }
    }

    @Override // X.InterfaceC20666515nA
    public final Uri LJIIJJI(Uri uri) {
        if (uri != null) {
            try {
                String queryParameter = uri.getQueryParameter("refer");
                JSONObject jSONObjectLJ = C1027390cjW.LJ(uri.getQueryParameter("ecom_share_track_params"));
                if (Intrinsics.areEqual(queryParameter, "web") && jSONObjectLJ != null && Intrinsics.areEqual(jSONObjectLJ.optString("is_ec_shopping"), ProfileManager.VERSION)) {
                    String host = uri.getHost();
                    C603802Gz c603802Gz = new C603802Gz(uri.toString());
                    String strLJJIII = LJJIII(uri, host, jSONObjectLJ);
                    if (strLJJIII != null && host != null) {
                        int iHashCode = host.hashCode();
                        if (iHashCode != 3322092) {
                            if (iHashCode != 3599307) {
                                if (iHashCode == 93227207 && host.equals("aweme")) {
                                    c603802Gz.LIZ("ecom_share_track_params", strLJJIII);
                                } else {
                                    return uri;
                                }
                            } else if (host.equals("user")) {
                                c603802Gz.LIZ("ecom_share_track_params", strLJJIII);
                            } else {
                                return uri;
                            }
                        } else if (host.equals("live")) {
                            c603802Gz.LIZ("ecom_live_params", strLJJIII);
                        } else {
                            return uri;
                        }
                        uri = Uri.parse(c603802Gz.LIZIZ());
                        return uri;
                    }
                    return uri;
                }
                return uri;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.ecs4", "geh5shbacsc", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.ensureNotReachHere(e.getMessage());
            }
        }
        return uri;
    }

    @Override // X.InterfaceC20666515nA
    public final String LJJII(int i, String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        String strLJJ = LJJ(i, url);
        if (strLJJ != null) {
            C603802Gz c603802Gz = new C603802Gz(url);
            c603802Gz.LIZ("ecom_share_track_params", strLJJ);
            return c603802Gz.LIZIZ();
        }
        return url;
    }

    @Override // X.InterfaceC20666515nA
    public final void LJIJJ(final String eventName, Map<String, String> params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            C0O4A c0o4a = new C0O4A(eventName) { // from class: X.0cvh
                @Override // X.C0O4A
                public final void LJ() {
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(eventName);
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                }
            };
            c0o4a.LIZ(params);
            c0o4a.LJI();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.sha.ecs4", "rcome", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if (r7 != 36) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJ(int r7, java.lang.String r8) throws org.json.JSONException {
        /*
            r6 = this;
            r5 = 0
            if (r8 == 0) goto L6a
            android.net.Uri r2 = android.net.Uri.parse(r8)
            java.lang.String r0 = "meta_params"
            java.lang.String r0 = r2.getQueryParameter(r0)
            org.json.JSONObject r0 = X.C1027390cjW.LJ(r0)
            java.lang.String r3 = "ecom_share_track_params"
            if (r0 == 0) goto La4
            java.lang.String r0 = r0.optString(r3)
        L19:
            org.json.JSONObject r1 = X.C1027390cjW.LJ(r0)
            if (r1 != 0) goto L29
            java.lang.String r0 = r2.getQueryParameter(r3)
            org.json.JSONObject r1 = X.C1027390cjW.LJ(r0)
            if (r1 == 0) goto L6a
        L29:
            int r0 = r1.length()
            r4 = 1
            if (r0 <= 0) goto L6a
            java.lang.String r0 = "is_ec_shopping"
            java.lang.String r3 = r1.optString(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L6a
            if (r7 == r4) goto L84
            r0 = 11
            if (r7 == r0) goto L7f
            r0 = 16
            if (r7 == r0) goto L7a
            r0 = 29
            if (r7 == r0) goto L84
            r0 = 31
            if (r7 == r0) goto L75
            r0 = 38
            if (r7 == r0) goto L70
            r0 = 4
            if (r7 == r0) goto L7a
            r0 = 5
            if (r7 == r0) goto L75
            r0 = 20
            if (r7 == r0) goto L6b
            r0 = 21
            if (r7 == r0) goto L89
            r0 = 35
            if (r7 == r0) goto L75
            r0 = 36
            if (r7 == r0) goto L75
        L6a:
            return r5
        L6b:
            X.0cvT r0 = r6.LJJIIJ()
            goto L8d
        L70:
            X.0cvQ r0 = r6.LJJIIZI()
            goto L8d
        L75:
            X.0cvU r0 = r6.LJJIJIIJI()
            goto L8d
        L7a:
            X.0cvS r0 = r6.LJJIJL()
            goto L8d
        L7f:
            X.0cvV r0 = r6.LJJIJLIJ()
            goto L8d
        L84:
            X.0cvO r0 = r6.LJJIIJZLJL()
            goto L8d
        L89:
            X.0cvP r0 = r6.LJJIJ()
        L8d:
            if (r0 == 0) goto L6a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            org.json.JSONObject r2 = r0.LIZLLL(r2, r1)
            if (r2 == 0) goto L6a
            java.lang.String r1 = "share_object"
            java.lang.String r0 = "qr_code"
            r2.put(r1, r0)
            java.lang.String r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            return r5
        La4:
            r0 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJJ(int, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x012c  */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZ(java.lang.String r13, java.lang.String r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LIZ(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20666515nA
    public final String LJIIL(Schema schema, String shareObject, String command) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        Intrinsics.checkNotNullParameter(command, "command");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LJJIJIIJIL(schema, shareObject, command, new ALambdaS114S1300000_24(objectRef, (Ref.ObjectRef<JSONObject>) schema, (Schema) this, (ECShareService) shareObject, (String) 0));
        JSONObject jSONObject = (JSONObject) objectRef.element;
        if (jSONObject != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJJIJIL(com.ss.android.ugc.aweme.share.command.Schema r1, java.lang.String r2, java.lang.String r3) {
        /*
            int r0 = r2.hashCode()
            switch(r0) {
                case 110986: goto L28;
                case 3321850: goto L1f;
                case 101253760: goto L16;
                case 110541305: goto L9;
                default: goto L7;
            }
        L7:
            r3 = 0
        L8:
            return r3
        L9:
            java.lang.String r0 = "token"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r3 = r1.getSchema()
            return r3
        L16:
            java.lang.String r0 = "token_link"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8
            goto L7
        L1f:
            java.lang.String r0 = "link"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8
            goto L7
        L28:
            java.lang.String r0 = "pic"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJJIJIL(com.ss.android.ugc.aweme.share.command.Schema, java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // X.InterfaceC20666515nA
    public final JSONObject LJJI(Schema schema, String shareObject, String command) {
        String strOptString;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        Intrinsics.checkNotNullParameter(command, "command");
        String strLJJIJIL = LJJIJIL(schema, shareObject, command);
        if (strLJJIJIL != null) {
            Uri uri = Uri.parse(strLJJIJIL);
            String queryParameter = uri.getQueryParameter("meta_params");
            if (!StringUtilKt.isNotNullOrEmpty(queryParameter)) {
                queryParameter = null;
            }
            JSONObject jSONObjectLJ = C1027390cjW.LJ(queryParameter);
            if (jSONObjectLJ != null) {
                strOptString = jSONObjectLJ.optString("ecom_share_track_params");
            } else {
                strOptString = null;
            }
            JSONObject jSONObjectLJ2 = C1027390cjW.LJ(strOptString);
            if (jSONObjectLJ2 != null && Intrinsics.areEqual(jSONObjectLJ2.optString("is_ec_shopping"), ProfileManager.VERSION)) {
                return jSONObjectLJ2;
            }
            JSONObject jSONObjectLJ3 = C1027390cjW.LJ(uri.getQueryParameter("ecom_share_track_params"));
            if (jSONObjectLJ3 != null && Intrinsics.areEqual(jSONObjectLJ3.optString("is_ec_shopping"), ProfileManager.VERSION)) {
                return jSONObjectLJ3;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(java.lang.Object r7, java.lang.String r8, java.lang.String r9) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r4 = "1"
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.feed.model.Aweme     // Catch: org.json.JSONException -> Lad
            r1 = 1
            if (r0 == 0) goto L12
            X.0cvO r0 = r6.LJJIIJZLJL()     // Catch: org.json.JSONException -> Lad
            goto L6d
        L12:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.profile.model.User     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L1b
            X.0cvS r0 = r6.LJJIJL()     // Catch: org.json.JSONException -> Lad
            goto L6d
        L1b:
            boolean r0 = r7 instanceof android.os.Bundle     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L24
            X.0cvT r0 = r6.LJJIIJ()     // Catch: org.json.JSONException -> Lad
            goto L6d
        L24:
            boolean r0 = r7 instanceof com.bytedance.android.shopping.model.GoodShareParam     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L5a
            r0 = r7
            com.bytedance.android.shopping.model.GoodShareParam r0 = (com.bytedance.android.shopping.model.GoodShareParam) r0     // Catch: org.json.JSONException -> Lad
            java.lang.String r0 = r0.getShopId()     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L39
            int r0 = r0.length()     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L39
            r0 = 0
            goto L3a
        L39:
            r0 = 1
        L3a:
            if (r0 != 0) goto L41
            X.0cvQ r0 = r6.LJJIIZI()     // Catch: org.json.JSONException -> Lad
            goto L6d
        L41:
            r0 = r7
            com.bytedance.android.shopping.model.GoodShareParam r0 = (com.bytedance.android.shopping.model.GoodShareParam) r0     // Catch: org.json.JSONException -> Lad
            java.lang.String r0 = r0.getAuthorId()     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L52
            int r0 = r0.length()     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L52
            r0 = 0
            goto L53
        L52:
            r0 = 1
        L53:
            if (r0 != 0) goto L6c
            X.0cvP r0 = r6.LJJIJ()     // Catch: org.json.JSONException -> Lad
            goto L6d
        L5a:
            boolean r0 = r7 instanceof com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L63
            X.0cvV r0 = r6.LJJIJLIJ()     // Catch: org.json.JSONException -> Lad
            goto L6d
        L63:
            boolean r0 = r7 instanceof org.json.JSONObject     // Catch: org.json.JSONException -> Lad
            if (r0 == 0) goto L6c
            X.0cvR r0 = r6.LJJIIZ()     // Catch: org.json.JSONException -> Lad
            goto L6d
        L6c:
            r0 = r5
        L6d:
            if (r0 == 0) goto Lba
            org.json.JSONObject r3 = r0.LJFF(r7)     // Catch: org.json.JSONException -> Lad
            if (r3 == 0) goto Lba
            int r0 = r3.length()     // Catch: org.json.JSONException -> Lad
            if (r0 > 0) goto L7c
            r1 = 0
        L7c:
            if (r1 != 0) goto L7f
            r3 = r5
        L7f:
            if (r3 == 0) goto Lba
            java.lang.String r0 = "is_ec_shopping"
            r3.put(r0, r4)     // Catch: org.json.JSONException -> Lad
            if (r8 == 0) goto L8d
            java.lang.String r0 = "share_action_type"
            r3.put(r0, r8)     // Catch: org.json.JSONException -> Lad
        L8d:
            if (r9 == 0) goto L94
            java.lang.String r0 = "enter_from"
            r3.put(r0, r9)     // Catch: org.json.JSONException -> Lad
        L94:
            java.lang.String r1 = "from_user_id"
            com.bytedance.android.ec.sdk.helper.ECUserService r2 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE     // Catch: org.json.JSONException -> Lad
            java.lang.String r0 = r2.getCurrentUserId()     // Catch: org.json.JSONException -> Lad
            r3.put(r1, r0)     // Catch: org.json.JSONException -> Lad
            java.lang.String r1 = "secuid"
            java.lang.String r0 = r2.getCurrentSecUserId()     // Catch: org.json.JSONException -> Lad
            r3.put(r1, r0)     // Catch: org.json.JSONException -> Lad
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: org.json.JSONException -> Lad
            return r0
        Lad:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.sha.ecs4"
            java.lang.String r0 = "geshpost"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        Lba:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LIZLLL(java.lang.Object, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x009a, code lost:
    
        if (r8 != 36) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e8  */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(int r8, java.lang.String r9, java.util.Map r10) {
        /*
            r7 = this;
            r2 = 1
            java.lang.String r4 = "1"
            java.lang.String r5 = "is_ec_shopping"
            r1 = 0
            if (r9 == 0) goto Lbe
            android.net.Uri r6 = android.net.Uri.parse(r9)
            java.lang.String r0 = "meta_params"
            java.lang.String r0 = r6.getQueryParameter(r0)
            org.json.JSONObject r0 = X.C1027390cjW.LJ(r0)
            java.lang.String r3 = "ecom_share_track_params"
            if (r0 == 0) goto L1e
            java.lang.String r1 = r0.optString(r3)
        L1e:
            org.json.JSONObject r1 = X.C1027390cjW.LJ(r1)
            if (r1 != 0) goto L48
            java.lang.String r0 = r6.getQueryParameter(r3)
            org.json.JSONObject r1 = X.C1027390cjW.LJ(r0)
            if (r1 != 0) goto L48
            java.lang.String r0 = "activity_info"
            java.lang.String r0 = r6.getQueryParameter(r0)
            if (r0 == 0) goto Lbe
            org.json.JSONObject r0 = X.C1027390cjW.LJ(r0)
            if (r0 == 0) goto Lbe
            java.lang.String r0 = r0.optString(r3)
            if (r0 == 0) goto Lbe
            org.json.JSONObject r1 = X.C1027390cjW.LJ(r0)
            if (r1 == 0) goto Lbe
        L48:
            int r0 = r1.length()
            if (r0 <= 0) goto Lbe
            java.lang.String r0 = r1.optString(r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto Lbe
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            X.C617090O2e.LIZ(r3, r1)
            java.lang.Object r0 = r3.get(r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto Lbe
            if (r9 == 0) goto L9c
            if (r8 == r2) goto Ldd
            r0 = 11
            if (r8 == r0) goto Ld8
            r0 = 16
            if (r8 == r0) goto Ld3
            r0 = 29
            if (r8 == r0) goto Ldd
            r0 = 31
            if (r8 == r0) goto Lce
            r0 = 38
            if (r8 == r0) goto Lc9
            r0 = 60
            if (r8 == r0) goto Lc4
            r0 = 4
            if (r8 == r0) goto Ld3
            r0 = 5
            if (r8 == r0) goto Lce
            r0 = 20
            if (r8 == r0) goto Lbf
            r0 = 21
            if (r8 == r0) goto Le2
            r0 = 35
            if (r8 == r0) goto Lce
            r0 = 36
            if (r8 == r0) goto Lce
        L9c:
            com.bytedance.android.ec.sdk.helper.ECUserService r0 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE
            java.lang.String r1 = r0.getCurrentUserId()
            java.lang.String r0 = "user_id"
            r3.put(r0, r1)
            java.lang.String r1 = "share_object"
            java.lang.String r0 = "qr_code"
            r3.put(r1, r0)
            if (r10 == 0) goto Lb3
            r3.putAll(r10)
        Lb3:
            X.0cvd r0 = new X.0cvd
            r0.<init>()
            r0.LIZ(r3)
            r0.LJI()
        Lbe:
            return
        Lbf:
            X.0cvT r2 = r7.LJJIIJ()
            goto Le6
        Lc4:
            X.0cvR r2 = r7.LJJIIZ()
            goto Le6
        Lc9:
            X.0cvQ r2 = r7.LJJIIZI()
            goto Le6
        Lce:
            X.0cvU r2 = r7.LJJIJIIJI()
            goto Le6
        Ld3:
            X.0cvS r2 = r7.LJJIJL()
            goto Le6
        Ld8:
            X.0cvV r2 = r7.LJJIJLIJ()
            goto Le6
        Ldd:
            X.0cvO r2 = r7.LJJIIJZLJL()
            goto Le6
        Le2:
            X.0cvP r2 = r7.LJJIJ()
        Le6:
            if (r2 == 0) goto L9c
            android.net.Uri r1 = android.net.Uri.parse(r9)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Map r0 = r2.LIZIZ(r1)
            if (r0 == 0) goto L9c
            r3.putAll(r0)
            goto L9c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJIL(int, java.lang.String, java.util.Map):void");
    }

    public final String LJJIII(Uri uri, String str, JSONObject jSONObject) throws JSONException {
        String strLIZ;
        String strLIZ2;
        JSONObject jSONObject2 = new JSONObject();
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3322092) {
                if (iHashCode != 3599307) {
                    if (iHashCode == 93227207 && str.equals("aweme")) {
                        C1034750cvO c1034750cvOLJJIIJZLJL = LJJIIJZLJL();
                        c1034750cvOLJJIIJZLJL.getClass();
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        jSONObject2.put("share_content", c1034750cvOLJJIIJZLJL.LIZ);
                        String lastPathSegment = uri.getLastPathSegment();
                        if (lastPathSegment != null) {
                            jSONObject2.put("video_id", lastPathSegment);
                        }
                    }
                    return null;
                }
                if (str.equals("user")) {
                    C1034790cvS c1034790cvSLJJIJL = LJJIJL();
                    c1034790cvSLJJIJL.getClass();
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    jSONObject2.put("share_content", c1034790cvSLJJIJL.LIZ);
                    String lastPathSegment2 = uri.getLastPathSegment();
                    if (lastPathSegment2 != null) {
                        jSONObject2.put("author_id", lastPathSegment2);
                    }
                }
                return null;
            }
            if (str.equals("live")) {
                C1034810cvU c1034810cvULJJIJIIJI = LJJIJIIJI();
                c1034810cvULJJIJIIJI.getClass();
                Intrinsics.checkNotNullParameter(uri, "uri");
                jSONObject2.put("share_content", c1034810cvULJJIJIIJI.LIZ);
                String queryParameter = uri.getQueryParameter("room_id");
                if (StringUtilKt.isNotNullOrEmpty(queryParameter) && queryParameter != null) {
                    jSONObject2.put("live_id", queryParameter);
                }
                String queryParameter2 = uri.getQueryParameter("user_id");
                if (StringUtilKt.isNotNullOrEmpty(queryParameter2) && queryParameter2 != null) {
                    jSONObject2.put("author_id", queryParameter2);
                }
            }
            return null;
        }
        String strOptString = jSONObject.optString("share_previous_page");
        if (strOptString != null && (strLIZ2 = C550160Lb9.LIZ(strOptString)) != null) {
            jSONObject2.put("share_previous_page", strLIZ2);
        }
        String strOptString2 = jSONObject.optString("share_id");
        if (strOptString2 != null && (strLIZ = C550160Lb9.LIZ(strOptString2)) != null) {
            jSONObject2.put("share_id", strLIZ);
        }
        jSONObject2.put("is_ec_shopping", ProfileManager.VERSION);
        jSONObject2.put("share_object", "copy");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
    }

    @Override // X.InterfaceC20666515nA
    public final void reportECShareClick(Object obj, String str, String str2) {
        InterfaceC1034840cvX interfaceC1034840cvXLJJIIZ;
        Map<String, String> mapLJII;
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Aweme) {
                interfaceC1034840cvXLJJIIZ = LJJIIJZLJL();
            } else if (obj instanceof User) {
                interfaceC1034840cvXLJJIIZ = LJJIJL();
            } else if (obj instanceof GoodShareParam) {
                String shopId = ((GoodShareParam) obj).getShopId();
                if (shopId != null && shopId.length() != 0) {
                    interfaceC1034840cvXLJJIIZ = LJJIIZI();
                } else {
                    String authorId = ((GoodShareParam) obj).getAuthorId();
                    if (authorId != null && authorId.length() != 0) {
                        interfaceC1034840cvXLJJIIZ = LJJIJ();
                    } else {
                        return;
                    }
                }
            } else if ((obj instanceof Bundle) || (obj instanceof ProductDetailGoodShareParams)) {
                interfaceC1034840cvXLJJIIZ = LJJIIJ();
            } else if (obj instanceof JSONObject) {
                interfaceC1034840cvXLJJIIZ = LJJIIZ();
            } else {
                return;
            }
            if (interfaceC1034840cvXLJJIIZ != null && (mapLJII = interfaceC1034840cvXLJJIIZ.LJII(obj)) != null && (!mapLJII.isEmpty())) {
                ECUserService eCUserService = ECUserService.INSTANCE;
                mapLJII.put("user_id", eCUserService.getCurrentUserId());
                mapLJII.put("secuid", eCUserService.getCurrentSecUserId());
                if (str2 != null) {
                    mapLJII.put("enter_from", str2);
                }
                if (str != null) {
                    mapLJII.put("share_action_type", str);
                }
                C1034920cvf c1034920cvf = new C1034920cvf();
                c1034920cvf.LIZ(mapLJII);
                c1034920cvf.LJI();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.ecs4", "recshcl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC20666515nA
    public final void LJIILJJIL(Schema schema, String shareObject, String command, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        Intrinsics.checkNotNullParameter(command, "command");
        LJJIJIIJIL(schema, shareObject, command, new ALambdaS114S1300000_24(schema, (Schema) this, (ECShareService) shareObject, (String) map, (Map<String, String>) 1));
    }

    @Override // X.InterfaceC20666515nA
    public final void LJIIZILJ(Schema schema, String shareObject, String command, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        Intrinsics.checkNotNullParameter(command, "command");
        LJJIJIIJIL(schema, shareObject, command, new ALambdaS114S1300000_24(schema, (Schema) this, (ECShareService) shareObject, (String) map, (Map<String, String>) 2));
    }

    public static void LJJIJIIJIL(Schema schema, String str, String str2, Function2 function2) {
        String queryParameter;
        JSONObject jSONObjectLJ;
        String strOptString;
        String strLJJIJIL = LJJIJIL(schema, str, str2);
        if (strLJJIJIL != null) {
            Uri uri = Uri.parse(strLJJIJIL);
            String queryParameter2 = uri.getQueryParameter("meta_params");
            String strOptString2 = null;
            if (!StringUtilKt.isNotNullOrEmpty(queryParameter2)) {
                queryParameter2 = null;
            }
            JSONObject jSONObjectLJ2 = C1027390cjW.LJ(queryParameter2);
            if (jSONObjectLJ2 != null) {
                strOptString2 = jSONObjectLJ2.optString("ecom_share_track_params");
            }
            JSONObject jSONObjectLJ3 = C1027390cjW.LJ(strOptString2);
            if ((jSONObjectLJ3 != null && Intrinsics.areEqual(jSONObjectLJ3.optString("is_ec_shopping"), ProfileManager.VERSION)) || (((jSONObjectLJ3 = C1027390cjW.LJ(uri.getQueryParameter("ecom_share_track_params"))) != null && Intrinsics.areEqual(jSONObjectLJ3.optString("is_ec_shopping"), ProfileManager.VERSION)) || ((queryParameter = uri.getQueryParameter("activity_info")) != null && (jSONObjectLJ = C1027390cjW.LJ(queryParameter)) != null && (strOptString = jSONObjectLJ.optString("ecom_share_track_params")) != null && (jSONObjectLJ3 = C1027390cjW.LJ(strOptString)) != null && Intrinsics.areEqual(jSONObjectLJ3.optString("is_ec_shopping"), ProfileManager.VERSION)))) {
                function2.invoke(strLJJIJIL, jSONObjectLJ3);
            }
        }
    }

    @Override // X.InterfaceC20666515nA
    public final void LIZJ(String shareContent, String shareObject, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("share_content", shareContent);
        linkedHashMap.put("share_object", shareObject);
        linkedHashMap.put("share_type", shareObject);
        linkedHashMap.put("user_id", ECUserService.INSTANCE.getCurrentUserId());
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (StringUtilKt.isNotNullOrEmpty(next) && !linkedHashMap.containsKey(next)) {
                        try {
                            String strOptString = jSONObject.optString(next, "");
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            linkedHashMap.put(next, strOptString);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.sha.ecs4", "recshbac", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
            String strOptString2 = jSONObject.optString("enter_from");
            if (strOptString2 != null) {
                linkedHashMap.put("share_previous_page", strOptString2);
            }
        }
        if (z) {
            C1034890cvc c1034890cvc = new C1034890cvc();
            c1034890cvc.LIZ(linkedHashMap);
            c1034890cvc.LJI();
        } else {
            C1034900cvd c1034900cvd = new C1034900cvd();
            c1034900cvd.LIZ(linkedHashMap);
            c1034900cvd.LJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2 A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:3:0x0016, B:6:0x001d, B:9:0x0031, B:11:0x0037, B:13:0x003d, B:15:0x0043, B:17:0x004b, B:19:0x0053, B:21:0x005d, B:23:0x0063, B:25:0x0069, B:26:0x006c, B:28:0x0074, B:30:0x007a, B:32:0x0084, B:33:0x0087, B:35:0x008d, B:40:0x009a, B:41:0x00a0, B:44:0x00b4, B:50:0x00c8, B:51:0x00cb, B:49:0x00c2, B:52:0x00de), top: B:57:0x0016 }] */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILIIL(com.ss.android.ugc.aweme.share.command.Schema r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r6 = "entrance_info"
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "shareObject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "command"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = LJJIJIL(r9, r11, r12)     // Catch: java.lang.Exception -> Le3
            if (r0 != 0) goto L1d
            return r10
        L1d:
            X.02Gz r4 = new X.02Gz     // Catch: java.lang.Exception -> Le3
            r4.<init>(r10)     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = "pic"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)     // Catch: java.lang.Exception -> Le3
            r3 = 20
            r2 = 1
            java.lang.String r5 = "meta_params"
            java.lang.String r1 = "bcm"
            if (r0 == 0) goto L6c
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r12)     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto L6c
            int r0 = r9.getSchemaType()     // Catch: java.lang.Exception -> Le3
            if (r0 == r2) goto L53
            int r0 = r9.getSchemaType()     // Catch: java.lang.Exception -> Le3
            if (r0 == r3) goto L53
            int r7 = r9.getSchemaType()     // Catch: java.lang.Exception -> Le3
            r0 = 21
            if (r7 == r0) goto L53
            int r7 = r9.getSchemaType()     // Catch: java.lang.Exception -> Le3
            r0 = 38
            if (r7 != r0) goto L6c
        L53:
            android.net.Uri r0 = android.net.Uri.parse(r12)     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = r0.getQueryParameter(r5)     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto L6c
            org.json.JSONObject r0 = X.C1027390cjW.LJ(r0)     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.optString(r1)     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto L6c
            r4.LIZ(r1, r0)     // Catch: java.lang.Exception -> Le3
        L6c:
            java.lang.String r0 = "link"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto L87
            int r0 = r9.getSchemaType()     // Catch: java.lang.Exception -> Le3
            if (r0 != r2) goto L87
            android.net.Uri r0 = android.net.Uri.parse(r12)     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = r0.getQueryParameter(r1)     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto L87
            r4.LIZ(r1, r0)     // Catch: java.lang.Exception -> Le3
        L87:
            java.lang.String r2 = r8.LJIIL(r9, r11, r12)     // Catch: java.lang.Exception -> Le3
            if (r2 == 0) goto Lde
            int r1 = r9.getSchemaType()     // Catch: java.lang.Exception -> Le3
            r0 = 5
            if (r1 == r0) goto Lc2
            if (r1 == r3) goto La0
            r0 = 31
            if (r1 == r0) goto Lc2
            java.lang.String r0 = "ecom_share_track_params"
            r4.LIZ(r0, r2)     // Catch: java.lang.Exception -> Le3
            goto Lde
        La0:
            android.net.Uri r0 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = r0.getQueryParameter(r5)     // Catch: java.lang.Exception -> Le3
            org.json.JSONObject r3 = X.C1027390cjW.LJ(r0)     // Catch: java.lang.Exception -> Le3
            org.json.JSONObject r2 = X.C1027390cjW.LJ(r2)     // Catch: java.lang.Exception -> Le3
            if (r3 == 0) goto Lde
            if (r2 == 0) goto Lde
            java.lang.String r1 = r3.optString(r6)     // Catch: java.lang.Exception -> Le3
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r1)     // Catch: java.lang.Exception -> Le3
            if (r0 != 0) goto Lbf
            r1 = 0
        Lbf:
            if (r1 == 0) goto Lcb
            goto Lc8
        Lc2:
            java.lang.String r0 = "ecom_live_params"
            r4.LIZ(r0, r2)     // Catch: java.lang.Exception -> Le3
            goto Lde
        Lc8:
            X.C617090O2e.LIZJ(r1, r2)     // Catch: java.lang.Exception -> Le3
        Lcb:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> Le3
            r3.put(r6, r0)     // Catch: java.lang.Exception -> Le3
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Le3
            r4.LIZ(r5, r1)     // Catch: java.lang.Exception -> Le3
        Lde:
            java.lang.String r0 = r4.LIZIZ()     // Catch: java.lang.Exception -> Le3
            return r0
        Le3:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.sha.ecs4"
            java.lang.String r2 = "geshbacsc"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJIILIIL(com.ss.android.ugc.aweme.share.command.Schema, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJIFFI(int r7, java.lang.String r8, java.lang.String r9, java.lang.Long r10) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r4 = "1"
            java.lang.String r0 = "shareContentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = 0
            int r0 = r9.hashCode()     // Catch: java.lang.Exception -> L93
            switch(r0) {
                case -425218655: goto L5e;
                case -338391123: goto L51;
                case -249272528: goto L44;
                case 117588: goto L37;
                case 3322092: goto L2a;
                case 3529462: goto L1d;
                case 112202875: goto L10;
                default: goto Lf;
            }     // Catch: java.lang.Exception -> L93
        Lf:
            goto L6b
        L10:
            java.lang.String r0 = "video"
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L6b
            X.0cvO r0 = r6.LJJIIJZLJL()     // Catch: java.lang.Exception -> L93
            goto L6c
        L1d:
            java.lang.String r0 = "shop"
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L6b
            X.0cvQ r0 = r6.LJJIIZI()     // Catch: java.lang.Exception -> L93
            goto L6c
        L2a:
            java.lang.String r0 = "live"
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L6b
            X.0cvU r0 = r6.LJJIJIIJI()     // Catch: java.lang.Exception -> L93
            goto L6c
        L37:
            java.lang.String r0 = "web"
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L6b
            X.0cvV r0 = r6.LJJIJLIJ()     // Catch: java.lang.Exception -> L93
            goto L6c
        L44:
            java.lang.String r0 = "personal_detail"
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L6b
            X.0cvS r0 = r6.LJJIJL()     // Catch: java.lang.Exception -> L93
            goto L6c
        L51:
            java.lang.String r0 = "showcase"
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L6b
            X.0cvP r0 = r6.LJJIJ()     // Catch: java.lang.Exception -> L93
            goto L6c
        L5e:
            java.lang.String r0 = "product_detail"
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L93
            if (r0 == 0) goto L6b
            X.0cvT r0 = r6.LJJIIJ()     // Catch: java.lang.Exception -> L93
            goto L6c
        L6b:
            r0 = r5
        L6c:
            if (r0 == 0) goto La4
            org.json.JSONObject r2 = r0.LIZJ(r8)     // Catch: java.lang.Exception -> L93
            if (r2 == 0) goto La4
            java.lang.String r0 = "is_ec_shopping"
            r2.put(r0, r4)     // Catch: java.lang.Exception -> L93
            java.lang.String r1 = "share_object"
            java.lang.String r0 = "chat_merge"
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L93
            java.lang.String r1 = "share_type"
            java.lang.String r0 = r6.LJIJ(r7)     // Catch: java.lang.Exception -> L93
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L93
            java.lang.String r0 = "from_user_id"
            r2.put(r0, r10)     // Catch: java.lang.Exception -> L93
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> L93
            return r0
        L93:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.sha.ecs4"
            java.lang.String r0 = "geshcha3bacp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            java.lang.String r0 = r3.getMessage()
            com.bytedance.article.common.monitor.stack.ExceptionMonitor.ensureNotReachHere(r0)
        La4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJJIFFI(int, java.lang.String, java.lang.String, java.lang.Long):java.lang.String");
    }

    @Override // X.InterfaceC20666515nA
    public final void reportAnchorV4ShareClick(Object obj, String str, String str2, Boolean bool) {
        InterfaceC1034840cvX interfaceC1034840cvXLJJIIJ;
        Map<String, String> mapLJII;
        String str3;
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Aweme) {
                interfaceC1034840cvXLJJIIJ = LJJIIJZLJL();
            } else if (obj instanceof User) {
                interfaceC1034840cvXLJJIIJ = LJJIJL();
            } else if (obj instanceof GoodShareParam) {
                String shopId = ((GoodShareParam) obj).getShopId();
                if (shopId != null && shopId.length() != 0) {
                    interfaceC1034840cvXLJJIIJ = LJJIIZI();
                } else {
                    String authorId = ((GoodShareParam) obj).getAuthorId();
                    if (authorId != null && authorId.length() != 0) {
                        interfaceC1034840cvXLJJIIJ = LJJIJ();
                    } else {
                        return;
                    }
                }
            } else if ((obj instanceof Bundle) || (obj instanceof ProductDetailGoodShareParams)) {
                interfaceC1034840cvXLJJIIJ = LJJIIJ();
            } else {
                return;
            }
            if (interfaceC1034840cvXLJJIIJ != null && (mapLJII = interfaceC1034840cvXLJJIIJ.LJII(obj)) != null && (!mapLJII.isEmpty())) {
                ECUserService eCUserService = ECUserService.INSTANCE;
                mapLJII.put("user_id", eCUserService.getCurrentUserId());
                mapLJII.put("secuid", eCUserService.getCurrentSecUserId());
                if (str2 != null) {
                    mapLJII.put("enter_from", str2);
                }
                if (str != null) {
                    mapLJII.put("share_action_type", str);
                }
                if (bool != null) {
                    if (bool.booleanValue()) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    mapLJII.put("share_with_head", str3);
                }
                C1034920cvf c1034920cvf = new C1034920cvf();
                c1034920cvf.LIZ(mapLJII);
                c1034920cvf.LJI();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.ecs4", "rancv4shcl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[Catch: Exception -> 0x010f, TryCatch #0 {Exception -> 0x010f, blocks: (B:3:0x0010, B:5:0x0016, B:7:0x0027, B:10:0x0035, B:14:0x003f, B:16:0x0047, B:33:0x008c, B:35:0x0092, B:17:0x004c, B:19:0x0052, B:20:0x0057, B:22:0x005f, B:23:0x0064, B:25:0x006c, B:26:0x0071, B:28:0x0079, B:29:0x007e, B:31:0x0086, B:36:0x0095, B:39:0x009d, B:41:0x00a9, B:42:0x00ae, B:44:0x00ba, B:46:0x00c1, B:47:0x00c4, B:51:0x00db, B:53:0x00df, B:58:0x0102, B:54:0x00f0, B:57:0x00ff), top: B:64:0x0010 }] */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LIZIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC20666515nA
    public final IShareShoppingDialog LJIILL(Context context, Schema schema, String type, String tag, String command) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        return new ShareShoppingDialog(context, schema, type, tag, command);
    }

    @Override // X.InterfaceC20666515nA
    public final void LJII(Schema schema, String shareObject, String command, Map<String, String> map, String clipStr) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(clipStr, "clipStr");
        LJJIJIIJIL(schema, shareObject, command, new ALambdaS31S2300000_24(schema, (Schema) this, (ECShareService) shareObject, (String) map, (Map<String, String>) clipStr, (String) 0));
    }

    @Override // X.InterfaceC20666515nA
    public final String LJIIIZ(int i, Long l, String url, String str, String shareContentType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
        try {
            C603802Gz c603802Gz = new C603802Gz(url);
            JSONObject jSONObjectLJ = C1027390cjW.LJ(LJJIFFI(i, str, shareContentType, l));
            if (jSONObjectLJ != null) {
                String str2 = (String) ((LinkedHashMap) c603802Gz.LIZIZ).get("ecom_share_track_params");
                if (str2 != null) {
                    C617090O2e.LIZJ(str2, jSONObjectLJ);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                c603802Gz.LIZ("ecom_share_track_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            return c603802Gz.LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.ecs4", "geshcha3bacsc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return url;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r4 = this;
            java.lang.String r0 = "shareContentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "conversationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            org.json.JSONObject r0 = X.C1027390cjW.LJ(r6)
            X.C617090O2e.LIZ(r1, r0)
            boolean r0 = r1.isEmpty()
            r3 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld4
            java.lang.String r0 = "is_ec_shopping"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Ld4
            if (r3 == 0) goto Ld4
            int r0 = r7.hashCode()
            switch(r0) {
                case -425218655: goto L6d;
                case -338391123: goto L7a;
                case -249272528: goto L87;
                case 117588: goto L94;
                case 3322092: goto La1;
                case 3529462: goto Lae;
                case 112202875: goto Lbb;
                default: goto L36;
            }
        L36:
            if (r8 == 0) goto L3d
            java.lang.String r0 = "enter_from"
            r1.put(r0, r8)
        L3d:
            com.bytedance.android.ec.sdk.helper.ECUserService r0 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE
            java.lang.String r2 = r0.getCurrentUserId()
            java.lang.String r0 = "user_id"
            r1.put(r0, r2)
            java.lang.String r2 = "share_object"
            java.lang.String r0 = "chat_merge"
            r1.put(r2, r0)
            int r0 = r4.LIZ
            if (r5 != r0) goto L58
            java.lang.String r0 = "im_group_id"
            r1.put(r0, r9)
        L58:
            java.lang.String r2 = r4.LJIJ(r5)
            java.lang.String r0 = "share_type"
            r1.put(r0, r2)
            X.0cvZ r0 = new X.0cvZ
            r0.<init>()
            r0.LIZ(r1)
            r0.LJI()
            return
        L6d:
            java.lang.String r0 = "product_detail"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvT r0 = r4.LJJIIJ()
            goto Lc7
        L7a:
            java.lang.String r0 = "showcase"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvP r0 = r4.LJJIJ()
            goto Lc7
        L87:
            java.lang.String r0 = "personal_detail"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvS r0 = r4.LJJIJL()
            goto Lc7
        L94:
            java.lang.String r0 = "web"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvV r0 = r4.LJJIJLIJ()
            goto Lc7
        La1:
            java.lang.String r0 = "live"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvU r0 = r4.LJJIJIIJI()
            goto Lc7
        Lae:
            java.lang.String r0 = "shop"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvQ r0 = r4.LJJIIZI()
            goto Lc7
        Lbb:
            java.lang.String r0 = "video"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvO r0 = r4.LJJIIJZLJL()
        Lc7:
            if (r0 == 0) goto L36
            java.util.Map r0 = r0.LJIIIZ(r1)
            if (r0 == 0) goto L36
            r1.putAll(r0)
            goto L36
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJI(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r4 = this;
            java.lang.String r0 = "shareContentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "conversationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            org.json.JSONObject r0 = X.C1027390cjW.LJ(r6)
            X.C617090O2e.LIZ(r1, r0)
            boolean r0 = r1.isEmpty()
            r3 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld4
            java.lang.String r0 = "is_ec_shopping"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Ld4
            if (r3 == 0) goto Ld4
            int r0 = r7.hashCode()
            switch(r0) {
                case -425218655: goto L6d;
                case -338391123: goto L7a;
                case -249272528: goto L87;
                case 117588: goto L94;
                case 3322092: goto La1;
                case 3529462: goto Lae;
                case 112202875: goto Lbb;
                default: goto L36;
            }
        L36:
            if (r8 == 0) goto L3d
            java.lang.String r0 = "enter_from"
            r1.put(r0, r8)
        L3d:
            com.bytedance.android.ec.sdk.helper.ECUserService r0 = com.bytedance.android.ec.sdk.helper.ECUserService.INSTANCE
            java.lang.String r2 = r0.getCurrentUserId()
            java.lang.String r0 = "user_id"
            r1.put(r0, r2)
            java.lang.String r2 = "share_object"
            java.lang.String r0 = "chat_merge"
            r1.put(r2, r0)
            int r0 = r4.LIZ
            if (r5 != r0) goto L58
            java.lang.String r0 = "im_group_id"
            r1.put(r0, r9)
        L58:
            java.lang.String r2 = r4.LJIJ(r5)
            java.lang.String r0 = "share_type"
            r1.put(r0, r2)
            X.0cvc r0 = new X.0cvc
            r0.<init>()
            r0.LIZ(r1)
            r0.LJI()
            return
        L6d:
            java.lang.String r0 = "product_detail"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvT r0 = r4.LJJIIJ()
            goto Lc7
        L7a:
            java.lang.String r0 = "showcase"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvP r0 = r4.LJJIJ()
            goto Lc7
        L87:
            java.lang.String r0 = "personal_detail"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvS r0 = r4.LJJIJL()
            goto Lc7
        L94:
            java.lang.String r0 = "web"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvV r0 = r4.LJJIJLIJ()
            goto Lc7
        La1:
            java.lang.String r0 = "live"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvU r0 = r4.LJJIJIIJI()
            goto Lc7
        Lae:
            java.lang.String r0 = "shop"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvQ r0 = r4.LJJIIZI()
            goto Lc7
        Lbb:
            java.lang.String r0 = "video"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L36
            X.0cvO r0 = r4.LJJIIJZLJL()
        Lc7:
            if (r0 == 0) goto L36
            java.util.Map r0 = r0.LJIIIZ(r1)
            if (r0 == 0) goto L36
            r1.putAll(r0)
            goto L36
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJIJJLI(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f A[Catch: Exception -> 0x013a, TryCatch #0 {Exception -> 0x013a, blocks: (B:3:0x0017, B:5:0x001d, B:7:0x002e, B:12:0x0040, B:13:0x0043, B:17:0x0052, B:19:0x005a, B:36:0x009f, B:38:0x00a5, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:25:0x0072, B:26:0x0077, B:28:0x007f, B:29:0x0084, B:31:0x008c, B:32:0x0091, B:34:0x0099, B:39:0x00a8, B:42:0x00b0, B:44:0x00bc, B:45:0x00c1, B:47:0x00cd, B:48:0x00d2, B:50:0x00e2, B:51:0x00e6, B:53:0x00ec, B:55:0x00fc, B:58:0x0106, B:59:0x010e, B:60:0x011a, B:62:0x011e, B:63:0x012d), top: B:69:0x0017 }] */
    @Override // X.InterfaceC20666515nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r14) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.ECShareService.LJIIIIZZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List):void");
    }
}
