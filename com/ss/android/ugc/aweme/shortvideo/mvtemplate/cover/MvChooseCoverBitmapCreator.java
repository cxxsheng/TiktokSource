package com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover;

import X.C0S1H;
import X.C1AQB;
import X.C421590GYg;
import X.C540660L2f;
import X.InterfaceC1234480i7X;
import X.InterfaceC720290S7c;
import X.InterfaceC730850Seu;
import Y.ACallableS35S1200000_46;
import Y.AContinuationS322S0200000_46;
import Y.AContinuationS690S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.style.StyleProgressDialog;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.functions.Function;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes42.dex */
public class MvChooseCoverBitmapCreator {
    public List<Bitmap> bitmapList;
    public VECommonCallback callback;
    public StyleProgressDialog concatDialog;
    public int coverSize;
    public AtomicInteger curSize;
    public InterfaceC720290S7c errorListener;
    public MutableLiveData<Bitmap> firstFrameBitmap;
    public MutableLiveData<Boolean> firstFrameVisible;
    public HandlerThread handlerThread;
    public int imgHeight;
    public int imgWidth;
    public boolean isChooseSingleCoverFinish;
    public InterfaceC1234480i7X listener;
    public Handler mCoverHandler;
    public Handler mMainHandler;
    public boolean needCompileFrame;
    public int[] seekPosAry;
    public C0S1H veEditor;

