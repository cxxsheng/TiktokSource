package com.bytedance.android.shopping.mall.homepage.card.live;

import X.C0N3F;
import X.C586590Mso;
import X.C589020Mwj;
import X.C589700Mxp;
import X.C591040Mzz;
import X.C591700N2n;
import X.C591710N2o;
import X.C591760N2t;
import X.C591820N2z;
import X.InterfaceC590720MzT;
import Y.ACListenerS27S0200000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.tools.MallServiceUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NativeLiveBigCard extends C591710N2o {
    public static final C589020Mwj Q = new Object() { // from class: X.0Mwj
    };
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final FrameLayout f7176J;
    public final SimpleDraweeView K;
    public final ImageView L;
    public final ConstraintLayout M;
    public IHybridLiveBoxView N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f7177O;
    public final String P;

    @Override // X.C591710N2o
    public final String o2() {
        return t2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        super.stopVideo();
        s2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        s2();
        System.currentTimeMillis();
    }

    public final void s2() {
        IHybridLiveBoxView iHybridLiveBoxView = this.N;
        if (iHybridLiveBoxView == null) {
            return;
        }
        iHybridLiveBoxView.setMute(true);
        IHybridLiveBoxView iHybridLiveBoxView2 = this.N;
        if (iHybridLiveBoxView2 != null) {
            iHybridLiveBoxView2.destroy();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f7176J);
        this.N = null;
        System.currentTimeMillis();
        setPlayState(IHybridListViewHolder.ECCardPlayState.IDLE);
    }

    public final String t2() {
        Map<String, String> mapEmptyMap;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ;
        C591820N2z c591820N2z = C591820N2z.LIZ;
        ECHybridListItemVO itemData = getItemData();
        if (itemData == null || (eCNAMallCardExtraLIZJ = itemData.LIZJ()) == null || (mapEmptyMap = eCNAMallCardExtraLIZJ.getSchemaMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        int iLJFF = ToolsKt.LJFF(this);
        ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 292);
        c591820N2z.getClass();
        return C591820N2z.LIZ(mapEmptyMap, false, iLJFF, aLambdaS845S0100000_14);
    }

    @Override // X.C591710N2o
    public final void p2(boolean z) {
        super.p2(z);
        u2(z);
    }

    public final void u2(boolean z) {
        IHybridLiveBoxView iHybridLiveBoxView = this.N;
        if (iHybridLiveBoxView != null) {
            iHybridLiveBoxView.setMute(z);
        }
        if (z) {
            this.L.setImageResource(R.drawable.__res_0x7f085aec);
        } else {
            this.L.setImageResource(R.drawable.__res_0x7f085aed);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
        IHybridLiveBoxView hybridLiveBoxView;
        Object live;
        this.a = IHybridListViewHolder.ECCardPlayState.PLAYING;
        if (this.I) {
            MallServiceUtil.LIZ.getClass();
            InterfaceC590720MzT interfaceC590720MzTLIZ = MallServiceUtil.LIZ();
            if (interfaceC590720MzTLIZ == null || !interfaceC590720MzTLIZ.checkPluginReady()) {
                this.D = System.currentTimeMillis();
                this.E = System.currentTimeMillis();
                C591700N2n.LIZJ(this, 1, 0, null, 2, 6);
                return;
            }
        }
        if (!C591760N2t.LIZIZ.liveSdkInitFinished()) {
            return;
        }
        s2();
        IHybridLynxHostService iHybridLynxHostServiceLIZLLL = ECHybrid.INSTANCE.LIZLLL();
        if (iHybridLynxHostServiceLIZLLL != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hybridLiveBoxView = iHybridLynxHostServiceLIZLLL.getHybridLiveBoxView(context);
        } else {
            hybridLiveBoxView = null;
        }
        this.N = hybridLiveBoxView;
        Gson gson = new Gson();
        LiveCardData liveCardData = this.y;
        if (liveCardData == null || (live = liveCardData.getLive()) == null) {
            live = "";
        }
        String json = GsonProtectorUtils.toJson(gson, live);
        String str = this.z;
        if (str != null && this.u != null) {
            u2(C591040Mzz.LIZ(str));
        }
        IHybridLiveBoxView iHybridLiveBoxView = this.N;
        if (iHybridLiveBoxView != null) {
            Intrinsics.checkNotNull(json);
            iHybridLiveBoxView.setLiveData(json);
        }
        this.f7177O = true;
        this.D = System.currentTimeMillis();
        IHybridLiveBoxView iHybridLiveBoxView2 = this.N;
        if (iHybridLiveBoxView2 != null) {
            iHybridLiveBoxView2.stream(new ALambdaS951S0100000_14(this, 35));
        }
        IHybridLiveBoxView iHybridLiveBoxView3 = this.N;
        if (iHybridLiveBoxView3 != null) {
            this.f7176J.addView(iHybridLiveBoxView3, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // X.C591710N2o, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        LiveCardData liveCardData;
        LiveCardData.Live live;
        ECHybridListStyleVO eCHybridListStyleVOLLLLLIL;
        int iLIZLLL;
        int iLIZLLL2;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        String roomId = null;
        if ((obj instanceof LiveCardData) && (liveCardData = (LiveCardData) obj) != null) {
            this.y = liveCardData;
            ECHybridListAdapter adapter = getAdapter();
            if (adapter != null && (eCHybridListStyleVOLLLLLIL = adapter.LLLLLIL()) != null) {
                Double d = eCHybridListStyleVOLLLLLIL.a;
                if (d != null) {
                    iLIZLLL = C589700Mxp.LIZLLL(d);
                } else {
                    iLIZLLL = 0;
                }
                Double d2 = eCHybridListStyleVOLLLLLIL.b;
                if (d2 != null) {
                    iLIZLLL2 = C589700Mxp.LIZLLL(d2);
                } else {
                    iLIZLLL2 = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.M, new ViewGroup.LayoutParams(-1, (UIUtils.getScreenWidth(this.itemView.getContext()) - (iLIZLLL + iLIZLLL2)) / 1));
            }
            LiveCardData liveCardData2 = this.y;
            if (liveCardData2 != null) {
                this.K.setImageURI(C0N3F.LIZ(liveCardData2).getLive().getCover());
            }
            LiveCardData liveCardData3 = this.y;
            if (liveCardData3 != null && (live = liveCardData3.getLive()) != null) {
                roomId = live.getRoomId();
            }
            this.z = roomId;
            if (roomId != null) {
                if ((this.u == null || (!C591040Mzz.LIZ.containsKey(roomId))) && this.u != null) {
                    C591040Mzz.LIZIZ(roomId, false);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeLiveBigCard(View itemView, Fragment fragment, View view, boolean z, int i, Integer num, C586590Mso pageStateChangeObserver, C591040Mzz c591040Mzz) {
        super(itemView, fragment, view, i, num, pageStateChangeObserver, c591040Mzz, null, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(pageStateChangeObserver, "pageStateChangeObserver");
        this.I = z;
        this.f7177O = true;
        System.currentTimeMillis();
        System.currentTimeMillis();
        this.P = "";
        ToolsKt.LJJII(9.0f, itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f7176J = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.K = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.L = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.M = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS27S0200000_14(this, itemView, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS27S0200000_14(this, c591040Mzz, 5));
    }
}
