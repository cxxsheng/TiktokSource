package com.ss.android.ugc.aweme.shortvideo.cocreate.search;

import X.C0G5R;
import X.C430390GnS;
import X.C430450GnY;
import X.C430460GnZ;
import X.C430970GoO;
import X.C941120aUN;
import X.InterfaceC1512505pI;
import X.InterfaceC2244531CmO;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS97S0100000_9;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.ICoSearchApi;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchPreParams;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import com.ss.android.ugc.aweme.shortvideo.exclude.ListViewModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes2.dex */
public final class CoCreateSearchFragment extends Fragment implements WeakHandler.IHandler, SceneInterface {
    public static final /* synthetic */ int n = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public InterfaceC2244531CmO d;
    public C430450GnY e;
    public C430390GnS f;
    public CommonPanelParams g;
    public CoCreateMobParam h;
    public Boolean j;
    public final WeakHandler k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12374m;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/cocreate/search/CoCreateSearchFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CoCreateSearchFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f = null;
        QmiHandler.removeMessages2(this.k, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final CoCreateUserSearchAdapter uV() {
        return (CoCreateUserSearchAdapter) this.f12374m.getValue();
    }

    public CoCreateSearchFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CoCreateSearchFragment_<init>_mWeakHandler");
        this.k = weakHandler;
        this.f12374m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 213));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C430390GnS c430390GnS;
        if (message != null && message.what == 0 && (c430390GnS = this.f) != null) {
            c430390GnS.search(this.l);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        C430390GnS c430390GnS;
        MutableLiveData<String> mutableLiveData;
        Fragment parentFragment;
        super.onActivityCreated(bundle);
        final CommonPanelParams commonPanelParams = this.g;
        C430450GnY c430450GnY = null;
        if (commonPanelParams != null) {
            final CoCreateMobParam coCreateMobParam = this.h;
            c430390GnS = (C430390GnS) ViewModelProviders.of(this, new ViewModelProvider.Factory(commonPanelParams, coCreateMobParam) { // from class: X.0GoN
                public final CommonPanelParams a;
                public final CoCreateMobParam b;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new C430390GnS(this.a, this.b);
                }

                {
                    Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
                    this.a = commonPanelParams;
                    this.b = coCreateMobParam;
                }
            }).get(C430390GnS.class);
        } else {
            c430390GnS = null;
        }
        this.f = c430390GnS;
        CommonPanelParams commonPanelParams2 = this.g;
        if (commonPanelParams2 != null && (parentFragment = getParentFragment()) != null) {
            c430450GnY = (C430450GnY) ViewModelProviders.of(parentFragment, new C430970GoO(commonPanelParams2)).get(C430450GnY.class);
        }
        this.e = c430450GnY;
        if (c430450GnY != null && (mutableLiveData = c430450GnY.g) != null) {
            mutableLiveData.observe(this, new C430460GnZ(new ALambdaS893S0100000_9(this, 480)));
        }
        C430390GnS c430390GnS2 = this.f;
        if (c430390GnS2 != null) {
            ListViewModel.Zk1(c430390GnS2, this, C0G5R.LIZ(new ALambdaS840S0100000_9(this, 214), new ALambdaS893S0100000_9(this, 481), new ALambdaS946S0100000_9(this, 40)), C0G5R.LIZ(new ALambdaS840S0100000_9(this, 215), new ALambdaS893S0100000_9(this, 482), new ALambdaS946S0100000_9(this, 41)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.tc9);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(uV());
        final Context context = recyclerView.getContext();
        recyclerView.addOnScrollListener(new C941120aUN(context) { // from class: X.0GnX
            @Override // X.C941120aUN, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                MutableLiveData<Unit> mutableLiveData;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                C430450GnY c430450GnY = this.b.e;
                if (c430450GnY != null && (mutableLiveData = c430450GnY.h) != null) {
                    mutableLiveData.setValue(Unit.INSTANCE);
                }
            }
        });
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.xf__res_0x7f0a9969);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        ACListenerS46S0100000_9 aCListenerS46S0100000_9 = new ACListenerS46S0100000_9(this, 22);
        builderCreateDefaultBuilder.getClass();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderCreateDefaultBuilder.LIZ);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(builderCreateDefaultBuilder.LIZLLL, aCListenerS46S0100000_9);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.LJFF("搜索内容为空");
        builder2.LIZJ("没有搜索到相关的用户");
        builderCreateDefaultBuilder.setEmptyViewStatus(builder2.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        uV().o = new InterfaceC1512505pI() { // from class: X.0GnT
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C430390GnS c430390GnS = this.a.f;
                if (c430390GnS != null) {
                    ((LiveData) c430390GnS.d.getValue()).setValue(1);
                    CoSearchPreParams coSearchPreParams = new CoSearchPreParams();
                    StringBuilder sb = new StringBuilder();
                    if (!((ArrayList) c430390GnS.h).isEmpty()) {
                        sb.append(((CoSearchUser) ((ArrayList) c430390GnS.h).get(0)).LJII());
                        int size = ((ArrayList) c430390GnS.h).size();
                        for (int i = 1; i < size; i++) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb.append(((CoSearchUser) ((ArrayList) c430390GnS.h).get(i)).LJII());
                        }
                    }
                    coSearchPreParams.LIZ(sb.toString());
                    ICoSearchApi.LIZ.getClass();
                    ICoSearchApi iCoSearchApiLIZ = C430410GnU.LIZ();
                    String str = c430390GnS.g;
                    if (str == null) {
                        str = "";
                    }
                    String json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, coSearchPreParams);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    c430390GnS.i.add(iCoSearchApiLIZ.searchCoCreateUser(str, json).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(c430390GnS, 483), 50), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(c430390GnS, 484), 50)));
                }
            }
        };
        if (SettingsManager.getInstance().getBooleanValue("coproduce_search_view_use_full_page", false) && Intrinsics.areEqual(this.j, Boolean.FALSE)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pe__res_0x7f0a66e4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xf__res_0x7f0a9969);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                layoutParams2.height = ((ScreenUtils.getFullScreenHeight(getContext()) - ScreenUtils.getStatusBarHeight()) - KeyboardUtils.getKeyBoardHeightInPx()) - UtilityKotlinExtentionsKt.getDpInt(44);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1279, viewGroup, false);
    }
}
