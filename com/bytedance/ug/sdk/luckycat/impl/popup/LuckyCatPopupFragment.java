package com.bytedance.ug.sdk.luckycat.impl.popup;

import O.O;
import X.C0WWY;
import X.C0WWZ;
import X.C1153000g07;
import X.C1156380g5Z;
import X.C1156650g60;
import X.C1156720g67;
import X.C1156740g69;
import X.C1157710g7i;
import X.C1160410gC4;
import X.InterfaceC1152050fya;
import X.InterfaceC1155450g44;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.popup.roundLayout.RoundFrameLayout;
import com.bytedance.ug.sdk.luckycat.impl.popup.utils.LuckyCatPopupConfig;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class LuckyCatPopupFragment extends DialogFragment implements InterfaceC1152050fya, DialogInterface.OnKeyListener, SceneInterface {
    public static final C1156740g69 Companion = new Object() { // from class: X.0g69
    };
    public HashMap _$_findViewCache;
    public C1156650g60 fakeLynxPopupContainer;
    public InterfaceC1155450g44 mLynxView;
    public RoundFrameLayout mLynxViewContainerView;
    public boolean mPageVisible;
    public RelativeLayout mRootView;
    public String url;
    public LuckyCatPopupConfig luckyCatPopupConfig = new LuckyCatPopupConfig();
    public String schema = "";

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1152050fya
    public boolean enableAutoRetry() {
        return false;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/popup/LuckyCatPopupFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LuckyCatPopupFragment";
    }

    @Override // X.InterfaceC1152050fya
    public boolean isTab() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public boolean isThisFragmentSelected() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // X.InterfaceC1152050fya
    public void onPageReady(boolean z) {
    }

    @Override // X.InterfaceC1152050fya
    public String getCurrentUrl() {
        return this.url;
    }

    @Override // X.InterfaceC1152050fya
    public boolean isPageVisible() {
        return this.mPageVisible;
    }

    @Override // X.InterfaceC1152050fya
    public Bundle getExtra() {
        return new Bundle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws JSONException, NoSuchMethodException, SecurityException {
        super.onPause();
        onPageInvisible();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        onPageVisible();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        playEnterAnimation();
    }

    private final void initView() throws JSONException {
        initLynxViewContainerView();
        initLynxView();
        initBackgroundColor();
    }

    @Override // X.InterfaceC1152050fya
    public String getContainerID() {
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null) {
            return c1156650g60.b;
        }
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public InterfaceC1155450g44 getLuckyCatView() {
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null) {
            return c1156650g60.e;
        }
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public String getSchema() {
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null) {
            return c1156650g60.k;
        }
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public C1157710g7i getViewPageHook() {
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null) {
            return c1156650g60.g;
        }
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public boolean isDebug() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return luckyCatConfigManager.isDebug();
    }

    private final void enterFromCenter() {
        RelativeLayout relativeLayout = this.mRootView;
        if (relativeLayout != null) {
            Animator animatorLIZ = new C1153000g07(relativeLayout).LIZ();
            animatorLIZ.setDuration(200L);
            animatorLIZ.start();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.View");
    }

    private final void initBackgroundColor() {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String maskColor;
        try {
            LuckyCatPopupConfig luckyCatPopupConfig = this.luckyCatPopupConfig;
            if (luckyCatPopupConfig == null || (maskColor = luckyCatPopupConfig.getMaskColor()) == null) {
                maskColor = "";
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(maskColor);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.po.luc5", "inbacol", "java/lang/Throwable", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        }
        RelativeLayout relativeLayout = this.mRootView;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        RoundFrameLayout roundFrameLayout = this.mLynxViewContainerView;
        if (roundFrameLayout != null) {
            roundFrameLayout.setMaskColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        RoundFrameLayout roundFrameLayout2 = this.mLynxViewContainerView;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    private final void onPageInvisible() throws JSONException {
        C1157710g7i c1157710g7i;
        C1160410gC4.LIZJ("LuckyCatDialogFragment", "onPageInvisible");
        this.mPageVisible = false;
        InterfaceC1155450g44 interfaceC1155450g44 = this.mLynxView;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.onHide();
            sendPageVisibleEvent(false);
        }
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null && (c1157710g7i = c1156650g60.g) != null) {
            c1157710g7i.LJIIL();
        }
        C1156650g60 c1156650g602 = this.fakeLynxPopupContainer;
        if (c1156650g602 != null) {
            c1156650g602.i = false;
            ILynxPopupCallback iLynxPopupCallback = c1156650g602.l;
            if (iLynxPopupCallback != null) {
                iLynxPopupCallback.onHide();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null) {
            InterfaceC1155450g44 interfaceC1155450g44 = c1156650g60.e;
            if (interfaceC1155450g44 != null) {
                interfaceC1155450g44.destroy();
            }
            C0WWY.LIZJ(c1156650g60);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                String str = c1156650g60.b;
                LuckyCatContainerIDManager.LIZ.remove(str);
                Map map = (Map) ((LinkedHashMap) LuckyCatContainerIDManager.LIZIZ).get(activity.toString());
                if (map != null) {
                    map.remove(str);
                }
            }
        }
    }

    public final void sendBackKeyPressedEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("from", "lynx");
        jSONObject.putOpt("data", jSONObject2);
        jSONObject.put("msg", "success");
        InterfaceC1155450g44 interfaceC1155450g44 = this.mLynxView;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.sendEvent("luckycatOnBackKeyPressed", jSONObject);
        }
    }

    private final void enterFromBottom() {
        RoundFrameLayout roundFrameLayout;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        int popupWindowHeight = getPopupWindowHeight(getContext());
        if (this.mRootView != null && (roundFrameLayout = this.mLynxViewContainerView) != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(roundFrameLayout, "translationY", popupWindowHeight, 0.0f);
            Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "ObjectAnimator.ofFloat(m…ndowHeight.toFloat(), 0f)");
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat);
            RelativeLayout relativeLayout = this.mRootView;
            if (relativeLayout != null) {
                listMutableListOf.add(new C1153000g07(relativeLayout).LIZ());
                animatorSet.playTogether(listMutableListOf);
                animatorSet.start();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
    }

    private final void enterFromRight() {
        RoundFrameLayout roundFrameLayout;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        int popupWindowWidth = getPopupWindowWidth(luckyCatConfigManager.getAppContext());
        if (this.mRootView != null && (roundFrameLayout = this.mLynxViewContainerView) != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(roundFrameLayout, "translationX", popupWindowWidth, 0.0f);
            Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "ObjectAnimator.ofFloat(m…indowWidth.toFloat(), 0f)");
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat);
            RelativeLayout relativeLayout = this.mRootView;
            if (relativeLayout != null) {
                listMutableListOf.add(new C1153000g07(relativeLayout).LIZ());
                animatorSet.playTogether(listMutableListOf);
                animatorSet.start();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
    }

    private final void onPageVisible() throws JSONException {
        PageInfo pageInfo;
        C1160410gC4.LIZJ("LuckyCatDialogFragment", "onPageVisible");
        this.mPageVisible = true;
        InterfaceC1155450g44 interfaceC1155450g44 = this.mLynxView;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.onShow();
            sendPageVisibleEvent(true);
        }
        String containerID = getContainerID();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set current visible container id ");
        sb.append(containerID);
        StringBuilderCache.release(sb);
        LuckyCatContainerIDManager.LIZJ = containerID;
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null) {
            C1157710g7i c1157710g7i = c1156650g60.g;
            if (c1157710g7i != null && (pageInfo = c1157710g7i.c) != null) {
                pageInfo.LJII = true;
            }
            c1156650g60.i = true;
            ILynxPopupCallback iLynxPopupCallback = c1156650g60.l;
            if (iLynxPopupCallback != null) {
                iLynxPopupCallback.onShow();
            }
        }
    }

    private final void playEnterAnimation() {
        String popupEnterType;
        LuckyCatPopupConfig luckyCatPopupConfig = this.luckyCatPopupConfig;
        if (luckyCatPopupConfig != null) {
            popupEnterType = luckyCatPopupConfig.getPopupEnterType();
        } else {
            popupEnterType = null;
        }
        if (TextUtils.isEmpty(popupEnterType)) {
            enterFromCenter();
        }
        if (popupEnterType != null) {
            int iHashCode = popupEnterType.hashCode();
            if (iHashCode != -1383228885) {
                if (iHashCode != -1364013995) {
                    if (iHashCode == 108511772 && popupEnterType.equals("right")) {
                        enterFromRight();
                        return;
                    }
                    return;
                }
                if (!popupEnterType.equals("center")) {
                    return;
                }
                enterFromCenter();
                return;
            }
            if (!popupEnterType.equals("bottom")) {
                return;
            }
            enterFromBottom();
        }
    }

    private final void initData() {
        Serializable serializable;
        String string;
        C1156650g60 c1156650g60;
        if (this.fakeLynxPopupContainer == null) {
            try {
                dismissAllowingStateLoss();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.po.luc5", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            C1160410gC4.LIZIZ("LuckyCatDialogFragment", "close dismissAllowingStateLoss when fakeLynxPopupContainer is null");
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_popup_recovery", new JSONObject());
            return;
        }
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("popup_config");
        } else {
            serializable = null;
        }
        if (serializable instanceof LuckyCatPopupConfig) {
            this.luckyCatPopupConfig = (LuckyCatPopupConfig) serializable;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("schema", "");
        } else {
            string = null;
        }
        this.schema = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("url", "");
        }
        this.url = string2;
        C1160410gC4.LIZJ("LuckyCatDialogFragment", O.C("initData : schema = ", this.schema, ", url = ", this.url));
        if ((TextUtils.isEmpty(this.schema) || TextUtils.isEmpty(this.url)) && (c1156650g60 = this.fakeLynxPopupContainer) != null) {
            c1156650g60.close(CloseType.CLOSE_BY_ERROR);
        }
    }

    private final void initLynxView() throws JSONException {
        C1156650g60 c1156650g60;
        InterfaceC1155450g44 interfaceC1155450g44;
        View realView;
        ViewTreeObserver viewTreeObserver;
        FragmentActivity activity;
        C1156650g60 c1156650g602;
        RoundFrameLayout roundFrameLayout = this.mLynxViewContainerView;
        if ((roundFrameLayout instanceof FrameLayout) && roundFrameLayout != null && (c1156650g60 = this.fakeLynxPopupContainer) != null && (interfaceC1155450g44 = c1156650g60.e) != null) {
            this.mLynxView = interfaceC1155450g44;
            roundFrameLayout.addView(interfaceC1155450g44.getRealView(), new FrameLayout.LayoutParams(-1, -1));
            if (!this.luckyCatPopupConfig.isPreload() && (c1156650g602 = this.fakeLynxPopupContainer) != null) {
                c1156650g602.loadUrl(PageLoadReason.NEW_PAGE);
            }
            C1156650g60 c1156650g603 = this.fakeLynxPopupContainer;
            if (c1156650g603 != null && (activity = getActivity()) != null) {
                String str = c1156650g603.b;
                LuckyCatContainerIDManager.LIZ.put(str, new WeakReference<>(c1156650g603));
                Map<String, Map<String, WeakReference<InterfaceC1152050fya>>> map = LuckyCatContainerIDManager.LIZIZ;
                if (!map.containsKey(activity.toString())) {
                    map.put(activity.toString(), new LinkedHashMap());
                }
                Map map2 = (Map) ((LinkedHashMap) map).get(activity.toString());
                if (map2 != null) {
                    map2.put(str, new WeakReference(c1156650g603));
                }
            }
            C1156650g60 c1156650g604 = this.fakeLynxPopupContainer;
            if (c1156650g604 != null) {
                c1156650g604.a = this;
                C0WWZ c0wwz = new C0WWZ(new WeakReference(c1156650g604.j), new WeakReference(c1156650g604));
                if (C0WWY.LIZ(c1156650g604) == null) {
                    C0WWY.LIZ.push(c0wwz);
                }
            }
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0g65
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    float width;
                    View realView2;
                    ViewTreeObserver viewTreeObserver2;
                    View realView3;
                    View realView4;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Context context = this.a.getContext();
                    InterfaceC1155450g44 interfaceC1155450g442 = this.a.mLynxView;
                    float height = 0.0f;
                    if (interfaceC1155450g442 != null && (realView4 = interfaceC1155450g442.getRealView()) != null) {
                        width = realView4.getWidth();
                    } else {
                        width = 0.0f;
                    }
                    int iLJ = (int) C1156720g67.LJ(width, context);
                    Context context2 = this.a.getContext();
                    InterfaceC1155450g44 interfaceC1155450g443 = this.a.mLynxView;
                    if (interfaceC1155450g443 != null && (realView3 = interfaceC1155450g443.getRealView()) != null) {
                        height = realView3.getHeight();
                    }
                    int iLJ2 = (int) C1156720g67.LJ(height, context2);
                    linkedHashMap.put("lynxview_width", Integer.valueOf(iLJ));
                    linkedHashMap.put("lynxview_height", Integer.valueOf(iLJ2));
                    C1156650g60 c1156650g605 = this.a.fakeLynxPopupContainer;
                    if (c1156650g605 != null) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            CharSequence charSequence = (CharSequence) entry.getKey();
                            if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                                c1156650g605.f.put(entry.getKey(), entry.getValue());
                            }
                        }
                        InterfaceC1155450g44 interfaceC1155450g444 = c1156650g605.e;
                        if (interfaceC1155450g444 != null) {
                            interfaceC1155450g444.setGlobalProps(c1156650g605.f);
                        }
                    }
                    InterfaceC1155450g44 interfaceC1155450g445 = this.a.mLynxView;
                    if (interfaceC1155450g445 != null && (realView2 = interfaceC1155450g445.getRealView()) != null && (viewTreeObserver2 = realView2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            InterfaceC1155450g44 interfaceC1155450g442 = this.mLynxView;
            if (interfaceC1155450g442 != null && (realView = interfaceC1155450g442.getRealView()) != null && (viewTreeObserver = realView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, onPreDrawListener);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initLynxViewContainerView() {
        /*
            r7 = this;
            android.widget.RelativeLayout r1 = r7.mRootView
            r2 = 0
            if (r1 == 0) goto Lc2
            r0 = 2131396019(0x7f0a85b3, float:1.8412767E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.ug.sdk.luckycat.impl.popup.roundLayout.RoundFrameLayout r1 = (com.bytedance.ug.sdk.luckycat.impl.popup.roundLayout.RoundFrameLayout) r1
        Le:
            boolean r0 = r1 instanceof com.bytedance.ug.sdk.luckycat.impl.popup.roundLayout.RoundFrameLayout
            if (r0 == 0) goto L13
            r2 = r1
        L13:
            r7.mLynxViewContainerView = r2
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            android.content.Context r0 = r7.getContext()
            int r1 = r7.getPopupWindowWidth(r0)
            android.content.Context r0 = r7.getContext()
            int r0 = r7.getPopupWindowHeight(r0)
            r2.<init>(r1, r0)
            android.widget.RelativeLayout r0 = r7.mRootView
            if (r0 == 0) goto L31
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        L31:
            kotlin.Pair r1 = r7.getPopupSize()
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r6 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            int r3 = r7.getRadius(r6, r4)
            com.bytedance.ug.sdk.luckycat.impl.popup.roundLayout.RoundFrameLayout r1 = r7.mLynxViewContainerView
            if (r1 == 0) goto L5d
            com.bytedance.ug.sdk.luckycat.impl.popup.utils.LuckyCatPopupConfig r0 = r7.luckyCatPopupConfig
            java.lang.String r2 = r0.getPopupEnterType()
            X.0WhB r1 = r1.a
            float r0 = (float) r3
            r1.LIZ(r0, r2)
        L5d:
            com.bytedance.ug.sdk.luckycat.impl.popup.utils.LuckyCatPopupConfig r0 = r7.luckyCatPopupConfig
            boolean r0 = r0.getCloseByMask()
            if (r0 == 0) goto L73
            android.widget.RelativeLayout r2 = r7.mRootView
            if (r2 == 0) goto L73
            Y.ACListenerS43S0100000_6 r1 = new Y.ACListenerS43S0100000_6
            r0 = 350(0x15e, float:4.9E-43)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L73:
            android.widget.RelativeLayout$LayoutParams r5 = new android.widget.RelativeLayout$LayoutParams
            r5.<init>(r6, r4)
            com.bytedance.ug.sdk.luckycat.impl.popup.utils.LuckyCatPopupConfig r0 = r7.luckyCatPopupConfig
            java.lang.String r4 = r0.getPopupEnterType()
            r3 = 13
            r2 = 14
            if (r4 == 0) goto Lbb
            int r1 = r4.hashCode()
            r0 = -1383228885(0xffffffffad8d9a2b, float:-1.6098308E-11)
            if (r1 == r0) goto Laa
            r0 = 108511772(0x677c21c, float:4.6598146E-35)
            if (r1 != r0) goto Lbb
            java.lang.String r0 = "right"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lbb
            r0 = 11
            r5.addRule(r0)
            r5.addRule(r3)
        La2:
            com.bytedance.ug.sdk.luckycat.impl.popup.roundLayout.RoundFrameLayout r0 = r7.mLynxViewContainerView
            if (r0 == 0) goto La9
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r5)
        La9:
            return
        Laa:
            java.lang.String r0 = "bottom"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lbb
            r5.addRule(r2)
            r0 = 12
            r5.addRule(r0)
            goto La2
        Lbb:
            r5.addRule(r2)
            r5.addRule(r3)
            goto La2
        Lc2:
            r1 = r2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.popup.LuckyCatPopupFragment.initLynxViewContainerView():void");
    }

    private final Pair<Integer, Integer> getPopupSize() {
        boolean z;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        Context appContext = luckyCatConfigManager.getAppContext();
        if (appContext != null) {
            int popupWindowWidth = getPopupWindowWidth(appContext);
            int popupWindowHeight = getPopupWindowHeight(appContext);
            if (popupWindowWidth <= 0 && popupWindowHeight <= 0) {
                return new Pair<>(0, 0);
            }
            LuckyCatPopupConfig luckyCatPopupConfig = this.luckyCatPopupConfig;
            float fLIZ = C1156720g67.LIZ(appContext, luckyCatPopupConfig.getWidth());
            float fLIZ2 = C1156720g67.LIZ(appContext, luckyCatPopupConfig.getHeight());
            if (luckyCatPopupConfig.getWidth() == 0 && luckyCatPopupConfig.getHeight() == 0) {
                z = false;
            } else {
                z = true;
            }
            int widthPercent = luckyCatPopupConfig.getWidthPercent();
            if (1 <= widthPercent && 100 >= widthPercent && !z) {
                float f = 100;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt((popupWindowWidth * luckyCatPopupConfig.getWidthPercent()) / f);
                int heightPercent = luckyCatPopupConfig.getHeightPercent();
                if (1 <= heightPercent && 100 >= heightPercent) {
                    return new Pair<>(Integer.valueOf(iRoundToInt), Integer.valueOf(MathKt__MathJVMKt.roundToInt((popupWindowHeight * luckyCatPopupConfig.getHeightPercent()) / f)));
                }
                return new Pair<>(Integer.valueOf(iRoundToInt), Integer.valueOf(popupWindowHeight));
            }
            int heightPercent2 = luckyCatPopupConfig.getHeightPercent();
            if (1 <= heightPercent2 && 100 >= heightPercent2 && !z) {
                float f2 = popupWindowHeight;
                float f3 = 100;
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt((luckyCatPopupConfig.getHeightPercent() * f2) / f3);
                int widthPercent2 = luckyCatPopupConfig.getWidthPercent();
                if (1 <= widthPercent2 && 100 >= widthPercent2) {
                    return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt((f2 * luckyCatPopupConfig.getHeightPercent()) / f3)), Integer.valueOf(iRoundToInt2));
                }
                return new Pair<>(Integer.valueOf(popupWindowWidth), Integer.valueOf(iRoundToInt2));
            }
            if (fLIZ == 0.5f) {
                if (luckyCatPopupConfig.getAspectRatio() > 0) {
                    return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ2 / luckyCatPopupConfig.getAspectRatio())), Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ2)));
                }
                return new Pair<>(Integer.valueOf(popupWindowWidth), Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ2)));
            }
            float f4 = popupWindowWidth;
            if (fLIZ >= 1.0f) {
                if (fLIZ <= f4 && luckyCatPopupConfig.getAspectRatio() > 0) {
                    return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ)), Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ * luckyCatPopupConfig.getAspectRatio())));
                }
                if (fLIZ <= f4) {
                    float f5 = popupWindowHeight;
                    if (fLIZ2 >= 1.0f && fLIZ2 <= f5) {
                        return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ)), Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ2)));
                    }
                }
            }
            return new Pair<>(Integer.valueOf(popupWindowWidth), Integer.valueOf(popupWindowHeight));
        }
        return new Pair<>(0, 0);
    }

    public final void bindFakeLynxPopupContainer(C1156650g60 c1156650g60) {
        this.fakeLynxPopupContainer = c1156650g60;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    private final Animator.AnimatorListener createAnimatorListener(final Function0<Unit> function0) {
        return new Animator.AnimatorListener() { // from class: X.0g68
            public DelegateAnimatorListener _d_p;
            public boolean a;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (!this.a) {
                    function0.invoke();
                    this.a = true;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (!this.a) {
                    function0.invoke();
                    this.a = true;
                }
            }
        };
    }

    @Override // X.InterfaceC1152050fya
    public void loadUrl(PageLoadReason pageLoadReason) throws JSONException {
        C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
        if (c1156650g60 != null) {
            c1156650g60.loadUrl(pageLoadReason);
        }
    }

    private final int getPopupWindowHeight(Context context) {
        int screenHeight = getScreenHeight(context);
        if (screenHeight <= 0 || getStatusBarHeight(context) >= screenHeight) {
            return 0;
        }
        return screenHeight;
    }

    @Override // X.InterfaceC1152050fya
    public void close(CloseType closeType) {
        playExitAnimation(new ALambdaS833S0100000_2(this, 167));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        if (this.luckyCatPopupConfig.isUseDialogFullScreenStyle()) {
            setStyle(0, R.style.Theme.Black.NoTitleBar.Fullscreen);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkExpressionValueIsNotNull(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        return dialogOnCreateDialog;
    }

    private final void exitFromCenter(Function0<Unit> function0) {
        RelativeLayout relativeLayout = this.mRootView;
        if (relativeLayout != null) {
            Animator animatorLIZIZ = new C1153000g07(relativeLayout).LIZIZ();
            animatorLIZIZ.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, createAnimatorListener(function0));
            animatorLIZIZ.start();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.View");
    }

    private final int getPopupWindowWidth(Context context) {
        int iLIZJ;
        try {
            int[] screenSize = getScreenSize(context);
            if (screenSize != null) {
                iLIZJ = screenSize[0];
            } else {
                iLIZJ = C1156720g67.LIZJ(context);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.po.luc5", "gpopwiwid1", "java/lang/Throwable", ProfileManager.VERSION);
            iLIZJ = C1156720g67.LIZJ(context);
        }
        if (iLIZJ <= 0) {
            return C1156720g67.LIZJ(context);
        }
        return iLIZJ;
    }

    private final int getScreenHeight(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            int[] screenSize = getScreenSize(context);
            if (screenSize != null) {
                return screenSize[1];
            }
            return C1156720g67.LIZIZ(getContext());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.po.luc5", "gscrhe", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            return C1156720g67.LIZIZ(getContext());
        }
    }

    private final void sendPageVisibleEvent(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("from", "lynx_popup");
        jSONObject.putOpt("data", jSONObject2);
        jSONObject.put("msg", "success");
        InterfaceC1155450g44 interfaceC1155450g44 = this.mLynxView;
        if (interfaceC1155450g44 != null) {
            if (z) {
                str = "luckycatOnVisible";
            } else {
                str = "luckycatOnInvisible";
            }
            interfaceC1155450g44.sendEvent(str, jSONObject);
        }
    }

    private final void exitFromBottom(Function0<Unit> function0) {
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, createAnimatorListener(function0));
        animatorSet.setDuration(200L);
        if (this.mRootView != null && this.mLynxViewContainerView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mLynxViewContainerView, "translationY", 0.0f, getPopupWindowHeight(getContext()));
            Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "ObjectAnimator.ofFloat(m…upWindowHeight.toFloat())");
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat);
            RelativeLayout relativeLayout = this.mRootView;
            if (relativeLayout != null) {
                listMutableListOf.add(new C1153000g07(relativeLayout).LIZIZ());
                animatorSet.playTogether(listMutableListOf);
                animatorSet.start();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
    }

    private final void exitFromRight(Function0<Unit> function0) {
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, createAnimatorListener(function0));
        animatorSet.setDuration(200L);
        if (this.mRootView != null && this.mLynxViewContainerView != null) {
            Intrinsics.checkExpressionValueIsNotNull(LuckyCatConfigManager.getInstance(), "LuckyCatConfigManager.getInstance()");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mLynxViewContainerView, "translationX", 0.0f, getPopupWindowWidth(r1.getAppContext()));
            Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "ObjectAnimator.ofFloat(m…pupWindowWidth.toFloat())");
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat);
            RelativeLayout relativeLayout = this.mRootView;
            if (relativeLayout != null) {
                listMutableListOf.add(new C1153000g07(relativeLayout).LIZIZ());
                animatorSet.playTogether(listMutableListOf);
                animatorSet.start();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
    }

    private final void playExitAnimation(Function0<Unit> function0) {
        String popupExitType;
        LuckyCatPopupConfig luckyCatPopupConfig = this.luckyCatPopupConfig;
        if (luckyCatPopupConfig != null) {
            popupExitType = luckyCatPopupConfig.getPopupExitType();
        } else {
            popupExitType = null;
        }
        if (TextUtils.isEmpty(popupExitType)) {
            exitFromCenter(function0);
        }
        if (popupExitType != null) {
            int iHashCode = popupExitType.hashCode();
            if (iHashCode != -1383228885) {
                if (iHashCode != -1364013995) {
                    if (iHashCode == 108511772 && popupExitType.equals("right")) {
                        exitFromRight(function0);
                        return;
                    }
                    return;
                }
                if (!popupExitType.equals("center")) {
                    return;
                }
                exitFromCenter(function0);
                return;
            }
            if (!popupExitType.equals("bottom")) {
                return;
            }
            exitFromBottom(function0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        Window window3;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Window window4;
        Window window5;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window5 = dialog.getWindow()) != null) {
            window5.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window4 = dialog2.getWindow()) != null) {
            window4.setLayout(-1, -1);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window3 = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setPadding(0, 0, 0, 0);
        }
        Dialog dialog4 = getDialog();
        WindowManager.LayoutParams attributes = null;
        if (dialog4 != null && (window2 = dialog4.getWindow()) != null) {
            attributes = window2.getAttributes();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if (attributes != null) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            Dialog dialog5 = getDialog();
            if (dialog5 != null && (window = dialog5.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
            }
        }
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
        Dialog dialog6 = getDialog();
        if (dialog6 != null) {
            dialog6.setOnKeyListener(this);
        }
    }

    private final int[] getScreenSize(Context context) {
        Object obj;
        Display defaultDisplay;
        Object obj2;
        if (context == null) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            context = luckyCatConfigManager.getAppContext();
        }
        Object obj3 = null;
        if (context == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.po.luc5", "gscrsi", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
        }
        Object systemService = context.getSystemService("window");
        if (!(systemService instanceof WindowManager)) {
            systemService = null;
        }
        WindowManager windowManager = (WindowManager) systemService;
        if (windowManager != null) {
            defaultDisplay = windowManager.getDefaultDisplay();
        } else {
            defaultDisplay = null;
        }
        if (defaultDisplay == null) {
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            obj2 = new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        } else {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            obj2 = new int[]{point.x, point.y};
        }
        Result.m1866constructorimpl(obj2);
        obj = obj2;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            C1160410gC4.LIZIZ("LuckyCatDialogFragment", O.C("getScreenSize failed! reason: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (int[]) obj3;
    }

    private final int getStatusBarHeight(Context context) {
        Object objCreateFailure;
        if (context == null) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            context = luckyCatConfigManager.getAppContext();
        }
        Object obj = null;
        if (context == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.po.luc5", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context!!.applicationContext");
        Resources resources = applicationContext.getResources();
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
        if (numValueOf.intValue() > 0) {
            objCreateFailure = Integer.valueOf(resources.getDimensionPixelSize(numValueOf.intValue()));
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1160410gC4.LIZIZ("LuckyCatDialogFragment", O.C("getStatusBarHeight failed! reason: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    private final int getRadius(int i, int i2) {
        int radius = this.luckyCatPopupConfig.getRadius();
        if (radius <= 0) {
            return 0;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i / 2, i2 / 2);
        if (radius > iCoerceAtMost) {
            return iCoerceAtMost;
        }
        return radius;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d2357, viewGroup, false);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof RelativeLayout)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        this.mRootView = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        initView();
        return this.mRootView;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws JSONException {
        if (i == 4 && keyEvent != null && keyEvent.getAction() == 1) {
            C1160410gC4.LIZJ("LuckyCatDialogFragment", "KEYCODE_BACK and ACTION_UP");
            if (this.luckyCatPopupConfig.isBlockBackPress()) {
                sendBackKeyPressedEvent();
                return true;
            }
            C1156650g60 c1156650g60 = this.fakeLynxPopupContainer;
            if (c1156650g60 != null) {
                c1156650g60.close(CloseType.CLOSE_BY_BACK);
                return true;
            }
        }
        return false;
    }
}
