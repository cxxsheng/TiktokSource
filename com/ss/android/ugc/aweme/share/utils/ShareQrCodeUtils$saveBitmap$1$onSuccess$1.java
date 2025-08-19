package com.ss.android.ugc.aweme.share.utils;

import X.C19914512pA;
import X.C20648415kF;
import android.graphics.Bitmap;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils$saveBitmap$1$onSuccess$1", f = "ShareQrCodeUtils.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class ShareQrCodeUtils$saveBitmap$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ Function3<Boolean, String, String, Unit> $callBack;
    public final /* synthetic */ Bitmap.CompressFormat $compressFormat;
    public final /* synthetic */ String $name;
    public final /* synthetic */ TokenCert $providerCert;
    public final /* synthetic */ int $schemeType;
    public int label;
    public final /* synthetic */ ShareQrCodeUtils$saveBitmap$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareQrCodeUtils$saveBitmap$1$onSuccess$1(String str, Bitmap bitmap, TokenCert tokenCert, Bitmap.CompressFormat compressFormat, int i, ShareQrCodeUtils$saveBitmap$1 shareQrCodeUtils$saveBitmap$1, Function3<? super Boolean, ? super String, ? super String, Unit> function3, Continuation<? super ShareQrCodeUtils$saveBitmap$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$name = str;
        this.$bitmap = bitmap;
        this.$providerCert = tokenCert;
        this.$compressFormat = compressFormat;
        this.$schemeType = i;
        this.this$0 = shareQrCodeUtils$saveBitmap$1;
        this.$callBack = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareQrCodeUtils$saveBitmap$1$onSuccess$1(this.$name, this.$bitmap, this.$providerCert, this.$compressFormat, this.$schemeType, this.this$0, this.$callBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils$saveBitmap$1$onSuccess$1$1", f = "ShareQrCodeUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils$saveBitmap$1$onSuccess$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function3<Boolean, String, String, Unit> $callBack;
        public final /* synthetic */ String $path;
        public final /* synthetic */ String $uri;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function3<? super Boolean, ? super String, ? super String, Unit> function3, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callBack = function3;
            this.$uri = str;
            this.$path = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callBack, this.$uri, this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function3<Boolean, String, String, Unit> function3 = this.$callBack;
                String str = this.$uri;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(!z);
                String str2 = this.$path;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String str4 = this.$uri;
                if (str4 != null) {
                    str3 = str4;
                }
                function3.invoke(boolBoxBoolean, str2, str3);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        String strLJJLIIIJLJLI;
        String strLJJLIIIJLJLI2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strValueOf = this.$name;
            if (strValueOf == null) {
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
            Bitmap bitmap = this.$bitmap;
            TokenCert tokenCert = this.$providerCert;
            Bitmap.CompressFormat compressFormat = this.$compressFormat;
            shareQrCodeUtils.getClass();
            String strLJI = ShareQrCodeUtils.LJI(bitmap, strValueOf, compressFormat, tokenCert);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveImageToSandBox time ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            CrashlyticsWrapper.log("ShareQrCodeUtils", StringBuilderCache.release(sb));
            String strLIZ = ShareQrCodeUtils.LIZ(strLJI, this.$providerCert);
            boolean z2 = false;
            if (strLJI != null && strLJI.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                C20648415kF.LIZJ(this.$schemeType, System.currentTimeMillis() - ShareQrCodeUtils.LIZIZ, "url_empty", "save_qrcode");
            } else {
                if (strLIZ == null || strLIZ.length() == 0) {
                    z2 = true;
                }
                if (z2) {
                    C20648415kF.LIZJ(this.$schemeType, System.currentTimeMillis() - ShareQrCodeUtils.LIZIZ, "dst_empty", "save_qrcode");
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("copyImageToGallery time ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            CrashlyticsWrapper.log("ShareQrCodeUtils", StringBuilderCache.release(sb2));
            String str = "";
            C20648415kF.LIZLLL(this.$schemeType, System.currentTimeMillis() - ShareQrCodeUtils.LIZIZ, "save_qrcode", "");
            ShareQrCodeUtils$saveBitmap$1 shareQrCodeUtils$saveBitmap$1 = this.this$0;
            shareQrCodeUtils$saveBitmap$1.getClass();
            HashMap map = new HashMap();
            ShareQrcodeConfig shareQrcodeConfig = shareQrCodeUtils$saveBitmap$1.LJI;
            if (shareQrcodeConfig != null) {
                map.put("schema_type", Integer.valueOf(shareQrcodeConfig.LIZIZ));
                Object obj2 = ((LinkedHashMap) shareQrcodeConfig.LJII).get("channel");
                if (obj2 == null) {
                    obj2 = "";
                }
                map.put("share_channel", obj2.toString());
                String str2 = shareQrcodeConfig.LJIILL;
                if (str2 == null) {
                    str2 = "";
                }
                map.put("enter_from", str2);
                map.put("token_form", "picture");
                String str3 = shareQrcodeConfig.LJIILJJIL;
                if (str3 != null) {
                    str = str3;
                }
                map.put("object_id", str);
                map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
                QRCodeInfo qRCodeInfo = shareQrcodeConfig.LJI;
                if (qRCodeInfo != null && (strLJJLIIIJLJLI2 = qRCodeInfo.LJJLIIIJLJLI()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    try {
                        JSONObject jSONObject = new JSONObject(strLJJLIIIJLJLI2);
                        CrashlyticsWrapper.log("ShareQrCodeUtils", "jsonObject " + jSONObject);
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj3 = jSONObject.get(next);
                            linkedHashMap.put(next, obj3);
                            CrashlyticsWrapper.log("ShareQrCodeUtils", "key " + next + " value " + obj3);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.con1.sha94", "paeex", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("ShareQrCodeUtils", "解析错误" + e);
                    }
                    map.putAll(linkedHashMap);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("get params ");
                QRCodeInfo qRCodeInfo2 = shareQrcodeConfig.LJI;
                if (qRCodeInfo2 != null) {
                    strLJJLIIIJLJLI = qRCodeInfo2.LJJLIIIJLJLI();
                } else {
                    strLJJLIIIJLJLI = null;
                }
                sb3.append(strLJJLIIIJLJLI);
                CrashlyticsWrapper.log("ShareQrCodeUtils", StringBuilderCache.release(sb3));
            }
            C19914512pA.LIZIZ(map);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callBack, strLIZ, strLJI, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
