package com.ss.android.ugc.aweme.im.sdk.searchshare.huolongguo;

import X.AbstractC1842950xww;
import X.C1353460lDR;
import X.C1373505Ja;
import X.C1435805cv;
import X.C1672430tVu;
import X.C1707880uR5;
import X.C1842280xvr;
import X.C1842590xwM;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC559030LpS;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS6S0110000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.ABImShareHeaderDownGradeSettings;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class HuolongguoChatSearchShareFragment extends SearchShareFragment {
    public volatile boolean addShareModule;
    public final Lazy mAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 740));
    public Callback<C1842280xvr> mGroupCallBack;
    public ViewGroup shareContainer;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d1831;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/searchshare/huolongguo/HuolongguoChatSearchShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HuolongguoChatSearchShareFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void onSearchViewClickGetFocus() {
        logHuolongguoRelationPanel("click", "search");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public AbstractC1842950xww<IMContact> getMAdapter() {
        return (AbstractC1842950xww) this.mAdapter$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void initParams() {
        EnterRelationParams mEnterRelationParams;
        super.initParams();
        Callback<C1842280xvr> callback = this.mGroupCallBack;
        if (callback != null && (mEnterRelationParams = getMEnterRelationParams()) != null) {
            mEnterRelationParams.V = callback;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public boolean hasWechatEntry() {
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if ((mEnterRelationParams == null || !mEnterRelationParams.P2) && !Intrinsics.areEqual(IMTaskEnterGroupSettings.LIZ().getDisableShareWechatForFollow(), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Callback<C1842280xvr> callback;
        super.onDestroy();
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams != null && (callback = mEnterRelationParams.V) != null) {
            C1842280xvr c1842280xvr = new C1842280xvr();
            c1842280xvr.LIZ = SelectGroupChatStatus.CANCEL.getValue();
            callback.run(c1842280xvr);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public View createHeaderView() {
        if (getMHeaderView() != null) {
            View mHeaderView = getMHeaderView();
            Intrinsics.checkNotNull(mHeaderView);
            return mHeaderView;
        }
        View viewLIZ = C1353460lDR.LIZ(getActivity(), R.layout.__res_0x7f0d1a20, new ALambdaS867S0100000_36(this, 739));
        setNoticeView((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.sdh));
        if (hasWechatEntry()) {
            initWechat(viewLIZ);
        }
        if (hasGroupEntry()) {
            initGroupListView(viewLIZ);
        }
        return viewLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void initViews() {
        HuolongguoChatSearchShareListAdapter huolongguoChatSearchShareListAdapter;
        super.initViews();
        initTitleView();
        logHuolongguoRelationPanel("show", null);
        AbstractC1842950xww<IMContact> mAdapter = getMAdapter();
        if ((mAdapter instanceof HuolongguoChatSearchShareListAdapter) && (huolongguoChatSearchShareListAdapter = (HuolongguoChatSearchShareListAdapter) mAdapter) != null) {
            huolongguoChatSearchShareListAdapter.R = new ALambdaS920S0100000_36(this, 415);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public View createEmptyView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams != null && mEnterRelationParams.P2) {
            return super.createEmptyView();
        }
        View viewLIZ = C1353460lDR.LIZ(getActivity(), R.layout.__res_0x7f0d1a20, new ALambdaS867S0100000_36(this, 738));
        if (hasWechatEntry()) {
            initWechat(viewLIZ);
        }
        initGroupListView(viewLIZ);
        ViewGroup bottomSheetContentView = getBottomSheetContentView();
        if (bottomSheetContentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetContentView, R.id.w97)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        initAddFriendView(viewLIZ);
        return viewLIZ;
    }

    public final void logRelationPanelFirstFrame() {
        boolean z;
        String str;
        Bundle bundle;
        String string;
        Long lSafeToLong;
        String str2;
        String str3;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams != null && (str3 = mEnterRelationParams.F) != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("enter_from", str3);
        }
        EnterRelationParams mEnterRelationParams2 = getMEnterRelationParams();
        if (mEnterRelationParams2 != null && (str2 = mEnterRelationParams2.E) != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("enter_method", str2);
        }
        EnterRelationParams mEnterRelationParams3 = getMEnterRelationParams();
        Long lValueOf = null;
        if (mEnterRelationParams3 != null && (bundle = mEnterRelationParams3.H0) != null && (string = bundle.getString("enter_time")) != null && (lSafeToLong = IMExtKt.safeToLong(string)) != null) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("duration", String.valueOf(System.currentTimeMillis() - lSafeToLong.longValue()));
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("panel_type", "select_group");
        EnterRelationParams mEnterRelationParams4 = getMEnterRelationParams();
        if (mEnterRelationParams4 != null) {
            lValueOf = Long.valueOf(mEnterRelationParams4.M);
        }
        c1849320y7D.LJI(lValueOf, "task_type");
        EnterRelationParams mEnterRelationParams5 = getMEnterRelationParams();
        if (mEnterRelationParams5 != null && mEnterRelationParams5.P2) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("show_only_group", str);
        EnterRelationParams mEnterRelationParams6 = getMEnterRelationParams();
        if (mEnterRelationParams6 != null && mEnterRelationParams6.f10896t) {
            str4 = "0";
        }
        c1849320y7D.LJJIFFI("show_follower", str4);
        C1866710yZG.LJFF("im_mob_group_panel_first_frame", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initTitleView() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.huolongguo.HuolongguoChatSearchShareFragment.initTitleView():void");
    }

    public final void setGroupCallBack(Callback<C1842280xvr> callback) {
        this.mGroupCallBack = callback;
    }

    private final void initAddFriendView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._49_res_0x7f0a0534);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4__res_0x7f0a0537);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2900));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void onMemberLoaded(List<? extends IMContact> list) {
        View mHeaderView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onMemberLoaded(list);
        if (hasWechatEntry() && (mHeaderView = getMHeaderView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mHeaderView, R.id._4_v_res_0x7f0aca7c)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public void onMemberSearched(List<? extends IMContact> list) {
        View mHeaderView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onMemberSearched(list);
        if (hasWechatEntry() && (mHeaderView = getMHeaderView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mHeaderView, R.id._4_v_res_0x7f0aca7c)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    private final void initGroupListView(View view) {
        String string;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_e);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_f);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_g).setVisibility(0);
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams == null || (string = mEnterRelationParams.p1) == null) {
            string = getString(R.string.__res_0x7f1149d1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        dmtTextView.setText(string);
        imageView.setImageResource(R.drawable.im_ic_search_shareg_group);
        C1435805cv.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dmtTextView.getText().toString());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2901));
    }

    private final void initWechat(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_v_res_0x7f0aca7c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_x_res_0x7f0aca7e);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        boolean zLIZ = ABImShareHeaderDownGradeSettings.LIZ();
        if (zLIZ) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._4_y_res_0x7f0aca7f);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_ic_share_wechat_downgrade);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._4_3_res_0x7f0aca84);
            if (textView != null) {
                textView.setText("去邀请站外朋友");
            }
        } else {
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._4_y_res_0x7f0aca7f);
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.im_ic_share_wechat_new);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._4_3_res_0x7f0aca84);
            if (textView2 != null) {
                textView2.setText("邀请微信朋友");
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS6S0110000_2(this, zLIZ, 21));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment
    public C1842590xwM createViewModel(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = UserPublishActiveness.INVALID_VALUE;
        C1672430tVu c1672430tVu = SearchShareFragment.Companion;
        c1672430tVu.getClass();
        int i = SearchShareFragment.DP_56;
        if (i > 0) {
            int searchHeight = getSearchHeight();
            c1672430tVu.getClass();
            int i2 = searchHeight / i;
            intRef.element = i2;
            if (i2 < 15) {
                i2 = 15;
            }
            intRef.element = i2;
        }
        ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(this, intRef, 73);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, getFactory()).get(C1842590xwM.class.getName(), (Class<ViewModel>) C1842590xwM.class);
            aLambdaS509S0200000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, getFactory()).get(C1842590xwM.class.getName(), (Class<ViewModel>) C1842590xwM.class);
            aLambdaS509S0200000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (C1842590xwM) viewModel;
    }

    public final void onCreateGroupClick(View view) {
        String str;
        String str2;
        long j;
        boolean z;
        String str3;
        if (C1373505Ja.LIZIZ(view, 1200)) {
            return;
        }
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        Callback<C1842280xvr> callback = null;
        if (mEnterRelationParams != null) {
            str = mEnterRelationParams.E;
        } else {
            str = null;
        }
        EnterRelationParams mEnterRelationParams2 = getMEnterRelationParams();
        if (mEnterRelationParams2 != null) {
            str2 = mEnterRelationParams2.F;
        } else {
            str2 = null;
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(51, null);
        builderLIZ.LIZ.f = false;
        builderLIZ.setEnterMethod(str);
        builderLIZ.LIZ.F = str2;
        EnterRelationParams mEnterRelationParams3 = getMEnterRelationParams();
        long j2 = -1;
        if (mEnterRelationParams3 != null) {
            j = mEnterRelationParams3.M;
        } else {
            j = -1;
        }
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.M = j;
        enterRelationParams.f10894Y = 1;
        EnterRelationParams mEnterRelationParams4 = getMEnterRelationParams();
        if (mEnterRelationParams4 != null && mEnterRelationParams4.s) {
            z = true;
        } else {
            z = false;
        }
        EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
        enterRelationParams2.s = z;
        enterRelationParams2.b2 = 1;
        EnterRelationParams mEnterRelationParams5 = getMEnterRelationParams();
        if (mEnterRelationParams5 != null) {
            j2 = mEnterRelationParams5.M;
        }
        builderLIZ.LIZ.M = j2;
        builderLIZ.LIZ.P = getMHeight();
        EnterRelationParams mEnterRelationParams6 = getMEnterRelationParams();
        if (mEnterRelationParams6 != null) {
            callback = mEnterRelationParams6.V;
        }
        EnterRelationParams enterRelationParams3 = builderLIZ.LIZ;
        enterRelationParams3.V = callback;
        logHuolongguoRelationPanel("click", "create_group");
        String str4 = C1848800y6N.LIZ;
        EnterRelationParams mEnterRelationParams7 = getMEnterRelationParams();
        if (mEnterRelationParams7 == null || (str3 = mEnterRelationParams7.E) == null) {
            str3 = "forward";
        }
        C1848800y6N.LJJIJIIJI(str3);
        IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getContactSelectPanelService().enterChooseContact(getContext(), enterRelationParams3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        logRelationPanelFirstFrame();
    }

    public final Typeface getDouyinTextFont(Context context, String fontName) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        if (context == null) {
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            return DEFAULT;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, fontName, "dux_typeface");
        if (fontSync == null) {
            Typeface DEFAULT2 = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT2, "DEFAULT");
            return DEFAULT2;
        }
        return fontSync;
    }

    public final void logHuolongguoRelationPanel(String action, String str) {
        Bundle bundle;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(action, "action");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", action);
        if (str != null) {
            c1849320y7D.LJJIFFI("click_type", str);
        }
        EnterRelationParams mEnterRelationParams = getMEnterRelationParams();
        if (mEnterRelationParams != null && (str3 = mEnterRelationParams.F) != null) {
            c1849320y7D.LJJIFFI("enter_from", str3);
        }
        EnterRelationParams mEnterRelationParams2 = getMEnterRelationParams();
        if (mEnterRelationParams2 != null && (str2 = mEnterRelationParams2.E) != null) {
            c1849320y7D.LJJIFFI("enter_method", str2);
        }
        EnterRelationParams mEnterRelationParams3 = getMEnterRelationParams();
        if (mEnterRelationParams3 != null && (bundle = mEnterRelationParams3.H0) != null) {
            Set<String> setKeySet = bundle.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str4 : setKeySet) {
                Intrinsics.checkNotNull(str4);
                c1849320y7D.LJI(bundle.get(str4), str4);
            }
        }
        C1866710yZG.LJFF("choose_im_panel_event", c1849320y7D.builder());
    }
}
