package com.ss.android.ugc.aweme.profile.ui.core;

import X.C029J;
import X.C0XZC;
import X.C1062803yx;
import X.C10OK;
import X.C10RI;
import X.C10TZ;
import X.C10W6;
import X.C192232102h;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19290810Sh;
import X.C19291410Sn;
import X.C19292310Sw;
import X.C19295410Ub;
import X.C19305410Xx;
import X.C19348710g6;
import X.C19361110i6;
import X.C19408010pf;
import X.C565660M0j;
import X.C788130Up6;
import X.C854920XYx;
import X.InterfaceC1326450kVs;
import X.InterfaceC19287510Ra;
import X.InterfaceC19292010St;
import X.InterfaceC19292910Tc;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.identityTags.PandaIdentityTags;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.profile.settings.ProfileClearMob;
import com.ss.android.ugc.aweme.profile.settings.SelectTabOnScreenChangedSetting;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public abstract class BasePandaFragment extends AmeBaseFragment implements InterfaceC19287510Ra {
    public static final /* synthetic */ int p = 0;
    public final String c = "BasePandaFragment";
    public String d;
    public JSONObject e;
    public C10TZ f;
    public C565660M0j g;
    public String h;
    public C0XZC j;
    public ProfileViewModel k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11910m;
    public final C19290610Sf n;
    public final Lazy o;

    public void AV(String source, boolean z, Function0 function0) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/core/BasePandaFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePandaFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public abstract boolean wV();

    @Override // X.InterfaceC19287510Ra
    public final C565660M0j qq() {
        return this.g;
    }

    public final C192232102h vV() {
        return (C192232102h) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C19361110i6.LJIJJLI.remove(Integer.valueOf(hashCode()));
    }

    public BasePandaFragment() {
        UIUtils.px2dip(AppContextManager.INSTANCE.getApplicationContext(), UIUtils.getScreenWidth(r1.getApplicationContext()));
        this.l = -1L;
        this.n = new C19290610Sf(wV());
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(607));
    }

    public final void CV() {
        FragmentActivity activity = getActivity();
        if (activity != null && activity.getIntent() != null) {
            BV(new ALambdaS922S0100000_38(this, 772));
            return;
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Have not intent! activity is ");
        sb.append(getActivity());
        PandaLog.LIZIZ(str, StringBuilderCache.release(sb));
    }

    public final String uV() {
        ProfileTabManager profileTabManagerLJIILJJIL;
        int i;
        User user;
        C10TZ c10tz = this.f;
        if (c10tz != null && (profileTabManagerLJIILJJIL = c10tz.LJIILJJIL()) != null && (i = profileTabManagerLJIILJJIL.LJ) >= 0 && i < ((ArrayList) profileTabManagerLJIILJJIL.LJIILLIIL).size() && (user = profileTabManagerLJIILJJIL.LJII) != null) {
            String strLIZJ = C19292310Sw.LIZJ(((Number) ((ArrayList) profileTabManagerLJIILJJIL.LJIILLIIL).get(profileTabManagerLJIILJJIL.LJ)).intValue(), user);
            if (strLIZJ != null) {
                return strLIZJ;
            }
        }
        return "";
    }

    public final void zV() {
        String str;
        String str2;
        String str3;
        if (!((Boolean) ProfileClearMob.LIZ.getValue()).booleanValue() && this.l > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
            if (jCurrentTimeMillis > 0) {
                if (this.f11910m) {
                    str = "click_button";
                } else {
                    str = "slide_right";
                }
                if (wV()) {
                    str2 = "personal_homepage";
                } else {
                    str2 = "others_homepage";
                }
                if (wV()) {
                    str3 = "leave_personal_homepage";
                } else {
                    str3 = "leave_personal_detail";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder.appendParam("enter_method", str);
                eventMapBuilderNewBuilder.appendParam("duration", "" + jCurrentTimeMillis);
                eventMapBuilderNewBuilder.appendParam("tab_name", uV());
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment", "logProfileFragmentStayTime", "()V", "0");
                this.f11910m = false;
            }
        }
    }

    public final void BV(Function1<? super C19290610Sf, Unit> mBlock) {
        Intrinsics.checkNotNullParameter(mBlock, "mBlock");
        mBlock.invoke(this.n);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        xV("onAttach");
        this.k = ProfileViewModel.Companion.LIZ(this);
        CV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttachFragment(Fragment childFragment) {
        PandaBaseRoot pandaBaseRootLJI;
        Intrinsics.checkNotNullParameter(childFragment, "childFragment");
        super.onAttachFragment(childFragment);
        xV("onAttachFragment");
        C10TZ c10tz = this.f;
        if (c10tz != null && (pandaBaseRootLJI = c10tz.LJI()) != null) {
            Intrinsics.checkNotNull(childFragment);
            PandaMoles pandaMoles = (PandaMoles) pandaBaseRootLJI.LJJIJ(C854920XYx.class);
            if (pandaMoles != null) {
                pandaMoles.LJLL(childFragment);
            }
            PandaMoles pandaMoles2 = (PandaMoles) pandaBaseRootLJI.LJJIJ(PandaUserMoles.class);
            if (pandaMoles2 != null) {
                pandaMoles2.LJLL(childFragment);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        PandaBaseRoot pandaBaseRootLJI;
        super.onHiddenChanged(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHiddenChanged-");
        sb.append(z);
        xV(StringBuilderCache.release(sb));
        C10TZ c10tz = this.f;
        if (c10tz != null && (pandaBaseRootLJI = c10tz.LJI()) != null) {
            pandaBaseRootLJI.LJLIL(z);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        PandaMyRoot pandaMyRoot;
        super.onViewStateRestored(bundle);
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            PandaBaseRoot pandaBaseRootLJI = c10tz.LJI();
            if ((pandaBaseRootLJI instanceof PandaMyRoot) && (pandaMyRoot = (PandaMyRoot) pandaBaseRootLJI) != null) {
                ((ChangeCoverPresenter) pandaMyRoot.z.getValue()).LJFF(bundle);
            }
        }
        if (bundle != null) {
            this.n.LJI(bundle);
        }
    }

    public final void xV(String scene) {
        String simpleName;
        Intrinsics.checkNotNullParameter(scene, "scene");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parent(");
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            simpleName = parentFragment.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append(")-");
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(hashCode());
        sb.append('-');
        sb.append(scene);
        StringBuilderCache.release(sb);
        PandaLog.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws JSONException {
        String string;
        String string2;
        super.onCreate(bundle);
        xV("onCreate");
        if (bundle != null) {
            this.n.LJI(bundle);
        }
        C192232102h c192232102hVV = vV();
        if (c192232102hVV != null) {
            if (wV()) {
                c192232102hVV.LIZ = System.nanoTime();
            } else {
                c192232102hVV.LIZIZ = System.nanoTime();
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.d = arguments.getString("event_map_json");
            string = arguments.getString("silent_param");
            string2 = arguments.getString("ecom_share_track_params");
        } else {
            string = "";
            string2 = null;
        }
        if (!TextUtils.isEmpty(this.d)) {
            try {
                this.e = new JSONObject(this.d);
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    JSONObject jSONObject2 = this.e;
                    Intrinsics.checkNotNull(jSONObject2);
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("event_params"));
                    jSONObject.put("search_params", jSONObject3.optString("search_params"));
                    jSONObject.put("entrance_info", jSONObject3.optString("entrance_info"));
                    JSONObject jSONObject4 = this.e;
                    Intrinsics.checkNotNull(jSONObject4);
                    jSONObject4.put("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.co.bas80", "int3oppagp", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.getMessage());
            }
        }
        if (!TextUtils.isEmpty(string2)) {
            try {
                if (this.e == null) {
                    this.e = new JSONObject();
                }
                JSONObject jSONObject5 = this.e;
                Intrinsics.checkNotNull(jSONObject5);
                jSONObject5.put("ecom_share_track_params", string2);
                if (TextUtils.isEmpty(this.d)) {
                    this.d = String.valueOf(this.e);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.co.bas80", "int3oppagp", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e2.getMessage());
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            String string3 = arguments2.getString("from");
            this.h = string3;
            ProfileViewModel profileViewModel = this.k;
            if (profileViewModel != null) {
                profileViewModel.dl1(string3);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        IAwemeService iAwemeServiceLJIJI;
        IAwemeService iAwemeService;
        String aid;
        PandaMyRoot pandaMyRoot;
        String absolutePath;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        xV("onSaveInstanceState");
        C10TZ c10tz = this.f;
        String str = "";
        String aid2 = null;
        if (c10tz != null) {
            PandaBaseRoot pandaBaseRootLJI = c10tz.LJI();
            if ((pandaBaseRootLJI instanceof PandaMyRoot) && (pandaMyRoot = (PandaMyRoot) pandaBaseRootLJI) != null) {
                outState.putInt("profile_cur_pos", pandaMyRoot.LJL().LJ);
                outState.putInt("indicator_scroll_maxx", pandaMyRoot.f11835m);
                File file = ((ChangeCoverPresenter) pandaMyRoot.z.getValue()).LIZLLL;
                if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
                    absolutePath = "";
                }
                outState.putString("profile_cover_file", absolutePath);
            }
        }
        C19290610Sf c19290610Sf = this.n;
        c19290610Sf.getClass();
        outState.putString("BUNDLE_TAG_SCHEMA", c19290610Sf.LIZJ);
        outState.putString("BUNDLE_TAG_PREVIOUS_PAGE", c19290610Sf.LJIIJJI);
        outState.putString("BUNDLE_TAG_ENTER_FROM", c19290610Sf.LJIIIZ);
        outState.putString("BUNDLE_TAG_ENTER_METHOD", c19290610Sf.LJIIJ);
        outState.putString("BUNDLE_TAG_LANDING_TAB", c19290610Sf.LJIILLIIL);
        Aweme aweme = c19290610Sf.LJIIL;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        outState.putString("BUNDLE_TAG_LANDING_AWEME_ID", str);
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iAwemeService = (IAwemeService) serviceManager.getService(IAwemeService.class)) != null) {
            Aweme aweme2 = c19290610Sf.LJIIL;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (iAwemeService.getAwemeById(aid2) != null) {
                return;
            }
        }
        if (c19290610Sf.LJIIL != null && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null) {
            iAwemeServiceLJIJI.LLIIIZ(c19290610Sf.LJIIL);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) throws Resources.NotFoundException {
        C19295410Ub c19295410Ub;
        User user;
        User user2;
        C19348710g6 c19348710g6LJJJJLL;
        User user3;
        User user4;
        int tabType;
        int count;
        C1062803yx c1062803yx;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        xV("onConfigurationChanged");
        C10TZ c10tz = this.f;
        if (c10tz != null) {
            PandaBaseRoot pandaBaseRootLJI = c10tz.LJI();
            if (pandaBaseRootLJI != null && pandaBaseRootLJI.q != newConfig.screenWidthDp) {
                pandaBaseRootLJI.LJLJL(newConfig);
                if ((pandaBaseRootLJI.h || pandaBaseRootLJI.l) && (c19295410Ub = (C19295410Ub) pandaBaseRootLJI.LJJIJ(C19295410Ub.class)) != null) {
                    User user5 = pandaBaseRootLJI.n;
                    if (C10W6.LJIIZILJ(user5) || C10W6.LJJI(user5)) {
                        c19295410Ub.LJJZZIII(user5);
                    }
                }
                PandaProfileMyPager pandaProfileMyPager = (PandaProfileMyPager) pandaBaseRootLJI.LJJIJ(PandaProfileMyPager.class);
                if (pandaProfileMyPager != null) {
                    C1062803yx c1062803yx2 = pandaProfileMyPager.i;
                    if (c1062803yx2 != null) {
                        c1062803yx2.setCurrentItem(pandaProfileMyPager.LJLJJLL().LJ);
                    }
                    User userLJLIL = pandaProfileMyPager.LJLIL();
                    pandaProfileMyPager.z = C10W6.LJJI(userLJLIL);
                    pandaProfileMyPager.A = C10W6.LJIIZILJ(userLJLIL);
                    pandaProfileMyPager.LJZI(pandaProfileMyPager.B);
                    Lazy lazy = ProfileDarkBgExp.LIZ;
                    ProfileDarkBgExp.LIZ(pandaProfileMyPager.i);
                }
                PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) pandaBaseRootLJI.LJJIJ(PandaProfileUserPager.class);
                if (pandaProfileUserPager != null && (c19348710g6LJJJJLL = pandaProfileUserPager.LJJJJLL()) != null && (user3 = c19348710g6LJJJJLL.LJJLL) != null) {
                    C19348710g6 c19348710g6LJJJJLL2 = pandaProfileUserPager.LJJJJLL();
                    if (c19348710g6LJJJJLL2 != null) {
                        user4 = c19348710g6LJJJJLL2.LJJLL;
                    } else {
                        user4 = null;
                    }
                    pandaProfileUserPager.LL(user4);
                    if (!((Boolean) pandaProfileUserPager.C.getValue()).booleanValue() || ((Boolean) SelectTabOnScreenChangedSetting.LIZ.getValue()).booleanValue()) {
                        if (user3.getProfileTabInfoStruct() != null) {
                            ProfileTabInfoStruct profileTabInfoStruct = user3.getProfileTabInfoStruct();
                            Intrinsics.checkNotNull(profileTabInfoStruct);
                            tabType = profileTabInfoStruct.getProfileLandingTab();
                        } else {
                            tabType = user3.getTabType();
                        }
                        int iLJIIJJI = pandaProfileUserPager.LJLIIIL().LJIIJJI(tabType);
                        if (iLJIIJJI < 0) {
                            iLJIIJJI = 0;
                        }
                        C10OK c10okLJJZZIII = pandaProfileUserPager.LJJZZIII();
                        if (c10okLJJZZIII != null) {
                            count = c10okLJJZZIII.getCount();
                        } else {
                            count = 0;
                        }
                        int iMin = Math.min(count - 1, iLJIIJJI);
                        if (iMin < 0) {
                            iMin = 0;
                        }
                        C1062803yx c1062803yx3 = pandaProfileUserPager.g;
                        if ((c1062803yx3 == null || c1062803yx3.getCurrentItem() != iMin) && (c1062803yx = pandaProfileUserPager.g) != null) {
                            c1062803yx.setCurrentItem(iMin, false);
                        }
                        pandaProfileUserPager.LJLLL(iMin, true);
                        C1062803yx c1062803yx4 = pandaProfileUserPager.g;
                        if (c1062803yx4 != null) {
                            c1062803yx4.setCurrentItem(iMin);
                        }
                    }
                }
                C19408010pf c19408010pf = (C19408010pf) pandaBaseRootLJI.LJJIJ(C19408010pf.class);
                if (c19408010pf != null && (user2 = c19408010pf.e) != null) {
                    c19408010pf.n = true;
                    c19408010pf.LJJJZ(user2);
                }
                PandaHeaderValueArea pandaHeaderValueArea = (PandaHeaderValueArea) pandaBaseRootLJI.LJJIJ(PandaHeaderValueArea.class);
                if (pandaHeaderValueArea != null && (user = pandaHeaderValueArea.L) != null) {
                    pandaHeaderValueArea.LJJJZ(user);
                }
                PandaIdentityTags pandaIdentityTags = (PandaIdentityTags) pandaBaseRootLJI.LJJIJ(PandaIdentityTags.class);
                if (pandaIdentityTags != null) {
                    pandaIdentityTags.LJJLJ(pandaIdentityTags.d);
                }
            }
            DmtTabLayout dmtTabLayoutLJIJ = c10tz.LJIJ();
            if (dmtTabLayoutLJIJ != null) {
                dmtTabLayoutLJIJ.P = newConfig.orientation;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.10Sg] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Aweme aweme;
        View viewLJJJJZI;
        C192232102h c192232102hVV;
        long j;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        xV("onCreateView");
        if (C10RI.LJIILIIL(getActivity())) {
            return new View(inflater.getContext());
        }
        boolean zWV = wV();
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        final C10TZ c10tz = new C10TZ(zWV, viewModelProviderOf, getActivity() instanceof UserProfileActivity, new InterfaceC19292910Tc() { // from class: X.10Sg
            @Override // X.InterfaceC19292910Tc
            public final BasePandaFragment getProfile() {
                return this.LIZ;
            }

            @Override // X.InterfaceC19292910Tc
            public final ProfileViewModel Mh() {
                return this.LIZ.k;
            }

            @Override // X.InterfaceC19292910Tc
            public final C0XZC Nh() {
                return this.LIZ.j;
            }

            @Override // X.InterfaceC19292910Tc
            public final FragmentActivity getActivity() {
                return this.LIZ.getActivity();
            }

            @Override // X.InterfaceC19292910Tc
            public final Bundle getBundle() {
                return this.LIZ.getArguments();
            }

            @Override // X.InterfaceC19292910Tc
            public final JSONObject Oh() {
                JSONObject jSONObject = this.LIZ.e;
                if (jSONObject == null) {
                    return new JSONObject();
                }
                return jSONObject;
            }
        });
        this.f = c10tz;
        if (c10tz.a) {
            MyPandaFragment myPandaFragment = (MyPandaFragment) this;
            Intrinsics.checkNotNullParameter(myPandaFragment, "myPandaFragment");
            C19287610Rb.LIZ = new WeakReference<>(myPandaFragment);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            C19290810Sh c19290810Sh = new C19290810Sh(myPandaFragment, c10tz);
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1326450kVs.class, c19290810Sh, myPandaFragment);
        } else {
            UserPandaFragment userPandaFragment = (UserPandaFragment) this;
            Intrinsics.checkNotNullParameter(userPandaFragment, "userPandaFragment");
            C19288310Ri.LIZ = new WeakReference<>(userPandaFragment);
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            C19291410Sn c19291410Sn = new C19291410Sn(userPandaFragment, c10tz);
            c788130Up62.getClass();
            C788130Up6.LIZ(InterfaceC19292010St.class, c19291410Sn, userPandaFragment);
        }
        this.g = new C565660M0j(this);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (!C10RI.LJIILIIL(fragmentActivityRequireActivity)) {
            try {
                C029J c029j = c10tz.p;
                if (c029j != null) {
                    c029j.LIZJ("panda_init_view");
                    viewLJJJJZI = c10tz.d.LJJJJZI(viewGroup, fragmentActivityRequireActivity);
                    c10tz.p.LIZ("panda_init_view");
                } else {
                    viewLJJJJZI = c10tz.d.LJJJJZI(viewGroup, fragmentActivityRequireActivity);
                }
                BasePandaFragment basePandaFragmentLJIIL = c10tz.LJIIL();
                if (basePandaFragmentLJIIL != null && (c192232102hVV = basePandaFragmentLJIIL.vV()) != null) {
                    String strLIZ = C19305410Xx.LIZ(c10tz.d);
                    long jNanoTime = System.nanoTime();
                    if (c10tz.a) {
                        j = c192232102hVV.LIZ;
                    } else {
                        j = c192232102hVV.LIZIZ;
                    }
                    c192232102hVV.LIZ(jNanoTime - j, strLIZ, "Router", "panda_init_view");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.co.pan3", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                boolean z = c10tz.a;
                if (c10tz.LJIJJ() == null) {
                    aweme = null;
                } else {
                    C19348710g6 c19348710g6LJIJJ = c10tz.LJIJJ();
                    Intrinsics.checkNotNull(c19348710g6LJIJJ);
                    aweme = c19348710g6LJIJJ.LIZIZ;
                }
                C19305410Xx.LIZIZ(th, null, z, null, aweme);
            }
        } else {
            viewLJJJJZI = new View(fragmentActivityRequireActivity);
        }
        if (viewLJJJJZI != null) {
            viewLJJJJZI.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10Sa
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9 = i7 - i5;
                    int i10 = i8 - i6;
                    int i11 = i3 - i;
                    int i12 = i4 - i2;
                    if (i11 != i9 || i12 != i10) {
                        C10TZ c10tz2 = c10tz;
                        Object obj = new Object(i9, i10, i11, i12) { // from class: X.01Gx
                            public final int LIZ;
                            public final int LIZIZ;
                            public final int LIZJ;
                            public final int LIZLLL;

                            public final Object[] LIZ() {
                                return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
                            }

                            public final boolean equals(Object obj2) {
                                if (this == obj2) {
                                    return true;
                                }
                                if (obj2 instanceof C348801Gx) {
                                    return CheckNpe.checkEqual(((C348801Gx) obj2).LIZ(), LIZ());
                                }
                                return false;
                            }

                            public final int hashCode() {
                                return Objects.hash(LIZ());
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("ProfilePageSizeInfo:%s,%s,%s,%s", LIZ());
                            }

                            {
                                this.LIZ = i9;
                                this.LIZIZ = i10;
                                this.LIZJ = i11;
                                this.LIZLLL = i12;
                            }
                        };
                        c10tz2.getClass();
                        PandaEventViewModel pandaEventViewModel = c10tz2.e;
                        pandaEventViewModel.getClass();
                        pandaEventViewModel.f.setValue(obj);
                    }
                }
            });
        }
        return viewLJJJJZI;
    }
}
