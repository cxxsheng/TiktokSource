package com.ss.texturerender.effect.ICEffect;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.texturerender.effect.EffectFactory;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes47.dex */
public class ICEffectWrapper extends AbsEffect {
    public static boolean isLibLoaded = loadLibrary();
    public GLDefaultFilter mCropFilter;
    public GLDefaultFilter mDefaultFilter;
    public boolean mEnableVideoEffectPKGift;
    public boolean mEnableVideoEffectSixDofLite;
    public EffectTexture mExtraTexture;
    public long mHandle;
    public boolean mIsInit;
    public IEffectMsgListener mMsgListener;
    public boolean mProcessOccurError;
    public IEffectResourceFinder mResourceFinder;
    public String mSeiInfo;
    public String mSeiKey;
    public int mSixDofLiteMode;
    public int mSixDofLiteStreamLayout;

    public interface IEffectInitCallback extends Serializable {
        void onInitCallback(int i);
    }

    public interface IEffectLogListener extends Serializable {
        void onLogReport(int i, String str);
    }

    public interface IEffectMsgListener extends Serializable {
        void onMessageReceived(int i, long j, long j2, String str);
    }

    public interface IEffectResourceFinder extends Serializable {
        long createNativeResourceFinder(long j);

        void release(long j);
    }

    private native int _composerAppendNodesWithTags(long j, Object[] objArr, int i, Object[] objArr2);

    private native String _composerGetNodePaths(long j);

    private native int _composerRemoveNodes(long j, String[] strArr, int i);

    private native int _composerSetNodesWithTags(long j, Object[] objArr, int i, Object[] objArr2);

    public static native int _configABBooleanValue(long j, String str, boolean z);

    public static native int _configABFloatValue(long j, String str, float f);

    public static native int _configABIntValue(long j, String str, int i);

    public static native int _configABStringValue(long j, String str, String str2);

    private native int _configEffect(long j, int i, int i2, String str, String str2, String str3, String str4);

    private native long _createEffectWrapper();

    private native String _getEventData(long j, int i);

    private native int _initEffect(long j, int i, int i2, String str);

    private native int _processFrame(long j, int i, int i2, int i3, int i4, double d, String str, String str2);

    private native int _refreshResourceMemory(long j);

    private native int _release(long j);

    private native int _sendEffectMsg(long j, int i, int i2, int i3, String str);

    private native int _setAuxiliaryTexture(long j, int i, String str, int i2, int i3);

    private native int _setRenderCacheString(long j, String str, String str2);

    private native int _setTextureSize(long j, int i, int i2);

    private int initSixDofLite(Bundle bundle) {
        return 0;
    }

    private void processSixDofLiteAfter(EffectTexture effectTexture, FrameBuffer frameBuffer) {
    }

    private int releaseSixDofLite() {
        EffectTexture effectTexture = this.mExtraTexture;
        if (effectTexture != null) {
            effectTexture.giveBack();
            this.mExtraTexture = null;
        }
        this.mCropFilter = null;
        return 0;
    }

    public static boolean loadLibrary() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("texturerender_native");
            return true;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.ICEffect.ICEffectWrapper", "lolib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public int refreshResourceMemory() {
        int i_refreshResourceMemory = _refreshResourceMemory(this.mHandle);
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_refreshResourceMemory ret: ");
        sb.append(i_refreshResourceMemory);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return i_refreshResourceMemory;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        String[] strArrSplit;
        long j = this.mHandle;
        if (j != 0 && isLibLoaded) {
            String str_composerGetNodePaths = _composerGetNodePaths(j);
            if (!TextUtils.isEmpty(str_composerGetNodePaths) && (strArrSplit = str_composerGetNodePaths.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length > 0) {
                _composerRemoveNodes(this.mHandle, strArrSplit, strArrSplit.length);
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "remove composer nodes");
            }
            _release(this.mHandle);
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release effect");
            this.mHandle = 0L;
            this.mIsInit = false;
            this.mProcessOccurError = false;
            this.mSeiInfo = "";
            this.mDefaultFilter = null;
            releaseSixDofLite();
            return super.release();
        }
        return super.release();
    }

    public long getResourceFunc(long j) {
        IEffectResourceFinder iEffectResourceFinder = this.mResourceFinder;
        if (iEffectResourceFinder != null) {
            return iEffectResourceFinder.createNativeResourceFinder(j);
        }
        return 0L;
    }

