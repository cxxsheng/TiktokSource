package com.ss.android.ugc.aweme.friends.ui;

import X.AnonymousClass1164;
import X.C1897240zMV;
import X.C19294910Tw;
import X.C19512111Fk;
import X.C1DCZ;
import X.InterfaceC19298310Ve;
import X.InterfaceC19304710Xq;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CancelDoubleFollowDialogFragment extends BottomSheetDialogFragment implements InterfaceC19304710Xq, SceneInterface {
    public Map<Integer, View> _$_findViewCache;
    public Function0<Unit> cancelDoubleFollowListener;
    public String enterFrom;
    public String enterMethod;
    public final InterfaceC19298310Ve mNotSeeHimPresenter;
    public Function0<Unit> notSeeHimListener;
    public String previousPage;
    public String relationTag;
    public boolean showNotSeeSecondChooseDialog;
    public User user;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/friends/ui/CancelDoubleFollowDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CancelDoubleFollowDialogFragment";
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getRelationTag() {
        return this.relationTag;
    }

    public final boolean getShowNotSeeSecondChooseDialog() {
        return this.showNotSeeSecondChooseDialog;
    }

    public final User getUser() {
        return this.user;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final boolean checkShouldRemoveNotSee() {
        return Intrinsics.areEqual(this.enterFrom, "others_homepage");
    }

    public CancelDoubleFollowDialogFragment() {
        this._$_findViewCache = new LinkedHashMap();
        this.enterFrom = "";
        this.enterMethod = "click_unfollow";
        this.relationTag = "";
        this.previousPage = "";
        this.showNotSeeSecondChooseDialog = true;
        this.mNotSeeHimPresenter = C19512111Fk.LIZIZ.getBlockUserPresenter(2);
    }

    private final void mobQuitFollowCancel() {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.previousPage);
        User user = this.user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quit_follow_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment", "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment", "mobQuitFollowCancel", "()V", "0");
    }

    private final void mobQuitFollowShow() {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        eventMapBuilderNewBuilder.appendParam("relation_tag", this.relationTag);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.previousPage);
        User user = this.user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_cancel_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment", "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment", "mobQuitFollowShow", "()V", "0");
    }

    public final void initView() {
        boolean z;
        User user = this.user;
        boolean z2 = true;
        if (user != null && user.getUserNotSee() == 1) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.f2__res_0x7f0a2b4c);
        User user2 = this.user;
        if (user2 != null && user2.isSecret()) {
            textView.setText(R.string.__res_0x7f11b4b2);
        } else if (z) {
            textView.setText(getNotFollowTitle(true));
        } else {
            textView.setText(getNotFollowTitle(false));
        }
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 2260));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cfh), new ACListenerS40S0100000_2(this, 2261));
        User user3 = this.user;
        if (user3 == null || user3.getUserNotSee() != 0) {
            z2 = false;
        }
        if (z2 && !checkShouldRemoveNotSee()) {
            _$_findCachedViewById(R.id.cld).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.cld)).setText(AnonymousClass1164.LIZIZ.LJIJI().LJFF(this.user));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cld), new ACListenerS40S0100000_2(this, 2262));
            return;
        }
        _$_findCachedViewById(R.id.cld).setVisibility(8);
    }

    public final void setShowNotSeeSecondChooseDialog(boolean z) {
        this.showNotSeeSecondChooseDialog = z;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousPage = str;
    }

    public final void setRelationTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.relationTag = str;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        mobQuitFollowCancel();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), R.style.__res_0x7f120a58);
    }

    public static final class Builder {
        public final User LIZ;
        public String LIZIZ;
        public String LIZJ;
        public Function0<Unit> LIZLLL;
        public String LJ;
        public boolean LJFF;

        public Builder(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            this.LIZ = user;
            this.LIZIZ = "";
            this.LIZJ = "";
            this.LIZLLL = AFLambdaS336S0000000_38.get$arr$(335);
            this.LJFF = true;
        }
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CancelDoubleFollowDialogFragment(Builder builder) {
        this();
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.user = builder.LIZ;
        this.enterFrom = builder.LIZIZ;
        this.relationTag = builder.LIZJ;
        this.notSeeHimListener = new ALambdaS869S0100000_38(this, 354);
        this.cancelDoubleFollowListener = builder.LIZLLL;
        String str = builder.LJ;
        this.previousPage = str == null ? "" : str;
        this.showNotSeeSecondChooseDialog = builder.LJFF;
    }

    private final String getNotFollowTitle(boolean z) {
        String strLIZJ;
        String strLIZJ2;
        if (z) {
            Object[] objArr = new Object[2];
            objArr[0] = AnonymousClass1164.LIZIZ.LJIJI().LJFF(this.user);
            User user = this.user;
            if (user == null || (strLIZJ2 = UserNameUtils.LIZIZ(user, "")) == null) {
                strLIZJ2 = C19294910Tw.LIZJ(this.user, true, true);
            }
            objArr[1] = strLIZJ2;
            String str = String.format("已设置%s，确认取消关注 @%s？", Arrays.copyOf(objArr, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        Object[] objArr2 = new Object[1];
        User user2 = this.user;
        if (user2 == null || (strLIZJ = UserNameUtils.LIZIZ(user2, "")) == null) {
            strLIZJ = C19294910Tw.LIZJ(this.user, true, true);
        }
        objArr2[0] = strLIZJ;
        String str2 = String.format("确认取消关注 @%s?", Arrays.copyOf(objArr2, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void onClick(View view) {
        int id = view.getId();
        String string = null;
        if (id == R.id.cld) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
            User user = this.user;
            if (user != null) {
                string = user.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", string);
            eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
            eventMapBuilderNewBuilder.appendParam("is_friend", Boolean.valueOf(C1DCZ.LIZIZ.LIZ().LJI(this.user, "click_exclude")));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment", "com.ss.android.ugc.aweme.friends.ui.CancelDoubleFollowDialogFragment", "onClick", "(Landroid/view/View;)V", "0");
            Function0<Unit> function0 = this.notSeeHimListener;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (id == R.id.cfh) {
            Function0<Unit> function02 = this.cancelDoubleFollowListener;
            if (function02 != null) {
                function02.invoke();
            }
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f113400);
            }
            C1897240zMV.LIZIZ(view, string);
        } else {
            mobQuitFollowCancel();
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.can12", "s", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // X.InterfaceC19304710Xq
    public void onBlockUserFailed(User user, String str) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!TextUtils.isEmpty(str)) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        } else if (user.getUserNotSee() == 0) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117085).show();
        } else {
            if (user.getUserNotSee() != 1) {
                return;
            }
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117061).show();
        }
    }

    @Override // X.InterfaceC19304710Xq
    public void onBlockUserSuccess(User user, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (i != 0) {
            if (i == 1) {
                user.setUserNotSee(1);
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                DmtToast.makePositiveToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f111a1c, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
                return;
            }
            return;
        }
        user.setUserNotSee(0);
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        DmtToast.makePositiveToast(appContextManager2.getApplicationContext(), appContextManager2.getApplicationContext().getString(R.string.__res_0x7f1119f0, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user))).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.user != null && !isStateSaved()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Object systemService = activity.getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    inputMethodManager.hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getWindowToken(), 0);
                }
            }
            super.onViewCreated(view, bundle);
            initView();
            mobQuitFollowShow();
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12f0, viewGroup, false);
    }
}
