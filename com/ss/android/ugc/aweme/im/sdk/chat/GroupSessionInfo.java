package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C0FF8;
import X.C0FQE;
import X.C1400460mRF;
import X.C1717440ugV;
import X.C1838840xqJ;
import X.C397250Fb6;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class GroupSessionInfo extends SessionInfo {
    public static final C1717440ugV Companion = new Object() { // from class: X.0ugV
    };
    public transient MutableLiveData<List<Long>> a;
    public transient C1400460mRF b;
    public CheckMsgInfo groupCheckMessage;
    public List<String> groupManagerOrOwnerList;
    public boolean hasUnLockGroupSettingManage;
    public long infoOtherReturnTime;
    public boolean isGroupOwnerAndCreator;
    public boolean isInValid;
    public boolean isUpdate;
    public boolean ownerIsCreator;
    public boolean reachCommodityShareFreq;
    public boolean reachCouponShareFreq;
    public boolean showCommodityShareEntrance;
    public boolean showCouponEntrance;
    public boolean showWindowShareEntrance;
    public int groupRole = -1;
    public String groupType = LiveAudienceAvatarConfig.DEFAULT;
    public long groupOwnerId = -1;
    public String groupOwnerSecId = "";

    public static /* synthetic */ void getGroupType$annotations() {
    }

    public final CheckMsgInfo getGroupCheckMessage() {
        return this.groupCheckMessage;
    }

    public final MutableLiveData<IMUser> getGroupOwner() {
        return this.b;
    }

    public final long getGroupOwnerId() {
        return this.groupOwnerId;
    }

    public final String getGroupOwnerSecId() {
        return this.groupOwnerSecId;
    }

    public final int getGroupRole() {
        return this.groupRole;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final boolean getHasUnLockGroupSettingManage() {
        return this.hasUnLockGroupSettingManage;
    }

    public final long getInfoOtherReturnTime() {
        return this.infoOtherReturnTime;
    }

    public final List<String> getManagerOrOwnerList() {
        return this.groupManagerOrOwnerList;
    }

    public final boolean getReachCommodityShareFreq() {
        return this.reachCommodityShareFreq;
    }

    public final boolean getReachCouponShareFreq() {
        return this.reachCouponShareFreq;
    }

    public final MutableLiveData<List<Long>> getRoleChange() {
        return this.a;
    }

    public final boolean getShowCouponEntrance() {
        return this.showCouponEntrance;
    }

    public final boolean isGroupOwnerAndCreator() {
        return this.isGroupOwnerAndCreator;
    }

    public final boolean isInValid() {
        return this.isInValid;
    }

    public final boolean isUpdate() {
        return this.isUpdate;
    }

    public final boolean ownerIsCreator() {
        return this.ownerIsCreator;
    }

    public final boolean getShowWindowShareEntrance() {
        if (this.showWindowShareEntrance && DefaultFlavorService.LIZIZ().LJJIII()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public void initTransientFields() {
        super.initTransientFields();
        Companion.getClass();
        this.a = new MutableLiveData<>();
        this.b = new C1400460mRF();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(" \n groupType: ");
        sb.append(this.groupType);
        sb.append(" \n");
        return StringBuilderCache.release(sb);
    }

    public GroupSessionInfo() {
        Companion.getClass();
        this.a = new MutableLiveData<>();
        this.b = new C1400460mRF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public final boolean getShowCommodityShareEntrance() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(this.showCommodityShareEntrance);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public final void setGroupCheckMessage(CheckMsgInfo checkMsgInfo) {
        this.groupCheckMessage = checkMsgInfo;
    }

    public final void setInfoOtherReturnTime(long j) {
        this.infoOtherReturnTime = j;
    }

    public final void setReachCommodityShareFreq(boolean z) {
        this.reachCommodityShareFreq = z;
    }

    public final void setReachCouponShareFreq(boolean z) {
        this.reachCouponShareFreq = z;
    }

    public final void setShowCommodityShareEntrance(boolean z) {
        this.showCommodityShareEntrance = z;
    }

    public final void setShowCouponEntrance(boolean z) {
        this.showCouponEntrance = z;
    }

    public final void setShowWindowShareEntrance(boolean z) {
        this.showWindowShareEntrance = z;
    }

    public final void setUpdate(boolean z) {
        this.isUpdate = z;
    }

    public final void LIZ(List<? extends IMMember> list) {
        List<String> list2;
        List<String> list3 = this.groupManagerOrOwnerList;
        if (list3 != null) {
            list3.clear();
        }
        Iterator<? extends IMMember> it = list.iterator();
        while (it.hasNext()) {
            Member member = it.next().getMember();
            if (member != null) {
                long uid = member.getUid();
                if (uid != -1 && (list2 = this.groupManagerOrOwnerList) != null) {
                    list2.add(String.valueOf(uid));
                }
            }
        }
    }

    public final void update(Conversation conversation) {
        int role;
        boolean z;
        Long lValueOf;
        String secOwner;
        if (conversation == null) {
            return;
        }
        this.isInValid = C1838840xqJ.LIZIZ.LIZJ().LIZIZ(conversation.getConversationId());
        Member member = conversation.getMember();
        if (member != null) {
            role = member.getRole();
        } else {
            role = -1;
        }
        this.groupRole = role;
        this.groupType = ConversationExtKt.LJJJLZIJ(conversation);
        this.ownerIsCreator = C397250Fb6.LIZLLL(conversation);
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        if (C397250Fb6.LJ(conversation, strLIZ) && this.ownerIsCreator) {
            z = true;
        } else {
            z = false;
        }
        this.isGroupOwnerAndCreator = z;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (lValueOf = Long.valueOf(coreInfo.getOwner())) != null && this.groupOwnerId != lValueOf.longValue()) {
            this.groupOwnerId = lValueOf.longValue();
            ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
            if (coreInfo2 == null || (secOwner = coreInfo2.getSecOwner()) == null) {
                secOwner = "";
            }
            this.groupOwnerSecId = secOwner;
            if (this.groupRole == GroupRole.OWNER.getValue()) {
                this.b.postValue(IMUser.Companion.fromUser(C0FQE.LIZIZ()));
            } else {
                String strValueOf = String.valueOf(this.groupOwnerId);
                C0FF8 c0ff8 = new C0FF8();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = strValueOf;
                userRequestParam.LIZIZ = this.groupOwnerSecId;
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam2 = c0ff8.LIZ;
                userRequestParam2.LJ = "group-sessionInfo";
                IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS130S1100000_4(this, strValueOf, 12));
            }
        }
        this.hasUnLockGroupSettingManage = ConversationExtKt.LJLLILLLL(conversation);
        this.isUpdate = true;
    }

    public final boolean onMemberCacheUpdate(String str) {
        Long lValueOf;
        Member member;
        boolean z = false;
        if (str == null || !Intrinsics.areEqual(str, getConversationId())) {
            return false;
        }
        if (this.groupManagerOrOwnerList == null) {
            this.groupManagerOrOwnerList = new ArrayList();
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        String str2 = null;
        if (getHasUnLockGroupSettingManage()) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            String conversationId = getConversationId();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            List listLJIILIIL = GroupMemberManager.LJIILIIL(conversationId, null, false);
            if (listLJIILIIL != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJIILIIL) {
                    IMMember iMMember = (IMMember) obj;
                    Member member2 = iMMember.getMember();
                    if ((member2 != null && member2.getRole() == GroupRole.MANAGER.getValue()) || ((member = iMMember.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue())) {
                        arrayList.add(obj);
                    }
                }
                List<String> list = this.groupManagerOrOwnerList;
                if (list != null && arrayList.size() == list.size()) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        List<String> list2 = this.groupManagerOrOwnerList;
                        if (list2 != null) {
                            Member member3 = ((IMMember) arrayList.get(i)).getMember();
                            if (member3 != null) {
                                lValueOf = Long.valueOf(member3.getUid());
                            } else {
                                lValueOf = null;
                            }
                            if (!list2.contains(String.valueOf(lValueOf))) {
                                z = true;
                                LIZ(arrayList);
                            }
                        }
                    }
                } else {
                    LIZ(arrayList);
                    z = true;
                }
            }
            return z;
        }
        List<String> list3 = this.groupManagerOrOwnerList;
        if (list3 != null && list3.size() == 1) {
            List<String> list4 = this.groupManagerOrOwnerList;
            if (list4 != null) {
                str2 = list4.get(0);
            }
            if (!TextUtils.equals(str2, String.valueOf(this.groupOwnerId))) {
                List<String> list5 = this.groupManagerOrOwnerList;
                if (list5 != null) {
                    list5.clear();
                }
                List<String> list6 = this.groupManagerOrOwnerList;
                if (list6 != null) {
                    list6.add(String.valueOf(this.groupOwnerId));
                }
            }
            return z;
        }
        List<String> list7 = this.groupManagerOrOwnerList;
        if (list7 != null) {
            list7.clear();
        }
        List<String> list8 = this.groupManagerOrOwnerList;
        if (list8 != null) {
            list8.add(String.valueOf(this.groupOwnerId));
        }
        z = true;
        IMLog.i("the list is " + this.groupManagerOrOwnerList + ' ');
        return z;
    }
}
