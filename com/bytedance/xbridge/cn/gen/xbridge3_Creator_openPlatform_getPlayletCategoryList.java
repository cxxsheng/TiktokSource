package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.w0;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public class xbridge3_Creator_openPlatform_getPlayletCategoryList {
    public static IDLXBridgeMethod create() {
        return new w0() { // from class: X.01ut
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objCreateFailure;
                Map<String, ? extends Object> map;
                InterfaceC527801ur params = (InterfaceC527801ur) xBaseParamModel;
                String str = "";
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handle, params: ");
                    sb.append(params.toJSON());
                    ALog.i("GetPlayletCategoryListMethod", StringBuilderCache.release(sb));
                    String preloadDataId = params.getPreloadDataId();
                    String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) preloadDataId, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null), 0);
                    if (str2 == null) {
                        str2 = "";
                    }
                    C528301uw c528301uw = C649902Ys.LIZJ.get(preloadDataId);
                    if (c528301uw != null && (map = c528301uw.LIZ) != null) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC527701uq.class));
                        ((InterfaceC527701uq) xBaseModelCreateXModel).setRes(map);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        ALog.i("GetPlayletCategoryListMethod", "handle, get preload playlet category data success");
                        EventBusWrapper.postUseMainThread(new C528201uv(str2, preloadDataId));
                    } else {
                        ALog.e("GetPlayletCategoryListMethod", "handle, playlet category list is empty");
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC527701uq.class));
                        ((InterfaceC527701uq) xBaseModelCreateXModel2).setRes(null);
                        callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel2, "playlet category data is empty");
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.js.id.get42", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handle, error: ");
                    sb2.append(thM1869exceptionOrNullimpl.getMessage());
                    ALog.e("GetPlayletCategoryListMethod", StringBuilderCache.release(sb2));
                    XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC527701uq.class));
                    ((InterfaceC527701uq) xBaseModelCreateXModel3).setRes(null);
                    XBaseResultModel xBaseResultModel = (XBaseResultModel) xBaseModelCreateXModel3;
                    String message = thM1869exceptionOrNullimpl.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    callback.onSuccess(xBaseResultModel, str);
                }
            }
        };
    }
}
