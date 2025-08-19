package com.bytedance.unisus.unicorn;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.plugin.LoadMetric;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.uniservice.plugin.PluginGroup;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class UniApp {
    public final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    public long ptr;

    public final void destroy() {
        ReentrantReadWriteLock.WriteLock writeLock = this.lock.writeLock();
        writeLock.lock();
        long j = this.ptr;
        if (j != 0) {
            Unicorn.DestroyAppContext(j);
            this.ptr = 0L;
        }
        writeLock.unlock();
    }

    public final LoadMetric[] pluginLoadMetric() {
        LoadMetric[] loadMetricArr;
        ByteBuffer byteBufferSlice;
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j = this.ptr;
        if (j != 0) {
            ByteBuffer byteBufferAlloc = BufferPool.alloc();
            int iPluginLoadMetric = Unicorn.PluginLoadMetric(j, byteBufferAlloc);
            byteBufferAlloc.position(0).limit(byteBufferAlloc.capacity());
            com.bytedance.unisus.proto.Deserializer deserializer = new com.bytedance.unisus.proto.Deserializer(byteBufferAlloc);
            loadMetricArr = new LoadMetric[iPluginLoadMetric];
            for (int i = 0; i < iPluginLoadMetric; i++) {
                LoadMetric loadMetric = new LoadMetric();
                ByteBuffer buffer = deserializer.getBuffer();
                if (buffer.position() < buffer.limit() && deserializer.readId() == 10) {
                    buffer.position();
                    int varLen = deserializer.readVarLen();
                    int iPosition = buffer.position() + varLen;
                    ByteBuffer byteBufferSlice2 = buffer.slice();
                    byteBufferSlice2.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferSlice2.limit(varLen);
                    com.bytedance.unisus.proto.Deserializer deserializer2 = new com.bytedance.unisus.proto.Deserializer(byteBufferSlice2);
                    ByteBuffer buffer2 = deserializer2.getBuffer();
                    int iLimit = buffer2.limit();
                    int iPosition2 = buffer2.position();
                    while (iPosition2 < iLimit) {
                        int id = deserializer2.readId();
                        int iPosition3 = buffer2.position();
                        int i2 = id & 7;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 5) {
                                        iPosition2 = iPosition3 + 4;
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("An operation is not implemented: ");
                                        sb.append("unreachable");
                                        throw new NotImplementedError(StringBuilderCache.release(sb));
                                    }
                                } else {
                                    int varLen2 = deserializer2.readVarLen();
                                    iPosition2 = buffer2.position() + varLen2;
                                    byteBufferSlice = buffer2.slice();
                                    byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                                    byteBufferSlice.limit(varLen2);
                                    loadMetric._parse(id, byteBufferSlice);
                                    buffer2.position(iPosition2);
                                }
                            } else {
                                iPosition2 = iPosition3 + 8;
                            }
                        } else {
                            iPosition2 = iPosition3 + 1;
                        }
                        byteBufferSlice = buffer2;
                        loadMetric._parse(id, byteBufferSlice);
                        buffer2.position(iPosition2);
                    }
                    buffer.position(iPosition);
                }
                loadMetricArr[i] = loadMetric;
            }
            BufferPool.release(byteBufferAlloc);
        } else {
            loadMetricArr = null;
        }
        lock.unlock();
        return loadMetricArr;
    }

    public final void loadPlugin(String str) {
        Unicorn.LoadPlugin(this.ptr, str);
    }

    public UniApp(long j) {
        this.ptr = j;
    }

    public final void loadCoreJs(String str) {
        long j = this.ptr;
        if (j == 0) {
            return;
        }
        Unicorn.LoadCoreJs(j, str);
    }

    /* renamed from: locked, reason: collision with other method in class */
    private final void m638locked(Function1<? super Long, Unit> function1) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j = this.ptr;
        if (j != 0) {
            function1.invoke(Long.valueOf(j));
        }
        lock.unlock();
    }

    public final void loadPackage(String str) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j = this.ptr;
        if (j != 0) {
            Unicorn.LoadPackage(j, str);
        }
        lock.unlock();
    }

    private final <T> T locked(Function1<? super Long, ? extends T> function1) {
        T tInvoke;
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j = this.ptr;
        if (j != 0) {
            tInvoke = function1.invoke(Long.valueOf(j));
        } else {
            tInvoke = null;
        }
        lock.unlock();
        return tInvoke;
    }

    public final void webviewReady(int i) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j = this.ptr;
        if (j != 0) {
            Unicorn.WebviewReady(j, i, false, null, 0L);
        }
        lock.unlock();
    }

    public final LoadMetric preloadPlugin(PackageInfo packageInfo) {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        com.bytedance.unisus.proto.Serializer serializer = new com.bytedance.unisus.proto.Serializer(byteBufferAlloc);
        packageInfo._serialize(serializer);
        int iPreloadPlugin = Unicorn.PreloadPlugin(this.ptr, serializer.crop());
        LoadMetric loadMetric = new LoadMetric();
        byteBufferAlloc.position(0).limit(iPreloadPlugin);
        com.bytedance.unisus.proto.Deserializer deserializer = new com.bytedance.unisus.proto.Deserializer(byteBufferAlloc);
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
                        loadMetric._parse(id, byteBufferSlice);
                        buffer.position(iPosition);
                    }
                } else {
                    iPosition = iPosition2 + 8;
                }
            } else {
                iPosition = iPosition2 + 1;
            }
            byteBufferSlice = buffer;
            loadMetric._parse(id, byteBufferSlice);
            buffer.position(iPosition);
        }
        BufferPool.release(byteBufferAlloc);
        return loadMetric;
    }

    public final void invokeCallback(int i, String str) {
        long j = this.ptr;
        if (j == 0) {
            return;
        }
        Unicorn.InvokeCallback(j, i, str);
    }

    public final void sendToJSC(String str, ByteBuffer byteBuffer) {
        long j = this.ptr;
        if (j == 0) {
            return;
        }
        Unicorn.SendToJSC(j, str, byteBuffer);
    }

    public final String dumpJsStack(int i, long j) {
        String strDumpJsStack;
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j2 = this.ptr;
        if (j2 != 0) {
            strDumpJsStack = Unicorn.DumpJsStack(j2, i, j);
        } else {
            strDumpJsStack = null;
        }
        lock.unlock();
        return strDumpJsStack;
    }

    public final void invokeCallback(int i, ByteBuffer byteBuffer) {
        long j = this.ptr;
        if (j == 0) {
            return;
        }
        Unicorn.InvokeCallback(j, i, byteBuffer);
    }

    public final void setPluginGroup(PluginGroup pluginGroup, boolean z) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j = this.ptr;
        if (j != 0) {
            Unicorn.SetPluginGroup(j, pluginGroup.ptr, z);
        }
        lock.unlock();
    }

    public final void webviewEvent(int i, WebViewEvent webViewEvent) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j = this.ptr;
        if (j != 0) {
            Unicorn.WebviewEvent(j, i, webViewEvent.key);
        }
        lock.unlock();
    }

    public enum WebViewEvent {
        DESTROY(0),
        PAUSE(1),
        RESUME(2),
        LCP(3);

        public final int key;

        WebViewEvent(int i) {
            this.key = i;
        }
    }

    public final void sendToJSC(String str, String str2, int i) {
        long j = this.ptr;
        if (j == 0) {
            return;
        }
        Unicorn.SendToJSC(j, str, str2, i);
    }

    public final void webviewReady(int i, ByteBuffer byteBuffer, long j) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j2 = this.ptr;
        if (j2 != 0) {
            Unicorn.WebviewReady(j2, i, true, byteBuffer, j);
        }
        lock.unlock();
    }

    public final void initAppInfo(String str, String str2, long j, String str3, String str4, boolean z, boolean z2) {
        ReentrantReadWriteLock.ReadLock lock = this.lock.readLock();
        lock.lock();
        long j2 = this.ptr;
        if (j2 != 0) {
            Unicorn.InitAppInfo(j2, str, str2, String.valueOf(j), str3, str4, z, z2);
        }
        lock.unlock();
    }
}
