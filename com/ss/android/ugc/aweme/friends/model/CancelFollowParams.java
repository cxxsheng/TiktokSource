package com.ss.android.ugc.aweme.friends.model;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CancelFollowParams {
    public final Function0<Unit> cancelDoubleFollowListener;
    public final String enterFrom;
    public final String enterMethod;
    public final String previousPage;
    public final String relationTag;
    public final boolean showNotSeeSecondChooseDialog;
    public final User user;

    public CancelFollowParams() {
        throw null;
    }

    public final Function0<Unit> LIZ() {
        return this.cancelDoubleFollowListener;
    }

    public final String LIZIZ() {
        return this.enterFrom;
    }

    public final String LIZJ() {
        return this.enterMethod;
    }

    public final String LIZLLL() {
        return this.previousPage;
    }

    public final String LJ() {
        return this.relationTag;
    }

    public final boolean LJFF() {
        return this.showNotSeeSecondChooseDialog;
    }

    public final User LJI() {
        return this.user;
    }

    public CancelFollowParams(User user, String enterFrom, Function0 cancelDoubleFollowListener) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(cancelDoubleFollowListener, "cancelDoubleFollowListener");
        this.user = user;
        this.enterFrom = enterFrom;
        this.previousPage = "";
        this.showNotSeeSecondChooseDialog = false;
        this.relationTag = null;
        this.enterMethod = null;
        this.cancelDoubleFollowListener = cancelDoubleFollowListener;
    }
}
