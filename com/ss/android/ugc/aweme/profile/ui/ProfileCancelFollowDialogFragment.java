package com.ss.android.ugc.aweme.profile.ui;

import X.C0XM8;
import X.C10RI;
import X.C10VP;
import X.C10VT;
import X.C10W6;
import X.C192273103w;
import X.C19288910Ro;
import X.C19295010Tx;
import X.C1D09;
import X.C1DE0;
import X.C2256591DDy;
import X.C564520LyJ;
import X.InterfaceC2256481DDn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS175S0100000_38;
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
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsForbidList;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreListItemsFactory;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class ProfileCancelFollowDialogFragment extends BottomSheetDialogFragment implements C10VT, InterfaceC2256481DDn, SceneInterface {
    public boolean isFromProfession;
    public View rootView;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mProfileMoreViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 634));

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
        return "com/ss/android/ugc/aweme/profile/ui/ProfileCancelFollowDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileCancelFollowDialogFragment";
    }

    public boolean isFromShareCard() {
        return false;
    }

    @Override // X.C10VT
    public boolean isProfileCancelFollowDialogFragment() {
        return true;
    }

    public final void setFromProfession() {
        this.isFromProfession = true;
    }

    @Override // X.C10VT
    public void onClickCallBack() {
        dismissAllowingStateLoss();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final ProfileMoreItemViewModel getMProfileMoreViewModel() {
        return (ProfileMoreItemViewModel) this.mProfileMoreViewModel$delegate.getValue();
    }

    @Override // X.C10VT
    public FragmentActivity getWindowContext() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.C10VT
    public HashMap<String, String> getExtra() {
        String string;
        HashMap<String, String> map = new HashMap<>();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        map.put("enter_from", string);
        return map;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.BGReverse, true, new C1DE0(4.0f, 0.0f, 4.0f, 0.0f), null, false, false, false, false, false, false, 4088);
    }

    @Override // X.C10VT
    public Fragment getWindowPartentFragment() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "profile_avatar_detail")) {
            return this;
        }
        Fragment parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment);
        return parentFragment;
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
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Collection] */
    public final void updateViews(User user) {
        ViewGroup viewGroup;
        TextView textView;
        List<String> list = C192273103w.LIZ;
        boolean zLIZ = ProfileMoreItemsSettings.LIZ();
        ?? arrayList = new ArrayList();
        if (zLIZ) {
            for (List list2 : CollectionsKt__CollectionsKt.mutableListOf(CollectionsKt__CollectionsKt.mutableListOf("set_alias"), CollectionsKt__CollectionsKt.mutableListOf("set_special_follow"), CollectionsKt__CollectionsKt.mutableListOf("close_friends_profile"), CollectionsKt__CollectionsKt.mutableListOf("add_mate", "mate_forward_apply", "unfollow_request", "follow"), CollectionsKt__CollectionsKt.mutableListOf("cancel_mates", "remove_fans", "set_update_reminder", "top_following", "unsubscribe_product_card", "life_unsubscribe_group_product_card", "unfollow"))) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    ArrayList<String> arrayList3 = (ArrayList) ProfileMoreItemsForbidList.LIZIZ.getValue();
                    if (arrayList3 != null || (arrayList3 = ProfileMoreItemsForbidList.LIZ) != null) {
                        if (!arrayList3.contains(obj)) {
                            arrayList2.add(obj);
                        }
                    }
                }
                arrayList.add(TypeIntrinsics.asMutableList(arrayList2));
            }
        } else {
            List[] listArr = new List[4];
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("set_special_follow", "setup_group", "ta_is_friend", "close_friends_profile");
            C1D09.LIZIZ.LIZ().LIZLLL();
            if (C10VP.LIZ.LIZ(user)) {
                listMutableListOf.remove("ta_is_friend");
            }
            listArr[0] = listMutableListOf;
            listArr[1] = CollectionsKt__CollectionsKt.mutableListOf("hide_my_post", "hide_her_post");
            listArr[2] = CollectionsKt__CollectionsKt.mutableListOf("hide_my_daily", "hide_others_daily");
            listArr[3] = CollectionsKt__CollectionsKt.mutableListOf("remove_fans", "set_update_reminder", "top_following", "unsubscribe_product_card", "life_unsubscribe_group_product_card", "unfollow");
            arrayList = CollectionsKt__CollectionsKt.mutableListOf(listArr);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        View view = this.rootView;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oyk);
        } else {
            viewGroup = null;
        }
        ProfileMoreListItemsFactory.LIZ(mutableList, viewGroup, this, user);
        View view2 = this.rootView;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vyo)) != null) {
            textView.setText(UserNameUtils.LIZIZ(user, ""));
        }
        View view3 = this.rootView;
        Intrinsics.checkNotNull(view3);
        setRemarkNameAuxText(view3, user);
        setMCNEntranceView(this.rootView, user);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp).setVisibility(8);
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp);
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f116fcf, user.getNickname()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vyp).setVisibility(0);
    }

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
        C0XM8.LIZ(getActivity(), str, user, TokenCert.Companion.with("bpea-profile_cancel_follow_id_copy"));
    }

    private final void setMCNEntranceView(View view, User user) {
        if (C10RI.LJIILIIL(getActivity())) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (C19295010Tx.LJJIJIIJI(user)) {
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qmp);
            }
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (imageView != null) {
                imageView.setVisibility(0);
                TrackerAttributionWrapper.LIZLLL("account_information_entry_show", "com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment", "setMCNEntranceView", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(this, user, 908));
                return;
            }
            return;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qmp);
        }
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f113a78));
        sb.append(C10W6.LIZLLL(user));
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS16S0200000_2(this, user, 907));
            if (!TextUtils.isEmpty(C10W6.LIZLLL(user)) && getContext() != null) {
                float f = 18;
                drawableLIZLLL = PandaViewUtils.LIZLLL(getActivity(), R.drawable.__res_0x7f08506b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                drawableLIZLLL = null;
            }
            appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableLIZLLL, (Drawable) null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String uid;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.rootView = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cancel_btn), new ACListenerS40S0100000_2(this, 3552));
        C564520LyJ.LIZ(_$_findCachedViewById(R.id.cancel_btn));
        getMProfileMoreViewModel().ql1().observe(this, new AObjectS175S0100000_38(this, 164));
        if (this.isFromProfession) {
            String enterMethod = getMProfileMoreViewModel().getEnterMethod();
            if (enterMethod == null || enterMethod.length() == 0) {
                getMProfileMoreViewModel().setEnterMethod("fd_relation");
            }
        } else {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            User user = getMProfileMoreViewModel().getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("enter_from", getMProfileMoreViewModel().getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("group_id", getMProfileMoreViewModel().getAwemeId());
            eventMapBuilderNewBuilder.appendParam("home_enter_page", getMProfileMoreViewModel().getPreviousPage());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_followed_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        }
        User user2 = getMProfileMoreViewModel().getUser();
        String enterFrom = getMProfileMoreViewModel().getEnterFrom();
        String enterMethod2 = getMProfileMoreViewModel().getEnterMethod();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("is_friend", C19288910Ro.LIZ(user2));
        eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder2.appendParam("enter_method", enterMethod2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_management_panel_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "mobRelationManagementPanelShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a9e, viewGroup, false);
    }

    public final void show(FragmentManager fragmentManager, String str, User user) {
        if (user != null && fragmentManager != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                if (fragmentTransactionBeginTransaction != null) {
                    fragmentTransactionBeginTransaction.remove(this);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                super.show(fragmentManager, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.pro162", "s", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }
}
