package com.ss.android.ugc.aweme.promotion.campaign.bean;

import X.C1105660ell;
import X.C1105680eln;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes19.dex */
public final class FamiliarActivityTriggerParam implements Serializable {
    public static final C1105680eln Companion = new Object() { // from class: X.0eln
    };
    public final String activityId;
    public final boolean clearTaskByBizCode;
    public final String enterFrom;
    public final int isSecret;
    public final String itemId;
    public boolean noDialog;
    public final boolean remindUserWhenResponseBack;
    public final String taskToken;
    public final String toUserId;
    public final String topic;

    public final String getActivityId() {
        return this.activityId;
    }

    public final boolean getClearTaskByBizCode() {
        return this.clearTaskByBizCode;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final boolean getNoDialog() {
        return this.noDialog;
    }

    public final boolean getRemindUserWhenResponseBack() {
        return this.remindUserWhenResponseBack;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final int isSecret() {
        return this.isSecret;
    }

    @JvmStatic
    public static final FamiliarActivityTriggerParam build() {
        Companion.getClass();
        return new C1105660ell().LIZ();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            activityId = ");
        sb.append(this.activityId);
        sb.append("\n            topic = ");
        sb.append(this.topic);
        sb.append("\n            toUserId = ");
        sb.append(this.toUserId);
        sb.append("\n            isSecret = ");
        sb.append(this.isSecret);
        sb.append("\n            itemId = ");
        sb.append(this.itemId);
        sb.append("\n            enterFrom = ");
        sb.append(this.enterFrom);
        sb.append("\n            taskToken = ");
        sb.append(this.taskToken);
        sb.append("\n            remindUserWhenResponseBack = ");
        sb.append(this.remindUserWhenResponseBack);
        sb.append("\n            clearTaskByBizCode = ");
        sb.append(this.clearTaskByBizCode);
        sb.append("\n            noDialog = ");
        sb.append(this.noDialog);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public final void setNoDialog(boolean z) {
        this.noDialog = z;
    }

    @JvmStatic
    public static final FamiliarActivityTriggerParam build(Function1<? super C1105660ell, Unit> block) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        C1105660ell c1105660ell = new C1105660ell();
        block.invoke(c1105660ell);
        return c1105660ell.LIZ();
    }

    public FamiliarActivityTriggerParam(C1105660ell c1105660ell, DefaultConstructorMarker defaultConstructorMarker) {
        this.activityId = c1105660ell.LIZ;
        this.topic = c1105660ell.LIZIZ;
        this.toUserId = c1105660ell.LIZLLL;
        this.isSecret = c1105660ell.LJ;
        this.itemId = c1105660ell.LJFF;
        this.enterFrom = c1105660ell.LJI;
        this.taskToken = c1105660ell.LIZJ;
        this.remindUserWhenResponseBack = c1105660ell.LJII;
        this.clearTaskByBizCode = c1105660ell.LJIIIIZZ;
        this.noDialog = c1105660ell.LJIIIZ;
    }
}
