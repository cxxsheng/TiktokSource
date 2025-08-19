package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import X.AnonymousClass0127;
import X.C1037030cz4;
import X.C14L0;
import X.C21629519e6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class PhotosProgressModule extends FamiliarFeedModule {
    public final PhotosProgressPresenter a;

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public QPresenter LJIJ() {
        return this.a;
    }

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final int LJIIZILJ() {
        return PhotosService.LIZIZ.getPhotosProgressService().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        List<ImageUrlStruct> list;
        SpecialImageStruct specialImageStruct;
        String str;
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.LJJJLL() || PhotosProgressService.INSTANCE.checkShowNotesDotLineIndicator(videoItemParams.getAweme())) {
                return 8;
            }
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null && (specialImageStruct = aweme2.specialImageInfo) != null && (str = specialImageStruct.extraInfo) != null) {
                try {
                    if (str.length() > 0) {
                        if (new JSONObject(str).optBoolean("show_navigator", false)) {
                            return 8;
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.hor5", "spro5imgnav", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("json_format_error");
                }
            }
            if (!videoItemParams.LJJJLIIL() && PhotosService.LIZIZ.LJIIL(videoItemParams.getAweme()) && !C21629519e6.LJJJLIIL(videoItemParams.getAweme())) {
                return 0;
            }
            if (C21629519e6.LJJIFFI(videoItemParams.getAweme()) && (aweme = videoItemParams.getAweme()) != null && (list = aweme.images) != null && list.size() > 1 && C1037030cz4.LIZJ()) {
                return 0;
            }
            if (!videoItemParams.LJJJLIIL() && C21629519e6.LJJJLIIL(videoItemParams.getAweme())) {
                Aweme aweme3 = videoItemParams.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme3, "getAweme(...)");
                if (!AwemeUtilKt.isFromNotes(aweme3)) {
                    boolean z = AnonymousClass0127.LIZ;
                    if (AnonymousClass0127.LIZ) {
                        return 0;
                    }
                }
            }
        }
        return 8;
    }

    public PhotosProgressModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(i, layoutParams);
        this.a = new PhotosProgressPresenter();
    }

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, LJIIZILJ());
    }
}
