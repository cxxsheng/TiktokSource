package com.bytedance.android.livesdk.wgamex.gameinvite;

import X.AbstractC21237917x8;
import X.C07KC;
import X.C0XNL;
import X.C1478810oTc;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21205817rx;
import X.C21237417x3;
import X.C21237517x4;
import X.C21237717x6;
import X.C21237817x7;
import X.C21238017x9;
import X.C21238117xA;
import X.C286290B3w;
import X.C941030aUE;
import X.C945080aal;
import Y.ACListenerS563S0100000_43;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorInviteDialogFragment extends LiveDialogFragment implements View.OnClickListener {
    public static final C21237417x3 Companion = new C21237417x3();
    public Disposable countDownDisposable;
    public DataCenter dataCenter;
    public DialogInterface.OnDismissListener dismissListener;
    public long gameId;
    public boolean isNeedShowStatusBar;
    public AnchorInviteViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isPortrait = true;
    public final CompositeDisposable tasks = new CompositeDisposable();

    @JvmStatic
    public static final AnchorInviteDialogFragment newInstance(DataCenter dataCenter, AnchorInviteViewModel anchorInviteViewModel, long j, long j2, DialogInterface.OnDismissListener onDismissListener) {
        Companion.getClass();
        return C21237417x3.LIZ(dataCenter, anchorInviteViewModel, j2, onDismissListener);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnchorInviteDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.tasks.clear();
        Disposable disposable = this.countDownDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDestroy();
    }

    public AnchorInviteDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    private final void setCommonText() {
        ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(getString(R.string.__res_0x7f11b37c));
        ((TextView) _$_findCachedViewById(R.id.ygq)).setText(getString(R.string.__res_0x7f11b36e));
        ((TextView) _$_findCachedViewById(R.id.wxt)).setText(getString(R.string.__res_0x7f11b369));
    }

    private final void showInviteDialog() {
        if (getContext() == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        C07KC c07kc = new C07KC(context);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b10f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c07kc.LIZ(strLJJIII, new DialogInterface.OnClickListener() { // from class: X.0mn5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int i) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }
        });
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b115);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c07kc.LIZIZ(strLJJIII2, new ACListenerS563S0100000_43(this, 2));
        c07kc.LIZIZ = getString(R.string.__res_0x7f11b379);
        c07kc.LIZJ();
    }

    private final boolean bindDialog(Disposable disposable) {
        return this.tasks.add(disposable);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissListener");
            onDismissListener = null;
        }
        onDismissListener.onDismiss(dialog);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120be1);
        AnchorInviteViewModel anchorInviteViewModel = this.viewModel;
        if (anchorInviteViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            anchorInviteViewModel = null;
        }
        Disposable disposableSubscribe = RxUtilKt.LIZLLL(anchorInviteViewModel.f).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 397), 219));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        bindDialog(disposableSubscribe);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        int i;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (this.isPortrait && DigHoleScreenUtil.LIZIZ(getContext(), this.isPortrait, true)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            }
            if (this.isPortrait) {
                i = 80;
            } else {
                i = 8388613;
            }
            window.setGravity(i);
            window.setSoftInputMode(48);
            if (this.isNeedShowStatusBar) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                window.setAttributes(attributes);
                return;
            }
            window.setLayout(-1, -1);
        }
    }

    public void com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment__onClick$___twin___(View view) {
        Integer numValueOf;
        AnchorInviteViewModel anchorInviteViewModel = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id._2h9_res_0x7f0ab954) {
                if (!NetworkUtils.isNetworkAvailable(getContext())) {
                    C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11947c);
                    return;
                }
                AnchorInviteViewModel anchorInviteViewModel2 = this.viewModel;
                if (anchorInviteViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    anchorInviteViewModel2 = null;
                }
                if (anchorInviteViewModel2.e instanceof C21237517x4) {
                    AnchorInviteViewModel anchorInviteViewModel3 = this.viewModel;
                    if (anchorInviteViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        anchorInviteViewModel = anchorInviteViewModel3;
                    }
                    anchorInviteViewModel.getClass();
                    Observable<C941030aUE<GameInviteResponse>> observableCancel = ((GameInviteRetrofitApi) LiveClient.get().getService(GameInviteRetrofitApi.class)).cancel(anchorInviteViewModel.b);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Disposable disposableSubscribe = observableCancel.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43(anchorInviteViewModel, 220), RxUtil.LIZIZ);
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    ((CompositeDisposable) anchorInviteViewModel.h.getValue()).add(disposableSubscribe);
                    ((TextView) _$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setEnabled(false);
                    return;
                }
                AnchorInviteViewModel anchorInviteViewModel4 = this.viewModel;
                if (anchorInviteViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    anchorInviteViewModel4 = null;
                }
                if (!(anchorInviteViewModel4.e instanceof C21237817x7)) {
                    AnchorInviteViewModel anchorInviteViewModel5 = this.viewModel;
                    if (anchorInviteViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        anchorInviteViewModel = anchorInviteViewModel5;
                    }
                    if (!(anchorInviteViewModel.e instanceof C21237717x6)) {
                        return;
                    }
                }
                showInviteDialog();
                return;
            }
            if (numValueOf.intValue() == R.id.v8x) {
                dismissAllowingStateLoss();
            }
        }
    }

    public static void com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnchorInviteDialogFragment anchorInviteDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorInviteDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, anchorInviteDialogFragment.getClass().getName());
            com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorInviteDialogFragment, view);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LiveImageUtils.LJIIZILJ((HSImageView) _$_findCachedViewById(R.id.b1), C21205817rx.LIZ.getValue().LIZ(), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2h9_res_0x7f0ab954), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.v8x), this);
    }

    public static void com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnchorInviteDialogFragment anchorInviteDialogFragment, View view) {
        String simpleName;
        anchorInviteDialogFragment.com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(anchorInviteDialogFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.wg.gam34.AnchorInviteDialogFragment", "com_bytedance_android_livesdk_wgamex_gameinvite_AnchorInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void updateState(AbstractC21237917x8 abstractC21237917x8, AbstractC21237917x8 abstractC21237917x82) {
        Resources resources;
        Resources resources2;
        Disposable disposable = this.countDownDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        if (abstractC21237917x82 instanceof C21238117xA) {
            dismissAllowingStateLoss();
            return;
        }
        Drawable drawable = null;
        if (!(abstractC21237917x82 instanceof C21237717x6) && !(abstractC21237917x82 instanceof C21237817x7)) {
            if (abstractC21237917x82 instanceof C21237517x4) {
                if (((C21237517x4) abstractC21237917x82).LIZ.LJ == 1) {
                    AnchorInviteViewModel anchorInviteViewModel = this.viewModel;
                    if (anchorInviteViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        anchorInviteViewModel = null;
                    }
                    C21238017x9 c21238017x9 = anchorInviteViewModel.d;
                    if (c21238017x9 != null) {
                        ((TextView) _$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setText(getString(R.string.__res_0x7f11b36a));
                        ((TextView) _$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                        View view_$_findCachedViewById = _$_findCachedViewById(R.id._2h9_res_0x7f0ab954);
                        Context context = getContext();
                        if (context != null && (resources2 = context.getResources()) != null) {
                            drawable = resources2.getDrawable(R.drawable.__res_0x7f08732e);
                        }
                        view_$_findCachedViewById.setBackground(drawable);
                        ImageModel imageModelGenBy = ImageModel.genBy(c21238017x9.LIZ);
                        TransmitHandler transmitHandler = ImageLoader.LIZ;
                        new C286290B3w(imageModelGenBy).LIZ((HSImageView) _$_findCachedViewById(R.id.mpc));
                    }
                    setCommonText();
                    ((TextView) _$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setEnabled(true);
                    return;
                }
                dismissAllowingStateLoss();
                return;
            }
            dismissAllowingStateLoss();
            return;
        }
        AnchorInviteViewModel anchorInviteViewModel2 = this.viewModel;
        if (anchorInviteViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            anchorInviteViewModel2 = null;
        }
        C21238017x9 c21238017x92 = anchorInviteViewModel2.d;
        if (c21238017x92 != null) {
            ((TextView) _$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setText(getString(R.string.__res_0x7f11b36b));
            ((TextView) _$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._2h9_res_0x7f0ab954);
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                drawable = resources.getDrawable(R.drawable.__res_0x7f08725b);
            }
            view_$_findCachedViewById2.setBackground(drawable);
            ImageModel imageModelGenBy2 = ImageModel.genBy(c21238017x92.LIZ);
            TransmitHandler transmitHandler2 = ImageLoader.LIZ;
            new C286290B3w(imageModelGenBy2).LIZ((HSImageView) _$_findCachedViewById(R.id.mpc));
        }
        setCommonText();
        ((TextView) _$_findCachedViewById(R.id._2h9_res_0x7f0ab954)).setEnabled(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4374, viewGroup, false);
    }
}
