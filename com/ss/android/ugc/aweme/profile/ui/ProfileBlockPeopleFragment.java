package com.ss.android.ugc.aweme.profile.ui;

import X.AnonymousClass1164;
import X.C102K;
import X.C10WS;
import X.C10X2;
import X.C1273204rn;
import X.C19294910Tw;
import X.C1D8O;
import X.C1DCZ;
import X.C2256591DDy;
import X.InterfaceC19301810Wn;
import X.InterfaceC19380410lD;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import com.ss.android.ugc.aweme.profile.experiment.BlockItSeeMeTextExperiment;
import com.ss.android.ugc.aweme.profile.model.BlockStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class ProfileBlockPeopleFragment extends BottomSheetDialogFragment implements Handler.Callback, C1D8O, SceneInterface {
    public String enterFrom;
    public int followStatus;
    public final Handler handler;
    public C102K mFollowViewModel;
    public User user;
    public WeakHandler.IHandler weakHandlerListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String dislikeItemId = "";
    public boolean isShowBlockItSeeMeView = true;
    public String previousPage = "";

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileBlockPeopleFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileBlockPeopleFragment";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_android_ugc_aweme_profile_ui_ProfileBlockPeopleFragment_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final WeakHandler.IHandler getWeakHandlerListener() {
        return this.weakHandlerListener;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final C102K getFollowViewModel() {
        C102K c102k = this.mFollowViewModel;
        if (c102k == null) {
            return new C102K(this);
        }
        return c102k;
    }

    public final String getEnterFrom() {
        String str = this.enterFrom;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            return null;
        }
        return str;
    }

    public ProfileBlockPeopleFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(this);
        QmiHandler.setName2(transmitHandler, "ProfileBlockPeopleFragment_<init>_handler");
        this.handler = transmitHandler;
    }

    public final void setBlockView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ewg), new ACListenerS40S0100000_2(this, 3551));
    }

    private final void doUnBlock() {
        Handler handler = this.handler;
        User user = this.user;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        String uid = user.getUid();
        User user3 = this.user;
        if (user3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user3 = null;
        }
        BlockApi.LIZIZ(handler, new BlockApi.BlockRequestBean(uid, user3.getSecUid(), 0, 0, 31));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = this.enterFrom;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        User user4 = this.user;
        if (user4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
        } else {
            user2 = user4;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", user2.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unblock", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "doUnBlock", "()V", "0");
    }

    private final void initArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("user");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            this.user = (User) serializable;
            String string = arguments.getString("enter_from");
            if (string == null) {
                string = "";
            }
            this.enterFrom = string;
            String string2 = arguments.getString("dislike_item_id");
            if (string2 == null) {
                string2 = "";
            }
            this.dislikeItemId = string2;
            this.isShowBlockItSeeMeView = arguments.getBoolean("is_show_block_it_see_me_view", true);
            String string3 = arguments.getString("previous_page", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.previousPage = string3;
        }
    }

    private final void initView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.f2n);
        String strLIZ = BlockItSeeMeTextExperiment.LIZ().LIZ();
        if (strLIZ == null) {
            strLIZ = "拉黑后，%s将无法搜索到你，也不能再给你发私信。";
        }
        Object[] objArr = new Object[1];
        User user = this.user;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        objArr[0] = C19294910Tw.LIZJ(user, false, true);
        String str = String.format(strLIZ, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 3549));
        setBlockView();
        setBlockItSeeMeView();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        _$_findCachedViewById(R.id.c2a).setVisibility(8);
        _$_findCachedViewById(R.id.b5b).setVisibility(8);
        TextView textView = (TextView) _$_findCachedViewById(R.id.f2n);
        if (textView != null) {
            float f = 60;
            textView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
    }

    private final void doBlock() {
        User user = this.user;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        String uid = user.getUid();
        User user3 = this.user;
        if (user3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user3 = null;
        }
        BlockApi.BlockRequestBean blockRequestBean = new BlockApi.BlockRequestBean(uid, user3.getSecUid(), 0, 1, 31);
        if (!StringsKt__StringsKt.isBlank(this.dislikeItemId)) {
            HashMap map = new HashMap();
            map.put("dislike_item_id", this.dislikeItemId);
            blockRequestBean.LJFF = GsonProtectorUtils.toJson(GsonUtil.getGson(), map);
        }
        BlockApi.LIZIZ(this.handler, blockRequestBean);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = this.enterFrom;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.previousPage);
        User user4 = this.user;
        if (user4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
        } else {
            user2 = user4;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", user2.getUid());
        eventMapBuilderNewBuilder.appendParam("dislike_item_id", this.dislikeItemId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_block", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "doBlock", "()V", "0");
    }

    public final void setBlockItSeeMeView() {
        if (!this.isShowBlockItSeeMeView) {
            _$_findCachedViewById(R.id.f13).setVisibility(8);
            _$_findCachedViewById(R.id.f14).setVisibility(8);
            return;
        }
        User user = this.user;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        int userNotShow = user.getUserNotShow();
        if (userNotShow != 0) {
            if (userNotShow != 1) {
                if (userNotShow != 2) {
                    _$_findCachedViewById(R.id.f13).setVisibility(8);
                    _$_findCachedViewById(R.id.f14).setVisibility(8);
                    return;
                } else {
                    _$_findCachedViewById(R.id.f13).setVisibility(8);
                    _$_findCachedViewById(R.id.f14).setVisibility(8);
                    return;
                }
            }
            _$_findCachedViewById(R.id.f13).setVisibility(0);
            _$_findCachedViewById(R.id.f14).setVisibility(0);
            TextView textView = (TextView) _$_findCachedViewById(R.id.f13);
            InterfaceC19301810Wn interfaceC19301810WnLJIJI = AnonymousClass1164.LIZIZ.LJIJI();
            User user3 = this.user;
            if (user3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                user2 = user3;
            }
            textView.setText(interfaceC19301810WnLJIJI.LIZIZ(user2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.f13), new ACListenerS40S0100000_2(this, 3550));
            PrivacyPermissionService.LIZIZ.LJJIIJ(1, "拉黑确认弹窗", "拉黑确认弹窗展示且添加按钮:不让Ta看");
            return;
        }
        _$_findCachedViewById(R.id.f13).setVisibility(8);
        _$_findCachedViewById(R.id.f14).setVisibility(8);
    }

    public final void setWeakHandlerListener(WeakHandler.IHandler pWeakHandlerListener) {
        Intrinsics.checkNotNullParameter(pWeakHandlerListener, "pWeakHandlerListener");
        this.weakHandlerListener = pWeakHandlerListener;
    }

    public boolean com_ss_android_ugc_aweme_profile_ui_ProfileBlockPeopleFragment_fork_by_async_handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        handleMsg(msg);
        return true;
    }

    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        WeakHandler.IHandler iHandler = this.weakHandlerListener;
        if (iHandler != null) {
            iHandler.handleMsg(msg);
            return;
        }
        int i = msg.what;
        if (i != 31) {
            if (i == 32) {
                handleBlockItSeeMeMsg(msg);
                return;
            }
            return;
        }
        handleBlockMsg(msg);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return iPadCustomViewServiceLIZIZ.LJIIJ(this, context, R.style.__res_0x7f120a58);
    }

    private final void setBlock(boolean z) {
        User user = this.user;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        user.setBlock(z);
        if (z && this.followStatus != 0) {
            User user3 = this.user;
            if (user3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user3 = null;
            }
            user3.setFollowStatus(0);
        }
        IExternalContactService contactService = IMProxy.get().getContactService();
        IMUser.Companion companion = IMUser.Companion;
        User user4 = this.user;
        if (user4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
        } else {
            user2 = user4;
        }
        contactService.LJII(companion.fromUser(user2));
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

    private final void handleBlockItSeeMeMsg(Message message) {
        Object obj = message.obj;
        User user = this.user;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        int userNotShow = user.getUserNotShow();
        if (obj instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) obj;
            if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg()).show();
            } else {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117085).show();
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            User user3 = this.user;
            if (user3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                user2 = user3;
            }
            privacyPermissionService.LJJIJIIJI(userNotShow, "拉黑确认弹窗", "请求失败", user2.getUid());
            return;
        }
        if (obj instanceof Exception) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154).show();
            PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
            User user4 = this.user;
            if (user4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                user2 = user4;
            }
            privacyPermissionService2.LJJIJIIJI(userNotShow, "拉黑确认弹窗", "请求失败", user2.getUid());
            return;
        }
        if (!(obj instanceof BlockStruct)) {
            return;
        }
        int blockStatus = ((BlockStruct) obj).getBlockStatus();
        if (blockStatus != 0) {
            if (blockStatus != 1) {
                return;
            }
            User user5 = this.user;
            if (user5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user5 = null;
            }
            user5.setUserNotShow(2);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            Context applicationContext2 = appContextManager.getApplicationContext();
            Object[] objArr = new Object[1];
            InterfaceC19301810Wn interfaceC19301810WnLJIJI = AnonymousClass1164.LIZIZ.LJIJI();
            User user6 = this.user;
            if (user6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user6 = null;
            }
            objArr[0] = interfaceC19301810WnLJIJI.LIZIZ(user6);
            DmtToast.makePositiveToast(applicationContext, applicationContext2.getString(R.string.__res_0x7f111a1c, objArr)).show();
            PrivacyPermissionService privacyPermissionService3 = PrivacyPermissionService.LIZIZ;
            User user7 = this.user;
            if (user7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                user2 = user7;
            }
            privacyPermissionService3.LJJIJIIJI(2, "拉黑确认弹窗", "请求成功", user2.getUid());
            return;
        }
        User user8 = this.user;
        if (user8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user8 = null;
        }
        user8.setUserNotShow(1);
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        Context applicationContext3 = appContextManager2.getApplicationContext();
        Context applicationContext4 = appContextManager2.getApplicationContext();
        Object[] objArr2 = new Object[1];
        InterfaceC19301810Wn interfaceC19301810WnLJIJI2 = AnonymousClass1164.LIZIZ.LJIJI();
        User user9 = this.user;
        if (user9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user9 = null;
        }
        objArr2[0] = interfaceC19301810WnLJIJI2.LIZIZ(user9);
        DmtToast.makePositiveToast(applicationContext3, applicationContext4.getString(R.string.__res_0x7f1119f0, objArr2)).show();
        PrivacyPermissionService privacyPermissionService4 = PrivacyPermissionService.LIZIZ;
        User user10 = this.user;
        if (user10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
        } else {
            user2 = user10;
        }
        privacyPermissionService4.LJJIJIIJI(1, "拉黑确认弹窗", "请求成功", user2.getUid());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleBlockMsg(android.os.Message r15) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment.handleBlockMsg(android.os.Message):void");
    }

    public final void onClick(View view) {
        int id = view.getId();
        User user = null;
        String str = null;
        if (id == R.id.f13) {
            User user2 = this.user;
            if (user2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user2 = null;
            }
            int userNotShow = user2.getUserNotShow();
            if (userNotShow != 1) {
                if (userNotShow == 2) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    User user3 = this.user;
                    if (user3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user3 = null;
                    }
                    privacyPermissionService.LJJIJIIJI(2, "拉黑确认弹窗", "点击按钮:不让Ta看", user3.getUid());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "block_auth");
                    User user4 = this.user;
                    if (user4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user4 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", user4.getUid());
                    InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
                    User user5 = this.user;
                    if (user5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user5 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ.LJI(user5, "click_exclude")));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_unexclude", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "onClick", "(Landroid/view/View;)V", "0");
                }
            } else {
                PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                User user6 = this.user;
                if (user6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("user");
                    user6 = null;
                }
                privacyPermissionService2.LJJIJIIJI(1, "拉黑确认弹窗", "点击按钮:不让Ta看", user6.getUid());
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "block_auth");
                User user7 = this.user;
                if (user7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("user");
                    user7 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("to_user_id", user7.getUid());
                InterfaceC19380410lD interfaceC19380410lDLIZ2 = C1DCZ.LIZIZ.LIZ();
                User user8 = this.user;
                if (user8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("user");
                    user8 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ2.LJI(user8, "click_exclude")));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_exclude", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "com.ss.android.ugc.aweme.profile.ui.ProfileBlockPeopleFragment", "onClick", "(Landroid/view/View;)V", "0");
            }
            C10WS c10ws = new C10WS();
            c10ws.LIZIZ = "block_auth";
            c10ws.LJ = 32;
            new C10X2();
            Context context = getContext();
            User user9 = this.user;
            if (user9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user9 = null;
            }
            C10X2.LIZ(context, user9, this, c10ws, this.handler, null, null);
            return;
        }
        if (id == R.id.ewg) {
            if (!AccountProxyService.userService().isLogin()) {
                Context context2 = getContext();
                String str2 = this.enterFrom;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
                } else {
                    str = str2;
                }
                AccountProxyService.showLogin(context2, str, "click_block");
                return;
            }
            User user10 = this.user;
            if (user10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                user = user10;
            }
            if (user.isBlock()) {
                doUnBlock();
            } else {
                doBlock();
            }
            dismissAllowingStateLoss();
            return;
        }
        if (id != R.id.b5b) {
            return;
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initArguments();
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2abc, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
