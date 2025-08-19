package com.tt.miniapp.video.strategy.condition;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public abstract class Matcher {
    public static final Companion Companion = new Companion();

    public abstract boolean match(List<String> list, List<String> list2);

    public static final class CompareMatcher extends Matcher {
        public final boolean considerEqual;
        public final boolean greater;

        public final boolean getConsiderEqual() {
            return this.considerEqual;
        }

        public final boolean getGreater() {
            return this.greater;
        }

        public CompareMatcher(boolean z, boolean z2) {
            this.greater = z;
            this.considerEqual = z2;
        }

        @Override // com.tt.miniapp.video.strategy.condition.Matcher
        public boolean match(List<String> value1, List<String> value2) {
            Double doubleOrNull;
            Intrinsics.checkNotNullParameter(value1, "value1");
            Intrinsics.checkNotNullParameter(value2, "value2");
            if (value1.size() != 1 || value2.size() != 1 || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(value1.get(0))) == null) {
                return false;
            }
            double dDoubleValue = doubleOrNull.doubleValue();
            Double doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(value2.get(0));
            if (doubleOrNull2 == null) {
                return false;
            }
            double dDoubleValue2 = doubleOrNull2.doubleValue();
            if (this.considerEqual) {
                if (this.greater) {
                    if (dDoubleValue < dDoubleValue2) {
                        return false;
                    }
                } else if (dDoubleValue > dDoubleValue2) {
                    return false;
                }
            } else if (this.greater) {
                if (dDoubleValue <= dDoubleValue2) {
                    return false;
                }
            } else if (dDoubleValue >= dDoubleValue2) {
                return false;
            }
            return true;
        }
    }

    public static final class Companion {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final Matcher of(String constraint) {
            Intrinsics.checkNotNullParameter(constraint, "constraint");
            int iHashCode = constraint.hashCode();
            if (iHashCode != 1921) {
                if (iHashCode != 1983) {
                    if (iHashCode != 3240) {
                        if (iHashCode == 3643) {
                            if (constraint.equals("rm")) {
                                return RangeMatcher.INSTANCE;
                            }
                        } else {
                            switch (iHashCode) {
                                case 60:
                                    if (!constraint.equals("<")) {
                                        return null;
                                    }
                                    break;
                                case 61:
                                    if (constraint.equals("=")) {
                                        return EqualMatcher.INSTANCE;
                                    }
                                    break;
                                case BaseNotice.CREATOR /* 62 */:
                                    if (!constraint.equals(">")) {
                                        return null;
                                    }
                                    break;
                            }
                        }
                    } else if (constraint.equals("em")) {
                        return EnumMatcher.INSTANCE;
                    }
                    return null;
                }
                if (!constraint.equals(">=")) {
                    return null;
                }
            } else if (!constraint.equals("<=")) {
                return null;
            }
            return new CompareMatcher(StringsKt__StringsJVMKt.startsWith$default(constraint, ">", false, 2, null), StringsKt__StringsKt.contains$default((CharSequence) constraint, (CharSequence) "=", false, 2, (Object) null));
        }
    }

    public static final class EnumMatcher extends Matcher {
        public static final EnumMatcher INSTANCE = new EnumMatcher();

        @Override // com.tt.miniapp.video.strategy.condition.Matcher
        public boolean match(List<String> value1, List<String> value2) {
            Intrinsics.checkNotNullParameter(value1, "value1");
            Intrinsics.checkNotNullParameter(value2, "value2");
            return value2.containsAll(value1);
        }
    }

    public static final class EqualMatcher extends Matcher {
        public static final EqualMatcher INSTANCE = new EqualMatcher();

        @Override // com.tt.miniapp.video.strategy.condition.Matcher
        public boolean match(List<String> value1, List<String> value2) {
            Intrinsics.checkNotNullParameter(value1, "value1");
            Intrinsics.checkNotNullParameter(value2, "value2");
            boolean z = false;
            if (value1.size() == value2.size()) {
                List listSorted = CollectionsKt___CollectionsKt.sorted(value2);
                z = true;
                int i = 0;
                for (Object obj : CollectionsKt___CollectionsKt.sorted(value1)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (!Intrinsics.areEqual(listSorted.get(i), obj)) {
                        z = false;
                    }
                    i = i2;
                }
            }
            return z;
        }
    }

    public static final class RangeMatcher extends Matcher {
        public static final RangeMatcher INSTANCE = new RangeMatcher();

        @Override // com.tt.miniapp.video.strategy.condition.Matcher
        public boolean match(List<String> value1, List<String> value2) {
            Double doubleOrNull;
            double dDoubleValue;
            Intrinsics.checkNotNullParameter(value1, "value1");
            Intrinsics.checkNotNullParameter(value2, "value2");
            if (!value1.isEmpty() && value1.size() <= 2 && value2.size() == 2 && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(value2.get(0))) != null) {
                double dDoubleValue2 = doubleOrNull.doubleValue();
                Double doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(value2.get(1));
                if (doubleOrNull2 != null) {
                    double dDoubleValue3 = doubleOrNull2.doubleValue();
                    Double doubleOrNull3 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(value1.get(0));
                    if (doubleOrNull3 != null) {
                        double dDoubleValue4 = doubleOrNull3.doubleValue();
                        if (value1.size() == 1) {
                            dDoubleValue = dDoubleValue4;
                        } else {
                            Double doubleOrNull4 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(value1.get(1));
                            if (doubleOrNull4 != null) {
                                dDoubleValue = doubleOrNull4.doubleValue();
                            }
                        }
                        if (dDoubleValue4 >= dDoubleValue2 && dDoubleValue <= dDoubleValue3) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }
}
