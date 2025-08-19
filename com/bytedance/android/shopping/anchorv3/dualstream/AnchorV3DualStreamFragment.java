package com.bytedance.android.shopping.anchorv3.dualstream;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C02YS;
import X.C0DFG;
import X.C1886380z4z;
import X.C291270BNa;
import X.C343750DSw;
import X.C344690DWm;
import X.C344710DWo;
import X.C357840Dtj;
import X.C359160Dvr;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.AnchorV3GridLayoutManager;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentNpsVersion;
import com.bytedance.android.shopping.anchorv3.commentv2.model.EcCommentNpsExitReason;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment;
import com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM;
import com.bytedance.android.shopping.anchorv3.dualstream.adapter.DualStreamAdapter;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamState;
import com.bytedance.android.shopping.anchorv3.dualstream.model.LoadSource;
import com.bytedance.android.shopping.anchorv3.widget.AnchorV3SwipeRefreshLayout;
import com.bytedance.android.shopping.anchorv3.widget.FixedHeadView;
import com.bytedance.android.shopping.anchorv3.widget.FixedRecyclerView;
import com.bytedance.android.ui.ec.widget.loading.ECSloganLoadingAnimationView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV3DualStreamFragment extends AbsFragment implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory> {
    public static final /* synthetic */ int u = 0;
    public final ReflectViewModelFactory c = new ReflectViewModelFactory();
    public final lifecycleAwareLazy d;
    public FixedRecyclerView e;
    public View f;
    public TextView g;
    public ECSloganLoadingAnimationView h;
    public AnchorV3SwipeRefreshLayout j;
    public View k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public DualStreamAdapter f7028m;
    public PromotionProductCommentSurveyDTO n;
    public boolean o;
    public final boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C344690DWm f7029t;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv3/dualstream/AnchorV3DualStreamFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorV3DualStreamFragment";
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.c;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final DualStreamVM wV() {
        return (DualStreamVM) this.d.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImageCallerContextRegistry.LIZJ(activity);
        }
        ECLiveHybridUtil.unregisterJsEventSubscriber("nps_data_sync", this.f7029t);
    }

    public final int vV() {
        List currentList;
        DualStreamAdapter dualStreamAdapter = this.f7028m;
        if (dualStreamAdapter != null && (currentList = DiffableAdapter.DefaultImpls.getCurrentList(dualStreamAdapter)) != null) {
            return currentList.size();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0DWm] */
    public AnchorV3DualStreamFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DualStreamVM.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 183);
        this.d = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(2), 2));
        this.o = C344710DWo.LIZ(1);
        this.p = C359160Dvr.LIZ(1);
        this.q = true;
        this.f7029t = new IECJsEventSubscriber() { // from class: X.0DWm
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO;
                List currentList;
                List mutableList;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.optInt("version", CommentNpsVersion.DEFAULT.getVersion()) == CommentNpsVersion.NEW_NPS.getVersion()) {
                    AnchorV3DualStreamFragment anchorV3DualStreamFragment = this.LIZ;
                    anchorV3DualStreamFragment.getClass();
                    int iOptInt = params.optInt(MiPushCommandMessage.KEY_REASON, EcCommentNpsExitReason.INVALID_REASON.getReason());
                    if (iOptInt == EcCommentNpsExitReason.SUBMIT.getReason() || iOptInt == EcCommentNpsExitReason.CLOSE.getReason()) {
                        C359160Dvr.LIZIZ(1);
                        DualStreamAdapter dualStreamAdapter = anchorV3DualStreamFragment.f7028m;
                        if (dualStreamAdapter != null && (currentList = DiffableAdapter.DefaultImpls.getCurrentList(dualStreamAdapter)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) currentList)) != null && !mutableList.isEmpty()) {
                            Iterator it = mutableList.iterator();
                            int i = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (it.next() instanceof LynxCellData) {
                                    if (i >= 0) {
                                        mutableList.remove(i);
                                    }
                                } else {
                                    i++;
                                }
                            }
                            DualStreamAdapter dualStreamAdapter2 = anchorV3DualStreamFragment.f7028m;
                            if (dualStreamAdapter2 != null) {
                                DiffableAdapter.DefaultImpls.submitList(dualStreamAdapter2, mutableList);
                            }
                            anchorV3DualStreamFragment.o = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                AnchorV3DualStreamFragment anchorV3DualStreamFragment2 = this.LIZ;
                anchorV3DualStreamFragment2.getClass();
                int iOptInt2 = params.optInt("action", 0);
                if (iOptInt2 != 3) {
                    if (iOptInt2 != 4) {
                        return;
                    }
                    anchorV3DualStreamFragment2.uV();
                    C344710DWo.LIZIZ(1);
                    return;
                }
                FragmentActivity activity = anchorV3DualStreamFragment2.getActivity();
                if (activity != null && (promotionProductCommentSurveyDTO = anchorV3DualStreamFragment2.n) != null) {
                    DualStreamVM dualStreamVMWV = anchorV3DualStreamFragment2.wV();
                    String string = anchorV3DualStreamFragment2.getString(R.string.__res_0x7f112768);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    dualStreamVMWV.getClass();
                    DualStreamVM.al1(params, promotionProductCommentSurveyDTO, activity, string);
                    anchorV3DualStreamFragment2.uV();
                }
                C344710DWo.LIZIZ(1);
            }
        };
    }

    public final void initSubscribe() {
        ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DualStreamState) obj).getDualStreamVO();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DualStreamState) obj).getSurveyV2();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DualStreamState) obj).getNewNpsInfo();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DualStreamState) obj).getHasMore());
            }
        }, null, new Function5<IdentitySubscriber, List<PromotionProductCommentDTO>, PromotionProductCommentSurveyDTO, LynxCellData, Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.5
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, List<PromotionProductCommentDTO> list, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, LynxCellData lynxCellData, Boolean bool) {
                IdentitySubscriber selectSubscribe = identitySubscriber;
                List<PromotionProductCommentDTO> vos = list;
                PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO2 = promotionProductCommentSurveyDTO;
                LynxCellData lynxCellData2 = lynxCellData;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                Intrinsics.checkNotNullParameter(vos, "vos");
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(vos);
                AnchorV3DualStreamFragment anchorV3DualStreamFragment = AnchorV3DualStreamFragment.this;
                if (anchorV3DualStreamFragment.o && promotionProductCommentSurveyDTO2 != null) {
                    anchorV3DualStreamFragment.n = promotionProductCommentSurveyDTO2;
                    int iLIZ = C02YS.LIZ();
                    if (vos.size() > iLIZ - 1) {
                        arrayList.add(iLIZ, promotionProductCommentSurveyDTO2);
                    } else if (vos.size() > 0 && !zBooleanValue) {
                        arrayList.add(promotionProductCommentSurveyDTO2);
                    }
                }
                if (AnchorV3DualStreamFragment.this.p && lynxCellData2 != null) {
                    int iLIZ2 = C02YS.LIZ();
                    if (vos.size() > iLIZ2 - 1) {
                        arrayList.add(iLIZ2, lynxCellData2);
                    } else if (vos.size() > 0 && !zBooleanValue) {
                        arrayList.add(lynxCellData2);
                    }
                }
                DualStreamAdapter dualStreamAdapter = AnchorV3DualStreamFragment.this.f7028m;
                if (dualStreamAdapter != null) {
                    DiffableAdapter.DefaultImpls.submitList(dualStreamAdapter, arrayList);
                }
                return Unit.INSTANCE;
            }
        }, 16, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DualStreamState) obj).getLoadMore());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((DualStreamState) obj).getHasMore());
            }
        }, null, new ALambdaS995S0100000_7(this, 2), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, wV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment.initSubscribe.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DualStreamState) obj).getLoadState();
            }
        }, null, new ALambdaS944S0100000_7(this, 9), 2, null);
        ECLiveHybridUtil.registerJsEventSubscriber("nps_data_sync", this.f7029t);
    }

    public final void uV() {
        List currentList;
        DualStreamAdapter dualStreamAdapter = this.f7028m;
        if (dualStreamAdapter != null) {
            currentList = DiffableAdapter.DefaultImpls.getCurrentList(dualStreamAdapter);
        } else {
            currentList = null;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        if (currentList != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentList, 10));
            int i2 = 0;
            for (Object obj : currentList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(obj);
                if (obj instanceof PromotionProductCommentSurveyDTO) {
                    i = i2;
                }
                arrayList2.add(Unit.INSTANCE);
                i2 = i3;
            }
        }
        arrayList.remove(i);
        DualStreamAdapter dualStreamAdapter2 = this.f7028m;
        if (dualStreamAdapter2 != null) {
            DiffableAdapter.DefaultImpls.submitList(dualStreamAdapter2, arrayList);
        }
        this.o = C344710DWo.LIZ(1);
    }

    public final void xV() {
        Context context;
        AnchorV3SwipeRefreshLayout anchorV3SwipeRefreshLayout = this.j;
        if (anchorV3SwipeRefreshLayout != null) {
            int iLIZIZ = C357840Dtj.LIZIZ(210);
            int iLIZIZ2 = C357840Dtj.LIZIZ(20);
            FixedHeadView fixedHeadView = anchorV3SwipeRefreshLayout.c;
            if (fixedHeadView != null) {
                fixedHeadView.E1(iLIZIZ, iLIZIZ2);
            }
            int iLIZIZ3 = C357840Dtj.LIZIZ(12);
            int iLIZIZ4 = C357840Dtj.LIZIZ(12);
            FixedHeadView fixedHeadView2 = anchorV3SwipeRefreshLayout.c;
            if (fixedHeadView2 != null) {
                fixedHeadView2.D1(iLIZIZ3, iLIZIZ4);
            }
            anchorV3SwipeRefreshLayout.setOnRefreshListener(new ALambdaS838S0100000_7(this, 181));
        }
        TextView textView = this.g;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DWn
                {
                    super(null, null, 3);
                }

                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.g.wV().Yk1(LoadSource.FIRST_LOAD);
                    ECSloganLoadingAnimationView eCSloganLoadingAnimationView = this.g.h;
                    if (eCSloganLoadingAnimationView != null) {
                        eCSloganLoadingAnimationView.setVisibility(0);
                    }
                }
            });
        }
        DualStreamAdapter dualStreamAdapter = new DualStreamAdapter(this);
        dualStreamAdapter.setShowFooter(true);
        dualStreamAdapter.LLLLLIL(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
        FixedRecyclerView fixedRecyclerView = this.e;
        if (fixedRecyclerView != null && (context = fixedRecyclerView.getContext()) != null) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            dualStreamAdapter.c = companion.getColor(context, R.color.TextReverse3);
            dualStreamAdapter.b = companion.getColor(context, R.color.TextReverse3);
        }
        dualStreamAdapter.resetLoadMoreState();
        dualStreamAdapter.r = new ALambdaS838S0100000_7(this, 182);
        this.f7028m = dualStreamAdapter;
        FixedRecyclerView fixedRecyclerView2 = this.e;
        if (fixedRecyclerView2 != null) {
            fixedRecyclerView2.setAdapter(dualStreamAdapter);
        }
        FixedRecyclerView fixedRecyclerView3 = this.e;
        if (fixedRecyclerView3 != null) {
            fixedRecyclerView3.setLayoutManager(new AnchorV3GridLayoutManager());
            fixedRecyclerView3.addItemDecoration(new C291270BNa(0.0f, 0.0f, 8.0f, 7.0f, 8.0f, new AnchorV3DualStreamFragment$initDualStreamAdapter$4$1(C291270BNa.g)));
        }
        String str = this.l;
        if (str != null) {
            DualStreamVM dualStreamVMWV = wV();
            dualStreamVMWV.getClass();
            dualStreamVMWV.b = str;
        }
        wV().Yk1(LoadSource.FIRST_LOAD);
        ECSloganLoadingAnimationView eCSloganLoadingAnimationView = this.h;
        if (eCSloganLoadingAnimationView != null) {
            eCSloganLoadingAnimationView.setVisibility(0);
        }
        FixedRecyclerView fixedRecyclerView4 = this.e;
        if (fixedRecyclerView4 != null) {
            fixedRecyclerView4.addOnScrollListener(new ASListenerS3S0100000_7(this, 4));
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        this.s = z;
        super.setUserVisibleHint(z);
        if (this.k != null && z && this.q) {
            xV();
            initSubscribe();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C0DFG.LIZ(activity, C343750DSw.LIZ());
                ImageCallerContextRegistry.LIZIZ(activity, (C1886380z4z) wV().d.getValue());
            }
            this.q = false;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.k = view;
        this.e = (FixedRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gm9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gwf);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.gvd);
        } else {
            textView = null;
        }
        this.g = textView;
        this.h = (ECSloganLoadingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gm8);
        this.j = (AnchorV3SwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gm__res_0x7f0a2f13);
        if (this.s && this.q) {
            xV();
            initSubscribe();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C0DFG.LIZ(activity, C343750DSw.LIZ());
                ImageCallerContextRegistry.LIZIZ(activity, (C1886380z4z) wV().d.getValue());
            }
            this.q = false;
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0c9e, viewGroup, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
