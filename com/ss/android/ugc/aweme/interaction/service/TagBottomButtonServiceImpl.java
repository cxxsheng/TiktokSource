package com.ss.android.ugc.aweme.interaction.service;

import X.AnonymousClass0306;
import X.C14F4;
import X.C20351814dV;
import X.C362401Md;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService;
import com.ss.android.ugc.aweme.interaction.bottombutton.SocialBottomActionReverseSetting;
import com.ss.android.ugc.aweme.interaction.tag.SocialTagReverseConfigSetting;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TagBottomButtonServiceImpl implements ITagBottomButtonService {
    public static volatile TagBottomButtonServiceImpl LIZ;

    public static TagBottomButtonServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (TagBottomButtonServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TagBottomButtonServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZJ(Aweme aweme) {
        return C20351814dV.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZIZ(Aweme aweme) {
        if (aweme != null) {
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if ((relationLabel != null && relationLabel.getType() == 98) || C14F4.LJI(aweme, "relation_privacy")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZLLL(Integer num, String str) {
        List<Integer> listLIZ;
        C362401Md c362401Md = SocialBottomActionReverseSetting.LIZ;
        if (!Intrinsics.areEqual(str, "homepage_hot") || num == null || (listLIZ = ((C362401Md) SocialBottomActionReverseSetting.LIZIZ.getValue()).LIZ()) == null || !listLIZ.contains(num)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.tagbutton.ITagBottomButtonService
    public final boolean LIZ(Object obj, String str) {
        List<String> listLIZIZ;
        AnonymousClass0306 anonymousClass0306 = SocialTagReverseConfigSetting.LIZ;
        if (!Intrinsics.areEqual(str, "homepage_hot")) {
            return false;
        }
        Integer num = null;
        if (obj instanceof Integer) {
            num = (Integer) obj;
        }
        if (num != null) {
            num.intValue();
            List<Integer> listLIZJ = ((AnonymousClass0306) SocialTagReverseConfigSetting.LIZIZ.getValue()).LIZJ();
            if (listLIZJ == null || !listLIZJ.contains(obj)) {
                return false;
            }
        } else {
            if (!(obj instanceof String) || obj == null) {
                return false;
            }
            Lazy lazy = SocialTagReverseConfigSetting.LIZIZ;
            List<String> listLIZ = ((AnonymousClass0306) lazy.getValue()).LIZ();
            if ((listLIZ == null || !listLIZ.contains(obj)) && ((listLIZIZ = ((AnonymousClass0306) lazy.getValue()).LIZIZ()) == null || !listLIZIZ.contains(obj))) {
                return false;
            }
        }
        return true;
    }
}
