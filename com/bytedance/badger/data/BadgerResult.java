package com.bytedance.badger.data;

import X.C0I6Z;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
public abstract class BadgerResult {
    public static final C0I6Z Companion = new Object() { // from class: X.0I6Z
    };

    public static final class Failure extends BadgerResult {
        public final int LIZ;
        public final String LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
        }

        public final Failure copy(int i, String str) {
            return new Failure(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Failure) {
                return CheckNpe.checkEqual(((Failure) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("BadgerResult$Failure:%s,%s", LIZ());
        }

        public final int getErrorCode() {
            return this.LIZ;
        }

        public final String getErrorMsg() {
            return this.LIZIZ;
        }

        public Failure(int i, String str) {
            this.LIZ = i;
            this.LIZIZ = str;
        }
    }

    public static final class Success extends BadgerResult {
        public final Map<String, Object> LIZ;

        public final Success copy(Map<String, ? extends Object> map) {
            return new Success(map);
        }

        public final Map<String, Object> getData() {
            return this.LIZ;
        }

        public int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public String toString() {
            return CheckNpe.toStringFormat("BadgerResult$Success:%s", this.LIZ);
        }

        public Success(Map<String, ? extends Object> map) {
            this.LIZ = map;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((Success) obj).LIZ}, new Object[]{this.LIZ});
        }
    }
}
