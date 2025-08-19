package com.ss.android.ugc.nimbleworker.scheduler.helper;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;

/* loaded from: classes21.dex */
public class ScheduleTaskHelper {
    public Provider provider;

    public static final class InstanceHolder {
        public static final ScheduleTaskHelper instance = new ScheduleTaskHelper();
    }

    public interface Provider {
        Condition getCondition(String str);

        int getPriorityOffset(String str);

        ResourceType getResourceType(String str);

        ScheduleType getScheduleType(String str);

        SessionStrategy getSessionStrategy(String str);

        boolean hasConfig(String str);

        boolean isSessionStart(String str);
    }

    public static ScheduleTaskHelper getInstance() {
        return InstanceHolder.instance;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public Condition getCondition(String str) {
        Provider provider = this.provider;
        if (provider != null) {
            return provider.getCondition(str);
        }
        return null;
    }

    public int getPriorityOffset(String str) {
        Provider provider = this.provider;
        if (provider != null) {
            return provider.getPriorityOffset(str);
        }
        return 0;
    }

    public ResourceType getResourceType(String str) {
        Provider provider = this.provider;
        if (provider != null) {
            return provider.getResourceType(str);
        }
        return null;
    }

    public ScheduleType getScheduleType(String str) {
        Provider provider = this.provider;
        if (provider != null) {
            return provider.getScheduleType(str);
        }
        return null;
    }

    public SessionStrategy getSessionStrategy(String str) {
        Provider provider = this.provider;
        if (provider != null) {
            return provider.getSessionStrategy(str);
        }
        return null;
    }

    public boolean hasConfig(String str) {
        Provider provider = this.provider;
        if (provider != null) {
            return provider.hasConfig(str);
        }
        return false;
    }

    public boolean isSessionStart(String str) {
        Provider provider = this.provider;
        if (provider != null) {
            return provider.isSessionStart(str);
        }
        return false;
    }
}
