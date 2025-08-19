package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.AbstractC397190Fb0;
import X.C1733480v6N;
import X.InterfaceC1854380yFN;
import Y.ACallableS4S1100000_8;
import Y.AContinuationS660S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS79S0110000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupMemberVideoChatViewModel extends AbstractC397190Fb0<Object> implements InterfaceC1854380yFN {
    public boolean A;
    public String C;

    /* renamed from: t, reason: collision with root package name */
    public String f10743t;
    public final List<IMContact> u = new ArrayList();
    public final List<IMContact> v = new ArrayList();
    public final List<IMContact> w = new ArrayList();
    public List<IMContact> x = new ArrayList();
    public final List<IMContact> y = new ArrayList();
    public final List<IMContact> z = new ArrayList();
    public boolean B = true;

    @Override // X.InterfaceC1854380yFN
    public final void bF(C1733480v6N fetchedResult) {
        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ChatVideoMemberType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ChatVideoMemberType[] $VALUES;
        public static final ChatVideoMemberType ACTIVE;
        public static final ChatVideoMemberType IN_ROOM;
        public static final ChatVideoMemberType REST;
        public static final ChatVideoMemberType UNDEFINE;
        public final int value;

        public static EnumEntries<ChatVideoMemberType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ChatVideoMemberType[] values() {
            return (ChatVideoMemberType[]) $VALUES.clone();
        }

        static {
            ChatVideoMemberType chatVideoMemberType = new ChatVideoMemberType("UNDEFINE", 0, 0);
            UNDEFINE = chatVideoMemberType;
            ChatVideoMemberType chatVideoMemberType2 = new ChatVideoMemberType("IN_ROOM", 1, 1);
            IN_ROOM = chatVideoMemberType2;
            ChatVideoMemberType chatVideoMemberType3 = new ChatVideoMemberType("ACTIVE", 2, 2);
            ACTIVE = chatVideoMemberType3;
            ChatVideoMemberType chatVideoMemberType4 = new ChatVideoMemberType("REST", 3, 3);
            REST = chatVideoMemberType4;
            ChatVideoMemberType[] chatVideoMemberTypeArr = {chatVideoMemberType, chatVideoMemberType2, chatVideoMemberType3, chatVideoMemberType4};
            $VALUES = chatVideoMemberTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(chatVideoMemberTypeArr);
        }

        public static ChatVideoMemberType valueOf(String str) {
            return (ChatVideoMemberType) Enum.valueOf(ChatVideoMemberType.class, str);
        }

        public ChatVideoMemberType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        fy(false);
    }

    @Override // X.AbstractC397190Fb0, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((ArrayList) this.u).clear();
        this.f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
        ((ArrayList) this.y).clear();
        ((ArrayList) this.z).clear();
    }

    public final void fy(boolean z) {
        String str = this.f10743t;
        if (str != null) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIIL(str, new ALambdaS79S0110000_8(this, z, 7));
        }
    }

    @Override // X.InterfaceC1854380yFN
    public final void ML(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupMemberVideoChatViewModel onUserActiveStatusFetchError: ");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    public final int xl1(IMContact imContact) {
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        if (((ArrayList) this.v).contains(imContact)) {
            return ChatVideoMemberType.IN_ROOM.getValue();
        }
        if (((ArrayList) this.w).contains(imContact)) {
            return ChatVideoMemberType.ACTIVE.getValue();
        }
        if (this.x.contains(imContact)) {
            return ChatVideoMemberType.REST.getValue();
        }
        return ChatVideoMemberType.UNDEFINE.getValue();
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        IMContact iMContact;
        List<IMContact> value;
        if (str != null) {
            this.n.postValue(str);
            if (this.g.getValue() != null && (!r0.isEmpty())) {
                List<IMContact> value2 = this.g.getValue();
                IMContact iMContact2 = null;
                if (value2 != null) {
                    iMContact = value2.get(0);
                } else {
                    iMContact = null;
                }
                if (iMContact instanceof IMUser) {
                    List<IMContact> value3 = this.g.getValue();
                    if (value3 != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value3, 10));
                        for (IMContact iMContact3 : value3) {
                            Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                            arrayList.add(iMContact3);
                        }
                        ImTask.callInBackground("GroupMemberVideoChatViewModel_search", new ACallableS4S1100000_8(arrayList, str, 5)).continueWith(new AContinuationS660S0100000_8(this, 6));
                        return;
                    }
                    return;
                }
                List<IMContact> value4 = this.g.getValue();
                if (value4 != null) {
                    iMContact2 = value4.get(0);
                }
                if ((iMContact2 instanceof IMMember) && (value = this.g.getValue()) != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                    for (IMContact iMContact4 : value) {
                        Intrinsics.checkNotNull(iMContact4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                        arrayList2.add(iMContact4);
                    }
                    ImTask.callInBackground("GroupMemberVideoChatViewModel_search", new ACallableS4S1100000_8(arrayList2, str, 6)).continueWith(new AContinuationS660S0100000_8(this, 7));
                    return;
                }
                return;
            }
            return;
        }
        this.n.postValue("");
        this.i.postValue(CollectionsKt__CollectionsKt.emptyList());
    }
}
