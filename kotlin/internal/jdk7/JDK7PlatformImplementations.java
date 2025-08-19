package kotlin.internal.jdk7;

import com.GlobalProxyLancet;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.internal.PlatformImplementations;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class JDK7PlatformImplementations extends PlatformImplementations {

    public static final class ReflectSdkVersion {
        public static final ReflectSdkVersion INSTANCE = new ReflectSdkVersion();
        public static final Integer sdkVersion;

        static {
            Integer num = null;
            try {
                Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                if (obj instanceof Integer) {
                    Integer num2 = (Integer) obj;
                    if (num2 != null && num2.intValue() > 0) {
                        num = num2;
                    }
                }
            } catch (Throwable unused) {
            }
            sdkVersion = num;
        }
    }

    private final boolean sdkIsNullOrAtLeast(int i) {
        Integer num = ReflectSdkVersion.sdkVersion;
        if (num != null && num.intValue() < i) {
            return false;
        }
        return true;
    }

    @Override // kotlin.internal.PlatformImplementations
    public List<Throwable> getSuppressed(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (sdkIsNullOrAtLeast(19)) {
            Throwable[] suppressed = exception.getSuppressed();
            Intrinsics.checkNotNullExpressionValue(suppressed, "getSuppressed(...)");
            return ArraysKt___ArraysJvmKt.asList(suppressed);
        }
        return super.getSuppressed(exception);
    }

    @Override // kotlin.internal.PlatformImplementations
    public void addSuppressed(Throwable cause, Throwable exception) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (sdkIsNullOrAtLeast(19)) {
            cause.addSuppressed(exception);
        } else {
            super.addSuppressed(cause, exception);
        }
    }
}
