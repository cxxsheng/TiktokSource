package com.ss.android.ugc.aweme.im.business.chat.feature.follow;

import X.C0FQE;
import X.C0MP8;
import X.C112N;
import X.C1717540ugf;
import X.C1719270ujS;
import X.C1720200ukx;
import X.C1723450uqC;
import X.C1726330uuq;
import X.C1726340uur;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748700vUv;
import X.C1750140vXF;
import X.C1847910y4w;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C1855640yHP;
import X.C1855750yHa;
import X.C1855830yHi;
import X.C1855860yHl;
import X.C1856120yIB;
import X.C1857810yKu;
import X.C1866710yZG;
import X.C1AK7;
import X.C568800MCl;
import X.InterfaceC1842370xw0;
import X.InterfaceC1851520yAl;
import X.InterfaceC559030LpS;
import Y.ACallableS129S0200000_36;
import Y.ACallableS423S0100000_36;
import Y.AConsumerS123S0100000_36;
import Y.AContinuationS316S0200000_36;
import Y.AContinuationS681S0100000_36;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.single.SingleChatListApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCFPassDismissFollowSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.FollowActionType;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.UserExtra;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS20S1110000_36;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class FollowTopBarLogic extends PriorityLogic<C1857810yKu> implements FollowTopBarApi, Observer<C1726340uur> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final SingleSessionInfo currentSessionInfo;
    public IMUser imUser;
    public final ReadOnlyProperty incentiveChatServiceLogic$delegate;
    public boolean isFromCommandShare;
    public final boolean isInHalfChatMode;
    public Disposable lastCloseFriendsDisposable;
    public boolean needRecordAndSendShowEvent;
    public final Observer<Object> observer;
    public boolean queryUserSuc;
    public String secUid;
    public String shareUserId;
    public MutableLiveData<Boolean> showServiceFollow;
    public final ReadOnlyProperty singleChatListApi$delegate;
    public String uid;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarApi
    public MutableLiveData<Boolean> canShowFollowBtn() {
        return this.showServiceFollow;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        refreshFollowBar();
    }

    private final IncentiveChatServiceLogic getIncentiveChatServiceLogic() {
        return (IncentiveChatServiceLogic) this.incentiveChatServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final SingleChatListApi getSingleChatListApi() {
        return (SingleChatListApi) this.singleChatListApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final boolean isInStrangeBox() {
        Conversation conversationLJII;
        if (!C1720200ukx.LJ || (conversationLJII = C1723450uqC.LIZ().LJII(this.currentSessionInfo.getConversationId())) == null) {
            return false;
        }
        return ConversationExtKt.LLJJIJI(conversationLJII);
    }

    private final boolean isInviteReceived() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        C1855830yHi value;
        IncentiveChatServiceLogic incentiveChatServiceLogic = getIncentiveChatServiceLogic();
        if (incentiveChatServiceLogic == null || (mutableLiveData = incentiveChatServiceLogic.f) == null || (value = mutableLiveData.getValue()) == null) {
            return false;
        }
        int i = value.LIZ;
        if (i != 1 && i != 2) {
            return false;
        }
        return true;
    }

    private final boolean isInviteReceivedV2() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        C1855830yHi value;
        IncentiveChatServiceLogic incentiveChatServiceLogic = getIncentiveChatServiceLogic();
        if (incentiveChatServiceLogic == null || (mutableLiveData = incentiveChatServiceLogic.f) == null || (value = mutableLiveData.getValue()) == null || value.LIZ != 1) {
            return false;
        }
        return true;
    }

    public final void changeToIncentiveUI() {
        IMUser iMUser = this.imUser;
        if (iMUser != null) {
            final boolean zIsIncentiveCase = isIncentiveCase(iMUser);
            int followerStatus = iMUser.getFollowerStatus();
            boolean z = true;
            if (followerStatus != 1) {
                z = false;
            }
            final String description = getDescription(z, zIsIncentiveCase);
            setState(new Function1<C1857810yKu, C1857810yKu>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic$changeToIncentiveUI$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ C1857810yKu invoke(C1857810yKu c1857810yKu) {
                    C1857810yKu setState = c1857810yKu;
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    String str = description;
                    if (str == null) {
                        str = "";
                    }
                    return C1857810yKu.LIZIZ(setState, false, 0, 0, str, zIsIncentiveCase, 7);
                }
            });
        }
    }

    public final void clickClose() {
        IMUser iMUser = this.imUser;
        if (iMUser != null) {
            ImTask.callInBackground("FollowTopBarLogic_clickClose", new ACallableS129S0200000_36(this, iMUser, 2)).continueWith(new AContinuationS681S0100000_36(this, 1), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        if (showServiceIdentityFollow()) {
            this.showServiceFollow.postValue(Boolean.FALSE);
        }
        postState(AFLambdaS394S0000000_36.get$arr$(44));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FollowTopBarLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FollowTopBarLogic.class, "incentiveChatServiceLogic", "getIncentiveChatServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/IncentiveChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FollowTopBarLogic.class, "singleChatListApi", "getSingleChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/single/SingleChatListApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final String getRecDescription() {
        RecommendTemplateStruct recommendTemplate;
        String recommendReason;
        if (this.imUser == null) {
            return "";
        }
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        IMUser iMUser = this.imUser;
        RecommendReasonData recommendReasonData = null;
        if (iMUser != null) {
            recommendTemplate = iMUser.getRecommendTemplate();
        } else {
            recommendTemplate = null;
        }
        IMUser iMUser2 = this.imUser;
        if (iMUser2 != null) {
            recommendReason = iMUser2.getRecommendReason();
        } else {
            recommendReason = null;
        }
        IMUser iMUser3 = this.imUser;
        if (iMUser3 != null) {
            recommendReasonData = iMUser3.getRecommendReasonData();
        }
        IMUser.Companion companion = IMUser.Companion;
        IMUser iMUser4 = this.imUser;
        companion.getClass();
        return friends.LJIILL(recommendTemplate, recommendReason, recommendReasonData, IMUser.Companion.LIZLLL(iMUser4));
    }

    private final boolean showServiceIdentityFollow() {
        List<Long> singleChatFromRoleIds = this.currentSessionInfo.getSingleChatFromRoleIds();
        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
        if (!C1750140vXF.LIZJ(singleChatFromRoleIds) || (C1717540ugf.LIZ() == 2 && C1748700vUv.LJIJJLI(singleChatFromRoleIds) && !C1748700vUv.LJIJJ(singleChatFromRoleIds))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        if (((Boolean) IMCFPassDismissFollowSetting.LIZ.getValue()).booleanValue()) {
            Disposable disposable = this.lastCloseFriendsDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            this.lastCloseFriendsDisposable = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        if (showServiceIdentityFollow()) {
            this.showServiceFollow.postValue(Boolean.TRUE);
            if (getSingleChatListApi().checkIdentityFirstScreenShow()) {
                postState(AFLambdaS394S0000000_36.get$arr$(45));
                return;
            } else {
                postState(AFLambdaS394S0000000_36.get$arr$(46));
                return;
            }
        }
        postState(AFLambdaS394S0000000_36.get$arr$(47));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarApi
    public void refreshFollowBar() {
        if (!this.queryUserSuc) {
            IMLog iMLog = IMLog.LIZ;
            requestToHide();
            return;
        }
        IMUser fromUser = this.currentSessionInfo.getFromUser();
        if (fromUser != null) {
            if (!isFollowBarCanShow(fromUser, true)) {
                IMLog iMLog2 = IMLog.LIZ;
                requestToHide();
            } else {
                ImTask.callInBackground("FollowTopBarLogic_refreshFollowBar", new ACallableS423S0100000_36(fromUser, 3)).continueWith(new AContinuationS316S0200000_36(this, fromUser, 0), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public final void followBarShow() {
        String str;
        if (this.needRecordAndSendShowEvent && this.imUser != null) {
            new C1854550yFe();
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            String str2 = this.uid;
            IMUser iMUser = this.imUser;
            Intrinsics.checkNotNull(iMUser);
            boolean zIsUserUnFollowFamiliar = iMUser.isUserUnFollowFamiliar();
            HashMap map = new HashMap();
            map.put("enter_from", "chat");
            map.put("from_user_id", strLIZ);
            map.put("to_user_id", str2);
            if (zIsUserUnFollowFamiliar) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_familiar", str);
            C1866710yZG.LJFF("show_follow_button_bar", map);
            this.needRecordAndSendShowEvent = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void clickFollow() {
        FollowActionType followActionType;
        Boolean boolValueOf;
        String string;
        IMUser iMUser = this.imUser;
        if (iMUser == null) {
            return;
        }
        if (iMUser.getFollowerStatus() == 1) {
            followActionType = FollowActionType.FOLLOW_BACK_ACTION;
        } else {
            followActionType = FollowActionType.FOLLOW_ACTION;
        }
        int value = followActionType.getValue();
        if (this.isFromCommandShare) {
            boolValueOf = null;
        } else {
            IMUser iMUser2 = this.imUser;
            Intrinsics.checkNotNull(iMUser2);
            boolValueOf = Boolean.valueOf(iMUser2.isUserUnFollowFamiliar());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1857810yKu c1857810yKu = (C1857810yKu) getState();
        if (c1857810yKu != null && c1857810yKu.f) {
            String str = "0";
            linkedHashMap.put("is_outside_reflux", "0");
            IMUser iMUser3 = this.imUser;
            if (iMUser3 != null && (string = Integer.valueOf(iMUser3.getFollowStatus()).toString()) != null) {
                str = string;
            }
            linkedHashMap.put("follow_type", str);
        }
        new C1854550yFe();
        C1854550yFe.LJIJJLI(this.uid, value, boolValueOf, this.currentSessionInfo, "follow_button", linkedHashMap);
        C1857810yKu c1857810yKu2 = (C1857810yKu) getState();
        if (c1857810yKu2 != null && c1857810yKu2.f) {
            logIncentiveTopBarEvent("click", "follow_and_open");
        }
        setState(new ALambdaS920S0100000_36(this, 105));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C0MP8 followRelation = platformAbility.getFollowRelation();
        String str2 = this.uid;
        String str3 = this.secUid;
        platformAbility.getRelation().LJJIII();
        platformAbility.getRelation().LJJLIIIJLLLLLLLZ();
        platformAbility.getRelation().LJJIIJ();
        platformAbility.getRelation().LJJJIL();
        followRelation.LJ(str2, str3, 27, 8, 0, false, 237, new C112N() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic.clickFollow.2
            @Override // X.C112N
            public final void onFollowSuccess(FollowStatus followStatus) {
                if (followStatus == null) {
                    return;
                }
                IMLog.i("IMFollowStatusTrace", "onFollowSuccess from followStatusBar");
                FollowTopBarLogic.this.setState(new ALambdaS920S0100000_36(followStatus, 107)).LIZ(new ALambdaS973S0100000_36(FollowTopBarLogic.this, 7));
                EventBus.getDefault().post(new C1719270ujS(FollowTopBarLogic.this.uid));
                if (followStatus.getFollowStatus() == 4) {
                    IMUser iMUser4 = FollowTopBarLogic.this.imUser;
                    if (iMUser4 != null) {
                        iMUser4.setFollowStatus(4);
                    }
                } else {
                    IMUser iMUser5 = FollowTopBarLogic.this.imUser;
                    if (iMUser5 != null) {
                        iMUser5.setFollowStatus(1);
                    }
                }
                IMUser iMUser6 = FollowTopBarLogic.this.imUser;
                if (iMUser6 != null) {
                    IMUser.Companion.getClass();
                    IMUser.Companion.LIZ(iMUser6);
                    EventBus.getDefault().post(new C1856120yIB(iMUser6));
                }
                IMUser iMUser7 = FollowTopBarLogic.this.imUser;
                if (iMUser7 != null && iMUser7.getFollowStatus() == 2) {
                    FollowTopBarLogic.this.approveInvite(followStatus);
                }
            }

            @Override // X.C112N
            public final void onFollowFailed(Exception exc) throws JSONException {
                Context context = (Context) FollowTopBarLogic.this.getInjectionAware().get(Context.class, null);
                String string2 = context.getString(R.string.__res_0x7f113eeb);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                if (!platformAbility2.getNetwork().LJIIJJI(context)) {
                    string2 = context.getString(R.string.network_unavailable);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                if (platformAbility2.getLegacy().LJJJJI(exc) instanceof ApiServerException) {
                    platformAbility2.getLegacy().LJJIIJZLJL(context, exc, R.string.__res_0x7f114be8);
                } else {
                    C1745020vOz.LJIIIIZZ(context, string2, 0, 12);
                }
                FollowTopBarLogic followTopBarLogic = FollowTopBarLogic.this;
                followTopBarLogic.setState(new ALambdaS920S0100000_36(followTopBarLogic, 106));
                if (exc != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("service", "follow_failed");
                        jSONObject.put("error", exc.toString());
                        MonitorUtils.monitorCommonLog("im_event", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fo.FollowTopBarLogic$clickFollow$2", "onFollowFailed", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        Disposable disposableLJIJJLI;
        MutableLiveData<C1855830yHi> mutableLiveData;
        C1AK7<IMUser> c1ak7LJIJ;
        super.onCreate();
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS173S0100000_36((Function1) new ALambdaS920S0100000_36(this, 108), 15));
        }
        IncentiveChatServiceLogic incentiveChatServiceLogic = getIncentiveChatServiceLogic();
        if (incentiveChatServiceLogic != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.observer);
        }
        if (((Boolean) IMCFPassDismissFollowSetting.LIZ.getValue()).booleanValue()) {
            Disposable disposable = this.lastCloseFriendsDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            String singleChatFromUserId = this.currentSessionInfo.getSingleChatFromUserId();
            LifecycleOwner owner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (singleChatFromUserId == null) {
                disposableLJIJJLI = null;
            } else {
                disposableLJIJJLI = PlatformAbility.LIZIZ.getFriends().LJIJJLI(singleChatFromUserId, owner, this);
            }
            this.lastCloseFriendsDisposable = disposableLJIJJLI;
        }
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        c1855070yGU.LJI().LJJIIZI(false).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.observer);
        c1855070yGU.LJI().LJIIJJI(this.currentSessionInfo.getConversationId()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.observer);
    }

    private final boolean isCurBOrToB(IMUser iMUser) {
        if (C1720200ukx.LJ) {
            return C1847910y4w.LIZIZ(iMUser);
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(C1726340uur c1726340uur) {
        if (c1726340uur != null && C1726330uuq.LIZ(c1726340uur)) {
            requestToHide();
        }
    }

    public final String getUserGender(int i) {
        int i2;
        if (i != 1) {
            if (i != 2) {
                i2 = R.string.__res_0x7f113ff4;
            } else {
                i2 = R.string.__res_0x7f113ff6;
            }
        } else {
            i2 = R.string.__res_0x7f113ffa;
        }
        return C1740710vI2.LIZJ().getResources().getString(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.incentiveChatServiceLogic$delegate = getInjectionAware().LJI(this, IncentiveChatServiceLogic.class, null);
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.currentSessionInfo = (SingleSessionInfo) obj;
        this.observer = new AObjectS173S0100000_36(this, 14);
        this.singleChatListApi$delegate = getInjectionAware().LJIIIZ(this, SingleChatListApi.class, null);
        this.needRecordAndSendShowEvent = true;
        this.uid = "";
        this.secUid = "";
        this.showServiceFollow = new MutableLiveData<>();
    }

    public final void showFollowBar(IMUser iMUser) {
        boolean z;
        if (iMUser != null) {
            boolean z2 = false;
            if (this.currentSessionInfo.getEnterFrom() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.isFromCommandShare = z;
            this.imUser = iMUser;
            this.shareUserId = this.currentSessionInfo.getShareUserId();
            boolean zIsIncentiveCase = isIncentiveCase(iMUser);
            String uid = iMUser.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            this.uid = uid;
            String secUid = iMUser.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            this.secUid = str;
            if (iMUser.getFollowerStatus() == 1) {
                z2 = true;
            }
            setState(new ALambdaS20S1110000_36(this, getDescription(z2, zIsIncentiveCase), zIsIncentiveCase, 0)).LIZ(new ALambdaS973S0100000_36(this, 8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isIncentiveCase(IMUser iMUser) {
        boolean z;
        C1855750yHa c1855750yHa;
        C1855750yHa c1855750yHa2;
        ChatRelation chatRelation;
        if (!Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJIILL(), Boolean.TRUE)) {
            return false;
        }
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        C1855180yGf c1855180yGfLJIL = c1855070yGU.LJI().LJIL(false, false);
        if (c1855180yGfLJIL != null && c1855180yGfLJIL.LJII()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (iMUser.getFollowerStatus() != 1 || iMUser.getFollowStatus() == 2 || !isInviteReceivedV2() || (chatRelation = (ChatRelation) c1855070yGU.LJI().LJJIIJ(this.currentSessionInfo.getConversationId(), false).getValue()) == null) {
                return false;
            }
            if (C1855640yHP.LJFF(chatRelation)) {
                C1855750yHa c1855750yHa3 = (C1855750yHa) c1855070yGU.LJI().LJIIJJI(this.currentSessionInfo.getConversationId()).getValue();
                if (c1855750yHa3 == null || c1855750yHa3.LIZJ()) {
                    return true;
                }
            } else {
                C1855750yHa c1855750yHa4 = (C1855750yHa) c1855070yGU.LJI().LJJIIZI(false).getValue();
                if (c1855750yHa4 != null && c1855750yHa4.LIZJ()) {
                    return true;
                }
            }
            return false;
        }
        if (iMUser.getFollowerStatus() != 1 || iMUser.getFollowStatus() == 2 || !isInviteReceived() || (c1855750yHa = (C1855750yHa) c1855070yGU.LJI().LJJIIZI(false).getValue()) == null || !c1855750yHa.LIZJ() || (c1855750yHa2 = (C1855750yHa) c1855070yGU.LJI().LJIIJJI(this.currentSessionInfo.getConversationId()).getValue()) == null || !c1855750yHa2.LIZJ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void approveInvite(FollowStatus followStatus) {
        RelationIdentity relationIdentity;
        String curUserId;
        String str;
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        List<RelationIdentity> identityList;
        Object next;
        String uid;
        ChatRelation chatRelation = (ChatRelation) C1855070yGU.LIZIZ.LJI().LJJIIJ(this.currentSessionInfo.getConversationId(), false).getValue();
        if (chatRelation != null && (identityList = chatRelation.getIdentityList()) != null) {
            Iterator<T> it = identityList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String identityId = ((RelationIdentity) next).getIdentityId();
                    IMUser iMUser = this.imUser;
                    if (iMUser != null) {
                        uid = iMUser.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(identityId, uid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            relationIdentity = (RelationIdentity) next;
        } else {
            relationIdentity = null;
        }
        C1857810yKu c1857810yKu = (C1857810yKu) getState();
        if (c1857810yKu != null && c1857810yKu.f && chatRelation != null && chatRelation.getRelationStatus() == 1 && relationIdentity != null && relationIdentity.getInteractionType() == 2) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
                DuxToast.showToast(C1740710vI2.LIZJ(), "当前无网络，请稍后重试", (Drawable) null);
                return;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.currentSessionInfo.getConversationId());
            if (conversationLJII == null) {
                return;
            }
            if (Intrinsics.areEqual(platformAbility.getAccount().getCurUserId(), chatRelation.getInviterIdentityId())) {
                curUserId = this.uid;
                str = "inviter_follow_accept_banner";
            } else {
                curUserId = platformAbility.getAccount().getCurUserId();
                str = "invitee_follow_accept_banner";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1842370xw0 gold = platformAbility.getGold();
            String inviterIdentityId = chatRelation.getInviterIdentityId();
            String relationId = chatRelation.getRelationId();
            String strValueOf = String.valueOf(conversationLJII.getConversationShortId());
            C1855860yHl c1855860yHl = IncentiveChatServiceLogic.g;
            Integer numValueOf = Integer.valueOf(followStatus.getFollowStatus());
            c1855860yHl.getClass();
            Observable observableLJIILIIL = gold.LJIILIIL(inviterIdentityId, curUserId, relationId, Integer.valueOf(C1855860yHl.LIZJ(numValueOf)), strValueOf, str);
            if (observableLJIILIIL != null && (observableObserveOn = observableLJIILIIL.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
                observableSubscribeOn.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS34S0000100_36(jCurrentTimeMillis, 1), 10), new AConsumerS123S0100000_36((Function1) new ALambdaS34S0000100_36(jCurrentTimeMillis, 2), 10));
            }
        }
    }

    private final String getDescription(boolean z, boolean z2) {
        if (this.currentSessionInfo.getBackFlowInfo() != null) {
            return getDefaultDescription(z, true);
        }
        if (z2) {
            String strLJIIJ = IncentiveChatEntranceSetting.LIZ().LJIIJ();
            if (strLJIIJ == null) {
                String string = C1740710vI2.LIZIZ().getString(R.string.__res_0x7f1142b6);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            return strLJIIJ;
        }
        String recDescription = getRecDescription();
        if (TextUtils.isEmpty(recDescription)) {
            return getDefaultDescription(z, false);
        }
        return recDescription;
    }

    private final String getDefaultDescription(boolean z, boolean z2) {
        int i;
        int gender;
        if (z) {
            i = R.string.__res_0x7f113ff8;
        } else if (z2) {
            i = R.string.__res_0x7f113ff7;
        } else {
            i = R.string.__res_0x7f113ff9;
        }
        IMUser iMUser = this.imUser;
        if (iMUser != null) {
            Intrinsics.checkNotNull(iMUser);
            gender = iMUser.getGender();
        } else {
            gender = 0;
        }
        String string = C1740710vI2.LIZIZ().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{getUserGender(gender)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void logIncentiveTopBarEvent(String action, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(action, "action");
        ChatRelation chatRelation = (ChatRelation) C1855070yGU.LIZIZ.LJI().LJJIIJ(this.currentSessionInfo.getConversationId(), false).getValue();
        if (chatRelation == null) {
            return;
        }
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        if (Intrinsics.areEqual(curUserId, chatRelation.getInviterIdentityId())) {
            curUserId = this.uid;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (this.currentSessionInfo.isGroupChat()) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("from_user_id", chatRelation.getInviterIdentityId());
        c1849320y7D.LJJIFFI("to_user_id", curUserId);
        c1849320y7D.LJJIFFI("conversation_id", this.currentSessionInfo.getConversationId());
        c1849320y7D.LJJIFFI("event_type", action);
        c1849320y7D.LJJIFFI("click_location", str);
        C1866710yZG.LJFF("invite_chat_accept_notice", c1849320y7D.builder());
    }

    private final boolean isFollowBarCanShow(IMUser iMUser, boolean z) {
        String uid;
        String secUid;
        if (iMUser == null) {
            return false;
        }
        if (isCurBOrToB(iMUser)) {
            IMLog.i("Follow bar is curB or toB");
            return false;
        }
        if (isInStrangeBox()) {
            IMLog.i("Follow bar in strangerbox");
            return false;
        }
        if (iMUser.getFollowStatus() != 0 || iMUser.isBlock() || !this.queryUserSuc || C568800MCl.LJI(iMUser) || ((!IMExtensionsKt.isNonNullOrEmpty(iMUser.getUniqueId()) && !IMExtensionsKt.isNonNullOrEmpty(iMUser.getShortId())) || ((((uid = iMUser.getUid()) == null || uid.length() == 0) && ((secUid = iMUser.getSecUid()) == null || secUid.length() == 0)) || ((!z && UserExtra.isDisableShowFollowBar(iMUser.getUid())) || !PrivateConfigManager.LJIILL(this.currentSessionInfo) || this.currentSessionInfo.getSelectMsgType() == 1 || (this.isInHalfChatMode && this.currentSessionInfo.getBackFlowInfo() == null))))) {
            return false;
        }
        return true;
    }
}
