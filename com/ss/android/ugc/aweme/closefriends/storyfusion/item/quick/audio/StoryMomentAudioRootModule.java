package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.audio;

import X.C1365560lWx;
import X.C1366490lYS;
import X.C1396880mLT;
import X.C1396960mLb;
import X.C2264311DdC;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.livephoto.MomentLongPressModule;
import com.ss.android.ugc.aweme.closefriends.settings.StoryMomentBlurBGSwitch;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.blurbg.StoryMomentBlurBackgroundModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.notes.StoryMomentNotesColorPresenter;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentAudioRootModule extends StoryMomentBaseRootModule {
    public final LegacyParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentAudioRootModule";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule
    public final List<QIPresenter> LJIJ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return CollectionsKt__CollectionsJVMKt.listOf(new StoryMomentNotesColorPresenter());
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule
    public final Collection<QUIModule> LJIIZILJ(View rootView) {
        Integer momentStoryMerge;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new StoryMomentAudioModule(CollectionsKt__CollectionsKt.listOf((Object[]) new MomentSyncPresenter[]{new C1396880mLT(), new C1365560lWx()})));
        SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
        if (socialFamiliarSettingData == null || (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) == null || momentStoryMerge.intValue() != 1) {
            listMutableListOf.add(new MomentLongPressModule(new C1366490lYS(this.b, R.id.rh1)));
        }
        if (StoryMomentBlurBGSwitch.LIZ()) {
            listMutableListOf.add(new StoryMomentBlurBackgroundModule(CollectionsKt__CollectionsJVMKt.listOf(new C1396960mLb())));
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentAudioRootModule(View rootView, LegacyParams legacyParams) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.b = legacyParams;
    }
}
