package com.ss.android.ugc.aweme.app.tea.launch_log;

import X.C0VVV;
import X.C0VXU;
import X.C112J;
import X.C112K;
import Y.ACallableS406S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.ProcessLifecycleOwner;
import bolts.Task;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.ug.legacy.api.IUGUndertakeService;
import com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeServiceImpl;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.manager.UndertakingTrigger;
import com.ss.android.ugc.aweme.specact.legacy.FestivalRequestImpl;
import com.ss.android.ugc.aweme.specact.legacy.IFestivalRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public final class SchemaEventReport$LHFT {
    public static final SchemaEventReport$LHFT LIZ = new SchemaEventReport$LHFT();
    public static List<LhftConfig> LIZIZ;

    public interface SchemaLHFTApi {
        @FormUrlEncoded
        @POST("aweme/v2/material/sort/continue/")
        Flowable<BaseResponse> trackSchema(@Field("schema") String str);
    }

    /* loaded from: classes45.dex */
    public static final class Kv implements Serializable {

        @SerializedName("key")
        public final String key;

        @SerializedName("value")
        public final String value;

        public final Kv copy(String str, String str2) {
            return new Kv(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Kv)) {
                return false;
            }
            Kv kv = (Kv) obj;
            return Intrinsics.areEqual(this.key, kv.key) && Intrinsics.areEqual(this.value, kv.value);
        }

        public int hashCode() {
            String str = this.key;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.value;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Kv(key=");
            sb.append(this.key);
            sb.append(", value=");
            sb.append(this.value);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getValue() {
            return this.value;
        }

        public Kv() {
            this(null, null);
        }

        public Kv(String str, String str2) {
            this.key = str;
            this.value = str2;
        }
    }

    /* loaded from: classes45.dex */
    public static final class LhftConfig implements Serializable {

        @SerializedName("_comment")
        public final String _comment;

        @SerializedName("name")
        public final String name;

        @SerializedName("rules")
        public final List<Rule> rules;

        public final LhftConfig copy(String str, String str2, List<Rule> list) {
            return new LhftConfig(str, str2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LhftConfig)) {
                return false;
            }
            LhftConfig lhftConfig = (LhftConfig) obj;
            return Intrinsics.areEqual(this.name, lhftConfig.name) && Intrinsics.areEqual(this._comment, lhftConfig._comment) && Intrinsics.areEqual(this.rules, lhftConfig.rules);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this._comment;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<Rule> list = this.rules;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LhftConfig(name=");
            sb.append(this.name);
            sb.append(", _comment=");
            sb.append(this._comment);
            sb.append(", rules=");
            sb.append(this.rules);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getName() {
            return this.name;
        }

        public final List<Rule> getRules() {
            return this.rules;
        }

        public final String get_comment() {
            return this._comment;
        }

        public LhftConfig() {
            this(null, null, null);
        }

        public LhftConfig(String str, String str2, List<Rule> list) {
            this.name = str;
            this._comment = str2;
            this.rules = list;
        }
    }

    /* loaded from: classes45.dex */
    public static final class Rule implements Serializable {

        @SerializedName("host")
        public final String host;

        @SerializedName("query")
        public final List<Kv> query;

        public final Rule copy(List<Kv> list, String str) {
            return new Rule(list, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Rule)) {
                return false;
            }
            Rule rule = (Rule) obj;
            return Intrinsics.areEqual(this.query, rule.query) && Intrinsics.areEqual(this.host, rule.host);
        }

        public int hashCode() {
            List<Kv> list = this.query;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.host;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Rule(query=");
            sb.append(this.query);
            sb.append(", host=");
            sb.append(this.host);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getHost() {
            return this.host;
        }

        public final List<Kv> getQuery() {
            return this.query;
        }

        public Rule() {
            this(null, null);
        }

        public Rule(List<Kv> list, String str) {
            this.query = list;
            this.host = str;
        }
    }

    @JvmStatic
    public static final void LIZ(final Uri uri) {
        if (uri != null && !TextUtils.isEmpty(uri.toString())) {
            final String queryParameter = uri.getQueryParameter("diversion_channel");
            final String str = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            final String queryParameter2 = uri.getQueryParameter("diversion_user_type");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            final String queryParameter3 = uri.getQueryParameter("luckydog_cross_token");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            final String queryParameter4 = uri.getQueryParameter("luckydog_task_type");
            if (queryParameter4 == null) {
                queryParameter4 = "";
            }
            final String queryParameter5 = uri.getQueryParameter("gd_label");
            if (queryParameter5 == null) {
                queryParameter5 = "";
            }
            String queryParameter6 = uri.getQueryParameter("diversion_channel_type");
            if (queryParameter6 != null) {
                str = queryParameter6;
            }
            ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
            if (utils.isNotNullOrEmpty(queryParameter) || utils.isNotNullOrEmpty(queryParameter5)) {
                Task.callInBackground(new ACallableS406S0100000_19(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$LHFT$incentiveLowActiveUser$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        IUGUndertakeService iUGUndertakeServiceLIZJ;
                        IFestivalRequest iFestivalRequestLIZJ = FestivalRequestImpl.LIZJ();
                        if (iFestivalRequestLIZJ != null) {
                            iFestivalRequestLIZJ.LIZIZ(queryParameter, queryParameter2, queryParameter3, queryParameter4, queryParameter5, str, true, false, false);
                        }
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUGUndertakeService.class, false);
                        if (serviceFromMap != null) {
                            iUGUndertakeServiceLIZJ = (IUGUndertakeService) serviceFromMap;
                        } else {
                            iUGUndertakeServiceLIZJ = UGUndertakeServiceImpl.LIZJ();
                        }
                        if (iUGUndertakeServiceLIZJ != null) {
                            iUGUndertakeServiceLIZJ.LIZ(queryParameter, queryParameter2, queryParameter3, queryParameter4, queryParameter5, str);
                        }
                        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, AppContextManager.INSTANCE.getApplicationContext(), ProcessLifecycleOwner.Companion.get()), UndertakingTrigger.LIZ);
                        return Unit.INSTANCE;
                    }
                }, 17));
            }
            Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$LHFT$sendLHFTSchema$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Flowable.LJIL("").LJIILJJIL(new C0VVV(new ALambdaS894S0100000_10(uri, 18))).observeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(uri, 403), 111), new AConsumerS106S0100000_19(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$LHFT$sendLHFTSchema$1.3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("matchConfig,  failed, {");
                            sb.append(th);
                            sb.append('}');
                            CrashlyticsWrapper.log(6, "SchemaLHFTApi", StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                    }, 111));
                }
            };
            ExecutorService executorService = C0VXU.LIZ;
            C0VXU.LIZ.execute(runnable);
        }
    }
}
