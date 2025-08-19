package com.ss.android.ugc.aweme.wavepublish.cloudcompile;

import X.C0GHI;
import X.C0R93;
import X.C0TL7;
import X.C1G59;
import X.C746720TAt;
import X.C753950Tb4;
import X.InterfaceC754040TbD;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.InfiniPublishCloudCompileExperiment;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniCloudCompileManager {
    public static final /* synthetic */ int LJI = 0;
    public final CreationData LIZ;
    public final boolean LIZIZ;
    public Disposable LIZJ;
    public CompileStage LIZLLL;
    public boolean LJ;
    public final ArrayList<InterfaceC754040TbD> LJFF;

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
        LJII(new ALambdaS849S0100000_18(this, 900));
    }

    public final void LJIIIIZZ() {
        LJII(new ALambdaS849S0100000_18(this, 901));
    }

    public final boolean LIZ() {
        Boolean bool = (Boolean) LJII(new ALambdaS849S0100000_18(this, 897));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final C0TL7 LIZIZ() {
        C0TL7 c0tl7 = (C0TL7) LJII(new ALambdaS849S0100000_18(this, 898));
        if (c0tl7 == null) {
            return new C0TL7(null, null, null, null);
        }
        return c0tl7;
    }

    public final boolean LIZLLL() {
        Boolean bool = (Boolean) LJII(new ALambdaS849S0100000_18(this, 899));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static void LJ(String str) {
        C1G59.LJIILJJIL(C0GHI.LIZIZ, "CloudCompileManager", str);
    }

    public final void LJI(InterfaceC754040TbD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJII(new ALambdaS543S0200000_18(this, callback, 106));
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

    public final C0R93 LIZJ(C0R93 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C753950Tb4 c753950Tb4 = (C753950Tb4) LJII(new ALambdaS543S0200000_18(source, this, 104));
        if (c753950Tb4 != null) {
            return c753950Tb4;
        }
        return source;
    }

    public InfiniCloudCompileManager(CreationData creationData) {
        Boolean hasEdit;
        String remoteVideoScene;
        String originVideoResourceId;
        ShareToStoryModel shareToStoryModel;
        String remoteVideoScene2;
        String originVideoResourceId2;
        String remoteVideoResourceId;
        this.LIZ = creationData;
        boolean z = false;
        if (((Boolean) InfiniPublishCloudCompileExperiment.LIZ.getValue()).booleanValue() && C746720TAt.LIZ() && (shareToStoryModel = creationData.getShareToStoryModel()) != null && Intrinsics.areEqual(shareToStoryModel.getHasEdit(), Boolean.FALSE) && CreationReviewerExtKt.r(creationData)) {
            ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
            if (shareToStoryModel2 != null) {
                remoteVideoScene2 = shareToStoryModel2.getRemoteVideoScene();
            } else {
                remoteVideoScene2 = null;
            }
            if (VideoPublishEditModelExtKt.LJLLILLLL(remoteVideoScene2)) {
                ShareToStoryModel shareToStoryModel3 = creationData.getShareToStoryModel();
                if (shareToStoryModel3 != null) {
                    originVideoResourceId2 = shareToStoryModel3.getOriginVideoResourceId();
                } else {
                    originVideoResourceId2 = null;
                }
                if (!TextUtils.isEmpty(originVideoResourceId2)) {
                    ShareToStoryModel shareToStoryModel4 = creationData.getShareToStoryModel();
                    if (shareToStoryModel4 != null) {
                        remoteVideoResourceId = shareToStoryModel4.getRemoteVideoResourceId();
                    } else {
                        remoteVideoResourceId = null;
                    }
                    if (TextUtils.isEmpty(remoteVideoResourceId)) {
                        z = true;
                    }
                }
            }
        }
        this.LIZIZ = z;
        this.LIZLLL = CompileStage.WAIT;
        this.LJFF = new ArrayList<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnable=");
        sb.append(z);
        sb.append(",isEdited=");
        ShareToStoryModel shareToStoryModel5 = creationData.getShareToStoryModel();
        if (shareToStoryModel5 != null) {
            hasEdit = shareToStoryModel5.getHasEdit();
        } else {
            hasEdit = null;
        }
        sb.append(hasEdit);
        sb.append(",scene=");
        ShareToStoryModel shareToStoryModel6 = creationData.getShareToStoryModel();
        if (shareToStoryModel6 != null) {
            remoteVideoScene = shareToStoryModel6.getRemoteVideoScene();
        } else {
            remoteVideoScene = null;
        }
        sb.append(remoteVideoScene);
        sb.append(",originResId=");
        ShareToStoryModel shareToStoryModel7 = creationData.getShareToStoryModel();
        if (shareToStoryModel7 != null) {
            originVideoResourceId = shareToStoryModel7.getOriginVideoResourceId();
        } else {
            originVideoResourceId = null;
        }
        sb.append(originVideoResourceId);
        sb.append(",remoteResId=");
        ShareToStoryModel shareToStoryModel8 = creationData.getShareToStoryModel();
        sb.append(shareToStoryModel8 != null ? shareToStoryModel8.getRemoteVideoResourceId() : null);
        LJ(StringBuilderCache.release(sb));
        LJII(new ALambdaS849S0100000_18(this, 896));
    }
}
