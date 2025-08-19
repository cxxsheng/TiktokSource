package com.tt.miniapp.container;

import android.os.SystemClock;
import com.tt.SafeBundle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LaunchData {
    public static final Companion Companion = new Companion();
    public final SafeBundle bundleData;
    public final String routeId;
    public final Lazy fromHistory$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 525));
    public final Lazy moveToFront$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 529));
    public final Lazy startTimestamp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 534));
    public final Lazy startUptime$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 535));
    public final Lazy startActivityTs$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 532));
    public final Lazy startActivityCpuTime$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 531));
    public final Lazy language$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 527));
    public final Lazy startMode$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 533));
    public final Lazy entranceClickUptime$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 524));
    public final Lazy restartWithExistActivity$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 530));
    public final Lazy launchFromFeedDirectPlay$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 528));
    public final Lazy isCloudCleanPkg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 526));

    @JvmStatic
    public static final LaunchData createLaunchData(boolean z, SafeBundle safeBundle) {
        return Companion.createLaunchData(z, safeBundle);
    }

    public final long getEntranceClickUptime() {
        return ((Number) this.entranceClickUptime$delegate.getValue()).longValue();
    }

    public final boolean getFromHistory() {
        return ((Boolean) this.fromHistory$delegate.getValue()).booleanValue();
    }

    public final String getLanguage() {
        return (String) this.language$delegate.getValue();
    }

    public final boolean getLaunchFromFeedDirectPlay() {
        return ((Boolean) this.launchFromFeedDirectPlay$delegate.getValue()).booleanValue();
    }

    public final boolean getMoveToFront() {
        return ((Boolean) this.moveToFront$delegate.getValue()).booleanValue();
    }

    public final boolean getRestartWithExistActivity() {
        return ((Boolean) this.restartWithExistActivity$delegate.getValue()).booleanValue();
    }

    public final long getStartActivityCpuTime() {
        return ((Number) this.startActivityCpuTime$delegate.getValue()).longValue();
    }

    public final long getStartActivityTs() {
        return ((Number) this.startActivityTs$delegate.getValue()).longValue();
    }

    public final String getStartMode() {
        Object value = this.startMode$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-startMode>(...)");
        return (String) value;
    }

    public final long getStartTimestamp() {
        return ((Number) this.startTimestamp$delegate.getValue()).longValue();
    }

    public final long getStartUptime() {
        return ((Number) this.startUptime$delegate.getValue()).longValue();
    }

    public final boolean isCloudCleanPkg() {
        return ((Boolean) this.isCloudCleanPkg$delegate.getValue()).booleanValue();
    }

    public static final class Companion {
        @JvmStatic
        public final LaunchData createLaunchData(boolean z, SafeBundle bundleData) {
            Intrinsics.checkNotNullParameter(bundleData, "bundleData");
            if (z) {
                bundleData.putBoolean("mp_open_activity_launch_from_history", true);
                bundleData.putBoolean("mp_open_activity_move_to_front", false);
                bundleData.putString("bdp_open_route_id", RouteIdCreator.createRouteId());
                bundleData.putLong("bdp_open_start_timestamp", System.currentTimeMillis());
                bundleData.putLong("bdp_open_start_uptime", SystemClock.uptimeMillis());
            }
            String routeId = bundleData.getString("bdp_open_route_id", RouteIdCreator.createRouteId());
            Intrinsics.checkNotNullExpressionValue(routeId, "routeId");
            return new LaunchData(routeId, bundleData);
        }
    }

    public LaunchData(String str, SafeBundle safeBundle) {
        this.routeId = str;
        this.bundleData = safeBundle;
    }
}
