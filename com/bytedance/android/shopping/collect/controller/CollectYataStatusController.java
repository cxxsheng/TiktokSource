package com.bytedance.android.shopping.collect.controller;

import X.C0DU9;
import X.C321390Cc2;
import X.C357840Dtj;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.collect.container.CollectYataFragment;
import com.bytedance.android.shopping.collect.custom_view.CollectGoodsLinkedScrollView;
import com.bytedance.android.shopping.collect.custom_view.LoadMoreFooterView;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectYataStatusController {
    public final CollectYataFragment LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusType[] $VALUES;
        public static final StatusType BOTTOM_DOUBLE_BALL_LOADING;
        public static final StatusType CENTER_DOUBLE_BALL_LOADING;
        public static final StatusType SKELETON;

        public static EnumEntries<StatusType> getEntries() {
            return $ENTRIES;
        }

        public static StatusType[] values() {
            return (StatusType[]) $VALUES.clone();
        }

        static {
            StatusType statusType = new StatusType("SKELETON", 0);
            SKELETON = statusType;
            StatusType statusType2 = new StatusType("CENTER_DOUBLE_BALL_LOADING", 1);
            CENTER_DOUBLE_BALL_LOADING = statusType2;
            StatusType statusType3 = new StatusType("BOTTOM_DOUBLE_BALL_LOADING", 2);
            BOTTOM_DOUBLE_BALL_LOADING = statusType3;
            StatusType[] statusTypeArr = {statusType, statusType2, statusType3};
            $VALUES = statusTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusTypeArr);
        }

        public static StatusType valueOf(String str) {
            return (StatusType) Enum.valueOf(StatusType.class, str);
        }

        public StatusType(String str, int i) {
        }
    }

    public CollectYataStatusController(CollectYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = "CollectYataStatusController";
        this.LIZJ = ECAppInfoService.INSTANCE.isNightMode();
        CollectParams collectParams = fragment.n;
        boolean z = false;
        if (collectParams != null && collectParams.isFromPersonal()) {
            z = true;
        }
        this.LIZLLL = z;
    }

    public final void LIZ(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (this.LIZLLL) {
            if (!this.LIZJ) {
                View view = this.LIZ.getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ft_)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackgroundResource(R.drawable.__res_0x7f0818dd);
                }
            } else {
                View view2 = this.LIZ.getView();
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ft_)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f0818dc);
                }
            }
            View view3 = this.LIZ.getView();
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ft_)) != null) {
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, z);
                return;
            }
            return;
        }
        View view4 = this.LIZ.getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ft__res_0x7f0a29df)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f0818dd);
        }
        View view5 = this.LIZ.getView();
        if (view5 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ft__res_0x7f0a29df)) == null) {
            return;
        }
        C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
    }

    public final void LIZJ(String tag) {
        LoadMoreFooterView loadMoreFooterView;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Lazy lazy = CollectCommonLog.LIZ;
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNone tag:");
        sb.append(tag);
        CollectCommonLog.LIZJ(str, StringBuilderCache.release(sb));
        View view = this.LIZ.getView();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5w);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            LIZ(false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d53);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d51).setVisibility(8);
        }
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV = this.LIZ.uV();
        if (collectGoodsLinkedScrollViewUV != null && (loadMoreFooterView = collectGoodsLinkedScrollViewUV.getLoadMoreFooterView()) != null) {
            ViewGroup.LayoutParams layoutParams = loadMoreFooterView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            C0DU9.LJII(loadMoreFooterView, false);
        }
    }

    public final void LIZLLL(StatusType type) {
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV;
        LoadMoreFooterView loadMoreFooterView;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(type, "type");
        View view = this.LIZ.getView();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5w);
            boolean z3 = false;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (type != StatusType.SKELETON) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z2);
            }
            if (type == StatusType.SKELETON) {
                z = true;
            } else {
                z = false;
            }
            LIZ(z);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d51);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                if (type == StatusType.CENTER_DOUBLE_BALL_LOADING) {
                    z3 = true;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d53);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
        }
        if (type == StatusType.BOTTOM_DOUBLE_BALL_LOADING && (collectGoodsLinkedScrollViewUV = this.LIZ.uV()) != null && (loadMoreFooterView = collectGoodsLinkedScrollViewUV.getLoadMoreFooterView()) != null) {
            ViewGroup.LayoutParams layoutParams = loadMoreFooterView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C357840Dtj.LIZIZ(70);
            }
            C0DU9.LJII(loadMoreFooterView, true);
        }
    }

    public final void LIZIZ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LoadMoreFooterView loadMoreFooterView;
        Lazy lazy = CollectCommonLog.LIZ;
        CollectCommonLog.LIZJ(this.LIZIZ, "showError");
        View view = this.LIZ.getView();
        if (view != null) {
            if (i != 0 && ECExperiments.LJJI().contains(Double.valueOf(i))) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab721);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab722);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab721);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab722);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5w);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(4);
            }
            LIZ(false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d53);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(0);
            }
        }
        CollectGoodsLinkedScrollView collectGoodsLinkedScrollViewUV = this.LIZ.uV();
        if (collectGoodsLinkedScrollViewUV != null && (loadMoreFooterView = collectGoodsLinkedScrollViewUV.getLoadMoreFooterView()) != null) {
            ViewGroup.LayoutParams layoutParams = loadMoreFooterView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            C0DU9.LJII(loadMoreFooterView, false);
        }
        View view2 = this.LIZ.getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._17__res_0x7f0ab721)) != null) {
            C321390Cc2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, null, new ALambdaS891S0100000_7(this, 294));
        }
    }
}
