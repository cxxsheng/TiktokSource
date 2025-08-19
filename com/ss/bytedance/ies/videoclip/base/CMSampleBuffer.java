package com.ss.bytedance.ies.videoclip.base;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class CMSampleBuffer {
    public ByteBuffer sampleByteBuffer;
    public final CMSampleState state;
    public TextureInfo texture;

    public ByteBuffer getSampleByteBuffer() {
        return this.sampleByteBuffer;
    }

    public CMSampleState getState() {
        return this.state;
    }

    public TextureInfo getTextureInfo() {
        return this.texture;
    }

    public CMSampleBuffer(CMSampleState cMSampleState, TextureInfo textureInfo) {
        this.state = cMSampleState;
        this.texture = textureInfo;
    }

    public CMTime getTime() {
        return this.state.getTime();
    }

    public boolean isNewFrame() {
        return this.state.isNewFrame();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CMSampleBuffer{, state=");
        sb.append(this.state);
        sb.append(", texture=");
        sb.append(this.texture);
        sb.append(", sampleByteBuffer=");
        sb.append(this.sampleByteBuffer);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setSampleByteBuffer(ByteBuffer byteBuffer) {
        this.sampleByteBuffer = byteBuffer;
    }

    public void setNewFrame(boolean z) {
        this.state.setNewFrame(z);
    }

    public CMSampleBuffer(CMSampleState cMSampleState) {
        this.state = cMSampleState;
        cMSampleState.setNewFrame(false);
        this.texture = null;
        this.sampleByteBuffer = null;
    }

    public CMSampleBuffer(CMTime cMTime) {
        this(new CMSampleState(cMTime));
    }

    public CMSampleBuffer(CMSampleState cMSampleState, ByteBuffer byteBuffer) {
        this.state = cMSampleState;
        this.sampleByteBuffer = byteBuffer;
    }

    public CMSampleBuffer(CMTime cMTime, TextureInfo textureInfo) {
        this(new CMSampleState(cMTime), textureInfo);
    }

    public CMSampleBuffer(CMTime cMTime, ByteBuffer byteBuffer) {
        this(new CMSampleState(cMTime), byteBuffer);
    }

    public CMSampleBuffer(CMSampleState cMSampleState, TextureInfo textureInfo, boolean z) {
        this.state = cMSampleState;
        cMSampleState.setNewFrame(z);
        this.texture = textureInfo;
        this.sampleByteBuffer = null;
    }

    public CMSampleBuffer(CMSampleState cMSampleState, ByteBuffer byteBuffer, boolean z) {
        this.state = cMSampleState;
        cMSampleState.setNewFrame(z);
        this.sampleByteBuffer = byteBuffer;
        this.texture = null;
    }

    public CMSampleBuffer(CMTime cMTime, TextureInfo textureInfo, boolean z) {
        this(new CMSampleState(cMTime), textureInfo, z);
    }

    public CMSampleBuffer(CMTime cMTime, ByteBuffer byteBuffer, boolean z) {
        this(new CMSampleState(cMTime), byteBuffer, z);
    }
}
