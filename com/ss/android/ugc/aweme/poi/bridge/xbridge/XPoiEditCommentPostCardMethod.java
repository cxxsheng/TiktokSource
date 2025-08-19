package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.AbstractC520430KMk;
import X.C0KLP;
import X.C0KPX;
import X.C14RO;
import X.C520400KMh;
import X.C688270QsQ;
import X.InterfaceC520510KMs;
import X.InterfaceC520530KMu;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.crossplatform.business.PoiCommentImgAction;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS13S0300100_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class XPoiEditCommentPostCardMethod extends AbstractC520430KMk implements ActivityResultListener, StatefulMethod {
    public CompletionBlock<InterfaceC520510KMs> d;
    public InterfaceC520530KMu e;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public final AVPublishInfo LIZJ() {
        C0KLP c0klp;
        Object context = getContext();
        if (!(context instanceof C0KLP) || (c0klp = (C0KLP) context) == null) {
            return null;
        }
        return c0klp.N();
    }

    public final Context getContext() {
        ContextProviderFactory contextProviderFactory;
        Context context;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
            return context;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (Context) contextProviderFactory3.provideInstance(Context.class);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC520530KMu params = (InterfaceC520530KMu) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ == null) {
            strLIZ = "";
        }
        C520400KMh.LJIIIIZZ(strLIZ, params, null, null, 28);
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            AVPublishInfo aVPublishInfoLIZJ = LIZJ();
            if (aVPublishInfoLIZJ == null) {
                C520400KMh.LJIIIIZZ(strLIZ, params, null, "publishInfo is null", 16);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "publishInfo is null", null, 4, null);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.d = callback;
            this.e = params;
            Object context2 = getContext();
            if (context2 instanceof IActivityResult) {
                ((IActivityResult) context2).setActivityResultListener(this);
            } else if (context2 instanceof C14RO) {
                Object baseContext = ((ContextWrapper) context2).getBaseContext();
                if (baseContext instanceof IActivityResult) {
                    ((IActivityResult) baseContext).setActivityResultListener(this);
                }
            }
            C688270QsQ.LIZ = "comment_publish_card";
            C688270QsQ.LIZIZ = "click_card";
            AVPublishInfo aVPublishInfoLIZJ2 = LIZJ();
            if (aVPublishInfoLIZJ2 != null) {
                aVPublishInfoLIZJ2.setCurrAction(PoiCommentImgAction.ACTION_EDIT_COMMENT_POST_CARD);
            }
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS13S0300100_17((Activity) context, aVPublishInfoLIZJ, params, jCurrentTimeMillis, 0));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ctx=");
        sb.append(context);
        C520400KMh.LJIIIIZZ(strLIZ, params, null, StringBuilderCache.release(sb), 16);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ctx=");
        sb2.append(context);
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb2), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f5 A[Catch: all -> 0x0227, TryCatch #0 {all -> 0x0227, blocks: (B:40:0x00ab, B:42:0x00bc, B:47:0x00c5, B:50:0x00cd, B:52:0x00db, B:55:0x00e0, B:56:0x00e3, B:58:0x00eb, B:59:0x00ed, B:66:0x0104, B:68:0x012f, B:69:0x0131, B:71:0x0138, B:72:0x013a, B:74:0x0141, B:75:0x0143, B:76:0x015f, B:78:0x0165, B:80:0x0174, B:81:0x0178, B:82:0x0187, B:84:0x018d, B:87:0x0198, B:88:0x019c, B:90:0x01a8, B:92:0x01b7, B:102:0x01d0, B:103:0x01d2, B:105:0x01d6, B:108:0x01db, B:111:0x01e2, B:114:0x01eb, B:116:0x01f5, B:117:0x01f7, B:124:0x020e, B:126:0x0218, B:127:0x021a, B:128:0x0221, B:97:0x01c8, B:44:0x00c0), top: B:166:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0218 A[Catch: all -> 0x0227, TryCatch #0 {all -> 0x0227, blocks: (B:40:0x00ab, B:42:0x00bc, B:47:0x00c5, B:50:0x00cd, B:52:0x00db, B:55:0x00e0, B:56:0x00e3, B:58:0x00eb, B:59:0x00ed, B:66:0x0104, B:68:0x012f, B:69:0x0131, B:71:0x0138, B:72:0x013a, B:74:0x0141, B:75:0x0143, B:76:0x015f, B:78:0x0165, B:80:0x0174, B:81:0x0178, B:82:0x0187, B:84:0x018d, B:87:0x0198, B:88:0x019c, B:90:0x01a8, B:92:0x01b7, B:102:0x01d0, B:103:0x01d2, B:105:0x01d6, B:108:0x01db, B:111:0x01e2, B:114:0x01eb, B:116:0x01f5, B:117:0x01f7, B:124:0x020e, B:126:0x0218, B:127:0x021a, B:128:0x0221, B:97:0x01c8, B:44:0x00c0), top: B:166:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0243 A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onActivityResult(int r19, int r20, android.content.Intent r21) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiEditCommentPostCardMethod.onActivityResult(int, int, android.content.Intent):boolean");
    }
}
