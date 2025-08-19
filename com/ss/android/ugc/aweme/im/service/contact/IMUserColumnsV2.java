package com.ss.android.ugc.aweme.im.service.contact;

import com.ss.android.ugc.aweme.im.service.contact.model.IMUserDataElement;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public abstract class IMUserColumnsV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMUserColumnsV2[] $VALUES;
    public static final IMUserColumnsV2 BLOCK;
    public static final IMUserColumnsV2 FOLLOW_STATUS;
    public static final IMUserColumnsV2 IM_ACTIVENESS;
    public static final IMUserColumnsV2 NOT_SEE;
    public static final IMUserColumnsV2 NeedBuildFtsIndex;
    public static final IMUserColumnsV2 REMARK_NAME;
    public static final IMUserColumnsV2 USER_LABEL_LAST_UPDATE_TIME;
    public final IMUserDataElement tableSource;

    public IMUserColumnsV2() {
        throw null;
    }

    public static EnumEntries<IMUserColumnsV2> getEntries() {
        return $ENTRIES;
    }

    public abstract /* synthetic */ void copyColumn(IMUser iMUser, IMUser iMUser2);

    public final IMUserDataElement getTableSource() {
        return this.tableSource;
    }

    public static IMUserColumnsV2[] values() {
        return (IMUserColumnsV2[]) $VALUES.clone();
    }

    static {
        IMUserColumnsV2 iMUserColumnsV2 = new IMUserColumnsV2("FOLLOW_STATUS", 0) { // from class: com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2.FOLLOW_STATUS
            {
                IMUserDataElement iMUserDataElement = IMUserDataElement.Follow;
            }

            @Override // com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2
            public void copyColumn(IMUser from, IMUser to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setFollowStatus(from.getFollowStatus());
            }
        };
        FOLLOW_STATUS = iMUserColumnsV2;
        IMUserColumnsV2 iMUserColumnsV22 = new IMUserColumnsV2("IM_ACTIVENESS", 1) { // from class: com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2.IM_ACTIVENESS
            {
                IMUserDataElement iMUserDataElement = IMUserDataElement.IMBizInfo;
            }

            @Override // com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2
            public void copyColumn(IMUser from, IMUser to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setImActiveLevel(from.getImActiveLevel());
            }
        };
        IM_ACTIVENESS = iMUserColumnsV22;
        IMUserColumnsV2 iMUserColumnsV23 = new IMUserColumnsV2("USER_LABEL_LAST_UPDATE_TIME", 2) { // from class: com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2.USER_LABEL_LAST_UPDATE_TIME
            {
                IMUserDataElement iMUserDataElement = IMUserDataElement.IMBizInfo;
            }

            @Override // com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2
            public void copyColumn(IMUser from, IMUser to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setLastUpdateUserLabelInfoTime(from.getLastUpdateUserLabelInfoTime());
            }
        };
        USER_LABEL_LAST_UPDATE_TIME = iMUserColumnsV23;
        IMUserColumnsV2 iMUserColumnsV24 = new IMUserColumnsV2("NeedBuildFtsIndex", 3) { // from class: com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2.NeedBuildFtsIndex
            {
                IMUserDataElement iMUserDataElement = IMUserDataElement.IMBizInfo;
            }

            @Override // com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2
            public void copyColumn(IMUser from, IMUser to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setNeedBuildFtsIndex(from.getNeedBuildFtsIndex());
            }
        };
        NeedBuildFtsIndex = iMUserColumnsV24;
        IMUserColumnsV2 iMUserColumnsV25 = new IMUserColumnsV2("REMARK_NAME", 4) { // from class: com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2.REMARK_NAME
            {
                IMUserDataElement iMUserDataElement = IMUserDataElement.UserDetail;
            }

            @Override // com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2
            public void copyColumn(IMUser from, IMUser to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setRemarkName(from.getRemarkName());
            }
        };
        REMARK_NAME = iMUserColumnsV25;
        IMUserColumnsV2 iMUserColumnsV26 = new IMUserColumnsV2("BLOCK", 5) { // from class: com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2.BLOCK
            {
                IMUserDataElement iMUserDataElement = IMUserDataElement.Block;
            }

            @Override // com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2
            public void copyColumn(IMUser from, IMUser to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setBlock(from.isBlock());
            }
        };
        BLOCK = iMUserColumnsV26;
        IMUserColumnsV2 iMUserColumnsV27 = new IMUserColumnsV2("NOT_SEE", 6) { // from class: com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2.NOT_SEE
            {
                IMUserDataElement iMUserDataElement = IMUserDataElement.NotSee;
            }

            @Override // com.ss.android.ugc.aweme.im.service.contact.IMUserColumnsV2
            public void copyColumn(IMUser from, IMUser to) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                to.setUserNotSee(from.getUserNotSee());
            }
        };
        NOT_SEE = iMUserColumnsV27;
        IMUserColumnsV2[] iMUserColumnsV2Arr = {iMUserColumnsV2, iMUserColumnsV22, iMUserColumnsV23, iMUserColumnsV24, iMUserColumnsV25, iMUserColumnsV26, iMUserColumnsV27};
        $VALUES = iMUserColumnsV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMUserColumnsV2Arr);
    }

    public static IMUserColumnsV2 valueOf(String str) {
        return (IMUserColumnsV2) Enum.valueOf(IMUserColumnsV2.class, str);
    }

    public IMUserColumnsV2(String str, int i, IMUserDataElement iMUserDataElement, DefaultConstructorMarker defaultConstructorMarker) {
        this.tableSource = iMUserDataElement;
    }
}
