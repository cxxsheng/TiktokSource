package com.ss.bytertc.engine.video;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.NativeAmazingEffectFunctions;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.List;

/* loaded from: classes49.dex */
public class AmazingEffect extends IAmazingEffect {
    public static boolean mLibraryLoaded;
    public long mNativeAmazingEffect;

    private boolean amazingEffectInvalid() {
        if (this.mNativeAmazingEffect == 0) {
            return true;
        }
        return false;
    }

    public static String getEffectSDKVersion() {
        if (!mLibraryLoaded) {
            return "unkonw";
        }
        return NativeAmazingEffectFunctions.nativeGetEffectSDKVersion();
    }

    public void dispose() {
        LogUtil.i("AmazingEffect", "dispose amazing effect");
        this.mNativeAmazingEffect = 0L;
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("effect");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("volcenginertc");
            mLibraryLoaded = true;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.vi.AmazingEffect", "<clinit>", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            mLibraryLoaded = false;
        }
    }

    public AmazingEffect(long j) {
        this.mNativeAmazingEffect = j;
        LogUtil.i("AmazingEffect", "create amazing effect");
    }

    @Override // com.ss.bytertc.engine.video.IAmazingEffect
    public int setAlgoModelResourceFinder(IRtcResourceFinder iRtcResourceFinder) {
        if (amazingEffectInvalid()) {
            LogUtil.e("AmazingEffect", "invalid, setAlgoModelResourceFinder failed.");
            return -1006;
        }
        EffectResourceFinderAdapter.sFinder = iRtcResourceFinder;
        return 0;
    }

    @Override // com.ss.bytertc.engine.video.IAmazingEffect
    public int appendEffectNodes(List<String> list) {
        if (amazingEffectInvalid()) {
            LogUtil.e("AmazingEffect", "invalid, appendEffectNodes failed.");
            return -1006;
        }
        if (list == null) {
            LogUtil.e("AmazingEffect", "param invalid, appendEffectNodes failed.");
            return -1;
        }
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        return NativeAmazingEffectFunctions.nativeAppendAmazingEffectNodes(this.mNativeAmazingEffect, strArr);
    }

    @Override // com.ss.bytertc.engine.video.IAmazingEffect
    public int removeEffectNodes(List<String> list) {
        if (amazingEffectInvalid()) {
            LogUtil.e("AmazingEffect", "invalid, removeEffectNodes failed.");
            return -1006;
        }
        if (list == null) {
            LogUtil.e("AmazingEffect", "param invalid, appendEffectNodes failed.");
            return -1;
        }
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        return NativeAmazingEffectFunctions.nativeRemoveAmazingEffectNodes(this.mNativeAmazingEffect, strArr);
    }

    @Override // com.ss.bytertc.engine.video.IAmazingEffect
    public int setEffectNodes(List<String> list) {
        if (amazingEffectInvalid()) {
            LogUtil.e("AmazingEffect", "invalid, setEffectNodes failed.");
            return -1006;
        }
        if (list == null) {
            LogUtil.e("AmazingEffect", "param invalid, appendEffectNodes failed.");
            return -1;
        }
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        return NativeAmazingEffectFunctions.nativeSetAmazingEffectNodes(this.mNativeAmazingEffect, strArr);
    }

    @Override // com.ss.bytertc.engine.video.IAmazingEffect
    public void setVirtualBackgroundFilePath(String str, int i) {
        if (amazingEffectInvalid()) {
            LogUtil.e("AmazingEffect", "invalid, updateEffectNode failed.");
        } else {
            NativeAmazingEffectFunctions.nativeSetVirtualBackgroundFilePath(this.mNativeAmazingEffect, str, i);
        }
    }

    @Override // com.ss.bytertc.engine.video.IAmazingEffect
    public int replaceEffectNodes(List<String> list, List<String> list2) {
        if (amazingEffectInvalid()) {
            LogUtil.e("AmazingEffect", "invalid, removeEffectNodes failed.");
            return -1006;
        }
        if (list != null && list2 != null) {
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            String[] strArr2 = new String[list2.size()];
            list2.toArray(strArr2);
            return NativeAmazingEffectFunctions.nativeReplaceAmazingEffectNodes(this.mNativeAmazingEffect, strArr, strArr2);
        }
        LogUtil.e("AmazingEffect", "param invalid, appendEffectNodes failed.");
        return -1;
    }

    @Override // com.ss.bytertc.engine.video.IAmazingEffect
    public int updateEffectNode(String str, String str2, float f) {
        if (amazingEffectInvalid()) {
            LogUtil.e("AmazingEffect", "invalid, updateEffectNode failed.");
            return -1006;
        }
        return NativeAmazingEffectFunctions.nativeUpdateAmazingEffectNode(this.mNativeAmazingEffect, str, str2, f);
    }
}
