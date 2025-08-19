package com.ss.android.ugc.aweme.util;

import X.C0GCA;
import X.C0GCB;
import X.C0I1V;
import android.app.Application;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MiraCastMonitor {
    public static long LIZ;
    public static Keva LIZJ;
    public static DisplayManager LJFF;
    public static int LIZIZ = -1;
    public static final CoroutineScope LIZLLL = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    public static MiraCastState LJ = MiraCastState.STOP;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(274));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(807));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(806));
    public static final C0I1V LJIIIZ = new C0GCA() { // from class: X.0I1V
        @Override // X.C0GCA
        public final void LIZ(long j) throws JSONException {
            if (1 <= j && j < 43200000) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mirror_type", "miracast");
                jSONObject.put("duration", (int) j);
                jSONObject.put("cast_type", "__ott_cast__");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("castsdk_mobile_system_mirroring_over", jSONObject, "com.ss.android.ugc.aweme.util.MiraCastMonitor", "com.ss.android.ugc.aweme.util.MiraCastMonitor$miraCastEventListener$1", "restoreStop", "(J)V", "0");
            }
        }

        @Override // X.C0GCA
        public final void LIZJ(long j) throws JSONException {
            if (1 <= j && j < 43200000) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mirror_type", "miracast");
                jSONObject.put("duration", (int) j);
                jSONObject.put("cast_type", "__ott_cast__");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("castsdk_mobile_system_mirroring_over", jSONObject, "com.ss.android.ugc.aweme.util.MiraCastMonitor", "com.ss.android.ugc.aweme.util.MiraCastMonitor$miraCastEventListener$1", "stop", "(IJ)V", "0");
            }
        }

        @Override // X.C0GCA
        public final void LIZIZ(Display display, boolean z) throws JSONException {
            Intrinsics.checkNotNullParameter(display, "display");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mirror_type", "miracast");
            jSONObject.put("cast_type", "__ott_cast__");
            if (z) {
                jSONObject.put("is_verify", ProfileManager.VERSION);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("castsdk_mobile_system_mirroring_start", jSONObject, "com.ss.android.ugc.aweme.util.MiraCastMonitor", "com.ss.android.ugc.aweme.util.MiraCastMonitor$miraCastEventListener$1", "start", "(ILandroid/view/Display;Z)V", "0");
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static final class JudgmentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ JudgmentType[] $VALUES;
        public static final JudgmentType ACCURATE;
        public static final JudgmentType NO;
        public static final JudgmentType NORMAL;

        public static EnumEntries<JudgmentType> getEntries() {
            return $ENTRIES;
        }

        public static JudgmentType[] values() {
            return (JudgmentType[]) $VALUES.clone();
        }

        static {
            JudgmentType judgmentType = new JudgmentType("ACCURATE", 0);
            ACCURATE = judgmentType;
            JudgmentType judgmentType2 = new JudgmentType("NORMAL", 1);
            NORMAL = judgmentType2;
            JudgmentType judgmentType3 = new JudgmentType("NO", 2);
            NO = judgmentType3;
            JudgmentType[] judgmentTypeArr = {judgmentType, judgmentType2, judgmentType3};
            $VALUES = judgmentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(judgmentTypeArr);
        }

        public static JudgmentType valueOf(String str) {
            return (JudgmentType) Enum.valueOf(JudgmentType.class, str);
        }

        public JudgmentType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static final class MiraCastState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MiraCastState[] $VALUES;
        public static final MiraCastState START;
        public static final MiraCastState STOP;

        public static EnumEntries<MiraCastState> getEntries() {
            return $ENTRIES;
        }

        public static MiraCastState[] values() {
            return (MiraCastState[]) $VALUES.clone();
        }

        static {
            MiraCastState miraCastState = new MiraCastState("START", 0);
            START = miraCastState;
            MiraCastState miraCastState2 = new MiraCastState("STOP", 1);
            STOP = miraCastState2;
            MiraCastState[] miraCastStateArr = {miraCastState, miraCastState2};
            $VALUES = miraCastStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(miraCastStateArr);
        }

        public static MiraCastState valueOf(String str) {
            return (MiraCastState) Enum.valueOf(MiraCastState.class, str);
        }

        public MiraCastState(String str, int i) {
        }
    }

    public static boolean LIZJ() {
        if (NetworkUtils.getNetworkType(AppContextManager.INSTANCE.getApplicationContext()) == NetworkUtils.NetworkType.WIFI) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Application application) {
        DisplayManager displayManager;
        Display[] displays;
        Intrinsics.checkNotNullParameter(application, "application");
        if (!ProcessUtils.isMainProcess(application)) {
            return;
        }
        if (LJFF == null) {
            Object systemService = application.getSystemService("display");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            DisplayManager displayManager2 = (DisplayManager) systemService;
            LJFF = displayManager2;
            displayManager2.registerDisplayListener((MiraCastMonitor$displayListener$2$1) LJII.getValue(), null);
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe((C0GCB) LJIIIIZZ.getValue());
        }
        C0I1V miraCastStateListener = LJIIIZ;
        Intrinsics.checkNotNullParameter(miraCastStateListener, "miraCastStateListener");
        ((CopyOnWriteArraySet) LJI.getValue()).add(miraCastStateListener);
        if (LIZJ() && (displayManager = LJFF) != null && (displays = displayManager.getDisplays()) != null) {
            int length = displays.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    Display display = displays[i];
                    if (display != null && display.getDisplayId() != 0 && LJ != MiraCastState.START) {
                        LIZIZ = display.getDisplayId();
                        LIZLLL(display.getDisplayId(), display, LIZ(display));
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MiraCastMonitor$register$1(null), 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (r7.equals("redmi") == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d1, code lost:
    
        if (r7.equals("xiaomi") == false) goto L7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0194  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.util.MiraCastMonitor.JudgmentType LIZ(android.view.Display r18) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.util.MiraCastMonitor.LIZ(android.view.Display):com.ss.android.ugc.aweme.util.MiraCastMonitor$JudgmentType");
    }

    public static void LIZLLL(int i, Display display, JudgmentType judgmentType) {
        LJ = MiraCastState.START;
        LIZ = System.currentTimeMillis();
        if (judgmentType == JudgmentType.NO) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LIZLLL, Dispatchers.getMain(), null, new MiraCastMonitor$notifyStart$1(i, display, judgmentType, null), 2, null);
    }
}
