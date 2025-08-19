package com.ss.android.ugc.aweme.mix.publish.ui;

import X.C1086880eHT;
import X.C20835816Yn;
import X.C20840716aA;
import X.C3116012p;
import X.C510120Jsl;
import X.C817760Vvn;
import X.C895903Vi;
import X.InterfaceC20840316a6;
import Y.ACListenerS54S0200000_42;
import Y.AObjectS93S0200000_42;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AddCompilationPublishModel;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IAnchorExtension;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.AddCompilationModel;
import com.ss.ugc.aweme.creative.PublishModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class AddCompilationPublishExtension implements IAVPublishExtension<AddCompilationPublishModel>, IAnchorExtension {
    public static final List<String> q;
    public InterfaceC20840316a6 c;
    public C20835816Yn d;
    public IExtensionEditModelDelegate e;
    public long i;
    public boolean j;
    public int l;
    public AddCompilationViewModel n;
    public boolean p;
    public String a = "";
    public String b = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String k = "";

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, String> f11299m = new HashMap<>();
    public boolean o = true;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "AddCompilationPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        IAVPublishExtension.DefaultImpls.show(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final AddCompilationPublishModel provideExtensionData() {
        return new AddCompilationPublishModel();
    }

    static {
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("fast_shoot", UGCMonitor.TYPE_VIDEO, "video_15", "video_60", "video_180");
        if (C1086880eHT.LIZ) {
            listMutableListOf.add(UGCMonitor.TYPE_PHOTO);
            listMutableListOf.add("image");
        }
        q = listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        int i;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        C20835816Yn c20835816Yn = this.d;
        if (c20835816Yn == null) {
            return;
        }
        boolean z = true;
        if (c20835816Yn.getVisibility() == 0) {
            return;
        }
        C20835816Yn c20835816Yn2 = this.d;
        if (c20835816Yn2 != null) {
            if (zShouldShowAnchorExtension) {
                i = 0;
            } else {
                i = 8;
            }
            c20835816Yn2.setVisibility(i);
        }
        if (zShouldShowAnchorExtension) {
            AddCompilationViewModel addCompilationViewModel = this.n;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && ((ArrayList) listNl1).size() != 0) {
                z = false;
            }
            C20840716aA.LJI("video_post_page", this.f11299m, z);
        }
    }

    public final void LIZLLL() {
        C20835816Yn c20835816Yn = this.d;
        if (c20835816Yn != null) {
            if (this.o && !this.p) {
                c20835816Yn.setAlpha(1.0f);
                c20835816Yn.setEnable(true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) c20835816Yn.getTitleText().getText());
                sb.append((char) 65292);
                CharSequence text = c20835816Yn.getSubtitleText().getText();
                if (text == null) {
                    text = "";
                }
                sb.append((Object) text);
                sb.append("，按钮");
                c20835816Yn.setContentDescription(StringBuilderCache.release(sb));
                c20835816Yn.getLeftDrawableView().setEnabled(true);
                return;
            }
            c20835816Yn.setAlpha(0.5f);
            c20835816Yn.setEnable(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) c20835816Yn.getTitleText().getText());
            sb2.append("，已停用，按钮");
            c20835816Yn.setContentDescription(StringBuilderCache.release(sb2));
            c20835816Yn.getLeftDrawableView().setEnabled(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        int mixCreatePermission;
        boolean z = false;
        if (!q.contains(this.a) && !Intrinsics.areEqual(this.b, UGCMonitor.TYPE_VIDEO) && (!C1086880eHT.LIZ || !Intrinsics.areEqual(this.b, "multi_photo"))) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            mixCreatePermission = curUser.getMixCreatePermission();
        } else {
            mixCreatePermission = 0;
        }
        if (mixCreatePermission == 1) {
            z = true;
        }
        callResult.value = Boolean.valueOf(z);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public final void LIZIZ() {
        AddCompilationModel addCompilationModel;
        String str;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        BaseShortVideoContext editModel;
        PublishModel publishModel;
        BaseShortVideoContext editModel2;
        PublishModel publishModel2;
        IExtensionEditModelDelegate iExtensionEditModelDelegate = this.e;
        if (iExtensionEditModelDelegate == null || (editModel2 = iExtensionEditModelDelegate.getEditModel()) == null || (publishModel2 = editModel2.getPublishModel()) == null || (addCompilationModel = publishModel2.getAddCompilationModel()) == null) {
            addCompilationModel = new AddCompilationModel("", 0, 0, null, null, null, null, null, null, null);
        }
        addCompilationModel.setFirstMixId(this.f);
        addCompilationModel.setMixItemIndex((int) this.i);
        addCompilationModel.setMixAddScene(1);
        addCompilationModel.setNewMix(Boolean.valueOf(this.j));
        addCompilationModel.setMixName(this.h);
        addCompilationModel.setCoverUrl(this.k);
        addCompilationModel.setChargeType(Integer.valueOf(this.l));
        if (!this.j && !Intrinsics.areEqual(this.g, this.f)) {
            str = "add_compilation";
        } else {
            AddCompilationViewModel addCompilationViewModel = this.n;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && ((ArrayList) listNl1).size() == 1) {
                str = "default";
            } else {
                str = "click_create_btn";
            }
        }
        addCompilationModel.setEnterMethod(str);
        IExtensionEditModelDelegate iExtensionEditModelDelegate2 = this.e;
        if (iExtensionEditModelDelegate2 != null && (editModel = iExtensionEditModelDelegate2.getEditModel()) != null && (publishModel = editModel.getPublishModel()) != null) {
            publishModel.setAddCompilationModel(addCompilationModel);
        }
    }

    public final void LIZ(boolean z) {
        this.f = "";
        this.h = "";
        this.i = 0L;
        this.l = 0;
        if (!z) {
            this.j = false;
        }
        this.k = "";
        AddCompilationViewModel addCompilationViewModel = this.n;
        if (addCompilationViewModel != null) {
            addCompilationViewModel.e = null;
            addCompilationViewModel.f = null;
        }
        LIZIZ();
        LIZJ(null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        CompilationCollectionListFlow compilationCollectionListFlow;
        if (c895903Vi == null || !TextUtils.equals("create_mix_in_publish", c895903Vi.LIZIZ.optString("eventName"))) {
            return;
        }
        CrashlyticsWrapper.log("AddCompilation", "new mix created success!");
        this.j = true;
        AddCompilationViewModel addCompilationViewModel = this.n;
        if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null) {
            compilationCollectionListFlow.qU(null);
        }
    }

    public final void LIZJ(MixStruct mixStruct) {
        List<MixStruct> listNl1;
        long j;
        CompilationCollectionListFlow compilationCollectionListFlow;
        CompilationCollectionListFlow compilationCollectionListFlow2;
        C20835816Yn c20835816Yn = this.d;
        if (c20835816Yn != null) {
            CharSequence charSequence = "";
            if (mixStruct != null) {
                c20835816Yn.getSubtitleText().setVisibility(0);
                c20835816Yn.getSubtitleText().setText(mixStruct.mixName);
                c20835816Yn.setDrawableRight(R.drawable.__res_0x7f0851a2);
                c20835816Yn.getRightClickRegion().setImportantForAccessibility(1);
                c20835816Yn.getRightClickRegion().setContentDescription("取消加入合集，按钮");
            } else {
                AddCompilationViewModel addCompilationViewModel = this.n;
                if (addCompilationViewModel != null && (compilationCollectionListFlow2 = addCompilationViewModel.g) != null) {
                    listNl1 = compilationCollectionListFlow2.nl1();
                    if (listNl1 != null && listNl1.isEmpty()) {
                        c20835816Yn.getSubtitleText().setVisibility(0);
                        c20835816Yn.getSubtitleText().setText(C817760Vvn.LJFF(R.string.__res_0x7f115d75));
                    }
                    c20835816Yn.setDrawableRight(R.drawable.__res_0x7f0851a3);
                    c20835816Yn.getRightClickRegion().setImportantForAccessibility(2);
                } else {
                    listNl1 = null;
                }
                if (C3116012p.LIZ && listNl1 != null) {
                    c20835816Yn.getSubtitleText().setVisibility(0);
                    TextView subtitleText = c20835816Yn.getSubtitleText();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 20849);
                    AddCompilationViewModel addCompilationViewModel2 = this.n;
                    if (addCompilationViewModel2 != null && (compilationCollectionListFlow = addCompilationViewModel2.g) != null) {
                        j = compilationCollectionListFlow.A;
                    } else {
                        j = 0;
                    }
                    sb.append(j);
                    sb.append((char) 20010);
                    subtitleText.setText(StringBuilderCache.release(sb));
                } else {
                    c20835816Yn.setSubtitle("");
                }
                c20835816Yn.setDrawableRight(R.drawable.__res_0x7f0851a3);
                c20835816Yn.getRightClickRegion().setImportantForAccessibility(2);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) c20835816Yn.getTitleText().getText());
            sb2.append((char) 65292);
            CharSequence text = c20835816Yn.getSubtitleText().getText();
            if (text != null) {
                charSequence = text;
            }
            sb2.append((Object) charSequence);
            sb2.append("，按钮");
            c20835816Yn.setContentDescription(sb2.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.16Yn] */
    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        AddCompilationViewModel addCompilationViewModel;
        CompilationCollectionListFlow compilationCollectionListFlow;
        FragmentActivity activity;
        AddCompilationViewModel addCompilationViewModel2;
        CompilationCollectionListFlow compilationCollectionListFlow2;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = extensionMisc.getModelDelegate();
        this.a = extensionMisc.getTabName();
        this.b = extensionMisc.getContentType();
        if (!shouldShowAnchorExtension()) {
            return;
        }
        HashMap<String, String> map = this.f11299m;
        String creationId = extensionMisc.getMobParam().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        map.put("creation_id", creationId);
        HashMap<String, String> map2 = this.f11299m;
        String fileDurationMs = extensionMisc.getMobParam().getFileDurationMs();
        if (fileDurationMs == null) {
            fileDurationMs = "";
        }
        map2.put("file_duration_ms", fileDurationMs);
        HashMap<String, String> map3 = this.f11299m;
        String resolution = extensionMisc.getMobParam().getResolution();
        if (resolution == null) {
            resolution = "";
        }
        map3.put("resolution", resolution);
        HashMap<String, String> map4 = this.f11299m;
        String originalResolution = extensionMisc.getMobParam().getOriginalResolution();
        if (originalResolution != null) {
            str = originalResolution;
        }
        map4.put("original_resolution", str);
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        final Context context = extensionWidgetContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.d = new PublishGeneralAnchorSettingItem(context) { // from class: X.16Yn
            @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem
            public final boolean LIZIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pu.ui.AddCompilationSettingItem", "com_ss_android_ugc_aweme_mix_publish_ui_AddCompilationSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                TextView titleText = getTitleText();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleText, layoutParams);
                setTitle("加入合集");
                getSubtitleText().setEllipsize(TextUtils.TruncateAt.END);
                getSubtitleText().setGravity(8388613);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2, 0.0f);
                layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSubtitleText(), layoutParams2);
                getSubtitleText().setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                getSubtitleText().setSingleLine(true);
                setSingleLine(true);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                setDrawableLeft(C829940WaL.LIZIZ(context2, R.drawable.__res_0x7f0848ad));
                float f = 20;
                getLeftDrawableView().getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                getLeftDrawableView().getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                C1214150hak.LJI(getRightClickRegion(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        };
        int iDip2Px = (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f);
        C20835816Yn c20835816Yn = this.d;
        if (c20835816Yn != null) {
            extensionWidgetContainer.addView(c20835816Yn, new LinearLayout.LayoutParams(-1, iDip2Px));
            c20835816Yn.setGravity(16);
            c20835816Yn.setOrientation(0);
            c20835816Yn.setVisibility(8);
        }
        EventBusWrapper.register(this);
        if (component instanceof Fragment) {
            final Fragment fragment = (Fragment) component;
            this.c = new InterfaceC20840316a6(fragment) { // from class: X.0ju4
                public final Fragment LIZ;

                @Override // X.InterfaceC20840316a6
                public final LifecycleOwner getLifecycleOwner() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC20840316a6
                public final FragmentActivity getActivity() {
                    return this.LIZ.getActivity();
                }

                @Override // X.InterfaceC20840316a6
                public final FragmentManager LIZ() {
                    FragmentManager childFragmentManager = this.LIZ.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    return childFragmentManager;
                }

                {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    this.LIZ = fragment;
                }
            };
        } else if ((component.getComponentContext() instanceof FragmentActivity) && extensionMisc.getFromPublishContainerPage()) {
            Context componentContext = component.getComponentContext();
            Intrinsics.checkNotNull(componentContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final FragmentActivity fragmentActivity = (FragmentActivity) componentContext;
            this.c = new InterfaceC20840316a6(fragmentActivity) { // from class: X.0ju5
                public final FragmentActivity LIZ;

                @Override // X.InterfaceC20840316a6
                public final FragmentActivity getActivity() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC20840316a6
                public final LifecycleOwner getLifecycleOwner() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC20840316a6
                public final FragmentManager LIZ() {
                    FragmentManager supportFragmentManager = this.LIZ.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    return supportFragmentManager;
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivity, "_activity");
                    this.LIZ = fragmentActivity;
                }
            };
        }
        InterfaceC20840316a6 interfaceC20840316a6 = this.c;
        if (interfaceC20840316a6 != null && (activity2 = interfaceC20840316a6.getActivity()) != null) {
            addCompilationViewModel = (AddCompilationViewModel) ViewModelProviders.of(activity2).get(AddCompilationViewModel.class);
            addCompilationViewModel.h.observe(activity2, new AObjectS93S0200000_42(addCompilationViewModel, this, 7), false);
        } else {
            addCompilationViewModel = null;
        }
        this.n = addCompilationViewModel;
        InterfaceC20840316a6 interfaceC20840316a62 = this.c;
        if (interfaceC20840316a62 != null) {
            extensionMisc.getExtensionDataRepo().getPermissionChanged().observe(interfaceC20840316a62.getLifecycleOwner(), new C510120Jsl(new ALambdaS515S0200000_42(this, interfaceC20840316a62, 66)));
            extensionMisc.getExtensionDataRepo().getPayTypeVideoTypeChanged().observe(interfaceC20840316a62.getLifecycleOwner(), new C510120Jsl(new ALambdaS926S0100000_42(this, 319)));
        }
        InterfaceC20840316a6 interfaceC20840316a63 = this.c;
        if (interfaceC20840316a63 != null && (activity = interfaceC20840316a63.getActivity()) != null && (addCompilationViewModel2 = this.n) != null && (compilationCollectionListFlow2 = addCompilationViewModel2.g) != null) {
            BaseDataFlowViewModel.this.j.observe(activity, new C510120Jsl(new ALambdaS515S0200000_42(this, compilationCollectionListFlow2, 65)));
        }
        AddCompilationViewModel addCompilationViewModel3 = this.n;
        if (addCompilationViewModel3 != null && (compilationCollectionListFlow = addCompilationViewModel3.g) != null) {
            compilationCollectionListFlow.qU(null);
        }
        C20835816Yn c20835816Yn2 = this.d;
        if (c20835816Yn2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20835816Yn2, new ACListenerS54S0200000_42(this, component, 33));
        }
        C20835816Yn c20835816Yn3 = this.d;
        if (c20835816Yn3 != null) {
            c20835816Yn3.setRightIconListener(new ACListenerS54S0200000_42(this, component, 34));
        }
    }
}
