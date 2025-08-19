package com.bytedance.android.livesdk.widgetdescriptor.event.resolver;

import X.AbstractC1625090sHY;
import X.C06EX;
import X.C06NV;
import X.C1624140sG1;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class LandBottomRightBannerResolver {
    public final DataCenter LIZ;
    public final ViewProxy LIZIZ;
    public final Property<Boolean> LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;
    public AbstractC1625090sHY LJFF;

    public final void LIZ() {
        C1624140sG1 c1624140sG1LIZ;
        Disposable disposableSubscribe;
        Observable<ICardLifecycle$State> observableLJIIJ;
        C06NV c06nvBusinessCards;
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        Disposable disposableSubscribe2 = null;
        if (iMsgWindowService != null && (c06nvBusinessCards = iMsgWindowService.businessCards()) != null) {
            c1624140sG1LIZ = c06nvBusinessCards.LIZ(this.LIZ);
        } else {
            c1624140sG1LIZ = null;
        }
        this.LJFF = c1624140sG1LIZ;
        if (c1624140sG1LIZ != null && (observableLJIIJ = c1624140sG1LIZ.LJIIJ()) != null) {
            disposableSubscribe = observableLJIIJ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 984), 637));
        } else {
            disposableSubscribe = null;
        }
        this.LJ = disposableSubscribe;
        Property<Boolean> property = this.LIZJ;
        if (property != null) {
            disposableSubscribe2 = property.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 985), 637));
        }
        this.LIZLLL = disposableSubscribe2;
    }

    public LandBottomRightBannerResolver(DataCenter dataCenter, C06EX c06ex, Property property) {
        this.LIZ = dataCenter;
        this.LIZIZ = c06ex;
        this.LIZJ = property;
    }
}
