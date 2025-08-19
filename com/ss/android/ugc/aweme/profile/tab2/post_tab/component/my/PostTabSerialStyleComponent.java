package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.AbstractC21633419ej;
import X.C039G;
import X.C0O4K;
import X.C19275810Mn;
import X.C19451010wb;
import X.C19512111Fk;
import X.C20610015e3;
import X.C2221951Br4;
import X.C2221971Br6;
import X.C2262311DZy;
import X.C2262461DaD;
import X.C711402jN;
import X.InterfaceC2262161DZj;
import Y.AConsumerS115S0100000_28;
import Y.AObserverS258S0100000_28;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.model.PostTabFragmentViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS269S0300000_47;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes44.dex */
public final class PostTabSerialStyleComponent extends AbsTabComponent implements InterfaceC2262161DZj {

    /* renamed from: m, reason: collision with root package name */
    public static final C2221951Br4 f11878m;
    public static final /* synthetic */ Collection n;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 470));
    public volatile boolean f;
    public Disposable g;
    public Disposable h;
    public PostTabFragmentViewModel i;
    public final SettingApi j;
    public final C20610015e3 k;
    public final C2221971Br6 l;

    /* loaded from: classes38.dex */
    public interface SettingApi {
        @FormUrlEncoded
        @POST("/aweme/v1/user/set/settings/")
        Observable<BaseResponse> setSetting(@Field("field") String str, @Field("value") int i);
    }

    static {
        ArrayList arrayList = new ArrayList(6);
        n = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(105, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(106, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
        f11878m = new C2221951Br4();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return n;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabSerialStyleComponent";
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.15e3] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Br6] */
    public PostTabSerialStyleComponent() {
        Keva.getRepo("keva_repo_profile_component");
        this.j = (SettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(SettingApi.class);
        this.k = new IAccountUserService.IAccountUserChangeListener() { // from class: X.15e3
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "PostTabSerialStyleComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                ((ArrayList) C711402jN.LIZ).clear();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                ((ArrayList) C711402jN.LIZ).clear();
            }
        };
        this.l = new Observer() { // from class: X.1Br6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                final FragmentActivity activity;
                Integer num = (Integer) obj;
                final PostTabSerialStyleComponent postTabSerialStyleComponent = this.a;
                Intrinsics.checkNotNull(num);
                final int iIntValue = num.intValue();
                Fragment fragment = postTabSerialStyleComponent.b;
                if (fragment != null && (activity = fragment.getActivity()) != null) {
                    if (!NetworkUtils.isNetworkAvailable(activity)) {
                        DmtToast.makeNeutralToast(activity, R.string.network_unavailable).show();
                        return;
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (postTabSerialStyleComponent.f) {
                        return;
                    }
                    postTabSerialStyleComponent.f = true;
                    postTabSerialStyleComponent.h = Observable.timer(260L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS269S0300000_47(postTabSerialStyleComponent, (PostTabSerialStyleComponent) objectRef, (Ref.ObjectRef<IDuxToastOperation>) activity, (FragmentActivity) 9), 89), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(496), 89));
                    postTabSerialStyleComponent.g = postTabSerialStyleComponent.j.setSetting("post_serial", iIntValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabSerialStyleComponent$updateSerialStyleSetting$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                            PostSerialType postSerialType;
                            BaseResponse baseResponse2 = baseResponse;
                            postTabSerialStyleComponent.f = false;
                            Disposable disposable = postTabSerialStyleComponent.h;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            C2221951Br4 c2221951Br4 = PostTabSerialStyleComponent.f11878m;
                            IDuxToastOperation iDuxToastOperation = objectRef.element;
                            c2221951Br4.getClass();
                            C2221951Br4.LIZ(iDuxToastOperation);
                            if (baseResponse2.status_code == 0) {
                                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                FragmentActivity fragmentActivity = activity;
                                String string = fragmentActivity.getString(R.string.__res_0x7f1170ca);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                IDuxToastOperation iDuxToastOperationLJFF = duxToastV2.LJFF(fragmentActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                                if (iDuxToastOperationLJFF != null) {
                                    iDuxToastOperationLJFF.makeShow(3000, 17);
                                }
                                if (iIntValue == 1) {
                                    postSerialType = PostSerialType.STAGGER_LAYOUT;
                                } else {
                                    postSerialType = PostSerialType.GRID_LAYOUT;
                                }
                                C2262461DaD.LJIIIIZZ(postSerialType);
                                EventBusWrapper.post(new C19451010wb());
                            } else {
                                DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                                FragmentActivity fragmentActivity2 = activity;
                                String string2 = fragmentActivity2.getString(R.string.__res_0x7f1170c9);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                IDuxToastOperation iDuxToastOperationLJFF2 = duxToastV22.LJFF(fragmentActivity2, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                                if (iDuxToastOperationLJFF2 != null) {
                                    iDuxToastOperationLJFF2.makeShow(3000, 17);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, 89), new AConsumerS115S0100000_28((Function1) new ALambdaS269S0300000_47(postTabSerialStyleComponent, (PostTabSerialStyleComponent) objectRef, (Ref.ObjectRef<IDuxToastOperation>) activity, (FragmentActivity) 10), 89));
                }
            }
        };
    }

    public final void LJIIIZ(Boolean bool) {
        if (C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported() && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                Intrinsics.areEqual((Object) null, bool2);
            }
        }
    }

    @Override // X.InterfaceC2262161DZj
    public final void Ae1(List<? extends Aweme> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save profile date: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null) {
            ((ArrayList) C711402jN.LIZ).clear();
            for (Aweme aweme : list) {
                if (aweme != null && aweme.getAid() != null && aweme.getVideo() != null) {
                    ((ArrayList) C711402jN.LIZ).add(aweme);
                }
            }
        }
    }

    @Override // X.InterfaceC2262161DZj
    public final void onRefreshResult(List<Aweme> list) {
        InterfaceC2262161DZj interfaceC2262161DZj;
        if ((this.b instanceof C2262311DZy) && C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported()) {
            Fragment fragment = this.b;
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabMyFragment");
            PostAwemeModel postAwemeModel = ((PostTabFragment2) fragment).v.a;
            if (postAwemeModel != null && !postAwemeModel.a && (interfaceC2262161DZj = (InterfaceC2262161DZj) LIZJ(InterfaceC2262161DZj.class)) != null) {
                interfaceC2262161DZj.Ae1(list);
                Fragment fragment2 = this.b;
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabMyFragment");
                ProfileViewModel profileViewModel = ((PostTabFragment2) fragment2).y;
                if (profileViewModel != null) {
                    profileViewModel.kl1();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        PostTabFragmentViewModel postTabFragmentViewModel;
        MutableLiveData<Integer> mutableLiveDataZk1;
        AbstractC21633419ej abstractC21633419ej;
        if (i == 101) {
            PostTabFragmentViewModel.Companion companion = PostTabFragmentViewModel.Companion;
            Fragment fragment = this.b;
            companion.getClass();
            this.i = PostTabFragmentViewModel.Companion.LIZ(fragment);
            return;
        }
        Boolean boolValueOf = null;
        if (i == 102) {
            AccountProxyService.userService().addUserChangeListener(this.k);
            FragmentActivity fragmentActivityLIZLLL = LIZLLL();
            if (fragmentActivityLIZLLL != null && (abstractC21633419ej = (AbstractC21633419ej) this.e.getValue()) != null) {
                abstractC21633419ej.ul1(fragmentActivityLIZLLL, new AObserverS258S0100000_28(this, 20));
            }
            PostTabFragmentViewModel postTabFragmentViewModel2 = this.i;
            if (postTabFragmentViewModel2 != null) {
                MutableLiveData<Integer> mutableLiveDataZk12 = postTabFragmentViewModel2.Zk1();
                if (mutableLiveDataZk12 != null) {
                    mutableLiveDataZk12.removeObserver(this.l);
                }
                Fragment fragment2 = this.b;
                if ((fragment2 instanceof LifecycleOwner) && fragment2 != null && (postTabFragmentViewModel = this.i) != null && (mutableLiveDataZk1 = postTabFragmentViewModel.Zk1()) != null) {
                    mutableLiveDataZk1.observe(fragment2, this.l);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 103) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume");
            Fragment fragment3 = this.b;
            if (fragment3 != null) {
                boolValueOf = Boolean.valueOf(fragment3.getUserVisibleHint());
            }
            sb.append(boolValueOf);
            StringBuilderCache.release(sb);
            Fragment fragment4 = this.b;
            if (fragment4 != null && fragment4.getUserVisibleHint()) {
                LJIIIZ(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i == 104) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPause");
            Fragment fragment5 = this.b;
            if (fragment5 != null) {
                boolValueOf = Boolean.valueOf(fragment5.getUserVisibleHint());
            }
            sb2.append(boolValueOf);
            StringBuilderCache.release(sb2);
            Fragment fragment6 = this.b;
            if (fragment6 != null && fragment6.getUserVisibleHint()) {
                LJIIIZ(Boolean.FALSE);
                return;
            }
            return;
        }
        if (i == 105) {
            if ((c039g instanceof C19275810Mn) && c039g != null) {
                LJIIIZ(((C19275810Mn) c039g).LIZ);
                return;
            }
            return;
        }
        if (i == 106) {
            AccountProxyService.userService().removeUserChangeListener(this.k);
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.h;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
    }
}
