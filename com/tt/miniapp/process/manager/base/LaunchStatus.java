package com.tt.miniapp.process.manager.base;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class LaunchStatus {
    public static final Companion Companion = new Companion();
    public final int level;
    public final String name;

    @JvmStatic
    public static final LaunchStatus toLaunchStatus(String str) {
        return Companion.toLaunchStatus(str);
    }

    public String toString() {
        return this.name;
    }

    public static final class Bind extends LaunchStatus {
        public static final Bind INSTANCE = new Bind();

        public Bind() {
            super("bind", 1);
        }
    }

    public static final class Env extends LaunchStatus {
        public static final Env INSTANCE = new Env();

        public Env() {
            super("env", 2);
        }
    }

    public static final class Idle extends LaunchStatus {
        public static final Idle INSTANCE = new Idle();

        public Idle() {
            super("idle", 0);
        }
    }

    public static final class Ready extends LaunchStatus {
        public static final Ready INSTANCE = new Ready();

        public Ready() {
            super("ready", 3);
        }
    }

    public final int compareTo(LaunchStatus other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.level, other.level);
    }

    public static final class Companion {
        @JvmStatic
        public final LaunchStatus toLaunchStatus(String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            Idle idle = Idle.INSTANCE;
            if (!Intrinsics.areEqual(status, idle.name)) {
                Bind bind = Bind.INSTANCE;
                if (!Intrinsics.areEqual(status, bind.name)) {
                    Env env = Env.INSTANCE;
                    if (!Intrinsics.areEqual(status, env.name)) {
                        Ready ready = Ready.INSTANCE;
                        if (!Intrinsics.areEqual(status, ready.name)) {
                            return null;
                        }
                        return ready;
                    }
                    return env;
                }
                return bind;
            }
            return idle;
        }
    }

    public LaunchStatus(String str, int i) {
        this.name = str;
        this.level = i;
    }
}
