package com.ss.android.ugc.aweme.services;

import X.C527120Kf5;
import X.InterfaceC527130Kf6;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.services.photo.IPhotoService;

/* loaded from: classes5.dex */
public class PhotoService implements IPhotoService {
    @Override // com.ss.android.ugc.aweme.services.photo.IPhotoService
    public int[] getImageWidthHeight(String str) {
        return C527120Kf5.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.photo.IPhotoService
    public PhotoContext compress(String str, InterfaceC527130Kf6 interfaceC527130Kf6) {
        return C527120Kf5.LIZ(str, interfaceC527130Kf6, 1080, 1920);
    }

    @Override // com.ss.android.ugc.aweme.services.photo.IPhotoService
    public PhotoContext compress(String str, InterfaceC527130Kf6 interfaceC527130Kf6, int i, int i2) {
        return C527120Kf5.LIZ(str, interfaceC527130Kf6, i, i2);
    }
}
