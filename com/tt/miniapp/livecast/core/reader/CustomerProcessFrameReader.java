package com.tt.miniapp.livecast.core.reader;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.miniapp.livecast.LiveCastUtil;
import com.tt.miniapp.livecast.core.FrameWriter;
import com.tt.miniapp.livecast.core.LiveCastCache;
import com.tt.miniapp.livecast.core.decoder.CaptureImageDecoder;
import com.tt.miniapp.livecast.core.decoder.LiveCastImageDecoder;
import com.tt.miniapp.livecast.core.decoder.MediaProjectorImageDecoder;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1020S0100000_35;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class CustomerProcessFrameReader implements IFrameReader {
    public final String appId;
    public Frame cacheFrame;
    public FrameWriter frameWriter;
    public long intervalMs;
    public boolean isReading;
    public final BdpHandler mCustomerHandler;
    public final HandlerThread mCustomerThread;
    public LiveCastImageDecoder mImageReader;
    public LiveCastConfig mLiveCastConfig;
    public final Object mLock;
    public final BdpHandler mProducerHandler;
    public final HandlerThread mProducerThread;
    public Rect mRect;
    public final int pushCacheFrameCount;
    public final int pushFrameDelay;

    public static final class Frame {
        public final Bitmap bitmap;
        public final long timestamp;

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public Frame(Bitmap bitmap, long j) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.timestamp = j;
        }
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Frame getCacheFrame() {
        return this.cacheFrame;
    }

    public final FrameWriter getFrameWriter() {
        return this.frameWriter;
    }

    public final Object getMLock() {
        return this.mLock;
    }

    public final Rect getMRect() {
        return this.mRect;
    }

    public final boolean isReading() {
        return this.isReading;
    }

    public final void pushFrameWhenSurfaceUpdated() {
        if (this.isReading) {
            BdpLogger.i("live_cast_importance_key", "surface update when reading");
        } else {
            this.mCustomerHandler.sendMessage(Message.obtain(this.mCustomerHandler, 1003));
        }
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public void release() {
        stop().certain(new ALambdaS1020S0100000_35(this, 4)).start();
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public Chain<Throwable> stop() {
        return Chain.Companion.create().map(new ALambdaS972S0100000_35(this, 49));
    }

    public final class CustomerHandler extends BdpHandler {
        public long mLastPushTs;
        public final /* synthetic */ CustomerProcessFrameReader this$0;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_tt_miniapp_livecast_core_reader_CustomerProcessFrameReader$CustomerHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        private final void acquireFrame() {
            long j;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object mLock = this.this$0.getMLock();
            CustomerProcessFrameReader customerProcessFrameReader = this.this$0;
            synchronized (mLock) {
                if (!customerProcessFrameReader.isReading()) {
                    return;
                }
                Frame cacheFrame = customerProcessFrameReader.getCacheFrame();
                customerProcessFrameReader.setCacheFrame(null);
                if (cacheFrame != null) {
                    CustomerProcessFrameReader customerProcessFrameReader2 = this.this$0;
                    long timestamp = cacheFrame.getTimestamp();
                    if (timestamp > this.mLastPushTs) {
                        FrameWriter frameWriter = customerProcessFrameReader2.getFrameWriter();
                        Bitmap bitmap = cacheFrame.getBitmap();
                        Rect mRect = customerProcessFrameReader2.getMRect();
                        if (mRect == null) {
                            mRect = new Rect();
                        }
                        frameWriter.pushFrame(bitmap, mRect);
                    }
                    this.mLastPushTs = timestamp;
                }
                Object mLock2 = this.this$0.getMLock();
                CustomerProcessFrameReader customerProcessFrameReader3 = this.this$0;
                synchronized (mLock2) {
                    if (customerProcessFrameReader3.isReading()) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        long j2 = customerProcessFrameReader3.intervalMs;
                        if (j2 > jCurrentTimeMillis2) {
                            j = j2 - jCurrentTimeMillis2;
                        } else {
                            j = 0;
                        }
                        customerProcessFrameReader3.acquireFrameDelay(j);
                    }
                }
            }
        }

        public void com_tt_miniapp_livecast_core_reader_CustomerProcessFrameReader$CustomerHandler_fork_by_async_handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i != 1002) {
                if (i == 1003) {
                    Chain.Companion.create().asList(new ALambdaS948S0100000_11(this.this$0, 590)).each(new ALambdaS972S0100000_35(this.this$0, 48)).start();
                    return;
                }
                return;
            }
            acquireFrame();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomerHandler(CustomerProcessFrameReader customerProcessFrameReader, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.this$0 = customerProcessFrameReader;
        }
    }

    private final LiveCastConfig getLiveCastConfig() {
        boolean z;
        LiveCastConfig liveCastConfig = this.mLiveCastConfig;
        if (liveCastConfig != null) {
            return liveCastConfig;
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_LIVE_CAST_CONFIG);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        BdpLogger.i("CustomerProcessFrameReader", "getListCastConfig:", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (jSONObject.optInt("downgrade_rgb_565", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        LiveCastConfig liveCastConfig2 = new LiveCastConfig(z, jSONObject.optInt("frame_produce_interval", 25), jSONObject.optInt("push_frame_delay", this.pushFrameDelay));
        this.mLiveCastConfig = liveCastConfig2;
        Intrinsics.checkNotNull(liveCastConfig2);
        return liveCastConfig2;
    }

    public final void setCacheFrame(Frame frame) {
        this.cacheFrame = frame;
    }

    public final void setMRect(Rect rect) {
        this.mRect = rect;
    }

    public final void setReading(boolean z) {
        this.isReading = z;
    }

    public final void setFrameWriter(FrameWriter frameWriter) {
        Intrinsics.checkNotNullParameter(frameWriter, "<set-?>");
        this.frameWriter = frameWriter;
    }

    public final void setLiveCoreSurface(Surface surface) {
        if (surface != null) {
            this.frameWriter.setSurface(surface);
        }
    }

    public final void acquireFrameDelay(long j) {
        this.mCustomerHandler.sendMessageDelayed(Message.obtain(this.mCustomerHandler, 1002), j);
    }

    public final class ProducerHandler extends BdpHandler {
        public final /* synthetic */ CustomerProcessFrameReader this$0;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_tt_miniapp_livecast_core_reader_CustomerProcessFrameReader$ProducerHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_tt_miniapp_livecast_core_reader_CustomerProcessFrameReader$ProducerHandler_fork_by_async_handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 1001) {
                Object obj = msg.obj;
                if (obj instanceof Frame) {
                    Object mLock = this.this$0.getMLock();
                    CustomerProcessFrameReader customerProcessFrameReader = this.this$0;
                    synchronized (mLock) {
                        if (customerProcessFrameReader.isReading()) {
                            Frame cacheFrame = customerProcessFrameReader.getCacheFrame();
                            customerProcessFrameReader.setCacheFrame((Frame) obj);
                            obj = cacheFrame;
                        }
                    }
                    Frame frame = (Frame) obj;
                    if (frame != null) {
                        LiveCastCache.INSTANCE.put(frame.getBitmap());
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProducerHandler(CustomerProcessFrameReader customerProcessFrameReader, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.this$0 = customerProcessFrameReader;
        }
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public void setFramePerSecond(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFramePerSecond fps:");
        sb.append(i);
        BdpLogger.i("CustomerProcessFrameReader", StringBuilderCache.release(sb));
        if (i <= 0) {
            return;
        }
        this.intervalMs = LiveCastUtil.fpsToIntervalMs(i);
    }

    public CustomerProcessFrameReader(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("frameReader-producer");
        this.mProducerThread = pthreadHandlerThreadV2;
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("frameReader-customer");
        this.mCustomerThread = pthreadHandlerThreadV22;
        this.mLock = new Object();
        this.frameWriter = new FrameWriter();
        this.pushFrameDelay = 300;
        this.intervalMs = 50L;
        this.pushCacheFrameCount = 3;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        ThreadMethodProxy.start(pthreadHandlerThreadV22);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mProducerThread.looper");
        ProducerHandler producerHandler = new ProducerHandler(this, looper);
        QmiHandler.setName2(producerHandler, "CustomerProcessFrameReader_<init>");
        this.mProducerHandler = producerHandler;
        Looper looper2 = pthreadHandlerThreadV22.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper2, "mCustomerThread.looper");
        CustomerHandler customerHandler = new CustomerHandler(this, looper2);
        QmiHandler.setName2(customerHandler, "CustomerProcessFrameReader_<init>");
        this.mCustomerHandler = customerHandler;
    }

    public static final class LiveCastConfig {
        public final boolean downgradeRgb565;
        public final long frameProduceInterval;
        public final long pushFrameDelay;

        public LiveCastConfig(boolean z, long j, long j2) {
            this.downgradeRgb565 = z;
            this.frameProduceInterval = j;
            this.pushFrameDelay = j2;
        }
    }

    public final LiveCastImageDecoder createImageReader(int i, int i2, int i3, int i4) {
        Bitmap.Config config;
        LiveCastConfig liveCastConfig = getLiveCastConfig();
        if (i == 2) {
            return new CaptureImageDecoder(i2, i3, i4, 3, this.mProducerHandler, 0L, null, null);
        }
        BdpHandler bdpHandler = this.mProducerHandler;
        long j = liveCastConfig.pushFrameDelay;
        if (liveCastConfig.downgradeRgb565) {
            config = Bitmap.Config.RGB_565;
        } else {
            config = null;
        }
        return new MediaProjectorImageDecoder(i2, i3, i4, 3, bdpHandler, j, config, Long.valueOf(liveCastConfig.frameProduceInterval));
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public Chain<Surface> start(final int i, final int i2, final int i3, final int i4, final Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return Chain.Companion.create().map(new Function2<Flow, Object, Surface>() { // from class: com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader.start.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Surface invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                CustomerProcessFrameReader.this.setMRect(rect);
                Object mLock = CustomerProcessFrameReader.this.getMLock();
                CustomerProcessFrameReader customerProcessFrameReader = CustomerProcessFrameReader.this;
                int i5 = i;
                int i6 = i2;
                int i7 = i3;
                int i8 = i4;
                synchronized (mLock) {
                    LiveCastImageDecoder liveCastImageDecoder = customerProcessFrameReader.mImageReader;
                    if (liveCastImageDecoder != null) {
                        Intrinsics.checkNotNull(liveCastImageDecoder);
                        liveCastImageDecoder.close();
                    }
                    LiveCastImageDecoder liveCastImageDecoderCreateImageReader = customerProcessFrameReader.createImageReader(i5, i6, i7, i8);
                    liveCastImageDecoderCreateImageReader.startReading();
                    customerProcessFrameReader.mImageReader = liveCastImageDecoderCreateImageReader;
                    customerProcessFrameReader.setReading(true);
                }
                CustomerProcessFrameReader.this.acquireFrameDelay(0L);
                LiveCastImageDecoder liveCastImageDecoder2 = CustomerProcessFrameReader.this.mImageReader;
                Intrinsics.checkNotNull(liveCastImageDecoder2);
                return liveCastImageDecoder2.getSurface();
            }
        });
    }
}
