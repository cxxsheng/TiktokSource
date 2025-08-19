package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C118I;
import X.C118P;
import X.C118S;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.facebook.drawee.drawable.ScalingUtils;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.obd.experiment.MateObdConfigSettings;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateObdSimpleDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C118S Companion = new Object() { // from class: X.118S
    };
    public final Lazy obdScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 460));
    public final Lazy mobEnterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 459));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mate/obd/ui/MateObdSimpleDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MateObdSimpleDialogFragment";
    }

    private final int getObdScene() {
        return ((Number) this.obdScene$delegate.getValue()).intValue();
    }

    public final String getMobEnterFrom() {
        return (String) this.mobEnterFrom$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        MateObdMobUtils.LJ(FreeSpaceBox.TYPE);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1207e5);
    }

    private final void initView(View view) {
        String strLIZ;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go6);
        if (textView != null) {
            C118P c118pLIZ = MateObdConfigSettings.LIZ().LIZ();
            if (c118pLIZ == null) {
                c118pLIZ = C118I.LJII;
            }
            textView.setText(c118pLIZ.LIZLLL());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 591));
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ygc);
        if (smartImageView != null) {
            smartImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
            if (TiktokSkinHelper.isNightMode()) {
                C118P c118pLIZ2 = MateObdConfigSettings.LIZ().LIZ();
                if (c118pLIZ2 == null) {
                    c118pLIZ2 = C118I.LJII;
                }
                strLIZ = c118pLIZ2.LIZIZ();
            } else {
                C118P c118pLIZ3 = MateObdConfigSettings.LIZ().LIZ();
                if (c118pLIZ3 == null) {
                    c118pLIZ3 = C118I.LJII;
                }
                strLIZ = c118pLIZ3.LIZ();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.go8);
        if (duxTextView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView, new ALambdaS511S0200000_38(duxTextView, this, 91));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gom);
        if (textView2 != null) {
            C118P c118pLIZ4 = MateObdConfigSettings.LIZ().LIZ();
            if (c118pLIZ4 == null) {
                c118pLIZ4 = C118I.LJII;
            }
            textView2.setText(c118pLIZ4.LIZJ());
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView2, new ALambdaS922S0100000_38(this, 592));
        }
        Lazy lazy = MateObdStateUtils.LIZ;
        MateObdStateUtils.LJ(getObdScene(), getMobEnterFrom());
        MateObdMobUtils.LJ("show");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d130d, viewGroup, false);
    }
}
