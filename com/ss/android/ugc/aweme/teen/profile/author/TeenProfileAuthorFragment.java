package com.ss.android.ugc.aweme.teen.profile.author;

import X.AbstractC1304410jwK;
import X.AbstractC1307960k23;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1305000jxH;
import X.C1305130jxU;
import X.C1305140jxV;
import X.C1305150jxW;
import X.C1305620jyH;
import X.C2227108hG;
import X.InterfaceC1303900jvV;
import X.InterfaceC1305010jxI;
import X.InterfaceC1323930kRo;
import Y.AConsumerS115S0100000_28;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorFragment;
import com.ss.android.ugc.aweme.teen.profile.author.view.TeenProfileAuthorHeadView;
import com.ss.android.ugc.aweme.teen.profile.author.view.TeenProfileAuthorTitleBar;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenProfileAuthorFragment extends TeenAmeBaseFragment implements InterfaceC1323930kRo, InterfaceC1303900jvV {
    public C1305000jxH j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12984m;
    public boolean n;
    public boolean o;
    public boolean p;
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 682));
    public final C1305150jxW q = new AbstractC1307960k23() { // from class: X.0jxW
        @Override // X.AbstractC1307960k23
        public final void LIZIZ() {
            TeenProfileAuthorFragment teenProfileAuthorFragment = this.LIZ;
            teenProfileAuthorFragment.k = true;
            teenProfileAuthorFragment.l = true;
            teenProfileAuthorFragment.LLILZLL();
        }
    };
    public final C1305140jxV r = new InterfaceC1305010jxI() { // from class: X.0jxV
        @Override // X.InterfaceC1305010jxI
        public final void LIZ() {
        }

        @Override // X.InterfaceC1305010jxI
        public final void LIZIZ(int i) {
            DampScrollableLayout dampScrollableLayout;
            if (this.LIZ.isViewValid() && i == 0 && (dampScrollableLayout = (DampScrollableLayout) this.LIZ._$_findCachedViewById(R.id.z47)) != null) {
                dampScrollableLayout.setCanScrollUp(false);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/author/TeenProfileAuthorFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenProfileAuthorFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.q);
        this.g.clear();
    }

    @Override // X.InterfaceC1303900jvV
    public final void scrollToTop() {
        DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) _$_findCachedViewById(R.id.z47);
        if (dampScrollableLayout != null) {
            dampScrollableLayout.LJJIIJZLJL(false);
        }
    }

    public final C2227108hG zV() {
        return (C2227108hG) this.h.getValue();
    }

    public final void BV() {
        AbstractC1304410jwK abstractC1304410jwK;
        C1305000jxH c1305000jxH = this.j;
        if (c1305000jxH != null && (abstractC1304410jwK = c1305000jxH.o) != null) {
            abstractC1304410jwK.bl1(new C1305130jxU<>(0, new ArrayList(), (Integer) null, 12));
        }
        DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) _$_findCachedViewById(R.id.z47);
        if (dampScrollableLayout != null) {
            dampScrollableLayout.LIZJ(null);
        }
        DampScrollableLayout dampScrollableLayout2 = (DampScrollableLayout) _$_findCachedViewById(R.id.z47);
        if (dampScrollableLayout2 != null) {
            dampScrollableLayout2.setCanScrollUp(false);
        }
    }

    public final void CV() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        int top;
        int iLJIIL;
        C1305000jxH c1305000jxH = this.j;
        View viewLJJI = null;
        if (c1305000jxH != null) {
            viewLJJI = c1305000jxH.LJJI();
        }
        if (!(viewLJJI instanceof RecyclerView) || (recyclerView = (RecyclerView) viewLJJI) == null || (layoutManager = recyclerView.getLayoutManager()) == null || (childAt = layoutManager.getChildAt(layoutManager.getChildCount() - 1)) == null) {
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z45);
        if (view_$_findCachedViewById != null) {
            top = view_$_findCachedViewById.getTop();
        } else {
            top = 0;
        }
        int bottom = childAt.getBottom() + top;
        View view = getView();
        if (view == null || (iLJIIL = view.getHeight()) <= 0) {
            iLJIIL = UiExtKt.LJIIL();
        }
        int i = bottom - iLJIIL;
        DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) _$_findCachedViewById(R.id.z47);
        if (dampScrollableLayout != null) {
            dampScrollableLayout.setMaxScrollHeight(i);
        }
    }

    public final void LLILZLL() {
        MutableLiveData<String> mutableLiveData;
        String value;
        MutableLiveData<String> mutableLiveData2;
        String value2;
        if (!this.d) {
            return;
        }
        if (this.k) {
            this.k = false;
            C2227108hG c2227108hGZV = zV();
            if (c2227108hGZV != null && (value2 = c2227108hGZV.a.getValue()) != null) {
                TeenProfileApi.LIZ.getClass();
                c2227108hGZV.f = TeenProfileApi.Companion.LIZ().getUserOther(value2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(c2227108hGZV, 505), 113), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(568), 113));
            }
        }
        if (this.l) {
            this.l = false;
            C1305000jxH c1305000jxH = this.j;
            String value3 = null;
            if (c1305000jxH != null) {
                C2227108hG c2227108hGZV2 = zV();
                if (c2227108hGZV2 != null && (mutableLiveData2 = c2227108hGZV2.a) != null) {
                    value = mutableLiveData2.getValue();
                } else {
                    value = null;
                }
                c1305000jxH.MV(value);
            }
            C1305000jxH c1305000jxH2 = this.j;
            if (c1305000jxH2 != null) {
                C2227108hG c2227108hGZV3 = zV();
                if (c2227108hGZV3 != null && (mutableLiveData = c2227108hGZV3.c) != null) {
                    value3 = mutableLiveData.getValue();
                }
                AbstractC1304410jwK abstractC1304410jwK = c1305000jxH2.o;
                if (abstractC1304410jwK != null) {
                    abstractC1304410jwK.v.setValue(value3);
                }
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void initViews(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z49);
        if (view_$_findCachedViewById != null) {
            UiExtKt.LJ(view_$_findCachedViewById, AFLambdaS386S0000000_28.get$arr$(180));
        }
        TeenProfileAuthorTitleBar teenProfileAuthorTitleBar = (TeenProfileAuthorTitleBar) _$_findCachedViewById(R.id.z49);
        if (teenProfileAuthorTitleBar != null) {
            teenProfileAuthorTitleBar.LIZ();
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 847), AFLambdaS326S0000000_28.get$arr$(610));
    }

    @Override // X.InterfaceC1303900jvV
    public final void SB(Aweme enterAweme) {
        String uid;
        Intrinsics.checkNotNullParameter(enterAweme, "enterAweme");
        C2227108hG c2227108hGZV = zV();
        if (c2227108hGZV != null) {
            String secAuthorUid = enterAweme.getSecAuthorUid();
            if (!TextUtils.equals(c2227108hGZV.a.getValue(), secAuthorUid)) {
                c2227108hGZV.a.setValue(secAuthorUid);
            }
            User value = c2227108hGZV.d.getValue();
            String uid2 = null;
            if (value != null) {
                uid = value.getUid();
            } else {
                uid = null;
            }
            User author = enterAweme.getAuthor();
            if (author != null) {
                uid2 = author.getUid();
            }
            if (!Intrinsics.areEqual(uid, uid2)) {
                c2227108hGZV.Yk1(enterAweme.getAuthor());
            }
            c2227108hGZV.b.setValue(enterAweme);
            c2227108hGZV.c.setValue(enterAweme.getAid());
        }
        C1305000jxH c1305000jxH = this.j;
        if (c1305000jxH != null) {
            String aid = enterAweme.getAid();
            AbstractC1304410jwK abstractC1304410jwK = c1305000jxH.o;
            if (abstractC1304410jwK != null) {
                abstractC1304410jwK.v.setValue(aid);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void initArguments(Bundle bundle) {
        C2227108hG c2227108hGZV;
        User user;
        C2227108hG c2227108hGZV2;
        String string;
        C2227108hG c2227108hGZV3;
        MutableLiveData<String> mutableLiveData;
        if (bundle != null && (string = bundle.getString("aid")) != null && (c2227108hGZV3 = zV()) != null && (mutableLiveData = c2227108hGZV3.c) != null) {
            mutableLiveData.setValue(string);
        }
        Serializable serializable = null;
        if (bundle != null) {
            serializable = bundle.getSerializable("user");
        }
        if ((serializable instanceof User) && (user = (User) serializable) != null && (c2227108hGZV2 = zV()) != null) {
            c2227108hGZV2.Yk1(user);
        }
        if (bundle != null) {
            String string2 = bundle.getString("sec_user_id");
            if (string2 != null && (c2227108hGZV = zV()) != null && !TextUtils.equals(c2227108hGZV.a.getValue(), string2)) {
                c2227108hGZV.a.setValue(string2);
            }
            String string3 = bundle.getString("enter_from");
            if (string3 != null) {
                this.f12984m = Intrinsics.areEqual(string3, "sys_push_message");
                this.n = Intrinsics.areEqual(string3, "h5");
                this.o = Intrinsics.areEqual(string3, "message");
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        FragmentActivity activity;
        String str;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (C1295300jhd.LIZ() && isActive() && (activity = getActivity()) != null && Intrinsics.areEqual(ScrollSwitchViewModel.Companion.get(activity).getCurrentPagerName(), "teen_page_profile")) {
            if (newConfig.orientation == 2) {
                str = "pad_enter_landscape_mode";
            } else {
                str = "pad_quit_landscape_mode";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "others_homepage");
            C1298460jmj.LIZ.onEvent(str, linkedHashMap);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        MutableLiveData<User> mutableLiveData;
        User value;
        DmtStatusView statusView;
        Intrinsics.checkNotNullParameter(event, "event");
        C2227108hG c2227108hGZV = zV();
        if (c2227108hGZV != null && (mutableLiveData = c2227108hGZV.d) != null && (value = mutableLiveData.getValue()) != null && Intrinsics.areEqual(event.getUid(), value.getUid())) {
            boolean z = this.l;
            if (ModelExtKt.LJII(value) != event.getBlock()) {
                if (event.getBlock()) {
                    BV();
                    C1305000jxH c1305000jxH = this.j;
                    if (c1305000jxH != null && (statusView = c1305000jxH.getStatusView()) != null) {
                        statusView.showError2();
                    }
                    z = false;
                } else {
                    z = true;
                }
            }
            value.setMinorSubscribeStatus(event.getSubscribe() ? 1 : 0);
            value.setMinorBlockStatus(event.getBlock() ? 1 : 0);
            TeenProfileAuthorHeadView teenProfileAuthorHeadView = (TeenProfileAuthorHeadView) _$_findCachedViewById(R.id.z44);
            if (teenProfileAuthorHeadView != null) {
                teenProfileAuthorHeadView.LIZIZ(value);
            }
            TeenProfileAuthorTitleBar teenProfileAuthorTitleBar = (TeenProfileAuthorTitleBar) _$_findCachedViewById(R.id.z49);
            if (teenProfileAuthorTitleBar != null) {
                teenProfileAuthorTitleBar.LIZIZ(value);
            }
            this.k = true;
            this.l = z;
            LLILZLL();
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
        CV();
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        int iDp2px;
        int iDp2px2;
        if (this.p) {
            iDp2px = UnitUtils.dp2px(104);
        } else {
            iDp2px = UnitUtils.dp2px(164);
        }
        float fMax = Math.max(0.0f, Math.min(iDp2px, i));
        if (this.p) {
            iDp2px2 = UnitUtils.dp2px(104);
        } else {
            iDp2px2 = UnitUtils.dp2px(164);
        }
        float f = fMax / iDp2px2;
        TeenProfileAuthorTitleBar teenProfileAuthorTitleBar = (TeenProfileAuthorTitleBar) _$_findCachedViewById(R.id.z49);
        if (teenProfileAuthorTitleBar != null) {
            teenProfileAuthorTitleBar.setScrollPercent(f);
        }
        TeenProfileAuthorHeadView teenProfileAuthorHeadView = (TeenProfileAuthorHeadView) _$_findCachedViewById(R.id.z44);
        if (teenProfileAuthorHeadView != null) {
            teenProfileAuthorHeadView.setScrollPercent(f);
        }
        CV();
    }

    public static void AV(User user, String str, String str2) {
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("author_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("enter_personal_detail", mapBuilder);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.q);
        ITeenHomepageService iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class));
        if (iTeenHomepageService != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = iTeenHomepageService.LIZIZ(fragmentActivityRequireActivity, R.layout.__res_0x7f0d36a9, "TeenProfileNitaView");
            if (viewLIZIZ != null) {
                return viewLIZIZ;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36a9, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
