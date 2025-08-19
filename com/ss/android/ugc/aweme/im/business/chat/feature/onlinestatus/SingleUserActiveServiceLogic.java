package com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus;

import X.C0MPA;
import X.C1723450uqC;
import X.C1724890usW;
import X.C1733480v6N;
import X.C1736770vBg;
import X.C1750140vXF;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1856120yIB;
import X.C20437114rG;
import X.C2336408yt;
import X.C568800MCl;
import X.InterfaceC1728110uxi;
import X.InterfaceC1854380yFN;
import X.InterfaceC530330KkG;
import X.InterfaceC557060LmH;
import Y.AObjectS171S0100000_34;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.SingleTitleLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveFetchHeartbeatChannel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class SingleUserActiveServiceLogic extends RipsServiceLogic implements InterfaceC1854380yFN, InterfaceC530330KkG {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10469m;
    public ActiveFetchHeartbeatChannel c;
    public NextLiveData<Integer> d;
    public AObjectS171S0100000_34 e;
    public final SessionInfo f;
    public final SingleSessionInfo g;
    public boolean h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public Job l;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        super.onCreateOpt();
        LJIJJ();
    }

    public final SingleTitleLogicApi LJIJ() {
        return (SingleTitleLogicApi) this.j.getValue(this, f10469m[1]);
    }

    public final AbsUserInfoServiceLogic LJIJI() {
        return (AbsUserInfoServiceLogic) this.i.getValue(this, f10469m[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.c;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        if (!this.h) {
            ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.c;
            if (activeFetchHeartbeatChannel != null) {
                activeFetchHeartbeatChannel.LIZLLL();
            }
            LJIILLIIL(this.g.getFromUser(), false);
        }
        this.h = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleUserActiveServiceLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleUserActiveServiceLogic.class, "singleTitleLogicApi", "getSingleTitleLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/SingleTitleLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleUserActiveServiceLogic.class, "titleApi", "getTitleApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f10469m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final String LJIIZILJ() {
        Object obj = getInjectionAware().get(LifecycleOwner.class, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UserActiveFetchScene.CHAT_PULL.getValue());
        sb.append(obj.hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        NextLiveData<Integer> nextLiveData;
        super.onDestroy();
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.c;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(true);
        }
        this.c = null;
        AObjectS171S0100000_34 aObjectS171S0100000_34 = this.e;
        if (aObjectS171S0100000_34 != null && (nextLiveData = this.d) != null) {
            nextLiveData.removeObserver(aObjectS171S0100000_34);
        }
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJJIIJZLJL(LJIIZILJ());
        EventBusWrapper.unregister(this);
    }

    public final void LJIJJ() {
        this.d = C1754270vdu.LJI().LJJIL((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), (Fragment) getInjectionAware().get(Fragment.class, null), this.f.getLoadingByFragmentInFullScreen());
        this.e = new AObjectS171S0100000_34(this, 44);
        if (this.f.getLoadingByFragmentInFullScreen()) {
            NextLiveData<Integer> nextLiveData = this.d;
            if (nextLiveData != null) {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
                AObjectS171S0100000_34 aObjectS171S0100000_34 = this.e;
                Intrinsics.checkNotNull(aObjectS171S0100000_34);
                nextLiveData.observe(lifecycleOwner, aObjectS171S0100000_34);
                return;
            }
            return;
        }
        ComponentActivity componentActivity = (ComponentActivity) getInjectionAware().get(FragmentActivity.class, null);
        NextLiveData<Integer> nextLiveData2 = this.d;
        if (nextLiveData2 == null) {
            return;
        }
        AObjectS171S0100000_34 aObjectS171S0100000_342 = this.e;
        Intrinsics.checkNotNull(aObjectS171S0100000_342);
        nextLiveData2.observe(componentActivity, aObjectS171S0100000_342);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void doLogicAfterFirstFrame() {
        LJIJI().LJIIZILJ().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2336408yt(new ALambdaS918S0100000_34(this, 380)));
        LJIJI().LJIJ().LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 381), 43));
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJJIIJ(LJIIZILJ(), this);
        EventBusWrapper.register(this);
        LJIJJLI(this.g.getFromUser());
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        LJIJJ();
        LJIJI().LJIIZILJ().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2336408yt(new ALambdaS918S0100000_34(this, 382)));
        LJIJI().LJIJ().LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 383), 43));
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJJIIJ(LJIIZILJ(), this);
        EventBusWrapper.register(this);
        LJIJJLI(this.g.getFromUser());
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public final void onUserFollowEvent(C1856120yIB c1856120yIB) {
        if (c1856120yIB != null) {
            LJIILLIIL(c1856120yIB.LIZ, true);
        }
    }

    @Override // X.InterfaceC1854380yFN
    public final void ML(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleUserActiveServiceLogic onUserActiveStatusFetchError: ");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleUserActiveServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.f = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.g = (SingleSessionInfo) sessionInfo;
        this.h = true;
        this.i = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
        this.j = getInjectionAware().LJIIIZ(this, SingleTitleLogicApi.class, null);
        this.k = getInjectionAware().LJI(this, TitleLogicApi.class, null);
    }

    public final void LJIJJLI(IMUser iMUser) {
        if (iMUser == null) {
            return;
        }
        String uid = iMUser.getUid();
        if (ActiveStatusAccurateHelper.LIZIZ("chat_room") && uid != null && uid.length() != 0) {
            if (!UserActiveStatusManager.LJIL() || !ActiveStatusAccurateHelper.LIZ(iMUser) || C568800MCl.LJI(iMUser)) {
                IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startReportShowUITask not report, user.followStatus=");
                sb.append(iMUser.getFollowStatus());
                sb.append(",user.isEnterprise=");
                sb.append(iMUser.isEnterprise());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new SingleUserActiveServiceLogic$startReportAccurateTask$1(this, uid, null), 3, null);
        }
    }

    @Override // X.InterfaceC1854380yFN
    public final void bF(C1733480v6N fetchedResult) {
        String secUid;
        String secUid2;
        List<Long> roleIds;
        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleUserActiveServiceLogic, onUserActiveStatusFetched: ");
        sb.append(fetchedResult.LIZ);
        sb.append(", ");
        IMUser fromUser = this.g.getFromUser();
        if (fromUser != null) {
            secUid = fromUser.getSecUid();
        } else {
            secUid = null;
        }
        sb.append(secUid);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        IMUser fromUser2 = this.g.getFromUser();
        if (fromUser2 != null && (secUid2 = fromUser2.getSecUid()) != null) {
            IMUser fromUser3 = this.g.getFromUser();
            if (fromUser3 != null && fromUser3.getFollowStatus() == 2) {
                Long l = fetchedResult.LIZ.get(secUid2);
                if (l != null) {
                    LJIJ().updateTitleActiveStatus(l, true);
                    return;
                }
                return;
            }
            IMUser fromUser4 = this.g.getFromUser();
            if (fromUser4 != null && fromUser4.isBlocked()) {
                LJIJ().updateTitleActiveStatus(null, true);
                return;
            }
            Long l2 = fetchedResult.LIZJ.get(secUid2);
            if (l2 == null) {
                return;
            }
            if (l2.longValue() > 0 && !C1754050vdY.LJ().LIZ.getBoolean("key_enterprise_not_friend_active_notice", false) && !IMUserExtKt.LJ(this.g.getFromUser())) {
                C1750140vXF c1750140vXF = C1750140vXF.LIZ;
                IMUser fromUser5 = this.g.getFromUser();
                if (fromUser5 != null) {
                    roleIds = fromUser5.getRoleIds();
                } else {
                    roleIds = null;
                }
                if (!C1750140vXF.LIZJ(roleIds)) {
                    SystemContent systemContent = new SystemContent();
                    systemContent.setType(141);
                    systemContent.setTips("此在线状态仅说明企业号已开启在线接待状态，你的在线状态（若开启）仍仅可对互关朋友可见，请放心沟通");
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f.getConversationId());
                    if (conversationLJII != null) {
                        InterfaceC557060LmH.LIZ.getClass();
                        C0MPA.LIZ();
                        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                        builderLIZ.conversation(conversationLJII);
                        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                        builderLIZ.msgType(1);
                        Message messageBuild = builderLIZ.build();
                        messageBuild.setMsgStatus(5);
                        messageBuild.putLocalCache(-1, Boolean.TRUE);
                        C1736770vBg.LIZ(messageBuild, null, null, null);
                    }
                    C1754050vdY.LJ().LIZ.storeBoolean("key_enterprise_not_friend_active_notice", true);
                }
            }
            LJIJ().updateTitleActiveStatus(l2, true);
        }
    }

    @Override // X.InterfaceC530330KkG
    public final void eH0(UserActiveFetchScene scene, Set<String> updateKeyList) throws JSONException {
        String secUid;
        String secUid2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(updateKeyList, "updateKeyList");
        IMUser fromUser = this.g.getFromUser();
        if (fromUser != null) {
            secUid = fromUser.getSecUid();
        } else {
            secUid = null;
        }
        if (CollectionsKt___CollectionsKt.contains(updateKeyList, secUid) || scene == UserActiveFetchScene.LOCAL_CONFIG_CHANGE) {
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("active status update: ");
            IMUser fromUser2 = this.g.getFromUser();
            if (fromUser2 != null) {
                secUid2 = fromUser2.getSecUid();
            } else {
                secUid2 = null;
            }
            sb.append(secUid2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            AObjectS171S0100000_34 aObjectS171S0100000_34 = this.e;
            if (aObjectS171S0100000_34 != null) {
                aObjectS171S0100000_34.onChanged(1);
            }
        }
    }

    public final void LJIILLIIL(IMUser iMUser, boolean z) {
        Integer numValueOf;
        String secUid;
        String secUid2;
        if (!C568800MCl.LJ()) {
            CrashlyticsWrapper.log("SingleUserActiveServiceLogic fetchUserActiveStatus config disabled by OnlineStatusClose or not login");
            LJIJ().updateTitleActiveStatus(null, true);
            return;
        }
        if (UserActiveStatusManager.LJIL() || (iMUser != null && iMUser.isEnterprise())) {
            ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.c;
            if (activeFetchHeartbeatChannel != null) {
                activeFetchHeartbeatChannel.LJI(true);
            }
            this.c = null;
            if (iMUser != null && !iMUser.isBlocked() && ((iMUser.getFollowStatus() == 2 || iMUser.isEnterprise()) && (secUid2 = iMUser.getSecUid()) != null && secUid2.length() != 0 && !C568800MCl.LJI(iMUser))) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                String secUid3 = iMUser.getSecUid();
                if (secUid3 == null) {
                    secUid3 = "";
                }
                linkedHashSet.add(new C1724890usW(IMEnum.ConversationType.SINGLE_CHAT, secUid3, iMUser.getFollowStatus()));
                this.c = UserActiveStatusManager.LJFF(UserActiveFetchScene.CHAT_PULL, linkedHashSet, this, true, z);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SingleUserActiveServiceLogic fetchUserActiveStatus user invalid: ");
            if (iMUser != null) {
                numValueOf = Integer.valueOf(iMUser.getFollowStatus());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", ");
            if (iMUser != null) {
                secUid = iMUser.getSecUid();
            } else {
                secUid = null;
            }
            sb.append(secUid);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            LJIJ().updateTitleActiveStatus(null, true);
            return;
        }
        CrashlyticsWrapper.log("SingleUserActiveServiceLogic fetchUserActiveStatus config disabled or user not enterprise");
        LJIJ().updateTitleActiveStatus(null, true);
    }
}
