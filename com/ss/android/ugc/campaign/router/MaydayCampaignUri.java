package com.ss.android.ugc.campaign.router;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MaydayCampaignUri {
    public Companion.Protocol LIZ;
    public Companion.EngineType LIZIZ;
    public Companion.WindowType LIZJ;
    public String LIZLLL;
    public Uri LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Protocol {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Protocol[] $VALUES;
            public static final Protocol CAMPAIGN;
            public static final Protocol MAYDAY;
            public static final Protocol UG_CAMPAIGN;
            public final boolean mustWithActId;

            public static EnumEntries<Protocol> getEntries() {
                return $ENTRIES;
            }

            public final boolean getMustWithActId() {
                return this.mustWithActId;
            }

            public static Protocol[] values() {
                return (Protocol[]) $VALUES.clone();
            }

            static {
                Protocol protocol = new Protocol("MAYDAY", 0, false);
                MAYDAY = protocol;
                Protocol protocol2 = new Protocol("CAMPAIGN", 1, true);
                CAMPAIGN = protocol2;
                Protocol protocol3 = new Protocol("UG_CAMPAIGN", 2, true);
                UG_CAMPAIGN = protocol3;
                Protocol[] protocolArr = {protocol, protocol2, protocol3};
                $VALUES = protocolArr;
                $ENTRIES = EnumEntriesKt.enumEntries(protocolArr);
            }

            public static Protocol valueOf(String str) {
                return (Protocol) Enum.valueOf(Protocol.class, str);
            }

            public Protocol(String str, int i, boolean z) {
                this.mustWithActId = z;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class EngineType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ EngineType[] $VALUES;
            public static final EngineType LYNX;
            public static final EngineType WEB;

            public static EnumEntries<EngineType> getEntries() {
                return $ENTRIES;
            }

            public static EngineType[] values() {
                return (EngineType[]) $VALUES.clone();
            }

            static {
                EngineType engineType = new EngineType("LYNX", 0);
                LYNX = engineType;
                EngineType engineType2 = new EngineType("WEB", 1);
                WEB = engineType2;
                EngineType[] engineTypeArr = {engineType, engineType2};
                $VALUES = engineTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(engineTypeArr);
            }

            public static EngineType valueOf(String str) {
                return (EngineType) Enum.valueOf(EngineType.class, str);
            }

            public EngineType(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class WindowType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ WindowType[] $VALUES;
            public static final WindowType PAGE;
            public static final WindowType POPUP;

            public static EnumEntries<WindowType> getEntries() {
                return $ENTRIES;
            }

            public static WindowType[] values() {
                return (WindowType[]) $VALUES.clone();
            }

            static {
                WindowType windowType = new WindowType("PAGE", 0);
                PAGE = windowType;
                WindowType windowType2 = new WindowType("POPUP", 1);
                POPUP = windowType2;
                WindowType[] windowTypeArr = {windowType, windowType2};
                $VALUES = windowTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(windowTypeArr);
            }

            public static WindowType valueOf(String str) {
                return (WindowType) Enum.valueOf(WindowType.class, str);
            }

            public WindowType(String str, int i) {
            }
        }
    }

    public final boolean LIZIZ() {
        if (!LJ() || this.LIZJ != Companion.WindowType.PAGE) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        if (!LJ() || this.LIZJ != Companion.WindowType.POPUP) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        if (!LJ() || this.LIZIZ != Companion.EngineType.WEB) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String string;
        Uri uri = this.LJ;
        if (uri == null || (string = uri.toString()) == null) {
            return "";
        }
        return string;
    }

    public final boolean LJ() {
        String str;
        Companion.Protocol protocol = this.LIZ;
        if (protocol == null || (protocol.getMustWithActId() && ((str = this.LJI) == null || str.length() == 0))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal protocolName:");
            sb.append(this.LIZ);
            sb.append(", actId:");
            sb.append(this.LJI);
            ALog.w("CampaignUri", StringBuilderCache.release(sb));
            return false;
        }
        if (this.LIZIZ != null && this.LIZJ != null) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("illegal renderEngineType:");
        sb2.append(this.LIZIZ);
        sb2.append(" or windowType:");
        sb2.append(this.LIZJ);
        ALog.w("CampaignUri", StringBuilderCache.release(sb2));
        return false;
    }

    public MaydayCampaignUri(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LIZ(uri);
    }

    public MaydayCampaignUri(String schema) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schema, "schema");
        ALog.i("CampaignUri", "initWithSchema schema=".concat(schema));
        this.LIZLLL = schema;
        if (schema.length() != 0) {
            if (0 == 0) {
                try {
                    objCreateFailure = Uri.parse(this.LIZLLL);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.cam.ro.may3", "inwsc", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Uri uri = (Uri) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
                if (uri != null) {
                    LIZ(uri);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0149 A[Catch: Exception -> 0x01cd, TryCatch #0 {Exception -> 0x01cd, blocks: (B:7:0x0021, B:9:0x0025, B:16:0x0044, B:18:0x004c, B:20:0x0050, B:21:0x0054, B:23:0x005a, B:25:0x0060, B:26:0x0066, B:32:0x0076, B:34:0x007c, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0096, B:40:0x008c, B:104:0x0153, B:44:0x0099, B:46:0x009f, B:47:0x00a2, B:49:0x00aa, B:51:0x00ae, B:53:0x00b4, B:54:0x00ba, B:56:0x00c0, B:58:0x00c6, B:59:0x00cc, B:95:0x013b, B:97:0x0141, B:98:0x0143, B:100:0x0149, B:102:0x014f, B:105:0x01a0, B:107:0x01a6, B:103:0x0151, B:108:0x01a9, B:110:0x01af, B:64:0x00da, B:66:0x00e2, B:68:0x00e6, B:69:0x00ea, B:71:0x00f0, B:73:0x00f6, B:74:0x00fc, B:80:0x010c, B:82:0x0112, B:83:0x0114, B:85:0x011a, B:87:0x0122, B:89:0x0127, B:91:0x012f, B:88:0x0124, B:92:0x0132, B:94:0x0138, B:113:0x01b5, B:114:0x01cc, B:6:0x001d), top: B:118:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084 A[Catch: Exception -> 0x01cd, TryCatch #0 {Exception -> 0x01cd, blocks: (B:7:0x0021, B:9:0x0025, B:16:0x0044, B:18:0x004c, B:20:0x0050, B:21:0x0054, B:23:0x005a, B:25:0x0060, B:26:0x0066, B:32:0x0076, B:34:0x007c, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0096, B:40:0x008c, B:104:0x0153, B:44:0x0099, B:46:0x009f, B:47:0x00a2, B:49:0x00aa, B:51:0x00ae, B:53:0x00b4, B:54:0x00ba, B:56:0x00c0, B:58:0x00c6, B:59:0x00cc, B:95:0x013b, B:97:0x0141, B:98:0x0143, B:100:0x0149, B:102:0x014f, B:105:0x01a0, B:107:0x01a6, B:103:0x0151, B:108:0x01a9, B:110:0x01af, B:64:0x00da, B:66:0x00e2, B:68:0x00e6, B:69:0x00ea, B:71:0x00f0, B:73:0x00f6, B:74:0x00fc, B:80:0x010c, B:82:0x0112, B:83:0x0114, B:85:0x011a, B:87:0x0122, B:89:0x0127, B:91:0x012f, B:88:0x0124, B:92:0x0132, B:94:0x0138, B:113:0x01b5, B:114:0x01cc, B:6:0x001d), top: B:118:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011a A[Catch: Exception -> 0x01cd, TryCatch #0 {Exception -> 0x01cd, blocks: (B:7:0x0021, B:9:0x0025, B:16:0x0044, B:18:0x004c, B:20:0x0050, B:21:0x0054, B:23:0x005a, B:25:0x0060, B:26:0x0066, B:32:0x0076, B:34:0x007c, B:35:0x007e, B:37:0x0084, B:39:0x008a, B:41:0x0090, B:43:0x0096, B:40:0x008c, B:104:0x0153, B:44:0x0099, B:46:0x009f, B:47:0x00a2, B:49:0x00aa, B:51:0x00ae, B:53:0x00b4, B:54:0x00ba, B:56:0x00c0, B:58:0x00c6, B:59:0x00cc, B:95:0x013b, B:97:0x0141, B:98:0x0143, B:100:0x0149, B:102:0x014f, B:105:0x01a0, B:107:0x01a6, B:103:0x0151, B:108:0x01a9, B:110:0x01af, B:64:0x00da, B:66:0x00e2, B:68:0x00e6, B:69:0x00ea, B:71:0x00f0, B:73:0x00f6, B:74:0x00fc, B:80:0x010c, B:82:0x0112, B:83:0x0114, B:85:0x011a, B:87:0x0122, B:89:0x0127, B:91:0x012f, B:88:0x0124, B:92:0x0132, B:94:0x0138, B:113:0x01b5, B:114:0x01cc, B:6:0x001d), top: B:118:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.net.Uri r13) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.router.MaydayCampaignUri.LIZ(android.net.Uri):void");
    }
}
