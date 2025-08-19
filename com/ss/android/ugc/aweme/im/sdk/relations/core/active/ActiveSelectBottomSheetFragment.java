package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.AbstractC397190Fb0;
import X.C397630Fbi;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.ADListenerS700S0100000_8;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.reflect.TypeToken;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.ActiveStatusFriendViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class ActiveSelectBottomSheetFragment extends BaseSelectFragment<ActiveStatusFriendViewModel> {
    public String A;
    public String B;
    public View C;
    public LinearLayout D;
    public DmtTextView E;
    public DmtTextView F;
    public final Lazy G;
    public BottomSheetDialog s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f10807t;
    public final TransmitHandler u;
    public DmtTextView v;
    public int w;
    public DmtTextView x;
    public ImageView y;
    public List<? extends IMContact> z;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "ActiveSelectBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean VV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d183b;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/core/active/ActiveSelectBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ActiveSelectBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final SearchHeadListView WV() {
        ViewGroup viewGroup = this.f10807t;
        if (viewGroup != null) {
            return (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w98);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.G.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        if (UV().sl1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final RecyclerView getMemberListView() {
        RecyclerView recyclerView;
        ViewGroup viewGroup = this.f10807t;
        if (viewGroup != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
        } else {
            recyclerView = null;
        }
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        int i;
        Bundle bundle;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && (bundle = enterRelationParams.H0) != null) {
            i = bundle.getInt("key_private_active_setting_option");
        } else {
            i = 0;
        }
        this.w = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.post(new C397630Fbi(this.w, new ArrayList(), true, false));
        EventBusWrapper.unregister(this);
    }

    public ActiveSelectBottomSheetFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActiveSelectBottomSheetFragment_<init>_uiHandler");
        this.u = transmitHandler;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 291));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() throws Resources.NotFoundException {
        Resources resources;
        String string;
        Resources resources2;
        DmtTextView dmtTextView = this.E;
        String string2 = null;
        if (dmtTextView != null) {
            Context context = getContext();
            if (context != null && (resources2 = context.getResources()) != null) {
                string = resources2.getString(R.string.__res_0x7f114903);
            } else {
                string = null;
            }
            dmtTextView.setText(string);
        }
        DmtTextView dmtTextView2 = this.F;
        if (dmtTextView2 != null) {
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                string2 = resources.getString(R.string.__res_0x7f114900);
            }
            dmtTextView2.setText(string2);
        }
        LinearLayout linearLayout = this.D;
        if (linearLayout != null) {
            IMExtKt.setBottomMargin(linearLayout, UnitUtils.dp2px(234.0d));
        }
        LinearLayout linearLayout2 = this.D;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        boolean z;
        DmtTextView dmtTextView = this.x;
        if (dmtTextView != null) {
            int iQl1 = UV().ql1();
            if (iQl1 > 0 || ((UV().f10735t == 1 && UV().u.size() > 0) || (UV().f10735t == 2 && UV().v.size() > 0))) {
                z = true;
            } else {
                z = false;
            }
            dmtTextView.setEnabled(z);
            if (dmtTextView.isEnabled()) {
                dmtTextView.setBackgroundResource(R.drawable.__res_0x7f080181);
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                dmtTextView.setText(context2.getResources().getString(R.string.__res_0x7f113ad6, Integer.valueOf(iQl1)));
                return;
            }
            dmtTextView.setBackgroundResource(R.color.__res_0x7f060040);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060187));
            dmtTextView.setText(R.string.__res_0x7f113fda);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() throws Resources.NotFoundException {
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView2;
        ImageView imageView;
        LinearLayout linearLayout;
        DmtTextView dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        String string;
        super.initViews();
        ViewGroup viewGroup = this.f10807t;
        DmtTextView dmtTextView4 = null;
        if (viewGroup != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.o3h);
        } else {
            dmtTextView = null;
        }
        this.v = dmtTextView;
        ViewGroup viewGroup2 = this.f10807t;
        if (viewGroup2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.yum);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView5 = this.v;
        if (dmtTextView5 != null) {
            if (this.w == 2) {
                string = getResources().getString(R.string.__res_0x7f113ad3);
            } else {
                string = getResources().getString(R.string.__res_0x7f113ad4);
            }
            dmtTextView5.setText(string);
        }
        SearchHeadListView searchHeadListViewWV = WV();
        if (searchHeadListViewWV != null) {
            searchHeadListViewWV.setSoftInputMode(32);
        }
        SearchHeadListView searchHeadListViewWV2 = WV();
        if (searchHeadListViewWV2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchHeadListViewWV2, R.id.w8m)) != null) {
            textView.setHint(R.string.__res_0x7f113aec);
        }
        SearchHeadListView searchHeadListViewWV3 = WV();
        if (searchHeadListViewWV3 != null) {
            int iDp2px = UnitUtils.dp2px(32.0d);
            int iDp2px2 = UnitUtils.dp2px(32.0d);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
            Intrinsics.checkNotNullParameter(scaleType, "scaleType");
            ViewGroup.LayoutParams layoutParams = searchHeadListViewWV3.c.getLayoutParams();
            layoutParams.width = iDp2px;
            layoutParams.height = iDp2px2;
            ImageView imageView2 = searchHeadListViewWV3.c;
            if (imageView2 != null) {
                imageView2.setScaleType(scaleType);
            }
        }
        SearchHeadListView searchHeadListViewWV4 = WV();
        if (searchHeadListViewWV4 != null) {
            SearchHeadListView searchHeadListViewWV5 = WV();
            if (searchHeadListViewWV5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchHeadListViewWV5, R.id.kkm);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(searchHeadListViewWV4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        SearchHeadListView searchHeadListViewWV6 = WV();
        if (searchHeadListViewWV6 != null) {
            searchHeadListViewWV6.setVisibility(8);
        }
        View view = this.C;
        if (view != null) {
            view.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.f10807t;
        if (viewGroup3 != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.f_7_res_0x7f0a2d06);
        } else {
            dmtTextView2 = null;
        }
        this.x = dmtTextView2;
        ViewGroup viewGroup4 = this.f10807t;
        if (viewGroup4 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.c_x_res_0x7f0a19ab);
        } else {
            imageView = null;
        }
        this.y = imageView;
        ViewGroup viewGroup5 = this.f10807t;
        if (viewGroup5 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.ui1);
        } else {
            linearLayout = null;
        }
        this.D = linearLayout;
        ViewGroup viewGroup6 = this.f10807t;
        if (viewGroup6 != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.y1h);
        } else {
            dmtTextView3 = null;
        }
        this.E = dmtTextView3;
        ViewGroup viewGroup7 = this.f10807t;
        if (viewGroup7 != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.y0q);
        }
        this.F = dmtTextView4;
        DmtTextView dmtTextView6 = this.x;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS45S0100000_8(this, 64));
        }
        ImageView imageView3 = this.y;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 2866));
        }
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Fbd
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                final EditText editText;
                super.onChanged();
                SearchHeadListView searchHeadListViewWV7 = this.LIZ.WV();
                if (searchHeadListViewWV7 != null && (editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchHeadListViewWV7, R.id.w8m)) != null) {
                    final boolean zIsFocused = editText.isFocused();
                    SearchHeadListView searchHeadListViewWV8 = this.LIZ.WV();
                    if (searchHeadListViewWV8 != null) {
                        TimonTransmit.android_view_View_postDelayed(searchHeadListViewWV8, new Runnable() { // from class: X.0Fbf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (zIsFocused) {
                                    editText.requestFocus();
                                }
                            }
                        }, 100L);
                    }
                }
            }
        });
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            LinearLayout linearLayout = this.D;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        } else {
            showEmptyView();
        }
        getMAdapter().LLLLZLL(list);
    }

    public static List hW(String uidList) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        try {
            List list = (List) GsonUtil.LJFF(uidList, new TypeToken<List<String>>() { // from class: X.08Bg
            }.getType());
            if (list == null) {
                return new ArrayList();
            }
            return list;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.act8.act27", "gact2sel1uidli", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("ActiveSelectedUidList:", e);
            return new ArrayList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 281);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(ActiveStatusFriendViewModel.class.getName(), (Class<ViewModel>) ActiveStatusFriendViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(ActiveStatusFriendViewModel.class.getName(), (Class<ViewModel>) ActiveStatusFriendViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        int size;
        int size2;
        Integer value = UV().l.getValue();
        if (value != null && value.intValue() == 1) {
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            List<? extends IMContact> list2 = this.z;
            if (list2 != null) {
                size2 = list2.size();
            } else {
                size2 = 0;
            }
            IMContact iMContact = null;
            if (size > size2) {
                if (list != null) {
                    iMContact = (IMContact) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                }
                if ((iMContact instanceof IMUser) && iMContact != null) {
                    if (((ArrayList) UV().C).contains(iMContact)) {
                        ((ArrayList) UV().C).remove(iMContact);
                    }
                    ((ArrayList) UV().C).add(0, iMContact);
                }
            }
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                searchHeadListViewWV.LIZ();
            }
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                searchHeadListViewWV2.LIZJ();
            }
        }
        this.z = list;
        super.onMemberSelected(list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) throws Resources.NotFoundException {
        Resources resources;
        String string;
        Resources resources2;
        SearchHeadListView searchHeadListViewWV = WV();
        if (searchHeadListViewWV != null) {
            searchHeadListViewWV.setVisibility(8);
        }
        if (list != null && !list.isEmpty()) {
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                searchHeadListViewWV2.setVisibility(0);
            }
            View view = this.C;
            if (view != null) {
                view.setVisibility(0);
            }
            LinearLayout linearLayout = this.D;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            getMAdapter().LLLLZLL(list);
            return;
        }
        DmtTextView dmtTextView = this.E;
        String string2 = null;
        if (dmtTextView != null) {
            Context context = getContext();
            if (context != null && (resources2 = context.getResources()) != null) {
                string = resources2.getString(R.string.__res_0x7f113adc);
            } else {
                string = null;
            }
            dmtTextView.setText(string);
        }
        DmtTextView dmtTextView2 = this.F;
        if (dmtTextView2 != null) {
            Context context2 = getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                string2 = resources.getString(R.string.__res_0x7f113ada);
            }
            dmtTextView2.setText(string2);
        }
        LinearLayout linearLayout2 = this.D;
        if (linearLayout2 != null) {
            IMExtKt.setBottomMargin(linearLayout2, UnitUtils.dp2px(170.0d));
        }
        LinearLayout linearLayout3 = this.D;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        SearchHeadListView searchHeadListViewWV3 = WV();
        if (searchHeadListViewWV3 != null) {
            searchHeadListViewWV3.setVisibility(8);
        }
        View view2 = this.C;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object parent;
        View view2;
        ActiveStatusFriendViewModel activeStatusFriendViewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.__res_0x7f1208a2);
        this.s = bottomSheetDialog;
        ViewGroup viewGroup = this.f10807t;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
        bottomSheetDialog.setContentView(viewGroup);
        BottomSheetDialog bottomSheetDialog2 = this.s;
        if (bottomSheetDialog2 != null && (window = bottomSheetDialog2.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f1208ea);
        }
        int iDp2px = UnitUtils.dp2px(547.0d);
        ViewGroup viewGroup2 = this.f10807t;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pl3)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
            layoutParams.height = iDp2px;
        }
        ViewGroup viewGroup3 = this.f10807t;
        if (viewGroup3 != null) {
            parent = viewGroup3.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        BottomSheetBehavior.from(view2).setPeekHeight(iDp2px);
        BottomSheetDialog bottomSheetDialog3 = this.s;
        if (bottomSheetDialog3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog3);
        }
        BottomSheetDialog bottomSheetDialog4 = this.s;
        if (bottomSheetDialog4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog4, new ADListenerS700S0100000_8(this, 6));
        }
        ViewGroup viewGroup4 = this.f10807t;
        if (viewGroup4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.kkm)) != null) {
            ViewCompat.setNestedScrollingEnabled(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
        }
        super.onViewCreated(view, bundle);
        ActiveStatusFriendViewModel activeStatusFriendViewModelUV = UV();
        if ((activeStatusFriendViewModelUV instanceof ActiveStatusFriendViewModel) && (activeStatusFriendViewModel = activeStatusFriendViewModelUV) != null) {
            activeStatusFriendViewModel.xl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewOnCreateView;
        } else {
            viewGroup2 = null;
        }
        this.f10807t = viewGroup2;
        if (getContext() == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new FrameLayout(context);
    }
}
