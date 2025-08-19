package com.ss.texturerender.fov;

import android.opengl.GLES20;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import java.nio.Buffer;
import java.util.Arrays;
import java.util.LinkedList;
import org.json.JSONException;

/* loaded from: classes47.dex */
public class GLTileCompositeFilter extends GLDefaultFilter {
    public final String fragmentShader;
    public int mAntiColorHandle;
    public TileInfo mBackgroundTileInfos;
    public TileInfo[] mCurrTileInfos;
    public int mDecodedBackgroundTexHeight;
    public int mDecodedBackgroundTexWidth;
    public int mDepthZHandle;
    public int mGlobalClampHandle;
    public int mScaleOffsetHandle;
    public int mVertexScaleOffsetHandle;
    public final String vertexShader;

    private TileInfo updateTileInfo(String str) {
        if (str != null && !str.isEmpty()) {
            return TileInfo.create(str);
        }
        return null;
    }

    public GLTileCompositeFilter(int i) {
        super(i, 18);
        this.vertexShader = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nuniform float DepthZ;\nuniform vec2 globalClamp;\nuniform vec4 vertexScaleOffset;\nvoid main() {\n  vec2 positionXY = (vec2(aPosition.x, aPosition.y) / 2.0 + 0.5) * vertexScaleOffset.xy + vertexScaleOffset.zw;\n  positionXY = (positionXY - 0.5) * 2.0;\n  gl_Position = vec4(positionXY.x, positionXY.y, DepthZ, 1.0);\n  vTextureCoord = clamp(aTextureCoord.xy, vec2(globalClamp.x), vec2(globalClamp.y));\n}\n";
        this.fragmentShader = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform vec4 scaleOffset;\nuniform int antiColor;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord * scaleOffset.xy + scaleOffset.zw);\n  if (antiColor == 1) {\n      gl_FragColor.rgba = gl_FragColor.bgra;\n  }\n}\n";
        this.mOrder = 99;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            return "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform vec4 scaleOffset;\nuniform int antiColor;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord * scaleOffset.xy + scaleOffset.zw);\n  if (antiColor == 1) {\n      gl_FragColor.rgba = gl_FragColor.bgra;\n  }\n}\n";
        }
        return "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nuniform float DepthZ;\nuniform vec2 globalClamp;\nuniform vec4 vertexScaleOffset;\nvoid main() {\n  vec2 positionXY = (vec2(aPosition.x, aPosition.y) / 2.0 + 0.5) * vertexScaleOffset.xy + vertexScaleOffset.zw;\n  positionXY = (positionXY - 0.5) * 2.0;\n  gl_Position = vec4(positionXY.x, positionXY.y, DepthZ, 1.0);\n  vTextureCoord = clamp(aTextureCoord.xy, vec2(globalClamp.x), vec2(globalClamp.y));\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        super.init(bundle);
        this.mInTextureTarget = 36197;
        this.mVertexScaleOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "vertexScaleOffset");
        this.mDepthZHandle = GLES20.glGetUniformLocation(this.mProgram, "DepthZ");
        this.mScaleOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "scaleOffset");
        this.mGlobalClampHandle = GLES20.glGetUniformLocation(this.mProgram, "globalClamp");
        this.mAntiColorHandle = GLES20.glGetUniformLocation(this.mProgram, "antiColor");
        this.mLayoutMode = 0;
        return 0;
    }

    private void updateMappingInfo(long j) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        LinkedList<VideoSurfaceTexture.FrameMetaData> frameMetaData = videoSurfaceTexture.getFrameMetaData(videoSurfaceTexture.getTimestamp(), j);
        if (frameMetaData != null) {
            for (int i = 0; i < frameMetaData.size(); i++) {
                String stringifiedTileInfo = frameMetaData.get(i).getStringifiedTileInfo();
                TileInfo tileInfoUpdateTileInfo = updateTileInfo(stringifiedTileInfo);
                int i2 = tileInfoUpdateTileInfo.streamIndex;
                if (i2 == 0) {
                    this.mBackgroundTileInfos = tileInfoUpdateTileInfo;
                } else {
                    this.mCurrTileInfos[i2 - 1] = tileInfoUpdateTileInfo;
                }
                int i3 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("debug -> tile info ");
                sb.append(stringifiedTileInfo);
                TextureRenderLog.d(i3, str, StringBuilderCache.release(sb));
            }
            return;
        }
        updateTileInfo(null);
        int i4 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("debug -> frameMetaData not found, ts ");
        sb2.append(this.mSurfaceTexture.getTimestamp());
        TextureRenderLog.d(i4, str2, StringBuilderCache.release(sb2));
    }

    private void drawBackground(TileInfo tileInfo) {
        GLTileCompositeFilter gLTileCompositeFilter = this;
        GLES20.glUniform1f(gLTileCompositeFilter.mDepthZHandle, 0.9f);
        GLES20.glUniform2f(gLTileCompositeFilter.mGlobalClampHandle, 3.0f / gLTileCompositeFilter.mDecodedBackgroundTexWidth, 1.0f - (3.0f / gLTileCompositeFilter.mDecodedBackgroundTexHeight));
        GLES20.glUniform1i(gLTileCompositeFilter.mAntiColorHandle, 0);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < tileInfo.backgroundTileHeightCount; i4++) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int i7 = tileInfo.backgroundTileWidthCount;
                if (i5 < i7) {
                    if (i3 == i7 - 1) {
                        int i8 = tileInfo.backgroundTileHeightCount;
                        int i9 = i5;
                        gLTileCompositeFilter.drawTile(i7, i8, i7, i8, i2, i3, i, i, i6, i9, i4, i4, tileInfo.tileWidth, tileInfo.tileHeight, tileInfo.getDecodedFrameWidth(), tileInfo.getDecodedFrameHeight(), tileInfo.paddingY, tileInfo.is3DInput());
                        i++;
                        i6 = i5 + 1;
                        i2 = 0;
                    } else if (i5 == i7 - 1) {
                        int i10 = tileInfo.backgroundTileHeightCount;
                        gLTileCompositeFilter = gLTileCompositeFilter;
                        int i11 = i3;
                        i = i;
                        i6 = i6;
                        gLTileCompositeFilter.drawTile(i7, i10, i7, i10, i2, i11, i, i, i6, i5, i4, i4, tileInfo.tileWidth, tileInfo.tileHeight, tileInfo.getDecodedFrameWidth(), tileInfo.getDecodedFrameHeight(), tileInfo.paddingY, tileInfo.is3DInput());
                        i2 = i11 + 1;
                    } else {
                        i3++;
                        i5++;
                    }
                    i3 = i2;
                    i5++;
                }
            }
        }
    }

    private void drawOverlay(TileInfo tileInfo) {
        int i;
        GLES20.glUniform1f(this.mDepthZHandle, 0.1f);
        GLES20.glUniform2f(this.mGlobalClampHandle, 0.0f, 1.0f);
        GLES20.glUniform1i(this.mAntiColorHandle, 1);
        int length = tileInfo.visibleArray.length();
        int[] iArr = new int[length];
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= tileInfo.visibleArray.length()) {
                break;
            }
            try {
                iArr[i2] = JSONArrayProtectorUtils.getInt(tileInfo.visibleArray, i2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.fov.GLTileCompositeFilter", "drawOverlay", "org/json/JSONException", ProfileManager.VERSION);
                iArr[i2] = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            i2++;
        }
        int i3 = 0;
        while (i3 < length) {
            int i4 = iArr[i3];
            if (i4 != i) {
                int i5 = tileInfo.srcTileWidthCount;
                int i6 = i3 / i5;
                int i7 = i3 % i5;
                int i8 = tileInfo.dstTileWidthCount;
                int i9 = i4 / i8;
                int i10 = i4 % i8;
                drawTile(i5, tileInfo.srcTileHeightCount, i8, tileInfo.dstTileHeightCount, i7, i7, i6, i6, i10, i10, i9, i9, tileInfo.tileWidth, tileInfo.tileHeight, tileInfo.getDecodedFrameWidth(), tileInfo.getDecodedFrameHeight(), tileInfo.paddingY, tileInfo.is3DInput());
            }
            i3++;
            i = -1;
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int length = effectTexture.getExtraEffectTexture().length;
        TileInfo[] tileInfoArr = this.mCurrTileInfos;
        if (tileInfoArr == null || tileInfoArr.length != length) {
            this.mCurrTileInfos = new TileInfo[length];
        }
        this.mBackgroundTileInfos = null;
        Arrays.fill(this.mCurrTileInfos, (Object) null);
        updateMappingInfo(length + 1);
        TileInfo tileInfo = this.mBackgroundTileInfos;
        if (tileInfo != null && (this.mDecodedBackgroundTexWidth != tileInfo.getBackgroundTexWidth() || this.mDecodedBackgroundTexHeight != this.mBackgroundTileInfos.getBackgroundTexHeight())) {
            this.mDecodedBackgroundTexWidth = this.mBackgroundTileInfos.getBackgroundTexWidth();
            this.mDecodedBackgroundTexHeight = this.mBackgroundTileInfos.getBackgroundTexHeight();
        }
        this.mOutTexWidth = this.mSurfaceTexture.getTexWidth();
        this.mOutTexHeight = this.mSurfaceTexture.getTexHeight();
        if (effectTexture.getTexTarget() != this.mInTextureTarget) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error, texture miss match, accept:");
            sb.append(this.mInTextureTarget);
            sb.append(",in:");
            sb.append(effectTexture.getTexTarget());
            TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
            return effectTexture;
        }
        this.mSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        if (updateRenderParam(effectTexture, null) == -1) {
            updateDefaultRenderParam(effectTexture, null);
        }
        GLES20.glUseProgram(this.mProgram);
        if (this.mNeedClear) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        this.mTriangleVertices.position(this.TRIANGLE_VERTICES_DATA_POS_OFFSET);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTriangleVertices);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVertices);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        onDrawFrameBefore();
        GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
        if (this.mBackgroundTileInfos != null) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
            GLES20.glUniform1i(this.mInputTextureHandle, 0);
            GLES20.glTexParameteri(this.mInTextureTarget, 10241, 9729);
            GLES20.glTexParameteri(this.mInTextureTarget, 10240, 9729);
            drawBackground(this.mBackgroundTileInfos);
        }
        int i2 = 0;
        while (true) {
            TileInfo[] tileInfoArr2 = this.mCurrTileInfos;
            if (i2 < tileInfoArr2.length) {
                if (tileInfoArr2[i2] != null) {
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getExtraEffectTexture()[i2].getTexID());
                    GLES20.glUniform1i(this.mInputTextureHandle, 0);
                    GLES20.glTexParameteri(this.mInTextureTarget, 10241, 9728);
                    GLES20.glTexParameteri(this.mInTextureTarget, 10240, 9728);
                    drawOverlay(this.mCurrTileInfos[i2]);
                }
                i2++;
            } else {
                onDrawFrameAfter();
                GLES20.glBindTexture(this.mInTextureTarget, 0);
                GLES20.glDisableVertexAttribArray(this.maPositionHandle);
                GLES20.glDisableVertexAttribArray(this.maTextureHandle);
                this.mSurfaceTexture.setOption(19, this.mEffectType, 1);
                effectTexture.giveBack();
                GLES20.glFinish();
                this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
                return null;
            }
        }
    }

    private void drawTile(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z) {
        float f = i;
        float f2 = ((i6 - i5) + 1) / f;
        float f3 = i2;
        float f4 = ((i8 - i7) + 1) / f3;
        float f5 = i5 / f;
        float f6 = i7 / f3;
        float f7 = i3;
        float f8 = ((i10 - i9) + 1) / f7;
        float f9 = i4;
        float f10 = ((i12 - i11) + 1) / f9;
        float f11 = i9 / f7;
        float f12 = ((i4 - i11) - 1) / f9;
        if (z) {
            float f13 = i17;
            float f14 = (f4 * (1.0f - (f13 / i14))) / 2.0f;
            float f15 = f13 / 4.0f;
            float f16 = i16;
            GLES20.glUniform4f(this.mScaleOffsetHandle, f2, f14, f5, (f15 / f16) + f6);
            float f17 = (-f10) / 2.0f;
            float f18 = f12 / 2.0f;
            float f19 = f10 / 2.0f;
            GLES20.glUniform4f(this.mVertexScaleOffsetHandle, f8, f17, f11, f18 + 0.5f + f19);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glUniform4f(this.mScaleOffsetHandle, f2, f14, f5, f6 + f14 + ((f15 * 3.0f) / f16));
            GLES20.glUniform4f(this.mVertexScaleOffsetHandle, f8, f19, f11, f18);
            GLES20.glDrawArrays(5, 0, 4);
            return;
        }
        float f20 = i17;
        GLES20.glUniform4f(this.mScaleOffsetHandle, f2, f4 * (1.0f - (f20 / i14)), f5, f6 + ((f20 / 2.0f) / i16));
        GLES20.glUniform4f(this.mVertexScaleOffsetHandle, f8, -f10, f11, f12 + f10);
        GLES20.glDrawArrays(5, 0, 4);
    }
}
