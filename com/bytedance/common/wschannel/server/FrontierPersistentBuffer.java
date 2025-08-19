package com.bytedance.common.wschannel.server;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.utils.DiskStorageUtils;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.common.wschannel.utils.WsAsyncIOTaskManager;
import com.bytedance.common.wschannel.utils.WsAsyncTask;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class FrontierPersistentBuffer {
    public static final String TAG = "FrontierPersistentBuffer";
    public MappedByteBuffer mByteBuffer;
    public byte[] sNullData = new byte[40];
    public PriorityQueue<Integer> mAvailableOffsetQueue = new PriorityQueue<>();
    public ConcurrentHashMap<String, MessageContent> mMessageIdStorageMap = new ConcurrentHashMap<>();
    public final AtomicBoolean mFrontierBufferInitFailed = new AtomicBoolean(false);

    public static class MessageContent {
        public int mOffset;
        public long mTimeStamp;

        public int getOffset() {
            return this.mOffset;
        }

        public long getTimeStamp() {
            return this.mTimeStamp;
        }

        public void setOffset(int i) {
            this.mOffset = i;
        }

        public MessageContent(long j, int i) {
            this.mTimeStamp = j;
            this.mOffset = i;
        }
    }

    public void initFinished() {
        FrontierMessageManager.setPersistentBufferInitFinished();
    }

    private short getMagicNumber() {
        return this.mByteBuffer.getShort(0);
    }

    private int getTotalCount() {
        return this.mByteBuffer.getInt(4);
    }

    public void flush() {
        this.mByteBuffer.force();
    }

    private long getFileVersion() {
        return this.mByteBuffer.getShort(2);
    }

    private int getTotalBytes() {
        return this.mByteBuffer.getInt(8);
    }

    private void reset() {
        this.mByteBuffer.clear();
        this.mByteBuffer.putShort((short) 2114);
        this.mByteBuffer.putShort((short) 1);
        this.mByteBuffer.putInt(0);
        this.mByteBuffer.putInt(0);
    }

    private void removeDataForAvailableStorage() {
        Iterator<Map.Entry<String, MessageContent>> it = this.mMessageIdStorageMap.entrySet().iterator();
        while (it.hasNext()) {
            MessageContent value = it.next().getValue();
            if (value.getOffset() < 1092) {
                removeMessageFromFileByOffset(value.getOffset());
                it.remove();
            }
        }
    }

    public void removeExpiredCachedData() {
        Logger.debug();
        Iterator<Map.Entry<String, MessageContent>> it = this.mMessageIdStorageMap.entrySet().iterator();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        while (it.hasNext()) {
            MessageContent value = it.next().getValue();
            if (value.getTimeStamp() < jCurrentTimeMillis) {
                removeMessageFromFileByOffset(value.getOffset());
                it.remove();
                if (!z) {
                    z = true;
                }
            }
        }
        if (z) {
            flush();
        }
    }

    private void initPersistentBuffer() {
        this.mByteBuffer.position(12);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int totalBytes = getTotalBytes() / 40;
        boolean z = false;
        for (int i = 0; i < totalBytes; i++) {
            byte[] bArr = new byte[32];
            this.mByteBuffer.get(bArr);
            long j = this.mByteBuffer.getLong();
            if (isEmptyData(bArr)) {
                Logger.debug();
                this.mAvailableOffsetQueue.add(Integer.valueOf(i));
            } else if (j < jCurrentTimeMillis) {
                removeMessageFromFileByOffset(i);
                if (!z) {
                    z = true;
                }
            } else {
                this.mMessageIdStorageMap.put(new String(bArr, StandardCharsets.UTF_8), new MessageContent(j, i));
                Logger.debug();
            }
        }
        if (z) {
            flush();
        }
        Logger.debug();
    }

    private void setTotalBytes(int i) {
        this.mByteBuffer.putInt(8, i);
    }

    private void setTotalCount(int i) {
        this.mByteBuffer.putInt(4, i);
    }

    private boolean isEmptyData(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (byte b : bArr) {
                if (b != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public void ackMessage(String[] strArr) {
        Logger.debug();
        if (!this.mFrontierBufferInitFailed.get() && strArr != null && strArr.length != 0) {
            final ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        if (str.getBytes("UTF-8").length == 32) {
                            arrayList.add(str);
                        }
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.FrontierPersistentBuffer", "ackMessage", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            WsAsyncIOTaskManager.getInstance().postTask(new WsAsyncTask() { // from class: com.bytedance.common.wschannel.server.FrontierPersistentBuffer.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean z = false;
                    for (Object obj : arrayList) {
                        if (FrontierPersistentBuffer.this.mMessageIdStorageMap.containsKey(obj)) {
                            int offset = FrontierPersistentBuffer.this.mMessageIdStorageMap.get(obj).getOffset();
                            FrontierPersistentBuffer.this.mMessageIdStorageMap.remove(obj);
                            FrontierPersistentBuffer.this.removeMessageFromFileByOffset(offset);
                            if (!z) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        FrontierPersistentBuffer.this.flush();
                    }
                }
            });
        }
    }

    public void removeMessageFromFileByOffset(int i) {
        if (i < 0) {
            return;
        }
        this.mByteBuffer.position((i * 40) + 12);
        this.mByteBuffer.put(this.sNullData);
        setTotalCount(getTotalCount() - 1);
        this.mAvailableOffsetQueue.add(Integer.valueOf(i));
        if (Logger.debug()) {
            String.format("remove success: offset=%s, totalCount=%s, totalBytes=%s", Integer.valueOf(i), Integer.valueOf(getTotalCount()), Integer.valueOf(getTotalBytes()));
        }
    }

    public FrontierPersistentBuffer(Context context) throws JSONException, IOException {
        FileLock fileLockTryLock;
        FileChannel channel;
        long jCurrentTimeMillis;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            channel = new RandomAccessFile(DiskStorageUtils.getPersistentFile(context), "rw").getChannel();
            try {
                fileLockTryLock = channel.tryLock();
            } catch (Throwable th) {
                th = th;
                fileLockTryLock = null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileLockTryLock = null;
            channel = null;
        }
        try {
            this.mByteBuffer = channel.map(FileChannel.MapMode.READ_WRITE, 0L, 262144L);
            Logger.debug();
            if (getMagicNumber() == 2114 && getTotalBytes() > 0 && getTotalCount() > 0) {
                initPersistentBuffer();
            } else {
                reset();
            }
            long j = 3600000;
            WsAsyncIOTaskManager.getInstance().postTask(new WsAsyncTask(j, j) { // from class: com.bytedance.common.wschannel.server.FrontierPersistentBuffer.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    if (FrontierPersistentBuffer.this.mFrontierBufferInitFailed.get()) {
                        return;
                    }
                    FrontierPersistentBuffer.this.removeExpiredCachedData();
                    FrontierPersistentBuffer.this.reportPersistentBufferLog(null, 2, -1L);
                }
            });
            reportPersistentBufferLog(null, 4, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Throwable th3) {
            th = th3;
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.FrontierPersistentBuffer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.mFrontierBufferInitFailed.set(true);
            reportByteBufferCreatedError(5, th);
            if (fileLockTryLock != null) {
                try {
                    fileLockTryLock.release();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.FrontierPersistentBuffer", "<i", "java/io/IOException", ProfileManager.VERSION);
                    return;
                }
            }
            if (channel != null) {
                channel.close();
            }
        }
    }

    private void reportByteBufferCreatedError(int i, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", i);
            String strOutputThrowableStackTrace = Utils.outputThrowableStackTrace(th);
            if (!TextUtils.isEmpty(strOutputThrowableStackTrace) && strOutputThrowableStackTrace.length() > 2048) {
                strOutputThrowableStackTrace = strOutputThrowableStackTrace.substring(0, 2048);
            }
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, strOutputThrowableStackTrace);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.FrontierPersistentBuffer", "reportByteBufferCreatedError", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        FrontierMessageManager.reportFrontierMessageLog(jSONObject);
    }

    public boolean shouldDropMessageAndUpdateFile(final String str, long j) {
        if (this.mFrontierBufferInitFailed.get()) {
            return false;
        }
        if (this.mMessageIdStorageMap.containsKey(str)) {
            WsAsyncIOTaskManager.getInstance().postTask(new WsAsyncTask() { // from class: com.bytedance.common.wschannel.server.FrontierPersistentBuffer.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    FrontierPersistentBuffer.this.reportPersistentBufferLog(str, 0, -1L);
                }
            });
            return true;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() + j;
        this.mMessageIdStorageMap.put(str, new MessageContent(jCurrentTimeMillis, -1));
        WsAsyncIOTaskManager.getInstance().postTask(new WsAsyncTask() { // from class: com.bytedance.common.wschannel.server.FrontierPersistentBuffer.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                int iMapToFile = FrontierPersistentBuffer.this.mapToFile(str, jCurrentTimeMillis);
                if (iMapToFile >= 0) {
                    MessageContent messageContent = FrontierPersistentBuffer.this.mMessageIdStorageMap.get(str);
                    if (messageContent != null) {
                        messageContent.setOffset(iMapToFile);
                    }
                    Logger.debug();
                    return;
                }
                FrontierPersistentBuffer.this.reportPersistentBufferLog(str, 1, -1L);
            }
        });
        return false;
    }

    private int pushMessageInAvailableSlot(byte[] bArr, long j) {
        if (this.mAvailableOffsetQueue.isEmpty()) {
            return -1;
        }
        int iIntValue = this.mAvailableOffsetQueue.poll().intValue();
        this.mByteBuffer.position((iIntValue * 40) + 12);
        this.mByteBuffer.put(bArr);
        this.mByteBuffer.putLong(j);
        setTotalCount(getTotalCount() + 1);
        if (Logger.debug()) {
            String.format("push success in queue: offset=%s, totalCount=%s, totalBytes=%s, logItem=%s", Integer.valueOf(iIntValue), Integer.valueOf(getTotalCount()), Integer.valueOf(getTotalBytes()), new String(bArr));
        }
        return iIntValue;
    }

    public int mapToFile(String str, long j) throws JSONException {
        byte[] bytes = str.getBytes();
        if (bytes == null || bytes.length != 32) {
            return -1;
        }
        int iPushMessageInAvailableSlot = pushMessageInAvailableSlot(bytes, j);
        if (iPushMessageInAvailableSlot >= 0) {
            return iPushMessageInAvailableSlot;
        }
        if (this.mByteBuffer.remaining() >= 40 && getTotalCount() < 6553 && getTotalBytes() < 262104) {
            this.mByteBuffer.position(getTotalBytes() + 12);
            this.mByteBuffer.put(bytes);
            this.mByteBuffer.putLong(j);
            int totalCount = getTotalCount();
            setTotalCount(totalCount + 1);
            setTotalBytes(getTotalBytes() + 40);
            if (Logger.debug()) {
                String.format("push success in file: offset=%s, totalCount=%s, totalBytes=%s, logItem=%s", Integer.valueOf(totalCount), Integer.valueOf(getTotalCount()), Integer.valueOf(getTotalBytes()), str);
            }
            flush();
            return totalCount;
        }
        reportPersistentBufferLog(str, 3, -1L);
        removeDataForAvailableStorage();
        int iPushMessageInAvailableSlot2 = pushMessageInAvailableSlot(bytes, j);
        if (iPushMessageInAvailableSlot2 < 0) {
            return -1;
        }
        return iPushMessageInAvailableSlot2;
    }

    public void reportPersistentBufferLog(String str, int i, long j) throws JSONException {
        int size = this.mMessageIdStorageMap.size();
        int size2 = this.mAvailableOffsetQueue.size();
        int totalCount = getTotalCount();
        int totalBytes = getTotalBytes();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(MiPushMessage.KEY_MESSAGE_ID, str);
            }
            if (j >= 0) {
                jSONObject.put("duration", j);
            }
            jSONObject.put("action", i);
            jSONObject.put("mapSize", size);
            jSONObject.put("queueSize", size2);
            jSONObject.put("totalCount", totalCount);
            jSONObject.put("totalBytes", totalBytes);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.FrontierPersistentBuffer", "reportPersistentBufferLog", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        FrontierMessageManager.reportFrontierMessageLog(jSONObject);
    }
}
