package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.aweme.lego.experiment.DynamicConditionEnable;
import com.ss.android.ugc.nimbleworker.condition.DynamicCondition;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.DynamicConditionInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DynamicConditionConfig {
    public static final DynamicConditionConfig INSTANCE = new DynamicConditionConfig();
    public static volatile boolean enable = DynamicConditionEnable.INSTANCE.getEnable();
    public static final DynamicConditionInfo UNKNOWN_INFO = new DynamicConditionInfo() { // from class: com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConditionConfig$UNKNOWN_INFO$1
        @Override // com.ss.android.ugc.nimbleworker.scheduler.DynamicConditionInfo
        public final DynamicCondition condition() {
            return null;
        }
    };
    public static final Lazy configMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(983));

    public final boolean getEnable() {
        return enable;
    }

    public final DynamicConditionInfo getUNKNOWN_INFO() {
        return UNKNOWN_INFO;
    }

    public final void init() {
        getConfigMap();
    }

    private final ConcurrentHashMap<String, DynamicConditionInfo> getConfigMap() {
        return (ConcurrentHashMap) configMap$delegate.getValue();
    }

    public final void setEnable(boolean z) {
        enable = z;
    }

    public final DynamicCondition getDynamicCondition(String str) {
        DynamicConditionInfo info;
        if (str == null || (info = INSTANCE.getInfo(str)) == null) {
            return null;
        }
        return info.condition();
    }

    public final boolean hasConfig(String str) {
        if (str == null || INSTANCE.getInfo(str) == null) {
            return false;
        }
        return true;
    }

    private final DynamicConditionInfo getInfo(String str) {
        DynamicConditionInfo dynamicConditionInfo = getConfigMap().get(str);
        if (Intrinsics.areEqual(dynamicConditionInfo, UNKNOWN_INFO)) {
            DynamicConditionInfoImpl dynamicConditionInfoImpl = new DynamicConditionInfoImpl(str);
            getConfigMap().put(str, dynamicConditionInfoImpl);
            return dynamicConditionInfoImpl;
        }
        return dynamicConditionInfo;
    }

    public final CacheWrapper commit(CacheWrapper wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        String strKey = wrapper.key();
        Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
        DynamicConditionInfo info = getInfo(strKey);
        if (info instanceof CacheWrapper.DynamicConditionProvider) {
            wrapper.setDynamicConditionProvider((CacheWrapper.DynamicConditionProvider) info);
        }
        return wrapper;
    }
}
