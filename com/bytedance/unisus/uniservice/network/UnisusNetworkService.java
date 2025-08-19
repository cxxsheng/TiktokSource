package com.bytedance.unisus.uniservice.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.Serializer;
import com.bytedance.unisus.proto.network.DownloadDataRequest;
import com.bytedance.unisus.proto.network.DownloadFileRequest;
import com.bytedance.unisus.proto.network.NetworkError;
import com.bytedance.unisus.proto.network.NetworkMetric;
import com.bytedance.unisus.proto.network.NetworkRequest;
import com.bytedance.unisus.proto.network.NetworkResponse;
import com.bytedance.unisus.unicorn.BufferPool;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NotImplementedError;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes30.dex */
public abstract class UnisusNetworkService {
    public static final Companion Companion = new Companion();

    private final native void initNetworkNative();

    @JvmStatic
    public static final native void onDownloadDataArrivedNative(long j, byte[] bArr, int i, int i2);

    @JvmStatic
    public static final native void onDownloadDataFailNative(long j, ByteBuffer byteBuffer);

    @JvmStatic
    public static final native void onDownloadDataStartNative(long j);

    @JvmStatic
    public static final native void onDownloadDataSuccessNative(long j);

    @JvmStatic
    public static final native void onDownloadFileFailNative(long j, ByteBuffer byteBuffer);

    @JvmStatic
    public static final native void onDownloadFileProgressNative(long j, float f);

    @JvmStatic
    public static final native void onDownloadFileStartNative(long j);

    @JvmStatic
    public static final native void onDownloadFileSuccessNative(long j);

    @JvmStatic
    public static final native void onRequestCompleteNative(long j, ByteBuffer byteBuffer);

    public abstract void downloadData(DownloadDataRequest downloadDataRequest, UnisusNetworkDownloadDataListener unisusNetworkDownloadDataListener);

    public abstract void downloadFile(DownloadFileRequest downloadFileRequest, UnisusNetworkDownloadFileListener unisusNetworkDownloadFileListener);

    public abstract void request(NetworkRequest networkRequest, UnisusNetworkRequestListener unisusNetworkRequestListener);

    public UnisusNetworkService() {
        initNetworkNative();
    }

    public static final class DownloadDataNativeListener implements UnisusNetworkDownloadDataListener {
        public final AtomicLong cbPtr;

        public final void finalize() {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                UnisusNetworkService.Companion.onDownloadDataFailNative(andSet, null);
            }
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadDataListener
        public void onDownloadStart() {
            long j = this.cbPtr.get();
            if (j != 0) {
                UnisusNetworkService.Companion.onDownloadDataStartNative(j);
            }
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadDataListener
        public void onDownloadSuccess() {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                UnisusNetworkService.Companion.onDownloadDataSuccessNative(andSet);
            }
        }

        public DownloadDataNativeListener(long j) {
            this.cbPtr = new AtomicLong(j);
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadDataListener
        public void onDownloadFail(NetworkError networkError) {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                try {
                    Serializer serializer = new Serializer(byteBufferAlloc);
                    networkError._serialize(serializer);
                    UnisusNetworkService.Companion.onDownloadDataFailNative(andSet, serializer.crop());
                } finally {
                    BufferPool.release(byteBufferAlloc);
                }
            }
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadDataListener
        public void onDownloadDataArrived(byte[] bArr, int i, int i2) {
            long j = this.cbPtr.get();
            if (j != 0) {
                UnisusNetworkService.Companion.onDownloadDataArrivedNative(j, bArr, i, i2);
            }
        }
    }

    public static final class DownloadFileNativeListener implements UnisusNetworkDownloadFileListener {
        public final AtomicLong cbPtr;

        public final void finalize() {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                UnisusNetworkService.Companion.onDownloadFileFailNative(andSet, null);
            }
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadFileListener
        public void onDownloadStart() {
            long j = this.cbPtr.get();
            if (j != 0) {
                UnisusNetworkService.Companion.onDownloadFileStartNative(j);
            }
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadFileListener
        public void onDownloadSuccess() {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                UnisusNetworkService.Companion.onDownloadFileSuccessNative(andSet);
            }
        }

