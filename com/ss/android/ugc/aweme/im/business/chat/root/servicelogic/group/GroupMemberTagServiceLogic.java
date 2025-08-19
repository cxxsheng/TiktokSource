package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C0MPA;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1749240vVn;
import X.C1749290vVs;
import X.C1750190vXK;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1866710yZG;
import X.C20437114rG;
import X.C20437514rK;
import X.C375840Ehf;
import X.C400170Ffo;
import X.C961680b1X;
import X.InterfaceC1702730uIm;
import X.InterfaceC1710110uUg;
import X.InterfaceC1728110uxi;
import X.InterfaceC1749530vWG;
import X.InterfaceC1753080vbz;
import X.InterfaceC375780EhZ;
import X.InterfaceC557060LmH;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberTagServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.GroupMemberTagConfig;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ClickNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadMemberTagServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.sdk.group.tag.LocalGroupMemberTagInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S1400000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public class GroupMemberTagServiceLogic extends RipsServiceLogic implements InterfaceC1753080vbz, IHandle, InterfaceC1710110uUg, InterfaceC1749530vWG {
    public final SessionInfo c;
    public final ImHandler d;
    public boolean e;
    public final Map<String, Map<String, UserTagModel>> f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f10521m;
    public final CopyOnWriteArraySet<InterfaceC1702730uIm> n;
    public ConversationModelImpl o;
    public boolean p;
    public C400170Ffo q;
    public final Set<Long> r;

    @Override // X.InterfaceC1753080vbz
    public final boolean LJIIJ() {
        return true;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public String LJJ() {
        return this.c.getConversationId();
    }

    public final void LJIJ() {
        if (ConversationExtKt.LJJJJJL(C1723450uqC.LIZ().LJII(LJJ()))) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "fetchGroupMemberTagInfo checkGroupMemberTagSwitchOpen true", null);
            if (!this.j) {
                this.j = true;
                LJJIII("checkGroupMemberTagSwitchOpen");
            }
        }
    }

    public final boolean LJJIFFI() {
        Long lValueOf;
        ConversationCoreInfo coreInfo;
        if (this.e) {
            ImHandler imHandler = this.d;
            imHandler.sendMessageDelayed(imHandler.obtainMessage(1), 500L);
            IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "interceptFetchGroupMemberTagInfo isFetching true", null);
            return true;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJJ());
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
        }
        this.q = new C400170Ffo(lValueOf, ConversationExtKt.LJJIJLIJ(conversationLJII));
        if (!ConversationExtKt.LLJLLIL(conversationLJII)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "interceptFetchGroupMemberTagInfo supportGroupMemberTag false", null);
            return true;
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        if (GroupMemberManager.LJIIJ(LJJ()) == null) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "interceptFetchGroupMemberTagInfo memberList is null", null);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        this.d.removeMessages(1);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJJIIZI(LJJ(), this);
        ConversationModelImpl conversationModelImpl = this.o;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
        this.n.clear();
        Lazy lazy = GroupMemberTagManager.LIZ;
        String conversationId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConcurrentHashSet concurrentHashSet = (ConcurrentHashSet) ((ConcurrentHashMap) GroupMemberTagManager.LIZJ.getValue()).get(conversationId);
        if (concurrentHashSet != null) {
            concurrentHashSet.remove(this);
        }
        EventBusWrapper.unregister(this);
    }

    public final boolean LJIIZILJ() {
        if (ConversationExtKt.LJJIJIL(C1723450uqC.LIZ().LJII(LJJ()), SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen()) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkGroupMemberTagSwitchClose true", null);
        if (this.j) {
            this.j = false;
            LJJIII("checkGroupMemberTagSwitchClose");
        }
        if (this.l) {
            this.l = false;
            if ((!(this instanceof ThreadMemberTagServiceLogic)) && this.g && LJJIIJ()) {
                DisplayTagSetting displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(C1723450uqC.LIZ().LJII(LJJ()), SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING));
                Set<String> set = GroupMemberTagHelper.LIZ;
                boolean zLJFF = GroupMemberTagHelper.LJFF(LJJ(), displayTagSettingLJJIJIL);
                if (displayTagSettingLJJIJIL.isValid() && displayTagSettingLJJIJIL.isTagSwitchOpen() && zLJFF) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkExpireDisplayTag settingDisplayTag:");
                    sb.append(displayTagSettingLJJIJIL);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    LJIJJLI("expire_display_tag");
                }
            }
        }
        return true;
    }

    public final boolean LJIJI() {
        if (!this.h) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkLocalTag true", null);
        final ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 682);
        IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagLocal", null);
        this.e = true;
        C1749240vVn.LIZIZ.getClass();
        Map<String, Map<String, Map<String, UserTagModel>>> map = C1749240vVn.LIZJ;
        Map<? extends String, ? extends Map<String, UserTagModel>> map2 = (Map) ((LinkedHashMap) map).get(LJJ());
        if (map2 != null && map2.keySet().size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchGroupMemberTagLocal preload success, preMap size:");
            sb.append(map2.keySet().size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            this.e = false;
            this.h = false;
            this.f.putAll(map2);
            LJJIII("fetchGroupMemberTagLocal-preload");
            aLambdaS865S0100000_34.invoke();
            this.f10521m = "preload";
            map.remove(LJJ());
            return true;
        }
        Lazy lazy = GroupMemberTagManager.LIZ;
        C1749290vVs c1749290vVs = new C1749290vVs();
        c1749290vVs.LIZ.LJIIL = (Context) getInjectionAware().get(Activity.class, null);
        c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.DB);
        c1749290vVs.LIZ(LJJ());
        c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.TAG_INFO);
        InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0vVv
            @Override // X.InterfaceC375780EhZ
            public final void LIZ(C375840Ehf result) {
                Intrinsics.checkNotNullParameter(result, "result");
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "fetchGroupMemberTagLocal callback", null);
                GroupMemberTagServiceLogic groupMemberTagServiceLogic = this.LIZ;
                groupMemberTagServiceLogic.e = false;
                groupMemberTagServiceLogic.h = false;
                groupMemberTagServiceLogic.f.putAll(result.LIZIZ);
                this.LIZ.LJJIII("fetchGroupMemberTagLocal-callback");
                aLambdaS865S0100000_34.invoke();
            }
        };
        GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
        groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
        GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
        return true;
    }

    public final boolean LJIJJ() {
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        List<IMContact> listLJIIJ = GroupMemberManager.LJIIJ(LJJ());
        ArrayList arrayList = new ArrayList();
        if (listLJIIJ != null) {
            for (IMContact iMContact : listLJIIJ) {
                if (((LinkedHashMap) this.f).get(iMContact.getSecUid()) == null) {
                    arrayList.add(iMContact);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
            IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkMemberList true", null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchGroupMemberTagIncremental memberListSize:");
            sb.append(arrayList.size());
            sb.append(", source:");
            sb.append("member_list");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            this.e = true;
            Lazy lazy = GroupMemberTagManager.LIZ;
            C1749290vVs c1749290vVs = new C1749290vVs();
            c1749290vVs.LIZ.LJIIL = (Context) getInjectionAware().get(Activity.class, null);
            c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.NET);
            c1749290vVs.LIZ(LJJ());
            c1749290vVs.LIZ.LJ = arrayList;
            c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.TAG_INFO);
            InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0vVu
                public final /* synthetic */ String LIZIZ = "member_list";

                @Override // X.InterfaceC375780EhZ
                public final void LIZ(C375840Ehf result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "fetchGroupMemberTagIncremental callback", null);
                    GroupMemberTagServiceLogic groupMemberTagServiceLogic = this.LIZ;
                    groupMemberTagServiceLogic.e = false;
                    groupMemberTagServiceLogic.f.putAll(result.LIZIZ);
                    GroupMemberTagServiceLogic groupMemberTagServiceLogic2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchGroupMemberTagIncremental_");
                    sb2.append(this.LIZIZ);
                    groupMemberTagServiceLogic2.LJJIII(StringBuilderCache.release(sb2));
                }
            };
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
            groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
            GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
            return true;
        }
        return false;
    }

    public void LJIL() {
        String displayTagSettingStr;
        Long groupOwnerId;
        Long lValueOf;
        ConversationCoreInfo coreInfo;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGroupMemberTagInfo conversationId: ");
        sb.append(this.c.getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (LJJIFFI()) {
            IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo interceptFetchGroupMemberTagInfo true", null);
            return;
        }
        if (LJIIZILJ()) {
            return;
        }
        Lazy lazy = GroupMemberTagManager.LIZ;
        LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL = GroupMemberTagManager.LIZLLL(LJJ());
        String strLJJIJLIJ = ConversationExtKt.LJJIJLIJ(C1723450uqC.LIZ().LJII(LJJ()));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fetchGroupMemberTagInfo checkDisplayTagConfig tagInfo:");
        sb2.append(localGroupMemberTagInfoLIZLLL);
        sb2.append(", displayTagSettingStr:");
        sb2.append(strLJJIJLIJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (localGroupMemberTagInfoLIZLLL != null) {
            displayTagSettingStr = localGroupMemberTagInfoLIZLLL.getDisplayTagSettingStr();
        } else {
            displayTagSettingStr = null;
        }
        if (!Intrinsics.areEqual(displayTagSettingStr, strLJJIJLIJ)) {
            IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkDisplayTagConfig choose true", null);
            LJIJJLI("tag_config");
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkDisplayTagConfig false", null);
        if (this.g) {
            this.g = false;
            if (LJJIIJ()) {
                IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkApiInternal true", null);
                LJIJJLI("api_internal");
                return;
            }
            IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkApiInternal false", null);
        }
        LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL2 = GroupMemberTagManager.LIZLLL(LJJ());
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJJ());
        if (localGroupMemberTagInfoLIZLLL2 != null) {
            groupOwnerId = localGroupMemberTagInfoLIZLLL2.getGroupOwnerId();
        } else {
            groupOwnerId = null;
        }
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
        }
        if (!Intrinsics.areEqual(groupOwnerId, lValueOf)) {
            IMLog2.LJIIJ(iMModuleTag, "fetchGroupMemberTagInfo checkOwner true", null);
            LJIJJLI("owner");
        } else {
            if (LJIJI() || LJIJJ()) {
                return;
            }
            LJIJ();
        }
    }

    public final boolean LJJIIJ() {
        long requestTime;
        Map<String, Long> tagCategoryApiInternal;
        Map<String, Long> apiInternal;
        long jLongValue;
        Long l;
        Lazy lazy = GroupMemberTagManager.LIZ;
        LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL = GroupMemberTagManager.LIZLLL(LJJ());
        long jLIZIZ = GroupMemberTagHelper.LIZIZ() * 1000;
        DisplayTagSetting displayTagSetting = ConversationExtKt.LJJIJIL(C1723450uqC.LIZ().LJII(LJJ()), SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT));
        if (localGroupMemberTagInfoLIZLLL != null) {
            requestTime = localGroupMemberTagInfoLIZLLL.getRequestTime();
        } else {
            requestTime = 0;
        }
        long j = jLIZIZ - requestTime;
        GroupMemberTagConfig groupMemberTagConfig = ImGroupMemberTagSetting.LIZ;
        Intrinsics.checkNotNullParameter(displayTagSetting, "displayTagSetting");
        Map<String, Long> apiInternal2 = ImGroupMemberTagSetting.LIZ().getApiInternal();
        if ((apiInternal2 != null && (l = apiInternal2.get(displayTagSetting.getChoose())) != null) || (((tagCategoryApiInternal = ImGroupMemberTagSetting.LIZ().getTagCategoryApiInternal()) != null && (l = tagCategoryApiInternal.get(displayTagSetting.getTagCategory())) != null) || ((apiInternal = ImGroupMemberTagSetting.LIZ().getApiInternal()) != null && (l = apiInternal.get("default")) != null))) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 3600000;
        }
        if (j < jLongValue) {
            return false;
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "reachApiInternalLimit true", null);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(LJJ());
        this.o = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(this);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJJI(LJJ(), this);
        EventBusWrapper.register(this);
        LJIILLIIL();
        this.j = ConversationExtKt.LJJIJIL(C1723450uqC.LIZ().LJII(LJJ()), SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen();
        ImHandler imHandler = this.d;
        imHandler.sendMessage(imHandler.obtainMessage(1));
        Lazy lazy = GroupMemberTagManager.LIZ;
        String conversationId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Lazy lazy2 = GroupMemberTagManager.LIZJ;
        ConcurrentHashSet concurrentHashSet = (ConcurrentHashSet) ((ConcurrentHashMap) lazy2.getValue()).get(conversationId);
        if (concurrentHashSet == null) {
            concurrentHashSet = new ConcurrentHashSet();
            ((ConcurrentHashMap) lazy2.getValue()).put(conversationId, concurrentHashSet);
        }
        concurrentHashSet.add(this);
    }

    public final void LJIILLIIL() {
        Map<String, TagItem> tagItemMap;
        TagItem tagItem;
        String name;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJJ());
        if (conversationLJII != null && (!(this instanceof ThreadMemberTagServiceLogic)) && this.i && ConversationExtKt.LLILL(conversationLJII)) {
            DisplayTagSetting displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(conversationLJII, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING));
            String choose = displayTagSettingLJJIJIL.getChoose();
            if (choose == null) {
                choose = "";
            }
            Set<String> set = GroupMemberTagHelper.LIZ;
            if (GroupMemberTagHelper.LJFF(LJJ(), displayTagSettingLJJIJIL) && choose.length() != 0) {
                Lazy lazy = GroupMemberTagManager.LIZ;
                LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL = GroupMemberTagManager.LIZLLL(LJJ());
                if (localGroupMemberTagInfoLIZLLL != null && (tagItemMap = localGroupMemberTagInfoLIZLLL.getTagItemMap()) != null && (tagItem = tagItemMap.get(choose)) != null && (name = tagItem.getName()) != null && name.length() != 0) {
                    IMKevaConfig.Companion.getClass();
                    long groupMemberTagExpireNoticeTime = C1750190vXK.LIZ().getGroupMemberTagExpireNoticeTime(LJJ(), choose);
                    long jLIZIZ = GroupMemberTagHelper.LIZIZ() * 1000;
                    if (jLIZIZ - groupMemberTagExpireNoticeTime < ImGroupMemberTagSetting.LIZ().getTagExpireNoticeInternal()) {
                        return;
                    }
                    this.i = false;
                    C1750190vXK.LIZ().setGroupMemberTagExpireNoticeTime(LJJ(), choose, jLIZIZ);
                    IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
                    ArrayList arrayList = new ArrayList();
                    String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11415f, name);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList.add(new TextNoticePiece(string, false));
                    String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11415e);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(new ClickNoticePiece(string2, 6, C1838840xqJ.LIZIZ.LJFF().LJIIJJI(0, LJJ(), "default_biz_scene"), null, true));
                    SystemContent systemContentClientSetTipsSystemContent = iMNoticeLocalInsertUtil.clientSetTipsSystemContent(298, "text_notice", arrayList);
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                    builderLIZ.conversation(conversationLJII);
                    builderLIZ.content(C20437514rK.LIZIZ(systemContentClientSetTipsSystemContent));
                    builderLIZ.msgType(1);
                    Message messageBuild = builderLIZ.build();
                    messageBuild.setMsgStatus(5);
                    C1736770vBg.LIZ(messageBuild, null, null, null);
                }
            }
        }
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(android.os.Message message) {
        if (message != null && message.what == 1) {
            this.d.removeMessages(1);
            LJIL();
        }
    }

    public final void LJJIII(String str) {
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateMemberTag from:");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Iterator<InterfaceC1702730uIm> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().onUpdate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        this.d = new ImHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, this, true);
        this.f = new LinkedHashMap();
        this.g = true;
        this.h = true;
        this.i = true;
        this.j = true;
        this.k = true;
        this.l = true;
        this.f10521m = "";
        this.n = new CopyOnWriteArraySet<>();
        this.p = true;
        this.q = new C400170Ffo(0);
        this.r = new LinkedHashSet();
    }

    @Override // X.InterfaceC1749530vWG
    public final void LIZLLL(C375840Ehf result) {
        Intrinsics.checkNotNullParameter(result, "result");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateMemberTag, tagMap size:");
        sb.append(result.LIZIZ.size());
        sb.append(", memberList size:");
        sb.append(result.LIZ.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Map<String, Map<String, UserTagModel>> map = result.LIZIZ;
        if (map != null) {
            this.f.putAll(map);
        }
        for (IMMember iMMember : result.LIZ) {
            String secUid = iMMember.getSecUid();
            if (secUid != null) {
                Map<String, Map<String, UserTagModel>> map2 = this.f;
                Map<String, UserTagModel> tagModelMap = iMMember.getTagModelMap();
                if (tagModelMap == null) {
                    tagModelMap = new HashMap<>();
                }
                map2.put(secUid, tagModelMap);
            }
        }
        LJJIII("onUpdateMemberTag");
    }

    public final void LJIJJLI(final String str) {
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGroupMemberTagFull source:");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.e = true;
        this.g = false;
        Lazy lazy = GroupMemberTagManager.LIZ;
        C1749290vVs c1749290vVs = new C1749290vVs();
        c1749290vVs.LIZ.LJIIL = (Context) getInjectionAware().get(Activity.class, null);
        c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.NET);
        c1749290vVs.LIZ(LJJ());
        c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.TAG_INFO);
        InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0vVq
            @Override // X.InterfaceC375780EhZ
            public final void LIZ(C375840Ehf result) {
                Intrinsics.checkNotNullParameter(result, "result");
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER_TAG, "fetchGroupMemberTagFull callback", null);
                GroupMemberTagServiceLogic groupMemberTagServiceLogic = this.LIZ;
                groupMemberTagServiceLogic.e = false;
                groupMemberTagServiceLogic.h = false;
                boolean zLJJJJJL = ConversationExtKt.LJJJJJL(C1723450uqC.LIZ().LJII(this.LIZ.LJJ()));
                ((LinkedHashMap) this.LIZ.f).clear();
                this.LIZ.f.putAll(result.LIZIZ);
                if (zLJJJJJL) {
                    GroupMemberTagServiceLogic groupMemberTagServiceLogic2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchGroupMemberTagFull_");
                    sb2.append(str);
                    groupMemberTagServiceLogic2.LJJIII(StringBuilderCache.release(sb2));
                }
                this.LIZ.LJIILLIIL();
            }
        };
        GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
        groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
        GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
    }

    @Subscribe
    public final void onProfileMemberTagAuthChange(C961680b1X event) {
        boolean z;
        String customizedId;
        String customizedId2;
        Intrinsics.checkNotNullParameter(event, "event");
        DisplayTagSetting displayTagSettingLJJIJIL = ConversationExtKt.LJJIJIL(C1723450uqC.LIZ().LJII(this.c.getConversationId()), SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT));
        Lazy lazy = GroupMemberTagManager.LIZ;
        TagItem tagItemLIZJ = GroupMemberTagManager.LIZJ(this.c.getConversationId(), displayTagSettingLJJIJIL.getChoose());
        String conversationId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Integer num = (Integer) GroupMemberTagManager.LJ().get(conversationId);
        if (num != null && num.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str = event.LIZ;
        if (tagItemLIZJ != null) {
            customizedId = tagItemLIZJ.getCustomizedId();
        } else {
            customizedId = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, customizedId);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProfileMemberTagAuthChange, event:");
        sb.append(event);
        sb.append(", tagItem.customizedId:");
        if (tagItemLIZJ != null) {
            customizedId2 = tagItemLIZJ.getCustomizedId();
        } else {
            customizedId2 = null;
        }
        sb.append(customizedId2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!z && zAreEqual) {
            GroupMemberTagManager.LJFF(this.c.getConversationId(), "GroupMemberTagServiceLogic_onProfileMemberTagAuthChange");
        }
    }

    public final void LJJII(String scene, boolean z) {
        String str;
        if (!this.k) {
            return;
        }
        this.k = false;
        String conversationId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        linkedHashMap.putAll(ConversationExtKt.LJJJJL(conversationLJII));
        linkedHashMap.putAll(ConversationExtKt.LJJJJLI(conversationLJII));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_member_sync", str);
        linkedHashMap.put(Scene.SCENE_SERVICE, scene);
        C1866710yZG.LJFF("im_group_member_tag_load_monitor", linkedHashMap);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        Long lValueOf;
        ConversationCoreInfo coreInfo;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        } else {
            lValueOf = null;
        }
        C400170Ffo c400170Ffo = new C400170Ffo(lValueOf, ConversationExtKt.LJJIJLIJ(conversation));
        if (!this.q.equals(c400170Ffo)) {
            this.q = c400170Ffo;
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateConversation checkState:");
            sb.append(this.q);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ImHandler imHandler = this.d;
            imHandler.sendMessageDelayed(imHandler.obtainMessage(1), 500L);
        }
    }

    @Override // X.InterfaceC1753080vbz
    public final void LJFF(String conversationId, String str, List list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (this.p) {
            ImHandler imHandler = this.d;
            imHandler.sendMessage(imHandler.obtainMessage(1));
        } else {
            ImHandler imHandler2 = this.d;
            imHandler2.sendMessageDelayed(imHandler2.obtainMessage(1), 500L);
        }
        this.p = false;
    }

    public final void LJJI(long j, String secUid, String source, Function1<? super IMMember, Unit> callback) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJJ());
        if (!ConversationExtKt.LLJLLIL(conversationLJII)) {
            callback.invoke(null);
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJII(j, LJJ(), source, new ALambdaS27S1400000_34((Function1) callback, (Function1<? super IMMember, Unit>) conversationLJII, (Conversation) this, (GroupMemberTagServiceLogic) secUid, (String) booleanRef, (Ref.BooleanRef) 4));
        booleanRef.element = false;
    }
}
