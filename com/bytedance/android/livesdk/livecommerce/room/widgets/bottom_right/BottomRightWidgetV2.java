package com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right;

import X.C0OTA;
import X.C0OV6;
import X.C0OV9;
import X.C0OX1;
import X.C15ZS;
import X.C2346411GmK;
import X.C624550OUw;
import X.C624680OVj;
import X.InterfaceC2344371Gj2;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomRightBanner;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardWidgetController;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S1510000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class BottomRightWidgetV2 extends C15ZS implements IECWidgetType, IWidgetType, C0OX1 {
    public final C2346411GmK a;
    public final InterfaceC2344371Gj2 b;
    public final C0OV6 c;
    public Disposable d;
    public final C624550OUw e;
    public final BottomRightCardManager f;
    public final C0OV9 g;
    public boolean h;

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onHide() {
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onLoad() {
        this.h = true;
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onShow() {
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECWidgetType
    public final IECWidgetType.ECExternalWidgetType LIZJ() {
        return IECWidgetType.ECExternalWidgetType.ECOMMERCE_POP_CARD;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType
    public final IWidgetType.ExternalWidgetType LIZLLL() {
        return IWidgetType.ExternalWidgetType.ECOMMERCE_POP_CARD;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final View getView() {
        return this.f.getView();
    }

    @Override // X.C0OX1
    public final void onDestroy() throws JSONException {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f.onDestroy();
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onUnload() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = false;
    }

    @Override // X.C0OX1
    public final void load() {
        ECLiveEntranceMonitor.trace(TrackLoadSettingsAtom.TYPE, "BottomRightWidgetV2", false);
        this.a.rl1().onValueChanged().subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 201), 26));
        BottomRightCardManager bottomRightCardManager = this.f;
        if ((bottomRightCardManager instanceof C0OTA) && bottomRightCardManager != null) {
            ECLogService eCLogService = ECLogService.INSTANCE;
            eCLogService.tag("LiveCardLoad").i("try show related card on room enter");
            bottomRightCardManager.LJIILIIL();
            eCLogService.tag("LiveCardLoad").i("try show explain card on room enter");
            bottomRightCardManager.LJI(null, false, null, null, null, null, new ALambdaS898S0100000_14(this, 202));
        }
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        C624680OVj.LIZ(getView());
    }

    @Override // X.C0OX1
    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBottomCardVisible=");
        sb.append(z);
        sb.append(" hasLoaded=");
        sb.append(this.h);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "BottomRightWidgetV2", false);
        try {
            if (z) {
                if (!this.h) {
                    this.b.LJ(this, ECBottomRightBanner.INSTANCE);
                }
                OptCardUtil.debug(null, "call requestShow");
                this.b.LIZ(this);
                return;
            }
            this.b.LJII(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.bot14.BottomRightWidgetV2", "setBottomCardVisibility", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            ECLogService.INSTANCE.tag("BottomRightWidgetV2").e("setBottomCardVisibility error", e);
        }
    }

    public BottomRightWidgetV2(Context context, C2346411GmK ecContext, InterfaceC2344371Gj2 iLiveRoomViewHandler, C0OV6 roomContextController, LiveRoomParams liveRoomParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(iLiveRoomViewHandler, "iLiveRoomViewHandler");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.a = ecContext;
        this.b = iLiveRoomViewHandler;
        this.c = roomContextController;
        C624550OUw c624550OUw = new C624550OUw(ecContext, roomContextController);
        this.e = c624550OUw;
        BottomRightCardManager bottomRightCardManager = new BottomRightCardManager(context, c624550OUw, liveRoomParams, new IGetExplainPromotion() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right.BottomRightWidgetV2$bottomRightCardManager$1$getExplainCardPromotion$1
            @Override // com.bytedance.android.ec.common.api.IGetExplainPromotion
            public final void getExplainCardPromotion(String str, boolean z, Pair<Long, Long> pair, ECPopProductInfo eCPopProductInfo, String str2, Map<String, String> map, Function1<? super ECCurrentPromotion, Unit> callback) {
                String str3 = str2;
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (str3 == null || str3.length() <= 0) {
                    if (this.LIZ.c.LJIL()) {
                        str3 = "/live/promotions/pop/preview/";
                    } else {
                        str3 = null;
                    }
                }
                Disposable disposable = this.LIZ.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                BottomRightWidgetV2 bottomRightWidgetV2 = this.LIZ;
                bottomRightWidgetV2.d = SchedulerUtilKt.io2main(bottomRightWidgetV2.g.LIZIZ(bottomRightWidgetV2.e, false, false, z, eCPopProductInfo, map, str3)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS2S1510000_14((Function1) callback, (Function1<? super ECCurrentPromotion, Unit>) pair, (Pair<Long, Long>) this, (BottomRightWidgetV2$bottomRightCardManager$1$getExplainCardPromotion$1) this.LIZ, (BottomRightWidgetV2) z, (boolean) map, (Map<String, String>) str3, (String) 1), 26), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (Function1<? super byte[], Unit>) CameraPositionSearchWaitTime.DEFAULT), 26));
            }
        }, 0, new IBottomRightCardBtmInfo() { // from class: X.0OX5
            @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
            public final String get3DBtm() {
                return "c2627.d969730";
            }

            @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
            public final String getButtonBtm() {
                return "c2627.d6587";
            }

            @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
            public final String getItemBtm() {
                return "c2627.d4434";
            }

            @Override // com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo
            public final String getMatchingBtm() {
                return "c2627.d661279";
            }
        }, roomContextController);
        ExplainCardWidgetController explainCardWidgetController = bottomRightCardManager.g;
        if ((explainCardWidgetController instanceof ExplainCardWidgetController) && explainCardWidgetController != null) {
            explainCardWidgetController.LJIIJ = this;
        }
        RelatedCardWidgetController relatedCardWidgetController = bottomRightCardManager.h;
        if ((relatedCardWidgetController instanceof RelatedCardWidgetController) && relatedCardWidgetController != null) {
            relatedCardWidgetController.LJIIIIZZ = this;
        }
        this.f = bottomRightCardManager;
        this.g = new C0OV9();
    }
}
