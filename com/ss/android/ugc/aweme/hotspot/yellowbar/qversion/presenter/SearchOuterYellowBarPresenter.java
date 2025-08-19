package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter;

import O.O;
import android.content.res.ColorStateList;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.widget.ImageViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarConfigs;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SearchOuterYellowBarPresenter extends CommonYellowBarPresenter {
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(378));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, CameraPositionConfigMaxFrameSize.DEFAULT));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 770));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 771));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 769));

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final SearchBottomBarConfigs.BottomBarConfig.Config LJJJJJL() {
        return (SearchBottomBarConfigs.BottomBarConfig.Config) this.w.getValue();
    }

    public final boolean LJJJJL() {
        if (LargeFontModeService.LIZ().getFontMode().getFontScale() >= 1.15f) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final Map<String, Object> LJJIJIL() {
        String dcm;
        DcmInfo dcmInfo;
        Map<String, Object> mapLJJIJIL = super.LJJIJIL();
        HashMap map = (HashMap) mapLJJIJIL;
        map.put("is_fullscreen", 0);
        map.put("btm", "a1128.b9768.c58056.d630263");
        Aweme aweme = this.i;
        if (aweme == null || (dcmInfo = aweme.getDcmInfo()) == null || (dcm = dcmInfo.getDcm()) == null) {
            dcm = "";
        }
        map.put("dcm", dcm);
        return mapLJJIJIL;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJI(ImageView imageView) {
        super.LJJJI(imageView);
        if (SearchLargeFontModelAB.LIZ() && LJJJJL() && imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            float f = 18;
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJIL(DmtTextView dmtTextView) {
        super.LJJJIL(dmtTextView);
        if (LJJJJL()) {
            if (SearchLargeFontModelAB.LIZ()) {
                if (dmtTextView != null) {
                    dmtTextView.setTextSize(1, 14.0f);
                }
            } else if (dmtTextView != null) {
                dmtTextView.setTextSize(1, 15.0f);
            }
        }
        try {
            String str = (String) this.y.getValue();
            if (str != null) {
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ye.qv.pre.SearchOuterYellowBarPresenter", "setHeadText", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ALog.e("ColorParsingError", O.C("Invalid color string: ", (String) this.y.getValue()));
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJJ(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0813e5);
            ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.__res_0x7f060187)));
        }
        if (SearchLargeFontModelAB.LIZ() && LJJJJL() && imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            float f = 18;
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJJIZL(DmtTextView dmtTextView) {
        super.LJJJJIZL(dmtTextView);
        if (LJJJJL()) {
            if (SearchLargeFontModelAB.LIZ()) {
                if (dmtTextView != null) {
                    dmtTextView.setTextSize(1, 14.0f);
                }
            } else if (dmtTextView != null) {
                dmtTextView.setTextSize(1, 15.0f);
            }
        }
        try {
            String str = (String) this.y.getValue();
            if (str != null) {
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ye.qv.pre.SearchOuterYellowBarPresenter", "setit", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ALog.e("ColorParsingError", O.C("Invalid color string: ", (String) this.y.getValue()));
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJ(ViewGroup viewGroup) {
        float f;
        DisplayMetrics displayMetrics;
        if (viewGroup != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            viewGroup.setPadding(iRoundToInt, 0, iRoundToInt, 0);
            try {
                String str = (String) this.x.getValue();
                if (str != null) {
                    viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                } else {
                    viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.__res_0x7f06001d));
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ye.qv.pre.SearchOuterYellowBarPresenter", "setContainer", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid color string: ");
                sb.append((String) this.x.getValue());
                ALog.e("ColorParsingError", StringBuilderCache.release(sb));
                viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.__res_0x7f06001d));
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (SearchLargeFontModelAB.LIZ() && LJJJJL()) {
                f = 36;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 34;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJJI(DmtTextView dmtTextView, View view) {
        super.LJJJJI(dmtTextView, view);
        if (LJJJJL()) {
            if (SearchLargeFontModelAB.LIZ()) {
                if (dmtTextView != null) {
                    dmtTextView.setTextSize(1, 14.0f);
                }
            } else if (dmtTextView != null) {
                dmtTextView.setTextSize(1, 15.0f);
            }
        }
        try {
            String str = (String) this.z.getValue();
            if (str != null) {
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
                if (view != null) {
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ye.qv.pre.SearchOuterYellowBarPresenter", "setTailTextAndDivider", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ALog.e("ColorParsingError", O.C("Invalid color string: ", (String) this.z.getValue()));
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.TextSecondary));
            }
        }
    }
}
