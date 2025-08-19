package com.bytedance.android.livesdk.room.data;

import X.C04RO;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class EndReason implements C04RO {

    public static final class AUDIENCE_BAN extends EndReason {
        public static final AUDIENCE_BAN INSTANCE = new AUDIENCE_BAN();
    }

    public static final class BACKGROUND_TIMEOUT extends EndReason {
        public static final BACKGROUND_TIMEOUT INSTANCE = new BACKGROUND_TIMEOUT();
    }

    public static final class DETAIL_SCROLL extends EndReason {
        public static final DETAIL_SCROLL INSTANCE = new DETAIL_SCROLL();
    }

    public static final class DISLILE extends EndReason {
        public static final DISLILE INSTANCE = new DISLILE();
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

    public static final class HOST_INTERCEPTED extends EndReason {
        public static final HOST_INTERCEPTED INSTANCE = new HOST_INTERCEPTED();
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

    public static final class NEW_ROOM_CREATE extends EndReason {
        public static final NEW_ROOM_CREATE INSTANCE = new NEW_ROOM_CREATE();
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

    public static final class ROOM_CRASH extends EndReason {
        public static final ROOM_CRASH INSTANCE = new ROOM_CRASH();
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

    public static final class BACK_TO_PREVIEW extends EndReason {
        public final boolean jumpToLiveTab;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.jumpToLiveTab)};
        }

        public final BACK_TO_PREVIEW copy(boolean z) {
            return new BACK_TO_PREVIEW(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BACK_TO_PREVIEW) {
                return CheckNpe.checkEqual(((BACK_TO_PREVIEW) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EndReason$BACK_TO_PREVIEW:%s", getObjects());
        }

        public final boolean getJumpToLiveTab() {
            return this.jumpToLiveTab;
        }

        public BACK_TO_PREVIEW() {
            this(false);
        }

        public BACK_TO_PREVIEW(boolean z) {
            this.jumpToLiveTab = z;
        }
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

    public static final class LIVE_DISTRIBUTION_EXIT extends EndReason {
        public final String type;

        private Object[] getObjects() {
            return new Object[]{this.type};
        }

        public final LIVE_DISTRIBUTION_EXIT copy(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new LIVE_DISTRIBUTION_EXIT(type);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LIVE_DISTRIBUTION_EXIT) {
                return CheckNpe.checkEqual(((LIVE_DISTRIBUTION_EXIT) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EndReason$LIVE_DISTRIBUTION_EXIT:%s", getObjects());
        }

        public final String getType() {
            return this.type;
        }

        public LIVE_DISTRIBUTION_EXIT(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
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

    public static final class PREVIEW_LIVE_MIX_SCROLL extends EndReason {
        public final String type;

        private Object[] getObjects() {
            return new Object[]{this.type};
        }

        public final PREVIEW_LIVE_MIX_SCROLL copy(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new PREVIEW_LIVE_MIX_SCROLL(type);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PREVIEW_LIVE_MIX_SCROLL) {
                return CheckNpe.checkEqual(((PREVIEW_LIVE_MIX_SCROLL) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EndReason$PREVIEW_LIVE_MIX_SCROLL:%s", getObjects());
        }

        public final String getType() {
            return this.type;
        }

        public PREVIEW_LIVE_MIX_SCROLL(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }
    }
}
