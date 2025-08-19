package com.ss.android.ugc.aweme.friends.remove;

import X.C10Y9;
import X.C10YA;
import X.C1362860lSb;
import X.C19294910Tw;
import X.C19300210Vx;
import X.C19300310Vy;
import X.C1DE0;
import X.C2256591DDy;
import X.HandlerC276560Alv;
import X.InterfaceC2256481DDn;
import X.InterfaceC398340Fcr;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S1200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarRemoveFriendDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public static final C10Y9 Companion = new C10Y9();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String aid;
    public String enterFrom;
    public String enterMethod;
    public final Lazy familiarFriendsViewModel$delegate;
    public final HandlerC276560Alv handler;
    public String previousPage;
    public Disposable removeFriendDisposable;
    public User user;

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, C10YA c10ya, User user) {
        Companion.getClass();
        C10Y9.LIZ(fragmentManager, c10ya, user);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/friends/remove/FamiliarRemoveFriendDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FamiliarRemoveFriendDialogFragment";
    }

    public final String getAid() {
        return this.aid;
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

    public final Disposable getRemoveFriendDisposable() {
        return this.removeFriendDisposable;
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

    private final boolean isFromLongPressPanel() {
        return Intrinsics.areEqual(this.enterMethod, "long_press");
    }

    public final InterfaceC398340Fcr getFamiliarFriendsViewModel() {
        return (InterfaceC398340Fcr) this.familiarFriendsViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.removeFriendDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 8.0f), null, false, false, false, false, false, false, 4091);
    }

    public FamiliarRemoveFriendDialogFragment() {
        HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
        QmiHandler.setName2(handlerC276560Alv, "FamiliarRemoveFriendDialogFragment_<init>_handler");
        this.handler = handlerC276560Alv;
        this.familiarFriendsViewModel$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 353));
    }

    public final void mobClickEnterFriendListEvent() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        if (!TextUtils.isEmpty(this.enterMethod)) {
            eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_enter_friends_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment", "com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment", "mobClickEnterFriendListEvent", "()V", "0");
    }

    public final void mobPanelShowEvent() {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        User user = this.user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (!TextUtils.isEmpty(this.enterMethod)) {
            eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        }
        if (!TextUtils.isEmpty(this.previousPage)) {
            eventMapBuilderNewBuilder.appendParam("previous_page", this.previousPage);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_friend_modal_view_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment", "com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment", "mobPanelShowEvent", "()V", "0");
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setRemoveFriendDisposable(Disposable disposable) {
        this.removeFriendDisposable = disposable;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120778);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.10YC
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.mobPanelShowEvent();
            }
        });
        return dialogOnCreateDialog;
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

    public final Disposable sendRequest(String str) {
        Context context = getContext();
        if (context == null && (context = ActivityStack.getTopActivity()) == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DuxToast.showFailToast(context, context.getString(R.string.network_unavailable));
            return null;
        }
        return FamiliarMarkFriendApi.LIZ(str, false).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS119S1200000_38(this, str, context, 3), 94), new AConsumerS125S0100000_38((Function1) new ALambdaS897S0100000_13(context, 179), 94));
    }

    public final void delayShow(final FragmentManager manager, final String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.handler.postDelayed(new Runnable() { // from class: X.10YB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.show(manager, str);
            }
        }, 150L);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.findFragmentByTag(str) == null) {
            try {
                super.show(manager, str);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.rem10.fam37", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 2258));
        User user = this.user;
        if (user != null && (avatarThumb = user.getAvatarThumb()) != null) {
            FrescoHelper.LIZJ((SimpleDraweeView) _$_findCachedViewById(R.id.bed), avatarThumb);
        }
        C1362860lSb.LIZJ(_$_findCachedViewById(R.id.vzh));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vzh), new ACListenerS40S0100000_2(this, 2259));
        TextView textView = (TextView) _$_findCachedViewById(R.id._25w_res_0x7f0abd11);
        C19300210Vx c19300210Vx = C19300310Vy.LIZ;
        String strLIZIZ = c19300210Vx.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "将 Ta 从朋友中移除";
        }
        textView.setText(C19294910Tw.LJII(this.user, strLIZIZ));
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._25v_res_0x7f0abd10);
        String strLIZ = c19300210Vx.LIZ();
        if (strLIZ == null) {
            strLIZ = "移除后你不会在朋友页看到 Ta，Ta 不会收到通知。你可以继续在关注页查看 Ta 的内容，也可以在 Ta 的主页中重新添加为朋友。";
        }
        textView2.setText(C19294910Tw.LJII(this.user, strLIZ));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.owi);
        if (isFromLongPressPanel()) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.owi), new ACListenerS45S0100000_8(this, 8));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d103c, viewGroup, false);
    }
}
