package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.AbstractActivityC396180FYn;
import X.AbstractC1838200xpH;
import X.AbstractC1840380xsn;
import X.AbstractC1866010yY8;
import X.C1070370dqq;
import X.C1220130hkO;
import X.C1376610lom;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1832830xgc;
import X.C1839320xr5;
import X.C1839430xrG;
import X.C1839480xrL;
import X.C1839570xrU;
import X.C1839610xrY;
import X.C1839730xrk;
import X.C1840050xsG;
import X.C1840060xsH;
import X.C1840120xsN;
import X.C1840160xsR;
import X.C1840300xsf;
import X.C1840400xsp;
import X.C1840480xsx;
import X.C1840520xt1;
import X.C1840540xt3;
import X.C1840650xtE;
import X.C1840810xtU;
import X.C1841780xv3;
import X.C1841950xvK;
import X.C1843070xx8;
import X.C1843770xyG;
import X.C1866710yZG;
import X.C2051907u6;
import X.C2304011F0i;
import X.C23474091p;
import X.C961410b16;
import X.InterfaceC1512505pI;
import X.InterfaceC1838970xqW;
import X.InterfaceC1840180xsT;
import X.InterfaceC1840960xtj;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.F2fCreateGroupClosePanelSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImCreateGroupNumLimitExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContactSelectAndroid15AdapterSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCreateGroupPanelShowAnimationSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.SearchHeadListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.FilterData;
import com.ss.android.ugc.aweme.im.service.model.GroupCreateFrom;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.ITopEntrance;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.model.SheetAnimate;
import com.ss.android.ugc.aweme.im.service.model.TitleParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class ContactSelectFragment extends AbstractC1866010yY8 implements InterfaceC1512505pI {
    public static final int L1;
    public static final int P1;
    public static final int T1;
    public Space A;
    public RecyclerView B;
    public ViewGroup C;
    public final List<String> C1;
    public ViewGroup D;
    public boolean E;
    public View F;
    public EditText H0;
    public final List<ChainAction> H1;

    /* renamed from: J, reason: collision with root package name */
    public int f10822J;
    public int K;
    public final C1840160xsR L0;
    public ContactSelectFragmentAdapter N;

    /* renamed from: O, reason: collision with root package name */
    public View f10823O;
    public View P;
    public boolean P0;
    public ContactSelectListViewModel Q;
    public Set<String> R;
    public boolean S;
    public boolean T;
    public IUserActiveViewModel V;
    public long V0;
    public final String W;

    /* renamed from: X, reason: collision with root package name */
    public C1840400xsp f10824X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10825Y;
    public boolean Z;
    public final ActionChain b1;
    public Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> e;
    public Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> f;
    public IImShareCallback g;
    public final Lazy g1;
    public TitleParams h;
    public SearchParams j;
    public C1839730xrk k;
    public C1839610xrY l;

    /* renamed from: m, reason: collision with root package name */
    public ITopEntrance f10826m;
    public C1839480xrL n;
    public ListParams o;
    public C1839430xrG p;
    public final FpsTracer p1;
    public ContactParams r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f10827t;
    public BottomSheetDialog u;
    public boolean u1;
    public TextView v;
    public C1840120xsN v1;
    public ImTextTitleBar w;
    public FrameLayout x;
    public boolean x1;
    public View y;
    public final Map<String, String> y1;
    public C1840300xsf z;
    public C1839570xrU q = new C1839570xrU(null, null, false, false, false, false, false, 255);
    public final C1832830xgc G = new C1832830xgc();
    public final List<IMContact> H = new ArrayList();
    public final List<IMContact> I = new ArrayList();
    public final MutableLiveData<Integer> L = new MutableLiveData<>();
    public final Set<IPanelEventListener> M = new LinkedHashSet();
    public final List<Triple<IMContact, Integer, Integer>> U = new ArrayList();

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "ContactSelectFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/newpanel/ContactSelectFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ContactSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadCustomDialogAdapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:434:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x08b6  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r23, android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 2519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void PV() {
        this.x1 = true;
        JV();
        BottomSheetDialog bottomSheetDialog = this.u;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xsN] */
    public final InterfaceC1838970xqW TV() {
        if (this.v1 == null) {
            this.v1 = new InterfaceC1838970xqW() { // from class: X.0xsN
                @Override // X.InterfaceC1838970xqW
                public final C1840110xsM LIZ() {
                    return new C1840110xsM(this.LIZ);
                }

                @Override // X.InterfaceC1838970xqW
                public final C1840170xsS getPageData() {
                    return new C1840170xsS(this.LIZ);
                }

                @Override // X.InterfaceC1838970xqW
                public final C1838980xqX getPageInfo() {
                    return new C1838980xqX(this.LIZ);
                }
            };
        }
        return this.v1;
    }

    public final boolean UV() {
        if (this.q.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public final boolean ZV() {
        C1839430xrG c1839430xrG = this.p;
        if (c1839430xrG != null) {
            Intrinsics.checkNotNull(c1839430xrG);
            if (c1839430xrG.LIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final boolean isNeedTopBar() {
        return PlatformAbility.LIZIZ.getPad().LJIIJJI();
    }

    public final void VV() {
        ContactSelectFragmentAdapter contactSelectFragmentAdapter = this.N;
        if (contactSelectFragmentAdapter != null && !contactSelectFragmentAdapter.L) {
            ContactSelectPanelMonitor.LIZ(0);
            if (ZV()) {
                C1840520xt1.LIZIZ();
            }
            ContactSelectFragmentAdapter contactSelectFragmentAdapter2 = this.N;
            if (contactSelectFragmentAdapter2 != null) {
                contactSelectFragmentAdapter2.L = true;
            }
        }
    }

    public final boolean isPadOrFold() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getPad().isPad() && !platformAbility.getPad().isFoldDevice()) {
            return false;
        }
        return true;
    }

    static {
        UIUtils.dip2Px(C1740710vI2.LIZJ(), 4.0f);
        L1 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
        P1 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 12.0f);
        T1 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 46.0f);
        UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f);
    }

    public final void IV() {
        View view = this.F;
        if (view != null) {
            this.Z = false;
            ContactSelectFragmentAdapter contactSelectFragmentAdapter = this.N;
            if (contactSelectFragmentAdapter != null) {
                Intrinsics.checkNotNull(view);
                View view2 = contactSelectFragmentAdapter.K;
                if (view2 == null) {
                    contactSelectFragmentAdapter.K = view;
                    contactSelectFragmentAdapter.notifyItemInserted(0);
                } else {
                    if (Intrinsics.areEqual(view2, view)) {
                        return;
                    }
                    contactSelectFragmentAdapter.K = view;
                    contactSelectFragmentAdapter.notifyItemChanged(0);
                }
            }
        }
    }

    public final void JV() {
        SharePackage sharePackage;
        ShareParams shareParams;
        BottomSheetDialog bottomSheetDialog = this.u;
        if (bottomSheetDialog != null) {
            ContactParams contactParams = this.r;
            if (contactParams != null) {
                C1839430xrG c1839430xrG = contactParams.LJIILL;
                if (c1839430xrG == null || (shareParams = c1839430xrG.LJI) == null || (sharePackage = shareParams.c) == null) {
                    sharePackage = contactParams.LJIIZILJ;
                }
            } else {
                sharePackage = null;
            }
            C2304011F0i.LIZ(bottomSheetDialog, "a1128.b865042", 3, sharePackage, "ContactSelectFragment");
        }
    }

    public final boolean NV() {
        int size;
        if (!ZV()) {
            return true;
        }
        ContactSelectListViewModel contactSelectListViewModel = this.Q;
        if (contactSelectListViewModel != null) {
            size = ((ArrayList) contactSelectListViewModel.ml1()).size();
        } else {
            size = 0;
        }
        if (size >= ImCreateGroupNumLimitExp.LIZ() - 1) {
            return true;
        }
        return false;
    }

    public final boolean SV() {
        String str;
        ContactParams contactParams;
        ListParams listParams;
        C1840060xsH c1840060xsH;
        ListParams listParams2;
        IMContactSelectDataConfig iMContactSelectDataConfig;
        ContactParams contactParams2 = this.r;
        if (contactParams2 != null && (listParams2 = contactParams2.LJIIIZ) != null && (iMContactSelectDataConfig = listParams2.LIZ) != null) {
            str = iMContactSelectDataConfig.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "getMoreShareConfigV2") || ((contactParams = this.r) != null && (listParams = contactParams.LJIIIZ) != null && (c1840060xsH = listParams.LJJIJIIJI) != null && c1840060xsH.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ContactSelectListViewModel contactSelectListViewModel;
        ListParams listParams;
        ICellInterceptorPanelEventListener iCellInterceptorPanelEventListener;
        C1839430xrG c1839430xrG;
        InterfaceC1840180xsT interfaceC1840180xsT;
        super.onResume();
        ContactParams contactParams = this.r;
        if (contactParams != null && (c1839430xrG = contactParams.LJIILL) != null && (interfaceC1840180xsT = c1839430xrG.LJIIJJI) != null) {
            interfaceC1840180xsT.onShow(this.u);
        }
        ContactParams contactParams2 = this.r;
        if (contactParams2 != null && (listParams = contactParams2.LJIIIZ) != null && (iCellInterceptorPanelEventListener = listParams.LIZIZ) != null) {
            iCellInterceptorPanelEventListener.onShow(this.u);
        }
        ContactSelectListViewModel contactSelectListViewModel2 = this.Q;
        if ((contactSelectListViewModel2 == null || !contactSelectListViewModel2.ol1()) && (contactSelectListViewModel = this.Q) != null) {
            contactSelectListViewModel.ql1(false, "onResume");
        }
    }

    public final int OV() {
        if (((Boolean) IMCreateGroupPanelShowAnimationSetting.LIZ.getValue()).booleanValue() && this.q.LIZ == SheetAnimate.BottomInOut && ZV()) {
            return R.style.__res_0x7f12070e;
        }
        int i = C1840540xt3.LIZIZ[this.q.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return R.style.__res_0x7f1208ea;
                }
                return R.style.__res_0x7f1207f1;
            }
            return R.style.__res_0x7f120896;
        }
        return R.style.bottom_dialog_anim;
    }

    public final int getFragmentHeight() {
        if (isPadOrFold()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
            return getPadAdaptMaxHeight(availableWindowSizeLJI.getWidth(), availableWindowSizeLJI.getHeight());
        }
        if (!UV()) {
            return C1840650xtE.LJI;
        }
        if (this.f10825Y) {
            return (int) (C1843070xx8.LJII * UIUtils.getScreenHeight(getContext()));
        }
        Integer num = this.q.LIZIZ;
        if (num != null) {
            return num.intValue();
        }
        return C1840650xtE.LIZ;
    }

    public final int getSearchHeight() {
        View view;
        View rootView;
        View viewLIZ;
        int height;
        if (isPadOrFold()) {
            return this.K;
        }
        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
        C2051907u6 c2051907u6 = ContactSelectAndroid15AdapterSettings.LIZ;
        if (Build.VERSION.SDK_INT >= 35 && ((C2051907u6) ContactSelectAndroid15AdapterSettings.LIZIZ.getValue()).LIZ() && (view = getView()) != null && (rootView = view.getRootView()) != null && (viewLIZ = C23474091p.LIZ(R.id.d2u, rootView)) != null && (height = viewLIZ.getHeight()) > 0) {
            return RangesKt___RangesKt.coerceAtMost(i, height);
        }
        return i;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        ContactSelectListViewModel contactSelectListViewModel;
        MutableLiveData<C1840480xsx> mutableLiveDataWl1;
        C1840480xsx value;
        Boolean boolValueOf;
        if (SV() && (contactSelectListViewModel = this.Q) != null && (mutableLiveDataWl1 = contactSelectListViewModel.wl1()) != null && (value = mutableLiveDataWl1.getValue()) != null && !UnitExtensionKt.LIZ(Boolean.valueOf(value.LIZJ)) && value.LJFF) {
            ContactSelectListViewModel contactSelectListViewModel2 = this.Q;
            if (contactSelectListViewModel2 != null) {
                boolValueOf = Boolean.valueOf(contactSelectListViewModel2.isLoading());
            } else {
                boolValueOf = null;
            }
            if (UnitExtensionKt.LIZ(boolValueOf) || System.currentTimeMillis() - this.V0 <= 100) {
                return;
            }
            this.V0 = System.currentTimeMillis();
            ContactSelectFragmentAdapter contactSelectFragmentAdapter = this.N;
            if (contactSelectFragmentAdapter != null) {
                contactSelectFragmentAdapter.resetShowFooter(true);
            }
            ContactSelectFragmentAdapter contactSelectFragmentAdapter2 = this.N;
            if (contactSelectFragmentAdapter2 != null) {
                contactSelectFragmentAdapter2.showLoadMoreLoading();
            }
            ContactSelectListViewModel contactSelectListViewModel3 = this.Q;
            if (contactSelectListViewModel3 != null) {
                contactSelectListViewModel3.vl1().loadMore();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0xsR] */
    public ContactSelectFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.W = string;
        this.Z = true;
        this.L0 = new JsEventSubscriber() { // from class: X.0xsR
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string2;
                String string3;
                String str;
                String str2;
                ListParams listParams;
                C1840150xsQ c1840150xsQ;
                ListParams listParams2;
                C1840150xsQ c1840150xsQ2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                IMContact iMContactLIZLLL = null;
                if (params != null) {
                    string2 = params.getString("conversation_id");
                } else {
                    string2 = null;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string3 = params2.getString("verify_key");
                } else {
                    string3 = null;
                }
                IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx update button conversationId");
                sb.append(string2);
                sb.append(" verifyKey");
                sb.append(string3);
                sb.append(' ');
                ContactParams contactParams = this.a.r;
                if (contactParams != null && (listParams2 = contactParams.LJIIIZ) != null && (c1840150xsQ2 = listParams2.LJJIJIL) != null) {
                    str = c1840150xsQ2.LIZIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                ContactParams contactParams2 = this.a.r;
                if (contactParams2 != null && (listParams = contactParams2.LJIIIZ) != null && (c1840150xsQ = listParams.LJJIJIL) != null) {
                    str2 = c1840150xsQ.LIZIZ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(string3, str2)) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(string2);
                    if (conversationLJII != null) {
                        iMContactLIZLLL = C1841960xvL.LIZLLL(conversationLJII);
                    }
                    ContactSelectFragmentAdapter contactSelectFragmentAdapter = this.a.N;
                    if (contactSelectFragmentAdapter != null) {
                        contactSelectFragmentAdapter.LLLLZLLLI(iMContactLIZLLL);
                    }
                }
            }
        };
        this.b1 = new ActionChain(new ALambdaS1021S0100000_36(this, 5));
        this.g1 = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(661));
        FpsTracer fpsTracer = new FpsTracer("contact_select_panel");
        fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0xtL
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
            public final void LIZ(JSONObject jSONObject) throws JSONException {
                jSONObject.put("new_panel", ProfileManager.VERSION);
                C1738000vDf c1738000vDf = (C1738000vDf) this.LIZ.g1.getValue();
                Intrinsics.checkNotNull(jSONObject);
                C1738000vDf.LIZ(c1738000vDf, jSONObject, "", this.LIZ.SV(), 8);
            }
        });
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0xtV
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(double d) {
                ((C1738000vDf) this.LIZ.g1.getValue()).LIZJ = d;
            }
        });
        this.p1 = fpsTracer;
        this.y1 = new LinkedHashMap();
        this.C1 = new ArrayList();
        this.H1 = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void XV() {
        /*
            r15 = this;
            boolean r0 = r15.NV()
            if (r0 != 0) goto L35
            androidx.fragment.app.FragmentActivity r5 = r15.getActivity()
            if (r5 == 0) goto L34
            com.bytedance.dux.toast.DuxToastV2 r4 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            android.content.res.Resources r3 = r5.getResources()
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            int r0 = com.ss.android.ugc.aweme.im.group.api.exp.ImCreateGroupNumLimitExp.LIZ()
            int r0 = r0 - r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 0
            r2[r0] = r1
            r0 = 2131836357(0x7f113dc5, float:1.9305879E38)
            java.lang.String r6 = r3.getString(r0, r2)
            r7 = 0
            r9 = 0
            r13 = 252(0xfc, float:3.53E-43)
            r8 = r7
            r10 = r9
            r11 = r7
            r12 = r9
            r14 = r7
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L34:
            return
        L35:
            java.util.Map<java.lang.String, java.lang.String> r0 = r15.y1
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            com.ss.android.ugc.aweme.im.service.model.ListParams r1 = r15.o
            r4 = 0
            if (r1 == 0) goto L5b
            kotlin.jvm.functions.Function1<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>, kotlin.Unit> r0 = r1.LJIILL
            if (r0 == 0) goto L5b
            if (r1 == 0) goto L5a
            kotlin.jvm.functions.Function1<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>, kotlin.Unit> r1 = r1.LJIILL
            if (r1 == 0) goto L5a
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r0 = r15.Q
            if (r0 == 0) goto L57
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r0 = r0.i
            if (r0 == 0) goto L57
            java.lang.Object r4 = r0.getValue()
        L57:
            r1.invoke(r4)
        L5a:
            return
        L5b:
            com.ss.android.ugc.aweme.im.service.model.ContactParams r0 = r15.r
            if (r0 == 0) goto La8
            X.0xrG r0 = r0.LJIILL
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.im.service.model.CreateGroupParams r3 = r0.LIZIZ
            if (r3 == 0) goto La8
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r0 = r15.Q
            if (r0 == 0) goto La0
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r0 = r0.i
            if (r0 == 0) goto La0
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto La0
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L86:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            java.lang.String r0 = r0.getUidS()
            r2.add(r0)
            goto L86
        L9a:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r2)
            if (r0 != 0) goto La5
        La0:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        La5:
            r3.setMemberList(r0)
        La8:
            com.ss.android.ugc.aweme.im.picker.ActionChain r0 = r15.b1
            r0.LIZIZ(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.XV():void");
    }

    public final void YV() {
        Drawable drawable;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1839570xrU c1839570xrU;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Drawable drawable2;
        Function1<? super ImageView, Unit> function1;
        Drawable drawable3;
        View view2;
        C1839570xrU c1839570xrU2;
        Drawable lightDrawable;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1839610xrY c1839610xrY = this.l;
        Drawable lightDrawable2 = null;
        ViewStub viewStub = null;
        if (c1839610xrY != null && (function1 = c1839610xrY.LIZIZ) != null) {
            View view3 = this.s;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pl3)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(null);
            }
            ContactParams contactParams = this.r;
            if (contactParams != null && (c1839570xrU2 = contactParams.LIZ) != null && c1839570xrU2.LIZLLL) {
                View view4 = this.s;
                if (view4 != null) {
                    C1839610xrY c1839610xrY2 = this.l;
                    if (c1839610xrY2 == null || (lightDrawable = c1839610xrY2.LIZJ) == null) {
                        Context context = getContext();
                        if (context != null) {
                            lightDrawable = ThemeHelperKt.getLightDrawable(context, R.drawable.im_bg_search_share_radius_20);
                        } else {
                            lightDrawable = null;
                        }
                    }
                    view4.setBackground(lightDrawable);
                }
            } else {
                C1839610xrY c1839610xrY3 = this.l;
                if (c1839610xrY3 != null && (drawable3 = c1839610xrY3.LIZ) != null && (view2 = this.s) != null) {
                    view2.setBackground(drawable3);
                }
            }
            View view5 = this.s;
            if (view5 != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.nq_);
            }
            C1841780xv3 c1841780xv3 = new C1841780xv3(viewStub, R.id.nq_);
            c1841780xv3.setVisibility(0);
            View realView = c1841780xv3.getRealView();
            if ((realView instanceof ImageView) && realView != null) {
                function1.invoke(realView);
                return;
            }
            return;
        }
        ContactParams contactParams2 = this.r;
        if (contactParams2 != null && (c1839570xrU = contactParams2.LIZ) != null && c1839570xrU.LIZLLL) {
            View view6 = this.s;
            if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.pl3)) != null) {
                C1839610xrY c1839610xrY4 = this.l;
                if (c1839610xrY4 != null && (drawable2 = c1839610xrY4.LIZJ) != null) {
                    lightDrawable2 = drawable2;
                } else {
                    Context context2 = getContext();
                    if (context2 != null) {
                        lightDrawable2 = ThemeHelperKt.getLightDrawable(context2, R.drawable.im_bg_search_share_radius_20);
                    }
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(lightDrawable2);
                return;
            }
            return;
        }
        if (c1839610xrY == null || (drawable = c1839610xrY.LIZ) == null || (view = this.s) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl3)) == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawable);
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Activity activity;
        FragmentActivity activity2;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        FragmentActivity activity3;
        super.onDestroy();
        C1840300xsf c1840300xsf = this.z;
        if (c1840300xsf != null) {
            c1840300xsf.LJIIJ.destroy();
        }
        this.M.clear();
        ((LinkedHashMap) this.y1).clear();
        this.e = null;
        this.f = null;
        this.x1 = false;
        ContactSelectListViewModel contactSelectListViewModel = this.Q;
        if (contactSelectListViewModel != null) {
            contactSelectListViewModel.i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        ContactSelectListViewModel contactSelectListViewModel2 = this.Q;
        if (contactSelectListViewModel2 != null) {
            contactSelectListViewModel2.g.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
        ContactSelectListViewModel contactSelectListViewModel3 = this.Q;
        if (contactSelectListViewModel3 != null) {
            contactSelectListViewModel3.onCleared();
        }
        JV();
        this.u = null;
        this.G.LIZIZ();
        IUserActiveViewModel iUserActiveViewModel = this.V;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        EventBusWrapper.unregister(this);
        if ((getActivity() instanceof AbstractActivityC396180FYn) && (activity2 = getActivity()) != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null && fragments.isEmpty() && (activity3 = getActivity()) != null) {
            activity3.finish();
        }
        SearchParams searchParams = this.j;
        if (searchParams != null && searchParams.LJIILIIL) {
            EditText editText = this.H0;
            if (editText != null) {
                editText.clearFocus();
            }
            Context context = getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                C1220130hkO.LIZJ(activity, this.H0);
            }
        }
        EventCenter.unregisterJsEventSubscriber("im_contact_panel_update_button_state", this.L0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dW() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.dW():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showEmptyView() {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.showEmptyView():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateTitle() {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.updateTitle():void");
    }

    @Subscribe
    public final void onDismiss(C1841950xvK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PV();
    }

    @Subscribe
    public final void onEvent(C1839320xr5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ListParams listParams = this.o;
        if (listParams != null && listParams.LJJIIZ) {
            JV();
            BottomSheetDialog bottomSheetDialog = this.u;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }
        }
    }

    public final void MV(List<? extends IMContact> list) {
        int i = 8;
        if (list.isEmpty()) {
            showEmptyView();
            RecyclerView recyclerView = this.B;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            ViewGroup viewGroup = this.C;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        FrameLayout frameLayout = this.x;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.B;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.C;
        if (viewGroup2 == null) {
            return;
        }
        if (this.p != null) {
            i = 0;
        }
        viewGroup2.setVisibility(i);
    }

    public final void aW(boolean z) {
        ListParams listParams;
        ContactParams contactParams = this.r;
        if (contactParams != null && (listParams = contactParams.LJIIIZ) != null && listParams.LJIJI) {
            if (z) {
                DmtStatusView dmtStatusView = new DmtStatusView(requireContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new ViewGroup.LayoutParams(-1, -1));
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
                builderCreateDefaultBuilder.useDefaultLoadingView();
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                FrameLayout frameLayout = this.x;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                FrameLayout frameLayout2 = this.x;
                if (frameLayout2 != null) {
                    frameLayout2.addView(dmtStatusView);
                }
                dmtStatusView.showLoading();
                FrameLayout frameLayout3 = this.x;
                if (frameLayout3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(frameLayout3);
                }
                RecyclerView recyclerView = this.B;
                if (recyclerView != null) {
                    ViewExtensionsKt.LJII(recyclerView);
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = this.B;
            if (recyclerView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(recyclerView2);
            }
            FrameLayout frameLayout4 = this.x;
            if (frameLayout4 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(frameLayout4);
        }
    }

    public final void setPeekHeight(int i) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        CoordinatorLayout.LayoutParams layoutParams3;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams3 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams3.getBehavior();
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pl3)) != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams2.height = i;
        }
    }

    public final void WV(String str) {
        Object objEmptyMap;
        ListParams listParams;
        ChooseMode chooseMode;
        HashMap<String, String> map;
        Integer numValueOf = null;
        if (str != null) {
            ContactParams contactParams = this.r;
            if (contactParams != null) {
                map = contactParams.LJIIJJI;
            } else {
                map = null;
            }
            C1866710yZG.LJFF(str, map);
        }
        Pair[] pairArr = new Pair[3];
        ContactParams contactParams2 = this.r;
        if (contactParams2 != null && (listParams = contactParams2.LJIIIZ) != null && (chooseMode = listParams.LIZJ) != null) {
            numValueOf = Integer.valueOf(chooseMode.LIZ);
        }
        pairArr[0] = TuplesKt.to("choose_mode", String.valueOf(numValueOf));
        List<Triple<IMContact, Integer, Integer>> list = this.U;
        ArrayList arrayList = new ArrayList();
        for (Triple<IMContact, Integer, Integer> triple : list) {
            if (triple.getThird().intValue() != 6) {
                arrayList.add(triple);
            }
        }
        pairArr[1] = TuplesKt.to("action_num", String.valueOf(arrayList.size()));
        List<Triple<IMContact, Integer, Integer>> list2 = this.U;
        ArrayList arrayList2 = new ArrayList();
        for (Triple<IMContact, Integer, Integer> triple2 : list2) {
            if (triple2.getThird().intValue() == 6) {
                arrayList2.add(triple2);
            }
        }
        pairArr[2] = TuplesKt.to("chat_num", String.valueOf(arrayList2.size()));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        ContactParams contactParams3 = this.r;
        if (contactParams3 == null || (objEmptyMap = contactParams3.LJIIJJI) == null) {
            objEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(objEmptyMap);
        C1866710yZG.LJFF("select_panel_main_btn_click", mapMutableMapOf);
    }

    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void onF2fEvent(C1376610lom event) {
        Long lSafeToLong;
        CreateGroupParams createGroupParams;
        String name;
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(event.LIZ);
        if (conversationLJII != null) {
            C1070370dqq c1070370dqq = new C1070370dqq();
            c1070370dqq.LIZJ = conversationLJII.getConversationId();
            c1070370dqq.LIZLLL = Long.valueOf(conversationLJII.getConversationShortId());
            c1070370dqq.LJFF = ConversationExtKt.LJJJJ(conversationLJII);
            ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
            if (coreInfo == null || (name = coreInfo.getName()) == null) {
                name = "";
            }
            c1070370dqq.LJ = name;
            c1070370dqq.LIZIZ = GroupCreateFrom.F2F;
            Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2 = this.e;
            if (function2 != null) {
                function2.invoke(c1070370dqq, this.u);
            }
            Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> function22 = this.f;
            if (function22 != null) {
                function22.invoke(c1070370dqq, TV());
            }
        } else {
            C1070370dqq c1070370dqq2 = new C1070370dqq();
            String str = event.LIZ;
            c1070370dqq2.LIZJ = str;
            if (str != null) {
                lSafeToLong = ExtKt.safeToLong(str);
            } else {
                lSafeToLong = null;
            }
            c1070370dqq2.LIZLLL = lSafeToLong;
            c1070370dqq2.LJFF = "0";
            c1070370dqq2.LIZIZ = GroupCreateFrom.F2F;
            Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function23 = this.e;
            if (function23 != null) {
                function23.invoke(c1070370dqq2, this.u);
            }
            Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> function24 = this.f;
            if (function24 != null) {
                function24.invoke(c1070370dqq2, TV());
            }
        }
        if (((Boolean) F2fCreateGroupClosePanelSettings.LIZ.getValue()).booleanValue()) {
            C1839430xrG c1839430xrG = this.p;
            if (c1839430xrG != null && (createGroupParams = c1839430xrG.LIZIZ) != null && createGroupParams.getNotDismiss()) {
                return;
            }
            ContactParams contactParams = this.r;
            if (contactParams != null && contactParams.LJIJJ) {
                return;
            }
            PV();
        }
    }

    public final void onMemberSelected(List<? extends IMContact> list) {
        SearchHeadListViewV2 searchHeadListViewV2;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C1839570xrU c1839570xrU;
        EditText editText;
        C1839570xrU c1839570xrU2;
        C1840050xsG c1840050xsG;
        boolean z;
        EditText editText2;
        updateTitle();
        dW();
        View view = this.s;
        if (view != null) {
            searchHeadListViewV2 = (SearchHeadListViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w98);
        } else {
            searchHeadListViewV2 = null;
        }
        SearchParams searchParams = this.j;
        if (searchParams != null && (c1840050xsG = searchParams.LIZ) != null && c1840050xsG.LIZ && searchHeadListViewV2 != null) {
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                ImageView imageView = searchHeadListViewV2.c;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                RecyclerView recyclerView = searchHeadListViewV2.b;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                searchHeadListViewV2.LIZ();
            } else {
                ImageView imageView2 = searchHeadListViewV2.c;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                RecyclerView recyclerView2 = searchHeadListViewV2.b;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                AbstractC1840380xsn<?> abstractC1840380xsn = searchHeadListViewV2.g;
                if (abstractC1840380xsn != null && abstractC1840380xsn.ol1() && list.size() > searchHeadListViewV2.f.getItemCount() && (editText2 = searchHeadListViewV2.d) != null) {
                    editText2.setText("");
                }
            }
            if (searchHeadListViewV2.f.getItemCount() > 0) {
                int itemCount = searchHeadListViewV2.f.getItemCount();
                SearchHeadListAdapter searchHeadListAdapter = searchHeadListViewV2.f;
                ALambdaS125S0201000_36 aLambdaS125S0201000_36 = new ALambdaS125S0201000_36((List) list, (List<? extends IMContact>) itemCount, (int) searchHeadListViewV2, (SearchHeadListViewV2) 13);
                searchHeadListAdapter.getClass();
                C1843770xyG.LIZ(searchHeadListAdapter, list, aLambdaS125S0201000_36);
            } else {
                searchHeadListViewV2.f.LLLLZLL(list);
            }
        }
        ContactSelectListViewModel contactSelectListViewModel = this.Q;
        if (contactSelectListViewModel != null && contactSelectListViewModel.ol1()) {
            ContactParams contactParams = this.r;
            if (contactParams != null && (c1839570xrU2 = contactParams.LIZ) != null && c1839570xrU2.LJFF && searchHeadListViewV2 != null) {
                EditText editText3 = searchHeadListViewV2.d;
                if (editText3 != null) {
                    editText3.setText("");
                }
                searchHeadListViewV2.LIZ();
            }
            ContactParams contactParams2 = this.r;
            if (contactParams2 != null && (c1839570xrU = contactParams2.LIZ) != null && c1839570xrU.LJI && searchHeadListViewV2 != null && (editText = searchHeadListViewV2.d) != null) {
                editText.setText("");
            }
        }
        if (list != null && !list.isEmpty()) {
            ContactSelectListViewModel contactSelectListViewModel2 = this.Q;
            if (contactSelectListViewModel2 != null && (mutableLiveData2 = contactSelectListViewModel2.o) != null) {
                mutableLiveData2.postValue(Boolean.TRUE);
                return;
            }
            return;
        }
        ContactSelectListViewModel contactSelectListViewModel3 = this.Q;
        if (contactSelectListViewModel3 == null || (mutableLiveData = contactSelectListViewModel3.o) == null) {
            return;
        }
        mutableLiveData.postValue(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x031b A[PHI: r4
      0x031b: PHI (r4v5 boolean) = (r4v4 boolean), (r4v21 boolean) binds: [B:235:0x0317, B:61:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0320 A[PHI: r4 r9
      0x0320: PHI (r4v6 boolean) = (r4v5 boolean), (r4v20 boolean) binds: [B:238:0x031c, B:64:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x0320: PHI (r9v2 boolean) = (r9v1 boolean), (r9v9 boolean) binds: [B:238:0x031c, B:64:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0168  */
    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.onCreate(android.os.Bundle):void");
    }

    public final void RV(ContactSelectListViewModel contactSelectListViewModel, C1840480xsx c1840480xsx) {
        ListParams listParams;
        List<AvatarAttachedType> list;
        IUserActiveViewModel iUserActiveViewModel;
        ContactParams contactParams = contactSelectListViewModel.k;
        if (contactParams != null && (listParams = contactParams.LJIIIZ) != null && (list = listParams.LJIIJ) != null && list.contains(AvatarAttachedType.ONLINE)) {
            Context context = getContext();
            if (context == null) {
                context = C1740710vI2.LIZJ();
            }
            Intrinsics.checkNotNull(context);
            if (NetworkUtils.isNetworkAvailable(context) && (iUserActiveViewModel = this.V) != null) {
                iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) c1840480xsx.LIZLLL), UserActiveFetchScene.SHARE_PULL, 0);
            }
        }
    }

    public final void cW(String str, C1840810xtU c1840810xtU) {
        ContactSelectListViewModel contactSelectListViewModel;
        MutableLiveData<C961410b16> mutableLiveData;
        List<IMContact> mutableList;
        MutableLiveData<List<IMContact>> mutableLiveData2;
        ContactSelectListViewModelWithRecentShare contactSelectListViewModelWithRecentShare;
        MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData3;
        List<IMContact> list = c1840810xtU.LIZ;
        if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null && !mutableList.isEmpty()) {
            ContactSelectListViewModel contactSelectListViewModel2 = this.Q;
            if ((contactSelectListViewModel2 instanceof ContactSelectListViewModelWithRecentShare) && (contactSelectListViewModelWithRecentShare = (ContactSelectListViewModelWithRecentShare) contactSelectListViewModel2) != null && (mutableLiveData3 = contactSelectListViewModelWithRecentShare.E) != null) {
                mutableLiveData3.setValue(TuplesKt.to(str, mutableList));
            }
            ContactSelectListViewModel contactSelectListViewModel3 = this.Q;
            if (contactSelectListViewModel3 != null && (mutableLiveData2 = contactSelectListViewModel3.i) != null) {
                mutableLiveData2.setValue(mutableList);
            }
        }
        C961410b16 c961410b16 = c1840810xtU.LIZIZ;
        if (c961410b16 != null && (contactSelectListViewModel = this.Q) != null && (mutableLiveData = contactSelectListViewModel.q) != null) {
            mutableLiveData.setValue(c961410b16);
        }
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final int getPadAdaptMaxHeight(float f, float f2) {
        int i;
        ListParams listParams;
        ITopEntrance iTopEntrance;
        if (isPadOrFold()) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ContactParams contactParams = this.r;
            if (contactParams != null && contactParams.LJIL) {
                i = C1840650xtE.LIZLLL;
            } else {
                ITopEntrance iTopEntrance2 = this.f10826m;
                if (iTopEntrance2 != null && (iTopEntrance2.getShowF2fEntrance() || ((iTopEntrance = this.f10826m) != null && iTopEntrance.getShowCreatePublicGroupEntrance()))) {
                    i = C1840650xtE.LIZJ;
                } else {
                    ContactParams contactParams2 = this.r;
                    if (contactParams2 != null && (listParams = contactParams2.LJIIIZ) != null && listParams.LJJ) {
                        i = C1840650xtE.LJ;
                    } else {
                        i = C1840650xtE.LIZIZ;
                    }
                }
            }
            int iMin = Math.min(i, iRoundToInt);
            this.L.setValue(Integer.valueOf(iMin));
            return iMin;
        }
        return getFragmentHeight();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void KV(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r8, X.C1840480xsx r9) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.KV(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel, X.0xsx):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void eW(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r12, X.C1840480xsx r13) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment.eW(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel, X.0xsx):void");
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.0xst] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        LayoutInflater layoutInflaterLIZ;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        ViewGroup viewGroup3;
        int i2;
        ContactParams contactParams;
        C1839570xrU c1839570xrU;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Integer num;
        ViewGroup viewGroup4;
        View contentView;
        ImTextTitleBar imTextTitleBar;
        Integer num2;
        ViewGroup viewGroup5;
        FragmentActivity activity;
        C1839570xrU c1839570xrU2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ContactParams contactParams2 = this.r;
        if (contactParams2 != null && (c1839570xrU2 = contactParams2.LIZ) != null && c1839570xrU2.LJ) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (activity = getActivity()) == null || (layoutInflaterLIZ = IMMediaAlbumLargeFontExpKt.LIZ(activity)) == null) {
            layoutInflaterLIZ = inflater;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterLIZ, R.layout.__res_0x7f0d174d, viewGroup, false);
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pl3);
        } else {
            viewGroup2 = null;
        }
        View view2 = this.s;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0w2_res_0x7f0aaf16);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.P = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.h != null) {
            if (viewGroup2 != null) {
                View viewInflate = inflater.inflate(R.layout.__res_0x7f0d1752, (ViewGroup) null);
                this.f10823O = viewInflate;
                TitleParams titleParams = this.h;
                if (titleParams != null && titleParams.LIZIZ != null && viewInflate != null && (viewGroup5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fkn)) != null) {
                    TitleParams titleParams2 = this.h;
                    Intrinsics.checkNotNull(titleParams2);
                    viewGroup5.addView(titleParams2.LIZIZ);
                }
                View view3 = this.f10823O;
                if (view3 != null) {
                    imTextTitleBar = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.title_bar);
                } else {
                    imTextTitleBar = null;
                }
                this.w = imTextTitleBar;
                viewGroup2.addView(this.f10823O, 1);
                TitleParams titleParams3 = this.h;
                if (titleParams3 != null && (num2 = titleParams3.LIZJ) != null) {
                    int iIntValue = num2.intValue();
                    View view4 = this.f10823O;
                    if (view4 != null) {
                        IMViewExtKt.setBottomMargin(view4, iIntValue);
                    }
                }
            }
            i = 2;
        } else {
            i = 1;
        }
        if (this.f10826m != null) {
            View view5 = this.s;
            if (view5 != null) {
                viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.pl3);
            } else {
                viewGroup4 = null;
            }
            ITopEntrance iTopEntrance = this.f10826m;
            if (iTopEntrance != null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                contentView = iTopEntrance.getContentView(contextRequireContext, TV());
            } else {
                contentView = null;
            }
            this.y = contentView;
            if (contentView != null && viewGroup4 != null) {
                viewGroup4.addView(contentView, i);
            }
        }
        View view6 = this.s;
        if (view6 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.m9q);
        } else {
            viewGroup3 = null;
        }
        if (this.j != null) {
            if (viewGroup3 != null) {
                View viewInflate2 = inflater.inflate(R.layout.__res_0x7f0d1750, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
                viewInflate2.setTag("search_view");
                SearchParams searchParams = this.j;
                if (searchParams != null && (num = searchParams.LIZLLL) != null) {
                    viewInflate2.setBackground(ResUtilKt.getDrawable(num.intValue()));
                }
                viewGroup3.addView(viewInflate2, 0);
            }
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.k != null && viewGroup3 != null) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            C1840400xsp c1840400xsp = new C1840400xsp(contextRequireContext2, this.r, new InterfaceC1840960xtj() { // from class: X.0xst
                @Override // X.InterfaceC1840960xtj
                public final void LIZ(FilterData old, FilterData filterData) {
                    ContactParams contactParams3;
                    ListParams listParams;
                    Intrinsics.checkNotNullParameter(old, "old");
                    Intrinsics.checkNotNullParameter(filterData, "new");
                    ContactSelectListViewModel contactSelectListViewModel = this.LIZ.Q;
                    if (contactSelectListViewModel != null) {
                        BaseSearchableRelationModelV2 baseSearchableRelationModelV2Vl1 = contactSelectListViewModel.vl1();
                        baseSearchableRelationModelV2Vl1.a = null;
                        baseSearchableRelationModelV2Vl1.b = null;
                        contactSelectListViewModel.f10829m = filterData.LIZ;
                        BaseSearchableRelationModelV2 baseSearchableRelationModelV2Vl12 = contactSelectListViewModel.vl1();
                        baseSearchableRelationModelV2Vl12.a = contactSelectListViewModel;
                        baseSearchableRelationModelV2Vl12.b = contactSelectListViewModel;
                        List<IMContact> listLIZJ = contactSelectListViewModel.vl1().LIZJ();
                        if ((listLIZJ == null || listLIZJ.isEmpty()) && (contactParams3 = contactSelectListViewModel.k) != null && (listParams = contactParams3.LJIIIZ) != null && listParams.LJIJI) {
                            IMExtKt.setValueSafely(contactSelectListViewModel.p, Boolean.TRUE);
                        }
                        contactSelectListViewModel.ql1(false, "change_filter");
                    }
                }
            });
            this.f10824X = c1840400xsp;
            viewGroup3.addView(c1840400xsp.LJI, i2);
        }
        C1839610xrY c1839610xrY = this.l;
        if (c1839610xrY != null) {
            YV();
            Integer num3 = c1839610xrY.LIZLLL;
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                View view7 = this.s;
                if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.m9q)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setBackgroundResource(iIntValue2);
                }
            }
            if (c1839610xrY.LJI) {
                View view8 = this.s;
                if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.m9q)) != null) {
                    IMViewExtKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, UnitExtKt.getDp2px(16.0f));
                }
                View view9 = this.s;
                if (view9 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.m9q)) != null) {
                    IMViewExtKt.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, UnitExtKt.getDp2px(16.0f));
                }
                View view10 = this.s;
                if (view10 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.qdw)) != null) {
                    IMViewExtKt.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 0);
                }
                View view11 = this.s;
                if (view11 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.qdw)) != null) {
                    IMViewExtKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0);
                }
            }
            Integer num4 = c1839610xrY.LJ;
            if (num4 != null) {
                int iIntValue3 = num4.intValue();
                View view12 = this.s;
                if (view12 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.m9q)) != null) {
                    IMViewExtKt.setBottomMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iIntValue3);
                }
            }
        }
        if (ImSafeGroupBigFontSetting.LIZ() && (contactParams = this.r) != null && (c1839570xrU = contactParams.LIZ) != null && c1839570xrU.LJ && (view = this.P) != null) {
            UnitExtensionKt.setMargins(view, 0, UExKt.LIZIZ(6), 0, UExKt.LIZIZ(10));
        }
        return this.s;
    }
}
