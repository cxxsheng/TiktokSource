package com.ss.android.ugc.aweme.feed.pin_tab;

import X.C1EQ1;
import X.C1EQ8;
import X.InterfaceC21314718Ms;
import X.InterfaceC2285111EPq;
import X.InterfaceC983050ba0;
import Y.AObjectS163S0100000_25;
import Y.AObjectS165S0100000_28;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.pin_tab.PinTopTabSnackBar;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class PinTopTabSnackBar {
    public static final PinTopTabSnackBar LIZ = new PinTopTabSnackBar();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class HideReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HideReason[] $VALUES;
        public static final HideReason Auto;
        public static final HideReason Close;
        public static final HideReason Confirm;

        public static EnumEntries<HideReason> getEntries() {
            return $ENTRIES;
        }

        public static HideReason[] values() {
            return (HideReason[]) $VALUES.clone();
        }

        static {
            HideReason hideReason = new HideReason("Confirm", 0);
            Confirm = hideReason;
            HideReason hideReason2 = new HideReason("Close", 1);
            Close = hideReason2;
            HideReason hideReason3 = new HideReason("Auto", 2);
            Auto = hideReason3;
            HideReason[] hideReasonArr = {hideReason, hideReason2, hideReason3};
            $VALUES = hideReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hideReasonArr);
        }

        public static HideReason valueOf(String str) {
            return (HideReason) Enum.valueOf(HideReason.class, str);
        }

        public HideReason(String str, int i) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, com.bytedance.dux.popupNotice.DuxPopupNotice] */
    public static PopupWindow LIZ(final FragmentActivity activity, final InterfaceC983050ba0 component, final C1EQ1 params, final C1EQ8 c1eq8) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZLLL > 0 && !StringsKt__StringsKt.isBlank(params.LIZIZ) && !StringsKt__StringsKt.isBlank(params.LIZJ)) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(objectRef, 46);
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.19Db
            });
            builder.setOutsideTouchable(params.LJ);
            builder.setDuration(params.LIZLLL);
            builder.setUseButtonStyleAtEnd(true);
            builder.setCloseLastNotice(true);
            View view = new View(activity);
            view.setVisibility(8);
            builder.setLeftView(view);
            builder.setLeftTitle(params.LIZIZ);
            builder.setRightTextAttrs(new ALambdaS225S0300000_2(params, (C1EQ1) booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<DuxPopupNotice>) 6));
            builder.setRightIconAttrs(new ALambdaS886S0100000_2(objectRef, (Ref.ObjectRef<CompositeDisposable>) 220));
            builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.1BYc
                @Override // X.InterfaceC21314718Ms
                public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                    C1460505gu.LIZ(duxPopupNotice, hideReason);
                }

                @Override // X.InterfaceC21314718Ms
                public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (C855870Xb4.LIZ[reason.ordinal()] == 1) {
                        if (booleanRef.element) {
                            C1EQ8 c1eq82 = c1eq8;
                            if (c1eq82 != null) {
                                c1eq82.LIZ(PinTopTabSnackBar.HideReason.Confirm);
                            }
                            InterfaceC983050ba0 interfaceC983050ba0 = component;
                            final C1EQ8 c1eq83 = c1eq8;
                            InterfaceC2208541BPd interfaceC2208541BPd = new InterfaceC2208541BPd() { // from class: X.1BYd
                                @Override // X.InterfaceC2208541BPd
                                public final void onSuccess() {
                                    C1EQ8 c1eq84 = c1eq83;
                                    if (c1eq84 != null) {
                                        c1eq84.LIZJ();
                                    }
                                    ALog.i("PinTopTabSnackBar", "PinTop Success");
                                }

                                @Override // X.InterfaceC2208541BPd
                                public final void LJ(PinTopFailedReason reason2, String str) {
                                    Intrinsics.checkNotNullParameter(reason2, "reason");
                                    C1EQ8 c1eq84 = c1eq83;
                                    if (c1eq84 != null) {
                                        c1eq84.LIZIZ(reason2, str);
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("PinTop Fail, because of ");
                                    sb.append(reason2.name());
                                    sb.append(' ');
                                    ALog.i("PinTopTabSnackBar", StringBuilderCache.release(sb));
                                }
                            };
                            C1EQ1 c1eq1 = params;
                            interfaceC983050ba0.LIZLLL(interfaceC2208541BPd, new C1009540cGj(c1eq1.LJI, c1eq1.LJFF, c1eq1.LIZ, null, c1eq1.LJII, 16));
                            return;
                        }
                        C1EQ8 c1eq84 = c1eq8;
                        if (c1eq84 != null) {
                            c1eq84.LIZ(PinTopTabSnackBar.HideReason.Close);
                        }
                        InterfaceC983050ba0 interfaceC983050ba02 = component;
                        C1EQ1 c1eq12 = params;
                        interfaceC983050ba02.LJFF(new C1009540cGj(c1eq12.LJI, c1eq12.LJFF, c1eq12.LIZ, null, c1eq12.LJII, 16), PinTopDismissReason.CLOSE);
                        return;
                    }
                    C1EQ8 c1eq85 = c1eq8;
                    if (c1eq85 != null) {
                        c1eq85.LIZ(PinTopTabSnackBar.HideReason.Auto);
                    }
                    InterfaceC983050ba0 interfaceC983050ba03 = component;
                    C1EQ1 c1eq13 = params;
                    interfaceC983050ba03.LJFF(new C1009540cGj(c1eq13.LJI, c1eq13.LJFF, c1eq13.LIZ, null, c1eq13.LJII, 16), PinTopDismissReason.DISMISS_AUTO);
                }
            });
            builder.setCallback(new InterfaceC2285111EPq(objectRef, activity, aObjectS165S0100000_28, component, params, c1eq8) { // from class: X.1EQ3
                public final AObjectS163S0100000_25 LIZ;
                public final /* synthetic */ Activity LIZIZ;
                public final /* synthetic */ Observer<C1671020tTd> LIZJ;
                public final /* synthetic */ InterfaceC983050ba0 LIZLLL;
                public final /* synthetic */ C1EQ1 LJ;
                public final /* synthetic */ C1EQ8 LJFF;

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    C1141710fhu.LIZ((FragmentActivity) this.LIZIZ).a.setValue(Boolean.FALSE);
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.removeObserver(this.LIZ);
                    C1317300kH7.LIZ.getClass();
                    C1317300kH7.LIZIZ.removeObserver(this.LIZJ);
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.observe((LifecycleOwner) this.LIZIZ, this.LIZ, false);
                    C1317300kH7.LIZ.getClass();
                    C1317300kH7.LIZIZ.observe((LifecycleOwner) this.LIZIZ, this.LIZJ);
                    C1141710fhu.LIZ((FragmentActivity) this.LIZIZ).a.setValue(Boolean.TRUE);
                    InterfaceC983050ba0 interfaceC983050ba0 = this.LIZLLL;
                    C1EQ1 c1eq1 = this.LJ;
                    interfaceC983050ba0.LJI(new C1009540cGj(c1eq1.LJI, c1eq1.LJFF, c1eq1.LIZ, null, c1eq1.LJII, 16));
                    C1EQ8 c1eq82 = this.LJFF;
                    if (c1eq82 != null) {
                        c1eq82.onShow();
                    }
                }

                {
                    this.LIZIZ = activity;
                    this.LIZJ = aObjectS165S0100000_28;
                    this.LIZLLL = component;
                    this.LJ = params;
                    this.LJFF = c1eq8;
                    this.LIZ = new AObjectS163S0100000_25(objectRef, 6);
                }
            });
            ?? Build = builder.build();
            Build.show();
            objectRef.element = Build;
            Object objOriginImpl = Build.originImpl();
            Intrinsics.checkNotNull(objOriginImpl, "null cannot be cast to non-null type android.widget.PopupWindow");
            return (PopupWindow) objOriginImpl;
        }
        if (c1eq8 != null) {
            c1eq8.onShowFailed("invalid snackBar config");
            return null;
        }
        return null;
    }
}
