package com.ss.android.ugc.aweme.hotspot.component;

import X.C1009460cGb;
import X.C1009480cGd;
import X.C1BN0;
import X.C468360IId;
import X.InterfaceC1009050cFw;
import X.InterfaceC1013930cNo;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopTriggerType;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelPinTopAB;
import com.ss.android.ugc.aweme.hotspot.component.HotSpotPinTopComponent;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HotSpotPinTopComponent extends AbsFeedComponent {
    public final C1009480cGd j;
    public final C468360IId k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public long f10411m;
    public long n;
    public final C1009460cGb o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HotSpotPinTopComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.bp(this.j);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0(this.o);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        this.f10411m += System.currentTimeMillis() - this.n;
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cGd] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0cGb] */
    public HotSpotPinTopComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new InterfaceC1013930cNo() { // from class: X.0cGd
            @Override // X.InterfaceC1013930cNo
            public final String LIZ() {
                return "homepage_pad_hot";
            }

            @Override // X.InterfaceC1013930cNo
            public final void LIZJ(String componentId) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LIZLLL(String componentId) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJII(String componentId) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJ(String componentId, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LIZIZ(String componentId, PinTopDismissReason dismissReason, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJI(String str, AbstractC2210941BYj abstractC2210941BYj, Map<String, ? extends Object> map, Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit> function3) {
                C1009510cGg.LIZ(str, abstractC2210941BYj, function3);
            }

            @Override // X.InterfaceC1013930cNo
            public final void LJFF(String componentId, AbstractC2210941BYj style, PinTopTriggerType triggerType, Function1 isIntercept) {
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(style, "style");
                Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                Intrinsics.checkNotNullParameter(isIntercept, "isIntercept");
                C793102wY c793102wY = (C793102wY) HotSpotChannelPinTopAB.LIZIZ.getValue();
                if (c793102wY != null && c793102wY.LIZIZ() == 1 && triggerType == PinTopTriggerType.COMMON) {
                    isIntercept.invoke(Boolean.TRUE);
                } else {
                    isIntercept.invoke(Boolean.FALSE);
                }
            }
        };
        this.k = new C468360IId();
        this.o = new InterfaceC1234520i7b() { // from class: X.0cGb
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                if (Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_pad_hot")) {
                    Disposable disposable = this.a.l;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    HotSpotPinTopComponent hotSpotPinTopComponent = this.a;
                    hotSpotPinTopComponent.f10411m = 0L;
                    hotSpotPinTopComponent.n = 0L;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.ys0(this.j);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(this.o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0159 A[RETURN] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleResumeP(X.C1690660tzJ r18) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.component.HotSpotPinTopComponent.handleResumeP(X.0tzJ):void");
    }
}
