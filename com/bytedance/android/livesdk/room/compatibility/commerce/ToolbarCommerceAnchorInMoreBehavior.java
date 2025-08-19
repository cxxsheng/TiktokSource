package com.bytedance.android.livesdk.room.compatibility.commerce;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1486070ofK;
import X.C1817306xM;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1460300nzl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ToolbarCommerceAnchorInMoreBehavior implements C078W, Observer<KVData> {
    public final Context a;
    public DataCenter b;
    public Room c;
    public View d;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LIZ() {
        DataCenter dataCenter;
        Room room;
        IHostCommerceServiceLive iHostCommerceServiceLiveLIZJ;
        if ((this.a instanceof FragmentActivity) && (dataCenter = this.b) != null && (room = (Room) dataCenter.get("data_room")) != null && room.getOwner() != null && (iHostCommerceServiceLiveLIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZJ()) != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZIZ = "live_take_detail";
            iLiveLoggerLIZLLL.sendLog("livesdk_anchor_goods_click", Room.class, c274780Aj3);
            Context context = this.a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("entry_name", "commerce_in_more");
            iHostCommerceServiceLiveLIZJ.showLivePromotionListFragment(context, jSONObject);
        }
    }

    public final void LIZJ() {
        boolean z;
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.b);
        if (c1460190nzaLIZ.LIZIZ() == 0 && c1460190nzaLIZ.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        View view = null;
        if (z) {
            View view2 = this.d;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.d;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
            } else {
                view = view3;
            }
            view.setAlpha(1.0f);
            return;
        }
        View view4 = this.d;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view = view4;
        }
        view.setVisibility(8);
    }

    public ToolbarCommerceAnchorInMoreBehavior(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarCommerceAnchorInMoreBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        DataCenter dataCenter;
        KVData kVData = (KVData) obj;
        View view = null;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != 919040494) {
                if (iHashCode == 2100706180 && key.equals("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH") && Intrinsics.areEqual(kVData.getData(Boolean.FALSE), Boolean.TRUE) && this.c != null) {
                    View view2 = this.d;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                    } else {
                        view = view2;
                    }
                    if (view instanceof ViewGroup) {
                        LIZJ();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!key.equals("data_live_mini_app_commerce_status") || kVData.getData() == null || (dataCenter = this.b) == null || !Intrinsics.areEqual(dataCenter.get("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH", (String) Boolean.FALSE), Boolean.TRUE)) {
                return;
            }
            LIZJ();
        }
    }

    public final void LIZLLL(View view) {
        long id;
        ToolbarBroadcastFunction toolbarBroadcastFunction;
        Room room = this.c;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        ToolbarBroadcastFunction toolbarBroadcastFunction2 = ToolbarBroadcastFunction.COMMERCE;
        if (NewCommonSlotOpt.LIZIZ()) {
            BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.b);
            if (bottomToolbarViewModelLIZ != null) {
                bottomToolbarViewModelLIZ.Zk1(this.a, id, toolbarBroadcastFunction2, new InterfaceC1460300nzl() { // from class: X.0nze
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
                            this.LIZ.LIZ();
                        }
                    }
                });
                return;
            }
            return;
        }
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.b);
        if (c1460190nzaLIZ.LJII() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        } else if (c1460190nzaLIZ.LJFF() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_APP;
        } else if (c1460190nzaLIZ.LIZIZ() == 1) {
            toolbarBroadcastFunction = toolbarBroadcastFunction2;
        } else if (c1460190nzaLIZ.LIZJ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.GAME_PROMOTE;
        } else if (c1460190nzaLIZ.LJIIIZ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.WELFARE;
        } else if (c1460190nzaLIZ.LIZLLL() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.GROUP_PURCHASE;
        } else if (c1460190nzaLIZ.LJ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MIX_MINI_APP;
        } else if (c1460190nzaLIZ.LJI() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_GAME;
        } else {
            boolean z = LiveFlavorUtils.isDouyin;
            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        }
        C1460160nzX.LIZLLL(this.a, c1460190nzaLIZ, id, toolbarBroadcastFunction, toolbarBroadcastFunction2, new ALambdaS861S0100000_30(this, 696), new ALambdaS503S0200000_30(this, toolbarBroadcastFunction2, 149), AFLambdaS328S0000000_30.get$arr$(385));
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        dataCenter.removeObserver(this);
        this.c = null;
    }

    public static void LIZIZ(ToolbarCommerceAnchorInMoreBehavior toolbarCommerceAnchorInMoreBehavior, View v) {
        toolbarCommerceAnchorInMoreBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (NewCommonSlotOpt.LIZIZ()) {
            toolbarCommerceAnchorInMoreBehavior.LIZLLL(v);
        } else {
            C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(toolbarCommerceAnchorInMoreBehavior.b);
            if (c1460190nzaLIZ.LIZIZ() == 0 && c1460190nzaLIZ.LIZIZ) {
                C1460160nzX.LIZ(toolbarCommerceAnchorInMoreBehavior.b);
                toolbarCommerceAnchorInMoreBehavior.LIZLLL(v);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarCommerceAnchorInMoreBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.r.com85.com2.ToolbarCommerceAnchorInMoreBehavior", "com_bytedance_android_livesdk_room_compatibility_commerce_ToolbarCommerceAnchorInMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    @Override // X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLIL(android.view.View r7, com.bytedance.ies.sdk.widgets.DataCenter r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.0sLS r0 = X.C183P.LJFF(r0)
            boolean r0 = r0 instanceof com.bytedance.android.livesdk.chatroom.RoomContext
            r5 = 0
            boolean r0 = com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt.LIZIZ()
            java.lang.String r2 = "extended(...)"
            if (r0 != 0) goto L31
            X.06RT r1 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.COMMERCE_MORE
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = r0.extended()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.LJ(r0)
        L31:
            r6.d = r7
            X.05wI r0 = X.C1641106Ny.f
            r0.getClass()
            X.06Ny r0 = X.C1555905wI.LIZ(r8)
            if (r0 == 0) goto La9
            X.04Zt r0 = r0.Zk1()
            if (r0 == 0) goto La9
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto La9
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.COMMERCE_MORE
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = r0.extended()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.Object r0 = r1.get(r0)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto La9
            java.lang.Object r4 = r0.invoke()
            android.view.View r4 = (android.view.View) r4
        L63:
            r3 = 1
            if (r4 == 0) goto L8b
            android.view.View r1 = r6.d
            if (r1 != 0) goto L70
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r5
        L70:
            r0 = 2131377090(0x7f0a3bc2, float:1.8374374E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            r0.addView(r4)
            com.bytedance.android.livesdk.utils.DialogUIHelper r2 = com.bytedance.android.livesdk.utils.DialogUIHelper.INSTANCE
            kotlin.jvm.internal.ALambdaS861S0100000_30 r1 = new kotlin.jvm.internal.ALambdaS861S0100000_30
            r0 = 695(0x2b7, float:9.74E-43)
            r1.<init>(r4, r0)
            r2.updateUI(r3, r1)
        L8b:
            com.bytedance.android.live.core.utils.DataCenterCommonFields r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.common(r8)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r0.getRoom()
            boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.depend.model.live.Room
            if (r0 == 0) goto L9a
            r5 = r1
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r5
        L9a:
            r6.c = r5
            r6.b = r8
            java.lang.String r0 = "data_live_mini_app_commerce_status"
            r8.observe(r0, r6, r3)
            java.lang.String r0 = "DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH"
            r8.observeForever(r0, r6, r3)
            return
        La9:
            r4 = r5
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.room.compatibility.commerce.ToolbarCommerceAnchorInMoreBehavior.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
