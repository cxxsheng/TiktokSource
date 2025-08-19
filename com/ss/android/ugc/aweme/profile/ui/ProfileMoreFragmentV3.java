package com.ss.android.ugc.aweme.profile.ui;

import O.O;
import X.C10RI;
import X.C10VT;
import X.C10W6;
import X.C1476605jV;
import X.C19295010Tx;
import X.C1DCZ;
import X.C1DE0;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS91S0200000_38;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class ProfileMoreFragmentV3 extends BottomSheetDialogFragment implements C10VT, InterfaceC2256481DDn, SceneInterface {
    public IMUser imUser;
    public User mUser;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mProfileMoreViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 635));

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.C10VT
    public String getEnterFrom() {
        return "others_homepage";
    }

    @Override // X.C10VT
    public LifecycleOwner getLifeCycleOwner() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileMoreFragmentV3";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileMoreFragmentV3";
    }

    public boolean isFromShareCard() {
        return false;
    }

    @Override // X.C10VT
    public boolean isProfileCancelFollowDialogFragment() {
        return false;
    }

    @Override // X.C10VT
    public void onClickCallBack() {
        dismissAllowingStateLoss();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.C10VT
    public HashMap<String, String> getExtra() {
        return new HashMap<>();
    }

    @Override // X.C10VT
    public Fragment getWindowPartentFragment() {
        Fragment parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment);
        return parentFragment;
    }

    private final ProfileMoreItemViewModel getMProfileMoreViewModel() {
        return (ProfileMoreItemViewModel) this.mProfileMoreViewModel$delegate.getValue();
    }

    private final void initData() {
        this.mUser = getMProfileMoreViewModel().getUser();
    }

    @Override // X.C10VT
    public FragmentActivity getWindowContext() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.BGReverse, true, new C1DE0(4.0f, 4.0f, 4.0f, 4.0f), null, false, true, false, false, false, false, 4056);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
        IMUser iMUser = this.imUser;
        if (iMUser != null) {
            IMProxy.get().getConversationService().LJIL(iMUser);
            this.imUser = null;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return iPadCustomViewServiceLIZIZ.LJIIJ(this, context, R.style.__res_0x7f120a58);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0110  */
    /* JADX WARN: Type inference failed for: r0v71, types: [T] */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initView(android.view.View r22) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3.initView(android.view.View):void");
    }

    private final void setRemarkNameAuxText(View view, User user) {
        bindNickname(view, user);
        bindDouyinID(view, user);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r___res_0x7f0a7881);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
        }
    }

    public final String getJumpUrlWithEnterFrom(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("&enter_from=");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    private final void bindNickname(View view, User user) {
        if (TextUtils.isEmpty(UserNameUtils.LIZLLL(user))) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp);
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f116fcf, user.getNickname()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initData();
        getMProfileMoreViewModel().ql1().observe(this, new AObjectS91S0200000_38(this, view, 4));
        User user = this.mUser;
        if (user != null) {
            IMUser iMUserFromUser = IMUser.Companion.fromUser(user);
            this.imUser = iMUserFromUser;
            if (iMUserFromUser != null) {
                IMProxy.get().getConversationService().LJI(iMUserFromUser, "2");
            }
        }
    }

    private final void setAddMateDate(View view, User user) {
        TextView textView;
        RelationService relationService = RelationService.INSTANCE;
        if (relationService.abService().LJJ() && C1DCZ.LIZIZ.LIZ().LJI(user, "other_profile_more_dialog")) {
            String addMateTime = relationService.getAddMateTime(user);
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("朋友时间文案: ");
            sb.append(addMateTime);
            log.d("other_profile_more_dialog", StringBuilderCache.release(sb));
            if (addMateTime != null && addMateTime.length() != 0 && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5m_res_0x7f0a0545)) != null) {
                textView.setVisibility(0);
                textView.setText(addMateTime);
            }
        }
    }

    private final void setMCNEntranceView(View view, User user) {
        if (C10RI.LJIILIIL(getActivity())) {
            return;
        }
        if (C19295010Tx.LJJIJIIJI(user)) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qmp);
            if (imageView != null) {
                imageView.setVisibility(0);
                TrackerAttributionWrapper.LIZLLL("account_information_entry_show", "com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3", "com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3", "setMCNEntranceView", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(this, user, 911));
                return;
            }
            return;
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qmp);
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    private final void bindDouyinID(View view, User user) {
        Drawable drawableLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        String strLIZLLL = C10W6.LIZLLL(user);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f113a78));
        sb.append(strLIZLLL);
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(UserNameUtils.LIZLLL(user))) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq);
            if (textView != null) {
                textView.setText(strRelease);
            }
        } else {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq);
            if (textView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("  |  ");
                sb2.append(strRelease);
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f062425)), 2, 3, 33);
                textView2.setText(spannableString);
            }
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyq);
        if (appCompatTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS16S0200000_2(this, user, 910));
            if (!TextUtils.isEmpty(strLIZLLL) && getContext() != null) {
                float f = 18;
                drawableLIZLLL = PandaViewUtils.LIZLLL(getActivity(), R.drawable.__res_0x7f08506b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                drawableLIZLLL = null;
            }
            appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableLIZLLL, (Drawable) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
    public final void handleUserIdClick(User user, View view) {
        String uid;
        String str;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (iAccountUserServiceUserService.isMe(uid)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        FragmentActivity activity = getActivity();
        if (activity != null && user != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("copy_dou_id", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.ProfileUtilsKt", "com.ss.android.ugc.aweme.social.ProfileUtilsKt", "onClickDouyinId", "(Landroid/content/Context;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", ProfileManager.VERSION);
            try {
                C1476605jV.LIZ("user_id", activity, C10W6.LIZLLL(user));
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = O.C("已复制抖音号：", C10W6.LIZLLL(user));
                }
                DmtToast.makePositiveToast(activity, (String) callScope.getCallResult().value).show();
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pro110", "ocldou2id", "java/lang/SecurityException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ac3, viewGroup, false);
    }
}
