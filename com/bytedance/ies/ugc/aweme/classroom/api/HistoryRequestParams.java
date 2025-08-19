package com.bytedance.ies.ugc.aweme.classroom.api;

import X.C843900Wwr;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.classroom.sdk.platform.util.GsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class HistoryRequestParams extends HashMap<String, Object> {
    public static final C843900Wwr Companion = new Object() { // from class: X.0Wwr
    };
    public final HistoryRecord historyRecord = new HistoryRecord();

    public final HistoryRecord historyRecord$aweme_classroom_release() {
        return this.historyRecord;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public final void sendToRemote() {
        build();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void build() {
        Lazy lazy = GsonUtils.LIZ;
        put("records", GsonUtils.LIZ(this.historyRecord));
        put("api_version", "2.0");
        put("device_enum", "4");
        put("source_type", 0);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public final HistoryRequestParams endTs(long j) {
        this.historyRecord.setEndTs(j);
        return this;
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public final HistoryRequestParams playEndSec(long j) {
        this.historyRecord.setPlayEndSec(j);
        return this;
    }

    public final HistoryRequestParams playStartSec(long j) {
        this.historyRecord.setPlayStartSec(j);
        return this;
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    public final HistoryRequestParams startTs(long j) {
        this.historyRecord.setStartTs(j);
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    public final HistoryRequestParams courseId(String str) {
        HistoryRecord historyRecord = this.historyRecord;
        if (str == null) {
            str = "";
        }
        historyRecord.setCourseId(str);
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final HistoryRequestParams lessonId(String str) {
        HistoryRecord historyRecord = this.historyRecord;
        if (str == null) {
            str = "";
        }
        historyRecord.setLessonId(str);
        return this;
    }

    public final HistoryRequestParams lessonType(LessonType lessonType) {
        if (lessonType != null) {
            this.historyRecord.setLessonType(lessonType.getValue());
        }
        return this;
    }

    public final HistoryRequestParams sourceType(int i) {
        put("source_type", Integer.valueOf(i));
        return this;
    }

    public final HistoryRequestParams vid(String str) {
        HistoryRecord historyRecord = this.historyRecord;
        if (str == null) {
            str = "";
        }
        historyRecord.setVid(str);
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.api.HistoryRequestParams$sendToRemote$1", f = "HistoryRequestParams.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.api.HistoryRequestParams$sendToRemote$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HistoryRequestParams.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    HistoryRequestParams historyRequestParams = HistoryRequestParams.this;
                    Lazy lazy = ClassroomApi.LIZ;
                    this.label = 1;
                    obj = ClassroomApi.LIZIZ().reportHistory(historyRequestParams, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Result.m1866constructorimpl((BaseResponse) obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.api.HistoryRequestParams$sendToRemote$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return false;
        }
        return remove((String) obj, obj2);
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }
}
