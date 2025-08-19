package com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean;

import X.C2238351CcQ;
import X.C2238361CcR;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ProfileVisitorListParameters implements Serializable {
    public static final C2238361CcR Companion = new Object() { // from class: X.1CcR
    };
    public final int addressBookAccess;
    public final int count;
    public final int filterCount;
    public final long unreadCursor;

    public final int getAddressBookAccess() {
        return this.addressBookAccess;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getFilterCount() {
        return this.filterCount;
    }

    public final long getUnreadCursor() {
        return this.unreadCursor;
    }

    @JvmStatic
    public static final ProfileVisitorListParameters build() {
        Companion.getClass();
        return new ProfileVisitorListParameters(new C2238351CcQ(), null);
    }

    @JvmStatic
    public static final ProfileVisitorListParameters build(Function1<? super C2238351CcQ, Unit> block) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        C2238351CcQ c2238351CcQ = new C2238351CcQ();
        block.invoke(c2238351CcQ);
        return new ProfileVisitorListParameters(c2238351CcQ, null);
    }

    public ProfileVisitorListParameters(C2238351CcQ c2238351CcQ, DefaultConstructorMarker defaultConstructorMarker) {
        c2238351CcQ.getClass();
        this.count = 20;
        this.unreadCursor = c2238351CcQ.LIZ;
        this.filterCount = c2238351CcQ.LIZIZ;
        this.addressBookAccess = c2238351CcQ.LIZJ;
    }
}