    public ICEffectWrapper(int i) {
        super(i, 21);
        this.mSeiInfo = "";
        this.mSeiKey = "LiveSEI";
        this.mSixDofLiteMode = 2;
        this.mSixDofLiteStreamLayout = 1;
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new ICEffectWrapper, load so result: ");
        sb.append(isLibLoaded);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        this.mOrder = 99;
        this.mIsSupportOes = 0;
        this.mInTextureTarget = 3553;
    }

    public int composerRemoveNodes(Bundle bundle) {
        String[] stringArray;
        if (!isLibLoaded || !this.mIsInit || bundle == null || this.mHandle == 0 || (stringArray = bundle.getStringArray("node_path")) == null) {
            return -1;
        }
        int i_composerRemoveNodes = _composerRemoveNodes(this.mHandle, stringArray, stringArray.length);
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_composerRemoveNodes ret: ");
        sb.append(i_composerRemoveNodes);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return i_composerRemoveNodes;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public Object getOption(Bundle bundle) {
        if (!isLibLoaded || !this.mIsInit || bundle == null || this.mHandle == 0) {
            return null;
        }
        int i = bundle.getInt("action");
        if (i != 3) {
            if (i != 9) {
                return null;
            }
            return _getEventData(this.mHandle, bundle.getInt("event_type"));
        }
        return _composerGetNodePaths(this.mHandle);
    }

    public void sendEffectMsg(Bundle bundle) {
        if (isLibLoaded && this.mIsInit && bundle != null && this.mHandle != 0) {
            int i = bundle.getInt("msg_id");
            int i2 = bundle.getInt("msg_param1");
            int i3 = bundle.getInt("msg_param2");
            String string = bundle.getString("msg_param3");
            if (i != -1) {
                _sendEffectMsg(this.mHandle, i, i2, i3, string);
            }
        }
    }

    public int setRenderCacheString(Bundle bundle) {
        if (!isLibLoaded || !this.mIsInit || bundle == null || this.mHandle == 0) {
            return -1;
        }
        String string = bundle.getString("render_cache_key");
        String string2 = bundle.getString("render_cache_value");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return -1;
        }
        return _setRenderCacheString(this.mHandle, string, string2);
    }

    public void setSeiInfo(Bundle bundle) {
        if (this.mIsInit && bundle != null && this.mHandle != 0) {
            String string = bundle.getString("sei_key");
            String string2 = bundle.getString("sei_info");
            if (TextUtils.equals(string, "LiveSEI")) {
                this.mSeiInfo = string2;
            }
        }
    }

    public int setTextureSize(Bundle bundle) {
        if (isLibLoaded && this.mIsInit && bundle != null && this.mHandle != 0) {
            return _setTextureSize(this.mHandle, bundle.getInt("tex_width"), bundle.getInt("tex_height"));
        }
        return -1;
    }

    public void setVideoEffectSixDofLiteMode(Bundle bundle) {
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoEffectSixDofLiteMode, bundle: ");
        sb.append(bundle);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        this.mSixDofLiteMode = bundle.getInt("int_value", 2);
        this.mSixDofLiteStreamLayout = bundle.getInt("six_dof_lite_stream_layout", 1);
    }

    public int composerAppendNodesWithTags(Bundle bundle) {
        if (!isLibLoaded || !this.mIsInit || bundle == null || this.mHandle == 0) {
            return -1;
        }
        String[] stringArray = bundle.getStringArray("node_path");
        String[] stringArray2 = bundle.getStringArray("sticker_tags");
        if (stringArray == null) {
            return -1;
        }
        int i_composerAppendNodesWithTags = _composerAppendNodesWithTags(this.mHandle, stringArray, stringArray.length, stringArray2);
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_composerAppendNodesWithTags ret: ");
        sb.append(i_composerAppendNodesWithTags);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return i_composerAppendNodesWithTags;
    }

