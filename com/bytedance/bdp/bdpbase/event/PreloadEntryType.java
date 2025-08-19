package com.bytedance.bdp.bdpbase.event;

import X.C482970Iq4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public abstract class PreloadEntryType {
    public static final Companion Companion = new Companion();
    public final String name;

    public /* synthetic */ PreloadEntryType(String str, int i) {
        this(str);
    }

    public static final class ActivityLaunch extends PreloadEntryType {
        public static final ActivityLaunch INSTANCE = new ActivityLaunch();

        public ActivityLaunch() {
            super("activity_launch", 0);
        }
    }

    public static final class Launch extends PreloadEntryType {
        public static final Launch INSTANCE = new Launch();

        public Launch() {
            super("launch", 0);
        }
    }

    public static final class PendingJsc extends PreloadEntryType {
        public static final PendingJsc INSTANCE = new PendingJsc();

        public PendingJsc() {
            super("pending_jsc", 0);
        }
    }

    public static final class PendingWeb extends PreloadEntryType {
        public static final PendingWeb INSTANCE = new PendingWeb();

        public PendingWeb() {
            super("pending_web", 0);
        }
    }

    public static final class PreloadApp extends PreloadEntryType {
        public static final PreloadApp INSTANCE = new PreloadApp();

        public PreloadApp() {
            super("preload_app", 0);
        }
    }

    public static final class ReadyNextContext extends PreloadEntryType {
        public static final ReadyNextContext INSTANCE = new ReadyNextContext();

        public ReadyNextContext() {
            super("ready_next_context", 0);
        }
    }

    public static final class StartNextContext extends PreloadEntryType {
        public static final StartNextContext INSTANCE = new StartNextContext();

        public StartNextContext() {
            super("start_next_context", 0);
        }
    }

    public static final class SubPageWeb extends PreloadEntryType {
        public static final SubPageWeb INSTANCE = new SubPageWeb();

        public SubPageWeb() {
            super("subpage_web", 0);
        }
    }

    public PreloadEntryType(String str) {
        this.name = str;
    }

    public static final class OuterInit extends PreloadEntryType {
        /* JADX WARN: Illegal instructions before constructor call */
        public OuterInit(String from) {
            Intrinsics.checkNotNullParameter(from, "from");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("outer_");
            sb.append(from);
            super(StringBuilderCache.release(sb), 0);
        }
    }

    public static final class Companion {
        @JvmStatic
        public final PreloadEntryType from(String entryTypeString) {
            Intrinsics.checkNotNullParameter(entryTypeString, "entryTypeString");
            PreloadApp preloadApp = PreloadApp.INSTANCE;
            if (!Intrinsics.areEqual(entryTypeString, preloadApp.name)) {
                StartNextContext startNextContext = StartNextContext.INSTANCE;
                if (!Intrinsics.areEqual(entryTypeString, startNextContext.name)) {
                    ReadyNextContext readyNextContext = ReadyNextContext.INSTANCE;
                    if (!Intrinsics.areEqual(entryTypeString, readyNextContext.name)) {
                        PendingJsc pendingJsc = PendingJsc.INSTANCE;
                        if (!Intrinsics.areEqual(entryTypeString, pendingJsc.name)) {
                            PendingWeb pendingWeb = PendingWeb.INSTANCE;
                            if (!Intrinsics.areEqual(entryTypeString, pendingWeb.name)) {
                                SubPageWeb subPageWeb = SubPageWeb.INSTANCE;
                                if (!Intrinsics.areEqual(entryTypeString, subPageWeb.name)) {
                                    Launch launch = Launch.INSTANCE;
                                    if (!Intrinsics.areEqual(entryTypeString, launch.name)) {
                                        ActivityLaunch activityLaunch = ActivityLaunch.INSTANCE;
                                        if (!Intrinsics.areEqual(entryTypeString, activityLaunch.name)) {
                                            C482970Iq4 c482970Iq4 = new PreloadEntryType() { // from class: X.0Iq4
                                            };
                                            if (!Intrinsics.areEqual(entryTypeString, c482970Iq4.name)) {
                                                if (StringsKt__StringsJVMKt.startsWith$default(entryTypeString, "outer_", false, 2, null)) {
                                                    String strSubstring = entryTypeString.substring(6);
                                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                    return new OuterInit(strSubstring);
                                                }
                                                return new OuterInit("unknown");
                                            }
                                            return c482970Iq4;
                                        }
                                        return activityLaunch;
                                    }
                                    return launch;
                                }
                                return subPageWeb;
                            }
                            return pendingWeb;
                        }
                        return pendingJsc;
                    }
                    return readyNextContext;
                }
                return startNextContext;
            }
            return preloadApp;
        }
    }
}
