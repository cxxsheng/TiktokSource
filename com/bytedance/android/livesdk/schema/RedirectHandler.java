package com.bytedance.android.livesdk.schema;

import X.C1483460ob7;
import X.C1F5J;
import X.InterfaceC1302630jtS;
import X.InterfaceC19788512Ns;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.ISchemaHandler;
import com.bytedance.android.livesdk.schema.model.RedirectSchemaModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RedirectHandler implements ISchemaHandler<RedirectSchemaModel> {
    public static final C1483460ob7 Companion = new Object() { // from class: X.0ob7
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.ISchemaHandler, com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return TextUtils.equals("webcast_redirect", host);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(final Context context, RedirectSchemaModel redirectSchemaModel) {
        String queryParameter;
        if (redirectSchemaModel == null) {
            return false;
        }
        String entry = redirectSchemaModel.getEntry();
        String strDecode = Uri.decode(redirectSchemaModel.getDefaultSchema());
        if (entry == null) {
            return false;
        }
        String schemeQuery = redirectSchemaModel.getSchemeQuery();
        String urlQuery = redirectSchemaModel.getUrlQuery();
        boolean zAreEqual = Intrinsics.areEqual(redirectSchemaModel.getDecodeQueryValue(), ProfileManager.VERSION);
        Uri uri = redirectSchemaModel.getUri();
        if (uri != null) {
            queryParameter = uri.getQueryParameter("mega_object_id");
        } else {
            queryParameter = null;
        }
        if (queryParameter != null && queryParameter.length() > 0) {
            if (urlQuery != null && urlQuery.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mega_object_id=");
                sb.append(queryParameter);
                urlQuery = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(urlQuery);
                sb2.append("&mega_object_id=");
                sb2.append(queryParameter);
                urlQuery = StringBuilderCache.release(sb2);
            }
        }
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IBrowserService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        InterfaceC1302630jtS interfaceC1302630jtSCreateRedirectProcessor = ((IBaseBrowserService) iServiceLJIIJ).createRedirectProcessor();
        C1F5J c1f5j = new C1F5J(String.valueOf(redirectSchemaModel.getUri()), entry, schemeQuery, urlQuery, strDecode);
        c1f5j.LJFF = zAreEqual;
        interfaceC1302630jtSCreateRedirectProcessor.LIZ(c1f5j, new InterfaceC19788512Ns() { // from class: X.0ob4
            @Override // X.InterfaceC19788512Ns
            public final void onSuccess(String finalSchema) {
                Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).actionHandler().handle(context, finalSchema);
            }

            @Override // X.InterfaceC19788512Ns
            public final void onFail(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "加载失败，请重试", 0));
            }
        });
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0070, code lost:
    
        if (r6 == null) goto L15;
     */
    @Override // com.bytedance.android.livesdk.schema.interfaces.ISchemaHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handle(final android.content.Context r13, android.net.Uri r14, com.bytedance.android.livesdk.schema.model.RedirectSchemaModel r15) {
        /*
            r12 = this;
            X.1F5J r0 = X.C1483450ob6.LIZ
            java.lang.String r4 = "1"
            r5 = 0
            if (r14 == 0) goto L8d
            java.lang.String r1 = r14.getHost()     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "webcast_redirect"
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L8d
            java.util.Map r1 = X.C1483450ob6.LIZ(r14)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "entry"
            java.lang.Object r8 = r1.get(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "scheme_query"
            java.lang.Object r9 = r1.get(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "url_query"
            java.lang.Object r10 = r1.get(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "default_schema"
            java.lang.Object r11 = r1.get(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "decode_query_value"
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L55
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)     // Catch: java.lang.Throwable -> L55
            X.1F5J r6 = new X.1F5J     // Catch: java.lang.Throwable -> L55
            java.lang.String r7 = r14.toString()     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Throwable -> L55
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> L55
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L55
            r6.LJFF = r1     // Catch: java.lang.Throwable -> L55
            goto L72
        L55:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.b.a.l.sc.api.ut.web36"
            java.lang.String r0 = "pa"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L6d
            r5 = r1
        L6d:
            r6 = r5
            X.1F5J r6 = (X.C1F5J) r6
            if (r6 == 0) goto L8d
        L72:
            java.lang.Class<com.bytedance.android.live.browser.IBrowserService> r0 = com.bytedance.android.live.browser.IBrowserService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            java.lang.String r0 = "requireService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.live.browser.IBaseBrowserService r1 = (com.bytedance.android.live.browser.IBaseBrowserService) r1
            X.0jtS r1 = r1.createRedirectProcessor()
            X.0ob5 r0 = new X.0ob5
            r0.<init>()
            r1.LIZ(r6, r0)
            r0 = 1
            return r0
        L8d:
            boolean r0 = r12.handle(r13, r15)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.RedirectHandler.handle(android.content.Context, android.net.Uri, com.bytedance.android.livesdk.schema.model.RedirectSchemaModel):boolean");
    }
}
