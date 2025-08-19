package com.ss.android.ugc.aweme.openplatform.share;

import X.C0LGG;
import X.C0LHN;
import X.RunnableC544520LHb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareCallbackMob {
    public static final /* synthetic */ int LJI = 0;
    public final BaseShareContext LIZ;
    public final C0LHN LIZIZ;
    public final C0LGG LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final boolean LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShareResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareResult[] $VALUES;
        public static final ShareResult OTHER;
        public static final ShareResult PUBLISHING_FAILED;
        public static final ShareResult PUBLISH_SUCCESS;
        public static final ShareResult SAVED_DRAFT;
        public static final ShareResult USER_CANCEL;

        public static EnumEntries<ShareResult> getEntries() {
            return $ENTRIES;
        }

        public static ShareResult[] values() {
            return (ShareResult[]) $VALUES.clone();
        }

        static {
            ShareResult shareResult = new ShareResult("PUBLISH_SUCCESS", 0);
            PUBLISH_SUCCESS = shareResult;
            ShareResult shareResult2 = new ShareResult("USER_CANCEL", 1);
            USER_CANCEL = shareResult2;
            ShareResult shareResult3 = new ShareResult("SAVED_DRAFT", 2);
            SAVED_DRAFT = shareResult3;
            ShareResult shareResult4 = new ShareResult("PUBLISHING_FAILED", 3);
            PUBLISHING_FAILED = shareResult4;
            ShareResult shareResult5 = new ShareResult("OTHER", 4);
            OTHER = shareResult5;
            ShareResult[] shareResultArr = {shareResult, shareResult2, shareResult3, shareResult4, shareResult5};
            $VALUES = shareResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareResultArr);
        }

        public static ShareResult valueOf(String str) {
            return (ShareResult) Enum.valueOf(ShareResult.class, str);
        }

        public ShareResult(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TerminalPage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TerminalPage[] $VALUES;
        public static final TerminalPage IM;
        public static final TerminalPage IMAGE_DAILY_EDIT;
        public static final TerminalPage IMAGE_EDIT;
        public static final TerminalPage MUSIC_EDIT;
        public static final TerminalPage PUBLISH;
        public static final TerminalPage RECORD;
        public static final TerminalPage VIDEO_DAILY_EDIT;
        public static final TerminalPage VIDEO_EDIT;

        public static EnumEntries<TerminalPage> getEntries() {
            return $ENTRIES;
        }

        public static TerminalPage[] values() {
            return (TerminalPage[]) $VALUES.clone();
        }

        static {
            TerminalPage terminalPage = new TerminalPage("RECORD", 0);
            RECORD = terminalPage;
            TerminalPage terminalPage2 = new TerminalPage("IMAGE_EDIT", 1);
            IMAGE_EDIT = terminalPage2;
            TerminalPage terminalPage3 = new TerminalPage("VIDEO_EDIT", 2);
            VIDEO_EDIT = terminalPage3;
            TerminalPage terminalPage4 = new TerminalPage("PUBLISH", 3);
            PUBLISH = terminalPage4;
            TerminalPage terminalPage5 = new TerminalPage("IM", 4);
            IM = terminalPage5;
            TerminalPage terminalPage6 = new TerminalPage("MUSIC_EDIT", 5);
            MUSIC_EDIT = terminalPage6;
            TerminalPage terminalPage7 = new TerminalPage("IMAGE_DAILY_EDIT", 6);
            IMAGE_DAILY_EDIT = terminalPage7;
            TerminalPage terminalPage8 = new TerminalPage("VIDEO_DAILY_EDIT", 7);
            VIDEO_DAILY_EDIT = terminalPage8;
            TerminalPage[] terminalPageArr = {terminalPage, terminalPage2, terminalPage3, terminalPage4, terminalPage5, terminalPage6, terminalPage7, terminalPage8};
            $VALUES = terminalPageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(terminalPageArr);
        }

        public static TerminalPage valueOf(String str) {
            return (TerminalPage) Enum.valueOf(TerminalPage.class, str);
        }

        public TerminalPage(String str, int i) {
        }
    }

    public final void LIZJ() {
        ThreadPlus.submitRunnable(new RunnableC544520LHb(this, new ALambdaS896S0100000_12(this, 614)));
    }

    public final void LIZLLL(TerminalPage terminalPage) {
        ThreadPlus.submitRunnable(new RunnableC544520LHb(this, new ALambdaS485S0200000_12(terminalPage, this, 197)));
    }

    public ShareCallbackMob(BaseShareContext shareContext, C0LGG c0lgg) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        this.LIZ = shareContext;
        this.LIZJ = c0lgg;
    }

    public ShareCallbackMob(C0LHN request, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZIZ = request;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = z;
    }

    public final void LIZ(final ShareResult shareResult, final int i, final Integer num, final String str, final boolean z, final int i2) {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        ThreadPlus.submitRunnable(new RunnableC544520LHb(this, new Function1<EventJsonBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob$end$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventJsonBuilder eventJsonBuilder) {
                String strValueOf;
                String str2;
                EventJsonBuilder mob = eventJsonBuilder;
                Intrinsics.checkNotNullParameter(mob, "$this$mob");
                mob.addValuePair("callback_type", "end");
                mob.addValuePair("share_result", String.valueOf(shareResult.ordinal()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorCode=");
                sb.append(i);
                sb.append(", subErrorCode=");
                sb.append(num);
                sb.append(", msg=");
                sb.append(str);
                mob.addValuePair("callback_msg", StringBuilderCache.release(sb));
                Integer num2 = num;
                if (num2 != null) {
                    strValueOf = String.valueOf(num2);
                } else {
                    strValueOf = String.valueOf(i);
                }
                mob.addValuePair("error_code", strValueOf);
                mob.addValuePair("error_msg", String.valueOf(str));
                if (this.LIZ != null) {
                    if (z) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    mob.addValuePair("is_from_draft", str2);
                }
                mob.addValuePair("stage_type", String.valueOf(i2));
                return Unit.INSTANCE;
            }
        }));
    }
}
