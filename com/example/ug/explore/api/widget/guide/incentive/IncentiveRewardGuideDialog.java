package com.example.ug.explore.api.widget.guide.incentive;

import X.C1116430f38;
import X.C1116450f3A;
import X.C1116530f3I;
import X.C1116570f3M;
import X.C1117040f47;
import X.C2256591DDy;
import X.InterfaceC1424405b5;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS3S0100001_4;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.example.ug.explore.api.widget.guide.AppWidgetResourceManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes19.dex */
public final class IncentiveRewardGuideDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final C1116570f3M Companion = new Object() { // from class: X.0f3M
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean autoDismissed;
    public C1116430f38 config;
    public View contentView;
    public InterfaceC1424405b5 listener;
    public C1117040f47 monitorModel;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        playAnimator();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        RadiusLayout radiusLayout;
        View view = this.contentView;
        if (view != null && (radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container)) != null) {
            radiusLayout.setRadius(0.0f);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.BGReverse, true, null, null, false, false, false, false, false, false, 4092);
    }

    public final void playAnimator() {
        boolean z;
        C1116450f3A c1116450f3A;
        Integer numLJJI;
        C1116430f38 c1116430f38;
        C1116450f3A c1116450f3A2;
        String strLJJ;
        Float floatOrNull;
        C1116450f3A c1116450f3A3;
        String strLJJ2;
        Integer intOrNull;
        C1116450f3A c1116450f3A4;
        Integer numLJJI2;
        C1116430f38 c1116430f382 = this.config;
        if (c1116430f382 != null && (c1116450f3A4 = c1116430f382.LIZIZ) != null && (numLJJI2 = c1116450f3A4.LJJI()) != null && numLJJI2.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1116430f38 c1116430f383 = this.config;
            if (c1116430f383 != null && (c1116450f3A3 = c1116430f383.LIZIZ) != null && (strLJJ2 = c1116450f3A3.LJJ()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJJ2)) != null) {
                int iIntValue = intOrNull.intValue();
                int i = iIntValue - 3000;
                if (i < 0) {
                    i = 0;
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, iIntValue);
                valueAnimatorOfInt.setDuration(1000L);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 36));
                valueAnimatorOfInt.start();
                return;
            }
            return;
        }
        C1116430f38 c1116430f384 = this.config;
        if (c1116430f384 == null || (c1116450f3A = c1116430f384.LIZIZ) == null || (numLJJI = c1116450f3A.LJJI()) == null || numLJJI.intValue() != 1 || (c1116430f38 = this.config) == null || (c1116450f3A2 = c1116430f38.LIZIZ) == null || (strLJJ = c1116450f3A2.LJJ()) == null || (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strLJJ)) == null) {
            return;
        }
        float fFloatValue = floatOrNull.floatValue();
        float f = fFloatValue - 0.3f;
        if (f < 0.0f) {
            f = 0.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, fFloatValue);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS3S0100001_4(fFloatValue, this, 0));
        valueAnimatorOfFloat.start();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C1116430f38 c1116430f38 = this.config;
        if (c1116430f38 != null) {
            i = c1116430f38.LIZJ;
        } else {
            i = R.style.__res_0x7f120c9b;
        }
        return iPadCustomViewServiceLIZIZ.LJIIJ(this, contextRequireContext, i);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1424405b5 interfaceC1424405b5;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.autoDismissed && (interfaceC1424405b5 = this.listener) != null) {
            interfaceC1424405b5.LIZJ(null);
        }
        super.onDismiss(dialog);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void toIncentive(View view) {
        C1116450f3A c1116450f3A;
        String strLJJ;
        String strLJIIIZ;
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C1116450f3A c1116450f3A2;
        Integer numLJJI;
        C1116450f3A c1116450f3A3;
        Integer numLJJI2;
        C1116450f3A c1116450f3A4;
        C1116450f3A c1116450f3A5;
        C1116450f3A c1116450f3A6;
        C1116430f38 c1116430f38 = this.config;
        if (c1116430f38 != null && (c1116450f3A = c1116430f38.LIZIZ) != null && c1116450f3A.LJJ() != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
            textView.setVisibility(0);
            C1116430f38 c1116430f382 = this.config;
            String strLJJ2 = null;
            if (c1116430f382 != null && (c1116450f3A6 = c1116430f382.LIZIZ) != null) {
                strLJJ = c1116450f3A6.LJJ();
            } else {
                strLJJ = null;
            }
            textView.setText(strLJJ);
            C1116430f38 c1116430f383 = this.config;
            if (c1116430f383 != null && (c1116450f3A5 = c1116430f383.LIZIZ) != null) {
                strLJIIIZ = c1116450f3A5.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            AppWidgetResourceManager.LIZIZ(strLJIIIZ, new ALambdaS941S0100000_4(textView, 11));
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8l);
            textView2.setVisibility(0);
            C1116430f38 c1116430f384 = this.config;
            if (c1116430f384 != null && (c1116450f3A4 = c1116430f384.LIZIZ) != null) {
                strLJJ2 = c1116450f3A4.LJJ();
            }
            textView2.setText(strLJJ2);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8o);
            C1116430f38 c1116430f385 = this.config;
            if (c1116430f385 != null && (c1116450f3A3 = c1116430f385.LIZIZ) != null && (numLJJI2 = c1116450f3A3.LJJI()) != null && numLJJI2.intValue() == 1) {
                str = "元";
            } else {
                str = "金币";
            }
            textView3.setText(str);
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
            C1116430f38 c1116430f386 = this.config;
            if (c1116430f386 != null && (c1116450f3A2 = c1116430f386.LIZIZ) != null && (numLJJI = c1116450f3A2.LJJI()) != null && numLJJI.intValue() == 1) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE1BB");
            }
            textView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strLJFF;
        String strLJI;
        String strLJIIJ;
        String strLJIILJJIL;
        String strLIZ;
        C1116450f3A c1116450f3A;
        C1116450f3A c1116450f3A2;
        C1116450f3A c1116450f3A3;
        C1116450f3A c1116450f3A4;
        C1116450f3A c1116450f3A5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.top_bg);
        C1116430f38 c1116430f38 = this.config;
        if (c1116430f38 != null && (c1116450f3A5 = c1116430f38.LIZIZ) != null) {
            strLJFF = c1116450f3A5.LJFF();
        } else {
            strLJFF = null;
        }
        simpleDraweeView.setImageURI(strLJFF);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        C1116430f38 c1116430f382 = this.config;
        if (c1116430f382 != null && (c1116450f3A4 = c1116430f382.LIZIZ) != null) {
            strLJI = c1116450f3A4.LJI();
        } else {
            strLJI = null;
        }
        textView.setText(C1116530f3I.LIZ(strLJI, "放弃"));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.onz);
        C1116430f38 c1116430f383 = this.config;
        if (c1116430f383 != null && (c1116450f3A3 = c1116430f383.LIZIZ) != null) {
            strLJIIJ = c1116450f3A3.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        textView2.setText(C1116530f3I.LIZ(strLJIIJ, "我再试试"));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        C1116430f38 c1116430f384 = this.config;
        if (c1116430f384 != null && (c1116450f3A2 = c1116430f384.LIZIZ) != null) {
            strLJIILJJIL = c1116450f3A2.LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        textView3.setText(strLJIILJJIL);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        C1116430f38 c1116430f385 = this.config;
        if (c1116430f385 != null && (c1116450f3A = c1116430f385.LIZIZ) != null) {
            strLIZ = c1116450f3A.LIZ();
        } else {
            strLIZ = null;
        }
        textView4.setText(strLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn), new ACListenerS40S0100000_2(this, 1188));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 1189));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dab), new ACListenerS40S0100000_2(this, 1190));
        InterfaceC1424405b5 interfaceC1424405b5 = this.listener;
        if (interfaceC1424405b5 != null) {
            interfaceC1424405b5.LIZ(null);
        }
        toIncentive(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d43e9, viewGroup, false);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
