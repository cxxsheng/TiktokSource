package kotlin.jvm.internal;

import X.C19840112dA;
import X.C2215651Bgu;
import X.C2218301BlB;
import X.C853520XTn;
import X.RunnableC2217511Bju;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.tools.repository.internal.downloader.OkHttpSimpleDownloaderInternal;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import okhttp3.ResponseBody;
import okhttp3.internal.io.FileSystem;

/* loaded from: classes43.dex */
public class ALambdaS171S1100000_47 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS171S1100000_47 aLambdaS171S1100000_47, Object obj) {
        boolean z;
        IDragonPage iDragonPage = (IDragonPage) obj;
        if (Intrinsics.areEqual(iDragonPage.getChapterId(), aLambdaS171S1100000_47.s0) && ((C2215651Bgu) aLambdaS171S1100000_47.l1).LIZIZ(iDragonPage)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS171S1100000_47 aLambdaS171S1100000_47, Object obj) throws Throwable {
        ResponseBody it = (ResponseBody) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        OkHttpSimpleDownloaderInternal okHttpSimpleDownloaderInternal = (OkHttpSimpleDownloaderInternal) aLambdaS171S1100000_47.l1;
        InputStream inputStreamByteStream = it.byteStream();
        Intrinsics.checkNotNullExpressionValue(inputStreamByteStream, "byteStream(...)");
        String str = aLambdaS171S1100000_47.s0;
        okHttpSimpleDownloaderInternal.getClass();
        File file = new File(str);
        FileSystem.SYSTEM.sink(file).close();
        Throwable th = null;
        try {
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamByteStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStreamByteStream, null);
                        return Unit.INSTANCE;
                    }
                }
            } finally {
                th = th;
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.t.rep.in.dow.okh2", "wrfi", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(inputStreamByteStream, th);
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS171S1100000_47 aLambdaS171S1100000_47, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        VideoTranscodeHelper videoTranscodeHelper = (VideoTranscodeHelper) aLambdaS171S1100000_47.l1;
        BulletContainerView bulletContainerView = videoTranscodeHelper.LJIJJLI;
        if (bulletContainerView != null) {
            bulletContainerView.setLoadingView(videoTranscodeHelper.LJIILL);
        }
        BulletContainerView bulletContainerView2 = videoTranscodeHelper.LJIJJLI;
        if (bulletContainerView2 != null) {
            bulletContainerView2.dispatchHideLoading();
        }
        if (zBooleanValue) {
            Lazy lazy = TranscodeLog.LIZ;
            TranscodeLog.LIZIZ(((VideoTranscodeHelper) aLambdaS171S1100000_47.l1).LIZJ, "影视转码成功", new C19840112dA());
            VideoTranscodeHelper videoTranscodeHelper2 = (VideoTranscodeHelper) aLambdaS171S1100000_47.l1;
            String str = aLambdaS171S1100000_47.s0;
            videoTranscodeHelper2.getClass();
            boolean zAreEqual = Intrinsics.areEqual(str, "play");
            if (zAreEqual) {
                C853520XTn.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), videoTranscodeHelper2.LIZJ);
                SearchSynthesisBulletActivity searchSynthesisBulletActivity = videoTranscodeHelper2.LIZJ;
                C853520XTn.LJIILLIIL(searchSynthesisBulletActivity, searchSynthesisBulletActivity.getWindow(), false);
            } else {
                C853520XTn.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), videoTranscodeHelper2.LIZJ);
                SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = videoTranscodeHelper2.LIZJ;
                C853520XTn.LJIILLIIL(searchSynthesisBulletActivity2, searchSynthesisBulletActivity2.getWindow(), true);
            }
            C2218301BlB c2218301BlB = videoTranscodeHelper2.LIZJ.k;
            if (c2218301BlB != null) {
                c2218301BlB.setTitleBarMode(zAreEqual);
            }
            VideoTranscodeHelper videoTranscodeHelper3 = (VideoTranscodeHelper) aLambdaS171S1100000_47.l1;
            videoTranscodeHelper3.LJIIIZ = true;
            RunnableC2217511Bju runnableC2217511Bju = videoTranscodeHelper3.LJIIJ;
            if (runnableC2217511Bju != null) {
                runnableC2217511Bju.run();
            }
            ((VideoTranscodeHelper) aLambdaS171S1100000_47.l1).LJIIJ = null;
        } else {
            ((VideoTranscodeHelper) aLambdaS171S1100000_47.l1).LJIIL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1100000_47(String str, C2215651Bgu c2215651Bgu, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c2215651Bgu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1100000_47(VideoTranscodeHelper videoTranscodeHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoTranscodeHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1100000_47(OkHttpSimpleDownloaderInternal okHttpSimpleDownloaderInternal, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = okHttpSimpleDownloaderInternal;
        this.s0 = str;
    }
}
