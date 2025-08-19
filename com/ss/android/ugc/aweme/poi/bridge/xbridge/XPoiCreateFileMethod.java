package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C0K5P;
import X.C1EA9;
import X.C520900KOf;
import X.C531750KmY;
import X.InterfaceC516270K6k;
import X.InterfaceC520890KOe;
import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import defpackage.d;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class XPoiCreateFileMethod extends d {
    public static final /* synthetic */ int d = 0;

    public static final class Companion {
        public static String LIZ(Uri contentUri) {
            String path;
            String string;
            Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String str = "";
            if (currentActivity == null) {
                String path2 = contentUri.getPath();
                if (path2 == null) {
                    return "";
                }
                return path2;
            }
            Cursor cursorLJFF = new C1EA9(currentActivity, contentUri, new String[]{"_data"}, null, null, null).LJFF();
            try {
                if (cursorLJFF == null) {
                    String path3 = contentUri.getPath();
                    if (path3 == null) {
                        return "";
                    }
                    return path3;
                }
                try {
                    int columnIndexOrThrow = cursorLJFF.getColumnIndexOrThrow("_data");
                    cursorLJFF.moveToFirst();
                    string = cursorLJFF.getString(columnIndexOrThrow);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xpo1", "grea1patfuri", "java/lang/Exception", ProfileManager.VERSION);
                    path = contentUri.getPath();
                    if (path == null) {
                    }
                }
                if (TextUtils.isEmpty(string)) {
                    path = contentUri.getPath();
                    if (path != null) {
                        str = path;
                    }
                } else {
                    str = string;
                }
                return str;
            } finally {
                cursorLJFF.close();
            }
        }

        public static void LIZIZ(final List list, final Function0 onFail, final Function1 onComplete) {
            Intrinsics.checkNotNullParameter(onFail, "onFail");
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            if (list != null && !list.isEmpty()) {
                final Ref.IntRef intRef = new Ref.IntRef();
                C520900KOf c520900KOf = new C520900KOf(0);
                c520900KOf.LIZ = new Function2<Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod$Companion$uploadImage$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                        num.intValue();
                        if (num2.intValue() == 0) {
                            Ref.IntRef intRef2 = intRef;
                            int i = intRef2.element + 1;
                            intRef2.element = i;
                            if (i == list.size()) {
                                onComplete.invoke(list);
                            }
                        } else {
                            onFail.invoke();
                        }
                        return Unit.INSTANCE;
                    }
                };
                c520900KOf.LIZLLL(list);
                return;
            }
            onComplete.invoke(CollectionsKt__CollectionsKt.emptyList());
        }

        public static void LIZJ(final String str, InterfaceC520890KOe interfaceC520890KOe, final Function0 onFail, final Function2 onComplete) {
            Intrinsics.checkNotNullParameter(onFail, "onFail");
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            if (str != null && !TextUtils.isEmpty(str) && interfaceC520890KOe != null) {
                try {
                    final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                    bDVideoUploader.setUploadDomain("vod.bytedanceapi.com");
                    bDVideoUploader.setTopAccessKey(interfaceC520890KOe.getAccessKeyID());
                    bDVideoUploader.setTopSecretKey(interfaceC520890KOe.getSecretKeyID());
                    bDVideoUploader.setTopSessionToken(interfaceC520890KOe.getSessionToken());
                    bDVideoUploader.setSpaceName(interfaceC520890KOe.getSpaceName());
                    C531750KmY.LIZ.getClass();
                    bDVideoUploader.setPathName(C531750KmY.LIZJ(str));
                    bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0KOd
                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final String getStringFromExtern(int i) {
                            return null;
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final void onLog(int i, int i2, String info) {
                            Intrinsics.checkNotNullParameter(info, "info");
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final void onUploadVideoStage(int i, long j) {
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final int videoUploadCheckNetState(int i, int i2) {
                            return 0;
                        }

                        @Override // com.ss.bduploader.BDVideoUploaderListener
                        public final void onNotify(int i, long j, BDVideoInfo info) {
                            Intrinsics.checkNotNullParameter(info, "info");
                            if (i == 0) {
                                bDVideoUploader.close();
                                Function2<String, String, Unit> function2 = onComplete;
                                String str2 = str;
                                String mVideoId = info.mVideoId;
                                Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
                                function2.invoke(str2, mVideoId);
                                return;
                            }
                            if (i != 2) {
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("upload video,onNotify,MsgIsFail");
                            sb.append(info.mErrorMsg);
                            ALog.i("XPoiCreateFileMethod", StringBuilderCache.release(sb));
                            bDVideoUploader.close();
                            onFail.invoke();
                        }
                    });
                    bDVideoUploader.start();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xpo1", "upvi", "java/lang/Exception", ProfileManager.VERSION);
                    onFail.invoke();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            onFail.invoke();
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC516270K6k params = (InterfaceC516270K6k) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            Creation creation = CreationDslKt.creation(new ALambdaS896S0100000_12(params, 684));
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(currentActivity);
            asyncServiceAsyncSpi.execute(new ALambdaS90S0400000_12(currentActivity, (Activity) callback, (CompletionBlock<C0K5P>) params, (InterfaceC516270K6k) creation, (Creation) 10));
        }
    }
}
