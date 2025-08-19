package com.bytedance.android.livesdk.room.placeholder.behavior;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C06RT;
import X.C1460370nzs;
import X.C1673506aA;
import X.C1815506x4;
import X.C1888507Lc;
import X.C1937707bg;
import X.C1938807br;
import X.C1940607c9;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1940407c7;
import Y.AConsumerS91S0100000_3;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class AudienceGameCpWrapper extends C1937707bg {
    public final IExternalButton b;
    public final C1888507Lc c;
    public IMessageManager d;
    public DataCenter e;
    public final C1460370nzs f;
    public boolean g;
    public CompositeDisposable h;
    public final C1938807br i;

    @Override // X.C1937707bg, X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        this.b.onShow(c1888507Lc);
    }

    @Override // X.C1937707bg, X.C078W
    public final void onHide(boolean z) {
        this.b.onHide();
    }

    @Override // X.C1937707bg, X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (command instanceof C1815506x4) {
            LIZIZ(2, ((C1815506x4) command).LIZ);
        }
    }

    public final void LIZIZ(int i, boolean z) {
        if (this.g == z) {
            return;
        }
        if (z) {
            C06RT c06rtLIZJ = C1673506aA.LIZJ();
            ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE.extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
            c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, this.f);
        } else {
            C1673506aA.LIZJ().LJJIIJZLJL(ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE.extended(), this.f);
        }
        this.g = z;
        IGameCpLiveService gameCpLiveService = ((IMiddlewareHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getGameCpLiveService();
        if (gameCpLiveService != null) {
            gameCpLiveService.onMoveToFold(z, i);
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        IAnimationScheduler.LLJILJIL.getClass();
        IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
        if (iAnimationSchedulerLIZ != null) {
            iAnimationSchedulerLIZ.F11(this.i);
        }
        CompositeDisposable compositeDisposable = this.h;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.h = null;
    }

    @Override // X.C1937707bg, X.C078W
    public final void LLLLLLIL(final View view, DataCenter dataCenter) {
        RoomContext roomContextLIZLLL;
        Boolean boolValueOf;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = dataCenter;
        this.h = new CompositeDisposable();
        DataCenter dataCenter2 = this.e;
        DataCenter dataCenter3 = null;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
            dataCenter2 = null;
        }
        this.d = (IMessageManager) dataCenter2.get("data_message_manager", (String) null);
        if (DataCenterMiddlewareExKt.isInPreview(dataCenter)) {
            C04YG c04yg = RoomContext.R9;
            String strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter);
            c04yg.getClass();
            roomContextLIZLLL = C04YG.LIZJ(null, strLIZ);
        } else {
            roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        }
        if (roomContextLIZLLL != null) {
            InterfaceC1162204Zt interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZLLL.L5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[161]);
            if (interfaceC1162204Zt != null && (observableOnValueChanged2 = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 841), 544))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.h);
            }
            InterfaceC1162204Zt interfaceC1162204Zt2 = (InterfaceC1162204Zt) roomContextLIZLLL.v9.LIZ(roomContextLIZLLL, RoomContext.S9[44]);
            if (interfaceC1162204Zt2 != null && (observableOnValueChanged = interfaceC1162204Zt2.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 842), 544))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.h);
            }
        }
        if (DataCenterMiddlewareExKt.isInPreview(dataCenter)) {
            BaseBundle baseBundle = (BaseBundle) dataCenter.get("data_preview_outer_merge_data", (String) new Bundle());
            Set<String> setKeySet = baseBundle.keySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    Object obj = baseBundle.get(str);
                    if (obj != null) {
                        linkedHashMap.put(str, obj);
                    }
                }
            }
            if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.e8.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[285])) != null) {
                interfaceC1162304Zu.setValue(linkedHashMap);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DataCenterExtensionsKt.LIZ(null, dataCenter));
            sb.append(" onLoad: 监听预览流设置公参.  ");
            sb.append(linkedHashMap.get("is_ad"));
            sb.append((char) 12305);
            StringBuilderCache.release(sb);
        }
        this.b.onLoad();
        if (new SettingKey<Boolean>() { // from class: X.07bw
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                boolValueOf = Boolean.valueOf(viewGroup.getClipChildren());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                viewGroup.setClipChildren(true);
                ALogger.d("dirtyRegionOpt", "audience game cp clipChildren");
            }
        }
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
            View view2 = this.b.getView();
            this.b.onViewWillAttach(C1937707bg.LIZ(view));
            if (view2.getParent() == null) {
                ((ViewGroup) view).addView(view2);
            } else {
                C1940607c9.LIZ(String.valueOf(NewToolbarButtonConstants.GamePromote.LJ.getId()), dataCenter, this.c.LJIIJJI.LIZIZ, ErrorReason.GAMECP_TOOLBAR_VIEW_PARENT_IS_ALREADY_EXISTS.getValue(), null);
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07bs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.onViewAttached(C1937707bg.LIZ(view));
                }
            });
        }
        DataCenter dataCenter4 = this.e;
        if (dataCenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
        } else {
            dataCenter3 = dataCenter4;
        }
        Object obj2 = dataCenter3.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        ((Boolean) obj2).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.07br] */
    public AudienceGameCpWrapper(IExternalButton ext, DataCenter dataCenter, C1888507Lc button) {
        super(ext);
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(button, "button");
        this.b = ext;
        this.c = button;
        this.f = new C1460370nzs();
        this.i = new InterfaceC1940407c7() { // from class: X.07br
            @Override // X.InterfaceC1940407c7
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1940407c7
            public final ToolbarButton LIZIZ() {
                return ToolbarButton.GAME_PROMOTE_AUDIENCE;
            }

            @Override // X.InterfaceC1940407c7
            public final AbstractC1938307bm getInfo() {
                return new AbstractC1938307bm() { // from class: X.07bq
                };
            }

            @Override // X.InterfaceC1940407c7
            public final boolean LIZ(long j) {
                return this.LIZ.b.onTriggerAnimation(j);
            }
        };
    }
}
