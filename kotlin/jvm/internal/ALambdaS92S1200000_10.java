package kotlin.jvm.internal;

import X.C0HPJ;
import X.C12TI;
import X.C19805412Uf;
import com.bytedance.android.accessibilityLib_Core.config.remote.subjob.LocalFileCheckJob;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;

/* loaded from: classes3.dex */
public class ALambdaS92S1200000_10 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS92S1200000_10 aLambdaS92S1200000_10, Object obj) {
        boolean z;
        File file;
        String absolutePath = aLambdaS92S1200000_10.s0;
        if (absolutePath != null || ((file = (File) ((Ref.ObjectRef) aLambdaS92S1200000_10.l2).element) != null && (absolutePath = file.getAbsolutePath()) != null)) {
            String str = C19805412Uf.LIZ;
            WorldActivity worldActivity = (WorldActivity) aLambdaS92S1200000_10.l1;
            String str2 = aLambdaS92S1200000_10.s0;
            if (str2 != null && str2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            C12TI.LIZIZ(worldActivity, absolutePath, "system_screenshot", z, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS92S1200000_10 aLambdaS92S1200000_10, Object obj) {
        File file = (File) obj;
        if (file == null) {
            Function1 function1 = (Function1) aLambdaS92S1200000_10.l1;
            AccessibilityCommonToolExtKt.LJ("unzip r.txt file failed");
            function1.invoke(null);
        } else {
            File file2 = new File(file, "r_accessibility.txt");
            if (!file2.exists()) {
                AccessibilityCommonToolExtKt.LJ("unzip r.txt file failed, r.txt file not exists");
                ((Function1) aLambdaS92S1200000_10.l1).invoke(null);
            } else {
                Reader inputStreamReader = new InputStreamReader(new FileInputStream(file2), Charsets.UTF_8);
                if (!(inputStreamReader instanceof BufferedReader)) {
                    inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                }
                List<String> lines = TextStreamsKt.readLines(inputStreamReader);
                ((Keva) ((LocalFileCheckJob) aLambdaS92S1200000_10.l2).LIZ.getValue()).storeString(((LocalFileCheckJob) aLambdaS92S1200000_10.l2).LIZIZ, aLambdaS92S1200000_10.s0);
                ((Keva) ((LocalFileCheckJob) aLambdaS92S1200000_10.l2).LIZ.getValue()).storeString(((LocalFileCheckJob) aLambdaS92S1200000_10.l2).LIZJ, file2.getAbsolutePath());
                ((Function1) aLambdaS92S1200000_10.l1).invoke(lines);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S1200000_10 aLambdaS92S1200000_10, Object obj) {
        boolean z;
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            AccessibilityCommonToolExtKt.LJ("download r.txt file failed");
            ((Function1) aLambdaS92S1200000_10.l1).invoke(null);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download r.txt file success, filePath = ");
            sb.append(str);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            File file = new File(str);
            ALambdaS92S1200000_10 aLambdaS92S1200000_102 = new ALambdaS92S1200000_10((Function1) aLambdaS92S1200000_10.l1, (Function1<? super List<String>, Unit>) aLambdaS92S1200000_10.l2, (LocalFileCheckJob) aLambdaS92S1200000_10.s0, (String) 0);
            try {
                if (!file.exists()) {
                    AccessibilityCommonToolExtKt.LJ("zipFile = " + file.getAbsolutePath() + " not exist");
                    aLambdaS92S1200000_102.invoke(null);
                } else {
                    File file2 = new File(file.getParentFile(), "unzip");
                    if (file2.exists()) {
                        FilesKt__UtilsKt.deleteRecursively(file2);
                    }
                    C0HPJ.LIZ(file, file2);
                    aLambdaS92S1200000_102.invoke(file2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.sub3.unz", "unzfi", "java/lang/Exception", ProfileManager.VERSION);
                AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
                AccessibilityCommonToolExtKt.LJ("unzip file error = " + e.getMessage());
                aLambdaS92S1200000_102.invoke(null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S1200000_10(Function1 function1, Function1<? super List<String>, Unit> function12, LocalFileCheckJob localFileCheckJob, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.l2 = function12;
        this.s0 = localFileCheckJob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S1200000_10(String str, String str2, Ref.ObjectRef<File> objectRef, WorldActivity worldActivity) {
        super(1);
        this.$t = worldActivity;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = objectRef;
    }
}
