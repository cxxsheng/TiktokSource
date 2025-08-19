package com.bytedance.android.livesdk.livecommerce.broadcast.ui;

import X.AbstractC20596915bw;
import X.AbstractC621950OKw;
import X.C0OY9;
import X.C0OYD;
import X.C0WQ1;
import X.C0WQ3;
import X.C0XNL;
import X.C11IN;
import X.C15ZH;
import X.C1800306uc;
import X.C20595515bi;
import X.C20596415br;
import X.C20596515bs;
import X.C20596715bu;
import X.C20597015bx;
import X.C20597115by;
import X.C20597315c0;
import X.C20597915c6;
import X.C20598015c7;
import X.C562240Lud;
import X.C625110OXa;
import X.InterfaceC1902420zUr;
import X.InterfaceC19884712kM;
import X.InterfaceC20598615cD;
import X.InterfaceC20599115cI;
import Y.ACListenerS258S0000000_2;
import Y.ACListenerS261S0200000_42;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS562S0100000_42;
import Y.AConsumerS287S0200000_42;
import Y.AObjectS179S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.live.api.commerce.ISendCoupon;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.view.ECLoadingLayout;
import com.bytedance.android.livesdk.livecommerce.view.ECLoadingStateView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.android.ui.ec.widget.guide.ECFunctionGuideView;
import com.bytedance.android.ui.ec.widget.guide.ECGuideBubbleView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class LiveRoomCouponListFragment extends ECBaseDialogFragment<C20595515bi> {
    public C20597115by mAdapter;
    public String mAnchorId;
    public ImageView mBackImageView;
    public View mBindCouponTextView;
    public ISendCoupon mCallback;
    public ImageView mCouponDescImageView;
    public RecyclerView mCouponListRecyclerView;
    public Dialog mDialog;
    public ECFunctionGuideView mECFunctionGuideView;
    public Map<String, String> mExtraArgs;
    public TextView mFooter;
    public LinearLayoutManager mLayoutManager;
    public ECLoadingLayout mLoadingLayout;
    public ECLoadingStateView mLoadingStateView;
    public C0WQ3 mNoCouponLayout;
    public String mRoomId;
    public RelativeLayout mTitleLayout;
    public TextView mTitleTextView;

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0dd1;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/broadcast/ui/LiveRoomCouponListFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveRoomCouponListFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public boolean transparentDialogBackground() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        doImCallback();
        super.dismiss();
    }

    public boolean isFromIm() {
        if (this.mCallback != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getAnimationType() {
        if (isFromIm()) {
            return 2;
        }
        return 3;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ECDisplayUtils.LIZ(getContext()) * getContentHeightRatio()));
        layoutParams.gravity = 80;
        return layoutParams;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, X.InterfaceC20601415cf
    public void onLiveEnd() {
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.isShowing()) {
            this.mDialog.dismiss();
        }
        super.onLiveEnd();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingData() {
        this.mLoadingStateView.setVisibility(0);
        this.mLoadingStateView.LIZIZ();
        this.mCouponListRecyclerView.setVisibility(8);
        this.mNoCouponLayout.setVisibility(8);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingError() {
        this.mLoadingStateView.setVisibility(0);
        this.mLoadingStateView.LIZ();
        this.mCouponListRecyclerView.setVisibility(8);
        this.mNoCouponLayout.setVisibility(8);
    }

    private void doImCallback() {
        ISendCoupon iSendCoupon;
        C20595515bi viewModel = getViewModel();
        if (isFromIm() && viewModel != null) {
            if (viewModel.s == null) {
                viewModel.s = new MutableLiveData<>();
            }
            if (viewModel.s.getValue() == null && (iSendCoupon = this.mCallback) != null) {
                iSendCoupon.onCanceled();
            }
        }
    }

    private void constructFooter() {
        if (getContext() == null) {
            return;
        }
        this.mFooter = new TextView(getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = C1800306uc.LIZ(3.0f);
        marginLayoutParams.bottomMargin = C1800306uc.LIZ(5.0f);
        this.mFooter.setTextSize(1, 13.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mFooter, marginLayoutParams);
        this.mFooter.setTextColor(PluginResourcesKt.color(getContext(), R.color.__res_0x7f060a7c));
        this.mFooter.setGravity(17);
        this.mFooter.setText(PluginResourcesKt.string(getContext(), R.string.__res_0x7f112867));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    public void onAdapterDataChange() {
        int itemCount = this.mAdapter.getItemCount();
        C20597115by c20597115by = this.mAdapter;
        ?? r0 = c20597115by.d;
        c20597115by.getClass();
        if (itemCount > r0) {
            this.mCouponListRecyclerView.setVisibility(0);
            this.mNoCouponLayout.setVisibility(8);
            this.mAdapter.notifyDataSetChanged();
            if (!isFromIm()) {
                this.mBindCouponTextView.setVisibility(0);
                return;
            }
            return;
        }
        this.mCouponListRecyclerView.setVisibility(8);
        this.mNoCouponLayout.setBindNotice(getViewModel().B);
        this.mNoCouponLayout.setVisibility(0);
        this.mBindCouponTextView.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingFinish() {
        int itemCount = this.mAdapter.getItemCount();
        C20597115by c20597115by = this.mAdapter;
        ?? r0 = c20597115by.d;
        c20597115by.getClass();
        if (itemCount > r0) {
            this.mCouponListRecyclerView.setVisibility(0);
            this.mNoCouponLayout.setVisibility(8);
            if (!isFromIm()) {
                this.mBindCouponTextView.setVisibility(0);
            }
        } else {
            this.mCouponListRecyclerView.setVisibility(8);
            this.mNoCouponLayout.setBindNotice(getViewModel().B);
            this.mNoCouponLayout.setVisibility(0);
            this.mBindCouponTextView.setVisibility(8);
        }
        this.mFooter.setText(PluginResourcesKt.string(getContext(), R.string.__res_0x7f1128cc));
        this.mLoadingStateView.setVisibility(8);
    }

    private void findView() {
        View view = getView();
        if (view == null) {
            return;
        }
        this.mTitleLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wd5);
        this.mTitleTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._11z_res_0x7f0ab626);
        this.mBackImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        this.mCouponDescImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ms__res_0x7f0a5633);
        this.mBindCouponTextView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1r__res_0x7f0ab4a0);
        this.mCouponListRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wm4);
        this.mLoadingStateView = (ECLoadingStateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hdf);
        this.mNoCouponLayout = (C0WQ3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hdb);
        this.mLoadingLayout = (ECLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hde);
        this.mECFunctionGuideView = (ECFunctionGuideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4n__res_0x7f0ac6e8);
        initRecyclerView(this.mCouponListRecyclerView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBackImageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCouponDescImageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBindCouponTextView, this);
        this.mLoadingStateView.setRetryClickListener(new ACListenerS40S0100000_2(this, 805));
        this.mNoCouponLayout.setBindCouponClickListener(new C0WQ1(this));
        TimonTransmit.android_view_View_post(this.mLoadingStateView, new Runnable() { // from class: X.0WUv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() != null) {
                    Context context = this.a.getContext();
                    this.a.mTitleLayout.getMeasuredHeight();
                    float contentHeightRatio = this.a.getContentHeightRatio();
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    if (context != null) {
                        if (contentHeightRatio == 1.0f) {
                            ECDisplayUtils.LIZIZ(context);
                        } else {
                            ECDisplayUtils.LIZIZ(context);
                        }
                    }
                    this.a.mNoCouponLayout.getClass();
                }
            }
        });
        if (isFromIm()) {
            this.mBindCouponTextView.setVisibility(8);
            if (this.mNoCouponLayout.getBindCouponTextView() != null) {
                this.mNoCouponLayout.getBindCouponTextView().setVisibility(8);
            }
        }
    }

    private void observeData() {
        getViewModel().Zk1().observe(this, new AObjectS179S0100000_42(this, 14));
        C20595515bi viewModel = getViewModel();
        if (viewModel.k == null) {
            viewModel.k = new MutableLiveData<>();
        }
        viewModel.k.observe(this, new AObjectS179S0100000_42(this, 15));
        C20595515bi viewModel2 = getViewModel();
        if (viewModel2.f4196m == null) {
            viewModel2.f4196m = new MutableLiveData<>();
        }
        viewModel2.f4196m.observe(this, new AObjectS179S0100000_42(this, 16));
        getViewModel().al1().observe(this, new AObjectS179S0100000_42(this, 17));
        getViewModel().bl1().observe(this, new AObjectS179S0100000_42(this, 8));
        C20595515bi viewModel3 = getViewModel();
        if (viewModel3.l == null) {
            viewModel3.l = new MutableLiveData<>();
        }
        viewModel3.l.observe(this, new AObjectS179S0100000_42(this, 9));
        C20595515bi viewModel4 = getViewModel();
        if (viewModel4.p == null) {
            viewModel4.p = new MutableLiveData<>();
        }
        viewModel4.p.observe(this, new AObjectS179S0100000_42(this, 10));
        C20595515bi viewModel5 = getViewModel();
        if (viewModel5.q == null) {
            viewModel5.q = new MutableLiveData<>();
        }
        viewModel5.q.observe(this, new AObjectS179S0100000_42(this, 11));
        C20595515bi viewModel6 = getViewModel();
        if (viewModel6.r == null) {
            viewModel6.r = new MutableLiveData<>();
        }
        viewModel6.r.observe(this, new AObjectS179S0100000_42(this, 12));
        C20595515bi viewModel7 = getViewModel();
        if (viewModel7.s == null) {
            viewModel7.s = new MutableLiveData<>();
        }
        viewModel7.s.observe(this, new AObjectS179S0100000_42(this, 13));
    }

    public void setCallback(ISendCoupon iSendCoupon) {
        this.mCallback = iSendCoupon;
    }

    public void setExtraArgs(Map<String, String> map) {
        this.mExtraArgs = map;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, X.InterfaceC828310WUo
    public void onDialogKeyBackPressed(Runnable runnable) {
        super.onDialogKeyBackPressed(runnable);
        doImCallback();
    }

    public void onCouponListScroll(final int i) {
        if (i >= 0) {
            TimonTransmit.android_view_View_post(this.mCouponListRecyclerView, new Runnable() { // from class: X.15c2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.mLayoutManager.scrollToPositionWithOffset(i, 0);
                }
            });
        }
    }

    public void onShowEndCouponGuide(final View view) {
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15ZI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                Context context = this.b.getContext();
                if (context != null) {
                    Rect rectComputeDistanceToRootView = this.b.computeDistanceToRootView(view);
                    int i = (rectComputeDistanceToRootView.left + rectComputeDistanceToRootView.right) / 2;
                    int i2 = rectComputeDistanceToRootView.bottom;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b.mECFunctionGuideView);
                    this.b.mECFunctionGuideView.setVisibility(0);
                    ECGuideBubbleView eCGuideBubbleView = new ECGuideBubbleView(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCGuideBubbleView, new ACListenerS258S0000000_2(4));
                    if (this.b.getViewModel() != null && this.b.getViewModel().E != null) {
                        string = this.b.getViewModel().E;
                    } else {
                        string = this.b.getString(R.string.__res_0x7f112747);
                    }
                    eCGuideBubbleView.setSingleData(i, i2, string, "end_coupon");
                    this.b.mECFunctionGuideView.addFunctionLayer(eCGuideBubbleView);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 2;
                    C0ISU c0isu = new C0ISU(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this.b.getViewModel());
                    QmiHandler.setName2(c0isu, "LiveRoomCouponListFragment$16_run");
                    c0isu.sendMessageDelayed(messageObtain, 5000L);
                }
            }
        });
    }

    public Rect computeDistanceToRootView(View view) {
        Rect rect = new Rect();
        if (view != null) {
            View view2 = this.mContentView;
            if (view2 instanceof ViewGroup) {
                view.getFocusedRect(rect);
                ((ViewGroup) view2).offsetDescendantRectToMyCoords(view, rect);
            }
        }
        return rect;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void initArgs(Bundle bundle) {
        super.initArgs(bundle);
        if (bundle != null) {
            this.mRoomId = bundle.getString("room_id");
            this.mAnchorId = bundle.getString("anchor_id");
        }
    }

    public void onShowCouponDetailGuide(String str) {
        if (!TextUtils.isEmpty(str)) {
            TimonTransmit.android_view_View_post(this.mCouponDescImageView, new C15ZH(this, str));
        }
    }

    public JSONObject toJSONObject(JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        try {
            return FastJSONObject.LIZIZ(jsonObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.liv562", "tjsonob", "org/json/JSONException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onPermissionDenied(String str) {
        this.mLoadingStateView.setVisibility(0);
        ECLoadingStateView eCLoadingStateView = this.mLoadingStateView;
        eCLoadingStateView.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(eCLoadingStateView.getContext().getResources(), R.color.__res_0x7f060a7d));
        eCLoadingStateView.b.setText(str);
        eCLoadingStateView.d.setVisibility(8);
        eCLoadingStateView.c.setVisibility(0);
        eCLoadingStateView.e.reset();
        this.mCouponListRecyclerView.setVisibility(8);
        this.mNoCouponLayout.setVisibility(8);
    }

    public void showDistributeCouponDialog(C562240Lud c562240Lud) {
        int i;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (isFromIm()) {
                i = R.string.__res_0x7f11279e;
            } else {
                i = R.string.__res_0x7f11279c;
            }
            ECAlertDialog eCAlertDialogLJFF = C625110OXa.LJFF(activity, R.string.__res_0x7f11279d, i, R.string.__res_0x7f1127a0, new ACListenerS261S0200000_42(this, c562240Lud, 0), new ACListenerS562S0100000_42(this, 0));
            this.mDialog = eCAlertDialogLJFF;
            eCAlertDialogLJFF.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.15bh
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.getViewModel().A = null;
                }
            });
        }
    }

    public void com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment__onClick$___twin___(View view) {
        super.onClick(view);
        if (view == this.mBackImageView) {
            dismiss();
            return;
        }
        if (view == this.mCouponDescImageView) {
            ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.15cA
            };
            eCEventV3.LIZLLL("room_id", this.mRoomId);
            eCEventV3.LIZLLL("anchor_id", this.mAnchorId);
            eCEventV3.LIZLLL("button_for", "coupon_question");
            eCEventV3.LIZLLL("page_name", "within_live");
            eCEventV3.LJII();
            C20595515bi viewModel = getViewModel();
            Context context = getContext();
            FragmentManager fragmentManager = getFragmentManager();
            viewModel.getClass();
            ECWebFragment.newInstance(PluginResourcesKt.string(context, R.string.__res_0x7f11278d), viewModel.w).show(fragmentManager, "coupon_introduction_fragment");
            return;
        }
        if (view != this.mBindCouponTextView) {
            return;
        }
        getViewModel().Yk1(getFragmentManager());
    }

    public void logSendCouponEvent(C562240Lud c562240Lud) {
        String str;
        String str2;
        if (c562240Lud != null) {
            Map<String, String> map = this.mExtraArgs;
            String str3 = "";
            if (map == null) {
                str = "";
            } else {
                if (!map.containsKey("conversation_id")) {
                    str2 = "";
                } else {
                    str2 = this.mExtraArgs.get("conversation_id");
                }
                if (this.mExtraArgs.containsKey("group_type")) {
                    str3 = this.mExtraArgs.get("group_type");
                }
                str = str3;
                str3 = str2;
            }
            AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw() { // from class: X.15cC
            };
            abstractC621950OKw.LIZLLL("anchor_id", this.mAnchorId);
            abstractC621950OKw.LIZLLL("conversation_id", str3);
            abstractC621950OKw.LIZLLL("group_type", str);
            abstractC621950OKw.LIZLLL("coupon_type", c562240Lud.LJ);
            abstractC621950OKw.LIZLLL("coupon_id", c562240Lud.LJIIJ);
            abstractC621950OKw.LJII();
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        String str;
        super.onActivityCreated(bundle);
        C20595515bi viewModel = getViewModel();
        String str2 = this.mRoomId;
        String str3 = this.mAnchorId;
        Context context = getContext();
        viewModel.x = str2;
        viewModel.y = str3;
        if (context != null) {
            viewModel.f4195J = new WeakReference<>(context);
        }
        C20595515bi viewModel2 = getViewModel();
        if (isFromIm()) {
            str = "im";
        } else {
            str = "";
        }
        viewModel2.I = str;
        findView();
        observeData();
        getViewModel().LJLIL();
    }

    private void initRecyclerView(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), 1, false);
        this.mLayoutManager = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        C20597115by c20597115by = new C20597115by();
        this.mAdapter = c20597115by;
        final C20595515bi viewModel = getViewModel();
        AbstractC20596915bw<C562240Lud, C20596415br> abstractC20596915bw = new AbstractC20596915bw<C562240Lud, C20596415br>(viewModel) { // from class: X.15bq
            public final InterfaceC20597715c4 LIZ;

            {
                this.LIZ = viewModel;
            }

            @Override // X.AbstractC20596915bw
            public final void LIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
                C20596415br holder = (C20596415br) viewHolder;
                C562240Lud item = (C562240Lud) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.b.LIZIZ(item);
            }

            @Override // X.AbstractC20596915bw
            public final C20596415br LIZIZ(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C20596415br(parent, this.LIZ);
            }
        };
        C20597015bx c20597015bx = (C20597015bx) c20597115by.b;
        c20597015bx.getClass();
        while (true) {
            int iIndexOf = ((ArrayList) c20597015bx.LIZ).indexOf(C562240Lud.class);
            if (iIndexOf == -1) {
                break;
            }
            ((ArrayList) c20597015bx.LIZ).remove(iIndexOf);
            ((ArrayList) c20597015bx.LIZIZ).remove(iIndexOf);
            ((ArrayList) c20597015bx.LIZJ).remove(iIndexOf);
        }
        InterfaceC20599115cI interfaceC20599115cI = c20597115by.b;
        Object obj = new C11IN<T>() { // from class: X.11JG
            @Override // X.C11IN
            public final void index() {
            }
        };
        C20597015bx c20597015bx2 = (C20597015bx) interfaceC20599115cI;
        c20597015bx2.getClass();
        ((ArrayList) c20597015bx2.LIZ).add(C562240Lud.class);
        ((ArrayList) c20597015bx2.LIZIZ).add(abstractC20596915bw);
        ((ArrayList) c20597015bx2.LIZJ).add(obj);
        constructFooter();
        C20597115by c20597115by2 = this.mAdapter;
        C20597915c6 c20597915c6 = new C20597915c6(this);
        View view = c20597115by2.c;
        if (view != null) {
            view.setVisibility(0);
        }
        c20597115by2.e = c20597915c6;
        c20597115by2.d = true;
        this.mAdapter.f = new C20598015c7(this);
        C20595515bi viewModel2 = getViewModel();
        C20597115by c20597115by3 = this.mAdapter;
        List<C562240Lud> list = viewModel2.z.LIZ;
        c20597115by3.getClass();
        list.getClass();
        C20596515bs c20596515bs = c20597115by3.g;
        ((ArrayList) c20596515bs.LIZ).clear();
        ((ArrayList) c20596515bs.LIZIZ).clear();
        ((ArrayList) c20596515bs.LIZ).add(list);
        ((ArrayList) c20596515bs.LIZIZ).add(new InterfaceC20598615cD() { // from class: X.15cE
            @Override // X.InterfaceC20598615cD
            public final void isShow() {
            }
        });
        recyclerView.setAdapter(this.mAdapter);
    }

    public void endDistributeCoupon(C562240Lud c562240Lud) {
        if (getViewModel() != null) {
            final C20595515bi viewModel = getViewModel();
            Context context = getContext();
            viewModel.getClass();
            viewModel.v = new InterfaceC1902420zUr<C20597315c0>() { // from class: X.15bn
                @Override // X.InterfaceC1902420zUr
                public final void onError(Throwable th) {
                    viewModel.bl1().postValue(null);
                    C20595515bi c20595515bi = viewModel;
                    c20595515bi.A = null;
                    c20595515bi.v = null;
                }

                @Override // X.InterfaceC1902420zUr
                public final void onSuccess(C20597315c0 c20597315c0) {
                    viewModel.bl1().postValue(null);
                    C20595515bi c20595515bi = viewModel;
                    c20595515bi.A = null;
                    C20596715bu c20596715bu = c20595515bi.f4197t;
                    C562240Lud c562240Lud2 = c20596715bu.LIZLLL;
                    if (c562240Lud2 != null) {
                        c562240Lud2.LJIIL = 0;
                        c20596715bu.LIZLLL = null;
                    }
                    c20595515bi.bl1().postValue(null);
                    c20595515bi.Zk1().postValue(null);
                    viewModel.v = null;
                }
            };
            C20596715bu c20596715bu = viewModel.f4197t;
            InterfaceC1902420zUr<C20597315c0> interfaceC1902420zUr = viewModel.v;
            c20596715bu.getClass();
            c20596715bu.LIZJ = new WeakReference<>(interfaceC1902420zUr);
            C20596715bu c20596715bu2 = viewModel.f4197t;
            final String str = viewModel.x;
            final String str2 = c562240Lud.LJIIJ;
            if (c20596715bu2.LIZ == 1) {
                c20596715bu2.LIZ = 2;
                String str3 = C0OY9.LIZ;
                final String strLIZ = C0OY9.LIZ(C0OYD.LJIL);
                C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C20597315c0>() { // from class: X.12kf
                    @Override // X.InterfaceC19884712kM
                    public final C21386718g2<C20597315c0> execute() {
                        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                        filterNullArrayList.add(C19884912kO.LIZ("room_id", str));
                        filterNullArrayList.add(C19884912kO.LIZ("meta_id", str2));
                        return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(strLIZ, filterNullArrayList), C20597315c0.class), C19884412kJ.LIZ(filterNullArrayList), null);
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS287S0200000_42(context, c20596715bu2, 1), new AConsumerS287S0200000_42(context, c20596715bu2, 2));
                viewModel.al1().postValue(null);
                ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.15c9
                };
                eCEventV3.LIZLLL("coupon_id", c562240Lud.LJIIJ);
                eCEventV3.LIZLLL("anchor_id", viewModel.y);
                eCEventV3.LIZIZ(c562240Lud.LIZ, "coupon_type");
                eCEventV3.LIZLLL("room_id", viewModel.x);
                eCEventV3.LJII();
                final String str4 = c562240Lud.LJIIJ;
                final String str5 = viewModel.x;
                final String str6 = viewModel.y;
                final int i = c562240Lud.LIZ;
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - viewModel.F;
                new ECEventV3(i, str4, jElapsedRealtime, str5, str6) { // from class: X.15bg
                    {
                        super("livesdk_send_coupons_duration");
                        LIZLLL("coupon_id", str4);
                        LIZLLL("anchor_id", str5);
                        LIZLLL("room_id", str6);
                        LIZIZ(i, "coupon_type");
                        LIZLLL("duration", String.valueOf(jElapsedRealtime));
                        LIZLLL("type", "stop");
                    }
                }.LJII();
            }
        }
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveRoomCouponListFragment liveRoomCouponListFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveRoomCouponListFragment, view);
        } else {
            OperateMonitor.onClick(view, liveRoomCouponListFragment.getClass().getName());
            com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveRoomCouponListFragment, view);
        }
    }

    public static LiveRoomCouponListFragment newInstance(String str, String str2) {
        LiveRoomCouponListFragment liveRoomCouponListFragment = new LiveRoomCouponListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("room_id", str);
        bundle.putString("anchor_id", str2);
        liveRoomCouponListFragment.setArguments(bundle);
        return liveRoomCouponListFragment;
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveRoomCouponListFragment liveRoomCouponListFragment, View view) {
        String simpleName;
        liveRoomCouponListFragment.com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveRoomCouponListFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.liv562", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
