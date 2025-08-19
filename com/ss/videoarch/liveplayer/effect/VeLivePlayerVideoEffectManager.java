package com.ss.videoarch.liveplayer.effect;

import X.C905700ZYf;
import X.C906020ZZl;
import X.C906160ZZz;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.ICEffect.ICEffectWrapper;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.log.VeLivePlayerLogConfig;
import com.ss.videoarch.liveplayer.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public final class VeLivePlayerVideoEffectManager {
    public VideoSurface LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final VideoLiveManager LJI;

    public interface VeLivePlayerVideoEffectCallback {
    }

    public interface VeLivePlayerVideoEffectMessageListener {
    }

    public interface VeLivePlayerVideoEffectResourceFinder {
    }

    public final void LIZ() {
        if (this.LJ && this.LIZ != null) {
            MyLog.i("VeLivePlayerVideoEffectManager", "release effect");
            Bundle bundle = new Bundle();
            bundle.putInt("effect_type", 21);
            bundle.putInt("action", 10);
            this.LIZ.setEffect(bundle);
            this.LJ = false;
            this.LJFF = false;
            this.LIZIZ = false;
            this.LJI.stopUseTextureRender();
        }
    }

    public VeLivePlayerVideoEffectManager(VideoLiveManager videoLiveManager) {
        this.LJI = videoLiveManager;
    }

    public final void LIZIZ(final a aVar) {
        VideoLiveManager videoLiveManager;
        int i;
        MyLog.i("VeLivePlayerVideoEffectManager", "setupWithConfig effect");
        if (!this.LJ && (videoLiveManager = this.LJI) != null) {
            if (videoLiveManager.getEnableTexturerender() == 0) {
                if (aVar.LJ) {
                    this.LJI.setIntOption(227, 1);
                }
                this.LJI.dynamicOpenTextureRender(true);
            }
            VideoSurface textureSurface = this.LJI.getTextureSurface();
            this.LIZ = textureSurface;
            if (textureSurface == null) {
                w wVar = new w(-308);
                C905700ZYf c905700ZYf = aVar.LJIIJ;
                if (c905700ZYf != null) {
                    c905700ZYf.LIZ(wVar);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("action", 21);
            bundle.putInt("effect_type", 21);
            bundle.putString("platform_config", aVar.LIZ);
            bundle.putString("license", aVar.LIZJ);
            bundle.putString("cache_path", aVar.LIZIZ);
            bundle.putString("ab_config", aVar.LIZLLL);
            bundle.putString("log_key", aVar.LJI);
            bundle.putInt("use_gl3", aVar.LJ ? 1 : 0);
            VeLivePlayerLogConfig.VeLivePlayerLogLevel veLivePlayerLogLevel = aVar.LJII;
            if (veLivePlayerLogLevel == VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelVerbose) {
                i = 2;
            } else if (veLivePlayerLogLevel == VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelDebug) {
                i = 3;
            } else if (veLivePlayerLogLevel == VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelInfo) {
                i = 4;
            } else if (veLivePlayerLogLevel == VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelWarn) {
                i = 5;
            } else if (veLivePlayerLogLevel != VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelError && veLivePlayerLogLevel == VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelNone) {
                i = 8;
            } else {
                i = 6;
            }
            bundle.putInt("log_level", i);
            bundle.putString("device_name", aVar.LJFF);
            bundle.putSerializable("msg_callback", new ICEffectWrapper.IEffectMsgListener() { // from class: com.ss.videoarch.liveplayer.effect.VeLivePlayerVideoEffectManager.1
                @Override // com.ss.texturerender.effect.ICEffect.ICEffectWrapper.IEffectMsgListener
                public void onMessageReceived(int i2, long j, long j2, String str) {
                    C906020ZZl c906020ZZl = aVar.LJIIIZ;
                    if (c906020ZZl != null) {
                        Function1<String, Unit> function1 = c906020ZZl.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("effect message callback, msgId:");
                        sb.append(i2);
                        sb.append(", param1:");
                        sb.append(j);
                        sb.append(", param2:");
                        sb.append(j2);
                        sb.append(", param3:");
                        sb.append(str);
                        function1.invoke(StringBuilderCache.release(sb));
                        VideoEffectMessageListener videoEffectMessageListener = c906020ZZl.LIZIZ.LJIIIIZZ;
                        if (videoEffectMessageListener != null) {
                            videoEffectMessageListener.onMessage(i2, j, j2, str);
                        }
                    }
                }
            });
            bundle.putSerializable("init_callback", new ICEffectWrapper.IEffectInitCallback() { // from class: com.ss.videoarch.liveplayer.effect.VeLivePlayerVideoEffectManager.2
                @Override // com.ss.texturerender.effect.ICEffect.ICEffectWrapper.IEffectInitCallback
                public void onInitCallback(int i2) {
                    w wVar2;
                    if (i2 == 0) {
                        wVar2 = new w(0);
                        VeLivePlayerVideoEffectManager.this.LJFF = true;
                    } else {
                        wVar2 = new w(-309);
                    }
                    C905700ZYf c905700ZYf2 = aVar.LJIIJ;
                    if (c905700ZYf2 != null) {
                        c905700ZYf2.LIZ(wVar2);
                    }
                }
            });
            bundle.putSerializable("resource_finder", new ICEffectWrapper.IEffectResourceFinder() { // from class: com.ss.videoarch.liveplayer.effect.VeLivePlayerVideoEffectManager.3
                @Override // com.ss.texturerender.effect.ICEffect.ICEffectWrapper.IEffectResourceFinder
                public void release(long j) {
                }

                @Override // com.ss.texturerender.effect.ICEffect.ICEffectWrapper.IEffectResourceFinder
                public long createNativeResourceFinder(long j) {
                    long jCreateNativeResourceFinder;
                    C906160ZZz c906160ZZz = aVar.LJIIIIZZ;
                    if (c906160ZZz != null) {
                        VideoEffectResourceFinder videoEffectResourceFinder = c906160ZZz.LIZ.LJIIJ;
                        if (videoEffectResourceFinder != null) {
                            jCreateNativeResourceFinder = videoEffectResourceFinder.createNativeResourceFinder(j);
                        } else {
                            jCreateNativeResourceFinder = -1;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createNativeResourceFinder, ret: ");
                        sb.append(jCreateNativeResourceFinder);
                        MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
                        return jCreateNativeResourceFinder;
                    }
                    return 0L;
                }
            });
            this.LIZ.setEffect(bundle);
            this.LJ = true;
        }
    }
}
