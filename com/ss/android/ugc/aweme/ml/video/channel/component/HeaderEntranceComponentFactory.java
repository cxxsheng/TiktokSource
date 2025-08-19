package com.ss.android.ugc.aweme.ml.video.channel.component;

import X.C1AUL;
import X.C1B6Z;
import X.C2203631B6g;
import X.InterfaceC2203521B5v;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVChannelHistoryEntranceExp;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory;
import com.ss.android.ugc.aweme.ml.video.channel.component.base.MLVideoChannelComponentScope;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HeaderEntranceComponentFactory implements IMLVideoChannelComponentFactory {
    public static HeaderEntranceComponentFactory LIZJ() {
        return new HeaderEntranceComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final MLVideoChannelComponentScope[] scope() {
        return C1AUL.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final boolean LIZ() {
        if (((Boolean) MLVChannelHistoryEntranceExp.LIZ.getValue()).booleanValue() && !IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.component.base.IMLVideoChannelComponentFactory
    public final C1B6Z LIZIZ(InterfaceC2203521B5v context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2203631B6g(context);
    }
}
