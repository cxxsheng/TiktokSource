package com.bytedance.android.livesdk.message.model;

import X.C09OJ;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GiftIconFlashMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GiftIconFlashMessage extends BaseLiveMessage implements IGiftIconFlashMessage, FlexModel.Delegated<IGiftIconFlashMessage> {
    public static final C09OJ Companion = new C09OJ();
    public static final InterfaceC21248117ym<GiftIconFlashMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_not_flash_after;
    public static final InterfaceC21252217zR meta_open_ids;
    public static final InterfaceC21252217zR meta_recommend_time;
    public static final InterfaceC21252217zR meta_user_ids;

    @SerializedName("open_ids")
    public List<String> __openIds;

    @SerializedName("not_flash_after")
    public long _abortTimeUnit;

    @SerializedName("recommend_time")
    public long _recommendTimeUnit;

    @SerializedName("user_ids")
    public List<Long> _userIds;
    public final transient FlexModelDelegate<IGiftIconFlashMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage
    public long getAbortTimeUnit() {
        return this._abortTimeUnit;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage
    public long getRecommendTimeUnit() {
        return this._recommendTimeUnit;
    }

    public final List<String> get__openIds() {
        return this.__openIds;
    }

    public final long get_abortTimeUnit() {
        return this._abortTimeUnit;
    }

    public final List<String> get_openIds() {
        return this.__openIds;
    }

    public final long get_recommendTimeUnit() {
        return this._recommendTimeUnit;
    }

    public void setAbortTimeUnit(long j) {
        this._abortTimeUnit = j;
    }

    public void setRecommendTimeUnit(long j) {
        this._recommendTimeUnit = j;
    }

    public final void set__openIds(List<String> list) {
        this.__openIds = list;
    }

    public final void set_abortTimeUnit(long j) {
        this._abortTimeUnit = j;
    }

    public final void set_recommendTimeUnit(long j) {
        this._recommendTimeUnit = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGiftIconFlashMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage
    public List<String> getUserIdStrings() {
        return UserIdCompat.Companion.userIds(this._userIds, get_openIds());
    }

    public GiftIconFlashMessage() {
        this.type = MessageType.GIFT_ICON_FLASH;
        this.delegate = new FlexModelDelegate<>(IGiftIconFlashMessage.class, this);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftIconFlashMessage(userIds=");
        sb.append(getUserIdStrings());
        sb.append(", recommendTimeUnit=");
        sb.append(getRecommendTimeUnit());
        sb.append(", abortTimeUnit=");
        sb.append(getAbortTimeUnit());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_ids", 2, new C1607280rop(c0a2z), null);
        meta_user_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_ids", 5000, new C1607280rop(C260390A2g.LIZJ), null);
        meta_open_ids = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("recommend_time", 3, c0a2z, null);
        meta_recommend_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("not_flash_after", 4, c0a2z, null);
        meta_not_flash_after = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1510));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftIconFlashMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftIconFlashMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(GiftIconFlashMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftIconFlashMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftIconFlashMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftIconFlashMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.GIFT_ICON_FLASH;
        this.delegate = new FlexModelDelegate<>(IGiftIconFlashMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
        if (this._userIds == null) {
            this._userIds = new ArrayList();
        }
        if (this.__openIds == null) {
            this.__openIds = new ArrayList();
        }
    }
}
