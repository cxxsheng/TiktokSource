package com.ss.android.ugc.aweme.socialnotice.fans;

import X.C110Z;
import X.C1289380jY5;
import X.C1298300jmT;
import X.C1301950jsM;
import X.C158Z;
import X.C19391710n2;
import X.C19394410nT;
import X.C19448610wD;
import X.C205139158s;
import X.C512350JwM;
import X.InterfaceC1738340vED;
import X.InterfaceC1866050yYC;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.following.fans.FansToolsEntry;
import com.ss.android.ugc.aweme.following.fans.FansToolsNoticeEntry;
import com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.FansNoticeRemoveFollowExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.FansNoticeListFragment;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class FansDetailPadFragment extends AmeBaseFragment implements InterfaceC1866050yYC {
    public TextView c;
    public View d;
    public TextView e;
    public TextView f;
    public View g;
    public ImageView h;
    public ImageView j;
    public ImageView k;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 623));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12716m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 772));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(704));
    public final CompositeDisposable o = new CompositeDisposable();
    public InterfaceC1738340vED p;

    @Override // X.InterfaceC1866050yYC
    public final String AE() {
        return "fans_session";
    }

    @Override // X.InterfaceC1866050yYC
    public final void WM(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/socialnotice/fans/FansDetailPadFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FansDetailPadFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("fans");
        return analysis;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.o;
        if (!compositeDisposable.isDisposed()) {
            compositeDisposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        String strLIZIZ = C110Z.LIZIZ(0);
        if (strLIZIZ != null) {
            C1289380jY5.LJFF(1, "message", strLIZIZ, null);
        }
    }

    @Override // X.InterfaceC1866050yYC
    public final boolean HT() {
        if (Intrinsics.areEqual(((C1298300jmT) this.l.getValue()).a.getValue(), Boolean.TRUE)) {
            return false;
        }
        InterfaceC1738340vED interfaceC1738340vED = this.p;
        if (interfaceC1738340vED != null) {
            interfaceC1738340vED.HR(this, true);
        }
        return true;
    }

    @Override // X.InterfaceC1866050yYC
    public final void lu(InterfaceC1738340vED container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.p = container;
    }

    @Override // X.InterfaceC1866050yYC
    public final void vN(int i, boolean z) {
        IMExtKt.setValueSafely(((C1298300jmT) this.l.getValue()).a, Boolean.valueOf(z));
        if (!z) {
            TextView textView = this.e;
            if (textView != null) {
                C205139158s.LIZIZ.LJJI(textView);
            }
            ImageView imageView = this.k;
            if (imageView != null) {
                C158Z.LIZIZ.LJIL(imageView);
            }
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                ViewExtentionKt.LIZIZ(imageView2, true);
                return;
            }
            return;
        }
        ImageView imageView3 = this.k;
        if (imageView3 != null) {
            ViewExtentionKt.LIZIZ(imageView3, false);
        }
        TextView textView2 = this.e;
        if (textView2 == null) {
            return;
        }
        ViewExtentionKt.LIZIZ(textView2, false);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        int iDip2Px;
        Bundle arguments;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Disposable disposableSubscribe;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.opv);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text_right);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4oj_res_0x7f0ac6f2);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_5);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mi8);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        View view2 = this.d;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(getContext());
        }
        Object value = this.l.getValue();
        getResources().getConfiguration();
        value.getClass();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("pad_init_orientation_is_land_scope");
        } else {
            z = false;
        }
        IMExtKt.setValueSafely(((C1298300jmT) this.l.getValue()).a, Boolean.valueOf(z));
        ImageView imageView = this.k;
        if (imageView != null) {
            ViewExtentionKt.LIZIZ(imageView, !z);
        }
        TextView textView = this.e;
        if (textView != null) {
            ViewExtentionKt.LIZIZ(textView, !z);
        }
        ImageView imageView2 = this.k;
        if (imageView2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, imageView2, new ALambdaS922S0100000_38(this, 899));
        }
        IRelationFansToolsService iRelationFansToolsService = C1301950jsM.LIZ;
        if (iRelationFansToolsService.LJIIJ()) {
            View view3 = this.g;
            if (view3 != null) {
                view3.setBackground(SkinResourceManager.INSTANCE.getDotBackground(view3.getContext(), R.drawable.__res_0x7f085c2d));
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText(getString(R.string.__res_0x7f110b3d));
                Observable<Boolean> observableLIZJ = iRelationFansToolsService.LIZJ(FansToolsNoticeEntry.IM_FOLLOWER_MESSAGE);
                if (observableLIZJ != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS922S0100000_38(this, 901), 94))) != null) {
                    this.o.add(disposableSubscribe);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: X.0LZJ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ViewEventTracker.onViewClick(view4);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view4);
                        } else {
                            OperateMonitor.onClick(view4, C0LZJ.class.getName());
                            LIZ(this, view4);
                        }
                    }

                    public static void LIZ(C0LZJ c0lzj, View view4) {
                        c0lzj.getClass();
                        String simpleName = null;
                        C1301950jsM.LIZ.LJI(FansToolsEntry.MESSAGE_FANS, null, null);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c0lzj.toString());
                                sb.append(',');
                                if (view4 != null) {
                                    simpleName = view4.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.fan2.FansDetailPadFragment$initFansToolsEntranceView$2$2", "com_ss_android_ugc_aweme_socialnotice_fans_FansDetailPadFragment$initFansToolsEntranceView$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            ImageView imageView3 = this.h;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "message_fans");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_fanstong_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.fans.FansDetailPadFragment", "com.ss.android.ugc.aweme.socialnotice.fans.FansDetailPadFragment", "initFansToolsEntranceView", "()V", "0");
        } else {
            if (((Boolean) this.n.getValue()).booleanValue()) {
                ImageView imageView4 = this.j;
                if (imageView4 != null) {
                    ViewExtentionKt.LIZIZ(imageView4, !((Boolean) FansNoticeRemoveFollowExperiment.LIZ.getValue()).booleanValue());
                }
                ImageView imageView5 = this.j;
                if (imageView5 != null) {
                    ViewExtensionFunctionsKt.onDebounceClick(500L, imageView5, new ALambdaS903S0100000_19(this, 651));
                }
            }
            ImageView imageView6 = this.h;
            if (imageView6 != null) {
                imageView6.setImageResource(R.drawable.__res_0x7f085c53);
            }
            Context context = getContext();
            if (context != null) {
                iDip2Px = (int) UIUtils.dip2Px(context, 10.0f);
            } else {
                iDip2Px = 0;
            }
            ImageView imageView7 = this.h;
            if (imageView7 != null) {
                imageView7.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            }
            ImageView imageView8 = this.h;
            if (imageView8 != null) {
                imageView8.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView8, new ACListenerS56S0100000_19(imageView8, 77));
            }
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        if (((Boolean) this.n.getValue()).booleanValue() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mb8)) != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (SocialNoticeLargeFontOptExp.LIZ()) {
            if (NotificationDetailAdaptLargeFontExp.LIZ()) {
                C19448610wD.LIZLLL(this.c, 17);
                C19448610wD.LIZLLL(this.f, 15);
                TextView textView4 = this.e;
                if (textView4 != null) {
                    textView4.setMinWidth(C19448610wD.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    C19448610wD.LJ(textView4, -1, 20);
                    C19448610wD.LIZLLL(textView4, 12);
                }
                C19448610wD.LIZIZ(this.k);
                C19448610wD.LIZIZ(this.j);
                C19448610wD.LIZIZ(this.h);
            }
        } else {
            C19448610wD.LIZJ(this.c, 17);
            C19448610wD.LIZJ(this.f, 15);
            C19448610wD.LIZJ(this.e, 12);
            C19448610wD.LJ(this.k, 36, 44);
            C19448610wD.LJ(this.j, 44, 44);
            C19448610wD.LJ(this.h, 44, 44);
        }
        MutableLiveData<Boolean> mutableLiveData = ((C19394410nT) this.f12716m.getValue()).a;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData.observe(this, new C512350JwM(new ALambdaS922S0100000_38(this, 900)));
        TextView textView5 = this.c;
        if (textView5 != null) {
            textView5.setText(C19391710n2.LIZIZ.LJJIIJZLJL().LIZIZ());
        }
        if (IMProxy.get().getExperimentService().LLIIII() && (arguments = getArguments()) != null) {
            arguments.putSerializable("modify_back_ground_color", Boolean.TRUE);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("IFansNoticeListFragment");
        if (fragmentFindFragmentByTag == null) {
            Bundle arguments3 = getArguments();
            fragmentFindFragmentByTag = new FansNoticeListFragment();
            fragmentFindFragmentByTag.setArguments(arguments3);
        }
        fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, "IFansNoticeListFragment");
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d04df, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i, permissions, grantResults);
        if (i == 1) {
            AwemePermissionUtils.onRequestPermissionsResult(getActivity(), i, permissions, grantResults);
        }
    }
}
