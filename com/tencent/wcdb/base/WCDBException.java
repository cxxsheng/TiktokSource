package com.tencent.wcdb.base;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes37.dex */
public class WCDBException extends RuntimeException {
    public final Code code;
    public final Map<String, Object> info;
    public final Level level;

    private native void enumerateInfo(long j);

    public static native int getCode(long j);

    public static native int getLevel(long j);

    public static native String getMessage(long j);

    public enum Code {
        OK(0),
        Error(1),
        Internal(2),
        Permission(3),
        Abort(4),
        Busy(5),
        Locked(6),
        NoMemory(7),
        Readonly(8),
        Interrupt(9),
        IOError(10),
        Corrupt(11),
        NotFound(12),
        Full(13),
        CantOpen(14),
        Protocol(15),
        Empty(16),
        Schema(17),
        Exceed(18),
        Constraint(19),
        Mismatch(20),
        Misuse(21),
        NoLargeFileSupport(22),
        Authorization(23),
        Format(24),
        Range(25),
        NotADatabase(26),
        Notice(27),
        Warning(28),
        Row(100),
        Done(101),
        Unknown(-1);

        public final int value;

        public int value() {
            return this.value;
        }

        public static Code valueOf(int i) {
            if (i != 100) {
                if (i != 101) {
                    switch (i) {
                        case 0:
                            return OK;
                        case 1:
                            return Error;
                        case 2:
                            return Internal;
                        case 3:
                            return Permission;
                        case 4:
                            return Abort;
                        case 5:
                            return Busy;
                        case 6:
                            return Locked;
                        case 7:
                            return NoMemory;
                        case 8:
                            return Readonly;
                        case 9:
                            return Interrupt;
                        case 10:
                            return IOError;
                        case 11:
                            return Corrupt;
                        case 12:
                            return NotFound;
                        case 13:
                            return Full;
                        case 14:
                            return CantOpen;
                        case 15:
                            return Protocol;
                        case 16:
                            return Empty;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            return Schema;
                        case 18:
                            return Exceed;
                        case 19:
                            return Constraint;
                        case 20:
                            return Mismatch;
                        case 21:
                            return Misuse;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            return NoLargeFileSupport;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            return Authorization;
                        case 24:
                            return Format;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            return Range;
                        case 26:
                            return NotADatabase;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            return Notice;
                        case 28:
                            return Warning;
                        default:
                            return Unknown;
                    }
                }
                return Done;
            }
            return Row;
        }

        Code(int i) {
            this.value = i;
        }
    }

    public enum ExtendCode {
        ErrorMissingCollseq(257),
        ErrorRetry(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID),
        ErrorSnapshot(769),
        IOErrorRead(266),
        IOErrorShortRead(522),
        IOErrorWrite(778),
        IOErrorFsync(1034),
        IOErrorDirFsync(1290),
        IOErrorTruncate(1546),
        IOErrorFstat(1802),
        IOErrorUnlock(2058),
        IOErrorRdlock(2314),
        IOErrorDelete(2570),
        IOErrorBlocked(2826),
        IOErrorNoMemory(3082),
        IOErrorAccess(3338),
        IOErrorCheckReservedLock(3594),
        IOErrorLock(3850),
        IOErrorClose(MessageConstant.MessageType.MESSAGE_SMS_DATA),
        IOErrorDirClose(4362),
        IOErrorShmOpen(4618),
        IOErrorShmSize(4874),
        IOErrorShmLock(5130),
        IOErrorShmMap(5386),
        IOErrorSeek(5642),
        IOErrorDeleteNoEntry(5898),
        IOErrorMmap(6154),
        IOErrorGetTempPath(6410),
        IOErrorConvPath(6666),
        IOErrorVnode(6922),
        IOErrorAuthorization(7178),
        IOErrorBeginAtomic(7434),
        IOErrorCommitAtomic(7690),
        IOErrorRollbackAtomic(7946),
        LockedSharedCache(262),
        LockedVirtualTable(518),
        BusyRecovery(261),
        BusySnapshot(517),
        CantOpenNoTempDir(270),
        CantOpenIsDir(526),
        CantOpenFullPath(782),
        CantOpenConvPath(1038),
        CantOpenDirtyWal(1294),
        CorruptVirtualTable(267),
        CorruptSequence(523),
        ReadonlyRecovery(264),
        ReadonlyCantLock(520),
        ReadonlyRollback(776),
        ReadonlyDatabaseMoved(1032),
        ReadonlyCantInit(1288),
        ReadonlyDirectory(1544),
        AbortRollback(516),
        ConstraintCheck(275),
        ConstraintCommitHook(531),
        ConstraintForeignKey(787),
        ConstraintFunction(1043),
        ConstraintNotNull(1299),
        ConstraintPrimaryKey(1555),
        ConstraintTrigger(1811),
        ConstraintUnique(2067),
        ConstraintVirtualTable(2323),
        ConstraintRowID(2579),
        NoticeRecoverWal(283),
        NoticeRecoverRollback(539),
        WarningAutoIndex(284),
        AuthorizationUser(279),
        OKLoadPermanently(256),
        Unknown(-1);

