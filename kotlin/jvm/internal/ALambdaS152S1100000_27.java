package kotlin.jvm.internal;

import X.C1233080i5H;
import X.C5628021f;
import X.InterfaceC1242780iKv;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseListSimpleResponse;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;

/* loaded from: classes21.dex */
public class ALambdaS152S1100000_27 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS152S1100000_27 aLambdaS152S1100000_27, Object obj) {
        ((ChatSettingManager) aLambdaS152S1100000_27.l1).LIZLLL(aLambdaS152S1100000_27.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS152S1100000_27 aLambdaS152S1100000_27, Object obj) throws IOException {
        long jLongValue = ((Number) obj).longValue();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Application) aLambdaS152S1100000_27.l1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS152S1100000_27.s0);
        sb.append(".tmlog");
        MappedByteBuffer map = new RandomAccessFile(new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb)), "rw").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, jLongValue);
        Intrinsics.checkExpressionValueIsNotNull(map, "file.channel.map(FileCha…Mode.READ_WRITE, 0, size)");
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS152S1100000_27 aLambdaS152S1100000_27, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            ((ChatSettingManager) aLambdaS152S1100000_27.l1).LJIIL(aLambdaS152S1100000_27.s0);
            ((ChatSettingManager) aLambdaS152S1100000_27.l1).LIZJ();
        } else {
            ((ChatSettingManager) aLambdaS152S1100000_27.l1).LIZLLL(aLambdaS152S1100000_27.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS152S1100000_27 aLambdaS152S1100000_27, Object obj) {
        String message;
        MutableLiveData<Boolean> mutableLiveData;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyy fail ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        ChatSettingManager chatSettingManager = (ChatSettingManager) aLambdaS152S1100000_27.l1;
        String str = aLambdaS152S1100000_27.s0;
        C1233080i5H c1233080i5H = chatSettingManager.LIZIZ;
        if (c1233080i5H != null && (mutableLiveData = c1233080i5H.b) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        chatSettingManager.LIZLLL(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS152S1100000_27 aLambdaS152S1100000_27, Object obj) {
        String str = (String) obj;
        switch (str.hashCode()) {
            case -1221270899:
                if (!str.equals("header")) {
                    return null;
                }
                return TuplesKt.to(str, C5628021f.LIZ(((InterfaceC1242780iKv) aLambdaS152S1100000_27.l1).getRequestHeaders()));
            case 3029410:
                if (!str.equals("body")) {
                    return null;
                }
                return TuplesKt.to(str, C5628021f.LIZ(aLambdaS152S1100000_27.s0));
            case 3433509:
                if (!str.equals(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
                    return null;
                }
                return TuplesKt.to(str, C5628021f.LIZ(((InterfaceC1242780iKv) aLambdaS152S1100000_27.l1).getPath()));
            case 107944136:
                if (!str.equals("query")) {
                    return null;
                }
                return TuplesKt.to(str, C5628021f.LIZ(((InterfaceC1242780iKv) aLambdaS152S1100000_27.l1).getQueries()));
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS152S1100000_27 aLambdaS152S1100000_27, Object obj) {
        Integer numValueOf;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            IMLog.i("yyyyyyyyy success ");
            ChatSettingManager chatSettingManager = (ChatSettingManager) aLambdaS152S1100000_27.l1;
            String str = aLambdaS152S1100000_27.s0;
            C1233080i5H c1233080i5H = chatSettingManager.LIZIZ;
            if (c1233080i5H != null && (mutableLiveData2 = c1233080i5H.b) != null) {
                mutableLiveData2.postValue(Boolean.FALSE);
            }
            chatSettingManager.LJIIL(str);
        } else {
            ChatSettingManager chatSettingManager2 = (ChatSettingManager) aLambdaS152S1100000_27.l1;
            String str2 = aLambdaS152S1100000_27.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code = ");
            if (baseResponse != null) {
                numValueOf = Integer.valueOf(baseResponse.status_code);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            new Exception(StringBuilderCache.release(sb));
            C1233080i5H c1233080i5H2 = chatSettingManager2.LIZIZ;
            if (c1233080i5H2 != null && (mutableLiveData = c1233080i5H2.b) != null) {
                mutableLiveData.postValue(Boolean.TRUE);
            }
            chatSettingManager2.LIZLLL(str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS152S1100000_27 aLambdaS152S1100000_27, Object obj) throws NoSuchAlgorithmException {
        final Continuation continuation = (Continuation) obj;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        ImageDownloadUtil imageDownloadUtil = ImageDownloadUtil.LIZ;
        Context context = (Context) aLambdaS152S1100000_27.l1;
        String imageUrl = aLambdaS152S1100000_27.s0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
        File fileResolve = FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, ImageDownloadUtil.LJ);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = imageUrl.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final File file = new File(fileResolve, string);
        DownloadTask downloadTaskWith = BaseDownloader.with((Context) aLambdaS152S1100000_27.l1);
        downloadTaskWith.url(aLambdaS152S1100000_27.s0);
        downloadTaskWith.savePath(file.getParent());
        downloadTaskWith.name(file.getName());
        final Context context2 = (Context) aLambdaS152S1100000_27.l1;
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0zRT
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    int curBytes = (int) ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Download progress: ");
                    sb2.append(curBytes);
                    sb2.append('%');
                    StringBuilderCache.release(sb2);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:50:0x01c6  */
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r19) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 480
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1900320zRT.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                Continuation<Uri> continuation2 = continuation;
                Throwable exc = baseException;
                if (baseException == null) {
                    exc = new Exception("Download failed");
                }
                Object objCreateFailure = ResultKt.createFailure(exc);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }
        });
        downloadTaskWith.download();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS152S1100000_27 r39, java.lang.Object r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS152S1100000_27.invoke$7(kotlin.jvm.internal.ALambdaS152S1100000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S1100000_27(Application application, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = application;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S1100000_27(ChatSettingManager chatSettingManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatSettingManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS152S1100000_27(Ref.ObjectRef objectRef, Ref.ObjectRef<BrowseListSimpleResponse> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S1100000_27(InterfaceC1242780iKv interfaceC1242780iKv, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1242780iKv;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S1100000_27(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }
}
