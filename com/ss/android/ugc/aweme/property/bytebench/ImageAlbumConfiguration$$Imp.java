package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class ImageAlbumConfiguration$$Imp implements ImageAlbumConfiguration {
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public InterfaceC1778310wGg mStrategyImp;

    @Override // com.ss.android.ugc.aweme.property.bytebench.ImageAlbumConfiguration
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ImageAlbumConfiguration
    public int glMaxTextureSize() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "avtools_gl_max_texture_size", -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.ima34", "glmaxtexsi", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ImageAlbumConfiguration
    public int jingxuanGlMaxTextureSize() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "avtools_gl_max_texture_size_jx", -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.ima34", "jiglmaxtexsi", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ImageAlbumConfiguration, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
