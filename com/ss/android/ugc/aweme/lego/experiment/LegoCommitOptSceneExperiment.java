package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@ABKey("lego_component_commit_opt_scene")
/* loaded from: classes.dex */
public final class LegoCommitOptSceneExperiment {
    public static final String REPO_LEGO_COMMIT_OPT_SCENE = "repo_lego_commit_opt_scene";
    public static final LegoCommitOptSceneExperiment INSTANCE = new LegoCommitOptSceneExperiment();

    @Group(isDefault = true, value = "默认")
    public static final CommitOptInfo DEFAULT = new CommitOptInfo();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LegoCommitOptSceneExperiment$value$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LegoCommitOptSceneExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                String[] stringArray = Keva.getRepo("ab_repo_cold_boot").getStringArray(LegoCommitOptSceneExperiment.REPO_LEGO_COMMIT_OPT_SCENE, new String[0]);
                return SetsKt__SetsKt.setOf(Arrays.copyOf(stringArray, stringArray.length));
            }
            return SetsKt__SetsKt.emptySet();
        }
    });

    private final Set<String> getValue() {
        return (Set) value$delegate.getValue();
    }

    private final CommitOptInfo config() {
        try {
            ABManager aBManager = ABManager.getInstance();
            CommitOptInfo commitOptInfo = DEFAULT;
            CommitOptInfo commitOptInfo2 = (CommitOptInfo) aBManager.getValueSafely(true, "lego_component_commit_opt_scene", 31744, CommitOptInfo.class, commitOptInfo);
            if (commitOptInfo2 != null) {
                return commitOptInfo2;
            }
            return commitOptInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.leg15", "con", "java/lang/Exception", ProfileManager.VERSION);
            return DEFAULT;
        }
    }

    public final void update() {
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            List<String> scenes = config().getScenes();
            if (scenes != null) {
                Keva.getRepo("ab_repo_cold_boot").storeStringArray(REPO_LEGO_COMMIT_OPT_SCENE, (String[]) scenes.toArray(new String[0]));
            } else {
                Keva.getRepo("ab_repo_cold_boot").storeStringArray(REPO_LEGO_COMMIT_OPT_SCENE, new String[0]);
            }
        }
    }

    public final boolean inScene(String str) {
        if (str != null) {
            return INSTANCE.getValue().contains(str);
        }
        return true;
    }
}
