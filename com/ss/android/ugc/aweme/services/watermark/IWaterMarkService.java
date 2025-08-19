package com.ss.android.ugc.aweme.services.watermark;

import X.C0TIK;
import X.C536020KtR;
import X.InterfaceC2318801Fit;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;

/* loaded from: classes5.dex */
public interface IWaterMarkService {

    /* loaded from: classes11.dex */
    public interface IWatermarkParam {
        Object getRaw();

        int getXOffset();

        int getYOffset();

        void setXOffset(int i);

        void setYOffset(int i);
    }

    public interface IWatermarkParamBuilderService {

        public static final class DefaultImpls {
        }

        IWatermarkParam createAILivePhotoWatermark(String str, int[] iArr);

        IWatermarkParam createWatermark(int i, String str, C0TIK c0tik, int[] iArr, boolean z, String str2, boolean z2);

        IWatermarkParam createWatermark(String str, String str2, String str3, int[] iArr);
    }

    void cancelWaterMark();

    String[] createWaterMarkImages(String str, String str2, String str3, String str4, boolean z);

    IPhotoProcessService photoProcessService();

    void waterMark(int i, String str, String str2, int[] iArr, InterfaceC2318801Fit interfaceC2318801Fit);

    void waterMark(C536020KtR c536020KtR);

    IWatermarkParamBuilderService watermarkParamBuilderService();
}
