package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel;

import X.AbstractC841160WsR;
import X.C0FUV;
import X.C394760FTb;
import X.C395020FUb;
import X.C395160FUp;
import X.C847820X7p;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS700S0100000_8;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class CommonSubscribeSuccessPanel extends DuxBasicPanelFragment {
    public C0FUV panelParams;
    public int recordFoldStatus;
    public final int foldCompatWidth = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 420, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Lazy isFoldDevice$delegate = FeedDescExternalKt.LIZLLL(AFLambdaS304S0000000_8.get$arr$(173));
    public final Lazy globalLayoutListener$delegate = FeedDescExternalKt.LIZLLL(new ALambdaS839S0100000_8(this, 145));

    private final BasicPanelHeader createPanelHeader() {
        final FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new AbstractC841160WsR() { // from class: X.0FUY
            @Override // com.bytedance.dux.panel.header.BasicPanelHeader
            public final View LIZLLL() {
                return new ViewStub(this.LJII);
            }

            @Override // com.bytedance.dux.panel.header.BasicPanelHeader
            public final View LJ() {
                return new ViewStub(this.LJII);
            }

            {
                super(this.LJII, false, 6, 0);
            }
        };
    }

    private final ViewTreeObserver.OnGlobalLayoutListener getGlobalLayoutListener() {
        return (ViewTreeObserver.OnGlobalLayoutListener) this.globalLayoutListener$delegate.getValue();
    }

    public final boolean isFoldDevice() {
        return ((Boolean) this.isFoldDevice$delegate.getValue()).booleanValue();
    }

    private final boolean shouldFoldCompat() {
        if (isFoldDevice() && IFoldCommonServiceDelegate.INSTANCE.getFoldStatus() == 3 && UIUtils.getScreenWidth(requireContext()) >= this.foldCompatWidth) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        View view = getView();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, getGlobalLayoutListener());
        }
    }

    public final void init(C0FUV c0fuv) {
        if (c0fuv != null) {
            this.panelParams = c0fuv;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.panelParams == null) {
            dismiss();
            return;
        }
        setAdaptNavBarColor(true);
        setFloatHeader(true);
        setPanelHeader(createPanelHeader());
        setRemoveMinHeight(true);
        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
        if (i > 0) {
            setMaxPanelHeight(i);
        }
        C0FUV c0fuv = this.panelParams;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        setAutoSwitchDayNight(c0fuv.LIZLLL);
        setPadCompatConfig(new DuxBasicPanel.PadCompatConfig(false, false, DuxBasicPanel.PadCompatConfig.CloseIconStyle.AUTO_SWITCH_DAY_NIGHT, shouldFoldCompat(), 3, null));
        setOutsideClickListener(new ACListenerS40S0100000_2(this, 2318));
        setOnDialogBackPressCallback(new ALambdaS839S0100000_8(this, 146));
        setOnDismissListener(new ADListenerS700S0100000_8(this, 3));
        if (isFoldDevice()) {
            this.recordFoldStatus = IFoldCommonServiceDelegate.INSTANCE.getFoldStatus();
        }
    }

    public final String showPanel(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.panelParams == null) {
            return "panelParams 未初始化";
        }
        if (fragmentManager == null) {
            return "fragmentManager 为空";
        }
        try {
            show(fragmentManager, tag);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.pa.com356", "span", "java/lang/Exception", ProfileManager.VERSION);
            return "show 方法 crash";
        }
    }

    private final View createPanelContent(FragmentActivity fragmentActivity, SubscribePop subscribePop) {
        int i;
        C0FUV c0fuv = this.panelParams;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        if (c0fuv.LIZLLL) {
            i = R.style.__res_0x7f12033c;
        } else {
            i = R.style.__res_0x7f12033b;
        }
        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(fragmentActivity, i)).inflate(R.layout.__res_0x7f0d154f, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        initNoticeImageView(viewInflate, fragmentActivity, subscribePop);
        initTitleView(viewInflate, subscribePop);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cl__res_0x7f0a157d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2316));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2317));
        }
        return viewInflate;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, getGlobalLayoutListener());
        }
        C0FUV c0fuv = this.panelParams;
        Integer numValueOf = null;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask = c0fuv.LIZJ;
        if (commonSubscribePanelTask != null) {
            str = commonSubscribePanelTask.LIZ;
        } else {
            str = null;
        }
        C0FUV c0fuv2 = this.panelParams;
        if (c0fuv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv2 = null;
        }
        SubscribePop subscribePop = c0fuv2.LIZ;
        if (subscribePop != null) {
            numValueOf = Integer.valueOf(subscribePop.getPopType());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pop_id", str);
        jSONObject.put("pop_type", numValueOf);
        C395160FUp.LIZ("subscribe_result_pop_show", jSONObject);
    }

    private final void initTitleView(View view, SubscribePop subscribePop) {
        Boolean boolValueOf;
        ServiceAccount serviceAccount;
        List<Subcategory> subcategoryList;
        String bigTextAfterSub;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        String textAfterSub = null;
        if (duxTextView != null) {
            if (subscribePop != null) {
                bigTextAfterSub = subscribePop.getBigTextAfterSub();
            } else {
                bigTextAfterSub = null;
            }
            duxTextView.setText(bigTextAfterSub);
            if (!getAutoSwitchDayNight()) {
                C395020FUb.LIZ.getClass();
                C395020FUb.LIZ(duxTextView);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yb6);
        if (textView != null) {
            if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null && (subcategoryList = serviceAccount.getSubcategoryList()) != null) {
                boolean z = true;
                if (!(subcategoryList instanceof Collection) || !subcategoryList.isEmpty()) {
                    Iterator<T> it = subcategoryList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (!(!C394760FTb.LIZJ((Subcategory) it.next()))) {
                            z = false;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                if (subscribePop != null) {
                    textAfterSub = subscribePop.getTextAfterUnSub();
                }
            } else if (subscribePop != null) {
                textAfterSub = subscribePop.getTextAfterSub();
            }
            textView.setText(textAfterSub);
            if (!getAutoSwitchDayNight()) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C0FUV c0fuv = this.panelParams;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        return createPanelContent(fragmentActivityRequireActivity, c0fuv.LIZ);
    }

    private final void initNoticeImageView(final View view, FragmentActivity fragmentActivity, SubscribePop subscribePop) {
        String iconUrlAfterSub;
        final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_k_res_0x7f0a5968);
        if (smartImageView != null && !getAutoSwitchDayNight()) {
            smartImageView.setPlaceholderImage(C847820X7p.LIZIZ(fragmentActivity, R.drawable.__res_0x7f08347e));
        }
        final SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtd);
        if (smartImageView2 != null) {
            TimonTransmit.android_view_View_post(smartImageView2, new Runnable() { // from class: X.03fR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width = view.getWidth();
                    if (width > 0) {
                        smartImageView2.getLayoutParams().height = width / 2;
                        smartImageView2.requestLayout();
                    }
                }
            });
            if (subscribePop != null && (iconUrlAfterSub = subscribePop.getIconUrlAfterSub()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrlAfterSub);
                lightenImageRequestBuilderLoad.into(smartImageView2);
                C0FUV c0fuv = this.panelParams;
                if (c0fuv == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                    c0fuv = null;
                }
                c0fuv.getClass();
                lightenImageRequestBuilderLoad.callerId("common_subscribe_popup");
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.08be
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view2, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                        SmartImageView smartImageView3 = smartImageView;
                        if (smartImageView3 != null) {
                            ViewExtensionsKt.makeGone(smartImageView3);
                        }
                    }
                });
            }
        }
    }
}
