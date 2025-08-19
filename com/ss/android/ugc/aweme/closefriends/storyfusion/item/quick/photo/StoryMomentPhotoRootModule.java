package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.photo;

import X.AbstractC1402800mV1;
import X.C1366490lYS;
import X.C1396960mLb;
import X.C2264311DdC;
import android.net.Uri;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.livephoto.MomentLongPressModule;
import com.ss.android.ugc.aweme.closefriends.settings.StoryMomentBlurBGSwitch;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.blurbg.StoryMomentBlurBackgroundModule;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentPhotoRootModule extends StoryMomentBaseRootModule {
    public final LegacyParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentPhotoRootModule";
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
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new StoryMomentPhotoModule(CollectionsKt__CollectionsJVMKt.listOf(new StoryMomentPhotoPresenter())));
        SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
        if (socialFamiliarSettingData == null || (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) == null || momentStoryMerge.intValue() != 1) {
            listMutableListOf.add(new MomentLongPressModule(new C1366490lYS(this.b, R.id.dx__res_0x7f0a1da6)));
        }
        if (StoryMomentBlurBGSwitch.LIZ()) {
            listMutableListOf.add(new StoryMomentBlurBackgroundModule(CollectionsKt__CollectionsKt.listOf((Object[]) new MomentSyncPresenter[]{new AbstractC1402800mV1() { // from class: X.0mUz
                @Override // X.AbstractC1402800mV1
                public final Uri Z() {
                    Uri uriLJ;
                    User userAuthor;
                    UrlModel urlModel;
                    List<String> urlList;
                    String str;
                    InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
                    if (interfaceC1400690mRc instanceof InterfaceC1400820mRp) {
                        if (interfaceC1400690mRc != null) {
                            if (!(interfaceC1400690mRc instanceof IMomentPost)) {
                                interfaceC1400690mRc = null;
                            }
                            IMomentPost iMomentPost = (IMomentPost) interfaceC1400690mRc;
                            if (iMomentPost != null && (userAuthor = iMomentPost.author()) != null && (((urlModel = userAuthor.avatar168x168) != null || (urlModel = userAuthor.avatar300x300) != null) && (urlList = urlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null)) {
                                return Uri.parse(str);
                            }
                        }
                        return null;
                    }
                    if (interfaceC1400690mRc != null) {
                        if (!(interfaceC1400690mRc instanceof InterfaceC1400700mRd)) {
                            interfaceC1400690mRc = null;
                        }
                        InterfaceC1400700mRd interfaceC1400700mRd = (InterfaceC1400700mRd) interfaceC1400690mRc;
                        if (interfaceC1400700mRd != null && (uriLJ = interfaceC1400700mRd.LJ(IMomentPost.SCENE.LOW_RES)) != null) {
                            return uriLJ;
                        }
                    }
                    InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
                    if (interfaceC1400690mRc2 != null) {
                        if (!(interfaceC1400690mRc2 instanceof InterfaceC1400700mRd)) {
                            interfaceC1400690mRc2 = null;
                        }
                        InterfaceC1400700mRd interfaceC1400700mRd2 = (InterfaceC1400700mRd) interfaceC1400690mRc2;
                        if (interfaceC1400700mRd2 != null) {
                            return interfaceC1400700mRd2.LJ(IMomentPost.SCENE.HIGH_RES);
                        }
                    }
                    return null;
                }
            }, new C1396960mLb()})));
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentPhotoRootModule(View rootView, LegacyParams legacyParams) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.b = legacyParams;
    }
}
