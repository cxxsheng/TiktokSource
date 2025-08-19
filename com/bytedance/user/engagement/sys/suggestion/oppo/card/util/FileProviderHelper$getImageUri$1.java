package com.bytedance.user.engagement.sys.suggestion.oppo.card.util;

import X.C0I0H;
import X.C463080Hz5;
import X.C463110Hz8;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.oplus.pantanal.seedling.file.FileShareHelper;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.oppo.card.util.FileProviderHelper$getImageUri$1", f = "FileProviderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FileProviderHelper$getImageUri$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0I0H $callback;
    public final /* synthetic */ String $featureName;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileProviderHelper$getImageUri$1(String str, C0I0H c0i0h, String str2, Continuation<? super FileProviderHelper$getImageUri$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$callback = c0i0h;
        this.$featureName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileProviderHelper$getImageUri$1(this.$url, this.$callback, this.$featureName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
        String strSubstring;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Uri shareFileUri = null;
            try {
                uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(this.$url));
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.opp.car.uti.FileProviderHelper", "dowim", "java/io/IOException", ProfileManager.VERSION);
                C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("OppoSuggestionAdapter downloadImage::", e.getMessage()));
            }
            if (uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection != null) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                    Context contextLIZIZ = C463110Hz8.LIZIZ();
                    File fileLIZ = FileProviderHelper.LIZ(contextLIZIZ, this.$featureName);
                    if (fileLIZ != null) {
                        String str = this.$url;
                        C0I0H c0i0h = this.$callback;
                        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1;
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '?', 0, false, 6, (Object) null);
                        if (iLastIndexOf$default >= 0 && iLastIndexOf$default < iIndexOf$default) {
                            strSubstring = str.substring(iLastIndexOf$default, iIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        } else {
                            strSubstring = null;
                        }
                        String str2 = fileLIZ.getPath() + ((Object) File.separator) + ((Object) strSubstring);
                        if (BitmapUtils.saveBitmapToSD(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, fileLIZ.getPath(), strSubstring)) {
                            try {
                                shareFileUri = FileShareHelper.INSTANCE.getShareFileUri(str2, contextLIZIZ);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.opp.car.uti.FileProviderHelper$getImageUri$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                                C463080Hz5.LIZIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("OppoSuggestionAdapter getShareFileUri exception: ", th.getMessage()));
                            }
                        }
                        c0i0h.LIZ(shareFileUri);
                        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("OppoSuggestionAdapter convertPicUrlToUri onResult:urI:", shareFileUri));
                    }
                    return Unit.INSTANCE;
                }
                this.$callback.LIZ(null);
                C463080Hz5.LJ("OppoSuggestionAdapter", "OppoSuggestionAdapter convertPicUrlToUri onResult: null");
                return Unit.INSTANCE;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
