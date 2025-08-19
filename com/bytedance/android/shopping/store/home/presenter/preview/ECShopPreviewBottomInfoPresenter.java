package com.bytedance.android.shopping.store.home.presenter.preview;

import X.AbstractC601570Nbs;
import X.C2330211G3c;
import X.C599890NYa;
import X.C600870Nak;
import X.C979503lW;
import X.InterfaceC601600Nbv;
import X.InterfaceC601650Nc0;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.view.ECHeaderSlideIndicator;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes7.dex */
public final class ECShopPreviewBottomInfoPresenter extends AbstractC601570Nbs<StoreV3LiveRoomVO> implements InterfaceC601600Nbv {
    public ViewGroup e;
    public View f;
    public View g;
    public TextView h;
    public ECHeaderSlideIndicator i;
    public IECLiveHybridComponent j;
    public StoreV3LiveRoomVO k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7239m;
    public final Lazy n;

    @Override // X.AbstractC601570Nbs
    public final void LLJLLL() {
        InterfaceC601650Nc0 interfaceC601650Nc0 = (InterfaceC601650Nc0) this.n.getValue();
        if (interfaceC601650Nc0 != null) {
            interfaceC601650Nc0.LJIIIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopPreviewBottomInfoPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNull(fragment);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 98));
        this.f7239m = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(709));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 421));
    }

    @Override // X.AbstractC601570Nbs
    public final void LLJLILLLLZIIL(StoreV3LiveRoomVO storeV3LiveRoomVO) {
        C979503lW<Pair<String, Boolean>> c979503lWLJI;
        String title;
        TextView textView;
        String str;
        String str2;
        String anchorId;
        String str3;
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        StoreV3LiveRoomVO storeV3LiveRoomVOLIZIZ;
        String roomId;
        StoreV3LiveRoomVO storeV3LiveRoomVOLIZIZ2;
        this.k = storeV3LiveRoomVO;
        InterfaceC601650Nc0 interfaceC601650Nc0 = (InterfaceC601650Nc0) this.n.getValue();
        if (interfaceC601650Nc0 != null && interfaceC601650Nc0.LIZLLL()) {
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gzw);
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gzx);
            this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gz1);
            this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y8y);
            this.i = (ECHeaderSlideIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gz0);
            StoreV3LiveRoomVO storeV3LiveRoomVO2 = this.k;
            if (storeV3LiveRoomVO2 != null) {
                C600870Nak liveGift = storeV3LiveRoomVO2.getLiveGift();
                IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = null;
                if (liveGift != null && (str = liveGift.LIZIZ) != null && str.length() != 0) {
                    if (storeV3LiveRoomVO2.getLiveGift() != null && this.e != null) {
                        IECLiveHybridComponent iECLiveHybridComponent = this.j;
                        if (iECLiveHybridComponent != null) {
                            iECLiveHybridComponent.release();
                        }
                        IECLiveHybridCallback iECLiveHybridCallback = (IECLiveHybridCallback) this.f7239m.getValue();
                        C600870Nak liveGift2 = storeV3LiveRoomVO2.getLiveGift();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (liveGift2 != null) {
                            str2 = liveGift2.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        linkedHashMap.put("data", str2);
                        Pair[] pairArr = new Pair[3];
                        InterfaceC601650Nc0 interfaceC601650Nc02 = (InterfaceC601650Nc0) this.n.getValue();
                        if (interfaceC601650Nc02 != null && (storeV3LiveRoomVOLIZIZ2 = interfaceC601650Nc02.LIZIZ()) != null) {
                            anchorId = storeV3LiveRoomVOLIZIZ2.getAnchorId();
                        } else {
                            anchorId = null;
                        }
                        String str4 = "";
                        if (anchorId == null) {
                            anchorId = "";
                        }
                        pairArr[0] = TuplesKt.to("anchor_id", anchorId);
                        pairArr[1] = TuplesKt.to("store_type", "shop");
                        InterfaceC601650Nc0 interfaceC601650Nc03 = (InterfaceC601650Nc0) this.n.getValue();
                        if (interfaceC601650Nc03 != null && (storeV3LiveRoomVOLIZIZ = interfaceC601650Nc03.LIZIZ()) != null && (roomId = storeV3LiveRoomVOLIZIZ.getRoomId()) != null) {
                            str4 = roomId;
                        }
                        pairArr[2] = TuplesKt.to("room_id", str4);
                        linkedHashMap.put("metaInfo", MapsKt__MapsKt.mutableMapOf(pairArr));
                        C600870Nak liveGift3 = storeV3LiveRoomVO2.getLiveGift();
                        if (liveGift3 != null && (str3 = liveGift3.LIZ) != null) {
                            Context context = getQContext().context();
                            ViewGroup viewGroup = this.e;
                            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                                lifecycle = componentActivity.getLifecycle();
                            } else {
                                lifecycle = null;
                            }
                            iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, str3, linkedHashMap, viewGroup, iECLiveHybridCallback, hybridType, lifecycle, true, false, null, null);
                        }
                        this.j = iECLiveHybridComponentCreateLiveHybridComponent;
                    }
                } else {
                    ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(getQContext().context(), true)).getView(R.layout.__res_0x7f0d0eb0, this.e, true);
                }
            }
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
            StoreV3LiveRoomVO storeV3LiveRoomVO3 = this.k;
            if (storeV3LiveRoomVO3 != null && (title = storeV3LiveRoomVO3.getTitle()) != null && (textView = this.h) != null) {
                textView.setText(title);
            }
            ECHeaderSlideIndicator eCHeaderSlideIndicator = this.i;
            if (eCHeaderSlideIndicator != null) {
                eCHeaderSlideIndicator.LIZ();
            }
            InterfaceC601650Nc0 interfaceC601650Nc04 = (InterfaceC601650Nc0) this.n.getValue();
            if (interfaceC601650Nc04 != null && (c979503lWLJI = interfaceC601650Nc04.LJI()) != null) {
                c979503lWLJI.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 151), false);
            }
        }
        C2330211G3c.LIZ((QStateViewModel) this.l.getValue(), Reflection.getOrCreateKotlinClass(C599890NYa.class), Dispatchers.getMain(), new ALambdaS898S0100000_14(this, 305));
    }

    public final void LLJZ(String str, boolean z) {
        int i;
        ECHeaderSlideIndicator eCHeaderSlideIndicator;
        ECHeaderSlideIndicator eCHeaderSlideIndicator2;
        TextView textView;
        if (str != null && (eCHeaderSlideIndicator2 = this.i) != null && (textView = eCHeaderSlideIndicator2.getTextView()) != null) {
            textView.setText(str);
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ECHeaderSlideIndicator eCHeaderSlideIndicator3 = this.i;
        if ((eCHeaderSlideIndicator3 != null && i == eCHeaderSlideIndicator3.getVisibility()) || (eCHeaderSlideIndicator = this.i) == null) {
            return;
        }
        eCHeaderSlideIndicator.setVisibility(i);
    }

    @Override // X.InterfaceC601600Nbv
    public final void LJLJI(float f, int i, int i2, boolean z, boolean z2) {
        int i3;
        View view;
        View view2 = this.g;
        if (view2 == null) {
            return;
        }
        if (f == 0.0f) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        if (i3 != view2.getVisibility() && (view = this.g) != null) {
            view.setVisibility(i3);
        }
        if (f == 0.0f || f == 1.0f) {
            LLJZ(null, true);
        }
    }
}