        public final int value;

        public int value() {
            return this.value;
        }

        public static ExtendCode valueOf(int i) {
            switch (i) {
                case 256:
                    return OKLoadPermanently;
                case 257:
                    return ErrorMissingCollseq;
                case 261:
                    return BusyRecovery;
                case 262:
                    return LockedSharedCache;
                case 264:
                    return ReadonlyRecovery;
                case 266:
                    return IOErrorRead;
                case 267:
                    return CorruptVirtualTable;
                case 270:
                    return CantOpenNoTempDir;
                case 275:
                    return ConstraintCheck;
                case 279:
                    return AuthorizationUser;
                case 283:
                    return NoticeRecoverWal;
                case 284:
                    return WarningAutoIndex;
                case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                    return ErrorRetry;
                case 516:
                    return AbortRollback;
                case 517:
                    return BusySnapshot;
                case 518:
                    return LockedVirtualTable;
                case 520:
                    return ReadonlyCantLock;
                case 522:
                    return IOErrorShortRead;
                case 523:
                    return CorruptSequence;
                case 526:
                    return CantOpenIsDir;
                case 531:
                    return ConstraintCommitHook;
                case 539:
                    return NoticeRecoverRollback;
                case 769:
                    return ErrorSnapshot;
                case 776:
                    return ReadonlyRollback;
                case 778:
                    return IOErrorWrite;
                case 782:
                    return CantOpenFullPath;
                case 787:
                    return ConstraintForeignKey;
                case 1032:
                    return ReadonlyDatabaseMoved;
                case 1034:
                    return IOErrorFsync;
                case 1038:
                    return CantOpenConvPath;
                case 1043:
                    return ConstraintFunction;
                case 1288:
                    return ReadonlyCantInit;
                case 1290:
                    return IOErrorDirFsync;
                case 1294:
                    return CantOpenDirtyWal;
                case 1299:
                    return ConstraintNotNull;
                case 1544:
                    return ReadonlyDirectory;
                case 1546:
                    return IOErrorTruncate;
                case 1555:
                    return ConstraintPrimaryKey;
                case 1802:
                    return IOErrorFstat;
                case 1811:
                    return ConstraintTrigger;
                case 2058:
                    return IOErrorUnlock;
                case 2067:
                    return ConstraintUnique;
                case 2314:
                    return IOErrorRdlock;
                case 2323:
                    return ConstraintVirtualTable;
                case 2570:
                    return IOErrorDelete;
                case 2579:
                    return ConstraintRowID;
                case 2826:
                    return IOErrorBlocked;
                case 3082:
                    return IOErrorNoMemory;
                case 3338:
                    return IOErrorAccess;
                case 3594:
                    return IOErrorCheckReservedLock;
                case 3850:
                    return IOErrorLock;
                case MessageConstant.MessageType.MESSAGE_SMS_DATA /* 4106 */:
                    return IOErrorClose;
                case 4362:
                    return IOErrorDirClose;
                case 4618:
                    return IOErrorShmOpen;
                case 4874:
                    return IOErrorShmSize;
                case 5130:
                    return IOErrorShmLock;
                case 5386:
                    return IOErrorShmMap;
                case 5642:
                    return IOErrorSeek;
                case 5898:
                    return IOErrorDeleteNoEntry;
                case 6154:
                    return IOErrorMmap;
                case 6410:
                    return IOErrorGetTempPath;
                case 6666:
                    return IOErrorConvPath;
                case 6922:
                    return IOErrorVnode;
                case 7178:
                    return IOErrorAuthorization;
                case 7434:
                    return IOErrorBeginAtomic;
                case 7690:
                    return IOErrorCommitAtomic;
                case 7946:
                    return IOErrorRollbackAtomic;
                default:
                    return Unknown;
            }
        }

