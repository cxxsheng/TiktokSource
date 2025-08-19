package com.ss.android.ugc.aweme.im.group.impl.common.picker;

import X.C1107004En;
import X.C1730410v1Q;
import X.C1842120xvb;
import X.C1843510xxq;
import X.C1843520xxr;
import X.C1843530xxs;
import X.C1843560xxv;
import X.C2072607xR;
import X.C319460CXl;
import X.InterfaceC1838040xp1;
import Y.AObjectS128S0000000_36;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class GroupMemberCommonAvatarRender extends C1843510xxq {
    public final C1843560xxv LIZJ;
    public final C2072607xR LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BadgeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BadgeType[] $VALUES;
        public static final BadgeType ACTIVE;
        public static final BadgeType VERIFY;
        public final int value;

        public static EnumEntries<BadgeType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static BadgeType[] values() {
            return (BadgeType[]) $VALUES.clone();
        }

        static {
            BadgeType badgeType = new BadgeType("VERIFY", 0, 1);
            VERIFY = badgeType;
            BadgeType badgeType2 = new BadgeType("ACTIVE", 1, 2);
            ACTIVE = badgeType2;
            BadgeType[] badgeTypeArr = {badgeType, badgeType2};
            $VALUES = badgeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(badgeTypeArr);
        }

        public static BadgeType valueOf(String str) {
            return (BadgeType) Enum.valueOf(BadgeType.class, str);
        }

        public BadgeType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.C1843510xxq, X.InterfaceC1838610xpw
    public final C2072607xR LIZ() {
        return this.LIZLLL;
    }

    public GroupMemberCommonAvatarRender() {
        C1843560xxv c1843560xxv = new C1843560xxv();
        super(false);
        this.LIZJ = c1843560xxv;
        this.LIZLLL = new C2072607xR();
    }

    @Override // X.C1843510xxq, X.InterfaceC1838610xpw
    public final List<C319460CXl> LJ(C1842120xvb model) {
        IMMember iMMember;
        Intrinsics.checkNotNullParameter(model, "model");
        Object obj = model.LIZJ;
        if (!(obj instanceof IMMember) || (iMMember = (IMMember) obj) == null) {
            return null;
        }
        Set<BadgeType> set = this.LIZJ.LIZ;
        BadgeType badgeType = BadgeType.VERIFY;
        if (set.contains(badgeType)) {
            C1730410v1Q accountVerifyInfoFromUser = PlatformAbility.LIZIZ.getAccount().getAccountVerifyInfoFromUser(IMUser.toUser(iMMember.getImUser()), new AObjectS128S0000000_36(2));
            if (accountVerifyInfoFromUser != null && accountVerifyInfoFromUser.LIZIZ >= 0) {
                return CollectionsKt__CollectionsJVMKt.listOf(new C319460CXl(badgeType.getValue(), null));
            }
        }
        Set<BadgeType> set2 = this.LIZJ.LIZ;
        BadgeType badgeType2 = BadgeType.ACTIVE;
        if (!set2.contains(badgeType2) || !GroupMemberManager.LJ.contains(iMMember.getSecUid())) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C319460CXl(badgeType2.getValue(), null));
    }

    @Override // X.C1843510xxq, X.InterfaceC1838610xpw
    public final void LIZIZ(View badgeView, C319460CXl badgeData, C1842120xvb model) {
        C1843520xxr c1843520xxr;
        Intrinsics.checkNotNullParameter(badgeView, "badgeView");
        Intrinsics.checkNotNullParameter(badgeData, "badgeData");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNull(model.LIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
        ImageView imageView = null;
        if (badgeData.LIZ == BadgeType.VERIFY.getValue()) {
            if (badgeView instanceof ImageView) {
                imageView = (ImageView) badgeView;
            }
            Object obj = model.LIZJ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
            C1843530xxs.LIZ(imageView, ((IMMember) obj).getImUser());
            return;
        }
        if (!(badgeView instanceof C1843520xxr) || (c1843520xxr = (C1843520xxr) badgeView) == null) {
            return;
        }
        c1843520xxr.LIZ(model);
    }

    @Override // X.C1843510xxq, X.InterfaceC1838610xpw
    public final View LIZJ(Context context, C319460CXl badgeData, C1842120xvb model, InterfaceC1838040xp1 interfaceC1838040xp1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(badgeData, "badgeData");
        Intrinsics.checkNotNullParameter(model, "model");
        int i = badgeData.LIZ;
        if (i == BadgeType.VERIFY.getValue()) {
            return new C1107004En(context, null, null, false);
        }
        if (i != BadgeType.ACTIVE.getValue()) {
            return null;
        }
        return new C1843520xxr(context, interfaceC1838040xp1, false, 10);
    }
}
