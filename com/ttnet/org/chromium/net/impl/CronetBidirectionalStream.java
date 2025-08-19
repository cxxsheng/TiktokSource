package com.ttnet.org.chromium.net.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.net.BidirectionalStream;
import com.ttnet.org.chromium.net.CronetException;
import com.ttnet.org.chromium.net.ExperimentalBidirectionalStream;
import com.ttnet.org.chromium.net.RequestFinishedInfo;
import com.ttnet.org.chromium.net.impl.UrlResponseInfoImpl;
import com.ttnet.org.chromium.net.impl.VersionSafeCallbacks;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes49.dex */
public class CronetBidirectionalStream extends ExperimentalBidirectionalStream {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final VersionSafeCallbacks.BidirectionalStreamCallback mCallback;
    public final boolean mDelayRequestHeadersUntilFirstFlush;
    public boolean mEndOfStreamWritten;
    public CronetException mException;
    public final Executor mExecutor;
    public final String mInitialMethod;
    public final int mInitialPriority;
    public final String mInitialUrl;
    public RequestFinishedInfo.Metrics mMetrics;
    public long mNativeStream;
    public final long mNetworkHandle;
    public Runnable mOnDestroyedCallbackForTesting;
    public OnReadCompletedRunnable mOnReadCompletedTask;
    public final Collection<Object> mRequestAnnotations;
    public final CronetUrlRequestContext mRequestContext;
    public final String[] mRequestHeaders;
    public boolean mRequestHeadersSent;
    public UrlResponseInfoImpl mResponseInfo;
    public final int mTrafficStatsTag;
    public final boolean mTrafficStatsTagSet;
    public final int mTrafficStatsUid;
    public final boolean mTrafficStatsUidSet;
    public final Object mNativeStreamLock = new Object();
    public int mReadState = 0;
    public int mWriteState = 0;
    public LinkedList<ByteBuffer> mPendingData = new LinkedList<>();
    public LinkedList<ByteBuffer> mFlushData = new LinkedList<>();

    public interface Natives {
        long createBidirectionalStream(CronetBidirectionalStream cronetBidirectionalStream, long j, boolean z, boolean z2, int i, boolean z3, int i2, long j2);

        void destroy(long j, CronetBidirectionalStream cronetBidirectionalStream, boolean z);

        boolean readData(long j, CronetBidirectionalStream cronetBidirectionalStream, ByteBuffer byteBuffer, int i, int i2);

        void sendRequestHeaders(long j, CronetBidirectionalStream cronetBidirectionalStream);

        int start(long j, CronetBidirectionalStream cronetBidirectionalStream, String str, int i, String str2, String[] strArr, boolean z);

        boolean writevData(long j, CronetBidirectionalStream cronetBidirectionalStream, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, boolean z);
    }

