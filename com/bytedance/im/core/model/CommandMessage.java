package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.ExtData;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CommandMessage {

    @SerializedName("command_type")
    public int LIZ;

    @SerializedName("inbox_type")
    public int LIZIZ;

    @SerializedName("conversation_id")
    public String LIZJ;

    @SerializedName("conversation_type")
    public int LIZLLL;

    @SerializedName("message_id")
    public long LJ;

    @SerializedName("read_index")
    public long LJFF;

    @SerializedName("read_index_v2")
    public long LJI;

    @SerializedName("read_badge_count")
    public int LJII;

    @SerializedName("unread_count")
    public int LJIIIIZZ;

    @SerializedName("conv_unread_union")
    public ConvUnreadUnion LJIIIZ;

    @SerializedName("last_message_index")
    public long LJIIJ;

    @SerializedName("last_message_index_v2")
    public long LJIIJJI;

    @SerializedName("conversation_version")
    public long LJIIL;

    @SerializedName("group_version")
    public long LJIILIIL;

    @SerializedName("added_participant")
    public List<Long> LJIILJJIL;

    @SerializedName("modified_participant")
    public List<Long> LJIILL;

    @SerializedName("removed_participant")
    public List<Long> LJIILLIIL;

    @SerializedName("mute_read_badge_count_info")
    public List<CommandMsgMuteReadBadgeCountInfo> LJIIZILJ;

    @SerializedName("version")
    public long LJIJ;

    @SerializedName("soft_delete")
    public int LJIJI;

    @SerializedName("ext_data")
    public final List<ExtData> LJIJJ;

    @SerializedName("total_thread_important_read_badge_count")
    public int LJIJJLI;

    @SerializedName("thread_important_read_badge_count")
    public int LJIL;

    @SerializedName("updated_participant_info")
    public List<ParticipantDiffInfo> LJJ;

    @SerializedName("member_version")
    public Long LJJI;

    @SerializedName("participants_count")
    public int LJJIFFI;

    @SerializedName("use_diff_data")
    public int LJJII;

    @SerializedName("force_update_conversation")
    public boolean LJJIII;

    @SerializedName("type")
    public int LJJIIJ;

    @SerializedName("userID")
    public List<Long> LJJIIJZLJL;

    @SerializedName("thread_id")
    public String LJJIIZ;

    @SerializedName("thread_short_id")
    public long LJJIIZI;

    @SerializedName("thread_subscribe_status")
    public int LJJIJ;

    @SerializedName("need_pull_conv_info")
    public boolean LJJIJIIJI;

    @SerializedName("source")
    public int LJJIJIIJIL;

    @SerializedName("show_empty_conversation")
    public String LJJIJIL;

    @SerializedName("total_thread_important_badge_count")
    public int LJJIJL;

    public static final class Companion {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandMessage)) {
            return false;
        }
        CommandMessage commandMessage = (CommandMessage) obj;
        return this.LIZ == commandMessage.LIZ && this.LIZIZ == commandMessage.LIZIZ && Intrinsics.areEqual(this.LIZJ, commandMessage.LIZJ) && this.LIZLLL == commandMessage.LIZLLL && this.LJ == commandMessage.LJ && this.LJFF == commandMessage.LJFF && this.LJI == commandMessage.LJI && this.LJII == commandMessage.LJII && this.LJIIIIZZ == commandMessage.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, commandMessage.LJIIIZ) && this.LJIIJ == commandMessage.LJIIJ && this.LJIIJJI == commandMessage.LJIIJJI && this.LJIIL == commandMessage.LJIIL && this.LJIILIIL == commandMessage.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, commandMessage.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, commandMessage.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, commandMessage.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, commandMessage.LJIIZILJ) && this.LJIJ == commandMessage.LJIJ && this.LJIJI == commandMessage.LJIJI && Intrinsics.areEqual(this.LJIJJ, commandMessage.LJIJJ) && this.LJIJJLI == commandMessage.LJIJJLI && this.LJIL == commandMessage.LJIL && Intrinsics.areEqual(this.LJJ, commandMessage.LJJ) && Intrinsics.areEqual(this.LJJI, commandMessage.LJJI) && this.LJJIFFI == commandMessage.LJJIFFI && this.LJJII == commandMessage.LJJII && this.LJJIII == commandMessage.LJJIII && this.LJJIIJ == commandMessage.LJJIIJ && Intrinsics.areEqual(this.LJJIIJZLJL, commandMessage.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, commandMessage.LJJIIZ) && this.LJJIIZI == commandMessage.LJJIIZI && this.LJJIJ == commandMessage.LJJIJ && this.LJJIJIIJI == commandMessage.LJJIJIIJI && this.LJJIJIIJIL == commandMessage.LJJIJIIJIL && Intrinsics.areEqual(this.LJJIJIL, commandMessage.LJJIJIL) && this.LJJIJL == commandMessage.LJJIJL;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJI;
        int i4 = (((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        ConvUnreadUnion convUnreadUnion = this.LJIIIZ;
        int iHashCode2 = convUnreadUnion == null ? 0 : convUnreadUnion.hashCode();
        long j4 = this.LJIIJ;
        int i5 = (((i4 + iHashCode2) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIJJI;
        int i6 = (i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJIIL;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.LJIILIIL;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        List<Long> list = this.LJIILJJIL;
        int iHashCode3 = (i8 + (list == null ? 0 : list.hashCode())) * 31;
        List<Long> list2 = this.LJIILL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Long> list3 = this.LJIILLIIL;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<CommandMsgMuteReadBadgeCountInfo> list4 = this.LJIIZILJ;
        int iHashCode6 = list4 == null ? 0 : list4.hashCode();
        long j8 = this.LJIJ;
        int i9 = (((((iHashCode5 + iHashCode6) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.LJIJI) * 31;
        List<ExtData> list5 = this.LJIJJ;
        int iHashCode7 = (((((i9 + (list5 == null ? 0 : list5.hashCode())) * 31) + this.LJIJJLI) * 31) + this.LJIL) * 31;
        List<ParticipantDiffInfo> list6 = this.LJJ;
        int iHashCode8 = (iHashCode7 + (list6 == null ? 0 : list6.hashCode())) * 31;
        Long l = this.LJJI;
        int iHashCode9 = (((((((((iHashCode8 + (l == null ? 0 : l.hashCode())) * 31) + this.LJJIFFI) * 31) + this.LJJII) * 31) + (this.LJJIII ? 1231 : 1237)) * 31) + this.LJJIIJ) * 31;
        List<Long> list7 = this.LJJIIJZLJL;
        int iHashCode10 = (iHashCode9 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str2 = this.LJJIIZ;
        int iHashCode11 = str2 != null ? str2.hashCode() : 0;
        long j9 = this.LJJIIZI;
        return ((((((((((((iHashCode10 + iHashCode11) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.LJJIJ) * 31) + (this.LJJIJIIJI ? 1231 : 1237)) * 31) + this.LJJIJIIJIL) * 31) + this.LJJIJIL.hashCode()) * 31) + this.LJJIJL;
    }

    public final String toString() {
        return "CommandMessage(type=" + this.LIZ + ", inboxType=" + this.LIZIZ + ", conversationId=" + this.LIZJ + ", conversationType=" + this.LIZLLL + ", msgId=" + this.LJ + ", readIndex=" + this.LJFF + ", readIndexV2=" + this.LJI + ", readBadgeCount=" + this.LJII + ", unreadCount=" + this.LJIIIIZZ + ", convUnreadUnion=" + this.LJIIIZ + ", lastMsgIndex=" + this.LJIIJ + ", lastMsgIndexV2=" + this.LJIIJJI + ", conversationVersion=" + this.LJIIL + ", groupVersion=" + this.LJIILIIL + ", addedMembers=" + this.LJIILJJIL + ", modifiedMembers=" + this.LJIILL + ", removedMembers=" + this.LJIILLIIL + ", muteReadBadgeCountInfos=" + this.LJIIZILJ + ", version=" + this.LJIJ + ", softDelete=" + this.LJIJI + ", extDataList=" + this.LJIJJ + ", totalThreadImportantReadBadgeCount=" + this.LJIJJLI + ", threadImportantReadBadgeCount=" + this.LJIL + ", updatedParticipantInfo=" + this.LJJ + ", memberVersion=" + this.LJJI + ", participantsCount=" + this.LJJIFFI + ", useDiffData=" + this.LJJII + ", forceUpdateConversation=" + this.LJJIII + ", blockType=" + this.LJJIIJ + ", userIdList=" + this.LJJIIJZLJL + ", threadId=" + this.LJJIIZ + ", threadShortId=" + this.LJJIIZI + ", threadSubscribeStatus=" + this.LJJIJ + ", needPullConvInfo=" + this.LJJIJIIJI + ", source=" + this.LJJIJIIJIL + ", showEmptyConversation=" + this.LJJIJIL + ", totalThreadImportantBadgeCount=" + this.LJJIJL + ')';
    }

    static {
        new Companion();
    }

    public CommandMessage() {
        this(0, 0, null, 0, 0L, 0L, 0L, 0, 0, null, 0L, 0L, 0L, 0L, null, null, null, null, 0L, 0, null, 0, 0, null, null, 0, 0, false, 0, null, null, 0L, 0, false, 0, "", 0);
    }

    public CommandMessage(int i, int i2, String str, int i3, long j, long j2, long j3, int i4, int i5, ConvUnreadUnion convUnreadUnion, long j4, long j5, long j6, long j7, List<Long> list, List<Long> list2, List<Long> list3, List<CommandMsgMuteReadBadgeCountInfo> list4, long j8, int i6, List<ExtData> list5, int i7, int i8, List<ParticipantDiffInfo> list6, Long l, int i9, int i10, boolean z, int i11, List<Long> list7, String str2, long j9, int i12, boolean z2, int i13, String showEmptyConversation, int i14) {
        Intrinsics.checkNotNullParameter(showEmptyConversation, "showEmptyConversation");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = i3;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = j3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = convUnreadUnion;
        this.LJIIJ = j4;
        this.LJIIJJI = j5;
        this.LJIIL = j6;
        this.LJIILIIL = j7;
        this.LJIILJJIL = list;
        this.LJIILL = list2;
        this.LJIILLIIL = list3;
        this.LJIIZILJ = list4;
        this.LJIJ = j8;
        this.LJIJI = i6;
        this.LJIJJ = list5;
        this.LJIJJLI = i7;
        this.LJIL = i8;
        this.LJJ = list6;
        this.LJJI = l;
        this.LJJIFFI = i9;
        this.LJJII = i10;
        this.LJJIII = z;
        this.LJJIIJ = i11;
        this.LJJIIJZLJL = list7;
        this.LJJIIZ = str2;
        this.LJJIIZI = j9;
        this.LJJIJ = i12;
        this.LJJIJIIJI = z2;
        this.LJJIJIIJIL = i13;
        this.LJJIJIL = showEmptyConversation;
        this.LJJIJL = i14;
    }
}
