package com.ss.android.ugc.gamora.recorder.setting;

import X.AbstractC2274651Dts;
import X.C08I5;
import X.C0GY5;
import X.C0R57;
import X.C0RE4;
import X.C2268861DkX;
import X.C2283808qP;
import X.C2311791FUg;
import X.C2311801FUh;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C685330Qng;
import X.C687530QrE;
import X.C692300Qyv;
import X.C694510R5y;
import X.C694830R7e;
import X.C694840R7f;
import X.C694860R7h;
import X.C701330RWe;
import X.C703150RbK;
import X.C704130Rcu;
import X.InterfaceC680210QfQ;
import X.InterfaceC685340Qnh;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC691100Qwz;
import X.InterfaceC692890Qzs;
import X.InterfaceC693610R2m;
import Y.AObjectS286S0100000_16;
import Y.AUListenerS0S0100001_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.AdvancedCameraSetting;
import com.ss.android.ugc.aweme.property.MusicChangeRecordDurationOpt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraSettings;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraSettingsTabs;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordSettingLogicComponent extends UIStateComponent<InterfaceC693610R2m, C694830R7e, Unit> implements InterfaceC693610R2m, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final Lazy c;
    public final Function0<C694830R7e> d;
    public final Function0<Unit> e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final LiveState j;
    public final LiveState k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C694830R7e> getDefaultStates() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Unit> getSceneActions() {
        return this.e;
    }

    @Override // X.InterfaceC693610R2m
    public final LiveState nd() {
        return this.k;
    }

    @Override // X.InterfaceC693610R2m
    public final LiveState ug() {
        return this.j;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.i.getValue(this, l[3]);
    }

    public final boolean s0() {
        return getShortVideoContext().LJLLLL();
    }

    public final InterfaceC690560Qw7 u0() {
        return (InterfaceC690560Qw7) this.f.getValue(this, l[0]);
    }

    public final void D0() {
        ArrayList arrayList = (ArrayList) Mr0();
        if (arrayList.isEmpty()) {
            B0(false);
        } else {
            B0(true);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                x0(true, (Pair) it.next());
            }
        }
        withState(new ALambdaS900S0100000_16(this, 1358));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordSettingLogicComponent.class, "camaraApiComponent", "getCamaraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordSettingLogicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordSettingLogicComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordSettingLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC693610R2m
    public final void x91() {
        setState(AFLambdaS371S0000000_16.get$arr$(556));
        if (!C703150RbK.LIZ(C0GY5.LIZIZ(this.a), (Scene) this.c.getValue())) {
            NavigationScene navigationSceneLIZIZ = C0GY5.LIZIZ(this.a);
            Scene scene = (Scene) this.c.getValue();
            C2268861DkX c2268861DkX = new C2268861DkX();
            c2268861DkX.LIZ = true;
            c2268861DkX.LIZJ = new C08I5() { // from class: X.08I6
                @Override // X.C08I5, X.AbstractC2275221Dun
                public final Animator LJII(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
                    if (c2275191Duk == null) {
                        return new AnimatorSet();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2275191Duk.LIZ, R.id.vo_);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTranslationY(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight());
                    objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    objectAnimatorOfFloat.setDuration(250L);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    return objectAnimatorOfFloat;
                }

                @Override // X.C08I5, X.AbstractC2275221Dun
                public final Animator LJIIIIZZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
                    if (c2275191Duk2 == null) {
                        return new AnimatorSet();
                    }
                    View view = c2275191Duk2.LIZ;
                    float measuredHeight = view.getMeasuredHeight();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100001_1(measuredHeight, view, 20));
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.setDuration(250L);
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    return valueAnimatorOfFloat;
                }
            };
            navigationSceneLIZIZ.LLLILZLLLI(scene, c2268861DkX.LIZ());
        }
        u0().gR(new C704130Rcu(false, false, false));
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) findReadyComponent(this, InterfaceC690730QwO.class);
        if (interfaceC690730QwO != null) {
            interfaceC690730QwO.Qb(false);
        }
    }

    public final void z0() {
        setState(AFLambdaS371S0000000_16.get$arr$(555));
        if (C703150RbK.LIZ(C0GY5.LIZIZ(this.a), (Scene) this.c.getValue())) {
            C0GY5.LIZIZ(this.a).remove((Scene) this.c.getValue());
        }
        u0().gR(new C704130Rcu(true, false, false));
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) findReadyComponent(this, InterfaceC690730QwO.class);
        if (interfaceC690730QwO != null) {
            interfaceC690730QwO.Qb(true);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv<Integer> c692300QyvTp;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onCreate();
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = l;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 843));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr[2]);
        if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 844));
        }
        if (this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1355));
        }
        u0().t60().observe(this, new C2283808qP(new ALambdaS900S0100000_16(this, 1357)));
        InterfaceC689590QuY interfaceC689590QuY2 = (InterfaceC689590QuY) this.g.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY2 != null && (c692300QyvTp = interfaceC689590QuY2.Tp()) != null) {
            c692300QyvTp.observe(this, new AObjectS286S0100000_16(this, 846));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC693610R2m
    public final List<Pair<RecordSettingPanelOption, Object>> Mr0() throws NumberFormatException {
        RecordRatioApiComponent recordRatioApiComponent;
        ISettingsItem settingItem;
        ISettingsItem settingItem2;
        boolean zBooleanValue;
        ISettingsItem settingItem3;
        boolean z;
        InterfaceC691100Qwz interfaceC691100Qwz;
        ISettingsItem settingItem4;
        Object value;
        boolean zBooleanValue2;
        ISettingsItem settingItem5;
        boolean z2;
        boolean zBooleanValue3;
        ISettingsItem settingItem6;
        boolean z3;
        ArrayList arrayList = new ArrayList();
        C2311801FUh c2311801FUhLIZIZ = C2311791FUg.LIZIZ();
        for (AdvancedCameraSetting advancedCameraSetting : C694840R7f.LIZIZ()) {
            String id = advancedCameraSetting.getId();
            if (id != null) {
                switch (id.hashCode()) {
                    case -2059473514:
                        if (!id.equals("camera_change_ratio") || (recordRatioApiComponent = (RecordRatioApiComponent) findReadyComponent(this, RecordRatioApiComponent.class)) == null) {
                            break;
                        } else {
                            arrayList.add(new Pair(RecordSettingPanelOption.ChangeRatio, recordRatioApiComponent.M40().toString()));
                            break;
                        }
                    case -1686767997:
                        if (id.equals("front_camera_mirror")) {
                            RecordSettingPanelOption recordSettingPanelOption = RecordSettingPanelOption.FrontCamMirror;
                            boolean zBooleanValue4 = true;
                            if (c2311801FUhLIZIZ != null && (settingItem = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordFrontCameraMirror)) != null) {
                                String str = advancedCameraSetting.getDefault();
                                if (str != null) {
                                    zBooleanValue4 = Boolean.parseBoolean(str);
                                }
                                zBooleanValue4 = ((Boolean) settingItem.getValue(Boolean.valueOf(zBooleanValue4))).booleanValue();
                            }
                            arrayList.add(new Pair(recordSettingPanelOption, Boolean.valueOf(zBooleanValue4)));
                            break;
                        } else {
                            break;
                        }
                        break;
                    case -1486465462:
                        if (id.equals("maximum_shooting_time")) {
                            RecordSettingPanelOption recordSettingPanelOption2 = RecordSettingPanelOption.MaxRecordDuration;
                            int iIntValue = 15;
                            if (c2311801FUhLIZIZ != null && (settingItem2 = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordMaxDuration)) != null) {
                                String str2 = advancedCameraSetting.getDefault();
                                if (str2 != null) {
                                    iIntValue = Integer.parseInt(str2);
                                }
                                iIntValue = ((Number) settingItem2.getValue(Integer.valueOf(iIntValue))).intValue();
                            }
                            arrayList.add(new Pair(recordSettingPanelOption2, Integer.valueOf(iIntValue)));
                            break;
                        } else {
                            break;
                        }
                        break;
                    case -738687335:
                        if (id.equals("use_volume_keys_to_shoot")) {
                            RecordSettingPanelOption recordSettingPanelOption3 = RecordSettingPanelOption.VolumeKeyRecord;
                            if (c2311801FUhLIZIZ != null && (settingItem3 = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordVolumeKeyRecord)) != null) {
                                String str3 = advancedCameraSetting.getDefault();
                                if (str3 != null) {
                                    z = Boolean.parseBoolean(str3);
                                } else {
                                    z = false;
                                }
                                zBooleanValue = ((Boolean) settingItem3.getValue(Boolean.valueOf(z))).booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            arrayList.add(new Pair(recordSettingPanelOption3, Boolean.valueOf(zBooleanValue)));
                            break;
                        } else {
                            break;
                        }
                    case 686398024:
                        if (id.equals("take_photo_mode") && !C701330RWe.LJJJJJ(getShortVideoContext()) && (interfaceC691100Qwz = (InterfaceC691100Qwz) findReadyComponent(this, InterfaceC691100Qwz.class)) != null) {
                            String string = interfaceC691100Qwz.Jd0().toString();
                            RecordSettingPanelOption recordSettingPanelOption4 = RecordSettingPanelOption.TakePhotoMode;
                            if (c2311801FUhLIZIZ != null && (settingItem4 = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordTakePhotoMode)) != null && (value = settingItem4.getValue(string)) != 0) {
                                string = value;
                            }
                            arrayList.add(new Pair(recordSettingPanelOption4, string));
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 1592887022:
                        if (id.equals("multi_lens_zoom")) {
                            RecordSettingPanelOption recordSettingPanelOption5 = RecordSettingPanelOption.MultiCamZoom;
                            if (c2311801FUhLIZIZ != null && (settingItem5 = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordMultiCameraZoom)) != null) {
                                String str4 = advancedCameraSetting.getDefault();
                                if (str4 != null) {
                                    z2 = Boolean.parseBoolean(str4);
                                } else {
                                    z2 = false;
                                }
                                zBooleanValue2 = ((Boolean) settingItem5.getValue(Boolean.valueOf(z2))).booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            arrayList.add(new Pair(recordSettingPanelOption5, Boolean.valueOf(zBooleanValue2)));
                            break;
                        } else {
                            break;
                        }
                    case 2058792992:
                        if (id.equals("camera_grid")) {
                            RecordSettingPanelOption recordSettingPanelOption6 = RecordSettingPanelOption.Net;
                            if (c2311801FUhLIZIZ != null && (settingItem6 = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordNetSetting)) != null) {
                                String str5 = advancedCameraSetting.getDefault();
                                if (str5 != null) {
                                    z3 = Boolean.parseBoolean(str5);
                                } else {
                                    z3 = false;
                                }
                                zBooleanValue3 = ((Boolean) settingItem6.getValue(Boolean.valueOf(z3))).booleanValue();
                            } else {
                                zBooleanValue3 = false;
                            }
                            arrayList.add(new Pair(recordSettingPanelOption6, Boolean.valueOf(zBooleanValue3)));
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (t0((RecordSettingPanelOption) ((Pair) next).getFirst())) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final void A0(Function1<? super C694830R7e, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(getState());
    }

    public final void B0(boolean z) {
        InterfaceC685340Qnh interfaceC685340Qnh = (InterfaceC685340Qnh) findReadyComponent(this, InterfaceC685340Qnh.class);
        if (interfaceC685340Qnh != null) {
            List<C685330Qng> items = interfaceC685340Qnh.getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (((C685330Qng) obj).a == 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C685330Qng c685330Qng = (C685330Qng) it.next();
                if (c685330Qng.s != z) {
                    c685330Qng.s = z;
                    interfaceC685340Qnh.ue(c685330Qng);
                }
            }
        }
    }

    public final boolean t0(RecordSettingPanelOption recordSettingPanelOption) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraSettings advanceSettings;
        FeatureCameraSettingsTabs tabs;
        EnableMode multiRatio;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraSettings advanceSettings2;
        FeatureCameraSettingsTabs tabs2;
        EnableMode maxDuration;
        FeatureConfig featureConfig3;
        PageCamera pageCamera3;
        FeatureCamera feature3;
        FeatureCameraSettings advanceSettings3;
        FeatureCameraSettingsTabs tabs3;
        EnableMode grid;
        FeatureConfig featureConfig4;
        PageCamera pageCamera4;
        FeatureCamera feature4;
        FeatureCameraSettings advanceSettings4;
        FeatureCameraSettingsTabs tabs4;
        EnableMode volumeRecord;
        FeatureConfig featureConfig5;
        PageCamera pageCamera5;
        FeatureCamera feature5;
        FeatureCameraSettings advanceSettings5;
        FeatureCameraSettingsTabs tabs5;
        EnableMode frontCameraMirror;
        FeatureConfig featureConfig6;
        PageCamera pageCamera6;
        FeatureCamera feature6;
        FeatureCameraSettings advanceSettings6;
        FeatureCameraSettingsTabs tabs6;
        EnableMode multiCamZoom;
        switch (C694860R7h.LIZ[recordSettingPanelOption.ordinal()]) {
            case 1:
                if (!RecordRatioUtils.LIZIZ(getShortVideoContext())) {
                    return false;
                }
                ShortVideoContext shortVideoContext = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
                int i = shortVideoContext.x2;
                if (i != 2 && i != 27 && i != 15) {
                    if (i != 0) {
                        return false;
                    }
                    if (!Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "direct_shoot") && !Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "single_song") && !Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "prop_page")) {
                        return false;
                    }
                }
                if (!RecordRatioUtils.LIZIZ(shortVideoContext) || shortVideoContext.LJLLLL() || shortVideoContext.b.k || shortVideoContext.LJJIIJ() || C701330RWe.LJJJJI(shortVideoContext) || C701330RWe.LJJIJIIJI(shortVideoContext) || shortVideoContext.LJJIZ() || s0()) {
                    return false;
                }
                ShortVideoContext shortVideoContext2 = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext2, "<this>");
                Creation creation = shortVideoContext2.U6;
                if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (advanceSettings = feature.getAdvanceSettings()) != null && (tabs = advanceSettings.getTabs()) != null && (multiRatio = tabs.getMultiRatio()) != null) {
                    if (!C0RE4.LJIIJJI(multiRatio, true)) {
                        return false;
                    }
                } else if (C0RE4.LIZ(shortVideoContext2.U6)) {
                    return false;
                }
                return true;
            case 2:
                if ((getShortVideoContext().x2 != 15 && getShortVideoContext().x2 != 0 && !C701330RWe.LJJLI(getShortVideoContext())) || s0()) {
                    return false;
                }
                ShortVideoContext shortVideoContext3 = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext3, "<this>");
                Creation creation2 = shortVideoContext3.U6;
                if (creation2 != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (advanceSettings2 = feature2.getAdvanceSettings()) != null && (tabs2 = advanceSettings2.getTabs()) != null && (maxDuration = tabs2.getMaxDuration()) != null) {
                    if (!C0RE4.LJIIJJI(maxDuration, true)) {
                        return false;
                    }
                } else if (C0RE4.LIZ(shortVideoContext3.U6)) {
                    return false;
                }
                return true;
            case 3:
                if ((getShortVideoContext().x2 != 15 && getShortVideoContext().x2 != 10 && getShortVideoContext().x2 != 14 && getShortVideoContext().x2 != 11 && getShortVideoContext().x2 != 2 && getShortVideoContext().x2 != 26 && getShortVideoContext().x2 != 0 && getShortVideoContext().x2 != 27) || s0()) {
                    return false;
                }
                ShortVideoContext shortVideoContext4 = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext4, "<this>");
                Creation creation3 = shortVideoContext4.U6;
                if (creation3 != null && (featureConfig3 = creation3.getFeatureConfig()) != null && (pageCamera3 = featureConfig3.getPageCamera()) != null && (feature3 = pageCamera3.getFeature()) != null && (advanceSettings3 = feature3.getAdvanceSettings()) != null && (tabs3 = advanceSettings3.getTabs()) != null && (grid = tabs3.getGrid()) != null) {
                    if (!C0RE4.LJIIJJI(grid, true)) {
                        return false;
                    }
                } else if (C0RE4.LIZ(shortVideoContext4.U6)) {
                    return false;
                }
                return true;
            case 4:
                if ((getShortVideoContext().x2 != 15 && getShortVideoContext().x2 != 10 && getShortVideoContext().x2 != 14 && getShortVideoContext().x2 != 11 && getShortVideoContext().x2 != 2 && getShortVideoContext().x2 != 26 && getShortVideoContext().x2 != 0 && getShortVideoContext().x2 != 27) || s0()) {
                    return false;
                }
                ShortVideoContext shortVideoContext5 = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext5, "<this>");
                Creation creation4 = shortVideoContext5.U6;
                if (creation4 != null && (featureConfig4 = creation4.getFeatureConfig()) != null && (pageCamera4 = featureConfig4.getPageCamera()) != null && (feature4 = pageCamera4.getFeature()) != null && (advanceSettings4 = feature4.getAdvanceSettings()) != null && (tabs4 = advanceSettings4.getTabs()) != null && (volumeRecord = tabs4.getVolumeRecord()) != null) {
                    if (!C0RE4.LJIIJJI(volumeRecord, true)) {
                        return false;
                    }
                } else if (C0RE4.LIZ(shortVideoContext5.U6)) {
                    return false;
                }
                return true;
            case 5:
                if ((getShortVideoContext().x2 != 15 && getShortVideoContext().x2 != 10 && getShortVideoContext().x2 != 14 && getShortVideoContext().x2 != 11 && getShortVideoContext().x2 != 2 && getShortVideoContext().x2 != 26 && getShortVideoContext().x2 != 0 && getShortVideoContext().x2 != 27) || s0()) {
                    return false;
                }
                ShortVideoContext shortVideoContext6 = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext6, "<this>");
                Creation creation5 = shortVideoContext6.U6;
                if (creation5 != null && (featureConfig5 = creation5.getFeatureConfig()) != null && (pageCamera5 = featureConfig5.getPageCamera()) != null && (feature5 = pageCamera5.getFeature()) != null && (advanceSettings5 = feature5.getAdvanceSettings()) != null && (tabs5 = advanceSettings5.getTabs()) != null && (frontCameraMirror = tabs5.getFrontCameraMirror()) != null) {
                    if (!C0RE4.LJIIJJI(frontCameraMirror, true)) {
                        return false;
                    }
                } else if (C0RE4.LIZ(shortVideoContext6.U6)) {
                    return false;
                }
                return true;
            case 6:
                if (getShortVideoContext().x2 != 15 && getShortVideoContext().x2 != 10 && getShortVideoContext().x2 != 14 && getShortVideoContext().x2 != 11 && getShortVideoContext().x2 != 2 && getShortVideoContext().x2 != 26 && getShortVideoContext().x2 != 0 && !TextUtils.equals(getShortVideoContext().getEditReportModel().getShootWay(), "duet") && getShortVideoContext().x2 != 27) {
                    return false;
                }
                InterfaceC690560Qw7 interfaceC690560Qw7U0 = u0();
                this.b.LJII(null, Context.class);
                if (!interfaceC690560Qw7U0.RE0() || s0()) {
                    return false;
                }
                ShortVideoContext shortVideoContext7 = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext7, "<this>");
                Creation creation6 = shortVideoContext7.U6;
                if (creation6 != null && (featureConfig6 = creation6.getFeatureConfig()) != null && (pageCamera6 = featureConfig6.getPageCamera()) != null && (feature6 = pageCamera6.getFeature()) != null && (advanceSettings6 = feature6.getAdvanceSettings()) != null && (tabs6 = advanceSettings6.getTabs()) != null && (multiCamZoom = tabs6.getMultiCamZoom()) != null) {
                    if (!C0RE4.LJIIJJI(multiCamZoom, true)) {
                        return false;
                    }
                } else if (C0RE4.LIZ(shortVideoContext7.U6)) {
                    return false;
                }
                return true;
            case 7:
                if ((getShortVideoContext().x2 != 27 && getShortVideoContext().x2 != 2) || s0() || C0RE4.LIZ(getShortVideoContext().U6)) {
                    return false;
                }
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public RecordSettingLogicComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1279));
        this.d = AFLambdaS314S0000000_16.get$arr$(856);
        this.e = AFLambdaS314S0000000_16.get$arr$(857);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.i = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent$uiStateEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C694830R7e) obj).LIZ);
            }
        });
        this.k = getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent$enableVolumeKeyRecordEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C694830R7e) obj).LIZJ;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0(boolean z, Pair pair) {
        String str;
        String str2;
        Integer num;
        int iIntValue;
        boolean z2;
        boolean z3;
        InterfaceC687510QrC interfaceC687510QrC;
        C692300Qyv c692300QyvD11;
        C687530QrE c687530QrE;
        Integer num2;
        Ratio ratioM40;
        Boolean bool;
        C692300Qyv c692300QyvIsRecording;
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
        boolean zLIZ = false;
        if (interfaceC692890Qzs != null && (c692300QyvIsRecording = interfaceC692890Qzs.isRecording()) != null && Intrinsics.areEqual(c692300QyvIsRecording.getValue(), Boolean.TRUE)) {
            return;
        }
        switch (C694860R7h.LIZ[((RecordSettingPanelOption) pair.getFirst()).ordinal()]) {
            case 1:
                setState(new ALambdaS900S0100000_16(pair, (Pair<Long, Boolean>) 1352));
                if (z) {
                    return;
                }
                Object second = pair.getSecond();
                if ((second instanceof String) && (str2 = (String) second) != null && this.b.LIZLLL(RecordRatioApiComponent.class)) {
                    whenReadyOrThrowInternal(this.b, RecordRatioApiComponent.class, new ALambdaS67S1000000_16(str2, 46));
                    return;
                }
                return;
            case 2:
                setState(new ALambdaS900S0100000_16(pair, (Pair<Long, Boolean>) 1353));
                ShortVideoContext shortVideoContext = getShortVideoContext();
                Object second2 = pair.getSecond();
                if (second2 instanceof Integer) {
                    num = (Integer) second2;
                } else {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 15;
                }
                shortVideoContext.X6 = iIntValue * 1000;
                ShortVideoContext shortVideoContext2 = getShortVideoContext();
                boolean z4 = !z;
                if (!shortVideoContext2.W6 && !z4) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                shortVideoContext2.W6 = z2;
                Object second3 = pair.getSecond();
                if ((second3 instanceof Integer) && (num2 = (Integer) second3) != null && num2.intValue() == 15) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C0R57 c0r57 = new C0R57(z3);
                if (MusicChangeRecordDurationOpt.LIZ() && (interfaceC687510QrC = (InterfaceC687510QrC) this.h.getValue(this, l[2])) != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null && (c687530QrE = (C687530QrE) c692300QyvD11.getValue()) != null) {
                    zLIZ = c687530QrE.LIZ();
                }
                c0r57.LIZJ = zLIZ;
                c0r57.LIZIZ = 3;
                C680160QfL c680160QfL = this.g;
                KProperty<?>[] kPropertyArr = l;
                InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[1]);
                if (interfaceC689590QuY != null) {
                    interfaceC689590QuY.LLZZZIL(c0r57);
                }
                InterfaceC687510QrC interfaceC687510QrC2 = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr[2]);
                if (interfaceC687510QrC2 != null) {
                    interfaceC687510QrC2.LLZZZIL(c0r57);
                    return;
                }
                return;
            case 3:
                setState(new ALambdaS900S0100000_16(pair, (Pair<Long, Boolean>) 1351));
                InterfaceC690560Qw7 interfaceC690560Qw7U0 = u0();
                boolean zAreEqual = Intrinsics.areEqual(pair.getSecond(), Boolean.TRUE);
                RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) findReadyComponent(this, RecordRatioApiComponent.class);
                if (recordRatioApiComponent == null || (ratioM40 = recordRatioApiComponent.M40()) == null) {
                    ratioM40 = Ratio.RATIO_9_TO_16;
                }
                interfaceC690560Qw7U0.I3(zAreEqual, true, true, ratioM40);
                return;
            case 4:
                setState(new ALambdaS900S0100000_16(pair, (Pair<Long, Boolean>) 1349));
                return;
            case 5:
                setState(new ALambdaS900S0100000_16(pair, (Pair<Long, Boolean>) 1350));
                return;
            case 6:
                setState(new ALambdaS900S0100000_16(pair, (Pair<Long, Boolean>) 1354));
                InterfaceC690560Qw7 interfaceC690560Qw7U02 = u0();
                Object second4 = pair.getSecond();
                if ((second4 instanceof Boolean) && (bool = (Boolean) second4) != null) {
                    zLIZ = bool.booleanValue();
                }
                interfaceC690560Qw7U02.hc0(zLIZ);
                return;
            case 7:
                Object second5 = pair.getSecond();
                if ((second5 instanceof String) && (str = (String) second5) != null && this.b.LIZLLL(InterfaceC691100Qwz.class)) {
                    whenReadyOrThrowInternal(this.b, InterfaceC691100Qwz.class, new ALambdaS67S1000000_16(str, 47));
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
