package com.ss.android.ugc.aweme.tools.infini.unifyeditor;

import X.C692300Qyv;
import X.C694510R5y;
import X.C764350Trq;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes11.dex */
public interface UnifyEditorApi extends InterfaceC383470Ety {
    void A11();

    void Gf1(C764350Trq c764350Trq);

    void HH0(Boolean bool, String str);

    void Ld0(Function function);

    void Pq();

    void SN0(Boolean bool, PausePreviewReason pausePreviewReason);

    C692300Qyv Y6();

    void Zo();

    MutableLiveData aV();

    MutableLiveData bL0();

    C694510R5y eK();

    boolean hasNext();

    boolean hasPrevious();

    void kq(String str);

    void m70(boolean z);

    void ns0();

    void oi1();

    MutableLiveData tc0();

    void tq(UIVisibilityEventScene uIVisibilityEventScene, boolean z, long j);

    MutableLiveData vc();

    String w61();

    C692300Qyv yf0();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Function {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Function[] $VALUES;
        public static final Function CROP;
        public static final Function TRIM;

        public static EnumEntries<Function> getEntries() {
            return $ENTRIES;
        }

        public static Function[] values() {
            return (Function[]) $VALUES.clone();
        }

        static {
            Function function = new Function("TRIM", 0);
            TRIM = function;
            Function function2 = new Function("CROP", 1);
            CROP = function2;
            Function[] functionArr = {function, function2};
            $VALUES = functionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(functionArr);
        }

        public static Function valueOf(String str) {
            return (Function) Enum.valueOf(Function.class, str);
        }

        public Function(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PausePreviewReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PausePreviewReason[] $VALUES;
        public static final PausePreviewReason ADD_MEDIA;
        public static final PausePreviewReason DELETE_MEDIA;
        public static final PausePreviewReason ENTER_EDITOR;
        public static final PausePreviewReason FUNCTION_CHANGE;
        public static final PausePreviewReason MUSIC_BEAT_CLICK;
        public static final PausePreviewReason PAUSE_CLICK;
        public static final PausePreviewReason PLAY_FINISH;
        public static final PausePreviewReason SELECT_MEDIA;
        public static final PausePreviewReason TRIMMING;

        public static EnumEntries<PausePreviewReason> getEntries() {
            return $ENTRIES;
        }

        public static PausePreviewReason[] values() {
            return (PausePreviewReason[]) $VALUES.clone();
        }

        static {
            PausePreviewReason pausePreviewReason = new PausePreviewReason("ENTER_EDITOR", 0);
            ENTER_EDITOR = pausePreviewReason;
            PausePreviewReason pausePreviewReason2 = new PausePreviewReason("ADD_MEDIA", 1);
            ADD_MEDIA = pausePreviewReason2;
            PausePreviewReason pausePreviewReason3 = new PausePreviewReason("PLAY_FINISH", 2);
            PLAY_FINISH = pausePreviewReason3;
            PausePreviewReason pausePreviewReason4 = new PausePreviewReason("PAUSE_CLICK", 3);
            PAUSE_CLICK = pausePreviewReason4;
            PausePreviewReason pausePreviewReason5 = new PausePreviewReason("SELECT_MEDIA", 4);
            SELECT_MEDIA = pausePreviewReason5;
            PausePreviewReason pausePreviewReason6 = new PausePreviewReason("FUNCTION_CHANGE", 5);
            FUNCTION_CHANGE = pausePreviewReason6;
            PausePreviewReason pausePreviewReason7 = new PausePreviewReason("DELETE_MEDIA", 6);
            DELETE_MEDIA = pausePreviewReason7;
            PausePreviewReason pausePreviewReason8 = new PausePreviewReason("MUSIC_BEAT_CLICK", 7);
            MUSIC_BEAT_CLICK = pausePreviewReason8;
            PausePreviewReason pausePreviewReason9 = new PausePreviewReason("TRIMMING", 8);
            TRIMMING = pausePreviewReason9;
            PausePreviewReason[] pausePreviewReasonArr = {pausePreviewReason, pausePreviewReason2, pausePreviewReason3, pausePreviewReason4, pausePreviewReason5, pausePreviewReason6, pausePreviewReason7, pausePreviewReason8, pausePreviewReason9};
            $VALUES = pausePreviewReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pausePreviewReasonArr);
        }

        public static PausePreviewReason valueOf(String str) {
            return (PausePreviewReason) Enum.valueOf(PausePreviewReason.class, str);
        }

        public PausePreviewReason(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UIVisibilityEventScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UIVisibilityEventScene[] $VALUES;
        public static final UIVisibilityEventScene CROP_CROPPING;
        public static final UIVisibilityEventScene TRIM_DRAGGING;
        public static final UIVisibilityEventScene TRIM_RANGE_ADJUSTING;

        public static EnumEntries<UIVisibilityEventScene> getEntries() {
            return $ENTRIES;
        }

        public static UIVisibilityEventScene[] values() {
            return (UIVisibilityEventScene[]) $VALUES.clone();
        }

        static {
            UIVisibilityEventScene uIVisibilityEventScene = new UIVisibilityEventScene("TRIM_DRAGGING", 0);
            TRIM_DRAGGING = uIVisibilityEventScene;
            UIVisibilityEventScene uIVisibilityEventScene2 = new UIVisibilityEventScene("CROP_CROPPING", 1);
            CROP_CROPPING = uIVisibilityEventScene2;
            UIVisibilityEventScene uIVisibilityEventScene3 = new UIVisibilityEventScene("TRIM_RANGE_ADJUSTING", 2);
            TRIM_RANGE_ADJUSTING = uIVisibilityEventScene3;
            UIVisibilityEventScene[] uIVisibilityEventSceneArr = {uIVisibilityEventScene, uIVisibilityEventScene2, uIVisibilityEventScene3};
            $VALUES = uIVisibilityEventSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uIVisibilityEventSceneArr);
        }

        public static UIVisibilityEventScene valueOf(String str) {
            return (UIVisibilityEventScene) Enum.valueOf(UIVisibilityEventScene.class, str);
        }

        public UIVisibilityEventScene(String str, int i) {
        }
    }
}
