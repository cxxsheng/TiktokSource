package com.bytedance.xbridge.cn.gen;

import X.C0KNQ;
import android.content.Context;
import android.os.CancellationSignal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.utils.CommentCompileUtils;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.bduploader.BDVideoUploader;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class xbridge2_Creator_poiDeleteImage {
    public static IDLXBridgeMethod create() {
        return new C0KNQ() { // from class: X.0KNP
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
                AVPublishInfo aVPublishInfoN;
                Object next;
                String str;
                Context context;
                BDVideoUploader bDVideoUploader;
                CancellationSignal cancellationSignal;
                C0KLP c0klp;
                C0KNR params = (C0KNR) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Object context2 = getContext();
                if ((context2 instanceof C0KLP) && (c0klp = (C0KLP) context2) != null) {
                    aVPublishInfoN = c0klp.N();
                } else {
                    aVPublishInfoN = null;
                }
                String id = params.getImageID();
                if (aVPublishInfoN != null && id != null && id.length() != 0) {
                    if (Intrinsics.areEqual(params.getUseOpenCreation(), Boolean.TRUE)) {
                        Iterator<T> it = aVPublishInfoN.getImageList().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((C520490KMq) next).LIZIZ, id)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C520490KMq c520490KMq = (C520490KMq) next;
                        C502830Jh0.LIZIZ(id, aVPublishInfoN.getImageList());
                        PoiCommentImgKevaHelper.LIZ(aVPublishInfoN);
                        if (id != null && id.length() != 0) {
                            Intrinsics.checkNotNullParameter(id, "id");
                            Map<String, WeakReference<CancellationSignal>> map = CommentCompileUtils.LIZ;
                            Reference reference = (Reference) ((LinkedHashMap) map).get(id);
                            if (reference != null && (cancellationSignal = (CancellationSignal) reference.get()) != null) {
                                cancellationSignal.cancel();
                            }
                            map.remove(id);
                            Map<String, WeakReference<BDVideoUploader>> map2 = CommentUploadUtils.LIZ;
                            Reference reference2 = (Reference) ((LinkedHashMap) map2).get(id);
                            if (reference2 != null && (bDVideoUploader = (BDVideoUploader) reference2.get()) != null) {
                                bDVideoUploader.cancelUpload();
                            }
                            map2.remove(id);
                        }
                        if (c520490KMq != null) {
                            str = c520490KMq.LIZJ;
                        } else {
                            str = null;
                        }
                        if (str != null && (context = getContext()) != null) {
                            Lazy lazy = PoiCommentDraftHelper.LIZ;
                            if (!C520610KNc.LIZIZ()) {
                                String packageName = context.getPackageName();
                                Intrinsics.checkNotNull(packageName);
                                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) packageName, false, 2, (Object) null)) {
                                    try {
                                        Result.m1866constructorimpl(Boolean.valueOf(FileHelper.LJIJJ(str)));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi39", "delcamat1", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            }
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0KNS.class), null, 2, null);
                        return;
                    }
                    C502830Jh0.LIZ(aVPublishInfoN, id, new ALambdaS896S0100000_12(callback, (CompletionBlock<InterfaceC528190Kgo>) 697));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid param! ctx=");
                sb.append(context2);
                sb.append(" imageId=");
                sb.append(id);
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb), null, 4, null);
            }
        };
    }
}
