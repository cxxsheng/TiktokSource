package com.bytedance.bdp.appbase.service.protocol.media;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class VideoService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public interface ResultCallback<T> {
        void onFailed(int i, String str);

        void onSucceed(T t2);
    }

    public interface ResultLessCallback {
        void onFailed(int i, String str, ResultType resultType);

        void onSucceed();
    }

    public abstract BaseOperateResult cancelPreloadVideoTask(int i);

    public abstract void chooseVideo(int i, int i2, ResultCallback<List<String>> resultCallback);

    public abstract DataFetchResult<Integer> createPreloadVideoTask(long j, String str, JSONObject jSONObject, String str2, String str3, String str4, String str5, String str6, String str7, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super Exception, Unit> function2);

    public abstract void getSupportFormat(Function1<? super List<String>, Unit> function1, Function1<? super ErrorInfo, Unit> function12);

    public abstract void saveVideoToAlbum(String str, ResultLessCallback resultLessCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
