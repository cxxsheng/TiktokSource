package com.bytedance.ies.ezlist.paging;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class EzPagingResult<Key, Value> {
    public static final Companion Companion = new Companion();

    public /* synthetic */ EzPagingResult(int i) {
        this();
    }

    public EzPagingResult() {
    }

    public static final class Companion {
        public static Success LIZ() {
            return new Success(null, null, CollectionsKt__CollectionsKt.emptyList());
        }

        public final <Key, Value> Error<Key, Value> error(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error<>(error);
        }

        public static Success LIZIZ(Object obj, List data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Success(null, obj, data);
        }

        public final <Key, Value> Success<Key, Value> success(Key key, Key key2, List<? extends Value> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Success<>(key, key2, data);
        }
    }

    public final Throwable LIZ() {
        Error error;
        if (!(this instanceof Error) || (error = (Error) this) == null) {
            return null;
        }
        return error.LIZ;
    }

    public static final class Error<Key, Value> extends EzPagingResult<Key, Value> {
        public final Throwable LIZ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable cause) {
            super(0);
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.LIZ = cause;
        }
    }

    public static final class Success<Key, Value> extends EzPagingResult<Key, Value> {
        public final Key LIZ;
        public final Key LIZIZ;
        public final List<Value> LIZJ;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Success(Key key, Key key2, List<? extends Value> data) {
            super(0);
            Intrinsics.checkNotNullParameter(data, "data");
            this.LIZ = key;
            this.LIZIZ = key2;
            this.LIZJ = data;
        }
    }
}
