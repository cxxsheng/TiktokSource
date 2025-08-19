package com.ss.android.ugc.aweme.sticker.flash;

import O.O;
import X.C0XNL;
import X.C1214150hak;
import X.C1338250kou;
import X.C418520GMl;
import X.C500380Jd3;
import X.C743300Syz;
import X.InterfaceC742630Sxu;
import X.RunnableC1338130koi;
import X.RunnableC1338140koj;
import Y.ACListenerS28S0300000_28;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobSearchLeftMargin;
import com.ss.android.ugc.aweme.flashmob.FlashMobSearchTopMargin;
import com.ss.android.ugc.aweme.flashmob.FlashMobStyleConfigModel;
import com.ss.android.ugc.aweme.flashmob.FlashTitleConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.EnableTakeDownFlashMobSticker;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FlashMobInteractStickerViewNew extends FlashMobInteractCommonStickerView {
    public CompositeDisposable A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public float E;
    public InteractSceneType k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public int f12759m;
    public final FlashMobStyleConfigModel n;
    public boolean o;
    public boolean p;
    public final ConstraintLayout q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12760t;
    public final Lazy u;
    public final ViewModelStore v;
    public final CompositeDisposable w;
    public InterfaceC742630Sxu x;
    public final RunnableC1338130koi y;
    public final RunnableC1338140koj z;

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
    }

    public final boolean getEnableClick() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public InterfaceC742630Sxu getHeightChangeListener() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public int getType() {
        return this.f12759m;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final ImageView T1() {
        return getRightIcon();
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return getData();
    }

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "FlashMobInteractStickerViewNew_<clinit>_handler");
    }

    private final LinearLayout getLayoutTitle() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final SmartImageView getRightIcon() {
        Object value = this.f12760t.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final SmartImageView getTitleIcon() {
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public ViewGroup getContainer() {
        Object value = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final FlashMobDetailViewModel getDetailViewModel() {
        return (FlashMobDetailViewModel) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public AppCompatEditText getTitleEt() {
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AppCompatEditText) value;
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public DuxTextView getTitleTv() {
        Object value = this.D.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final String getGroupId() {
        FeedParam feedParam;
        HashMap<String, String> map;
        InteractStickerParams interactStickerParams = getInteractStickerParams();
        if (interactStickerParams != null && (feedParam = interactStickerParams.LJIJ) != null && (map = feedParam.logExtra) != null) {
            return map.get("from_group_id");
        }
        return null;
    }

    private final int getTitleIconHeight() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getTitleIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final int getTitleIconWidth() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getTitleIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, X.InterfaceC1665500tKj
    public final void T9() {
        getTitleTv().setEllipsize(null);
        this.o = true;
        this.p = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        setClickable(false);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void V1() {
        getTitleEt().setVisibility(0);
        getTitleTv().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void Z1() {
        getTitleEt().setVisibility(8);
        getTitleTv().setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void a2() {
        getTitleTv().setText(String.valueOf(getTitleEt().getText()));
    }

    public final String getActivityVideoType() {
        FeedParam feedParam;
        HashMap<String, String> map;
        InteractStickerParams interactStickerParams = getInteractStickerParams();
        if (interactStickerParams != null && (feedParam = interactStickerParams.LJIJ) != null && (map = feedParam.logExtra) != null) {
            return map.get("activity_video_type");
        }
        return null;
    }

    public final String getShootWay() {
        FeedParam feedParam;
        HashMap<String, String> map;
        InteractStickerParams interactStickerParams = getInteractStickerParams();
        if (interactStickerParams != null && (feedParam = interactStickerParams.LJIJ) != null && (map = feedParam.logExtra) != null) {
            return map.get("shoot_way");
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.y);
        TimonTransmit.android_view_View_removeCallbacks(this, this.z);
        TimonTransmit.android_view_View_postDelayed(this, this.y, 300L);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, X.InterfaceC1665500tKj
    public final void onDestroy() {
        super.onDestroy();
        this.w.dispose();
        C1338250kou c1338250kou = AbsFlashMobDetailBottomSheet.Companion;
        String str = this.l;
        c1338250kou.getClass();
        C1338250kou.LIZIZ(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.y);
        TimonTransmit.android_view_View_removeCallbacks(this, this.z);
        TimonTransmit.android_view_View_postDelayed(this, this.z, 300L);
    }

    public final void g2() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(this.n.getFlashMobStickerConfig().getStickerBgColor());
        String strRelease = StringBuilderCache.release(sb);
        Float fValueOf = Float.valueOf(UnitUtils.dp2px(this.n.getFlashMobStickerConfig().getStickerBgRadius()));
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (fValueOf != null) {
            gradientDrawable.setCornerRadius(fValueOf.floatValue());
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
        setContainerBackgroundDrawable(gradientDrawable);
        if (this.n.getFlashTitleConfig().getStickerTitleMaxLine() <= 1) {
            setFlashMobStickerWidth(-2);
        } else {
            setFlashMobStickerWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashMobStickerConfig().getStickerMinWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        setTitleIconVisible(this.n.getFlashTitleConfig().getStickerTitleIconShow());
        setTitleIconForNormalFlashMob(this.n.getFlashTitleConfig().getStickerTitleIconUrl());
        setTitleTextColor("#" + this.n.getFlashTitleConfig().getStickerTitleTextColor());
        setTitleTextSize(this.n.getFlashTitleConfig().getStickerTitleTextSize());
        Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        Integer numValueOf2 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        Integer numValueOf3 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        Integer numValueOf4 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ViewGroup.LayoutParams layoutParams = getLayoutTitle().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (numValueOf != null) {
            marginLayoutParams.topMargin = numValueOf.intValue();
        }
        if (numValueOf2 != null) {
            marginLayoutParams.bottomMargin = numValueOf2.intValue();
        }
        if (numValueOf3 != null) {
            marginLayoutParams.leftMargin = numValueOf3.intValue();
        }
        if (numValueOf4 != null) {
            marginLayoutParams.rightMargin = numValueOf4.intValue();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getLayoutTitle(), marginLayoutParams);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(this.n.getFlashTitleConfig().getStickerTitleHintColor());
        setTitleTextHintColor(StringBuilderCache.release(sb2));
        setTitleTextMaxLine(this.n.getFlashTitleConfig().getStickerTitleMaxLine());
        setTitleRightIcon(this.n.getFlashTitleConfig());
        setCursorColor(this.n.getFlashTitleConfig().getStickerTitleTintColor());
    }

    public final void setEnableClick(boolean z) {
        this.p = z;
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public void setHeightChangeListener(InterfaceC742630Sxu interfaceC742630Sxu) {
        this.x = interfaceC742630Sxu;
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public void setType(int i) {
        this.f12759m = i;
    }

    private final void setTitleAlpha(float f) {
        getLayoutTitle().setAlpha(f);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public void setRightIconAlpha(float f) {
        getRightIcon().setAlpha(f);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public void setStickerAlpha(float f) {
        setBackgroundAlpha(f);
        setTitleAlpha(f);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void updateFlashMobType(int i) {
        setType(i);
        H1(i);
    }

    private final void setTitleTextHintColor(String str) {
        getTitleEt().setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    private final void setTitleTextMaxLine(int i) {
        getTitleTv().setMaxLines(i);
        getTitleEt().setMaxLines(i);
    }

    private final void setContainerBackgroundDrawable(Drawable drawable) {
        getContainer().setBackground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016b)), drawable, null));
    }

    private final void setTitleTextColor(String str) {
        getTitleTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        getTitleEt().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    private final void setupClickListener(InteractStickerStruct interactStickerStruct) {
        if (this.k == InteractSceneType.INTERACT && this.p && !EnableTakeDownFlashMobSticker.getEnable()) {
            ViewGroup container = getContainer();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new ACListenerS28S0300000_28(container, this, interactStickerStruct, 7));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void H1(int i) {
        setType(i);
        setTitleIconForNormalFlashMob(this.n.getFlashTitleConfig().getStickerTitleIconUrl());
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void X1(boolean z) {
        if (z) {
            getRightIcon().setVisibility(0);
        } else {
            getRightIcon().setVisibility(4);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, X.InterfaceC1665500tKj
    public final void aa(boolean z) {
        if (z) {
            Aweme aweme = getAweme();
            InteractStickerParams interactStickerParams = getInteractStickerParams();
            InteractStickerStruct data = getData();
            if (!Q1()) {
                FlashMobMobHelper.LIZ.LIZLLL("flash_mob_sticker_show", aweme, interactStickerParams, data);
            }
        }
    }

    public final void f2(int i) {
        if (!RelationService.INSTANCE.rpService().LJI()) {
            i = 0;
        }
        setType(i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public void setBackgroundAlpha(float f) {
        Drawable background = getContainer().getBackground();
        if (background != null) {
            background.setAlpha((int) (f * 255));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public void setFlashMobStickerWidth(int i) {
        ViewGroup.LayoutParams layoutParams = getContainer().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getContainer(), layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void updateTitle(String str) {
        String str2;
        DuxTextView titleTv = getTitleTv();
        if (str != null) {
            str2 = str;
        } else {
            str2 = "";
        }
        titleTv.setText(str2);
        getTitleEt().setText(str);
    }

    private final void setTitleIconForNormalFlashMob(String str) {
        if (!TextUtils.isEmpty(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.into(getTitleIcon());
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f082631);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        SmartImageView titleIcon = getTitleIcon();
        if (!(titleIcon instanceof ImageView) || titleIcon == null) {
            return;
        }
        titleIcon.setImageDrawable(AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f082631));
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void D1(FlashMobInfoStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        getTitleEt().setVisibility(8);
        getTitleTv().setVisibility(0);
        getTitleTv().setText(struct.text);
        f2(struct.type);
        H1(struct.type);
        setBackgroundAlpha(1.0f);
        String str = struct.text;
        if (str != null) {
            e2(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = getContext();
        Lazy lazy = FlashMobSearchLeftMargin.LIZ;
        setX(UIUtils.dip2Px(context, ((Number) FlashMobSearchLeftMargin.LIZ.getValue()).floatValue()));
        Context context2 = getContext();
        Lazy lazy2 = FlashMobSearchTopMargin.LIZ;
        setY(UIUtils.dip2Px(context2, ((Number) FlashMobSearchTopMargin.LIZ.getValue()).floatValue()));
        setPivotX(0.0f);
        setPivotY(0.0f);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.p) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.fla8", "com_ss_android_ugc_aweme_sticker_flash_FlashMobInteractStickerViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setCursorColor(String str) {
        boolean z;
        String strC;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla.fla8", "securcol", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setSize((int) TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), -1);
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        if (Build.VERSION.SDK_INT >= 29) {
            getTitleEt().setTextCursorDrawable(gradientDrawable);
        }
    }

    private final void setTitleIconVisible(boolean z) {
        if (z) {
            getTitleIcon().setVisibility(0);
            float f = 4;
            C1214150hak.LJI(getTitleTv(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C1214150hak.LJI(getTitleEt(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        getTitleIcon().setVisibility(8);
    }

    private final void setTitleRightIcon(FlashTitleConfig flashTitleConfig) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String rightIconUrl = flashTitleConfig.getRightIconUrl();
        if (rightIconUrl != null && rightIconUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            SmartImageView rightIcon = getRightIcon();
            if ((rightIcon instanceof ImageView) && rightIcon != null) {
                rightIcon.setImageDrawable(AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f0827c1));
            }
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) flashTitleConfig.getRightIconUrl());
            lightenImageRequestBuilderLoad.into(getRightIcon());
            lightenImageRequestBuilderLoad.display();
        }
        ViewGroup.LayoutParams layoutParams = getRightIcon().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, flashTitleConfig.getRightIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, flashTitleConfig.getRightIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, flashTitleConfig.getRightIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, flashTitleConfig.getRightIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getRightIcon(), marginLayoutParams);
        }
        getRightIcon().setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00f6  */
    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e2(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew.e2(java.lang.String):void");
    }

    public final void setTitleTextSize(float f) {
        float stickerTitleTextSize;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        boolean z;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobInteractStickerViewNew.kt, setTitleTextSize, flash position, 设置字号 oldSize=");
        sb.append(getTitleTv().getTextSize());
        sb.append(", newSize=");
        sb.append(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        sb.append(", width=");
        sb.append(getWidth());
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        getTitleEt().setTextSize(1, f);
        getTitleTv().setTextSize(1, f);
        if (getRightIcon() != null) {
            if (f < C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize()) {
                stickerTitleTextSize = f / C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleTextSize();
            } else {
                stickerTitleTextSize = 1.0f;
            }
            float f2 = this.E;
            if (f2 > 0.0f && stickerTitleTextSize == f2) {
                return;
            }
            this.E = stickerTitleTextSize;
            Object parent = getTitleEt().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            View view = (View) parent;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = getTitleIcon().getLayoutParams();
            if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = getLayoutTitle().getLayoutParams();
            if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams4 = getRightIcon().getLayoutParams();
            if (!(layoutParams4 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) == null) {
                return;
            }
            if (stickerTitleTextSize == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                marginLayoutParams3.leftMargin = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams3.rightMargin = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams3.topMargin = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams3.bottomMargin = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams2.leftMargin = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getTitleIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams2.width = (int) (getTitleIconWidth() * stickerTitleTextSize);
                marginLayoutParams2.height = (int) (getTitleIconHeight() * stickerTitleTextSize);
                if (getTitleEt().getVisibility() == 0) {
                    marginLayoutParams.rightMargin = (int) (TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                }
                marginLayoutParams4.leftMargin = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams4.rightMargin = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams4.width = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
                marginLayoutParams4.height = (int) (TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * stickerTitleTextSize);
            } else {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getTitleIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.width = getTitleIconWidth();
                marginLayoutParams2.height = getTitleIconHeight();
                marginLayoutParams3.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams3.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getStickerTitleMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (getTitleEt().getVisibility() == 0) {
                    marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                marginLayoutParams4.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams4.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconMarginRight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.n.getFlashTitleConfig().getRightIconHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTitleIcon(), marginLayoutParams2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getRightIcon(), marginLayoutParams4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getLayoutTitle(), marginLayoutParams3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(this.n.getFlashMobStickerConfig().getStickerBgColor());
            String strRelease = StringBuilderCache.release(sb2);
            Float fValueOf = Float.valueOf(UnitUtils.dp2px(this.n.getFlashMobStickerConfig().getStickerBgRadius()) * stickerTitleTextSize);
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (fValueOf != null) {
                gradientDrawable.setCornerRadius(fValueOf.floatValue());
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
            setContainerBackgroundDrawable(gradientDrawable);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("FlashMobInteractStickerViewNew.kt, onTitleTextSizeChanged, flash position, 更新图标大小 textSize=");
            sb3.append(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            sb3.append(", width=");
            sb3.append(getWidth());
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb3));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        if (this.o) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void d2(User curUser, FlashMobInfoStruct struct) {
        int length;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(curUser, "curUser");
        getTitleEt().setText(struct.text);
        AppCompatEditText titleEt = getTitleEt();
        String str = struct.text;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        titleEt.setSelection(length);
        f2(struct.type);
        H1(struct.type);
    }

    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView
    public final void E1(User curUser, FlashMobInfoStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(curUser, "curUser");
        getTitleEt().setVisibility(8);
        getTitleEt().setText(struct.text);
        getTitleTv().setVisibility(0);
        getTitleTv().setText(struct.text);
        f2(struct.type);
        H1(struct.type);
        setBackgroundAlpha(1.0f);
        String str = struct.text;
        if (str != null) {
            e2(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0koi] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0koj] */
    public FlashMobInteractStickerViewNew(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = InteractSceneType.VIEW;
        this.l = C500380Jd3.LIZ();
        this.n = C743300Syz.LIZ();
        this.p = true;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 630));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 633));
        this.f12760t = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 631));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 629));
        this.v = new ViewModelStore();
        this.w = new CompositeDisposable();
        this.y = new Runnable() { // from class: X.0koi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String aid;
                C1665280tKN c1665280tKN;
                FlashMobInfoStruct flashMobInfoStruct;
                this.a.A = new CompositeDisposable();
                FlashMobDetailViewModel detailViewModel = this.a.getDetailViewModel();
                FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = this.a;
                InteractStickerStruct data = flashMobInteractStickerViewNew.getData();
                String str2 = null;
                if (data != null && (flashMobInfoStruct = data.flashMobInfo) != null) {
                    str = flashMobInfoStruct.id;
                } else {
                    str = null;
                }
                detailViewModel.c = str;
                Aweme aweme = flashMobInteractStickerViewNew.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                detailViewModel.d = aid;
                InteractStickerParams interactStickerParams = flashMobInteractStickerViewNew.getInteractStickerParams();
                if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                    str2 = c1665280tKN.LIZ;
                }
                detailViewModel.e = str2;
            }
        };
        this.z = new Runnable() { // from class: X.0koj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.v.clear();
                this.a.A.dispose();
                FlashMobDetailViewModel detailViewModel = this.a.getDetailViewModel();
                detailViewModel.al1().setValue(C1335670kkk.LIZ);
                detailViewModel.Yk1().setValue(new ArrayList());
                detailViewModel.b = 0L;
            }
        };
        this.A = new CompositeDisposable();
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 628));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 632));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 634));
        this.E = -1.0f;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d1d76, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.q = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        try {
            g2();
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            duxFontHelper.getFontSync(context2, "DouyinSansBold.otf", "dux_typeface");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.fla.fla8", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, "initView failed", th);
        }
        getTitleEt().setFilters(new InputFilter[]{new InputFilter() { // from class: X.0kpX
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    if (Character.getType(charSequence.charAt(i)) == 15) {
                        return "";
                    }
                    i++;
                }
                return null;
            }
        }});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(java.lang.String r18, final com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig r19, final boolean r20) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew.h2(java.lang.String, com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    @Override // com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView, X.InterfaceC1665500tKj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W9(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r7, com.ss.android.ugc.aweme.sticker.InteractStickerParams r8, com.ss.android.ugc.aweme.base.InteractSceneType r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, X.InterfaceC1666970tN6 r11) {
        /*
            r6 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "interactSceneType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            super.W9(r7, r8, r9, r10, r11)
            r6.k = r9
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r7.flashMobInfo
            if (r0 == 0) goto L3f
            int r0 = r0.type
        L1a:
            r6.f2(r0)
            r6.Z1()
            com.ss.android.ugc.aweme.flashmob.FlashMobStyleConfigModel r0 = X.C743300Syz.LIZ()
            com.ss.android.ugc.aweme.flashmob.FlashTitleConfig r0 = r0.getFlashTitleConfig()
            int r1 = r0.getStickerTitleMaxLine()
            r0 = 1
            r5 = 0
            if (r1 != r0) goto L5a
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r7.flashMobInfo
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.text
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5a
            goto L41
        L3d:
            r0 = r5
            goto L36
        L3f:
            r0 = 0
            goto L1a
        L41:
            java.lang.String r0 = "\r|\n"
            java.util.regex.Pattern r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Throwable -> L61
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r7.flashMobInfo     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L58
            java.lang.String r0 = r0.text     // Catch: java.lang.Throwable -> L61
        L4d:
            java.util.regex.Matcher r1 = r1.matcher(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = ""
            java.lang.String r5 = r1.replaceAll(r0)     // Catch: java.lang.Throwable -> L61
            goto L7a
        L58:
            r0 = r5
            goto L4d
        L5a:
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r7.flashMobInfo
            if (r0 == 0) goto L7a
            java.lang.String r5 = r0.text
            goto L7a
        L61:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.st.fla.fla8"
            java.lang.String r0 = "bifeui"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.0GMl r1 = X.C418520GMl.LIZIZ
            java.lang.String r0 = "bindFeedUI#Pattern.compile"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r1, r0, r4)
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r7.flashMobInfo
            if (r0 == 0) goto L7a
            java.lang.String r5 = r0.text
        L7a:
            r6.updateTitle(r5)
            int r0 = r6.getType()
            r6.H1(r0)
            if (r5 == 0) goto L89
            r6.e2(r5)
        L89:
            r6.setupClickListener(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew.W9(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct, com.ss.android.ugc.aweme.sticker.InteractStickerParams, com.ss.android.ugc.aweme.base.InteractSceneType, com.ss.android.ugc.aweme.feed.model.Aweme, X.0tN6):void");
    }
}
