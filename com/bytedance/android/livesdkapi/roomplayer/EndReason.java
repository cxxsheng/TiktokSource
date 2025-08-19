package com.bytedance.android.livesdkapi.roomplayer;

import X.C04RN;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class EndReason extends com.bytedance.android.livesdk.room.data.EndReason {
    public static final C04RN Companion = new Object() { // from class: X.04RN
    };

    public static final class AUDIENCE_BAN extends EndReason {
        public static final AUDIENCE_BAN INSTANCE = new AUDIENCE_BAN();
    }

    public static final class BACKGROUND_TIMEOUT extends EndReason {
        public static final BACKGROUND_TIMEOUT INSTANCE = new BACKGROUND_TIMEOUT();
    }

    public static final class DETAIL_SCROLL extends EndReason {
        public static final DETAIL_SCROLL INSTANCE = new DETAIL_SCROLL();
    }

    public static final class EMPTY_URL extends EndReason {
        public static final EMPTY_URL INSTANCE = new EMPTY_URL();
    }

    public static final class ENTER_FAILED extends EndReason {
        public static final ENTER_FAILED INSTANCE = new ENTER_FAILED();
    }

    public static final class FINAL_CLEANUP extends EndReason {
        public static final FINAL_CLEANUP INSTANCE = new FINAL_CLEANUP();
    }

    public static final class FORCE_LOGIN_CANCEL extends EndReason {
        public static final FORCE_LOGIN_CANCEL INSTANCE = new FORCE_LOGIN_CANCEL();
    }

    public static final class JUMP_TO_OTHER extends EndReason {
        public static final JUMP_TO_OTHER INSTANCE = new JUMP_TO_OTHER();
    }

    public static final class JUMP_TO_OTHER_MIX_ROOM extends EndReason {
        public static final JUMP_TO_OTHER_MIX_ROOM INSTANCE = new JUMP_TO_OTHER_MIX_ROOM();
    }

    public static final class KICK_OUT_AFTER_LOGIN extends EndReason {
        public static final KICK_OUT_AFTER_LOGIN INSTANCE = new KICK_OUT_AFTER_LOGIN();
    }

    public static final class MEDIA_END extends EndReason {
        public static final MEDIA_END INSTANCE = new MEDIA_END();
    }

    public static final class PAD_SPLIT_REPEAT extends EndReason {
        public static final PAD_SPLIT_REPEAT INSTANCE = new PAD_SPLIT_REPEAT();
    }

    public static final class PING_KICK_OUT extends EndReason {
        public static final PING_KICK_OUT INSTANCE = new PING_KICK_OUT();
    }

    public static final class PING_LOST_FOCUS extends EndReason {
        public static final PING_LOST_FOCUS INSTANCE = new PING_LOST_FOCUS();
    }

    public static final class PLAYER_ERROR extends EndReason {
        public static final PLAYER_ERROR INSTANCE = new PLAYER_ERROR();
    }

    public static final class SECRET_KICK_OUT extends EndReason {
        public static final SECRET_KICK_OUT INSTANCE = new SECRET_KICK_OUT();
    }

    public static final class SLIDE_OUT extends EndReason {
        public static final SLIDE_OUT INSTANCE = new SLIDE_OUT();
    }

    public static final class STOP_WITHOUT_RELEASE_PLAYER extends EndReason {
        public static final STOP_WITHOUT_RELEASE_PLAYER INSTANCE = new STOP_WITHOUT_RELEASE_PLAYER();
    }

    public static final class USER_CLOSE extends EndReason {
        public static final USER_CLOSE INSTANCE = new USER_CLOSE();
    }

    public static final class USER_KICK_OUT extends EndReason {
        public static final USER_KICK_OUT INSTANCE = new USER_KICK_OUT();
    }

    public static final class WATCHER_KIT_OUT extends EndReason {
        public static final WATCHER_KIT_OUT INSTANCE = new WATCHER_KIT_OUT();
    }

    public static final class FETCH_FAILED extends EndReason {
        public final int errorCode;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.errorCode)};
        }

        public final FETCH_FAILED copy(int i) {
            return new FETCH_FAILED(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FETCH_FAILED) {
                return CheckNpe.checkEqual(((FETCH_FAILED) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EndReason$FETCH_FAILED:%s", getObjects());
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public FETCH_FAILED(int i) {
            this.errorCode = i;
        }
    }

    public static final class LIVE_END extends EndReason {
        public final boolean showEndPage;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.showEndPage)};
        }

        public final LIVE_END copy(boolean z) {
            return new LIVE_END(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LIVE_END) {
                return CheckNpe.checkEqual(((LIVE_END) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EndReason$LIVE_END:%s", getObjects());
        }

        public final boolean getShowEndPage() {
            return this.showEndPage;
        }

        public LIVE_END() {
            this(true);
        }

        public LIVE_END(boolean z) {
            this.showEndPage = z;
        }
    }

    public static final class LIVE_END_NO_INTERCEPT extends EndReason {
        public final boolean showEndPage;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.showEndPage)};
        }

        public final LIVE_END_NO_INTERCEPT copy(boolean z) {
            return new LIVE_END_NO_INTERCEPT(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LIVE_END_NO_INTERCEPT) {
                return CheckNpe.checkEqual(((LIVE_END_NO_INTERCEPT) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EndReason$LIVE_END_NO_INTERCEPT:%s", getObjects());
        }

        public final boolean getShowEndPage() {
            return this.showEndPage;
        }

        public LIVE_END_NO_INTERCEPT() {
            this(true);
        }

        public LIVE_END_NO_INTERCEPT(boolean z) {
            this.showEndPage = z;
        }
    }

    @JvmStatic
    public static final EndReason convertFromV2(com.bytedance.android.livesdk.room.data.EndReason endReason) {
        Companion.getClass();
        if (endReason instanceof EndReason) {
            return (EndReason) endReason;
        }
        if (Intrinsics.areEqual(endReason, EndReason.ENTER_FAILED.INSTANCE)) {
            return ENTER_FAILED.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.EMPTY_URL.INSTANCE)) {
            return EMPTY_URL.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.PING_KICK_OUT.INSTANCE)) {
            return PING_KICK_OUT.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.PING_LOST_FOCUS.INSTANCE)) {
            return PING_LOST_FOCUS.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.AUDIENCE_BAN.INSTANCE)) {
            return AUDIENCE_BAN.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.MEDIA_END.INSTANCE)) {
            return MEDIA_END.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE)) {
            return USER_CLOSE.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.USER_KICK_OUT.INSTANCE)) {
            return USER_KICK_OUT.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.WATCHER_KIT_OUT.INSTANCE)) {
            return WATCHER_KIT_OUT.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE)) {
            return JUMP_TO_OTHER.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.PLAYER_ERROR.INSTANCE)) {
            return PLAYER_ERROR.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
            return JUMP_TO_OTHER_MIX_ROOM.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
            return STOP_WITHOUT_RELEASE_PLAYER.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.BACKGROUND_TIMEOUT.INSTANCE)) {
            return BACKGROUND_TIMEOUT.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) {
            return FINAL_CLEANUP.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.SECRET_KICK_OUT.INSTANCE)) {
            return SECRET_KICK_OUT.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.PAD_SPLIT_REPEAT.INSTANCE)) {
            return PAD_SPLIT_REPEAT.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.FORCE_LOGIN_CANCEL.INSTANCE)) {
            return FORCE_LOGIN_CANCEL.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.KICK_OUT_AFTER_LOGIN.INSTANCE)) {
            return KICK_OUT_AFTER_LOGIN.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.SLIDE_OUT.INSTANCE)) {
            return SLIDE_OUT.INSTANCE;
        }
        if (Intrinsics.areEqual(endReason, EndReason.DETAIL_SCROLL.INSTANCE)) {
            return DETAIL_SCROLL.INSTANCE;
        }
        if (endReason instanceof EndReason.FETCH_FAILED) {
            return new FETCH_FAILED(((EndReason.FETCH_FAILED) endReason).getErrorCode());
        }
        if (endReason instanceof EndReason.LIVE_END) {
            return new LIVE_END(((EndReason.LIVE_END) endReason).getShowEndPage());
        }
        if (endReason instanceof EndReason.LIVE_END_NO_INTERCEPT) {
            return new LIVE_END_NO_INTERCEPT(((EndReason.LIVE_END_NO_INTERCEPT) endReason).getShowEndPage());
        }
        return FINAL_CLEANUP.INSTANCE;
    }
}
