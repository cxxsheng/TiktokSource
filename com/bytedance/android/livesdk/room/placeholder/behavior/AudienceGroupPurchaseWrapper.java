package com.bytedance.android.livesdk.room.placeholder.behavior;

import X.C1813006wf;
import X.C1813306wi;
import X.C1888507Lc;
import X.C1936507bU;
import X.C1937707bg;
import X.C1937907bi;
import X.InterfaceC1940407c7;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class AudienceGroupPurchaseWrapper extends C1937707bg implements Observer<KVData>, ILivePreviewBusinessInject {
    public final IExternalButton b;
    public DataCenter c;
    public final Lazy d;
    public final C1937907bi e;

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // X.C1937707bg, X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        this.b.onShow(c1888507Lc);
    }

    @Override // X.C1937707bg, X.C078W
    public final void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
        if (z) {
            this.b.onHide();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.07bi] */
    public AudienceGroupPurchaseWrapper(IExternalButton ext) {
        super(ext);
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.b = ext;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(329));
        this.e = new InterfaceC1940407c7() { // from class: X.07bi
            @Override // X.InterfaceC1940407c7
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1940407c7
            public final ToolbarButton LIZIZ() {
                return ToolbarButton.GROUP_PURCHASE_AUDIENCE;
            }

            @Override // X.InterfaceC1940407c7
            public final AbstractC1938307bm getInfo() {
                return C1938407bn.LIZIZ;
            }

            @Override // X.InterfaceC1940407c7
            public final boolean LIZ(long j) {
                String strLIZ;
                ALogger.i("AnimationCenterScheduler", "start group purchase");
                IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) this.LIZ.d.getValue();
                if (iHostLiveLocalLife != null) {
                    DataCenter dataCenter = this.LIZ.c;
                    if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter)) == null) {
                        strLIZ = "";
                    }
                    return iHostLiveLocalLife.startIconAnimation(strLIZ, j);
                }
                return false;
            }
        };
    }

    @Override // X.C1937707bg, X.C078W
    public final void KC(C1888507Lc c1888507Lc) {
        String str;
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
        IExternalButton iExternalButton = this.b;
        if (c1888507Lc == null || (str = c1888507Lc.LIZLLL) == null) {
            str = "";
        }
        iExternalButton.onBehaviorUpdate(str);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        IExternalButton iExternalButton = this.b;
        if (iExternalButton instanceof ILivePreviewBusinessInject) {
            return ((ILivePreviewBusinessInject) iExternalButton).onBindBridge(bridge);
        }
        return new ILiveEnterRoomCallback() { // from class: X.0s59
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                ILiveEnterRoomParams iLiveEnterRoomParamsSimple = ILiveEnterRoomParams.Companion.simple(EnterKey.PreviewLifeIcon.INSTANCE, "local_service");
                iLiveEnterRoomParamsSimple.getBusinessBundle().putString("locallife_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
                return iLiveEnterRoomParamsSimple;
            }
        };
    }

    @Override // X.C1937707bg, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        if (C1936507bU.LIZ()) {
            ALogger.i("AnimationCenterScheduler", "unregister group purchase");
            IAnimationScheduler.LLJILJIL.getClass();
            IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
            if (iAnimationSchedulerLIZ != null) {
                iAnimationSchedulerLIZ.F11(this.e);
            }
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void LLLLLLIL(View view, final DataCenter dataCenter) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        this.c = dataCenter;
        if (C1936507bU.LIZ()) {
            ALogger.i("AnimationCenterScheduler", "register group purchase");
            try {
                if (C1813306wi.LIZ.getValue().booleanValue()) {
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    Runnable runnable = new Runnable() { // from class: X.07bj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
                            DataCenter dataCenter2 = dataCenter;
                            companion.getClass();
                            IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter2);
                            if (iAnimationSchedulerLIZ != null) {
                                iAnimationSchedulerLIZ.Yj(this.e);
                            }
                        }
                    };
                    Long value = C1813006wf.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    objValueOf = Boolean.valueOf(handlerLIZIZ.postDelayed(runnable, value.longValue()));
                } else {
                    IAnimationScheduler.LLJILJIL.getClass();
                    IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
                    if (iAnimationSchedulerLIZ != null) {
                        iAnimationSchedulerLIZ.Yj(this.e);
                        objValueOf = Unit.INSTANCE;
                    } else {
                        objValueOf = null;
                    }
                }
                Result.m1866constructorimpl(objValueOf);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.r.pla20.beh.aud86", "olo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
