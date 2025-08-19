package com.bytedance.jedi.model.guava.cache;

/* loaded from: classes53.dex */
public enum RemovalCause {
    EXPLICIT { // from class: com.bytedance.jedi.model.guava.cache.RemovalCause.1
        @Override // com.bytedance.jedi.model.guava.cache.RemovalCause
        public boolean wasEvicted() {
            return false;
        }
    },
    REPLACED { // from class: com.bytedance.jedi.model.guava.cache.RemovalCause.2
        @Override // com.bytedance.jedi.model.guava.cache.RemovalCause
        public boolean wasEvicted() {
            return false;
        }
    },
    COLLECTED { // from class: com.bytedance.jedi.model.guava.cache.RemovalCause.3
        @Override // com.bytedance.jedi.model.guava.cache.RemovalCause
        public boolean wasEvicted() {
            return true;
        }
    },
    EXPIRED { // from class: com.bytedance.jedi.model.guava.cache.RemovalCause.4
        @Override // com.bytedance.jedi.model.guava.cache.RemovalCause
        public boolean wasEvicted() {
            return true;
        }
    },
    SIZE { // from class: com.bytedance.jedi.model.guava.cache.RemovalCause.5
        @Override // com.bytedance.jedi.model.guava.cache.RemovalCause
        public boolean wasEvicted() {
            return true;
        }
    };

    RemovalCause() {
        throw null;
    }

    public abstract boolean wasEvicted();

    RemovalCause(AnonymousClass1 anonymousClass1) {
    }
}
