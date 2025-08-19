package com.ss.android.ugc.aweme.im.bullet.api;

import X.C1708270uRi;
import X.InterfaceC1745860vQL;
import android.content.Context;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.ss.android.ugc.aweme.im.bullet.bean.BulletCacheData;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;

/* loaded from: classes29.dex */
public interface IBulletService {
    int LIZ();

    void LIZIZ(int i, int i2, ImDynamicPatch imDynamicPatch, String str);

    void LIZJ(String str);

    void LIZLLL(int i, int i2, String str);

    void LJ(String str);

    IContainerView LJFF(Context context, ClientData clientData, C1708270uRi c1708270uRi, String str, String str2, String str3);

    void LJI(String str, String str2, String str3, String str4, String str5);

    void LJII(BulletCacheData bulletCacheData);

    void LJIIIIZZ(String str, String str2, String str3);

    void LJIIIZ(Context context, String str, InterfaceC1745860vQL interfaceC1745860vQL, String str2);

    void LJIIJ(String str, String str2, String str3, String str4, String str5);

    IContainerView LJIIJJI(Context context, String str, String str2, ClientData clientData, String str3);

    void LJIIL(String str);

    void clearBulletCache(String str);

    IContainerView generateBulletContainerView(Context context, String str);

    BulletCacheData getBulletCacheData(String str);

    IContainerView getBulletContainerViewInCache(Context context, String str, String str2, ClientData clientData, String str3);

    boolean isCacheFull(Context context, String str, String str2);

    void putBulletContainerViewToCache(Context context, IContainerView iContainerView, String str);
}
