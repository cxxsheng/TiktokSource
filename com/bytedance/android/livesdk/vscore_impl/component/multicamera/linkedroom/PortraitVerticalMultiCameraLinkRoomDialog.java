package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C06RE;
import X.C07JN;
import X.C07JV;
import X.C1634230sWI;
import X.C1883507Je;
import X.C1885007Jt;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1419000mv9;
import X.InterfaceC1461790o2A;
import X.InterfaceC1702306eo;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PortraitVerticalMultiCameraLinkRoomDialog extends AdaptiveDialogFragment {
    public static final C07JN Companion = new C07JN();
    public boolean isVertical = !PadConfigUtils.LIZJ();
    public Context mContext;
    public DataCenter mDataCenter;

    @JvmStatic
    public static final void open(Context context, DataCenter dataCenter) {
        Companion.getClass();
        C07JN.LIZ(context, dataCenter);
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean isVertical() {
        return this.isVertical;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.07JO] */
    private final Widget createPanelWidget() {
        ITabView.Scene scene;
        if (PadConfigUtils.LIZJ()) {
            scene = ITabView.Scene.SCENE_PAD_LANDSCAPE;
        } else {
            scene = ITabView.Scene.SCENE_PORTRAIT_VERTICAL;
        }
        return new C1885007Jt(new C06RE() { // from class: X.07JO
            @Override // X.C06RE
            public final void dismiss() {
                this.LIZ.dismiss();
            }
        }, scene);
    }

    private final void loadWidget() {
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.mDataCenter);
        widgetManagerOf.load(R.id.s2s, createPanelWidget());
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.mDataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtHa = c07jvLJIJI.Ha()) != null) {
            interfaceC1162204ZtHa.setValue(Boolean.FALSE);
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.mDataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtHa = c07jvLJIJI.Ha()) != null) {
            interfaceC1162204ZtHa.setValue(Boolean.FALSE);
        }
        super.dismissAllowingStateLoss();
    }

    private final void logPanelShow() {
        HashMap map = new HashMap();
        map.put("tab_name", "more_machine");
        Map<String, String> mapLIZ = C1883507Je.LIZ(this.mDataCenter);
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        AnonymousClass0701.LJIIJJI().sendLog("livesdk_relevant_live_panel_show", map, C274780Aj3.class, Room.class);
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setVertical(boolean z) {
        this.isVertical = z;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLJIIJ;
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(8388693);
            window.setDimAmount(0.0f);
        }
        if (PadConfigUtils.LIZJ()) {
            i = 480;
        } else {
            i = 432;
        }
        View view = getView();
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (PadConfigUtils.LIZJ()) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(375);
            } else {
                iLJIIJ = -1;
            }
            marginLayoutParams.width = iLJIIJ;
            marginLayoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(i);
            View view2 = getView();
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            }
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.07JP
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i2) {
                return false;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Maybe<Boolean> maybeLIZIZ;
        InterfaceC1419000mv9 interfaceC1419000mv9;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(view, "view");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.mDataCenter, null);
        if (c07jvLJIJI != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa = c07jvLJIJI.Ha();
            if (interfaceC1162204ZtHa != null) {
                interfaceC1162204ZtHa.setValue(Boolean.TRUE);
            }
            InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII = c07jvLJIJI.LJII();
            if (interfaceC1162704ZyLJII != null && (observableOnValueChanged = interfaceC1162704ZyLJII.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LIZLLL(this))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(c07jvLJIJI, this, BuildConfig.VERSION_CODE), 567));
            }
            InterfaceC1702306eo<Boolean> interfaceC1702306eoL6 = c07jvLJIJI.l6();
            if (interfaceC1702306eoL6 != null && (maybeLIZIZ = interfaceC1702306eoL6.LIZIZ()) != null && (interfaceC1419000mv9 = (InterfaceC1419000mv9) maybeLIZIZ.LJFF(C1634230sWI.LIZLLL(this))) != null) {
                interfaceC1419000mv9.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 879), 567));
            }
        }
        logPanelShow();
        super.onViewCreated(view, bundle);
        Context context = this.mContext;
        if (context != null && (context instanceof FragmentActivity)) {
            loadWidget();
        } else {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e78, viewGroup, false);
    }
}
