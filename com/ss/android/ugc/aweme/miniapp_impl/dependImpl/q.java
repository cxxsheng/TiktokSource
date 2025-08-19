package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import Y.AObjectS303S0100000_12;
import android.content.Context;
import android.util.Size;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp;
import com.ss.android.ugc.aweme.services.external.IVideoEditorListener;

/* loaded from: classes5.dex */
public final class q implements IVideoEditorDepend {
    public IVESdkServiceForMiniApp LIZ;

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final boolean cancel() {
        this.LIZ.cancel();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final void destroy() {
        this.LIZ.destroy();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final int prepare() {
        return this.LIZ.prepare();
    }

    public class b implements IVideoEditorListener {
        public final /* synthetic */ IVideoEditorDepend.IVideoEditorListener LIZ;

        @Override // com.ss.android.ugc.aweme.services.external.IVideoEditorListener
        public final void onCompileDone() {
            IVideoEditorDepend.IVideoEditorListener iVideoEditorListener = this.LIZ;
            if (iVideoEditorListener != null) {
                iVideoEditorListener.onCompileDone();
            }
            IVESdkServiceForMiniApp iVESdkServiceForMiniApp = q.this.LIZ;
            if (iVESdkServiceForMiniApp != null) {
                iVESdkServiceForMiniApp.destroy();
            }
        }

        @Override // com.ss.android.ugc.aweme.services.external.IVideoEditorListener
        public final void onProgress(float f) {
            IVideoEditorDepend.IVideoEditorListener iVideoEditorListener = this.LIZ;
            if (iVideoEditorListener != null) {
                iVideoEditorListener.onProgress(f);
            }
        }

        public b(IVideoEditorDepend.IVideoEditorListener iVideoEditorListener) {
            this.LIZ = iVideoEditorListener;
        }

        @Override // com.ss.android.ugc.aweme.services.external.IVideoEditorListener
        public final void onCompileError(int i, int i2, float f, String str) {
            IVideoEditorDepend.IVideoEditorListener iVideoEditorListener = this.LIZ;
            if (iVideoEditorListener != null) {
                iVideoEditorListener.onCompileError(i, i2, f, str);
            }
            IVESdkServiceForMiniApp iVESdkServiceForMiniApp = q.this.LIZ;
            if (iVESdkServiceForMiniApp != null) {
                iVESdkServiceForMiniApp.destroy();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final void createVEEditor(String str) {
        this.LIZ = IExternalService.Companion.getOrDefault().veSdkServiceForMiniApp(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final void initVesdk(Context context, String str) {
        this.LIZ.initVesdk(context, str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final boolean compile(String str, Size size, IVideoEditorDepend.IVideoEditorListener iVideoEditorListener) {
        return this.LIZ.compile(str, size, new b(iVideoEditorListener));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final void createVEEditor(Context context, String str, IVideoEditorDepend.IVideoEditorCreator iVideoEditorCreator) {
        AsyncService asyncServiceFrom = AsyncService.from(IExternalService.class);
        asyncServiceFrom.withDialog(context);
        asyncServiceFrom.execute(new AObjectS303S0100000_12(iVideoEditorCreator, 16));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final int addAudioTrack(String str, int i, int i2, int i3, int i4) {
        return this.LIZ.addAudioTrack(str, i, i2, i3, i4);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final int addImageSticker(String str, float f, float f2, float f3, float f4) {
        return this.LIZ.addImageSticker(str, f, f2, f3, f4);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend
    public final int initVideoEditor(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, float[] fArr) {
        return this.LIZ.init(strArr, iArr, iArr2, strArr2, fArr);
    }
}