    public int composerSetNodesWithTags(Bundle bundle) {
        if (!isLibLoaded || !this.mIsInit || bundle == null || this.mHandle == 0) {
            return -1;
        }
        String[] stringArray = bundle.getStringArray("node_path");
        String[] stringArray2 = bundle.getStringArray("sticker_tags");
        if (stringArray == null) {
            return -1;
        }
        int i_composerSetNodesWithTags = _composerSetNodesWithTags(this.mHandle, stringArray, stringArray.length, stringArray2);
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_composerSetNodesWithTags ret: ");
        sb.append(i_composerSetNodesWithTags);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return i_composerSetNodesWithTags;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (this.mHandle == 0 || bundle == null || !isLibLoaded) {
            return;
        }
        switch (bundle.getInt("action")) {
            case 1:
                sendEffectMsg(bundle);
                break;
            case 2:
                composerSetNodesWithTags(bundle);
                break;
            case 4:
                composerAppendNodesWithTags(bundle);
                break;
            case 5:
                composerRemoveNodes(bundle);
                break;
            case 6:
                setSeiInfo(bundle);
                break;
            case 7:
                setRenderCacheString(bundle);
                break;
            case 8:
                setTextureSize(bundle);
                break;
            case 10:
                release();
                break;
            case 11:
                refreshResourceMemory();
                break;
            case 12:
                setVideoEffectEnable(bundle);
                break;
            case 13:
                setVideoEffectSixDofLiteMode(bundle);
                break;
        }
    }

