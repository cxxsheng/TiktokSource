package com.ss.android.ugc.aweme.sticker.flash;

import X.C0XNL;
import X.C1338670kpa;
import X.C1338990kq6;
import X.C1665620tKv;
import X.C418520GMl;
import X.InterfaceC1665500tKj;
import X.InterfaceC1666970tN6;
import X.InterfaceC742630Sxu;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.FlashMobFeedExperiment;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public abstract class FlashMobInteractCommonStickerView extends ConstraintLayout implements InterfaceC1665500tKj, ViewModelStoreOwner, ByteXGenericLifecycleObserver {
    public static final Companion Companion = new Companion();
    public final Lazy a;
    public Job b;
    public PopupWindow c;
    public InterfaceC1666970tN6 d;
    public boolean e;
    public InteractStickerParams f;
    public Aweme g;
    public InteractStickerStruct h;
    public InterfaceC742630Sxu i;
    public int j;

    /* loaded from: classes10.dex */
    public static final class Companion {
        public final float getActualDefaultScale() {
            return 0.8f;
        }
    }

    public void D1(FlashMobInfoStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
    }

    public void E1(User curUser, FlashMobInfoStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(curUser, "curUser");
    }

    public void H1(int i) {
    }

    public ImageView T1() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public void T9() {
    }

    public void V1() {
    }

    public void X1(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    public void Z1() {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    public void a2() {
    }

    @Override // X.InterfaceC1665500tKj
    public void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    public void d2(User curUser, FlashMobInfoStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(curUser, "curUser");
    }

    public void e2(String currentText) {
        Intrinsics.checkNotNullParameter(currentText, "currentText");
    }

    public abstract ViewGroup getContainer();

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return null;
    }

    public abstract AppCompatEditText getTitleEt();

    public abstract DuxTextView getTitleTv();

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public void setBackgroundAlpha(float f) {
    }

    public void setFlashMobStickerWidth(int i) {
    }

    public void setRightIconAlpha(float f) {
    }

    public void setStickerAlpha(float f) {
    }

    public void updateFlashMobType(int i) {
    }

    public void updateTitle(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
        P1();
    }

    public final Aweme getAweme() {
        return this.g;
    }

    public final PopupWindow getBubbleWindow() {
        return this.c;
    }

    public final InterfaceC1666970tN6 getCallback() {
        return this.d;
    }

    public final InteractStickerStruct getData() {
        return this.h;
    }

    public InterfaceC742630Sxu getHeightChangeListener() {
        return this.i;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.f;
    }

    public int getType() {
        return this.j;
    }

    private final Keva getKeva() {
        return (Keva) this.a.getValue();
    }

    @Override // X.InterfaceC1665500tKj
    public void onDestroy() {
        Job job = this.b;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.b = null;
    }

    public final void P1() {
        Job job = this.b;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.b = null;
        PopupWindow popupWindow = this.c;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        String aid;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobInteractCommonStickerView.kt showSticker 当前aid=");
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        if (Q1()) {
            ToolsLogUtil.d(c418520GMl, "FlashMobInteractCommonStickerView.kt showSticker 当前视频的贴纸被隐藏过");
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public final void L1() {
        String aid;
        String aid2;
        setVisibility(8);
        Set<String> stringSet = getKeva().getStringSet("need_hide_aweme_list", SetsKt__SetsKt.emptySet());
        Aweme aweme = this.g;
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            stringSet.add(aid2);
        }
        getKeva().storeStringSet("need_hide_aweme_list", stringSet);
        FlashMobMobHelper.LIZ.LIZLLL("click_hide_flash_mob", this.g, this.f, this.h);
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobInteractCommonStickerView.kt showSticker 隐藏aid=");
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
    }

    public final boolean Q1() {
        Aweme aweme;
        String aid;
        if (!ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_long_click", 31744, false) || !FlashMobFeedExperiment.enable() || (aweme = this.g) == null || (aid = aweme.getAid()) == null) {
            return false;
        }
        Set<String> stringSet = getKeva().getStringSet("need_hide_aweme_list", SetsKt__SetsKt.emptySet());
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobInteractCommonStickerView.kt showSticker 隐藏列表=");
        sb.append(stringSet);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        return stringSet.contains(aid);
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
        this.e = z;
    }

    public final void setAweme(Aweme aweme) {
        this.g = aweme;
    }

    public final void setBubbleWindow(PopupWindow popupWindow) {
        this.c = popupWindow;
    }

    public final void setCallback(InterfaceC1666970tN6 interfaceC1666970tN6) {
        this.d = interfaceC1666970tN6;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.h = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public void setHeightChangeListener(InterfaceC742630Sxu interfaceC742630Sxu) {
        this.i = interfaceC742630Sxu;
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.f = interactStickerParams;
    }

    public final void setOnClearMode(boolean z) {
        this.e = z;
    }

    public void setType(int i) {
        this.j = i;
    }

    @Override // X.InterfaceC1665500tKj
    public void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final String I1(InteractStickerParams interactStickerParams) {
        FeedParam feedParam;
        HashMap<String, String> map;
        if (interactStickerParams != null && (feedParam = interactStickerParams.LJIJ) != null && (map = feedParam.logExtra) != null) {
            return map.get("enter_from");
        }
        return null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.FlashMobInteractCommonStickerView", "com_ss_android_ugc_aweme_sticker_flash_FlashMobInteractCommonStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobInteractCommonStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(520));
    }

    @Override // X.InterfaceC1665500tKj
    public void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
        this.g = aweme;
        this.f = interactStickerParams;
        this.h = data;
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_long_click", 31744, false) && FlashMobFeedExperiment.enable()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(getContainer(), new View.OnLongClickListener() { // from class: X.08zf
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2341208zf.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC2341208zf viewOnLongClickListenerC2341208zf, View view) {
                    ViewGroup viewGroup;
                    final boolean z;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC2341208zf.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.FlashMobInteractCommonStickerView$setupLongClickListener$1", "com_ss_android_ugc_aweme_sticker_flash_FlashMobInteractCommonStickerView$setupLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    final FlashMobInteractCommonStickerView flashMobInteractCommonStickerView = viewOnLongClickListenerC2341208zf.a;
                    PopupWindow popupWindow = flashMobInteractCommonStickerView.c;
                    if (popupWindow != null && popupWindow.isShowing()) {
                        PopupWindow popupWindow2 = flashMobInteractCommonStickerView.c;
                        if (popupWindow2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                        }
                    } else if (!flashMobInteractCommonStickerView.e) {
                        InterfaceC1666970tN6 interfaceC1666970tN6 = flashMobInteractCommonStickerView.d;
                        if (interfaceC1666970tN6 != null) {
                            interfaceC1666970tN6.LIZ();
                        }
                        FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
                        ViewParent parent = flashMobInteractCommonStickerView.getParent();
                        if (parent instanceof ViewGroup) {
                            viewGroup = (ViewGroup) parent;
                        } else {
                            viewGroup = null;
                        }
                        flashMobUtils.getClass();
                        final RectF rectFLIZLLL = FlashMobUtils.LIZLLL(flashMobInteractCommonStickerView, viewGroup);
                        final View viewInflate = LayoutInflater.from(flashMobInteractCommonStickerView.getContext()).inflate(R.layout.__res_0x7f0d358e, (ViewGroup) null);
                        viewInflate.measure(0, 0);
                        final PopupWindow popupWindow3 = new PopupWindow(viewInflate, -2, -2);
                        popupWindow3.setAnimationStyle(R.style.__res_0x7f1206ea);
                        float f = rectFLIZLLL.top;
                        if (f + ((rectFLIZLLL.bottom - f) * 0.5f) > ScreenUtils.getScreenHeight(flashMobInteractCommonStickerView.getContext()) * 0.5f) {
                            z = true;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ua1);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ua2);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        } else {
                            z = false;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(flashMobInteractCommonStickerView, 4045));
                        TimonTransmit.android_view_View_post(flashMobInteractCommonStickerView, new Runnable() { // from class: com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView$showFlashBubbleView$2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                float height;
                                PopupWindow popupWindow4 = popupWindow3;
                                FlashMobInteractCommonStickerView flashMobInteractCommonStickerView2 = flashMobInteractCommonStickerView;
                                RectF rectF = rectFLIZLLL;
                                float f2 = rectF.left;
                                int measuredWidth = (int) ((f2 + ((rectF.right - f2) * 0.5f)) - (viewInflate.getMeasuredWidth() * 0.5f));
                                if (z) {
                                    RectF rectF2 = rectFLIZLLL;
                                    float f3 = rectF2.top;
                                    height = (((f3 + ((rectF2.bottom - f3) * 0.5f)) - ((flashMobInteractCommonStickerView.getHeight() * flashMobInteractCommonStickerView.getScaleX()) * 0.5f)) + ScreenUtils.getStatusBarHeight()) - viewInflate.getMeasuredHeight();
                                } else {
                                    RectF rectF3 = rectFLIZLLL;
                                    float f4 = rectF3.top;
                                    height = f4 + ((rectF3.bottom - f4) * 0.5f) + (flashMobInteractCommonStickerView.getHeight() * flashMobInteractCommonStickerView.getScaleX() * 0.5f) + ScreenUtils.getStatusBarHeight();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow4, flashMobInteractCommonStickerView2, 51, measuredWidth, (int) height);
                                FlashMobMobHelper.LIZ.LIZLLL("show_hide_flash_mob", flashMobInteractCommonStickerView.getAweme(), flashMobInteractCommonStickerView.getInteractStickerParams(), flashMobInteractCommonStickerView.getData());
                                flashMobInteractCommonStickerView.b = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(flashMobInteractCommonStickerView, null), 3, null);
                            }

                            @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView$showFlashBubbleView$2$1", f = "FlashMobInteractCommonStickerView.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
                            /* renamed from: com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView$showFlashBubbleView$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                public int label;
                                public final /* synthetic */ FlashMobInteractCommonStickerView this$0;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(FlashMobInteractCommonStickerView flashMobInteractCommonStickerView, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.this$0 = flashMobInteractCommonStickerView;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.this$0, continuation);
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
                                        this.label = 1;
                                        if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    this.this$0.P1();
                                    return Unit.INSTANCE;
                                }
                            }
                        });
                        flashMobInteractCommonStickerView.c = popupWindow3;
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseInteractStickerView.kt: updatePosition] sticker position, 计算贴纸位置，type=快闪containerWidth=");
        sb.append(i);
        sb.append(", containerHeight=");
        sb.append(i2);
        sb.append(", marginLeft=");
        sb.append(containerPosition.LIZJ);
        sb.append(", marginTop=");
        sb.append(containerPosition.LIZLLL);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        Float scale = location.getScale();
        Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
        location.setScale(Float.valueOf(C1338670kpa.LIZ(scale.floatValue())));
        if (i > 0 && getWidth() > 0 && location.getGlobalW() > 0.0f) {
            float globalW = (location.getGlobalW() * i) / getWidth();
            setScaleX(globalW);
            setScaleY(globalW);
        } else if (location.getScale().floatValue() > 0.0f) {
            Float scale2 = location.getScale();
            Intrinsics.checkNotNullExpressionValue(scale2, "getScale(...)");
            setScaleX(scale2.floatValue());
            Float scale3 = location.getScale();
            Intrinsics.checkNotNullExpressionValue(scale3, "getScale(...)");
            setScaleY(scale3.floatValue());
        }
        setRotation(location.getRotation());
        float x = location.getX();
        float y = location.getY();
        if (StickersContainerUnify.useNewStickerPosition(struct)) {
            x = location.getGlobalX();
            y = location.getGlobalY();
        }
        PointF pointF = new PointF(((i * x) + containerPosition.LIZJ) - ((getWidth() * getScaleX()) / 2.0f), ((i2 * y) + containerPosition.LIZLLL) - ((getHeight() * getScaleY()) / 2.0f));
        setX(pointF.x);
        setY(pointF.y);
        setPivotX(getWidth() / 2.0f);
        setPivotY(getHeight() / 2.0f);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FlashMobInteractCommonStickerView.kt, updateInteractStickerPositionInScreen, flash position, before checkViewInScreen x=");
        sb2.append(getX());
        sb2.append(", y=");
        sb2.append(getY());
        sb2.append(", scale=");
        sb2.append(getScaleX());
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb2));
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_adjust_position_switch", 31744, true)) {
            C1338670kpa.LIZIZ(this, container, num);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("FlashMobInteractCommonStickerView.kt, updateInteractStickerPositionInScreen, flash position, after checkViewInScreen x=");
            sb3.append(getX());
            sb3.append(", y=");
            sb3.append(getY());
            sb3.append(", scale=");
            sb3.append(getScaleX());
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb3));
        }
        LJIILLIIL();
    }
}
