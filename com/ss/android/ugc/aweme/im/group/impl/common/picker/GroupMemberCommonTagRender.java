package com.ss.android.ugc.aweme.im.group.impl.common.picker;

import X.C042U;
import X.C1711230uWU;
import X.C1712550uYc;
import X.C1712560uYd;
import X.C1723450uqC;
import X.C1724400urj;
import X.C1749030vVS;
import X.C1749040vVT;
import X.C1749060vVV;
import X.C1842120xvb;
import X.C20433414qf;
import X.C2072607xR;
import X.InterfaceC1838620xpx;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagContainer;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberCommonTagRender implements InterfaceC1838620xpx {
    public final C1749040vVT LIZ;
    public final C2072607xR LIZIZ;
    public final Lazy LIZJ;
    public final Set<String> LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TagType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TagType[] $VALUES;
        public static final TagType ACTIVE;
        public static final TagType FANS_VALUE;
        public static final TagType IDENTITY;
        public static final TagType MEMBER_TAG;
        public static final TagType ROLE;
        public final int value;

        public static EnumEntries<TagType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static TagType[] values() {
            return (TagType[]) $VALUES.clone();
        }

        static {
            TagType tagType = new TagType("ROLE", 0, 1);
            ROLE = tagType;
            TagType tagType2 = new TagType("IDENTITY", 1, 2);
            IDENTITY = tagType2;
            TagType tagType3 = new TagType("ACTIVE", 2, 3);
            ACTIVE = tagType3;
            TagType tagType4 = new TagType("FANS_VALUE", 3, 4);
            FANS_VALUE = tagType4;
            TagType tagType5 = new TagType("MEMBER_TAG", 4, 5);
            MEMBER_TAG = tagType5;
            TagType[] tagTypeArr = {tagType, tagType2, tagType3, tagType4, tagType5};
            $VALUES = tagTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
        }

        public static TagType valueOf(String str) {
            return (TagType) Enum.valueOf(TagType.class, str);
        }

        public TagType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.InterfaceC1838620xpx
    public final C2072607xR LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1838620xpx
    public final void LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public GroupMemberCommonTagRender(C1749040vVT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = new C2072607xR();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 822));
        this.LIZLLL = new LinkedHashSet();
    }

    @Override // X.InterfaceC1838620xpx
    public final List<C1749060vVV> LIZLLL(C1842120xvb model) {
        IMMember iMMember;
        String conversationId;
        String roleTag;
        Member member;
        Member member2;
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        if (obj instanceof IMMember) {
            iMMember = (IMMember) obj;
        } else {
            iMMember = null;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (iMMember != null) {
            conversationId = iMMember.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (!ConversationExtKt.LJ(conversationLJII) || Intrinsics.areEqual(ConversationExtKt.LJJJLZIJ(conversationLJII), "official_group")) {
            this.LIZ.LIZIZ.remove(TagType.ACTIVE);
            this.LIZ.LIZIZ.remove(TagType.FANS_VALUE);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZ.LIZIZ.iterator();
        while (it.hasNext()) {
            int i = C1749030vVS.LIZ[((TagType) it.next()).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                arrayList.add(new C1749060vVV(TagType.MEMBER_TAG.getValue(), null));
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            if (iMMember != null) {
                                roleTag = iMMember.getRoleTag();
                            } else {
                                roleTag = null;
                            }
                            if (IMExtensionsKt.isNonNullOrEmpty(roleTag)) {
                                arrayList.add(new C1749060vVV(TagType.ROLE.getValue(), null));
                            }
                        }
                    } else {
                        arrayList.add(new C1749060vVV(TagType.FANS_VALUE.getValue(), null));
                    }
                } else {
                    arrayList.add(new C1749060vVV(TagType.ACTIVE.getValue(), null));
                }
            } else {
                if (iMMember != null) {
                    member = iMMember.getMember();
                } else {
                    member = null;
                }
                if (!C1711230uWU.LIZJ(member)) {
                    if (iMMember != null) {
                        member2 = iMMember.getMember();
                    } else {
                        member2 = null;
                    }
                    if (C1711230uWU.LIZIZ(member2)) {
                    }
                }
                arrayList.add(new C1749060vVV(TagType.IDENTITY.getValue(), null));
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1838620xpx
    public final void LIZIZ(C1842120xvb c1842120xvb, ViewGroup container) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(container, "container");
        Set<String> set = this.LIZLLL;
        if (c1842120xvb != null) {
            str = c1842120xvb.LIZ;
        } else {
            str = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(set, str)) {
            Set<String> set2 = this.LIZLLL;
            if (c1842120xvb == null || (str2 = c1842120xvb.LIZ) == null) {
                str2 = "";
            }
            set2.add(str2);
            for (View view : ViewExtensionKt.LIZ(container)) {
                if (view instanceof GroupMemberTagContainer) {
                    ((GroupMemberTagContainer) view).LIZJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1838620xpx
    public final View LJ(Context context, C1749060vVV tagData, C1842120xvb model) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        Intrinsics.checkNotNullParameter(model, "model");
        int i = tagData.LIZ;
        if (i == TagType.IDENTITY.getValue()) {
            if (((Boolean) this.LIZJ.getValue()).booleanValue()) {
                return new GroupMemberTagContainer(context, null);
            }
            return new C042U(context);
        }
        if (i == TagType.ACTIVE.getValue()) {
            return new C042U(context);
        }
        if (i == TagType.FANS_VALUE.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1cb8, null, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        if (i == TagType.ROLE.getValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1cc8, null, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.widget.TextView");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        }
        if (i != TagType.MEMBER_TAG.getValue()) {
            return null;
        }
        return new GroupMemberTagContainer(context, null);
    }

    @Override // X.InterfaceC1838620xpx
    public final void LJFF(View tagView, C1749060vVV tagData, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(tagView, "tagView");
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
        IMMember iMMember = (IMMember) obj;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMMember.getConversationId());
        int i = tagData.LIZ;
        if (i == TagType.IDENTITY.getValue()) {
            if (((Boolean) this.LIZJ.getValue()).booleanValue()) {
                Set<String> set = GroupMemberTagHelper.LIZ;
                List<UserTagModel> listLIZJ = GroupMemberTagHelper.LIZJ(this.LIZ.LIZ, iMMember, CollectionsKt__CollectionsJVMKt.listOf(GroupMemberTagHelper.TagType.IDENTITY));
                C1712560uYd c1712560uYd = new C1712560uYd();
                c1712560uYd.LIZIZ(GroupMemberTagView.f);
                c1712560uYd.LIZ.LIZJ = true;
                c1712560uYd.LIZ(this.LIZ.LIZ);
                c1712560uYd.LIZ.LJ = iMMember;
                C1712550uYc c1712550uYc = c1712560uYd.LIZ;
                c1712550uYc.LJFF = "delete_group_member_list";
                ((GroupMemberTagContainer) tagView).LIZ(listLIZJ, c1712550uYc);
                return;
            }
            C1724400urj.LIZLLL(iMMember, (TextView) tagView, null);
            return;
        }
        if (i == TagType.ACTIVE.getValue()) {
            C1724400urj.LIZ(iMMember, conversationLJII, (TextView) tagView);
            return;
        }
        if (i == TagType.FANS_VALUE.getValue()) {
            C1724400urj.LIZIZ(iMMember, conversationLJII, 2, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id.kng), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id.r4e), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id.zev), null);
            return;
        }
        if (i == TagType.ROLE.getValue()) {
            ((TextView) tagView).setText(iMMember.getRoleTag());
            return;
        }
        if (i != TagType.MEMBER_TAG.getValue()) {
            return;
        }
        Set<String> set2 = GroupMemberTagHelper.LIZ;
        List<UserTagModel> listLIZJ2 = GroupMemberTagHelper.LIZJ(this.LIZ.LIZ, iMMember, CollectionsKt__CollectionsJVMKt.listOf(GroupMemberTagHelper.TagType.MEMBER_TAG));
        C1712560uYd c1712560uYd2 = new C1712560uYd();
        c1712560uYd2.LIZIZ(GroupMemberTagView.f);
        c1712560uYd2.LIZ.LIZJ = true;
        c1712560uYd2.LIZ(this.LIZ.LIZ);
        c1712560uYd2.LIZ.LJ = iMMember;
        C1712550uYc c1712550uYc2 = c1712560uYd2.LIZ;
        c1712550uYc2.LJFF = "delete_group_member_list";
        ((GroupMemberTagContainer) tagView).LIZ(listLIZJ2, c1712550uYc2);
    }
}
