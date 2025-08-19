package com.ss.android.ugc.aweme.live_ad.landing_page;

import X.C1298040jm3;
import X.C1508580pFd;
import X.C19EH;
import X.C19EV;
import X.C19EY;
import X.C19FI;
import X.C19FV;
import X.C19FW;
import X.C19GH;
import X.C19HH;
import X.C21546919Ea;
import X.C284260AyL;
import X.C928880aAd;
import X.InterfaceC1551000qM3;
import X.ViewOnTouchListenerC1550940qLx;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.common.view.LiveAdLandscapeLandingPageDialog;
import com.ss.android.ugc.aweme.live_ad.landing_page.LiveAdPlayableLandingPageDialogFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RifleLiveAdLandscapeDialogFragment extends AppCompatDialogFragment implements C19FW, InterfaceC1551000qM3, SceneInterface {
    public final Lazy bgWithRadius$delegate;
    public LiveAdLandscapeLandingPageDialog dialog;
    public final String gamePromoteDetailSchema;
    public C19EV liveWindowSessionHolder;
    public final Handler mHandler;
    public ViewGroup rootView;
    public final Runnable rotateLiveRoomRunnable;
    public final Runnable showPlayableLandingRunnable;
    public int touchSlop;
    public C19HH webViewHolder;
    public final Lazy closeViewBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 417));
    public final Lazy detailAreaLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 418));
    public final Lazy mPlayableDBtnLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 420));
    public final Lazy mPlayableBtnAction$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 419));
    public final Lazy webViewContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 422));
    public final Lazy mLandingPageDialog$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(714));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live_ad/landing_page/RifleLiveAdLandscapeDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RifleLiveAdLandscapeDialogFragment";
    }

    public void show() {
    }

    public Bundle getParams() {
        return getArguments();
    }

    private final GradientDrawable getBgWithRadius() {
        return (GradientDrawable) this.bgWithRadius$delegate.getValue();
    }

    private final ImageView getCloseViewBtn() {
        return (ImageView) this.closeViewBtn$delegate.getValue();
    }

    private final LinearLayout getDetailAreaLayout() {
        return (LinearLayout) this.detailAreaLayout$delegate.getValue();
    }

    private final TextView getMPlayableBtnAction() {
        return (TextView) this.mPlayableBtnAction$delegate.getValue();
    }

    private final LinearLayout getMPlayableDBtnLayout() {
        return (LinearLayout) this.mPlayableDBtnLayout$delegate.getValue();
    }

    private final boolean getNeedShowDetailArea() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        return arguments.getBoolean("show_detail_area_enable", false);
    }

    private final FrameLayout getWebViewContainer() {
        return (FrameLayout) this.webViewContainer$delegate.getValue();
    }

    public void dismissPage() {
        if (C1298040jm3.LIZ(getParams())) {
            return;
        }
        dismissAllowingStateLoss();
    }

    public final LiveAdPlayableLandingPageDialogFragment getMLandingPageDialog() {
        return (LiveAdPlayableLandingPageDialogFragment) this.mLandingPageDialog$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C19EY.LIZ = null;
        C19FV.LIZ = null;
        C19FV.LIZIZ = null;
        C19FV.LIZJ = null;
    }

    private final void initHolders() {
        C19EV liveWindowSessionHolder;
        C19FI c19fi = C928880aAd.LIZ.LIZ;
        if (c19fi != null && (liveWindowSessionHolder = c19fi.getLiveWindowSessionHolder()) != null) {
            this.liveWindowSessionHolder = liveWindowSessionHolder;
            return;
        }
        throw new IllegalArgumentException("empty live window session holder");
    }

    private final boolean isFromGamePromote() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("open_from");
        } else {
            string = null;
        }
        return TextUtils.equals("game_promote", string);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C19HH c19hh = this.webViewHolder;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        c19hh.onHide();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C19HH c19hh = this.webViewHolder;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        c19hh.onShow();
    }

    private final void initWebView() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCloseViewBtn(), new ACListenerS40S0100000_2(this, 3062));
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        viewGroup.setBackground(getBgWithRadius());
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final Uri getOpenDetailSchema() throws JSONException {
        String string;
        Uri.Builder builderBuildUpon = Uri.parse(this.gamePromoteDetailSchema).buildUpon();
        Bundle params = getParams();
        if (params != null) {
            string = params.getString("game_id");
        } else {
            string = null;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("game_id", string).appendQueryParameter("enter_from", "orange_detail_page");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("previous_page", "orange_activity");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("view_detail");
        jSONObject2.put("previous_module", jSONArray);
        jSONObject.put("route", jSONObject2);
        Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("report_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public RifleLiveAdLandscapeDialogFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RifleLiveAdLandscapeDialogFragment_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.bgWithRadius$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 416));
        this.gamePromoteDetailSchema = "sslocal://webcast_gamecp_audience_detail";
        this.rotateLiveRoomRunnable = new Runnable() { // from class: X.19Fi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() != null && this.a.getFragmentManager() != null) {
                    LiveAdOuterService.LJIIL().LJ();
                }
            }
        };
        this.showPlayableLandingRunnable = new Runnable() { // from class: X.05pu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() != null && this.a.getFragmentManager() != null) {
                    Bundle arguments = this.a.getArguments();
                    if (arguments != null) {
                        arguments.putBoolean("full_screen", true);
                    }
                    this.a.getMLandingPageDialog().setArguments(this.a.getArguments());
                    LiveAdPlayableLandingPageDialogFragment mLandingPageDialog = this.a.getMLandingPageDialog();
                    FragmentManager fragmentManager = this.a.getFragmentManager();
                    Intrinsics.checkNotNull(fragmentManager);
                    mLandingPageDialog.show(fragmentManager, "live_playable_landing_page");
                    FragmentManager fragmentManager2 = this.a.getFragmentManager();
                    if (fragmentManager2 != null) {
                        fragmentManager2.executePendingTransactions();
                    }
                    this.a.dismissAllowingStateLoss();
                }
            }
        };
    }

    private final void initDialog() {
        boolean z;
        float f;
        float f2;
        WindowManager.LayoutParams attributes;
        Context context = getContext();
        if (UIUtils.getScreenWidth(context) / UIUtils.getScreenHeight(context) < 0.5625d) {
            z = true;
        } else {
            z = false;
        }
        if (isFromGamePromote()) {
            f = 393.0f;
        } else if (z) {
            f = 395.0f;
        } else {
            f = 360.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), f);
        ViewGroup viewGroup = this.rootView;
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new ViewGroup.LayoutParams(iDip2Px, UIUtils.getScreenHeight(getContext())));
        C19HH c19hh = this.webViewHolder;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        c19hh.setSize(iDip2Px, UIUtils.getScreenHeight(getContext()));
        boolean zLIZ = C1298040jm3.LIZ(getParams());
        if (z) {
            f2 = 34.0f;
        } else {
            f2 = 16.0f;
        }
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), f2);
        if (zLIZ) {
            getWebViewContainer().setPadding(16, 0, iDip2Px2, 0);
        } else {
            ViewGroup viewGroup2 = this.rootView;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup2 = null;
            }
            viewGroup2.setPadding(16, 0, iDip2Px2, 0);
        }
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog2 = new LiveAdLandscapeLandingPageDialog(getContext(), R.style.__res_0x7f1204b3);
        this.dialog = liveAdLandscapeLandingPageDialog2;
        ViewGroup viewGroup3 = this.rootView;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        liveAdLandscapeLandingPageDialog2.setContentView(viewGroup3);
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog3 = this.dialog;
        if (liveAdLandscapeLandingPageDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            liveAdLandscapeLandingPageDialog3 = null;
        }
        Window window = liveAdLandscapeLandingPageDialog3.getWindow();
        if (window != null) {
            attributes = window.getAttributes();
        } else {
            attributes = null;
        }
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog4 = this.dialog;
        if (liveAdLandscapeLandingPageDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            liveAdLandscapeLandingPageDialog = liveAdLandscapeLandingPageDialog4;
        }
        Window window2 = liveAdLandscapeLandingPageDialog.getWindow();
        if (window2 != null) {
            window2.setLayout(iDip2Px, -1);
        }
        if (attributes != null) {
            attributes.gravity = 8388693;
        }
        if (isFromGamePromote() && attributes != null) {
            attributes.type = 1000;
        }
    }

    private final void logStarAtlasLandingPageShow() throws JSONException {
        Serializable serializable;
        HashMap map;
        Bundle params = getParams();
        if (params != null && params.getSerializable("dygame_info") != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle params2 = getParams();
            String string = null;
            if (params2 != null) {
                serializable = params2.getSerializable("dygame_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Bundle params3 = getParams();
            if (params3 != null) {
                string = params3.getString("route");
            }
            linkedHashMap.put("route", string);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_page", "orange_activity");
            jSONObject.put("current_module", "");
            linkedHashMap.put("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            linkedHashMap.put("module_name", "view_detail");
            linkedHashMap.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_show", linkedHashMap, "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandscapeDialogFragment", "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandscapeDialogFragment", "logStarAtlasLandingPageShow", "()V", "0");
        }
    }

    public final void logStarAtlasLandingPageClick() {
        Serializable serializable;
        HashMap map;
        Bundle params = getParams();
        if (params != null && params.getSerializable("dygame_info") != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle params2 = getParams();
            String string = null;
            if (params2 != null) {
                serializable = params2.getSerializable("dygame_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Bundle params3 = getParams();
            if (params3 != null) {
                string = params3.getString("route");
            }
            linkedHashMap.put("route", string);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_page", "orange_activity");
            jSONObject.put("current_module", "");
            linkedHashMap.put("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            linkedHashMap.put("module_name", "view_detail");
            linkedHashMap.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_click", linkedHashMap, "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandscapeDialogFragment", "com.ss.android.ugc.aweme.live_ad.landing_page.RifleLiveAdLandscapeDialogFragment", "logStarAtlasLandingPageClick", "()V", "0");
        }
    }

    @Override // X.C19FW
    public void setParams(Bundle bundle) {
        setArguments(bundle);
    }

    @Override // X.InterfaceC1551000qM3
    public void onClickPlayable(JSONObject jsParams) {
        Intrinsics.checkNotNullParameter(jsParams, "jsParams");
        handlePlayableLanding(getParams());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C21546919Ea.LIZ--;
    }

    public final void handlePlayableLanding(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        C19EH.LIZ(bundle, "playable_card", "otherclick");
        fitPlayableLoading(bundle);
        C19EV c19ev = this.liveWindowSessionHolder;
        if (c19ev != null) {
            c19ev.LIZIZ();
        }
        this.mHandler.postDelayed(this.rotateLiveRoomRunnable, 1500L);
        this.mHandler.postDelayed(this.showPlayableLandingRunnable, 1800L);
    }

    private final void fitPlayableLoading(Bundle bundle) throws JSONException {
        WindowManager.LayoutParams attributes;
        SimpleDraweeView simpleDraweeView;
        if (getContext() == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        C284260AyL c284260AyL = new C284260AyL(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c284260AyL, new ViewGroup.LayoutParams(UIUtils.getScreenWidth(getContext()), UIUtils.getScreenHeight(getContext())));
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog = null;
        if (bundle != null) {
            String string = bundle.getString("playable_name");
            String string2 = bundle.getString("playable_icon");
            if (string != null) {
                ((TextView) c284260AyL.LIZ(R.id.tjp)).setText(string);
            }
            if (string2 != null && (simpleDraweeView = (SimpleDraweeView) c284260AyL.LIZ(R.id._14_res_0x7f0a04b7)) != null) {
                simpleDraweeView.setImageURI(string2);
            }
        }
        View viewLIZ = c284260AyL.LIZ(R.id._13_res_0x7f0a04b6);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(0);
        }
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog2 = this.dialog;
        if (liveAdLandscapeLandingPageDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            liveAdLandscapeLandingPageDialog2 = null;
        }
        liveAdLandscapeLandingPageDialog2.setContentView(c284260AyL);
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog3 = this.dialog;
        if (liveAdLandscapeLandingPageDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            liveAdLandscapeLandingPageDialog3 = null;
        }
        Window window = liveAdLandscapeLandingPageDialog3.getWindow();
        if (window != null) {
            attributes = window.getAttributes();
        } else {
            attributes = null;
        }
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog4 = this.dialog;
        if (liveAdLandscapeLandingPageDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            liveAdLandscapeLandingPageDialog4 = null;
        }
        Window window2 = liveAdLandscapeLandingPageDialog4.getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog5 = this.dialog;
        if (liveAdLandscapeLandingPageDialog5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            liveAdLandscapeLandingPageDialog = liveAdLandscapeLandingPageDialog5;
        }
        Window window3 = liveAdLandscapeLandingPageDialog.getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawableResource(R.drawable.__res_0x7f0842dc);
        }
        if (attributes != null) {
            attributes.gravity = 8388693;
        }
        c284260AyL.b.postDelayed(c284260AyL.c, 640L);
        c284260AyL.b.postDelayed(c284260AyL.d, 940L);
        c284260AyL.b.postDelayed(c284260AyL.e, 1540L);
        C19EH.LIZ(bundle, "playable_background", "othershow");
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) throws JSONException {
        int i;
        String string;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("pre_render_key")) != null) {
            Intrinsics.areEqual(string, (Object) null);
        }
        boolean zLIZ = C1298040jm3.LIZ(getParams());
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        Intrinsics.checkNotNull(iAdContainerServiceLIZIZ);
        Bundle arguments2 = getArguments();
        if (arguments2 == null) {
            arguments2 = new Bundle();
        }
        int i2 = 0;
        ViewOnTouchListenerC1550940qLx viewOnTouchListenerC1550940qLxLJIIZILJ = iAdContainerServiceLIZIZ.LJIIZILJ(context, arguments2, false, new C1508580pFd(new WeakReference(context)));
        this.webViewHolder = viewOnTouchListenerC1550940qLxLJIIZILJ;
        if (viewOnTouchListenerC1550940qLxLJIIZILJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            viewOnTouchListenerC1550940qLxLJIIZILJ = null;
        }
        ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(this, 421);
        viewOnTouchListenerC1550940qLxLJIIZILJ.getClass();
        viewOnTouchListenerC1550940qLxLJIIZILJ.u = aLambdaS875S0100000_44;
        C19HH c19hh = this.webViewHolder;
        if (c19hh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh = null;
        }
        c19hh.LIZLLL(this);
        C19HH c19hh2 = this.webViewHolder;
        if (c19hh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh2 = null;
        }
        this.rootView = c19hh2.LJI();
        C19HH c19hh3 = this.webViewHolder;
        if (c19hh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh3 = null;
        }
        ViewGroup viewGroup = this.rootView;
        if (zLIZ) {
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup = null;
            }
            i = R.id.o0g;
        } else {
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup = null;
            }
            i = R.id.oz_;
        }
        c19hh3.LJFF((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i));
        LinearLayout detailAreaLayout = getDetailAreaLayout();
        if (!getNeedShowDetailArea()) {
            i2 = 8;
        }
        detailAreaLayout.setVisibility(i2);
        logStarAtlasLandingPageShow();
        if (getNeedShowDetailArea()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getDetailAreaLayout(), new ACListenerS16S0200000_2(this, context, 742));
        }
        initDialog();
        initHolders();
        initWebView();
        C19HH c19hh4 = this.webViewHolder;
        if (c19hh4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewHolder");
            c19hh4 = null;
        }
        c19hh4.load();
        fitPlayableBtn(zLIZ, getParams());
        adjustRifleContainerLayout(-1, -1);
        EventBusWrapper.post(new C19GH());
        LiveAdLandscapeLandingPageDialog liveAdLandscapeLandingPageDialog = this.dialog;
        if (liveAdLandscapeLandingPageDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            return null;
        }
        return liveAdLandscapeLandingPageDialog;
    }

    private final void adjustRifleContainerLayout(int i, int i2) {
        View rifleView;
        IRifleContainerViewHandler iRifleContainerViewHandler = C19EY.LIZ;
        if (iRifleContainerViewHandler != null && (rifleView = iRifleContainerViewHandler.getRifleView()) != null) {
            ViewGroup.LayoutParams layoutParams = rifleView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
            } else {
                layoutParams = new ViewGroup.LayoutParams(i, i2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rifleView, layoutParams);
            rifleView.requestLayout();
        }
    }

    private final void fitPlayableBtn(boolean z, Bundle bundle) throws JSONException {
        LinearLayout mPlayableDBtnLayout;
        String str;
        if (!z) {
            return;
        }
        getMPlayableDBtnLayout().setVisibility(0);
        if (SkinHelper.isBlack()) {
            mPlayableDBtnLayout = getMPlayableDBtnLayout();
            str = "#161823";
        } else {
            mPlayableDBtnLayout = getMPlayableDBtnLayout();
            str = "#FFFFFF";
        }
        mPlayableDBtnLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        C19EH.LIZ(bundle, "playable_card", "othershow");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMPlayableBtnAction(), new ACListenerS16S0200000_2(this, bundle, 741));
    }
}
