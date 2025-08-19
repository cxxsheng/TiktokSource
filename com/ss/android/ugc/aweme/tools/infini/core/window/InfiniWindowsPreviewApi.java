package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.AbstractC2401761ItP;
import X.C0SKJ;
import X.C0SMV;
import X.C0SOG;
import X.C429210GlY;
import X.C692300Qyv;
import X.C694510R5y;
import X.C705340Rer;
import X.C767190TwQ;
import X.InterfaceC383470Ety;
import X.InterfaceC428940Gl7;
import X.InterfaceC677140QaT;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC760890TmG;
import X.InterfaceC767380Twj;
import android.graphics.Rect;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public interface InfiniWindowsPreviewApi extends InterfaceC383470Ety {
    InterfaceC756950Tfu Ae();

    C694510R5y C5();

    void Ci0();

    C694510R5y EN();

    LiveData<C429210GlY> Ec();

    MutableLiveData Ee0();

    MutableLiveData FR(InterfaceC741680SwN interfaceC741680SwN);

    InfiniWindowsDealerView FW0();

    C694510R5y Fj();

    C694510R5y Fs0();

    C694510R5y G71();

    MutableLiveData GF();

    void GI0(InterfaceC677140QaT interfaceC677140QaT);

    void H50(InterfaceC741680SwN interfaceC741680SwN, boolean z, String str, RenderChangeFrom renderChangeFrom);

    C692300Qyv HS();

    void HT0(InterfaceC741680SwN interfaceC741680SwN, INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener);

    int J0(long j, long j2);

    MutableLiveData JD0();

    MutableLiveData K51();

    void K81(PackFrom packFrom, boolean z, boolean z2, Function1<? super InterfaceC760890TmG, ? extends InterfaceC741680SwN> function1);

    void Kg1();

    List<InfiniWindow> Ky();

    MutableLiveData L40();

    void LLIL();

    LoopMode Mc0(LoopMode loopMode, String str);

    MutableLiveData Nm();

    long Op0();

    C692300Qyv PP0();

    C705340Rer<PackFrom> Ph();

    C694510R5y Q10();

    LiveData<Pair<AbstractC2401761ItP, Boolean>> R9();

    void RC(PackFrom packFrom, Function1<? super InterfaceC428940Gl7, Unit> function1);

    void Sg(Function0<Unit> function0);

    C694510R5y Si1();

    C694510R5y Vs0();

    MutableLiveData WL();

    void X4(InterfaceC741680SwN interfaceC741680SwN, INLEPurePlayer.INLEPurePlayerInfoListener iNLEPurePlayerInfoListener);

    C705340Rer<Pair<InterfaceC741680SwN, C0SOG>> Y2();

    C694510R5y YR0();

    LoopMode YT();

    LiveData<Long> Yh();

    C694510R5y Yh0();

    void ZL0();

    C694510R5y az0();

    boolean cV(boolean z, PackFrom packFrom);

    void dC(long j, String str, NLESeekFlag nLESeekFlag, C0SMV c0smv, INLEListenerSeek iNLEListenerSeek, Function0<Unit> function0);

    C694510R5y dh0();

    C692300Qyv eI();

    int eN0();

    MutableLiveData f9();

    long fc1();

    C694510R5y g91();

    void h90(InterfaceC767380Twj interfaceC767380Twj);

    boolean isPlaying();

    void j70(InterfaceC741680SwN interfaceC741680SwN, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, PackFrom packFrom);

    void jr0(List<? extends C0SKJ> list);

    Rect k20();

    MutableLiveData kP();

    InterfaceC741680SwN ky0(boolean z);

    void mj(AbstractC2401761ItP abstractC2401761ItP);

    void n60(InterceptPlayReason interceptPlayReason);

    void nT(C0SKJ c0skj);

    boolean nU0(long j, String str, boolean z, boolean z2, boolean z3);

    MutableLiveData oP0();

    void oS(long j, boolean z, boolean z2, boolean z3, boolean z4);

    InterfaceC741680SwN r5();

    void rL(InterfaceC741680SwN interfaceC741680SwN, C767190TwQ c767190TwQ, boolean z, Function0<Unit> function0);

    void rV(String str, boolean z);

    void rW(AbstractC2401761ItP abstractC2401761ItP);

    C694510R5y rl();

    void s7();

    int tt0(long j, String str, NLESeekFlag nLESeekFlag, C0SMV c0smv, INLEListenerSeek iNLEListenerSeek, Function0<Unit> function0);

    void uN0(InterfaceC741680SwN interfaceC741680SwN, String str);

    MutableLiveData uX();

    C694510R5y vE0();

    int vH0();

    void wX(InterceptPlayReason interceptPlayReason);

    InterfaceC741680SwN wp0(String str);

    MutableLiveData xM0();

    void xd(String str, boolean z, boolean z2);

    C694510R5y y90();

    void yL();

    void yT(InterfaceC767380Twj interfaceC767380Twj);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes50.dex */
    public static final class PackFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PackFrom[] $VALUES;
        public static final PackFrom ADVANCE_EDITOR;
        public static final PackFrom AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP;
        public static final PackFrom AIGC_SYNC_UPDATE;
        public static final PackFrom AIGC_TEMPLATE_UPDATE_CLIP;
        public static final PackFrom AIGC_UNIFY_ASYNC_UPDATE;
        public static final PackFrom AI_ENHANCE;
        public static final PackFrom AI_ERASE;
        public static final PackFrom AI_IMAGE_EXPAND;
        public static final PackFrom BACK_FROM_PUBLISH;
        public static final PackFrom CLIP_REPLACE;
        public static final PackFrom COVER_CHANGE;
        public static final PackFrom DEBUG;
        public static final PackFrom DEBUG_TEXT_COMPILE;
        public static final PackFrom EFFECT_SLIDES_AUTO;
        public static final PackFrom GENERIC_TEMPLATE_CLIP_BACK_PACK;
        public static final PackFrom GENERIC_TEMPLATE_MATERIAL_REPLACE;
        public static final PackFrom GENERIC_TEMPLATE_MATERIAL_SWAP;
        public static final PackFrom GENERIC_TEMPLATE_PACK_ADD;
        public static final PackFrom INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK;
        public static final PackFrom INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE;
        public static final PackFrom INFINI_TEMPLATE_CHANGE_PACK;
        public static final PackFrom INIT;
        public static final PackFrom MEMORIES_PLAYER;
        public static final PackFrom MUSIC_BEATS_AUTO;
        public static final PackFrom MUSIC_BEATS_SWITCH;
        public static final PackFrom NATIVE_TEXT_TEMPLATE_CHANGE;
        public static final PackFrom PAGE_SELECTED;
        public static final PackFrom PAGE_SELECTED_MANUAL;
        public static final PackFrom PIXEL_MULTI_TEMPLATE_PACK_ADD;
        public static final PackFrom PLAYER_END;
        public static final PackFrom PLAYER_START;
        public static final PackFrom PLAY_MUSIC;
        public static final PackFrom PROGRESS_BAR_CLICK;
        public static final PackFrom SAVE_LOCAL;
        public static final PackFrom TAKE_PHOTO_HD;
        public static final PackFrom TEXT_TO_IMAGE;
        public static final PackFrom THUMB_ALBUM_START;
        public static final PackFrom THUMB_CLICK;
        public static final PackFrom THUMB_SWAP_DELETE;
        public static final PackFrom THUMB_SWAP_END;
        public static final PackFrom THUMB_SWAP_START;
        public static final PackFrom TRIM_CLICK;
        public static final PackFrom UNIFY_EDITOR_ADD;
        public static final PackFrom UNIFY_EDITOR_CANCEL;
        public static final PackFrom UNIFY_EDITOR_DELETE;
        public static final PackFrom UNIFY_EDITOR_MODIFY_CLIP;
        public static final PackFrom UNIFY_EDITOR_MODIFY_CLIP_MOVE;
        public static final PackFrom UNIFY_EDITOR_SWAP;
        public static final PackFrom UNIFY_EDITOR_SWITCH;
        public static final PackFrom UPDATE_MUSIC;
        public static final PackFrom UPDATE_PACKS;
        public static final PackFrom WINDOW_SETTLE;
        public final boolean isManual;

        public static EnumEntries<PackFrom> getEntries() {
            return $ENTRIES;
        }

        public final boolean isManual() {
            return this.isManual;
        }

        public static PackFrom[] values() {
            return (PackFrom[]) $VALUES.clone();
        }

        static {
            PackFrom packFrom = new PackFrom("DEBUG", 0, true);
            DEBUG = packFrom;
            PackFrom packFrom2 = new PackFrom("DEBUG_TEXT_COMPILE", 1, false);
            DEBUG_TEXT_COMPILE = packFrom2;
            PackFrom packFrom3 = new PackFrom("INIT", 2, false);
            INIT = packFrom3;
            PackFrom packFrom4 = new PackFrom("WINDOW_SETTLE", 3, false);
            WINDOW_SETTLE = packFrom4;
            PackFrom packFrom5 = new PackFrom("PAGE_SELECTED", 4, false);
            PAGE_SELECTED = packFrom5;
            PackFrom packFrom6 = new PackFrom("PAGE_SELECTED_MANUAL", 5, true);
            PAGE_SELECTED_MANUAL = packFrom6;
            PackFrom packFrom7 = new PackFrom("PLAYER_START", 6, false);
            PLAYER_START = packFrom7;
            PackFrom packFrom8 = new PackFrom("PLAYER_END", 7, false);
            PLAYER_END = packFrom8;
            PackFrom packFrom9 = new PackFrom("PLAY_MUSIC", 8, true);
            PLAY_MUSIC = packFrom9;
            PackFrom packFrom10 = new PackFrom("UPDATE_MUSIC", 9, true);
            UPDATE_MUSIC = packFrom10;
            PackFrom packFrom11 = new PackFrom("MUSIC_BEATS_AUTO", 10, false);
            MUSIC_BEATS_AUTO = packFrom11;
            PackFrom packFrom12 = new PackFrom("MUSIC_BEATS_SWITCH", 11, true);
            MUSIC_BEATS_SWITCH = packFrom12;
            PackFrom packFrom13 = new PackFrom("THUMB_CLICK", 12, true);
            THUMB_CLICK = packFrom13;
            PackFrom packFrom14 = new PackFrom("THUMB_SWAP_START", 13, true);
            THUMB_SWAP_START = packFrom14;
            PackFrom packFrom15 = new PackFrom("THUMB_SWAP_END", 14, true);
            THUMB_SWAP_END = packFrom15;
            PackFrom packFrom16 = new PackFrom("THUMB_SWAP_DELETE", 15, true);
            THUMB_SWAP_DELETE = packFrom16;
            PackFrom packFrom17 = new PackFrom("THUMB_ALBUM_START", 16, true);
            THUMB_ALBUM_START = packFrom17;
            PackFrom packFrom18 = new PackFrom("PROGRESS_BAR_CLICK", 17, true);
            PROGRESS_BAR_CLICK = packFrom18;
            PackFrom packFrom19 = new PackFrom("SAVE_LOCAL", 18, true);
            SAVE_LOCAL = packFrom19;
            PackFrom packFrom20 = new PackFrom("BACK_FROM_PUBLISH", 19, true);
            BACK_FROM_PUBLISH = packFrom20;
            PackFrom packFrom21 = new PackFrom("UPDATE_PACKS", 20, true);
            UPDATE_PACKS = packFrom21;
            PackFrom packFrom22 = new PackFrom("TRIM_CLICK", 21, true);
            TRIM_CLICK = packFrom22;
            PackFrom packFrom23 = new PackFrom("UNIFY_EDITOR_ADD", 22, true);
            UNIFY_EDITOR_ADD = packFrom23;
            PackFrom packFrom24 = new PackFrom("UNIFY_EDITOR_SWAP", 23, true);
            UNIFY_EDITOR_SWAP = packFrom24;
            PackFrom packFrom25 = new PackFrom("UNIFY_EDITOR_DELETE", 24, true);
            UNIFY_EDITOR_DELETE = packFrom25;
            PackFrom packFrom26 = new PackFrom("UNIFY_EDITOR_SWITCH", 25, true);
            UNIFY_EDITOR_SWITCH = packFrom26;
            PackFrom packFrom27 = new PackFrom("UNIFY_EDITOR_CANCEL", 26, true);
            UNIFY_EDITOR_CANCEL = packFrom27;
            PackFrom packFrom28 = new PackFrom("CLIP_REPLACE", 27, true);
            CLIP_REPLACE = packFrom28;
            PackFrom packFrom29 = new PackFrom("UNIFY_EDITOR_MODIFY_CLIP", 28, true);
            UNIFY_EDITOR_MODIFY_CLIP = packFrom29;
            PackFrom packFrom30 = new PackFrom("GENERIC_TEMPLATE_PACK_ADD", 29, true);
            GENERIC_TEMPLATE_PACK_ADD = packFrom30;
            PackFrom packFrom31 = new PackFrom("GENERIC_TEMPLATE_CLIP_BACK_PACK", 30, true);
            GENERIC_TEMPLATE_CLIP_BACK_PACK = packFrom31;
            PackFrom packFrom32 = new PackFrom("GENERIC_TEMPLATE_MATERIAL_REPLACE", 31, true);
            GENERIC_TEMPLATE_MATERIAL_REPLACE = packFrom32;
            PackFrom packFrom33 = new PackFrom("GENERIC_TEMPLATE_MATERIAL_SWAP", 32, true);
            GENERIC_TEMPLATE_MATERIAL_SWAP = packFrom33;
            PackFrom packFrom34 = new PackFrom("UNIFY_EDITOR_MODIFY_CLIP_MOVE", 33, true);
            UNIFY_EDITOR_MODIFY_CLIP_MOVE = packFrom34;
            PackFrom packFrom35 = new PackFrom("ADVANCE_EDITOR", 34, true);
            ADVANCE_EDITOR = packFrom35;
            PackFrom packFrom36 = new PackFrom("INFINI_TEMPLATE_CHANGE_PACK", 35, true);
            INFINI_TEMPLATE_CHANGE_PACK = packFrom36;
            PackFrom packFrom37 = new PackFrom("AI_IMAGE_EXPAND", 36, true);
            AI_IMAGE_EXPAND = packFrom37;
            PackFrom packFrom38 = new PackFrom("COVER_CHANGE", 37, true);
            COVER_CHANGE = packFrom38;
            PackFrom packFrom39 = new PackFrom("PIXEL_MULTI_TEMPLATE_PACK_ADD", 38, true);
            PIXEL_MULTI_TEMPLATE_PACK_ADD = packFrom39;
            PackFrom packFrom40 = new PackFrom("INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK", 39, true);
            INFINI_MULTI_PIXEL_TEMPLATE_NEW_PACK_CHANGE_PACK = packFrom40;
            PackFrom packFrom41 = new PackFrom("INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE", 40, true);
            INFINI_MULTI_PIXEL_TEMPLATE_REPLACE_IMAGE = packFrom41;
            PackFrom packFrom42 = new PackFrom("TEXT_TO_IMAGE", 41, true);
            TEXT_TO_IMAGE = packFrom42;
            PackFrom packFrom43 = new PackFrom("AIGC_SYNC_UPDATE", 42, true);
            AIGC_SYNC_UPDATE = packFrom43;
            PackFrom packFrom44 = new PackFrom("AI_ERASE", 43, true);
            AI_ERASE = packFrom44;
            PackFrom packFrom45 = new PackFrom("AI_ENHANCE", 44, true);
            AI_ENHANCE = packFrom45;
            PackFrom packFrom46 = new PackFrom("AIGC_UNIFY_ASYNC_UPDATE", 45, true);
            AIGC_UNIFY_ASYNC_UPDATE = packFrom46;
            PackFrom packFrom47 = new PackFrom("EFFECT_SLIDES_AUTO", 46, false);
            EFFECT_SLIDES_AUTO = packFrom47;
            PackFrom packFrom48 = new PackFrom("TAKE_PHOTO_HD", 47, true);
            TAKE_PHOTO_HD = packFrom48;
            PackFrom packFrom49 = new PackFrom("NATIVE_TEXT_TEMPLATE_CHANGE", 48, true);
            NATIVE_TEXT_TEMPLATE_CHANGE = packFrom49;
            PackFrom packFrom50 = new PackFrom("AIGC_TEMPLATE_UPDATE_CLIP", 49, true);
            AIGC_TEMPLATE_UPDATE_CLIP = packFrom50;
            PackFrom packFrom51 = new PackFrom("AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP", 50, true);
            AIGC_PORTRAIT_TEMPLATE_UPDATE_CLIP = packFrom51;
            PackFrom packFrom52 = new PackFrom("MEMORIES_PLAYER", 51, true);
            MEMORIES_PLAYER = packFrom52;
            PackFrom[] packFromArr = {packFrom, packFrom2, packFrom3, packFrom4, packFrom5, packFrom6, packFrom7, packFrom8, packFrom9, packFrom10, packFrom11, packFrom12, packFrom13, packFrom14, packFrom15, packFrom16, packFrom17, packFrom18, packFrom19, packFrom20, packFrom21, packFrom22, packFrom23, packFrom24, packFrom25, packFrom26, packFrom27, packFrom28, packFrom29, packFrom30, packFrom31, packFrom32, packFrom33, packFrom34, packFrom35, packFrom36, packFrom37, packFrom38, packFrom39, packFrom40, packFrom41, packFrom42, packFrom43, packFrom44, packFrom45, packFrom46, packFrom47, packFrom48, packFrom49, packFrom50, packFrom51, packFrom52};
            $VALUES = packFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(packFromArr);
        }

        public static PackFrom valueOf(String str) {
            return (PackFrom) Enum.valueOf(PackFrom.class, str);
        }

        public PackFrom(String str, int i, boolean z) {
            this.isManual = z;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes10.dex */
    public static final class InterceptPlayReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InterceptPlayReason[] $VALUES;
        public static final InterceptPlayReason SUBTITLE_EDIT;
        public static final InterceptPlayReason UNIFY_EDITOR;

        public static EnumEntries<InterceptPlayReason> getEntries() {
            return $ENTRIES;
        }

        public static InterceptPlayReason[] values() {
            return (InterceptPlayReason[]) $VALUES.clone();
        }

        static {
            InterceptPlayReason interceptPlayReason = new InterceptPlayReason("SUBTITLE_EDIT", 0);
            SUBTITLE_EDIT = interceptPlayReason;
            InterceptPlayReason interceptPlayReason2 = new InterceptPlayReason("UNIFY_EDITOR", 1);
            UNIFY_EDITOR = interceptPlayReason2;
            InterceptPlayReason[] interceptPlayReasonArr = {interceptPlayReason, interceptPlayReason2};
            $VALUES = interceptPlayReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(interceptPlayReasonArr);
        }

        public static InterceptPlayReason valueOf(String str) {
            return (InterceptPlayReason) Enum.valueOf(InterceptPlayReason.class, str);
        }

        public InterceptPlayReason(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LivePlayState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LivePlayState[] $VALUES;
        public static final LivePlayState Play;
        public static final LivePlayState Stop;
        public static final LivePlayState ToPlay;
        public static final LivePlayState ToPlayAnim;
        public static final LivePlayState ToStop;
        public static final LivePlayState ToStopAnim;

        public static EnumEntries<LivePlayState> getEntries() {
            return $ENTRIES;
        }

        public static LivePlayState[] values() {
            return (LivePlayState[]) $VALUES.clone();
        }

        static {
            LivePlayState livePlayState = new LivePlayState("ToPlay", 0);
            ToPlay = livePlayState;
            LivePlayState livePlayState2 = new LivePlayState("ToPlayAnim", 1);
            ToPlayAnim = livePlayState2;
            LivePlayState livePlayState3 = new LivePlayState("Play", 2);
            Play = livePlayState3;
            LivePlayState livePlayState4 = new LivePlayState("ToStop", 3);
            ToStop = livePlayState4;
            LivePlayState livePlayState5 = new LivePlayState("ToStopAnim", 4);
            ToStopAnim = livePlayState5;
            LivePlayState livePlayState6 = new LivePlayState("Stop", 5);
            Stop = livePlayState6;
            LivePlayState[] livePlayStateArr = {livePlayState, livePlayState2, livePlayState3, livePlayState4, livePlayState5, livePlayState6};
            $VALUES = livePlayStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(livePlayStateArr);
        }

        public static LivePlayState valueOf(String str) {
            return (LivePlayState) Enum.valueOf(LivePlayState.class, str);
        }

        public LivePlayState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoopMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoopMode[] $VALUES;
        public static final LoopMode BEATS;
        public static final LoopMode LOOP_NONE_AND_PLAY_ONCE;
        public static final LoopMode NONE;
        public static final LoopMode SINGLE;
        public static final LoopMode VIEWPAGER;

        public static EnumEntries<LoopMode> getEntries() {
            return $ENTRIES;
        }

        public static LoopMode[] values() {
            return (LoopMode[]) $VALUES.clone();
        }

        static {
            LoopMode loopMode = new LoopMode("NONE", 0);
            NONE = loopMode;
            LoopMode loopMode2 = new LoopMode("SINGLE", 1);
            SINGLE = loopMode2;
            LoopMode loopMode3 = new LoopMode("VIEWPAGER", 2);
            VIEWPAGER = loopMode3;
            LoopMode loopMode4 = new LoopMode("BEATS", 3);
            BEATS = loopMode4;
            LoopMode loopMode5 = new LoopMode("LOOP_NONE_AND_PLAY_ONCE", 4);
            LOOP_NONE_AND_PLAY_ONCE = loopMode5;
            LoopMode[] loopModeArr = {loopMode, loopMode2, loopMode3, loopMode4, loopMode5};
            $VALUES = loopModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loopModeArr);
        }

        public static LoopMode valueOf(String str) {
            return (LoopMode) Enum.valueOf(LoopMode.class, str);
        }

        public LoopMode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes9.dex */
    public static final class SwitchBuz {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwitchBuz[] $VALUES;
        public static final SwitchBuz IMAGE_TEMPLE;
        public static final SwitchBuz NORMAL;

        public static EnumEntries<SwitchBuz> getEntries() {
            return $ENTRIES;
        }

        public static SwitchBuz[] values() {
            return (SwitchBuz[]) $VALUES.clone();
        }

        static {
            SwitchBuz switchBuz = new SwitchBuz("IMAGE_TEMPLE", 0);
            IMAGE_TEMPLE = switchBuz;
            SwitchBuz switchBuz2 = new SwitchBuz("NORMAL", 1);
            NORMAL = switchBuz2;
            SwitchBuz[] switchBuzArr = {switchBuz, switchBuz2};
            $VALUES = switchBuzArr;
            $ENTRIES = EnumEntriesKt.enumEntries(switchBuzArr);
        }

        public static SwitchBuz valueOf(String str) {
            return (SwitchBuz) Enum.valueOf(SwitchBuz.class, str);
        }

        public SwitchBuz(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwitchToModel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwitchToModel[] $VALUES;
        public static final SwitchToModel ASYNC;
        public static final SwitchToModel SYNC;

        public static EnumEntries<SwitchToModel> getEntries() {
            return $ENTRIES;
        }

        public static SwitchToModel[] values() {
            return (SwitchToModel[]) $VALUES.clone();
        }

        static {
            SwitchToModel switchToModel = new SwitchToModel("SYNC", 0);
            SYNC = switchToModel;
            SwitchToModel switchToModel2 = new SwitchToModel("ASYNC", 1);
            ASYNC = switchToModel2;
            SwitchToModel[] switchToModelArr = {switchToModel, switchToModel2};
            $VALUES = switchToModelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(switchToModelArr);
        }

        public static SwitchToModel valueOf(String str) {
            return (SwitchToModel) Enum.valueOf(SwitchToModel.class, str);
        }

        public SwitchToModel(String str, int i) {
        }
    }
}
