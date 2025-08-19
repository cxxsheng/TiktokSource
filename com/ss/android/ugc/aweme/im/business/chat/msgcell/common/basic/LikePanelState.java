package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.AbstractC1707130uPs;
import X.C05I4;
import X.C0UVH;
import X.InterfaceC1449805fB;
import X.InterfaceC1702280uI3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LikePanelState extends C05I4 {
    public final C0UVH data;
    public final AbstractC1707130uPs hadesRoom;
    public final Boolean isSender;
    public final InterfaceC1449805fB likeAndReadJumpInteractor;
    public final LikeClickInteractor likeClickInteractor;
    public final InterfaceC1702280uI3 likePanelShowExpandInteractor;
    public final boolean showGuide;

    public final LikePanelState copy(C0UVH c0uvh, boolean z, Boolean bool, LikeClickInteractor likeClickInteractor, InterfaceC1449805fB interfaceC1449805fB, InterfaceC1702280uI3 interfaceC1702280uI3, AbstractC1707130uPs abstractC1707130uPs) {
        return new LikePanelState(c0uvh, z, bool, likeClickInteractor, interfaceC1449805fB, interfaceC1702280uI3, abstractC1707130uPs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LikePanelState)) {
            return false;
        }
        LikePanelState likePanelState = (LikePanelState) obj;
        return Intrinsics.areEqual(this.data, likePanelState.data) && this.showGuide == likePanelState.showGuide && Intrinsics.areEqual(this.isSender, likePanelState.isSender) && Intrinsics.areEqual(this.likeClickInteractor, likePanelState.likeClickInteractor) && Intrinsics.areEqual(this.likeAndReadJumpInteractor, likePanelState.likeAndReadJumpInteractor) && Intrinsics.areEqual(this.likePanelShowExpandInteractor, likePanelState.likePanelShowExpandInteractor) && Intrinsics.areEqual(this.hadesRoom, likePanelState.hadesRoom);
    }

    public int hashCode() {
        C0UVH c0uvh = this.data;
        int iHashCode = (((c0uvh == null ? 0 : c0uvh.hashCode()) * 31) + (this.showGuide ? 1231 : 1237)) * 31;
        Boolean bool = this.isSender;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        LikeClickInteractor likeClickInteractor = this.likeClickInteractor;
        int iHashCode3 = (iHashCode2 + (likeClickInteractor == null ? 0 : likeClickInteractor.hashCode())) * 31;
        InterfaceC1449805fB interfaceC1449805fB = this.likeAndReadJumpInteractor;
        int iHashCode4 = (iHashCode3 + (interfaceC1449805fB == null ? 0 : interfaceC1449805fB.hashCode())) * 31;
        InterfaceC1702280uI3 interfaceC1702280uI3 = this.likePanelShowExpandInteractor;
        int iHashCode5 = (iHashCode4 + (interfaceC1702280uI3 == null ? 0 : interfaceC1702280uI3.hashCode())) * 31;
        AbstractC1707130uPs abstractC1707130uPs = this.hadesRoom;
        return iHashCode5 + (abstractC1707130uPs != null ? abstractC1707130uPs.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikePanelState(data=");
        sb.append(this.data);
        sb.append(", showGuide=");
        sb.append(this.showGuide);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", likeClickInteractor=");
        sb.append(this.likeClickInteractor);
        sb.append(", likeAndReadJumpInteractor=");
        sb.append(this.likeAndReadJumpInteractor);
        sb.append(", likePanelShowExpandInteractor=");
        sb.append(this.likePanelShowExpandInteractor);
        sb.append(", hadesRoom=");
        sb.append(this.hadesRoom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0UVH getData() {
        return this.data;
    }

    public final AbstractC1707130uPs getHadesRoom() {
        return this.hadesRoom;
    }

    public final InterfaceC1449805fB getLikeAndReadJumpInteractor() {
        return this.likeAndReadJumpInteractor;
    }

    public final LikeClickInteractor getLikeClickInteractor() {
        return this.likeClickInteractor;
    }

    public final InterfaceC1702280uI3 getLikePanelShowExpandInteractor() {
        return this.likePanelShowExpandInteractor;
    }

    public final boolean getShowGuide() {
        return this.showGuide;
    }

    public final Boolean isSender() {
        return this.isSender;
    }

    public LikePanelState() {
        this(null, false, null, null, null, null, null);
    }

    public LikePanelState(C0UVH c0uvh, boolean z, Boolean bool, LikeClickInteractor likeClickInteractor, InterfaceC1449805fB interfaceC1449805fB, InterfaceC1702280uI3 interfaceC1702280uI3, AbstractC1707130uPs abstractC1707130uPs) {
        this.data = c0uvh;
        this.showGuide = z;
        this.isSender = bool;
        this.likeClickInteractor = likeClickInteractor;
        this.likeAndReadJumpInteractor = interfaceC1449805fB;
        this.likePanelShowExpandInteractor = interfaceC1702280uI3;
        this.hadesRoom = abstractC1707130uPs;
    }
}