        ExtendCode(int i) {
            this.value = i;
        }
    }

    public enum Key {
        tag("Tag"),
        path("Path"),
        type("Type"),
        source("Source"),
        SQL("SQL"),
        extendedCode("ExtCode"),
        message("Message");

        public final String value;

        public String getValue() {
            return this.value;
        }

        Key(String str) {
            this.value = str;
        }
    }

    public String message() {
        return (String) this.info.get(Key.message.getValue());
    }

    public String path() {
        return (String) this.info.get(Key.path.getValue());
    }

    public String sql() {
        return (String) this.info.get(Key.SQL.getValue());
    }

    public ExtendCode extendCode() {
        Object obj = this.info.get(Key.extendedCode.getValue());
        if (obj != null) {
            return ExtendCode.valueOf(((Long) obj).intValue());
        }
        return ExtendCode.Unknown;
    }

    public long tag() {
        Object obj = this.info.get(Key.tag.getValue());
        if (obj != null) {
            return ((Long) obj).longValue();
        }
        return 0L;
    }

    public String toStringForLog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[WCDB] [");
        sb.append(this.level);
        sb.append("] ");
        sb.append(getMessage());
        return StringBuilderCache.release(sb);
    }

    public enum Level {
        Ignore,
        Debug,
        Notice,
        Warning,
        Error,
        Fatal,
        Unknown;

        @Override // java.lang.Enum
        public String toString() {
            switch (AnonymousClass1.$SwitchMap$com$tencent$wcdb$base$WCDBException$Level[ordinal()]) {
                case 1:
                    return "IGNORE";
                case 2:
                    return "DEBUG";
                case 3:
                    return "NOTICE";
                case 4:
                    return "WARNING";
                case 5:
                    return "ERROR";
                case 6:
                    return "FATAL";
                default:
                    return "UNKNOWN";
            }
        }

        public static Level valueOf(int i) {
            switch (i) {
                case 1:
                    return Ignore;
                case 2:
                    return Debug;
                case 3:
                    return Notice;
                case 4:
                    return Warning;
                case 5:
                    return Error;
                case 6:
                    return Fatal;
                default:
                    return Unknown;
            }
        }
    }

    /* renamed from: com.tencent.wcdb.base.WCDBException$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$wcdb$base$WCDBException$Level;

        static {
            int[] iArr = new int[Level.values().length];
            $SwitchMap$com$tencent$wcdb$base$WCDBException$Level = iArr;
            try {
                iArr[Level.Ignore.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$base$WCDBException$Level[Level.Debug.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$base$WCDBException$Level[Level.Notice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$base$WCDBException$Level[Level.Warning.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$base$WCDBException$Level[Level.Error.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$base$WCDBException$Level[Level.Fatal.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("Code: ");
        sb.append(this.code.value());
        for (Map.Entry<String, Object> entry : this.info.entrySet()) {
            sb.append("; ");
            sb.append(entry.getKey());
            sb.append(": ");
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    public static WCDBException createException(long j) {
        Level levelValueOf = Level.valueOf(getLevel(j));
        Code codeValueOf = Code.valueOf(getCode(j));
        if (levelValueOf != Level.Error) {
            return new WCDBNormalException(levelValueOf, codeValueOf, j);
        }
        if (codeValueOf == Code.Interrupt) {
            return new WCDBInterruptException(levelValueOf, codeValueOf, j);
        }
        if (codeValueOf != Code.Permission && codeValueOf != Code.Readonly && codeValueOf != Code.IOError && codeValueOf != Code.Corrupt && codeValueOf != Code.Full && codeValueOf != Code.CantOpen && codeValueOf != Code.NotADatabase) {
            return new WCDBNormalException(levelValueOf, codeValueOf, j);
        }
        return new WCDBCorruptOrIOException(levelValueOf, codeValueOf, j);
    }

    public WCDBException(Level level, Code code, long j) {
        this.level = level;
        this.code = code;
        String message = getMessage(j);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.info = linkedHashMap;
        linkedHashMap.put(Key.message.value, message);
        enumerateInfo(j);
    }

    private void addInfo(String str, int i, long j, double d, String str2) {
        if (i == 3) {
            this.info.put(str, Long.valueOf(j));
        } else if (i == 5) {
            this.info.put(str, Double.valueOf(d));
        } else {
            if (i != 6) {
                return;
            }
            this.info.put(str, str2);
        }
    }
}
