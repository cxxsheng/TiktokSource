package com.ss.android.ugc.aweme.wavepublish.cloudcompile;

import X.C0GHI;
import X.C0R93;
import X.C0TL7;
import X.C1G59;
import X.C746720TAt;
import X.C753940Tb3;
import X.InterfaceC754030TbC;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CloudCompileManager {
    public static final /* synthetic */ int LJI = 0;
    public final VideoPublishEditModel LIZ;
    public final boolean LIZIZ;
    public Disposable LIZJ;
    public CompileStage LIZLLL;
    public boolean LJ;
    public final ArrayList<InterfaceC754030TbC> LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CompileStage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CompileStage[] $VALUES;
        public static final CompileStage AUTH_CHECK_DONE;
        public static final CompileStage CLOUD_COMPILE_DONE;
        public static final CompileStage WAIT;

        public static EnumEntries<CompileStage> getEntries() {
            return $ENTRIES;
        }

        public static CompileStage[] values() {
            return (CompileStage[]) $VALUES.clone();
        }

        static {
            CompileStage compileStage = new CompileStage("WAIT", 0);
            WAIT = compileStage;
            CompileStage compileStage2 = new CompileStage("CLOUD_COMPILE_DONE", 1);
            CLOUD_COMPILE_DONE = compileStage2;
            CompileStage compileStage3 = new CompileStage("AUTH_CHECK_DONE", 2);
            AUTH_CHECK_DONE = compileStage3;
            CompileStage[] compileStageArr = {compileStage, compileStage2, compileStage3};
            $VALUES = compileStageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(compileStageArr);
        }

        public static CompileStage valueOf(String str) {
            return (CompileStage) Enum.valueOf(CompileStage.class, str);
        }

        public CompileStage(String str, int i) {
        }
    }

    public final void LJFF() {
        LJII(new ALambdaS849S0100000_18(this, 894));
    }

    public final void LJIIIIZZ() {
        LJII(new ALambdaS849S0100000_18(this, 895));
    }

    public final boolean LIZ() {
        Boolean bool = (Boolean) LJII(new ALambdaS849S0100000_18(this, 891));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final C0TL7 LIZIZ() {
        C0TL7 c0tl7 = (C0TL7) LJII(new ALambdaS849S0100000_18(this, 892));
        if (c0tl7 == null) {
            return new C0TL7(null, null, null, null);
        }
        return c0tl7;
    }

    public final boolean LIZLLL() {
        Boolean bool = (Boolean) LJII(new ALambdaS849S0100000_18(this, 893));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static void LJ(String str) {
        C1G59.LJIILJJIL(C0GHI.LIZIZ, "CloudCompileManager", str);
    }

    public final void LJI(InterfaceC754030TbC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJII(new ALambdaS543S0200000_18(this, callback, 103));
    }

    public final <R> R LJII(Function0<? extends R> function0) {
        R rInvoke;
        if (this.LIZIZ) {
            synchronized (this) {
                rInvoke = function0.invoke();
            }
            return rInvoke;
        }
        return null;
    }

    public final C0R93 LIZJ(WaveNode.StartNodeCallback source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C753940Tb3 c753940Tb3 = (C753940Tb3) LJII(new ALambdaS543S0200000_18(source, this, 101));
        if (c753940Tb3 != null) {
            return c753940Tb3;
        }
        return source;
    }

    public CloudCompileManager(VideoPublishEditModel videoPublishEditModel) {
        boolean z;
        this.LIZ = videoPublishEditModel;
        if (C746720TAt.LIZ() && !videoPublishEditModel.isHasModelEdited() && VideoPublishEditModelExtKt.LJLJJL(videoPublishEditModel) && VideoPublishEditModelExtKt.LJLLILLLL(videoPublishEditModel.getRemoteVideoScene()) && !TextUtils.isEmpty(videoPublishEditModel.getOriginVideoResourceId()) && TextUtils.isEmpty(videoPublishEditModel.getRemoteVideoResourceId())) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        this.LIZLLL = CompileStage.WAIT;
        this.LJFF = new ArrayList<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnable=");
        sb.append(z);
        sb.append(",isEdited=");
        sb.append(videoPublishEditModel.isHasModelEdited());
        sb.append(",scene=");
        sb.append(videoPublishEditModel.getRemoteVideoScene());
        sb.append(",originResId=");
        sb.append(videoPublishEditModel.getOriginVideoResourceId());
        sb.append(",remoteResId=");
        sb.append(videoPublishEditModel.getRemoteVideoResourceId());
        LJ(StringBuilderCache.release(sb));
        LJII(new ALambdaS849S0100000_18(this, 890));
    }
}
