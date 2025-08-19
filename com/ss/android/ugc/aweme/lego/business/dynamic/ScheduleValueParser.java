package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.aweme.lego.condition.AnrDegradeCondition;
import com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition;
import com.ss.android.ugc.aweme.lego.condition.BlockDegradeCondition;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.DelayIdleCondition;
import com.ss.android.ugc.aweme.lego.condition.FirstFrameCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.condition.LandingPagePayCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageSearchCondition;
import com.ss.android.ugc.aweme.lego.condition.MainIdleCondition;
import com.ss.android.ugc.aweme.lego.condition.NoUICondition;
import com.ss.android.ugc.aweme.lego.condition.SkipCondition;
import com.ss.android.ugc.aweme.lego.condition.TeenModeCondition;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;

/* loaded from: classes21.dex */
public final class ScheduleValueParser {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final ResourceType resourceType(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 10) {
                        if (i != 20) {
                            if (i != 30) {
                                if (i != 80) {
                                    if (i != 90) {
                                        if (i != 100) {
                                            if (i != 110) {
                                                return null;
                                            }
                                            return ResourceType.THREAD_LOW;
                                        }
                                        return ResourceType.THREAD_NORMAL;
                                    }
                                    return ResourceType.THREAD_HIGH;
                                }
                                return ResourceType.THREAD_REALTIME;
                            }
                            return ResourceType.REMOTE_IO;
                        }
                        return ResourceType.LOCAL_IO;
                    }
                    return ResourceType.MIXED;
                }
                return ResourceType.MAIN;
            }
            return ResourceType.DIRECT;
        }

        public final ScheduleType scheduleType(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 64) {
                        if (i != 96) {
                            if (i != 128) {
                                if (i != 160) {
                                    if (i != 192) {
                                        return null;
                                    }
                                    return ScheduleType.REMOTE_IO_LACK_DEFAULT;
                                }
                                return ScheduleType.NORMAL_LOW;
                            }
                            return ScheduleType.NORMAL_DEFAULT;
                        }
                        return ScheduleType.NORMAL_HIGH_TYPE_0;
                    }
                    return ScheduleType.NORMAL_HIGH_TYPE_1;
                }
                return ScheduleType.NORMAL_HIGH;
            }
            return ScheduleType.IMMEDIATELY;
        }

        public final Condition condition(int i) {
            if (i != 1018) {
                if (i != 1019) {
                    if (i != 1021) {
                        switch (i) {
                            case 1:
                                return BootFinishCondition.INSTANCE;
                            case 2:
                                return AppBackgroundCondition.INSTANCE;
                            case 3:
                                return MainIdleCondition.INSTANCE;
                            case 4:
                                return DelayIdleCondition.INSTANCE;
                            case 5:
                                return NoUICondition.INSTANCE;
                            case 6:
                                return FirstFrameCondition.INSTANCE;
                            default:
                                switch (i) {
                                    case 100:
                                        return SkipCondition.INSTANCE;
                                    case 101:
                                        return AnrDegradeCondition.INSTANCE;
                                    case 102:
                                        return TeenModeCondition.INSTANCE;
                                    case 103:
                                        return BlockDegradeCondition.INSTANCE;
                                    case 104:
                                        return LandingPageConditions.INSTANCE.get(102);
                                    default:
                                        switch (i) {
                                            case 1002:
                                                return LandingPagePayCondition.INSTANCE;
                                            case 1003:
                                                return LandingPageSearchCondition.INSTANCE;
                                            case 1004:
                                                return LandingPageConditions.INSTANCE.get(1);
                                            case 1005:
                                                return LandingPageConditions.INSTANCE.get(2);
                                            case 1006:
                                                return LandingPageConditions.INSTANCE.get(4);
                                            case 1007:
                                                return LandingPageConditions.INSTANCE.get(100);
                                            case 1008:
                                                return LandingPageConditions.INSTANCE.get(7);
                                            case 1009:
                                                return LandingPageConditions.INSTANCE.get(8);
                                            case 1010:
                                                return LandingPageConditions.INSTANCE.get(9);
                                            case 1011:
                                                return LandingPageConditions.INSTANCE.get(6);
                                            case 1012:
                                                return LandingPageConditions.INSTANCE.get(10);
                                            case 1013:
                                                return LandingPageConditions.INSTANCE.get(11);
                                            case 1014:
                                                return LandingPageConditions.INSTANCE.get(12);
                                            case 1015:
                                                return LandingPageConditions.INSTANCE.get(13);
                                            default:
                                                return null;
                                        }
                                }
                        }
                    }
                    return LandingPageConditions.INSTANCE.get(17);
                }
                return LandingPageConditions.INSTANCE.get(15);
            }
            return LandingPageConditions.INSTANCE.get(14);
        }
    }
}
