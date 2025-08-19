package com.ss.android.ugc.aweme.feed.trackevent.business;

import X.C03B7;
import X.C1068800doJ;
import X.C1699130uCy;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixEventExtension implements TrackNodeExtension {
    public static volatile MixEventExtension a;

    public static MixEventExtension LJJIIJ() {
        if (a == null) {
            synchronized (MixEventExtension.class) {
                if (a == null) {
                    a = new MixEventExtension();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && C1699130uCy.LJII(mixInfo)) {
            C1068800doJ.LIZ(params, "mix_sub_type", String.valueOf(mixInfo.getSubType()), InterfaceC1992507kW.LIZ);
        }
    }
}
