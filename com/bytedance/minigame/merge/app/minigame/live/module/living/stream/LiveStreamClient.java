package com.bytedance.minigame.merge.app.minigame.live.module.living.stream;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCClient;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.tt.miniapphost.AppBrandLogger;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* loaded from: classes35.dex */
public class LiveStreamClient implements ILiveCoreFunctionHook {
    public byte[] mAudioData;
    public ByteBuffer mAudioDataBuffer;
    public IPCClient mIPCClient;
    public byte[] mVideoData;
    public int mCaptureWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
    public int mCaptureHeight = OpenOptimizeTakePhotoMaxH.OPTION_H;
    public int mFps = 60;
    public byte[] mVideoHeader = new byte[18];
    public byte[] mAudioHeader = new byte[18];
    public ILiveCoreFunctionHook.ILiveCoreParams mLiveCoreParams = new ILiveCoreFunctionHook.ILiveCoreParams() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.stream.LiveStreamClient.1
        @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook.ILiveCoreParams
        public int getCaptureHeight() {
            return LiveStreamClient.this.mCaptureHeight;
        }

        @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook.ILiveCoreParams
        public int getCaptureWidth() {
            return LiveStreamClient.this.mCaptureWidth;
        }

        @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook.ILiveCoreParams
        public int getFps() {
            return LiveStreamClient.this.mFps;
        }
    };
    public final int mMyPid = Process.myPid();

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook
    public ILiveCoreFunctionHook.ILiveCoreParams getLiveCoreParams() {
        return this.mLiveCoreParams;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook
    public void startStreaming() {
        AppBrandLogger.i("GLive.client.m.living.stream.impl", "liveCoreClientImpl resume");
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook
    public void stopStreaming() {
        AppBrandLogger.i("GLive.client.m.living.stream.impl", "liveCoreClientImpl asyncPause");
    }

    public void setLiveCoreParams(final ILivePushStream.PushParams pushParams) {
        this.mLiveCoreParams = new ILiveCoreFunctionHook.ILiveCoreParams() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.stream.LiveStreamClient.2
            @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook.ILiveCoreParams
            public int getCaptureHeight() {
                return pushParams.getHeight();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook.ILiveCoreParams
            public int getCaptureWidth() {
                return pushParams.getWidth();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook.ILiveCoreParams
            public int getFps() {
                return pushParams.getFps();
            }
        };
    }

    public LiveStreamClient(IPCClient iPCClient) {
        this.mIPCClient = iPCClient;
    }

    private int getVideoDataSize(int i, int i2, int i3) {
        int i4;
        if (i3 == 2) {
            i4 = ((i * i2) * 3) / 2;
        } else if (i3 == 1) {
            i4 = i * i2 * 4;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("format ");
            sb.append(i3);
            sb.append(" not support!");
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        return i4 + 20;
    }

    private void encodeAudioHeader(int i, int i2, int i3) {
        int i4 = (((i * i2) * i3) / 800) * 100;
        byte[] bArr = this.mAudioHeader;
        int i5 = 0;
        bArr[0] = 1;
        bArr[1] = 2;
        int i6 = 0;
        do {
            int i7 = i6 + 1;
            this.mAudioHeader[i6 + 2] = (byte) ((DataPacket.sSerialId >> (32 - (i7 * 8))) & 255);
            i6 = i7;
        } while (i6 < 4);
        DataPacket.sSerialId++;
        long j = i4 + 24;
        int i8 = 0;
        do {
            this.mAudioHeader[i8 + 6] = (byte) ((j >> (64 - (r11 * 8))) & 255);
            i8++;
        } while (i8 < 8);
        do {
            int i9 = i5 + 1;
            this.mAudioHeader[i5 + 14] = (byte) ((this.mMyPid >> (32 - (i9 * 8))) & 255);
            i5 = i9;
        } while (i5 < 4);
    }

    private void encodeVideoHeader(int i, int i2, int i3) {
        byte[] bArr = this.mVideoHeader;
        int i4 = 0;
        bArr[0] = 1;
        bArr[1] = 1;
        int i5 = 0;
        do {
            int i6 = i5 + 1;
            this.mVideoHeader[i5 + 2] = (byte) ((DataPacket.sSerialId >> (32 - (i6 * 8))) & 255);
            i5 = i6;
        } while (i5 < 4);
        DataPacket.sSerialId++;
        long videoDataSize = getVideoDataSize(i, i2, i3);
        int i7 = 0;
        do {
            this.mVideoHeader[i7 + 6] = (byte) ((videoDataSize >> (64 - (r11 * 8))) & 255);
            i7++;
        } while (i7 < 8);
        do {
            int i8 = i4 + 1;
            this.mVideoHeader[i4 + 14] = (byte) ((this.mMyPid >> (32 - (i8 * 8))) & 255);
            i4 = i8;
        } while (i4 < 4);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        encodeVideoHeader(i, i2, i3);
        encodeVideoData(byteBuffer, i, i2, i3, j);
        this.mIPCClient.sendDataRow(this.mVideoHeader, this.mVideoData);
        return 0;
    }

    private void encodeAudioData(int i, int i2, int i3, int i4, long j) {
        long j2 = ((((i * i2) * i3) / 800) * 100) + 24;
        if (this.mAudioData == null) {
            this.mAudioData = new byte[(int) j2];
        }
        IPCUtils.encodeInt(i, this.mAudioData, 0);
        IPCUtils.encodeInt(i2, this.mAudioData, 4);
        IPCUtils.encodeInt(i3, this.mAudioData, 8);
        IPCUtils.encodeInt(i4, this.mAudioData, 12);
        IPCUtils.encodeLong(j, this.mAudioData, 16);
        this.mAudioDataBuffer.flip();
        ByteBuffer byteBuffer = this.mAudioDataBuffer;
        byte[] bArr = this.mAudioData;
        byteBuffer.get(bArr, 24, bArr.length - 24);
    }

    private void encodeVideoData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        long videoDataSize = getVideoDataSize(i, i2, i3);
        if (this.mVideoData == null) {
            this.mVideoData = new byte[(int) videoDataSize];
        }
        if (this.mVideoData.length != videoDataSize) {
            this.mVideoData = new byte[(int) videoDataSize];
        }
        IPCUtils.encodeInt(i, this.mVideoData, 0);
        IPCUtils.encodeInt(i2, this.mVideoData, 4);
        IPCUtils.encodeInt(i3, this.mVideoData, 8);
        IPCUtils.encodeLong(j, this.mVideoData, 12);
        byteBuffer.position(0);
        byteBuffer.limit(byteBuffer.capacity());
        try {
            byte[] bArr = this.mVideoData;
            byteBuffer.get(bArr, 20, bArr.length - 20);
        } catch (BufferUnderflowException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.str7.liv533", "encvid", "java/nio/BufferUnderflowException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveCoreFunctionHook
    public int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        int i5 = (((i * i2) * i3) / 800) * 100;
        if (this.mAudioDataBuffer == null) {
            this.mAudioDataBuffer = ByteBuffer.allocateDirect((int) (i5 * 1.1d));
        }
        this.mAudioDataBuffer.put(byteBuffer);
        if (this.mAudioDataBuffer.position() >= i5) {
            encodeAudioHeader(i, i2, i3);
            encodeAudioData(i, i2, i3, i4, j);
            this.mIPCClient.sendDataRow(this.mAudioHeader, this.mAudioData);
            this.mAudioDataBuffer.clear();
            return 0;
        }
        return 0;
    }
}
