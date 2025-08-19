package com.ss.android.ugc.aweme.social.camera.edit;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("story_publish_button_popover_rule")
/* loaded from: classes44.dex */
public final class StoryPermissionBubbleBeats extends AbsBeat {
    public static final StoryPermissionBubbleBeats LJ;
    public static final Lazy LJFF;

    public StoryPermissionBubbleBeats() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJFF.getValue();
    }

    static {
        StoryPermissionBubbleBeats storyPermissionBubbleBeats = new StoryPermissionBubbleBeats();
        LJ = storyPermissionBubbleBeats;
        LJFF = RuleFactoryKt.LIZ(storyPermissionBubbleBeats, "r1", new C1D5N(SettingsManager.getInstance().getIntValue("story_publish_button_popover_count", 1)), AFLambdaS407S0000000_48.get$arr$(149));
    }
}