    public void setVideoEffectEnable(Bundle bundle) {
        if (this.mIsInit && bundle != null && this.mHandle != 0) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoEffectEnable, bundle: ");
            sb.append(bundle);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            int i2 = bundle.getInt("ic_effect_video_effect_type", -1);
            boolean z = false;
            int i3 = bundle.getInt("int_value", 0);
            if (i2 == 1) {
                if (i3 == 1) {
                    z = true;
                }
                this.mEnableVideoEffectPKGift = z;
            } else {
                if (i2 != 2) {
                    return;
                }
                if (i3 == 1) {
                    z = true;
                }
                this.mEnableVideoEffectSixDofLite = z;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0156, code lost:
    
        if (r11 < 0) goto L43;
     */
    @Override // com.ss.texturerender.effect.AbsEffect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int init(android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.ICEffect.ICEffectWrapper.init(android.os.Bundle):int");
    }

    public void onLogReport(int i, String str) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, str);
    }

    private void processSixDofLite(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        String str;
        if (this.mSixDofLiteStreamLayout == 2) {
            str = "6dof_1_3_tex";
        } else {
            str = "6dof_2_2_tex";
        }
        _setAuxiliaryTexture(this.mHandle, effectTexture.getTexID(), str, effectTexture.getWidth(), effectTexture.getHeight());
    }

    private EffectTexture processSixDofLiteBefore(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        float f;
        float f2;
        float f3;
        if (this.mEnableVideoEffectSixDofLite && this.mSixDofLiteMode == 2) {
            if (this.mCropFilter == null) {
                GLDefaultFilter gLDefaultFilter = (GLDefaultFilter) EffectFactory.createEffect(this.mTexType, 7);
                this.mCropFilter = gLDefaultFilter;
                if (gLDefaultFilter == null) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "create GLDefaultFilter failed");
                    return null;
                }
                gLDefaultFilter.setSurfaceTexture(this.mSurfaceTexture);
                this.mCropFilter.init(null);
                this.mCropFilter.setParentRender(this.mParentRender);
                if (this.mSixDofLiteStreamLayout == 2) {
                    f = 0.33333334f;
                    f3 = 1.0f;
                    f2 = 0.0f;
                } else {
                    f = 0.5f;
                    f2 = 0.5f;
                    f3 = 0.5f;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("action", 28);
                bundle.putInt("effect_type", 11);
                bundle.putFloat("width", f);
                bundle.putFloat("height", f3);
                bundle.putFloat("x", 0.0f);
                bundle.putFloat("y", f2);
                this.mCropFilter.setOption(bundle);
            }
            EffectTexture effectTextureProcess = this.mCropFilter.process(effectTexture, frameBuffer, Boolean.FALSE);
            EffectTexture effectTexture2 = this.mExtraTexture;
            if (effectTexture2 != null) {
                effectTexture2.giveBack();
                this.mExtraTexture = null;
            }
            this.mExtraTexture = reverseTexture(effectTexture, frameBuffer, this.mSurfaceTexture);
            return effectTextureProcess;
        }
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        EffectTexture effectTextureReverseTexture;
        TextureRenderer textureRenderer;
        EffectTexture effectTextureGenTexture;
        EffectTexture effectTextureProcessSixDofLiteBefore = effectTexture;
        if (this.mEnableVideoEffectSixDofLite) {
            effectTextureProcessSixDofLiteBefore = processSixDofLiteBefore(effectTextureProcessSixDofLiteBefore, frameBuffer);
        }
        if (this.mHandle == 0 || effectTextureProcessSixDofLiteBefore == null || !this.mIsInit || !isLibLoaded || this.mSurfaceTexture.getIntOption(163) != 1 || (effectTextureReverseTexture = reverseTexture(effectTextureProcessSixDofLiteBefore, frameBuffer, this.mSurfaceTexture)) == null) {
            return effectTextureProcessSixDofLiteBefore;
        }
        if (effectTextureReverseTexture.getWidth() != 0 && effectTextureReverseTexture.getHeight() != 0) {
            if (frameBuffer != null && (textureRenderer = this.mParentRender) != null && textureRenderer.getEffectTextureManager() != null && this.mSurfaceTexture != null && (effectTextureGenTexture = this.mParentRender.getEffectTextureManager().genTexture(effectTextureProcessSixDofLiteBefore.getWidth(), effectTextureProcessSixDofLiteBefore.getHeight(), this.mSurfaceTexture.getIntOption(130), effectTextureProcessSixDofLiteBefore.getRect())) != null) {
                double dCurrentTimeMillis = ((long) ((System.currentTimeMillis() / 1000.0d) * 1000.0d)) / 1000.0d;
                if (this.mEnableVideoEffectSixDofLite && this.mSixDofLiteMode == 2) {
                    processSixDofLite(this.mExtraTexture, frameBuffer);
                }
                int i_processFrame = _processFrame(this.mHandle, effectTextureReverseTexture.getTexID(), effectTextureGenTexture.getTexID(), effectTextureReverseTexture.getWidth(), effectTextureReverseTexture.getHeight(), dCurrentTimeMillis, this.mSeiKey, this.mSeiInfo);
                effectTextureReverseTexture.giveBack();
                if (i_processFrame == 0) {
                    this.mProcessOccurError = false;
                    EffectTexture effectTextureReverseTexture2 = reverseTexture(effectTextureGenTexture, frameBuffer, this.mSurfaceTexture);
                    if (effectTextureReverseTexture2 != null) {
                        effectTextureProcessSixDofLiteBefore.giveBack();
                        effectTextureReverseTexture2.giveBack();
                        return new EffectTexture((EffectTextureManager) null, effectTextureReverseTexture2.getTexID(), effectTextureReverseTexture2.getWidth(), effectTextureReverseTexture2.getHeight(), 3553, effectTextureReverseTexture2.getRect());
                    }
                    effectTextureGenTexture.giveBack();
                    return effectTextureProcessSixDofLiteBefore;
                }
                if (!this.mProcessOccurError) {
                    int i = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("iceffect process error code: ");
                    sb.append(i_processFrame);
                    TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                    VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                    int i2 = this.mEffectType;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("iceffect process error code: ");
                    sb2.append(i_processFrame);
                    videoSurfaceTexture.notifyError(18, i2, StringBuilderCache.release(sb2));
                    this.mProcessOccurError = true;
                }
                effectTextureGenTexture.giveBack();
                return effectTextureProcessSixDofLiteBefore;
            }
            effectTextureReverseTexture.giveBack();
            return effectTextureProcessSixDofLiteBefore;
        }
        effectTextureReverseTexture.giveBack();
        return effectTextureProcessSixDofLiteBefore;
    }

    public EffectTexture reverseTexture(EffectTexture effectTexture, FrameBuffer frameBuffer, VideoSurfaceTexture videoSurfaceTexture) {
        if (this.mDefaultFilter == null) {
            GLDefaultFilter gLDefaultFilter = (GLDefaultFilter) EffectFactory.createEffect(this.mTexType, 7);
            this.mDefaultFilter = gLDefaultFilter;
            if (gLDefaultFilter == null) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "create GLDefaultFilter failed");
                return null;
            }
            gLDefaultFilter.setSurfaceTexture(videoSurfaceTexture);
            this.mDefaultFilter.init(null);
            this.mDefaultFilter.setParentRender(this.mParentRender);
        }
        this.mDefaultFilter.setOption(31, 1);
        return this.mDefaultFilter.process(effectTexture, frameBuffer);
    }

    public void onReceiveEffectMessage(int i, long j, long j2, String str) {
        int i2 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveEffectMessage, msgType: ");
        sb.append(i);
        sb.append(", arg: ");
        sb.append(str);
        TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb));
        IEffectMsgListener iEffectMsgListener = this.mMsgListener;
        if (iEffectMsgListener != null) {
            iEffectMsgListener.onMessageReceived(i, j, j2, str);
        }
    }
}
