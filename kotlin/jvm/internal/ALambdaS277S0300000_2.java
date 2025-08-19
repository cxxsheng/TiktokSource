package kotlin.jvm.internal;

import X.AbstractC2228708hW;
import X.C05UZ;
import X.C1699130uCy;
import X.C1936007bP;
import X.C806930VeK;
import X.InterfaceC1935207bH;
import X.InterfaceC707370Ri8;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.LandscapeCacheVideoPresenter;
import com.ss.android.ugc.aweme.profile.tab2.batch_download.BatchDownloadFragment;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public class ALambdaS277S0300000_2 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS277S0300000_2(WatchLaterFinishedActivity watchLaterFinishedActivity, WatchLaterFinishedActivity watchLaterFinishedActivity2, List<? extends Aweme> list, View view) {
        super(0);
        this.$t = view;
        this.l2 = watchLaterFinishedActivity;
        this.l0 = watchLaterFinishedActivity2;
        this.l1 = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        final Function1 function1 = (Function1) aLambdaS277S0300000_2.l0;
        final Function2 function2 = (Function2) aLambdaS277S0300000_2.l2;
        final Function2 function22 = (Function2) aLambdaS277S0300000_2.l1;
        return new InterfaceC707370Ri8() { // from class: X.04Ws
            @Override // X.InterfaceC707370Ri8
            public final void LIZ(Map<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                function1.invoke(params);
            }

            @Override // X.InterfaceC707370Ri8
            public final void LIZIZ(String str, boolean z) {
                function2.invoke(str, Boolean.valueOf(z));
            }

            @Override // X.InterfaceC707370Ri8
            public final void LIZJ(String str, boolean z) {
                function22.invoke(str, Boolean.valueOf(z));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        InterfaceC1935207bH interfaceC1935207bHCreateLiveRoomInstance = ((ILiveRevenueService) ServiceManager.LJIIJ(ILiveRevenueService.class)).createLiveRoomInstance();
        RoomContext roomContext = (RoomContext) aLambdaS277S0300000_2.l2;
        DataCenter dataCenter = (DataCenter) aLambdaS277S0300000_2.l1;
        Context context = (Context) aLambdaS277S0300000_2.l0;
        interfaceC1935207bHCreateLiveRoomInstance.LIZ().LIZIZ(C1936007bP.LIZ, roomContext);
        interfaceC1935207bHCreateLiveRoomInstance.LIZ().LIZIZ(C1936007bP.LIZLLL, dataCenter);
        interfaceC1935207bHCreateLiveRoomInstance.LIZ().LIZIZ(C1936007bP.LJ, context);
        interfaceC1935207bHCreateLiveRoomInstance.start();
        return interfaceC1935207bHCreateLiveRoomInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        DialogFragment dialogFragment;
        if (((C806930VeK) aLambdaS277S0300000_2.l0).LJIILJJIL && (dialogFragment = (DialogFragment) ((Ref.ObjectRef) aLambdaS277S0300000_2.l2).element) != null) {
            dialogFragment.dismiss();
        }
        Function0 function0 = (Function0) aLambdaS277S0300000_2.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        OfflineReportEvent.LJIILIIL(((List) aLambdaS277S0300000_2.l0).size(), 2, "favourite");
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIL((List) aLambdaS277S0300000_2.l0);
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        Context context = ((View) aLambdaS277S0300000_2.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DownLoadUtils.LJIIIZ(downLoadUtils, context, "favourite", null, 60);
        ((BatchDownloadFragment) aLambdaS277S0300000_2.l2).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        ((AIParseContentContainer) aLambdaS277S0300000_2.l2).setVisibility(0);
        FragmentManager supportFragmentManager = ((FragmentActivity) aLambdaS277S0300000_2.l0).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(R.id.___res_0x7f0a0678, (Fragment) aLambdaS277S0300000_2.l1);
        fragmentTransactionBeginTransaction.commitNow();
        ((AIParseContentContainer) aLambdaS277S0300000_2.l2).LJFF();
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((AIParseContentContainer) aLambdaS277S0300000_2.l2, R.id.___res_0x7f0a0678);
        ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver();
        final Fragment fragment = (Fragment) aLambdaS277S0300000_2.l1;
        final AIParseContentContainer aIParseContentContainer = (AIParseContentContainer) aLambdaS277S0300000_2.l2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hsL
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                RecyclerView recyclerView;
                boolean z;
                View view = fragment.getView();
                if (view != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj)) != null) {
                    aIParseContentContainer.p = recyclerView;
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    int iRoundToInt = 0;
                    if (adapter != null && adapter.getItemCount() != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver(), this);
                        AIParseContentContainer aIParseContentContainer2 = aIParseContentContainer;
                        aIParseContentContainer2.getClass();
                        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                        if (adapter2 != null && adapter2.getItemCount() != 0) {
                            ViewParent parent = recyclerView.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup = (ViewGroup) parent;
                            int itemCount = adapter2.getItemCount();
                            int i = 0;
                            int measuredHeight = 0;
                            while (true) {
                                if (i < itemCount) {
                                    RecyclerView.ViewHolder viewHolderCreateViewHolder = adapter2.createViewHolder(viewGroup, adapter2.getItemViewType(i));
                                    adapter2.onBindViewHolder(viewHolderCreateViewHolder, i);
                                    viewHolderCreateViewHolder.itemView.measure(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                                    measuredHeight += viewHolderCreateViewHolder.itemView.getMeasuredHeight() + IMExtKt.LJFF(viewHolderCreateViewHolder.itemView) + IMExtKt.getBottomMargin(viewHolderCreateViewHolder.itemView);
                                    if (measuredHeight > aIParseContentContainer2.c) {
                                        aIParseContentContainer2.l = i;
                                        aIParseContentContainer2.f9861m = measuredHeight;
                                        if (i == adapter2.getItemCount() - 1) {
                                            aIParseContentContainer2.d = measuredHeight;
                                        } else {
                                            z = true;
                                            aIParseContentContainer.r.setVisibility(0);
                                            aIParseContentContainer.s.setVisibility(0);
                                            aIParseContentContainer.q.setVisibility(0);
                                        }
                                    } else {
                                        i++;
                                    }
                                } else {
                                    aIParseContentContainer2.l = adapter2.getItemCount() - 1;
                                    aIParseContentContainer2.f9861m = measuredHeight;
                                    aIParseContentContainer2.d = measuredHeight;
                                    break;
                                }
                            }
                            z = false;
                            AIParseContentContainer aIParseContentContainer3 = aIParseContentContainer;
                            C552300Leb.LIZLLL(aIParseContentContainer3, aIParseContentContainer3.d);
                            aIParseContentContainer.r.setVisibility(8);
                            aIParseContentContainer.s.setVisibility(8);
                            aIParseContentContainer.q.setVisibility(8);
                        } else {
                            z = false;
                            AIParseContentContainer aIParseContentContainer32 = aIParseContentContainer;
                            C552300Leb.LIZLLL(aIParseContentContainer32, aIParseContentContainer32.d);
                            aIParseContentContainer.r.setVisibility(8);
                            aIParseContentContainer.s.setVisibility(8);
                            aIParseContentContainer.q.setVisibility(8);
                        }
                        AIParseContentContainer aIParseContentContainer4 = aIParseContentContainer;
                        aIParseContentContainer4.getClass();
                        RecyclerView.Adapter adapter3 = recyclerView.getAdapter();
                        if (adapter3 != null && adapter3.getItemCount() != 0) {
                            int measuredHeight2 = aIParseContentContainer4.f9861m;
                            ViewParent parent2 = recyclerView.getParent();
                            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup2 = (ViewGroup) parent2;
                            int itemCount2 = adapter3.getItemCount();
                            for (int i2 = aIParseContentContainer4.l + 1; i2 < itemCount2; i2++) {
                                RecyclerView.ViewHolder viewHolderCreateViewHolder2 = adapter3.createViewHolder(viewGroup2, adapter3.getItemViewType(i2));
                                adapter3.onBindViewHolder(viewHolderCreateViewHolder2, i2);
                                viewHolderCreateViewHolder2.itemView.measure(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                                measuredHeight2 += viewHolderCreateViewHolder2.itemView.getMeasuredHeight() + IMExtKt.LJFF(viewHolderCreateViewHolder2.itemView) + IMExtKt.getBottomMargin(viewHolderCreateViewHolder2.itemView);
                            }
                            iRoundToInt = measuredHeight2 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        aIParseContentContainer4.d = iRoundToInt;
                        AIParseContentContainer aIParseContentContainer5 = aIParseContentContainer;
                        int i3 = 100;
                        if (z) {
                            i3 = (int) ((aIParseContentContainer5.c / aIParseContentContainer5.d) * 100);
                        }
                        aIParseContentContainer5.h = i3;
                    }
                }
            }
        });
        AIParseContentContainer aIParseContentContainer2 = (AIParseContentContainer) aLambdaS277S0300000_2.l2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aIParseContentContainer2.q, new ACListenerS40S0100000_2(aIParseContentContainer2, 2070));
        AIParseContentContainer aIParseContentContainer3 = (AIParseContentContainer) aLambdaS277S0300000_2.l2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aIParseContentContainer3.r, new ACListenerS40S0100000_2(aIParseContentContainer3, 2071));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        int i;
        if (C1699130uCy.LJIIIIZZ((Aweme) aLambdaS277S0300000_2.l1)) {
            i = 3;
        } else {
            i = 2;
        }
        OfflineReportEvent.LJIILIIL(1, i, "landscape");
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIJJI(((LandscapeCacheVideoPresenter) aLambdaS277S0300000_2.l2).a);
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "已加入缓存,在离线缓存查看", null, null, 0, true, null, false, 220, null);
        AbstractC2228708hW abstractC2228708hW = ((LandscapeCacheVideoPresenter) aLambdaS277S0300000_2.l2).b;
        if (abstractC2228708hW != null) {
            AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f082bb8, "已添加");
        }
        ((LandscapeCacheVideoPresenter) aLambdaS277S0300000_2.l2).c = true;
        ((C05UZ) ViewModelProviders.of((FragmentActivity) aLambdaS277S0300000_2.l0).get(C05UZ.class)).k.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        int i;
        if (C1699130uCy.LJIIIIZZ((Aweme) aLambdaS277S0300000_2.l1)) {
            i = 3;
        } else {
            i = 2;
        }
        OfflineReportEvent.LJIILIIL(1, i, "landscape");
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIJJI(((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter) aLambdaS277S0300000_2.l2).a);
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "已加入缓存,在离线缓存查看", null, null, 0, true, null, false, 220, null);
        ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter) aLambdaS277S0300000_2.l2).getQuery().find(R.id._14o_res_0x7f0ab693).text("已添加");
        ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter) aLambdaS277S0300000_2.l2).b = true;
        ((C05UZ) ViewModelProviders.of((FragmentActivity) aLambdaS277S0300000_2.l0).get(C05UZ.class)).k.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        NextLiveData<Boolean> nextLiveData = ((WatchLaterFinishedActivity) aLambdaS277S0300000_2.l2).X3().b;
        Boolean bool = Boolean.FALSE;
        nextLiveData.setValue(bool);
        View view = (View) ((WatchLaterFinishedActivity) aLambdaS277S0300000_2.l2).g.getValue();
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        AppCompatImageView appCompatImageViewY3 = ((WatchLaterFinishedActivity) aLambdaS277S0300000_2.l2).Y3();
        if (appCompatImageViewY3 != null) {
            ViewExtensionsKt.LJIIIIZZ(appCompatImageViewY3);
        }
        DuxButton duxButtonZ3 = ((WatchLaterFinishedActivity) aLambdaS277S0300000_2.l2).Z3();
        if (duxButtonZ3 != null) {
            ViewExtensionsKt.LJIIIIZZ(duxButtonZ3);
        }
        OfflineReportEvent.LJIILIIL(((List) aLambdaS277S0300000_2.l0).size(), 2, "watch_later");
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIL((List) aLambdaS277S0300000_2.l0);
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        Context context = ((View) aLambdaS277S0300000_2.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DownLoadUtils.LJIIIZ(downLoadUtils, context, "watch_later", null, 60);
        ((WatchLaterFinishedActivity) aLambdaS277S0300000_2.l2).X3().k.clear();
        ((WatchLaterFinishedActivity) aLambdaS277S0300000_2.l2).X3().d.setValue(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS277S0300000_2 aLambdaS277S0300000_2) {
        NextLiveData<Boolean> nextLiveData = ((WatchLaterListActivity) aLambdaS277S0300000_2.l2).a4().b;
        Boolean bool = Boolean.FALSE;
        nextLiveData.setValue(bool);
        View view = (View) ((WatchLaterListActivity) aLambdaS277S0300000_2.l2).w.getValue();
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        AppCompatImageView appCompatImageViewH4 = ((WatchLaterListActivity) aLambdaS277S0300000_2.l2).h4();
        if (appCompatImageViewH4 != null) {
            ViewExtensionsKt.LJIIIIZZ(appCompatImageViewH4);
        }
        DuxButton duxButtonK4 = ((WatchLaterListActivity) aLambdaS277S0300000_2.l2).k4();
        if (duxButtonK4 != null) {
            ViewExtensionsKt.LJIIIIZZ(duxButtonK4);
        }
        OfflineReportEvent.LJIILIIL(((List) aLambdaS277S0300000_2.l0).size(), 2, "watch_later");
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIL((List) aLambdaS277S0300000_2.l0);
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        Context context = ((View) aLambdaS277S0300000_2.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DownLoadUtils.LJIIIZ(downLoadUtils, context, "watch_later", null, 60);
        ((WatchLaterListActivity) aLambdaS277S0300000_2.l2).a4().k.clear();
        ((WatchLaterListActivity) aLambdaS277S0300000_2.l2).a4().d.setValue(bool);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS277S0300000_2(C806930VeK c806930VeK, C806930VeK c806930VeK2, Ref.ObjectRef<DuxBasicPanel> objectRef, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c806930VeK;
        this.l2 = c806930VeK2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS277S0300000_2(WatchLaterListActivity watchLaterListActivity, WatchLaterListActivity watchLaterListActivity2, List<? extends Aweme> list, View view) {
        super(0);
        this.$t = view;
        this.l2 = watchLaterListActivity;
        this.l0 = watchLaterListActivity2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS277S0300000_2(AIParseContentContainer aIParseContentContainer, FragmentActivity fragmentActivity, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l2 = aIParseContentContainer;
        this.l0 = fragmentActivity;
        this.l1 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS277S0300000_2(Function1 function1, Function1<? super Map<String, String>, Unit> function12, Function2<? super String, ? super Boolean, Unit> function2, Function2<? super String, ? super Boolean, Unit> function22) {
        super(0);
        this.$t = function22;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS277S0300000_2(RoomContext roomContext, DataCenter dataCenter, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = roomContext;
        this.l1 = dataCenter;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS277S0300000_2(List list, List<? extends Aweme> list2, View view, BatchDownloadFragment batchDownloadFragment) {
        super(0);
        this.$t = batchDownloadFragment;
        this.l0 = list;
        this.l1 = list2;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS277S0300000_2(Aweme aweme, com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter landscapeCacheVideoPresenter, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = aweme;
        this.l2 = landscapeCacheVideoPresenter;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS277S0300000_2(Aweme aweme, LandscapeCacheVideoPresenter landscapeCacheVideoPresenter, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = aweme;
        this.l2 = landscapeCacheVideoPresenter;
        this.l0 = fragmentActivity;
    }
}