    private void onCanceled() {
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                    cronetBidirectionalStream.mCallback.onCanceled(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo);
                } catch (Exception e) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onCanceled method", e);
                }
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.BidirectionalStream
    public boolean isDone() {
        boolean zIsDoneLocked;
        synchronized (this.mNativeStreamLock) {
            zIsDoneLocked = isDoneLocked();
        }
        return zIsDoneLocked;
    }

    public boolean isDoneLocked() {
        if (this.mReadState != 0 && this.mNativeStream == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ttnet.org.chromium.net.BidirectionalStream
    public void cancel() {
        synchronized (this.mNativeStreamLock) {
            if (!isDoneLocked() && this.mReadState != 0) {
                this.mWriteState = 5;
                this.mReadState = 5;
                destroyNativeStreamLocked(true);
            }
        }
    }

    public List<ByteBuffer> getFlushDataForTesting() {
        LinkedList linkedList;
        synchronized (this.mNativeStreamLock) {
            linkedList = new LinkedList();
            Iterator<ByteBuffer> it = this.mFlushData.iterator();
            while (it.hasNext()) {
                linkedList.add(it.next().asReadOnlyBuffer());
            }
        }
        return linkedList;
    }

    public List<ByteBuffer> getPendingDataForTesting() {
        LinkedList linkedList;
        synchronized (this.mNativeStreamLock) {
            linkedList = new LinkedList();
            Iterator<ByteBuffer> it = this.mPendingData.iterator();
            while (it.hasNext()) {
                linkedList.add(it.next().asReadOnlyBuffer());
            }
        }
        return linkedList;
    }

    public void maybeOnSucceededOnExecutor() {
        synchronized (this.mNativeStreamLock) {
            if (isDoneLocked()) {
                return;
            }
            if (this.mWriteState == 10 && this.mReadState == 4) {
                this.mWriteState = 7;
                this.mReadState = 7;
                destroyNativeStreamLocked(false);
                try {
                    this.mCallback.onSucceeded(this, this.mResponseInfo);
                } catch (Exception e) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onSucceeded method", e);
                }
            }
        }
    }

    public final class OnReadCompletedRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public ByteBuffer mByteBuffer;
        public boolean mEndOfStream;

        @Override // java.lang.Runnable
        public void run() {
            try {
                ByteBuffer byteBuffer = this.mByteBuffer;
                this.mByteBuffer = null;
                synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                    if (CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    boolean z = this.mEndOfStream;
                    boolean z2 = false;
                    if (z) {
                        CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                        cronetBidirectionalStream.mReadState = 4;
                        if (cronetBidirectionalStream.mWriteState == 10) {
                            z2 = true;
                        }
                    } else {
                        CronetBidirectionalStream.this.mReadState = 2;
                    }
                    CronetBidirectionalStream cronetBidirectionalStream2 = CronetBidirectionalStream.this;
                    cronetBidirectionalStream2.mCallback.onReadCompleted(cronetBidirectionalStream2, cronetBidirectionalStream2.mResponseInfo, byteBuffer, z);
                    if (z2) {
                        CronetBidirectionalStream.this.maybeOnSucceededOnExecutor();
                    }
                }
            } catch (Exception e) {
                CronetBidirectionalStream.this.onCallbackException(e);
            }
        }

        public OnReadCompletedRunnable() {
        }
    }

    public final class OnWriteCompletedRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public ByteBuffer mByteBuffer;
        public final boolean mEndOfStream;

        @Override // java.lang.Runnable
        public void run() {
            try {
                ByteBuffer byteBuffer = this.mByteBuffer;
                this.mByteBuffer = null;
                synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                    if (CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    boolean z = this.mEndOfStream;
                    boolean z2 = false;
                    if (z) {
                        CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                        cronetBidirectionalStream.mWriteState = 10;
                        if (cronetBidirectionalStream.mReadState == 4) {
                            z2 = true;
                        }
                    }
                    CronetBidirectionalStream cronetBidirectionalStream2 = CronetBidirectionalStream.this;
                    cronetBidirectionalStream2.mCallback.onWriteCompleted(cronetBidirectionalStream2, cronetBidirectionalStream2.mResponseInfo, byteBuffer, z);
                    if (z2) {
                        CronetBidirectionalStream.this.maybeOnSucceededOnExecutor();
                    }
                }
            } catch (Exception e) {
                CronetBidirectionalStream.this.onCallbackException(e);
            }
        }

        public OnWriteCompletedRunnable(ByteBuffer byteBuffer, boolean z) {
            this.mByteBuffer = byteBuffer;
            this.mEndOfStream = z;
        }
    }

    private void sendFlushDataLocked() {
        boolean z;
        int size = this.mFlushData.size();
        ByteBuffer[] byteBufferArr = new ByteBuffer[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        for (int i = 0; i < size; i++) {
            ByteBuffer byteBufferPoll = this.mFlushData.poll();
            byteBufferArr[i] = byteBufferPoll;
            iArr[i] = byteBufferPoll.position();
            iArr2[i] = byteBufferPoll.limit();
        }
        this.mWriteState = 9;
        this.mRequestHeadersSent = true;
        Natives natives = CronetBidirectionalStreamJni.get();
        long j = this.mNativeStream;
        if (this.mEndOfStreamWritten && this.mPendingData.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (natives.writevData(j, this, byteBufferArr, iArr, iArr2, z)) {
            return;
        }
        this.mWriteState = 8;
        throw new IllegalArgumentException("Unable to call native writev.");
    }

    @Override // com.ttnet.org.chromium.net.BidirectionalStream
    public void flush() {
        int i;
        synchronized (this.mNativeStreamLock) {
            if (!isDoneLocked() && ((i = this.mWriteState) == 8 || i == 9)) {
                if (this.mPendingData.isEmpty() && this.mFlushData.isEmpty()) {
                    if (!this.mRequestHeadersSent) {
                        this.mRequestHeadersSent = true;
                        CronetBidirectionalStreamJni.get().sendRequestHeaders(this.mNativeStream, this);
                        if (!doesMethodAllowWriteData(this.mInitialMethod)) {
                            this.mWriteState = 10;
                        }
                    }
                    return;
                }
                if (!this.mPendingData.isEmpty()) {
                    this.mFlushData.addAll(this.mPendingData);
                    this.mPendingData.clear();
                }
                if (this.mWriteState == 9) {
                    return;
                }
                sendFlushDataLocked();
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.BidirectionalStream
    public void start() {
        boolean z;
        boolean z2;
        synchronized (this.mNativeStreamLock) {
            if (this.mReadState == 0) {
                try {
                    Natives natives = CronetBidirectionalStreamJni.get();
                    long urlRequestContextAdapter = this.mRequestContext.getUrlRequestContextAdapter();
                    if (!this.mDelayRequestHeadersUntilFirstFlush) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.mNativeStream = natives.createBidirectionalStream(this, urlRequestContextAdapter, z, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mNetworkHandle);
                    this.mRequestContext.onRequestStarted();
                    Natives natives2 = CronetBidirectionalStreamJni.get();
                    long j = this.mNativeStream;
                    String str = this.mInitialUrl;
                    int i = this.mInitialPriority;
                    String str2 = this.mInitialMethod;
                    String[] strArr = this.mRequestHeaders;
                    if (!doesMethodAllowWriteData(str2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int iStart = natives2.start(j, this, str, i, str2, strArr, z2);
                    if (iStart != -1) {
                        if (iStart <= 0) {
                            this.mWriteState = 1;
                            this.mReadState = 1;
                        } else {
                            int i2 = iStart - 1;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Invalid header ");
                            sb.append(this.mRequestHeaders[i2]);
                            sb.append("=");
                            sb.append(this.mRequestHeaders[i2 + 1]);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Invalid http method ");
                        sb2.append(this.mInitialMethod);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                } catch (RuntimeException e) {
                    destroyNativeStreamLocked(false);
                    throw e;
                }
            } else {
                throw new IllegalStateException("Stream is already started.");
            }
        }
    }

    public void setOnDestroyedCallbackForTesting(Runnable runnable) {
        this.mOnDestroyedCallbackForTesting = runnable;
    }

    private void failWithException(final CronetException cronetException) {
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CronetBidirectionalStream.this.failWithExceptionOnExecutor(cronetException);
            }
        });
    }

    private void onStreamReady(final boolean z) {
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000d, B:8:0x000f, B:10:0x0020, B:12:0x0026, B:13:0x002a, B:15:0x002c), top: B:24:0x0005 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r3 = this;
                    com.ttnet.org.chromium.net.impl.CronetBidirectionalStream r0 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.this
                    java.lang.Object r2 = r0.mNativeStreamLock
                    monitor-enter(r2)
                    com.ttnet.org.chromium.net.impl.CronetBidirectionalStream r0 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.this     // Catch: java.lang.Throwable -> L42
                    boolean r0 = r0.isDoneLocked()     // Catch: java.lang.Throwable -> L42
                    if (r0 == 0) goto Lf
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
                    return
                Lf:
                    com.ttnet.org.chromium.net.impl.CronetBidirectionalStream r1 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.this     // Catch: java.lang.Throwable -> L42
                    boolean r0 = r2     // Catch: java.lang.Throwable -> L42
                    r1.mRequestHeadersSent = r0     // Catch: java.lang.Throwable -> L42
                    r0 = 2
                    r1.mReadState = r0     // Catch: java.lang.Throwable -> L42
                    java.lang.String r0 = r1.mInitialMethod     // Catch: java.lang.Throwable -> L42
                    boolean r0 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.doesMethodAllowWriteData(r0)     // Catch: java.lang.Throwable -> L42
                    if (r0 != 0) goto L2c
                    com.ttnet.org.chromium.net.impl.CronetBidirectionalStream r1 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.this     // Catch: java.lang.Throwable -> L42
                    boolean r0 = r1.mRequestHeadersSent     // Catch: java.lang.Throwable -> L42
                    if (r0 == 0) goto L2c
                    r0 = 10
                    r1.mWriteState = r0     // Catch: java.lang.Throwable -> L42
                L2a:
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
                    goto L33
                L2c:
                    com.ttnet.org.chromium.net.impl.CronetBidirectionalStream r1 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.this     // Catch: java.lang.Throwable -> L42
                    r0 = 8
                    r1.mWriteState = r0     // Catch: java.lang.Throwable -> L42
                    goto L2a
                L33:
                    com.ttnet.org.chromium.net.impl.CronetBidirectionalStream r1 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.this     // Catch: java.lang.Exception -> L3b
                    com.ttnet.org.chromium.net.impl.VersionSafeCallbacks$BidirectionalStreamCallback r0 = r1.mCallback     // Catch: java.lang.Exception -> L3b
                    r0.onStreamReady(r1)     // Catch: java.lang.Exception -> L3b
                    return
                L3b:
                    r1 = move-exception
                    com.ttnet.org.chromium.net.impl.CronetBidirectionalStream r0 = com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.this
                    r0.onCallbackException(r1)
                    return
                L42:
                    r0 = move-exception
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.AnonymousClass1.run():void");
            }
        });
    }

    public static int convertStreamPriority(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        throw new IllegalArgumentException("Invalid stream priority.");
    }

    public static boolean doesMethodAllowWriteData(String str) {
        if (!str.equals("GET") && !str.equals("HEAD")) {
            return true;
        }
        return false;
    }

    public static ArrayList<Map.Entry<String, String>> headersListFromStrings(String[] strArr) {
        ArrayList<Map.Entry<String, String>> arrayList = new ArrayList<>(strArr.length / 2);
        for (int i = 0; i < strArr.length; i += 2) {
            arrayList.add(new AbstractMap.SimpleImmutableEntry(strArr[i], strArr[i + 1]));
        }
        return arrayList;
    }

    private void onResponseTrailersReceived(String[] strArr) {
        final UrlResponseInfoImpl.HeaderBlockImpl headerBlockImpl = new UrlResponseInfoImpl.HeaderBlockImpl(headersListFromStrings(strArr));
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                    if (CronetBidirectionalStream.this.isDoneLocked()) {
                        return;
                    }
                    try {
                        CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                        cronetBidirectionalStream.mCallback.onResponseTrailersReceived(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo, headerBlockImpl);
                    } catch (Exception e) {
                        CronetBidirectionalStream.this.onCallbackException(e);
                    }
                }
            }
        });
    }

    public void onCallbackException(Exception exc) {
        CallbackExceptionImpl callbackExceptionImpl = new CallbackExceptionImpl("CalledByNative method has thrown an exception", exc);
        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in CalledByNative method", exc);
        failWithExceptionOnExecutor(callbackExceptionImpl);
    }

    private void destroyNativeStreamLocked(boolean z) {
        String str = CronetUrlRequestContext.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyNativeStreamLocked ");
        sb.append(toString());
        Log.i(str, StringBuilderCache.release(sb), new Object[0]);
        if (this.mNativeStream == 0) {
            return;
        }
        CronetBidirectionalStreamJni.get().destroy(this.mNativeStream, this, z);
        this.mRequestContext.onRequestDestroyed();
        this.mNativeStream = 0L;
        Runnable runnable = this.mOnDestroyedCallbackForTesting;
        if (runnable != null) {
            runnable.run();
        }
    }

    private void postTaskToExecutor(Runnable runnable) {
        try {
            this.mExecutor.execute(runnable);
        } catch (RejectedExecutionException e) {
            Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", e);
            synchronized (this.mNativeStreamLock) {
                this.mWriteState = 6;
                this.mReadState = 6;
                destroyNativeStreamLocked(false);
            }
        }
    }

    public static String[] stringsFromHeaderList(List<Map.Entry<String, String>> list) {
        String[] strArr = new String[list.size() * 2];
        int i = 0;
        for (Map.Entry<String, String> entry : list) {
            int i2 = i + 1;
            strArr[i] = entry.getKey();
            i = i2 + 1;
            strArr[i2] = entry.getValue();
        }
        return strArr;
    }

    public void failWithExceptionOnExecutor(CronetException cronetException) {
        this.mException = cronetException;
        synchronized (this.mNativeStreamLock) {
            if (isDoneLocked()) {
                return;
            }
            this.mWriteState = 6;
            this.mReadState = 6;
            destroyNativeStreamLocked(false);
            try {
                this.mCallback.onFailed(this, this.mResponseInfo, cronetException);
            } catch (Exception e) {
                Log.e(CronetUrlRequestContext.LOG_TAG, "Exception notifying of failed request", e);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.BidirectionalStream
    public void read(ByteBuffer byteBuffer) {
        synchronized (this.mNativeStreamLock) {
            Preconditions.checkHasRemaining(byteBuffer);
            Preconditions.checkDirect(byteBuffer);
            if (this.mReadState == 2) {
                if (isDoneLocked()) {
                    return;
                }
                if (this.mOnReadCompletedTask == null) {
                    this.mOnReadCompletedTask = new OnReadCompletedRunnable();
                }
                this.mReadState = 3;
                if (CronetBidirectionalStreamJni.get().readData(this.mNativeStream, this, byteBuffer, byteBuffer.position(), byteBuffer.limit())) {
                    return;
                }
                this.mReadState = 2;
                throw new IllegalArgumentException("Unable to call native read");
            }
            throw new IllegalStateException("Unexpected read attempt.");
        }
    }

    @Override // com.ttnet.org.chromium.net.BidirectionalStream
    public void write(ByteBuffer byteBuffer, boolean z) {
        synchronized (this.mNativeStreamLock) {
            Preconditions.checkDirect(byteBuffer);
            if (!byteBuffer.hasRemaining() && !z) {
                throw new IllegalArgumentException("Empty buffer before end of stream.");
            }
            if (!this.mEndOfStreamWritten) {
                if (isDoneLocked()) {
                    return;
                }
                this.mPendingData.add(byteBuffer);
                if (z) {
                    this.mEndOfStreamWritten = true;
                }
                return;
            }
            throw new IllegalArgumentException("Write after writing end of stream.");
        }
    }

    private void onResponseHeadersReceived(int i, String str, String[] strArr, long j) {
        try {
            this.mResponseInfo = prepareResponseInfoOnNetworkThread(i, str, strArr, j);
            postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    synchronized (CronetBidirectionalStream.this.mNativeStreamLock) {
                        if (CronetBidirectionalStream.this.isDoneLocked()) {
                            return;
                        }
                        CronetBidirectionalStream cronetBidirectionalStream = CronetBidirectionalStream.this;
                        cronetBidirectionalStream.mReadState = 2;
                        try {
                            cronetBidirectionalStream.mCallback.onResponseHeadersReceived(cronetBidirectionalStream, cronetBidirectionalStream.mResponseInfo);
                        } catch (Exception e) {
                            CronetBidirectionalStream.this.onCallbackException(e);
                        }
                    }
                }
            });
        } catch (Exception unused) {
            failWithException(new CronetExceptionImpl("Cannot prepare ResponseInfo", null));
        }
    }

    private UrlResponseInfoImpl prepareResponseInfoOnNetworkThread(int i, String str, String[] strArr, long j) {
        return new UrlResponseInfoImpl(Arrays.asList(this.mInitialUrl), i, "", headersListFromStrings(strArr), false, str, null, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onWritevCompleted(java.nio.ByteBuffer[] r6, int[] r7, int[] r8, boolean r9) {
        /*
            r5 = this;
            java.lang.Object r1 = r5.mNativeStreamLock
            monitor-enter(r1)
            boolean r0 = r5.isDoneLocked()     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto Lb
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            return
        Lb:
            r0 = 8
            r5.mWriteState = r0     // Catch: java.lang.Throwable -> L58
            java.util.LinkedList<java.nio.ByteBuffer> r0 = r5.mFlushData     // Catch: java.lang.Throwable -> L58
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L58
            if (r0 != 0) goto L1a
            r5.sendFlushDataLocked()     // Catch: java.lang.Throwable -> L58
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L1c:
            int r0 = r6.length
            if (r4 >= r0) goto L57
            r3 = r6[r4]
            int r1 = r3.position()
            r0 = r7[r4]
            if (r1 != r0) goto L4c
            int r1 = r3.limit()
            r0 = r8[r4]
            if (r1 != r0) goto L4c
            int r0 = r3.limit()
            r3.position(r0)
            com.ttnet.org.chromium.net.impl.CronetBidirectionalStream$OnWriteCompletedRunnable r2 = new com.ttnet.org.chromium.net.impl.CronetBidirectionalStream$OnWriteCompletedRunnable
            if (r9 == 0) goto L4a
            int r1 = r6.length
            r0 = 1
            int r1 = r1 - r0
            if (r4 != r1) goto L4a
        L41:
            r2.<init>(r3, r0)
            r5.postTaskToExecutor(r2)
            int r4 = r4 + 1
            goto L1c
        L4a:
            r0 = 0
            goto L41
        L4c:
            com.ttnet.org.chromium.net.impl.CronetExceptionImpl r2 = new com.ttnet.org.chromium.net.impl.CronetExceptionImpl
            java.lang.String r1 = "ByteBuffer modified externally during write"
            r0 = 0
            r2.<init>(r1, r0)
            r5.failWithException(r2)
        L57:
            return
        L58:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.net.impl.CronetBidirectionalStream.onWritevCompleted(java.nio.ByteBuffer[], int[], int[], boolean):void");
    }

    private void onError(int i, int i2, int i3, String str, long j) {
        UrlResponseInfoImpl urlResponseInfoImpl = this.mResponseInfo;
        if (urlResponseInfoImpl != null) {
            urlResponseInfoImpl.setReceivedByteCount(j);
        }
        if (i != 10 && i != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception in BidirectionalStream: ");
            sb.append(str);
            failWithException(new BidirectionalStreamNetworkException(StringBuilderCache.release(sb), i, i2));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Exception in BidirectionalStream: ");
        sb2.append(str);
        failWithException(new QuicExceptionImpl(StringBuilderCache.release(sb2), i, i2, i3));
    }

    private void onReadCompleted(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        int i4;
        boolean z;
        this.mResponseInfo.setReceivedByteCount(j);
        if (byteBuffer.position() == i2 && byteBuffer.limit() == i3) {
            if (i >= 0 && (i4 = i2 + i) <= i3) {
                byteBuffer.position(i4);
                OnReadCompletedRunnable onReadCompletedRunnable = this.mOnReadCompletedTask;
                onReadCompletedRunnable.mByteBuffer = byteBuffer;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                onReadCompletedRunnable.mEndOfStream = z;
                postTaskToExecutor(onReadCompletedRunnable);
                return;
            }
            failWithException(new CronetExceptionImpl("Invalid number of bytes read", null));
            return;
        }
        failWithException(new CronetExceptionImpl("ByteBuffer modified externally during read", null));
    }

    public CronetBidirectionalStream(CronetUrlRequestContext cronetUrlRequestContext, String str, int i, BidirectionalStream.Callback callback, Executor executor, String str2, List<Map.Entry<String, String>> list, boolean z, Collection<Object> collection, boolean z2, int i2, boolean z3, int i3, long j) {
        this.mRequestContext = cronetUrlRequestContext;
        this.mInitialUrl = str;
        this.mInitialPriority = convertStreamPriority(i);
        this.mCallback = new VersionSafeCallbacks.BidirectionalStreamCallback(callback);
        this.mExecutor = executor;
        this.mInitialMethod = str2;
        this.mRequestHeaders = stringsFromHeaderList(list);
        this.mDelayRequestHeadersUntilFirstFlush = z;
        this.mRequestAnnotations = collection;
        this.mTrafficStatsTagSet = z2;
        this.mTrafficStatsTag = i2;
        this.mTrafficStatsUidSet = z3;
        this.mTrafficStatsUid = i3;
        this.mNetworkHandle = j;
    }

    private void onMetricsCollected(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z, long j14, long j15, String str, long j16) {
        int i;
        synchronized (this.mNativeStreamLock) {
            if (this.mMetrics == null) {
                CronetMetrics cronetMetrics = new CronetMetrics(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, z, j14, j15, str, j16, 0L, "", "", 0L, 0L, -1, false, false, -1);
                this.mMetrics = cronetMetrics;
                int i2 = this.mReadState;
                if (i2 == 7) {
                    i = 0;
                } else if (i2 == 5) {
                    i = 2;
                } else {
                    i = 1;
                }
                this.mRequestContext.reportRequestFinished(new RequestFinishedInfoImpl(this.mInitialUrl, this.mRequestAnnotations, cronetMetrics, i, this.mResponseInfo, this.mException));
            } else {
                throw new IllegalStateException("Metrics collection should only happen once.");
            }
        }
    }
}