        public DownloadFileNativeListener(long j) {
            this.cbPtr = new AtomicLong(j);
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadFileListener
        public void onDownloadProgress(float f) {
            long j = this.cbPtr.get();
            if (j != 0) {
                UnisusNetworkService.Companion.onDownloadFileProgressNative(j, f);
            }
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkDownloadFileListener
        public void onDownloadFail(NetworkError networkError) {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                try {
                    Serializer serializer = new Serializer(byteBufferAlloc);
                    networkError._serialize(serializer);
                    UnisusNetworkService.Companion.onDownloadFileFailNative(andSet, serializer.crop());
                } finally {
                    BufferPool.release(byteBufferAlloc);
                }
            }
        }
    }

    public static final class NativeRequestListener implements UnisusNetworkRequestListener {
        public final AtomicLong cbPtr;

        public final void finalize() {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                UnisusNetworkService.Companion.onRequestCompleteNative(andSet, null);
            }
        }

        public NativeRequestListener(long j) {
            this.cbPtr = new AtomicLong(j);
        }

        @Override // com.bytedance.unisus.uniservice.network.UnisusNetworkRequestListener
        public void onRequestComplete(NetworkResponse networkResponse) {
            long andSet = this.cbPtr.getAndSet(0L);
            if (andSet != 0) {
                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                try {
                    Serializer serializer = new Serializer(byteBufferAlloc);
                    networkResponse._serialize(serializer);
                    UnisusNetworkService.Companion.onRequestCompleteNative(andSet, serializer.crop());
                } finally {
                    BufferPool.release(byteBufferAlloc);
                }
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final void onDownloadDataStartNative(long j) {
            UnisusNetworkService.onDownloadDataStartNative(j);
        }

        @JvmStatic
        public final void onDownloadDataSuccessNative(long j) {
            UnisusNetworkService.onDownloadDataSuccessNative(j);
        }

        @JvmStatic
        public final void onDownloadFileStartNative(long j) {
            UnisusNetworkService.onDownloadFileStartNative(j);
        }

        @JvmStatic
        public final void onDownloadFileSuccessNative(long j) {
            UnisusNetworkService.onDownloadFileSuccessNative(j);
        }

        @JvmStatic
        public final void onDownloadDataFailNative(long j, ByteBuffer byteBuffer) {
            UnisusNetworkService.onDownloadDataFailNative(j, byteBuffer);
        }

        @JvmStatic
        public final void onDownloadFileFailNative(long j, ByteBuffer byteBuffer) {
            UnisusNetworkService.onDownloadFileFailNative(j, byteBuffer);
        }

        @JvmStatic
        public final void onDownloadFileProgressNative(long j, float f) {
            UnisusNetworkService.onDownloadFileProgressNative(j, f);
        }

        @JvmStatic
        public final void onRequestCompleteNative(long j, ByteBuffer byteBuffer) {
            UnisusNetworkService.onRequestCompleteNative(j, byteBuffer);
        }

        @JvmStatic
        public final void onDownloadDataArrivedNative(long j, byte[] bArr, int i, int i2) {
            UnisusNetworkService.onDownloadDataArrivedNative(j, bArr, i, i2);
        }
    }

    private final void downloadData(ByteBuffer byteBuffer, long j) {
        ByteBuffer byteBufferSlice;
        DownloadDataNativeListener downloadDataNativeListener = new DownloadDataNativeListener(j);
        try {
            DownloadDataRequest downloadDataRequest = new DownloadDataRequest(new String[0]);
            Deserializer deserializer = new Deserializer(byteBuffer);
            ByteBuffer buffer = deserializer.getBuffer();
            int iLimit = buffer.limit();
            int iPosition = buffer.position();
            while (iPosition < iLimit) {
                int id = deserializer.readId();
                int iPosition2 = buffer.position();
                int i = id & 7;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 5) {
                                iPosition = iPosition2 + 4;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("An operation is not implemented: ");
                                sb.append("unreachable");
                                throw new NotImplementedError(StringBuilderCache.release(sb));
                            }
                        } else {
                            int varLen = deserializer.readVarLen();
                            iPosition = buffer.position() + varLen;
                            byteBufferSlice = buffer.slice();
                            byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferSlice.limit(varLen);
                            downloadDataRequest._parse(id, byteBufferSlice);
                            buffer.position(iPosition);
                        }
                    } else {
                        iPosition = iPosition2 + 8;
                    }
                } else {
                    iPosition = iPosition2 + 1;
                }
                byteBufferSlice = buffer;
                downloadDataRequest._parse(id, byteBufferSlice);
                buffer.position(iPosition);
            }
            downloadData(downloadDataRequest, downloadDataNativeListener);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.n.UnisusNetworkService", "dowd", "java/lang/Throwable", ProfileManager.VERSION);
            NetworkError.ErrorType errorType = NetworkError.ErrorType.UNKNOWN_EXCEPTION;
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            downloadDataNativeListener.onDownloadFail(new NetworkError(errorType, 0, message));
        }
    }

    private final void downloadFile(ByteBuffer byteBuffer, long j) {
        ByteBuffer byteBufferSlice;
        DownloadFileNativeListener downloadFileNativeListener = new DownloadFileNativeListener(j);
        try {
            DownloadFileRequest downloadFileRequest = new DownloadFileRequest("", "", new String[0]);
            Deserializer deserializer = new Deserializer(byteBuffer);
            ByteBuffer buffer = deserializer.getBuffer();
            int iLimit = buffer.limit();
            int iPosition = buffer.position();
            while (iPosition < iLimit) {
                int id = deserializer.readId();
                int iPosition2 = buffer.position();
                int i = id & 7;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 5) {
                                iPosition = iPosition2 + 4;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("An operation is not implemented: ");
                                sb.append("unreachable");
                                throw new NotImplementedError(StringBuilderCache.release(sb));
                            }
                        } else {
                            int varLen = deserializer.readVarLen();
                            iPosition = buffer.position() + varLen;
                            byteBufferSlice = buffer.slice();
                            byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferSlice.limit(varLen);
                            downloadFileRequest._parse(id, byteBufferSlice);
                            buffer.position(iPosition);
                        }
                    } else {
                        iPosition = iPosition2 + 8;
                    }
                } else {
                    iPosition = iPosition2 + 1;
                }
                byteBufferSlice = buffer;
                downloadFileRequest._parse(id, byteBufferSlice);
                buffer.position(iPosition);
            }
            downloadFile(downloadFileRequest, downloadFileNativeListener);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.n.UnisusNetworkService", "dowfi", "java/lang/Throwable", ProfileManager.VERSION);
            NetworkError.ErrorType errorType = NetworkError.ErrorType.UNKNOWN_EXCEPTION;
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            downloadFileNativeListener.onDownloadFail(new NetworkError(errorType, 0, message));
        }
    }

    private final void request(ByteBuffer byteBuffer, long j) {
        ByteBuffer byteBufferSlice;
        NativeRequestListener nativeRequestListener = new NativeRequestListener(j);
        try {
            NetworkRequest networkRequest = new NetworkRequest();
            Deserializer deserializer = new Deserializer(byteBuffer);
            ByteBuffer buffer = deserializer.getBuffer();
            int iLimit = buffer.limit();
            int iPosition = buffer.position();
            while (iPosition < iLimit) {
                int id = deserializer.readId();
                int iPosition2 = buffer.position();
                int i = id & 7;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 5) {
                                iPosition = iPosition2 + 4;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("An operation is not implemented: ");
                                sb.append("unreachable");
                                throw new NotImplementedError(StringBuilderCache.release(sb));
                            }
                        } else {
                            int varLen = deserializer.readVarLen();
                            iPosition = buffer.position() + varLen;
                            byteBufferSlice = buffer.slice();
                            byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferSlice.limit(varLen);
                            networkRequest._parse(id, byteBufferSlice);
                            buffer.position(iPosition);
                        }
                    } else {
                        iPosition = iPosition2 + 8;
                    }
                } else {
                    iPosition = iPosition2 + 1;
                }
                byteBufferSlice = buffer;
                networkRequest._parse(id, byteBufferSlice);
                buffer.position(iPosition);
            }
            try {
                request(networkRequest, nativeRequestListener);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.uni3.uni7.n.UnisusNetworkService", "re", "java/lang/Throwable", ProfileManager.VERSION);
                NetworkError.ErrorType errorType = NetworkError.ErrorType.UNKNOWN_EXCEPTION;
                String message = th.getMessage();
                if (message == null) {
                    message = th.toString();
                }
                nativeRequestListener.onRequestComplete(new NetworkResponse(0, 0L, null, new NetworkMetric(), MapsKt__MapsKt.emptyMap(), new NetworkError(errorType, 0, message)));
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
