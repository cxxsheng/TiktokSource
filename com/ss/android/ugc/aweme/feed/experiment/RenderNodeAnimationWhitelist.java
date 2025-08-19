package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@ABKey("render_node_animation_whitelist")
/* loaded from: classes.dex */
public final class RenderNodeAnimationWhitelist {

    @Group(isDefault = true, value = "推荐、同城、关注、朋友、个人主页")
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow", "homepage_familiar", "personal_homepage", "others_homepage"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RenderNodeAnimationWhitelist$whitelist$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.experiment.RenderNodeAnimationWhitelist$whitelist$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Set<String> set = RenderNodeAnimationWhitelist.LIZ;
            Set<? extends String> set2 = (Set) aBManager.getValueSafely(true, "render_node_animation_whitelist", 31744, Set.class, set);
            if (set2 != null) {
                return set2;
            }
            return set;
        }
    });
}
