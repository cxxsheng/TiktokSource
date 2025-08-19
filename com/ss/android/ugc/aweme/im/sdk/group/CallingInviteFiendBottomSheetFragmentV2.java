package com.ss.android.ugc.aweme.im.sdk.group;

import O.O;
import X.AbstractC397190Fb0;
import X.C0FS4;
import X.C0XDY;
import X.C1030090cns;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1754310vdy;
import X.C1854550yFe;
import X.C1865790yXm;
import X.C1DEC;
import X.C397700Fbp;
import X.C397740Fbt;
import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.ab.XrFixCoPlayInviteShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.CallingInviteFriendAdapterV2;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupCallParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS76S0210000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class CallingInviteFiendBottomSheetFragmentV2 extends BaseSelectModelViewFragment<CallingInviteFriendViewModelV2> {
    public static final int K = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f);
    public Integer A;
    public boolean B;
    public SearchHeadListView C;
    public boolean D;
    public boolean E;
    public String w;
    public String x;
    public String z;
    public int y = 1;
    public final Lazy F = LazyKt__LazyJVMKt.lazy((CallingInviteFiendBottomSheetFragmentV2$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CallingInviteFiendBottomSheetFragmentV2$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 251));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 250));
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10691J = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 249));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "calling_invite_friend";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/CallingInviteFiendBottomSheetFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CallingInviteFiendBottomSheetFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    public final int kW() {
        return R.color.TextPrimary;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        super.initParams();
        return R.layout.__res_0x7f0d1841;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    public final View getCloseView() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h5t);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.f10691J.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(R.color.__res_0x7f06011f, null, false, 1022);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    public final View lW() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fek);
        }
        return null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (this.g != null && !this.B) {
            this.B = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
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
        ViewGroup viewGroup = this.s;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0w2_res_0x7f0aaf16)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    public final String jW() {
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

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (UV().sl1()) {
            WV().LIZJ();
        }
        this.I = true;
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

    public final String sW() {
        Long longOrNull;
        if (this.y == 1) {
            return this.w;
        }
        String str = this.x;
        if (str == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
            return null;
        }
        long jLongValue = longOrNull.longValue();
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy == null) {
            return null;
        }
        return xrtcProxy.LJIIZILJ(jLongValue);
    }

    public final boolean tW() {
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
        sb.append(',');
        CrashlyticsWrapper.log("CallingInviteFiendBottomSheetFragment", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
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
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        boolean z;
        updateConfirmButton();
        String strSW = sW();
        if (strSW != null && strSW.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && tW()) {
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
                View viewLW = lW();
                if (viewLW != null && viewLW.getVisibility() == 8) {
                    String strSW2 = sW();
                    if (strSW2 == null) {
                        strSW2 = "";
                    }
                    C1854550yFe.LJJJLIIL(arrayList.size() + 1, strSW2, "show");
                }
                View viewLW2 = lW();
                if (viewLW2 != null) {
                    viewLW2.setVisibility(0);
                    return;
                }
                return;
            }
            View viewLW3 = lW();
            if (viewLW3 != null) {
                viewLW3.setVisibility(8);
                return;
            }
            return;
        }
        View viewLW4 = lW();
        if (viewLW4 != null) {
            viewLW4.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e9  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void oW() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2.oW():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    public final void pW() {
        String string;
        Map<String, String> mapLJJIII;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((CallingInviteFriendViewModelV2) UV()).A);
        arrayList.addAll(UV().pl1());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IMContact) it.next()).getUidS());
        }
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        if (mutableList != null && !mutableList.isEmpty()) {
            String strSW = sW();
            if (strSW == null) {
                strSW = "";
            }
            C1854550yFe.LJJJLIIL(mutableList.size() + 1, strSW, "click");
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "co_play"));
            mapHashMapOf.put("enter_from", "livesdk_co_play_invite_panel");
            IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy != null && (mapLJJIII = xrtcProxy.LJJIII(sW())) != null) {
                if (mapLJJIII.containsKey("co_play_enter_from") && mapLJJIII.get("co_play_enter_from") != null) {
                    String str = mapLJJIII.get("co_play_enter_from");
                    Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                    mapHashMapOf.put("co_play_enter_from", str);
                }
                if (mapLJJIII.containsKey("chat_type") && mapLJJIII.get("chat_type") != null) {
                    String str2 = mapLJJIII.get("chat_type");
                    Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                    mapHashMapOf.put("co_play_chat_type", str2);
                }
            }
            CreateGroupParams createGroupParams = new CreateGroupParams();
            createGroupParams.setCreateSource("30");
            createGroupParams.setGroupCreateType(16);
            IIMXRtcProxy xrtcProxy2 = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy2 == null || (string = Long.valueOf(xrtcProxy2.LJIIJ()).toString()) == null) {
                string = "0";
            }
            createGroupParams.setCoPlayroomId(string);
            createGroupParams.setMemberList(mutableList);
            createGroupParams.setMobExt(mapHashMapOf);
            createGroupParams.setMobTechnicalExt(mapHashMapOf);
            CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
            ALambdaS134S1100000_8 aLambdaS134S1100000_8 = new ALambdaS134S1100000_8(this, "livesdk_co_play_invite_panel", 8);
            createGroupHelper.getClass();
            CreateGroupHelper.LIZJ(createGroupParams, aLambdaS134S1100000_8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        float f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d18e1, null);
        if (viewInflate != null) {
            View view = this.f;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl3);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.l7__res_0x7f0a5237);
            this.C = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w98);
            SearchHeadListView searchHeadListView = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w98);
            if (searchHeadListView != null) {
                searchHeadListView.setSoftInputMode(48);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ka__res_0x7f0a4648);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                int i2 = K;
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
                View view2 = this.f;
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.byu);
                }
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
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
                if (!C1865790yXm.LJIILJJIL() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f060114));
                }
                View view3 = this.f;
                if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ewo)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                if (!this.B) {
                    this.B = true;
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c0v);
                final RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.l7__res_0x7f0a5237);
                KeyboardUtils.LIZ(getActivity(), this.f, new C0XDY() { // from class: X.0Fby
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Fb0] */
                    @Override // X.C0XDY
                    public final void onHide() {
                        RelativeLayout relativeLayout2;
                        CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2 = this.LIZ;
                        if (!callingInviteFiendBottomSheetFragmentV2.E) {
                            return;
                        }
                        callingInviteFiendBottomSheetFragmentV2.E = false;
                        if (callingInviteFiendBottomSheetFragmentV2.D && (relativeLayout2 = relativeLayout) != null) {
                            relativeLayout2.setVisibility(0);
                        }
                        if (this.LIZ.UV().sl1()) {
                            IMViewExtKt.setTopMargin(this.LIZ.getStatusView(), UnitUtils.dp2px(184.0d));
                        }
                        IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, UnitUtils.dp2px(184.0d));
                    }

                    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Fb0] */
                    @Override // X.C0XDY
                    public final void onShow() {
                        CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2 = this.LIZ;
                        if (callingInviteFiendBottomSheetFragmentV2.E) {
                            return;
                        }
                        callingInviteFiendBottomSheetFragmentV2.E = true;
                        View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                        RelativeLayout relativeLayout2 = relativeLayout;
                        if (relativeLayout2 != null) {
                            relativeLayout2.setVisibility(8);
                        }
                        if (this.LIZ.UV().sl1()) {
                            IMViewExtKt.setTopMargin(this.LIZ.getStatusView(), UnitUtils.dp2px(56.0d));
                        }
                        IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, UnitUtils.dp2px(56.0d));
                    }
                });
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS73S0100000_36(this, 39));
                }
            } else {
                viewInflate.setBackground(C1030090cns.LIZ(viewInflate.getContext()));
            }
            if (PlatformAbility.LIZIZ.getPad().isPad()) {
                ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
                }
                layoutParams2.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams2);
            }
            addHeaderView(viewInflate);
        }
        super.initViews();
        View view4 = (View) this.G.getValue();
        Context context = getContext();
        if (this.D) {
            f = 8.0f;
        } else {
            f = 0.0f;
        }
        IMViewExtKt.setBottomMargin(view4, (int) UIUtils.dip2Px(context, f));
        if (tW()) {
            View view5 = (View) this.G.getValue();
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = (View) this.H.getValue();
            if (view6 != null) {
                view6.setVisibility(0);
            }
        } else {
            View view7 = (View) this.G.getValue();
            if (view7 != null) {
                view7.setVisibility(0);
            }
            View view8 = (View) this.H.getValue();
            if (view8 != null) {
                view8.setVisibility(8);
            }
        }
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Fbz
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.WV(), R.id.w8m);
                if (editText == null) {
                    return;
                }
                final boolean zIsFocused = editText.isFocused();
                TimonTransmit.android_view_View_postDelayed(this.LIZ.WV(), new Runnable() { // from class: X.0Fc2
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
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RtcChatCallHelper.LJIIIIZZ(new ALambdaS839S0100000_8(this, 254));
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

    public final void uW(List<String> list) {
        Context context;
        int i;
        if (list.isEmpty() || (context = getContext()) == null) {
            return;
        }
        if (!list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(it.next());
                if (conversationLJII != null && conversationLJII.isMember()) {
                    i = R.string.__res_0x7f113b37;
                    break;
                }
            }
            i = R.string.__res_0x7f11454f;
        } else {
            i = R.string.__res_0x7f11454f;
        }
        DuxToast.showText(context, i);
    }

    public final void vW(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            ((Handler) this.F.getValue()).post(new Runnable(function0) { // from class: X.0Fc1
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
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
                C397700Fbp.LIZ(arrayList, new ALambdaS839S0100000_8(this, 255));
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
        int i;
        int i2;
        String string;
        boolean z2;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        Bundle bundle6;
        Bundle bundle7;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2LIZ = C397740Fbt.LIZ(this, lifecycleOwner);
        IMLog.i("CallingInviteFiendBottomSheetFragment", "CallingInviteFiendBottomFragment # createViewModel");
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
        if (enterRelationParams3 != null && (bundle5 = enterRelationParams3.H0) != null) {
            i = bundle5.getInt("voip_invite_recent_max_count");
        } else {
            i = -1;
        }
        callingInviteFriendViewModelV2LIZ.f10737O = i;
        EnterRelationParams enterRelationParams4 = this.k;
        if (enterRelationParams4 != null && (bundle4 = enterRelationParams4.H0) != null) {
            i2 = bundle4.getInt("voip_invite_panel_type");
        } else {
            i2 = 1;
        }
        callingInviteFriendViewModelV2LIZ.P = i2;
        EnterRelationParams enterRelationParams5 = this.k;
        if (enterRelationParams5 != null && (bundle3 = enterRelationParams5.H0) != null) {
            string = bundle3.getString("sticky_user_sec_uid");
        } else {
            string = null;
        }
        callingInviteFriendViewModelV2LIZ.M = string;
        EnterRelationParams enterRelationParams6 = this.k;
        if (enterRelationParams6 != null && (bundle2 = enterRelationParams6.H0) != null && bundle2.getBoolean("fromFeedShareEntrance")) {
            z2 = true;
        } else {
            z2 = false;
        }
        callingInviteFriendViewModelV2LIZ.N = z2;
        EnterRelationParams enterRelationParams7 = this.k;
        if (enterRelationParams7 == null || (bundle = enterRelationParams7.H0) == null || !bundle.getBoolean("auto_select_online_member") || tW()) {
            z3 = false;
        }
        callingInviteFriendViewModelV2LIZ.L = z3;
        callingInviteFriendViewModelV2LIZ.Q = tW();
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
            } else {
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
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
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

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.cal12", "sewistabarcol", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        EventBusWrapper.register(this);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    public final void rW(Pair<Long, String> pair, long j, final List<Pair<Long, String>> list, final ArrayList<String> arrayList, final boolean z) {
        IIMXRtcProxy xrtcProxy;
        final String strLJIIZILJ;
        String string;
        int iIntValue;
        boolean z2;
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
                z2 = true;
            } else {
                z2 = false;
            }
            EnterRelationParams enterRelationParams4 = this.k;
            if (enterRelationParams4 != null && (bundle = enterRelationParams4.H0) != null && (string2 = bundle.getString("selfApplyEffect")) != null) {
                applyEffectParams = new StartIMSingleCallParams.ApplyEffectParams(string2, null);
            } else {
                applyEffectParams = null;
            }
            RtcChatCallHelper.LJIIJ(new StartIMGroupCallParams(j, list, false, "chat", str2, iIntValue, null, null, z2, null, null, applyEffectParams, xrMobParams), new ALambdaS839S0100000_8(this, 246));
            return;
        }
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null && (xrtcProxy = proxy.getXrtcProxy()) != null && (strLJIIZILJ = xrtcProxy.LJIIZILJ(j)) != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.x);
            if (conversationLJII != null && !conversationLJII.isMember()) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    DmtToast.makeNeutralToast(activity, R.string.__res_0x7f11488a).show();
                }
                vW(new ALambdaS839S0100000_8(this, 247));
                finish();
                return;
            }
            IIMXRtcProxy xrtcProxy2 = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy2 == null) {
                return;
            }
            xrtcProxy2.LJJIJIIJIL(null, Long.valueOf(j), new Function1<List<? extends Pair<? extends Long, ? extends String>>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2$createVideoCall$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends Pair<? extends Long, ? extends String>> list2) {
                    long jLongValue;
                    String str3;
                    List<? extends Pair<? extends Long, ? extends String>> uidList = list2;
                    Intrinsics.checkNotNullParameter(uidList, "uidList");
                    List<Pair<Long, String>> list3 = list;
                    String str4 = strLJIIZILJ;
                    ArrayList<String> arrayList2 = arrayList;
                    CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2 = this;
                    boolean z3 = z;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : list3) {
                        Pair pair2 = (Pair) obj;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(uidList, 10));
                        Iterator<T> it = uidList.iterator();
                        while (it.hasNext()) {
                            arrayList4.add(Long.valueOf(((Number) ((Pair) it.next()).getFirst()).longValue()));
                        }
                        if (true ^ arrayList4.contains(pair2.getFirst())) {
                            arrayList3.add(obj);
                        }
                    }
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4);
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    String str5 = ((CallingInviteFriendViewModelV2) callingInviteFiendBottomSheetFragmentV2.UV()).M;
                    if (str5 != null && str5.length() != 0) {
                        str3 = "avatar";
                    } else {
                        str3 = null;
                    }
                    RtcChatCallHelper.LJFF(jLongValue, arrayList3, arrayList2, str3, callingInviteFiendBottomSheetFragmentV2.z, new ALambdaS76S0210000_8(z3, (boolean) callingInviteFiendBottomSheetFragmentV2, (CallingInviteFiendBottomSheetFragmentV2) arrayList2, (ArrayList<String>) 0));
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            DmtToast.makeNeutralToast(activity2, R.string.__res_0x7f111222).show();
        }
        finish();
    }
}
