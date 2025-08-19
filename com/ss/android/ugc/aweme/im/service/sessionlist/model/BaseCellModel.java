package com.ss.android.ugc.aweme.im.service.sessionlist.model;

import X.C1862090yRo;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseCellModel {
    public static final C1862090yRo Companion = new Object() { // from class: X.0yRo
    };

    @SerializedName("avatar")
    public AppImageUri avatar;

    @SerializedName("card_type")
    public final Integer cardType;

    @SerializedName("long_press")
    public ClickConfig clickConfig;

    @SerializedName("conversation_id")
    public final String conversationId;

    @SerializedName("ext")
    public Map<String, String> extraParams;

    @SerializedName("hint")
    public String hint;

    @SerializedName("delete")
    public Boolean isDelete;

    @SerializedName("draft")
    public Boolean isDraft;

    @SerializedName("un_read")
    public Boolean isShowRedDot;

    @SerializedName("top")
    public Boolean isTop;

    @SerializedName("label")
    public String labelName;

    @SerializedName("mute")
    public Boolean mute;
    public transient ABSItemObserver observer;

    @SerializedName("send_failed")
    public Integer sendState;

    @SerializedName("update_time")
    public Long timestamp;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("uid")
    public final String uid;

    @SerializedName("unread_cnt")
    public Long unreadCnt;

    public interface IClickAction {
        void onClickAction(ClickActionModel clickActionModel, int i);
    }

    public interface ILifecycle {
        void onStatusChanged(LifecycleModel lifecycleModel, int i);
    }

    public static /* synthetic */ void getSendState$annotations() {
    }

    public static abstract class ABSItemObserver {
        public transient IClickAction LIZ;
        public transient ILifecycle LIZIZ;

        public abstract IClickAction createClickAction();

        public ILifecycle createLifecycleListener() {
            return null;
        }

        public final IClickAction getAction() {
            return this.LIZ;
        }

        public final ILifecycle getLifecycle() {
            return this.LIZIZ;
        }

        public final void setAction(IClickAction iClickAction) {
            this.LIZ = iClickAction;
        }

        public final void setLifecycle(ILifecycle iLifecycle) {
            this.LIZIZ = iLifecycle;
        }
    }

    public static final class ClickActionModel {
        public final Context LIZ;
        public final Integer LIZIZ;
        public final String LIZJ;
        public final View LIZLLL;
        public final View LJ;
        public Boolean stickTop;

        /* JADX WARN: Multi-variable type inference failed */
        public ClickActionModel() {
            this(null, 0 == true ? 1 : 0, 63);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClickActionModel)) {
                return false;
            }
            ClickActionModel clickActionModel = (ClickActionModel) obj;
            return Intrinsics.areEqual(this.LIZ, clickActionModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, clickActionModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, clickActionModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, clickActionModel.LIZLLL) && Intrinsics.areEqual(this.LJ, clickActionModel.LJ) && Intrinsics.areEqual(this.stickTop, clickActionModel.stickTop);
        }

        public final int hashCode() {
            Context context = this.LIZ;
            int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
            Integer num = this.LIZIZ;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            View view = this.LIZLLL;
            int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
            View view2 = this.LJ;
            int iHashCode5 = (iHashCode4 + (view2 == null ? 0 : view2.hashCode())) * 31;
            Boolean bool = this.stickTop;
            return iHashCode5 + (bool != null ? bool.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ClickActionModel(context=");
            sb.append(this.LIZ);
            sb.append(", position=");
            sb.append(this.LIZIZ);
            sb.append(", btmPageName=");
            sb.append(this.LIZJ);
            sb.append(", clickView=");
            sb.append(this.LIZLLL);
            sb.append(", clickItemView=");
            sb.append(this.LJ);
            sb.append(", stickTop=");
            sb.append(this.stickTop);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBtmPageName() {
            return this.LIZJ;
        }

        public final View getClickItemView() {
            return this.LJ;
        }

        public final View getClickView() {
            return this.LIZLLL;
        }

        public final Context getContext() {
            return this.LIZ;
        }

        public final Boolean getStickTop() {
            return this.stickTop;
        }

        public /* synthetic */ ClickActionModel(Context context, Integer num, int i) {
            this((i & 1) != 0 ? null : context, (i & 2) != 0 ? null : num, null, null, null, null);
        }

        public ClickActionModel(Context context, Integer num, String str, View view, View view2, Boolean bool) {
            this.LIZ = context;
            this.LIZIZ = num;
            this.LIZJ = str;
            this.LIZLLL = view;
            this.LJ = view2;
            this.stickTop = bool;
        }
    }

    public static final class LifecycleModel {
        public final Context LIZ;
        public final LifecycleOwner LIZIZ;
        public final Integer LIZJ;
        public final String LIZLLL;
        public final View LJ;

        /* JADX WARN: Multi-variable type inference failed */
        public LifecycleModel() {
            this(null, 0 == true ? 1 : 0, 31);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LifecycleModel)) {
                return false;
            }
            LifecycleModel lifecycleModel = (LifecycleModel) obj;
            return Intrinsics.areEqual(this.LIZ, lifecycleModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, lifecycleModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, lifecycleModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, lifecycleModel.LIZLLL) && Intrinsics.areEqual(this.LJ, lifecycleModel.LJ);
        }

        public final int hashCode() {
            Context context = this.LIZ;
            int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
            LifecycleOwner lifecycleOwner = this.LIZIZ;
            int iHashCode2 = (iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31;
            Integer num = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.LIZLLL;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            View view = this.LJ;
            return iHashCode4 + (view != null ? view.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LifecycleModel(context=");
            sb.append(this.LIZ);
            sb.append(", lifecycleOwner=");
            sb.append(this.LIZIZ);
            sb.append(", position=");
            sb.append(this.LIZJ);
            sb.append(", btmPageName=");
            sb.append(this.LIZLLL);
            sb.append(", view=");
            sb.append(this.LJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBtmPageName() {
            return this.LIZLLL;
        }

        public final View getView() {
            return this.LJ;
        }

        public /* synthetic */ LifecycleModel(LifecycleOwner lifecycleOwner, Integer num, int i) {
            this(null, (i & 2) != 0 ? null : lifecycleOwner, (i & 4) != 0 ? null : num, null, null);
        }

        public LifecycleModel(Context context, LifecycleOwner lifecycleOwner, Integer num, String str, View view) {
            this.LIZ = context;
            this.LIZIZ = lifecycleOwner;
            this.LIZJ = num;
            this.LIZLLL = str;
            this.LJ = view;
        }
    }

    public final AppImageUri getAvatar() {
        return this.avatar;
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final ClickConfig getClickConfig() {
        return this.clickConfig;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final Boolean getMute() {
        return this.mute;
    }

    public final ABSItemObserver getObserver() {
        return this.observer;
    }

    public final Integer getSendState() {
        return this.sendState;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUid() {
        return this.uid;
    }

    public final Long getUnreadCnt() {
        return this.unreadCnt;
    }

    public final Boolean isDelete() {
        return this.isDelete;
    }

    public final Boolean isDraft() {
        return this.isDraft;
    }

    public final Boolean isShowRedDot() {
        return this.isShowRedDot;
    }

    public final Boolean isTop() {
        return this.isTop;
    }

    public BaseCellModel() {
        this(0, "", "", null, null);
    }

    public String toString() {
        return "BaseCellModel(cardType=" + this.cardType + ", uid=" + this.uid + ", conversationId=" + this.conversationId + ", timestamp=" + this.timestamp + ", observer=" + this.observer + ", avatar=" + this.avatar + ", title=" + this.title + ", labelName=" + this.labelName + ", hint=" + this.hint + ", isDraft=" + this.isDraft + ", sendState=" + this.sendState + ", isShowRedDot=" + this.isShowRedDot + ", unreadCnt=" + this.unreadCnt + ", mute=" + this.mute + ", isTop=" + this.isTop + ", isDelete=" + this.isDelete + ", clickConfig=" + this.clickConfig + ", extraParams=" + this.extraParams + ')';
    }

    public static final class ClickConfig {
        public boolean LIZ;
        public boolean LIZIZ;
        public boolean LIZJ;
        public final boolean LIZLLL;
        public final boolean LJ;

        public ClickConfig() {
            this(false, false, false, false, false, 31, null);
        }

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ClickConfig) {
                return CheckNpe.checkEqual(((ClickConfig) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("BaseCellModel$ClickConfig:%s,%s,%s,%s,%s", LIZ());
        }

        public final void setShowDelete(boolean z) {
            this.LIZJ = z;
        }

        public final void setShowMute(boolean z) {
            this.LIZIZ = z;
        }

        public final void setShowTop(boolean z) {
            this.LIZ = z;
        }

        public ClickConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i & 1) != 0 ? true : z;
            z2 = (i & 2) != 0 ? false : z2;
            z3 = (i & 4) != 0 ? true : z3;
            z4 = (i & 8) != 0 ? false : z4;
            z5 = (i & 16) != 0 ? false : z5;
            this.LIZ = z;
            this.LIZIZ = z2;
            this.LIZJ = z3;
            this.LIZLLL = z4;
            this.LJ = z5;
        }
    }

    public final BaseCellModel buildAvatar(AppImageUri appImageUri) {
        this.avatar = appImageUri;
        return this;
    }

    public final BaseCellModel buildHint(String str) {
        this.hint = str;
        return this;
    }

    public final BaseCellModel buildIsShowRedDot(Boolean bool) {
        this.isShowRedDot = bool;
        return this;
    }

    public final BaseCellModel buildLabel(String str) {
        this.labelName = str;
        return this;
    }

    public final BaseCellModel buildMute(Boolean bool) {
        this.mute = bool;
        return this;
    }

    public final BaseCellModel buildSendState(Integer num) {
        this.sendState = num;
        return this;
    }

    public final BaseCellModel buildTitle(String str) {
        this.title = str;
        return this;
    }

    public final BaseCellModel buildUnreadCnt(Long l) {
        this.unreadCnt = l;
        return this;
    }

    public final void setAvatar(AppImageUri appImageUri) {
        this.avatar = appImageUri;
    }

    public final void setClickConfig(ClickConfig clickConfig) {
        this.clickConfig = clickConfig;
    }

    public final void setDelete(Boolean bool) {
        this.isDelete = bool;
    }

    public final void setDraft(Boolean bool) {
        this.isDraft = bool;
    }

    public final void setExtraParams(Map<String, String> map) {
        this.extraParams = map;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setLabelName(String str) {
        this.labelName = str;
    }

    public final void setMute(Boolean bool) {
        this.mute = bool;
    }

    public final void setSendState(Integer num) {
        this.sendState = num;
    }

    public final void setShowRedDot(Boolean bool) {
        this.isShowRedDot = bool;
    }

    public final void setTimestamp(Long l) {
        this.timestamp = l;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTop(Boolean bool) {
        this.isTop = bool;
    }

    public final void setUnreadCnt(Long l) {
        this.unreadCnt = l;
    }

    public final BaseCellModel buildDraft(boolean z) {
        this.isDraft = Boolean.valueOf(z);
        return this;
    }

    public final BaseCellModel buildExtraParams(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.extraParams = extraParams;
        return this;
    }

    public final BaseCellModel buildIsDelete(boolean z) {
        this.isDelete = Boolean.valueOf(z);
        return this;
    }

    public final BaseCellModel buildObserver(ABSItemObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observer = observer;
        observer.setAction(observer.createClickAction());
        ABSItemObserver aBSItemObserver = this.observer;
        if (aBSItemObserver != null) {
            aBSItemObserver.setLifecycle(aBSItemObserver.createLifecycleListener());
        }
        return this;
    }

    public final BaseCellModel buildClickConfig(boolean z, boolean z2, boolean z3) {
        this.clickConfig = new ClickConfig(z, z2, z3, false, false, 24, null);
        return this;
    }

    public BaseCellModel(Integer num, String str, String str2, Long l, ABSItemObserver aBSItemObserver) {
        this.cardType = num;
        this.uid = str;
        this.conversationId = str2;
        this.timestamp = l;
        this.observer = aBSItemObserver;
        if (aBSItemObserver != null) {
            aBSItemObserver.setAction(aBSItemObserver.createClickAction());
        }
        ABSItemObserver aBSItemObserver2 = this.observer;
        if (aBSItemObserver2 != null) {
            aBSItemObserver2.setLifecycle(aBSItemObserver2.createLifecycleListener());
        }
        Boolean bool = Boolean.FALSE;
        this.isShowRedDot = bool;
        this.mute = bool;
        this.isTop = bool;
        this.extraParams = new LinkedHashMap();
    }
}