    private boolean bitmapFetchingDone() {
        int length;
        int i = this.curSize.get();
        int[] iArr = this.seekPosAry;
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length;
        }
        if (i < length) {
            return false;
        }
        return true;
    }

    private Bitmap getCurrDisplayImage() {
        C0S1H c0s1h = this.veEditor;
        if (c0s1h == null) {
            return null;
        }
        int i = this.imgWidth;
        if (i == 0) {
            return c0s1h.LJJI();
        }
        return c0s1h.LJJIFFI(i);
    }

    public void finish() {
        VECommonCallback vECommonCallback;
        InterfaceC1234480i7X interfaceC1234480i7X = this.listener;
        if (interfaceC1234480i7X != null) {
            interfaceC1234480i7X.LIZIZ(this.bitmapList);
        }
        C0S1H c0s1h = this.veEditor;
        if (c0s1h != null) {
            c0s1h.LJJJJZ(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
        }
        C0S1H c0s1h2 = this.veEditor;
        if (c0s1h2 != null && (vECommonCallback = this.callback) != null) {
            c0s1h2.LLIIIZ(vECommonCallback);
        }
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        StyleProgressDialog styleProgressDialog = this.concatDialog;
        if (styleProgressDialog != null) {
            styleProgressDialog.dismiss();
        }
        MutableLiveData<Boolean> mutableLiveData = this.firstFrameVisible;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        this.listener = null;
    }

    public MvChooseCoverBitmapCreator() {
        this.bitmapList = Collections.synchronizedList(new ArrayList());
        this.coverSize = 7;
        this.needCompileFrame = false;
        this.curSize = new AtomicInteger(0);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("mv_cover_creator");
        this.handlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = this.handlerThread.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0i7Y
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    this.r.handleGetCoverMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MvChooseCoverBitmapCreator_<init>_mCoverHandler");
        this.mCoverHandler = transmitHandler;
        MainHandler mainHandler = new MainHandler(this);
        QmiHandler.setName2(mainHandler, "MvChooseCoverBitmapCreator_<init>_mMainHandler");
        this.mMainHandler = mainHandler;
    }

    public MvChooseCoverBitmapCreator setFirstFrameBitmapLiveData(MutableLiveData<Bitmap> mutableLiveData) {
        this.firstFrameBitmap = mutableLiveData;
        return this;
    }

    public MvChooseCoverBitmapCreator setFirstFrameVisibleLiveData(MutableLiveData<Boolean> mutableLiveData) {
        this.firstFrameVisible = mutableLiveData;
        return this;
    }

    public MvChooseCoverBitmapCreator setMvThemeVideoCoverErrorListener(InterfaceC720290S7c interfaceC720290S7c) {
        this.errorListener = interfaceC720290S7c;
        return this;
    }

    public MvChooseCoverBitmapCreator setNeedCompileFrame(boolean z) {
        this.needCompileFrame = z;
        return this;
    }

    /* loaded from: classes21.dex */
    public static class MainHandler extends TransmitHandler {
        public WeakReference<MvChooseCoverBitmapCreator> creatorObj;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_ss_android_ugc_aweme_shortvideo_mvtemplate_cover_MvChooseCoverBitmapCreator$MainHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public MainHandler(MvChooseCoverBitmapCreator mvChooseCoverBitmapCreator) {
            this.creatorObj = new WeakReference<>(mvChooseCoverBitmapCreator);
        }

        public void com_ss_android_ugc_aweme_shortvideo_mvtemplate_cover_MvChooseCoverBitmapCreator$MainHandler_fork_by_async_handleMessage(Message message) {
            if (this.creatorObj.get() == null) {
                return;
            }
            int i = message.what;
            if (i == 1002) {
                List<Bitmap> list = (List) message.obj;
                if (this.creatorObj.get().listener == null) {
                    return;
                }
                this.creatorObj.get().listener.LIZIZ(list);
                if (list != null && !list.isEmpty() && list.get(0) != null) {
                    if (this.creatorObj.get().firstFrameVisible != null) {
                        Boolean value = this.creatorObj.get().firstFrameVisible.getValue();
                        Boolean bool = Boolean.TRUE;
                        if (bool.equals(value)) {
                            return;
                        } else {
                            this.creatorObj.get().firstFrameVisible.setValue(bool);
                        }
                    }
                    if (this.creatorObj.get().firstFrameBitmap != null) {
                        this.creatorObj.get().firstFrameBitmap.setValue(list.get(0));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 1003) {
                this.creatorObj.get().finish();
            }
        }
    }

    private boolean isValidActivity(Context context) {
        if (context == null) {
            this.mMainHandler.sendEmptyMessage(1003);
            return false;
        }
        if (context instanceof Activity) {
            if (((Activity) context).isFinishing()) {
                this.mMainHandler.sendEmptyMessage(1003);
                return false;
            }
            return true;
        }
        Activity activityLIZ = C421590GYg.LIZ(context);
        if (activityLIZ == null || activityLIZ.isFinishing()) {
            this.mMainHandler.sendEmptyMessage(1003);
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1AQA] */
    public void handleGetCoverMessage(Message message) {
        int iMax;
        if (message.what != 1001) {
            this.mMainHandler.sendEmptyMessage(1003);
            return;
        }
        if (this.veEditor == null) {
            this.mMainHandler.sendEmptyMessage(1003);
            return;
        }
        if (bitmapFetchingDone()) {
            this.mMainHandler.sendEmptyMessage(1003);
            return;
        }
        if (this.needCompileFrame) {
            iMax = Math.max(this.imgWidth, ReportExperiment.MASK_REPORT);
        } else {
            iMax = -1;
        }
        this.veEditor.LJJJJIZL(this.seekPosAry[this.curSize.get()], iMax, new InterfaceC730850Seu() { // from class: X.1AQA
            @Override // X.InterfaceC730850Seu
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                return this.LIZ.lambda$handleGetCoverMessage$8(bArr, i, i2, i3, f);
            }
        });
    }

    public static /* synthetic */ Object lambda$getCoverWithoutSeek$2(C1AQB c1aqb, Task task) {
        if (c1aqb != null) {
            c1aqb.onFinish();
            return null;
        }
        return null;
    }

    private void onGetCoverError(int i, String str) {
        InterfaceC720290S7c interfaceC720290S7c = this.errorListener;
        if (interfaceC720290S7c != null) {
            interfaceC720290S7c.onError(i, str);
        }
    }

    public MvChooseCoverBitmapCreator setImgSize(int i, int i2) {
        this.imgWidth = i;
        this.imgHeight = i2;
        return this;
    }

    private int[] getCoverPosition(int i, int i2) {
        int[] iArr = new int[i2];
        int i3 = i / i2;
        for (int i4 = 0; i4 < i2; i4++) {
            iArr[i4] = i3 * i4;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCoverSeekDone$6(C1AQB c1aqb, Task task) {
        VECommonCallback vECommonCallback;
        C0S1H c0s1h = this.veEditor;
        if (c0s1h != null && (vECommonCallback = this.callback) != null) {
            c0s1h.LLIIIZ(vECommonCallback);
        }
        if (c1aqb != null) {
            c1aqb.onFinish();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onCoverSeekDone$5(Function function, String str) {
        try {
            Bitmap currDisplayImage = getCurrDisplayImage();
            if (currDisplayImage != null) {
                if (function != null) {
                    try {
                        currDisplayImage = (Bitmap) function.apply(currDisplayImage);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mv.cov.mvc", "lamcovseedon2", "java/lang/Exception", ProfileManager.VERSION);
                        onGetCoverError(-700, "MvChooseCoverBitmap onCoverSeekDone converter error");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                System.currentTimeMillis();
                if (!C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, currDisplayImage, new File(str))) {
                    onGetCoverError(-600, "MvChooseCoverBitmap onCoverSeekDone saveImageBitmap error");
                }
                C540660L2f.LJI(currDisplayImage);
                return null;
            }
            onGetCoverError(-500, "MvChooseCoverBitmap getCurrDisplayImage return null");
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.mv.cov.mvc", "lamcovseedon2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MvChooseCoverBitmap getCurrDisplayImage exception");
            sb.append(e2);
            onGetCoverError(-500, StringBuilderCache.release(sb));
            return null;
        }
    }

    private void initVECallback(final long j, final String str, final Function<Bitmap, Bitmap> function, final C1AQB c1aqb) {
        this.callback = new VECommonCallback() { // from class: X.1AQ6
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j2) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j2);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str2) {
                this.LIZ.lambda$initVECallback$4(j, str, function, c1aqb, i, i2, f, str2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBitmapList$7(int i, int i2, float f, String str) {
        if (i == 4101) {
            if (this.bitmapList.size() >= this.coverSize) {
                this.mMainHandler.sendEmptyMessage(1003);
            } else {
                this.mCoverHandler.sendEmptyMessage(1001);
            }
        }
    }

    private void onCoverSeekDone(long j, String str, Function<Bitmap, Bitmap> function, C1AQB c1aqb) {
        Task.callInBackground(new ACallableS35S1200000_46(this, str, function, 1)).continueWith(new AContinuationS322S0200000_46(this, c1aqb, 3), Task.UI_THREAD_EXECUTOR);
    }

    public void getBitmapList(Context context, C0S1H c0s1h, int i, InterfaceC1234480i7X interfaceC1234480i7X) {
        if (!isValidActivity(context)) {
            return;
        }
        StyleProgressDialog styleProgressDialogShow = StyleProgressDialog.show(context, context.getString(R.string.__res_0x7f11854f));
        this.concatDialog = styleProgressDialogShow;
        styleProgressDialogShow.setIndeterminate(true);
        this.listener = interfaceC1234480i7X;
        this.coverSize = i;
        this.veEditor = c0s1h;
        if (c0s1h == null) {
            this.mMainHandler.sendEmptyMessage(1003);
            return;
        }
        this.seekPosAry = getCoverPosition(c0s1h.getDuration(), this.coverSize);
        this.callback = new VECommonCallback() { // from class: X.1AQ5
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i2, int i3, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i2, i3, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i2, int i3, float f, String str) {
                this.LIZ.lambda$getBitmapList$7(i2, i3, f, str);
            }
        };
        c0s1h.pause();
        c0s1h.LJJJI(this.callback);
        c0s1h.LJJJJZ(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
    }

    private int getCoverWithoutSeek(C0S1H c0s1h, final String str, int i, final Function<Bitmap, Bitmap> function, final C1AQB c1aqb) {
        c0s1h.LJIILL();
        return c0s1h.LJLJJL(new int[]{i}, -1, -1, VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL, new InterfaceC730850Seu() { // from class: X.1AQ8
            @Override // X.InterfaceC730850Seu
            public final int LIZ(byte[] bArr, int i2, int i3, int i4, float f) {
                return this.LIZ.lambda$getCoverWithoutSeek$3(function, str, c1aqb, bArr, i2, i3, i4, f);
            }
        });
    }

    public MvChooseCoverBitmapCreator(C0S1H c0s1h, String str, int i, Function<Bitmap, Bitmap> function, C1AQB c1aqb) {
        this(c0s1h, str, i, function, null, c1aqb, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$getCoverWithoutSeek$1(int i, int i2, byte[] bArr, Function function, String str) {
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
            if (function != null) {
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = (Bitmap) function.apply(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mv.cov.mvc", "lam2covwitsee4", "java/lang/Exception", ProfileManager.VERSION);
                    onGetCoverError(-700, "MvChooseCoverBitmap getCoverWithoutSeek converter error");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return -1;
                }
            }
            System.currentTimeMillis();
            boolean zLJII = C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(str));
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            if (!zLJII) {
                onGetCoverError(-600, "MvChooseCoverBitmap getCoverWithoutSeek saveImageBitmap error");
                return -1;
            }
            return 0;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.mv.cov.mvc", "lam2covwitsee4", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MvChooseCoverBitmap getCoverWithoutSeek exception");
            sb.append(e2);
            onGetCoverError(-500, StringBuilderCache.release(sb));
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$handleGetCoverMessage$8(byte[] bArr, int i, int i2, int i3, float f) {
        if (bitmapFetchingDone()) {
            this.mMainHandler.sendEmptyMessage(1003);
            return 0;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        this.bitmapList.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        this.curSize.incrementAndGet();
        if (this.curSize.get() == 1) {
            ArrayList arrayList = new ArrayList(this.coverSize);
            for (int i4 = 0; i4 < this.coverSize; i4++) {
                arrayList.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
            Message message = new Message();
            message.obj = arrayList;
            message.what = 1002;
            this.mMainHandler.sendMessage(message);
        }
        if (this.curSize.get() < this.coverSize) {
            this.mCoverHandler.sendEmptyMessage(1001);
            return 0;
        }
        this.mMainHandler.sendEmptyMessage(1003);
        return 0;
    }

    public MvChooseCoverBitmapCreator(C0S1H c0s1h, String str, int i, InterfaceC720290S7c interfaceC720290S7c, C1AQB c1aqb, boolean z) {
        this(c0s1h, str, i, null, interfaceC720290S7c, c1aqb, false, z);
    }

    public MvChooseCoverBitmapCreator(C0S1H c0s1h, String str, int i, Function<Bitmap, Bitmap> function, InterfaceC720290S7c interfaceC720290S7c, C1AQB c1aqb) {
        this(c0s1h, str, i, function, interfaceC720290S7c, c1aqb, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$new$0(C0S1H c0s1h, String str, long j, int i, Function function, C1AQB c1aqb, boolean z) {
        getCoverInternal(c0s1h, str, j, i, function, c1aqb, z);
        return null;
    }

    private void getCoverInternal(C0S1H c0s1h, String str, long j, int i, Function<Bitmap, Bitmap> function, C1AQB c1aqb, boolean z) {
        int coverWithoutSeek;
        if (!z) {
            initVECallback(j, str, function, c1aqb);
            c0s1h.pause();
            c0s1h.LJJJI(this.callback);
            coverWithoutSeek = c0s1h.LJJJJZ(i, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
        } else {
            coverWithoutSeek = getCoverWithoutSeek(c0s1h, str, i, function, c1aqb);
        }
        if (coverWithoutSeek != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MvChooseCoverBitmap start time ");
            sb.append(i);
            sb.append(", seek error ");
            sb.append(coverWithoutSeek);
            onGetCoverError(-300, StringBuilderCache.release(sb));
        }
    }

    public MvChooseCoverBitmapCreator(C0S1H c0s1h, String str, int i, Function<Bitmap, Bitmap> function, InterfaceC720290S7c interfaceC720290S7c, C1AQB c1aqb, boolean z, boolean z2) {
        this(c0s1h, str, i, function, interfaceC720290S7c, c1aqb, z, z2, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$getCoverWithoutSeek$3(final Function function, final String str, C1AQB c1aqb, final byte[] bArr, int i, final int i2, final int i3, float f) {
        if (bArr == null) {
            return -1;
        }
        Task.callInBackground(new Callable() { // from class: X.1AQ9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$getCoverWithoutSeek$1(i2, i3, bArr, function, str);
            }
        }).continueWith(new AContinuationS690S0100000_46(c1aqb, 3), Task.UI_THREAD_EXECUTOR);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initVECallback$4(long j, String str, Function function, C1AQB c1aqb, int i, int i2, float f, String str2) {
        if (i != 4101 || this.isChooseSingleCoverFinish) {
            return;
        }
        this.isChooseSingleCoverFinish = true;
        onCoverSeekDone(j, str, function, c1aqb);
    }

    public MvChooseCoverBitmapCreator(final C0S1H c0s1h, final String str, final int i, final Function<Bitmap, Bitmap> function, InterfaceC720290S7c interfaceC720290S7c, final C1AQB c1aqb, final boolean z, boolean z2, long j) {
        final long jCurrentTimeMillis = j;
        this.bitmapList = Collections.synchronizedList(new ArrayList());
        this.coverSize = 7;
        this.needCompileFrame = false;
        this.curSize = new AtomicInteger(0);
        jCurrentTimeMillis = jCurrentTimeMillis <= 0 ? System.currentTimeMillis() : jCurrentTimeMillis;
        this.errorListener = interfaceC720290S7c;
        if (c0s1h == null) {
            onGetCoverError(-100, "MvChooseCoverBitmap veEditor is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            onGetCoverError(-200, "MvChooseCoverBitmap imgPath is null");
            return;
        }
        this.veEditor = c0s1h;
        try {
            if (FileUtils.LIZJ(str)) {
                Fresco.getImagePipeline().evictFromCache(Uri.fromFile(new File(str)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
            }
            if (z2) {
                Task.callInBackground(new Callable() { // from class: X.1AQ7
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.a.lambda$new$0(c0s1h, str, jCurrentTimeMillis, i, function, c1aqb, z);
                    }
                });
            } else {
                getCoverInternal(c0s1h, str, jCurrentTimeMillis, i, function, c1aqb, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mv.cov.mvc", "<i", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MvChooseCoverBitmap exception");
            sb.append(e);
            onGetCoverError(-400, StringBuilderCache.release(sb));
        }
    }
}
