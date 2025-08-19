package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.video;

import X.C1366490lYS;
import X.C1402790mV0;
import X.C2264311DdC;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.livephoto.MomentLongPressModule;
import com.ss.android.ugc.aweme.closefriends.settings.StoryMomentBlurBGSwitch;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.blurbg.StoryMomentBlurBackgroundModule;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentVideoRootModule extends StoryMomentBaseRootModule {
    public final LegacyParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentVideoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule
    public final List<QIPresenter> LJIJ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule
    public final Collection<QUIModule> LJIIZILJ(View rootView) {
        Integer momentStoryMerge;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ArrayList arrayList = new ArrayList();
        SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
        if (socialFamiliarSettingData == null || (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) == null || momentStoryMerge.intValue() != 1) {
            arrayList.add(new MomentLongPressModule(new C1366490lYS(this.b, R.id.pr2)));
        }
        if (StoryMomentBlurBGSwitch.LIZ()) {
            arrayList.add(new StoryMomentBlurBackgroundModule(CollectionsKt__CollectionsJVMKt.listOf(new C1402790mV0())));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentVideoRootModule(View rootView, LegacyParams legacyParams) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.b = legacyParams;
    }
}
