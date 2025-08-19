package com.ss.android.ugc.aweme.services.photo;

import X.InterfaceC527130Kf6;
import com.ss.android.ugc.aweme.photo.PhotoContext;

/* loaded from: classes5.dex */
public interface IPhotoService {
    PhotoContext compress(String str, InterfaceC527130Kf6 interfaceC527130Kf6);

    PhotoContext compress(String str, InterfaceC527130Kf6 interfaceC527130Kf6, int i, int i2);

    int[] getImageWidthHeight(String str);
}
