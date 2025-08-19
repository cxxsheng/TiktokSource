package com.ss.android.ugc.aweme.profile.tab2.post_tab;

import X.AbstractC2262411Da8;
import X.C098S;
import X.C10OS;
import X.C10P5;
import X.C10UV;
import X.C10Z4;
import X.C1296580jjh;
import X.C1296850jk8;
import X.C1352600lC3;
import X.C14F6;
import X.C19275810Mn;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19292310Sw;
import X.C1DZA;
import X.C1DZW;
import X.C2244751Cmk;
import X.C2262231DZq;
import X.C2262321DZz;
import X.C2262331Da0;
import X.C2262341Da1;
import X.C2262381Da5;
import X.C2262501DaH;
import X.C2262741Daf;
import X.C2262761Dah;
import X.C2262931Day;
import X.C411360Fxr;
import X.C788130Up6;
import X.InterfaceC19288210Rh;
import X.InterfaceC19289810Rx;
import X.InterfaceC19509511Ek;
import X.InterfaceC2262521DaJ;
import X.InterfaceC2262851Daq;
import X.InterfaceC2262891Dau;
import X.InterfaceC2263131DbI;
import X.InterfaceC2263171DbM;
import X.InterfaceC2263341Dbd;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.PostTabFixCompsV2EnterAwemeSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class PostTabFragment2 extends AbstractC2262411Da8 implements C10OS, IProfileSubTabVisibleListener, InterfaceC19289810Rx, IProfileTabVisibleListener {
    public Integer A;
    public final C2244751Cmk B;
    public C2262331Da0 C;
    public final Lazy D;
    public C2262321DZz E;
    public C2262501DaH F;
    public C1296850jk8 G;
    public AbsPostAwemeModel H;
    public final int q = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 124.0f);
    public final C2262931Day r;
    public final C2262741Daf s;

    /* renamed from: t, reason: collision with root package name */
    public final C2262761Dah f11873t;
    public final C2262381Da5 u;
    public final C2262341Da1 v;
    public InterfaceC19288210Rh w;
    public final Lazy x;
    public ProfileViewModel y;
    public boolean z;

    public C2244751Cmk IV() {
        return null;
    }

    @Override // X.InterfaceC2262781Daj
    @Deprecated(message = "PostTabFragment2不再实现IPostAwemeListView")
    public final void LLIFFJFJJ() {
    }

    public boolean P3() {
        return false;
    }

    public boolean SM0(boolean z) {
        return false;
    }

    public void Yg() {
    }

    public void Zi() {
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/post_tab/PostTabFragment2";
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PostTabFragment2";
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    @Deprecated(message = "PostTabFragment2不再实现OnPreloadListener")
    public final void handleHasMore(boolean z) {
    }

    @Override // X.AbstractC19287710Rc
    public void hh() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void kc1() {
        this.c = true;
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1512505pI
    @Deprecated(message = "PostTabFragment2不再实现ILoadMoreWithSource")
    public final void loadMore() {
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1334200kiN
    @Deprecated(message = "PostTabFragment2不再实现ILoadMoreWithSource")
    public final void loadMore(int i) {
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    @Deprecated(message = "PostTabFragment2不再实现OnPreloadListener")
    public final void preload() {
    }

    public void r10() {
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void yf() {
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        return LJJI();
    }

    @Override // X.AbstractC19287710Rc
    public int j7() {
        return this.q - this.f11873t.LIZIZ;
    }

    public final PostAwemeAdapter JV() {
        return KV().getAwemeAdapter();
    }

    public final C2262321DZz KV() {
        return (C2262321DZz) this.D.getValue();
    }

    @Override // X.InterfaceC19289810Rx
    public final void Pb0() {
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_PAGE_SWIPE_START, null, null);
        }
    }

    public final PostLocateAwemePresenter ce1() {
        return (PostLocateAwemePresenter) this.x.getValue();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_START, null, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_STOP, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.C10S6
    public final boolean tryRefreshList() {
        return KV().LJIIJ();
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        if (this.u.LIZJ) {
            C2262741Daf c2262741Daf = this.s;
            if (!c2262741Daf.LJII && !c2262741Daf.LJFF) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        C2244751Cmk c2244751Cmk;
        if (isViewValid() && (c2244751Cmk = this.B) != null) {
            c2244751Cmk.LIZ(TabPageState.PAGE_CHANGED, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    @Deprecated(message = "PostTabFragment2不再实现OnPreloadListener")
    public final boolean hasMore() {
        Boolean boolValueOf;
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) uV(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262851Daq.getHasMore());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        Boolean boolValueOf;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = KV().LJ();
        if (interfaceC2262521DaJLJ != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262521DaJLJ.isEmpty());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f11873t.LIZLLL = true;
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_RESUME, null, null);
        }
    }

    public final void initPresenter() {
        PandaLog.LIZLLL("PostTabFragment2TAG", "initPresenter()");
        if (this.v.b == null) {
            if (SM0(false)) {
                this.v.tr0(this.E);
            } else {
                this.v.tr0(this.C);
            }
            C2262741Daf c2262741Daf = this.s;
            Cj1(c2262741Daf.LIZIZ, c2262741Daf.LIZJ);
        }
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy() hashCode: ");
        sb.append(hashCode());
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_DESTROY, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView() hashCode: ");
        sb.append(hashCode());
        sb.append(", myProfile: ");
        sb.append(this.g);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_DESTROY_VIEW_BEFORE_SUPER, null, null);
        }
        super.onDestroyView();
        C2244751Cmk c2244751Cmk2 = this.B;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_DESTROY_VIEW, null, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause() hashCode: ");
        sb.append(hashCode());
        sb.append(", myProfile: ");
        sb.append(this.g);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        this.f11873t.LIZLLL = false;
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_PAUSE, null, null);
        }
    }

    public PostTabFragment2() {
        C2262931Day c2262931Day = new C2262931Day();
        this.r = c2262931Day;
        this.s = c2262931Day.LIZIZ;
        this.f11873t = c2262931Day.LIZJ;
        this.u = c2262931Day.LIZLLL;
        this.v = new C2262341Da1();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 463));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 461));
        new C1DZA(this);
        this.B = IV();
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        InterfaceC19509511Ek interfaceC19509511Ek;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        if (!isViewValid()) {
            return;
        }
        C2262321DZz c2262321DZzKV = KV();
        if (!c2262321DZzKV.LJFF().LJFF && !c2262321DZzKV.LJFF().LJII) {
            if (c2262321DZzKV.LJFF().LJI) {
                if (!c2262321DZzKV.LJFF().LJFF && !c2262321DZzKV.LJFF().LJII && c2262321DZzKV.LJII() && (interfaceC2262521DaJLJ = c2262321DZzKV.LJ()) != null) {
                    interfaceC2262521DaJLJ.DP();
                }
            } else {
                InterfaceC2263171DbM interfaceC2263171DbM = (InterfaceC2263171DbM) c2262321DZzKV.LIZ(InterfaceC2263171DbM.class);
                if (interfaceC2263171DbM != null) {
                    interfaceC2263171DbM.tt();
                }
            }
        } else {
            c2262321DZzKV.showLoadEmpty();
        }
        if (c2262321DZzKV.LJII() && c2262321DZzKV.a.g && (interfaceC19509511Ek = (InterfaceC19509511Ek) c2262321DZzKV.LIZ(InterfaceC19509511Ek.class)) != null) {
            PostAwemeAdapter awemeAdapter = c2262321DZzKV.getAwemeAdapter();
            PostTabFragment2 postTabFragment2 = c2262321DZzKV.a;
            interfaceC19509511Ek.n50(awemeAdapter, postTabFragment2.y, postTabFragment2);
            interfaceC19509511Ek.q10(c2262321DZzKV.getAwemeAdapter(), c2262321DZzKV.a);
        }
    }

    @Override // X.InterfaceC19289810Rx
    public final ArrayList<Aweme> b() {
        List<T> list;
        if (SM0(false)) {
            InterfaceC2263131DbI interfaceC2263131DbI = (InterfaceC2263131DbI) uV(InterfaceC2263131DbI.class);
            if (interfaceC2263131DbI == null) {
                return null;
            }
            return interfaceC2263131DbI.b();
        }
        PostAwemeAdapter postAwemeAdapterJV = JV();
        if (postAwemeAdapterJV == null || (list = postAwemeAdapterJV.mItems) == 0 || list.size() < 3) {
            return null;
        }
        ArrayList<Aweme> arrayList = new ArrayList<>();
        PostAwemeAdapter postAwemeAdapterJV2 = JV();
        Intrinsics.checkNotNull(postAwemeAdapterJV2);
        for (T t2 : postAwemeAdapterJV2.mItems) {
            if (PrivacyPermissionService.LIZIZ.LJFF(t2)) {
                arrayList.add(t2);
                if (arrayList.size() >= 3) {
                    break;
                }
            }
        }
        return arrayList;
    }

    public final void initArguments() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        JSONObject jSONObject = null;
        if (arguments != null) {
            this.z = arguments.getBoolean("is_my_profile");
            string = arguments.getString("uid");
            string2 = arguments.getString("sec_user_id");
            this.u.LJIILIIL = arguments.getString("event_map_json");
            this.u.LIZLLL = arguments.getBoolean("should_refresh_on_init_data", false);
            this.f11873t.LJ = arguments.getBoolean("is_as_profile_sub_tab", false);
        } else {
            string = null;
            string2 = null;
        }
        Fragment fragmentVW0 = VW0(getParentFragment());
        if (fragmentVW0 instanceof BasePandaFragment) {
            BasePandaFragment basePandaFragment = (BasePandaFragment) fragmentVW0;
            if (basePandaFragment != null) {
                jSONObject = basePandaFragment.e;
            }
            this.u.LJIILJJIL = jSONObject;
        }
        JSONObject jSONObject2 = this.u.LJIILJJIL;
        if (jSONObject2 != null && jSONObject2.length() == 0 && !TextUtils.isEmpty(this.u.LJIILIIL)) {
            try {
                this.u.LJIILJJIL = new JSONObject(this.u.LJIILIIL);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.pos8", "inarg1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!TextUtils.isEmpty(string)) {
            this.s.LIZIZ = string;
        }
        if (!TextUtils.isEmpty(string2)) {
            this.s.LIZJ = string2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gz0() {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2.gz0():void");
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public void W(User user) {
        super.W(user);
    }

    @Override // X.AbstractC19287710Rc
    public final void CV(int i) {
        this.u.LJI = i;
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        this.s.LJI = z;
    }

    @Override // X.AbstractC2262411Da8
    public final void HV(boolean z) {
        this.u.LIZLLL = z;
    }

    @Override // X.AbstractC19287710Rc
    public final void EV(boolean z) {
        C2262741Daf c2262741Daf = this.s;
        if (c2262741Daf.LJFF == z) {
            return;
        }
        c2262741Daf.LJFF = z;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = KV().LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.showEmptyView();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void FV(boolean z) {
        C2262741Daf c2262741Daf = this.s;
        if (c2262741Daf.LJII == z) {
            return;
        }
        c2262741Daf.LJII = z;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = KV().LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.showEmptyView();
        }
    }

    public final Fragment VW0(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (!(fragment instanceof BasePandaFragment)) {
            return VW0(fragment.getParentFragment());
        }
        return fragment;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_CONFIGURATION_CHANGED, null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.HIDDEN_CHANGED, null, new C1DZW(Boolean.valueOf(z)));
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        boolean userVisibleHint = getUserVisibleHint();
        super.setUserVisibleHint(z);
        initArguments();
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.USER_VISIBLE_HINT, null, new C19275810Mn(Boolean.valueOf(z), Boolean.valueOf(userVisibleHint)));
        }
    }

    @Override // X.InterfaceC19280410Oh
    public final void LJIJJ(Aweme aweme) {
        InterfaceC2262521DaJ interfaceC2262521DaJ;
        C2262321DZz c2262321DZzKV = KV();
        if (!c2262321DZzKV.a.g && !Intrinsics.areEqual(aweme, c2262321DZzKV.LIZIZ().LJII) && (interfaceC2262521DaJ = (InterfaceC2262521DaJ) c2262321DZzKV.LIZ(InterfaceC2262521DaJ.class)) != null) {
            interfaceC2262521DaJ.Eq0();
        }
        c2262321DZzKV.LIZIZ().LJII = aweme;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = c2262321DZzKV.LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.LJIJJ(aweme);
        }
        if (!c2262321DZzKV.a.g) {
            if (c2262321DZzKV.LJI(false)) {
                if (PostTabFixCompsV2EnterAwemeSettings.LIZ()) {
                    c2262321DZzKV.LIZIZ().LJJIL = aweme;
                }
                InterfaceC2262891Dau interfaceC2262891Dau = (InterfaceC2262891Dau) c2262321DZzKV.LIZ(InterfaceC2262891Dau.class);
                if (interfaceC2262891Dau != null) {
                    interfaceC2262891Dau.LJIJJ(aweme);
                    return;
                }
                return;
            }
            c2262321DZzKV.LIZJ().LJJII(aweme);
        }
    }

    public void setUser(User user) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUser(), myProfile: ");
        sb.append(this.z);
        sb.append(", hashCode: ");
        sb.append(hashCode());
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        this.s.LIZ = user;
        if (user != null) {
            this.s.LIZIZ = user.getUid();
            this.s.LIZJ = user.getSecUid();
            this.d = C19292310Sw.LIZJ(0, user);
        }
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.LOAD_FULL_USER, null, new C411360Fxr(user));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate() hashCode: ");
        sb.append(hashCode());
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.A = Integer.valueOf(activity.hashCode());
            this.f11873t.LJFF = Integer.valueOf(activity.hashCode());
        }
        this.r.LIZ = C19288310Ri.LIZJ(this);
        Fragment fragmentVW0 = VW0(getParentFragment());
        if (fragmentVW0 != null) {
            C1352600lC3.LIZ(fragmentVW0);
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            this.y = ProfileViewModel.Companion.LIZ(parentFragment);
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.G = C1296580jjh.LIZ(fragmentActivityRequireActivity);
        initArguments();
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZ(InterfaceC19289810Rx.class, this, this);
        if (SM0(false)) {
            this.E = KV();
            C2262501DaH c2262501DaH = KV().b;
            this.F = c2262501DaH;
            if (c2262501DaH != null) {
                C14F6.LIZ(0, c2262501DaH.LIZ.g);
            }
        } else {
            C2262331Da0 c2262331Da0 = new C2262331Da0(KV(), this);
            this.C = c2262331Da0;
            C14F6.LIZ(0, c2262331Da0.b.g);
        }
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZJ(this, this, null);
        }
        C2244751Cmk c2244751Cmk2 = this.B;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_CREATE, bundle, null);
        }
    }

    public void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.f11873t.LIZLLL = z;
        C2262231DZq c2262231DZq = new C2262231DZq(isViewValid(), z);
        c2262231DZq.LIZJ = changeType;
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_VISIBLE_CHANGE, null, c2262231DZq);
        }
    }

    public final void Cj1(String str, String str2) {
        InterfaceC2263341Dbd interfaceC2263341Dbd = (InterfaceC2263341Dbd) uV(InterfaceC2263341Dbd.class);
        if (interfaceC2263341Dbd != null) {
            interfaceC2263341Dbd.Cj1(str, str2);
        }
        C2262341Da1 c2262341Da1 = this.v;
        PostAwemeModel postAwemeModel = c2262341Da1.a;
        if (postAwemeModel != null) {
            postAwemeModel.clearNotifyListener(c2262341Da1);
        }
        c2262341Da1.a = null;
        PostAwemeModel postAwemeModelMB = MB(str, str2);
        this.H = postAwemeModelMB;
        postAwemeModelMB.E = 0;
        C2262341Da1 c2262341Da12 = this.v;
        Intrinsics.checkNotNull(postAwemeModelMB);
        c2262341Da12.NP0(postAwemeModelMB);
    }

    public final PostAwemeModel MB(String str, String str2) {
        String str3;
        PandaLog.LIZLLL("PostTabFragment2TAG", "createPostAwemeModel()");
        PostAwemeModel postAwemeModel = new PostAwemeModel(this.z, str, str2, 0);
        if (this.g) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this);
            if (c19290610SfLIZJ != null) {
                str3 = c19290610SfLIZJ.LJIIJJI;
                if (str3 == null) {
                }
            }
            str3 = "empty";
        } else {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this);
            if (c19290610SfLIZ != null) {
                str3 = c19290610SfLIZ.LJIIJJI;
                if (str3 == null) {
                }
            }
            str3 = "empty";
        }
        postAwemeModel.h = str3;
        return postAwemeModel;
    }

    @Override // X.AbstractC2262411Da8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated() hashCode: ");
        sb.append(hashCode());
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        initPresenter();
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_VIEW_CREATED, bundle, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (isViewValid() && this.f11873t.LIZJ != z) {
            PostAwemeAdapter postAwemeAdapterJV = JV();
            if (postAwemeAdapterJV != null) {
                postAwemeAdapterJV.Z = this.u.LJII;
            }
            PostAwemeAdapter postAwemeAdapterJV2 = JV();
            if (postAwemeAdapterJV2 != null) {
                C2262381Da5 c2262381Da5 = this.u;
                String str = c2262381Da5.LJIIIZ;
                String str2 = c2262381Da5.LJIIJ;
                postAwemeAdapterJV2.H0 = str;
                postAwemeAdapterJV2.L0 = str2;
            }
            PostAwemeAdapter postAwemeAdapterJV3 = JV();
            if (postAwemeAdapterJV3 != null) {
                postAwemeAdapterJV3.K = this.u.LJIILIIL;
            }
            PostAwemeAdapter postAwemeAdapterJV4 = JV();
            if (postAwemeAdapterJV4 != null) {
                postAwemeAdapterJV4.L = this.u.LJIILJJIL;
            }
            PostAwemeAdapter postAwemeAdapterJV5 = JV();
            if (postAwemeAdapterJV5 != null) {
                postAwemeAdapterJV5.o = this;
            }
            PostAwemeAdapter postAwemeAdapterJV6 = JV();
            if (postAwemeAdapterJV6 != null) {
                postAwemeAdapterJV6.N = this.u.LIZ;
            }
            setUserVisibleHint(z);
        }
        this.f11873t.LIZJ = z;
        C2262231DZq c2262231DZq = new C2262231DZq(isViewValid(), z);
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_VISIBLE_CHANGE, null, c2262231DZq);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("uid", str);
        arguments.putString("sec_user_id", str2);
        try {
            setArguments(arguments);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.pos8", "sauid2bun", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        if ((!TextUtils.equals(this.s.LIZIZ, str) && !TextUtils.equals(this.s.LIZJ, str2)) || this.v.b == null) {
            this.u.LIZJ = true;
            C2262741Daf c2262741Daf = this.s;
            c2262741Daf.LIZIZ = str;
            c2262741Daf.LIZJ = str2;
            Cj1(str, str2);
            if (SM0(false)) {
                this.v.tr0(this.E);
            } else {
                this.v.tr0(this.C);
            }
        }
        C2262741Daf c2262741Daf2 = this.s;
        c2262741Daf2.LIZIZ = str;
        c2262741Daf2.LIZJ = str2;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = KV().LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.qF0(str, str2);
        }
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc
    public void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        Object obj = data.LJIJ;
        if (obj instanceof C10UV) {
            this.f11873t.LIZ = (C10UV) obj;
        }
        Bundle bundle = data.LJI;
        if (bundle != null && bundle.getBoolean("is_from_co_create_panel", false)) {
            String string = bundle.getString("co_create_panel_page");
            String str = "";
            if (string == null) {
                string = "";
            }
            String string2 = bundle.getString("co_create_panel_page_pos");
            if (string2 != null) {
                str = string2;
            }
            this.e = string;
            this.u.LJIJ = str;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView() hashCode: ");
        sb.append(hashCode());
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        View viewLJII = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a99, this.g);
        if (viewLJII == null) {
            return null;
        }
        this.o = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.ihw);
        this.f4742m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.u0h);
        this.n = (ProfileSerialGradientView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.u0g);
        this.l = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.uje);
        C2244751Cmk c2244751Cmk = this.B;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_CREATE_VIEW, bundle, new C10Z4(viewLJII));
        }
        return viewLJII;
    }

    @Override // X.AbstractC19287710Rc
    public void LLFF(int i, int i2, int i3, int i4) {
        InterfaceC2262891Dau interfaceC2262891Dau;
        C2262321DZz c2262321DZzKV = KV();
        c2262321DZzKV.getClass();
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) c2262321DZzKV.LIZ(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            interfaceC2262851Daq.LLFF(i, i2, i3, i4);
        }
        if (c2262321DZzKV.LJI(false) && (interfaceC2262891Dau = (InterfaceC2262891Dau) c2262321DZzKV.LIZ(InterfaceC2262891Dau.class)) != null) {
            interfaceC2262891Dau.LLFF(i, i2, i3, i4);
        }
    }
}
