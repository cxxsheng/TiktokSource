package com.bytedance.ies.ugc.aweme.photos.service;

import X.C1660370tCS;
import X.InterfaceC1660390tCU;
import X.InterfaceC8240033r;
import X.InterfaceC8241033s;
import android.view.View;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesPhotosMultiBitrateParam;
import com.ss.android.ugc.aweme.familiar.feed.slides.model.SlidesPhotosMultiBitrateResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes28.dex */
public interface ISlidesService {
    boolean awemeValidForGalleryProgress(Aweme aweme, int i);

    InterfaceC1660390tCU createSlidesClipRepository(C1660370tCS c1660370tCS);

    List<ImageUrlStruct> filterImageClips(Aweme aweme);

    List<ImageUrlStruct> filterVideoClips(Aweme aweme);

    int getDynamicCount(Aweme aweme);

    InterfaceC8241033s getFeedShareSlidesPhotosViewHolder(InterfaceC8240033r interfaceC8240033r);

    ExtendVideoHolderAbility getFeedVideoHolderAbility();

    InterfaceC8241033s getNormalHorizonSlidesViewHolder(InterfaceC8240033r interfaceC8240033r);

    Observable<SlidesPhotosMultiBitrateResponse> getPhotosMultiBitrateList(SlidesPhotosMultiBitrateParam slidesPhotosMultiBitrateParam);

    boolean isDynamicClip(Aweme aweme, int i);

    @Deprecated(message = "优先使用 isDynamicClip(aweme: Aweme?, position: Int)")
    boolean isDynamicClip(Integer num, boolean z);

    boolean isNoteRemoveExperimentEnable();

    boolean isSlides(Aweme aweme);

    boolean isSlidesClip(Aweme aweme, int i);

    boolean isSlidesEnableDetail(Aweme aweme);

    boolean isVideoSlides(Aweme aweme);

    void setLivePhotoIcon(View view, Aweme aweme);
}
