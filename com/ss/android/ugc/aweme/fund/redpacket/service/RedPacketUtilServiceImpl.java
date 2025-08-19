package com.ss.android.ugc.aweme.fund.redpacket.service;

import android.app.Activity;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RedPacketUtilServiceImpl implements IRedPacketUtilService {
    public static final RedPacketUtilServiceImpl INSTANCE = new RedPacketUtilServiceImpl();
    public final /* synthetic */ IRedPacketUtilService $$delegate_0 = RedPacketUtilService.LIZ();

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public boolean canShowVideoRedPacket() {
        return this.$$delegate_0.canShowVideoRedPacket();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public void getRedPacketShareIm(String str, String str2, String str3, SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
        this.$$delegate_0.getRedPacketShareIm(str, str2, str3, sharePackage, function1);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public boolean isInRedPacket(Activity activity) {
        return this.$$delegate_0.isInRedPacket(activity);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public void registerLiveXBridge() {
        this.$$delegate_0.registerLiveXBridge();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public void setGeckoImage(ImageView imageView, String str, String imageName, String callerId, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        this.$$delegate_0.setGeckoImage(imageView, str, imageName, callerId, function0);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService
    public void setGeckoRadiusImage(RemoteImageView remoteImageView, String str, String imageName, float f, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        this.$$delegate_0.setGeckoRadiusImage(remoteImageView, str, imageName, f, function0);
    }
}
