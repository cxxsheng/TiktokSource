package com.ss.texturerender;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class TextureRenderEventLogger {
    public final String TAG;
    public float mCropHeight;
    public float mCropWidth;
    public float mCropX;
    public float mCropY;
    public int mEGLContextBitDepth;
    public int mEGLSurfaceError;
    public Map<Integer, Integer> mEffectConfigSetting = new HashMap();
    public Map<Integer, Integer> mEffectConfigUsing = new HashMap();
    public Map<Integer, List<Integer>> mEffectInitError = new HashMap();
    public Map<Integer, List<Integer>> mEffectProcessError = new HashMap();
    public int mErrorCode;
    public int mFirstFrameRendered;
    public int mHardwareBufferProcessError;
    public int[] mHardwareBufferRect;
    public int mLayoutMode;
    public int mMirror;
    public int mOnFrameReceived;
    public int mRenderInCallback;
    public int mRotation;
    public int mSRAsyncInit;
    public int mSRAsyncInitWithSharedContext;
    public int mSROutputTexHeight;
    public int mSROutputTexWidth;
    public int mSaveFrameCount;
    public int mSourceType;
    public int mSurfaceHWC;
    public int mSurfaceHeight;
    public int mSurfaceTextureDataSpace;
    public int mSurfaceTextureHeight;
    public int mSurfaceTextureReuse;
    public int mSurfaceTextureWidth;
    public int mSurfaceValid;
    public int mSurfaceWidth;
    public float[] mTexCoords;
    public int mTexHeight;
    public int mTexWidth;
    public int mUseGL3;
    public int mUseGLBlit;
    public int mUseTexelFetch;
    public int mViewPortHeight;
    public int mViewPortWidth;
    public int mViewPortX;
    public int mViewPortY;

    public synchronized void resetAllEvents() {
        this.mErrorCode = 0;
        this.mSourceType = 0;
        this.mOnFrameReceived = 0;
        this.mRenderInCallback = 0;
        this.mFirstFrameRendered = 0;
        this.mSaveFrameCount = 0;
        this.mSurfaceValid = 0;
        this.mSurfaceHWC = 0;
        this.mSurfaceHeight = 0;
        this.mSurfaceWidth = 0;
        this.mSurfaceTextureReuse = 0;
        this.mSurfaceTextureHeight = 0;
        this.mSurfaceTextureWidth = 0;
        this.mSurfaceTextureDataSpace = 0;
        this.mEGLSurfaceError = 0;
        this.mEGLContextBitDepth = 0;
        this.mUseGL3 = 0;
        this.mViewPortHeight = 0;
        this.mViewPortWidth = 0;
        this.mViewPortY = 0;
        this.mViewPortX = 0;
        this.mUseTexelFetch = 0;
        this.mUseGLBlit = 0;
        this.mTexHeight = 0;
        this.mTexWidth = 0;
        this.mLayoutMode = 0;
        this.mRotation = 0;
        this.mMirror = 0;
        this.mCropY = 0.0f;
        this.mCropX = 0.0f;
        this.mCropHeight = 1.0f;
        this.mCropWidth = 1.0f;
        this.mEffectConfigSetting.clear();
        this.mEffectConfigUsing.clear();
        this.mEffectInitError.clear();
        this.mEffectProcessError.clear();
        this.mHardwareBufferProcessError = 0;
        this.mHardwareBufferRect = null;
        this.mSRAsyncInit = 0;
        this.mSRAsyncInitWithSharedContext = 0;
        this.mSROutputTexHeight = 0;
        this.mSROutputTexWidth = 0;
    }

    public void setEGLContextBitDepth(int i) {
        this.mEGLContextBitDepth = i;
    }

    public void setEGLSurfaceError(int i) {
        this.mEGLSurfaceError = i;
    }

    public void setFirstFrameRendered(int i) {
        this.mFirstFrameRendered = i;
    }

    public void setHardwareBufferProcessError(int i) {
        this.mHardwareBufferProcessError = i;
    }

    public void setLayoutMode(int i) {
        this.mLayoutMode = i;
    }

    public void setMirror(int i) {
        this.mMirror = i;
    }

    public void setOnFrameReceived(int i) {
        this.mOnFrameReceived = i;
    }

    public void setRenderInCallback(int i) {
        this.mRenderInCallback = i;
    }

    public void setRotation(int i) {
        this.mRotation = i;
    }

    public void setSRAsyncInit(int i) {
        this.mSRAsyncInit = i;
    }

    public void setSRAsyncInitWithSharedContext(int i) {
        this.mSRAsyncInitWithSharedContext = i;
    }

    public void setSaveFrameCount(int i) {
        this.mSaveFrameCount = i;
    }

    public void setSourceType(int i) {
        this.mSourceType = i;
    }

    public void setSurfaceHWC(int i) {
        this.mSurfaceHWC = i;
    }

    public void setSurfaceTextureDataSpace(int i) {
        this.mSurfaceTextureDataSpace = i;
    }

    public void setSurfaceTextureReuse(int i) {
        this.mSurfaceTextureReuse = i;
    }

    public void setSurfaceValid(int i) {
        this.mSurfaceValid = i;
    }

    public void setUseGL3(int i) {
        this.mUseGL3 = i;
    }

    public void setUseGLBlit(int i) {
        this.mUseGLBlit = i;
    }

    public void setEffectConfigSetting(Map<Integer, Integer> map) {
        if (!map.isEmpty()) {
            this.mEffectConfigSetting.putAll(map);
        }
    }

    public void setEffectConfigUsing(Map<Integer, Integer> map) {
        if (!map.isEmpty()) {
            this.mEffectConfigUsing.putAll(map);
        }
    }

    public void setErrorCode(int i) {
        if (i != 1 && i != 3 && i != 6) {
            this.mErrorCode = i;
        }
    }

    public void setUseTexelFetch(int i) {
        if (i == 1) {
            this.mUseTexelFetch++;
        }
    }

    public void setHardwareBufferRect(int[] iArr) {
        if (iArr != null && iArr.length > 0) {
            int[] iArr2 = this.mHardwareBufferRect;
            if (iArr2 == null || iArr2.length != iArr.length) {
                this.mHardwareBufferRect = new int[iArr.length];
            }
            int[] iArr3 = this.mHardwareBufferRect;
            System.arraycopy(iArr, 0, iArr3, 0, iArr3.length);
        }
    }

    public TextureRenderEventLogger(String str) {
        this.TAG = str;
        resetAllEvents();
    }

    public void setTexCoords(FloatBuffer floatBuffer) {
        if (floatBuffer != null && floatBuffer.capacity() > 0) {
            float[] fArr = this.mTexCoords;
            if (fArr == null || fArr.length != floatBuffer.capacity()) {
                this.mTexCoords = new float[floatBuffer.capacity()];
            }
            floatBuffer.get(this.mTexCoords);
        }
    }

    public synchronized Map<String, Object> getAllEvents(int i) {
        HashMap map;
        try {
            map = new HashMap();
            map.put("tr_erroc", new int[]{this.mErrorCode});
            map.put("tr_sorty", Integer.valueOf(this.mSourceType));
            map.put("tr_on_frre", Integer.valueOf(this.mOnFrameReceived));
            map.put("tr_rendercb", Integer.valueOf(this.mRenderInCallback));
            map.put("tr_sdfirfra", Integer.valueOf(this.mFirstFrameRendered));
            map.put("tr_safra", Integer.valueOf(this.mSaveFrameCount));
            map.put("tr_sfva", Integer.valueOf(this.mSurfaceValid));
            map.put("tr_hwc", Integer.valueOf(this.mSurfaceHWC));
            map.put("tr_sf_bf_size", new int[]{this.mSurfaceWidth, this.mSurfaceHeight});
            map.put("tr_reuse_sft", Integer.valueOf(this.mSurfaceTextureReuse));
            map.put("tr_off_size", new int[]{this.mSurfaceTextureWidth, this.mSurfaceTextureHeight});
            map.put("tr_data_sp", Integer.valueOf(this.mSurfaceTextureDataSpace));
            map.put("tr_eglsf", Integer.valueOf(this.mEGLSurfaceError));
            map.put("tr_bit_depth", Integer.valueOf(this.mEGLContextBitDepth));
            map.put("tr_gl3", Integer.valueOf(this.mUseGL3));
            map.put("tr_vport", new int[]{this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight});
            float[] fArr = this.mTexCoords;
            if (fArr != null && fArr.length > 0) {
                map.put("tr_tex_coords", fArr);
            } else {
                map.put("tr_tex_coords", new float[0]);
            }
            map.put("tr_texel_fet", Integer.valueOf(this.mUseTexelFetch));
            map.put("tr_blit", Integer.valueOf(this.mUseGLBlit));
            map.put("tr_tex_size", new int[]{this.mTexWidth, this.mTexHeight});
            map.put("tr_lymd", Integer.valueOf(this.mLayoutMode));
            map.put("tr_rotation", Integer.valueOf(this.mRotation));
            map.put("tr_mirror", Integer.valueOf(this.mMirror));
            map.put("tr_crop", new float[]{this.mCropX, this.mCropY, this.mCropWidth, this.mCropHeight});
            JSONArray jSONArray = new JSONArray();
            if (!this.mEffectConfigSetting.isEmpty()) {
                for (Map.Entry<Integer, Integer> entry : this.mEffectConfigSetting.entrySet()) {
                    if (entry.getKey().intValue() != 11 && entry.getValue().intValue() == 1) {
                        jSONArray.put(entry.getKey());
                    }
                }
            }
            map.put("tr_eff", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            if (!this.mEffectConfigUsing.isEmpty()) {
                for (Map.Entry<Integer, Integer> entry2 : this.mEffectConfigUsing.entrySet()) {
                    if (entry2.getKey().intValue() != 11 && entry2.getValue().intValue() == 1) {
                        jSONArray2.put(entry2.getKey());
                    }
                }
            }
            map.put("tr_use_eff", jSONArray2);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<Integer, List<Integer>> entry3 : this.mEffectInitError.entrySet()) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<Integer> it = entry3.getValue().iterator();
                while (it.hasNext()) {
                    jSONArray3.put(it.next());
                }
                jSONObject.put(String.valueOf(entry3.getKey()), jSONArray3);
            }
            map.put("tr_eff_init_fail", jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<Integer, List<Integer>> entry4 : this.mEffectProcessError.entrySet()) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<Integer> it2 = entry4.getValue().iterator();
                while (it2.hasNext()) {
                    jSONArray4.put(it2.next());
                }
                jSONObject.put(String.valueOf(entry4.getKey()), jSONArray4);
            }
            map.put("tr_eff_pro_fail", jSONObject2);
            map.put("tr_hw_buf_fail", Integer.valueOf(this.mHardwareBufferProcessError));
            int[] iArr = this.mHardwareBufferRect;
            if (iArr != null && iArr.length > 0) {
                map.put("tr_hw_buf_rect", iArr);
            } else {
                map.put("tr_hw_buf_rect", new int[0]);
            }
            map.put("sr_async_init", Integer.valueOf(this.mSRAsyncInit));
            map.put("sr_scon_asyinit", Integer.valueOf(this.mSRAsyncInitWithSharedContext));
            map.put("sr_tex_size", new int[]{this.mSROutputTexWidth, this.mSROutputTexHeight});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.TextureRenderEventLogger", "getAllEvents", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAllEvents exp = ");
            sb.append(e);
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            return null;
        }
        return map;
    }

    public void setSROutputTexSize(int i, int i2) {
        this.mSROutputTexWidth = i;
        this.mSROutputTexHeight = i2;
    }

    public void setSurfaceSize(int i, int i2) {
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
    }

    public void setSurfaceTextureSize(int i, int i2) {
        this.mSurfaceTextureWidth = i;
        this.mSurfaceTextureHeight = i2;
    }

    public void setTexSize(int i, int i2) {
        this.mTexWidth = i;
        this.mTexHeight = i2;
    }

    public void setEffectInitError(int i, int i2) {
        if (i > 0 && i < 31) {
            List<Integer> arrayList = this.mEffectInitError.get(Integer.valueOf(i));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(Integer.valueOf(i2))) {
                arrayList.add(Integer.valueOf(i2));
            }
            this.mEffectInitError.put(Integer.valueOf(i), arrayList);
        }
    }

    public void setEffectProcessError(int i, int i2) {
        if (i > 0 && i < 31) {
            List<Integer> arrayList = this.mEffectProcessError.get(Integer.valueOf(i));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(Integer.valueOf(i2))) {
                arrayList.add(Integer.valueOf(i2));
            }
            this.mEffectProcessError.put(Integer.valueOf(i), arrayList);
        }
    }

    public void setCropParams(float f, float f2, float f3, float f4) {
        this.mCropX = f;
        this.mCropY = f2;
        this.mCropWidth = f3;
        this.mCropHeight = f4;
    }

    public void setViewPort(int i, int i2, int i3, int i4) {
        this.mViewPortX = i;
        this.mViewPortY = i2;
        this.mViewPortWidth = i3;
        this.mViewPortHeight = i4;
    }
}
