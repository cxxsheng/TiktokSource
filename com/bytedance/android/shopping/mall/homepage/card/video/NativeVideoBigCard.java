package com.bytedance.android.shopping.mall.homepage.card.video;

import X.C0N30;
import X.C0N3G;
import X.C0XNL;
import X.C589030Mwk;
import X.C589700Mxp;
import X.C591040Mzz;
import X.C591700N2n;
import X.C591760N2t;
import X.C591820N2z;
import Y.ACListenerS51S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NativeVideoBigCard extends BaseViewHolder {
    public static final C589030Mwk D = new Object() { // from class: X.0Mwk
    };
    public final String A;
    public long B;
    public long C;
    public final Integer p;
    public final C591040Mzz q;
    public final FrameLayout r;
    public final SimpleDraweeView s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f7182t;
    public final ProgressBar u;
    public final ConstraintLayout v;
    public IHybridVideoBoxView w;
    public VideoCardModel x;
    public VideoCardData y;
    public String z;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        l2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        super.stopVideo();
        l2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        super.onShow();
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null) {
            itemData.I = false;
        }
    }

    public final void l2() {
        IHybridVideoBoxView iHybridVideoBoxView = this.w;
        if (iHybridVideoBoxView == null) {
            return;
        }
        iHybridVideoBoxView.LJI();
        IHybridVideoBoxView iHybridVideoBoxView2 = this.w;
        if (iHybridVideoBoxView2 != null) {
            iHybridVideoBoxView2.LIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.r, this.w);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.r);
        this.w = null;
        setPlayState(IHybridListViewHolder.ECCardPlayState.IDLE);
    }

    public final void m2(boolean z) {
        IHybridVideoBoxView iHybridVideoBoxView = this.w;
        if (iHybridVideoBoxView != null) {
            iHybridVideoBoxView.setMuted(z);
        }
        IHybridVideoBoxView iHybridVideoBoxView2 = this.w;
        if (iHybridVideoBoxView2 != null) {
            iHybridVideoBoxView2.LJFF(true);
        }
        if (z) {
            this.f7182t.setImageResource(R.drawable.__res_0x7f085aec);
        } else {
            this.f7182t.setImageResource(R.drawable.__res_0x7f085aed);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
        IHybridVideoBoxView hybridVideoBoxView;
        VideoCardData.Video video;
        this.a = IHybridListViewHolder.ECCardPlayState.PLAYING;
        IHybridLynxHostService hybridLynxHostService = C591760N2t.LIZIZ.getHybridLynxHostService();
        if (hybridLynxHostService != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hybridVideoBoxView = hybridLynxHostService.getHybridVideoBoxView(context, true);
        } else {
            hybridVideoBoxView = null;
        }
        this.w = hybridVideoBoxView;
        this.r.addView(hybridVideoBoxView);
        Gson gson = new Gson();
        VideoCardData videoCardData = this.y;
        if (videoCardData != null) {
            video = videoCardData.getVideo();
        } else {
            video = null;
        }
        String json = GsonProtectorUtils.toJson(gson, video);
        IHybridVideoBoxView iHybridVideoBoxView = this.w;
        if (iHybridVideoBoxView != null) {
            iHybridVideoBoxView.setStateChangeReporter(new NativeVideoBigCard$playVideo$1(this));
        }
        IHybridVideoBoxView iHybridVideoBoxView2 = this.w;
        if (iHybridVideoBoxView2 != null) {
            Intrinsics.checkNotNull(json);
            iHybridVideoBoxView2.setVideoData(json);
        }
        String str = this.z;
        if (str != null && this.q != null) {
            m2(C591040Mzz.LIZ(str));
        }
        IHybridVideoBoxView iHybridVideoBoxView3 = this.w;
        if (iHybridVideoBoxView3 != null) {
            iHybridVideoBoxView3.setLoop(true);
        }
        IHybridVideoBoxView iHybridVideoBoxView4 = this.w;
        if (iHybridVideoBoxView4 != null) {
            iHybridVideoBoxView4.LJII(null);
        }
        this.B = System.currentTimeMillis();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeVideoBigCard(final View itemView, Integer num, C591040Mzz c591040Mzz) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.p = num;
        this.q = c591040Mzz;
        this.A = "";
        this.B = System.currentTimeMillis();
        this.C = System.currentTimeMillis();
        ToolsKt.LJJII(9.0f, itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qge);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.r = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.s = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f7182t = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.u = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.v = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoBigCard$cardClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, NativeVideoBigCard$cardClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(NativeVideoBigCard$cardClickListener$1 nativeVideoBigCard$cardClickListener$1, View view) {
                Map<String, String> mapEmptyMap;
                ECNAMallCardExtra eCNAMallCardExtraLIZJ;
                nativeVideoBigCard$cardClickListener$1.getClass();
                C591820N2z c591820N2z = C591820N2z.LIZ;
                ECHybridListItemVO itemData = nativeVideoBigCard$cardClickListener$1.a.getItemData();
                if (itemData == null || (eCNAMallCardExtraLIZJ = itemData.LIZJ()) == null || (mapEmptyMap = eCNAMallCardExtraLIZJ.getSchemaMap()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                int iLJFF = ToolsKt.LJFF(nativeVideoBigCard$cardClickListener$1.a);
                ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(nativeVideoBigCard$cardClickListener$1.a, 307);
                c591820N2z.getClass();
                String strLIZ = C591820N2z.LIZ(mapEmptyMap, false, iLJFF, aLambdaS845S0100000_14);
                IHybridVideoBoxView iHybridVideoBoxView = nativeVideoBigCard$cardClickListener$1.a.w;
                String simpleName = null;
                if (iHybridVideoBoxView != null) {
                    iHybridVideoBoxView.LIZIZ(null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("schema", strLIZ)));
                } else {
                    C0N30.LIZIZ.LIZIZ(itemView.getContext(), strLIZ, null);
                }
                NativeVideoBigCard nativeVideoBigCard = nativeVideoBigCard$cardClickListener$1.a;
                C591700N2n.LIZ(nativeVideoBigCard, null, nativeVideoBigCard.y, 5);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(nativeVideoBigCard$cardClickListener$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.vi.NativeVideoBigCard$cardClickListener$1", "com_bytedance_android_shopping_mall_homepage_card_video_NativeVideoBigCard$cardClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS51S0100000_14(this, 16));
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        VideoCardData videoCardData;
        ECHybridListStyleVO eCHybridListStyleVOLLLLLIL;
        int iLIZLLL;
        int iLIZLLL2;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        if ((obj instanceof VideoCardData) && (videoCardData = (VideoCardData) obj) != null) {
            this.y = videoCardData;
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.v, new ViewGroup.LayoutParams(-1, (UIUtils.getScreenWidth(this.itemView.getContext()) - (iLIZLLL + iLIZLLL2)) / 1));
            }
            VideoCardData videoCardData2 = this.y;
            if (videoCardData2 != null) {
                VideoCardModel videoCardModelLIZ = C0N3G.LIZ(videoCardData2);
                this.x = videoCardModelLIZ;
                String id = videoCardModelLIZ.getVideo().getId();
                this.z = id;
                if (id != null && ((this.q == null || (!C591040Mzz.LIZ.containsKey(id))) && this.q != null)) {
                    C591040Mzz.LIZIZ(id, true);
                }
                this.s.setImageURI(videoCardModelLIZ.getVideo().getCover());
                ToolsKt.LJIL(this.r, videoCardModelLIZ.getVideo().getAccessibilityLabel());
            }
        }
    }
}
