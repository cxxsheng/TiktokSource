package com.bytedance.ies.ugc.aweme.learning.model;

import X.C0A0N;
import X.C0X6E;
import X.C1167510gNW;
import X.C1167560gNb;
import X.InterfaceC1167540gNZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LearnAssembleResponse extends CommonResponse implements InterfaceC1167540gNZ {

    @SerializedName("data")
    public final AssembleData a;
    public BaseHttpRequestInfo<?> b;

    public static final class AssembleData {

        @SerializedName("feed_response")
        public FeedLearningResponse LIZ;

        @SerializedName("learn_label_response")
        public LearnLabelResponse LIZIZ;

        @SerializedName("today_excellent_response")
        public TodayExcellentResponse LIZJ;

        @SerializedName("channel_list_response")
        public ChannelListResponse LIZLLL;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AssembleData)) {
                return false;
            }
            AssembleData assembleData = (AssembleData) obj;
            return Intrinsics.areEqual(this.LIZ, assembleData.LIZ) && Intrinsics.areEqual(this.LIZIZ, assembleData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, assembleData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, assembleData.LIZLLL);
        }

        public final int hashCode() {
            FeedLearningResponse feedLearningResponse = this.LIZ;
            int iHashCode = (feedLearningResponse == null ? 0 : feedLearningResponse.hashCode()) * 31;
            LearnLabelResponse learnLabelResponse = this.LIZIZ;
            int iHashCode2 = (iHashCode + (learnLabelResponse == null ? 0 : learnLabelResponse.hashCode())) * 31;
            TodayExcellentResponse todayExcellentResponse = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (todayExcellentResponse == null ? 0 : todayExcellentResponse.hashCode())) * 31;
            ChannelListResponse channelListResponse = this.LIZLLL;
            return iHashCode3 + (channelListResponse != null ? channelListResponse.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AssembleData(feedResponse=");
            sb.append(this.LIZ);
            sb.append(", labelResponse=");
            sb.append(this.LIZIZ);
            sb.append(", todayExcellentResponse=");
            sb.append(this.LIZJ);
            sb.append(", channelListResponse=");
            sb.append(this.LIZLLL);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public static final class ChannelListResponse extends CommonResponse {

            @SerializedName("channel_list")
            public List<C0A0N> a;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ChannelListResponse) && Intrinsics.areEqual(this.a, ((ChannelListResponse) obj).a);
            }

            public final int hashCode() {
                List<C0A0N> list = this.a;
                if (list == null) {
                    return 0;
                }
                return list.hashCode();
            }

            @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ChannelListResponse(channelList=");
                sb.append(this.a);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final List<C0A0N> getChannelList() {
                return this.a;
            }

            public ChannelListResponse() {
                this(new ArrayList());
            }

            public ChannelListResponse(List<C0A0N> list) {
                this.a = list;
            }
        }

        public final ChannelListResponse LIZ() {
            return this.LIZLLL;
        }

        public final FeedLearningResponse LIZIZ() {
            return this.LIZ;
        }

        public final LearnLabelResponse LIZJ() {
            return this.LIZIZ;
        }

        public final TodayExcellentResponse LIZLLL() {
            return this.LIZJ;
        }

        public AssembleData() {
            this(null, null, null, null);
        }

        public final void LJ(FeedLearningResponse feedLearningResponse) {
            this.LIZ = feedLearningResponse;
        }

        public AssembleData(FeedLearningResponse feedLearningResponse, LearnLabelResponse learnLabelResponse, TodayExcellentResponse todayExcellentResponse, ChannelListResponse channelListResponse) {
            this.LIZ = feedLearningResponse;
            this.LIZIZ = learnLabelResponse;
            this.LIZJ = todayExcellentResponse;
            this.LIZLLL = channelListResponse;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LearnAssembleResponse) && Intrinsics.areEqual(this.a, ((LearnAssembleResponse) obj).a);
    }

    @Override // X.InterfaceC1167540gNZ
    public final /* synthetic */ C1167510gNW getRequestLog() {
        return C1167560gNb.LIZ(this);
    }

    public final int hashCode() {
        AssembleData assembleData = this.a;
        if (assembleData == null) {
            return 0;
        }
        return assembleData.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LearnAssembleResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class TodayExcellentResponse extends CommonResponse {

        @SerializedName("today_excellent")
        public final JsonObject a;

        @SerializedName("lynx_url")
        public final String b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TodayExcellentResponse)) {
                return false;
            }
            TodayExcellentResponse todayExcellentResponse = (TodayExcellentResponse) obj;
            return Intrinsics.areEqual(this.a, todayExcellentResponse.a) && Intrinsics.areEqual(this.b, todayExcellentResponse.b);
        }

        public final int hashCode() {
            JsonObject jsonObject = this.a;
            int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TodayExcellentResponse(todayExcellent=");
            sb.append(this.a);
            sb.append(", lynxUrl=");
            sb.append(this.b);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final JsonObject getTodayExcellent() {
            return this.a;
        }

        public TodayExcellentResponse() {
            this(null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.ies.ugc.aweme.learning.model.CommonResponse, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker
        public final <T> T checkValid() {
            try {
                super.checkValid();
                return this;
            } catch (ApiServerException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.mo.lea15", "chval", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                return this;
            }
        }

        public TodayExcellentResponse(JsonObject jsonObject, String str) {
            this.a = jsonObject;
            this.b = str;
        }
    }

    public final AssembleData LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.b;
    }

    public static final class LearnLabelResponse extends CommonResponse {

        @SerializedName("labels")
        public final List<C0X6E> a;

        @SerializedName("lynx_url")
        public final String b;

        @SerializedName("lynx_height")
        public final int c;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LearnLabelResponse)) {
                return false;
            }
            LearnLabelResponse learnLabelResponse = (LearnLabelResponse) obj;
            return Intrinsics.areEqual(this.a, learnLabelResponse.a) && Intrinsics.areEqual(this.b, learnLabelResponse.b) && this.c == learnLabelResponse.c;
        }

        public final int hashCode() {
            List<C0X6E> list = this.a;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.b;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c;
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LearnLabelResponse(labels=");
            sb.append(this.a);
            sb.append(", lynxUrl=");
            sb.append(this.b);
            sb.append(", lynxHeight=");
            sb.append(this.c);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public LearnLabelResponse() {
            this(null, null, 436);
        }

        public LearnLabelResponse(List<C0X6E> list, String str, int i) {
            this.a = list;
            this.b = str;
            this.c = i;
        }
    }

    public LearnAssembleResponse() {
        this(null);
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.b = baseHttpRequestInfo;
    }

    public LearnAssembleResponse(AssembleData assembleData) {
        this.a = assembleData;
    }
}
