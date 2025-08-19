package com.ss.android.ugc.aweme.tools.external.hometab.bottom;

import X.AbstractC21647719h2;
import X.AbstractC837770Wmy;
import X.C0XNL;
import X.C12O3;
import X.C1339580kr3;
import X.C1339810krQ;
import X.C1339850krU;
import X.C1BNM;
import X.C2210251BVs;
import X.C2226908hE;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1339050kqC;
import X.InterfaceC1339060kqD;
import X.InterfaceC1339070kqE;
import X.InterfaceC1339830krS;
import X.InterfaceC2209291BSa;
import X.InterfaceC2248301CsT;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.MiuiAntiBurnInvalidateOptV2;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnRemoveManufacturerExp;
import com.ss.android.ugc.aweme.homepage.antiburn.ui.AntiBurnSmartImageView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.main.experiment.PublishSpecialAlien;
import com.ss.android.ugc.aweme.services.specialplus.PlusStatus;
import com.ss.android.ugc.aweme.tools.external.hometab.config.PublishIconEnlargeExp;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import com.ss.ugc.aweme.effect.EditorEffect;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class PublishButton extends C2210251BVs implements InterfaceC2248301CsT, InterfaceC1339050kqC, C12O3 {
    public final SmartImageView j;
    public final RemoteImageView k;
    public InterfaceC1339060kqD l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1339070kqE f13112m;
    public final C1339850krU n;
    public final List<Animator> o;
    public final Lazy p;

    @Override // X.InterfaceC2248301CsT
    public boolean getSpecialPlusPopIsShowing() {
        return false;
    }

    private final View getPublishView() {
        return super.getRefreshTab();
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJIIIIZZ() {
        this.n.LJIIIIZZ();
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean LJIIJ() {
        return this.n.LJIIJ();
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean Td() {
        return this.n.Td();
    }

    @Override // X.InterfaceC2248301CsT
    public PlusStatus getSpecialPlusV2Status() {
        return this.n.getSpecialPlusV2Status();
    }

    @Override // X.InterfaceC2248301CsT
    public final void onDestroy() {
        this.n.onDestroy();
    }

    @Override // X.InterfaceC2248301CsT
    public final void onPause() {
        this.n.onPause();
    }

    @Override // X.InterfaceC2248301CsT
    public final void onResume() {
        this.n.onResume();
    }

    private final AbstractC837770Wmy getAntiBurnManager() {
        return (AbstractC837770Wmy) this.p.getValue();
    }

    public final float getPublishViewAlpha$creative_external_impl_release() {
        return getContentLayout().getAlpha();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC837770Wmy antiBurnManager = getAntiBurnManager();
        if (antiBurnManager != null) {
            antiBurnManager.LIZJ(new WeakReference<>(getRefreshTab()));
        }
    }

    @Override // X.C2210251BVs
    public View getRefreshTab() {
        KeyEvent.Callback callback;
        C1339850krU c1339850krU = this.n;
        if (c1339850krU != null) {
            int i = c1339850krU.f;
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                callback = c1339850krU.h;
            } else {
                callback = c1339850krU.e;
                Intrinsics.checkNotNull(callback);
            }
            if (callback != null) {
                C1339850krU c1339850krU2 = this.n;
                int i2 = c1339850krU2.f;
                if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                    return c1339850krU2.h;
                }
                RemoteImageView remoteImageView = c1339850krU2.e;
                Intrinsics.checkNotNull(remoteImageView);
                return remoteImageView;
            }
        }
        return super.getRefreshTab();
    }

    @Override // X.C12O3
    public final void LJIJJLI(int i) {
        setIcon(i);
    }

    @Override // X.C12O3
    public final void LJJIJIIJIL(String str) {
        setIcon(str);
    }

    @Override // X.InterfaceC1339050kqC
    public final void LJJIL(boolean z) {
        LJJJI(z);
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJLLJ(boolean z) {
        this.n.LJLLJ(false);
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJLLL(boolean z) {
        this.n.LJLLL(z);
    }

    @Override // X.InterfaceC1339050kqC
    public void setStickerButtonClickListener(InterfaceC1339060kqD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // X.InterfaceC1339050kqC
    public void setStickerChangedListener(InterfaceC1339070kqE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f13112m = listener;
    }

    public final void setIcon(int i) {
        View refreshTab = super.getRefreshTab();
        if (refreshTab != null && (refreshTab instanceof ImageView)) {
            ((ImageView) refreshTab).setImageResource(i);
            setNowImageRes(i);
        }
    }

    public final void setPublishViewAlpha$creative_external_impl_release(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPublishViewAlpha: ");
        sb.append(f);
        ALog.i("PublishButton", StringBuilderCache.release(sb));
        getContentLayout().setAlpha(f);
    }

    private final void setIcon(String str) {
        View refreshTab = super.getRefreshTab();
        if (refreshTab != null && (refreshTab instanceof ImageView)) {
            ((ImageView) refreshTab).setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, new BitmapFactory.Options()));
        }
    }

    @Override // X.C2210251BVs, com.ss.android.ugc.aweme.homepage.ui.view.MainTab, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.hom4.bot.pub49", "com_ss_android_ugc_aweme_tools_external_hometab_bottom_PublishButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1339050kqC
    public final C1339580kr3 LJJIZ(Aweme aweme) {
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String effectId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!((Boolean) PublishSpecialAlien.LIZ.getValue()).booleanValue()) {
            return null;
        }
        try {
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || (str = feedCardTemplateInfo.serverData) == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("card_type");
            String strOptString = jSONObject.optString("schema");
            if ((iOptInt != 2 && iOptInt != 3) || TextUtils.isEmpty(strOptString)) {
                return null;
            }
            C1339580kr3 c1339580kr3 = new C1339580kr3();
            String strOptString2 = jSONObject.optString("icon_url");
            String str2 = "";
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(strOptString2));
            c1339580kr3.LIZ = urlModel;
            c1339580kr3.LIZIZ = strOptString;
            Uri uri = Uri.parse(strOptString);
            String queryParameter = uri.getQueryParameter("mv_id");
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (!TextUtils.isEmpty(queryParameter)) {
                c1339580kr3.LIZJ = queryParameter;
                return c1339580kr3;
            }
            String queryParameter2 = uri.getQueryParameter("config");
            if (queryParameter2 != null) {
                str2 = queryParameter2;
            }
            JSONObject jSONObject2 = new JSONObject(str2);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("camera");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("infini_editor");
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            CameraComposer cameraComposer = (CameraComposer) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, CameraComposer.class);
            if (cameraComposer == null) {
                cameraComposer = new CameraComposer(null, null, null, null, null, null, null, null);
            }
            Effect effect = cameraComposer.getEffect();
            if (effect != null) {
                effectId = effect.getId();
            } else {
                effectId = null;
            }
            if (TextUtils.isEmpty(effectId)) {
                EditorEffect effect2 = ((EditorComposer) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, EditorComposer.class)).getEffect();
                if (effect2 != null) {
                    effectId = effect2.getEffectId();
                } else {
                    effectId = null;
                }
            }
            c1339580kr3.LIZJ = effectId;
            return c1339580kr3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.hom4.bot.pub49", "gali3carstii", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJJI(boolean z) {
        final View publishView = getPublishView();
        if (this.j.getVisibility() == 0 || (publishView != null && publishView.getVisibility() == 8)) {
            if (!z) {
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(publishView, "scaleX", 1.2f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(publishView, "scaleY", 1.2f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(publishView, "alpha", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.j, "alpha", 1.0f, 0.0f);
                animatorSet.setDuration(200L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0kqH
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.j.setVisibility(8);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = publishView;
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(0);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.j.setVisibility(8);
                        View view = publishView;
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(0);
                    }
                });
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                int size = this.o.size();
                for (int i = 0; i < size; i++) {
                    Animator animator = (Animator) ((ArrayList) this.o).get(i);
                    if (animator != null) {
                        animator.cancel();
                    }
                }
                animatorSet.start();
                ((ArrayList) this.o).clear();
                ((ArrayList) this.o).add(animatorSet);
                return;
            }
            int size2 = this.o.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Animator animator2 = (Animator) ((ArrayList) this.o).get(i2);
                if (animator2 != null) {
                    animator2.cancel();
                }
            }
            this.j.setVisibility(8);
            this.j.setAlpha(0.0f);
            if (publishView != null) {
                publishView.setVisibility(0);
                if (publishView != null) {
                    publishView.setAlpha(1.0f);
                    publishView.setScaleX(1.0f);
                    publishView.setScaleY(1.0f);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishButton(Context context) {
        View refreshTab;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fLIZIZ;
        super(context, "PUBLISH", false);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.n = new C1339850krU(context2);
        this.o = new ArrayList();
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(732));
        RelativeLayout contentLayout = getContentLayout();
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.k = remoteImageView;
        remoteImageView.setId(R.id.nm8);
        SceneContextHookUtil.setViewInvokePoint(remoteImageView, "com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton.<init>()");
        contentLayout.addView(remoteImageView);
        AttributeSet attributeSet = null;
        if (!AntiBurnRemoveManufacturerExp.LIZIZ() && !((Boolean) MiuiAntiBurnInvalidateOptV2.LIZ.getValue()).booleanValue()) {
            this.j = new SmartImageView(context);
        } else {
            this.j = new AntiBurnSmartImageView(context, attributeSet, 6, i);
        }
        SmartImageView smartImageView = this.j;
        smartImageView.setId(R.id._4j_res_0x7f0a051a);
        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton.<init>()");
        contentLayout.addView(this.j);
        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        Context context3 = IMCoreService.createIIMCoreServicebyMonsterPlugin(false).getScale() <= 1.0f ? null : getContext();
        layoutParams2.width = UnitUtils.dp2px(context3, 45.0d);
        layoutParams2.height = UnitUtils.dp2px(context3, 45.0d);
        layoutParams2.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.width = UnitUtils.dp2px(context3, 43.0d);
        layoutParams4.height = UnitUtils.dp2px(context3, 43.0d);
        layoutParams4.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams4);
        this.j.setContentDescription("道具");
        this.j.setAspectRatio(1.0f);
        this.j.setVisibility(8);
        this.j.setClickable(true);
        this.j.setFocusable(true);
        if (PublishIconEnlargeExp.LIZ() && (refreshTab = super.getRefreshTab()) != null) {
            ViewGroup.LayoutParams layoutParams5 = refreshTab.getLayoutParams();
            if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                marginLayoutParams.height = -1;
                marginLayoutParams.width = -1;
                Lazy lazy = PublishIconEnlargeExp.LIZ;
                C1339810krQ c1339810krQ = (C1339810krQ) lazy.getValue();
                if (c1339810krQ != null) {
                    fLIZIZ = c1339810krQ.LIZIZ();
                } else {
                    fLIZIZ = 9.5f;
                }
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                C1339810krQ c1339810krQ2 = (C1339810krQ) lazy.getValue();
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1339810krQ2 != null ? c1339810krQ2.LIZIZ() : 9.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(refreshTab, marginLayoutParams);
                refreshTab.requestLayout();
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, new View.OnTouchListener() { // from class: X.07j8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    view.setAlpha(1.0f);
                    return false;
                }
                view.setAlpha(0.75f);
                return false;
            }
        });
        TextView tabTitle = getTabTitle();
        Intrinsics.checkNotNull(tabTitle);
        tabTitle.setVisibility(8);
        C788130Up6.LIZ.getClass();
        InterfaceC1339830krS interfaceC1339830krS = (InterfaceC1339830krS) C788130Up6.LJI(InterfaceC1339830krS.class, "HomeShotDynamicIconAbility");
        if (interfaceC1339830krS != null) {
            setNowImageRes(interfaceC1339830krS.Rc1(this));
        }
        View refreshTab2 = super.getRefreshTab();
        if (refreshTab2 != null) {
            refreshTab2.setVisibility(0);
        }
        View refreshTab3 = super.getRefreshTab();
        if (refreshTab3 != null) {
            refreshTab3.setContentDescription(getResources().getString(R.string.__res_0x7f118216));
        }
        remoteImageView.setVisibility(4);
        final View publishView = getPublishView();
        if (publishView != null) {
            TimonTransmit.android_view_View_post(publishView, new Runnable() { // from class: X.0krM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1339790krO interfaceC1339790krO;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if ((bottomTabAbility instanceof InterfaceC1339790krO) && (interfaceC1339790krO = (InterfaceC1339790krO) bottomTabAbility) != null) {
                        interfaceC1339790krO.H00(publishView);
                    }
                }
            });
        }
        final RelativeLayout contentLayout2 = getContentLayout();
        if ((contentLayout2 instanceof ViewGroup) && contentLayout2 != null) {
            TimonTransmit.android_view_View_post(contentLayout2, new Runnable() { // from class: X.0krL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1339790krO interfaceC1339790krO;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if ((bottomTabAbility instanceof InterfaceC1339790krO) && (interfaceC1339790krO = (InterfaceC1339790krO) bottomTabAbility) != null) {
                        interfaceC1339790krO.zv0(new WeakReference<>(contentLayout2));
                    }
                }
            });
        }
    }

    @Override // X.C2210251BVs, X.InterfaceC2209031BRa
    public final void LJJIJIIJI(C1BNM c1bnm, String str) {
        setTabDesc(str);
        final C1339850krU c1339850krU = this.n;
        RemoteImageView remoteImageView = this.k;
        View publishView = getPublishView();
        SmartImageView smartImageView = this.j;
        c1339850krU.e = remoteImageView;
        c1339850krU.h = publishView;
        c1339850krU.p = smartImageView;
        if (publishView != null) {
            TimonTransmit.android_view_View_post(publishView, new Runnable() { // from class: X.0krN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1339850krU.LJ(c1339850krU.e);
                    C1339850krU.LJ(c1339850krU.h);
                }
            });
        }
    }

    @Override // X.C2210251BVs, X.C1BUV
    public final void LJJIJL(String selectedTab, boolean z) {
        boolean z2;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        super.LJJIJL(selectedTab, z);
        SmartImageView smartImageView = this.j;
        if (smartImageView == null) {
            return;
        }
        Activity activity = ViewUtils.getActivity(smartImageView);
        if (activity instanceof FragmentActivity) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) activity);
            if (Intrinsics.areEqual(abstractC21647719h2LIZ.j, "HOME") && (abstractC21647719h2LIZ.Yk1() instanceof InterfaceC2209291BSa) && Intrinsics.areEqual(abstractC21647719h2LIZ.bl1(), "homepage_hot_container")) {
                z2 = true;
            } else {
                z2 = false;
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            } else {
                strCurrentShowTab = null;
            }
            if (z2 && Intrinsics.areEqual(strCurrentShowTab, "homepage_square")) {
                LJJJI(false);
            }
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void LIZJ(int i, String str, boolean z) {
        this.n.LIZJ(i, str, z);
    }

    @Override // X.InterfaceC1339050kqC
    public final void LJJ(C2226908hE c2226908hE, final String str, final MvInfo mvInfo) {
        String str2;
        ViewUtils.LJIILJJIL(true, this.j);
        CircleOptions circleOptionsBuild = null;
        if (mvInfo != null && (str2 = mvInfo.id) != null && !StringsKt__StringsKt.isBlank(str2) && mvInfo != null && Integer.valueOf(mvInfo.mvType) != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builderNewBuilder.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            circleOptionsBuild = builderNewBuilder.build();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.circle(circleOptionsBuild);
        lightenImageRequestBuilderLoad.into(this.j);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0kr4
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.LJJIL(false);
                C788130Up6.LIZ.getClass();
                InterfaceC1232240i3v interfaceC1232240i3v = (InterfaceC1232240i3v) C788130Up6.LJI(InterfaceC1232240i3v.class, "PublishStickerViewAbility");
                if (interfaceC1232240i3v != null) {
                    interfaceC1232240i3v.Qf0(false, "imageLoadFailed", str, mvInfo);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x007a A[PHI: r6 r8
              0x007a: PHI (r6v4 X.0kr3) = (r6v3 X.0kr3), (r6v5 X.0kr3), (r6v5 X.0kr3) binds: [B:67:0x00d9, B:24:0x0049, B:41:0x0079] A[DONT_GENERATE, DONT_INLINE]
              0x007a: PHI (r8v5 boolean) = (r8v4 boolean), (r8v6 boolean), (r8v7 boolean) binds: [B:67:0x00d9, B:24:0x0049, B:41:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onComplete(android.net.Uri r10, android.view.View r11, com.bytedance.lighten.core.ImageInfo r12, android.graphics.drawable.Animatable r13) {
                /*
                    r9 = this;
                    java.lang.String r0 = "uri"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    if (r11 == 0) goto La6
                    android.app.Activity r1 = com.ss.android.ugc.aweme.base.utils.ViewUtils.getActivity(r11)
                    java.lang.String r0 = "getActivity(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto La6
                    androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                    X.19dg r0 = X.C0M4G.LIZ(r1)
                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.i
                    r4 = 1
                    r3 = 0
                    r2 = 0
                    if (r5 == 0) goto Ldb
                    com.ss.ugc.aweme.EffectGuideStruct r6 = r5.effectGuideV2
                    if (r6 == 0) goto Lba
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.icon
                    if (r0 == 0) goto Lba
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.icon
                    if (r0 == 0) goto Lba
                    java.util.List r0 = r0.getUrlList()
                    if (r0 == 0) goto Lba
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.icon
                    if (r0 == 0) goto Lba
                    java.util.List r1 = r0.getUrlList()
                    if (r1 == 0) goto Lba
                    java.lang.String r0 = r10.toString()
                    boolean r0 = r1.contains(r0)
                    if (r0 != r4) goto Lba
                    r8 = 1
                L48:
                    r6 = r3
                L49:
                    if (r8 != 0) goto L7a
                    java.util.List<com.ss.ugc.aweme.MvInfo> r0 = r5.mvInfo
                    if (r0 == 0) goto L7f
                    java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    com.ss.ugc.aweme.MvInfo r1 = (com.ss.ugc.aweme.MvInfo) r1
                    if (r1 == 0) goto L7f
                    boolean r0 = r1.enableAlienation
                    if (r0 != r4) goto L7f
                    java.lang.String r0 = r1.id
                    if (r0 == 0) goto L7f
                    boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                    if (r0 != 0) goto L7f
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r1.iconUrl
                    if (r0 == 0) goto L7f
                    java.util.List r1 = r0.getUrlList()
                    if (r1 == 0) goto L7f
                    java.lang.String r0 = r10.toString()
                    boolean r0 = r1.contains(r0)
                    if (r0 != r4) goto L7f
                    r8 = 1
                L7a:
                    r0 = 8
                    r11.setVisibility(r0)
                L7f:
                    X.0Up6 r0 = X.C788130Up6.LIZ
                    java.lang.Class<X.0i3v> r1 = X.InterfaceC1232240i3v.class
                    r0.getClass()
                    java.lang.String r0 = "PublishStickerViewAbility"
                    com.ss.android.ugc.aweme.ability.interf.IAbility r7 = X.C788130Up6.LJI(r1, r0)
                    X.0i3v r7 = (X.InterfaceC1232240i3v) r7
                    if (r8 == 0) goto La9
                    com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton r8 = r9.LIZIZ
                    java.lang.String r2 = r2
                    com.ss.ugc.aweme.MvInfo r1 = r3
                    if (r6 == 0) goto La7
                    java.lang.String r0 = r6.LIZIZ
                L9a:
                    r8.LJJJIL(r2, r1, r0, r5)
                    if (r7 == 0) goto La6
                    java.lang.String r1 = r2
                    com.ss.ugc.aweme.MvInfo r0 = r3
                    r7.Qf0(r4, r3, r1, r0)
                La6:
                    return
                La7:
                    r0 = r3
                    goto L9a
                La9:
                    com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton r0 = r9.LIZIZ
                    r0.LJJIL(r2)
                    if (r7 == 0) goto La6
                    java.lang.String r3 = r2
                    com.ss.ugc.aweme.MvInfo r1 = r3
                    java.lang.String r0 = "awemeNotMatch"
                    r7.Qf0(r2, r0, r3, r1)
                    return
                Lba:
                    r8 = 0
                    if (r6 != 0) goto L48
                    com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton r0 = r9.LIZIZ
                    X.0kr3 r6 = r0.LJJIZ(r5)
                    if (r6 == 0) goto L49
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.LIZ
                    if (r0 == 0) goto L49
                    java.util.List r1 = r0.getUrlList()
                    if (r1 == 0) goto L49
                    java.lang.String r0 = r10.toString()
                    boolean r0 = r1.contains(r0)
                    if (r0 != r4) goto L49
                    r8 = 1
                    goto L7a
                Ldb:
                    r6 = r3
                    r8 = 0
                    goto L7f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1339590kr4.onComplete(android.net.Uri, android.view.View, com.bytedance.lighten.core.ImageInfo, android.graphics.drawable.Animatable):void");
            }
        });
    }

    public final void LJJJIL(final String str, final MvInfo mvInfo, final String str2, final Aweme aweme) {
        String str3;
        if (mvInfo != null) {
            str3 = mvInfo.id;
        } else {
            str3 = null;
        }
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            this.j.setContentDescription(getContext().getString(R.string.__res_0x7f118ac0));
        } else {
            this.j.setContentDescription(getContext().getString(R.string.__res_0x7f11860d));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new DebounceOnClickListener() { // from class: X.0kqF
            public final /* synthetic */ String a = null;

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                if (!TextUtils.isEmpty(this.a)) {
                    LegacyCommercializeServiceImpl.LIZ().LJIIIZ().startAdsAppActivity(this.b.getContext(), this.a, "");
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    SmartRouter.buildRoute(this.b.getContext(), str2).open();
                    return;
                }
                InterfaceC1339060kqD interfaceC1339060kqD = this.b.l;
                if (interfaceC1339060kqD != null) {
                    Intrinsics.checkNotNull(interfaceC1339060kqD);
                    interfaceC1339060kqD.LIZ(str, mvInfo);
                }
            }
        });
        final View publishView = getPublishView();
        if (this.j.getVisibility() != 0) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(publishView, "scaleX", 1.0f, 1.2f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(publishView, "scaleY", 1.0f, 1.2f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(publishView, "alpha", 1.0f, 0.0f);
            animatorSet.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.04XX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = publishView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = publishView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }
            });
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.j, "scaleX", 0.5f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.j, "scaleY", 0.5f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.j, "alpha", 0.0f, 1.0f);
            animatorSet2.setDuration(250L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0kqG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.j.setVisibility(0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC1339070kqE interfaceC1339070kqE = this.a.f13112m;
                    if (interfaceC1339070kqE != null) {
                        Intrinsics.checkNotNull(interfaceC1339070kqE);
                        interfaceC1339070kqE.LIZ(str, mvInfo, aweme);
                    }
                    this.a.j.setVisibility(0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC1339070kqE interfaceC1339070kqE = this.a.f13112m;
                    if (interfaceC1339070kqE != null) {
                        Intrinsics.checkNotNull(interfaceC1339070kqE);
                        interfaceC1339070kqE.LIZ(str, mvInfo, aweme);
                    }
                }
            });
            animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            int size = ((ArrayList) this.o).size();
            for (int i = 0; i < size; i++) {
                Animator animator = (Animator) ((ArrayList) this.o).get(i);
                if (animator != null) {
                    animator.cancel();
                }
            }
            animatorSet.start();
            animatorSet2.start();
            ((ArrayList) this.o).clear();
            ((ArrayList) this.o).add(animatorSet);
            ((ArrayList) this.o).add(animatorSet2);
        }
    }
}
