package com.bytedance.android.livesdk.message.model;

import X.C09O1;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IAnswerQuestionMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AnswerQuestionMessage extends BaseStreamLiveMessage implements FlexModel.Delegated<IAnswerQuestionMessage>, IAnswerQuestionMessage {
    public static final C09O1 Companion = new C09O1();
    public static final InterfaceC21248117ym<AnswerQuestionMessage> META;
    public static final InterfaceC21252217zR meta_biz_data;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;

    @SerializedName("biz_data")
    public String _bizData;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String _extraData;
    public final transient FlexModelDelegate<IAnswerQuestionMessage> delegate;
    public int needCache;
    public long targetTimestamp;

    @Override // com.bytedance.android.live.base.model.message.IAnswerQuestionMessage
    public String getBizData() {
        return this._bizData;
    }

    @Override // com.bytedance.android.live.base.model.message.IAnswerQuestionMessage
    public String getExtraData() {
        return this._extraData;
    }

    public final String get_bizData() {
        return this._bizData;
    }

    public final String get_extraData() {
        return this._extraData;
    }

    @Override // com.bytedance.android.live.base.model.message.IAnswerQuestionMessage
    public void setBizData(String str) {
        this._bizData = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAnswerQuestionMessage
    public void setExtraData(String str) {
        this._extraData = str;
    }

    public final void set_bizData(String str) {
        this._bizData = str;
    }

    public final void set_extraData(String str) {
        this._extraData = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAnswerQuestionMessage
    public ICommonMessageData getCommonData() {
        return this.baseMessage;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public IStreamMessage.DelayMode getDelayMode() {
        return IStreamMessage.DelayMode.NOW;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAnswerQuestionMessage> getDelegate() {
        return this.delegate;
    }

    public AnswerQuestionMessage() {
        this.type = MessageType.ANSWER_QUESTION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAnswerQuestionMessage.class, this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, c260390A2g, null);
        meta_extra = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("biz_data", 2, c260390A2g, null);
        meta_biz_data = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1300));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnswerQuestionMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomAnswerQuestionMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AnswerQuestionMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public boolean isStreamMessage() {
        String extraData;
        Object objCreateFailure;
        if (currUserIsAnchor() || (extraData = getExtraData()) == null || extraData.length() <= 0) {
            return false;
        }
        Object obj = null;
        if (1 == 0) {
            return false;
        }
        try {
            objCreateFailure = new JSONObject(extraData);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.mes.mo.AnswerQuestionMessage", "isStreamMessage", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            this.needCache = jSONObject.optInt("need_cache");
            this.targetTimestamp = jSONObject.optLong("time_stamp");
        }
        if (this.needCache != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnswerQuestionMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnswerQuestionMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    @Override // com.bytedance.android.live.base.model.message.IAnswerQuestionMessage
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        Intrinsics.checkNotNull(iCommonMessageData, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.message.CommonMessageData");
        this.baseMessage = (CommonMessageData) iCommonMessageData;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnswerQuestionMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ANSWER_QUESTION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAnswerQuestionMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
