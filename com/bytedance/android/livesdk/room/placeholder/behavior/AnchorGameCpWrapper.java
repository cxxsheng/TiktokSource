package com.bytedance.android.livesdk.room.placeholder.behavior;

import X.C04YG;
import X.C0E5W;
import X.C0XNL;
import X.C1452530nnE;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1817306xM;
import X.C1888507Lc;
import X.C1937707bg;
import X.C934340aJR;
import X.C944710aaA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1460300nzl;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class AnchorGameCpWrapper extends C1937707bg implements Observer<KVData> {
    public final IExternalButton b;
    public final Boolean c;
    public final String d;
    public DataCenter e;
    public View f;
    public CompositeDisposable g;

    @Override // X.C1937707bg, X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        DataCenter dataCenter;
        this.b.onShow();
        if (Intrinsics.areEqual(this.c, Boolean.FALSE) && (dataCenter = this.e) != null) {
            dataCenter.lambda$put$1("data_live_anchor_game_promote_float_window_status", Boolean.TRUE);
        }
    }

    @Override // X.C1937707bg, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, AnchorGameCpWrapper.class.getName());
            LIZJ(this, view);
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void onHide(boolean z) {
        this.b.onHide();
        DataCenter dataCenter = this.e;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_anchor_game_promote_float_window_status", Boolean.FALSE);
        }
    }

    public final void LIZIZ(boolean z) {
        View view = this.f;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_tips);
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view2 = view3;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jb1);
        if (z) {
            if (textView != null) {
                textView.setText(C1452530nnE.LIZ.getValue().LJFF());
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (textView != null) {
                TimonTransmit.android_view_View_postDelayed(textView, new Runnable() { // from class: X.0nzW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ(false);
                    }
                }, C1452530nnE.LIZ.getValue().LJ());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_page", "live_detail"))));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "promotelive_introduce_remind", null, null, 56);
            return;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    public final void LIZLLL(View view) {
        ToolbarBroadcastFunction toolbarBroadcastFunction;
        InterfaceC1162204Zt<Room> room;
        Room value;
        long id = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        }
        ToolbarBroadcastFunction toolbarBroadcastFunction2 = ToolbarBroadcastFunction.GAME_PROMOTE;
        if (NewCommonSlotOpt.LIZIZ()) {
            BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.e);
            if (bottomToolbarViewModelLIZ != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                bottomToolbarViewModelLIZ.Zk1(context, id, toolbarBroadcastFunction2, new InterfaceC1460300nzl() { // from class: X.0nzV
                    @Override // X.InterfaceC1460300nzl
                    public final /* synthetic */ void LIZ() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final /* synthetic */ void onCancelClick() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final /* synthetic */ void onConfirmClick() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final void LIZIZ(C1888507Lc from, C1888507Lc to, boolean z) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        Intrinsics.checkNotNullParameter(to, "to");
                        if (z) {
                            IGameCpLiveService gameCpLiveService = ((IMiddlewareHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getGameCpLiveService();
                            if (gameCpLiveService != null) {
                                gameCpLiveService.onAnchorClickToolbarIcon();
                            }
                            IGameCpLiveService gameCpLiveService2 = ((IMiddlewareHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getGameCpLiveService();
                            if (gameCpLiveService2 != null) {
                                gameCpLiveService2.onReplaceResult(z, from.LIZ);
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.e);
        boolean z = LiveFlavorUtils.isDouyin;
        if (c1460190nzaLIZ.LJII() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        } else if (c1460190nzaLIZ.LJFF() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_APP;
        } else if (c1460190nzaLIZ.LIZIZ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.COMMERCE;
        } else if (c1460190nzaLIZ.LIZJ() == 1) {
            toolbarBroadcastFunction = toolbarBroadcastFunction2;
        } else if (c1460190nzaLIZ.LJIIIZ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.WELFARE;
        } else if (c1460190nzaLIZ.LIZLLL() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.GROUP_PURCHASE;
        } else if (c1460190nzaLIZ.LJ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MIX_MINI_APP;
        } else if (c1460190nzaLIZ.LJI() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_GAME;
        } else {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        }
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1460160nzX.LIZLLL(context2, c1460190nzaLIZ, id, toolbarBroadcastFunction, toolbarBroadcastFunction2, AFLambdaS328S0000000_30.get$arr$(456), new ALambdaS503S0200000_30(this, toolbarBroadcastFunction2, 150), AFLambdaS328S0000000_30.get$arr$(385));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C1460190nza c1460190nza;
        Room value;
        InterfaceC1162204Zt<Room> room;
        KVData kVData = (KVData) obj;
        View view = null;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != 919040494) {
                if (iHashCode == 1322102715 && key.equals("DATA_GAME_PROMOTE_ANCHOR_BTN_ATTACH") && !NewCommonSlotOpt.LIZIZ()) {
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                        value = room.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE) && value != null) {
                        View view2 = this.f;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("itemView");
                            view2 = null;
                        }
                        if (view2 instanceof ViewGroup) {
                            C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.e);
                            if (c1460190nzaLIZ.LIZJ() == 0 && c1460190nzaLIZ.LIZJ) {
                                View view3 = this.f;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                                    view3 = null;
                                }
                                view3.setVisibility(0);
                                View view4 = this.f;
                                if (view4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                                } else {
                                    view = view4;
                                }
                                view.setAlpha(1.0f);
                                return;
                            }
                            View view5 = this.f;
                            if (view5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                            } else {
                                view = view5;
                            }
                            view.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("data_live_mini_app_commerce_status") || NewCommonSlotOpt.LIZIZ() || (c1460190nza = (C1460190nza) kVData.getData()) == null) {
                return;
            }
            Boolean bool = this.c;
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                return;
            }
            int iLIZJ = c1460190nza.LIZJ();
            if (iLIZJ != 0) {
                if (iLIZJ != 1) {
                    View view6 = this.f;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view6 = null;
                    }
                    view6.setVisibility(0);
                    View view7 = this.f;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    } else {
                        view = view7;
                    }
                    view.setAlpha(0.5f);
                    return;
                }
                View view8 = this.f;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    view8 = null;
                }
                view8.setVisibility(0);
                View view9 = this.f;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                } else {
                    view = view9;
                }
                view.setAlpha(1.0f);
                DataCenter dataCenter = this.e;
                if (dataCenter == null) {
                    return;
                }
                dataCenter.lambda$put$1("data_live_anchor_game_promote_float_window_status", Boolean.TRUE);
                return;
            }
            View view10 = this.f;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
            } else {
                view = view10;
            }
            view.setVisibility(8);
            DataCenter dataCenter2 = this.e;
            if (dataCenter2 == null) {
                return;
            }
            dataCenter2.lambda$put$1("data_live_anchor_game_promote_float_window_status", bool2);
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNl1;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        dataCenter.removeObserver(this);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtNl1 = roomContextLIZLLL.Nl1()) != null) {
            interfaceC1162204ZtNl1.setValue(Boolean.FALSE);
        }
        CompositeDisposable compositeDisposable = this.g;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public static void LIZJ(AnchorGameCpWrapper anchorGameCpWrapper, View view) {
        String simpleName;
        super.onClick(view);
        if (Intrinsics.areEqual(anchorGameCpWrapper.c, Boolean.TRUE)) {
            if (NewCommonSlotOpt.LIZIZ() && view != null) {
                anchorGameCpWrapper.LIZLLL(view);
            } else {
                C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(anchorGameCpWrapper.e);
                if (c1460190nzaLIZ.LIZJ() == 0 && c1460190nzaLIZ.LIZJ) {
                    C1460160nzX.LIZ(anchorGameCpWrapper.e);
                    if (view != null) {
                        anchorGameCpWrapper.LIZLLL(view);
                    }
                }
                anchorGameCpWrapper.LIZIZ(false);
            }
        } else {
            anchorGameCpWrapper.LIZIZ(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(anchorGameCpWrapper.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.r.pla20.beh.anc112", "com_bytedance_android_livesdk_room_placeholder_behavior_AnchorGameCpWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNl1;
        String asString;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IGameCpLiveService gameCpLiveService = ((IMiddlewareHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getGameCpLiveService();
        if (gameCpLiveService != null) {
            gameCpLiveService.setParentView(view, this.c);
        }
        this.f = view;
        PoolUtilKt.removeParent(this.b.getView());
        super.LLLLLLIL(view, dataCenter);
        this.e = dataCenter;
        dataCenter.observe("data_live_mini_app_commerce_status", this, true);
        dataCenter.observeForever("DATA_GAME_PROMOTE_ANCHOR_BTN_ATTACH", this, true);
        try {
            JsonElement jsonElement2 = C0E5W.LIZLLL.parse(this.d);
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("pop_up_guide_bubble")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            if (TextUtils.equals(asString, ProfileManager.VERSION)) {
                LIZIZ(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.r.pla20.beh.anc112", "canspopgubub", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("canShowPopupGuideBubble: Error parsing json-->", th);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtNl1 = roomContextLIZLLL.Nl1()) != null) {
            interfaceC1162204ZtNl1.setValue(Boolean.TRUE);
        }
        C1460190nza c1460190nza = (C1460190nza) dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
        c1460190nza.LIZJ = true;
        c1460190nza.LJIIJJI = true;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C944710aaA.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS380S0000000_22.get$arr$(126), 551)), compositeDisposable);
        this.g = compositeDisposable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorGameCpWrapper(IExternalButton ext, Boolean bool, String extraData) {
        super(ext);
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.b = ext;
        this.c = bool;
        this.d = extraData;
    }
}
