package com.ss.android.ugc.aweme.sticker.delegate;

import X.C0S1H;
import X.C736190SnW;
import X.C736420Snt;
import X.C736460Snx;
import X.InterfaceC736130SnQ;
import Y.AObjectS155S0100000_17;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface IPreviewApiDelegate {
    boolean Ad(String str);

    InterfaceC736130SnQ Bd();

    boolean Cd(String str);

    Pair<Integer, Integer> Dd();

    C736190SnW Ed();

    int Fd();

    void Gd(LifecycleOwner lifecycleOwner, AObjectS155S0100000_17 aObjectS155S0100000_17);

    void Hd(String str);

    void Id(LifecycleOwner lifecycleOwner, AObjectS155S0100000_17 aObjectS155S0100000_17);

    C736460Snx Jd(WindowSizeStrategy windowSizeStrategy);

    void Kd(GestureStatus gestureStatus);

    C736460Snx LIZ();

    C736460Snx LJ();

    void Ld(int i, int i2, int i3, int i4, int i5);

    Integer Md(String str);

    boolean Nd();

    Long Od(String str);

    C736420Snt Pd();

    boolean Qd(String str);

    PreviewRenderInfo Rd(String str);

    void Sd(boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, int i5, int i6, boolean z5);

    LiveData Td(String str);

    int Ud();

    void Vd(boolean z);

    boolean Wd();

    Pair<Integer, Integer> Xd();

    void Yd(LifecycleOwner lifecycleOwner, AObjectS155S0100000_17 aObjectS155S0100000_17);

    int getDuration();

    @Deprecated(message = "请不要使用这个接口，在infini环境下一定返回空，只是为了兼容cx导致增加了这个接口", replaceWith = @ReplaceWith(expression = "IStickerASVEEditorDelegate", imports = {}))
    C0S1H getEditor();

    int getPlayProgress();

    Triple<Integer, Integer, int[]> getPreviewInfo();

    boolean isPlaying();

    void t3(boolean z);

    void tc(boolean z, boolean z2, boolean z3);

    void xd(String str, boolean z, boolean z2);

    boolean yd(String str);

    void zd(int i, int i2, int i3, int i4, int i5, boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GestureStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GestureStatus[] $VALUES;
        public static final GestureStatus NORMAL;
        public static final GestureStatus STICKER;

        public static EnumEntries<GestureStatus> getEntries() {
            return $ENTRIES;
        }

        public static GestureStatus[] values() {
            return (GestureStatus[]) $VALUES.clone();
        }

        static {
            GestureStatus gestureStatus = new GestureStatus("NORMAL", 0);
            NORMAL = gestureStatus;
            GestureStatus gestureStatus2 = new GestureStatus("STICKER", 1);
            STICKER = gestureStatus2;
            GestureStatus[] gestureStatusArr = {gestureStatus, gestureStatus2};
            $VALUES = gestureStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gestureStatusArr);
        }

        public static GestureStatus valueOf(String str) {
            return (GestureStatus) Enum.valueOf(GestureStatus.class, str);
        }

        public GestureStatus(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WindowSizeStrategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WindowSizeStrategy[] $VALUES;
        public static final WindowSizeStrategy NORMAL;
        public static final WindowSizeStrategy NOTE;

        public static EnumEntries<WindowSizeStrategy> getEntries() {
            return $ENTRIES;
        }

        public static WindowSizeStrategy[] values() {
            return (WindowSizeStrategy[]) $VALUES.clone();
        }

        static {
            WindowSizeStrategy windowSizeStrategy = new WindowSizeStrategy("NOTE", 0);
            NOTE = windowSizeStrategy;
            WindowSizeStrategy windowSizeStrategy2 = new WindowSizeStrategy("NORMAL", 1);
            NORMAL = windowSizeStrategy2;
            WindowSizeStrategy[] windowSizeStrategyArr = {windowSizeStrategy, windowSizeStrategy2};
            $VALUES = windowSizeStrategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(windowSizeStrategyArr);
        }

        public static WindowSizeStrategy valueOf(String str) {
            return (WindowSizeStrategy) Enum.valueOf(WindowSizeStrategy.class, str);
        }

        public WindowSizeStrategy(String str, int i) {
        }
    }
}
