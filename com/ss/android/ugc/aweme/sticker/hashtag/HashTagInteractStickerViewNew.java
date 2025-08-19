package com.ss.android.ugc.aweme.sticker.hashtag;

import O.O;
import X.C0XNL;
import X.C1214150hak;
import X.C1338670kpa;
import X.C1338990kq6;
import X.C1665280tKN;
import X.C1665620tKv;
import X.C418520GMl;
import X.InterfaceC1665500tKj;
import X.InterfaceC1666970tN6;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnExperiment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.hashtag.config.HashtagStyleConfigModel;
import com.ss.android.ugc.aweme.sticker.hashtag.config.HashtagTitleStyleConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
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
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class HashTagInteractStickerViewNew extends ConstraintLayout implements InterfaceC1665500tKj, ViewModelStoreOwner, ByteXGenericLifecycleObserver {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12772t = 0;
    public InteractSceneType a;
    public final ViewModelStore b;
    public final ConstraintLayout c;
    public final Lazy d;
    public InteractStickerParams e;
    public Aweme f;
    public InteractStickerStruct g;
    public ViewGroup h;
    public SmartImageView i;
    public final Lazy j;
    public final Lazy k;
    public SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f12773m;
    public float n;
    public final HashtagStyleConfigModel o;
    public Job p;
    public PopupWindow q;
    public InterfaceC1666970tN6 r;
    public boolean s;

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
        H1();
    }

    public final Aweme getAweme() {
        return this.f;
    }

    public final PopupWindow getBubbleWindow() {
        return this.q;
    }

    public final InterfaceC1666970tN6 getCallback() {
        return this.r;
    }

    public final ViewGroup getContainer() {
        return this.h;
    }

    public final InteractStickerStruct getData() {
        return this.g;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.e;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.g;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.b;
    }

    private final Keva getKeva() {
        return (Keva) this.d.getValue();
    }

    public final AppCompatEditText getTitleEt() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AppCompatEditText) value;
    }

    public final DuxTextView getTitleTv() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
        Job job = this.p;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.p = null;
    }

    private final int getTitleIconHeight() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getTitleIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final int getTitleIconWidth() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getTitleIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void H1() {
        Job job = this.p;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.p = null;
        PopupWindow popupWindow = this.q;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    public final boolean I1() {
        String aid;
        Aweme aweme = this.f;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Set<String> stringSet = getKeva().getStringSet("need_hide_aweme_list_hashtag", SetsKt__SetsKt.emptySet());
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HashtagInteractCommonStickerView.kt showSticker 隐藏列表=");
            sb.append(stringSet);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
            return stringSet.contains(aid);
        }
        return false;
    }

    public final void E1() {
        String aid;
        String aid2;
        setVisibility(8);
        Set<String> stringSet = getKeva().getStringSet("need_hide_aweme_list_hashtag", SetsKt__SetsKt.emptySet());
        Aweme aweme = this.f;
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            stringSet.add(aid2);
        }
        getKeva().storeStringSet("need_hide_aweme_list_hashtag", stringSet);
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagInteractCommonStickerView.kt showSticker 隐藏aid=");
        Aweme aweme2 = this.f;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        String aid;
        HashtagStruct hashtagInfo;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagInteractCommonStickerView.kt showSticker 当前aid=");
        Aweme aweme = this.f;
        String hashtagName = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", 当前内容:");
        InteractStickerStruct interactStickerStruct = this.g;
        if (interactStickerStruct != null && (hashtagInfo = interactStickerStruct.getHashtagInfo()) != null) {
            hashtagName = hashtagInfo.getHashtagName();
        }
        sb.append(hashtagName);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        if (I1()) {
            ToolsLogUtil.d(c418520GMl, "HashtagInteractCommonStickerView.kt showSticker 当前视频的贴纸被隐藏过");
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public final void L1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(this.o.getHashtagStickerStyleConfig().getStickerBgColor());
        String strRelease = StringBuilderCache.release(sb);
        Float fValueOf = Float.valueOf(UnitUtils.dp2px(this.o.getHashtagStickerStyleConfig().getStickerBgRadius()));
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (fValueOf != null) {
            gradientDrawable.setCornerRadius(fValueOf.floatValue());
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
        setContainerBackgroundDrawable(gradientDrawable);
        if (this.o.getHashtagTitleStyleConfig().getStickerTitleMaxLine() <= 1) {
            setHashtagStickerWidth(-2);
        } else {
            setHashtagStickerWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagStickerStyleConfig().getStickerMinWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        setTitleIconVisible(this.o.getHashtagTitleStyleConfig().getStickerTitleIconShow());
        setTitleIcon(this.o.getHashtagTitleStyleConfig().getStickerTitleHintColor());
        setTitleTextColor("#" + this.o.getHashtagTitleStyleConfig().getStickerTitleTextColor());
        setTitleTextSize(this.o.getHashtagTitleStyleConfig().getStickerTitleTextSize());
        P1(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(this.o.getHashtagTitleStyleConfig().getStickerTitleHintColor());
        setTitleTextHintColor(StringBuilderCache.release(sb2));
        setTitleTextMaxLine(this.o.getHashtagTitleStyleConfig().getStickerTitleMaxLine());
        setTitleRightIcon(this.o.getHashtagTitleStyleConfig());
        setCursorColor(this.o.getHashtagTitleStyleConfig().getStickerTitleTintColor());
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
        this.s = z;
    }

    public final void setAweme(Aweme aweme) {
        this.f = aweme;
    }

    public final void setBubbleWindow(PopupWindow popupWindow) {
        this.q = popupWindow;
    }

    public final void setCallback(InterfaceC1666970tN6 interfaceC1666970tN6) {
        this.r = interfaceC1666970tN6;
    }

    public final void setContainer(ViewGroup viewGroup) {
        this.h = viewGroup;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.g = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.e = interactStickerParams;
    }

    public final void setOnClearMode(boolean z) {
        this.s = z;
    }

    private final void setTitleAlpha(float f) {
        LinearLayout linearLayout = this.f12773m;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setStickerAlpha(float f) {
        setBackgroundAlpha(f);
        setTitleAlpha(f);
    }

    private final void setTitleTextHintColor(String str) {
        AppCompatEditText titleEt = getTitleEt();
        if (titleEt != null) {
            titleEt.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
    }

    private final void setContainerBackgroundDrawable(Drawable drawable) {
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.setBackground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016b)), drawable, null));
        }
    }

    private final void setTitleTextColor(String str) {
        DuxTextView titleTv = getTitleTv();
        if (titleTv != null) {
            titleTv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        AppCompatEditText titleEt = getTitleEt();
        if (titleEt != null) {
            titleEt.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
    }

    private final void setTitleTextMaxLine(int i) {
        DuxTextView titleTv = getTitleTv();
        if (titleTv != null) {
            titleTv.setMaxLines(i);
        }
        AppCompatEditText titleEt = getTitleEt();
        if (titleEt != null) {
            titleEt.setMaxLines(i);
        }
    }

    private final void setupClickListener(InteractStickerStruct interactStickerStruct) {
        ViewGroup viewGroup;
        if (this.a == InteractSceneType.INTERACT && (viewGroup = this.h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS25S0300000_24(viewGroup, interactStickerStruct, this, 36));
        }
    }

    public final void setBackgroundAlpha(float f) {
        Drawable background;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null && (background = viewGroup.getBackground()) != null) {
            background.setAlpha((int) (f * 255));
        }
    }

    public final void setHashtagStickerWidth(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = i;
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
    }

    private final void setTitleIcon(String str) {
        if (!TextUtils.isEmpty(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.into(this.i);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f082632);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        SmartImageView smartImageView = this.i;
        if (!(smartImageView instanceof ImageView) || smartImageView == null) {
            return;
        }
        smartImageView.setImageDrawable(AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f082632));
    }

    public final void D1(HashtagStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        AppCompatEditText titleEt = getTitleEt();
        if (titleEt != null) {
            titleEt.setVisibility(8);
        }
        DuxTextView titleTv = getTitleTv();
        if (titleTv != null) {
            titleTv.setVisibility(0);
        }
        DuxTextView titleTv2 = getTitleTv();
        if (titleTv2 != null) {
            titleTv2.setText(struct.getHashtagName());
        }
        String hashtagName = struct.getHashtagName();
        if (hashtagName != null) {
            Q1(hashtagName);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.has4.HashTagInteractStickerViewNew", "com_ss_android_ugc_aweme_sticker_hashtag_HashTagInteractStickerViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setCursorColor(String str) {
        boolean z;
        String strC;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        AppCompatEditText titleEt;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            strC = "#FE2C55";
        } else {
            strC = O.C("#", str);
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strC);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.has4.HashTagInteractStickerViewNew", "securcol", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setSize((int) TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), -1);
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        if (Build.VERSION.SDK_INT >= 29 && (titleEt = getTitleEt()) != null) {
            titleEt.setTextCursorDrawable(gradientDrawable);
        }
    }

    private final void setTitleIconVisible(boolean z) {
        if (z) {
            SmartImageView smartImageView = this.i;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            float f = 4;
            C1214150hak.LJI(getTitleTv(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            AppCompatEditText titleEt = getTitleEt();
            if (titleEt != null) {
                C1214150hak.LJI(titleEt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            return;
        }
        SmartImageView smartImageView2 = this.i;
        if (smartImageView2 == null) {
            return;
        }
        smartImageView2.setVisibility(8);
    }

    private final void setTitleRightIcon(HashtagTitleStyleConfig hashtagTitleStyleConfig) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String rightIconUrl = hashtagTitleStyleConfig.getRightIconUrl();
        if (rightIconUrl != null && rightIconUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (z) {
            SmartImageView smartImageView = this.l;
            if ((smartImageView instanceof ImageView) && smartImageView != null) {
                smartImageView.setImageDrawable(AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f0827c1));
            }
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(hashtagTitleStyleConfig.getRightIconUrl());
            lightenImageRequestBuilderLoad.into(this.l);
            lightenImageRequestBuilderLoad.display();
        }
        SmartImageView smartImageView2 = this.l;
        if (smartImageView2 != null) {
            layoutParams = smartImageView2.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, hashtagTitleStyleConfig.getRightIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, hashtagTitleStyleConfig.getRightIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, hashtagTitleStyleConfig.getRightIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, hashtagTitleStyleConfig.getRightIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            SmartImageView smartImageView3 = this.l;
            if (smartImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, marginLayoutParams);
            }
        }
        SmartImageView smartImageView4 = this.l;
        if (smartImageView4 != null) {
            smartImageView4.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
        String aid;
        String uid;
        String str;
        String hashtagName;
        HashtagStruct hashtagInfo;
        String hashtagId;
        HashtagStruct hashtagInfo2;
        C1665280tKN c1665280tKN;
        User author;
        if (z) {
            Aweme aweme = this.f;
            InteractStickerParams interactStickerParams = this.e;
            InteractStickerStruct interactStickerStruct = this.g;
            if (!I1()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str2 = "";
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
                    uid = "";
                }
                eventMapBuilderNewBuilder.appendParam("author_id", uid);
                if (interactStickerParams == null || (c1665280tKN = interactStickerParams.LJIJI) == null || (str = c1665280tKN.LIZ) == null) {
                    str = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (interactStickerStruct == null || (hashtagInfo2 = interactStickerStruct.getHashtagInfo()) == null || (hashtagName = hashtagInfo2.getHashtagName()) == null) {
                    hashtagName = "";
                }
                eventMapBuilderNewBuilder.appendParam("challenge_name", hashtagName);
                if (interactStickerStruct != null && (hashtagInfo = interactStickerStruct.getHashtagInfo()) != null && (hashtagId = hashtagInfo.getHashtagId()) != null) {
                    str2 = hashtagId;
                }
                eventMapBuilderNewBuilder.appendParam("challenge_id", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hashtag_sticker_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew", "com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew", "mobStickerShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/sticker/InteractStickerParams;Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;)V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q1(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew.Q1(java.lang.String):void");
    }

    public final void setTitleTextSize(float f) {
        Float fValueOf;
        float stickerTitleTextSize;
        Object parent;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        boolean z;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagInteractStickerViewNew.kt, setTitleTextSize, hashtag position, 设置字号 oldSize=");
        DuxTextView titleTv = getTitleTv();
        ViewGroup.LayoutParams layoutParams3 = null;
        if (titleTv != null) {
            fValueOf = Float.valueOf(titleTv.getTextSize());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        sb.append(", newSize=");
        sb.append(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        sb.append(", width=");
        sb.append(getWidth());
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        AppCompatEditText titleEt = getTitleEt();
        if (titleEt != null) {
            titleEt.setTextSize(1, f);
        }
        DuxTextView titleTv2 = getTitleTv();
        if (titleTv2 != null) {
            titleTv2.setTextSize(1, f);
        }
        if (this.l != null) {
            if (f < this.o.getHashtagTitleStyleConfig().getStickerTitleTextSize()) {
                stickerTitleTextSize = f / this.o.getHashtagTitleStyleConfig().getStickerTitleTextSize();
            } else {
                stickerTitleTextSize = 1.0f;
            }
            float f2 = this.n;
            if (f2 > 0.0f && stickerTitleTextSize == f2) {
                return;
            }
            this.n = stickerTitleTextSize;
            AppCompatEditText titleEt2 = getTitleEt();
            if (titleEt2 != null) {
                parent = titleEt2.getParent();
            } else {
                parent = null;
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            View view = (View) parent;
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) == null) {
                return;
            }
            SmartImageView smartImageView = this.i;
            if (smartImageView != null) {
                layoutParams = smartImageView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                return;
            }
            LinearLayout linearLayout = this.f12773m;
            if (linearLayout != null) {
                layoutParams2 = linearLayout.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                return;
            }
            SmartImageView smartImageView2 = this.l;
            if (smartImageView2 != null) {
                layoutParams3 = smartImageView2.getLayoutParams();
            }
            if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                return;
            }
            if (stickerTitleTextSize == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                marginLayoutParams3.leftMargin = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams3.rightMargin = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams3.topMargin = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams3.bottomMargin = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams2.leftMargin = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getTitleIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams2.width = (int) (getTitleIconWidth() * stickerTitleTextSize);
                marginLayoutParams2.height = (int) (getTitleIconHeight() * stickerTitleTextSize);
                AppCompatEditText titleEt3 = getTitleEt();
                if (titleEt3 != null && titleEt3.getVisibility() == 0) {
                    marginLayoutParams.rightMargin = (int) (TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                }
                marginLayoutParams4.leftMargin = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams4.rightMargin = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams4.width = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams4.height = (int) (TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
            } else {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getTitleIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.width = getTitleIconWidth();
                marginLayoutParams2.height = getTitleIconHeight();
                marginLayoutParams3.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams3.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getStickerTitleMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                AppCompatEditText titleEt4 = getTitleEt();
                if (titleEt4 != null && titleEt4.getVisibility() == 0) {
                    marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                marginLayoutParams4.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams4.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.o.getHashtagTitleStyleConfig().getRightIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            SmartImageView smartImageView3 = this.i;
            if (smartImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, marginLayoutParams2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            SmartImageView smartImageView4 = this.l;
            if (smartImageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView4, marginLayoutParams4);
            }
            LinearLayout linearLayout2 = this.f12773m;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams3);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HashtagInteractStickerViewNew.kt, onTitleTextSizeChanged, hashtag position, 更新图标大小 textSize=");
            sb2.append(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            sb2.append(", width=");
            sb2.append(getWidth());
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagInteractStickerViewNew(Context context, AttributeSet attributeSet) throws Throwable {
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        super(context, attributeSet, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = InteractSceneType.VIEW;
        this.b = new ViewModelStore();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(523));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 636));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 635));
        this.n = -1.0f;
        this.o = new HashtagStyleConfigModel();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d1d77, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = constraintLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            constraintLayout = null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.ki__res_0x7f0a478a);
        this.h = viewGroup;
        if (viewGroup != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kjc);
        } else {
            smartImageView = null;
        }
        this.i = smartImageView;
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.kjd);
        } else {
            smartImageView2 = null;
        }
        this.l = smartImageView2;
        ViewGroup viewGroup3 = this.h;
        this.f12773m = viewGroup3 != null ? (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.ki3) : null;
        try {
            L1();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.has4.HashTagInteractStickerViewNew", "inv", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void P1(Integer num, Integer num2, Integer num3, Integer num4) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.f12773m;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (num != null) {
            marginLayoutParams.topMargin = num.intValue();
        }
        if (num2 != null) {
            marginLayoutParams.bottomMargin = num2.intValue();
        }
        if (num3 != null) {
            marginLayoutParams.leftMargin = num3.intValue();
        }
        if (num4 != null) {
            marginLayoutParams.rightMargin = num4.intValue();
        }
        LinearLayout linearLayout2 = this.f12773m;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        String hashtagName;
        String hashtagName2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.r = callback;
        this.f = aweme;
        this.e = interactStickerParams;
        this.g = data;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup, new View.OnLongClickListener() { // from class: X.08zg
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2341308zg.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC2341308zg viewOnLongClickListenerC2341308zg, View view) throws Resources.NotFoundException {
                    ViewGroup viewGroup2;
                    final boolean z;
                    final int statusBarHeight;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC2341308zg.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.has4.HashTagInteractStickerViewNew$setupLongClickListener$1", "com_ss_android_ugc_aweme_sticker_hashtag_HashTagInteractStickerViewNew$setupLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    final HashTagInteractStickerViewNew hashTagInteractStickerViewNew = viewOnLongClickListenerC2341308zg.a;
                    PopupWindow popupWindow = hashTagInteractStickerViewNew.q;
                    if (popupWindow != null && popupWindow.isShowing()) {
                        PopupWindow popupWindow2 = hashTagInteractStickerViewNew.q;
                        if (popupWindow2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                        }
                    } else if (!hashTagInteractStickerViewNew.s) {
                        InterfaceC1666970tN6 interfaceC1666970tN6 = hashTagInteractStickerViewNew.r;
                        if (interfaceC1666970tN6 != null) {
                            interfaceC1666970tN6.LIZ();
                        }
                        FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
                        ViewParent parent = hashTagInteractStickerViewNew.getParent();
                        if (parent instanceof ViewGroup) {
                            viewGroup2 = (ViewGroup) parent;
                        } else {
                            viewGroup2 = null;
                        }
                        flashMobUtils.getClass();
                        final RectF rectFLIZLLL = FlashMobUtils.LIZLLL(hashTagInteractStickerViewNew, viewGroup2);
                        final View viewInflate = LayoutInflater.from(hashTagInteractStickerViewNew.getContext()).inflate(R.layout.__res_0x7f0d358e, (ViewGroup) null);
                        viewInflate.measure(0, 0);
                        final PopupWindow popupWindow3 = new PopupWindow(viewInflate, -2, -2);
                        popupWindow3.setAnimationStyle(R.style.__res_0x7f1206ea);
                        float f = rectFLIZLLL.top;
                        if (f + ((rectFLIZLLL.bottom - f) * 0.5f) > ScreenUtils.getScreenHeight(hashTagInteractStickerViewNew.getContext()) * 0.5f) {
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
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(hashTagInteractStickerViewNew, 4047));
                        if (AdaptationOptimizeVnExperiment.LIZ()) {
                            statusBarHeight = 0;
                        } else {
                            statusBarHeight = ScreenUtils.getStatusBarHeight();
                        }
                        TimonTransmit.android_view_View_post(hashTagInteractStickerViewNew, new Runnable() { // from class: com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew$showBubbleView$2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int measuredHeight;
                                int i;
                                PopupWindow popupWindow4 = popupWindow3;
                                HashTagInteractStickerViewNew hashTagInteractStickerViewNew2 = hashTagInteractStickerViewNew;
                                RectF rectF = rectFLIZLLL;
                                float f2 = rectF.left;
                                int measuredWidth = (int) ((f2 + ((rectF.right - f2) * 0.5f)) - (viewInflate.getMeasuredWidth() * 0.5f));
                                if (z) {
                                    measuredHeight = (int) (rectFLIZLLL.top - viewInflate.getMeasuredHeight());
                                    i = statusBarHeight;
                                } else {
                                    measuredHeight = (int) rectFLIZLLL.bottom;
                                    i = statusBarHeight;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow4, hashTagInteractStickerViewNew2, 51, measuredWidth, measuredHeight + i);
                                hashTagInteractStickerViewNew.p = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(hashTagInteractStickerViewNew, null), 3, null);
                            }

                            @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew$showBubbleView$2$1", f = "HashTagInteractStickerViewNew.kt", i = {}, l = {678}, m = "invokeSuspend", n = {}, s = {})
                            /* renamed from: com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew$showBubbleView$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                public int label;
                                public final /* synthetic */ HashTagInteractStickerViewNew this$0;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(HashTagInteractStickerViewNew hashTagInteractStickerViewNew, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.this$0 = hashTagInteractStickerViewNew;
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
                                    this.this$0.H1();
                                    return Unit.INSTANCE;
                                }
                            }
                        });
                        hashTagInteractStickerViewNew.q = popupWindow3;
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        this.a = interactSceneType;
        AppCompatEditText titleEt = getTitleEt();
        if (titleEt != null) {
            titleEt.setVisibility(8);
        }
        DuxTextView titleTv = getTitleTv();
        if (titleTv != null) {
            titleTv.setVisibility(0);
        }
        HashtagStruct hashtagInfo = data.getHashtagInfo();
        String hashtagName3 = null;
        if (hashtagInfo != null) {
            hashtagName = hashtagInfo.getHashtagName();
        } else {
            hashtagName = null;
        }
        String str = "";
        if (!TextUtils.isEmpty(hashtagName)) {
            try {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\r|\n");
                HashtagStruct hashtagInfo2 = data.getHashtagInfo();
                if (hashtagInfo2 != null) {
                    hashtagName2 = hashtagInfo2.getHashtagName();
                } else {
                    hashtagName2 = null;
                }
                hashtagName3 = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(hashtagName2).replaceAll("");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.has4.HashTagInteractStickerViewNew", "bifeui", "java/lang/Throwable", ProfileManager.VERSION);
                ToolsLogUtil.e(C418520GMl.LIZIZ, "bindFeedUI#Pattern.compile", th);
                HashtagStruct hashtagInfo3 = data.getHashtagInfo();
                if (hashtagInfo3 != null) {
                    hashtagName3 = hashtagInfo3.getHashtagName();
                }
            }
        } else {
            HashtagStruct hashtagInfo4 = data.getHashtagInfo();
            if (hashtagInfo4 != null) {
                hashtagName3 = hashtagInfo4.getHashtagName();
            }
        }
        DuxTextView titleTv2 = getTitleTv();
        if (titleTv2 != null) {
            if (hashtagName3 != null) {
                str = hashtagName3;
            }
            titleTv2.setText(str);
        }
        AppCompatEditText titleEt2 = getTitleEt();
        if (titleEt2 != null) {
            titleEt2.setText(hashtagName3);
        }
        if (hashtagName3 != null) {
            Q1(hashtagName3);
        }
        setupClickListener(data);
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseInteractStickerView.kt: updatePosition] sticker position, 计算贴纸位置，type=话题containerWidth=");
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
        sb2.append("HashtagInteractCommonStickerView.kt, updateInteractStickerPositionInScreen, flash position, before checkViewInScreen x=");
        sb2.append(getX());
        sb2.append(", y=");
        sb2.append(getY());
        sb2.append(", scale=");
        sb2.append(getScaleX());
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb2));
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_adjust_position_switch", 31744, true)) {
            C1338670kpa.LIZIZ(this, container, num);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("HashtagInteractCommonStickerView.kt, updateInteractStickerPositionInScreen, flash position, after checkViewInScreen x=");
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
