package com.bytedance.common.wschannel;

/* loaded from: classes3.dex */
public class DefaultConfigProviders {
    public static final ConfigProvider<Boolean> DEFAULT_BOOLEAN = new ConfigProvider<Boolean>() { // from class: com.bytedance.common.wschannel.DefaultConfigProviders.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.common.wschannel.ConfigProvider
        public Boolean get() {
            return Boolean.FALSE;
        }
    };
}
