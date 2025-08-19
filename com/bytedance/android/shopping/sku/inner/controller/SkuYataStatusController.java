package com.bytedance.android.shopping.sku.inner.controller;

import X.C0DU9;
import X.C321390Cc2;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataStatusController {
    public final SkuYataFragment LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusType[] $VALUES;
        public static final StatusType DOUBLE_BALL;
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
            StatusType statusType2 = new StatusType("DOUBLE_BALL", 1);
            DOUBLE_BALL = statusType2;
            StatusType[] statusTypeArr = {statusType, statusType2};
            $VALUES = statusTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusTypeArr);
        }

        public static StatusType valueOf(String str) {
            return (StatusType) Enum.valueOf(StatusType.class, str);
        }

        public StatusType(String str, int i) {
        }
    }

    public SkuYataStatusController(SkuYataFragment fragment) {
        ImageView imageView;
        ImageView imageView2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        if (fragment.getViewModel().a.getActionType() == 6) {
            View view = fragment.getView();
            if (view != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yh7)) != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f08493b);
                C0DU9.LJ(imageView2, false, 0, DimensUtilKt.getDp(58), 0, 0);
            }
            View view2 = fragment.getView();
            if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yh6)) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f08493a);
            }
        }
    }

    public final void LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        View view = this.LIZ.getView();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yht);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yig);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yh4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhx);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rov);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, false);
            }
            Lazy lazy = SkuCommonLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showNone tag:");
            sb.append(tag);
            SkuCommonLog.LIZJ("SkuYataStatusController", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(StatusType type) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(type, "type");
        View view = this.LIZ.getView();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yht);
            boolean z4 = true;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (type != StatusType.SKELETON) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yig);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                if (type == StatusType.SKELETON) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                if (type == StatusType.DOUBLE_BALL) {
                    z = true;
                } else {
                    z = false;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, z);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yh4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, false);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rov);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                if (type != StatusType.SKELETON || this.LIZ.getViewModel().a.getActionType() != 6) {
                    z4 = false;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, z4);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhx);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
            }
            Lazy lazy = SkuCommonLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showLoading tag:");
            sb.append(view.getTag());
            SkuCommonLog.LIZJ("SkuYataStatusController", StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        boolean z;
        View view = this.LIZ.getView();
        if (view != null) {
            boolean z2 = false;
            if (i2 == SkuBizErrorCode.Invalid.getCode()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab721);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab722);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhm);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhx);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
                }
            } else if (i != 0 && ECExperiments.LJJI().contains(Double.valueOf(i))) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab721);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab722);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhm);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhx);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(0);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab721);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab722);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhm);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhx);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14.setVisibility(0);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yht);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15.setVisibility(4);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yig);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yh4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 != null) {
                if (this.LIZ.getViewModel().a.getActionType() != 6) {
                    z = true;
                } else {
                    z = false;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, z);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rov);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 != null) {
                if (this.LIZ.getViewModel().a.getActionType() == 6) {
                    z2 = true;
                }
                C0DU9.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, z2);
            }
            SkuCommonLog.LIZJ("SkuYataStatusController", "showError");
        }
        View view2 = this.LIZ.getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._17__res_0x7f0ab721)) != null) {
            C321390Cc2.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, null, new ALambdaS891S0100000_7(this, 466));
        }
        View view3 = this.LIZ.getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yhn)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 913));
        }
    }
}
