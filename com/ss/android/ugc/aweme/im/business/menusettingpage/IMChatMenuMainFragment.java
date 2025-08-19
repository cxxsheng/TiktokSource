package com.ss.android.ugc.aweme.im.business.menusettingpage;

import X.AbstractC1866010yY8;
import X.C05YU;
import X.C1498205mz;
import X.C1726380uuv;
import X.C1726410uuy;
import X.C1726430uv0;
import X.C1726490uv6;
import X.C1846880y3H;
import X.InterfaceC1726440uv1;
import X.InterfaceC1834940xk1;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS556S0100000_34;
import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel;
import com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.AddType;
import com.ss.android.ugc.aweme.im.sdk.view.ImBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS47S0001000_34;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMChatMenuMainFragment extends AbstractC1866010yY8 implements InterfaceC1834940xk1 {
    public ViewGroup f;
    public DmtTextView g;
    public ViewGroup h;
    public DmtStatusView j;
    public ImTextTitleBar k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public int f10545m;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 279));
    public final C1726490uv6 n = new InterfaceC1726440uv1() { // from class: X.0uv6
        @Override // X.InterfaceC1726440uv1
        public final void LIZ(final int i, final int i2, String title) {
            int size;
            String str;
            MutableLiveData<C1726410uuy> mutableLiveDataZk1;
            C1726410uuy value;
            List<C1726380uuv> listLIZ;
            C1726380uuv c1726380uuv;
            List<C1726380uuv> listLJ;
            Intrinsics.checkNotNullParameter(title, "title");
            final IMChatMenuMainFragment iMChatMenuMainFragment = this.LIZ;
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.0uv5
                /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
                @Override // android.content.DialogInterface.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClick(android.content.DialogInterface r5, int r6) {
                    /*
                        r4 = this;
                        r1 = -1
                        if (r6 != r1) goto L59
                        int r0 = r1
                        r3 = 0
                        if (r0 != r1) goto L5f
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment r0 = r2
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel r0 = r0.IV()
                        if (r0 == 0) goto L29
                        androidx.lifecycle.MutableLiveData r0 = r0.Zk1()
                        if (r0 == 0) goto L29
                        java.lang.Object r0 = r0.getValue()
                        X.0uuy r0 = (X.C1726410uuy) r0
                        if (r0 == 0) goto L29
                        java.util.List r1 = r0.LIZ()
                        if (r1 == 0) goto L29
                        int r0 = r3
                        r1.remove(r0)
                    L29:
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment r0 = r2
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel r0 = r0.IV()
                        if (r0 == 0) goto L34
                        r0.Yk1()
                    L34:
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment r0 = r2
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel r1 = r0.IV()
                        if (r1 == 0) goto L59
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment r0 = r2
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel r0 = r0.IV()
                        if (r0 == 0) goto L56
                        androidx.lifecycle.MutableLiveData r0 = r0.Zk1()
                        if (r0 == 0) goto L56
                        java.lang.Object r0 = r0.getValue()
                        X.0uuy r0 = (X.C1726410uuy) r0
                        if (r0 == 0) goto L56
                        java.util.List r3 = r0.LIZ()
                    L56:
                        r1.dl1(r3)
                    L59:
                        if (r5 == 0) goto L5e
                        r5.dismiss()
                    L5e:
                        return
                    L5f:
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment r0 = r2
                        com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel r0 = r0.IV()
                        if (r0 == 0) goto L29
                        androidx.lifecycle.MutableLiveData r0 = r0.Zk1()
                        if (r0 == 0) goto L29
                        java.lang.Object r0 = r0.getValue()
                        X.0uuy r0 = (X.C1726410uuy) r0
                        if (r0 == 0) goto L29
                        java.util.List r1 = r0.LIZ()
                        if (r1 == 0) goto L29
                        int r0 = r3
                        java.lang.Object r2 = r1.get(r0)
                        X.0uuv r2 = (X.C1726380uuv) r2
                        if (r2 == 0) goto L29
                        java.util.List r0 = r2.LJ()
                        if (r0 == 0) goto L95
                        int r1 = r0.size()
                        r0 = 1
                        if (r1 != r0) goto L93
                        return
                    L93:
                        if (r2 == 0) goto L29
                    L95:
                        java.util.List r1 = r2.LJ()
                        if (r1 == 0) goto L29
                        int r0 = r1
                        r1.remove(r0)
                        goto L29
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1726480uv5.onClick(android.content.DialogInterface, int):void");
                }
            };
            IMChatMenuViewModel iMChatMenuViewModelIV = iMChatMenuMainFragment.IV();
            if (iMChatMenuViewModelIV != null && (mutableLiveDataZk1 = iMChatMenuViewModelIV.Zk1()) != null && (value = mutableLiveDataZk1.getValue()) != null && (listLIZ = value.LIZ()) != null && (c1726380uuv = listLIZ.get(i)) != null && (listLJ = c1726380uuv.LJ()) != null) {
                size = listLJ.size();
            } else {
                size = 0;
            }
            if (size == 1) {
                if (i2 != -1) {
                    return;
                }
            } else {
                if (i2 != -1) {
                    str = "子菜单";
                }
                Context context = this.LIZ.getContext();
                Intrinsics.checkNotNull(context);
                ImBottomSheetDeleteDialog imBottomSheetDeleteDialog = new ImBottomSheetDeleteDialog(context);
                imBottomSheetDeleteDialog.setConfirmText("确认删除");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("确认删除「");
                sb.append(title);
                sb.append((char) 12301);
                sb.append(str);
                sb.append((char) 65311);
                imBottomSheetDeleteDialog.setTitleText(StringBuilderCache.release(sb));
                imBottomSheetDeleteDialog.setClickListener(onClickListener);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog);
            }
            str = "菜单";
            Context context2 = this.LIZ.getContext();
            Intrinsics.checkNotNull(context2);
            ImBottomSheetDeleteDialog imBottomSheetDeleteDialog2 = new ImBottomSheetDeleteDialog(context2);
            imBottomSheetDeleteDialog2.setConfirmText("确认删除");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("确认删除「");
            sb2.append(title);
            sb2.append((char) 12301);
            sb2.append(str);
            sb2.append((char) 65311);
            imBottomSheetDeleteDialog2.setTitleText(StringBuilderCache.release(sb2));
            imBottomSheetDeleteDialog2.setClickListener(onClickListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog2);
        }
    };

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "IMChatMenuMainFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/menusettingpage/IMChatMenuMainFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMChatMenuMainFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1498205mz.LIZ = false;
    }

    public final IMChatMenuViewModel IV() {
        return (IMChatMenuViewModel) this.e.getValue();
    }

    public final void JV() {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.Theme_AppCompat_Light_Dialog_Alert);
        builder.setMessage("是否保存当前私信菜单方案？");
        builder.setCancelable(true);
        builder.setPositiveButton(R.string.__res_0x7f1148b8, new ACListenerS556S0100000_34(this, 0));
        builder.setNegativeButton(R.string.__res_0x7f11404b, new ACListenerS556S0100000_34(this, 1));
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
    }

    @Override // X.InterfaceC1834940xk1
    public final boolean jN() {
        MutableLiveData<Boolean> mutableLiveDataBl1;
        IMChatMenuViewModel iMChatMenuViewModelIV;
        MutableLiveData<Boolean> mutableLiveDataBl12;
        IMChatMenuViewModel iMChatMenuViewModelIV2 = IV();
        if (iMChatMenuViewModelIV2 == null || (mutableLiveDataBl1 = iMChatMenuViewModelIV2.bl1()) == null || mutableLiveDataBl1.getValue() == null || ((iMChatMenuViewModelIV = IV()) != null && (mutableLiveDataBl12 = iMChatMenuViewModelIV.bl1()) != null && Intrinsics.areEqual(mutableLiveDataBl12.getValue(), Boolean.FALSE) && !C1498205mz.LIZ)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return true;
            }
            return true;
        }
        JV();
        return true;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        LiveData liveData;
        LiveData liveData2;
        LiveData liveData3;
        MutableLiveData<Boolean> mutableLiveDataBl1;
        MutableLiveData<C1726410uuy> mutableLiveDataZk1;
        super.onCreate(bundle);
        IMChatMenuViewModel iMChatMenuViewModelIV = IV();
        if (iMChatMenuViewModelIV != null) {
            iMChatMenuViewModelIV.al1();
        }
        IMChatMenuViewModel iMChatMenuViewModelIV2 = IV();
        if (iMChatMenuViewModelIV2 != null && (mutableLiveDataZk1 = iMChatMenuViewModelIV2.Zk1()) != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            mutableLiveDataZk1.observe(activity, new C05YU(new ALambdaS918S0100000_34(this, 693)));
        }
        IMChatMenuViewModel iMChatMenuViewModelIV3 = IV();
        if (iMChatMenuViewModelIV3 != null && (mutableLiveDataBl1 = iMChatMenuViewModelIV3.bl1()) != null) {
            mutableLiveDataBl1.observe(this, new C05YU(new ALambdaS918S0100000_34(this, 694)));
        }
        IMChatMenuViewModel iMChatMenuViewModelIV4 = IV();
        if (iMChatMenuViewModelIV4 != null && (liveData3 = (LiveData) iMChatMenuViewModelIV4.g.getValue()) != null) {
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            liveData3.observe(activity2, new C05YU(new ALambdaS918S0100000_34(this, 695)));
        }
        IMChatMenuViewModel iMChatMenuViewModelIV5 = IV();
        if (iMChatMenuViewModelIV5 != null && (liveData2 = (LiveData) iMChatMenuViewModelIV5.f.getValue()) != null) {
            liveData2.observe(this, new C05YU(new ALambdaS886S0100000_2(this, 242)));
        }
        IMChatMenuViewModel iMChatMenuViewModelIV6 = IV();
        if (iMChatMenuViewModelIV6 != null && (liveData = (LiveData) iMChatMenuViewModelIV6.k.getValue()) != null) {
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            liveData.observe(activity3, new C05YU(new ALambdaS918S0100000_34(this, 696)));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("parent_id");
        } else {
            i = 0;
        }
        this.f10545m = i;
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS71S0100000_34(this, 31));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RecyclerView recyclerView;
        DmtTextView rightTexView;
        MutableLiveData<Boolean> mutableLiveDataBl1;
        IMChatMenuViewModel iMChatMenuViewModelIV;
        DmtTextView rightTexView2;
        MutableLiveData<Boolean> mutableLiveDataBl12;
        DmtTextView rightTexView3;
        MutableLiveData<C1726410uuy> mutableLiveDataZk1;
        C1726410uuy value;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ)), R.layout.__res_0x7f0d1836, viewGroup, false);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uix);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2zk_res_0x7f0abc13);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_layout);
        this.j = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        this.k = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title_bar);
        DmtTextView dmtTextView = this.g;
        if (dmtTextView != null) {
            dmtTextView.setFontType("medium");
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        List<C1726380uuv> listLIZ = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lwo);
        } else {
            recyclerView = null;
        }
        this.l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(new C1726430uv0(this.n, IV()));
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.menusettingpage.PrivateMenuApapter");
            final C1726430uv0 c1726430uv0 = (C1726430uv0) adapter;
            ItemTouchHelper.Callback callback = new ItemTouchHelper.Callback(c1726430uv0, this) { // from class: X.0uv3
                public final C1726430uv0 LIZJ;
                public final IMChatMenuMainFragment LIZLLL;
                public boolean LJ;

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final boolean isItemViewSwipeEnabled() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                }

                {
                    Intrinsics.checkNotNullParameter(c1726430uv0, "adapter");
                    Intrinsics.checkNotNullParameter(this, "fragment");
                    this.LIZJ = c1726430uv0;
                    this.LIZLLL = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x0128  */
                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void clearView(androidx.recyclerview.widget.RecyclerView r6, androidx.recyclerview.widget.RecyclerView.ViewHolder r7) {
                    /*
                        Method dump skipped, instructions count: 299
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1726460uv3.clearView(androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final int getMovementFlags(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                    MenuBaseViewHolder menuBaseViewHolder;
                    C1726380uuv c1726380uuv;
                    List<C1726380uuv> list;
                    List<C1726380uuv> list2;
                    List<C1726380uuv> listLJ;
                    C1726380uuv c1726380uuv2;
                    int i;
                    List<C1726380uuv> arrayList;
                    Iterator<C1726380uuv> it;
                    MutableLiveData<C1726410uuy> mutableLiveDataZk12;
                    C1726410uuy value2;
                    List<C1726380uuv> listLIZ2;
                    C1726380uuv c1726380uuv3;
                    List<C1726380uuv> listLJ2;
                    MutableLiveData<C1726410uuy> mutableLiveDataZk13;
                    C1726410uuy value3;
                    List<C1726380uuv> listLIZ3;
                    C1726380uuv c1726380uuv4;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    if ((viewHolder instanceof C1726400uux) || ((c1726380uuv = (menuBaseViewHolder = (MenuBaseViewHolder) viewHolder).b) != null && (c1726380uuv.LJIIL == 1 || c1726380uuv.LJIILIIL == 1))) {
                        return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
                    }
                    if (!this.LJ) {
                        List<C1726380uuv> arrayList2 = null;
                        if (c1726380uuv != null) {
                            listLJ = c1726380uuv.LJ();
                        } else {
                            listLJ = null;
                        }
                        if (C1748690vUu.LIZIZ(listLJ) && ((c1726380uuv2 = menuBaseViewHolder.b) == null || c1726380uuv2.LJIILIIL != 1)) {
                            C1726430uv0 c1726430uv02 = this.LIZJ;
                            if (c1726380uuv2 != null) {
                                i = c1726380uuv2.LJIIIZ;
                            } else {
                                i = -1;
                            }
                            IMChatMenuViewModel iMChatMenuViewModel = c1726430uv02.b;
                            if (iMChatMenuViewModel == null || (mutableLiveDataZk13 = iMChatMenuViewModel.Zk1()) == null || (value3 = mutableLiveDataZk13.getValue()) == null || (listLIZ3 = value3.LIZ()) == null || (c1726380uuv4 = listLIZ3.get(i)) == null || (arrayList = c1726380uuv4.LJ()) == null) {
                                arrayList = new ArrayList<>();
                            }
                            ((ArrayList) c1726430uv02.d).clear();
                            ((ArrayList) c1726430uv02.d).addAll(arrayList);
                            IMChatMenuViewModel iMChatMenuViewModel2 = c1726430uv02.b;
                            if (iMChatMenuViewModel2 != null && (mutableLiveDataZk12 = iMChatMenuViewModel2.Zk1()) != null && (value2 = mutableLiveDataZk12.getValue()) != null && (listLIZ2 = value2.LIZ()) != null && (c1726380uuv3 = listLIZ2.get(i)) != null && (listLJ2 = c1726380uuv3.LJ()) != null) {
                                listLJ2.clear();
                            }
                            IMChatMenuViewModel iMChatMenuViewModel3 = c1726430uv02.b;
                            if (iMChatMenuViewModel3 != null) {
                                C1726410uuy value4 = iMChatMenuViewModel3.Zk1().getValue();
                                if (value4 != null) {
                                    arrayList2 = value4.LIZ();
                                }
                                arrayList2 = iMChatMenuViewModel3.gl1(arrayList2);
                            }
                            ALambdaS47S0001000_34 aLambdaS47S0001000_34 = new ALambdaS47S0001000_34(i, 8);
                            if (arrayList2 != null && (it = arrayList2.iterator()) != null) {
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (((Boolean) aLambdaS47S0001000_34.invoke(it.next())).booleanValue()) {
                                        it.remove();
                                        break;
                                    }
                                }
                            }
                            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C1034110cuM(c1726430uv02.c, arrayList2));
                            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                            ((ArrayList) c1726430uv02.c).clear();
                            List<C1726380uuv> list3 = c1726430uv02.c;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList<>();
                            }
                            ((ArrayList) list3).addAll(arrayList2);
                            diffResultCalculateDiff.dispatchUpdatesTo(c1726430uv02);
                        }
                    }
                    this.LJ = true;
                    IMChatMenuViewModel iMChatMenuViewModelIV2 = this.LIZLLL.IV();
                    if (iMChatMenuViewModelIV2 != null && (list2 = iMChatMenuViewModelIV2.b) != null) {
                        ((ArrayList) list2).clear();
                    }
                    IMChatMenuViewModel iMChatMenuViewModelIV3 = this.LIZLLL.IV();
                    if (iMChatMenuViewModelIV3 != null && (list = iMChatMenuViewModelIV3.b) != null) {
                        ((ArrayList) list).addAll(this.LIZJ.c);
                    }
                    return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final boolean onMove(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                    C1726380uuv c1726380uuv;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    Intrinsics.checkNotNullParameter(target, "target");
                    int adapterPosition = viewHolder.getAdapterPosition();
                    int adapterPosition2 = target.getAdapterPosition();
                    if ((viewHolder instanceof MenuBaseViewHolder) && (target instanceof MenuBaseViewHolder)) {
                        MenuBaseViewHolder menuBaseViewHolder = (MenuBaseViewHolder) viewHolder;
                        C1726380uuv c1726380uuv2 = menuBaseViewHolder.b;
                        if (c1726380uuv2 != null) {
                            Integer num = c1726380uuv2.LJIIIIZZ;
                            int type = AddType.SHOW_MENU.getType();
                            if (num != null && num.intValue() == type && (target instanceof C1726420uuz)) {
                                IMChatMenuViewModel iMChatMenuViewModelIV2 = this.LIZLLL.IV();
                                if (iMChatMenuViewModelIV2 != null) {
                                    iMChatMenuViewModelIV2.fl1(adapterPosition, adapterPosition2, this.LIZJ.c);
                                }
                                this.LIZJ.notifyItemMoved(adapterPosition, adapterPosition2);
                                if (adapterPosition2 < 0) {
                                    return false;
                                }
                                return true;
                            }
                        }
                        C1726380uuv c1726380uuv3 = menuBaseViewHolder.b;
                        if (c1726380uuv3 != null) {
                            Integer num2 = c1726380uuv3.LJIIIIZZ;
                            int type2 = AddType.SHOW_SUB_MENU.getType();
                            if (num2 == null || num2.intValue() != type2 || (c1726380uuv = ((MenuBaseViewHolder) target).b) == null || (c1726380uuv.LJIIIZ <= 0 && (c1726380uuv == null || c1726380uuv.LJIIIZ != 0 || c1726380uuv.LJIIJ == -1))) {
                                return false;
                            }
                            IMChatMenuViewModel iMChatMenuViewModelIV3 = this.LIZLLL.IV();
                            if (iMChatMenuViewModelIV3 != null) {
                                List<C1726380uuv> menuItemList = this.LIZJ.c;
                                Intrinsics.checkNotNullParameter(menuItemList, "menuItemList");
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(menuItemList);
                                Collections.swap(arrayList, adapterPosition, adapterPosition2);
                                if (IMChatMenuViewModel.cl1(arrayList, true) != null) {
                                    ((ArrayList) iMChatMenuViewModelIV3.b).clear();
                                    ((ArrayList) iMChatMenuViewModelIV3.b).addAll(menuItemList);
                                    iMChatMenuViewModelIV3.c = true;
                                } else {
                                    iMChatMenuViewModelIV3.c = false;
                                }
                            }
                            IMChatMenuViewModel iMChatMenuViewModelIV4 = this.LIZLLL.IV();
                            if (iMChatMenuViewModelIV4 != null) {
                                iMChatMenuViewModelIV4.fl1(adapterPosition, adapterPosition2, this.LIZJ.c);
                            }
                            this.LIZJ.notifyItemMoved(adapterPosition, adapterPosition2);
                            if (adapterPosition2 >= 0) {
                                return true;
                            }
                        }
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder selected, List<RecyclerView.ViewHolder> dropTargets, int i, int i2) {
                    int i3;
                    Intrinsics.checkNotNullParameter(selected, "selected");
                    Intrinsics.checkNotNullParameter(dropTargets, "dropTargets");
                    if (selected instanceof MenuBaseViewHolder) {
                        C1726380uuv c1726380uuv = ((MenuBaseViewHolder) selected).b;
                        if (c1726380uuv != null) {
                            Integer num = c1726380uuv.LJIIIIZZ;
                            int type = AddType.SHOW_MENU.getType();
                            if (num != null && num.intValue() == type) {
                                int top = i2 - selected.itemView.getTop();
                                int size = dropTargets.size();
                                RecyclerView.ViewHolder viewHolder = null;
                                int i4 = Integer.MIN_VALUE;
                                for (int i5 = 0; i5 < size; i5++) {
                                    RecyclerView.ViewHolder viewHolder2 = dropTargets.get(i5);
                                    if (top < 0) {
                                        int top2 = ((viewHolder2.itemView.getTop() + viewHolder2.itemView.getBottom()) / 2) - ((selected.itemView.getHeight() / 2) + i2);
                                        if (top2 <= 0 && Math.abs(top2) < (selected.itemView.getHeight() + viewHolder2.itemView.getHeight()) / 2 && (i3 = -Math.abs(top2)) > i4) {
                                            viewHolder = viewHolder2;
                                            i4 = i3;
                                        }
                                    } else if (top > 0 && (viewHolder2 instanceof C1726420uuz)) {
                                        viewHolder = viewHolder2;
                                    }
                                }
                                return viewHolder;
                            }
                        }
                    }
                    return super.chooseDropTarget(selected, dropTargets, i, i2);
                }
            };
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            new ItemTouchHelper(callback).attachToRecyclerView(this.l);
        }
        RecyclerView recyclerView2 = this.l;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0uv4
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Integer num;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    RecyclerView.ViewHolder childViewHolder = parent.getChildViewHolder(view);
                    Intrinsics.checkNotNull(childViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder.MenuBaseViewHolder");
                    C1726380uuv c1726380uuv = ((MenuBaseViewHolder) childViewHolder).b;
                    if (c1726380uuv != null) {
                        num = c1726380uuv.LJIIIIZZ;
                    } else {
                        num = null;
                    }
                    int type = AddType.SHOW_MENU.getType();
                    if (num != null && num.intValue() == type) {
                        outRect.set(0, (int) UIUtils.dip2Px(this.a.getContext(), 12.0f), 0, (int) UIUtils.dip2Px(this.a.getContext(), 0.5f));
                        return;
                    }
                    int type2 = AddType.MENU.getType();
                    if (num == null || num.intValue() != type2) {
                        return;
                    }
                    outRect.set(0, (int) UIUtils.dip2Px(this.a.getContext(), 12.0f), 0, (int) UIUtils.dip2Px(this.a.getContext(), 0.5f));
                }
            });
        }
        IMChatMenuViewModel iMChatMenuViewModelIV2 = IV();
        if (iMChatMenuViewModelIV2 != null) {
            IMChatMenuViewModel iMChatMenuViewModelIV3 = IV();
            if (iMChatMenuViewModelIV3 != null && (mutableLiveDataZk1 = iMChatMenuViewModelIV3.Zk1()) != null && (value = mutableLiveDataZk1.getValue()) != null) {
                listLIZ = value.LIZ();
            }
            iMChatMenuViewModelIV2.dl1(listLIZ);
        }
        DmtStatusView dmtStatusView = this.j;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f114986);
            builder.desc(R.string.__res_0x7f1141dc);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b496, new ACListenerS40S0100000_2(this, 2514));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        ImTextTitleBar imTextTitleBar = this.k;
        if (imTextTitleBar != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0uvB
                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                    IMChatMenuViewModel iMChatMenuViewModelIV4;
                    MutableLiveData<Boolean> mutableLiveDataBl13;
                    MutableLiveData<Boolean> mutableLiveDataBl14;
                    IMChatMenuViewModel iMChatMenuViewModelIV5 = this.LIZ.IV();
                    if ((iMChatMenuViewModelIV5 == null || (mutableLiveDataBl14 = iMChatMenuViewModelIV5.bl1()) == null || !Intrinsics.areEqual(mutableLiveDataBl14.getValue(), Boolean.FALSE)) && (iMChatMenuViewModelIV4 = this.LIZ.IV()) != null && (mutableLiveDataBl13 = iMChatMenuViewModelIV4.bl1()) != null && mutableLiveDataBl13.getValue() != null) {
                        IMChatMenuViewModel iMChatMenuViewModelIV6 = this.LIZ.IV();
                        if (iMChatMenuViewModelIV6 != null) {
                            iMChatMenuViewModelIV6.el1();
                        }
                        FragmentActivity activity = this.LIZ.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    MutableLiveData<Boolean> mutableLiveDataBl13;
                    IMChatMenuViewModel iMChatMenuViewModelIV4;
                    MutableLiveData<Boolean> mutableLiveDataBl14;
                    IMChatMenuViewModel iMChatMenuViewModelIV5 = this.LIZ.IV();
                    if (iMChatMenuViewModelIV5 == null || (mutableLiveDataBl13 = iMChatMenuViewModelIV5.bl1()) == null || mutableLiveDataBl13.getValue() == null || ((iMChatMenuViewModelIV4 = this.LIZ.IV()) != null && (mutableLiveDataBl14 = iMChatMenuViewModelIV4.bl1()) != null && Intrinsics.areEqual(mutableLiveDataBl14.getValue(), Boolean.FALSE) && !C1498205mz.LIZ)) {
                        FragmentActivity activity = this.LIZ.getActivity();
                        if (activity != null) {
                            activity.finish();
                            return;
                        }
                        return;
                    }
                    this.LIZ.JV();
                }
            });
        }
        ImTextTitleBar imTextTitleBar2 = this.k;
        if (imTextTitleBar2 != null) {
            imTextTitleBar2.setTitle(R.string.__res_0x7f11466e);
        }
        ImTextTitleBar imTextTitleBar3 = this.k;
        if (imTextTitleBar3 != null && (rightTexView3 = imTextTitleBar3.getRightTexView()) != null) {
            rightTexView3.setText(R.string.__res_0x7f1130a6);
        }
        IMExtKt.LJIILL(this.k, StatusBarUtil.getStatusBarHeight());
        IMChatMenuViewModel iMChatMenuViewModelIV4 = IV();
        if (iMChatMenuViewModelIV4 == null || (mutableLiveDataBl1 = iMChatMenuViewModelIV4.bl1()) == null || mutableLiveDataBl1.getValue() == null || ((iMChatMenuViewModelIV = IV()) != null && (mutableLiveDataBl12 = iMChatMenuViewModelIV.bl1()) != null && Intrinsics.areEqual(mutableLiveDataBl12.getValue(), Boolean.FALSE))) {
            ImTextTitleBar imTextTitleBar4 = this.k;
            if (imTextTitleBar4 != null && (rightTexView = imTextTitleBar4.getRightTexView()) != null) {
                rightTexView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7FFE2C55"));
            }
        } else {
            ImTextTitleBar imTextTitleBar5 = this.k;
            if (imTextTitleBar5 != null && (rightTexView2 = imTextTitleBar5.getRightTexView()) != null) {
                rightTexView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"));
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
