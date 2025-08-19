package com.ss.android.ugc.aweme.im.sdk.group;

import O.O;
import X.AbstractC397190Fb0;
import X.C0FS4;
import X.C1030090cns;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C1865790yXm;
import X.C1DEC;
import X.C397700Fbp;
import X.C397740Fbt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.ab.XrFixCoPlayInviteShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.CallingInviteFriendAdapterV2;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupCallParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS41S1300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class CallingInviteFiendLandScapeFragmentV2 extends BaseSlideSelectFragment<CallingInviteFriendViewModelV2> {
    public Integer A;
    public boolean B;
    public SearchHeadListView C;
    public boolean D;
    public String w;
    public String x;
    public String z;
    public int y = 1;
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 257));
    public final Lazy F = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 256));
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 262));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 261));
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10692J = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 260));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "calling_invite_friend";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean VV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/CallingInviteFiendLandScapeFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CallingInviteFiendLandScapeFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment
    public final void jW() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment
    public final int lW() {
        return R.color.TextPrimary;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadTopBarDialogAdapter;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        super.initParams();
        return R.layout.__res_0x7f0d1841;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    static {
        UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.f10692J.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(R.color.BGPrimary, null, false, 1022);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (this.g != null && !this.B) {
            this.B = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final SearchHeadListView WV() {
        SearchHeadListView searchHeadListView = this.C;
        if (searchHeadListView == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            SearchHeadListView searchHeadListView2 = new SearchHeadListView(context, null, 6);
            this.C = searchHeadListView2;
            return searchHeadListView2;
        }
        return searchHeadListView;
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final void executePadAdaptOperation() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.f;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0w2_res_0x7f0aaf16)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment
    public final String kW() {
        String string = ApplicationHolder.getApplication().getString(R.string.__res_0x7f11433b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(231);
        }
        RtcChatCallHelper.LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.I = true;
        if (UV().sl1()) {
            WV().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void finish() {
        C0FS4 c0fs4;
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && (c0fs4 = enterRelationParams.L1) != null) {
            c0fs4.LIZ();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(231);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    public final String pW() {
        Long longOrNull;
        IIMXRtcProxy xrtcProxy;
        if (this.y == 1) {
            return this.w;
        }
        String str = this.x;
        if (str == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
            return null;
        }
        long jLongValue = longOrNull.longValue();
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy == null || (xrtcProxy = proxy.getXrtcProxy()) == null) {
            return null;
        }
        return xrtcProxy.LJIIZILJ(jLongValue);
    }

    public final boolean rW() {
        IIMMainProxy proxy;
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy proxy2;
        IIMXRtcProxy xrtcProxy2;
        if (this.y == 3 || (proxy = C1754270vdu.LIZ().getProxy()) == null || (xrtcProxy = proxy.getXrtcProxy()) == null || !xrtcProxy.LJJIJ() || (proxy2 = C1754270vdu.LIZ().getProxy()) == null || (xrtcProxy2 = proxy2.getXrtcProxy()) == null || !xrtcProxy2.LJJIIJZLJL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCreateEmptyView = super.createEmptyView();
        if (this.D) {
            viewCreateEmptyView.setBackgroundResource(R.drawable.im_shape_primary_top_corner_12dp);
            IMViewExtKt.setTopMargin(getStatusView(), UnitUtils.dp2px(128.0d));
            Lazy lazy = XrFixCoPlayInviteShareExp.LIZ;
            View view = this.g;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xim)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View view2 = this.g;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xhe)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View view3 = this.f;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.byu)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View view4 = this.g;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.w42)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        return viewCreateEmptyView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams == null) {
            finish();
            return;
        }
        Bundle bundle = enterRelationParams.H0;
        this.w = bundle.getString("calling_id");
        this.z = bundle.getString("click_from");
        this.A = Integer.valueOf(bundle.getInt("voip_type"));
        this.x = enterRelationParams.A;
        this.y = bundle.getInt("voip_invite_panel_type");
        this.D = bundle.getBoolean("showInviteOutside");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallingInviteFiendBottomSheetFragment # initParams, mCurrentType=");
        sb.append(this.p);
        sb.append(",arguments=");
        sb.append(getArguments());
        sb.append(",mCallingId=");
        sb.append(this.w);
        CrashlyticsWrapper.log("CallingInviteFiendBottomSheetFragment", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        super.showEmptyView();
        if (UV().sl1() && this.D) {
            IMViewExtKt.setTopMargin(getStatusView(), UnitUtils.dp2px(184.0d));
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(statusView, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (C1865790yXm.LJIILJJIL()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#242630"));
                }
            } else {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060114));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment
    public final void updateConfirmButton() {
        int iQl1 = UV().ql1();
        if (iQl1 == 0) {
            DmtTextView dmtTextViewHW = hW();
            if (dmtTextViewHW != null) {
                dmtTextViewHW.setText(ApplicationHolder.getApplication().getString(R.string.__res_0x7f11433b));
            }
            Context context = getContext();
            if (context != null) {
                DmtTextView dmtTextViewHW2 = hW();
                if (dmtTextViewHW2 != null) {
                    dmtTextViewHW2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080b86));
                }
                DmtTextView dmtTextViewHW3 = hW();
                if (dmtTextViewHW3 != null) {
                    dmtTextViewHW3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                }
                new StringBuilder();
                C1435805cv.LIZIZ(hW(), O.C(ApplicationHolder.getApplication().getString(R.string.__res_0x7f11433b), ApplicationHolder.getApplication().getString(R.string.__res_0x7f113a90), ApplicationHolder.getApplication().getString(R.string.__res_0x7f113ab1)));
                return;
            }
            return;
        }
        DmtTextView dmtTextViewHW4 = hW();
        if (dmtTextViewHW4 != null) {
            dmtTextViewHW4.setText(ApplicationHolder.getApplication().getString(R.string.__res_0x7f114360, String.valueOf(iQl1)));
        }
        Context context2 = getContext();
        if (context2 == null) {
            return;
        }
        DmtTextView dmtTextViewHW5 = hW();
        if (dmtTextViewHW5 != null) {
            dmtTextViewHW5.setBackground(ContextCompat.getDrawable(context2, R.drawable.im_shape_primary_corner_8dp));
        }
        DmtTextView dmtTextViewHW6 = hW();
        if (dmtTextViewHW6 != null) {
            dmtTextViewHW6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.ConstTextInverse));
        }
        new StringBuilder();
        C1435805cv.LIZIZ(hW(), O.C(ApplicationHolder.getApplication().getString(R.string.__res_0x7f114360, String.valueOf(iQl1)), ApplicationHolder.getApplication().getString(R.string.__res_0x7f113a90)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        boolean z;
        updateConfirmButton();
        String strPW = pW();
        if (strPW != null && strPW.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && rW()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((CallingInviteFriendViewModelV2) UV()).A);
            arrayList.addAll(UV().pl1());
            Iterator it = arrayList.iterator();
            boolean z2 = true;
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                if ((iMContact instanceof IMConversation) && ((IMConversation) iMContact).isGroupChat()) {
                    z2 = false;
                }
            }
            if (arrayList.size() >= 2 && z2) {
                View view = (View) this.E.getValue();
                if (view != null && view.getVisibility() == 8) {
                    String strPW2 = pW();
                    if (strPW2 == null) {
                        strPW2 = "";
                    }
                    C1854550yFe.LJJJLIIL(arrayList.size() + 1, strPW2, "show");
                }
                View view2 = (View) this.E.getValue();
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            View view3 = (View) this.E.getValue();
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        View view4 = (View) this.E.getValue();
        if (view4 != null) {
            view4.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d18e1, null);
        if (viewInflate != null) {
            this.C = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w98);
            View view = this.f;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl3);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.l7__res_0x7f0a5237);
            SearchHeadListView searchHeadListView = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w98);
            if (searchHeadListView != null) {
                searchHeadListView.setSoftInputMode(48);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                int i2 = CallingInviteFiendBottomSheetFragmentV2.K;
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(i2);
                marginLayoutParams.setMarginEnd(i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, layoutParams);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c1r).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fev).setVisibility(8);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w8m)).setHint(R.string.__res_0x7f113aed);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w42);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
            }
            if (this.D) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xhe);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xim);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setBackgroundResource(R.drawable.im_shape_primary_top_corner_12dp);
                }
                if (C1865790yXm.LJIILJJIL()) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#242630"));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#242630"));
                    }
                } else {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f060114));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f060114));
                    }
                }
                IMViewExtKt.setBottomMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 0);
                IMViewExtKt.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 0);
                IMViewExtKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, 0);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setPadding(UnitUtils.dp2px(16.0d), 0, UnitUtils.dp2px(16.0d), 0);
                View view2 = this.f;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.byu)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
                if (!C1865790yXm.LJIILJJIL() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f060114));
                }
                View view3 = this.f;
                if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ewo)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                if (this.D) {
                    i = 0;
                } else {
                    i = 8;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(i);
            }
            if (this.D) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_shape_bg_primary_grey_top_corner_20dp);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(UnitUtils.dp2px(12.0d), 0, UnitUtils.dp2px(12.0d), UnitUtils.dp2px(16.0d));
                }
                getMAdapter().z = 0;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS73S0100000_36(this, 40));
                }
            } else {
                viewInflate.setBackground(C1030090cns.LIZ(getContext()));
            }
            addHeaderView(viewInflate);
        }
        super.initViews();
        if (rW()) {
            View view4 = (View) this.G.getValue();
            if (view4 != null) {
                view4.setVisibility(8);
            }
            View view5 = (View) this.H.getValue();
            if (view5 != null) {
                view5.setVisibility(0);
            }
        } else {
            View view6 = (View) this.G.getValue();
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = (View) this.H.getValue();
            if (view7 != null) {
                view7.setVisibility(8);
            }
        }
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Fc0
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.WV(), R.id.w8m);
                if (editText == null) {
                    return;
                }
                final boolean zIsFocused = editText.isFocused();
                TimonTransmit.android_view_View_postDelayed(this.LIZ.WV(), new Runnable() { // from class: X.0Fc3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (zIsFocused) {
                            editText.requestFocus();
                        }
                    }
                }, 100L);
            }
        });
        View view8 = (View) this.F.getValue();
        if (view8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS40S0100000_2(this, 2729));
        }
        View view9 = (View) this.E.getValue();
        if (view9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, new ACListenerS45S0100000_8(this, 51));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c1  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void nW() {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2.nW():void");
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RtcChatCallHelper.LJIIIIZZ(new ALambdaS839S0100000_8(this, 263));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
        } else {
            showEmptyView();
        }
        getMAdapter().LLLLZLL(list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        super.onMemberLoaded(list);
        Lazy lazy = XrFixCoPlayInviteShareExp.LIZ;
        if (list != null && !list.isEmpty()) {
            DmtTextView dmtTextViewHW = hW();
            if (dmtTextViewHW != null) {
                dmtTextViewHW.setVisibility(0);
            }
            if (this.I) {
                this.I = false;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IMContact) it.next()).getSecUid());
                }
                C397700Fbp.LIZ(arrayList, new ALambdaS839S0100000_8(this, 264));
                return;
            }
            return;
        }
        DmtTextView dmtTextViewHW2 = hW();
        if (dmtTextViewHW2 != null) {
            dmtTextViewHW2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        boolean z;
        boolean zAreEqual;
        boolean z2;
        int i;
        int i2;
        String string;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        Bundle bundle6;
        Bundle bundle7;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2LIZ = C397740Fbt.LIZ(this, lifecycleOwner);
        IMLog.i("CallingInviteFiendBottomSheetFragment", "CallingInviteFiendBottomFragment # createViewModel,");
        callingInviteFriendViewModelV2LIZ.f = this.p;
        EnterRelationParams enterRelationParams = this.k;
        boolean z3 = true;
        if (enterRelationParams != null && (bundle7 = enterRelationParams.H0) != null && bundle7.getBoolean("keepGroup")) {
            z = true;
        } else {
            z = false;
        }
        callingInviteFriendViewModelV2LIZ.w = z;
        EnterRelationParams enterRelationParams2 = this.k;
        if (enterRelationParams2 != null && (bundle6 = enterRelationParams2.H0) != null) {
            zAreEqual = Intrinsics.areEqual(bundle6.get("enableNotFriendInRoom"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        callingInviteFriendViewModelV2LIZ.x = zAreEqual;
        callingInviteFriendViewModelV2LIZ.u = this.w;
        callingInviteFriendViewModelV2LIZ.v = this.x;
        EnterRelationParams enterRelationParams3 = this.k;
        if (enterRelationParams3 != null && (bundle5 = enterRelationParams3.H0) != null && bundle5.getBoolean("auto_select_online_member")) {
            z2 = true;
        } else {
            z2 = false;
        }
        callingInviteFriendViewModelV2LIZ.L = z2;
        EnterRelationParams enterRelationParams4 = this.k;
        if (enterRelationParams4 != null && (bundle4 = enterRelationParams4.H0) != null) {
            i = bundle4.getInt("voip_invite_recent_max_count");
        } else {
            i = -1;
        }
        callingInviteFriendViewModelV2LIZ.f10737O = i;
        EnterRelationParams enterRelationParams5 = this.k;
        if (enterRelationParams5 != null && (bundle3 = enterRelationParams5.H0) != null) {
            i2 = bundle3.getInt("voip_invite_panel_type");
        } else {
            i2 = 1;
        }
        callingInviteFriendViewModelV2LIZ.P = i2;
        EnterRelationParams enterRelationParams6 = this.k;
        if (enterRelationParams6 != null && (bundle2 = enterRelationParams6.H0) != null) {
            string = bundle2.getString("sticky_user_sec_uid");
        } else {
            string = null;
        }
        callingInviteFriendViewModelV2LIZ.M = string;
        EnterRelationParams enterRelationParams7 = this.k;
        if (enterRelationParams7 == null || (bundle = enterRelationParams7.H0) == null || !bundle.getBoolean("auto_select_online_member") || rW()) {
            z3 = false;
        }
        callingInviteFriendViewModelV2LIZ.L = z3;
        callingInviteFriendViewModelV2LIZ.Q = rW();
        return callingInviteFriendViewModelV2LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fb0] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        Integer numValueOf;
        IMContact iMContact;
        int iIntValue;
        Integer numLJJII;
        if (list != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMemberSelected, selectList.size=");
            sb.append(list.size());
            sb.append(", voipRoomMemberList=");
            sb.append(((ArrayList) ((CallingInviteFriendViewModelV2) UV()).A).size());
            CrashlyticsWrapper.log("CallingInviteFiendBottomSheetFragment", StringBuilderCache.release(sb));
            IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy != null && (numLJJII = xrtcProxy.LJJII(this.w)) != null) {
                iIntValue = numLJJII.intValue();
            } else {
                iIntValue = 6;
            }
            if (list.size() + ((ArrayList) ((CallingInviteFriendViewModelV2) UV()).A).size() >= iIntValue - 1) {
                ((ArrayList) ((CallingInviteFriendViewModelV2) UV()).z).clear();
                Iterator it = ((ArrayList) ((CallingInviteFriendViewModelV2) UV()).I).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!list.contains(next)) {
                        ((ArrayList) ((CallingInviteFriendViewModelV2) UV()).z).add(next);
                    }
                }
            } else if (!list.isEmpty()) {
                ((ArrayList) ((CallingInviteFriendViewModelV2) UV()).z).clear();
                ((ArrayList) ((CallingInviteFriendViewModelV2) UV()).z).addAll(((CallingInviteFriendViewModelV2) UV()).A);
            }
        }
        Integer value = UV().l.getValue();
        if (value != null && value.intValue() == 1 && list != null && (iMContact = (IMContact) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
            ((CallingInviteFriendViewModelV2) UV()).xl1(iMContact);
            WV().LIZ();
            WV().LIZJ();
        }
        String tag = getTag();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("js_tst, onMemberSelected selectList=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(", mode=");
        sb2.append(UV().l.getValue());
        CrashlyticsWrapper.log(tag, StringBuilderCache.release(sb2));
        if (list != null) {
            for (IMContact iMContact2 : list) {
                String tag2 = getTag();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("js_tst, onMemberSelected selectL=");
                sb3.append(iMContact2.getDisplayName());
                CrashlyticsWrapper.log(tag2, StringBuilderCache.release(sb3));
            }
        }
        super.onMemberSelected(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        VM vmUV = UV();
        if ((vmUV instanceof CallingInviteFriendViewModelV2) && (callingInviteFriendViewModelV2 = (CallingInviteFriendViewModelV2) vmUV) != null) {
            callingInviteFriendViewModelV2.fy(true);
        }
        boolean z = getMAdapter() instanceof CallingInviteFriendAdapterV2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSlideSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            }
            if (window != null) {
                window.setStatusBarColor(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.cal11", "sewistabarcol", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        EventBusWrapper.register(this);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    public final void oW(Pair<Long, String> pair, long j, List<Pair<Long, String>> list, List<String> list2) {
        IIMXRtcProxy xrtcProxy;
        String strLJIIZILJ;
        String string;
        int iIntValue;
        boolean z;
        StartIMSingleCallParams.ApplyEffectParams applyEffectParams;
        Bundle bundle;
        String string2;
        Bundle bundle2;
        Bundle bundle3;
        String string3;
        Bundle bundle4;
        if (this.y == 3) {
            ((ArrayList) list).add(pair);
            EnterRelationParams enterRelationParams = this.k;
            String str = "";
            if (enterRelationParams == null || (bundle4 = enterRelationParams.H0) == null || (string = bundle4.getString("xr_mob_enter_from")) == null) {
                string = "";
            }
            EnterRelationParams enterRelationParams2 = this.k;
            if (enterRelationParams2 != null && (bundle3 = enterRelationParams2.H0) != null && (string3 = bundle3.getString("xr_mob_enter_method")) != null) {
                str = string3;
            }
            XrMobParams xrMobParams = new XrMobParams(string, str, null, null);
            String str2 = this.z;
            if (str2 == null) {
                str2 = "top";
            }
            Integer num = this.A;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            EnterRelationParams enterRelationParams3 = this.k;
            if (enterRelationParams3 != null && (bundle2 = enterRelationParams3.H0) != null && bundle2.getBoolean("is_game_call")) {
                z = true;
            } else {
                z = false;
            }
            EnterRelationParams enterRelationParams4 = this.k;
            if (enterRelationParams4 != null && (bundle = enterRelationParams4.H0) != null && (string2 = bundle.getString("selfApplyEffect")) != null) {
                applyEffectParams = new StartIMSingleCallParams.ApplyEffectParams(string2, null);
            } else {
                applyEffectParams = null;
            }
            RtcChatCallHelper.LJIIJ(new StartIMGroupCallParams(j, list, false, "chat", str2, iIntValue, null, null, z, null, null, applyEffectParams, xrMobParams), new ALambdaS839S0100000_8(this, 258));
            return;
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && (strLJIIZILJ = xrtcProxy.LJIIZILJ(j)) != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.x);
            if (conversationLJII != null && !conversationLJII.isMember()) {
                DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11488a).show();
                finish();
                return;
            } else {
                IIMXRtcProxy xrtcProxy2 = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                if (xrtcProxy2 == null) {
                    return;
                }
                xrtcProxy2.LJJIJIIJIL(null, Long.valueOf(j), new ALambdaS41S1300000_8((List) list, (List<Pair<Long, String>>) strLJIIZILJ, (String) list2, (List<String>) this, (CallingInviteFiendLandScapeFragmentV2) 2));
                return;
            }
        }
        DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f111222).show();
        finish();
    }
}
