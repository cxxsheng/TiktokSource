package com.ss.android.ugc.aweme.interfaces;

import X.C01HU;
import kotlin.jvm.JvmStatic;

/* loaded from: classes50.dex */
public final class ConfigManagerDefault implements IConfigManager {
    public static final Companion Companion = new Companion();
    public static final ConfigManagerDefault instance = new ConfigManagerDefault();

    @JvmStatic
    public static final IConfigManager getInstance() {
        return Companion.getInstance();
    }

    public static final class Companion {
        @JvmStatic
        public final IConfigManager getInstance() {
            return ConfigManagerDefault.instance;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IConfigManager
    public C01HU getPreloadHelperConfig() {
        return new C01HU();
    }
}
