package com.ss.android.ugc.gamora.recorder.aicreation;

import com.ss.android.ugc.aweme.rv.ICategory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class AICategory implements ICategory {
    public final String mobName;
    public final String name;

    public static final class Server extends AICategory {
        public final String key;

        public final String getKey() {
            return this.key;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Server(String name, String key, String mobName) {
            super(name, mobName, null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(mobName, "mobName");
            this.key = key;
        }
    }

    public final String getMobName() {
        return this.mobName;
    }

    @Override // com.ss.android.ugc.aweme.rv.ICategory
    public String getName() {
        return this.name;
    }

    public static final class My extends AICategory {
        public My() {
            super("我的", "personal_tab", null);
        }
    }

    public AICategory(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this.name = str;
        this.mobName = str2;
    }
}
