package com.ss.android.ugc.aweme.fund.redpacket.service;

import android.app.Activity;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface IRedPacketUtilService {
    boolean canShowVideoRedPacket();

    void getRedPacketShareIm(String str, String str2, String str3, SharePackage sharePackage, Function1<? super SharePackage, Unit> function1);

    boolean isInRedPacket(Activity activity);

    void registerLiveXBridge();

    void setGeckoImage(ImageView imageView, String str, String str2, String str3, Function0<Unit> function0);

    void setGeckoRadiusImage(RemoteImageView remoteImageView, String str, String str2, float f, Function0<Unit> function0);
}
