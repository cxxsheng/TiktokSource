package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.notes;

import X.C1366490lYS;
import X.C1396960mLb;
import X.C2264311DdC;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.livephoto.MomentLongPressModule;
import com.ss.android.ugc.aweme.closefriends.settings.StoryMomentBlurBGSwitch;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.blurbg.StoryMomentBlurBackgroundModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.photo.StoryMomentPhotoModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.photo.StoryMomentPhotoPresenter;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class StoryMomentNotesRootModule extends StoryMomentBaseRootModule {
    public final LegacyParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentNotesRootModule";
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
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new StoryMomentPhotoModule(CollectionsKt__CollectionsKt.listOf((Object[]) new MomentSyncPresenter[]{new StoryMomentPhotoPresenter() { // from class: X.0mLf
            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void initView(View rootView2) {
                Intrinsics.checkNotNullParameter(rootView2, "rootView");
                super.initView(rootView2);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                String aid;
                MomentRoundedImageView momentRoundedImageView;
                if (qModel instanceof VideoItemParams) {
                    Aweme aweme = ((VideoItemParams) qModel).getAweme();
                    String aid2 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    Aweme aweme2 = this.l;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    }
                    if (!Intrinsics.areEqual(aid, aid2) && (momentRoundedImageView = this.n) != null) {
                        momentRoundedImageView.setAlpha(0.0f);
                    }
                }
                super.onBind(qModel);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter
            public final void e0(Drawable drawable, ImageInfo imageInfo) {
                Integer numValueOf;
                int width;
                int height;
                Bitmap bitmapLJIIL;
                CloseableBitmap closeableBitmap;
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onImageLoadSuccess: ");
                Integer numValueOf2 = null;
                if (imageInfo != null) {
                    numValueOf = Integer.valueOf(imageInfo.getWidth());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("  ");
                if (imageInfo != null) {
                    numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                }
                sb.append(numValueOf2);
                StringBuilderCache.release(sb);
                if (imageInfo != null) {
                    width = imageInfo.getWidth();
                    height = imageInfo.getHeight();
                } else {
                    width = 0;
                    height = 0;
                }
                try {
                    if (!(imageInfo instanceof CloseableBitmap) || (closeableBitmap = (CloseableBitmap) imageInfo) == null || (bitmapLJIIL = closeableBitmap.getUnderlyingBitmap()) == null) {
                        bitmapLJIIL = MomentUtilsInnerKt.LJIIL(drawable, width, height);
                    }
                    int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapLJIIL, width / 2, 0);
                    C1401650mTA c1401650mTA = this.a.LIZIZ;
                    if (c1401650mTA != null) {
                        c1401650mTA.Zk1(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel);
                    }
                    MomentRoundedImageView momentRoundedImageView = this.n;
                    if (momentRoundedImageView != null) {
                        TimonTransmit.android_view_View_post(momentRoundedImageView, new Runnable() { // from class: X.0mLg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                MomentRoundedImageView momentRoundedImageView2 = this.a.n;
                                if (momentRoundedImageView2 != null) {
                                    momentRoundedImageView2.setAlpha(1.0f);
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.sto19.it.q.not8.sto57", "oimlosu", "java/lang/Exception", ProfileManager.VERSION);
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parse color error ");
                    sb2.append(e.getMessage());
                    socialLog.LIZIZ("Moment_Familiar", StringBuilderCache.release(sb2));
                }
            }
        }, new StoryMomentNotesPinchPresenter()})));
        SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
        if (socialFamiliarSettingData == null || (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) == null || momentStoryMerge.intValue() != 1) {
            listMutableListOf.add(new MomentLongPressModule(new C1366490lYS(this.b, R.id.dx__res_0x7f0a1da6)));
        }
        if (StoryMomentBlurBGSwitch.LIZ()) {
            listMutableListOf.add(new StoryMomentBlurBackgroundModule(CollectionsKt__CollectionsJVMKt.listOf(new C1396960mLb())));
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentNotesRootModule(View rootView, LegacyParams legacyParams) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.b = legacyParams;
    }
}
