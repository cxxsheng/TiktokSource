package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder;

import X.C0MWH;
import X.C1435605ct;
import X.C1437305dA;
import X.C1748690vUu;
import X.C1865790yXm;
import X.C553640Lgl;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.RecyclerPagerIndicator;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.exview.ImImageView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class OperationBannerViewHolder extends C1435605ct {
    public static final /* synthetic */ int l = 0;
    public FansGroupBannerRecyclerView d;
    public RecyclerPagerIndicator e;
    public RemoteImageView f;
    public DmtTextView g;
    public DmtTextView h;
    public ImImageView i;
    public View j;
    public final Lazy k;

    @Override // X.C1435605ct
    public final void onAttachedToWindow() {
        IMLog iMLog = IMLog.LIZ;
        FansGroupBannerRecyclerView fansGroupBannerRecyclerView = this.d;
        if (fansGroupBannerRecyclerView != null) {
            fansGroupBannerRecyclerView.setAutoPlay(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationBannerViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(view, 302));
    }

    @Override // X.C1435605ct
    public final void i2(SelfFansGroup selfFansGroup, int i) {
        List<FansGroupOperationBannerInfo> listLIZ;
        int iLIZ;
        String strLJ;
        FansGroupBannerRecyclerView fansGroupBannerRecyclerView;
        C1437305dA c1437305dA;
        C1437305dA c1437305dA2;
        C1437305dA c1437305dA3;
        boolean z;
        int statusBarHeight;
        int size;
        FansGroupOperationBannerConf fansGroupOperationBannerConf;
        List<FansGroupOperationBannerInfo> listLIZ2;
        FansGroupOperationBannerConf fansGroupOperationBannerConf2;
        FansGroupOperationBannerConf fansGroupOperationBannerConf3;
        this.a = selfFansGroup;
        this.b = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oq2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2767));
        }
        this.f = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oq1);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oq5);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oq4);
        this.i = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0o4_res_0x7f0aadc4);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oq2);
        this.e = (RecyclerPagerIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bn8);
        String strLJII = null;
        if (selfFansGroup != null && (fansGroupOperationBannerConf3 = selfFansGroup.LJIILIIL) != null) {
            listLIZ = fansGroupOperationBannerConf3.LIZ();
        } else {
            listLIZ = null;
        }
        if (C1748690vUu.LIZIZ(listLIZ)) {
            if (this.d == null) {
                FansGroupBannerRecyclerView fansGroupBannerRecyclerView2 = (FansGroupBannerRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h_d_res_0x7f0a3971);
                this.d = fansGroupBannerRecyclerView2;
                if (fansGroupBannerRecyclerView2 != null) {
                    if (selfFansGroup != null) {
                        fansGroupOperationBannerConf2 = selfFansGroup.LJIILIIL;
                    } else {
                        fansGroupOperationBannerConf2 = null;
                    }
                    Intrinsics.checkNotNull(fansGroupOperationBannerConf2);
                    fansGroupBannerRecyclerView2.LJIJJLI(fansGroupOperationBannerConf2, "my_fans_group_list");
                }
                RecyclerPagerIndicator recyclerPagerIndicator = this.e;
                if (recyclerPagerIndicator != null) {
                    if (selfFansGroup != null && (fansGroupOperationBannerConf = selfFansGroup.LJIILIIL) != null && (listLIZ2 = fansGroupOperationBannerConf.LIZ()) != null) {
                        size = listLIZ2.size();
                    } else {
                        size = 0;
                    }
                    FansGroupBannerRecyclerView fansGroupBannerRecyclerView3 = this.d;
                    Intrinsics.checkNotNull(fansGroupBannerRecyclerView3);
                    recyclerPagerIndicator.LIZ(size, fansGroupBannerRecyclerView3);
                }
            }
        } else {
            FansGroupBannerRecyclerView fansGroupBannerRecyclerView4 = (FansGroupBannerRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h_d_res_0x7f0a3971);
            this.d = fansGroupBannerRecyclerView4;
            if (fansGroupBannerRecyclerView4 != null) {
                fansGroupBannerRecyclerView4.setVisibility(8);
            }
            RecyclerPagerIndicator recyclerPagerIndicator2 = this.e;
            if (recyclerPagerIndicator2 != null) {
                recyclerPagerIndicator2.setVisibility(8);
            }
        }
        DmtTextView dmtTextView = this.g;
        if (dmtTextView != null) {
            SelfFansGroupViewModel selfFansGroupViewModel = (SelfFansGroupViewModel) this.k.getValue();
            if (selfFansGroupViewModel != null && selfFansGroupViewModel.L) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                statusBarHeight = (int) this.itemView.getContext().getResources().getDimension(R.dimen.__res_0x7f0706e6);
            } else {
                statusBarHeight = StatusBarUtil.getStatusBarHeight() + ((int) this.itemView.getContext().getResources().getDimension(R.dimen.__res_0x7f0706e6));
            }
            LayoutParamsExtKt.LJ(statusBarHeight, dmtTextView);
        }
        if (selfFansGroup != null && (c1437305dA3 = selfFansGroup.LJIIL) != null) {
            if (TextUtils.isEmpty(c1437305dA3.LJ())) {
                DmtTextView dmtTextView2 = this.g;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                }
                iLIZ = 28;
            } else {
                DmtTextView dmtTextView3 = this.g;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(c1437305dA3.LJ());
                }
                DmtTextView dmtTextView4 = this.g;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(0);
                }
                iLIZ = 0;
            }
            if (TextUtils.isEmpty(c1437305dA3.LJII())) {
                DmtTextView dmtTextView5 = this.h;
                if (dmtTextView5 != null) {
                    dmtTextView5.setVisibility(8);
                }
                iLIZ += 20;
            } else {
                DmtTextView dmtTextView6 = this.h;
                if (dmtTextView6 != null) {
                    dmtTextView6.setText(c1437305dA3.LJII());
                }
                DmtTextView dmtTextView7 = this.h;
                if (dmtTextView7 != null) {
                    dmtTextView7.setVisibility(0);
                }
            }
            if (C1865790yXm.LJIILJJIL()) {
                C0MWH.LIZ(this.f, c1437305dA3.LJFF(), "OperationBannerViewHolder0");
            } else {
                C0MWH.LIZ(this.f, c1437305dA3.LJI(), "OperationBannerViewHolder1");
            }
        } else {
            iLIZ = 0;
        }
        RemoteImageView remoteImageView = this.f;
        if (remoteImageView != null) {
            AhaUtil.Companion.getClass();
            Context context = remoteImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IMViewExtKt.LJIIIZ(remoteImageView, C553640Lgl.LIZIZ(context));
            SelfFansGroupViewModel selfFansGroupViewModel2 = (SelfFansGroupViewModel) this.k.getValue();
            if (selfFansGroupViewModel2 != null && selfFansGroupViewModel2.L) {
                iLIZ += StatusBarUtil.LIZ(0);
            }
            IMViewExtKt.LIZIZ(remoteImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180 - iLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (selfFansGroup != null && (c1437305dA2 = selfFansGroup.LJIIL) != null) {
            strLJ = c1437305dA2.LJ();
        } else {
            strLJ = null;
        }
        if (TextUtils.isEmpty(strLJ)) {
            if (selfFansGroup != null && (c1437305dA = selfFansGroup.LJIIL) != null) {
                strLJII = c1437305dA.LJII();
            }
            if (TextUtils.isEmpty(strLJII)) {
                ImImageView imImageView = this.i;
                if (imImageView != null) {
                    imImageView.setVisibility(8);
                }
                View view = this.j;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }
        if (iLIZ != 0 && (fansGroupBannerRecyclerView = this.d) != null) {
            LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 162 - iLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), fansGroupBannerRecyclerView);
        }
    }
}
