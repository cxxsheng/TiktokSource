package com.ss.android.ugc.aweme.feed.danmaku;

import X.C0XAI;
import X.InterfaceC830620WbR;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.danmaku.viewmodel.DanOutInteractiveVM;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes14.dex */
public interface IDanmakuController {
    String LIZ();

    C0XAI LIZIZ();

    void LIZJ(Command command, InterfaceC830620WbR interfaceC830620WbR);

    DanOutInteractiveVM LIZLLL();

    FragmentActivity getActivity();

    View getAnchor();

    View getContainer();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Command {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Command[] $VALUES;
        public static final Command CANCEL_DIGG;
        public static final Command DELETE;
        public static final Command DIGG;
        public static final Command DISLIKE;
        public static final Command PAUSE;
        public static final Command REPLY;
        public static final Command REPORT;
        public static final Command REPORT_DIALOG_CLOSE;
        public static final Command REPORT_DIALOG_SHOW;
        public static final Command RESUME;

        public static EnumEntries<Command> getEntries() {
            return $ENTRIES;
        }

        public static Command[] values() {
            return (Command[]) $VALUES.clone();
        }

        static {
            Command command = new Command("DELETE", 0);
            DELETE = command;
            Command command2 = new Command("PAUSE", 1);
            PAUSE = command2;
            Command command3 = new Command("RESUME", 2);
            RESUME = command3;
            Command command4 = new Command("DIGG", 3);
            DIGG = command4;
            Command command5 = new Command("CANCEL_DIGG", 4);
            CANCEL_DIGG = command5;
            Command command6 = new Command("REPLY", 5);
            REPLY = command6;
            Command command7 = new Command("DISLIKE", 6);
            DISLIKE = command7;
            Command command8 = new Command("REPORT_DIALOG_SHOW", 7);
            REPORT_DIALOG_SHOW = command8;
            Command command9 = new Command("REPORT_DIALOG_CLOSE", 8);
            REPORT_DIALOG_CLOSE = command9;
            Command command10 = new Command("REPORT", 9);
            REPORT = command10;
            Command[] commandArr = {command, command2, command3, command4, command5, command6, command7, command8, command9, command10};
            $VALUES = commandArr;
            $ENTRIES = EnumEntriesKt.enumEntries(commandArr);
        }

        public static Command valueOf(String str) {
            return (Command) Enum.valueOf(Command.class, str);
        }

        public Command(String str, int i) {
        }
    }
}
