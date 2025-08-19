package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui;

import X.AnonymousClass0701;
import X.AnonymousClass0762;
import X.C06ZD;
import X.C07JV;
import X.C07NN;
import X.C07OR;
import X.C07OS;
import X.C07OY;
import X.C07P7;
import X.C1756906nc;
import X.C1786106sK;
import X.C1883907Ji;
import X.C1896107Oa;
import X.InterfaceC1129404Nd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraAdapter extends RecyclerView.Adapter<C07OY> implements C07OS {
    public final DataCenter a;
    public final ITabView.Scene b;
    public final Function0<Unit> c;
    public final List<VSCameraInfo> d;
    public final List<C07OY> e;
    public long f;
    public int g;
    public final C07JV h;
    public long i;

    @Override // X.C07OS
    public final Function0<Unit> LJIIIZ() {
        return this.c;
    }

    @Override // X.C07OS
    public final DataCenter getDataCenter() {
        return this.a;
    }

    @Override // X.C07OS
    public final ITabView.Scene getScene() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLL() {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraAdapter.LLLLL():void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ((ArrayList) this.e).add(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C07OY holder = (C07OY) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        ((ArrayList) this.e).remove(holder);
        holder.p = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup container, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(container, "container");
        int i3 = C07OY.q;
        ITabView.Scene scene = this.b;
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i4 = C1896107Oa.LIZ[scene.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3 && i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = R.layout.__res_0x7f0d3f42;
            } else {
                i2 = R.layout.__res_0x7f0d3f41;
            }
        } else {
            i2 = R.layout.__res_0x7f0d3f40;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), i2, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C07OY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    public final void LLLLIL(IVSCameraInfo iVSCameraInfo, boolean z) {
        String str;
        C07P7 c07p7LIZJ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLJJJIL;
        if (iVSCameraInfo instanceof VSCameraInfo) {
            VSCameraInfo vSCameraInfo = (VSCameraInfo) iVSCameraInfo;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("vs_machine_id", String.valueOf(vSCameraInfo.cameraId));
            pairArr[1] = TuplesKt.to("vs_machine_type", C07OR.LIZ(vSCameraInfo, this.a));
            String str2 = vSCameraInfo.title;
            if (str2 == null) {
                str2 = "";
            }
            pairArr[2] = TuplesKt.to("vs_machine_title", str2);
            pairArr[3] = TuplesKt.to("is_inroom", ProfileManager.VERSION);
            if (z) {
                str = "living";
            } else {
                str = "hold";
            }
            pairArr[4] = TuplesKt.to("vs_machine_status", str);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            CameraMatchInfo cameraMatchInfo = vSCameraInfo.cameraMatchInfo;
            if (cameraMatchInfo != null) {
                mapMutableMapOf.put("vs_content_id", String.valueOf(cameraMatchInfo.getContentId()));
            }
            C07JV c07jv = this.h;
            if (c07jv != null && (interfaceC1162204ZtLJJJIL = c07jv.LJJJIL()) != null) {
                mapMutableMapOf.put("platform", interfaceC1162204ZtLJJJIL.getValue());
            }
            if (vSCameraInfo.isPaidCamera() && (c07p7LIZJ = C07NN.LIZLLL(this.a).LIZJ()) != null) {
                c07p7LIZJ.LJIILL(vSCameraInfo, mapMutableMapOf);
            }
            InterfaceC1702406ep<C06ZD> interfaceC1702406epLJIIJJI = AnonymousClass0701.LJIIJJI().LJIIJJI(this.a);
            if (interfaceC1702406epLJIIJJI != null) {
                interfaceC1702406epLJIIJJI.LIZ(new ALambdaS887S0100000_3(mapMutableMapOf, (Map<String, String>) 884));
            }
        }
    }

    @Override // X.C07OS
    public final void LLIZ(VSCameraInfo vsCameraInfo, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(vsCameraInfo, "vsCameraInfo");
        int i2 = this.g;
        if (i == i2) {
            z = true;
        } else {
            z = false;
        }
        if (i == i2) {
            LLLLIL(vsCameraInfo, z);
            return;
        }
        if (System.currentTimeMillis() - this.i < 500) {
            return;
        }
        DataCenter dataCenter = this.a;
        if (dataCenter != null && ((Boolean) dataCenter.get("data_broadcast_pause_state_new", (String) Boolean.FALSE)).booleanValue()) {
            ToastUtil.centerToast("主播暂时离开，暂时无法切换");
            return;
        }
        if (C07NN.LIZLLL(this.a).ch() && !C07NN.LIZLLL(this.a).Hg(PaidSceneEnum.PAID_ROOM) && ((VSCameraInfo) ((ArrayList) this.d).get(i)).banSwitch) {
            ToastUtil.centerToast("请先购买门票");
            return;
        }
        this.i = System.currentTimeMillis();
        if (C1786106sK.LIZ(vsCameraInfo) == 2 && !DataCenterExtensionsKt.LIZLLL(this.a, true) && this.b == ITabView.Scene.SCENE_LANDSCAPE) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("MatchRoomMultiCameraDialog");
            if (AnonymousClass0762.LIZ(C1883907Ji.LJ(this.a))) {
                InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
                if (interfaceC1129404NdLIZ != null) {
                    interfaceC1129404NdLIZ.LLLLILI(Long.valueOf(vsCameraInfo.cameraId), null, false, null, null);
                }
            } else {
                RxBus rxBusLIZJ = RxBus.LIZJ();
                VSJumpCameraEvent vSJumpCameraEvent = new VSJumpCameraEvent();
                vSJumpCameraEvent.setCameraId(vsCameraInfo.cameraId);
                vSJumpCameraEvent.setStreamUrl((IBaseStreamUrl) ModelUtilsKt.LIZ(IBaseStreamUrl.class, vsCameraInfo.streamUrl));
                vSJumpCameraEvent.setStyle(C1786106sK.LIZ(vsCameraInfo));
                rxBusLIZJ.LIZ(vSJumpCameraEvent);
            }
            LLLLIL(vsCameraInfo, z);
            return;
        }
        notifyItemChanged(this.g, "UNSELECTED");
        notifyItemChanged(i, "SELECTED");
        if (AnonymousClass0762.LIZ(C1883907Ji.LJ(this.a))) {
            InterfaceC1129404Nd interfaceC1129404NdLIZ2 = C1756906nc.LIZ();
            if (interfaceC1129404NdLIZ2 != null) {
                interfaceC1129404NdLIZ2.LLLLILI(Long.valueOf(vsCameraInfo.cameraId), null, false, null, null);
            }
        } else {
            RxBus rxBusLIZJ2 = RxBus.LIZJ();
            VSJumpCameraEvent vSJumpCameraEvent2 = new VSJumpCameraEvent();
            vSJumpCameraEvent2.setCameraId(vsCameraInfo.cameraId);
            vSJumpCameraEvent2.setStreamUrl((IBaseStreamUrl) ModelUtilsKt.LIZ(IBaseStreamUrl.class, vsCameraInfo.streamUrl));
            vSJumpCameraEvent2.setStyle(C1786106sK.LIZ(vsCameraInfo));
            rxBusLIZJ2.LIZ(vSJumpCameraEvent2);
        }
        this.g = i;
        this.f = vsCameraInfo.cameraId;
        LLLLIL(vsCameraInfo, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b7  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLJI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(X.C07OY r17, int r18) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraAdapter.onBindViewHolder(X.07OY, int):void");
    }

    public MultiCameraAdapter(DataCenter dataCenter, ITabView.Scene scene, Function0<Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.a = dataCenter;
        this.b = scene;
        this.c = dismissAction;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.h = AnonymousClass0701.LJIJI(dataCenter, null);
    }

    public final void LLLLLIL(Function1 function1, int i, long j) {
        int i2;
        if (j != this.f && i != (i2 = this.g)) {
            notifyItemChanged(i2, "UNSELECTED");
            this.f = j;
            this.g = i;
            notifyItemChanged(i, "SELECTED");
            function1.invoke(Integer.valueOf(this.g));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C07OY holder = (C07OY) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if (Intrinsics.areEqual(obj, "SELECTED")) {
            int i2 = C07OY.q;
            holder.h2(true);
        } else {
            if (!Intrinsics.areEqual(obj, "UNSELECTED")) {
                return;
            }
            int i3 = C07OY.q;
            holder.i2(true);
        }
    }
}
