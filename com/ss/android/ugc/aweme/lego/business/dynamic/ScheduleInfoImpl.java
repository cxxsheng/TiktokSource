package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScheduleInfoImpl implements CodeScheduleInfo {
    public final Lazy codes$delegate;
    public final Lazy condition$delegate;
    public final int[] conditions;
    public final String key;
    public final String name;
    public final Lazy priorityOffset$delegate;
    public final Lazy resourceType$delegate;
    public final Lazy scheduleType$delegate;
    public final Lazy sessionStart$delegate;
    public final Lazy sessionStrategy$delegate;
    public final UrgencyProvider urgencyProvider;
    public final Lazy valid$delegate;

    @Override // com.ss.android.ugc.aweme.lego.business.dynamic.CodeScheduleInfo
    public boolean valid() {
        return getValid();
    }

    private final Map<Integer, CodeScheduleInfo> getCodes() {
        return (Map) this.codes$delegate.getValue();
    }

    private final Condition getCondition() {
        return (Condition) this.condition$delegate.getValue();
    }

    private final int getPriorityOffset() {
        return ((Number) this.priorityOffset$delegate.getValue()).intValue();
    }

    private final ResourceType getResourceType() {
        return (ResourceType) this.resourceType$delegate.getValue();
    }

    private final ScheduleType getScheduleType() {
        return (ScheduleType) this.scheduleType$delegate.getValue();
    }

    private final boolean getSessionStart() {
        return ((Boolean) this.sessionStart$delegate.getValue()).booleanValue();
    }

    private final SessionStrategy getSessionStrategy() {
        return (SessionStrategy) this.sessionStrategy$delegate.getValue();
    }

    private final boolean getValid() {
        return ((Boolean) this.valid$delegate.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
    public Condition condition() {
        if (this.conditions != null) {
            return getCondition();
        }
        int[] currentCodes = DynamicConditionHelper.INSTANCE.getCurrentCodes();
        if (currentCodes != null) {
            CodeScheduleInfo codeScheduleInfoCodeInfo = codeInfo(0, currentCodes);
            if (codeScheduleInfoCodeInfo != null) {
                return codeScheduleInfoCodeInfo.condition();
            }
            return getCondition();
        }
        return getCondition();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
    public int priorityOffset() {
        if (this.conditions != null) {
            return getPriorityOffset();
        }
        int[] currentCodes = DynamicConditionHelper.INSTANCE.getCurrentCodes();
        if (currentCodes != null) {
            CodeScheduleInfo codeScheduleInfoCodeInfo = codeInfo(0, currentCodes);
            if (codeScheduleInfoCodeInfo != null) {
                return codeScheduleInfoCodeInfo.priorityOffset();
            }
            return getPriorityOffset();
        }
        return getPriorityOffset();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
    public ResourceType resourceType() {
        if (this.conditions != null) {
            return getResourceType();
        }
        int[] currentCodes = DynamicConditionHelper.INSTANCE.getCurrentCodes();
        if (currentCodes != null) {
            CodeScheduleInfo codeScheduleInfoCodeInfo = codeInfo(0, currentCodes);
            if (codeScheduleInfoCodeInfo != null) {
                return codeScheduleInfoCodeInfo.resourceType();
            }
            return getResourceType();
        }
        return getResourceType();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
    public ScheduleType scheduleType() {
        if (this.conditions != null) {
            return getScheduleType();
        }
        int[] currentCodes = DynamicConditionHelper.INSTANCE.getCurrentCodes();
        if (currentCodes != null) {
            CodeScheduleInfo codeScheduleInfoCodeInfo = codeInfo(0, currentCodes);
            if (codeScheduleInfoCodeInfo != null) {
                return codeScheduleInfoCodeInfo.scheduleType();
            }
            return getScheduleType();
        }
        return getScheduleType();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
    public boolean sessionStart() {
        if (this.conditions != null) {
            return getSessionStart();
        }
        int[] currentCodes = DynamicConditionHelper.INSTANCE.getCurrentCodes();
        if (currentCodes != null) {
            CodeScheduleInfo codeScheduleInfoCodeInfo = codeInfo(0, currentCodes);
            if (codeScheduleInfoCodeInfo != null) {
                return codeScheduleInfoCodeInfo.sessionStart();
            }
            return getSessionStart();
        }
        return getSessionStart();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
    public SessionStrategy sessionStrategy() {
        if (this.conditions != null) {
            return getSessionStrategy();
        }
        int[] currentCodes = DynamicConditionHelper.INSTANCE.getCurrentCodes();
        if (currentCodes != null) {
            CodeScheduleInfo codeScheduleInfoCodeInfo = codeInfo(0, currentCodes);
            if (codeScheduleInfoCodeInfo != null) {
                return codeScheduleInfoCodeInfo.sessionStrategy();
            }
            return getSessionStrategy();
        }
        return getSessionStrategy();
    }

    @Override // com.ss.android.ugc.aweme.lego.business.dynamic.CodeScheduleInfo
    public CodeScheduleInfo codeInfo(int i, int[] currentCodes) {
        Map<Integer, CodeScheduleInfo> codes;
        int[] iArrCopyOf;
        Intrinsics.checkNotNullParameter(currentCodes, "currentCodes");
        if (i < currentCodes.length && (codes = getCodes()) != null) {
            int i2 = currentCodes[i];
            if (!codes.containsKey(Integer.valueOf(i2)) && codes.containsKey(0)) {
                i2 = 0;
            }
            CodeScheduleInfo scheduleInfoImpl = codes.get(Integer.valueOf(i2));
            if (Intrinsics.areEqual(scheduleInfoImpl, TaskScheduleConfig.INSTANCE.getUNKNOWN_INFO())) {
                int[] iArr = this.conditions;
                if (iArr != null) {
                    iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                } else {
                    iArrCopyOf = new int[1];
                }
                String str = this.name;
                iArrCopyOf[iArrCopyOf.length - 1] = i2;
                scheduleInfoImpl = new ScheduleInfoImpl(str, iArrCopyOf, this.urgencyProvider);
                codes.put(Integer.valueOf(i2), scheduleInfoImpl);
            }
            if (i2 == 0) {
                if (scheduleInfoImpl != null) {
                    return scheduleInfoImpl.codeInfo(i + 1, currentCodes);
                }
            } else if (scheduleInfoImpl != null) {
                CodeScheduleInfo codeScheduleInfoCodeInfo = scheduleInfoImpl.codeInfo(i + 1, currentCodes);
                if (codeScheduleInfoCodeInfo != null) {
                    return codeScheduleInfoCodeInfo;
                }
                if (scheduleInfoImpl.valid()) {
                    return scheduleInfoImpl;
                }
            }
        }
        return null;
    }

    public ScheduleInfoImpl(String name, int[] iArr, UrgencyProvider urgencyProvider) {
        String strRelease;
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.conditions = iArr;
        this.urgencyProvider = urgencyProvider;
        if (iArr != null) {
            if (iArr.length == 0) {
                strRelease = name;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append('_');
                sb.append(ArraysKt___ArraysKt.joinToString$default(iArr, (CharSequence) "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                strRelease = StringBuilderCache.release(sb);
                if (strRelease != null) {
                }
            }
            name = strRelease;
        }
        this.key = name;
        this.codes$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 163));
        this.scheduleType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 167));
        this.resourceType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 166));
        this.priorityOffset$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 165));
        this.condition$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 164));
        this.sessionStart$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 168));
        this.sessionStrategy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 169));
        this.valid$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 170));
    }
}
