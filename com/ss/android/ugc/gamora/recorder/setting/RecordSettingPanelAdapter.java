package com.ss.android.ugc.gamora.recorder.setting;

import O.O;
import X.C1339120kqJ;
import X.C1373670lk2;
import X.C1386110m46;
import X.C1386130m48;
import X.C1G59;
import X.C694840R7f;
import X.C694880R7j;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC691100Qwz;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.AdvancedCameraSetting;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.property.ToolsLivePhotoName;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class RecordSettingPanelAdapter extends ArrayAdapter<Pair<? extends RecordSettingPanelOption, ? extends Object>> {
    public final ObjectContainer a;
    public final int b;
    public final Function1<Pair<? extends RecordSettingPanelOption, ? extends Object>, Unit> c;
    public final Lazy d;

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 3;
    }

    public final void LJFF() {
        try {
            Vibrator vibrator = (Vibrator) this.d.getValue();
            if (vibrator != null) {
                vibrator.vibrate(30L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.set.rec126", "vib", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJI(C1339120kqJ.LIZIZ, O.C("vibrate e=", th.getMessage()));
        }
    }

    public static String LIZIZ(RadioGroup radioGroup) {
        String desc;
        new StringBuilder();
        AdvancedCameraSetting advancedCameraSettingLIZ = C694840R7f.LIZ(RecordSettingPanelOption.ChangeRatio);
        if (advancedCameraSettingLIZ != null) {
            desc = advancedCameraSettingLIZ.getDesc();
        } else {
            desc = null;
        }
        String strC = O.C(desc, "已选中", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(radioGroup, radioGroup.getCheckedRadioButtonId()).getContentDescription().toString());
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public static String LIZJ(RadioGroup radioGroup) {
        String desc;
        new StringBuilder();
        AdvancedCameraSetting advancedCameraSettingLIZ = C694840R7f.LIZ(RecordSettingPanelOption.MaxRecordDuration);
        if (advancedCameraSettingLIZ != null) {
            desc = advancedCameraSettingLIZ.getDesc();
        } else {
            desc = null;
        }
        String strC = O.C(desc, "已选中", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(radioGroup, radioGroup.getCheckedRadioButtonId()).getContentDescription().toString());
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public static String LIZLLL(RadioGroup radioGroup) {
        String desc;
        new StringBuilder();
        AdvancedCameraSetting advancedCameraSettingLIZ = C694840R7f.LIZ(RecordSettingPanelOption.TakePhotoMode);
        if (advancedCameraSettingLIZ != null) {
            desc = advancedCameraSettingLIZ.getDesc();
        } else {
            desc = null;
        }
        String strC = O.C(desc, "已选中", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(radioGroup, radioGroup.getCheckedRadioButtonId()).getContentDescription().toString());
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public final void LJ(Ratio toStatus) {
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC689590QuY.class, new ALambdaS489S0200000_16(this, toStatus, 424));
        Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC687510QrC.class, new ALambdaS489S0200000_16(this, toStatus, 425));
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        Pair<? extends RecordSettingPanelOption, ? extends Object> item = getItem(i);
        if (item == null) {
            return 0;
        }
        int i2 = C694880R7j.LIZ[item.getFirst().ordinal()];
        if (i2 != 1) {
            if (i2 != 7) {
                return 0;
            }
            return 2;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        RelativeLayout.LayoutParams layoutParams3;
        RelativeLayout.LayoutParams layoutParams4;
        String desc;
        RelativeLayout.LayoutParams layoutParams5;
        RelativeLayout.LayoutParams layoutParams6;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (view == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), this.b, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final CommonItemView commonItemView = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.underline);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        commonItemView.setBackgroundResource(R.drawable.__res_0x7f0873a7);
        DmtSettingSwitch switchRight = commonItemView.getSwitchRight();
        if (switchRight != null) {
            switchRight.setTrackTintList(getContext().getResources().getColorStateList(R.color.__res_0x7f0607ee));
        }
        commonItemView.getTvwLeft().setTextColor(ViewCompat.MEASURED_STATE_MASK);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? item = getItem(i);
        if (item == 0) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        objectRef.element = item;
        if (i + 1 == getCount()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        String desc2 = null;
        switch (C694880R7j.LIZ[((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst()).ordinal()]) {
            case 1:
                AdvancedCameraSetting advancedCameraSettingLIZ = C694840R7f.LIZ((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst());
                if (advancedCameraSettingLIZ != null) {
                    desc2 = advancedCameraSettingLIZ.getDesc();
                }
                commonItemView.setLeftText(desc2);
                commonItemView.setLeftIcon(R.drawable.__res_0x7f082a68);
                DmtSettingSwitch switchRight2 = commonItemView.getSwitchRight();
                if (switchRight2 != null) {
                    switchRight2.setVisibility(8);
                }
                ViewGroup.LayoutParams layoutParams7 = commonItemView.getVgLeftContainer().getLayoutParams();
                if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams7) != null) {
                    layoutParams2.addRule(15, -1);
                }
                ViewGroup.LayoutParams layoutParams8 = commonItemView.getVgRightContainer().getLayoutParams();
                if ((layoutParams8 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams8) != null) {
                    layoutParams.addRule(15, -1);
                }
                commonItemView.setPadding(commonItemView.getPaddingLeft(), 0, commonItemView.getPaddingRight(), 0);
                if (view == null) {
                    commonItemView.getVgRightContainer().addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d20ae, parent, false));
                }
                final RadioGroup radioGroup = (RadioGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vo__res_0x7f0a8e32);
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpk);
                C1373670lk2.LIZLLL(commonItemView, new ALambdaS575S0200000_50(this, radioGroup, 81));
                Object second = ((Pair) objectRef.element).getSecond();
                if (Intrinsics.areEqual(second, Ratio.RATIO_9_TO_16.toString())) {
                    radioGroup.check(R.id.vpm);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setTranslationX(-UIUtils.dip2Px(radioGroup.getContext(), 24.0f));
                    }
                } else if (Intrinsics.areEqual(second, Ratio.RATIO_3_TO_4.toString())) {
                    radioGroup.check(R.id.vpl);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setTranslationX(UIUtils.dip2Px(radioGroup.getContext(), 24.0f));
                    }
                }
                Intrinsics.checkNotNull(radioGroup);
                commonItemView.setContentDescription(LIZIZ(radioGroup));
                ViewCompat.setAccessibilityDelegate(radioGroup, new AccessibilityDelegateCompat() { // from class: X.1FTL
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        if (i2 == 16) {
                            CommonItemView commonItemView2 = commonItemView;
                            this.getClass();
                            C1473905j4.LIZ(commonItemView2, RecordSettingPanelAdapter.LIZIZ((RadioGroup) host));
                            return true;
                        }
                        return false;
                    }
                });
                radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.1FTJ
                    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.Pair] */
                    /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.Pair] */
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup2, int i2) {
                        if (!RecordLivePhotoOptimize.LIZ()) {
                            Object objLJII = this.LIZ.a.LJII(null, InterfaceC419010GOi.class);
                            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                            InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688730QtA.class);
                            if (interfaceC691210QxA != null) {
                                Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef2 = objectRef;
                                RadioGroup radioGroup3 = radioGroup;
                                RadioGroup radioGroup4 = radioGroup;
                                if (interfaceC691210QxA.sF()) {
                                    if (i2 == R.id.vpl) {
                                        if (Intrinsics.areEqual(objectRef2.element.getSecond(), Ratio.RATIO_9_TO_16.toString())) {
                                            CreativeStyleToastFactory.LIZJ(radioGroup3.getContext(), radioGroup3.getContext().getString(R.string.__res_0x7f1152c1, ToolsLivePhotoName.LIZ()));
                                            radioGroup4.check(R.id.vpm);
                                            return;
                                        }
                                        return;
                                    }
                                    if (i2 != R.id.vpm || !Intrinsics.areEqual(objectRef2.element.getSecond(), Ratio.RATIO_3_TO_4.toString())) {
                                        return;
                                    }
                                    CreativeStyleToastFactory.LIZJ(radioGroup3.getContext(), radioGroup3.getContext().getString(R.string.__res_0x7f1152c1, ToolsLivePhotoName.LIZ()));
                                    radioGroup4.check(R.id.vpl);
                                    return;
                                }
                            }
                        }
                        CommonItemView commonItemView2 = commonItemView;
                        RecordSettingPanelAdapter recordSettingPanelAdapter = this.LIZ;
                        RadioGroup radioGroup5 = radioGroup;
                        Intrinsics.checkNotNull(radioGroup5);
                        recordSettingPanelAdapter.getClass();
                        commonItemView2.setContentDescription(RecordSettingPanelAdapter.LIZIZ(radioGroup5));
                        Object objLJII2 = this.LIZ.a.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) ((InterfaceC419010GOi) objLJII2).B41(RecordRatioApiComponent.class);
                        if (recordRatioApiComponent != null && recordRatioApiComponent.mg0()) {
                            return;
                        }
                        if (i2 == R.id.vpm) {
                            Object second2 = objectRef.element.getSecond();
                            Ratio ratio = Ratio.RATIO_9_TO_16;
                            if (Intrinsics.areEqual(second2, ratio.toString())) {
                                return;
                            }
                            View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", view2.getTranslationX(), -UIUtils.dip2Px(radioGroup.getContext(), 24.0f));
                            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                            objectAnimatorOfFloat.setDuration(100L);
                            objectAnimatorOfFloat.start();
                            Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef3 = objectRef;
                            objectRef3.element = new Pair(objectRef3.element.getFirst(), ratio.toString());
                            this.LIZ.c.invoke(objectRef.element);
                            this.LIZ.LJFF();
                            this.LIZ.LJ(ratio);
                            return;
                        }
                        if (i2 == R.id.vpl) {
                            Object second3 = objectRef.element.getSecond();
                            Ratio ratio2 = Ratio.RATIO_3_TO_4;
                            if (Intrinsics.areEqual(second3, ratio2.toString())) {
                                return;
                            }
                            View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "translationX", view3.getTranslationX(), UIUtils.dip2Px(radioGroup.getContext(), 24.0f));
                            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                            objectAnimatorOfFloat2.setDuration(100L);
                            objectAnimatorOfFloat2.start();
                            Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef4 = objectRef;
                            objectRef4.element = new Pair(objectRef4.element.getFirst(), ratio2.toString());
                            this.LIZ.c.invoke(objectRef.element);
                            this.LIZ.LJFF();
                            this.LIZ.LJ(ratio2);
                        }
                    }
                });
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            case 2:
                AdvancedCameraSetting advancedCameraSettingLIZ2 = C694840R7f.LIZ((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst());
                if (advancedCameraSettingLIZ2 != null) {
                    desc2 = advancedCameraSettingLIZ2.getDesc();
                }
                commonItemView.setLeftText(desc2);
                commonItemView.setLeftIcon(R.drawable.__res_0x7f08315a);
                DmtSettingSwitch switchRight3 = commonItemView.getSwitchRight();
                if (switchRight3 != null) {
                    switchRight3.setVisibility(8);
                }
                ViewGroup.LayoutParams layoutParams9 = commonItemView.getVgLeftContainer().getLayoutParams();
                if ((layoutParams9 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams9) != null) {
                    layoutParams4.addRule(15, -1);
                }
                ViewGroup.LayoutParams layoutParams10 = commonItemView.getVgRightContainer().getLayoutParams();
                if ((layoutParams10 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams10) != null) {
                    layoutParams3.addRule(15, -1);
                }
                commonItemView.setPadding(commonItemView.getPaddingLeft(), 0, commonItemView.getPaddingRight(), 0);
                if (view == null) {
                    commonItemView.getVgRightContainer().addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d20b0, parent, false));
                }
                final RadioGroup radioGroup2 = (RadioGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpi);
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpk);
                C1373670lk2.LIZLLL(commonItemView, new ALambdaS881S0100000_50(radioGroup2, 433));
                Object second2 = ((Pair) objectRef.element).getSecond();
                if (Intrinsics.areEqual(second2, (Object) 15)) {
                    radioGroup2.check(R.id.vpf);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setTranslationX(-UIUtils.dip2Px(radioGroup2.getContext(), 48.0f));
                    }
                } else if (Intrinsics.areEqual(second2, (Object) 60)) {
                    radioGroup2.check(R.id.vph);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setTranslationX(0.0f);
                    }
                } else if (Intrinsics.areEqual(second2, (Object) 180)) {
                    radioGroup2.check(R.id.vpg);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setTranslationX(UIUtils.dip2Px(radioGroup2.getContext(), 48.0f));
                    }
                }
                Intrinsics.checkNotNull(radioGroup2);
                commonItemView.setContentDescription(LIZJ(radioGroup2));
                ViewCompat.setAccessibilityDelegate(radioGroup2, new AccessibilityDelegateCompat() { // from class: X.1FTM
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        if (i2 == 16) {
                            CommonItemView commonItemView2 = commonItemView;
                            this.getClass();
                            C1473905j4.LIZ(commonItemView2, RecordSettingPanelAdapter.LIZJ((RadioGroup) host));
                            return true;
                        }
                        return false;
                    }
                });
                radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.16bn
                    /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.Pair] */
                    /* JADX WARN: Type inference failed for: r2v3, types: [T, kotlin.Pair] */
                    /* JADX WARN: Type inference failed for: r2v4, types: [T, kotlin.Pair] */
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup3, int i2) {
                        CommonItemView commonItemView2 = commonItemView;
                        RecordSettingPanelAdapter recordSettingPanelAdapter = this;
                        RadioGroup radioGroup4 = radioGroup2;
                        Intrinsics.checkNotNull(radioGroup4);
                        recordSettingPanelAdapter.getClass();
                        commonItemView2.setContentDescription(RecordSettingPanelAdapter.LIZJ(radioGroup4));
                        if (i2 == R.id.vpf) {
                            if (Intrinsics.areEqual(objectRef.element.getSecond(), (Object) 15)) {
                                return;
                            }
                            View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", view2.getTranslationX(), -UIUtils.dip2Px(radioGroup2.getContext(), 48.0f));
                            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                            objectAnimatorOfFloat.setDuration(100L);
                            objectAnimatorOfFloat.start();
                            Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef2 = objectRef;
                            objectRef2.element = new Pair(objectRef2.element.getFirst(), 15);
                            this.c.invoke(objectRef.element);
                            return;
                        }
                        if (i2 == R.id.vph) {
                            if (Intrinsics.areEqual(objectRef.element.getSecond(), (Object) 60)) {
                                return;
                            }
                            View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "translationX", view3.getTranslationX(), 0.0f);
                            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                            objectAnimatorOfFloat2.setDuration(100L);
                            objectAnimatorOfFloat2.start();
                            Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef3 = objectRef;
                            objectRef3.element = new Pair(objectRef3.element.getFirst(), 60);
                            this.c.invoke(objectRef.element);
                            return;
                        }
                        if (i2 != R.id.vpg || Intrinsics.areEqual(objectRef.element.getSecond(), (Object) 180)) {
                            return;
                        }
                        View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view4, "translationX", view4.getTranslationX(), UIUtils.dip2Px(radioGroup2.getContext(), 48.0f));
                        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
                        objectAnimatorOfFloat3.setDuration(100L);
                        objectAnimatorOfFloat3.start();
                        Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef4 = objectRef;
                        objectRef4.element = new Pair(objectRef4.element.getFirst(), 180);
                        this.c.invoke(objectRef.element);
                    }
                });
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            case 3:
                AdvancedCameraSetting advancedCameraSettingLIZ3 = C694840R7f.LIZ((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst());
                if (advancedCameraSettingLIZ3 != null) {
                    desc2 = advancedCameraSettingLIZ3.getDesc();
                }
                commonItemView.setLeftText(desc2);
                commonItemView.setLeftIcon(R.drawable.__res_0x7f08266a);
                commonItemView.setChecked(Intrinsics.areEqual(((Pair) objectRef.element).getSecond(), Boolean.TRUE));
                C1373670lk2.LIZLLL(commonItemView, new ALambdaS316S0300000_42(commonItemView, (CommonItemView) this, (RecordSettingPanelAdapter) objectRef, (Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>>) 27));
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            case 4:
                AdvancedCameraSetting advancedCameraSettingLIZ4 = C694840R7f.LIZ((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst());
                if (advancedCameraSettingLIZ4 != null) {
                    desc2 = advancedCameraSettingLIZ4.getDesc();
                }
                commonItemView.setLeftText(desc2);
                commonItemView.setLeftIcon(R.drawable.__res_0x7f08292a);
                commonItemView.setChecked(Intrinsics.areEqual(((Pair) objectRef.element).getSecond(), Boolean.TRUE));
                C1373670lk2.LIZLLL(commonItemView, new ALambdaS316S0300000_42(commonItemView, (CommonItemView) this, (RecordSettingPanelAdapter) objectRef, (Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>>) 24));
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            case 5:
                AdvancedCameraSetting advancedCameraSettingLIZ5 = C694840R7f.LIZ((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst());
                if (advancedCameraSettingLIZ5 != null) {
                    desc2 = advancedCameraSettingLIZ5.getDesc();
                }
                commonItemView.setLeftText(desc2);
                commonItemView.setLeftIcon(R.drawable.__res_0x7f0829a0);
                commonItemView.setChecked(Intrinsics.areEqual(((Pair) objectRef.element).getSecond(), Boolean.TRUE));
                C1373670lk2.LIZLLL(commonItemView, new ALambdaS316S0300000_42(commonItemView, (CommonItemView) this, (RecordSettingPanelAdapter) objectRef, (Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>>) 25));
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            case 6:
                AdvancedCameraSetting advancedCameraSettingLIZ6 = C694840R7f.LIZ((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst());
                if (advancedCameraSettingLIZ6 != null) {
                    desc2 = advancedCameraSettingLIZ6.getDesc();
                }
                commonItemView.setLeftText(desc2);
                commonItemView.setLeftIcon(R.drawable.__res_0x7f08293e);
                commonItemView.setChecked(Intrinsics.areEqual(((Pair) objectRef.element).getSecond(), Boolean.TRUE));
                C1373670lk2.LIZLLL(commonItemView, new ALambdaS316S0300000_42(commonItemView, (CommonItemView) this, (RecordSettingPanelAdapter) objectRef, (Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>>) 26));
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            case 7:
                AdvancedCameraSetting advancedCameraSettingLIZ7 = C694840R7f.LIZ((RecordSettingPanelOption) ((Pair) objectRef.element).getFirst());
                if (advancedCameraSettingLIZ7 != null) {
                    desc = advancedCameraSettingLIZ7.getDesc();
                } else {
                    desc = null;
                }
                commonItemView.setLeftText(desc);
                commonItemView.setLeftIcon(R.drawable.__res_0x7f082a70);
                DmtSettingSwitch switchRight4 = commonItemView.getSwitchRight();
                if (switchRight4 != null) {
                    switchRight4.setVisibility(8);
                }
                ViewGroup.LayoutParams layoutParams11 = commonItemView.getVgLeftContainer().getLayoutParams();
                if ((layoutParams11 instanceof RelativeLayout.LayoutParams) && (layoutParams6 = (RelativeLayout.LayoutParams) layoutParams11) != null) {
                    layoutParams6.addRule(15, -1);
                }
                ViewGroup.LayoutParams layoutParams12 = commonItemView.getVgRightContainer().getLayoutParams();
                if ((layoutParams12 instanceof RelativeLayout.LayoutParams) && (layoutParams5 = (RelativeLayout.LayoutParams) layoutParams12) != null) {
                    layoutParams5.addRule(15, -1);
                }
                commonItemView.setPadding(commonItemView.getPaddingLeft(), 0, commonItemView.getPaddingRight(), 0);
                if (view == null) {
                    final SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
                    int iDip2Px = (int) UIUtils.dip2Px(simpleDraweeView.getContext(), 16.0f);
                    LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(iDip2Px, iDip2Px);
                    layoutParams13.gravity = 16;
                    layoutParams13.leftMargin = (int) UIUtils.dip2Px(simpleDraweeView.getContext(), 6.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams13);
                    simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f082a6f);
                    final float fDip2Px = UIUtils.dip2Px(simpleDraweeView.getContext(), 17.0f);
                    final float fDip2Px2 = UIUtils.dip2Px(simpleDraweeView.getContext(), -5.0f);
                    Context context = simpleDraweeView.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    Context context2 = simpleDraweeView.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    String string = context2.getString(R.string.__res_0x7f1187b7);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C1386130m48 c1386130m48 = new C1386130m48();
                    C1386110m46 c1386110m46 = c1386130m48.LIZ;
                    c1386110m46.LJIIL = string;
                    c1386110m46.LJJIJIIJI = true;
                    c1386110m46.LJ = true;
                    c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.ConstTextInverse));
                    c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f060b7b));
                    c1386130m48.LIZ.LIZIZ = PageSessionHandleDelay.DEFAULT;
                    final InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1673, c1386130m48);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new View.OnClickListener() { // from class: X.05Ha
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1368305Ha.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1368305Ha viewOnClickListenerC1368305Ha, View view2) {
                            String simpleName;
                            InterfaceC1386040m3z interfaceC1386040m3z = interfaceC1386040m3zLIZ;
                            SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                            float f = fDip2Px;
                            float f2 = fDip2Px2;
                            if (!interfaceC1386040m3z.isShowing()) {
                                interfaceC1386040m3z.LJII(simpleDraweeView2, 48, true, -f, (int) f, (int) f2);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1368305Ha.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.set.RecordSettingPanelAdapter$getView$icon$1$2", "com_ss_android_ugc_gamora_recorder_setting_RecordSettingPanelAdapter$getView$icon$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                    InterfaceC691100Qwz interfaceC691100Qwz = (InterfaceC691100Qwz) ((InterfaceC419010GOi) objLJII).B41(InterfaceC691100Qwz.class);
                    if (interfaceC691100Qwz != null && interfaceC691100Qwz.hW0()) {
                        interfaceC691100Qwz.bj1(false);
                        TimonTransmit.android_view_View_postDelayed(simpleDraweeView, new Runnable() { // from class: X.1AKt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                simpleDraweeView.performClick();
                            }
                        }, 300L);
                    }
                    commonItemView.getVgLeftContainer().addView(simpleDraweeView);
                    int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 10.0f);
                    ViewExtensionsKt.LIZLLL(simpleDraweeView, iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
                    commonItemView.getVgRightContainer().addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d20b1, parent, false));
                }
                final RadioGroup radioGroup3 = (RadioGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpp);
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpk);
                C1373670lk2.LIZLLL(commonItemView, new ALambdaS881S0100000_50(radioGroup3, 432));
                Object second3 = ((Pair) objectRef.element).getSecond();
                if (Intrinsics.areEqual(second3, TakePhotoMode.TAKE_PHOTO_HD.toString())) {
                    radioGroup3.check(R.id.vpn);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setTranslationX(UIUtils.dip2Px(radioGroup3.getContext(), 3.0f));
                    }
                } else if (Intrinsics.areEqual(second3, TakePhotoMode.TAKE_PHOTO_FAST.toString())) {
                    radioGroup3.check(R.id.vpo);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setTranslationX(UIUtils.dip2Px(radioGroup3.getContext(), 79.0f));
                    }
                }
                Intrinsics.checkNotNull(radioGroup3);
                commonItemView.setContentDescription(LIZLLL(radioGroup3));
                ViewCompat.setAccessibilityDelegate(radioGroup3, new AccessibilityDelegateCompat() { // from class: X.1FTK
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        if (i2 == 16) {
                            CommonItemView commonItemView2 = commonItemView;
                            this.getClass();
                            C1473905j4.LIZ(commonItemView2, RecordSettingPanelAdapter.LIZLLL((RadioGroup) host));
                            return true;
                        }
                        return false;
                    }
                });
                radioGroup3.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.16bo
                    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.Pair] */
                    /* JADX WARN: Type inference failed for: r2v5, types: [T, kotlin.Pair] */
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup4, int i2) {
                        float f;
                        CommonItemView commonItemView2 = commonItemView;
                        RecordSettingPanelAdapter recordSettingPanelAdapter = this;
                        RadioGroup radioGroup5 = radioGroup3;
                        Intrinsics.checkNotNull(radioGroup5);
                        recordSettingPanelAdapter.getClass();
                        commonItemView2.setContentDescription(RecordSettingPanelAdapter.LIZLLL(radioGroup5));
                        if (i2 == R.id.vpn) {
                            radioGroup3.check(R.id.vpn);
                            Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef2 = objectRef;
                            objectRef2.element = new Pair(objectRef2.element.getFirst(), TakePhotoMode.TAKE_PHOTO_HD.toString());
                            f = 3.0f;
                        } else {
                            if (i2 == R.id.vpo) {
                                radioGroup3.check(R.id.vpo);
                                Ref.ObjectRef<Pair<RecordSettingPanelOption, Object>> objectRef3 = objectRef;
                                objectRef3.element = new Pair(objectRef3.element.getFirst(), TakePhotoMode.TAKE_PHOTO_FAST.toString());
                            }
                            f = 79.0f;
                        }
                        Context context3 = radioGroup3.getContext();
                        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("已开启");
                        sb.append((Object) ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(radioGroup3, i2)).getText());
                        CreativeStyleToastFactory.LIZJ(context3, StringBuilderCache.release(sb));
                        View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", view2.getTranslationX(), UIUtils.dip2Px(radioGroup3.getContext(), f));
                        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                        objectAnimatorOfFloat.setDuration(100L);
                        objectAnimatorOfFloat.start();
                        this.c.invoke(objectRef.element);
                        this.LJFF();
                    }
                });
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordSettingPanelAdapter(ObjectContainer diContainer, Context context, Function1 action, List items) {
        super(context, R.layout.__res_0x7f0d20af, items);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = diContainer;
        this.b = R.layout.__res_0x7f0d20af;
        this.c = action;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(context, 550));
    }
}
