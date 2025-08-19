package com.ss.avframework.livestreamv2.filter;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.buffer.VideoFrame;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class FilterVideoBufferPool {
    public final int mMaxSize;
    public final List<Recycle> mPools;
    public final Map<Integer, Recycle> mRecycles;
    public final boolean mSyncMode;

    public class Recycle implements Runnable {
        public CallbackRunnable _d_p;
        public final AtomicInteger mAtomicInteger = new AtomicInteger(0);
        public VideoFrame.IExtraData mExtraData;
        public GlTextureFrameBuffer mTextureBuffer;

        public void release() {
            this.mTextureBuffer = null;
        }

        public GlTextureFrameBuffer getBuffer() {
            return this.mTextureBuffer;
        }

        public VideoFrame.IExtraData getExtraData() {
            return this.mExtraData;
        }

        @Override // java.lang.Runnable
        public void run() {
            decRef();
        }

        public void addRef() {
            this.mAtomicInteger.incrementAndGet();
        }

        public void decRef() {
            this.mAtomicInteger.decrementAndGet();
        }

        public int getRefCounts() {
            return this.mAtomicInteger.get();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tex:");
            sb.append(this.mTextureBuffer.getTextureId());
            sb.append(",fb:");
            sb.append(this.mTextureBuffer.getFrameBufferId());
            sb.append(",w:");
            sb.append(this.mTextureBuffer.getWidth());
            sb.append(",h:");
            sb.append(this.mTextureBuffer.getHeight());
            return StringBuilderCache.release(sb);
        }

        public void setExtrData(VideoFrame.IExtraData iExtraData) {
            this.mExtraData = iExtraData;
        }

        public Recycle(GlTextureFrameBuffer glTextureFrameBuffer) {
            this.mTextureBuffer = glTextureFrameBuffer;
        }

        public void setSize(int i, int i2) {
            int textureId;
            GlTextureFrameBuffer glTextureFrameBuffer = this.mTextureBuffer;
            if (glTextureFrameBuffer != null) {
                int textureId2 = glTextureFrameBuffer.getTextureId();
                if (this.mTextureBuffer.setSize(i, i2) && (textureId = this.mTextureBuffer.getTextureId()) != textureId2) {
                    FilterVideoBufferPool.this.mRecycles.put(Integer.valueOf(textureId), this);
                    FilterVideoBufferPool.this.mRecycles.remove(Integer.valueOf(textureId2));
                }
            }
        }
    }

    public void release() {
        this.mRecycles.clear();
    }

    public int size() {
        return this.mPools.size();
    }

    private Recycle getRecycle() {
        for (Recycle recycle : this.mPools) {
            if (recycle.getRefCounts() == 0) {
                return recycle;
            }
        }
        return null;
    }

    public Recycle pop() {
        if (this.mPools.size() > 0) {
            return this.mPools.remove(0);
        }
        return null;
    }

    public FilterVideoBufferPool(int i) {
        this(i, false);
    }

    private void add(Recycle recycle) {
        this.mPools.add(recycle);
    }

    public Recycle getRecycleWithTexId(int i) {
        return this.mRecycles.get(Integer.valueOf(i));
    }

    public FilterVideoBufferPool(int i, boolean z) {
        this.mPools = new ArrayList();
        this.mMaxSize = i;
        this.mSyncMode = z;
        this.mRecycles = new ConcurrentHashMap();
    }

    public synchronized Recycle getBuffer(int i, int i2) {
        Recycle recycle = getRecycle();
        if (recycle == null) {
            if (this.mPools.size() < this.mMaxSize) {
                GlTextureFrameBuffer glTextureFrameBuffer = new GlTextureFrameBuffer(6408);
                recycle = new Recycle(glTextureFrameBuffer);
                add(recycle);
                glTextureFrameBuffer.setSize(i, i2);
                this.mRecycles.put(Integer.valueOf(glTextureFrameBuffer.getTextureId()), recycle);
                recycle.addRef();
            } else if (this.mSyncMode) {
                try {
                    Thread.sleep(5L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.FilterVideoBufferPool", "getBuffer", "java/lang/Exception", ProfileManager.VERSION);
                }
                return getBuffer(i, i2);
            }
        } else {
            recycle.addRef();
        }
        return recycle;
    }
}
