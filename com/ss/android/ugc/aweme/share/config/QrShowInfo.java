package com.ss.android.ugc.aweme.share.config;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.LocalQrChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class QrShowInfo implements QModel {
    public int a;
    public boolean b;
    public List<DecorateQrChannel> c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public String g;
    public final UrlModel h;
    public final Bundle i;
    public boolean j;
    public boolean k;

    public QrShowInfo() {
        this(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QrShowInfo)) {
            return false;
        }
        QrShowInfo qrShowInfo = (QrShowInfo) obj;
        return this.a == qrShowInfo.a && this.b == qrShowInfo.b && Intrinsics.areEqual(this.c, qrShowInfo.c) && this.d == qrShowInfo.d && this.e == qrShowInfo.e && Intrinsics.areEqual(this.f, qrShowInfo.f) && Intrinsics.areEqual(this.g, qrShowInfo.g) && Intrinsics.areEqual(this.h, qrShowInfo.h) && Intrinsics.areEqual(this.i, qrShowInfo.i);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a * 31) + (this.b ? 1231 : 1237)) * 31) + this.c.hashCode()) * 31) + (this.d ? 1231 : 1237)) * 31) + (this.e ? 1231 : 1237)) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.h;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Bundle bundle = this.i;
        return iHashCode4 + (bundle != null ? bundle.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QrShowInfo(style=");
        sb.append(this.a);
        sb.append(", canceledOnTouchOutside=");
        sb.append(this.b);
        sb.append(", channelList=");
        sb.append(this.c);
        sb.append(", isLand=");
        sb.append(this.d);
        sb.append(", hasStatusBar=");
        sb.append(this.e);
        sb.append(", title=");
        sb.append(this.f);
        sb.append(", description=");
        sb.append(this.g);
        sb.append(", avatar=");
        sb.append(this.h);
        sb.append(", extraParams=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanceledOnTouchOutside() {
        return this.b;
    }

    public final void setDismiss(boolean z) {
        this.k = z;
    }

    public final void setQrDataLoadFinish(boolean z) {
        this.j = z;
    }

    public QrShowInfo(int i, List channelList, boolean z, String str, String str2, UrlModel urlModel, Bundle bundle, int i2) {
        boolean z2;
        i = (i2 & 1) != 0 ? R.style.__res_0x7f120ae7 : i;
        if ((i2 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        channelList = (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.mutableListOf(new DecorateQrChannel(new QQChannel()), new DecorateQrChannel(new QzoneChannel()), new DecorateQrChannel(new WechatChannel()), new DecorateQrChannel(new WechatMomentChannel()), new LocalQrChannel(null)) : channelList;
        z = (i2 & 8) != 0 ? false : z;
        boolean z3 = (i2 & 16) != 0;
        str = (i2 & 32) != 0 ? "" : str;
        str2 = (i2 & 64) != 0 ? "" : str2;
        urlModel = (i2 & 128) != 0 ? null : urlModel;
        bundle = (i2 & 256) != 0 ? new Bundle() : bundle;
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        this.a = i;
        this.b = z2;
        this.c = channelList;
        this.d = z;
        this.e = z3;
        this.f = str;
        this.g = str2;
        this.h = urlModel;
        this.i = bundle;
        new WechatChannel();
    }
}
