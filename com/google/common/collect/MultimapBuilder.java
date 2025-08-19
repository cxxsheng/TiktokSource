package com.google.common.collect;

import X.C185E;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes47.dex */
public abstract class MultimapBuilder<K0, V0> {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class LinkedListSupplier implements Supplier<List<Object>> {
        public static final /* synthetic */ LinkedListSupplier[] $VALUES;
        public static final LinkedListSupplier INSTANCE;

        public static <V> Supplier<List<V>> instance() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Supplier
        public List<Object> get() {
            return new LinkedList();
        }

        static {
            LinkedListSupplier linkedListSupplier = new LinkedListSupplier();
            INSTANCE = linkedListSupplier;
            $VALUES = new LinkedListSupplier[]{linkedListSupplier};
        }

        public static LinkedListSupplier[] values() {
            return (LinkedListSupplier[]) $VALUES.clone();
        }

        public static LinkedListSupplier valueOf(String str) {
            return (LinkedListSupplier) Enum.valueOf(LinkedListSupplier.class, str);
        }
    }

    /* loaded from: classes39.dex */
    public static final class ArrayListSupplier<V> implements Supplier<List<V>>, Serializable {
        public final int expectedValuesPerKey;

        @Override // com.google.common.base.Supplier
        public List<V> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }

        public ArrayListSupplier(int i) {
            C185E.LIZIZ(i, "expectedValuesPerKey");
            this.expectedValuesPerKey = i;
        }
    }
}
