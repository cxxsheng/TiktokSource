package com.bytedance.minigame.merge.app.minigame.live.module.suffix.ui;

import X.C0XNL;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class GLiveRedeemDialog extends AbsGLiveBottomDialog implements View.OnClickListener {
    public static final Companion Companion = new Companion();
    public static final int K_TAG_INDEX = R.id.q0w;
    public final Context appCtx;
    public View mBtnLeft;
    public View mBtnRight;
    public String mCallFrom;
    public int mDialogHeight;
    public int mDialogWith;
    public ArrayList<GameAppInfo> mGameList;
    public boolean mIsLandscape;
    public DialogInterface.OnClickListener mOnClickListener;
    public final ConcurrentHashMap<String, Boolean> mShownMap;
    public final GameLiveServiceImpl service;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public static final class Companion {
        public final int getK_TAG_INDEX() {
            return GLiveRedeemDialog.K_TAG_INDEX;
        }

        public final GLiveRedeemDialog newInst(GameLiveServiceImpl service, String from) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(from, "from");
            Bundle bundle = new Bundle();
            bundle.putString("key_from", from);
            GLiveRedeemDialog gLiveRedeemDialog = new GLiveRedeemDialog(service, service.getAppContext().getApplicationContext());
            gLiveRedeemDialog.setArguments(bundle);
            return gLiveRedeemDialog;
        }
    }

    public final Context getAppCtx() {
        return this.appCtx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog
    public int[] getDialogSize() {
        return new int[]{this.mDialogWith, this.mDialogHeight};
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View view = this.mBtnLeft;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnLeft");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        View view2 = this.mBtnRight;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnRight");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
    }

    public final void setOnBtnListener(DialogInterface.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnClickListener = listener;
    }

    public final double getShownPer(View view) {
        if (view == null) {
            return 0.0d;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int i = rect.bottom - rect.top;
        int measuredHeight = view.getMeasuredHeight();
        if (measuredHeight == 0) {
            return 0.0d;
        }
        return i / (measuredHeight * 1.0d);
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String string;
        super.onCreate(bundle);
        this.mIsLandscape = this.service.getAppContext().getAppInfo().isLandScape();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("key_from", this.mCallFrom)) == null) {
            string = this.mCallFrom;
        }
        this.mCallFrom = string;
    }

    public void com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.qzr) {
            DialogInterface.OnClickListener onClickListener = this.mOnClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(getDialog(), -2);
                return;
            }
            return;
        }
        if (id == R.id.qzs) {
            DialogInterface.OnClickListener onClickListener2 = this.mOnClickListener;
            if (onClickListener2 == null) {
                return;
            }
            onClickListener2.onClick(getDialog(), -1);
            return;
        }
        if (id != R.id.q0k && id != R.id.q0n && id != R.id.q0q) {
            return;
        }
        Object tag = v.getTag(K_TAG_INDEX);
        if (!(tag instanceof Integer)) {
            return;
        }
        ArrayList<GameAppInfo> arrayList = this.mGameList;
        Number number = (Number) tag;
        if (number.intValue() < 0 || number.intValue() >= arrayList.size()) {
            return;
        }
        this.service.onJumping2Game(arrayList.get(number.intValue()));
        BdpPool.runOnAsyncIfMain(new ALambdaS285S0300000_11(this, (GLiveRedeemDialog) arrayList, (ArrayList<GameAppInfo>) tag, (Object) 17));
        dismissAllowingStateLoss();
    }

    private final void initDialogSize(View view) {
        int iDip2Px;
        int screenWidth = DevicesUtil.getScreenWidth(getAppContext());
        if (this.mIsLandscape) {
            iDip2Px = (int) UIUtils.dip2Px(getAppContext(), 375.0f);
            screenWidth = iDip2Px;
        } else {
            iDip2Px = -1;
        }
        this.mDialogWith = iDip2Px;
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q0t).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.weight = 0.0f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q0u);
        view.measure(View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int measuredHeight = view.getMeasuredHeight();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.measure(View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nonScrollH=");
        sb.append(measuredHeight);
        sb.append(",scrollH=");
        sb.append(measuredHeight2);
        AppBrandLogger.i("GLive.client.m.suffix.guide.dialog", StringBuilderCache.release(sb));
        int screenHeight = (int) (DevicesUtil.getScreenHeight(getAppContext()) * 0.75d);
        this.mDialogHeight = measuredHeight + measuredHeight2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("maxH=");
        sb2.append(screenHeight);
        sb2.append(", dialogH=");
        sb2.append(this.mDialogHeight);
        AppBrandLogger.i("GLive.client.m.suffix.guide.dialog", StringBuilderCache.release(sb2));
        if (this.mDialogHeight > screenHeight) {
            this.mDialogHeight = screenHeight;
        }
        layoutParams2.weight = 1.0f;
    }

    private final View initLiveData(View view) {
        ArrayList<String> redeemLiveData = this.service.getMGuideQuitHelper$minigame_ext_live_stream_release().getRedeemLiveData();
        if (redeemLiveData.size() != 4) {
            return null;
        }
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q0v)).inflate();
        int[][] iArr = {new int[]{R.id.q0b, R.id.q0f}, new int[]{R.id.q0c, R.id.q0g}, new int[]{R.id.q0d, R.id.q0h}, new int[]{R.id.q0e, R.id.q0i}};
        GradientDrawable gradientDrawableCreateRoundedBg = GLiveUIUtil.INSTANCE.createRoundedBg(167772160, new float[]{UIUtils.dip2Px(getAppContext(), 4.0f)});
        int size = redeemLiveData.size();
        for (int i = 0; i < size; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iArr[i][0]);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawableCreateRoundedBg);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr[i][1])).setText(redeemLiveData.get(i));
        }
        return viewInflate;
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GLiveRedeemDialog gLiveRedeemDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveRedeemDialog, view);
        } else {
            OperateMonitor.onClick(view, gLiveRedeemDialog.getClass().getName());
            com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveRedeemDialog, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLiveRedeemDialog(GameLiveServiceImpl service, Context appCtx) {
        super(appCtx);
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        this.service = service;
        this.appCtx = appCtx;
        this.mGameList = new ArrayList<>();
        this.mShownMap = new ConcurrentHashMap<>();
        this.mCallFrom = "";
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GLiveRedeemDialog gLiveRedeemDialog, View view) {
        String simpleName;
        gLiveRedeemDialog.com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(gLiveRedeemDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.suf4.ui.gli2", "com_bytedance_minigame_merge_app_minigame_live_module_suffix_ui_GLiveRedeemDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void initBottomPart(View view, BdpCustomUiConfig bdpCustomUiConfig) {
        float fDip2Px = UIUtils.dip2Px(getAppContext(), bdpCustomUiConfig.getBdpCustomRadiusConfig().getBtnCornerRadius());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qzr);
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        textView.setBackground(gLiveUIUtil.createRoundedBg(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getMglNegativeColor()), new float[]{fDip2Px}));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getMglNegativeTextColor()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById<Te…kListener(this)\n        }");
        this.mBtnLeft = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qzs);
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        textView2.setBackground(gLiveUIUtil.createRoundedBg(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getMglPositiveColor()), new float[]{fDip2Px}));
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getPositiveItemNegativeTextColor()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById<Te…kListener(this)\n        }");
        this.mBtnRight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qzp).setVisibility(8);
    }

    private final boolean initGameList(View view, BdpCustomUiConfig bdpCustomUiConfig, boolean z) {
        float f;
        int size;
        float f2;
        if (!Intrinsics.areEqual("leave_game", this.mCallFrom)) {
            return false;
        }
        final ArrayList<GameAppInfo> redeemGameList = this.service.getMGuideQuitHelper$minigame_ext_live_stream_release().getRedeemGameList();
        if (redeemGameList.isEmpty()) {
            return false;
        }
        this.mGameList = redeemGameList;
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q0w)).inflate();
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q0s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById<View>(R.id.…g_live_redeem_list_title)");
        Context context = viewInflate.getContext();
        if (this.mIsLandscape && z) {
            f = 4.0f;
        } else {
            f = 16.0f;
        }
        gLiveUIUtil.setMarginVertical(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0.0f, UIUtils.dip2Px(context, f));
        int[][] iArr = {new int[]{R.id.q0j, R.id.q0l, R.id.q0k}, new int[]{R.id.q0m, R.id.q0o, R.id.q0n}, new int[]{R.id.q0p, R.id.q0r, R.id.q0q}};
        final ArrayList arrayList = new ArrayList();
        if (redeemGameList.size() > 3) {
            size = 3;
        } else {
            size = redeemGameList.size();
        }
        for (int i = 0; i < size; i++) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iArr[i][0]);
            RoundedImageView roundedImageView = new RoundedImageView(viewGroup.getContext());
            int iDip2Px = (int) UIUtils.dip2Px(viewGroup.getContext(), 44.0f);
            viewGroup.addView(roundedImageView, 0, new LinearLayout.LayoutParams(iDip2Px, iDip2Px));
            float microAppLogoCornerRadiusRatio = bdpCustomUiConfig.getBdpCustomRadiusConfig().getMicroAppLogoCornerRadiusRatio();
            int i2 = (int) (roundedImageView.getLayoutParams().height * microAppLogoCornerRadiusRatio);
            if (Double.compare(microAppLogoCornerRadiusRatio, 0.5d) == 0) {
                roundedImageView.setIsOval(true);
            } else {
                roundedImageView.setCornerRadius(i2);
            }
            if (TextUtils.isEmpty(redeemGameList.get(i).getIcon())) {
                roundedImageView.setImageDrawable(new ColorDrawable(0));
            } else {
                try {
                    BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                    Context context2 = viewGroup.getContext();
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(redeemGameList.get(i).getIcon());
                    bdpLoadImageOptions.placeholder(new ColorDrawable(0));
                    bdpLoadImageOptions.into(roundedImageView);
                    bdpImageService.loadImage(context2, bdpLoadImageOptions);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.suf4.ui.gli2", "ingali", "java/lang/RuntimeException", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("GLive.client.m.suffix.guide.dialog", "onBindViewHolder: load image failed", e);
                }
            }
            GLiveUIUtil gLiveUIUtil2 = GLiveUIUtil.INSTANCE;
            Context context3 = viewGroup.getContext();
            if (this.mIsLandscape && z) {
                f2 = 8.0f;
            } else {
                f2 = 16.0f;
            }
            gLiveUIUtil2.setMarginVertical(viewGroup, 0.0f, UIUtils.dip2Px(context3, f2));
            viewGroup.setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iArr[i][1])).setText(redeemGameList.get(i).getAppName());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iArr[i][2]);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getMglPositiveColor());
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            textView.setBackground(gLiveUIUtil2.createRoundedBg(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, new float[]{UIUtils.dip2Px(textView.getContext(), 4.0f)}, (int) UIUtils.dip2Px(textView.getContext(), 0.5f)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
            textView.setTag(K_TAG_INDEX, Integer.valueOf(i));
            arrayList.add(textView);
        }
        if (redeemGameList.size() < 3) {
            for (int size2 = redeemGameList.size(); size2 < 3; size2++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iArr[size2][0]).setVisibility(8);
            }
        }
        final NestedScrollView nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q0t);
        final Runnable runnable = new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.ui.GLiveRedeemDialog$initGameList$btnShowSniff$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MetaInfo metaInfo;
                String str;
                if (this.this$0.mShownMap.keySet().size() == redeemGameList.size()) {
                    return;
                }
                BdpLogger.d("GLive.client.m.suffix.guide.dialog", "Button Show Sniff");
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(nestedScrollView, rect);
                Iterator<TextView> it = arrayList.iterator();
                while (it.hasNext()) {
                    TextView next = it.next();
                    Object tag = next.getTag(GLiveRedeemDialog.Companion.getK_TAG_INDEX());
                    if (tag instanceof Integer) {
                        Number number = (Number) tag;
                        if (number.intValue() >= 0 && number.intValue() < redeemGameList.size() && (metaInfo = redeemGameList.get(number.intValue()).getMetaInfo()) != null && (str = metaInfo.appId) != null && !TextUtils.isEmpty(str) && !this.this$0.mShownMap.containsKey(str) && next.getLocalVisibleRect(rect) && this.this$0.getShownPer(next) >= 0.5d) {
                            GLiveEventUtil gLiveEventUtil = GLiveEventUtil.INSTANCE;
                            String appId = this.this$0.getService().getAppContext().getAppInfo().getAppId();
                            GameAppInfo gameAppInfo = redeemGameList.get(number.intValue());
                            Intrinsics.checkNotNullExpressionValue(gameAppInfo, "gameList[pos]");
                            gLiveEventUtil.mpShow(appId, gameAppInfo);
                            this.this$0.mShownMap.put(str, Boolean.TRUE);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("list game「");
                            sb.append(redeemGameList.get(number.intValue()).getAppName());
                            sb.append("」shown");
                            BdpLogger.d("GLive.client.m.suffix.guide.dialog", StringBuilderCache.release(sb));
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.this$0.mShownMap.keySet().size());
                sb2.append(" Buttons Shown");
                BdpLogger.d("GLive.client.m.suffix.guide.dialog", StringBuilderCache.release(sb2));
            }
        };
        NestedScrollView nestedScrollView2 = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q0t);
        nestedScrollView2.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.ui.GLiveRedeemDialog$initGameList$6$1
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView v, int i3, int i4, int i5, int i6) {
                Intrinsics.checkNotNullParameter(v, "v");
                BdpPool.cancelRunnable(runnable);
                BdpPool.postLogic(500L, runnable);
            }
        });
        TimonTransmit.android_view_View_post(nestedScrollView2, runnable);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        float f;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d24aa, viewGroup, false);
        BdpCustomUiConfig hostUICfg = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
        float f2 = 4.0f;
        float fDip2Px = UIUtils.dip2Px(getAppContext(), 4.0f);
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(gLiveUIUtil.createRoundedBg(-1, new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f}));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q0y);
        if (Intrinsics.areEqual("leave_game", this.mCallFrom)) {
            textView.setText(R.string.__res_0x7f1158b7);
        } else {
            textView.setText(R.string.__res_0x7f1158b8);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q0x);
        textView2.setText(this.service.getMGuideQuitHelper$minigame_ext_live_stream_release().getRedeemDesc());
        View viewInitLiveData = initLiveData(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewInitLiveData != null) {
            z = true;
        }
        Intrinsics.checkNotNullExpressionValue(hostUICfg, "hostUICfg");
        boolean zInitGameList = initGameList(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, hostUICfg, z);
        Context appContext = getAppContext();
        float f3 = 16.0f;
        if (this.mIsLandscape && (z || zInitGameList)) {
            f = 16.0f;
        } else {
            f = 49.0f;
        }
        gLiveUIUtil.setMarginTop(textView, UIUtils.dip2Px(appContext, f));
        boolean z2 = this.mIsLandscape;
        float f4 = 8.0f;
        if (!z2 || (!z && !zInitGameList)) {
            f2 = 8.0f;
        }
        if (!z && !zInitGameList) {
            gLiveUIUtil.setMarginVertical(textView2, UIUtils.dip2Px(getAppContext(), f2), UIUtils.dip2Px(getAppContext(), 36.0f));
        } else if (z2) {
            float fDip2Px2 = UIUtils.dip2Px(getAppContext(), f2);
            Context appContext2 = getAppContext();
            if (z) {
                f3 = 8.0f;
            }
            gLiveUIUtil.setMarginVertical(textView2, fDip2Px2, UIUtils.dip2Px(appContext2, f3));
        } else {
            gLiveUIUtil.setMarginVertical(textView2, UIUtils.dip2Px(getAppContext(), f2), UIUtils.dip2Px(getAppContext(), 24.0f));
        }
        if (viewInitLiveData != null) {
            if (this.mIsLandscape) {
                Context appContext3 = getAppContext();
                if (!zInitGameList) {
                    f4 = 24.0f;
                }
                gLiveUIUtil.setMarginVertical(viewInitLiveData, 0.0f, UIUtils.dip2Px(appContext3, f4));
            } else {
                gLiveUIUtil.setMarginVertical(viewInitLiveData, 0.0f, UIUtils.dip2Px(getAppContext(), 24.0f));
            }
        }
        initBottomPart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, hostUICfg);
        initDialogSize(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
