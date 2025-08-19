package com.ss.android.ugc.aweme.im.service.model;

import com.bd.im.model.xr.StartCallPointer;
import com.bd.im.model.xr.XrMobParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StartIMSingleCallParams extends StartIMCallBaseParams {
    public final Long convShortId;
    public final ApplyEffectParams effectParams;
    public final FlowerTaskParams flowerTaskParams;
    public Long fromUid;
    public final String toSecUid;
    public final IMUser toUser;
    public final User toUserProfile;

    /* loaded from: classes29.dex */
    public static final class ApplyEffectParams implements Serializable {
        public final String otherApplyEffect;
        public final String selfApplyEffect;

        public final String getOtherApplyEffect() {
            return this.otherApplyEffect;
        }

        public final String getSelfApplyEffect() {
            return this.selfApplyEffect;
        }

        public ApplyEffectParams() {
            this(null, null);
        }

        public ApplyEffectParams(String str, String str2) {
            this.selfApplyEffect = str;
            this.otherApplyEffect = str2;
        }
    }

    public static final class FlowerTaskParams implements Serializable {
        public final String flowerTaskEnterFrom;
        public final String flowerTaskToken;
        public final String flowerTaskUniqueId;
        public final Integer taskType;

        public final String getFlowerTaskEnterFrom() {
            return this.flowerTaskEnterFrom;
        }

        public final String getFlowerTaskToken() {
            return this.flowerTaskToken;
        }

        public final String getFlowerTaskUniqueId() {
            return this.flowerTaskUniqueId;
        }

        public final Integer getTaskType() {
            return this.taskType;
        }

        public FlowerTaskParams() {
            this(null, null, null, null);
        }

        public FlowerTaskParams(Integer num, String str, String str2, String str3) {
            this.taskType = num;
            this.flowerTaskEnterFrom = str;
            this.flowerTaskToken = str2;
            this.flowerTaskUniqueId = str3;
        }
    }

    public final Long getConvShortId() {
        return this.convShortId;
    }

    public final ApplyEffectParams getEffectParams() {
        return this.effectParams;
    }

    public final FlowerTaskParams getFlowerTaskParams() {
        return this.flowerTaskParams;
    }

    public final Long getFromUid() {
        return this.fromUid;
    }

    public final String getToSecUid() {
        return this.toSecUid;
    }

    public final IMUser getToUser() {
        return this.toUser;
    }

    public final User getToUserProfile() {
        return this.toUserProfile;
    }

    public final void setFromUid(Long l) {
        this.fromUid = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartIMSingleCallParams(IMUser iMUser, User user, Long l, boolean z, String clickFrom, String enterFrom, int i, Integer num, String str, boolean z2, FlowerTaskParams flowerTaskParams, HashMap<String, Object> map, String str2, ApplyEffectParams applyEffectParams, Long l2, String str3, XrMobParams xrMobParams) {
        super(enterFrom, clickFrom, z, i, num, str, z2, map, str2, xrMobParams);
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.toUser = iMUser;
        this.toUserProfile = user;
        this.fromUid = l;
        this.flowerTaskParams = flowerTaskParams;
        this.effectParams = applyEffectParams;
        this.convShortId = l2;
        this.toSecUid = str3;
        StartCallPointer startCallPointer = getStartCallPointer();
        if (startCallPointer != null) {
            startCallPointer.setCallType(0);
        }
    }
}
