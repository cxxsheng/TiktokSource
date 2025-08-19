package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C1001740c49;
import X.C1001780c4D;
import X.C1001810c4G;
import X.C1016150cRO;
import X.C1016160cRP;
import X.C1016450cRs;
import X.C1BTA;
import X.C998170byO;
import X.C998180byP;
import X.InterfaceC1001910c4Q;
import X.InterfaceC1016070cRG;
import X.InterfaceC1016470cRu;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyBottomDialogFragment;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.anniex.RoundedAnnieXContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.HalfDismissAnimType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.RoundedBulletContainerView;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyBottomDialogFragment extends BottomSheetDialogFragment implements InterfaceC1016470cRu, IVideoFloatManager.AutoFloatEnable, InterfaceC1001910c4Q, SceneInterface {
    public static final Companion Companion = new Companion();
    public String closeAction;
    public C1016160cRP config;
    public final C1016160cRP defaultConfig;
    public NearbyFeedStyle feedStyle;
    public boolean hasClosed;
    public boolean isFullScreen;

    @JvmStatic
    public static final NearbyBottomDialogFragment newInstance(Context context, NearbyFeedStyle nearbyFeedStyle) {
        Companion.getClass();
        return Companion.LIZ(context, nearbyFeedStyle);
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public void finish() {
    }

    @Override // X.InterfaceC1001910c4Q
    public View getAnimView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public String getRequestPage() {
        return "NearbyBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/aweme/groupon/bizmodule/halfdialog/NearbyBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NearbyBottomDialogFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public boolean isAutoFloatEnable() {
        return true;
    }

    @Override // X.InterfaceC1001910c4Q
    public boolean needPreCapture() {
        return false;
    }

    @Override // X.InterfaceC1016470cRu
    public void onDismissed() {
    }

    @Override // X.InterfaceC1016470cRu
    public void onEnterFullScreen() {
        this.isFullScreen = true;
    }

    @Override // X.InterfaceC1001910c4Q
    public void actualClose() {
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC1001910c4Q
    public NearbyHalfType getHalfType() {
        return NearbyHalfType.COMMON_HALF;
    }

    @Override // X.InterfaceC1016470cRu
    public void onHidden() {
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC1001910c4Q
    public View getContentView() {
        return this.config.LJIILJJIL;
    }

    public static final class Companion {

        public static final class LaunchParams implements Parcelable {
            public static final Parcelable.Creator<LaunchParams> CREATOR = new Parcelable.Creator<LaunchParams>() { // from class: X.0cRh
                @Override // android.os.Parcelable.Creator
                public final NearbyBottomDialogFragment.Companion.LaunchParams[] newArray(int i) {
                    return new NearbyBottomDialogFragment.Companion.LaunchParams[i];
                }

                @Override // android.os.Parcelable.Creator
                public final NearbyBottomDialogFragment.Companion.LaunchParams createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new NearbyBottomDialogFragment.Companion.LaunchParams((NearbyFeedStyle) parcel.readParcelable(NearbyBottomDialogFragment.Companion.LaunchParams.class.getClassLoader()));
                }
            };
            public final NearbyFeedStyle a;

            public LaunchParams() {
                this(0);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int i) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeParcelable(this.a, i);
            }

            public final int hashCode() {
                return Objects.hash(this.a);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("NearbyBottomDialogFragment$Companion$LaunchParams:%s", this.a);
            }

            public /* synthetic */ LaunchParams(int i) {
                this(NearbyFeedStyle.FULL);
            }

            public LaunchParams(NearbyFeedStyle feedStyle) {
                Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
                this.a = feedStyle;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LaunchParams)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((LaunchParams) obj).a}, new Object[]{this.a});
            }
        }

        @JvmStatic
        public static NearbyBottomDialogFragment LIZ(Context context, NearbyFeedStyle feedStyle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
            NearbyBottomDialogFragment nearbyBottomDialogFragment = new NearbyBottomDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_nearby_bottom_dialog_launch_params", new LaunchParams(feedStyle));
            nearbyBottomDialogFragment.setArguments(bundle);
            return nearbyBottomDialogFragment;
        }
    }

    public NearbyBottomDialogFragment() {
        C1016160cRP c1016160cRPLIZ = C1016450cRs.LIZ(AFLambdaS381S0000000_23.get$arr$(57));
        this.defaultConfig = c1016160cRPLIZ;
        this.config = c1016160cRPLIZ;
    }

    private final void initWithArgument() {
        Companion.LaunchParams launchParams;
        Bundle arguments = getArguments();
        if (arguments == null || (launchParams = (Companion.LaunchParams) arguments.getParcelable("key_nearby_bottom_dialog_launch_params")) == null) {
            launchParams = new Companion.LaunchParams(0);
        }
        this.feedStyle = launchParams.a;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        InterfaceC1016070cRG interfaceC1016070cRG;
        InterfaceC1016070cRG interfaceC1016070cRG2 = this.config.LJIIJ;
        if (interfaceC1016070cRG2 != null) {
            interfaceC1016070cRG2.LIZ();
        }
        super.dismissAllowingStateLoss();
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP != null && (interfaceC1016070cRG = c1016160cRP.LJIIJ) != null) {
            interfaceC1016070cRG.onDismiss(this.closeAction);
        }
    }

    @Override // X.InterfaceC1001910c4Q
    public View getContainer() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0cRm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(this.a.config.LIZLLL);
                    }
                }
            }, 50L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        super.onStop();
        if ((!this.config.LJII || !this.isFullScreen) && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
    }

    @Override // X.InterfaceC1016470cRu
    public void backPress() {
        C1016150cRO c1016150cRO;
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP.LJJIFFI) {
            View view = c1016160cRP.LJIILJJIL;
            if ((view instanceof C1016150cRO) && (c1016150cRO = (C1016150cRO) view) != null) {
                final RoundedBulletContainerView roundedBulletContainerView = c1016150cRO.d;
                if (roundedBulletContainerView != null) {
                    roundedBulletContainerView.onEvent(new IEvent(roundedBulletContainerView) { // from class: X.0cRo
                        public final Object LIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "bulletOnBackPressAction";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("containerID", roundedBulletContainerView.getSessionId()));
                        }
                    });
                }
                final RoundedAnnieXContainerView roundedAnnieXContainerView = c1016150cRO.e;
                if (roundedAnnieXContainerView != null) {
                    roundedAnnieXContainerView.LJIIZILJ(new IEvent(roundedAnnieXContainerView) { // from class: X.0cRj
                        public final Object LIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "bulletOnBackPressAction";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            String lynxSessionID;
                            LynxContext lynxContext;
                            Pair[] pairArr = new Pair[1];
                            LynxView lynxView = roundedAnnieXContainerView.getLynxView();
                            if (lynxView != null && (lynxContext = lynxView.getLynxContext()) != null) {
                                lynxSessionID = lynxContext.getLynxSessionID();
                            } else {
                                lynxSessionID = null;
                            }
                            pairArr[0] = TuplesKt.to("containerID", lynxSessionID);
                            this.LIZ = MapsKt__MapsKt.hashMapOf(pairArr);
                        }
                    });
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        InterfaceC1016070cRG interfaceC1016070cRG;
        InterfaceC1016070cRG interfaceC1016070cRG2 = this.config.LJIIJ;
        if (interfaceC1016070cRG2 != null) {
            interfaceC1016070cRG2.LIZ();
        }
        super.dismiss();
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP != null && (interfaceC1016070cRG = c1016160cRP.LJIIJ) != null) {
            interfaceC1016070cRG.onDismiss(this.closeAction);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1BTA.LIZIZ.LJIIIZ(activity, "nearbyFragment");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        C1016150cRO c1016150cRO;
        LynxView lynxView;
        super.onPause();
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP.LJJI) {
            View view = c1016160cRP.LJIILJJIL;
            if ((view instanceof C1016150cRO) && (c1016150cRO = (C1016150cRO) view) != null) {
                RoundedBulletContainerView roundedBulletContainerView = c1016150cRO.d;
                if (roundedBulletContainerView != null) {
                    roundedBulletContainerView.onEnterBackground();
                }
                RoundedAnnieXContainerView roundedAnnieXContainerView = c1016150cRO.e;
                if (roundedAnnieXContainerView != null && (lynxView = roundedAnnieXContainerView.getLynxView()) != null) {
                    lynxView.onEnterBackground();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        C1016150cRO c1016150cRO;
        LynxView lynxView;
        super.onResume();
        C1016160cRP c1016160cRP = this.config;
        if (c1016160cRP.LJJI) {
            View view = c1016160cRP.LJIILJJIL;
            if ((view instanceof C1016150cRO) && (c1016150cRO = (C1016150cRO) view) != null) {
                RoundedBulletContainerView roundedBulletContainerView = c1016150cRO.d;
                if (roundedBulletContainerView != null) {
                    roundedBulletContainerView.onEnterForeground();
                }
                RoundedAnnieXContainerView roundedAnnieXContainerView = c1016150cRO.e;
                if (roundedAnnieXContainerView != null && (lynxView = roundedAnnieXContainerView.getLynxView()) != null) {
                    lynxView.onEnterForeground();
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initWithArgument();
    }

    public final void setNearbyHalfScreenConfig(C1016160cRP config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @Override // X.InterfaceC1016470cRu
    public void closeAction(String str) {
        this.closeAction = str;
        C998180byP c998180byPLIZIZ = C998170byO.LIZIZ("nearby_half_screen");
        if (str == null) {
            str = "default";
        }
        c998180byPLIZIZ.LIZ(str, "close_type", false);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1016070cRG interfaceC1016070cRG = this.config.LJIIJ;
        if (interfaceC1016070cRG != null) {
            interfaceC1016070cRG.LIZJ();
        }
    }

    @Override // X.InterfaceC1016470cRu
    public void requireClose(boolean z) {
        HalfDismissAnimType halfDismissAnimTypeLIZ;
        int i;
        if (this.hasClosed) {
            return;
        }
        this.hasClosed = true;
        if (z) {
            halfDismissAnimTypeLIZ = HalfDismissAnimType.NORMAL;
        } else {
            halfDismissAnimTypeLIZ = C1001810c4G.LIZ(this.config.LJJIII);
        }
        C1001780c4D c1001780c4D = new C1001780c4D(this, halfDismissAnimTypeLIZ, this.config.LJJIII);
        if (this.isFullScreen) {
            i = this.config.LJFF;
        } else {
            i = this.config.LJ;
        }
        c1001780c4D.LIZLLL = i;
        NearbyPageType pageType = this.config.LJIJJ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        new C1001740c49(pageType, c1001780c4D).LIZJ();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        Integer num;
        try {
            C1016160cRP c1016160cRP = this.config;
            if (!c1016160cRP.LJII && ((num = c1016160cRP.LJIJI) == null || num.intValue() != 0)) {
                i = R.style.__res_0x7f12099d;
            } else {
                i = R.style.__res_0x7f12099e;
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            NearbyHalfScreenDialog nearbyHalfScreenDialog = new NearbyHalfScreenDialog(contextRequireContext, i);
            NearbyFeedStyle nearbyFeedStyle = this.feedStyle;
            if (nearbyFeedStyle == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedStyle");
                nearbyFeedStyle = null;
            }
            nearbyHalfScreenDialog.setFeedStyle(nearbyFeedStyle);
            nearbyHalfScreenDialog.setNearbyHalfScreenConfig(this.config);
            nearbyHalfScreenDialog.setNearbyHalfScreenContext(this);
            return nearbyHalfScreenDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.nea133", "ocdi", "java/lang/Exception", ProfileManager.VERSION);
            Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
            Intrinsics.checkNotNull(dialogOnCreateDialog);
            return dialogOnCreateDialog;
        }
    }
}
