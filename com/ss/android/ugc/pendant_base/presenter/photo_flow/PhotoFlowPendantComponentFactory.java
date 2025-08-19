package com.ss.android.ugc.pendant_base.presenter.photo_flow;

import X.C1068860doP;
import X.C1072000dtT;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.api.IPhotoFlowAbility;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.feature.photoflow.PhotoFlowPlayerComponent;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotoFlowPendantComponentFactory implements IFlowPageComponentFactory {
    public static PhotoFlowPendantComponentFactory LIZLLL() {
        return new PhotoFlowPendantComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final List<PhotosPage> LIZIZ() {
        return C1072000dtT.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final InterfaceC1071980dtR LIZJ(final InterfaceC1071960dtP context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbsFlowPageComponent(context) { // from class: X.0fbQ
            public final String d;
            public boolean e;

            @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071970dtQ
            public final void onPause() {
                InterfaceC1137700fbR interfaceC1137700fbR = (InterfaceC1137700fbR) GoldPendantService.INSTANCE.query(InterfaceC1137700fbR.class);
                if (interfaceC1137700fbR != null) {
                    interfaceC1137700fbR.LJJIJ("feed_ins_fullpage", false);
                }
                IPhotoFlowAbility iPhotoFlowAbilityLIZ = PhotoFlowPlayerComponent.LIZ();
                if (iPhotoFlowAbilityLIZ != null) {
                    iPhotoFlowAbilityLIZ.LJJIJ("feed_ins_fullpage", false);
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071970dtQ
            public final void onResume() {
                this.e = true;
                InterfaceC1137700fbR interfaceC1137700fbR = (InterfaceC1137700fbR) GoldPendantService.INSTANCE.query(InterfaceC1137700fbR.class);
                if (interfaceC1137700fbR != null) {
                    interfaceC1137700fbR.LJJIIZI(LIZIZ().getAwemeId());
                }
                IPhotoFlowAbility iPhotoFlowAbilityLIZ = PhotoFlowPlayerComponent.LIZ();
                if (iPhotoFlowAbilityLIZ != null) {
                    iPhotoFlowAbilityLIZ.LJJIIZI(LIZIZ().getAwemeId());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "pageContext");
                this.d = "PhotoFlowPendantControllComponent";
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071990dtS
            public final void LIZ(boolean z) {
                IVideoPendant iVideoPendantLIZIZ;
                IVideoPendant iVideoPendantLIZIZ2;
                String str = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPinchStableStateChange ");
                sb.append(z);
                ALog.i(str, StringBuilderCache.release(sb));
                if (z) {
                    IPendantFactory iPendantFactory = (IPendantFactory) ServiceManagerExt.getOrNull(IPendantFactory.class);
                    if (iPendantFactory != null && (iVideoPendantLIZIZ2 = iPendantFactory.LIZIZ()) != null) {
                        iVideoPendantLIZIZ2.hidePendant(false, true);
                    }
                    ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
                    if (iLuckybirdServiceLIZ != null) {
                        iLuckybirdServiceLIZ.LJIJJ("pinch_change", false);
                    }
                    InterfaceC1137700fbR interfaceC1137700fbR = (InterfaceC1137700fbR) GoldPendantService.INSTANCE.query(InterfaceC1137700fbR.class);
                    if (interfaceC1137700fbR != null) {
                        interfaceC1137700fbR.LJJIJ("feed_ins_fullpage", true);
                    }
                    IPhotoFlowAbility iPhotoFlowAbilityLIZ = PhotoFlowPlayerComponent.LIZ();
                    if (iPhotoFlowAbilityLIZ != null) {
                        iPhotoFlowAbilityLIZ.LJJIJ("feed_ins_fullpage", true);
                        return;
                    }
                    return;
                }
                if (!this.e) {
                    return;
                }
                IPendantFactory iPendantFactory2 = (IPendantFactory) ServiceManagerExt.getOrNull(IPendantFactory.class);
                if (iPendantFactory2 != null && (iVideoPendantLIZIZ = iPendantFactory2.LIZIZ()) != null) {
                    iVideoPendantLIZIZ.showPendant(true, true);
                }
                ILuckybirdService iLuckybirdServiceLIZ2 = LuckyBirdServiceImpl.LIZ();
                if (iLuckybirdServiceLIZ2 != null) {
                    iLuckybirdServiceLIZ2.LJIJJ("pinch_change", true);
                }
                InterfaceC1137700fbR interfaceC1137700fbR2 = (InterfaceC1137700fbR) GoldPendantService.INSTANCE.query(InterfaceC1137700fbR.class);
                if (interfaceC1137700fbR2 != null) {
                    interfaceC1137700fbR2.LJJIIZI(LIZIZ().getAwemeId());
                }
                IPhotoFlowAbility iPhotoFlowAbilityLIZ2 = PhotoFlowPlayerComponent.LIZ();
                if (iPhotoFlowAbilityLIZ2 == null) {
                    return;
                }
                iPhotoFlowAbilityLIZ2.LJJIIZI(LIZIZ().getAwemeId());
            }

            @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071970dtQ
            public final void onViewCreated(View view, Bundle bundle) {
                ViewGroup viewGroup = (ViewGroup) ((Activity) this.c.getValue()).findViewById(R.id.content);
                if (viewGroup == null) {
                    return;
                }
                PendantConfigImpl.LIZ().showVideoPendantWithDefaultConfig(viewGroup, "feed_ins_fullpage");
                ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
                if (iLuckybirdServiceLIZ != null) {
                    iLuckybirdServiceLIZ.LJIILIIL((FragmentActivity) this.c.getValue(), "feed_ins_fullpage");
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final boolean LIZ(C1068860doP pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (Intrinsics.areEqual(pageData.LIZ.getEventType(), "homepage_square")) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
