package com.ss.android.ugc.aweme.profile.presenter;

import X.C08CC;
import X.C08RA;
import X.C108N;
import X.C108Q;
import X.C10RI;
import X.C1783520wP5;
import X.C536390Ku2;
import X.C539690KzM;
import X.C819420VyT;
import X.C819590Vyk;
import X.C821320W3r;
import X.C821330W3s;
import X.HandlerC539540Kz7;
import Y.ACListenerS110S0300000_38;
import Y.AObjectS327S0100000_38;
import Y.AObjectS6S1101000_38;
import Y.ARunnableS162S0000000_38;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.UserResponse;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.DialogButtonStruct;
import com.ss.android.ugc.aweme.profile.model.DialogStruct;
import com.ss.android.ugc.aweme.profile.model.HometownStruct;
import com.ss.android.ugc.aweme.profile.model.ToastBackInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserAwemeCover;
import com.ss.android.ugc.aweme.profile.model.functional.Function;
import com.ss.android.ugc.aweme.profile.model.functional.Optional;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class UserPresenter implements WeakHandler.IHandler, IUserPresenter {
    public boolean isAllowStatusUpdating;
    public boolean isAvatarUpdating;
    public boolean isBirthdayUpdating;
    public boolean isCardEntriesUpdating;
    public boolean isChangingAvatarCategory;
    public boolean isCoverUpdating;
    public boolean isEnrollYearUpdating;
    public boolean isGenderUpdating;
    public boolean isHometownShowStateUpdating;
    public boolean isHometownUpdating;
    public boolean isLocationUpdating;
    public boolean isNickNameUpdating;
    public boolean isSchoolAuthing;
    public boolean isSchoolUpdating;
    public boolean isSecretUpdating;
    public boolean isSignatureUpdating;
    public boolean isUserIdUpdating;
    public boolean isUserQuerying;
    public WeakHandler mHandler;
    public int mPageFrom;
    public int mSecretToValue;
    public C108Q mView;
    public HandlerC539540Kz7 mWeakHandlerProxyUploadAvatar;

    public UserPresenter() {
        this(0);
    }

    public static /* synthetic */ void lambda$showUpdateCoverToast$9() {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117060).show();
    }

    public static /* synthetic */ void lambda$showUpdateSignatureToast$8() {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117060).show();
    }

    private void resetState() {
        this.isUserQuerying = false;
        this.isBirthdayUpdating = false;
        this.isGenderUpdating = false;
        this.isNickNameUpdating = false;
        this.isSignatureUpdating = false;
        this.isAvatarUpdating = false;
        this.isCoverUpdating = false;
        this.isAllowStatusUpdating = false;
        this.isSecretUpdating = false;
        this.isLocationUpdating = false;
        this.isSchoolUpdating = false;
        this.isSchoolAuthing = false;
        this.isEnrollYearUpdating = false;
        this.isChangingAvatarCategory = false;
    }

    public boolean queryUser() {
        if (this.isUserQuerying) {
            return false;
        }
        this.isUserQuerying = true;
        AccountProxyService.userService().queryUser(this.mHandler, "UserPresenter_queryUser");
        return true;
    }

    public void updateSchoolClearInfo() {
        if (this.isSchoolUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("school_name", "");
        map.put("college_name", "");
        map.put("enroll_year", "");
        map.put("education", "0");
        map.put("page_from", String.valueOf(this.mPageFrom));
        C108N.LJI(this.mHandler, map, 8);
        this.isSchoolUpdating = true;
    }

    @Override // com.ss.android.ugc.aweme.profile.presenter.IUserPresenter
    public void bindView(C108Q c108q) {
        this.mView = c108q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$handleUserInfoUpdateResult$7(C821320W3r c821320W3r) {
        c821320W3r.LIZLLL = this.mSecretToValue;
        return null;
    }

    public void updateSignature(String str) {
        updateSignature(str, null);
    }

    public static /* synthetic */ ApiServerException lambda$getDialogStructOptional$4(Exception exc) {
        if (exc instanceof ApiServerException) {
            return (ApiServerException) exc;
        }
        return null;
    }

    public static /* synthetic */ DialogStruct lambda$getDialogStructOptional$6(com.ss.android.ugc.aweme.profile.UserResponse userResponse) {
        if (userResponse.status_code == 3002185) {
            return userResponse.getDialogStruct();
        }
        return null;
    }

    public void updateAvatar(String str) {
        AvatarUri avatarUri = new AvatarUri();
        avatarUri.setUri(str);
        updateAvatar(avatarUri);
    }

    public UserPresenter(int i) {
        this.mPageFrom = i;
        resetState();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "UserPresenter_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    private Optional<DialogStruct> getDialogStructOptional(Exception exc) {
        return Optional.LIZJ(exc).LIZIZ(new Function() { // from class: X.108P
            @Override // com.ss.android.ugc.aweme.profile.model.functional.Function
            public final Object apply(Object obj) {
                return UserPresenter.lambda$getDialogStructOptional$4((Exception) obj);
            }
        }).LIZIZ(new Function() { // from class: X.108R
            @Override // com.ss.android.ugc.aweme.profile.model.functional.Function
            public final Object apply(Object obj) {
                return UserPresenter.lambda$getDialogStructOptional$5((ApiServerException) obj);
            }
        }).LIZIZ(new Function() { // from class: X.108S
            @Override // com.ss.android.ugc.aweme.profile.model.functional.Function
            public final Object apply(Object obj) {
                return UserPresenter.lambda$getDialogStructOptional$6((UserResponse) obj);
            }
        });
    }

    public static /* synthetic */ com.ss.android.ugc.aweme.profile.UserResponse lambda$getDialogStructOptional$5(ApiServerException apiServerException) {
        if (apiServerException.getRawResponse() instanceof com.ss.android.ugc.aweme.profile.UserResponse) {
            return (com.ss.android.ugc.aweme.profile.UserResponse) apiServerException.getRawResponse();
        }
        return null;
    }

    private void mobDialogButtonClick(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("intercept_dialogbox_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.UserPresenter", "com.ss.android.ugc.aweme.profile.presenter.UserPresenter", "mobDialogButtonClick", "(Ljava/lang/String;)V", "0");
    }

    public void updateAllowStatus(int i) {
        if (this.isAllowStatusUpdating) {
            return;
        }
        this.isAllowStatusUpdating = true;
        C108N.LIZ(this.mHandler, "allow_status", String.valueOf(i), this.mPageFrom, 5);
    }

    public void updateNickName(String str) {
        if (this.isNickNameUpdating) {
            return;
        }
        this.isNickNameUpdating = true;
        C108N.LIZ(this.mHandler, "nickname", str, this.mPageFrom, 0);
    }

    public void updateSelfDisplayCardEntries(String str) {
        if (this.isCardEntriesUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("self_display_card_order", str);
        C108N.LJI(this.mHandler, map, 131);
        this.isCardEntriesUpdating = true;
    }

    public void updateUserId(String str) {
        if (this.isUserIdUpdating) {
            return;
        }
        this.isUserIdUpdating = true;
        C108N.LIZ(this.mHandler, "unique_id", str, this.mPageFrom, 116);
    }

    @Override // com.ss.android.ugc.aweme.profile.presenter.IUserPresenter
    public void authSchool(String str) {
        if (this.isSchoolAuthing) {
            return;
        }
        HashMap map = new HashMap();
        map.put("school_name", str);
        map.put("school_visible", String.valueOf(1));
        map.put("school_auth", String.valueOf(1));
        map.put("page_from", String.valueOf(this.mPageFrom));
        C108N.LJI(this.mHandler, map, 14);
        this.isSchoolAuthing = true;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        Object obj = message.obj;
        if (obj instanceof Exception) {
            handleException((Exception) obj, message.what);
            return;
        }
        if (obj instanceof User) {
            updateLocalUserInfo((User) obj, message.what);
            handleUserInfoUpdateResult(0, (User) message.obj, "", false, message.what);
        } else {
            if (!(obj instanceof com.ss.android.ugc.aweme.profile.UserResponse)) {
                return;
            }
            com.ss.android.ugc.aweme.profile.UserResponse userResponse = (com.ss.android.ugc.aweme.profile.UserResponse) obj;
            updateLocalUserInfo(userResponse.getUser(), message.what);
            handleToastBackInfo(message, userResponse);
        }
    }

    public void setAvatarCategory(boolean z) {
        if (this.isChangingAvatarCategory) {
            return;
        }
        this.isChangingAvatarCategory = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAvatarCategory ");
        sb.append(z);
        C1783520wP5.LIZ("UserPresenter", StringBuilderCache.release(sb));
        if (z) {
            C108N.LIZ(this.mHandler, "virtual_avatar_switch", String.valueOf(1), this.mPageFrom, 129);
        } else {
            C108N.LIZ(this.mHandler, "virtual_avatar_switch", String.valueOf(2), this.mPageFrom, 130);
        }
    }

    public void updateHometownShowState(Boolean bool) {
        if (this.isHometownShowStateUpdating) {
            return;
        }
        HashMap map = new HashMap();
        if (bool.booleanValue()) {
            map.put("hometown_visible", "0");
        } else {
            map.put("hometown_visible", ProfileManager.VERSION);
        }
        C108N.LJI(this.mHandler, map, 13);
        this.isHometownShowStateUpdating = true;
    }

    public void updateSchoolShowRange(int i) {
        if (this.isSchoolUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("school_visible", String.valueOf(i));
        map.put("page_from", String.valueOf(this.mPageFrom));
        C108N.LJI(this.mHandler, map, 8);
        this.isSchoolUpdating = true;
    }

    public void updateUserInfo(Map<String, String> map) {
        if (map == null || map.size() == 0 || this.isUserQuerying) {
            return;
        }
        this.isUserQuerying = true;
        map.put("page_from", String.valueOf(this.mPageFrom));
        C108N.LJI(this.mHandler, map, 112);
    }

    public void updateUserSecret(boolean z) {
        String str;
        if (this.isSecretUpdating) {
            return;
        }
        this.isSecretUpdating = true;
        this.mSecretToValue = z ? 1 : 0;
        Keva keva = C08CC.LIZ;
        if (keva.getBoolean(C08CC.LIZ(), true)) {
            keva.storeBoolean(C08CC.LIZ(), false);
        }
        WeakHandler weakHandler = this.mHandler;
        int i = this.mPageFrom;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C108N.LIZ(weakHandler, "secret", str, i, 122);
    }

    private void resetState(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 112) {
                                    if (i != 116) {
                                        if (i != 122) {
                                            switch (i) {
                                                case 7:
                                                    this.isLocationUpdating = false;
                                                    break;
                                                case 8:
                                                    this.isSchoolUpdating = false;
                                                    break;
                                                case 9:
                                                    this.isEnrollYearUpdating = false;
                                                    break;
                                                case 10:
                                                case 11:
                                                    this.isCoverUpdating = false;
                                                    break;
                                                case 12:
                                                    this.isHometownUpdating = false;
                                                    break;
                                                case 13:
                                                    this.isHometownShowStateUpdating = false;
                                                    break;
                                                case 14:
                                                    this.isSchoolAuthing = false;
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 128:
                                                        case 131:
                                                        case 132:
                                                            this.isCardEntriesUpdating = false;
                                                            break;
                                                        case 129:
                                                        case 130:
                                                            this.isChangingAvatarCategory = false;
                                                            break;
                                                    }
                                            }
                                            return;
                                        }
                                        this.isSecretUpdating = false;
                                        return;
                                    }
                                    this.isUserIdUpdating = false;
                                    return;
                                }
                                this.isUserQuerying = false;
                                return;
                            }
                            this.isAllowStatusUpdating = false;
                            return;
                        }
                        this.isAvatarUpdating = false;
                        return;
                    }
                    this.isBirthdayUpdating = false;
                    return;
                }
                this.isSignatureUpdating = false;
                return;
            }
            this.isGenderUpdating = false;
            return;
        }
        this.isNickNameUpdating = false;
    }

    public void updateHometown(NearbyCities.CityBean cityBean) {
        if (this.isHometownUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("hometown_country_name", cityBean.getBelongCountry());
        map.put("hometown_province_name", cityBean.getBelongProvince());
        map.put("hometown_province_code", cityBean.getBelongProvinceCode());
        if (cityBean.isL3) {
            map.put("hometown_city_name", cityBean.getBelongCity());
            map.put("hometown_city_code", cityBean.getBelongCityCode());
            map.put("hometown_district_name", cityBean.getName());
            map.put("hometown_district_code", cityBean.getCode());
        } else {
            map.put("hometown_city_name", cityBean.getName());
            map.put("hometown_city_code", cityBean.getCode());
        }
        C108N.LJI(this.mHandler, map, 12);
        this.isHometownUpdating = true;
    }

    public void updateAvatar(AvatarUri avatarUri) {
        if (this.isAvatarUpdating) {
            return;
        }
        this.isAvatarUpdating = true;
        if (this.mWeakHandlerProxyUploadAvatar == null) {
            HandlerC539540Kz7 handlerC539540Kz7 = new HandlerC539540Kz7(this.mHandler);
            QmiHandler.setName2(handlerC539540Kz7, "UserPresenter_updateAvatar_mWeakHandlerProxyUploadAvatar");
            this.mWeakHandlerProxyUploadAvatar = handlerC539540Kz7;
        }
        this.mWeakHandlerProxyUploadAvatar.s = avatarUri.getUpdateAvatarExtraParam();
        User curUser = AccountProxyService.userService().getCurUser();
        Map<String, Boolean> map = HandlerC539540Kz7.u;
        String uid = curUser.getUid();
        if (uid == null) {
            uid = "";
        }
        map.put(uid, Boolean.valueOf(curUser.avatarUpdateReminder()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request updateAvatarUri, uri:");
        sb.append(avatarUri.getUri());
        sb.append(", secure:");
        sb.append(avatarUri.getSecureFrameUri());
        C536390Ku2.LIZ(StringBuilderCache.release(sb));
        HandlerC539540Kz7 handlerC539540Kz72 = this.mWeakHandlerProxyUploadAvatar;
        String uri = avatarUri.getUri();
        String secureFrameUri = avatarUri.getSecureFrameUri();
        int i = this.mPageFrom;
        HashMap map2 = new HashMap();
        map2.put("avatar_uri", uri);
        if (!TextUtils.isEmpty(secureFrameUri)) {
            map2.put("avatar_origin_uri", secureFrameUri);
        }
        map2.put("page_from", String.valueOf(i));
        C108N.LJI(handlerC539540Kz72, map2, 4);
    }

    private void showConfirmDialog(final DialogStruct dialogStruct) {
        Activity topActivity;
        if (TextUtils.isEmpty(dialogStruct.LJ()) || dialogStruct.LIZIZ() == null || C10RI.LJIILJJIL(dialogStruct.LIZ()) || (topActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(topActivity);
        duxAlertDialogBuilder.title(dialogStruct.LJ());
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VWo
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog duxAlertDialog) {
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context, FrameLayout frameLayout) {
                Intrinsics.checkNotNullParameter(context, "context");
                MaxHeightScrollView maxHeightScrollView = new MaxHeightScrollView(context, null, 6);
                maxHeightScrollView.setVerticalScrollBarEnabled(true);
                maxHeightScrollView.setMaxHeight(UnitUtils.dp2px(284.0d));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                TextView textView = new TextView(context);
                textView.setTextSize(14.0f);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse2));
                textView.setGravity(17);
                textView.setText(dialogStruct.LIZIZ().LIZ());
                maxHeightScrollView.addView(textView, layoutParams);
                frameLayout.addView(maxHeightScrollView, new FrameLayout.LayoutParams(-1, -2));
            }
        });
        if (dialogStruct.LIZ() != null && dialogStruct.LIZ().size() == 1) {
            DialogButtonStruct dialogButtonStruct = dialogStruct.LIZ().get(0);
            if (dialogButtonStruct.LIZ() == null) {
                return;
            }
            duxAlertDialogBuilder.verticalButton();
            duxAlertDialogBuilder.LJIILJJIL(dialogButtonStruct.LIZ(), new ACListenerS110S0300000_38(dialogButtonStruct, topActivity, this, 2));
            duxAlertDialogBuilder.show();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("dialog_type", "certifying");
            eventMapBuilderNewBuilder.appendParam("dialog_reason", dialogStruct.LIZJ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("intercept_dialogbox_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.UserPresenter", "com.ss.android.ugc.aweme.profile.presenter.UserPresenter", "showConfirmDialog", "(Lcom/ss/android/ugc/aweme/profile/model/DialogStruct;)V", "0");
            return;
        }
        if (dialogStruct.LIZ() != null && dialogStruct.LIZ().size() == 2) {
            DialogButtonStruct dialogButtonStruct2 = dialogStruct.LIZ().get(0);
            DialogButtonStruct dialogButtonStruct3 = dialogStruct.LIZ().get(1);
            if (dialogButtonStruct2.LIZ() != null && dialogButtonStruct3.LIZ() != null) {
                duxAlertDialogBuilder.LJIIIZ(dialogButtonStruct2.LIZ(), new ACListenerS110S0300000_38(dialogButtonStruct2, topActivity, this, 3));
                duxAlertDialogBuilder.LJIILJJIL(dialogButtonStruct3.LIZ(), new ACListenerS110S0300000_38(dialogButtonStruct3, topActivity, this, 4));
                if (dialogStruct.LIZLLL() == 1) {
                    duxAlertDialogBuilder.verticalButton();
                    duxAlertDialogBuilder.show();
                } else {
                    duxAlertDialogBuilder.show();
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("dialog_type", "uncertified");
                eventMapBuilderNewBuilder2.appendParam("dialog_reason", dialogStruct.LIZJ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("intercept_dialogbox_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.presenter.UserPresenter", "com.ss.android.ugc.aweme.profile.presenter.UserPresenter", "showConfirmDialog", "(Lcom/ss/android/ugc/aweme/profile/model/DialogStruct;)V", "0");
            }
        }
    }

    private void handleIllegalInfo(String str, boolean z) {
        this.isUserQuerying = false;
        this.isNickNameUpdating = false;
        C108Q c108q = this.mView;
        if (c108q != null) {
            c108q.onHitIllegalMsg(str, z);
        }
    }

    public void updateCardEntries(String str, String str2) {
        if (this.isCardEntriesUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("display_card_order", str);
        map.put("not_display_card_order", str2);
        C108N.LJI(this.mHandler, map, 128);
        this.isCardEntriesUpdating = true;
    }

    public void updateOtherDisplayCardEntries(String str, String str2) {
        if (this.isCardEntriesUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("other_display_card_order", str);
        map.put("other_not_display_card_order", str2);
        C108N.LJI(this.mHandler, map, 132);
        this.isCardEntriesUpdating = true;
    }

    public void showUpdateCoverToast(boolean z, Throwable th) {
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "UserPresenter_showUpdateCoverToast");
            transmitHandler.post(new ARunnableS162S0000000_38(2));
            return;
        }
        C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), th, R.string.__res_0x7f11705f);
    }

    public void showUpdateSignatureToast(boolean z, Throwable th) {
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "UserPresenter_showUpdateSignatureToast");
            transmitHandler.post(new ARunnableS162S0000000_38(1));
            return;
        }
        C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), th, R.string.__res_0x7f11705f);
    }

    public void updateBirthday(String str, int i) {
        if (this.isBirthdayUpdating) {
            return;
        }
        this.isBirthdayUpdating = true;
        WeakHandler weakHandler = this.mHandler;
        int i2 = this.mPageFrom;
        HashMap map = new HashMap(2);
        map.put("birthday", str);
        map.put("birthday_hide_level", String.valueOf(i));
        map.put("page_from", String.valueOf(i2));
        C108N.LJI(weakHandler, map, 3);
    }

    public void updateCover(String str, int i) {
        if (this.isCoverUpdating) {
            return;
        }
        this.isCoverUpdating = true;
        WeakHandler weakHandler = this.mHandler;
        int i2 = this.mPageFrom;
        HashMap map = new HashMap(2);
        map.put("cover_uri", str);
        map.put("cover_source", String.valueOf(i));
        map.put("page_from", String.valueOf(i2));
        C108N.LJI(weakHandler, map, 10);
    }

    public void updateGender(int i, int i2) {
        if (this.isGenderUpdating) {
            return;
        }
        this.isGenderUpdating = true;
        HashMap map = new HashMap();
        map.put("show_gender_strategy", String.valueOf(i2));
        map.put("gender", String.valueOf(i));
        map.put("page_from", String.valueOf(this.mPageFrom));
        C108N.LJI(this.mHandler, map, 1);
    }

    private void handleToastBackInfo(Message message, com.ss.android.ugc.aweme.profile.UserResponse userResponse) {
        ToastBackInfo toastBackInfo = userResponse.getToastBackInfo();
        if (toastBackInfo != null) {
            handleUserInfoUpdateResult(toastBackInfo.LIZIZ(), userResponse.getUser(), toastBackInfo.LIZJ(), toastBackInfo.LIZ(), message.what);
            return;
        }
        if (userResponse.getAction() == 1) {
            handleIllegalInfo(userResponse.status_msg, true);
            handleException(null, message.what);
        } else if (userResponse.getAction() == 2) {
            handleIllegalInfo(userResponse.status_msg, false);
            handleException(null, message.what);
        } else {
            handleUserInfoUpdateResult(0, userResponse.getUser(), "", false, message.what);
        }
    }

    public void handleException(Exception exc, int i) {
        if (i == 122) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            privacyPermissionService.LJJIFFI(C821330W3s.LIZ(0, "awe_privacy_settings_change_result", "private_account", new AObjectS6S1101000_38(this, privacyPermissionService.LJJIIZI(exc), privacyPermissionService.LJJIJ(exc), 0)));
        }
        resetState(i);
        Optional<DialogStruct> dialogStructOptional = getDialogStructOptional(exc);
        if (dialogStructOptional.LIZ()) {
            showConfirmDialog((DialogStruct) dialogStructOptional.LIZLLL(null));
            handleIllegalInfo(null, false);
            return;
        }
        C108Q c108q = this.mView;
        if (c108q != null && exc != null) {
            c108q.onUserUpdateFailed(exc, i);
            if (!this.isAvatarUpdating && !this.isBirthdayUpdating && !this.isGenderUpdating && !this.isNickNameUpdating && !this.isSignatureUpdating && !this.isUserIdUpdating && !this.isUserQuerying && !this.isSecretUpdating && !this.isCoverUpdating) {
                this.mView.onAllUpdateFinish(false);
            }
        }
    }

    public void updateNickNameWithSupplementary(String str, List<String> list) {
        if (this.isNickNameUpdating) {
            return;
        }
        this.isNickNameUpdating = true;
        WeakHandler weakHandler = this.mHandler;
        int i = this.mPageFrom;
        HashMap map = new HashMap(2);
        map.put("nickname", str);
        if (list != null && list.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
                map.put("supplementary_img_uri", sb.toString());
            }
        }
        map.put("page_from", String.valueOf(i));
        C108N.LJI(weakHandler, map, 0);
    }

    public void updateProfileCompletion(Map<String, Integer> map, String str) {
        int iIntValue;
        User curUser = AccountProxyService.userService().getCurUser();
        if (map != null && map.get(str) != null && curUser != null && curUser.userProfileWeight != null) {
            int iIntValue2 = map.get(str).intValue();
            Map<String, Integer> map2 = curUser.userProfileWeight;
            if (map2 != null && map2.get(str) != null) {
                iIntValue = curUser.userProfileWeight.get(str).intValue();
            } else {
                iIntValue = 0;
            }
            if (curUser.getProfileCompletion() >= 0.0f && iIntValue * iIntValue2 < 0) {
                curUser.setProfileCompletion(((curUser.getProfileCompletion() * 100.0f) + iIntValue2) / 100.0f);
            }
            curUser.userProfileWeight.put(str, Integer.valueOf(iIntValue2));
        }
    }

    public void updateSignature(String str, List<TextExtraStruct> list) {
        if (this.isSignatureUpdating) {
            return;
        }
        this.isSignatureUpdating = true;
        WeakHandler weakHandler = this.mHandler;
        int i = this.mPageFrom;
        HashMap map = new HashMap();
        map.put("page_from", String.valueOf(i));
        map.put("signature", str);
        if (list != null && !list.isEmpty()) {
            try {
                map.put("signature_extra", GsonUtil.toJson(list));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre.use74", "usigwexstr5", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.toString());
            }
        }
        C108N.LJI(weakHandler, map, 2);
    }

    private void updateLocalUserInfo(User user, int i) {
        if (user == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLocalUserInfo after update user, uid is ");
        sb.append(user.getUid());
        sb.append(", type is ");
        sb.append(i);
        CrashlyticsWrapper.log(3, "UserPresenter", StringBuilderCache.release(sb));
        EventBusWrapper.post(new C819420VyT());
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 112) {
                                    if (i != 116) {
                                        if (i == 122) {
                                            this.isSecretUpdating = false;
                                            boolean zIsSecret = user.isSecret();
                                            User curUser = AccountProxyService.userService().getCurUser();
                                            if (curUser.isSecret() == zIsSecret) {
                                                return;
                                            }
                                            curUser.setSecret(zIsSecret);
                                            AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
                                            return;
                                        }
                                        switch (i) {
                                            case 7:
                                                this.isLocationUpdating = false;
                                                updateProfileCompletion(user.userProfileWeight, "location");
                                                String isoCountryCode = user.getIsoCountryCode();
                                                String country = user.getCountry();
                                                String province = user.getProvince();
                                                String cityName = user.getCityName();
                                                String district = user.getDistrict();
                                                boolean z = user.hideCity;
                                                User curUser2 = AccountProxyService.userService().getCurUser();
                                                curUser2.setIsoCountryCode(isoCountryCode);
                                                curUser2.setCountry(country);
                                                curUser2.setProvince(province);
                                                curUser2.setCityName(cityName);
                                                curUser2.setDistrict(district);
                                                curUser2.setHideCity(z);
                                                AccountProxyService.userService().updateCurUser(curUser2, "profile_edit");
                                                break;
                                            case 8:
                                                updateProfileCompletion(user.userProfileWeight, "school");
                                                this.isSchoolUpdating = false;
                                                break;
                                            case 9:
                                                this.isEnrollYearUpdating = false;
                                                break;
                                            case 10:
                                                this.isCoverUpdating = false;
                                                updateProfileCompletion(user.userProfileWeight, "cover");
                                                List<UrlModel> coverUrls = user.getCoverUrls();
                                                User curUser3 = AccountProxyService.userService().getCurUser();
                                                curUser3.setCoverUrls(coverUrls);
                                                AccountProxyService.userService().updateCurUser(curUser3, "profile_edit");
                                                break;
                                            case 11:
                                                this.isCoverUpdating = false;
                                                updateProfileCompletion(user.userProfileWeight, "cover");
                                                UserAwemeCover dynamicCover = user.getDynamicCover();
                                                User curUser4 = AccountProxyService.userService().getCurUser();
                                                curUser4.setDynamicCover(dynamicCover);
                                                AccountProxyService.userService().updateCurUser(curUser4, "profile_edit");
                                                break;
                                            case 12:
                                                HometownStruct hometownStruct = user.getHometownStruct();
                                                User curUser5 = AccountProxyService.userService().getCurUser();
                                                if (hometownStruct != null) {
                                                    curUser5.setHometownStruct(hometownStruct);
                                                    curUser5.setEnableChangeHometown(false);
                                                    AccountProxyService.userService().updateCurUser(curUser5, "profile_edit");
                                                }
                                                this.isHometownUpdating = false;
                                                break;
                                            case 13:
                                                int hometownVisible = user.getHometownVisible();
                                                User curUser6 = AccountProxyService.userService().getCurUser();
                                                curUser6.setHometownVisible(hometownVisible);
                                                AccountProxyService.userService().updateCurUser(curUser6, "profile_edit");
                                                this.isHometownShowStateUpdating = false;
                                                break;
                                            case 14:
                                                updateProfileCompletion(user.userProfileWeight, "school");
                                                String schoolName = user.getSchoolName();
                                                int schoolInfoShowRange = user.getSchoolInfoShowRange();
                                                int schoolAuth = user.getSchoolAuth();
                                                String schoolId = user.getSchoolId();
                                                User curUser7 = AccountProxyService.userService().getCurUser();
                                                curUser7.setSchoolName(schoolName);
                                                curUser7.setSchoolInfoShowRange(schoolInfoShowRange);
                                                curUser7.setSchoolAuth(schoolAuth);
                                                curUser7.setSchoolId(schoolId);
                                                AccountProxyService.userService().updateCurUser(curUser7, "profile_edit");
                                                this.isSchoolAuthing = false;
                                                break;
                                            default:
                                                switch (i) {
                                                    case 128:
                                                    case 131:
                                                    case 132:
                                                        this.isCardEntriesUpdating = false;
                                                        break;
                                                    case 129:
                                                        this.isChangingAvatarCategory = false;
                                                        C108N.LIZIZ(user);
                                                        break;
                                                    case 130:
                                                        this.isChangingAvatarCategory = false;
                                                        C108N.LIZIZ(user);
                                                        break;
                                                }
                                        }
                                        return;
                                    }
                                    this.isUserIdUpdating = false;
                                    updateProfileCompletion(user.userProfileWeight, "short_id");
                                    String uniqueId = user.getUniqueId();
                                    User curUser8 = AccountProxyService.userService().getCurUser();
                                    if (TextUtils.equals(curUser8.getUniqueId(), uniqueId)) {
                                        return;
                                    }
                                    curUser8.setUniqueId(uniqueId);
                                    AccountProxyService.userService().updateCurUser(curUser8, "profile_edit");
                                    return;
                                }
                                UrlModel avatarVideoUri = user.getAvatarVideoUri();
                                if (avatarVideoUri != null && avatarVideoUri.getUrlList() != null && avatarVideoUri.getUrlList().size() > 0) {
                                    AccountProxyService.userService().getCurUser().setAvatarUpdateReminder(false);
                                }
                                this.isUserQuerying = false;
                                AccountProxyService.userService().updateCurUser(user, "UserPresenter_updateLocalUserInfo");
                                return;
                            }
                            this.isAllowStatusUpdating = false;
                            int allowStatus = user.getAllowStatus();
                            User curUser9 = AccountProxyService.userService().getCurUser();
                            curUser9.setAllowStatus(allowStatus);
                            AccountProxyService.userService().updateCurUser(curUser9, "profile_edit");
                            return;
                        }
                        C539690KzM.LIZ.storeBoolean(C08RA.LIZ("complete_user_guide_has_modify_avatar"), true);
                        AccountProxyService.userService().getCurUser().setAvatarUpdateReminder(false);
                        updateProfileCompletion(user.userProfileWeight, "avatar");
                        this.isAvatarUpdating = false;
                        UrlModel avatarThumb = user.getAvatarThumb();
                        UrlModel avatarMedium = user.getAvatarMedium();
                        UrlModel avatarLarger = user.getAvatarLarger();
                        boolean zIsAvatarAuditing = user.isAvatarAuditing();
                        User curUser10 = AccountProxyService.userService().getCurUser();
                        curUser10.setAvatarAuditing(zIsAvatarAuditing);
                        if (curUser10.getAvatarThumb() != null && curUser10.getAvatarMedium() != null && curUser10.getAvatarLarger() != null && (avatarThumb == null || TextUtils.equals(curUser10.getAvatarThumb().getUri(), avatarThumb.getUri()) || avatarMedium == null || TextUtils.equals(curUser10.getAvatarMedium().getUri(), avatarMedium.getUri()) || avatarLarger == null || TextUtils.equals(curUser10.getAvatarLarger().getUri(), avatarLarger.getUri()))) {
                            return;
                        }
                        curUser10.setAvatarThumb(avatarThumb);
                        curUser10.setAvatarMedium(avatarMedium);
                        curUser10.setAvatarLarger(avatarLarger);
                        AccountProxyService.userService().updateCurUser(curUser10, "profile_edit");
                        return;
                    }
                    this.isBirthdayUpdating = false;
                    updateProfileCompletion(user.userProfileWeight, "birthday");
                    Integer userAge = user.getUserAge();
                    String birthday = user.getBirthday();
                    int birthdayHideLevel = user.getBirthdayHideLevel();
                    User curUser11 = AccountProxyService.userService().getCurUser();
                    if (TextUtils.equals(curUser11.getBirthday(), birthday) && birthdayHideLevel == curUser11.getBirthdayHideLevel()) {
                        return;
                    }
                    curUser11.setUserAge(userAge.intValue());
                    curUser11.setBirthday(birthday);
                    curUser11.setBirthdayHideLevel(birthdayHideLevel);
                    AccountProxyService.userService().updateCurUser(curUser11, "profile_edit");
                    return;
                }
                this.isSignatureUpdating = false;
                updateProfileCompletion(user.userProfileWeight, "signature");
                String signature = user.getSignature();
                List<TextExtraStruct> signatureExtraList = user.getSignatureExtraList();
                User curUser12 = AccountProxyService.userService().getCurUser();
                if (TextUtils.equals(curUser12.getSignature(), signature)) {
                    return;
                }
                curUser12.setSignature(signature);
                if (signatureExtraList != null && C10RI.LJJIIJZLJL(curUser12)) {
                    curUser12.setSignatureExtraList(signatureExtraList);
                } else {
                    curUser12.setSignatureExtraList(null);
                }
                AccountProxyService.userService().updateCurUser(curUser12, "profile_edit");
                return;
            }
            this.isGenderUpdating = false;
            updateProfileCompletion(user.userProfileWeight, "gender");
            int showGenderStrategy = user.getShowGenderStrategy();
            int gender = user.getGender();
            User curUser13 = AccountProxyService.userService().getCurUser();
            if (curUser13.getGender() == gender && curUser13.getShowGenderStrategy() == showGenderStrategy) {
                return;
            }
            curUser13.setGender(gender);
            curUser13.setShowGenderStrategy(showGenderStrategy);
            AccountProxyService.userService().updateCurUser(curUser13, "profile_edit");
            return;
        }
        boolean zNicknameUpdateReminder = user.nicknameUpdateReminder();
        if (!zNicknameUpdateReminder) {
            C539690KzM.LIZ.storeBoolean(C08RA.LIZ("complete_user_guide_has_modify_nickname["), true);
        }
        AccountProxyService.userService().getCurUser().setNicknameUpdateReminder(zNicknameUpdateReminder);
        this.isNickNameUpdating = false;
        updateProfileCompletion(user.userProfileWeight, "nickname");
        String nickname = user.getNickname();
        User curUser14 = AccountProxyService.userService().getCurUser();
        if (TextUtils.equals(curUser14.getNickname(), nickname)) {
            return;
        }
        curUser14.setNickname(nickname);
        AccountProxyService.userService().updateCurUser(curUser14, "profile_edit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$handleException$3(int i, String str, C821320W3r c821320W3r) {
        c821320W3r.LIZLLL = this.mSecretToValue;
        c821320W3r.LJ = i;
        c821320W3r.LJFF = str;
        return null;
    }

    public void updateVideoCover(String str, String str2, int i) {
        if (this.isCoverUpdating) {
            return;
        }
        this.isCoverUpdating = true;
        WeakHandler weakHandler = this.mHandler;
        int i2 = this.mPageFrom;
        HashMap map = new HashMap(2);
        map.put("cover_video_id", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("cover_item_id", str2);
        }
        map.put("cover_video_offset", String.valueOf(i));
        map.put("page_from", String.valueOf(i2));
        C108N.LJI(weakHandler, map, 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfirmDialog$0(Context context, DialogButtonStruct dialogButtonStruct, DialogInterface dialogInterface, int i) {
        SmartRouter.buildRoute(context, dialogButtonStruct.LIZIZ()).open();
        mobDialogButtonClick("know");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfirmDialog$1(Context context, DialogButtonStruct dialogButtonStruct, DialogInterface dialogInterface, int i) {
        SmartRouter.buildRoute(context, dialogButtonStruct.LIZIZ()).open();
        mobDialogButtonClick("cancel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfirmDialog$2(Context context, DialogButtonStruct dialogButtonStruct, DialogInterface dialogInterface, int i) {
        SmartRouter.buildRoute(context, dialogButtonStruct.LIZIZ()).open();
        mobDialogButtonClick("certification");
    }

    public void handleUserInfoUpdateResult(int i, User user, String str, boolean z, int i2) {
        if (i2 == 122) {
            PrivacyPermissionService.LIZIZ.LJJIFFI(C821330W3s.LIZ(1, "awe_privacy_settings_change_result", "private_account", new AObjectS327S0100000_38(this, 12)));
        }
        if (user == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleUpdateSuccess after update user, uid is ");
        sb.append(user.getUid());
        sb.append(", type is ");
        sb.append(i2);
        CrashlyticsWrapper.log(3, "UserPresenter", StringBuilderCache.release(sb));
        C108Q c108q = this.mView;
        if (c108q != null) {
            c108q.onUserInfoReviewResult(i, user, str, z, i2);
            if (!this.isAvatarUpdating && !this.isBirthdayUpdating && !this.isGenderUpdating && !this.isNickNameUpdating && !this.isSignatureUpdating && !this.isUserIdUpdating && !this.isUserQuerying && !this.isSecretUpdating && !this.isCoverUpdating) {
                this.mView.onAllUpdateFinish(true);
            }
        }
    }

    public void updateSchool(String str, String str2, String str3, int i, int i2) {
        if (this.isSchoolUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("school_name", str);
        map.put("college_name", str2);
        map.put("enroll_year", str3);
        map.put("education", String.valueOf(i));
        map.put("school_visible", String.valueOf(i2));
        map.put("page_from", String.valueOf(this.mPageFrom));
        C108N.LJI(this.mHandler, map, 8);
        this.isSchoolUpdating = true;
    }

    public void updateLocation(String str, String str2, String str3, String str4, String str5, List<Long> list, boolean z) {
        if (this.isLocationUpdating) {
            return;
        }
        HashMap map = new HashMap();
        map.put("iso_country_code", str);
        map.put("country", str2);
        map.put("province", str3);
        map.put("city", str4);
        if (list != null && list.size() > 0) {
            map.put("geoname_id_list", list.toString());
        }
        map.put("district", str5);
        map.put("hide_location", String.valueOf(z ? 1 : 0));
        map.put("page_from", String.valueOf(this.mPageFrom));
        C108N.LJI(this.mHandler, map, 7);
        this.isLocationUpdating = true;
    }
}
