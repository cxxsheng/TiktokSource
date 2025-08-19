package com.ss.android.ugc.aweme.hotspot.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.jsb.IntAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.data.HotSpotCons$checkExpiredComment$1", f = "HotSpotCons.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HotSpotCons$checkExpiredComment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $HOUR_24;
    public final /* synthetic */ Long $createTime;
    public final /* synthetic */ String $hotspotId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotCons$checkExpiredComment$1(String str, Long l, long j, Continuation<? super HotSpotCons$checkExpiredComment$1> continuation) {
        super(2, continuation);
        this.$hotspotId = str;
        this.$createTime = l;
        this.$HOUR_24 = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotCons$checkExpiredComment$1(this.$hotspotId, this.$createTime, this.$HOUR_24, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva kevaLIZIZ = HotSpotCons.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hotspot_search_publish_comments_expire_time_");
            sb.append(this.$hotspotId);
            long j = kevaLIZIZ.getLong(StringBuilderCache.release(sb), 0L);
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            if (j == 0) {
                Keva kevaLIZIZ2 = HotSpotCons.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hotspot_search_publish_comments_expire_time_");
                sb2.append(this.$hotspotId);
                kevaLIZIZ2.storeLong(StringBuilderCache.release(sb2), this.$createTime.longValue());
            } else if (timeInMillis - (j * 1000) > this.$HOUR_24) {
                Ref.LongRef longRef = new Ref.LongRef();
                Keva kevaLIZIZ3 = HotSpotCons.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hotspot_search_publish_comments_");
                sb3.append(this.$hotspotId);
                String[] stringArray = kevaLIZIZ3.getStringArray(StringBuilderCache.release(sb3), new String[0]);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                long j2 = this.$HOUR_24;
                ArrayList arrayList = new ArrayList();
                for (String str : stringArray) {
                    try {
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        try {
                            gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntAdapter());
                            Comment comment = (Comment) gsonBuilder.create().fromJson(str, Comment.class);
                            if (timeInMillis - (comment.getCreateTime() * 1000) < j2) {
                                long createTime = comment.getCreateTime();
                                try {
                                    long j3 = longRef.element;
                                    if (createTime < j3 || j3 == 0) {
                                        try {
                                            longRef.element = comment.getCreateTime();
                                        } catch (Throwable th) {
                                            th = th;
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.dat.HotSpotCons$checkExpiredComment$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.dat.HotSpotCons$checkExpiredComment$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            long createTime2 = comment.getCreateTime();
                            Long.signum(createTime2);
                            if (timeInMillis - (createTime2 * 1000) < j2) {
                                arrayList.add(str);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                Keva kevaLIZIZ4 = HotSpotCons.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("hotspot_search_publish_comments_");
                sb4.append(this.$hotspotId);
                kevaLIZIZ4.storeStringArray(StringBuilderCache.release(sb4), (String[]) arrayList.toArray(new String[0]));
                Keva kevaLIZIZ5 = HotSpotCons.LIZIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("hotspot_search_publish_comments_expire_time_");
                sb5.append(this.$hotspotId);
                kevaLIZIZ5.storeLong(StringBuilderCache.release(sb5), longRef.element);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
