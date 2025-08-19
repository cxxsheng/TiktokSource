package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_adInfo {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0pLv
            public IBridgeMethod.Access a;

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "adInfo";
            }

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.a = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                String bid;
                IBridgeMethod.Access access;
                BulletContext bulletContext;
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                IBulletContainer iBulletContainer = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
                if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
                    bid = bulletContext.getBid();
                } else {
                    bid = null;
                }
                if (Intrinsics.areEqual(bid, "default_bid")) {
                    access = IBridgeMethod.Access.PUBLIC;
                } else {
                    access = IBridgeMethod.Access.PROTECT;
                }
                this.a = access;
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
                ISchemaData schemaData;
                List<? extends String> value;
                Object objCreateFailure;
                Aweme awemeLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ;
                Long adId;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                BulletContext bulletContext = (BulletContext) getContextProviderFactory().provideInstance(BulletContext.class);
                List<String> urlList = null;
                if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null && (value = new C1512050pLE(schemaData, "packages", null).getValue()) != null) {
                    if (value.contains("sif")) {
                        new C1512560pM3(getContextProviderFactory()).LIZIZ(params, new InterfaceC1506690pCa() { // from class: X.0pCb
                            @Override // X.InterfaceC1506690pCa
                            public final void onRawSuccess(JSONObject jSONObject) {
                                iReturn.onRawSuccess(jSONObject);
                            }

                            @Override // X.InterfaceC1506690pCa
                            public final void onSuccess(Object obj) {
                                iReturn.onSuccess(obj);
                            }

                            @Override // X.InterfaceC1506690pCa
                            public final void onFailed(int i, String str) {
                                iReturn.onFailed(i, str);
                            }
                        });
                        return;
                    }
                    if (!value.isEmpty()) {
                        C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
                        if (value.contains("package_rifle_ad")) {
                            new C1514870pPm(getContextProviderFactory()).handle(params, new BaseBridgeMethod.IReturn() { // from class: X.0pOU
                                @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
                                public final void onSuccess(Object obj) {
                                    iReturn.onSuccess(obj);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
                                @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onRawSuccess(org.json.JSONObject r9) {
                                    /*
                                        r8 = this;
                                        java.lang.String r5 = "open_time"
                                        r7 = 0
                                        if (r9 == 0) goto L1a
                                        java.lang.String r0 = "cid"
                                        java.lang.String r6 = r9.optString(r0)
                                    Lb:
                                        com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                                        if (r0 == 0) goto L18
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIJJI(r6)
                                    L15:
                                        if (r9 == 0) goto L30
                                        goto L1c
                                    L18:
                                        r0 = r7
                                        goto L15
                                    L1a:
                                        r6 = r7
                                        goto Lb
                                    L1c:
                                        java.lang.String r1 = "preload_channel_name"
                                        if (r0 == 0) goto L2e
                                        com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)     // Catch: java.lang.Throwable -> L7b
                                        if (r0 == 0) goto L2e
                                        java.lang.String r0 = r0.getChannelName()     // Catch: java.lang.Throwable -> L7b
                                    L2a:
                                        r9.put(r1, r0)     // Catch: java.lang.Throwable -> L7b
                                        goto L30
                                    L2e:
                                        r0 = r7
                                        goto L2a
                                    L30:
                                        r1 = 0
                                        if (r6 == 0) goto L35
                                        goto L38
                                    L35:
                                        r3 = 0
                                        goto L3c
                                    L38:
                                        long r3 = java.lang.Long.parseLong(r6)     // Catch: java.lang.Throwable -> L7b
                                    L3c:
                                        java.lang.String r0 = "is_scroll_back"
                                        java.lang.Object r3 = X.C2018507oi.LIZ(r3, r0)     // Catch: java.lang.Throwable -> L7b
                                        boolean r0 = r3 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L7b
                                        if (r0 == 0) goto L49
                                        java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L7b
                                        goto L4a
                                    L49:
                                        r3 = r7
                                    L4a:
                                        if (r6 == 0) goto L50
                                        long r1 = java.lang.Long.parseLong(r6)     // Catch: java.lang.Throwable -> L7b
                                    L50:
                                        java.lang.Object r2 = X.C2018507oi.LIZ(r1, r5)     // Catch: java.lang.Throwable -> L7b
                                        boolean r0 = r2 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L7b
                                        if (r0 == 0) goto L5b
                                        java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.Throwable -> L7b
                                        goto L5c
                                    L5b:
                                        r2 = r7
                                    L5c:
                                        if (r9 == 0) goto L77
                                        java.lang.String r1 = "is_reverse_fresh_ad"
                                        java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L7b
                                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)     // Catch: java.lang.Throwable -> L7b
                                        r9.put(r1, r0)     // Catch: java.lang.Throwable -> L7b
                                        if (r2 == 0) goto L6c
                                        goto L6f
                                    L6c:
                                        r0 = -1
                                        goto L73
                                    L6f:
                                        long r0 = r2.longValue()     // Catch: java.lang.Throwable -> L7b
                                    L73:
                                        org.json.JSONObject r7 = r9.put(r5, r0)     // Catch: java.lang.Throwable -> L7b
                                    L77:
                                        kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L7b
                                        goto L8e
                                    L7b:
                                        r4 = move-exception
                                        java.lang.String r3 = "c.s.a.u.aw.bul.br.com2.AdInfoMethodV3$handle$1"
                                        java.lang.String r2 = "onRawSuccess"
                                        java.lang.String r1 = "java/lang/Throwable"
                                        java.lang.String r0 = "1"
                                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                                        kotlin.Result.m1866constructorimpl(r0)
                                    L8e:
                                        X.0KvI r0 = r1
                                        r0.onRawSuccess(r9)
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1514070pOU.onRawSuccess(org.json.JSONObject):void");
                                }

                                @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
                                public final void onFailed(int i, String str) {
                                    iReturn.onFailed(i, str);
                                }

                                @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod.IReturn
                                public final void onSuccess(Object obj, int i, String str) {
                                    iReturn.onSuccess(obj, i, str);
                                }
                            });
                            return;
                        }
                        if (c1567870qnG != null && c1567870qnG.LIZ()) {
                            JSONObject jSONObject = new JSONObject();
                            C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                            if (c1569040qp9 != null && (awemeLIZIZ = c1569040qp9.LIZIZ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ)) != null) {
                                jSONObject.put("cid", awemeRawAdLIZIZ.getCreativeIdStr());
                                jSONObject.put("group_id", String.valueOf(awemeRawAdLIZIZ.getGroupId()));
                                jSONObject.put("ad_type", awemeRawAdLIZIZ.getSystemOrigin());
                                jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                                jSONObject.put("download_url", awemeRawAdLIZIZ.getDownloadUrl());
                                jSONObject.put(Constants.PACKAGE_NAME, awemeRawAdLIZIZ.getPackageName());
                                jSONObject.put("app_name", awemeRawAdLIZIZ.getAppName());
                                UrlModel clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList();
                                if (clickTrackUrlList != null) {
                                    urlList = clickTrackUrlList.getUrlList();
                                }
                                jSONObject.put("track_url_list", new JSONArray((Collection) urlList));
                                Integer num = awemeLIZIZ.duration;
                                if (num != null) {
                                    jSONObject.put("video_duration", num.intValue());
                                }
                                if (awemeRawAdLIZIZ.getAdId() != null && ((adId = awemeRawAdLIZIZ.getAdId()) == null || adId.longValue() != 0)) {
                                    jSONObject.put("code", 1);
                                    iReturn.onRawSuccess(jSONObject);
                                    return;
                                }
                            } else {
                                try {
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com2.adi7", "lokadi", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                            }
                            iReturn.onFailed(0, "cannot find raw_ad_data in host", jSONObject);
                            return;
                        }
                        new C1514970pPw(getContextProviderFactory()).handle(params, iReturn);
                        return;
                    }
                }
                new C1512450pLs(getContextProviderFactory()).handle(params, iReturn);
            }
        };
    }
}
