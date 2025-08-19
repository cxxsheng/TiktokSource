package com.ss.android.ugc.aweme.userservice.api;

import X.C19342910fA;
import X.C19343010fB;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes33.dex */
public final class SyncConfig implements Serializable {
    public static final C19343010fB Companion = new C19343010fB();
    public final boolean avatarTrust;
    public final boolean blockStatusTrust;
    public final boolean followStatusTrust;
    public final boolean followerStatusTrust;
    public final boolean remarkNameTrust;
    public final String syncScene;

    @JvmStatic
    public static final SyncConfig build(Function1<? super C19342910fA, Unit> function1) {
        Companion.getClass();
        return C19343010fB.LIZ(function1);
    }

    public final boolean getAvatarTrust() {
        return this.avatarTrust;
    }

    public final boolean getBlockStatusTrust() {
        return this.blockStatusTrust;
    }

    public final boolean getFollowStatusTrust() {
        return this.followStatusTrust;
    }

    public final boolean getFollowerStatusTrust() {
        return this.followerStatusTrust;
    }

    public final boolean getRemarkNameTrust() {
        return this.remarkNameTrust;
    }

    public final String getSyncScene() {
        return this.syncScene;
    }

    @JvmStatic
    public static final SyncConfig build() {
        Companion.getClass();
        return C19343010fB.LIZ(AFLambdaS396S0000000_38.get$arr$(842));
    }

    public SyncConfig(C19342910fA c19342910fA, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!c19342910fA.LIZ && !c19342910fA.LJ) {
            z = false;
        } else {
            z = true;
        }
        this.avatarTrust = z;
        if (!c19342910fA.LIZIZ && !c19342910fA.LJ) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.remarkNameTrust = z2;
        if (!c19342910fA.LIZJ && !c19342910fA.LJ) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.followStatusTrust = z3;
        if (!c19342910fA.LIZLLL && !c19342910fA.LJ) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.followerStatusTrust = z4;
        this.blockStatusTrust = c19342910fA.LJ;
        this.syncScene = c19342910fA.LJFF;
    }
}
