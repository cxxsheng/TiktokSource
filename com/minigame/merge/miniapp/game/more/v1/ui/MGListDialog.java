package com.minigame.merge.miniapp.game.more.v1.ui;

import X.C0J18;
import X.C0J4L;
import X.C491410J8u;
import X.C492550JDe;
import X.C492570JDg;
import X.C492590JDi;
import X.C496360JRv;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0100000_11;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnMoreGamesModalCloseApiInvokeParamBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.game.more.v1.ui.MGListDialog;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class MGListDialog extends BdpDialogFragment {
    public C491410J8u mAdapter;
    public C492590JDi mCallback;
    public ImageView mClose;
    public final BdpAppContext mContext;
    public String mFrom = "showMoreGamesModal";
    public C492570JDg mScreenState;
    public Map<String, Boolean> mShownMap;
    public TextView mTitle;

    public C491410J8u getAdapter() {
        return this.mAdapter;
    }

    public boolean isShowing() {
        if (getDialog() != null && getActivity() != null) {
            return getDialog().isShowing();
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
        super.onDestroyView();
        AppBrandLogger.d("_MG_Dialog", "onDestroyView.");
        this.mAdapter = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        boolean z;
        int i;
        if (getDialog() != null && getDialog().getWindow() != null) {
            AlertDialogHelper.unfocused(getDialog().getWindow());
        }
        super.onStart();
        Window window = getDialog().getWindow();
        Context context = getContext();
        if (window != null && context != null) {
            AlertDialogHelper.focusable(window);
            WindowManager.LayoutParams attributes = window.getAttributes();
            C492570JDg c492570JDg = this.mScreenState;
            attributes.width = c492570JDg.LIZIZ;
            int i2 = c492570JDg.LIZ;
            if (!c492570JDg.LJIIIIZZ && (i = attributes.height) <= i2) {
                i2 = i;
            }
            attributes.height = i2;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStart: isP?");
            if (ResUtils.getResources().getConfiguration().orientation == 1) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" dw=");
            sb.append(attributes.width);
            sb.append(",dh=");
            sb.append(attributes.height);
            objArr[0] = StringBuilderCache.release(sb);
            AppBrandLogger.d("_MG_Dialog", objArr);
            window.setAttributes(attributes);
        }
        if (!((MGDataManager) this.mContext.getService(MGDataManager.class)).getConfigAppIdListRequestFinish()) {
            AppBrandLogger.d("_MG_Dialog", "onStart: request desc again");
            final C0J4L dialogHelper = ((MoreGameManager) this.mContext.getService(MoreGameManager.class)).getDialogHelper();
            Chain<List<C0J18>> chainFetchDialogRecData = ((MGDataManager) dialogHelper.LIZJ.getService(MGDataManager.class)).fetchDialogRecData();
            chainFetchDialogRecData.runOnMain();
            chainFetchDialogRecData.onLifecycle(dialogHelper.LIZJ);
            chainFetchDialogRecData.map((ICnCall<List<C0J18>, N>) new ICnCall<List<C0J18>, Object>() { // from class: X.0J4Z
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(List<C0J18> list, Flow flow) {
                    C491410J8u adapter;
                    if (list != null) {
                        BdpLogger.d("_MG_D.Helper", "refreshRecText：succeed");
                        WeakReference<MGListDialog> weakReference = dialogHelper.LIZ;
                        if (weakReference != null && weakReference.get() != null && dialogHelper.LIZ.get().isShowing() && (adapter = dialogHelper.LIZ.get().getAdapter()) != null) {
                            adapter.notifyDataSetChanged();
                            return null;
                        }
                        return null;
                    }
                    BdpLogger.w("_MG_D.Helper", "refreshRecText：failed");
                    return null;
                }
            }).start();
        }
    }

    public MGListDialog setCallback(C492590JDi c492590JDi) {
        this.mCallback = c492590JDi;
        return this;
    }

    public MGListDialog(BdpAppContext bdpAppContext) {
        this.mContext = bdpAppContext;
    }

    private int dp2px(int i) {
        this.mContext.getApplicationContext();
        return (int) C496360JRv.LIZIZ(i);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new NoLeakDialog(getActivity(), getTheme());
    }

    private double getShownPer(View view) {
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.mgl_i_full_screen_dialog);
        this.mShownMap = new ConcurrentHashMap();
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            z = arguments.getBoolean("isLandscape", false);
            this.mFrom = arguments.getString("from", this.mFrom);
        }
        this.mScreenState = getState(!z);
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        C492590JDi c492590JDi = this.mCallback;
        if (c492590JDi != null) {
            String from = this.mFrom;
            c492590JDi.getClass();
            Intrinsics.checkNotNullParameter(from, "from");
            OnMoreGamesModalCloseApiInvokeParamBuilder onMoreGamesModalCloseApiInvokeParamBuilderCreate = OnMoreGamesModalCloseApiInvokeParamBuilder.create();
            Intrinsics.checkNotNullExpressionValue(onMoreGamesModalCloseApiInvokeParamBuilderCreate, "create()");
            IApiRuntimeBase iApiRuntimeBase = c492590JDi.LIZIZ;
            if (iApiRuntimeBase != null) {
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase iApiRuntimeBase2 = c492590JDi.LIZ;
                onMoreGamesModalCloseApiInvokeParamBuilderCreate.from(from);
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onMoreGamesModalCloseApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.from(from).build()");
                iApiRuntimeBase.handleApiInvoke(companion.create(iApiRuntimeBase2, "onMoreGamesModalClose", bdpCpApiInvokeParamBuild).build());
            }
        }
    }

    private C492570JDg getState(boolean z) {
        if (z) {
            return new C492570JDg(dp2px(472), dp2px(270), dp2px(328), dp2px(12), dp2px(30), dp2px(12), dp2px(16), dp2px(8), true);
        }
        return new C492570JDg(dp2px(294), dp2px(407), dp2px(174), dp2px(8), dp2px(20), dp2px(11), dp2px(10), dp2px(11), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onItemsShown(androidx.recyclerview.widget.LinearLayoutManager r12) {
        /*
            r11 = this;
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r11.mShownMap
            java.util.Set r0 = r0.keySet()
            int r1 = r0.size()
            X.0J8u r0 = r11.mAdapter
            int r0 = r0.getItemCount()
            if (r1 != r0) goto L13
            return
        L13:
            int r4 = r12.findFirstVisibleItemPosition()
            int r3 = r12.findLastVisibleItemPosition()
            android.view.View r0 = r12.getChildAt(r4)
            double r9 = r11.getShownPer(r0)
            android.view.View r0 = r12.getChildAt(r3)
            double r7 = r11.getShownPer(r0)
            r5 = r4
        L2c:
            if (r5 > r3) goto L8d
            r1 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            if (r5 != r4) goto L39
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 >= 0) goto L39
        L36:
            int r5 = r5 + 1
            goto L2c
        L39:
            if (r5 != r3) goto L40
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto L40
            goto L36
        L40:
            X.0J8u r1 = r11.mAdapter
            if (r5 < 0) goto L87
            java.util.List<X.0J18> r0 = r1.b
            if (r0 == 0) goto L8a
            int r0 = r0.size()
            if (r5 >= r0) goto L8a
            java.util.List<X.0J18> r0 = r1.b
            java.lang.Object r0 = r0.get(r5)
            X.0J18 r0 = (X.C0J18) r0
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r0.LIZ
            if (r0 == 0) goto L8a
            java.util.List<X.0J18> r0 = r1.b
            java.lang.Object r0 = r0.get(r5)
            X.0J18 r0 = (X.C0J18) r0
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r0.LIZ
            java.lang.String r6 = r0.appId
        L66:
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r11.mShownMap
            boolean r0 = r0.containsKey(r6)
            if (r0 != 0) goto L36
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r11.mContext
            int r0 = X.C482310Ip0.LIZIZ
            X.0Ip8 r2 = new X.0Ip8
            r2.<init>()
            com.bytedance.minigame.merge.appbase.base.thread.Scheduler r1 = com.bytedance.minigame.merge.appbase.base.thread.ThreadPools.backGround()
            r0 = 1
            X.C0J9U.LJFF(r2, r1, r0)
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = r11.mShownMap
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.put(r6, r0)
            goto L36
        L87:
            r1.getClass()
        L8a:
            java.lang.String r6 = ""
            goto L66
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.game.more.v1.ui.MGListDialog.onItemsShown(androidx.recyclerview.widget.LinearLayoutManager):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C492570JDg c492570JDg = this.mScreenState;
        this.mAdapter = new C491410J8u(this.mContext, ((MGDataManager) this.mContext.getService(MGDataManager.class)).getConfigAppIdModels(), c492570JDg.LJFF, c492570JDg.LJI, c492570JDg.LJII, this.mCallback, this.mFrom);
        ((RelativeLayout.LayoutParams) this.mTitle.getLayoutParams()).topMargin = c492570JDg.LIZLLL;
        ((RelativeLayout.LayoutParams) this.mClose.getLayoutParams()).topMargin = c492570JDg.LIZLLL - dp2px(4);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q2q);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
        layoutParams.topMargin = c492570JDg.LIZLLL;
        layoutParams.bottomMargin = c492570JDg.LJ;
        layoutParams.height = -2;
        if (this.mAdapter.getItemCount() > c492570JDg.LJIIIZ) {
            layoutParams.height = c492570JDg.LIZJ;
            c492570JDg.LJIIIIZZ = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(view.getContext(), 1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(0);
        dividerItemDecoration.setDrawable(gradientDrawable);
        recyclerView.addItemDecoration(dividerItemDecoration);
        recyclerView.setAdapter(this.mAdapter);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0JDh
            public boolean a = true;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                if (i == 0) {
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    if (!(layoutManager instanceof LinearLayoutManager)) {
                        return;
                    }
                    this.b.onItemsShown((LinearLayoutManager) layoutManager);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                if (!this.a) {
                    return;
                }
                this.a = false;
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                if (!(layoutManager instanceof LinearLayoutManager)) {
                    return;
                }
                this.b.onItemsShown((LinearLayoutManager) layoutManager);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q2o), new ACListenerS48S0100000_11(this, 18));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q2p), new ACListenerS40S0100000_2(this, 1225));
        AppBrandLogger.d("_MG_Dialog", "onViewCreated.");
    }

    public static MGListDialog newInst(BdpAppContext bdpAppContext, boolean z, String str) {
        MGListDialog mGListDialog = new MGListDialog(bdpAppContext);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isLandscape", z);
        bundle.putString("from", str);
        mGListDialog.setArguments(bundle);
        return mGListDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Drawable drawableLIZ;
        Drawable drawableLIZ2;
        Drawable drawableLIZ3;
        AppBrandLogger.d("_MG_Dialog", "onCreateView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d257c, viewGroup, false);
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        try {
            LayerDrawable layerDrawable = (LayerDrawable) C492550JDe.LIZ(R.drawable.__res_0x7f084808);
            ((GradientDrawable) layerDrawable.getDrawable(0)).setColor(C492550JDe.LIZIZ.LIZ);
            GradientDrawable gradientDrawable = (GradientDrawable) layerDrawable.getDrawable(1);
            HostAppInfoUtil.getHostApplication();
            gradientDrawable.setStroke((int) C496360JRv.LIZIZ(2), C492550JDe.LIZIZ.LIZIZ);
            drawableLIZ = layerDrawable;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.mor.v1.ui.mgd", "gdibg", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDialogBg: parse err.");
            sb.append(th.getMessage());
            AppBrandLogger.d("_MG_DUI", StringBuilderCache.release(sb));
            drawableLIZ = null;
        }
        if (drawableLIZ == null) {
            drawableLIZ = C492550JDe.LIZ(R.drawable.__res_0x7f084808);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(drawableLIZ);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q2s);
        this.mTitle = textView;
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        textView.setTextColor(C492550JDe.LIZIZ.LIZJ);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q2p);
        this.mClose = imageView;
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawableLIZ4 = C492550JDe.LIZ(R.drawable.__res_0x7f084852);
        drawableLIZ4.setColorFilter(C492550JDe.LIZIZ.LIZLLL, PorterDuff.Mode.MULTIPLY);
        stateListDrawable.addState(new int[]{-16842919}, drawableLIZ4);
        Drawable drawableLIZ5 = C492550JDe.LIZ(R.drawable.__res_0x7f084852);
        drawableLIZ5.setColorFilter(C492550JDe.LIZIZ.LJ, PorterDuff.Mode.MULTIPLY);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, drawableLIZ5);
        imageView.setImageDrawable(stateListDrawable);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q2q);
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        try {
            LayerDrawable layerDrawable2 = (LayerDrawable) C492550JDe.LIZ(R.drawable.__res_0x7f08480a);
            GradientDrawable gradientDrawable2 = (GradientDrawable) layerDrawable2.getDrawable(0);
            HostAppInfoUtil.getHostApplication();
            gradientDrawable2.setStroke((int) C496360JRv.LIZIZ(2), C492550JDe.LIZIZ.LJI);
            ((GradientDrawable) layerDrawable2.getDrawable(1)).setColor(C492550JDe.LIZIZ.LJFF);
            drawableLIZ2 = layerDrawable2;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.gam.mor.v1.ui.mgd", "glibg", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getListBg: parse err.");
            sb2.append(th2.getMessage());
            AppBrandLogger.d("_MG_DUI", StringBuilderCache.release(sb2));
            drawableLIZ2 = null;
        }
        if (drawableLIZ2 == null) {
            drawableLIZ2 = C492550JDe.LIZ(R.drawable.__res_0x7f08480a);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawableLIZ2);
        try {
            Method declaredMethod = View.class.getDeclaredMethod("getScrollCache", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Object[0]);
            Object obj = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getField("scrollBar").get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            Field declaredField = obj.getClass().getDeclaredField("mVerticalThumb");
            declaredField.setAccessible(true);
            GradientDrawable gradientDrawable3 = (GradientDrawable) C492550JDe.LIZ(R.drawable.__res_0x7f08480b);
            gradientDrawable3.setColor(C492550JDe.LIZIZ.LJII);
            declaredField.set(obj, gradientDrawable3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.mi.me.m.gam.mor.v1.ui.mgd", "uscr15col", "java/lang/Throwable", ProfileManager.VERSION);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q2o);
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        try {
            GradientDrawable gradientDrawable4 = (GradientDrawable) C492550JDe.LIZ(R.drawable.__res_0x7f084809);
            gradientDrawable4.setColor(C492550JDe.LIZIZ.LJIILJJIL);
            stateListDrawable2.addState(new int[]{-16842919}, gradientDrawable4);
            GradientDrawable gradientDrawable5 = (GradientDrawable) C492550JDe.LIZ(R.drawable.__res_0x7f084809);
            gradientDrawable5.setColor(C492550JDe.LIZIZ.LJIILL);
            stateListDrawable2.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable5);
            drawableLIZ3 = stateListDrawable2;
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.mi.me.m.gam.mor.v1.ui.mgd", "gmorbtbg", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getMoreBtnBg: parse err.");
            sb3.append(th4.getMessage());
            AppBrandLogger.d("_MG_DUI", StringBuilderCache.release(sb3));
            drawableLIZ3 = null;
        }
        if (drawableLIZ3 == null) {
            drawableLIZ3 = C492550JDe.LIZ(R.drawable.__res_0x7f084809);
        }
        textView2.setBackground(drawableLIZ3);
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        textView2.setTextColor(C492550JDe.LIZIZ.LJIILIIL);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
