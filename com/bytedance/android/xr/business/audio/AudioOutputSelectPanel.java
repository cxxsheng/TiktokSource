package com.bytedance.android.xr.business.audio;

import X.AbstractC1814050xCK;
import X.C1812380x9d;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.audio.AudioOutputSelectPanel;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes31.dex */
public final class AudioOutputSelectPanel extends DuxBasicPanelFragment {
    public static final C1812380x9d Companion = new Object() { // from class: X.0x9d
    };
    public Function1<? super AbstractC1814050xCK, Unit> onSelect = AFLambdaS394S0000000_36.get$arr$(2);

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        DuxBasePanelDialog duxBasePanelDialog;
        super.onStart();
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog) != null) {
            duxBasePanelDialog.hideHeader();
        }
    }

    @DebugMetadata(c = "com.bytedance.android.xr.business.audio.AudioOutputSelectPanel$showDeviceList$1", f = "AudioOutputSelectPanel.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.business.audio.AudioOutputSelectPanel$showDeviceList$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ LinearLayout $actionContainer;
        public final /* synthetic */ StateFlow<List<AbstractC1814050xCK>> $availableDevices;
        public final /* synthetic */ StateFlow<AbstractC1814050xCK> $currentDevice;
        public int label;
        public final /* synthetic */ AudioOutputSelectPanel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(StateFlow<? extends List<? extends AbstractC1814050xCK>> stateFlow, StateFlow<? extends AbstractC1814050xCK> stateFlow2, LinearLayout linearLayout, AudioOutputSelectPanel audioOutputSelectPanel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$availableDevices = stateFlow;
            this.$currentDevice = stateFlow2;
            this.$actionContainer = linearLayout;
            this.this$0 = audioOutputSelectPanel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$availableDevices, this.$currentDevice, this.$actionContainer, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(this.$availableDevices, this.$currentDevice, AnonymousClass2.INSTANCE);
                final LinearLayout linearLayout = this.$actionContainer;
                final AudioOutputSelectPanel audioOutputSelectPanel = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.05Px
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) throws Throwable {
                        int i2;
                        Pair pair = (Pair) obj2;
                        List<AbstractC1814050xCK> list = (List) pair.getFirst();
                        Object second = pair.getSecond();
                        LinearLayout linearLayout2 = linearLayout;
                        if (linearLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
                        }
                        AudioOutputSelectPanel audioOutputSelectPanel2 = audioOutputSelectPanel;
                        LinearLayout linearLayout3 = linearLayout;
                        for (AbstractC1814050xCK abstractC1814050xCK : list) {
                            int i3 = 0;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(audioOutputSelectPanel2.getContext()), R.layout.__res_0x7f0d451c, linearLayout3, false);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uz);
                            if (textView != null) {
                                textView.setText(abstractC1814050xCK.LIZIZ);
                            }
                            if (abstractC1814050xCK instanceof C1814100xCP) {
                                i2 = R.drawable.__res_0x7f083226;
                            } else if (abstractC1814050xCK instanceof C1814070xCM) {
                                i2 = R.drawable.__res_0x7f082c38;
                            } else if (abstractC1814050xCK instanceof C1814060xCL) {
                                i2 = R.drawable.__res_0x7f082ee6;
                            } else if (abstractC1814050xCK instanceof C1814080xCN) {
                                i2 = R.drawable.__res_0x7f082cf9;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tx);
                            if (appCompatImageView != null) {
                                appCompatImageView.setImageResource(i2);
                            }
                            if (linearLayout3 != null) {
                                linearLayout3.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33n_res_0x7f0ac308);
                            if (!Intrinsics.areEqual(abstractC1814050xCK, second)) {
                                i3 = 8;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(audioOutputSelectPanel2, abstractC1814050xCK, 178));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowCombine.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        /* renamed from: com.bytedance.android.xr.business.audio.AudioOutputSelectPanel$showDeviceList$1$2, reason: invalid class name */
        /* loaded from: classes29.dex */
        public /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function3<List<? extends AbstractC1814050xCK>, AbstractC1814050xCK, Continuation<? super Pair<? extends List<? extends AbstractC1814050xCK>, ? extends AbstractC1814050xCK>>, Object>, SuspendFunction {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            public AnonymousClass2() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(List<? extends AbstractC1814050xCK> list, AbstractC1814050xCK abstractC1814050xCK, Continuation<? super Pair<? extends List<? extends AbstractC1814050xCK>, ? extends AbstractC1814050xCK>> continuation) {
                return AnonymousClass1.invokeSuspend$lambda$0(list, abstractC1814050xCK, continuation);
            }
        }

        public static final /* synthetic */ Object invokeSuspend$lambda$0(List list, AbstractC1814050xCK abstractC1814050xCK, Continuation continuation) {
            return new Pair(list, abstractC1814050xCK);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxBasePanelDialog duxBasePanelDialog = new DuxBasePanelDialog(contextRequireContext, R.style.__res_0x7f12033a);
        duxBasePanelDialog.setExpandable(false);
        duxBasePanelDialog.setRemoveMinHeight(true);
        duxBasePanelDialog.setDisableAutoAdaptHeight(true);
        duxBasePanelDialog.setLocation(getLocation());
        return duxBasePanelDialog;
    }

    private final void showDeviceList(View view) {
        StateFlow<List<AbstractC1814050xCK>> availableDevices;
        StateFlow<AbstractC1814050xCK> currentDevice;
        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
        xRLiveCoreController.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null && (availableDevices = iXRLiveCore.getAvailableDevices()) != null) {
            xRLiveCoreController.getClass();
            IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
            if (iXRLiveCore2 != null && (currentDevice = iXRLiveCore2.getCurrentDevice()) != null) {
                LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej);
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass1(availableDevices, currentDevice, linearLayout, this, null), 3, null);
            }
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uv);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.__res_0x7f0817eb));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_f_res_0x7f0a2cea);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGInputReverse));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ux);
        if (textView != null) {
            textView.setMaxLines(2);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = 0;
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
            textView.setText("选择通话的播放方式");
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse3));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1r);
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse));
            textView2.setText("取消");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 985));
        }
        showDeviceList(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean z = DuxConfig.LIZ;
        if (DuxConfig.LIZIZ(PadAdaptScene.ACTION_PANEL) && !getDisableAutoScrollable()) {
            NestedScrollView nestedScrollView = new NestedScrollView(requireContext());
            nestedScrollView.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c2b, null, false));
            return nestedScrollView;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c2b, viewGroup, false);
    }
}
