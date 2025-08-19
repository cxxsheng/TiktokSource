package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.C1231120i27;
import X.C13MB;
import X.C399680Ff1;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeMidRecommendFlow$request$response$1", f = "ListenAwemeMidRecommendFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenAwemeMidRecommendFlow$request$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ ListenAwemeMidRecommendFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeMidRecommendFlow$request$response$1(ListenAwemeMidRecommendFlow listenAwemeMidRecommendFlow, String str, HashMap<String, Object> map, Continuation<? super ListenAwemeMidRecommendFlow$request$response$1> continuation) {
        super(2, continuation);
        this.this$0 = listenAwemeMidRecommendFlow;
        this.$type = str;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeMidRecommendFlow$request$response$1(this.this$0, this.$type, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0i26] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        String string2;
        String string3;
        final String str;
        final int i;
        final String string4;
        EntranceParam entranceParam;
        EntranceParam entranceParam2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1231120i27 c1231120i27 = this.this$0.E;
            String str2 = this.$type;
            HashMap<String, Object> map = this.$extras;
            final String str3 = null;
            if (map != null) {
                string = FormatExtensionKtKt.getString(map, "enter_from");
            } else {
                string = null;
            }
            HashMap<String, Object> map2 = this.$extras;
            if (map2 != null) {
                string2 = FormatExtensionKtKt.getString(map2, "previous_page");
            } else {
                string2 = null;
            }
            HashMap<String, Object> map3 = this.$extras;
            if (map3 != null) {
                string3 = FormatExtensionKtKt.getString(map3, "is_preload");
            } else {
                string3 = null;
            }
            c1231120i27.LIZIZ(str2, string, string2, string3);
            this.this$0.A = System.currentTimeMillis();
            ListenFeedApi listenFeedApi = (ListenFeedApi) this.this$0.y.getValue();
            ListenAwemeMidRecommendFlow listenAwemeMidRecommendFlow = this.this$0;
            final long j = listenAwemeMidRecommendFlow.B;
            final long j2 = listenAwemeMidRecommendFlow.C;
            final int i2 = 12;
            ListenAwemeFragmentVM listenAwemeFragmentVM = (ListenAwemeFragmentVM) listenAwemeMidRecommendFlow.z.getValue();
            if (listenAwemeFragmentVM != null && (entranceParam2 = listenAwemeFragmentVM.a) != null) {
                str = entranceParam2.a;
            } else {
                str = null;
            }
            final int i3 = 0;
            ListenAwemeFragmentVM listenAwemeFragmentVM2 = (ListenAwemeFragmentVM) this.this$0.z.getValue();
            if (listenAwemeFragmentVM2 != null && (entranceParam = listenAwemeFragmentVM2.a) != null) {
                str3 = entranceParam.g;
            }
            final boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
            ListenAwemeFragmentVM listenAwemeFragmentVM3 = (ListenAwemeFragmentVM) this.this$0.z.getValue();
            if (listenAwemeFragmentVM3 != null) {
                i = listenAwemeFragmentVM3.v;
            } else {
                i = 0;
            }
            final String strValueOf = String.valueOf(this.this$0.F);
            this.this$0.getClass();
            HashMap map4 = new HashMap();
            Context context = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNullParameter(context, "context");
            map4.putAll(C13MB.LIZ(context));
            final String strLIZIZ = C399680Ff1.LIZIZ(map4);
            HashMap<String, Object> map5 = this.$extras;
            if (map5 == null || (string4 = FormatExtensionKtKt.getString(map5, "listen_biz_type")) == null) {
                string4 = "listen_feed";
            }
            return listenFeedApi.getMidRecommendFeedList(new Object(j, j2, i2, str, i3, str3, zIsAppBackground, i, strValueOf, strLIZIZ, string4) { // from class: X.0i26

                @SerializedName("max_cursor")
                public final long LIZ;

                @SerializedName("min_cursor")
                public final long LIZIZ;

                @SerializedName("count")
                public final int LIZJ;

                @SerializedName("listen_entrance")
                public final String LIZLLL;

                @SerializedName("type")
                public final int LJ;

                @SerializedName("enter_from_listen_gid")
                public final String LJFF;

                @SerializedName("is_background_mode")
                public final boolean LJI;

                @SerializedName("listen_mode")
                public final int LJII;

                @SerializedName("listen_rt")
                public final String LJIIIIZZ;

                @SerializedName("option_params")
                public final String LJIIIZ;

                @SerializedName("listen_biz_type")
                public final String LJIIJ;

                {
                    Intrinsics.checkNotNullParameter(strValueOf, "listenRt");
                    Intrinsics.checkNotNullParameter(string4, "listenBizType");
                    this.LIZ = j;
                    this.LIZIZ = j2;
                    this.LIZJ = i2;
                    this.LIZLLL = str;
                    this.LJ = i3;
                    this.LJFF = str3;
                    this.LJI = zIsAppBackground;
                    this.LJII = i;
                    this.LJIIIIZZ = strValueOf;
                    this.LJIIIZ = strLIZIZ;
                    this.LJIIJ = string4;
                }
            }).execute().body();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
