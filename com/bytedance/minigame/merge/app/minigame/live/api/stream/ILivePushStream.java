package com.bytedance.minigame.merge.app.minigame.live.api.stream;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* loaded from: classes35.dex */
public interface ILivePushStream {

    public interface LiveStatusListener {
        void onStatusChanged(int i);
    }

    void changeGame(String str, String str2, String str3);

    void changeGameFinish();

    void destroy();

    void hideSeiMessage(int i);

    boolean isPaused();

    void pause();

    int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j);

    int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    void resume();

    void setLiveStatusListener(LiveStatusListener liveStatusListener);

    void showSeiMessage(int i, String str);

    void startStreaming(String str, String str2, String str3, String str4, boolean z, PushParams pushParams, IActionCallback iActionCallback);

    void stop();

    /* loaded from: classes4.dex */
    public static class PushParams implements Serializable {
        public final int defaultBitrate;
        public final int fps;
        public final int gopSec;
        public final int height;
        public final int maxBitrate;
        public final int minBitrate;
        public final int width;

        public int getDefaultBitrate() {
            return this.defaultBitrate;
        }

        public int getFps() {
            return this.fps;
        }

        public int getGopSec() {
            return this.gopSec;
        }

        public int getHeight() {
            return this.height;
        }

        public int getMaxBitrate() {
            return this.maxBitrate;
        }

        public int getMinBitrate() {
            return this.minBitrate;
        }

        public int getWidth() {
            return this.width;
        }

        public String toJson() {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put("w", Integer.valueOf(this.width));
            sandboxJsonObject.put("h", Integer.valueOf(this.height));
            sandboxJsonObject.put("def_b", Integer.valueOf(this.defaultBitrate));
            sandboxJsonObject.put("min_b", Integer.valueOf(this.minBitrate));
            sandboxJsonObject.put("max_b", Integer.valueOf(this.maxBitrate));
            sandboxJsonObject.put("fps", Integer.valueOf(this.fps));
            sandboxJsonObject.put("gop", Integer.valueOf(this.gopSec));
            return String.valueOf(sandboxJsonObject.toJson());
        }

        public static PushParams fromJson(String str) {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(str);
            return new PushParams(sandboxJsonObject.getNumber("w").intValue(), sandboxJsonObject.getNumber("h").intValue(), sandboxJsonObject.getNumber("def_b").intValue(), sandboxJsonObject.getNumber("min_b").intValue(), sandboxJsonObject.getNumber("max_b").intValue(), sandboxJsonObject.getNumber("fps").intValue(), sandboxJsonObject.getNumber("gop").intValue());
        }

        public PushParams(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.width = i;
            this.height = i2;
            this.defaultBitrate = i3;
            this.minBitrate = i4;
            this.maxBitrate = i5;
            this.fps = i6;
            this.gopSec = i7;
        }
    }
}
