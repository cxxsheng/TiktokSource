package com.ss.android.ugc.aweme.im.service.model;

import X.C1835810xlQ;
import X.C1838240xpL;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class CreateGroupParams implements Serializable {
    public static final C1838240xpL Companion = new C1838240xpL();
    public static final Set<Integer> allTypes = SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 25, 20, 21, 22});
    public static final Set<Integer> socialGroupTypes = SetsKt__SetsKt.setOf((Object[]) new Integer[]{-1, 0, 1, 3, 4, 7, 8, 9, 10, 11, 12, 14, 15, 16, 17, 20, 21});
    public Function2<? super Conversation, ? super C1835810xlQ, Unit> callbackForInner;
    public Function2<? super IMConversation, ? super C1835810xlQ, Unit> callbackForOut;
    public String coPlayroomId;
    public String createSource;
    public boolean forceHeadLargeStyle;
    public long fromMsgId;
    public int groupCreateType;
    public boolean isFullScreen;
    public boolean isInviteWeChat;
    public boolean isNeedTitle;
    public Map<String, String> mobExt;
    public Map<String, String> mobTechnicalExt;
    public Integer newGroupType;
    public boolean notDismiss;
    public boolean showGroupPasswordCard;
    public List<String> memberList = new ArrayList();
    public final Map<String, String> extParams = new LinkedHashMap();
    public String uuid = "";
    public int sourceType = 6;
    public String callFrom = "unknown";
    public String coPlayConvShortId = "";

    public final String getCallFrom() {
        return this.callFrom;
    }

    public final Function2<Conversation, C1835810xlQ, Unit> getCallbackForInner() {
        return this.callbackForInner;
    }

    public final Function2<IMConversation, C1835810xlQ, Unit> getCallbackForOut() {
        return this.callbackForOut;
    }

    public final String getCoPlayConvShortId() {
        return this.coPlayConvShortId;
    }

    public final String getCoPlayroomId() {
        return this.coPlayroomId;
    }

    public final String getCreateSource() {
        return this.createSource;
    }

    public final Map<String, String> getExtParams() {
        return this.extParams;
    }

    public final boolean getForceHeadLargeStyle() {
        return this.forceHeadLargeStyle;
    }

    public final long getFromMsgId() {
        return this.fromMsgId;
    }

    public final int getGroupCreateType() {
        return this.groupCreateType;
    }

    public final List<String> getMemberList() {
        return this.memberList;
    }

    public final Map<String, String> getMobExt() {
        return this.mobExt;
    }

    public final Map<String, String> getMobTechnicalExt() {
        return this.mobTechnicalExt;
    }

    public final Integer getNewGroupType() {
        return this.newGroupType;
    }

    public final boolean getNotDismiss() {
        return this.notDismiss;
    }

    public final boolean getShowGroupPasswordCard() {
        return this.showGroupPasswordCard;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final List<String> getUserIdList() {
        return this.memberList;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public final boolean isInviteWeChat() {
        return this.isInviteWeChat;
    }

    public final boolean isNeedTitle() {
        return this.isNeedTitle;
    }

    public final HashMap<String, String> toBizConfig() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_app_id", PlatformAbility.LIZIZ.getApplication().getAppId());
        jSONObject.put("source_type", this.sourceType);
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("create", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        if (IMExtensionsKt.isNonNullOrEmpty(this.createSource)) {
            String str = this.createSource;
            Intrinsics.checkNotNull(str);
            mapHashMapOf.put("create_source", str);
        }
        Integer num = this.newGroupType;
        if (num != null) {
            mapHashMapOf.put("group_type", String.valueOf(num));
        } else {
            mapHashMapOf.put("group_create_type", String.valueOf(this.groupCreateType));
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.coPlayroomId)) {
            String str2 = this.coPlayroomId;
            Intrinsics.checkNotNull(str2);
            mapHashMapOf.put("a:voip_room_id", str2);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.coPlayConvShortId)) {
            mapHashMapOf.put("from_conv_short_id", this.coPlayConvShortId);
        }
        long j = this.fromMsgId;
        if (j > 0) {
            mapHashMapOf.put("from_message_id", String.valueOf(j));
        }
        mapHashMapOf.putAll(this.extParams);
        return mapHashMapOf;
    }

    public final void setCallbackForInner(Function2<? super Conversation, ? super C1835810xlQ, Unit> function2) {
        this.callbackForInner = function2;
    }

    public final void setCallbackForOut(Function2<? super IMConversation, ? super C1835810xlQ, Unit> function2) {
        this.callbackForOut = function2;
    }

    public final void setCoPlayroomId(String str) {
        this.coPlayroomId = str;
    }

    public final void setCreateSource(String str) {
        this.createSource = str;
    }

    public final void setForceHeadLargeStyle(boolean z) {
        this.forceHeadLargeStyle = z;
    }

    public final void setFromMsgId(long j) {
        this.fromMsgId = j;
    }

    public final void setFullScreen(boolean z) {
        this.isFullScreen = z;
    }

    public final void setGroupCreateType(int i) {
        this.groupCreateType = i;
    }

    public final void setInviteWeChat(boolean z) {
        this.isInviteWeChat = z;
    }

    public final void setMobExt(Map<String, String> map) {
        this.mobExt = map;
    }

    public final void setMobTechnicalExt(Map<String, String> map) {
        this.mobTechnicalExt = map;
    }

    public final void setNeedTitle(boolean z) {
        this.isNeedTitle = z;
    }

    public final void setNewGroupType(Integer num) {
        this.newGroupType = num;
    }

    public final void setNotDismiss(boolean z) {
        this.notDismiss = z;
    }

    public final void setShowGroupPasswordCard(boolean z) {
        this.showGroupPasswordCard = z;
    }

    public final void setSourceType(int i) {
        this.sourceType = i;
    }

    public final void setUuid(String str) {
        this.uuid = str;
    }

    public final void setCoPlayConvShortId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coPlayConvShortId = str;
    }

    public final void setMemberList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.memberList = list;
    }

    public final void addParamsToMobExt(HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> map = this.mobExt;
        if (map != null) {
            params.putAll(map);
        }
        this.mobExt = params;
    }

    public final void addParamsToMobTechnicalExt(HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> map = this.mobTechnicalExt;
        if (map != null) {
            params.putAll(map);
        }
        this.mobTechnicalExt = params;
    }

    public final void setFrom(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            this.callFrom = str;
        }
    }

    public final void updateMemberList(List<String> newIdList) {
        Intrinsics.checkNotNullParameter(newIdList, "newIdList");
        this.memberList.clear();
        this.memberList.addAll(newIdList);
    }

    public final void addUserIdList(List<Long> userIdList) {
        Intrinsics.checkNotNullParameter(userIdList, "userIdList");
        List<String> list = this.memberList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userIdList, 10));
        Iterator<T> it = userIdList.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        list.addAll(arrayList);
    }
}
