package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting;

import X.AbstractC1755130vfI;
import X.AbstractC1832210xfc;
import X.C0FQ7;
import X.C1749290vVs;
import X.C1749330vVw;
import X.C568800MCl;
import X.InterfaceC375780EhZ;
import Y.ACListenerS21S0200000_8;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagUserInfoBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagUserInfoBlock extends AbstractC1755130vfI<GroupMemberTagUserInfoBlock> {
    public final Lazy A;
    public final Lazy B;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d18a8;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
        LJJII();
    }

    public final GroupMemberTagContainer LJJIJL() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GroupMemberTagContainer) value;
    }

    public final ViewGroup LJJIJLIJ() {
        Object value = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final DuxTextView LJJIL() {
        Object value = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public GroupMemberTagUserInfoBlock() {
        super(new C0FQ7(null, null, 0, 63));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 813));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 815));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 814));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 819));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 817));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 818));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 816));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        boolean z;
        Object obj = LJIILLIIL().LIZ.get("conversation");
        TagItem tagItem = null;
        if (obj == null || !(obj instanceof Conversation)) {
            obj = null;
        }
        if (ConversationExtKt.LLILL((Conversation) obj)) {
            LJIJJLI("tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vVL
                {
                    super(true);
                }

                @Override // X.AbstractC1832210xfc
                public final void LIZIZ(String str) {
                    TagItem tagItem2;
                    Object next;
                    GroupMemberTagUserInfoBlock groupMemberTagUserInfoBlock = this.LIZIZ;
                    Object obj2 = groupMemberTagUserInfoBlock.LJIILLIIL().LIZ.get("tag_items");
                    UserTagLevel defaultLevel = null;
                    if (obj2 == null || !(obj2 instanceof List)) {
                        obj2 = null;
                    }
                    List list = (List) obj2;
                    String strLJ = groupMemberTagUserInfoBlock.LJIILLIIL().LJ("tag_choose");
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((TagItem) next).getTagKey(), strLJ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        tagItem2 = (TagItem) next;
                    } else {
                        tagItem2 = null;
                    }
                    UserTagModel userTagModel = new UserTagModel();
                    userTagModel.setTagKey(strLJ);
                    if (tagItem2 != null) {
                        defaultLevel = tagItem2.getDefaultLevel();
                    }
                    userTagModel.setUserTagLevel(defaultLevel);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str2 = "";
                    if (tagItem2 != null) {
                        String tagKey = tagItem2.getTagKey();
                        if (tagKey == null) {
                            tagKey = "";
                        }
                        linkedHashMap.put(tagKey, tagItem2);
                    }
                    GroupMemberTagContainer groupMemberTagContainerLJJIJL = groupMemberTagUserInfoBlock.LJJIJL();
                    List<UserTagModel> listListOf = CollectionsKt__CollectionsJVMKt.listOf(userTagModel);
                    C1712560uYd c1712560uYd = new C1712560uYd();
                    c1712560uYd.LIZIZ(GroupMemberTagView.e);
                    c1712560uYd.LIZ.LIZJ = false;
                    String str3 = groupMemberTagUserInfoBlock.f3733t;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    C1712550uYc c1712550uYc = c1712560uYd.LIZ;
                    c1712550uYc.LIZLLL = str2;
                    groupMemberTagContainerLJJIJL.LIZIZ(listListOf, linkedHashMap, c1712550uYc);
                    groupMemberTagUserInfoBlock.LJJIJLIJ().setVisibility(8);
                }
            });
            Object value = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SimpleDraweeView) value).setActualImageResource(R.drawable.__res_0x7f082894);
            return;
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJII(C568800MCl.LIZLLL(), this.f3733t, "GroupMemberTagUserInfoBlock", new ALambdaS892S0100000_8(this, 222));
        Object obj2 = LJIILLIIL().LIZ.get("conversation");
        if (obj2 != null) {
            boolean z2 = obj2 instanceof Conversation;
        }
        String strLJ = LJIILLIIL().LJ("tag_choose");
        Object obj3 = LJIILLIIL().LIZ.get("tag_items");
        if (obj3 == null || !(obj3 instanceof List)) {
            obj3 = null;
        }
        List list = (List) obj3;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((TagItem) next).getTagKey(), strLJ)) {
                    tagItem = next;
                    break;
                }
            }
            tagItem = tagItem;
        }
        if (tagItem != null && tagItem.needApplyAuth()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LJJIJL().setVisibility(8);
            Object value2 = this.y.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(0);
            Object value3 = this.y.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((TextView) value3).setText(LJIILJJIL().getContext().getString(R.string.__res_0x7f114168, tagItem.getName()));
            LJJIJLIJ().setVisibility(0);
            LJJIL().setVisibility(0);
            LJJIL().setText(LJIILJJIL().getContext().getString(R.string.__res_0x7f114162));
            LJJIL().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJIILJJIL().getResources(), R.color.TextPrimary));
            LJJIL().setTextSize(14.0f);
            Object value4 = this.B.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((ImageView) value4).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIJLIJ(), new ACListenerS21S0200000_8(this, tagItem, 27));
            return;
        }
        Object value5 = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((View) value5).setVisibility(8);
        LJJIL().setText(LJIILJJIL().getContext().getString(R.string.__res_0x7f114169));
        LJJIL().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJIILJJIL().getResources(), R.color.__res_0x7f060187));
        LJJIL().setTextSize(13.0f);
        Object value6 = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        ((ImageView) value6).setVisibility(8);
        Lazy lazy = GroupMemberTagManager.LIZ;
        C1749290vVs c1749290vVs = new C1749290vVs();
        c1749290vVs.LIZ.LJIIL = LJIILJJIL().getContext();
        c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.CACHE_DB);
        c1749290vVs.LIZ(this.f3733t);
        long jLIZLLL = C568800MCl.LIZLLL();
        String strLIZJ = C568800MCl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getSecUid(...)");
        List<C1749330vVw> list2 = CollectionsKt__CollectionsJVMKt.listOf(new C1749330vVw(jLIZLLL, strLIZJ));
        Intrinsics.checkNotNullParameter(list2, "list");
        c1749290vVs.LIZ.LJFF = list2;
        c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.MEMBER);
        InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0vVK
            @Override // X.InterfaceC375780EhZ
            public final void LIZ(C375840Ehf result) {
                List<UserTagModel> arrayList;
                Intrinsics.checkNotNullParameter(result, "result");
                IMMember iMMember = (IMMember) CollectionsKt___CollectionsKt.firstOrNull((List) result.LIZ);
                if (iMMember != null) {
                    GroupMemberTagUserInfoBlock groupMemberTagUserInfoBlock = this.LIZ;
                    Set<String> set = GroupMemberTagHelper.LIZ;
                    arrayList = GroupMemberTagHelper.LIZJ(groupMemberTagUserInfoBlock.f3733t, iMMember, CollectionsKt__CollectionsJVMKt.listOf(GroupMemberTagHelper.TagType.MEMBER_TAG));
                } else {
                    arrayList = new ArrayList<>();
                }
                if (C1748690vUu.LIZIZ(arrayList)) {
                    this.LIZ.LJJIJL().setVisibility(0);
                    GroupMemberTagContainer groupMemberTagContainerLJJIJL = this.LIZ.LJJIJL();
                    Set<String> set2 = GroupMemberTagHelper.LIZ;
                    Map<String, TagItem> mapLIZLLL = GroupMemberTagHelper.LIZLLL(this.LIZ.f3733t);
                    C1712560uYd c1712560uYd = new C1712560uYd();
                    c1712560uYd.LIZIZ(GroupMemberTagView.e);
                    c1712560uYd.LIZ.LIZJ = false;
                    c1712560uYd.LIZ(this.LIZ.f3733t);
                    groupMemberTagContainerLJJIJL.LIZIZ(arrayList, mapLIZLLL, c1712560uYd.LIZ);
                    this.LIZ.LJJIJLIJ().setVisibility(8);
                    this.LIZ.LJJIL().setVisibility(8);
                    return;
                }
                this.LIZ.LJJIJL().setVisibility(8);
                this.LIZ.LJJIJLIJ().setVisibility(0);
                this.LIZ.LJJIL().setVisibility(0);
            }
        };
        GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
        groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
        GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
    }
}
